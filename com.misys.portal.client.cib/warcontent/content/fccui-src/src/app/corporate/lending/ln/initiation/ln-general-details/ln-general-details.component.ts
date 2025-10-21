import { DatePipe } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { Validators } from '@angular/forms';
import { TranslateService } from '@ngx-translate/core';
import { ConfirmationService, DynamicDialogRef } from 'primeng';
import { CodeData } from './../../../../../common/model/codeData';

import { ResolverService } from '../../../../../common/services/resolver.service';
import { SearchLayoutService } from '../../../../../common/services/search-layout.service';
import { FilelistService } from '../../../../trade/lc/initiation/services/filelist.service';
import { UtilityService } from '../../../../trade/lc/initiation/services/utility.service';
import { LendingCommonDataService } from '../../../common/service/lending-common-data-service';
import { FCCFormGroup } from './../../../../../base/model/fcc-control.model';
import { FccGlobalConfiguration } from './../../../../../common/core/fcc-global-configuration';
import { FccGlobalConstantService } from './../../../../../common/core/fcc-global-constant.service';
import { FccGlobalConstant } from './../../../../../common/core/fcc-global-constants';
import { CorporateDetails } from './../../../../../common/model/corporateDetails';
import { CommonService } from './../../../../../common/services/common.service';
import { DropDownAPIService } from './../../../../../common/services/dropdownAPI.service';
import { EventEmitterService } from './../../../../../common/services/event-emitter-service';
import { MultiBankService } from './../../../../../common/services/multi-bank.service';
import { CorporateCommonService } from './../../../../../corporate/common/services/common.service';
import { HOST_COMPONENT } from './../../../../../shared/FCCform/form/form-resolver/form-resolver.directive';
import { LcConstant } from './../../../../trade/lc/common/model/constant';
import { ProductStateService } from './../../../../trade/lc/common/services/product-state.service';
import { CurrencyConverterPipe } from './../../../../trade/lc/initiation/pipes/currency-converter.pipe';
import { CustomCommasInCurrenciesPipe } from './../../../../trade/lc/initiation/pipes/custom-commas-in-currencies.pipe';
import { LnProductComponent } from './../ln-product/ln-product.component';
import { FacilityDetailsService } from './../services/facility-details.service';
import { Subscription } from 'rxjs';
import { LeftSectionService } from './../../../../common/services/leftSection.service';
import { FccConstants } from './../../../../../common/core/fcc-constants';


@Component({
  selector: 'app-ln-general-details',
  templateUrl: './ln-general-details.component.html',
  styleUrls: ['./ln-general-details.component.scss'],
  providers: [{ provide: HOST_COMPONENT, useExisting: LnGeneralDetailsComponent }]
})
export class LnGeneralDetailsComponent extends LnProductComponent implements OnInit {

  contextPath: any;
  option: any;
  mode: any;
  productCode: any;
  subProductCode: any;
  form: FCCFormGroup;
  constant = new LcConstant();
  corporateDetails: CorporateDetails;
  module = `${this.translateService.instant('lnGeneralDetails')}`;
  entities = [];
  borrowerReferenceList = [];
  borrowerReferenceInternalList = [];
  corporateBanks = [];
  corporateReferences = [];
  corporateReferenceValueList = [];
  corporateReferenceValues = [];
  appBenNameRegex;
  appBenAddressRegex;
  appBenNameLength;
  appBenFullAddrLength: any;
  facilityID: any;
  facilityDetails: any = {};
  borrowerIds: any = '';
  referenceId: any;
  swinglineAllowed: any;
  drawdownAllowed: any;
  codeData = new CodeData();
  configuredKeysList = 'VALIDATE_AMOUNT_WITH_REPRICING_DATE,'
    +'REMITTANCE_INSTRUCTION_SECTION_REQUIRED,REMITTANCE_INSTRUCTION_SECTION_REQUIRED_FOR_QUICK_REPRICING';
  keysNotFoundList: any[] = [];
  selectButtonArr: any[] = [];
  subscriptionArray: Subscription[] = [];
  riskTypes: any[];
  showSpinner: boolean;
  riskTypeCodeData: any[];
  editModes: string[];
  currencySymbolDisplayEnabled = false;
  codeDataPricingOption = new CodeData();
  subTnxTypeCode: any ='';
  repaymentForm: FCCFormGroup;
  constructor(protected eventEmitterService: EventEmitterService,
              protected stateService: ProductStateService, protected translateService: TranslateService,
              protected commonService: CommonService, public fccGlobalConstantService: FccGlobalConstantService,
              protected datePipe: DatePipe, protected multiBankService: MultiBankService,
              protected dropdownAPIService: DropDownAPIService, protected corporateCommonService: CorporateCommonService,
              protected confirmationService: ConfirmationService,
              protected customCommasInCurrenciesPipe: CustomCommasInCurrenciesPipe, protected searchLayoutService: SearchLayoutService,
              protected utilityService: UtilityService, protected resolverService: ResolverService,
              protected fileArray: FilelistService, protected dialogRef: DynamicDialogRef,
              protected currencyConverterPipe: CurrencyConverterPipe,
              protected lendingService: LendingCommonDataService,
              protected fccGlobalConfiguration: FccGlobalConfiguration, protected facilityDetailsService: FacilityDetailsService,
              protected leftSectionService :LeftSectionService) {
              super(eventEmitterService, stateService, commonService, translateService, confirmationService,
                  customCommasInCurrenciesPipe, searchLayoutService, utilityService, resolverService, fileArray,
                  dialogRef, currencyConverterPipe);
              }

