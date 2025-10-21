import { DatePipe } from '@angular/common';
import { Component, ElementRef, EventEmitter, OnDestroy, OnInit, Output, ViewChild } from '@angular/core';
import { AbstractControl, Validators } from '@angular/forms';
import { TranslateService } from '@ngx-translate/core';
import { AccountLookupService, AdminCommonService, CashCommonDataService, CodeData, CodeDataService, CommonService, CorporateCommonService, CorporateDetails, CurrencyConverterPipe, CustomCommasInCurrenciesPipe, DropDownAPIService, EventEmitterService, FCCFormGroup, FccGlobalConfiguration, FccGlobalConstant, FccGlobalConstantService, FccTaskService, FileHandlingService, FilelistService, FormModelService, HOST_COMPONENT, LcConstant, MultiBankService, PhrasesService, ProductMappingService, ProductStateService, ResolverService, SearchLayoutService, SeProductComponent, SeProductService, TransactionDetailService, UtilityService } from 'fccui';
import { DialogService, ConfirmationService, DynamicDialogRef } from 'primeng';
import { ClientSeProductComponent } from '../client-se-product/client-se-product.component';
import { ClientSeProductService } from '../../services/client-se-product.service';
import { ActivatedRoute, Router } from '@angular/router';
import { Location } from '@angular/common';

@Component({
  selector: 'app-client-se-sefi-general-details',
  templateUrl: './client-se-sefi-general-details.component.html',
  styleUrls: ['./client-se-sefi-general-details.component.scss'],
  providers: [{ provide: HOST_COMPONENT, useExisting: ClientSeSefiGeneralDetailsComponent }]

})
export class ClientSeSefiGeneralDetailsComponent extends ClientSeProductComponent implements OnInit, OnDestroy {
  childProductMode: boolean = false;


  @Output() messageToEmit = new EventEmitter<string>();

  form: FCCFormGroup;

  @ViewChild('fccCommonTextArea') public fccCommonTextAreaId: ElementRef;
  lcConstant = new LcConstant();
  module = `${this.translateService.instant(FccGlobalConstant.SE_GENERAL_DETAILS)}`;
  params = this.lcConstant.params;
  readOnly = this.lcConstant.readonly;
  allowedCharCount = this.lcConstant.allowedCharCount;
  maximumlength = this.lcConstant.maximumlength;
  enteredCharCount = this.lcConstant.enteredCharCounts;
  mode: any;
  tnxId: any;
  productCode: any;
  subProductCode: any;
  subTnxTypeCode: any;
  option: any;
  refId: any;
  docId: any;
  rendered = FccGlobalConstant.RENDERED;
  tableColumns = [];
  contextPath: any;
  tnxTypeCode: any;
  selectedRefId: string;
  fromExisitingLcResponse;
  styleClass = this.lcConstant.styleClass;
  options = this.lcConstant.options;
  disabled = this.lcConstant.disabled;
  actionReqCode: any;
  entityName;
  custRefLength;
  custRefRegex;
  previewScreen = this.lcConstant.previewScreen;
  paramDataList: any[] = [];
  customerInstnsLen: any;
  customerInstnsRowCount: number;
  maxRowCount = this.lcConstant.maxRowCount;
  cols = this.lcConstant.cols;
  sectionHeader = FccGlobalConstant.SECTION_HEADER;
  copyFromProductCode = '';
  excludingJsonFileKey = '';
  fieldsArray = [];
  sectionsArray = [];
  entities = [];
  private readonly VALUE = 'value';
  readonly = this.lcConstant.readonly;
  selectedEntity;
  isMasterRequired: any;
  corporateBanks = [];
  modeRef;
  nameOrAbbvName: any;
  corporateReferences = [];
  responseStatusCode = 200;
  beneficiaries = [];
  updatedBeneficiaries = [];
  corporateDetails: CorporateDetails;
  codeIDTopic: any;
  topicValues: any;
  selectedTopic: any;
  mandatory = false;
  showSubSE = false;
  showSubSeFI = false;
  parentTnxData: any;
  entityFetchEvent: any;
  currencyList = []
  logInUserData;
  fxDerivative = {
    typeSubSe_03: 'Deliverable Option',
    typeSubSe_02: 'Forward Deals',
    typeSubSe_01: 'Swap Deals',
    DEL: 'DEL',
    SFWD: 'SFWD',
    SSWAP: 'SSWAP'
  }

  fixedIncome = {
    seSubTypeFI_01: "Euro Bond buying order",
    seSubTypeFI_02: "Euro Bond selling order",
    seSubTypeFI_03: "Treasury Bills Auction Request",
    seSubTypeFI_04: "Treasury Bills Secondary Market Request",
    seSubTypeFI_05: "Treasury Bonds Auction Request",
    seSubTypeFI_06: "Treasury Bonds Secondary Market Request",
    EBBO: 'EBBO',
    EBSO: 'EBSO',
    TBIA: 'TBIA',
    TBSI: 'TBSI',
    TBOA: 'TBOA',
    TBSO: 'TBSO'
  }

  optionsForTypeSe = [
    {
      value: this.fxDerivative.DEL,
      label: this.fxDerivative.typeSubSe_03
    },
    {
      value: this.fxDerivative.SFWD,
      label: this.fxDerivative.typeSubSe_02
    },
    {
      value: this.fxDerivative.SSWAP,
      label: this.fxDerivative.typeSubSe_01
    },
  ]
  optionsForTypeFi = [
    {
      value: this.fixedIncome.EBBO,
      label: this.fixedIncome.seSubTypeFI_01
    },
    {
      value: this.fixedIncome.EBSO,
      label: this.fixedIncome.seSubTypeFI_02
    },
    {
      value: this.fixedIncome.TBIA,
      label: this.fixedIncome.seSubTypeFI_03
    },
    {
      value: this.fixedIncome.TBSI,
      label: this.fixedIncome.seSubTypeFI_04
    },
    {
      value: this.fixedIncome.TBOA,
      label: this.fixedIncome.seSubTypeFI_05
    },
    {
      value: this.fixedIncome.TBSO,
      label: this.fixedIncome.seSubTypeFI_06
    },
  ]
  deliverable_options = [
    {
      value: '01',
      label: 'SOLD'
    },
    {
      value: '02',
      label: 'BOUGHT'
    }
  ];
  optionType = [
    {
      value: '01',
      label: 'European'
    },
    {
      value: '02',
      label: 'American'
    },
    {
      value: '03',
      label: 'Asian'
    }
  ];
  optionStyle = [
    {
      value: '01',
      label: 'Plain Vanilla'
    },
    {
      value: '02',
      label: 'Knock in'
    },
    {
      value: '03',
      label: 'Knock Out'
    },
    {
      value: '04',
      label: 'Other'
    },
  ];
  cutOffTime = [
    {
      value: '01',
      label: 'New York'
    },
    {
      value: '02',
      label: 'Tokyo'
    },
    {
      value: '03',
      label: 'ECT'
    }
  ]

