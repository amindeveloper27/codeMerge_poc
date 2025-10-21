import { FtPiProductService } from '../../services/ft-pi-product.service';
import { Component, EventEmitter, OnInit, Output, Input, Renderer2, AfterViewInit, OnDestroy } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { DatePipe } from '@angular/common';
import moment from 'moment';
import { TranslateService } from '@ngx-translate/core';
import { ConfirmationService, SelectItem } from 'primeng';
import { Subscription } from 'rxjs';
import { DialogService, DynamicDialogRef } from 'primeng/dynamicdialog';
import { CommonService } from '../../../../../../common/services/common.service';
import { SearchLayoutService } from '../../../../../../common/services/search-layout.service';
import { LeftSectionService } from '../../../../../common/services/leftSection.service';
import { ProductStateService } from '../../../../../trade/lc/common/services/product-state.service';

import { UtilityService } from '../../../../../trade/lc/initiation/services/utility.service';
import { HOST_COMPONENT } from '../../../../../../shared/FCCform/form/form-resolver/form-resolver.directive';
import { EventEmitterService } from '../../../../../../common/services/event-emitter-service';
import { FccGlobalConstantService } from '../../../../../../common/core/fcc-global-constant.service';
import { FilelistService } from '../../../../../trade/lc/initiation/services/filelist.service';
import { ResolverService } from '../../../../../../common/services/resolver.service';
import { CurrencyConverterPipe } from '../../../../../trade/lc/initiation/pipes/currency-converter.pipe';

import { CustomCommasInCurrenciesPipe } from '../../../../../trade/lc/initiation/pipes/custom-commas-in-currencies.pipe';
import { MultiBankService } from '../../../../../../common/services/multi-bank.service';
import { FccTaskService } from '../../../../../../common/services/fcc-task.service';
import { FtTptProductService } from '../../services/ft-tpt-product.service';
import { CashCommonDataService } from './../../../../services/cash-common-data.service';
import { HolidayCalendarService } from '../../../../../../common/services/holiday-calendar.service';
import { RecurringTransferService } from '../../services/recurring-transfer.service';
import { FtCashProductService } from '../../../../../cash/ft/cash-fund-transfer/services/ft-cash-product.service';
import { PhrasesService } from './../../../../../../common/services/phrases.service';
import { AttachmentDetailsService } from '../../../../../cash/common/attachment-details.service';
import { FCCFormGroup } from '../../../../../../base/model/fcc-control.model';
import { FccGlobalConstant } from '../../../../../../common/core/fcc-global-constants';
import { FccConstants } from '../../../../../../common/core/fcc-constants';
import { EnumMapping } from './../../../../../../base/model/enum-mapping';
import { Validators } from '@angular/forms';
import { StructuredAddressService } from '../../../../../common/services/structured-address.service';
import { ConfirmationDialogComponent } from '../../../../../../corporate/trade/lc/initiation/component/confirmation-dialog/confirmation-dialog.component';
import { ExchangeRateRequest } from '../../../../../../common/model/xch-rate-request';
import { CurrencyRequest } from '../../../../../../common/model/currency-request';
import { UserData } from '../../../../../../common/model/user-data';
import { CountryList } from '../../../../../../common/model/countryList';
import { SessionValidateService } from '../../../../../../common/services/session-validate-service';
import { DropDownAPIService } from '../../../../../../common/services/dropdownAPI.service';
import { FtMT103ProductService } from '../../services/ft-mt103-product.service';
import { CodeDataService } from '../../../../../../common/services/code-data.service';
import { CorporateCommonService } from '../../../../../../corporate/common/services/common.service';
import { MatIconModule } from '@angular/material/icon';
import { AccountLookupService } from './../../../../../../common/services/accounts-lookup.service';
import { FTCommonService } from '../../services/ft-common.service';
import { FormModelService } from '../../../../../../common/services/form-model.service';
import { CodeData } from '../../../../../../common/model/codeData';
import { PiddProductComponent } from '../pidd-product/pidd-product.component';
import { ListDefService } from '../../../../../../common/services/listdef.service';



@Component({
  selector: 'app-pidd-general-details',
  templateUrl: './pidd-general-details.component.html',
  styleUrls: ['./pidd-general-details.component.scss'],
  providers: [{ provide: HOST_COMPONENT, useExisting: PiddGeneralDetailsComponent }]
})
export class PiddGeneralDetailsComponent extends PiddProductComponent implements OnInit{
  @Output() messageToEmit = new EventEmitter<string>();
  form: FCCFormGroup;
  module = `${this.translateService.instant(FccConstants.FT_PIDD_GENERAL_DETAILS)}`;
  xchRequest: ExchangeRateRequest = new ExchangeRateRequest();
  curRequest: CurrencyRequest = new CurrencyRequest();
  country = [];
  currency: SelectItem[] = [];
  countryList: CountryList;
  contextPath: any;
  progressivebar: number;
  barLength: any;
  mode: any;
  tnxTypeCode: any;
  option: any;
  productCode: any;
  subProductCode: any;
  amountValidationConfig : any;
  templateKey: string;
  iso: any;
  beneIdValidationRegex: any;
  beneregex: any;
  codeData = new CodeData();
  refId: string;
  @Input()
  childComponentParams: any;
  childProductMode: boolean = false;
  templteId: any;
  public templateRenderFieldMap = new Map([
    ['templateName', true],
    ['templateDescription', true],
    ['createFrom', false],
    ['createFromOptions', false]
  ]);

  sectionName = FccConstants.FT_PIDD_GENERAL_DETAILS;
  isAttachmentVisible = false;
  attachmentFields = ['attachmentDetailsLabel','attachmentDetails','fileMaxLimits','fileExtnText','fileUploadDragDrop','browseButton'];
  beneficiaryAddrFields = ['ftBeneficiaryFirstAddress','ftBeneficiarySecondAddress','ftBeneficiaryThirdAddress'];
  swifCodeRegex: any;
  dateError: any;
  beneAct: any;
  category: any;
  ftCashResonse: Subscription;
  isCreateFrom = false;
  bankName: any;
  deliveryRes: any;
  dataArray: any[];
  private readonly VALUE = 'value';
  collectorNameMaxLength: any;
  collectorIdMaxLength: any;
  bankResponse: Subscription;
  bankDetails: any;
    beneNameLength: any;
 beneFields = ['ftBeneficiaryFirstAddress', 'ftBeneficiarySecondAddress', 'ftBeneficiaryThirdAddress', 'ftBeneficiaryFirstName',
      'ftBeneficiaryMiddleName', 'ftBeneficiaryLastName', 'ftBeneficiarycountry'
  ];


