import { Injectable } from '@angular/core';
import {
  CommonService, FccGlobalConstantService, FccGlobalConstant, FccGlobalConfiguration
  , SessionValidateService, LoginService,
  EncryptionService
} from 'fccui';
import { Router } from '@angular/router';
import { PlatformLocation } from '@angular/common';


@Injectable({
  providedIn: 'root'
})
export class ClientLoginService extends LoginService {

  constructor(public commonService: CommonService, protected sessionValidation: SessionValidateService,
    protected router: Router, protected fccGlobalConstantService: FccGlobalConstantService,
    protected encryptionService: EncryptionService,
    protected fccGlobalConfiguration: FccGlobalConfiguration) {
    super(commonService, sessionValidation,
      router, fccGlobalConstantService,
      fccGlobalConfiguration, encryptionService);
  }

  setNextComponent(res: any, source: any) {
    this.contextPath = this.commonService.getContextPath();
    let url = '';
    if (
      this.contextPath !== undefined &&
      this.contextPath !== null &&
      this.contextPath !== ''
    ) {
      url = this.contextPath;
    }
    const loginData = this.commonService.getLogindata();
    switch (res.mode) {
      case '':
      case 'credentials': if (source === 'login' || source === 'terms_and_condition' || source === 'login_mfa') {
        if (res.mode === '' && res.classicUXHome === false) {
          this.handleNonClassicUXHome(res, loginData);
        } else if (res.classicUXHome === true) {
          this.handleClassicUXHome(res, loginData, url);
        }
      } else if (source === 'change_password') {
        sessionStorage.setItem('passwordReset', 'change_password');
        this.sessionValidation.IsSessionValid();
        // CUSTOMIZE tokenregisterstepone //
      } else if (source === 'tokenregisterstepone' || source === 'tokenregistersteptwo'
        || source === 'tokenregisterstepthree') {
          this.sessionValidation.IsSessionValid();
        }
        // CUSTOMIZE tokenregisterstepone //
        break;
        case 'accept_terms': this.router.navigate(['/terms-and-condition']);
        break;
        case 'otp_auth': this.router.navigate(['/login-mfa']);
        break;
        case 'change_password_qa':
          case 'change_password': this.router.navigate(['/change-password']);
          break;
          // CUSTOMIZE tokenregisterstepone //
          case 'tokenregisterstepone': this.router.navigate(['/vasco-step-one']);
          break;
          case 'tokenregistersteptwo': this.router.navigate(['/vasco-step-two']);
          break;
          case 'tokenregisterstepthree': this.router.navigate(['/vasco-step-three']);
          break;
          // CUSTOMIZE tokenregisterstepone //
      default: this.sessionValidation.IsSessionValid();
    }
  }

}
