import { Component, Inject, Optional } from '@angular/core';
import { FormBuilder, UntypedFormBuilder } from '@angular/forms';
import { DateAdapter } from '@angular/material/core';
import { Router } from '@angular/router';
import { TranslateService } from '@ngx-translate/core';
import { BnNgIdleService } from 'bn-ng-idle';
import { CheckTimeoutService, CommonService, EncryptionService, FccGlobalConfiguration, FccGlobalConstant, FccGlobalConstantService, LoginComponent, LoginService, LogoutService, ResponseService, SessionValidateService } from 'fccui';
import { CookieService } from 'ngx-cookie-service';
import { MessageService } from 'primeng';
import { ClientCommonService } from '../../services/client-common.service';
import { ClientLoginService } from '../../services/client-login.service';
import { DOCUMENT } from '@angular/common';
import { ReCaptchaV3Service } from 'ng-recaptcha';
import { HttpErrorResponse } from '@angular/common/http';

@Component({
  selector: 'app-client-login',
  templateUrl: './client-login.component.html',
  styleUrls: ['./client-login.component.scss']
})
export class ClientLoginComponent extends LoginComponent {
  static VASCO_PRIMARY_KEY_WEB = 'vasco_primary_key_web';
  static VASCO_ACCOUNT_NAME_WEB = 'vasco_account_name_web';
  static VASCO_MOBILE_NO_WEB = 'vasco_mobile_number_web';
  static VASCO_TOKEN_WEB = 'vasco_token_web';
  static VASCO_SERIAL_NUMBER_WEB = 'vasco_serial_number_web';
  static VASCO_FINGER_PRINT_WEB = 'vasco_finger_print_web';
  ssoFormEnable: any;

  
  // constructor(
  //       protected clientLoginService: ClientLoginService,

  // ){
  //   super()
  // }
  constructor(
  protected clientLoginService: ClientLoginService,
  protected formBuilder: UntypedFormBuilder,
  public router: Router,
  public commonService: CommonService,
  protected cookieService: CookieService,
  protected fccGlobalConstantService: FccGlobalConstantService,
  protected bnIdle: BnNgIdleService,
  protected logout: LogoutService,
  protected responseService: ResponseService,
  protected sessionValidation: SessionValidateService,
  protected fccGlobalConfiguration: FccGlobalConfiguration,
  protected loginService: LoginService,
  protected translateService: TranslateService,
  protected messageService: MessageService,
  protected encryptionService: EncryptionService,
  protected checkTimeoutService: CheckTimeoutService,
  public dateAdapter: DateAdapter<any>,
  @Optional() public reCaptchaV3Service: ReCaptchaV3Service,
  @Inject(DOCUMENT) protected document: any
) {
  super(
    formBuilder, router, commonService, cookieService,fccGlobalConstantService, bnIdle, logout, responseService, sessionValidation,
    fccGlobalConfiguration,loginService, translateService, messageService, encryptionService, checkTimeoutService, 
    dateAdapter, reCaptchaV3Service, document
  );
}

  ngOnInit() {
    super.ngOnInit();
    this.ssoFormEnable = true;
    this.ssoConfig();
  }

  clearLogin() {
    console.log("LOGIN")
    this.loginForm.reset();
  }

  ssoConfig() {
    this.commonService.loadDefaultConfiguration().subscribe(
      response => {
        if (response) {
          if (response.ssoEnable === 'true') {
            this.loginForm.controls.username.setValue('username');
            this.loginForm.controls.corporateid.setValue('company');
            this.loginForm.controls.password.setValue('******');
            super.onSubmitLogin(this.loginForm.value);
          } else {
            this.ssoFormEnable = false;
          }
        }
      });
  }

