import { Component, OnInit } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { ReauthService, SeveralSubmitService, FccGlobalConstant, ReAuthComponent } from 'fccui';
import { DynamicDialogRef, DynamicDialogConfig } from 'primeng';

@Component({
  selector: 'app-client-re-auth',
  templateUrl: './../../../../../../../warcontent/content/fccui-src/src/app/base/model/form.render.html',
  styleUrls: ['./client-re-auth.component.scss']
})
export class ClientReAuthComponent extends ReAuthComponent implements OnInit {
  
  ngOnInit(): void {
    super.ngOnInit();
  }


  // CUSTOMIZATION STARTS //
  configureReAuth() {
    if (this.reauthService.reauthenticationModeType === this.reauthService.PASSWORD) {
      this.form.get(this.OTP_MESSAGE)[this.PARAMS][this.LABEL] = (`${this.translateService.instant('password_verification')}`);
      if (this.language === FccGlobalConstant.LANGUAGE_AR) {
        const existingStyle = this.form.get(this.OTP_MESSAGE)[this.PARAMS][this.STYLE_CLASS];
        this.form.get(this.OTP_MESSAGE)[this.PARAMS][this.STYLE_CLASS] = existingStyle + ' messageArabic';
        this.form.get(this.VALIDATE_BTN)[this.PARAMS][this.STYLE_CLASS] = 'validateBtnArabic';
        this.form.get(this.REAUTH_KEY)[this.PARAMS][this.LAYOUT_CLASS] = 'p-col-12';
      }
      this.form.get(this.REAUTH_TIMER)[this.PARAMS][FccGlobalConstant.RENDERED] = false;
      this.form.get(this.RESEND_OTP)[this.PARAMS][FccGlobalConstant.RENDERED] = false;
      this.form.get(this.REAUTH_KEY)[this.PARAMS][this.LABEL] = (`${this.translateService.instant('password')}`);
    } else if (this.reauthService.reauthenticationModeType === this.reauthService.OTP) {
      this.form.get(this.OTP_MESSAGE)[this.PARAMS][this.LABEL] = `${this.translateService.instant('otp_verification')}`;
      this.form.get(this.REAUTH_TIMER)[this.PARAMS][FccGlobalConstant.RENDERED] = false;
      this.form.get(this.RESEND_OTP)[this.PARAMS][FccGlobalConstant.RENDERED] = false;
    } else if (this.reauthService.reauthenticationModeType === this.reauthService.NO_REAUTH) {
      this.form.get(this.OTP_MESSAGE)[this.PARAMS][this.RENDERED] = false;
    }
  }
  // CUSTOMIZATION ENDS //
}
