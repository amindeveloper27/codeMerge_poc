import { Injectable } from '@angular/core';
import { Router } from '@angular/router';
import { Idle } from '@ng-idle/core';
import { Keepalive } from '@ng-idle/keepalive';
import { TranslateService } from '@ngx-translate/core';
import { CheckTimeoutService, FccGlobalConstantService, LogoutService, ResponseService, SessionValidateService } from 'fccui';
import { DialogService } from 'primeng';
import { ClientCommonService } from './client-common.service';

@Injectable({
  providedIn: 'root'
})
export class ClientCheckTimeoutService extends CheckTimeoutService{

   constructor(protected idle: Idle,
    protected keepalive: Keepalive,
    protected translateService: TranslateService,
    protected dialogService: DialogService,
    protected sessionValidation: SessionValidateService,
    protected commonService: ClientCommonService,
    protected router: Router,
    protected responseService: ResponseService,
    protected logoutService: LogoutService,
    protected fccGlobalConstantService: FccGlobalConstantService ) {
      super(idle,keepalive,translateService,dialogService,sessionValidation,commonService,router
        ,responseService,logoutService,fccGlobalConstantService);
  }
}
