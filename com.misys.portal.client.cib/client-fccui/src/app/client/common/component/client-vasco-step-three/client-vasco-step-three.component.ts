import { Component, Inject, OnInit, Optional } from '@angular/core';
import { ClientLoginComponent } from '../client-login/client-login.component';
import { CheckTimeoutService, CommonService, EncryptionService, FccGlobalConfiguration, FccGlobalConstant, FccGlobalConstantService, LoginService, LogoutService, ResponseService, SessionValidateService } from 'fccui';
import { HttpErrorResponse } from '@angular/common/http';
import { FormBuilder, FormGroup, UntypedFormBuilder, Validators } from '@angular/forms';
import { DOCUMENT } from '@angular/common';
import { DateAdapter } from '@angular/material/core';
import { Router } from '@angular/router';
import { TranslateService } from '@ngx-translate/core';
import { BnNgIdleService } from 'bn-ng-idle';
import { CookieService } from 'ngx-cookie-service';
import { MessageService } from 'primeng';
import { ClientCommonService } from '../../services/client-common.service';
import { ClientLoginService } from '../../services/client-login.service';
import { ReCaptchaV3Service } from 'ng-recaptcha';

@Component({
  selector: 'app-client-vasco-step-three',
  templateUrl: './client-vasco-step-three.component.html',
  styleUrls: ['./client-vasco-step-three.component.scss']
})
export class ClientVascoStepThreeComponent extends ClientLoginComponent implements OnInit {
  vascoStepThreeForm: FormGroup;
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
//VASCO Step two form
this.vascoStepThreeForm = this.formBuilder.group({
  vasco_finger_print: [
    null,
    Validators.compose([
      Validators.pattern('^[a-zA-Z0-9,._\\-]*$'),
      Validators.required
    ])
  ],
  vasco_primary_key: [
    null,
    Validators.compose([
      Validators.pattern('^[a-zA-Z0-9,._\\-]*$'),
      Validators.required
    ])
  ],
  vasco_account_name: [
    null,
    Validators.compose([
      Validators.pattern('^[a-zA-Z0-9,._\\-]*$'),
      Validators.required
    ])
  ],
 vasco_OTP: [
    null,
    Validators.compose([
      Validators.pattern('^[a-zA-Z0-9,._\\-]*$'),
      Validators.required
    ])
  ],
 mode: [
    null,
    Validators.compose([
      Validators.pattern('^[a-zA-Z0-9,._\\-]*$'),
      Validators.required
    ])
  ],
  vasco_token_reg_step_two: [
    null,
    Validators.compose([
      Validators.pattern('^[a-zA-Z0-9-]*$'),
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
  ,vasco_primary_key_web: [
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
  ,vasco_account_name_web: [
    null,
    Validators.compose([
      Validators.pattern('^[a-zA-Z0-9-]*$'),
      Validators.required
    ])
  ] ,vasco_finger_print_web: [
    null,
    Validators.compose([
      Validators.pattern('^[a-zA-Z0-9-]*$'),
      Validators.required
    ])
  ],vasco_OTP_web: [
    null,
    Validators.compose([
      Validators.pattern('^[0-9-]*$'),
      Validators.required
    ])
  ]
});
this.loginService.checkValidSession(this.commonService.getLoginMode().get('LOGIN_MODE'));
this.vascoStepThreeForm.controls.mode.setValue(this.commonService.getLoginMode().get('LOGIN_MODE'));
this.vascoMode = this.commonService.getLoginMode().get(("VASCO_MODE"));
this.vascoStepThreeForm.controls.vasco_primary_key.setValue(this.commonService.getLogindata().get(("vasco_primary_key_web")));
this.vascoStepThreeForm.controls.vasco_primary_key_web.setValue(this.commonService.getLogindata().get(("vasco_primary_key_web")));
this.vascoStepThreeForm.controls.vasco_account_name.setValue(this.commonService.getLogindata().get(("vasco_account_name_web")));
this.vascoStepThreeForm.controls.vasco_account_name_web.setValue(this.commonService.getLogindata().get(("vasco_account_name_web")));

this.vascoStepThreeForm.controls.vasco_token_web.setValue(this.commonService.getLoginMode().get(("VASCO_MODE")));
this.vascoStepThreeForm.controls.vasco_token_web.setValue(this.commonService.getLoginMode().get(("VASCO_MODE")));
this.vascoStepThreeForm.controls.vasco_mobile_number_web.setValue(this.commonService.getLogindata().get(("vasco_mobile_number_web")));
this.vascoStepThreeForm.controls.vasco_token_web.setValue(this.commonService.getLogindata().get(("vasco_token_web")));
this.vascoStepThreeForm.controls.vasco_finger_print_web.setValue(this.commonService.getLogindata().get(("vasco_finger_print_web")));
this.vascoStepThreeForm.controls.vasco_OTP_web.setValue(this.commonService.getLogindata().get(("vasco_OTP_web")));
this.contextPath=this.fccGlobalConstantService.contextPath;
this.commonService.loadDefaultConfiguration().subscribe(response => {
  if (response) {
    this.logoFilePath = this.contextPath + response.logoFilePath;
  }
});
  }

checkFields(): boolean {
    let validFieldsCheck = true;
    if(this.vascoMode==='SOFT_TOKEN') {
     if (this.vascoStepThreeForm.value.vasco_primary_key === null || this.vascoStepThreeForm.value.vasco_account_name === null
       || this.vascoStepThreeForm.value.vasco_OTP === null ||
      this.vascoStepThreeForm.value.vasco_primary_key === '' || this.vascoStepThreeForm.value.vasco_account_name === '' ||
       this.vascoStepThreeForm.value.vasco_OTP === '') {
     this.loginError = `${this.translateService.instant(FccGlobalConstant.FIELDS_NOT_ENTERED_ERROR)}`;
     this.formSubmitAttempt = true;
     validFieldsCheck = false;
   }
    } else if(this.vascoMode==='HARD_TOKEN')  {
      if (this.vascoStepThreeForm.value.vasco_finger_print === null ||
        this.vascoStepThreeForm.value.vasco_finger_print === '' ) {
       this.loginError = `${this.translateService.instant(FccGlobalConstant.FIELDS_NOT_ENTERED_ERROR)}`;
       this.formSubmitAttempt = true;
       validFieldsCheck = false;
     }
    } 

    return validFieldsCheck;
  }

  clearLogin(){
    this.vascoStepThreeForm.reset();
  }

  get f() {
    return this.vascoStepThreeForm.controls;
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

      this.vascoStepThreeLoginAPI(data);
  }

  vascoStepThreeLoginAPI(data:any) {
    data.mode = 'tokenregisterstepthree';
    const language = localStorage.getItem('language');
    this.commonService.login(data, this.loginUserSelectedLanguage).subscribe(
      res => {
               this.source='login';
               this.commonService.putLoginMode('LOGIN_MODE', res.mode);
               this.commonService.putLoginMode('VASCO_MODE', res.objectData.tokentype);
               this.loginService.setNextComponent(res, this.source);

            },
      (error: HttpErrorResponse) => {
        if (error.status === FccGlobalConstant.HTTP_RESPONSE_BAD_REQUEST) {
          this.vascoError = `${this.translateService.instant('vascoRegisterFailMessage')}`;
        }
        if(this.vascoMode==='SOFT_TOKEN') {
          this.vascoStepThreeForm.controls.vasco_OTP.setValue('');
          this.vascoStepThreeForm.controls.vasco_OTP_web.setValue('');
       }
        this.formSubmitAttempt=true;
      }
    );
  }

  cancel() {
    this.router.navigate(['/login']);
  }
  
  onBlurVascoFingerPrintMethod() {
    const fingerPrint = this.vascoStepThreeForm.value.vasco_finger_print;
    const fingerPrintValue = fingerPrint !== null ? fingerPrint.toUpperCase() : '';
    this.vascoStepThreeForm.controls.vasco_finger_print.setValue(fingerPrintValue);
    this.vascoStepThreeForm.controls.vasco_finger_print_web.setValue(fingerPrintValue);
  }

  onBlurVascoPrimaryKeyMethod() {
    const primaryKey = this.vascoStepThreeForm.value.vasco_primary_key;
    const primaryKeyValue = primaryKey !== null ? primaryKey.toUpperCase() : '';
    this.vascoStepThreeForm.controls.vasco_primary_key.setValue(primaryKeyValue);
 	this.vascoStepThreeForm.controls.vasco_primary_key_web.setValue(primaryKeyValue);
  }
 
  onBlurVascoAccountNameMethod() {
    const accountName = this.vascoStepThreeForm.value.vasco_account_name
    const accountNameValue = accountName !== null ? accountName.toUpperCase() : '';
    this.vascoStepThreeForm.controls.vasco_account_name.setValue(accountNameValue);
	this.vascoStepThreeForm.controls.vasco_account_name_web.setValue(accountNameValue);
  }

  onBlurVascoOTPMethod() {
    const otp = this.vascoStepThreeForm.value.vasco_OTP
    const otpValue = otp !== null ? otp.toUpperCase() : '';
    this.vascoStepThreeForm.controls.vasco_OTP.setValue(otpValue);
    this.vascoStepThreeForm.controls.vasco_OTP_web.setValue(otpValue);
  }

}