  constructor(protected commonService: CommonService, protected leftSectionService: LeftSectionService,
    protected holidayCalendarService: HolidayCalendarService, protected router: Router, protected translateService: TranslateService,
    protected utilityService: UtilityService, protected searchLayoutService: SearchLayoutService,
    protected stateService: ProductStateService, protected route: ActivatedRoute, protected eventEmitterService: EventEmitterService,
    protected dialogService: DialogService, protected translate: TranslateService,
    public fccGlobalConstantService: FccGlobalConstantService, protected fileList: FilelistService, protected dialogRef: DynamicDialogRef,
    protected confirmationService: ConfirmationService, protected customCommasInCurrenciesPipe: CustomCommasInCurrenciesPipe,
    protected resolverService: ResolverService, protected currencyConverterPipe: CurrencyConverterPipe,
    protected ftTptProductService: FtTptProductService, protected multiBankService: MultiBankService,
    protected attachmentDetailsService : AttachmentDetailsService, protected taskService: FccTaskService,
    protected cashCommonDataService: CashCommonDataService, protected recurringService: RecurringTransferService,
    public datepipe: DatePipe, protected cashFtService: FtCashProductService,
    protected renderer: Renderer2,protected listService: ListDefService, protected structuredAddressService: StructuredAddressService,
    protected phrasesService: PhrasesService, protected sessionValidation: SessionValidateService,
    protected dropdownAPIService: DropDownAPIService, protected ftMT103ProductService: FtMT103ProductService,
    protected codeDataService: CodeDataService, protected corporateCommonService: CorporateCommonService,
    protected accountsLookupService: AccountLookupService,
    protected ftCommonService:FTCommonService,protected formModelService: FormModelService,
    protected ftPIProductService: FtPiProductService) {
super(eventEmitterService, stateService, commonService, translateService, confirmationService, customCommasInCurrenciesPipe,
    searchLayoutService, utilityService, resolverService, fileList, dialogRef, currencyConverterPipe, ftTptProductService);
  }

