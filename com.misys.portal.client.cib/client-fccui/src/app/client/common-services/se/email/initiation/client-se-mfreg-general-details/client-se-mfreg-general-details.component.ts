import { DatePipe } from '@angular/common';
import { Component, ElementRef, EventEmitter, OnDestroy, OnInit, Output, ViewChild } from '@angular/core';
import { Validators } from '@angular/forms';
import { TranslateService } from '@ngx-translate/core';
import { CodeData, CodeDataService, CommonService, CorporateCommonService, CorporateDetails, CurrencyConverterPipe, CustomCommasInCurrenciesPipe, DashboardService, DropDownAPIService, EventEmitterService, FCCFormGroup, FccGlobalConfiguration, FccGlobalConstant, FccGlobalConstantService, FccTaskService, FileHandlingService, FilelistService, FormModelService, HOST_COMPONENT, LcConstant, MultiBankService, PhrasesService, ProductMappingService, ProductStateService, ResolverService, SearchLayoutService, SeProductComponent, SeProductService, TransactionDetailService, UtilityService } from 'fccui';
import { DialogService, ConfirmationService, DynamicDialogRef } from 'primeng';
import { ClientSeProductComponent } from '../client-se-product/client-se-product.component';
import { ClientSeProductService } from '../../services/client-se-product.service';

