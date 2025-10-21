import { Component, ElementRef, OnDestroy, OnInit } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { CodeDataService, CommonService, CorporateCommonService, CurrencyConverterPipe, CustomCommasInCurrenciesPipe, DashboardService, DropDownAPIService, EventEmitterService, FccGlobalConstant, FccGlobalConstantService, FccTaskService, FileHandlingService, FilelistService, FormModelService, HOST_COMPONENT, MultiBankService, PhrasesService, ProductMappingService, ProductStateService, ResolverService, SearchLayoutService, SeUploadGeneralDetailsComponent, SeUploadProductService, TransactionDetailService, UtilityService } from 'fccui';
import { DialogService, ConfirmationService, DynamicDialogRef } from 'primeng';

@Component({
  selector: 'app-client-se-upload-general-details',
  templateUrl: './client-se-upload-general-details.component.html',
  styleUrls: ['./client-se-upload-general-details.component.scss'],
  providers: [{ provide: HOST_COMPONENT, useExisting: ClientSeUploadGeneralDetailsComponent }]

})
export class ClientSeUploadGeneralDetailsComponent extends SeUploadGeneralDetailsComponent implements OnInit, OnDestroy {
  constructor(
    protected commonService: CommonService,
    protected stateService: ProductStateService,
    protected eventEmitterService: EventEmitterService,
    protected translateService: TranslateService,
    public uploadFile: FilelistService,
    protected phrasesService: PhrasesService,
    public fccGlobalConstantService: FccGlobalConstantService,
    protected elementRef: ElementRef,
    protected searchLayoutService: SearchLayoutService,
    protected transactionDetailService: TransactionDetailService,
    protected formModelService: FormModelService,
    protected dialogService: DialogService,
    protected productMappingService: ProductMappingService,
    protected resolverService: ResolverService,
    protected confirmationService: ConfirmationService,
    protected customCommasInCurrenciesPipe: CustomCommasInCurrenciesPipe,
    protected utilityService: UtilityService,
    protected dialogRef: DynamicDialogRef,
    protected currencyConverterPipe: CurrencyConverterPipe,
    protected seUploadProductService: SeUploadProductService,
    protected fileHandlingService: FileHandlingService,
    protected multiBankService: MultiBankService,
    protected dropdownAPIService: DropDownAPIService,
    protected taskService: FccTaskService,
    protected corporateCommonService: CorporateCommonService,
    protected dashboardService: DashboardService,
    protected codeDataService: CodeDataService) {
    super(

      commonService,
      stateService,
      eventEmitterService,
      translateService,
      uploadFile,
      phrasesService,
      fccGlobalConstantService,
      elementRef,
      searchLayoutService,
      transactionDetailService,
      formModelService,
      dialogService,
      productMappingService,
      resolverService,
      confirmationService,
      customCommasInCurrenciesPipe,
      utilityService,
      dialogRef,
      currencyConverterPipe,
      seUploadProductService,
      fileHandlingService,
      multiBankService,
      dropdownAPIService,
      taskService,
      corporateCommonService,
      dashboardService,
      codeDataService
    );
  }
  // ngOnInit(): void {
  //   super.ngOnInit()
  // }
  // getFileTypeList() {
  //   const key1 = this.form.get(FccGlobalConstant.SE_BANK_NAME_LIST)?.value;
  //   this.patchFieldParameters(this.form.get(FccGlobalConstant.FILE_TYPE), { options: [] });
  //   this.transactionSubscription.push(this.commonService
  //     .getParameterConfiguredValues(key1,FccGlobalConstant.PARAMETER_P651)
  //     .subscribe((response) => {
  //       if (response && response.paramDataList) {
  //         this.fileType = [];
  //         response.paramDataList.forEach((element) => {
  //           const translatedFileTypeVal = `${this.translateService.instant(element.data_1)}`;
  //           const file: { label: string; value: any; req: any } = {
  //             label: translatedFileTypeVal,
  //             value: element.data_1,
  //             req: element.data_4,
  //           };
  //           this.fileType.push(file);
  //         });
  //         this.patchFieldParameters(this.form.get(FccGlobalConstant.FILE_TYPE), { options: this.fileType });
  //         this.form.updateValueAndValidity();
  //         this.onClickFileType();
  //       }
  //     }));
  // }
}
