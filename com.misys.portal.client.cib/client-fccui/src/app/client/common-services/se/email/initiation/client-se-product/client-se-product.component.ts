import { Component, OnInit } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { CommonService, CurrencyConverterPipe, CustomCommasInCurrenciesPipe, EventEmitterService, FccGlobalConstant, FilelistService, HOST_COMPONENT, ProductStateService, ResolverService, SearchLayoutService, SeProductService, TransactionComponent, UtilityService } from 'fccui';
import { ConfirmationService, DynamicDialogRef } from 'primeng';
import { ClientSeProductService } from '../../services/client-se-product.service';


@Component({
  selector: 'app-client-se-product',
  templateUrl: './client-se-product.component.html',
  styleUrls: ['./client-se-product.component.scss'],
    providers: [{ provide: HOST_COMPONENT, useExisting: ClientSeProductComponent }]
  
})
export class ClientSeProductComponent extends TransactionComponent implements OnInit {
  form = this[FccGlobalConstant.FORM];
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
    protected seProductService: SeProductService,
    protected ClientSeProductService: ClientSeProductService) {
    super(translateService, confirmationService, customCommasInCurrenciesPipe, searchLayoutService,
      commonService, utilityService, resolverService, productStateService, fileArray, dialogRef, currencyConverterPipe);
  }

  ngOnInit(): void {

    if (this.eventEmitterService.subsVar === undefined) {
      this.eventEmitterService.subsVar = this.eventEmitterService.
        getSubmitEvent().subscribe(() => {
          this.beforeSubmitValidation();
        });
    }
  }

  beforeSaveValidation(): boolean {
    return this.seProductService.beforeSaveValidation();
  }

  beforeSubmitValidation(): boolean {
    return this.ClientSeProductService.beforeSubmitValidation();
  }

}
