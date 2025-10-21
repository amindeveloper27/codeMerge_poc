import { AfterViewChecked, AfterViewInit, ChangeDetectorRef, Component, ElementRef, inject, OnInit, Renderer2 } from '@angular/core';
import { Router, ActivatedRoute } from '@angular/router';
import { TranslateService } from '@ngx-translate/core';
import { AttachmentDetailsService, CashCommonDataService, CodeDataService, CommonService, CurrencyConverterPipe, CustomCommasInCurrenciesPipe, DashboardService, DropDownAPIService, EventEmitterService, FccBusinessConstantsService, FccConstants, FccGlobalConstant, FccGlobalConstantService, FccTaskService, FilelistService, FormControlService, FormModelService, HOST_COMPONENT, LeftSectionService, MultiBankService, PhrasesService, PrevNextService, ProductMappingService, ProductStateService, ResolverService, SaveDraftService, SearchLayoutService, SessionValidateService, TdCstdGeneralDetailsComponent, TdCstdProductService, TransactionDetailService, UtilityService } from 'fccui';
import { DialogService, DynamicDialogRef, ConfirmationService } from 'primeng';
import { ClientCommonService } from 'src/app/client/common/services/client-common.service';

@Component({
  selector: 'app-client-td-cstd-general-details',
  templateUrl: './client-td-cstd-general-details.component.html',
  styleUrls: ['./client-td-cstd-general-details.component.scss'],
  providers: [{ provide: HOST_COMPONENT, useExisting: ClientTdCstdGeneralDetailsComponent }]

})
export class ClientTdCstdGeneralDetailsComponent extends TdCstdGeneralDetailsComponent implements OnInit, AfterViewInit, AfterViewChecked {

  DEBIT_ACCOUNT = 'debitAccount';
  AVAILABLE_BALANCE = 'availableBalance';
  TRANSFER_FROM_DESC = 'transferFromActDesc';
  DEPOSIT_TYPE = 'depositType';
  CURRENCY = 'currency';
  VALUE_DATE = 'valueDate';
  MATURITY_DATE = 'maturitydate';

  constructor(
    protected commonService: CommonService,
    protected leftSectionService: LeftSectionService,
    protected router: Router,
    protected translateService: TranslateService,
    protected translationService: TranslateService,
    protected prevNextService: PrevNextService,
    public renderer: Renderer2,
    public el: ElementRef,
    protected utilityService: UtilityService,
    protected saveDraftService: SaveDraftService,
    protected searchLayoutService: SearchLayoutService,
    protected formModelService: FormModelService,
    protected formControlService: FormControlService,
    protected stateService: ProductStateService,
    protected route: ActivatedRoute,
    protected eventEmitterService: EventEmitterService,
    protected transactionDetailService: TransactionDetailService,
    protected dialogService: DialogService,
    public fccGlobalConstantService: FccGlobalConstantService,
    protected productMappingService: ProductMappingService,
    protected fileList: FilelistService,
    protected dialogRef: DynamicDialogRef,
    protected confirmationService: ConfirmationService,
    protected customCommasInCurrenciesPipe: CustomCommasInCurrenciesPipe,
    protected resolverService: ResolverService,
    protected fileListSvc: FilelistService,
    protected currencyConverterPipe: CurrencyConverterPipe,
    protected tdCstdProductService: TdCstdProductService,
    protected multiBankService: MultiBankService,
    protected dropdownAPIService: DropDownAPIService,
    protected taskService: FccTaskService,
    protected attachmentDetailsService: AttachmentDetailsService,
    protected dashboardService: DashboardService,
    protected codeDataService: CodeDataService,
    public phrasesService: PhrasesService,
    protected cashCommonDataService: CashCommonDataService,
    protected sessionValidation: SessionValidateService,
    protected cdr: ChangeDetectorRef,
    protected clientCommonService: ClientCommonService,
  ) {
    super(
      commonService,
      leftSectionService,
      router,
      translateService,
      translationService,
      prevNextService,
      renderer,
      el,
      utilityService,
      saveDraftService,
      searchLayoutService,
      formModelService,
      formControlService,
      stateService,
      route,
      eventEmitterService,
      transactionDetailService,
      dialogService,
      fccGlobalConstantService,
      productMappingService,
      fileList,
      dialogRef,
      confirmationService,
      customCommasInCurrenciesPipe,
      resolverService,
      fileListSvc,
      currencyConverterPipe,
      tdCstdProductService,
      multiBankService,
      dropdownAPIService,
      taskService,
      attachmentDetailsService,
      dashboardService,
      codeDataService,
      phrasesService,
      cashCommonDataService,
      sessionValidation,
      cdr
    )
  }
  validateCustomTenor() {
    super.validateCustomTenor();
    this.form.get(FccGlobalConstant.TENOR_PERIOD)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;

  }
  checkConfigForCustomTenor() {
    super.checkConfigForCustomTenor();
    this.commonService.getBankDetails().subscribe(
      bankRes => {
        this.bankName = bankRes.shortName;
        this.commonService.getParameterConfiguredValues(this.bankName,
          FccGlobalConstant.PARAMETER_P708).subscribe(responseData => {
            if (responseData && responseData.paramDataList && responseData.paramDataList.length) {
              this.isCustomTenorApplicable = responseData.paramDataList[0].data_1;
              this.customTenorMonthVal = responseData.paramDataList[0].data_2;
              this.customTenorYearVal = responseData.paramDataList[0].data_3;
              this.customTenoreMinDays = responseData.paramDataList[0].data_4;
              this.customTenoreMaxDays = responseData.paramDataList[0].data_5;
              this.customTenorMaxYears = responseData.paramDataList[0].data_6;
              this.maxMonths = this.customTenorMaxYears * 12;
              this.maxDays = responseData.paramDataList[0].data_5;
              this.setCustomTenorValues();
              this.validateCustomTenor();
              if (this.isCustomTenorApplicable === FccGlobalConstant.CODE_Y) {
                this.form.get(FccConstants.CUSTOM_TENOR)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
                this.form.get(FccGlobalConstant.NUM_OF_DAYS)[FccGlobalConstant.PARAMS].warning =
                  `${this.translationService.instant('minSizeForCustomTenor')}` +
                  this.customTenoreMinDays + `${this.translationService.instant('days')}`;
              } else {
                this.form.get(FccConstants.CUSTOM_TENOR)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
              }
            }
            if (this.mode === FccGlobalConstant.DRAFT_OPTION) {
              setTimeout(() => {
                this.checkNoOfDaysValidation();
              }, 0);
            }
          });
      });
  }
  initializeFormGroup(): void {
    super.initializeFormGroup();
    if (this.form?.get(this.VALUE_DATE)) {
      const currentDate = new Date();
      this.form.get(this.VALUE_DATE).setValue(currentDate);
    }
    if (this.form?.get(this.MATURITY_DATE)) {
      this.form.get(this.MATURITY_DATE).disable();
    }
    this.form.get(FccGlobalConstant.TENOR_PERIOD)[this.params][FccGlobalConstant.REQUIRED] = false;
  }

