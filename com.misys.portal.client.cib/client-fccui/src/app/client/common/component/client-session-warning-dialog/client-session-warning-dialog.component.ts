import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { TranslateService } from '@ngx-translate/core';
import { CheckTimeoutService, CommonService, SessionValidateService, LogoutService, FccGlobalConstantService, ResponseService, FCCBase, SessionWarningDialogComponent, FccGlobalConstant } from 'fccui';
import { DynamicDialogRef } from 'primeng';

@Component({
  selector: 'app-client-session-warning-dialog',
  templateUrl: './client-session-warning-dialog.component.html',
  styleUrls: ['./client-session-warning-dialog.component.scss']
})
export class ClientSessionWarningDialogComponent extends SessionWarningDialogComponent implements OnInit {
  constructor(
    protected translateService: TranslateService,
    public dialogRef: DynamicDialogRef,
    protected checkTimeoutService: CheckTimeoutService,
    protected router: Router,
    protected commonService: CommonService,
    protected sessionValidation: SessionValidateService,
    protected logoutService: LogoutService,
    protected fccGlobalConstantService: FccGlobalConstantService,
    protected responseService: ResponseService) {
    super(
      translateService, dialogRef, checkTimeoutService, router, commonService, sessionValidation, logoutService, fccGlobalConstantService, responseService
    );
  }

  ngOnInit(): void {
    super.ngOnInit();
  }


  async onClickIdleLogoutButton() {
    this.Config();
    let flag = true;
    this.logoutRequest.userData = this.userData;
    this.logoutRequest.requestData = null;
    this.logoutRequest.userData.company = null;
    this.logoutRequest.userData.username = null;
    this.logoutRequest.userData.userSelectedLanguage = null;
    await this.logoutService
      .logoutUser(
        this.fccGlobalConstantService.getLogoutUrl(),
        this.logoutRequest
      )
      .toPromise().then(data => {
        this.responseMessage = data.message;
        this.responseService.setResponseMessage(data.message);
        this.commonService.setOnDemandTimedLogout(true);
        localStorage.removeItem('language');
        localStorage.removeItem('langDir');
        localStorage.removeItem('form-dirty');
        localStorage.removeItem('formDestroy');
        localStorage.removeItem('checkAngularUrl');
        localStorage.removeItem('currentDashboard');
        localStorage.removeItem('dashboardName');
        localStorage.removeItem('isLanguagedChangedFlag');
        sessionStorage.removeItem('chatbot');
        sessionStorage.removeItem('dojoAngularSwitch');
        sessionStorage.removeItem('baseCurrency');
        sessionStorage.removeItem('logInCheck');
        sessionStorage.removeItem('login');
        sessionStorage.removeItem(FccGlobalConstant.idempotencyKey);
        this.commonService.clearCachedData();
        flag = false;
        // CUSTOMIZATION STARTS //

        //Direct redirection to URL

        if (data.objectData !== null && data.objectData.redirectURI !== null && data.objectData.redirectURI !== "") {

          let logoutSSOUrl = data.objectData.redirectURI;

          this.router.navigate([]).then(result => {

            window.open(logoutSSOUrl, '_self');

          });

        } else {

          this.router.navigate(['/logout']);

        }
        // CUSTOMIZATION END //
      });
    const logInCheck = await this.commonService.checkLoggedIn();
    if (!logInCheck && flag) {
      this.router.navigate(['/logout']);
    }
    this.dialogRef.close();
  }
}