  typeFieldMap = {
    'EBBO': {
      trueFields: ['euroBuyAccNumber', 'euroBuyAccNumberIcons', 'securityName', 'IsinNoEuroBuy', 'euroFaceAmountBuy',
        'tradeDate', 'settlementDateEuroBuy', 'maturityDateEuroBuy', 'couponEuroBuy', 'dealPriceEuroBuy',
        'totalSettlementAmountBuy', 'counterpartyNameEuroBuy', 'counterpartySettlementDetailsEuroBuy',
        'ratingEuroBuy', 'mobileNumberEuroSell', 'mobileNumberEuroBuy', 'maximumAmountAvailable', 'purchasedSecurities'],
      falseFields: ['counterpartyContactDetails', 'noteEuroBondBuy', 'orderCleanPrice',
        'pleaseSpecify', 'customerPhoneNumberEuroBuy', 'euroBondBuy']
    },
    'EBSO': {
      trueFields: ['euroSellAccountNumber', 'euroSellAccountNumberIcons', 'securityName', 'IsinNoEuroSell', 'euroFaceAmountSell',
        'tradeDate', 'settlementDateEuroSell', 'maturityDateEuroSell', 'couponEuroSell', 'dealPriceEuroSell',
        'totalSettlementAmountSell', 'counterpartyNameEuroSell', 'counterpartySettlementDetailsEuroSell',
        'ratingEuroSell', 'mobileNumberEuroSell', 'mobileNumberEuroBuy', 'faceValue'],
      falseFields: ['counterpartyContactDetails', 'noteEuroBondSell', 'orderCleanPrice',
        'pleaseSpecify', 'customerPhoneNumberEuroSell', 'euroBondSell']
    },
    'TBIA': {
      trueFields: ['maturityDateTBAR', 'issueDate', 'faceValueTBAR', 'rateTBAR', 'debitAccTBAR', 'debitAccTBARIcons', 'telephoneNumberTBAR', 'emailTBAR'],
      falseFields: ['noteATBAR', 'noteBTBAR', 'noteCTBAR', 'noteContact', 'remarksTBAR', 'sectionTBAR']
    },
    'TBSI': {
      trueFields: ['treasuryBillMaturityDate', 'settlementDateTBS', 'buySell', 'faceValueTBS', 'rateTBS', 'debitAccTBS', 'debitAccTBSIcons', 'emailTBS', 'telephoneNumberTBS', 'remarksTBS'],
      falseFields: ['noteATBS', 'noteBTBS', 'noteContactTBS', 'buySellTitle', 'titleTreasuryBillSecondary']
    },
    'TBOA': {
      trueFields: ['treasuryBondType', 'auctionDate', 'faceValueTBAUCR', 'rateTBAUCR', 'debitAccTBAUCR', 'debitAccTBAUCRIcons', 'unifiedCodeTBAUCR', 'bookKeeperNameTBAUCR', 'bookKeeperUnifiedCodeTBAUCR', 'emailTBAUCR', 'telephoneNumberTBAUCR'],
      falseFields: ['titleAuctionBond', 'noteATBAUCR', 'noteBTBAUCR', 'noteCTBAUCR', 'noteDTBAUCR', 'noteContactTBAUCR', 'remarksTBAUCR']
    },
    'TBSO': {
      trueFields: ['issueDateTBSM', 'settlementDateTBSM', 'treasuryBillMaturityDateTBSM', 'treasuryBillDealDate', 'buySellTBSM', 'faceValueTBSM', 'rateTBSM', 'debitAccTBSM', 'debitAccTBSMIcons', 'unifiedCodeTBSM', 'bookKeeperNameTBSM', 'bookKeeperUnifiedCodeTBSM', 'emailTBSM', 'telephoneNumberTBSM', 'remarksTBSM'],
      falseFields: ['noteATBSM', 'noteBTBSM', 'noteCTBSM', 'noteContactTBSM', 'titleTreasuryBondSecondary', 'buySellTitleTBSM']
    }
  };



  constructor(
    protected commonService: CommonService, protected stateService: ProductStateService,
    protected eventEmitterService: EventEmitterService,
    protected translateService: TranslateService,
    public uploadFile: FilelistService,
    protected phrasesService: PhrasesService,
    public fccGlobalConstantService: FccGlobalConstantService,
    protected elementRef: ElementRef,
    protected searchLayoutService: SearchLayoutService, protected transactionDetailService: TransactionDetailService,
    protected formModelService: FormModelService,
    protected dialogService: DialogService, protected productMappingService: ProductMappingService,
    protected resolverService: ResolverService, protected confirmationService: ConfirmationService,
    protected customCommasInCurrenciesPipe: CustomCommasInCurrenciesPipe, protected utilityService: UtilityService,
    protected dialogRef: DynamicDialogRef, protected currencyConverterPipe: CurrencyConverterPipe,
    protected seProductService: SeProductService, protected fileHandlingService: FileHandlingService,
    protected multiBankService: MultiBankService, protected dropdownAPIService: DropDownAPIService,
    protected taskService: FccTaskService, protected corporateCommonService: CorporateCommonService,
    protected codeDataService: CodeDataService, private datePipe: DatePipe, protected ClientSeProductService: ClientSeProductService, protected accountLookupService: AccountLookupService,
    private adminService: AdminCommonService, protected cashCommonDataService: CashCommonDataService, protected router: Router,
    protected activatedRoute: ActivatedRoute,
    private location: Location

  ) {
    super(eventEmitterService, stateService, commonService, translateService, confirmationService, customCommasInCurrenciesPipe,
      searchLayoutService, utilityService, resolverService, uploadFile, dialogRef, currencyConverterPipe, seProductService, ClientSeProductService);
  }


