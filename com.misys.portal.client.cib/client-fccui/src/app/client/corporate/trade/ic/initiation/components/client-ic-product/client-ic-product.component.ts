import { Component, OnInit } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { CommonService, CurrencyConverterPipe, CustomCommasInCurrenciesPipe, EventEmitterService, FccGlobalConstant, FileHandlingService, FilelistService, HOST_COMPONENT, IcProductComponent, IcProductService, ProductStateService, ResolverService, SearchLayoutService, StructuredAddressService, TransactionComponent, UtilityService } from 'fccui';
import { ConfirmationService, DynamicDialogRef, DialogService } from 'primeng';

@Component({
  selector: 'app-client-ic-product',
  templateUrl: './client-ic-product.component.html',
  styleUrls: ['./client-ic-product.component.scss'],
  providers: [{ provide: HOST_COMPONENT, useExisting: ClientIcProductComponent }]
})
export class ClientIcProductComponent extends TransactionComponent implements OnInit{

   constructor(protected eventEmitterService: EventEmitterService,
              protected productStateService: ProductStateService,
              protected commonService: CommonService,
              protected translateService: TranslateService,
              protected confirmationService: ConfirmationService,
              protected customCommasInCurrenciesPipe: CustomCommasInCurrenciesPipe,
              protected searchLayoutService: SearchLayoutService,
              protected utilityService: UtilityService,
              protected resolverService: ResolverService,
              protected fileArray: FilelistService,
              protected dialogRef: DynamicDialogRef,
              protected currencyConverterPipe: CurrencyConverterPipe,
              protected icProductService: IcProductService) {
    super(translateService, confirmationService, customCommasInCurrenciesPipe, searchLayoutService,
      commonService, utilityService, resolverService, productStateService, fileArray, dialogRef, currencyConverterPipe);
}

  ngOnInit(): void {
  if (this.eventEmitterService.subsVar === undefined) {
    this.eventEmitterService.subsVar = this.eventEmitterService.
    getSubmitEvent().subscribe((data) => {
      this.beforeSubmitValidation();
    });
  }
}

beforeSaveValidation(): boolean {
  return true;
}

beforeSubmitValidation(): boolean {

  const isValid = this.validate();
  this.eventEmitterService.subFlag.next(isValid);
  return true;
}

validate() {
  let isValid = false;
  const sectionForm = this.productStateService.getSectionData('icgeneralDetails', FccGlobalConstant.PRODUCT_IC);
  // Do Business Validation
  if (sectionForm) {
    isValid = true;
  }
  return isValid;
  }
}
