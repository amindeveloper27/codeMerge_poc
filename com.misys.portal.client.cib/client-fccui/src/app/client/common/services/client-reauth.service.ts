import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Router } from '@angular/router';
import { TranslateService } from '@ngx-translate/core';
import { AdminCommonService, CommonService, CorporateCommonService, CustomCommasInCurrenciesPipe, EncryptionService, EventEmitterService, FccGlobalConfiguration, FcmErrorHandlingService, LeftSectionService, PaymentBatchService, ProductStateService, ReauthService, UtilityService } from 'fccui';
import { DialogService, MessageService } from 'primeng';

@Injectable({
  providedIn: 'root'
})
export class ClientReauthService extends ReauthService {
  // CUSTOMIZE REAUTH SERVICE  //
  bulkApproveScreen = false;
  totalAmount = 0;

  constructor(protected dialogService: DialogService,
    protected translateService: TranslateService,
    protected utilityService: UtilityService,
    protected router: Router,
    protected corporateCommonService: CorporateCommonService,
    protected leftSectionService: LeftSectionService,
    protected customCommasInCurrenciesPipe: CustomCommasInCurrenciesPipe,
    protected http: HttpClient,
    protected fccGlobalConfiguration: FccGlobalConfiguration,
    protected commonService: CommonService,
    protected encryptionService: EncryptionService,
    protected messageService: MessageService,
    protected paymentService: PaymentBatchService,
    protected translate: TranslateService,
    protected adminCommonService: AdminCommonService,
    protected eventEmitterService: EventEmitterService,
    protected stateService: ProductStateService,
    protected fcmErrorHandling: FcmErrorHandlingService,
    protected adminService: AdminCommonService
  ) {
    super(
      dialogService,
      translateService,
      utilityService,
      router,
      corporateCommonService,
      leftSectionService,
      customCommasInCurrenciesPipe,
      http,
      fccGlobalConfiguration,
      commonService,
      encryptionService,
      messageService,
      paymentService,
      translate,
      adminCommonService,
      eventEmitterService,
      stateService,
      fcmErrorHandling,
      adminService
    )
  }


  handleReauthByReauthenticationModeType() {
    if (this.isReauthRequired()) {
      if (this.reauthenticationModeType.toUpperCase() === this.OTP) {
        /**
         * not all OTP requires to send the OTP(which cannot disable it in the backoffice/sdk)
         */
        this.openReAuthDialog();
      } else if (this.reauthenticationModeType.toUpperCase() === this.PASSWORD) {
        this.openReAuthDialog();
      }
    } else {
      this.handleSubmitTransaction();
    }
  }
  // CUSTOMIZE REAUTH SERVICE  //

}