  ngOnInit(): void {

    super.ngOnInit();
    this.adminService.updateCurrencyDetails().subscribe(currency => {
      this.currencyList = currency;
    });
    this.contextPath = this.fccGlobalConstantService.contextPath;
    this.refId = this.commonService.getQueryParametersFromKey(FccGlobalConstant.REF_ID);
    this.option = this.commonService.getQueryParametersFromKey(FccGlobalConstant.OPTION);
    this.tnxId = this.commonService.getQueryParametersFromKey(FccGlobalConstant.tnxId);
    this.productCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT);
    this.subProductCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.SUB_PRODUCT_CODE);
    this.subTnxTypeCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.SUB_TRANSACTION_TYPE_CODE);
    this.mode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.MODE);
    this.tnxTypeCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.TNX_TYPE_CODE);
    if (this.mode === FccGlobalConstant.DRAFT_OPTION) {
      this.actionReqCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.ACTION_REQUIRED_CODE);
    }
    this.initializeFormGroup();
    this.commonService.loadDefaultConfiguration().subscribe(response => {
      if (response) {
        this.custRefLength = response.customerReferenceTradeLength;
        this.custRefRegex = response.customerReferenceTradeRegex;
        this.form.addFCCValidators('customerReference',
          Validators.compose([Validators.maxLength(this.custRefLength), Validators.pattern(this.custRefRegex)]), 0);
        this.form.addFCCValidators('beneficiaryReference', Validators.maxLength(this.custRefLength), 0);
      }
    });
    if (this.commonService.referenceId === undefined) {
      sessionStorage.removeItem(FccGlobalConstant.idempotencyKey);
    }
    if (this.mode === FccGlobalConstant.DRAFT_OPTION) {
      if (this.form.get(FccGlobalConstant.CUSTOMER_INSTRUCTION_TEXT) &&
        this.commonService.isNonEmptyValue(this.form.get(FccGlobalConstant.CUSTOMER_INSTRUCTION_TEXT).value)) {
        this.form.get(FccGlobalConstant.CUSTOMER_INSTRUCTION_TEXT)[FccGlobalConstant.PARAMS]['enteredCharCount'] =
          this.form.get(FccGlobalConstant.CUSTOMER_INSTRUCTION_TEXT).value.length;
      }
    }


  }

  ngOnDestroy() {
    if (this.form !== undefined && this.form.get(FccGlobalConstant.REMOVE_LABEL)) {
      this.form.get(FccGlobalConstant.REMOVE_LABEL)[this.params][this.rendered] = false;
    }
    this.stateService.setStateSection(FccGlobalConstant.SE_GENERAL_DETAILS, this.form);
    // Below changes causes, form state error
    // if( this.entityFetchEvent != null
    //   &&  this.entityFetchEvent != undefined) {
    // this.entityFetchEvent.entityFetched.unsubscribe();
    //}
  }

  updateQueryParam(paramName: string, paramValue: string) {
    const queryParams = { ...this.activatedRoute.snapshot.queryParams, [paramName]: paramValue };
    const newUrl = this.router.createUrlTree([], {
      relativeTo: this.activatedRoute,
      queryParams
    }).toString();

    this.location.replaceState(newUrl);
  }
  //   const currentUrl = this.router.url.split('?')[0]; // remove query string
  // this.router.navigate([currentUrl], {
  //   queryParams: { [paramName]: paramValue },
  //   queryParamsHandling: 'merge'
  // });

  // }
  //   updateQueryParam(paramName: string, paramValue: string) {
  //  const currentUrl = this.location.pathname;
  //  const newUrl = currentUrl + `?${paramName}=${paramValue}`;
  // //  this.location.replaceState(newUrl);
  //  this.location.replace(newUrl)
  // }


  initializeFormGroup() {
    const sectionName = "seSEFIGeneralDetails";
    this.form = this.stateService.getSectionData(sectionName);
    this.commonService.formatForm(this.form);
    this.getUserEntities();
    if (this.multiBankService.getEntityList().length > 0) {
      this.updateBanksAndReferences();
    } else {
      this.entityFetchEvent = this.multiBankService.entityFetched.subscribe(data => {
        if (data) {
          this.updateBanksAndReferences();
          this.setGeneralDetailsForm();
        }
      });
    }
    this.commonService.formatForm(this.form);
    this.setGeneralDetailsForm();
  }

  setGeneralDetailsForm() {
    // this.populateTopicOptions();
    this.getCorporateBanks();
    // this.getCorporateReferences();

    this.setActionRequiredFields();
  }

  onClickDeliverable_options() {
    this.patchFieldParameters(this.form.get('deliverable_options'), {
      options: this.deliverable_options
    });
    const option01 = this.form.get('deliverable_options').value === '01';
    const option02 = this.form.get('deliverable_options').value === '02';
    this.form.get('creditAcc')['params'].rendered = option01;
    this.form.get('creditAccIcons')['params'].rendered = option01;
    this.form.get('DebitAcc')['params'].rendered = option02;
    this.form.get('DebitAccIcons')['params'].rendered = option02;
  }
  updateBanksAndReferences() {
    this.getCorporateBanks();
    // this.getCorporateReferences();
  }

  setActionRequiredFields() {
    if (this.tnxId) {
      this.transactionDetailService.fetchTransactionDetails(
        this.getTnxIdForActionRequired(), this.productCode, false, this.subProductCode).subscribe(response => {
          const responseObj = response.body;
          if (responseObj) {
            this.parentTnxData = responseObj;
            // this.updateCustomerInstructions();
            // if (this.commonService.isnonEMptyString(this.form.get(FccGlobalConstant.TOPIC).value)) {
            //   this.initializeSubtopic(responseObj.sub_topic, responseObj.topic);
            // }

            if (this.parentTnxData && this.parentTnxData.applicant_reference) {
              if (this.mode === FccGlobalConstant.DRAFT_OPTION || this.commonService.isnewEventSaved) {
                this.form.get(FccGlobalConstant.ISSUER_REF_LIST).setValue(this.parentTnxData.applicant_reference);
              } else {
                this.form.get(FccGlobalConstant.ISSUER_REF_LIST).setValue('');
              }
            }
          }
        });
    }
  }

  getTnxIdForActionRequired() {
    let fetchTnxID = this.tnxId;
    if (this.mode === FccGlobalConstant.DRAFT_OPTION) {
      return fetchTnxID;
    }
    if (this.commonService.isnewEventSaved && this.commonService.eventId) {
      fetchTnxID = this.commonService.eventId;
    } else if (!this.commonService.isnewEventSaved) {
      fetchTnxID = this.tnxId;
    }
    return fetchTnxID;
  }

  onClickTypeSE() {
    const typeSE = this.form.get('typeSE').value;
    console.log(typeSE);
    const showSubSe = typeSE === '01';
    const showSubSeFI = typeSE === '02';
    const shareSubscription = typeSE === '03';
    this.form.get('typeSubSe')['params'].rendered = showSubSe;
    this.form.get('seSubTypeFI')['params'].rendered = showSubSeFI;
    if (shareSubscription) {
      this.setParams(['orderingAccountSS', 'fullNameSS', 'addressSS', 'telephoneNumberSS', 'unifiedCodeSS', 'stockNameSS', 'currencySS', 'subscriptionAmountSS', 'capitalIncreaseSS', 'subscriptionNumberofSharesSS', 'paidAmountSS', 'methodOfPaymentSS', 'customUnicodeSS'
      ], true, true);

      this.setParams(['titleshareSubscription', 'stockSymbolSS', 'remarksSS'], true, false);
    } else if (!showSubSe || !showSubSeFI || !shareSubscription) {
      this.resetAllFields();
    }
  }
  // onClickTypeSE() {
  //   const typeSE = this.form.get('typeSE').value;

  //   const showSubSe = typeSE === '01';
  //   const showSubSeFI = typeSE === '02';
  //   const shareSubscription = typeSE === '03';

  //   this.form.get('typeSubSe')['params'].rendered = showSubSe;
  //   this.form.get('seSubTypeFI')['params'].rendered = showSubSeFI;

  //   this.showSubSE = showSubSe;
  //   this.showSubSeFI = showSubSeFI;
  //   if (shareSubscription) {
  //     this.setParams(['orderingAccountSS', 'fullNameSS', 'addressSS', 'telephoneNumberSS', 'unifiedCodeSS', 'stockNameSS', 'currencySS', 'subscriptionAmountSS', 'capitalIncreaseSS', 'subscriptionNumberofSharesSS', 'paidAmountSS', 'methodOfPaymentSS', 'customUnicodeSS'
  //     ], true, true);

  //     this.setParams(['titleshareSubscription', 'stockSymbolSS', 'remarksSS'], true, false);
  //   } else if (!showSubSe || !showSubSeFI || !shareSubscription) {
  //     this.resetAllFields();
  //   }

  // }

  getNextTuesday(): Date {
    const today = new Date();
    const day = today.getDay();
    const daysUntilTuesday = (9 - day) % 7 || 7;
    const nextTuesday = new Date(today);
    nextTuesday.setDate(today.getDate() + daysUntilTuesday);
    return nextTuesday;
  }

  formatDate(date: Date): string {
    return date.toISOString().split('T')[0];
  }
  onBlurIssueDate() {
    const control = this.form.get('issueDate');
    if (!control) return;

    const selectedDate = new Date(control.value);
    const isTuesday = selectedDate.getDay() === 2;

    if (!isTuesday) {
      const nextTuesday = this.getNextTuesday();
      control.setValue(this.formatDate(nextTuesday));
      this.form.get('issueDate').setErrors({ invalid: true });

    } else {

    }
  }




  setParams(fields: string[], rendered: boolean, required: boolean) {
    fields.forEach(field => {
      const ctrl = this.form.get(field);
      if (ctrl?.['params']) {
        ctrl['params'].rendered = rendered;
        ctrl['params'].required = required;
      }
    });
  }

  resetAllFields() {
    const allFields = [
      'strikeRate', 'expiryDate', 'premiumDate', 'deliverable_options',
      'premiumAmount', 'transactionAmount', 'optionType',
      'optionStyle', 'cutOffTime', 'putCCYcurrSold', 'CallCCYcurrBuy',
      'fxDerivative', 'swapDeals', 'creditAcc', 'creditAccIcons', 'forwardDeals',
      'DebitAcc', 'DebitAccIcons', 'dealerName', 'rate',
      'accountNumber', 'secureNameEuroBuy', 'secureNameEuroSell', 'IsinNoEuroSell', 'IsinNoEuroBuy', 'euroFaceAmountBuy', 'euroFaceAmountSell',
      'tradeDateEuroSell', 'tradeDateEuroBuy', 'settlementDateEuroBuy', 'settlementDateEuroSell', 'maturityDateEuroBuy', 'maturityDateEuroSell',
      'couponEuroBuy', 'couponEuroSell', 'dealPriceEuroSell', 'dealPriceEuroBuy',
      'totalSettlementAmountSell', 'totalSettlementAmountBuy', 'counterpartyNameEuroBuy', 'counterpartyNameEuroSell', 'counterpartySettlementDetailsEuroSell',
      'counterpartySettlementDetailsEuroBuy',
      'ratingEuroSell', 'ratingEuroBuy', 'mobileNumberEuroSell', 'mobileNumberEuroBuy', 'maximumAmountAvailable', 'purchasedSecurities',
      'counterpartyContactDetails', 'noteEuroBondSell', 'noteEuroBondBuy', 'orderCleanPrice', 'pleaseSpecify',
      'customerPhoneNumberEuroSell', 'customerPhoneNumberEuroBuy', 'euroBondSell', 'euroBondBuy', 'euroBuyAccNumber', 'euroSellAccountNumber', 'faceValue', 'telephoneNumber', 'issueDate', 'noteATBAR', 'noteBTBAR', 'noteCTBAR', 'noteContact',
      'remarksTBAR', 'sectionTBAR', 'maturityDateTBAR', 'faceValueTBAR', 'rateTBAR', 'debitAccTBAR', 'debitAccTBARIcons', 'telephoneNumberTBAR', 'emailTBAR',
      'treasuryBondType', 'auctionDate', 'faceValueTBAUCR', 'rateTBAUCR', 'debitAccTBAUCR', 'debitAccTBAUCRIcons', 'unifiedCodeTBAUCR', 'bookKeeperNameTBAUCR', 'bookKeeperUnifiedCodeTBAUCR', 'emailTBAUCR', 'telephoneNumberTBAUCR', 'titleAuctionBond', 'noteATBAUCR', 'noteBTBAUCR', 'noteCTBAUCR', 'noteDTBAUCR', 'noteContactTBAUCR', 'remarksTBAUCR'
      , 'treasuryBillMaturityDate', 'buySell', 'faceValueTBS', 'rateTBS', 'debitAccTBS', 'debitAccTBSIcons', 'emailTBS', 'telephoneNumberTBS', 'remarksTBS', 'noteATBS', 'noteBTBS', 'noteContactTBS', 'buySellTitle', 'titleTreasuryBillSecondary'
      , 'settlementDateTBS', 'issueDateTBSM', 'settlementDateTBSM', 'treasuryBillMaturityDateTBSM', 'treasuryBillDealDate', 'buySellTBSM', 'faceValueTBSM', 'rateTBSM', 'debitAccTBSM', 'debitAccTBSMIcons', 'unifiedCodeTBSM', 'bookKeeperNameTBSM', 'bookKeeperUnifiedCodeTBSM', 'emailTBSM', 'telephoneNumberTBSM', 'remarksTBSM', 'noteATBSM', 'noteBTBSM', 'noteCTBSM', 'noteContactTBSM', 'titleTreasuryBondSecondary', 'buySellTitleTBSM'
      , 'stockSymbolSS', 'remarksSS', 'titleshareSubscription', 'orderingAccountSS', 'fullNameSS', 'addressSS', 'telephoneNumberSS', 'unifiedCodeSS', 'stockNameSS', 'currencySS', 'subscriptionAmountSS', 'capitalIncreaseSS', 'subscriptionNumberofSharesSS', 'paidAmountSS', 'methodOfPaymentSS', 'customUnicodeSS'
      , 'titleSwapDeals', 'dealerNameSwap', 'debitAccNL', 'debitAccIconsNL', 'creditAccNL', 'creditAccIconsNL', 'tradeDateNL', 'rateNL', 'debitAccFL', 'debitAccIconsFL', 'creditAccFL', 'creditAccIconsFL', 'tradeDateFL', 'rateFL'

    ];

    this.setParams(allFields, false, false);
  }

  onClickPutCCYcurrSold() {
    this.patchFieldParameters(this.form.get('putCCYcurrSold'), {
      options: this.currencyList
    });
  }
  onClickCallCCYcurrBuy() {
    this.patchFieldParameters(this.form.get('CallCCYcurrBuy'), {
      options: this.currencyList
    });

  }

  onClickTypeSubSe() {
    this.patchFieldParameters(this.form.get('typeSubSe'), {
      options: this.optionsForTypeSe
    });
    const type = this.form.get('typeSubSe').value != '' ? this.form.get('typeSubSe').value : 'SEFI';
    // this.subProductCode = type;
    // this.updateQueryParam('subProductCode', type);
    let routeParams: any = localStorage.getItem('routeparams');
    routeParams = JSON.parse(routeParams);
    routeParams.subProductCode = type;
    // localStorage.removeItem('routeParams')
    localStorage.setItem('routeparams',JSON.stringify(routeParams))
    // console.log(routeParams);
    this.form.get('subProdCode').setValue(type);
    this.form.get('seSubTypeFI').setValue("")
    this.showSubSE = true;
    this.showSubSeFI = false;

    this.resetAllFields();

    if (type === this.fxDerivative.DEL) {
      this.setParams([
        'strikeRate', 'expiryDate', 'premiumDate', 'deliverable_options',
        'premiumAmount', 'transactionAmount', 'optionType',
        'optionStyle', 'cutOffTime'
      ], true, true);
      this.onClickDeliverable_options()
      this.setParams(['putCCYcurrSold', 'CallCCYcurrBuy', 'fxDerivative'], true, false);
    } else if (type === this.fxDerivative.SFWD) {
      this.setParams([
        'creditAcc', 'creditAccIcons', 'DebitAcc', 'DebitAccIcons',
        'dealerName', 'rate'
      ], true, true);

      this.setParams(['forwardDeals'], true, false);
    } else if (type === this.fxDerivative.SSWAP) {
      this.setParams(['debitAccNL', 'debitAccIconsNL', 'creditAccNL', 'creditAccIconsNL', 'tradeDateNL', 'rateNL', 'debitAccFL', 'debitAccIconsFL', 'creditAccFL', 'creditAccIconsFL', 'tradeDateFL', 'rateFL'

      ], true, true);
      this.setParams(['titleSwapDeals', 'dealerNameSwap'], true, false);

    }
  }


  updateParams(type) {
    Object.keys(this.typeFieldMap).forEach(key => {
      const isActive = key === type;
      const { trueFields, falseFields } = this.typeFieldMap[key];

      this.setParams(trueFields, isActive, true);
      this.setParams(falseFields, isActive, false);
    });
  }

  onClickSeSubTypeFI() {
    this.patchFieldParameters(this.form.get('seSubTypeFI'), {
      options: this.optionsForTypeFi
    });
    const type = this.form.get('seSubTypeFI').value;
    this.form.get('typeSubSe').setValue('')
    this.form.get('subProdCode').setValue(type);
    // this.subProductCode = type;
    // this.updateQueryParam('subProductCode', type);
     let routeParams: any = localStorage.getItem('routeparams');
    routeParams = JSON.parse(routeParams);
    routeParams.subProductCode = type;
    // localStorage.removeItem('routeParams')
    localStorage.setItem('routeparams',JSON.stringify(routeParams))
    this.showSubSE = false;
    this.showSubSeFI = true;

    this.resetAllFields();
    // this.updateParams(type)
    if (type === this.fixedIncome.EBBO) {
      this.setParams([
        'euroBuyAccNumber', 'euroBuyAccNumberIcons', 'secureNameEuroBuy', 'IsinNoEuroBuy', 'euroFaceAmountBuy',
        'tradeDateEuroBuy', 'settlementDateEuroBuy', 'maturityDate', 'couponEuroBuy', 'dealPriceEuroBuy',
        'totalSettlementAmountBuy', 'counterpartyNameEuroBuy', 'counterpartySettlementDetailsEuroBuy',
        'ratingEuroBuy', 'mobileNumberEuroBuy', 'maximumAmountAvailable', 'purchasedSecurities'
      ], true, true);

      this.setParams([
        'counterpartyContactDetails', 'noteEuroBondBuy', 'orderCleanPrice',
        'pleaseSpecify', 'customerPhoneNumberEuroBuy', 'euroBondBuy'
      ], true, false);
    } else if (type === this.fixedIncome.EBSO) {
      this.setParams([
        'euroSellAccountNumber', 'euroSellAccountNumberIcons', 'secureNameEuroSell', 'IsinNoEuroSell', 'euroFaceAmountSell',
        'tradeDateEuroSell', 'settlementDateEuroSell', 'maturityDate', 'couponEuroSell', 'dealPriceEuroSell',
        'totalSettlementAmountSell', 'counterpartyNameEuroSell', 'counterpartySettlementDetailsEuroSell',
        'ratingEuroSell', 'mobileNumberEuroSell', 'faceValue'
      ], true, true);
      this.setParams([
        'counterpartyContactDetails', 'noteEuroBondSell', 'orderCleanPrice',
        'pleaseSpecify', 'customerPhoneNumberEuroSell', 'euroBondSell'
      ], true, false);
    } else if (type === this.fixedIncome.TBIA) {
      this.setParams([
        'maturityDateTBAR', 'issueDate', 'faceValueTBAR', 'rateTBAR', 'debitAccTBAR', 'debitAccTBARIcons', 'telephoneNumberTBAR', 'emailTBAR'
      ], true, true);

      this.setParams([
        'noteATBAR', 'noteBTBAR', 'noteCTBAR', 'noteContact',
        'remarksTBAR', 'sectionTBAR'
      ], true, false);
    } else if (type === this.fixedIncome.TBSI) {
      this.setParams(['treasuryBillMaturityDate', 'settlementDateTBS', 'buySell', 'faceValueTBS', 'rateTBS', 'debitAccTBS', 'debitAccTBSIcons', 'emailTBS', 'telephoneNumberTBS', 'remarksTBS'
      ], true, true);


      this.setParams(['noteATBS', 'noteBTBS', 'noteContactTBS', 'buySellTitle', 'titleTreasuryBillSecondary'
      ], true, false);

    }
    else if (type === this.fixedIncome.TBOA) {
      this.setParams(['treasuryBondType', 'auctionDate', 'faceValueTBAUCR', 'rateTBAUCR', 'debitAccTBAUCR', 'debitAccTBAUCRIcons', 'unifiedCodeTBAUCR', 'bookKeeperNameTBAUCR', 'bookKeeperUnifiedCodeTBAUCR', 'emailTBAUCR', 'telephoneNumberTBAUCR'
      ], true, true);


      this.setParams(['titleAuctionBond', 'noteATBAUCR', 'noteBTBAUCR', 'noteCTBAUCR', 'noteDTBAUCR', 'noteContactTBAUCR', 'remarksTBAUCR'
      ], true, false);

    }
    else if (type === this.fixedIncome.TBSO) {
      this.setParams(['issueDateTBSM', 'settlementDateTBSM', 'treasuryBillMaturityDateTBSM', 'treasuryBillDealDate', 'buySellTBSM', 'faceValueTBSM', 'rateTBSM', 'debitAccTBSM', 'debitAccTBSMIcons', 'unifiedCodeTBSM', 'bookKeeperNameTBSM', 'bookKeeperUnifiedCodeTBSM', 'emailTBSM', 'telephoneNumberTBSM', 'remarksTBSM'
      ], true, true);


      this.setParams(['noteATBSM', 'noteBTBSM', 'noteCTBSM', 'noteContactTBSM', 'titleTreasuryBondSecondary', 'buySellTitleTBSM'
      ], true, false);

    }
  }



  //  onBlurStrikeRate() {
  //       const strikeRate = this.form.get('strikeRate').value;
  //       const NUMBER_REGEX_Decimal = /^\d{1,15}(\.\d{1,6})?$/;
  //       if (strikeRate !== '' && this.commonService.isNonEmptyValue(strikeRate))
  //       {
  //         const isOriginalFieldValid =
  //         (strikeRate).match(NUMBER_REGEX_Decimal);
  //         const numberOfOriginals = parseFloat(strikeRate);
  //         if (!isOriginalFieldValid || (numberOfOriginals < FccGlobalConstant.ZERO))
  //         {
  //           this.form.get('strikeRate').setErrors( { invalid: true } );

  //         }
  //       }
  //     }
  //  onBlurPremiumAmount() {
  //       const strikeRate = this.form.get('premiumAmount').value;

  //       if (strikeRate !== '' && this.commonService.isNonEmptyValue(strikeRate))
  //       {
  //         const isOriginalFieldValid =
  //         (strikeRate).match(FccGlobalConstant.NUMBER_REGEX);
  //         const numberOfOriginals = parseFloat(strikeRate);
  //         if (!isOriginalFieldValid || (numberOfOriginals < FccGlobalConstant.ZERO))
  //         {
  //           this.form.get('premiumAmount').setErrors( { invalid: true } );

  //         }
  //       }
  //     }
  //  onBlurTransactionAmount() {
  //       const strikeRate = this.form.get('transactionAmount').value;

  //       if (strikeRate !== '' && this.commonService.isNonEmptyValue(strikeRate))
  //       {
  //         const isOriginalFieldValid =
  //         (strikeRate).match(FccGlobalConstant.NUMBER_REGEX);
  //         const numberOfOriginals = parseFloat(strikeRate);
  //         if (!isOriginalFieldValid || (numberOfOriginals < FccGlobalConstant.ZERO))
  //         {
  //           this.form.get('transactionAmount').setErrors( { invalid: true } );

  //         }
  //       }
  //     }
  //  onBlurRate() {
  //       const strikeRate = this.form.get('rate').value;

  //       if (strikeRate !== '' && this.commonService.isNonEmptyValue(strikeRate))
  //       {
  //         const isOriginalFieldValid =
  //         (strikeRate).match(FccGlobalConstant.NUMBER_REGEX);
  //         const numberOfOriginals = parseFloat(strikeRate);
  //         if (!isOriginalFieldValid || (numberOfOriginals < FccGlobalConstant.ZERO))
  //         {
  //           this.form.get('rate').setErrors( { invalid: true } );

  //         }
  //       }
  //     }
  //  onBlurRateNL() {
  //       const strikeRate = this.form.get('rateNL').value;

  //       if (strikeRate !== '' && this.commonService.isNonEmptyValue(strikeRate))
  //       {
  //         const isOriginalFieldValid =
  //         (strikeRate).match(FccGlobalConstant.NUMBER_REGEX);
  //         const numberOfOriginals = parseFloat(strikeRate);
  //         if (!isOriginalFieldValid || (numberOfOriginals < FccGlobalConstant.ZERO))
  //         {
  //           this.form.get('rateNL').setErrors( { invalid: true } );

  //         }
  //       }
  //     }
  //  onBlurRateFL() {
  //       const strikeRate = this.form.get('rateFL').value;

  //       if (strikeRate !== '' && this.commonService.isNonEmptyValue(strikeRate))
  //       {
  //         const isOriginalFieldValid =
  //         (strikeRate).match(FccGlobalConstant.NUMBER_REGEX);
  //         const numberOfOriginals = parseFloat(strikeRate);
  //         if (!isOriginalFieldValid || (numberOfOriginals < FccGlobalConstant.ZERO))
  //         {
  //           this.form.get('rateFL').setErrors( { invalid: true } );

  //         }
  //       }
  //     }
  //  onBlurFaceAmountUnit() {
  //       const strikeRate = this.form.get('faceAmountUnit').value;

  //       if (strikeRate !== '' && this.commonService.isNonEmptyValue(strikeRate))
  //       {
  //         const isOriginalFieldValid =
  //         (strikeRate).match(FccGlobalConstant.NUMBER_REGEX);
  //         const numberOfOriginals = parseFloat(strikeRate);
  //         if (!isOriginalFieldValid || (numberOfOriginals < FccGlobalConstant.ZERO))
  //         {
  //           this.form.get('faceAmountUnit').setErrors( { invalid: true } );

  //         }
  //       }
  //     }
  //  onBlurCoupon() {
  //       const strikeRate = this.form.get('coupon').value;

  //       if (strikeRate !== '' && this.commonService.isNonEmptyValue(strikeRate))
  //       {
  //         const isOriginalFieldValid =
  //         (strikeRate).match('^\\d+(\\.\\d+)?%?$');
  //         const numberOfOriginals = parseFloat(strikeRate);
  //         if (!isOriginalFieldValid || (numberOfOriginals < FccGlobalConstant.ZERO))
  //         {
  //           this.form.get('coupon').setErrors( { invalid: true } );

  //         }
  //       }
  //     }
  //  onBlurDealPrice() {
  //       const strikeRate = this.form.get('dealPrice').value;

  //       if (strikeRate !== '' && this.commonService.isNonEmptyValue(strikeRate))
  //       {
  //         const isOriginalFieldValid =
  //         (strikeRate).match(FccGlobalConstant.NUMBER_REGEX);
  //         const numberOfOriginals = parseFloat(strikeRate);
  //         if (!isOriginalFieldValid || (numberOfOriginals < FccGlobalConstant.ZERO))
  //         {
  //           this.form.get('dealPrice').setErrors( { invalid: true } );

  //         }
  //       }
  //     }
  //  onBlurPleaseSpecify() {
  //       const strikeRate = this.form.get('pleaseSpecify').value;

  //       if (strikeRate !== '' && this.commonService.isNonEmptyValue(strikeRate))
  //       {
  //         const isOriginalFieldValid =
  //         (strikeRate).match(FccGlobalConstant.NUMBER_REGEX);
  //         const numberOfOriginals = parseFloat(strikeRate);
  //         if (!isOriginalFieldValid || (numberOfOriginals < FccGlobalConstant.ZERO))
  //         {
  //           this.form.get('pleaseSpecify').setErrors( { invalid: true } );

  //         }
  //       }
  //     }
  //  onBlurCustomerPhoneNumber() {
  //       const strikeRate = this.form.get('customerPhoneNumber').value;

  //       if (strikeRate !== '' && this.commonService.isNonEmptyValue(strikeRate))
  //       {
  //         const isOriginalFieldValid =
  //         (strikeRate).match(FccGlobalConstant.NUMBER_REGEX);
  //         const numberOfOriginals = parseFloat(strikeRate);
  //         if (!isOriginalFieldValid || (numberOfOriginals < FccGlobalConstant.ZERO))
  //         {
  //           this.form.get('customerPhoneNumber').setErrors( { invalid: true } );

  //         }
  //       }
  //     }
  onClickEuroBuyAccNumberIcons(_event: any) {
    let entityName = this.form.get('applicantName')?.value ?? this.form.get('applicantEntity')?.value;
    // const entityName = this.form.get('applicantName')?.value ?? this.form.get('applicantEntity')?.value ?? this.form.get('applicantEntity')?.value?.label;
    this.getTransferFromLookup(this.form, this.childProductMode, 'creditAcc', entityName);
  }
  onClickCreditAccIcons(_event: any) {
    let entityName = this.form.get('applicantName')?.value ?? this.form.get('applicantEntity')?.value;
    // const entityName = this.form.get('applicantName')?.value ?? this.form.get('applicantEntity')?.value ?? this.form.get('applicantEntity')?.value?.label;
    this.getTransferFromLookup(this.form, this.childProductMode, 'creditAcc', entityName);
  }
  onClickDebitAccTBARIcons(_event: any) {
    let entityName = this.form.get('applicantName')?.value ?? this.form.get('applicantEntity')?.value;
    // const entityName = this.form.get('applicantName')?.value ?? this.form.get('applicantEntity')?.value ?? this.form.get('applicantEntity')?.value?.label;
    this.getTransferFromLookup(this.form, this.childProductMode, 'debitAccTBAR', entityName);
  }
  onClickDebitAccIconsNL(_event: any) {
    let entityName = this.form.get('applicantName')?.value ?? this.form.get('applicantEntity')?.value;
    this.getTransferFromLookup(this.form, this.childProductMode, 'debitAccNL', entityName);
  }
  onClickCreditAccIconsFL(_event: any) {
    let entityName = this.form.get('applicantName')?.value ?? this.form.get('applicantEntity')?.value;
    this.getTransferFromLookup(this.form, this.childProductMode, 'creditAccFL', entityName);
  }
  onClickDebitAccIconsFL(_event: any) {
    let entityName = this.form.get('applicantName')?.value ?? this.form.get('applicantEntity')?.value;
    this.getTransferFromLookup(this.form, this.childProductMode, 'debitAccFL', entityName);
  }
  onClickCreditAccIconsNL(_event: any) {
    let entityName = this.form.get('applicantName')?.value ?? this.form.get('applicantEntity')?.value;
    this.getTransferFromLookup(this.form, this.childProductMode, 'creditAccNL', entityName);
  }
  onClickAccountNumberIcons(_event: any) {
    const entityName = this.form.get('applicantName')?.value ?? this.form.get('applicantEntity')?.value ?? this.form.get('applicantEntity')?.value?.label;
    this.getTransferFromLookup(this.form, this.childProductMode, 'accountNumber', entityName);
  }
  onClickDebitAccIcons(_event: any) {
    const entityName = this.form.get('applicantName')?.value ?? this.form.get('applicantEntity')?.value ?? this.form.get('applicantEntity')?.value?.label;
    this.getTransferFromLookup(this.form, this.childProductMode, 'DebitAcc', entityName);
  }
  onClickIssuerReferenceList() {
    this.setIssuerReferenceList()
  }
  onClickOptionType() {
    this.patchFieldParameters(this.form.get('optionType'), { options: this.optionType });
  }
  onClickOptionStyle() {
    this.patchFieldParameters(this.form.get('optionStyle'), { options: this.optionStyle });
  }
  onClickCutOffTime() {
    this.patchFieldParameters(this.form.get('cutOffTime'), { options: this.cutOffTime });
  }
  getTransferFromLookup(form, childContext = false, requestType: any, entityName: any) {
    let productCode;
    let subProductCode;
    if (!childContext) {
      productCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT);
      subProductCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.SUB_PRODUCT_CODE);
    } else {
      productCode = this.commonService.getChildParametersFromKey(FccGlobalConstant.BULK_CHILD_PRODUCT_CODE);
      subProductCode = this.commonService.getChildParametersFromKey(FccGlobalConstant.BULK_CHILD_SUBPRODUCT_CODE);
    }
    const bankName = form.get('seBankNameList').value;
    this.accountLookupService.fetchAccountDetails(form, productCode, subProductCode, entityName,
      bankName, FccGlobalConstant.USER_ACCOUNT, childContext, requestType);
  }



  onClickApplicantEntity() {
    this.getCorporateBanks();
  }

  getUserEntities() {
    this.updateUserEntities();
  }

  async updateUserEntities() {

    if (!this.multiBankService.getEntityList().length) {
      await this.multiBankService.multiBankAPI(this.productCode, this.subProductCode);
    }
    this.entities = [];
    this.multiBankService.getEntityList().forEach(entity => {
      this.entities.push(entity);
    });
    const valObj = this.dropdownAPIService.getDropDownFilterValueObj(this.entities, FccGlobalConstant.APPLICANT_ENTITY, this.form);
    if (valObj && valObj[this.VALUE] && !this.taskService.getTaskEntity()) {
      this.form.get(FccGlobalConstant.APPLICANT_ENTITY).patchValue(valObj[this.VALUE]);
    } else if (this.taskService.getTaskEntity()) {
      this.form.get('applicantEntity').patchValue(this.taskService.getTaskEntity());
      if (this.commonService.isNonEmptyField(FccGlobalConstant.APPLICANT_NAME, this.form) &&
        this.commonService.isEmptyValue(this.form.get(FccGlobalConstant.APPLICANT_NAME).value)) {
        this.form.get('applicantName').setValue(this.taskService.getTaskEntity().name);
      }
    }
    if (this.entities.length === 0) {

      this.form.get(FccGlobalConstant.APPLICANT_NAME)[this.params].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
      if (this.form.get(FccGlobalConstant.APPLICANT_ENTITY)) {
        this.form.get(FccGlobalConstant.APPLICANT_ENTITY)[this.params][this.rendered] = false;
        this.setMandatoryField(this.form, FccGlobalConstant.APPLICANT_ENTITY, false);
        this.form.get(FccGlobalConstant.APPLICANT_ENTITY).clearValidators();
        this.form.get(FccGlobalConstant.APPLICANT_ENTITY).updateValueAndValidity();
      }

      if (this.commonService.isNonEmptyField(FccGlobalConstant.APPLICANT_NAME, this.form) &&
        (this.form.get(FccGlobalConstant.APPLICANT_NAME).value === undefined ||
          this.form.get(FccGlobalConstant.APPLICANT_NAME).value === null ||
          this.form.get(FccGlobalConstant.APPLICANT_NAME).value === FccGlobalConstant.EMPTY_STRING)) {
        this.corporateCommonService.getValues(this.fccGlobalConstantService.corporateDetails).subscribe(response => {
          if (response.status === this.responseStatusCode) {
            this.corporateDetails = response.body;
            if (this.commonService.isNonEmptyField(FccGlobalConstant.APPLICANT_NAME, this.form) &&
              this.commonService.isEmptyValue(this.form.get(FccGlobalConstant.APPLICANT_NAME).value)) {
              this.form.get(FccGlobalConstant.APPLICANT_NAME).setValue(this.corporateDetails.name);
            }
          }
        });

      }

      this.updateBanksAndReferences();
      this.form.get(FccGlobalConstant.APPLICANT_NAME)[this.params][this.readonly] = true;
    } else if (this.entities.length === 1) {
      this.form.get(FccGlobalConstant.APPLICANT_ENTITY)[this.params][FccGlobalConstant.REQUIRED] = true;
      this.form.get(FccGlobalConstant.APPLICANT_ENTITY)[this.params][FccGlobalConstant.RENDERED] = true;
      this.form.get(FccGlobalConstant.APPLICANT_ENTITY).setValue({
        label: this.entities[0].value.label, name: this.entities[0].value.name,
        shortName: this.entities[0].value.shortName
      });
      this.form.get(FccGlobalConstant.APPLICANT_ENTITY)[this.params][this.readonly] = true;
      this.multiBankService.setCurrentEntity(this.entities[0].value.name);
      this.updateBanksAndReferences();
      this.hideApplicantName();
    } else if (this.entities.length > 1) {
      this.form.get(FccGlobalConstant.APPLICANT_ENTITY)[this.params][FccGlobalConstant.REQUIRED] = true;
      this.form.get(FccGlobalConstant.APPLICANT_ENTITY)[this.params][FccGlobalConstant.RENDERED] = true;
      this.hideApplicantName();
    }
    this.patchFieldParameters(this.form.get(FccGlobalConstant.APPLICANT_ENTITY), { options: this.entities });
  }

  getCorporateBanks() {
    let entityName;
    if (this.form.get(FccGlobalConstant.APPLICANT_ENTITY).value && this.mode !== FccGlobalConstant.VIEW_MODE) {
      this.selectedEntity = this.form.get(FccGlobalConstant.APPLICANT_ENTITY).value;
      if (typeof this.selectedEntity === 'object' && this.selectedEntity) {
        entityName = this.selectedEntity.shortName;
        this.selectedEntity = this.selectedEntity.shortName;
      }

      /**
       * Adding this code because the entity Name is used in this.multiBankService.setCurrentEntity,
       * to fetch bankList from this.entityBankMap.
       * this.entityBankMap has key as Name rather than the abbv_name/shortName.
       * Ideally this needs to be corrected in the map to use abbv_name as key.
       *
       */
      if (entityName === undefined) {
        this.entities.forEach(entity => {
          if (entity.value.shortName === this.selectedEntity) {
            entityName = entity.value.name;
          }
        });
      }

      if (this.mode === FccGlobalConstant.DRAFT_OPTION && this.tnxTypeCode === '01') {
        this.multiBankService.setCurrentEntity(entityName);
      } else {
        this.multiBankService.setCurrentEntity(this.selectedEntity);
      }
    } else {
      const valobj = this.dropdownAPIService.getDropDownFilterValueObj(this.entities, 'applicantEntity', this.form);
      if (valobj && valobj[FccGlobalConstant.VALUE] && !this.taskService.getTaskEntity()) {
        this.multiBankService.setCurrentEntity(valobj[FccGlobalConstant.VALUE].name);
      }
    }
    this.setBankNameList();
    const defaultFirst = (this.corporateBanks && this.corporateBanks.length === 1) ? true : false;
    const val = this.dropdownAPIService.getInputDropdownValue(this.corporateBanks,
      FccGlobalConstant.SE_BANK_NAME_LIST, this.form, defaultFirst);
    this.patchFieldParameters(this.form.get(FccGlobalConstant.SE_BANK_NAME_LIST), { options: this.corporateBanks });
    if (val && this.commonService.isnonEMptyString(val)) {
      this.form.get(FccGlobalConstant.SE_BANK_NAME_LIST).setValue(val);
    }
    if (this.corporateBanks.length === 1) {
      this.form.get(FccGlobalConstant.SE_BANK_NAME_LIST)[FccGlobalConstant.PARAMS][this.disabled] = true;
    } else {
      this.form.get(FccGlobalConstant.SE_BANK_NAME_LIST)[FccGlobalConstant.PARAMS][this.disabled] = false;
    }
    if (val && this.commonService.isnonEMptyString(val)) {
      if (this.mode === FccGlobalConstant.DRAFT_OPTION && this.tnxTypeCode === '01') {
        this.multiBankService.setCurrentBank(val, entityName);
      } else {
        this.multiBankService.setCurrentBank(val);
      }
    }
    if (this.taskService.getTaskBank()) {
      if (this.corporateBanks && this.corporateBanks.length === 1) {
        this.form.get('seBankNameList').setValue(this.taskService.getTaskBank().value);
        this.multiBankService.setCurrentBank(this.taskService.getTaskBank().value);
      } else if (this.corporateBanks && this.corporateBanks.length > 1
        && val && this.commonService.isnonEMptyString(val)) {
        const filteredBank = this.corporateBanks.filter(rec => rec.value === val);
        if (filteredBank && filteredBank.length > 0) {
          this.taskService.setTaskBank(filteredBank[0]);
          this.form.get('seBankNameList').setValue(this.taskService.getTaskBank().value);
          this.multiBankService.setCurrentBank(this.taskService.getTaskBank().value);
        }
      }
    } else {
      // this.taskService.setTaskBank(this.corporateBanks[0]);
      // Creating issue in case of multibank customer. So checking multibank and if not setting first as default
      if (val && this.commonService.isnonEMptyString(val)) {
        const filteredBank = this.corporateBanks.filter(rec => rec.value === val);
        if (filteredBank && filteredBank.length > 0) {
          this.taskService.setTaskBank(filteredBank[0]);
        } else if (this.corporateBanks && this.corporateBanks.length === 1) {
          this.taskService.setTaskBank(this.corporateBanks[0]);
        }
      } else if (this.corporateBanks && this.corporateBanks.length === 1) {
        this.taskService.setTaskBank(this.corporateBanks[0]);
      }
    }
    if (this.mode === FccGlobalConstant.VIEW && (this.operation === FccGlobalConstant.LIST_INQUIRY
      || this.operation === FccGlobalConstant.PREVIEW)) {
      const valObj = { label: String, value: String };
      const valueDisplayed = this.dropdownAPIService
        .getDropDownFilterValueObj(this.corporateBanks, FccGlobalConstant.SE_BANK_NAME_LIST, this.form);
      if (valueDisplayed !== undefined && valueDisplayed[FccGlobalConstant.LABEL] !== undefined) {
        valObj.label = valueDisplayed[FccGlobalConstant.LABEL];
        if (valObj) {
          this.form.get(FccGlobalConstant.SE_BANK_NAME_LIST).setValue(valObj.label);
        }
      }
    }
    if (this.mode === FccGlobalConstant.VIEW && (this.operation === FccGlobalConstant.LIST_INQUIRY
      || this.operation === FccGlobalConstant.PREVIEW)) {
      const valObj = { label: String, value: String };
      const valueDisplayed = this.dropdownAPIService
        .getDropDownFilterValueObj(this.corporateBanks, FccGlobalConstant.SE_BANK_NAME_LIST, this.form);
      if (valueDisplayed !== undefined && valueDisplayed[FccGlobalConstant.LABEL] !== undefined) {
        valObj.label = valueDisplayed[FccGlobalConstant.LABEL];
        if (valObj) {
          this.form.get(FccGlobalConstant.SE_BANK_NAME_LIST).setValue(valObj.label);
        }
      }
    }
  }

  setBankNameList() {
    if (this.nameOrAbbvName === 'abbv_name') {
      this.corporateBanks = [];
      this.multiBankService.getBankList().forEach(bank => {
        bank.label = bank.value;
        this.corporateBanks.push(bank);
      });
    } else {
      this.corporateBanks = [];
      this.multiBankService.getBankList().forEach(bank => {
        this.corporateBanks.push(bank);
      });
    }
  }

  getCorporateReferences() {
    // this.patchFieldParameters(this.form.get(FccGlobalConstant.ISSUER_REF_LIST), { options: [] });
    this.entityName = this.form.get(FccGlobalConstant.APPLICANT_ENTITY).value.shortName;
    if (this.entityName === '') {
      this.form.get(FccGlobalConstant.ISSUER_REF_LIST)[this.params][this.readonly] = true;
    } else {
      this.form.get(FccGlobalConstant.ISSUER_REF_LIST)[this.params][this.readonly] = false;
    }
    this.setIssuerReferenceList();
  }


  hideApplicantName() {
    this.form.get(FccGlobalConstant.APPLICANT_NAME)[this.params][this.rendered] = false;
    this.setMandatoryField(this.form, FccGlobalConstant.APPLICANT_NAME, false);
    this.form.get(FccGlobalConstant.APPLICANT_NAME).clearValidators();
    this.form.get(FccGlobalConstant.APPLICANT_NAME).updateValueAndValidity();
    this.form.get(FccGlobalConstant.APPLICANT_ENTITY).updateValueAndValidity();
  }

  //   onClickPhraseIcon(event: any, key: any) {
  //     this.phrasesService.getPhrasesDetails(this.form, FccGlobalConstant.PRODUCT_SE, key, '', true);
  //   }

  // getCorporateBanks() {
  //   let entityName;
  //   if (this.form.get(FccGlobalConstant.APPLICANT_ENTITY).value && this.mode !== FccGlobalConstant.VIEW_MODE) {
  //     this.selectedEntity = this.form.get(FccGlobalConstant.APPLICANT_ENTITY).value;
  //     if (typeof this.selectedEntity === 'object' && this.selectedEntity) {
  //       entityName = this.selectedEntity.shortName;
  //       this.selectedEntity = this.selectedEntity.shortName;
  //     }

  //     /**
  //      * Adding this code because the entity Name is used in this.multiBankService.setCurrentEntity,
  //      * to fetch bankList from this.entityBankMap.
  //      * this.entityBankMap has key as Name rather than the abbv_name/shortName.
  //      * Ideally this needs to be corrected in the map to use abbv_name as key.
  //      *
  //      */
  //     if (entityName === undefined) {
  //       this.entities.forEach(entity => {
  //         if (entity.value.shortName === this.selectedEntity) {
  //           entityName = entity.value.name;
  //         }
  //       });
  //     }

  //     if (this.mode === FccGlobalConstant.DRAFT_OPTION && this.tnxTypeCode === '01') {
  //       this.multiBankService.setCurrentEntity(entityName);
  //     } else {
  //       this.multiBankService.setCurrentEntity(this.selectedEntity);
  //     }
  //   } else {
  //     const valobj = this.dropdownAPIService.getDropDownFilterValueObj(this.entities, 'applicantEntity', this.form);
  //     if (valobj && valobj[FccGlobalConstant.VALUE] && !this.taskService.getTaskEntity()) {
  //       this.multiBankService.setCurrentEntity(valobj[FccGlobalConstant.VALUE].name);
  //     }
  //   }
  //   this.setBankNameList();
  //   const defaultFirst = (this.corporateBanks && this.corporateBanks.length === 1) ? true : false;
  //   const val = this.dropdownAPIService.getInputDropdownValue(this.corporateBanks,
  //     FccGlobalConstant.SE_BANK_NAME_LIST, this.form, defaultFirst);
  //   this.patchFieldParameters(this.form.get(FccGlobalConstant.SE_BANK_NAME_LIST), { options: this.corporateBanks });
  //   if (val && this.commonService.isnonEMptyString(val)) {
  //     this.form.get(FccGlobalConstant.SE_BANK_NAME_LIST).setValue(val);
  //   }
  //   if (this.corporateBanks.length === 1) {
  //     this.form.get(FccGlobalConstant.SE_BANK_NAME_LIST)[FccGlobalConstant.PARAMS][this.disabled] = true;
  //   } else {
  //     this.form.get(FccGlobalConstant.SE_BANK_NAME_LIST)[FccGlobalConstant.PARAMS][this.disabled] = false;
  //   }
  //   if (val && this.commonService.isnonEMptyString(val)) {
  //     if (this.mode === FccGlobalConstant.DRAFT_OPTION && this.tnxTypeCode === '01') {
  //       this.multiBankService.setCurrentBank(val, entityName);
  //     } else {
  //       this.multiBankService.setCurrentBank(val);
  //     }
  //   }
  //   if (this.taskService.getTaskBank()) {
  //     if (this.corporateBanks && this.corporateBanks.length === 1) {
  //       this.form.get('seBankNameList').setValue(this.taskService.getTaskBank().value);
  //       this.multiBankService.setCurrentBank(this.taskService.getTaskBank().value);
  //     } else if (this.corporateBanks && this.corporateBanks.length > 1
  //       && val && this.commonService.isnonEMptyString(val)) {
  //       const filteredBank = this.corporateBanks.filter(rec => rec.value === val);
  //       if (filteredBank && filteredBank.length > 0) {
  //         this.taskService.setTaskBank(filteredBank[0]);
  //         this.form.get('seBankNameList').setValue(this.taskService.getTaskBank().value);
  //         this.multiBankService.setCurrentBank(this.taskService.getTaskBank().value);
  //       }
  //     }
  //   } else {
  //     // this.taskService.setTaskBank(this.corporateBanks[0]);
  //     // Creating issue in case of multibank customer. So checking multibank and if not setting first as default
  //     if (val && this.commonService.isnonEMptyString(val)) {
  //       const filteredBank = this.corporateBanks.filter(rec => rec.value === val);
  //       if (filteredBank && filteredBank.length > 0) {
  //         this.taskService.setTaskBank(filteredBank[0]);
  //       } else if (this.corporateBanks && this.corporateBanks.length === 1) {
  //         this.taskService.setTaskBank(this.corporateBanks[0]);
  //       }
  //     } else if (this.corporateBanks && this.corporateBanks.length === 1) {
  //       this.taskService.setTaskBank(this.corporateBanks[0]);
  //     }
  //   }
  //   if (this.mode === FccGlobalConstant.VIEW && (this.operation === FccGlobalConstant.LIST_INQUIRY
  //     || this.operation === FccGlobalConstant.PREVIEW)) {
  //     const valObj = { label: String, value: String };
  //     const valueDisplayed = this.dropdownAPIService
  //       .getDropDownFilterValueObj(this.corporateBanks, FccGlobalConstant.SE_BANK_NAME_LIST, this.form);
  //     if (valueDisplayed !== undefined && valueDisplayed[FccGlobalConstant.LABEL] !== undefined) {
  //       valObj.label = valueDisplayed[FccGlobalConstant.LABEL];
  //       if (valObj) {
  //         this.form.get(FccGlobalConstant.SE_BANK_NAME_LIST).setValue(valObj.label);
  //       }
  //     }
  //   }
  //   if (this.mode === FccGlobalConstant.VIEW && (this.operation === FccGlobalConstant.LIST_INQUIRY
  //     || this.operation === FccGlobalConstant.PREVIEW)) {
  //     const valObj = { label: String, value: String };
  //     const valueDisplayed = this.dropdownAPIService
  //       .getDropDownFilterValueObj(this.corporateBanks, FccGlobalConstant.SE_BANK_NAME_LIST, this.form);
  //     if (valueDisplayed !== undefined && valueDisplayed[FccGlobalConstant.LABEL] !== undefined) {
  //       valObj.label = valueDisplayed[FccGlobalConstant.LABEL];
  //       if (valObj) {
  //         this.form.get(FccGlobalConstant.SE_BANK_NAME_LIST).setValue(valObj.label);
  //       }
  //     }
  //   }
  // }

  // setBankNameList() {
  //     this.corporateBanks = [];
  //     this.multiBankService.getBankList().forEach(bank => {
  //       this.corporateBanks.push(bank);
  //     });
  // }

  onClickBankNameList(event) {
    if (event && event.value && this.form.get('seBankNameList') && !this.form.get('seBankNameList')[this.params][this.disabled]) {
      this.multiBankService.setCurrentBank(event.value);
      const taskBank = this.corporateBanks.filter((item) => item.value === event.value);
      this.taskService.setTaskBank(taskBank[0]);
      this.setIssuerReferenceList();
    }
  }

  //   getCorporateReferences() {
  //     // this.patchFieldParameters(this.form.get(FccGlobalConstant.ISSUER_REF_LIST), { options: [] });
  //     this.entityName = this.form.get(FccGlobalConstant.APPLICANT_ENTITY).value.shortName;
  //     if (this.entityName === '') {
  //       this.form.get(FccGlobalConstant.ISSUER_REF_LIST)[this.params][this.readonly] = true;
  //     } else {
  //       this.form.get(FccGlobalConstant.ISSUER_REF_LIST)[this.params][this.readonly] = false;
  //     }
  //     this.setIssuerReferenceList();
  //   }

  setIssuerReferenceList() {
    this.corporateReferences = [];
    const referenceList = this.multiBankService.getReferenceList();
    referenceList.forEach(reference => {
      this.corporateReferences.push(reference);
    });
    const isDefaultFirst = this.corporateReferences.length === FccGlobalConstant.LENGTH_1;
    let val = this.dropdownAPIService.getInputDropdownValue(this.corporateReferences, FccGlobalConstant.ISSUER_REF_LIST, this.form,
      isDefaultFirst);
    this.patchFieldParameters(this.form.get(FccGlobalConstant.ISSUER_REF_LIST), { options: this.corporateReferences });
    val = this.multiBankService.updateRefonEntityChange && !isDefaultFirst && !val ? '' : val;
    this.form.get(FccGlobalConstant.ISSUER_REF_LIST).setValue(val);
    if (this.mode === FccGlobalConstant.VIEW && (this.operation === FccGlobalConstant.LIST_INQUIRY
      || this.operation === FccGlobalConstant.PREVIEW)) {
      const valObj = { label: String, value: String };
      const valueDisplayed = this.dropdownAPIService.getDropDownFilterValueObj(this.corporateReferences,
        (FccGlobalConstant.ISSUER_REF_LIST), this.form);
      if (valueDisplayed !== undefined && valueDisplayed[FccGlobalConstant.LABEL] !== undefined) {
        valObj.label = valueDisplayed[FccGlobalConstant.LABEL];
        if (valObj) {
          this.form.get(FccGlobalConstant.ISSUER_REF_LIST).setValue(valObj.label);
        }
      }
    }
    if (this.corporateReferences.length === 1) {
      this.form.get(FccGlobalConstant.ISSUER_REF_LIST)[this.params][this.disabled] = true;
    } else {
      this.form.get(FccGlobalConstant.ISSUER_REF_LIST)[this.params][this.disabled] = false;
    }

  }
}
