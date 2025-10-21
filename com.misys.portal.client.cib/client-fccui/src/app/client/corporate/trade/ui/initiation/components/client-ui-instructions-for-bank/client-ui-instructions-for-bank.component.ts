import { Component, OnInit } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { AmendCommonService, CommonService, CorporateCommonService, CurrencyConverterPipe, CustomCommasInCurrenciesPipe, EventEmitterService, FccGlobalConstantService, FilelistService, PhrasesService, ProductStateService, ResolverService, SearchLayoutService, TradeCommonDataService, UiInstructionsForBankComponent, UiProductService, UiService, UtilityService } from 'fccui';
import { ConfirmationService, DynamicDialogRef } from 'primeng';

@Component({
  selector: 'app-client-ui-instructions-for-bank',
  templateUrl: '../../../../../../base/model/form.render.html'
  // styleUrls: ['./client-ui-instructions-for-bank.component.scss']
})
export class ClientUiInstructionsForBankComponent extends UiInstructionsForBankComponent implements OnInit {
constructor(protected translateService: TranslateService, protected eventEmitterService: EventEmitterService,
    protected productStateService: ProductStateService, protected commonService: CommonService,
    protected corporateCommonService: CorporateCommonService, protected phrasesService: PhrasesService,
    protected tradeCommonDataService: TradeCommonDataService, protected confirmationService: ConfirmationService,
    protected customCommasInCurrenciesPipe: CustomCommasInCurrenciesPipe, protected searchLayoutService: SearchLayoutService,
    protected utilityService: UtilityService, protected resolverService: ResolverService,
    protected fileArray: FilelistService, protected dialogRef: DynamicDialogRef,
    protected amendCommonService: AmendCommonService, protected uiService: UiService,
    protected currencyConverterPipe: CurrencyConverterPipe, protected uiProductService: UiProductService,
    protected fccGlobalConstantService: FccGlobalConstantService) {
    super(translateService,eventEmitterService,
      productStateService, commonService,
      corporateCommonService, phrasesService,
      tradeCommonDataService, confirmationService,
      customCommasInCurrenciesPipe, searchLayoutService,
      utilityService, resolverService,
      fileArray, dialogRef,
      amendCommonService, uiService,
      currencyConverterPipe, uiProductService,
      fccGlobalConstantService);
}
 ngOnInit(): void {
    let draweeEntity = this.stateService.getSectionData('uiApplicantBeneficiaryDetails').get('applicantEntity');
    this.entityName = draweeEntity?.value?.shortName;
    super.ngOnInit();
  }
}