  onClickDebitAccount(event) {
    super.onClickDebitAccount(event);

    this.form.get(this.CURRENCY).setValue('');
    this.form.get(this.DEPOSIT_TYPE).setValue('');

    const value = this.form.get(this.DEBIT_ACCOUNT).value;
    if (value?.id && this.form.get(this.AVAILABLE_BALANCE)) {
      this.clientCommonService.getAccountStatementBalance(value.id).subscribe(res => {
        if (res?.availableBalance) {
          const iso = this.form.get(this.DEBIT_ACCOUNT).value?.currency;
          if (iso) {
            let availableBalance = res.availableBalance;
            availableBalance = this.commonService.removeAmountFormatting(availableBalance);
            let valueupdated = this.commonService.currencyReplace(availableBalance);
            valueupdated = this.currencyConverterPipe.transformation(valueupdated.toString(), iso);
            this.form.get(this.AVAILABLE_BALANCE).setValue(valueupdated);
          } else {
            this.form.get(this.AVAILABLE_BALANCE).setValue(res.availableBalance);
          }
        } else {
          this.form.get(this.AVAILABLE_BALANCE).setValue(null);
        }
      })
    }

    /* Transfer From Account Description below */
    this.form.get(this.TRANSFER_FROM_DESC).setValue(value?.type ?? "");
  }

  onClickDepositType(event: any) {
    super.onClickDepositType(event);
    this.setCurrencyValue();
    this.calcTDMaturityDate()
  }

  onBlurValueDate() {
    super.onBlurValueDate();
    this.calcTDMaturityDate()
  }

  onClickValueDate(event) {
    super.onClickValueDate(event);
    this.calcTDMaturityDate()
  }

  setCurrencyValue() {
    const debitAccountCurrency = this.form.get(this.DEBIT_ACCOUNT).value?.currency;
    const currencyOptions = this.form.get(this.CURRENCY)['options'];
    if (debitAccountCurrency && currencyOptions?.length) {
      const currencyValue = currencyOptions.find(x => x.label === debitAccountCurrency);
      this.form.get(this.CURRENCY).setValue(currencyValue.value);
    }
  }

  calcTDMaturityDate() {
    let tdtype = this.form.get(this.DEPOSIT_TYPE)?.value?.value;
    let valuedateval = new Date(this.form.get(this.VALUE_DATE).value); // Ensure it's a Date object
    let interval = "";
    let tenorDays;
    let maturityDate;

    if (tdtype && valuedateval) {
      switch (tdtype) {
        case "TD_201": tenorDays = 1; interval = "week"; break;
        case "TD_204": tenorDays = 1; interval = "month"; break;
        case "TD_205": tenorDays = 2; interval = "month"; break;
        case "TD_206": tenorDays = 3; interval = "month"; break;
        case "TD_207": tenorDays = 6; interval = "month"; break;
        case "TD_208": tenorDays = 9; interval = "month"; break;
        case "TD_209": tenorDays = 1; interval = "year"; break;
        case "TD_739": tenorDays = 3; interval = "year"; break;
        case "TD_759": tenorDays = 5; interval = "year"; break;
        case "TD_915": tenorDays = 18; interval = "month"; break;
        default: tenorDays = 0; interval = "day"; break;
      }

      // Calculate maturity date using native JS
      maturityDate = new Date(valuedateval); // Clone the date

      switch (interval) {
        case "week":
          maturityDate.setDate(maturityDate.getDate() + tenorDays * 7);
          break;
        case "month":
          maturityDate.setMonth(maturityDate.getMonth() + tenorDays);
          break;
        case "year":
          maturityDate.setFullYear(maturityDate.getFullYear() + tenorDays);
          break;
        default:
          maturityDate.setDate(maturityDate.getDate() + tenorDays);
          break;
      }

      // Set the maturityDate in the form
      this.form.get(this.MATURITY_DATE).setValue(maturityDate);
    }
  }

}