  ngOnInit() {
    super.ngOnInit();
    this.commonService.setExchangeRateConfiguration(undefined);
    this.mode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.MODE);
    this.commonService.loadDefaultConfiguration().subscribe(response => {
      if (response) {
        this.beneregex = response.beneValidationAccNoRegex;
        this.beneIdValidationRegex = response.beneNameValidationRegex;
        this.isAttachmentVisible = response.isCashAttachmentVisible;
        this.ftMT103ProductService.swifCodeRegex = response.bigSwiftCode;
        this.swifCodeRegex = response.bigSwiftCode;
        this.beneNameLength = response.BeneficiaryNameLength;
      }
    });
    if (this.commonService.referenceId === undefined) {
      sessionStorage.removeItem(FccGlobalConstant.idempotencyKey);
    }
     this.route.queryParams.subscribe((data) => {
      if(data && data.refId) {
        this.refId = data.refId;
      }
    });
    this.corporateCommonService.getValues(this.fccGlobalConstantService.corporateBanks).subscribe(response => {
      if(response.status === 200) {
        this.bankDetails = response.body;
        if(this.refId) {
          if(this.form && this.form.value && this.form.value.ftRemittanceAmt && this.form.value.ftRemittanceCurCode &&
          this.form.value.Bank) {
            let amount;
            if(this.commonService.isnonEMptyString(this.form.get(FccGlobalConstant.FT_REM_AMT).value)){
              amount = this.form.get(FccGlobalConstant.FT_REM_AMT).value;
              amount = amount.replace(/,/g,'');
              amount = parseInt(amount).toString();
            }
            this.getCutoffTime(this.form.value.ftRemittanceCurCode.shortName,amount, this.form.value.Bank.shortName);
          }
        }
      }
    });
    this.holidayCalendarService.holidaysList.subscribe(
          data => {
            if(data) {
              if (!(this.form.get(FccGlobalConstant.FT_TRANSFER_DATE)?.status === FccConstants.STATUS_INVALID)) {
                this.holidayCalendarService.validateDate(this.form,FccGlobalConstant.FT_TRANSFER_DATE);
              }
              this.holidayCalendarService.holidaysList.next(false);
            }
          }
        );
    const sectionName = FccConstants.FT_PIDD_GENERAL_DETAILS;
        this.form = this.stateService.getSectionData(sectionName);
         if(this.childComponentParams && !this.childComponentParams.childtnxId) {
      this.form.reset();
      this.form.get('foreignExchangeRates').setValue('01');
      this.form.updateValueAndValidity();
    }
    this.initializeFormGroup();
    this.loadConfiguration();
    this.ftCommonService.collectorIdMaxLength = this.collectorIdMaxLength;
    this.ftCommonService.collectorNameMaxLength = this.collectorNameMaxLength;
    this.productCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT);
    this.subProductCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.SUB_PRODUCT_CODE);
    this.option = this.commonService.getQueryParametersFromKey(FccGlobalConstant.OPTION);
    this.templteId = this.commonService.getQueryParametersFromKey(FccGlobalConstant.TEMPLATE_ID);
    this.holidayCalendarService.option = this.option;
    this.onClickFtdeliveryModeOptions(this.form.get(FccConstants.FT_DELIVERY_MODE_OPTIONS));
    if(this.mode === FccGlobalConstant.DRAFT_OPTION){
        let applicantActPAB = this.form.get('ftBeneActPab').value;
        if (applicantActPAB === FccGlobalConstant.CODE_Y) {
          applicantActPAB = FccGlobalConstant.YES;
          this.form.get('ftBeneActPab').setValue(FccGlobalConstant.YES);
          this.ftPIProductService.handlePABStatus(this.form, applicantActPAB, this.form.get('ftBeneActPab').value);
        }}
    if(this.mode === FccGlobalConstant.DRAFT_OPTION){
        this.fetchBankHolidays();
        if (!(this.form.get(FccGlobalConstant.FT_TRANSFER_DATE).status === FccConstants.STATUS_INVALID)) {
          this.holidayCalendarService.validateDate(this.form,FccGlobalConstant.FT_TRANSFER_DATE);
        }
        this.form.updateValueAndValidity();
      }
      this.setBankBranchCodeValues();
       this.resolverService.templateChanges(this.option, this.mode,this.form, this.templteId,
      this.templateRenderFieldMap, new Map(), new Map());
      if(this.option === FccGlobalConstant.TEMPLATE) {
        this.ftPIProductService.configureTemplateFields(this.form);
      }
      if (this.mode === FccGlobalConstant.DRAFT_OPTION && this.form.get(FccGlobalConstant.FT_BENE_ACT_ID) &&
          this.form.get(FccGlobalConstant.FT_BENE_ACT_ID).value) {
            if(this.form.get(FccGlobalConstant.FT_REM_CURCODE).value){
             this.checkAmountValidation(this.form.get(FccGlobalConstant.FT_REM_CURCODE).value.currencyCode,
              this.form.get(FccGlobalConstant.FT_BENE_ACT_ID).value);
          }
          this.validateMaxAmount();
      }
      if (this.option !== FccGlobalConstant.TEMPLATE && this.form.get(FccConstants.BANK_BRANCH_CODE_NAME) &&
             this.form.get(FccConstants.BANK_BRANCH_CODE_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] === true) {
            this.validateBranchCode();
          }
      this.ftPIProductService.sanitizeBankBranchCode(this.form);
      if (!this.childProductMode && this.mode === FccGlobalConstant.DRAFT_OPTION) {
        const attachmentDetails = this.form.get('attachmentDetailsButton');
        const attachments = this.form.get('attachments')?.value || [];
        if (attachments.length > 0) {
          attachmentDetails[this.params][FccGlobalConstant.RENDERED] = false;
           if (this.isAttachmentVisible) {
             this.onClickAttachmentDetailsButton();
          }
       }}
       if (this.option === FccGlobalConstant.TEMPLATE && this.form.get(FccConstants.BANK_BRANCH_CODE_NAME)){
        this.form.get(FccConstants.BANK_BRANCH_CODE_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = false;
       }
  }

  initializeFormGroup() {
      this.mode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.MODE);
      this.xchRequest.userData = new UserData();
      this.xchRequest.userData.userSelectedLanguage = FccGlobalConstant.LANGUAGE_EN;
      this.curRequest.userData = this.xchRequest.userData;
      this.getCurrencyDetail();
      if(this.mode !== FccGlobalConstant.VIEW){
        this.form = this.cashCommonDataService.loadEntity(this.form, FccGlobalConstant.FT_ENTITY, FccGlobalConstant.FT_BANK);
        if(!this.childProductMode) {
              this.form = this.cashCommonDataService.loadBankList(this.form, FccGlobalConstant.FT_BANK, FccGlobalConstant.FT_ENTITY);
            }
      }
      this.form.get('ftType').setValue(FccGlobalConstant.PI_TYPE_CODE);
       if(this.commonService.isnonEMptyString(this.form.get('ftBeneWarning').value)){
              this.form.get('ftBeneWarning')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
              this.form.get('ftBeneWarning')[FccGlobalConstant.PARAMS]['message'] =
              this.translateService.instant(FccGlobalConstant.BENE_WARNING);
              if(this.mode === 'INITIATE' || this.mode === 'DRAFT'){
                this.form.get('ftBeneficiaryName').setValue(null);
                this.form.get(FccGlobalConstant.FT_BENE_NAME)['params']['shortDescription']
                = null;
                this.form.get('ftBeneficiaryAccount').setValue(null);
                this.form.get('ftBeneficiaryCurCode').setValue(null);
                this.form.get('ftBeneActPab').setValue(null);
                this.form.get('ftBeneficiaryCurCode').markAsUntouched();
              }
            }
           this.mode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.MODE);
          if (this.mode === FccGlobalConstant.DRAFT_OPTION) {
            this.dateError = this.form.get(FccGlobalConstant.FT_TRANSFER_DATE)?.errors;
            }
        const childComponentMode = this.childComponentParams?.[FccGlobalConstant.MODE];
          if (childComponentMode === FccGlobalConstant.DRAFT_OPTION) {
           this.commonService.valueChangeHandler(this.form);
            }

        this.resetFormFieldValidators(this.recurringFields);
        if(this.childComponentParams && this.childComponentParams.status &&
          (this.childComponentParams.status == this.translateService.instant('N004_07'))) {
          this.form.get('ftBeneWarning')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
          this.form.get('ftBeneWarning')[FccGlobalConstant.PARAMS]['message'] =
          this.translateService.instant(FccGlobalConstant.BENE_WARNING);
          this.form.get(FccGlobalConstant.FT_BENE_NAME)['params']['shortDescription'] = '';
          this.form.get(FccGlobalConstant.FT_BENE_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.STYLECLASS] = '';
          this.resetBeneFields(this.beneFields);
        }

        if (this.commonService.getQueryParametersFromKey(FccGlobalConstant.OPTION) === 'TEMPLATE') {
          this.form.get(FccGlobalConstant.TEMPLATE_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          this.form.get(FccGlobalConstant.TEMPLATE_DESC)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        }
this.form.addFCCValidators(
              'ftBeneficiaryFirstName',
              Validators.pattern(this.beneIdValidationRegex),
              0
            );
            this.form.addFCCValidators(
              'ftBeneficiaryFirstName',
              Validators.maxLength(this.beneNameLength),
              0
            );
       this.getCountryDetail();
      this.commonService.resetCurrency.subscribe(data => {
      if (data && data.reset) {
        if (this.currency && this.currency.length < 180 &&
          (this.form.get(FccGlobalConstant.FT_REM_CURCODE)[FccGlobalConstant.PARAMS][FccGlobalConstant.OPTIONS]?.length === 0 ||
          data.requestType === FccGlobalConstant.FT_TRANSFER_FROM)) {
          this.patchFieldParameters(this.form.get(FccGlobalConstant.FT_REM_CURCODE), { options: this.currency });
        } else {
          this.getCurrencyDetail();
        }
        this.commonService.resetCurrency.next({ reset: false, requestType: '' });
      }
    });

      this.ftCommonService.getDeliveryOptions(FccGlobalConstant.FT_DEL_MODE_OPTIONS, this.form);

      //   if (this.option !== FccGlobalConstant.TEMPLATE) {
      //     this.setMandatoryField(this.form, ftBeneficiaryFirstAddress, true);
      //   }
      // }


      // this.form.get(FccConstants.FT_TRANSFER_DATE)[this.params][FccGlobalConstant.LABEL]
          // = this.translateService.instant('processingDate');
       this.ValidateTransferDateBackDatedError();
      this.form.updateValueAndValidity();
     this.cashCommonDataService.editModeDataPopulate(this.form, this.showRemoveActionForDraftMode, this.childProductMode);
      window.scroll(0,0);
    }

    onClickFtEntity(event: any) {
    if (event?.value) {
      this.form.get(FccGlobalConstant.FT_BANK).setValue(null);
      this.form.get(FccGlobalConstant.FT_ENTITY).setValue(event.value);
      this.form.get(FccGlobalConstant.FT_ENTITY_NAME).setValue(event?.value?.name);
      this.form.get(FccGlobalConstant.FT_BANK)[FccGlobalConstant.PARAMS][FccGlobalConstant.DISABLED] = false;
      this.form = this.cashCommonDataService.loadBankList(this.form, FccGlobalConstant.FT_BANK, FccGlobalConstant.FT_ENTITY, false);
      this.form.updateValueAndValidity();
      this.taskService.setTaskEntity(event.value);
      this.fetchBankHolidays();
    }
  }

  resetBeneFields(fields : string[]){
      fields.forEach(field => {
        this.form.get(field)[this.params]['required'] = true;
        this.form.get(field).setValue(null);
        this.form.get(field)[FccGlobalConstant.PARAMS][FccGlobalConstant.DISABLED]= false;
        this.form.get(field)[FccGlobalConstant.PARAMS].readonly = false;
        // this.form.get(field).clearValidators();
        this.form.get(field).updateValueAndValidity();
      });
    }

  onClickBank(event: any) {
    if (event?.value) {
      this.form.get(FccGlobalConstant.FT_BANK).setValue(event.value);
    }
    this.form.get(FccGlobalConstant.FT_BANK).updateValueAndValidity();
    this.fetchBankHolidays();
  }

  fetchBankHolidays(){
    if(!this.childProductMode){
      let currCode = null, bankAbbvName = null;

      if(this.form.get(FccGlobalConstant.FT_REM_CURCODE) &&
      this.form.get(FccGlobalConstant.FT_REM_CURCODE).value &&
      this.commonService.isnonEMptyString(this.form.get(FccGlobalConstant.FT_REM_CURCODE).value.label)){
        currCode = this.form.get(FccGlobalConstant.FT_REM_CURCODE).value.label;
      }

      if(this.commonService.isnonEMptyString(this.form.get(FccGlobalConstant.FT_ENTITY).value.label)){
        bankAbbvName = this.form.get(FccGlobalConstant.FT_BANK).value?.label;
      }
      this.holidayCalendarService.prepareHolidayList(this.productCode, this.subProductCode,currCode,null,bankAbbvName);
      this.setHolidayList(FccGlobalConstant.FT_TRANSFER_DATE);
      this.form.get(FccGlobalConstant.FT_TRANSFER_DATE).updateValueAndValidity();
    }
  }

  setHolidayList(element: string) {
    const today = new Date();
    if(this.form.get(element)) {
      this.form.get(element)[FccGlobalConstant.PARAMS]['holidayList']
      = this.holidayCalendarService.holidayList;
      this.form.get(element)[FccGlobalConstant.PARAMS]['holidayTitleList']
      = this.holidayCalendarService.dateTooltipList;
      if(this.commonService.isNonEmptyValue(this.holidayCalendarService.timeperiod)) {
      this.form.get(element)[FccGlobalConstant.PARAMS]['maxDate']
      = new Date(new Date().setDate(today.getDate() + Number(this.holidayCalendarService.timeperiod)));
      }
    }
  }

    getCurrencyDetail() {
   const mode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.MODE);
        if (this.form.get('ftRemittanceCurCode')[FccGlobalConstant.OPTIONS] &&
        this.form.get('ftRemittanceCurCode')[FccGlobalConstant.OPTIONS].length === 0
            && this.currency?.length === 0) {
          this.commonService.userCurrencies(this.curRequest).subscribe(
            response => {
              if (response.errorMessage && response.errorMessage === 'SESSION_INVALID') {
                this.sessionValidation.IsSessionValid();
              } else {
                response.items.forEach(
                  value => {
                    const ccy: { label: string, value: any } = {
                      label: value.isoCode,
                      value: {
                        label: value.isoCode,
                        iso: `${value.isoCode} - ${this.toTitleCase(value.name)}`,
                        country: value.principalCountryCode,
                        currencyCode: value.isoCode,
                        shortName: value.isoCode,
                        name: value.name
                      }
                    };
                    this.currency.push(ccy);
                  });
                  this.commonService.setCurrencyDetails(this.currency);
                  if (this.form.get('ftRemittanceCurCode')[FccGlobalConstant.OPTIONS].length === 0) {
                    this.patchFieldParameters(this.form.get('ftRemittanceCurCode'), { options: this.currency });
                    this.patchFieldParameters(this.form.get('ftRemittanceCurCode'), { options: this.currency });
                  }
              }
              if (this.form.get('ftRemittanceCurCode').value !== FccGlobalConstant.EMPTY_STRING) {
                const valObj = this.dropdownAPIService.getDropDownFilterValueObj(this.currency, 'ftRemittanceCurCode', this.form);
                if (valObj) {
                  this.form.get('ftRemittanceCurCode').patchValue(valObj[`value`]);
                  if(mode === FccGlobalConstant.DRAFT_OPTION){
                    this.form = this.cashCommonDataService.updateCurrency(this.form);
                    this.commonService.onChangeFtCurrency.next(valObj[`value`]);
                  }
                }
              }
            });
        }
}

       toTitleCase(value) {
        return value.replace(
          /\w\S*/g,
          (txt) => txt.charAt(0).toUpperCase() + txt.substr(1).toLowerCase()
        );
      }

    loadConfiguration() {
    this.commonService.loadDefaultConfiguration().subscribe((response) => {
      if (response) {
        this.collectorNameMaxLength = response.collectorNameMaxLength;
        this.collectorIdMaxLength = response.collectorIdMaxLength;
      }
    });
  }

   onClickFtTransferFromIcons(_event: any) {
            this.cashCommonDataService.getTransferFromLookup(this.form, this.childProductMode, FccGlobalConstant.FT_TRANSFER_FROM);
        }

          onKeyupFtTransferFromIcons(event: any) {
              const keycodeIs = event.which || event.keyCode;
              if (keycodeIs === FccGlobalConstant.LENGTH_13) {
               this.onClickFtTransferFromIcons(event);
              }
            }

        getCountryDetail() {
            this.commonService.getCountries().subscribe(data => {
              if (data) {
                this.updateCountries(data);
                this.patchFieldParameters(this.form.get('ftBeneficiarycountry'), { options: this.country });
                this.patchFieldParameters(this.form.get('ftDrawnOnCountry'), { options: this.country });
                if(this.mode === FccGlobalConstant.DRAFT_OPTION){
                this.ftPIProductService.patchDropdownValue('ftBeneficiarycountry', this.form);
                this.ftPIProductService.patchDropdownValue('ftDrawnOnCountry', this.form);
                 }
                this.form.updateValueAndValidity();
              }
            });
        }

        updateCountries(body: any) {
            this.countryList = body;
            this.countryList.countries.forEach(value => {
              const country: { label: string; value: any } = {
                label: value.alpha2code + '-' + value.name,
                value: {
                  label: value.alpha2code,
                  shortName: value.alpha2code,
                  name: value.name
                }
              };
              this.country.push(country);
            });
          }

           onKeyupFtBeneficiaryLookUpIcon(event: any) {
            const keycodeIs = event.which || event.keyCode;
            if (keycodeIs === FccGlobalConstant.LENGTH_13) {
             this.onClickFtBeneficiaryLookUpIcon(event);
            }
          }

          onClickFtBeneficiaryLookUpIcon(_event: any) {
            this.ftPIProductService.form = this.form;
              if (this.commonService.isEmptyValue(this.form.get(FccGlobalConstant.FT_TRANSFER_FROM).value)) {
                this.form.get(FccGlobalConstant.FT_BENE_FIRST_NAME).clearValidators();
                this.form.get(FccGlobalConstant.FT_BENE_FIRST_NAME).setErrors({ invalidBeneNameField: true });
                this.form.get(FccGlobalConstant.FT_BENE_FIRST_NAME).markAsDirty();
                this.form.get(FccGlobalConstant.FT_BENE_FIRST_NAME).markAsTouched();
              } else {
                if (this.currency && this.currency.length === 0) {
                  this.currency = this.commonService.getCurrencyDetails();
                }
                this.cashCommonDataService.getTranserToLookup(this.form, this.childProductMode, this.option);
                if (this.form.get('ftBeneActPab').value === 'Y') {
                    if (this.form.get(FccGlobalConstant.FT_BENE_FIRST_NAME)){
                  this.form.get(FccGlobalConstant.FT_BENE_FIRST_NAME)['params']['shortDescription']
                    = `${this.translateService.instant(FccGlobalConstant.FT_PAB_MESSAGE)}`;
                    }
                }
                this.form.get('applicantActPAB')?.setValue(this.form.get('ftBeneActPab').value);
              }
            }

         onClickPhraseIcon(_event, key) {
            this.phrasesService.getPhrasesDetails(this.form, FccGlobalConstant.PRODUCT_FT, key, '', true);
            }

        onClickCreateFromOptions(data: any) {
            this.productCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT);
            this.subProductCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.SUB_PRODUCT_CODE);
            this.category = this.commonService.getQueryParametersFromKey(FccGlobalConstant.CATEGORY);
            const params: any = {
              productCode: this.productCode,
              category: this.category,
              sectionName: FccGlobalConstant.PIDD_GENERAL_DETAILS
            };
            if (data.value === FccGlobalConstant.FT_COPY_FROM) {
              params.value = data.value;
              params.title = FccGlobalConstant.PIDD_COPY_FROM_POPUP_HEADER;
              params.subProductCode = this.subProductCode;
              params.fieldsArray = ['ftTransferDate', 'ftRemittanceCurCode', 'ftRemittanceAmt'];
              this.onClickCreateOptionButton(params);
            } else {
              params.value = data.value;
              params.title = 'FT_TEMPLATE_LISTING';
              params.fieldsArray = ['ftRemittanceCurCode', 'ftRemittanceAmt', 'ftTransferDate'];
              params.subProductCode = 'SUB';
              params.defaultFilterParams = { sub_product_code: this.subProductCode };
              this.onClickCreateOptionButton(params);
            }
            this.leftSectionService.reEvaluateProgressBar.next(true);
        }

  onClickCreateOptionButton(params) {
    const header = `${this.translateService.instant(params.title)}`;
    const obj = {};
    obj[FccConstants.PRODUCT_CODE] = this.productCode;
    obj[FccGlobalConstant.OPTION] = params.value;
    obj[FccGlobalConstant.SUB_PRODUCT_CODE] = params.subProductCode;
    obj[FccGlobalConstant.BUTTONS] = false;
    obj[FccGlobalConstant.CATEGORY] = this.category;
    obj[FccGlobalConstant.SAVED_LIST] = false;
    obj[FccGlobalConstant.HEADER_DISPLAY] = false;
    obj[FccGlobalConstant.DOWNLOAD_ICON_ENABLED] = false;
    obj[FccGlobalConstant.DEFAULT_CRITERIA] = params.defaultFilterParams;

    this.resolverService.getSearchData(header, obj);
    this.form.get(FccGlobalConstant.CREATE_FROM_OPTIONS).setValue('');
    this.ftCashResonse = this.searchLayoutService.searchLayoutDataSubject.subscribe((response) => {
      if (response !== null) {
        this.resetFieldsForCopyFromTemplate();
        this.searchLayoutService.searchLayoutDataSubject.next(null);
        this.isCreateFrom = true;
        if (params.value === FccGlobalConstant.FT_COPY_FROM) {
          const prodCode = response.responseData.TNX_ID ? FccGlobalConstant.PRODUCT_FT : undefined;
          const eventIdToPass = response.responseData.TNX_ID || response.responseData.REF_ID;
          params.prodCode = prodCode;
          params.isTemplate = false;
          this.ftCommonService.mapFormValues(params, eventIdToPass, response, this.form);
        } else {
          params.prodCode = FccGlobalConstant.PRODUCT_FT;
          params.subProductCode = response.responseData.SUB_PRODUCT_CODE;
          params.isTemplate = true;
          const templateID = response.responseData.TEMPLATE_ID;
          this.ftCommonService.mapFormValues(params, templateID, response, this.form);
        }
      }
    });
  }

  resetFieldsForCopyFromTemplate(): void {
    if (this.ftCashResonse) {
      this.ftCashResonse.unsubscribe();
    }
    this.productStateService.clearState();
    this.formModelService.getFormModel(FccGlobalConstant.PRODUCT_FT).subscribe((modelJson) => {
      this.productStateService.initializeProductModel(modelJson);
      this.productStateService.initializeState(FccGlobalConstant.PRODUCT_FT);
      this.productStateService.populateAllEmptySectionsInState();
      this.commonService.resetStepper.next(true);
      this.form = this.stateService.getSectionData(FccGlobalConstant.PIDD_GENERAL_DETAILS);
      this.form.get(FccGlobalConstant.CREATE_FROM)[this.params][FccGlobalConstant.RENDERED] = true;
      this.form.get(FccGlobalConstant.CREATE_FROM_OPTIONS)[this.params][FccGlobalConstant.RENDERED] = true;
      this.form.get(FccGlobalConstant.REFERENCE_SELECTED)[this.params][FccGlobalConstant.RENDERED] = false;
      this.form.get(FccGlobalConstant.FETCH_REF_VALUE)[this.params][FccGlobalConstant.RENDERED] = false;
      this.form.get(FccGlobalConstant.REMOVE_LABEL)[this.params][FccGlobalConstant.RENDERED] = false;
      this.form.get(FccGlobalConstant.FETCH_REF_VALUE).setValue('');
      this.form.get(FccGlobalConstant.CUSTOMER_REF)?.setValue('');
      this.form.get(FccGlobalConstant.CREATE_FROM_OPTIONS).setValue('');
      this.form.get('attachmentDetailsButton')[this.params][FccGlobalConstant.RENDERED] = this.isAttachmentVisible;
    });
    this.currency = [];
    this.initializeFormGroup();
    if (this.form.status === FccGlobalConstant.FORM_INVALID && this.mode === FccGlobalConstant.DRAFT_OPTION) {
      this.form.markAllAsTouched();
    }

    this.form.updateValueAndValidity();
  }

  onClickAttachmentDetailsButton(){
      this.commonService.setRemoveChildAttachmentsFlag(false);
      if(!this.childProductMode && this.commonService.isnonEMptyString(this.commonService.referenceId)){
        this.showAttachmentFields(true);
      } else if(this.childProductMode && this.commonService.isnonEMptyString(this.childComponentParams.childrefId)){
        this.showAttachmentFields(true);
      } else {
        if(this.childProductMode){
          this.commonService.triggerChildSaveData.next(true);
        } else {
          this.commonService.triggerSaveData.next(true);
        }
        this.commonService.savedResponse$.subscribe(response => {
          if(this.commonService.isnonEMptyString(response.body.ref_id)){
            this.showAttachmentFields(true);
            this.form.get(FccConstants.ATTACHMENT_DETAILS_BUTTON)[this.params][FccGlobalConstant.RENDERED] = false;
            this.form.get(FccConstants.ATTACHMENT_DETAILS_BUTTON).setErrors(null);
            this.form.updateValueAndValidity();
          }
           });
        this.commonService.errorResponse$.subscribe(response => {
          if(response && !this.childProductMode){
            this.form.get(FccConstants.ATTACHMENT_DETAILS_BUTTON).markAsTouched();
            this.form.get(FccConstants.ATTACHMENT_DETAILS_BUTTON).setErrors({ GenericSaveError : true });
            this.form.updateValueAndValidity();
          }
        });
      }
      this.form.get(FccConstants.ATTACHMENT_DETAILS_BUTTON)[FccGlobalConstant.PARAMS]['clicked'] = true;
    }

  showAttachmentFields(showAttachmentSection){
      this.form.get(FccConstants.ATTACHMENT_DETAILS_BUTTON)[this.params][FccGlobalConstant.RENDERED] = false;
      this.form.get(FccConstants.ATTACHMENT_DETAILS_BUTTON).setErrors(null);
      this.attachmentFields.forEach(ele => {
        this.form.get(ele)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = showAttachmentSection;
      });
      this.form.updateValueAndValidity();
    }

    onClickBrowseButton(){
      this.attachmentDetailsService.onBrowseButtonClick.next(true);
    }

    async onAutoUploadHandler(event, uploader){
      const uploadData = {
        event : event,
        uploader : uploader
      };
      this.attachmentDetailsService.onAutoUploadHandler.next(uploadData);
    }

    onClickDownloadIcon(event, key, index){
      const downloadData = {
        event : event,
        key : key,
        index : index
      };
      this.attachmentDetailsService.onDownloadIconClick.next(downloadData);
    }

    onClickTrashIcon(event, key, index){
      const data = {
        event : event,
        key : key,
        index : index
      };
      this.attachmentDetailsService.onTrashIconClick.next(data);
    }

    ngAfterViewInit(): void {
      if(this.commonService.isNonEmptyValue(this.form.get('ftRemittanceAmt').value)) {
            this.onBlurFtRemittanceAmt();
          }
      const amountField = this.form?.get(FccGlobalConstant.FT_REM_AMT);
          if (amountField?.errors?.maxlength) {
            amountField.setErrors(null);
          }
          const amountToUtiliseField = this.form?.get(FccGlobalConstant.FX_AMOUNT_TO_UTILISE_FIELD);
          if (amountToUtiliseField?.errors?.maxlength) {
            amountToUtiliseField.setErrors(null);
          }
        if(this.isAttachmentVisible && (this.mode === 'INITIATE' || this.mode === 'DRAFT') &&
          this.commonService.getQueryParametersFromKey(FccGlobalConstant.OPTION) != FccGlobalConstant.TEMPLATE &&
          !this.form.get(FccConstants.ATTACHMENT_DETAILS_BUTTON)[FccGlobalConstant.PARAMS]['clicked']) {
          this.form.get(FccConstants.ATTACHMENT_DETAILS_BUTTON)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] =
          this.isAttachmentVisible;
        }
         if(this.isAttachmentVisible && this.childProductMode && this.commonService.isnonEMptyString(this.childComponentParams.childrefId)
              && this.commonService.getQueryParametersFromKey(FccGlobalConstant.OPTION) != FccGlobalConstant.TEMPLATE){
              this.onClickAttachmentDetailsButton();
              this.form.get(FccConstants.ATTACHMENT_DETAILS_BUTTON)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
            }
            const key = this.commonService.amountFieldKey;
          if(key != undefined && this.form.get(key)?.value){
              this.form.addFCCValidators(key, Validators.compose([() => this.commonService.formattedExchangeAmount]), 0);
              this.form.get(key).markAsDirty();
              this.form.get(key).markAsTouched();
              this.form.get(key).updateValueAndValidity();
          }
          if (this.option !== FccGlobalConstant.TEMPLATE && this.form.get('ftBankBranchCode')?.touched &&
            this.form.get(FccConstants.BANK_BRANCH_CODE_NAME) &&
               this.form.get(FccConstants.BANK_BRANCH_CODE_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] === true) {
            this.validateBranchCode();
          }
      }

     ngAfterViewChecked(): void {
      if(this.datepipe && this.form.get('ftTransferDate')){
        const transferDate = this.datepipe.transform(this.form.get('ftTransferDate')?.value,FccGlobalConstant.DATE_FORMAT_YYYY_MM_DD);
        const currentDate = this.datepipe.transform(new Date(),FccGlobalConstant.DATE_FORMAT_YYYY_MM_DD);
         if(transferDate && transferDate < currentDate) {
         this.ValidateTransferDateBackDatedError();
         }
        }

        if (this.form.get('ftBeneActPab').value === 'Y') {
        if (this.form.get(FccGlobalConstant.FT_BENE_FIRST_NAME)){
          this.form.get(FccGlobalConstant.FT_BENE_FIRST_NAME)['params']['shortDescription']
            = `${this.translateService.instant(FccGlobalConstant.FT_PAB_MESSAGE)}`;
        }
      }
      }

  onClickFtdeliveryModeOptions(deliveryValue: any) {
     if (this.commonService.isEmptyValue(deliveryValue.value)){
      deliveryValue.setValue(
        deliveryValue[FccGlobalConstant.PARAMS][FccGlobalConstant.DEFAULT_VALUE]
      );
    }else{
      this.form.get(FccConstants.FT_DELIVERYMODE).setValue(deliveryValue.value);
    }
    if (this.form.get(FccConstants.FT_DELIVERYMODE).value === FccGlobalConstant.CODE_08) {
     this.form.get(FccConstants.BANK_BRANCH_CODE_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
     this.form.get(FccConstants.FT_COLLECTORS_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
     this.form.get(FccConstants.FT_BRANCH_CODE_ICONS)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
     this.form.get(FccConstants.FT_COLLECTORS_IDENTFICATION)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
     this.form.get(FccConstants.BANK_BRANCH_CODE_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = true;
     this.form.get(FccConstants.FT_COLLECTORS_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = true;
     this.form.get(FccConstants.FT_BRANCH_CODE_ICONS)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
     this.form.get(FccConstants.FT_COLLECTORS_IDENTFICATION)[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = true;
     this.form.get(FccConstants.FT_COLLECTORS_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.PREVIEW_SCREEN] = true;
     this.form.get(FccConstants.FT_COLLECTORS_IDENTFICATION)[FccGlobalConstant.PARAMS][FccGlobalConstant.PREVIEW_SCREEN] = true;
     this.maxLengthValidationDeliveryOptionCollector();
    } else {
     this.form.get(FccConstants.BANK_BRANCH_CODE_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
     this.form.get(FccConstants.FT_COLLECTORS_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
     this.form.get(FccConstants.FT_BRANCH_CODE_ICONS)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
     this.form.get(FccConstants.FT_COLLECTORS_IDENTFICATION)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
    }
    if(this.option === FccGlobalConstant.TEMPLATE) {
    this.ftPIProductService.configureTemplateFields(this.form);
    }
    this.clearValidations();
   }

   maxLengthValidationDeliveryOptionCollector() {
    this.form.get(FccConstants.FT_COLLECTORS_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.MAXLENGTH]
     = this.collectorNameMaxLength;
    this.form.get(FccConstants.FT_COLLECTORS_IDENTFICATION)[FccGlobalConstant.PARAMS][FccGlobalConstant.MAXLENGTH]
     = this.collectorIdMaxLength;
   }
   clearValidations() {
    if (this.form.get(FccConstants.BANK_BRANCH_CODE_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] === false){
      this.setMandatoryField(this.form, FccConstants.BANK_BRANCH_CODE_NAME, false);
      this.form.get(FccConstants.BANK_BRANCH_CODE_NAME).clearValidators();
      this.form.get(FccConstants.BANK_BRANCH_CODE_NAME).updateValueAndValidity();
    }
    if (this.form.get(FccConstants.FT_COLLECTORS_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] === false){
      this.setMandatoryField(this.form, FccConstants.FT_COLLECTORS_NAME, false);
      this.form.get(FccConstants.FT_COLLECTORS_NAME).clearValidators();
      this.form.get(FccConstants.FT_COLLECTORS_NAME).updateValueAndValidity();
    }
    if (this.form.get(FccConstants.FT_COLLECTORS_IDENTFICATION)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] === false){
      this.setMandatoryField(this.form, FccConstants.FT_COLLECTORS_IDENTFICATION, false);
      this.form.get(FccConstants.FT_COLLECTORS_IDENTFICATION).clearValidators();
      this.form.get(FccConstants.FT_COLLECTORS_IDENTFICATION).updateValueAndValidity();
    }
  }

  preapreLookUpObectData(obj) {
    const productCode = 'productCode';
    const subProductCode = 'subProductCode';
    const headerDisplay = 'headerDisplay';
    const buttons = 'buttons';
    const savedList = 'savedList';
    const option = 'option';
    const downloadIconEnabled = 'downloadIconEnabled';
    obj[productCode] = '';
    obj[FccGlobalConstant.DEFAULT_CRITERIA] = true;
    obj[option] = 'BANK_BRANCH_CODE';
    obj[subProductCode] = '';
    obj[buttons] = false;
    obj[savedList] = false;
    obj[headerDisplay] = false;
    obj[downloadIconEnabled] = false;
  }

  onKeyupFtRemittanceAmt(){
    if(this.nonNumericCurrencyValidator){
      this.form.get(FccGlobalConstant.FT_REM_AMT).setValidators([Validators.pattern(this.commonService.getRegexBasedOnlanguage())]);
      if(!this.commonService.isValidAmountValue(this.form, FccGlobalConstant.FT_REM_AMT,
        this.form.get(FccGlobalConstant.FT_REM_AMT).value, this.iso, this.currencyDecimalplacesZero,
        this.currencyDecimalplacesThree)){
        return;
      }
    }
  }

  onBlurFtRemittanceAmt() {
    let currCode = null;
    let bankAbbvName = null;
    let amount = null;
    if(this.commonService.isnonEMptyString(this.form.get(FccGlobalConstant.FT_REM_CURCODE).value.label)){
      currCode = this.form.get(FccGlobalConstant.FT_REM_CURCODE).value.label;
    }
    if(this.nonNumericCurrencyValidator){
      if(!this.commonService.isValidAmountValue(this.form, FccGlobalConstant.FT_REM_AMT,
        this.form.get(FccGlobalConstant.FT_REM_AMT).value, currCode, this.currencyDecimalplacesZero,
        this.currencyDecimalplacesThree)){
        return;
      }
    this.form.get(FccGlobalConstant.FT_REM_AMT).setValidators([Validators.pattern(this.commonService.getRegexBasedOnlanguage())]);
    }
    if(this.commonService.isnonEMptyString(this.form.get(FccGlobalConstant.FT_ENTITY).value.label)){
      bankAbbvName = this.form.get(FccGlobalConstant.FT_BANK).value?.label;
    }

    if(this.commonService.isnonEMptyString(this.form.get(FccGlobalConstant.FT_REM_AMT).value)){
      amount = this.form.get(FccGlobalConstant.FT_REM_AMT).value;
      amount = amount.replace(/,/g,'');
      amount = parseInt(amount).toString();
    }
    if(amount && currCode) {
      this.getCutoffTime(currCode,amount, bankAbbvName);
    }
    this.cashFtService.onBlurAmt(this.form,FccGlobalConstant.FT_REM_AMT);
    this.setAmountLengthValidator(FccGlobalConstant.FT_REM_AMT);
    if(this.form.get(FccGlobalConstant.FT_REM_CURCODE).value){
             this.checkAmountValidation(this.form.get(FccGlobalConstant.FT_REM_CURCODE).value.currencyCode,
              this.form.get('ftBeneActId').value);
          }
    this.validateMaxAmount();
  }

  onClickFtRemittanceAmt() {
            this.OnClickAmountFieldHandler(FccGlobalConstant.FT_REM_AMT);
          }

  onFocusFtRemittanceAmt() {
            this.OnClickAmountFieldHandler(FccGlobalConstant.FT_REM_AMT);
          }

  handleAmountToUtilise(event) {
    this.cashCommonDataService.handleAmountToUtilise(this.form, event,
      this.currencyDecimalplacesZero, this.currencyDecimalplacesThree, FccGlobalConstant.FT_REM_CURCODE);
  }

  handleContractNumber(event) {
    this.cashCommonDataService.handleContractNumber(this.form, event);
  }

  onChangeAmountToUtilise(event) {
    this.handleAmountToUtilise(event);
  }

  onKeyUpAmountToUtilise(event) {
    this.handleAmountToUtilise(event);
  }

  onFocusAmountToUtilise(event) {
    this.handleAmountToUtilise(event);
  }

  onBlurAmountToUtilise(event) {
    this.handleAmountToUtilise(event);
  }

  onChangeContractNumber(event) {
    this.handleContractNumber(event);
  }

  onKeyUpContractNumber(event) {
    this.handleContractNumber(event);
  }

  onFocusContractNumber(event) {
    this.handleContractNumber(event);
  }

  onBlurContractNumber(event) {
    this.handleContractNumber(event);
  }


  onClickFtRemittanceCurCode(event){
      this.fetchBankHolidays();
      this.onClickCurrency(event);
      this.holidayCalendarService.validateDate(this.form,FccGlobalConstant.FT_TRANSFER_DATE);
      this.cashCommonDataService.resetAmount(this.form, FccGlobalConstant.FT_REM_CURCODE, FccGlobalConstant.FT_REM_AMT);
    }

  onClickCurrency(event) {
    this.cashFtService.onClickCurrency(this.form,FccGlobalConstant.FT_REM_AMT ,event);
    this.setAmountLengthValidator(FccGlobalConstant.FT_REM_AMT);
    if(event.value?.currencyCode){
      this.checkAmountValidation(event.value?.currencyCode, this.form.get('ftBeneActId').value);
    }
    this.form.addFCCValidators(FccGlobalConstant.FT_REM_AMT,
      Validators.compose([Validators.required, Validators.pattern(this.commonService.getRegexBasedOnlanguage())]), 0);
    this.fetchBankHolidays();
    this.form.get(FccGlobalConstant.FT_REM_AMT).updateValueAndValidity();
    }

  getCutoffTime(currCode, amount, bankAbbvName) {
      const bulkrefId = 'bulkRefId';
      this.cashCommonDataService.getHolidayCutoff(currCode,amount,this.productCode, this.subProductCode,bankAbbvName,
        this.bankDetails.timezone).subscribe((response)=>{
        let cutOffTime;
        if (response && response.time && !this.childProductMode) {
          const timeZone = this.bankDetails.bankTimezone? this.bankDetails.bankTimezone : this.bankDetails.timezone;
          cutOffTime = response.time.split(':')
          .map((item) => item.length == 1 ? FccGlobalConstant.ZERO_STRING+item : item).join(':');
          this.form.get(FccGlobalConstant.FT_NOTE)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
          this.form.get(FccGlobalConstant.FT_NOTE).setValue(`${this.translateService.instant(FccGlobalConstant.FT_NOTE,
          { cutOffTime:`${moment().tz(timeZone).
            format(FccGlobalConstant.DATE_FORMAT_1.toUpperCase())} ${cutOffTime}
            ${ moment().tz(timeZone).format('z') }` })}`);
            if(this.childComponentParams && this.childComponentParams[bulkrefId]){
              this.form.get('fiveSpace01')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
            }
        } else {
          this.form.get(FccGlobalConstant.FT_NOTE)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          this.form.get(FccGlobalConstant.FT_NOTE).setValue(null);
        }
        this.form.updateValueAndValidity();
      });
    }

    validateMaxAmount(){
      this.ftCommonService.validateMaxAmount(this.form, this.amountValidationConfig,
        this.currencyDecimalplacesThree, this.currencyDecimalplacesZero,
        this.form.get(FccGlobalConstant.FT_REM_AMT).value, this.subProductCode);
      this.form.get(FccGlobalConstant.FT_REM_AMT)?.updateValueAndValidity();
    }

  onBlurFtTransferDate(_event, isPickerOpened) {
    this.cashCommonDataService.resetErrorsOnValueChange(this.form, FccGlobalConstant.FT_TRANSFER_DATE);
    this.validateExpiryDate();
    if(!isPickerOpened){
      this.holidayCalendarService.validateDate(this.form,FccGlobalConstant.FT_TRANSFER_DATE);
      }
    }

    onOpenFtTransferDate(isPickerOpened = false){
        this.fetchBankHolidays();
        this.holidayCalendarService.validateDate(this.form,FccGlobalConstant.FT_TRANSFER_DATE, isPickerOpened);
      }

    onClickFtTransferDate() {
    this.holidayCalendarService.validateDate(this.form,FccGlobalConstant.FT_TRANSFER_DATE);
   }

    validateExpiryDate() {
    if (this.form.get(FccGlobalConstant.TRANSFER_DATE).value) {
      this.form.get(FccGlobalConstant.TRANSFER_DATE).updateValueAndValidity();
    }
  }

   checkAmountValidation(currency, accountId){
                if(this.form.get(FccGlobalConstant.FT_BANK)){
                  this.cashCommonDataService.checkAmountValidation(this.form.get(FccGlobalConstant.FT_BANK).value?.label,
                    currency, accountId).subscribe(res =>{
                      if(res){
                        this.amountValidationConfig = res;
                        if(this.amountValidationConfig?.error){
                          const validationError = { exchangeRateNotFound: { currency : this.amountValidationConfig.currency } };
                          this.form.addFCCValidators(FccGlobalConstant.FT_REM_CURCODE, Validators.compose([() => validationError]), 0);
                          this.form.get(FccGlobalConstant.FT_REM_CURCODE).updateValueAndValidity();
                        } else {
                          this.form.get(FccGlobalConstant.FT_REM_CURCODE).clearValidators();
                          this.form.get(FccGlobalConstant.FT_REM_CURCODE).updateValueAndValidity();
                          this.validateMaxAmount();
                        }
                      }
                  });
                }
              }

               ValidateTransferDateBackDatedError() {
                const currentDate = new Date();
                const backdateControl = this.form.get('ftTransferDate');
                const backdateValue = new Date(backdateControl.value);
                let validationError = null;
                if (backdateValue.setHours(0, 0, 0, 0) < currentDate.setHours(0, 0, 0, 0)) {
                  backdateControl[FccGlobalConstant.PARAMS].warning = '';
                    backdateControl.clearValidators();
                    validationError = { backDatederror: true };
                    backdateControl.setErrors(validationError);
                    backdateControl.markAsTouched();
                } else {
                    backdateControl.setErrors(null);
                }
              }
              onClickRemoveLabel() {
        this.commonService.setParentReference(null);
        const dir = localStorage.getItem(FccGlobalConstant.LANG_DIR);
        const obj = {};
        const locaKey = FccGlobalConstant.LOCA_KEY;
        if (this.templateKey) {
          obj[locaKey] = this.templateKey;
          obj['headerField'] = `${this.translateService.instant(FccGlobalConstant.REMOVE_SELECTED_TEMPLATE)}`;
        } else {
          obj[locaKey] = FccGlobalConstant.COPYFROM_FT_KEY;
          obj[FccGlobalConstant.HEADER_FIELD] = `${this.translateService.instant(FccGlobalConstant.REMOVE_SELECTED_TRANSACION)}`;
        }
        const dialogRef = this.dialogService.open(ConfirmationDialogComponent, {
          data: obj,
          header: obj[FccGlobalConstant.HEADER_FIELD],
          width: FccGlobalConstant.THIRTY_FIVE_EM,
          styleClass: FccGlobalConstant.FILE_UPLOAD_CLASS,
          style: { direction: dir }
        });
        dialogRef.onClose.subscribe((result: any) => {
          if (result.toLowerCase() === FccGlobalConstant.CONFIRMATION_YES) {
            this.isCreateFrom = false;
              this.resetFieldsForCopyFromTemplate();
              this.commonService.handleDeleteTransactionAfterRemoval();
          }
          this.ngOnInit();
        });
      }

      onKeyupRemoveLabelTemplate(event) {
        if (event.keyCode === FccGlobalConstant.LENGTH_13){
          this.templateKey = FccGlobalConstant.TEMPLATEFROM_KEY;
          this.onClickRemoveLabelTemplate();
        }
      }

      onClickRemoveLabelTemplate() {
        this.templateKey = FccGlobalConstant.TEMPLATEFROM_KEY;
        this.onClickRemoveLabel();
      }

      onKeyupFtBankBranchCodeLookUpIcon() {
    this.onClickFtBankBranchCodeLookUpIcon();
  }

  onClickFtBankBranchCodeLookUpIcon() {
    this.cashCommonDataService.bankBranchLookup(this.form,this.childProductMode);
  }

           onKeyupFtBankBranchCode($event) {
    const bankBranchCodeControl = this.form.get(FccConstants.BANK_BRANCH_CODE_NAME);
    if($event.target.value && $event.target.value.trim()
        && $event.target.value.length == 4 && $event.keyCode == 8) {
      bankBranchCodeControl.setValue(`${$event.target.value.substr(0,3)}`);
    } else if($event.target.value && $event.target.value.trim() && $event.target.value.length == 4) {
      bankBranchCodeControl.setValue(`${$event.target.value}/`);
    }
    this.onBlurFtBankBranchCode($event);
  }

          onBlurFtBankBranchCode($event) {
            let bankCode;
            let branch;
            let value = $event.target.value.replace(' ', '');
            value = value.split(/\/(?!\/)/);
            if (value.length === 2) {
              bankCode = value[0];
              branch = value[1];
            }
            const listdefName = 'core/listdef/customer/MC/bankBranchCode';
            const filterValues = {
              bank_code: bankCode,
              branch,
              internal: 'N',
              action: FccGlobalConstant.STATIC_DATA_ACTION,
              branchindicators: FccGlobalConstant.EMPTY_STRING,
            };
            if(bankCode && bankCode.length && branch && branch.length) {
              this.validateBranchCode();
              if (this.form.get(FccConstants.BANK_BRANCH_CODE_NAME).hasError('invalidBranchCode')) {
        return;
      }
      this.listService.getTableData(listdefName, JSON.stringify(filterValues), '', false).subscribe((data) => {
        if(data && data.rowDetails && data.rowDetails.length) {
          const response = JSON.parse(data.rowDetails[0].index[0].value).fieldValuePassbackParameters;
          this.form.get('ftbankName').setValue(response[FccGlobalConstant.BANK_NAME]);
          this.form.get('ftbranchName').setValue(response['NAME']);
          this.form.get('ftBankCode').setValue(response['BANK_CODE']);
          this.form.get('ftBranchCode').setValue(response['BRANCH']);
          this.validateBranchCode();
        } else {
          this.resetBankBranchFields();
        }
      });
    } else {
      this.resetBankBranchFields();
    }
          }

          resetBankBranchFields() {
            this.form.get('ftbankName')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
            this.form.get('ftbankName').setValue(null);
            this.form.get('ftbranchName')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
            this.form.get('ftbranchName').setValue(null);
          }

          validateBranchCode() {
            const val = this.form.get(FccConstants.BANK_BRANCH_CODE_NAME).value;
            const regex = new RegExp(FccGlobalConstant.BANK_CODE_BRANCH_REGEX);
            if (this.commonService.isEmptyValue(val)) {
              this.form.get('ftBankBranchCode').setErrors({ required: true });
              this.form.get('ftBankBranchCode').markAsDirty();
              this.form.get('ftBankBranchCode').markAsTouched();
              return;
            }
            if (!regex.test(val)) {
              this.form.get(FccConstants.BANK_BRANCH_CODE_NAME).setErrors({ invalidBranchCode: true });
              this.form.get(FccConstants.BANK_BRANCH_CODE_NAME).markAsDirty();
              this.form.get(FccConstants.BANK_BRANCH_CODE_NAME).markAsTouched();
              this.resetBankBranchFields();
            } else {
            if (this.commonService.isEmptyValue(this.form.get('ftbankName').value)) {
              this.form.get(FccConstants.BANK_BRANCH_CODE_NAME).setErrors({ invalidBankCode: true });
              this.form.get(FccConstants.BANK_BRANCH_CODE_NAME).markAsDirty();
              this.form.get(FccConstants.BANK_BRANCH_CODE_NAME).markAsTouched();
            } else {
              this.form.get(FccConstants.BANK_BRANCH_CODE_NAME).setErrors(null);
              this.form.get(FccConstants.BANK_BRANCH_CODE_NAME).updateValueAndValidity();
            }
          }
          this.form.get('ftbankName')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          this.form.get('ftbranchName')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        }

  setBankBranchCodeValues() {
      if(this.form.get(FccGlobalConstant.FT_BANK_NAME) &&
      this.commonService.isNonEmptyValue(this.form.get(FccGlobalConstant.FT_BANK_NAME).value)) {
        this.toggleControls(this.form,[FccGlobalConstant.FT_BANK_NAME,FccGlobalConstant.FT_BANK_BRANCH_CODE,
          FccGlobalConstant.FT_BRANCH_NAME],true);
        this.form.get(FccGlobalConstant.FT_BANK_BRANCH_CODE).
          setValue(`${this.form.get(FccGlobalConstant.FT_BANK_CODE).value}/${this.form.get(FccGlobalConstant.FT_BRANCH_CODE).value}`);
      }
    }
}

