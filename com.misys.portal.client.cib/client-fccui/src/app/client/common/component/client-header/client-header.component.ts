import { Overlay } from '@angular/cdk/overlay';
import { DatePipe, Location } from '@angular/common';
import { Component, OnInit, Renderer2, ViewContainerRef } from '@angular/core';
import { DateAdapter } from '@angular/material/core';
import { Router, ActivatedRoute } from '@angular/router';
import { TranslateService } from '@ngx-translate/core';
import { CheckTimeoutService, CommonService, DashboardRoutingService, DashboardService, EventEmitterService, FccgenaiAssisstantService, FccGlobalConfiguration, FccGlobalConstant, FccGlobalConstantService, FccHelpService, FccTaskService, HeaderComponent, HideShowDeleteWidgetsService, LcReturnService, LogoutService, MenuService, ProductStateService, ResponseService, SessionValidateService, UtilityService } from 'fccui';
import { DialogService, TableService } from 'primeng';
import { ClientCommonService } from '../../services/client-common.service';
import { MatDialog } from '@angular/material/dialog';
import { ClientFccGlobalConstantService } from '../../services/client-fcc-global-constant.service';

@Component({
  selector: 'fcc-client-common-header',
  templateUrl: './client-header.component.html',
  styleUrls: ['./client-header.component.scss']
})
export class ClientHeaderComponent extends HeaderComponent implements OnInit {
  userFullName:string = '';
  lastLoginTime:string = '';
  lastLoginDuration:string=''
  unsucessfullLastLoginTime:string = '';
  unsucessfullLoginAttempts:number = 0;


  


  ngOnInit(): void {
    super.ngOnInit();
    this.getUserDetails();
  }

  loadSelectedLanguage(isTabopened:boolean){
    super.loadSelectedLanguage(isTabopened)
  }

  async getUserDetails(){
    
    await this.commonService.getUserDetailsAPI().toPromise().then(
      (res) => {
        console.log(res.body);
        this.userFullName = res.body['firstName']+"/"+res.body['lastName'];
        this.lastLoginTime = res.body[ClientFccGlobalConstantService.USER_LAST_LOGIN_DATE_TIME];
        this.unsucessfullLastLoginTime = res.body.additionalFields.find(field => field.name === ClientFccGlobalConstantService.UNSUCCESSFUL_LAST_LOGIN_TIME)?.value
        this.unsucessfullLoginAttempts = res.body.additionalFields.find(field => field.name === ClientFccGlobalConstantService.LOGIN_ATTEMPTS)?.value;
        this.unsucessfullLoginAttempts = this.unsucessfullLoginAttempts ? this.unsucessfullLoginAttempts : 0;
        this.lastLoginDuration=res.body.additionalFields.find(field => field.name === ClientFccGlobalConstantService.LAST_LOGIN_DURATION)?.value; 
      },
      (error) => {
        console.log(error.body);
      }
    );
  }

  getUserPreference() {
    this.commonService.checkHorizontalMenuPage().subscribe(response => {
      console.log(' Inside getUserPreference()');
      if (
        response.errorMessage &&
        response.errorMessage === 'SESSION_INVALID'
      ) {
        console.log(' response.errorMessage '+response.errorMessage);
        this.sessionValidation.IsSessionValid();
      } 
       else if(response.language && response.language !== "") {
       console.log('response.language '+response.language);
        if(!localStorage.getItem('language')) {
               console.log('Set User language to local storage ');
          localStorage.setItem('language', response.language);
          let selectedLanguage = {name: this.commonService.checKlanguage(response.language), code: response.language};
          this.commonService.setSwitchOnLanguage(selectedLanguage);
          this.dateAdapter.setLocale(this.commonService.getLocale(response.language));
        }
      }
    });
  }


  logout() {
    window[FccGlobalConstant.firstLogin] = false;
    this.logoutService
      .logoutUser(
        this.fccGlobalConstantService.getLogoutUrl(),
        this.logoutRequest
      )
      .subscribe(data => {
        if (data.response === 'success') {
          const dontShowRouter = 'dontShowRouter';
          this.responseMessage = data.message;
          this.responseService.setResponseMessage(data.message);
          this.commonService.setOnDemandTimedLogout(true);
          this.commonService.dashboardOptionsSubject.next(null);
          sessionStorage.removeItem('chatbot');
          this.commonService.clearCachedData();
          if (this.overlayRef !== undefined) {
            this.overlayRef.dispose();
          }
          sessionStorage.removeItem('dojoAngularSwitch');
          sessionStorage.removeItem(FccGlobalConstant.idempotencyKey);
          let logoutDojoUrl = '';
          logoutDojoUrl = this.fccGlobalConstantService.contextPath;

          // CUSTOMIZE START //

          //Direct redirection to URL
          if (data.objectData !== null && data.objectData.redirectURI !== null && data.objectData.redirectURI !== "") {
            logoutDojoUrl = data.objectData.redirectURI;
          } else {
            logoutDojoUrl = logoutDojoUrl + this.fccGlobalConstantService.servletName + '#/logout';
          }

          // CUSTOMIZE END //

          this.router.navigate([]).then(result => {
            window[dontShowRouter] = false;
            const dojoContentElement = document.querySelector('.colmask');
            if (dojoContentElement && dojoContentElement !== undefined) {
              (dojoContentElement as HTMLElement).style.display = 'none';
            }
            window.open(logoutDojoUrl, '_self');
          });
        } else if (data.response === 'failed') {
          localStorage.removeItem('language');
          localStorage.removeItem('langDir');
          localStorage.setItem('language', 'en');
          localStorage.setItem('langDir', 'ltr');
          sessionStorage.removeItem('chatbot');
          if (this.overlayRef !== undefined) {
            this.overlayRef.dispose();
          }
          sessionStorage.removeItem('dojoAngularSwitch');
          sessionStorage.removeItem(FccGlobalConstant.idempotencyKey);
          this.router.navigate(['']);
        }
      });
  }

}