  callLoginAPI(data: any) {
    this.loginBtnState = true;
    const sessionIdleTimeOut = FccGlobalConfiguration.configurationValues.get('SESSION_IDLE_TIME_OUT');
    const sessionTimeOut = FccGlobalConfiguration.configurationValues.get('SESSION_TIME_OUT');
    const sessionMaxDuration = FccGlobalConfiguration.configurationValues.get('SESSION_MAX_DURATION');
    const sessionMaxDurationAlert = FccGlobalConfiguration.configurationValues.get('SESSION_MAX_DURATION_ALERT');
    const badRequest = 400;
    // Handling Deeplinked URL
    const loginDataDetails = this.commonService.getLogindata();
    if (loginDataDetails.get(FccGlobalConstant.PREVIOUS_URL) !== '' && loginDataDetails.get(FccGlobalConstant.PREVIOUS_URL) !== '/'
            && loginDataDetails.get(FccGlobalConstant.PREVIOUS_URL) !== undefined
            && loginDataDetails.get(FccGlobalConstant.PREVIOUS_URL) !== '/http:'
            && loginDataDetails.get(FccGlobalConstant.PREVIOUS_URL) !== '/https:') {
      data.nextScreen = loginDataDetails.get(FccGlobalConstant.PREVIOUS_URL);
      this.commonService.putLoginData(FccGlobalConstant.IS_ANGULAR_URL, true);
     } else if (loginDataDetails.get(FccGlobalConstant.REDIRECT_URL) !== '') {
      data.nextScreen = loginDataDetails.get(FccGlobalConstant.REDIRECT_URL);
    }
    sessionStorage.setItem('isLogin','false');
    this.commonService.login(data, this.loginUserSelectedLanguage).subscribe(
      res => {
          if (res.response === 'success') {
            this.formSubmitAttempt = false;
            data.password = '';
            this.commonService.putLoginData('FCC_LOGIN_DATA', data);
            this.commonService.putLoginMode('USER_ID', data.username);
            this.commonService.putLoginData('USER_EMAIL', res.objectData.email);
            this.commonService.putLoginData('USER_PHONE', res.objectData.phone);
            this.commonService.putLoginMode('LOGIN_MODE', res.mode);
            // CUSTOMIZATION END //
            this.commonService.putLoginMode('VASCO_MODE', res.objectData.tokentype);
            // CUSTOMIZATION END //
            localStorage.setItem(FccGlobalConstant.LANGUAGE,
            res.objectData?.language ? res.objectData.language : FccGlobalConstant.LANGUAGE_EN );
            this.commonService.setBaseCurrency(res.objectData?.baseCurrency ? res.objectData.baseCurrency : '');
            this.resModeAcceptTerms(res);
            this.resModeChangePassword(res);
            this.resModeOtpAuth(res, sessionIdleTimeOut, sessionTimeOut, sessionMaxDurationAlert, sessionMaxDuration);
            // CUSTOMIZATION 6.3 STARTS //

            this.resVascoRegistrationOne(res);
            this.resVascoRegistrationTwo(res);
            this.resVascoRegistrationThree(res);
            this.clientLoginService.setNextComponent(res, this.source);

            // CUSTOMIZATION 6.3 STARTS //
            const keys : any [] = Object.keys(sessionStorage);
            keys.forEach(key => {
              if(key.indexOf('preference') >= 0) {
                sessionStorage.removeItem(key);
              }
            });
            this.setSessionInfo();
            // MPSSC-34090 firefox issue fix
            if(res.mode == ''){
              this.encryptionService.getAPIParamEncryptionKeys();
            }
            this.commonService.clearCachedResponses();
            this.commonService.getAmountFormatAbbreviationList();
            // MPSSC-34090 firefox issue fix
            this.loginService.setNextComponent(res, this.source);
            sessionStorage.removeItem('dashboardName');
            sessionStorage.setItem('isLogin','true');
            this.commonService.getBankContextParameterConfiguredValues(FccGlobalConstant.PARAMETER_P814).subscribe(
              (response) => {
                if (this.commonService.isNonEmptyValue(response) &&
                  this.commonService.isNonEmptyValue(response.paramDataList) && response.paramDataList[0]) {
                    this.commonService.setEnableUpdatedFileUploadComponent(
                      response.paramDataList[0][FccGlobalConstant.DATA_1].toLowerCase() === 'y');
                      sessionStorage.setItem('EnableUpdatedFileUploadComponent', response.paramDataList[0][FccGlobalConstant.DATA_1]);
                  }
                  // MPSSC-34090 firefox issue fix
                  this.loginService.setNextComponent(res, this.source);
            },(error:any)=>{
              this.loginService.setNextComponent(res, this.source);
            });
          } else {
          this.loginForm.reset();
          this.formSubmitAttempt = true;
          this.errorMessageDisplay = res.errorMessage;
          sessionStorage.removeItem('login');
          this.router.navigate(['/login']);
          if(this.ssoEnabled && this.navigateToExternalUrl){
            sessionStorage.setItem('isLogin','false');
            this.router.navigate(['/']);
          }
        }
      },
      (error: HttpErrorResponse) => {
        if (error.status === badRequest) {
          if (error.error.message.indexOf('locked') > -1 && error.error.message.indexOf('some time') === -1) {
            this.loginError = `${this.translateService.instant('accountLock')}`;
          } else if (error.error.message.indexOf('not active') > -1) {
            this.loginError = `${this.translateService.instant('accountInactive')}`;
          } else if (error.error.message.indexOf('some time') > -1) {
            this.loginError = `${this.translateService.instant('accountSoftLock')}`;
          } else if (error.error.message.indexOf('INVALID_CAPTCHA') > -1) {
            this.loginError = `${this.translateService.instant('invalidCaptcha')}`;
          } else if (error.error.message.indexOf('ACTION_DUPLICATE_USER_LOGIN_SESSION_EXCEPTION') > -1) {
            this.loginError = `${this.translateService.instant('duplicateLogin')}`;
          } else {
            this.loginError = `${this.translateService.instant('passwordIncorrect')}`;
          }
        } else {
          this.loginError = `${this.translateService.instant('passwordIncorrect')}`;
        }
        this.loginForm.reset();
        this.formSubmitAttempt = true;
        this.loginBtnState = false;
        if(this.ssoEnabled && this.navigateToExternalUrl){
          sessionStorage.setItem('isLogin','false');
          this.router.navigate(['/']);
        }
      }
    );
  }