  ngOnInit(): void {
    super.ngOnInit();
    this.editModes = [FccGlobalConstant.DRAFT_OPTION,FccGlobalConstant.EXISTING_OPTION ];
    this.showSpinner = true;
    this.contextPath = this.fccGlobalConstantService.contextPath;
    this.tnxTypeCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.TNX_TYPE_CODE);
    this.subTnxTypeCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.SUB_TNX_TYPE_CODE);
    this.option = this.commonService.getQueryParametersFromKey(FccGlobalConstant.OPTION);
    this.mode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.MODE);
    this.facilityID = this.commonService.getQueryParametersFromKey(FccGlobalConstant.FACILITY_ID);
    this.referenceId = this.commonService.getQueryParametersFromKey(FccGlobalConstant.REF_ID);
    this.swinglineAllowed = this.commonService.getQueryParametersFromKey(FccGlobalConstant.SWINGLINE_ALLOWED_FLAG);
    this.drawdownAllowed = this.commonService.getQueryParametersFromKey(FccGlobalConstant.DRAWDOWN_ALLOWED_FLAG);
    this.productCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT);
    this.subProductCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.SUB_PRODUCT_CODE);
    this.getRemittanceConfigValues();
    if(this.subProductCode && this.editModes.includes(this.mode)){
      this.lendingService.checkLoanCutOff(this.productCode,this.subProductCode,this.tnxTypeCode);
    }
    if (this.commonService.referenceId === undefined) {
      sessionStorage.removeItem(FccGlobalConstant.idempotencyKey);
    }
    this.keysNotFoundList = this.fccGlobalConfiguration.configurationValuesCheck(this.configuredKeysList);
    this.initializeFormGroup();
    this.getRiskTypeCodeData();
    if((this.mode === FccGlobalConstant.EXISTING || this.mode === FccGlobalConstant.DRAFT_OPTION) 
      && this.tnxTypeCode === FccGlobalConstant.N002_MESSAGE ){
      this.leftSectionService.removeDynamicSection([{ sectionName : FccGlobalConstant.LN_REMITTANCE_INSTRUCTIONS }]);
    }
    this.subscriptionArray.push(this.commonService.loadDefaultConfiguration().subscribe(response => {
      if (response) {
        this.appBenNameRegex = response.BeneficiaryNameRegex;
        this.appBenAddressRegex = response.BeneficiaryAddressRegex;
        this.appBenNameLength = response.BeneficiaryNameLength;
        this.appBenFullAddrLength = response.nonSwiftAddrLength;
        this.form.addFCCValidators('loanDetailsName', Validators.pattern(this.appBenNameRegex), 0 );
        this.form.addFCCValidators('loanDetailsName', Validators.maxLength(this.appBenNameLength), 0 );
        this.form.addFCCValidators('loanDetailsFirstAddress', Validators.pattern(this.appBenAddressRegex), 0 );
        this.form.addFCCValidators('loanDetailsFirstAddress', Validators.maxLength(this.appBenNameLength), 0 );
        this.form.addFCCValidators('loanDetailsSecondAddress', Validators.pattern(this.appBenAddressRegex), 0 );
        this.form.addFCCValidators('loanDetailsSecondAddress', Validators.maxLength(this.appBenNameLength), 0 );
        this.form.addFCCValidators('loanDetailsThirdAddress', Validators.pattern(this.appBenAddressRegex), 0 );
        this.form.addFCCValidators('loanDetailsThirdAddress', Validators.maxLength(this.appBenNameLength), 0 );
      }
    }));
    if(this.mode !== FccGlobalConstant.VIEW){
      this.setDrawdownAmt();
    }
    this.setLoanEffectiveDate();
    this.getPricingOptioninSession();
  }

  /**
   * Initialise the form from state servic
   */
  initializeFormGroup() {
    const corporateBanksInit = [];
    const entityList = [];
    const sectionName = FccGlobalConstant.LN_GENERAL_DETAILS;
    this.form = this.stateService.getSectionData(sectionName);
    const issuerBank= this.commonService.encodeHtml(this.form.get('issuingBankName').value);
    this.patchFieldValueAndParameters(this.form.get('issuingBankName'), issuerBank, {});
    if(this.mode && this.mode !== FccGlobalConstant.VIEW && this.tnxTypeCode !== FccGlobalConstant.AMEND_TERM &&
      this.tnxTypeCode !== FccGlobalConstant.N002_MESSAGE){
      const abbvName = this.form.get('issuingBankAbbvName').value;
      this.lendingService.getPricingOptionRestriction(abbvName, FccGlobalConstant.SUB_PRODUCT_LNDR, false);
    }
    const isEntityUser = this.multiBankService.getIsEntity();
    if (this.mode === FccGlobalConstant.VIEW_MODE && !isEntityUser) {
      this.hideEntityFeilds();
    }

    if(this.mode === FccGlobalConstant.VIEW_MODE && this.tnxTypeCode === FccGlobalConstant.N002_NEW){
        if(this.form.get('entity')){
          this.form.get('entity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          this.form.get('entity')[FccGlobalConstant.PARAMS][FccGlobalConstant.PREVIEW_SCREEN] = false;
        }
    }

    if(this.mode !== FccGlobalConstant.VIEW_MODE && !isEntityUser){
      if(this.form.get(FccGlobalConstant.ENTITY)){
        this.form.get(FccGlobalConstant.ENTITY)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
      }
    }
    if (this.mode !== FccGlobalConstant.VIEW_MODE) {
      this.form.get(FccGlobalConstant.ROLLED_OVER_FROM)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
      this.form.get(FccGlobalConstant.ROLLED_OVER_TO)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
    }
    if(this.tnxTypeCode !== FccGlobalConstant.N002_NEW ){
      this.form.get('loans')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
    }
    if (this.tnxTypeCode === FccGlobalConstant.N002_NEW || 
      this.tnxTypeCode === FccGlobalConstant.AMEND_TERM ||
      this.tnxTypeCode === FccGlobalConstant.N002_MESSAGE ||
      this.tnxTypeCode === FccGlobalConstant.N002_QUICK_LOAN_REPRICE) {
      this.updateUserEntities();
      if (this.tnxTypeCode === FccGlobalConstant.N002_QUICK_LOAN_REPRICE) {
        this.patchFieldValueAndParameters(this.form.get('subTnxTypeCode'), FccGlobalConstant.QUICK_LOAN_REPRICE, {});
      }
    } else {
      this.handleEntityDetailsFields();
      this.setSubTnxTypeCode();
      this.facilityID = this.facilityID !== undefined ? this.facilityID : this.form.get('facilityID').value;
      if (this.facilityID) {
        this.subscriptionArray.push(this.multiBankService.getCustomerBankDetails('LN', '').subscribe(
          res => {
            this.multiBankService.initializeProcess(res);
            this.multiBankService.getEntityList().forEach(entity => {
              entityList.push(entity);
            });
            if (entityList[0] && entityList[0][FccGlobalConstant.VALUE]) {
              this.multiBankService.setCurrentEntity(entityList[0][FccGlobalConstant.VALUE].shortName);
            }
            this.multiBankService.getBankList().forEach(bank => {
              corporateBanksInit.push(bank);

            });
            this.patchFieldValueAndParameters(this.form.get('issuingBankAbbvName'), corporateBanksInit?.[0]?.value, {});
            this.patchFieldValueAndParameters(this.form.get('issuingBankName'), corporateBanksInit?.[0]?.value, {});
          },
          () => {
            this.multiBankService.clearAllData();
          }
        ));
        this.getFacilityDetails();
      }
    }
    if (this.tnxTypeCode === FccGlobalConstant.AMEND_TERM ||
      this.tnxTypeCode === FccGlobalConstant.N002_QUICK_LOAN_REPRICE ||
      this.tnxTypeCode === FccGlobalConstant.N002_MESSAGE) {
        if(this.commonService.isnonEMptyString(this.form.get('drawdownMaturityDate').value)){
          this.form.get('drawdownMaturityDate')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
        } else {
          this.form.get('drawdownMaturityDate')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        }
        if(this.commonService.isnonEMptyString(this.form.get('customerReferenceView').value)){
          this.form.get('customerReferenceView')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
        } else {
          this.form.get('customerReferenceView')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        }
        if (this.commonService.isnonEMptyString(this.form.get('bankReferenceView').value)) {
          this.form.get('bankReferenceView')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
        } else {
          this.form.get('bankReferenceView')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        }
        if (!this.commonService.isnonEMptyString(this.form.get('drawdownMaturityDate').value) &&
            !this.commonService.isnonEMptyString(this.form.get('drawdownRepricingDate').value) &&
            this.tnxTypeCode === FccGlobalConstant.N002_QUICK_LOAN_REPRICE) {
            this.form.get('loans')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        }
        if(this.commonService.isnonEMptyString(this.form.get('drawdownRepricingDate').value)){
          this.form.get('drawdownRepricingDate')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
        } else {
          this.form.get('drawdownRepricingDate')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        }
        if (this.form.get('loanDetailsReference')) {
          this.form.get('loanDetailsReference')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false; 
        }
        if (this.form.get('loanDetailsName')) {
          this.form.get('loanDetailsName')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          this.form.get('loanDetailsName')[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = false;
          this.form.setErrors(null);
          this.form.get('loanDetailsName').setErrors(null);
          this.form.get('loanDetailsName').clearValidators();
          this.form.updateValueAndValidity();
        }
        if (this.form.get('loanDetailsFirstAddress')) { 
          this.form.get('loanDetailsFirstAddress')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false; 
          this.form.get('loanDetailsFirstAddress')[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = false;
          this.form.setErrors(null);
          this.form.get('loanDetailsFirstAddress').setErrors(null);
          this.form.get('loanDetailsFirstAddress').clearValidators();
          this.form.updateValueAndValidity();
        }
        if (this.form.get('loanDetailsSecondAddress')) { 
          this.form.get('loanDetailsSecondAddress')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false; 
        }
        if (this.form.get('loanDetailsThirdAddress')) { 
          this.form.get('loanDetailsThirdAddress')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false; 
        }
        if (this.form.get('loanDetailsEntity')) { 
          this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false; 
        }
        if (this.form.get('loanDetailsHeader')) { 
          this.form.get('loanDetailsHeader')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false; 
        }
    } else if (this.mode === FccGlobalConstant.VIEW) {
      if (this.commonService.isnonBlankString(this.form.get('bankReferenceView').value)) {
        this.form.get('bankReferenceView')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
        this.form.get('refId')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
      } else {
        this.form.get('bankReferenceView')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        this.form.get('refId')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
      }
      if (this.form.get('rolledOverFrom') && this.form.get('rolledOverFrom')[FccGlobalConstant.PARAMS]['data'] &&
        this.form.get('rolledOverFrom')[FccGlobalConstant.PARAMS]['data'].length > 1) {
        const rollOverData = this.form.get('rolledOverFrom')[FccGlobalConstant.PARAMS]['data'];
        this.form.get('rolledOverFrom')[FccGlobalConstant.PARAMS]['data'] = rollOverData.filter((obj, index, self) =>
          index === self.findIndex((data) => data.rolledOverFrom === obj.rolledOverFrom));
      }
      if ((this.form.get('rolledOverTo') && this.form.get('rolledOverTo')[FccGlobalConstant.PARAMS]['data'] &&
        this.form.get('rolledOverTo')[FccGlobalConstant.PARAMS]['data'].length > 0) ||
        (this.form.get('rolledOverFrom') && this.form.get('rolledOverFrom')[FccGlobalConstant.PARAMS]['data'] &&
          this.form.get('rolledOverFrom')[FccGlobalConstant.PARAMS]['data'].length > 0)) {
        this.form.get('entity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        this.form.get('drawdownMaturityDate')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
      }
      this.stateService.setStateSection(FccGlobalConstant.LN_GENERAL_DETAILS, this.form, true, 'MASTERSTATE');
    }
    if(this.commonService.isNonEmptyValue(this.tnxTypeCode) && this.tnxTypeCode !== FccGlobalConstant.N002_NEW) {
      this.form.get('loanRequestType')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
      this.form.get('loanRequestTypeOptions')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
      this.form.get('loanRequestType')[FccGlobalConstant.PARAMS][FccGlobalConstant.PREVIEW_SCREEN] = false;
      this.form.get('loanRequestTypeOptions')[FccGlobalConstant.PARAMS][FccGlobalConstant.PREVIEW_SCREEN] = false;
    } else {
      this.form.get('loanRequestTypeOptionsLoanSection')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
      this.form.get('loanRequestTypeOptionsLoanSection')[FccGlobalConstant.PARAMS][FccGlobalConstant.PREVIEW_SCREEN] = false;
      this.form.get('loanRequestType')[FccGlobalConstant.PARAMS][FccGlobalConstant.PREVIEW_SCREEN] = false;
      if (this.mode === FccGlobalConstant.VIEW) {
        this.form.get('customerReference')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        this.form.get('references')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
      }
    }
    this.form.updateValueAndValidity();
  }

  private handleEntityDetailsFields() {
    if (this.mode === FccGlobalConstant.VIEW_MODE) {
      if (this.stateService.getSectionData('eventDetails', this.productCode, false, 'EVENTSTATE')
        && this.stateService.getSectionData('eventDetails', this.productCode, false, 'EVENTSTATE').get('lnTransactionType')
        && (this.stateService.getSectionData(
          'eventDetails', this.productCode, false, 'EVENTSTATE').get('lnTransactionType').value === FccGlobalConstant.N002_AMEND
          || this.stateService.getSectionData(
            'eventDetails', this.productCode, false, 'EVENTSTATE').get('lnTransactionType').value === FccGlobalConstant.N002_INQUIRE)) {
        if (this.form.get('loanDetailsHeader'))
        {
          this.form.get('loanDetailsHeader')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          this.form.get('loanDetailsHeader')[FccGlobalConstant.PARAMS][FccGlobalConstant.PREVIEW_SCREEN] = false;
        }
        if (this.form.get('loanDetailsReference'))
        {
          this.form.get('loanDetailsReference')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          this.form.get('loanDetailsReference')[FccGlobalConstant.PARAMS][FccGlobalConstant.PREVIEW_SCREEN] = false;
        }
        if (this.form.get('loanDetailsEntity'))
        {
          this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.PREVIEW_SCREEN] = false;

        }
        if (this.form.get('loanDetailsName'))
        {
          this.form.get('loanDetailsName')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          this.form.get('loanDetailsName')[FccGlobalConstant.PARAMS][FccGlobalConstant.PREVIEW_SCREEN] = false;
        }
        if (this.form.get('loanDetailsFirstAddress'))
        {
          this.form.get('loanDetailsFirstAddress')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          this.form.get('loanDetailsFirstAddress')[FccGlobalConstant.PARAMS][FccGlobalConstant.PREVIEW_SCREEN] = false;
        }
        if (this.form.get('loanDetailsSecondAddress'))
        {
          this.form.get('loanDetailsSecondAddress')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          this.form.get('loanDetailsSecondAddress')[FccGlobalConstant.PARAMS][FccGlobalConstant.PREVIEW_SCREEN] = false;
        }
        if (this.form.get('loanDetailsThirdAddress'))
        {
          this.form.get('loanDetailsThirdAddress')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          this.form.get('loanDetailsThirdAddress')[FccGlobalConstant.PARAMS][FccGlobalConstant.PREVIEW_SCREEN] = false;
        }
        this.stateService.setStateSection(FccGlobalConstant.LN_GENERAL_DETAILS,this.form);
      } else {
        const fieldList = ['loanDetailsHeader', 'loanDetailsReference', 'loanDetailsEntity', 'loanDetailsName'];
        this.setRenderedFieldsValue(fieldList);
      }
    }
  }

  setRenderedFieldsValue(ids: string[]) {
    ids.forEach(id => this.setRenderedValue(id));
  }

  setRenderedValue(fieldName: string) {
    if (this.form.get(fieldName)) {
      if (this.form.get(fieldName).value) {
        this.form.get(fieldName)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
        this.form.get(fieldName)[FccGlobalConstant.PARAMS][FccGlobalConstant.PREVIEW_SCREEN] = true;
      } else {
        this.form.get(fieldName)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        this.form.get(fieldName)[FccGlobalConstant.PARAMS][FccGlobalConstant.PREVIEW_SCREEN] = false;
      }
    }
  }

  private getFacilityDetails() {
    this.facilityDetails = this.facilityDetailsService.getFacilityDetailsObj();
    if (this.facilityDetails && this.facilityDetails.facilityName) {
      this.updateFacilityDetails();
      this.showSpinner = false;
      this.commonService.formatForm(this.form);
    } else {
      if (this.form.get('facilityData') && !this.form.get('facilityData').value) {
        this.subscriptionArray.push(this.lendingService.getFacilityDetails(this.facilityID, []).subscribe(resp => {
          this.facilityDetails = resp.body;
          this.patchFieldValueAndParameters(this.form.get('facilityData'), this.facilityDetails, {});
          this.updateFacilityDetails();
          this.commonService.formatForm(this.form);
          this.showSpinner = false;
        }));
      } else {
        this.facilityDetails = this.form.get('facilityData').value;
        this.updateFacilityDetails();
        this.commonService.formatForm(this.form);
        this.showSpinner = false;
      }
    }
  }


  setDrawdownAmt() {
    const amt = this.commonService.replaceCurrency(this.form.get('ln_amt_bar').value);
    const valueupdated = this.currencyConverterPipe.transform(amt, this.form.get('lnCurCodeView').value);
    const balanceOutstanding = `${this.form.get('lnCurCodeView').value} ${valueupdated}`;
    if(this.commonService.isNonEmptyValue(valueupdated)){
      this.patchFieldValueAndParameters(this.form.get('ln_amt_bar'), balanceOutstanding, {});
      this.stateService.getSectionData('lnGeneralDetails', this.productCode, 
        false, 'EVENTSTATE')?.get('ln_amt_bar')?.setValue(balanceOutstanding);
      this.stateService.getSectionData('lnGeneralDetails', this.productCode,
        false, 'TNXSTATE')?.get('ln_amt_bar')?.setValue(balanceOutstanding);
    }
  }
  setLoanEffectiveDate(){
    if(this.stateService.getSectionData('lnGeneralDetails', this.productCode, true, 'MASTERSTATE')
      && this.stateService.getSectionData('lnGeneralDetails', this.productCode, true, 'MASTERSTATE').get('loanEffectiveDate')){
        const loanEffectiveDate = this.stateService.getSectionData('lnGeneralDetails', 
          this.productCode, true, 'MASTERSTATE').get('loanEffectiveDate').value;
        this.patchFieldValueAndParameters(this.form.get('loanEffectiveDate'), 
        this.utilityService.transformDateFormat(
          this.utilityService.transformddMMyyyytoDate(loanEffectiveDate)), {});
    }
  }

  setSubTnxTypeCode() {
    if (this.tnxTypeCode === FccGlobalConstant.N002_AMEND) {
      this.patchFieldValueAndParameters(this.form.get('subTnxTypeCode'), FccGlobalConstant.N003_INCREASE, {});
    } else if (this.tnxTypeCode === FccGlobalConstant.N002_MESSAGE) {
      this.patchFieldValueAndParameters(this.form.get('subTnxTypeCode'), FccGlobalConstant.N003_PAYMENT, {});
    } else if (this.tnxTypeCode === FccGlobalConstant.N002_QUICK_LOAN_REPRICE) {
      this.patchFieldValueAndParameters(this.form.get('subTnxTypeCode'), FccGlobalConstant.QUICK_LOAN_REPRICE, {});
    }
  }

  updateFacilityDetails() {
        this.facilityDetailsService.setFacilityDetailsObj(this.facilityDetails);
        if (this.keysNotFoundList.length !== 0) {
          this.subscriptionArray.push(this.commonService.getConfiguredValues(this.keysNotFoundList.toString()).subscribe(resp => {
            if (resp.response && resp.response === 'REST_API_SUCCESS') {
              this.fccGlobalConfiguration.addConfigurationValues(resp, this.keysNotFoundList);
              this.facilityDetailsService.setRepricingdateValidation(
                FccGlobalConfiguration.configurationValues.get(
                  "VALIDATE_AMOUNT_WITH_REPRICING_DATE"
                )
              );
               this.facilityDetailsService.setRemittanceFlag(
                FccGlobalConfiguration.configurationValues.get(
                  "REMITTANCE_INSTRUCTION_SECTION_REQUIRED"
                )
              );
              this.facilityDetailsService.setRemittanceFlagQuickRepricing(
                FccGlobalConfiguration.configurationValues.get(
                  "REMITTANCE_INSTRUCTION_SECTION_REQUIRED_FOR_QUICK_REPRICING"
                )
              );
            }
          }));
        }
        this.facilityDetailsService.setRepricingdateValidation(
          FccGlobalConfiguration.configurationValues.get(
            "VALIDATE_AMOUNT_WITH_REPRICING_DATE"
          )
        );
        this.facilityDetailsService.setRemittanceFlag(
          FccGlobalConfiguration.configurationValues.get(
            "REMITTANCE_INSTRUCTION_SECTION_REQUIRED"
          )
        );
        this.facilityDetailsService.setRemittanceFlagQuickRepricing(
          FccGlobalConfiguration.configurationValues.get(
            "REMITTANCE_INSTRUCTION_SECTION_REQUIRED_FOR_QUICK_REPRICING"
          )
        );
          if (this.facilityDetails) {
          this.updateLoanRequestTypeData();
          this.updateCodeValues();
          this.getRiskTypes(this.facilityDetailsService.getRiskTypes());
          this.patchFieldValueAndParameters(this.form.get('dealID'), this.facilityDetails.dealId, {});
          this.patchFieldValueAndParameters(this.form.get('dealName'), this.facilityDetails.dealName, {});
          this.patchFieldValueAndParameters(this.form.get('facilityID'), this.facilityDetails.facilityId, {});
          this.patchFieldValueAndParameters(this.form.get('facilityName'), this.facilityDetails.facilityName, {});
          this.patchFieldValueAndParameters(this.form.get('fcnId'), this.facilityDetails.fcn, {});
          this.patchFieldValueAndParameters(this.form.get('facilityType'), this.facilityDetails.type, {});
          this.patchFieldValueAndParameters(
            this.form.get('effectiveDate'), this.utilityService.transformDateFormat(
              this.utilityService.transformddMMyyyytoDate(this.facilityDetails.effectiveDate)), {});
          this.patchFieldValueAndParameters(
            this.form.get('expiryDate'), this.utilityService.transformDateFormat(
              this.utilityService.transformddMMyyyytoDate(this.facilityDetails.expiryDate)), {});
          this.patchFieldValueAndParameters(
            this.form.get('maturityDate'), this.utilityService.transformDateFormat(
              this.utilityService.transformddMMyyyytoDate(this.facilityDetails.maturityDate)), {});
          const sanctionLimitVal = `${this.facilityDetails.mainCurrency} ${this.currencyConverterPipe.transform(
                this.facilityDetails.totalLimit.toString(), this.facilityDetails.mainCurrency)}`;
          this.patchFieldValueAndParameters(this.form.get('sanctionLimit'), sanctionLimitVal, {});
          const availableAmtLimitVal = `${this.facilityDetails.mainCurrency} ${this.currencyConverterPipe.transform(
                this.facilityDetails.availableToDraw.toString(), this.facilityDetails.mainCurrency)}`;
          this.patchFieldValueAndParameters(this.form.get('availableAmtLimit'), availableAmtLimitVal, {});
          const bankName = this.commonService.decodeHtml(this.facilityDetails.bankName);
          this.patchFieldValueAndParameters(this.form.get('bankName'), bankName, {});
        }
  }

  facilityBorrowRef(borrowRefList) {
    const refList = [];
    borrowRefList.forEach((refs) => {
      refList.push(refs.borrowerId);
    });
    return refList;
  }
  populateBorrowerList(event){
    if (event && event.value && event.value === FccGlobalConstant.LN_REQUEST_TYPE_SWNG) {
      this.facilityDetails.borrowers.forEach(borrower => {
        if (borrower.isSwinglineAllowed){
          this.multiBankService.getBorrowerReferenceList().forEach(reference => {
            if (reference.label === borrower.fccReference){
              this.borrowerReferenceList.push(reference);
            }
          });
        }
      });
    } else {
      this.multiBankService.getBorrowerReferenceList().forEach(reference => {
        this.facilityDetails.borrowers.forEach(borrower => {
          if (borrower.fccReference === reference.label) {
            this.borrowerReferenceList.push(reference);
          }
        });
      });
    }
    this.patchFieldParameters(this.form.get('loanDetailsReference'), { options: this.borrowerReferenceList });
  }

  updateLoanRequestTypeData() {
    let loanTypeOption;
    const loanRequestType = this.stateService.getSectionData(FccGlobalConstant.LN_GENERAL_DETAILS).get('loanRequestTypeOptions');
    const loanRequestOptions = this.form.get('loanRequestTypeOptions')?.[FccGlobalConstant.PARAMS]?.options;
    if (loanRequestType && loanRequestType.value) {
      this.selectButtonArr = [];
      loanTypeOption = `loanRequestTypeOptions_${loanRequestType.value}`;
      this.patchFieldValueAndParameters(this.form.get('loanRequestTypeOptions'), loanRequestType.value, {});
      this.selectButtonArr = [{
        label: `${this.translateService.instant(loanTypeOption)}`, value: loanRequestType.value, disabled: false
      }];
      this.patchFieldParameters(this.form.get('loanRequestTypeOptions'), { options: this.selectButtonArr });
    } else if (!(loanRequestOptions && loanRequestOptions.length > 0)) {
      this.selectButtonArr = [];
      loanTypeOption = `loanRequestTypeOptions_${this.facilityDetails.type}`;
      if (this.drawdownAllowed === 'Y') {
        this.selectButtonArr = [{
          label: `${this.translateService.instant(loanTypeOption)}`, value: this.facilityDetails.type, disabled: false
        }];
      }
      const isSwingLineArray = this.facilityDetails.borrowers.filter(borrower => borrower.isSwinglineAllowed);
      if (isSwingLineArray && isSwingLineArray.length > 0 && this.swinglineAllowed === 'Y') {
        const index = this.selectButtonArr.findIndex(data => data.value === FccGlobalConstant.LN_REQUEST_TYPE_SWNG);
        if (index < 0){
          this.selectButtonArr.push({
            label: `${this.translateService.instant('loanRequestTypeOptions_swingline')}`,
              value: FccGlobalConstant.LN_REQUEST_TYPE_SWNG, disabled: false
          });
        }
      }
      // setting swingline as default if user has only swingline permission and drawdown flag as false and swingline allowed as true
      if (this.drawdownAllowed === 'N' && this.swinglineAllowed === 'Y' && isSwingLineArray && isSwingLineArray.length > 0 ) {
        this.patchFieldParameters(this.form.get('loanRequestTypeOptions'), { defaultValue: FccGlobalConstant.LN_REQUEST_TYPE_SWNG });
        this.patchFieldValueAndParameters(this.form.get('loanRequestTypeOptions'), FccGlobalConstant.LN_REQUEST_TYPE_SWNG, {});
      } else {
        // setting facility detail type as default loan request type if user has both swingline and drawdown flag false
        this.patchFieldParameters(this.form.get('loanRequestTypeOptions'), { defaultValue: this.facilityDetails.type });
        this.patchFieldValueAndParameters(this.form.get('loanRequestTypeOptions'), this.facilityDetails.type, {});
        const index = this.selectButtonArr.findIndex(data => data.value === this.facilityDetails.type);
        if (index < 0){
          this.selectButtonArr.push({
            label: `${this.translateService.instant(loanTypeOption)}`, value: this.facilityDetails.type, disabled: false
          });
        }
      }
    }
    this.patchFieldParameters(this.form.get('loanRequestTypeOptions'), { options: this.selectButtonArr });
    let loanRequestTypeLoanSection = this.form.get('loanRequestTypeOptions')?.value;
    if(loanRequestTypeLoanSection){
      if( this.editModes.includes(this.mode)){
        loanRequestTypeLoanSection = loanRequestTypeLoanSection.toUpperCase();
        loanRequestTypeLoanSection =`${this.translateService.instant(`loanRequestTypeOptions_${loanRequestTypeLoanSection}`)}`;
      }
      this.patchFieldValueAndParameters(this.form.get('loanRequestTypeOptionsLoanSection'), loanRequestTypeLoanSection, {});
    }
    this.form.get('loanRequestTypeOptions').updateValueAndValidity();
  }

  setSwinglineDrawdownCodes(event) {
    if (event && event.value && event.value === FccGlobalConstant.LN_REQUEST_TYPE_SWNG) {
      this.patchFieldValueAndParameters(this.form.get('subProductCode'), FccGlobalConstant.N047_LOAN_SWINGLINE, {});
      this.patchFieldValueAndParameters(this.form.get('subTnxTypeCode'), FccGlobalConstant.N003_SWINGLINE, {});
      this.facilityDetailsService.setSwinglineData('Y');
      this.subProductCode = FccGlobalConstant.N047_LOAN_SWINGLINE;
      this.subTnxTypeCode = FccGlobalConstant.N003_SWINGLINE;
    } else {
      this.patchFieldValueAndParameters(this.form.get('subProductCode'), FccGlobalConstant.N047_LOAN_DRAWDOWN, {});
      this.patchFieldValueAndParameters(this.form.get('subTnxTypeCode'), FccGlobalConstant.N003_DRAWDOWN, {});
      this.facilityDetailsService.setSwinglineData('N');
      this.subProductCode = FccGlobalConstant.N047_LOAN_DRAWDOWN;
      this.subTnxTypeCode = FccGlobalConstant.N003_DRAWDOWN;
    }
    if (this.referenceId || this.commonService.referenceId) {
      this.setOptionsDisable(event);
    }
  }
  setOptionsDisable(event) {
    if (event && event.value) {
      this.selectButtonArr.forEach(element => {
        if (element.value === event.value) {
          element.disabled = false;
        } else {
          element.disabled = true;
        }
      });
    }
    this.patchFieldParameters(this.form.get('loanRequestTypeOptions'), { options: this.selectButtonArr });
  }

  updateCodeValues() {
    const loanRequestType = this.stateService.getSectionData(FccGlobalConstant.LN_GENERAL_DETAILS).get('loanRequestTypeOptions');
    if (this.tnxTypeCode === FccGlobalConstant.N002_NEW) {
      this.setSwinglineDrawdownCodes(loanRequestType);
      this.getRemittanceConfigValues();
    }
  }

  getRiskTypeCodeData() {
    this.riskTypes = [];
    this.codeData.codeId = FccGlobalConstant.CODEDATA_RISK_TYPE_CODES_C032;
    this.codeData.productCode = this.productCode;
    this.codeData.subProductCode = '';
    this.codeData.language = localStorage.getItem(FccGlobalConstant.LANGUAGE) !== null ?
    localStorage.getItem(FccGlobalConstant.LANGUAGE) : '';
    this.subscriptionArray.push(this.commonService.getCodeDataDetails(this.codeData).subscribe(response => {
      if (response && response.body && response.body.items) {
        this.riskTypeCodeData = response.body.items;
        this.getRiskTypes(this.facilityDetailsService.getRiskTypes());
      }
    }));
  }

  getRiskTypes(options) {
    this.riskTypes = [];
    let riskTypeFlag = false;
    if (this.riskTypeCodeData && this.riskTypeCodeData.length > 0) {
      this.riskTypeCodeData.forEach(responseValue => {
        options.forEach(ele => {
          if (responseValue.value === ele.id && responseValue.language === this.codeData.language) {
            Object.keys(this.riskTypes).forEach(keys => {
              if (this.riskTypes[keys][FccGlobalConstant.VALUE] === responseValue.value) {
                riskTypeFlag = true;
              }
            });
            if (!riskTypeFlag) {
              this.riskTypes.push(
                {
                  label: responseValue.longDesc,
                  value: responseValue.value
                }
              );
            }
          }
        });
      });
    }
    let isSwingLineArray;
    if(this.facilityDetails && this.facilityDetails.borrowers){
      isSwingLineArray = this.facilityDetails.borrowers.filter(borrower => borrower.isSwinglineAllowed);
    }
    const riskTypesUpdate = this.riskTypes;
    if (this.drawdownAllowed === 'N' && this.swinglineAllowed === 'Y' && isSwingLineArray && isSwingLineArray.length > 0 ) {
      this.riskTypes.forEach(e => {
          if(e.lable !== 'SWNG'){
            riskTypesUpdate.pop();
          }
      });

      if(riskTypesUpdate.length === 0){
        riskTypesUpdate.push(
          {
            label: 'SWNG',
            value: 'SWNG'
          });
      }
    }
    this.patchFieldValueAndParameters(this.form.get('riskTypesList'), this.riskTypes, {});
  }

  updateUserEntities() {
    // Getting facility details
    this.facilityID = this.facilityID !== undefined ? this.facilityID : this.form.get('facilityID').value;
    let corporateReferenceValueList = [];
    if (this.borrowerIds && this.borrowerIds.indexOf(',') > -1) {
      this.borrowerIds.split(',').forEach(element => {
        corporateReferenceValueList.push(element);
      });
    } else {
      corporateReferenceValueList = this.borrowerIds;
    }
    if (this.facilityID && this.form.get('facilityData') && !this.form.get('facilityData').value) {
      let borrowerRef ="";
      if (this.tnxTypeCode !== FccGlobalConstant.N002_NEW) {
        borrowerRef = this.form?.get('borrowerRef')?.value;
      }
      this.subscriptionArray.push(this.lendingService.getFacilityDetails(
        this.facilityID, borrowerRef !== "" ? borrowerRef : []).subscribe(resp => {
        this.facilityDetails = resp.body;
        this.updateFacilityDetails();
        this.showSpinner = false;
        this.patchFieldValueAndParameters(this.form.get('facilityData'), this.facilityDetails, {});
        this.getMultiBankData();
        this.lendingService.facilityMaturityDate.next(this.utilityService.transformDateFormat(
              this.utilityService.transformddMMyyyytoDate(this.facilityDetails.maturityDate)));
      }));
    } else {
      this.facilityDetails = this.form.get('facilityData').value;
      this.updateFacilityDetails();
      this.getMultiBankData();
      this.showSpinner = false;
    }
  }

  getMultiBankData() {
    this.subscriptionArray.push(
      this.multiBankService.getCustomerBankDetailsAPI(FccGlobalConstant.PRODUCT_LN, '', FccGlobalConstant.REQUEST_INTERNAL, true).subscribe(
      res => {
        this.borrowerReferenceList = [];
        this.borrowerReferenceInternalList = [];
        this.multiBankService.initializeLendingProcess(res);
        this.multiBankService.getBorrowerReferenceList().forEach(reference => {
          this.facilityDetails?.borrowers?.forEach(borrower => {
            if (borrower.fccReference === reference.label) {
              this.borrowerReferenceList.push(reference);
            }
          });
        });
        this.multiBankService.getBorrowerReferenceInternalList().forEach(internalRef => {
          this.facilityDetails?.borrowers?.forEach(borrower => {
            if (borrower.fccReference === internalRef.value) {
              this.borrowerReferenceInternalList.push(internalRef.id);
            }
          });
        });
        this.patchFieldParameters(this.form.get('loanDetailsReference'), { options: this.borrowerReferenceList });
        this.corporateBanks = [];
        if (this.borrowerReferenceList.length === 1 && this.form.get('loanDetailsReference')) {
          this.form.get('loanDetailsReference')[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = true;
          this.form.get('loanDetailsReference')[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = true;
          const val = this.dropdownAPIService.getInputDropdownValue(this.borrowerReferenceList, 'loanDetailsReference', this.form);
          this.form.get('loanDetailsReference').setValue(val);
          this.multiBankService.setCurrentBorrowerRefBank(this.borrowerReferenceList[0].value);
          this.multiBankService.getBankList().forEach(bank => {
            this.corporateBanks.push(bank);
            this.patchFieldValueAndParameters(this.form.get('issuingBankAbbvName'), this.corporateBanks[0].value, {});
            this.patchFieldValueAndParameters(this.form.get('issuingBankName'), this.corporateBanks[0].value, {});
          });
          this.form.get('loanRefID').setValue(this.borrowerReferenceInternalList[0]);
          this.facilityDetailsService.setCurrentBorrower(this.borrowerReferenceInternalList[0]);
          this.form.get('loanDetailsReference').updateValueAndValidity();
          this.form.updateValueAndValidity();

          this.patchFieldParameters(this.form.get('loanDetailsEntity'), { options: this.updateEntityList() });
          if (this.entities.length === 0) {
            this.form.get('threeSpace01')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
            this.form.get('loanDetailsName')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
            this.form.get('loanDetailsFirstAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
            this.form.get('loanDetailsSecondAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
            this.form.get('loanDetailsThirdAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
            if (this.form.get('loanDetailsEntity')) {
              this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
              this.setMandatoryField(this.form, 'loanDetailsEntity', false);
              this.form.get('loanDetailsEntity').clearValidators();
              this.form.get('loanDetailsEntity').updateValueAndValidity();
            }
            this.corporateCommonService.getValues(this.fccGlobalConstantService.corporateDetails).subscribe(response => {
              if (response.status === FccGlobalConstant.HTTP_RESPONSE_SUCCESS) {
                this.corporateDetails = response.body;
                this.form.get('loanDetailsName').setValue(this.corporateDetails.name);
                this.form.get('loanDetailsName')[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = true;
                if (response.body.postalAddress) {
                  const firstAddressValue = this.stateService.getSectionData(
                    FccGlobalConstant.LN_GENERAL_DETAILS).get('loanDetailsFirstAddress').value;
                  firstAddressValue && firstAddressValue !== '' ? this.form.get('loanDetailsFirstAddress').setValue(firstAddressValue) :
                    this.form.get('loanDetailsFirstAddress').setValue(response.body.postalAddress.line1);
                  const secondAddressValue = this.stateService.getSectionData(
                    FccGlobalConstant.LN_GENERAL_DETAILS).get('loanDetailsSecondAddress').value;
                  secondAddressValue && secondAddressValue !== '' ? this.form.get('loanDetailsSecondAddress').setValue(
                    secondAddressValue) : this.form.get('loanDetailsSecondAddress').setValue(response.body.postalAddress.line2);
                  const thirdAddressValue = this.stateService.getSectionData(
                    FccGlobalConstant.LN_GENERAL_DETAILS).get('loanDetailsThirdAddress').value;
                  thirdAddressValue && thirdAddressValue !== '' ? this.form.get('loanDetailsThirdAddress').setValue(thirdAddressValue) :
                    this.form.get('loanDetailsThirdAddress').setValue(response.body.postalAddress.line3);
                }
              }
            });
          } else if (this.entities.length === 1) {
            this.form.get('threeSpace01')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
            if(this.tnxTypeCode !== FccGlobalConstant.N002_QUICK_LOAN_REPRICE) {
              this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = true;
              this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
              this.form.get('loanDetailsEntity').setValue({ label: this.entities[0].value.label, name: this.entities[0].value.name,
                shortName: this.entities[0].value.shortName });
              this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = true;
            }
            this.form.get('loanDetailsName').setValue(this.entities[0].value.name);
            this.form.get('loanDetailsName')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
            this.form.get('loanDetailsFirstAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
            this.form.get('loanDetailsSecondAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
            this.form.get('loanDetailsThirdAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
            const address = this.multiBankService.getAddress(this.entities[0].value.shortName);
            this.patchFieldValueAndParameters(this.form.get('loanDetailsFirstAddress'),
                address[FccGlobalConstant.ADDRESS][FccGlobalConstant.ADDRESS_LINE_1], '');
            this.patchFieldValueAndParameters(this.form.get('loanDetailsSecondAddress'),
                address[FccGlobalConstant.ADDRESS][FccGlobalConstant.ADDRESS_LINE_2], '');
            this.patchFieldValueAndParameters(this.form.get('loanDetailsThirdAddress'),
                address[FccGlobalConstant.ADDRESS][FccGlobalConstant.ADDRESS_LINE_3], '');
          } else if (this.entities.length > 1) {
            this.form.get('threeSpace01')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
            if (this.tnxTypeCode !== FccGlobalConstant.N002_QUICK_LOAN_REPRICE) {
            this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = true;
            this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
            }
            this.form.get('loanDetailsName')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
            this.form.get('loanDetailsFirstAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
            this.form.get('loanDetailsSecondAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
            this.form.get('loanDetailsThirdAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
          }
        } else if (this.borrowerReferenceList.length > 1) {
          this.form.get('loanDetailsReference')[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = true;
          this.form.get('loanDetailsReference')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
          this.patchFieldParameters(this.form.get('loanDetailsEntity'), { options: [] });
          if(this.form.get('loanDetailsReference') && this.form.get('loanDetailsReference').value !== ''){
            this.facilityDetails.borrowers.forEach(data =>{
              if(data.fccReference === this.form.get('loanDetailsReference').value){
                this.form.get('loanRefID').setValue(data.borrowerId);
              }
            });
            this.form.updateValueAndValidity();
          }
        }
        this.patchFieldParameters(this.form.get('loanDetailsEntity'), { options: this.updateEntityList() });
        this.updateFacilityDetails();
        this.updateEntity();
      },
      () => {
        this.multiBankService.clearAllData();
      })
    );
  }

  updateEntityList() {
    this.entities = [];
    this.multiBankService.getLendingEntityList().forEach(entity => {
      this.entities.push(entity);
    });
    if (this.entities.length === 0) {
      this.form.get('threeSpace01')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
      if (this.form.get('loanDetailsName')) {
        this.form.get('loanDetailsName')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
      }
      if (this.form.get('loanDetailsFirstAddress')) {
        this.form.get('loanDetailsFirstAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
      }
      if (this.form.get('loanDetailsSecondAddress')) {
        this.form.get('loanDetailsSecondAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
      }
      if (this.form.get('loanDetailsThirdAddress')) {
        this.form.get('loanDetailsThirdAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
      }
      if (this.form.get('loanDetailsEntity')) {
        this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        this.setMandatoryField(this.form, 'loanDetailsEntity', false);
        this.form.get('loanDetailsEntity').clearValidators();
        this.form.get('loanDetailsEntity').updateValueAndValidity();
      }
      this.subscriptionArray.push(this.corporateCommonService.getValues(
        this.fccGlobalConstantService.corporateDetails
        ).subscribe(response => {
          if (response.status === FccGlobalConstant.HTTP_RESPONSE_SUCCESS) {
            this.corporateDetails = response.body;
          if (this.form.get('loanDetailsName')) {
            this.form.get('loanDetailsName').setValue(this.corporateDetails.name);
          }
          if (this.form.get('loanDetailsName')) {
            this.form.get('loanDetailsName')[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = true;
          }
            if (response.body.postalAddress 
              && this.form.get('loanDetailsFirstAddress') 
              && this.form.get('loanDetailsSecondAddress') 
              && this.form.get('loanDetailsThirdAddress')) {
            const firstAddressValue = this.stateService.getSectionData(
              FccGlobalConstant.LN_GENERAL_DETAILS).get('loanDetailsFirstAddress').value;
            firstAddressValue && firstAddressValue !== '' ? this.form.get('loanDetailsFirstAddress').setValue(firstAddressValue) :
              this.form.get('loanDetailsFirstAddress').setValue(response.body.postalAddress.line1);
            const secondAddressValue = this.stateService.getSectionData(
              FccGlobalConstant.LN_GENERAL_DETAILS).get('loanDetailsSecondAddress').value;
            secondAddressValue && secondAddressValue !== '' ? this.form.get('loanDetailsSecondAddress').setValue(secondAddressValue) :
              this.form.get('loanDetailsSecondAddress').setValue(response.body.postalAddress.line2);
            const thirdAddressValue = this.stateService.getSectionData(
              FccGlobalConstant.LN_GENERAL_DETAILS).get('loanDetailsThirdAddress').value;
            thirdAddressValue && thirdAddressValue !== '' ? this.form.get('loanDetailsThirdAddress').setValue(thirdAddressValue) :
              this.form.get('loanDetailsThirdAddress').setValue(response.body.postalAddress.line3);
          }
        }
      }));
    } else if (this.entities.length === 1) {
      this.form.get('threeSpace01')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
      if(this.tnxTypeCode !== FccGlobalConstant.N002_QUICK_LOAN_REPRICE && this.form.get('loanDetailsEntity')) {
        this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = true;
        this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
        this.form.get('loanDetailsEntity').setValue({ label: this.entities[0].value.label, name: this.entities[0].value.name,
          shortName: this.entities[0].value.shortName });
        this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = true;
      this.form.get('loanDetailsName').setValue(this.entities[0].value.name);
      this.form.get('loanDetailsName')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
      this.form.get('loanDetailsFirstAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
      this.form.get('loanDetailsSecondAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
      this.form.get('loanDetailsThirdAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
      const address = this.multiBankService.getAddress(this.entities[0].value.shortName);
      this.patchFieldValueAndParameters(this.form.get('loanDetailsFirstAddress'),
          address[FccGlobalConstant.ADDRESS][FccGlobalConstant.ADDRESS_LINE_1], '');
      this.patchFieldValueAndParameters(this.form.get('loanDetailsSecondAddress'),
          address[FccGlobalConstant.ADDRESS][FccGlobalConstant.ADDRESS_LINE_2], '');
      this.patchFieldValueAndParameters(this.form.get('loanDetailsThirdAddress'),
          address[FccGlobalConstant.ADDRESS][FccGlobalConstant.ADDRESS_LINE_3], '');
      }
    } else if (this.entities.length > 1 && this.form.get('loanDetailsEntity')) {
      this.form.get('threeSpace01')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
      if(this.tnxTypeCode !== FccGlobalConstant.N002_QUICK_LOAN_REPRICE) {
        this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = true;
        this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
      }
      this.form.get('loanDetailsName')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
      this.form.get('loanDetailsFirstAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
      this.form.get('loanDetailsSecondAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
      this.form.get('loanDetailsThirdAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
    }
    return this.entities;
  }

  updateEntity() {
    if (this.form.get('loanDetailsEntity') && this.form.get('loanDetailsEntity').value
        && this.stateService.getSectionData(FccGlobalConstant.LN_GENERAL_DETAILS).get('loanDetailsEntity')) {
      const loanDetailsEntity = this.stateService.getValue(FccGlobalConstant.LN_GENERAL_DETAILS, 'loanDetailsEntity', false);
      if (loanDetailsEntity ) {
        this.form.get('loanDetailsEntity').setValue( this.entities.filter(
          task => task.value.label === loanDetailsEntity)[0].value);
      }
    }
  }

  onClickLoanRequestTypeOptions(event) {
    this.borrowerReferenceList = [];
    this.setSwinglineDrawdownCodes(event);
    this.getRiskTypes(this.facilityDetailsService.getRiskTypes());
    this.populateBorrowerList(event);
    this.getRemittanceConfigValues();
  }

  onClickLoanDetailsEntity(event) {
    if (event.value) {
      this.multiBankService.setCurrentEntity(event.value.name);
      this.patchFieldValueAndParameters(this.form.get('loanDetailsName'), event.value.name, '');
      this.entities.forEach(value => {
        if (event.value.shortName === value.value.shortName) {
          const address = this.multiBankService.getAddress(value.value.shortName);
          this.patchFieldValueAndParameters(this.form.get('loanDetailsFirstAddress'),
              address[FccGlobalConstant.ADDRESS][FccGlobalConstant.ADDRESS_LINE_1], '');
          this.patchFieldValueAndParameters(this.form.get('loanDetailsSecondAddress'),
              address[FccGlobalConstant.ADDRESS][FccGlobalConstant.ADDRESS_LINE_2], '');
          this.patchFieldValueAndParameters(this.form.get('loanDetailsThirdAddress'),
              address[FccGlobalConstant.ADDRESS][FccGlobalConstant.ADDRESS_LINE_3], '');
        }
      });
    }
  }

  onClickLoanDetailsReference(event) {
    if (event.value) {
      this.facilityDetails.borrowers.forEach(ele => {
        if (event.value === ele.fccReference) {
          this.corporateBanks = [];
          this.patchFieldValueAndParameters(this.form.get('loanRefID'), ele.borrowerId, {});
          this.facilityDetailsService.setCurrentBorrower(ele.borrowerId);
          this.multiBankService.setCurrentBorrowerRefBank(event.value);
          this.multiBankService.getBankList().forEach(bank => {
            this.corporateBanks.push(bank);
            this.patchFieldValueAndParameters(this.form.get('issuingBankAbbvName'), this.corporateBanks[0].value, {});
            this.patchFieldValueAndParameters(this.form.get('issuingBankName'), this.corporateBanks[0].value, {});
          });
        }
      });
      this.entities = [];
      this.multiBankService.getLendingEntityList().forEach(entity => {
        this.entities.push(entity);
      });
      this.patchFieldParameters(this.form.get('loanDetailsEntity'), { options: this.updateEntityList() });
      this.form.get('loanDetailsEntity').setValue('');
      if (this.entities.length === 0) {
        this.form.get('threeSpace01')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
        this.form.get('loanDetailsName')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
        this.form.get('loanDetailsFirstAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
        this.form.get('loanDetailsSecondAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
        this.form.get('loanDetailsThirdAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
        if (this.form.get('loanDetailsEntity')) {
          this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          this.setMandatoryField(this.form, 'loanDetailsEntity', false);
          this.form.get('loanDetailsEntity').clearValidators();
          this.form.get('loanDetailsEntity').updateValueAndValidity();
        }
        this.subscriptionArray.push(this.corporateCommonService.getValues(
          this.fccGlobalConstantService.corporateDetails
          ).subscribe(response => {
          if (response.status === FccGlobalConstant.HTTP_RESPONSE_SUCCESS) {
            this.corporateDetails = response.body;
            this.form.get('loanDetailsName').setValue(this.corporateDetails.name);
            this.form.get('loanDetailsName')[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = true;
            if (response.body.postalAddress) {
              const firstAddressValue = this.stateService.getSectionData(
                FccGlobalConstant.LN_GENERAL_DETAILS).get('loanDetailsFirstAddress').value;
              firstAddressValue && firstAddressValue !== '' ? this.form.get('loanDetailsFirstAddress').setValue(firstAddressValue) :
                this.form.get('loanDetailsFirstAddress').setValue(response.body.postalAddress.line1);
              const secondAddressValue = this.stateService.getSectionData(
                FccGlobalConstant.LN_GENERAL_DETAILS).get('loanDetailsSecondAddress').value;
              secondAddressValue && secondAddressValue !== '' ? this.form.get('loanDetailsSecondAddress').setValue(secondAddressValue) :
                this.form.get('loanDetailsSecondAddress').setValue(response.body.postalAddress.line2);
              const thirdAddressValue = this.stateService.getSectionData(
                FccGlobalConstant.LN_GENERAL_DETAILS).get('loanDetailsThirdAddress').value;
              thirdAddressValue && thirdAddressValue !== '' ? this.form.get('loanDetailsThirdAddress').setValue(thirdAddressValue) :
                this.form.get('loanDetailsThirdAddress').setValue(response.body.postalAddress.line3);
            }
          }
        }));
      } else if (this.entities.length === 1) {
        this.form.get('threeSpace01')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        if(this.tnxTypeCode !== FccGlobalConstant.N002_QUICK_LOAN_REPRICE) {
        this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = true;
        this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
        this.form.get('loanDetailsEntity').setValue({ label: this.entities[0].value.label, name: this.entities[0].value.name,
          shortName: this.entities[0].value.shortName });
        this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = true;
        }
        this.form.get('loanDetailsName').setValue(this.entities[0].value.name);
        this.form.get('loanDetailsName')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
        this.form.get('loanDetailsFirstAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
        this.form.get('loanDetailsSecondAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
        this.form.get('loanDetailsThirdAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
        const address = this.multiBankService.getAddress(this.entities[0].value.shortName);
        this.patchFieldValueAndParameters(this.form.get('loanDetailsFirstAddress'),
            address[FccGlobalConstant.ADDRESS][FccGlobalConstant.ADDRESS_LINE_1], '');
        this.patchFieldValueAndParameters(this.form.get('loanDetailsSecondAddress'),
            address[FccGlobalConstant.ADDRESS][FccGlobalConstant.ADDRESS_LINE_2], '');
        this.patchFieldValueAndParameters(this.form.get('loanDetailsThirdAddress'),
            address[FccGlobalConstant.ADDRESS][FccGlobalConstant.ADDRESS_LINE_3], '');
      } else if (this.entities.length > 1) {
        this.form.get('threeSpace01')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        if(this.tnxTypeCode !== FccGlobalConstant.N002_QUICK_LOAN_REPRICE) {
        this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = true;
        this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
        this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = false;
        }
        this.form.get('loanDetailsName')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
        this.form.get('loanDetailsFirstAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
        this.form.get('loanDetailsSecondAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
        this.form.get('loanDetailsThirdAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
        this.form.get('loanDetailsName').setValue('');
        this.form.get('loanDetailsFirstAddress').setValue('');
        this.form.get('loanDetailsSecondAddress').setValue('');
        this.form.get('loanDetailsThirdAddress').setValue('');
      }
    }
  }

  onKeyupLoanDetailsEntity(event) {
    const keycodeIs = event.which || event.keyCode;
    if (keycodeIs === this.constant.thirtyEight || keycodeIs === this.constant.forty) {
      this.onClickLoanDetailsEntityForAccessibility(this.form.get('loanDetailsEntity').value);
    }
  }

  onClickLoanDetailsEntityForAccessibility(values) {
    if (values) {
      this.multiBankService.setCurrentEntity(values.name);
      this.patchFieldValueAndParameters(this.form.get('loanDetailsName'), values.name, '');
      this.entities.forEach(value => {
        if (value.value.shortName === values.shortName) {
          const address = this.multiBankService.getAddress(value.value.shortName);
          this.patchFieldValueAndParameters(this.form.get('loanDetailsFirstAddress'),
              address[FccGlobalConstant.ADDRESS][FccGlobalConstant.ADDRESS_LINE_1], '');
          this.patchFieldValueAndParameters(this.form.get('loanDetailsSecondAddress'),
              address[FccGlobalConstant.ADDRESS][FccGlobalConstant.ADDRESS_LINE_2], '');
          this.patchFieldValueAndParameters(this.form.get('loanDetailsThirdAddress'),
              address[FccGlobalConstant.ADDRESS][FccGlobalConstant.ADDRESS_LINE_3], '');
        }
      });
    }
  }
  async getPricingOptioninSession() {
    this.codeDataPricingOption.codeId = FccGlobalConstant.CODEDATA_PRICING_OPTION_CODES_C030;
    this.codeDataPricingOption.productCode = this.productCode;
    this.codeDataPricingOption.subProductCode = '';
    this.codeDataPricingOption.language = localStorage.getItem(FccGlobalConstant.LANGUAGE) !== null ?
      localStorage.getItem(FccGlobalConstant.LANGUAGE) : '';

    try {
      const response = await this.commonService.getCodeDataDetails(this.codeDataPricingOption).toPromise();
      const jsonResponse = JSON.stringify(response.body.items);
      sessionStorage.setItem("ln_pricing_option", jsonResponse);
    } catch (error) {
      console.error('Error fetching pricing options:', error);
    }
  }

  setupRemittanceSelectedRow(){
    if(this.mode === FccGlobalConstant.DRAFT_OPTION && this.repaymentForm){
      if (this.repaymentForm.get('paymentRemittanceInst')) {
        const event = {
          description: (this.repaymentForm.get('paymentRemInstDescription') && this.repaymentForm.get('paymentRemInstDescription').value) ?
            this.repaymentForm.get('paymentRemInstDescription').value : null,
          currency: (this.repaymentForm.get('lnPaymentCurrency') && this.repaymentForm.get('lnPaymentCurrency').value) ?
            this.repaymentForm.get('lnPaymentCurrency').value : null,
          accountNumber: (this.repaymentForm.get('paymentRemInstAccountNo') && this.repaymentForm.get('paymentRemInstAccountNo').value) ?
            this.repaymentForm.get('paymentRemInstAccountNo').value : "",
          riMethod: (this.repaymentForm.get('paymentRemPaymentMethod') && this.repaymentForm.get('paymentRemPaymentMethod').value) ?
            this.repaymentForm.get('paymentRemPaymentMethod').value : null,
          imtMessage: (this.repaymentForm.get('paymentRemImtMessages') && this.repaymentForm.get('paymentRemImtMessages').value) ?
            this.repaymentForm.get('paymentRemImtMessages').value : ""
        };
        this.patchFieldParameters(this.repaymentForm.get('paymentRemittanceInst'),{ columns: this.facilityDetailsService.getColumns() });
        this.patchFieldParameters(this.repaymentForm.get('paymentRemittanceInst'),{ data: [event] });
        this.repaymentForm.get('paymentRemittanceInst')[FccGlobalConstant.PARAMS][FccGlobalConstant.SELECTED_ROW] = event;
      }
    }
  }


  ngOnDestroy() {
    if (this.subscriptionArray && this.subscriptionArray.length > 0){
      this.subscriptionArray.forEach(sub => {
        sub.unsubscribe();
      });
    }
    // MPS-92644 - After screen load, If user directly go to payment preview section, adhoc payment and RI field display handled.
    if(this.mode === FccGlobalConstant.DRAFT_OPTION){
      this.repaymentForm = this.stateService.getSectionData(FccGlobalConstant.LN_REPAYMENT);
      if(this.form.get('paymentScheduleType')?.value === 'FLEX'){
        this.repaymentForm.get('adhocPaymentAllowed')[this.params][FccGlobalConstant.PREVIEW_SCREEN] = true;
        this.repaymentForm.get('adhocPaymentAllowed')[this.params][FccGlobalConstant.RENDERED] = true;
      }
      if(this.repaymentForm.get('paymentRemInstDescription')?.value){
        this.setupRemittanceSelectedRow();
      }
      this.stateService.setStateSection(FccGlobalConstant.LN_REPAYMENT, this.repaymentForm);
    }
    if(this.tnxTypeCode !== FccGlobalConstant.N002_NEW && this.form?.get('loanRequestTypeOptionsLoanSection').value) {
      const loanrequest = this.form.get('loanRequestTypeOptions').value.toUpperCase();
      this.patchFieldValueAndParameters(this.form.get('loanRequestTypeOptionsLoanSection'), loanrequest, {});
    }
    this.stateService.setStateSection(FccGlobalConstant.LN_GENERAL_DETAILS, this.form);
  }

  hideEntityFeilds(){
    if (this.form && this.form.get('loanDetailsEntity') && this.form.get('entity')) {
    this.form.get('entity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
    this.form.get('loanDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
    }
  }  

  getCurrencySymbol(curCode: string): string {
    if (this.currencySymbolDisplayEnabled) {
      return this.commonService.getCurrencySymbol(curCode, '');
    }
    else {
      return curCode;
    }
  }

  getRemittanceConfigValues() {
    const eventFormData = this.stateService.getSectionData('eventDetails', this.productCode, false, 'EVENTSTATE');
    const keyMap = new Map<string, string>([
      ['2', this.productCode],
      ['3', this.subProductCode],
      ['4', this.tnxTypeCode],
      ['5', this.subTnxTypeCode]
    ]);
    if (eventFormData?.get('lnTransactionType')) {
      keyMap.set('4', eventFormData.get('lnTransactionType')?.value);
      keyMap.set('5', eventFormData.get('lnSubTransactionType')?.value);
    }
    if (keyMap.get('4')) {
      this.commonService.getDBParameterConfiguredValues('P898', keyMap).subscribe(response => {
        const paramData = response?.paramDataList?.[0];
        if (paramData) {
          const isProductMatch =
            [FccGlobalConstant.PRODUCT_LN, FccGlobalConstant.PRODUCT_DEFAULT].includes(paramData[FccGlobalConstant.KEY_2]) &&
            [FccGlobalConstant.SUB_PRODUCT_LNDR, FccGlobalConstant.PRODUCT_DEFAULT].includes(paramData[FccGlobalConstant.KEY_3]);
          if (isProductMatch) {
            const key4Value = paramData[FccGlobalConstant.KEY_4];
            const dataValue = paramData[FccGlobalConstant.DATA_1];
            const remittanceMap = new Map<string, (value: string) => void>([
              [FccGlobalConstant.N002_NEW, val => this.lendingService.remittanceInst = val],
              [FccGlobalConstant.N002_AMEND, val => this.lendingService.remittanceInstForIncrease = val],
              [FccGlobalConstant.N002_INQUIRE, val => this.lendingService.remittanceInstForRepayment = val],
              [FccGlobalConstant.N002_QUICK_LOAN_REPRICE, val => this.lendingService.remittanceInstForQLR = val]
            ]);
            remittanceMap.forEach((setter, key) => {
              if (key4Value === key || key4Value === FccGlobalConstant.PRODUCT_DEFAULT) {
                setter(dataValue);
              }
            });
          } else {
            this.lendingService.remittanceInst = 'false';
            this.lendingService.remittanceInstForIncrease = 'false';
            this.lendingService.remittanceInstForQLR = 'false';
            this.lendingService.remittanceInstForRepayment = 'false';
          }
        } else {
          this.lendingService.remittanceInst = 'false';
          this.lendingService.remittanceInstForIncrease = 'false';
          this.lendingService.remittanceInstForQLR = 'false';
          this.lendingService.remittanceInstForRepayment = 'false';
        }
      });
    }
  }
  
}
