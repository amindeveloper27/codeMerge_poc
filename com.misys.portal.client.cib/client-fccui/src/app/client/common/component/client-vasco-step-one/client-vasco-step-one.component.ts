import { Component, Inject, OnInit, Optional } from '@angular/core';
import { ClientLoginComponent } from '../client-login/client-login.component';
import { DOCUMENT } from '@angular/common';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { FormGroup, FormBuilder, UntypedFormBuilder, Validators } from '@angular/forms';
import { DateAdapter } from '@angular/material/core';
import { Router } from '@angular/router';
import { TranslateService } from '@ngx-translate/core';
import { BnNgIdleService } from 'bn-ng-idle';
import { FccGlobalConstantService, LogoutService, ResponseService, SessionValidateService, FccGlobalConfiguration, EncryptionService, CheckTimeoutService, LoginService, CommonService, FccGlobalConstant } from 'fccui';
import { CookieService } from 'ngx-cookie-service';
import { MessageService } from 'primeng';
import { ClientCommonService } from '../../services/client-common.service';
import { ClientLoginService } from '../../services/client-login.service';
import { ReCaptchaV3Service } from 'ng-recaptcha';

@Component({
  selector: 'app-client-vasco-step-one',
  templateUrl: './client-vasco-step-one.component.html',
  styleUrls: ['./client-vasco-step-one.component.scss']
})
export class ClientVascoStepOneComponent extends ClientLoginComponent implements OnInit{
   vascoStepOneForm: FormGroup;
  vascoMode:any;
  vascoError: any;
  formSubmitAttempt: any;
  logoFilePath: any;
  contextPath:any;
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
    super(clientLoginService,
      formBuilder, router, commonService, cookieService,fccGlobalConstantService, bnIdle, logout, responseService, sessionValidation,
      fccGlobalConfiguration,loginService, translateService, messageService, encryptionService, checkTimeoutService, 
      dateAdapter, reCaptchaV3Service, document
    );
  }

   ngOnInit(): void {
     //VASCO Step one form
     this.vascoStepOneForm = this.formBuilder.group({
      vasco_primary_key: [
        null,
        Validators.compose([
          Validators.pattern('^[a-zA-Z0-9,._\\-]*$'),
          Validators.required
        ])
      ],
      vasco_mobile_number: [
        null,
        Validators.compose([
          Validators.pattern('^[+0-9-]*$'),
          Validators.required
        ])
      ],
      vasco_serial_number: [
        null,
        Validators.compose([
          Validators.pattern('^[a-zA-Z0-9-]*$'),
          Validators.required
        ])
      ],
      vasco_OTP: [
        null,
        Validators.compose([
          Validators.pattern('^[a-zA-Z0-9-]*$'),
          Validators.required
        ])
      ],mode: [
        null,
        Validators.compose([
          Validators.pattern('^[a-zA-Z0-9-]*$'),
          Validators.required
        ])
      ],
      vasco_OTP_web: [
        null,
        Validators.compose([
          Validators.pattern('^[0-9-]*$'),
          Validators.required
        ])
      ]
      ,vasco_token_reg_step_one: [
        null,
        Validators.compose([
          Validators.pattern('^[a-zA-Z0-9-]*$'),
          Validators.required
        ])
      ]
      ,vasco_primary_key_web: [
        null,
        Validators.compose([
          Validators.pattern('^[a-zA-Z0-9-]*$'),
          Validators.required
        ])
      ]
      ,vasco_serial_number_web: [
        null,
        Validators.compose([
          Validators.pattern('^[a-zA-Z0-9-]*$'),
          Validators.required
        ])
      ]
      ,vasco_mobile_number_web: [
        null,
        Validators.compose([
          Validators.pattern('^[0-9-]*$'),
          Validators.required
        ])
      ]
      ,vasco_token_web: [
        null,
        Validators.compose([
          Validators.pattern('^[a-zA-Z0-9-]*$'),
          Validators.required
        ])
      ]
    });
    this.loginService.checkValidSession(this.commonService.getLoginMode().get('LOGIN_MODE'));
    this.vascoStepOneForm.controls.mode.setValue(this.commonService.getLoginMode().get('LOGIN_MODE'));
    this.vascoMode = this.commonService.getLoginMode().get("VASCO_MODE");
    this.vascoStepOneForm.controls.vasco_token_web.setValue(this.commonService.getLoginMode().get("VASCO_MODE"));
    this.vascoStepOneForm.controls.vasco_mobile_number.setValue(this.commonService.getLogindata().get(("vasco_mobile_number_web")));
    this.contextPath=this.fccGlobalConstantService.contextPath;
    this.commonService.loadDefaultConfiguration().subscribe(response => {
      if (response) {
        this.logoFilePath = this.contextPath + response.logoFilePath;
      }
    });
    
  }

  clearLogin(){
    this.vascoStepOneForm.reset();
  }

  get f() {
    return this.vascoStepOneForm.controls;
  }

  onSubmitLogin(data: any) {
    const valid = this.checkFields();
    if (!valid) {
      return;
    }
    let clientSideEncryptionEnabled = 'false';
    this.loginUserSelectedLanguage =
      localStorage.getItem('language') !== null &&
      localStorage.getItem('language') !== ''
        ? localStorage.getItem('language')
        : 'en';

      this.vascoStepOneLoginAPI(data);
  }

  vascoStepOneLoginAPI(data:any) {
    this.source = 'tokenregisterstepone';
    data.mode = 'tokenregisterstepone';
    this.commonService.login(data, this.loginUserSelectedLanguage).subscribe(
      res => {
              console.log(res.objectData);
              this.commonService.putLoginMode('LOGIN_MODE', res.mode);
              this.commonService.putLoginMode('VASCO_MODE', res.objectData.tokentype);
              this.commonService.putLoginData('vasco_primary_key_web', res.objectData.vasco_primary_key_web);
               this.commonService.putLoginData('vasco_mobile_number_web',res.objectData.vasco_mobile_number_web);
               this.commonService.putLoginData('vasco_token_web',res.objectData.vasco_token_web);
               this.commonService.putLoginData('vasco_serial_number_web',res.objectData.vasco_serial_number_web);
               this.commonService.putLoginData('vasco_finger_print_web',res.objectData.vasco_finger_print_web);
               this.commonService.putLoginData('vasco_account_name_web',res.objectData.vasco_account_name_web);
               this.commonService.putLoginData('vasco_OTP_web',res.objectData.vasco_OTP_web);
               this.loginService.setNextComponent(res, this.source);
               
            },
      (error: HttpErrorResponse) => {
        if (error.status === FccGlobalConstant.HTTP_RESPONSE_BAD_REQUEST) {
          this.vascoError = `${this.translateService.instant('vascoRegisterFailMessage')}`;
        }
        this.vascoStepOneForm.reset();
        this.formSubmitAttempt=true;
      }
    );
  }

  cancel() {
    this.router.navigate(['/login']);
  }

  checkFields(): boolean {

    let validFieldsCheck = true;
    if(this.vascoMode==='SOFT_TOKEN') {
      if (this.vascoStepOneForm.value.vasco_primary_key === null || this.vascoStepOneForm.value.vasco_mobile_number === null
        ||   this.vascoStepOneForm.value.vasco_primary_key === '' || this.vascoStepOneForm.value.vasco_mobile_number === ''
       ) {
       this.loginError = `${this.translateService.instant(FccGlobalConstant.FIELDS_NOT_ENTERED_ERROR)}`;
       this.formSubmitAttempt = true;
       validFieldsCheck = false;
     }
    } else if(this.vascoMode==='HARD_TOKEN') {
      if (this.vascoStepOneForm.value.vasco_primary_key === null || this.vascoStepOneForm.value.vasco_mobile_number === null
        || this.vascoStepOneForm.value.vasco_serial_number === null || this.vascoStepOneForm.value.vasco_OTP === null ||
        this.vascoStepOneForm.value.vasco_primary_key === '' || this.vascoStepOneForm.value.vasco_mobile_number === '' ||
        this.vascoStepOneForm.value.vasco_serial_number === '' || this.vascoStepOneForm.value.vasco_OTP === '') {
       this.loginError = `${this.translateService.instant(FccGlobalConstant.FIELDS_NOT_ENTERED_ERROR)}`;
       this.formSubmitAttempt = true;
       validFieldsCheck = false;
     }
    }
    
    return validFieldsCheck;
  }

  onBlurVascoPrimaryKeyMethod() {
    const primaryKey = this.vascoStepOneForm.value.vasco_primary_key;
    const primaryKeyValue = primaryKey !== null ? primaryKey.toUpperCase() : '';
    this.vascoStepOneForm.controls.vasco_primary_key.setValue(primaryKeyValue);
    this.vascoStepOneForm.controls.vasco_primary_key_web.setValue(primaryKeyValue);
  }

  onBlurVascoSerialNumberMethod() {
    const serialNumber = this.vascoStepOneForm.value.vasco_serial_number;
    const serialNumberValue = serialNumber !== null ? serialNumber.toUpperCase() : '';
    this.vascoStepOneForm.controls.vasco_serial_number.setValue(serialNumberValue);
    this.vascoStepOneForm.controls.vasco_serial_number_web.setValue(serialNumberValue);
  }

  onBlurVascoOTPMethod() {
    const otp = this.vascoStepOneForm.value.vasco_OTP
    const otpValue = otp !== null ? otp.toUpperCase() : '';
    this.vascoStepOneForm.controls.vasco_OTP.setValue(otpValue);
    this.vascoStepOneForm.controls.vasco_OTP_web.setValue(otpValue);
  }

  onBlurVascoMobileNumberMethod() {
    const mobileNo = this.vascoStepOneForm.value.vasco_mobile_number;
    const mobileNoValue = mobileNo !== null ? mobileNo.toUpperCase() : '';
    this.vascoStepOneForm.controls.vasco_mobile_number.setValue(mobileNoValue);
    this.vascoStepOneForm.controls.vasco_mobile_number_web.setValue(mobileNoValue);
  }

}