  resVascoRegistrationOne(res: any) {
    if (res.mode === 'tokenregisterstepone') {
       this.commonService.putLoginData(ClientLoginComponent.VASCO_MOBILE_NO_WEB, "+");
    }
  }
  resVascoRegistrationTwo(res: any) {
    if (res.mode === 'tokenregistersteptwo') {
      this.commonService.putLoginData(ClientLoginComponent.VASCO_PRIMARY_KEY_WEB, res.objectData.vasco_primary_key_web);
      this.commonService.putLoginData(ClientLoginComponent.VASCO_ACCOUNT_NAME_WEB, res.objectData.vasco_account_name_web);
      this.commonService.putLoginData(ClientLoginComponent.VASCO_MOBILE_NO_WEB, res.objectData.vasco_mobile_number_web);
      res.objectData.vasco_serial_number_web = res.objectData.vasco_serial_number_web ? res.objectData.vasco_serial_number_web : '';
      res.objectData.vasco_finger_print_web = res.objectData.vasco_finger_print_web ? res.objectData.vasco_finger_print_web : '';
      this.commonService.putLoginData(ClientLoginComponent.VASCO_SERIAL_NUMBER_WEB, res.objectData.vasco_serial_number_web);
      this.commonService.putLoginData(ClientLoginComponent.VASCO_FINGER_PRINT_WEB, res.objectData.vasco_finger_print_web);
    }
  }
  resVascoRegistrationThree(res: any) {
    if (res.mode === 'tokenregisterstepthree') {
      this.commonService.putLoginData(ClientLoginComponent.VASCO_PRIMARY_KEY_WEB, res.objectData.vasco_primary_key_web);
      this.commonService.putLoginData(ClientLoginComponent.VASCO_ACCOUNT_NAME_WEB, res.objectData.vasco_account_name_web);
      this.commonService.putLoginData(ClientLoginComponent.VASCO_MOBILE_NO_WEB, res.objectData.vasco_mobile_number_web);
      res.objectData.vasco_serial_number_web = res.objectData.vasco_serial_number_web ? res.objectData.vasco_serial_number_web : '';
      res.objectData.vasco_finger_print_web = res.objectData.vasco_finger_print_web ? res.objectData.vasco_finger_print_web : '';
      this.commonService.putLoginData(ClientLoginComponent.VASCO_SERIAL_NUMBER_WEB, res.objectData.vasco_serial_number_web);
      this.commonService.putLoginData(ClientLoginComponent.VASCO_FINGER_PRINT_WEB, res.objectData.vasco_finger_print_web);
    }
  }

  forceLogout() {
    const timeOut = 500;
    sessionStorage.removeItem('logInCheck');
    if (sessionStorage.getItem('isForceLogout')) {
      sessionStorage.removeItem('isForceLogout');
    }
  }

  sessionInvalid() {
    const timeOut = 500;
    if (localStorage.getItem('sessionInvalid')) {
      localStorage.removeItem('sessionInvalid');
    }

  }
}