@Component({
  selector: 'app-client-se-mfreg-general-details',
  templateUrl: './client-se-mfreg-general-details.component.html',
  styleUrls: ['./client-se-mfreg-general-details.component.scss'],
  providers: [{ provide: HOST_COMPONENT, useExisting: ClientSeMfregGeneralDetailsComponent }]

})
export class ClientSeMfregGeneralDetailsComponent extends ClientSeProductComponent implements OnInit, OnDestroy {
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
  customerInstructionText = 'customerInstructionText';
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
  element = 'customerInstructionText';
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
  parentTnxData: any;
  entityFetchEvent: any;
  loggedInUserDetails;
  CUSTOMER_NAME = 'customerName'
  ADDRESS = 'address'
  logInUserData;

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
    protected taskService: FccTaskService, protected corporateCommonService: CorporateCommonService, protected dashboardService: DashboardService,
    protected codeDataService: CodeDataService, private datePipe: DatePipe, protected ClientSeProductService: ClientSeProductService,) {
    super(eventEmitterService, stateService, commonService, translateService, confirmationService, customCommasInCurrenciesPipe,
      searchLayoutService, utilityService, resolverService, uploadFile, dialogRef, currencyConverterPipe, seProductService, ClientSeProductService);
  }



  ngOnInit(): void {

    super.ngOnInit();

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
    if(this.form?.get(this.CUSTOMER_NAME)){
      this.dashboardService.getUserDetails().subscribe(response => {
        this.loggedInUserDetails = response;
        if(this.loggedInUserDetails){
          const addressObj = response.address;
          const formattedAddress = [
            addressObj?.line1,
            addressObj?.line2,
            addressObj?.line3,
            addressObj?.line4
          ].filter(Boolean).join(', ');
          
          this.form.get(this.CUSTOMER_NAME).setValue(response.userDisplayName);
          if(this.form?.get(this.ADDRESS)){
            this.form.get(this.ADDRESS).setValue(formattedAddress);
          }
        }
      });
    }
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
    this.form.get('issuerReferenceList')[this.params][FccGlobalConstant.LABEL] = 'CIB Customer Number';
    this.form.get('customerName').disable();
    this.form.get('address').disable();
    // this.form.get('address')[this.params].disabled=true;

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

  initializeFormGroup() {
    const sectionName = "seMFREGGeneralDetails";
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
  onBlurEmail() {
    this.validateEmail();
  }

  validateEmail() {
    const emailRegEx = FccGlobalConstant.EMAIL_VALIDATION;

    this.form.addFCCValidators('email', Validators.compose([Validators.pattern(emailRegEx)]), 0);

    const email = this.form.get('email');
  }
  setGeneralDetailsForm() {
    this.populateTopicOptions();
    this.getCorporateBanks();
    this.getCorporateReferences();
    const today = new Date();
    const formattedDate = this.datePipe.transform(today, 'dd/MM/yyyy');
    this.form.get('applicationDate').setValue(formattedDate);

    console.log('Formatted Date:', formattedDate);
    this.setCity();
    this.setSector();
    this.setCountryOfCitizenship();
    this.setActionRequiredFields();
  }
  setCity() {
    const codeData = new CodeData();
    codeData.codeId = 'C101';
    codeData.productCode = 'SE';
    codeData.subProductCode = 'MFREG';
    const cityOptions = this.form.get('city')['options'];
    const data = {};
    codeData.language = localStorage.getItem('language') !== null ? localStorage.getItem('language') : '';
    this.commonService.getCodeDataDetails(codeData).subscribe((res) => {
      if (res && res.body && res.body.items) {
        const cityList = res.body.items.map(item => {
          cityOptions.push({ value: item.value, label: item.longDesc });

        });

      }
    });
  }
  setSector() {
    const codeData = new CodeData();
    codeData.codeId = 'C100';
    codeData.productCode = 'SE';
    codeData.subProductCode = 'MFREG';
    const sector = this.form.get('sector')['options'];
    const data = {};
    codeData.language = localStorage.getItem('language') !== null ? localStorage.getItem('language') : '';
    this.commonService.getCodeDataDetails(codeData).subscribe((res) => {
      if (res && res.body && res.body.items) {
        const cityList = res.body.items.map(item => {
          sector.push({ value: item.value, label: item.longDesc });

        });

      }
    });
  }
  setCountryOfCitizenship() {
    const codeData = new CodeData();
    codeData.codeId = 'C006';
    codeData.productCode = 'SE';
    codeData.subProductCode = 'MFREG';
    const countryOfCitizenship = this.form.get('countryOfCitizenship')['options'];
    const data = {};
    codeData.language = localStorage.getItem('language') !== null ? localStorage.getItem('language') : '';
    this.commonService.getCodeDataDetails(codeData).subscribe((res) => {
      if (res && res.body && res.body.items) {
        const cityList = res.body.items.map(item => {
          countryOfCitizenship.push({ value: item.value, label: item.longDesc });


        });

      }
    });
  }

  updateBanksAndReferences() {
    this.getCorporateBanks();
    this.getCorporateReferences();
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

  updateCustomerInstructions() {
    if (this.parentTnxData && this.parentTnxData.free_format_text) {
      if (this.mode === FccGlobalConstant.DRAFT_OPTION || this.commonService.isnewEventSaved) {
        this.form.get(this.customerInstructionText).setValue(this.commonService.decodeHtml(this.parentTnxData.free_format_text.text));
      } else if (!this.commonService.isnewEventSaved) {
        this.form.get(this.customerInstructionText).setValue('');
      }
    }
  }

  populateTopicOptions() {
    this.logInUserData = this.commonService.loggedInUserData;
    const eventDataArray = [];
    this.codeIDTopic = FccGlobalConstant.PARAMETER_P321;
    // this.topicValues = this.codeDataService.getCodeData(this.codeIDTopic, FccGlobalConstant.PRODUCT_SE,
    //   FccGlobalConstant.SUBPRODUCT_DEFAULT, this.form, FccGlobalConstant.TOPIC);
    const bank = this.logInUserData?.body?.parentBankShortName;
    const lang = localStorage.getItem('language');
    this.commonService.getTopic(this.codeIDTopic, bank, lang).subscribe(response => {
      response.paramDataList.forEach(responseValue => {
        const eventData: { label: string; value: any; language: string; id: any } = {
          label: this.translateService.instant(FccGlobalConstant.PARAMETER_P321 + "_" + responseValue.key_1),
          value: responseValue.key_1,
          language: lang,
          id: responseValue.key_1
        };
        eventDataArray.push(eventData);
      });
    });
    this.patchFieldParameters(this.form.get(FccGlobalConstant.TOPIC), { options: eventDataArray });

  }

  // onClickTopic() {
  //   if(this.commonService.isnonEMptyString(this.form.get(FccGlobalConstant.TOPIC).value))
  //   {
  //     this.initializeSubtopic(undefined, undefined);
  //   }
  // }

  initializeSubtopic(parentTnxSubtopic?: string, parentTopic?: string) {
    const eventDataArray = [];
    const selectedTopicID = parentTopic != undefined ? parentTopic : this.form.get(FccGlobalConstant.TOPIC).value;
    const bank = this.commonService.loggedInUserData['parentBankShortName'];
    this.commonService.getSubTopic(FccGlobalConstant.PARAM_P812, selectedTopicID, bank).subscribe(response => {
      response.paramDataList.forEach(responseValue => {
        const eventData: { value: string; label: string; mandatory: string; id: string; } = {
          value: responseValue.key_1,
          label: this.translateService.instant(FccGlobalConstant.PARAM_P812 + "_" + responseValue.key_1),
          mandatory: responseValue.data_5,
          id: 'subTopic_' + responseValue.key_1
        };
        eventDataArray.push(eventData);
      });

      eventDataArray.forEach(subTopicdata => {
        this.mandatory = subTopicdata.mandatory === FccGlobalConstant.CODE_Y ? true : false;
      });

      if (this.mandatory) {
        this.form.get(FccGlobalConstant.SUBTOPIC)[this.params][FccGlobalConstant.REQUIRED] = true;
        this.form.get(FccGlobalConstant.SUBTOPIC).addValidators(Validators.required);
      } else {
        this.form.get(FccGlobalConstant.SUBTOPIC)[this.params][FccGlobalConstant.REQUIRED] = false;
        this.form.get(FccGlobalConstant.SUBTOPIC).clearValidators();
      }

      this.patchFieldParameters(this.form.get(FccGlobalConstant.SUBTOPIC), { options: eventDataArray });

      if (this.form.get(FccGlobalConstant.SUBTOPIC)[FccGlobalConstant.OPTIONS].length > 0) {
        this.form.get(FccGlobalConstant.SUBTOPIC)[this.params][this.rendered] = true;
      }
      else {
        this.form.get(FccGlobalConstant.SUBTOPIC)[this.params][this.rendered] = false;
      }
      if (this.commonService.isNonEmptyValue(parentTnxSubtopic)) {
        this.form.get(FccGlobalConstant.SUBTOPIC).setValue(parentTnxSubtopic);
      }

      this.form.get(FccGlobalConstant.SUBTOPIC).updateValueAndValidity();
    });
  }

  onClickApplicantEntity() {
    this.getCorporateBanks();
    this.getCorporateReferences();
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


  hideApplicantName() {
    this.form.get(FccGlobalConstant.APPLICANT_NAME)[this.params][this.rendered] = false;
    this.setMandatoryField(this.form, FccGlobalConstant.APPLICANT_NAME, false);
    this.form.get(FccGlobalConstant.APPLICANT_NAME).clearValidators();
    this.form.get(FccGlobalConstant.APPLICANT_NAME).updateValueAndValidity();
    this.form.get(FccGlobalConstant.APPLICANT_ENTITY).updateValueAndValidity();
  }

  onClickPhraseIcon(event: any, key: any) {
    this.phrasesService.getPhrasesDetails(this.form, FccGlobalConstant.PRODUCT_SE, key, '', true);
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

  onClickBankNameList(event) {
    if (event && event.value && this.form.get('seBankNameList') && !this.form.get('seBankNameList')[this.params][this.disabled]) {
      this.multiBankService.setCurrentBank(event.value);
      const taskBank = this.corporateBanks.filter((item) => item.value === event.value);
      this.taskService.setTaskBank(taskBank[0]);
      this.setIssuerReferenceList();
    }
  }

  getCorporateReferences() {
    this.patchFieldParameters(this.form.get(FccGlobalConstant.ISSUER_REF_LIST), { options: [] });
    this.entityName = this.form.get(FccGlobalConstant.APPLICANT_ENTITY).value.shortName;
    if (this.entityName === '') {
      this.form.get(FccGlobalConstant.ISSUER_REF_LIST)[this.params][this.readonly] = true;
    } else {
      this.form.get(FccGlobalConstant.ISSUER_REF_LIST)[this.params][this.readonly] = false;
    }
    this.setIssuerReferenceList();
  }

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
