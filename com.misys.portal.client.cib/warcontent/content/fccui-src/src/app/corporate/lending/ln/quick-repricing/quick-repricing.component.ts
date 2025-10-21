import { DatePipe } from '@angular/common';
import { AfterViewInit, Component, OnInit, OnDestroy } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { DynamicDialogRef } from 'primeng';
import { ConfirmationService } from 'primeng/api';


import { FccGlobalConstantService } from '../../../../../app/common/core/fcc-global-constant.service';
import { CodeDataService } from '../../../../../app/common/services/code-data.service';
import { DropDownAPIService } from '../../../../../app/common/services/dropdownAPI.service';
import { EventEmitterService } from '../../../../../app/common/services/event-emitter-service';
import { MultiBankService } from '../../../../../app/common/services/multi-bank.service';
import { ResolverService } from '../../../../../app/common/services/resolver.service';
import { SearchLayoutService } from '../../../../../app/common/services/search-layout.service';
import { SessionValidateService } from '../../../../../app/common/services/session-validate-service';

import { CorporateCommonService } from '../../../../../app/corporate/common/services/common.service';
import { CommonService } from '../../../../../app/common/services/common.service';
import { FCCFormGroup } from '../../../../../app/base/model/fcc-control.model';
import { LnProductComponent } from '../initiation/ln-product/ln-product.component';
import { HOST_COMPONENT } from '../../../../../app/shared/FCCform/form/form-resolver/form-resolver.directive';
import { ProductStateService } from '../../../../../app/corporate/trade/lc/common/services/product-state.service';
import { CustomCommasInCurrenciesPipe } from '../../../../../app/corporate/trade/lc/initiation/pipes/custom-commas-in-currencies.pipe';
import { UtilityService } from '../../../../../app/corporate/trade/lc/initiation/services/utility.service';
import { FilelistService } from '../../../../../app/corporate/trade/lc/initiation/services/filelist.service';
import { FacilityDetailsService } from '../initiation/services/facility-details.service';
import { LendingCommonDataService } from '../../common/service/lending-common-data-service';
import { CurrencyConverterPipe } from '../../../../../app/corporate/trade/lc/initiation/pipes/currency-converter.pipe';
import { FccGlobalConstant } from '../../../../../app/common/core/fcc-global-constants';
import { CodeData } from '../../../../../app/common/model/codeData';
import { Subject } from 'rxjs';
import { Validators } from '@angular/forms';
import { LeftSectionService } from '../../../../../app/corporate/common/services/leftSection.service';
import { FccGlobalConfiguration } from '../../../../common/core/fcc-global-configuration';

@Component({
  selector: 'app-quick-repricing',
  templateUrl: './quick-repricing.component.html',
  styleUrls: ['./quick-repricing.component.scss'],
  providers: [{ provide: HOST_COMPONENT, useExisting: QuickLoanRepricingComponent }]
})
export class QuickLoanRepricingComponent extends LnProductComponent implements OnInit, AfterViewInit {

  form: FCCFormGroup;
  module = `${this.translateService.instant('quickLoanRepricing')}`;
  bankServerDateObj: any;
  bankServerDate: string;
  riskTypes: any;
  facilityDetails: any;
  productCode: string = 'LN';
  loanDetailsReference: any;
  corporateReferenceValueList: any;
  riskTypeCodeID: any;
  riskTypeDataArray: any[];
  selectedRiskType: any;
  loanRequestTypeOptions: string;
  lnRefID: string;
  repricingFreqCodeData: any;
  facilityEffectiveDate: any;
  facilityID: any;
  codeData = new CodeData();
  facilityMaturityDate: any;
  facilityExpiryDate: any;
  facilityData: any;
  maturityDateMandatory: boolean;
  dealId: any;
  riskTypesList: any;
  loanMaturityDateErrors: any;
  loanEffectiveDateErrors: any;
  isEffectiveDateFlag: any;
  repricingDatesValidationInprocess: boolean;
  loanEffectiveDate: any = 'qlEffectiveDate';
  dateRequestParams: any = {};
  applDate: any;
  validateAmountWithrepricingDate: Subject<any> = new Subject<any>();
  commitmentDataWithrepricingDate: Subject<any> = new Subject<any>();
  isRepricingDateFlag: boolean;
  validAmt: any;
  amtVal: any;
  amountErrors: any;
  iso: string;
  generalDetailsSection: FCCFormGroup;
  selectedBorrower: any;
  repricingdateValidation: any;
  remittanceFlag: any;
  tableColumns: any;
  selectedBorrowerId: any;
  configuredKeysList = 'REMITTANCE_INSTRUCTION_SECTION_REQUIRED_FOR_QUICK_REPRICING';
  keysNotFoundList: any;
  constructor(protected commonService: CommonService, protected sessionValidation: SessionValidateService,
              protected stateService: ProductStateService, protected translateService: TranslateService,
              protected eventEmitterService: EventEmitterService, protected dropdownAPIService: DropDownAPIService,
              public fccGlobalConstantService: FccGlobalConstantService, protected confirmationService: ConfirmationService,
              protected customCommasInCurrenciesPipe: CustomCommasInCurrenciesPipe, protected searchLayoutService: SearchLayoutService,
              protected utilityService: UtilityService, protected resolverService: ResolverService,
              protected fileArray: FilelistService, protected dialogRef: DynamicDialogRef,
              public datePipe: DatePipe, protected multiBankService: MultiBankService,
              protected facilityDetailsService: FacilityDetailsService, protected currencyConverterPipe: CurrencyConverterPipe,
              protected codeDataService: CodeDataService, protected lendingService: LendingCommonDataService,
              protected corporateCommonService: CorporateCommonService, protected leftSectionService: LeftSectionService,
              protected fccGlobalConfiguration: FccGlobalConfiguration,
    ) {
super(eventEmitterService, stateService, commonService, translateService, confirmationService,
customCommasInCurrenciesPipe, searchLayoutService, utilityService, resolverService, fileArray,
dialogRef, currencyConverterPipe);
}

ngAfterViewInit(): void {
  this.facilityDetails.pricingOptions.forEach(element => {
    if (this.form.get('qlPricingOptions').value === element.id) {
      if(element.maturityDateMandatory === 'Y'){
        this.maturityDateMandatory = true;
      }
    }
  });
  if (this.form && this.form.get('qlRepricingCurrency') && this.form.get('qlRepricingOutstanding')) {
    this.onBlurQlRepricingOutstanding();
    if (this.amountErrors) {
      this.form.get('qlRepricingOutstanding').setErrors(this.amountErrors);
      this.form.get('qlRepricingOutstanding').markAsDirty();
      this.form.get('qlRepricingOutstanding').markAsTouched();
    }
  } 
  if (this.form.get('qlEffectiveDate') && this.form.get('qlEffectiveDate').value) {
    const event = {
      value: this.form.get('qlEffectiveDate').value
    };
    this.onClickQlEffectiveDate(event);
  }
  if(this.mode !== FccGlobalConstant.VIEW){
      this.validateLoanMaturityDate();
      this.validateLoanRepricingDate();
  }
}

  ngOnInit(): void {
    super.ngOnInit();
    window.scroll(0, 0);
    this.mode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.MODE);
    this.generalDetailsSection = this.stateService.getSectionData(FccGlobalConstant.LN_GENERAL_DETAILS);
    this.facilityID = this.generalDetailsSection.get('facilityID').value;
    this.facilityEffectiveDate = this.generalDetailsSection.get('effectiveDate');
    this.facilityMaturityDate = this.generalDetailsSection.get('maturityDate');
    this.riskTypesList = this.generalDetailsSection?.get('riskTypesList')?.value;
    this.facilityExpiryDate = this.generalDetailsSection.get('expiryDate');
    this.loanRequestTypeOptions = this.generalDetailsSection?.get('loanRequestTypeOptions')?.value;
    this.facilityData = this.generalDetailsSection?.get('facilityData')?.value;
    this.keysNotFoundList = this.fccGlobalConfiguration.configurationValuesCheck(this.configuredKeysList);
    this.selectedBorrower = this.generalDetailsSection?.get('loanDetailsReference')?.value;
      this.commonService.applDateService.subscribe(res => {
        this.applDate = res;
        this.initializeFormGroup();
        this.commonService.formatForm(this.form);
        if (this.form && this.form.get('lnRepriceCurrency') && this.form.get('qlRepricingOutstanding')) {
          this.onBlurQlRepricingOutstanding();
          if (this.amountErrors) {
            this.form.get('qlRepricingOutstanding').setErrors(this.amountErrors);
            this.form.get('qlRepricingOutstanding').markAsDirty();
            this.form.get('qlRepricingOutstanding').markAsTouched();
          }
        }
      });
      if(this.mode !== FccGlobalConstant.VIEW) {
        this.setBankServerDate();
      }
  }
   initializeFormGroup() {
        const sectionName = FccGlobalConstant.LN_QUICK_REPRICING;
        this.facilityDetails = this.facilityDetailsService.getFacilityDetailsObj();
        this.form = this.stateService.getSectionData(sectionName);
        const generaDetailsSection = this.stateService.getSectionData(
          FccGlobalConstant.LN_GENERAL_DETAILS);
        if (generaDetailsSection.get('loanDetailsReference') !== null) {
          this.corporateReferenceValueList = generaDetailsSection.get('loanDetailsReference').value;
          this.loanDetailsReference = generaDetailsSection.get('loanDetailsReference').value;
          this.dealId = generaDetailsSection?.get('dealID')?.value;
        }
        this.iso = this.form.get('lnRepriceCurrency')?.value;
        this.setBankServerDate();
        this.getFacilityDetails();

        this.lendingService.getRepricingFrequencyCodeData().subscribe(response => {
          this.repricingFreqCodeData = response.body.items;
        });

        this.facilityData?.borrowers?.forEach(item => {
          if(item.fccReference === this.loanDetailsReference){
            this.selectedBorrowerId = item.borrowerId;
          }
        });
        
        this.remittanceFlag = this.lendingService.remittanceInstForQLR;
        this.patchFieldValueAndParameters(this.form.get('qlRemittanceFlag'),
        this.commonService.isEmptyValue(this.remittanceFlag) ? 'true' : this.remittanceFlag, {});
        if(this.mode !== 'view'){
        const rawOutstandingValue = this.commonService.replaceCurrency(this.form.get('repriceBalanceOutstanding')?.value);
        const outstandingAmount = this.currencyConverterPipe.transform(rawOutstandingValue, this.form.get('lnRepriceCurrency')?.value);
        const balanceOutstanding = `${this.form.get('lnRepriceCurrency')?.value} ${outstandingAmount}`;
        if(!isNaN(parseFloat(this.commonService.replaceCurrency(
          this.form.get('repriceBalanceOutstanding')?.value)))){
          this.patchFieldValueAndParameters(this.form.get('repriceBalanceOutstanding'), balanceOutstanding, {});
        }
      }
      if (!this.lendingService.isChangeQuickRepriceDate){
        this.patchFieldValueAndParameters(this.form.get('qlEffectiveDate'), new Date(), {});
      }
        this.setEffectiveDateAsPerTheBusinessDayRule();
        if (this.remittanceFlag !== 'false') {
          this.form.get('qlRemittanceInst')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          this.setupRemittanceInstructions();
          if (this.form.get('lnRepriceCurrency') && this.form.get('lnRepriceCurrency').value !== '') {
            this.setupRemittanceInstructionsBasedOnCurrency();
          }
        } else {
          this.form.get('qlRemittanceInst')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          this.form.get('qlRemittanceInst').setValidators([]);
          this.form.get('qlRemittanceInst').setErrors(null);
        }
        if (this.form.get('qlRemittanceInst')) {
          const event = {
            description: (this.form.get('qlRemInstDescription') && this.form.get('qlRemInstDescription').value) ?
              this.form.get('qlRemInstDescription').value : null,
            currency: (this.form.get('lnRepriceCurrency') && this.form.get('lnRepriceCurrency').value) ?
              this.form.get('lnRepriceCurrency').value : null,
            accountNumber: (this.form.get('qlRemInstAccountNo') && this.form.get('qlRemInstAccountNo').value) ?
              this.form.get('qlRemInstAccountNo').value : "",
            riMethod: (this.form.get('qlRemPaymentMethod') && this.form.get('qlRemPaymentMethod').value) ?
              this.form.get('qlRemPaymentMethod').value : null,
            imtMessage: (this.form.get('qlRemImtMessages') && this.form.get('qlRemImtMessages').value) ?
              this.form.get('qlRemImtMessages').value : ""
          };
          this.form.get('qlRemittanceInst')[FccGlobalConstant.PARAMS][FccGlobalConstant.SELECTED_ROW] = event;
        }
        const drawdownRepricingDate = generaDetailsSection.get('drawdownRepricingDate').value;
        if(this.form.get('qlEffectiveDate').value && drawdownRepricingDate){
          const rollOverDate=this.utilityService.transformddMMyyyytoDate(drawdownRepricingDate);
          if(!this.utilityService.compareDateFields(this.form.get('qlEffectiveDate').value,rollOverDate) ){
            this.patchFieldValueAndParameters(this.form.get('qlEffectiveDate'), rollOverDate, {});
          }
         }
      }

    setBankServerDate() {
      this.commonService.globalBankDate$.subscribe(
         date => {
           this.bankServerDateObj = date;
           this.bankServerDate = this.utilityService.transformDateFormat(this.bankServerDateObj);
           this.form.get('qlEffectiveDate')[this.params][FccGlobalConstant.MIN_DATE] = this.bankServerDateObj;
           if(this.form.get('qlEffectiveDate').value){
            if(!this.utilityService.compareDateFields(this.form.get('qlEffectiveDate').value,this.bankServerDateObj)){
              this.patchFieldValueAndParameters(this.form.get('qlEffectiveDate'), this.bankServerDateObj, {});
            }
           }
         }
       );
     }
     getFacilityDetails() {
         const internalReferenceList = this.multiBankService.getBorrowerReferenceInternalList();
         internalReferenceList.forEach(reference => {
           if (this.corporateReferenceValueList === reference.value) {
             this.lnRefID = reference.id;
           }
         });
         this.repricingdateValidation = this.facilityDetailsService.getRepricingdateValidation();
         this.form.updateValueAndValidity();
         this.facilityDetails?.pricingOptions?.forEach(element => {
            if (this.form.get('qlPricingOptions').value === element.id) {
              this.updatePricingOptionDependentFields(element);
            }
          });
          const paramId = 'P768';
          const key1 = this.stateService.getSectionData(
            FccGlobalConstant.LN_GENERAL_DETAILS).get('issuingBankAbbvName').value;
          const key2 = this.facilityDetails.type;
          const key3 = 'QUICKROLLOVER';
          this.commonService.getParameterConfiguredValues(key1, paramId, key2, key3).subscribe(resp => {
            if (resp && resp.paramDataList) {
              resp.paramDataList.forEach(element => {
                const translatedLegalTextVal = `${this.translateService.instant(element.data_1)}`;
                this.patchFieldValueAndParameters(this.form.get('legalTextValue'), translatedLegalTextVal, {});
                this.patchFieldValueAndParameters(this.form.get('acceptLegalText'), 'Y', {});
              });
            }
          });
         if (this.facilityDetailsService.getRiskTypes() && this.facilityDetailsService.getRiskTypes().length === 1) {
           this.selectedRiskType = this.facilityDetailsService.getRiskTypes()[0];
          //  this.setFieldsInLoan();
         } 
       }
         /*
   * This method validates the past dates for effective date field wr.t applcation date.
   */
  checkPastDateOfCalenderForEffectiveDate() {
    const selectedEffectiveDate = this.form.get('qlEffectiveDate').value;
    const appDateField = this.form.get('qlApplDate').value ? this.form.get('qlApplDate').value : this.applDate;

    if (this.commonService.isnonEMptyString(appDateField) && 
    selectedEffectiveDate >= this.utilityService.transformddMMyyyytoDate(appDateField)) {
      return true;
    } else {
      return false;
    }
  }

       onClickQlEffectiveDate(event) {
        if (event.value) {
          this.patchFieldValueAndParameters(this.form.get('qlEffectiveDate'), event.value, {});
          this.form.get('qlEffectiveDate')[FccGlobalConstant.PARAMS][FccGlobalConstant.WARNING] = '';
          this.form.get('qlRepricingDate')[FccGlobalConstant.PARAMS][FccGlobalConstant.WARNING] = '';
          if (this.isEffectiveDateFlag && this.checkPastDateOfCalenderForEffectiveDate()) {
            this.setEffectiveDateAsPerTheBusinessDayRule();
          } else {
            this.isEffectiveDateFlag = true;
            this.calculateRepricingDate();
          }
          this.validateLoanEffectiveDate();
          this.lendingService.isChangeQuickRepriceDate = true;
        }
      }

       /**
   * Validates the data entered as the Effective Date.
   */
  validateLoanEffectiveDate() {
    if (!this.form.get('qlEffectiveDate').value) {
      return true;
    }

    // Test that the loan effective date is greater than or equal to the
    // current date
    const currentDate = new Date();
    // set the hours to 0 to compare the date values
    currentDate.setHours(0, 0, 0, 0);
    this.bankServerDateObj.setHours(0, 0, 0, 0);

    // compare the values of the current date and transfer date
    const isValid = this.utilityService.compare(this.form.get('qlEffectiveDate').value, this.bankServerDateObj) < 0 ? false : true;
    if (!isValid) {
      this.form.get('qlEffectiveDate').setErrors(
        {
          effectiveDateGreaterThanSystemDate: {
            date: this.utilityService.transformDateFormat(
              this.form.get('qlEffectiveDate').value)
          }
        }
      );
    }

    // Test that the loan effective date is greater than or equal to the
    // facility effective date
    if(this.commonService.isnonEMptyString(this.facilityEffectiveDate.value)){
      const facilityEffectiveDate = this.utilityService.transformddMMyyyytoDate(this.facilityEffectiveDate.value);
      if (!this.utilityService.compareDateFields(this.form.get('qlEffectiveDate').value, facilityEffectiveDate)) {
        this.form.get('qlEffectiveDate').setErrors(
          {
            loanEffDateGreaterThanFacEffDateError: {
              date: this.utilityService.transformDateFormat(
                this.form.get('qlEffectiveDate').value),
              faclityDate: this.facilityEffectiveDate.value
            }
          }
        );
      }
    }

    // Test that the loan effective date is less than or equal to the
    // facility expiry date
    if(this.commonService.isnonEMptyString(this.facilityExpiryDate.value)){
      const facExpDate = this.utilityService.transformddMMyyyytoDate(this.facilityExpiryDate.value);
      if (!this.utilityService.compareDateFields(facExpDate, this.form.get('qlEffectiveDate').value)) {
        this.form.get('qlEffectiveDate').setErrors(
          {
            loanEffDateLessThanFacExpDateError: {
              date: this.utilityService.transformDateFormat(
                this.form.get('qlEffectiveDate').value),
              expiryDate: this.facilityExpiryDate.value
            }
          }
        );
      }
    }

    // Test that the loan effective date is less than or equal to the
    // facility maturity date
    if(this.commonService.isnonEMptyString(this.facilityMaturityDate.value)){
      const facMaturityDate = this.utilityService.transformddMMyyyytoDate(this.facilityMaturityDate.value);
      if (!this.utilityService.compareDateFields(facMaturityDate, this.form.get('qlEffectiveDate').value)) {
        this.form.get('qlEffectiveDate').setErrors(
          {
            loanEffDateLessThanFacMatDateError: {
              date: this.utilityService.transformDateFormat(
                this.form.get('qlEffectiveDate').value),
              maturityDate: this.facilityMaturityDate.value
            }
          }
        );
      }
    }

    // Test that the loan effective date is less than loan maturity date
    const loanMaturityDate = this.form.get('loanMaturityDate');
    if (this.form.get('qlEffectiveDate') && loanMaturityDate
      && this.form.get('qlEffectiveDate').value && loanMaturityDate.value) {
      if (!this.utilityService.compareDateFields(loanMaturityDate.value, this.form.get('qlEffectiveDate').value)) {
        this.form.get('qlEffectiveDate').setErrors(
          {
            loanEffDateLessThanLoanMatDateError: {
              date: this.utilityService.transformDateFormat(
                this.form.get('qlEffectiveDate').value),
              lnMaturityDate: this.utilityService.transformDateFormat(
                loanMaturityDate.value)
            }
          }
        );
      }
    }
    this.pastDateValidationForEffectiveDate();
    if (this.form.get('qlEffectiveDate') && this.form.get('qlEffectiveDate').errors) {
      this.form.get('qlEffectiveDate').markAsDirty();
      this.form.get('qlEffectiveDate').markAsTouched();
      this.loanEffectiveDateErrors = this.form.get('qlEffectiveDate').errors;
    }
  }
    /*
   * This method validates the past dates for effective date field.
   */
    pastDateValidationForEffectiveDate() {
      const currentServerDate = new Date();
      currentServerDate.setHours(0, 0, 0, 0);
      const selectedEffectiveDate = this.form.get('qlEffectiveDate').value;
  
      if (!this.form.get('qlEffectiveDateHiddenField').value) {
        this.patchFieldValueAndParameters(this.form.get('qlEffectiveDateHiddenField'), this.bankServerDateObj, {});
      }
  
      this.repricingDatesValidationInprocess = false;
  
      if (!this.repricingDatesValidationInprocess) {
        // checks the calculated effecitbe dtae is smaller or equals to entered date.
        if (selectedEffectiveDate < this.form.get('qlEffectiveDateHiddenField').value) {
          this.repricingDatesValidationInprocess = true;
          return false;
        }
      }
      this.repricingDatesValidationInprocess = false;
      return true;
    }

    /*this method makes the ajax call to get the business date from loan iq*/
    setEffectiveDateAsPerTheBusinessDayRule() {
      let convertedEffectiveDate = this.form.get('qlEffectiveDate').value;
      if (convertedEffectiveDate !== '' && convertedEffectiveDate !== null && convertedEffectiveDate !== undefined) {
        convertedEffectiveDate = this.utilityService.transformDateFormat(
          convertedEffectiveDate);
      }
      const effectiveDate = convertedEffectiveDate ? convertedEffectiveDate : this.applDate;
      if (this.form.get('qlPricingOptions').value !== '' && effectiveDate !== '' && this.form.get('lnRepriceCurrency').value
        && this.form.get('lnRepriceCurrency').value !== '') {
        this.dateRequestParams = {};
        this.dateRequestParams.dateToValidate = effectiveDate;
        this.dateRequestParams.isRepricingDate = 'N';
        this.dateRequestParams.boFacilityId = this.facilityID;
        this.dateRequestParams.currency = this.form.get('lnRepriceCurrency').value;
        this.dateRequestParams.pricingOptionName = this.form.get('qlPricingOptions').value;
        this.dateRequestParams.dealId = this.stateService.getSectionData(
          FccGlobalConstant.LN_GENERAL_DETAILS).get('dealID').value;
        this.dateRequestParams.operation = '';
        this.dateRequestParams.borrowerId = this.lnRefID;
        this.commonService.getValidateBusinessDate(this.dateRequestParams).subscribe((res) => {
          if (res && res.adjustedLocalizedDate) {
            let formattedDate = this.form.get('qlEffectiveDate').value;
            formattedDate = this.utilityService.transformDateFormat(formattedDate);
            if (formattedDate.toString() === res.adjustedLocalizedDate.toString()) {
              this.isEffectiveDateFlag = true;
              this.form.get('qlEffectiveDate').enable();
            } else {
              this.isEffectiveDateFlag = false;
              this.populateBusinessDateForEffectiveDateField(res.adjustedDate);
            }
            this.validateLoanEffectiveDate();
            // this.validateLoanMaturityDate();
            this.calculateRepricingDate();
            this.validateLoanRepricingDate();
            if (this.form.get('defaultQlEffectiveDate') && this.form.get('defaultQlEffectiveDate').value === '') {
              this.setDefaultEffectiveDate();
            }
          }
        });
      }
    }

      /*
   * This method sets the value of effective date in hidden field on change of currency.
   */
  setDefaultEffectiveDate() {
    const effectiveDateField = this.form.get('qlEffectiveDate');
    if (effectiveDateField && effectiveDateField.value !== '') {
      this.patchFieldValueAndParameters(this.form.get('defaultQlEffectiveDate'), effectiveDateField.value, {});
    }
  }

      /**
   * This method render the loan iq business date for effective date
   */
  populateBusinessDateForEffectiveDateField(response) {
    if (response) {
      const dateParts = response.toString().split('/');
      const dateObject = new Date(dateParts[FccGlobalConstant.LENGTH_2],
        dateParts[FccGlobalConstant.LENGTH_1] - FccGlobalConstant.LENGTH_1, dateParts[FccGlobalConstant.LENGTH_0]);

      const defaultEffectiveDate = this.form.get('defaultQlEffectiveDate').value;
      const appDateField = this.form.get('qlApplDate').value ? this.form.get('qlApplDate').value : this.applDate;
      const effectiveDateField = this.form.get('qlEffectiveDate').value;
      if (appDateField && effectiveDateField && defaultEffectiveDate && !this.isEffectiveDateFlag) {
        if (this.utilityService.compareDateFields(
          effectiveDateField, this.utilityService.transformddMMyyyytoDate(appDateField))
          && this.utilityService.compareDateFields(defaultEffectiveDate, effectiveDateField)) {
          this.form.get('qlEffectiveDate').setErrors(
            { defaultEffectiveDateErrorMsg: { date: defaultEffectiveDate } }
          );
          const formattedDate = this.utilityService.transformDateFormat(dateObject);
          this.form.get('qlEffectiveDate')[FccGlobalConstant.PARAMS][FccGlobalConstant.WARNING] =
            `${this.translateService.instant('effectiveDateBusinessDayValidationErrorMsg', {
              date: formattedDate
            })}`;
        } else {
          const formattedDate = this.utilityService.transformDateFormat(dateObject);
          this.form.get('qlEffectiveDate')[FccGlobalConstant.PARAMS][FccGlobalConstant.WARNING]
            = `${this.translateService.instant('effectiveDateBusinessDayValidationErrorMsg', {
              date: formattedDate
            })}`;
          this.form.get('qlEffectiveDate').setErrors(
            { effectiveDateBusinessDayValidationErrorMsg: { date: effectiveDateField } }
          );
        }
      }
      if (!this.form.get('lnRepriceCurrency').value && !this.form.get('qlPricingOptions').value) {
        this.form.controls[this.loanEffectiveDate].disable();
      } else {
        this.form.controls[this.loanEffectiveDate].enable();
      }
      this.patchFieldValueAndParameters(this.form.get('qlEffectiveDate'), dateObject, {});
      if (this.form.get('qlEffectiveDate').value) {
        this.isEffectiveDateFlag = true;
      }
    }
  }
  updatePricingOptionDependentFields(element) {
    this.lendingService.updateLoanMaturityDate(this.form, element, 'qlMaturityDate', 
      this.facilityMaturityDate, this.maturityDateMandatory);
  this.lendingService.updateMatchFunding(this.form, element, 'matchFunding');
  this.lendingService.populateRepricingFrequency(this.form, this.facilityDetails, 
    'qlPricingOptions', 'qlRepricingFrequency', 'qlRepricingDate', this.repricingFreqCodeData, 
    this.codeData, this.commonService);
  }

    /**
   * Calculate the Repricing Date
   */
    calculateRepricingDate() {
      const effDate = this.form.get('qlEffectiveDate');
      if (this.form.get('qlEffectiveDate').value) {
        if (this.form.get('qlRepricingFrequency')[FccGlobalConstant.PARAMS][FccGlobalConstant.OPTIONS].length !== 0) {
          this.form.get('qlRepricingFrequency').enable();
          this.setMandatoryField(this.form, 'qlRepricingFrequency', true);
          if (this.form.get('qlRepricingFrequency').value) {
            this.form.get('qlRepricingDate').disable();
            this.setMandatoryField(this.form, 'qlRepricingDate', true);
            this.patchFieldValueAndParameters(this.form.get('qlRepricingDate'), this.addDates(effDate), {});
            this.setRepricingDateAsPerTheBusinessDayRule();
            this.form.get('qlRepricingDate').updateValueAndValidity();
          }
        }
      }
    }

      /**
   * Date addition utility
   */
  addDates(date) {
    if (date.value && this.form.get('qlRepricingFrequency').value) {
      const frequency = this.form.get('qlRepricingFrequency').value;
      let frequencyNo;
      let frequencyMultiplier;
      let frequencyMultiplierFullForm;

      if (this.form.get('qlRepricingFrequency').value.length > 0) {
        frequencyNo = frequency.substring(0, frequency.length - 1);
        frequencyMultiplier = frequency.substring(frequency.length - 1, frequency.length);
      }

      if (frequencyMultiplier === 'W') {
        frequencyMultiplierFullForm = 'week';
      } else if (frequencyMultiplier === 'M') {
        frequencyMultiplierFullForm = 'month';
      } else if (frequencyMultiplier === 'Y') {
        frequencyMultiplierFullForm = 'year';
      } else if (frequencyMultiplier === 'D') {
        frequencyMultiplierFullForm = 'day';
      }
      return this.utilityService.addToDate(date.value, frequencyMultiplierFullForm, parseInt(frequencyNo, 10));
    }
  }
      /**
   * this method makes the ajax call to get the business date from loan iq
   */
  setRepricingDateAsPerTheBusinessDayRule() {
    let convertedRepricingDate = this.form.get('qlRepricingDate').value;
    if (convertedRepricingDate !== '' && convertedRepricingDate !== null && convertedRepricingDate !== undefined) {
      convertedRepricingDate = this.utilityService.transformDateFormat(
        convertedRepricingDate);
    }
    if (this.form.get('qlPricingOptions').value !== '' && convertedRepricingDate !== '' && this.form.get('lnRepriceCurrency').value &&
      this.form.get('lnRepriceCurrency').value !== '') {
      this.dateRequestParams = {};
      this.dateRequestParams.dateToValidate = convertedRepricingDate;
      this.dateRequestParams.isRepricingDate = 'Y';
      this.dateRequestParams.boFacilityId = this.facilityID;
      this.dateRequestParams.currency = this.form.get('lnRepriceCurrency').value;
      this.dateRequestParams.pricingOptionName = this.form.get('qlPricingOptions').value;
      this.dateRequestParams.dealId = this.stateService.getSectionData(
        FccGlobalConstant.LN_GENERAL_DETAILS).get('dealID').value;
      this.dateRequestParams.operation = '';
      this.dateRequestParams.borrowerId = this.lnRefID;
      this.commonService.getValidateBusinessDate(this.dateRequestParams).subscribe((res) => {
        if (res && res.adjustedLocalizedDate) {
          let formattedDate = this.form.get('qlRepricingDate').value;
          formattedDate = this.utilityService.transformDateFormat(formattedDate);
          if (formattedDate.toString() === res.adjustedLocalizedDate.toString()) {
            this.isRepricingDateFlag = true;
          } else if (formattedDate) {
            this.isRepricingDateFlag = false;
            this.form.get('qlRepricingDate')[FccGlobalConstant.PARAMS][FccGlobalConstant.WARNING] =
              `${this.translateService.instant('repricingDateBusinessDayValidationErrorMsg', {
                date: convertedRepricingDate
              })}`;
          }
          this.populateBusinessDateForRepricing(res);
        }
      });
    }
  }

  
  /**
   * This method render the loan iq business date for repricing
   */
  populateBusinessDateForRepricing(response) {
    if (response) {
      const repricingDate = this.utilityService.transformddMMyyyytoDate(response.adjustedLocalizedDate);
      this.patchFieldValueAndParameters(this.form.get('qlRepricingDate'), repricingDate, {});
    }
  }

  /**
     * Validate the data entered as the Repricing Date.
     */
  validateLoanRepricingDate() {
    if (!this.form.get('qlRepricingDate').value) {
      return true;
    }
    const repricingDate = this.form.get('qlRepricingDate');
    if (repricingDate && repricingDate.value) {
      // Test that the loan Repricing date is greater than or equal to the loan effective date
      const loanEffDate = this.form.get('qlEffectiveDate');
      if (loanEffDate && loanEffDate.value !== '' && this.utilityService.compareDateFields(loanEffDate.value, repricingDate.value)) {
        this.form.get('qlRepricingDate').setErrors(
          {
            loanRepricingDateGreaterThanLoanEffDateError: {
              date: this.utilityService.transformDateFormat(
                repricingDate.value),
              loanEffDate: this.utilityService.transformDateFormat(
                loanEffDate.value)
            }
          }
        );
      }

      // Test that the loan Repricing date is less than or equal to the loan maturity date
      const lnMatDate = this.form.get('qlMaturityDate');
      if (lnMatDate && lnMatDate.value && lnMatDate.value !== ''
        && this.utilityService.compareDateFieldsWithEqual(repricingDate.value, lnMatDate.value)) {
        this.form.get('qlRepricingDate').setErrors(
          {
            loanRepricingDateLessThanLoanMatDateError: {
              date: this.utilityService.transformDateFormat(
                repricingDate.value),
              lnMatDate: this.utilityService.transformDateFormat(
                lnMatDate.value)
            }
          }
        );
      }
      if(this.commonService.isnonEMptyString(this.facilityMaturityDate.value)){
      const facMatDate = this.utilityService.transformddMMyyyytoDate(this.facilityMaturityDate.value);
      if (this.utilityService.compareDateFields(repricingDate.value, facMatDate)) {
        this.form.get('qlRepricingDate').setErrors(
          {
            loanRepricingDateLessThanFacMatDateError: {
              date: this.utilityService.transformDateFormat(
                repricingDate.value),
              facMatDate: this.facilityMaturityDate.value
            }
          }
        );
      }
    }
      if (this.form.get('qlRepricingDate') && this.form.get('qlRepricingDate').value && this.form.get('qlRepricingDate').errors) {
        this.form.get('qlRepricingDate').markAsDirty();
        this.form.get('qlRepricingDate').markAsTouched();
      }
    }
  }
  getColumns() {
    this.tableColumns = [];
    this.tableColumns = [
      {
        field: 'riMethod',
        header: `${this.translateService.instant('riMethod')}`,
        width: '30%'
      },
      {
        field: 'accountNumber',
        header: `${this.translateService.instant('accountNumber')}`,
        width: '30%'
      },
      {
        field: 'imtMessage',
        header: `${this.translateService.instant('imtMessage')}`,
        width: '30%'
      },
      {
        field: 'currency',
        header: `${this.translateService.instant('currency')}`,
        width: '30%'
      },
      {
        field: 'description',
        header: `${this.translateService.instant('description')}`,
        width: '30%'
      }];
    return this.tableColumns;
  }
  
  setupRemittanceInstructions() {
    const remittanceInstData = [];
    this.patchFieldParameters(this.form.get('qlRemittanceInst'), { columns: this.getColumns() });
    if (this.facilityDetails && this.facilityDetails.remittanceInstructions) {
      const remInstList = this.facilityDetails.remittanceInstructions
      .sort((a, b) => a?.['paymentMethod']?.localeCompare(b?.['paymentMethod']));
      for (const remittanceInstructions of remInstList) {
        if (remittanceInstructions.outgoingTransferIndicator && this.selectedBorrowerId === remittanceInstructions.borrowerId) {
          const accountNumber = this.commonService.decodeHtml(remittanceInstructions.accountNo);
          const currency = this.commonService.decodeHtml(remittanceInstructions.currency);
          const description = this.commonService.decodeHtml(remittanceInstructions.description);
          const riMethod = this.commonService.decodeHtml(remittanceInstructions.paymentMethod);
          const imtMessage = this.commonService.decodeHtml(remittanceInstructions.imtMessage);
          const attachmentResultObj: {
            'riMethod': string,
            'imtMessage': string,
            'accountNumber': string,
            'currency': string,
            'description': string
          } = {
            riMethod,
            imtMessage,
            accountNumber,
            currency,
            description
          };
          remittanceInstData.push(attachmentResultObj);
        }
      }
      const filteredRecords = remittanceInstData.filter(
        (value, index, array) =>
          array.findIndex((data) => data.description === value.description) === index);
      this.patchFieldParameters(this.form.get('qlRemittanceInst'), { data: filteredRecords });
      this.patchFieldParameters(this.form.get('qlRemittanceInst'), { datakey: 'description' });
    }
  }

  setupRemittanceInstructionsBasedOnCurrency() {
    const remittanceInstData = [];
    if (this.facilityDetails && this.facilityDetails.remittanceInstructions) {
      const remInstList = this.facilityDetails.remittanceInstructions
      .sort((a, b) => a?.['paymentMethod']?.localeCompare(b?.['paymentMethod']));
      for (const remittanceInstructions of remInstList) {
        if (this.form.get('qlRepricingCurrency').value &&
          (remittanceInstructions.currency === this.form.get('qlRepricingCurrency').value)
          && remittanceInstructions.outgoingTransferIndicator && this.selectedBorrowerId === remittanceInstructions.borrowerId) {
          const accountNumber = this.commonService.decodeHtml(remittanceInstructions.accountNo);
          const currency = this.commonService.decodeHtml(remittanceInstructions.currency);
          const description = this.commonService.decodeHtml(remittanceInstructions.description);
          const riMethod = this.commonService.decodeHtml(remittanceInstructions.paymentMethod);
          const imtMessage = this.commonService.decodeHtml(remittanceInstructions.imtMessage);

          const attachmentResultObj: {
            'riMethod': string,
            'accountNumber': string,
            'imtMessage': string,
            'currency': string,
            'description': string
          } = {
            riMethod,
            accountNumber,
            imtMessage,
            currency,
            description
          };
          remittanceInstData.push(attachmentResultObj);
        }
      }
      const filteredRecords = remittanceInstData.filter(
        (value, index, array) =>
          array.findIndex((data) => data.description === value.description) === index);
      this.patchFieldParameters(this.form.get('qlRemittanceInst'), { columns: this.getColumns() });
      this.patchFieldParameters(this.form.get('qlRemittanceInst'), { data: filteredRecords });
      this.patchFieldParameters(this.form.get('qlRemittanceInst'), { datakey: 'description' });  
    }
  }

  onPanelTableRowSelect(event: any) {
    if (event && event.data) {
      this.patchFieldValueAndParameters(this.form.get('qlRemInstDescription'), event.data.description, {});
      this.patchFieldValueAndParameters(this.form.get('qlRemInstAccountNo'), event.data.accountNumber, {});
      this.patchFieldValueAndParameters(this.form.get('qlRemImtMessages'), event.data.imtMessage, {});
      this.patchFieldValueAndParameters(this.form.get('qlRemPaymentMethod'), event.data.riMethod, {});
      this.facilityDetails.remittanceInstructions.forEach(element => {
        if (element.description === event.data.description && element.accountNo === event.data.accountNumber) {
          this.patchFieldValueAndParameters(this.form.get('qlRemInstLocationCode'), element.locationCode, {});
          this.patchFieldValueAndParameters(this.form.get('qlRemInstServicingGroupAlias'), element.servicingGroupAlias, {});
        }
      });
      this.form.get('qlRemittanceInst').setValidators([]);
      this.form.get('qlRemittanceInst').setErrors(null);
      this.form.get('qlRemittanceInst').updateValueAndValidity();
    }
  }
  
  onPanelTableRowUnSelect(event: any) {
    if (event && event.data) {
      this.patchFieldValueAndParameters(this.form.get('qlRemInstDescription'), '', {});
      this.patchFieldValueAndParameters(this.form.get('qlRemInstLocationCode'), '', {});
      this.patchFieldValueAndParameters(this.form.get('qlRemInstServicingGroupAlias'), '', {});
      this.patchFieldValueAndParameters(this.form.get('qlRemInstAccountNo'), '', {});
      this.patchFieldValueAndParameters(this.form.get('qlRemImtMessages'), '', {});
      this.patchFieldValueAndParameters(this.form.get('qlRemPaymentMethod'), '', {});
      if ((this.remittanceFlag === 'mandatory')
        && this.form.get('qlRemInstDescription') && !this.form.get('qlRemInstDescription').value) {
        this.form.get('qlRemittanceInst').setValidators([Validators.required]);
        this.form.get('qlRemittanceInst').setErrors({ selectRemittanceInstructionError: true });
        this.form.get('qlRemittanceInst').markAsDirty();
      } else {
        this.form.get('qlRemittanceInst').setValidators([]);
        this.form.get('qlRemittanceInst').setErrors(null);
      }
      this.form.get('qlRemittanceInst').updateValueAndValidity();
    }
  }
  

  onClickQlMaturityDate(event) {
    if (event.value) {
      this.patchFieldValueAndParameters(this.form.get('qlMaturityDate'), event.value, {});
      this.calculateRepricingDate();
      this.validateLoanMaturityDate();
      if (this.form.get('qlEffectiveDate') && this.form.get('qlEffectiveDate').errors &&
        this.form.get('qlEffectiveDate').errors.loanEffDateLessThanLoanMatDateError) {
          this.form.get('qlEffectiveDate').setErrors(null);
      }
      // this.validateQlEffectiveDate();
      // this.validateLoanRepricingDate();
    } else if(event) {
      this.validateLoanMaturityDate();
      if (this.form.get('qlRepricingDate') && this.form.get('qlRepricingDate').errors &&
        this.form.get('qlRepricingDate').errors.loanRepricingDateLessThanLoanMatDateError) {
        this.form.get('qlRepricingDate').setErrors(null);
      }
    }
  }
  /**
 * Validates the data entered as the Maturity Date.
 */
  validateLoanMaturityDate() {
    if (!this.form.get('qlMaturityDate').value && !this.maturityDateMandatory) {
      this.form.get('qlMaturityDate').setErrors({ maturityDateMadatoryForPricing:true });
      return true;
    }
    this.form.get('qlMaturityDate').setErrors(null);
    
    const thisObject = this.form.get('qlMaturityDate');

    // Test that the loan maturity date is less than or equal to the
    // facility maturity date
    if(this.commonService.isnonEMptyString(this.facilityMaturityDate.value)){
      const facMatDate = this.utilityService.transformddMMyyyytoDate(this.facilityMaturityDate.value);
      if (!this.utilityService.compareDateFields(facMatDate, thisObject.value)) {
        this.form.get('qlMaturityDate').setErrors(
          {
            loanMatDateGreaterThanFacMatDateError: {
              date: this.utilityService.transformDateFormat(
                thisObject.value),
              facMatDate: this.facilityMaturityDate.value
            }
          }
        );
      }
    }

    // Test that the loan maturity date is greater than or equal to the loan
    // effective date
    const loanEffDate = this.form.get('qlEffectiveDate');
    if (thisObject && loanEffDate && thisObject.value && loanEffDate.value) {
      if (this.utilityService.compare(thisObject.value, loanEffDate.value) <= 0) {
        this.form.get('qlMaturityDate').setErrors(
          {
            loanMatDateLessThanLoanEffDateError: {
              date: this.utilityService.transformDateFormat(
                thisObject.value),
              loanEffDate: this.utilityService.transformDateFormat(
                loanEffDate.value)
            }
          }
        );
      }
    }
    // Test that the loan maturity date is greater than  or equal to the repricing date
    const repricingDate = this.form.get('qlRepricingDate');
    if (thisObject && repricingDate && thisObject.value && repricingDate.value) {
      if (this.utilityService.compareDateFieldsWithEqual(repricingDate.value, thisObject.value)) {
        this.form.get('qlMaturityDate').setErrors(
          {
            loanMatDateGreaterThanLoanRepDateError: {
              date: this.utilityService.transformDateFormat(
                thisObject.value),
              repricingDate: this.utilityService.transformDateFormat(
                repricingDate.value)
            }
          }
        );
      }
    }

    if(this.maturityDateMandatory && thisObject && this.commonService.isEmptyValue(thisObject.value)){
      this.form.get('qlMaturityDate').setErrors({ maturityDateMadatoryForPricing:true });
    }

    if (this.form.get('qlMaturityDate') && this.form.get('qlMaturityDate').errors) {
      this.form.get('qlMaturityDate').markAsDirty();
      this.form.get('qlMaturityDate').markAsTouched();
      this.loanMaturityDateErrors = this.form.get('qlMaturityDate').errors;
    } else {
      this.removeValidators(this.form, ['qlMaturityDate']);
    }
  }
  validateQlEffectiveDate() {
    if (!this.form.get('qlEffectiveDate').value) {
      return true;
    }

    // Test that the loan effective date is greater than or equal to the
    // current date
    const currentDate = new Date();
    // set the hours to 0 to compare the date values
    currentDate.setHours(0, 0, 0, 0);
    this.bankServerDateObj.setHours(0, 0, 0, 0);

    // compare the values of the current date and transfer date
    const isValid = this.utilityService.compare(this.form.get('qlEffectiveDate').value, this.bankServerDateObj) < 0 ? false : true;
    if (!isValid) {
      this.form.get('qlEffectiveDate').setErrors(
        {
          effectiveDateGreaterThanSystemDate: {
            date: this.utilityService.transformDateFormat(
              this.form.get('qlEffectiveDate').value)
          }
        }
      );
    }

    // Test that the loan effective date is greater than or equal to the
    // facility effective date
    const facilityEffectiveDate = this.utilityService.transformddMMyyyytoDate(this.facilityEffectiveDate.value);
    if (!this.utilityService.compareDateFields(this.form.get('qlEffectiveDate').value, facilityEffectiveDate)) {
      this.form.get('qlEffectiveDate').setErrors(
        {
          loanEffDateGreaterThanFacEffDateError: {
            date: this.utilityService.transformDateFormat(
              this.form.get('qlEffectiveDate').value),
            faclityDate: this.facilityEffectiveDate.value
          }
        }
      );
    }

    // Test that the loan effective date is less than or equal to the
    // facility expiry date
    const facExpDate = this.utilityService.transformddMMyyyytoDate(this.facilityExpiryDate.value);
    if (!this.utilityService.compareDateFields(facExpDate, this.form.get('qlEffectiveDate').value)) {
      this.form.get('qlEffectiveDate').setErrors(
        {
          loanEffDateLessThanFacExpDateError: {
            date: this.utilityService.transformDateFormat(
              this.form.get('qlEffectiveDate').value),
            expiryDate: this.facilityExpiryDate.value
          }
        }
      );
    }

    // Test that the loan effective date is less than or equal to the
    // facility maturity date
    const facMaturityDate = this.utilityService.transformddMMyyyytoDate(this.facilityMaturityDate.value);
    if (!this.utilityService.compareDateFields(facMaturityDate, this.form.get('qlEffectiveDate').value)) {
      this.form.get('qlEffectiveDate').setErrors(
        {
          loanEffDateLessThanFacMatDateError: {
            date: this.utilityService.transformDateFormat(
              this.form.get('qlEffectiveDate').value),
            maturityDate: this.facilityMaturityDate.value
          }
        }
      );
    }

    // Test that the loan effective date is less than loan maturity date
    const loanMaturityDate = this.form.get('qlMaturityDate');
    if (this.form.get('qlEffectiveDate') && loanMaturityDate
      && this.form.get('qlEffectiveDate').value && loanMaturityDate.value) {
      if (!this.utilityService.compareDateFields(loanMaturityDate.value, this.form.get('qlEffectiveDate').value)) {
        this.form.get('qlEffectiveDate').setErrors(
          {
            loanEffDateLessThanLoanMatDateError: {
              date: this.utilityService.transformDateFormat(
                this.form.get('qlEffectiveDate').value),
              lnMaturityDate: this.utilityService.transformDateFormat(
                loanMaturityDate.value)
            }
          }
        );
      }
    }
    this.pastDateValidationForEffectiveDate();
    if (this.form.get('qlEffectiveDate') && this.form.get('qlEffectiveDate').errors) {
      this.form.get('qlEffectiveDate').markAsDirty();
      this.form.get('qlEffectiveDate').markAsTouched();
      this.loanEffectiveDateErrors = this.form.get('qlEffectiveDate').errors;
    }
  }

  onClickQlRepricingFrequency(event) {
    if (event.value) {
      this.form.get('qlRepricingDate')[FccGlobalConstant.PARAMS][FccGlobalConstant.WARNING] = '';
      this.calculateRepricingDate();
      this.onClickQlRepricingDate();
      // this.validateLoanMaturityDate();
      this.validateLoanRepricingDate();
      this.onBlurQlRepricingOutstanding();
    }
  }
  
  checkPastDateOfCalenderForRepricingDate() {
    const selectedDate = this.form.get('qlRepricingDate').value;
    const selectedEffectiveDate = this.form.get('qlEffectiveDate').value;
    if (selectedDate > selectedEffectiveDate) {
      return true;
    } else {
      return false;
    }
  }
  onClickQlRepricingDate() {
    if (this.form.get('qlRepricingDate') && this.form.get('qlRepricingDate').value) {
      if (this.isRepricingDateFlag && this.checkPastDateOfCalenderForRepricingDate()) {
        this.setRepricingDateAsPerTheBusinessDayRule();
      } else {
        this.isRepricingDateFlag = true;
      }
      if (this.repricingdateValidation === 'true') {
        if (this.validAmt) {
          this.form.get('qlRepricingOutstanding').setErrors(null);
        }
      }
    }
  }
  
   onKeyupQlRepricingOutstanding() {
      this.amtVal = this.form.get('qlRepricingOutstanding').value;
      if(this.nonNumericCurrencyValidator){
        this.form.get('qlRepricingOutstanding').setValidators([Validators.pattern(this.commonService.getRegexBasedOnlanguage())]);
        if(!this.commonService.isValidAmountValue(this.form, 'qlRepricingOutstanding', this.amtVal, this.iso, 
          this.currencyDecimalplacesZero, 
          this.currencyDecimalplacesThree)){
          return;
        }
      }
    }

  /*validation on change of amount field*/
  onBlurQlRepricingOutstanding() {
    this.validateAmountWithrepricingDate.next();
    this.commitmentDataWithrepricingDate.next();
    this.amtVal = this.form.get('qlRepricingOutstanding').value;
    const currencyVal = this.form.get('qlRepricingCurrency').value;
    if(this.nonNumericCurrencyValidator){
      this.form.get('qlRepricingOutstanding').setValidators([Validators.pattern(this.commonService.getRegexBasedOnlanguage())]);
      if(!this.commonService.isValidAmountValue(this.form, 'qlRepricingOutstanding', this.amtVal, this.iso, 
        this.currencyDecimalplacesZero, 
        this.currencyDecimalplacesThree)){
        return;
      }
    }
    if (currencyVal && currencyVal !== '') {
      if (this.commonService.isEmptyValue(this.amtVal)) {
        this.form.get('qlRepricingOutstanding').setErrors(null);
        this.amountErrors = this.form.get('qlRepricingOutstanding').errors;
        this.form.get('qlRemittanceInst')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        this.clearRemittanceInstructions('false');
      } else if (this.commonService.isnonEMptyString(this.amtVal) && this.amtVal <= 0) {
        this.form.get('qlRepricingOutstanding').setErrors({ zeroamount: true });
        this.form.get('qlRemittanceInst')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        this.clearRemittanceInstructions('false');   
        this.amountErrors = this.form.get('qlRepricingOutstanding').errors;
        return;
      }
      this.validateLoanAmount();
      if (this.validAmt && this.iso !== '' && this.amtVal && this.amtVal !== '') {
        const amt = this.commonService.replaceCurrency(this.form.get('qlRepricingOutstanding').value);
        const valueupdated = this.currencyConverterPipe.transform(amt, this.iso);
        this.form.get('qlRepricingOutstanding').setValue(valueupdated);
        this.form.get('qlRepricingOutstanding').updateValueAndValidity();
        if(this.remittanceFlag !== 'false'){
          this.form.get('qlRemittanceInst')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
          if (this.mode !== 'view' && this.remittanceFlag === 'mandatory' &&
            this.form.get('qlRemittanceInst')[FccGlobalConstant.PARAMS]?.data.length > 0 && 
            !this.form.get('qlRemittanceInst')['params']['selectedRow']?.description) {
            this.form.get('qlRemittanceInst').setValidators([Validators.required]);
            this.form.get('qlRemittanceInst').setErrors({ selectRemittanceInstructionError: true });
            this.form.get('qlRemittanceInst').markAsDirty();
            this.form.get('qlRemittanceInst').updateValueAndValidity();
          }
        }
      }
      this.amountErrors = this.form.get('qlRepricingOutstanding').errors;
    }
    if (this.mode === FccGlobalConstant.VIEW) {
        const sectionForm = this.stateService.getSectionData('quickLoanRepricing',
          FccGlobalConstant.PRODUCT_LN, false, FccGlobalConstant.EVENT_STATE);
        if (sectionForm && sectionForm.get('qlRepricingOutstanding')) {
          if(sectionForm.get('qlRepricingOutstanding')?.value && sectionForm.get('qlRepricingOutstanding')?.value !==''
           && this.remittanceFlag !== 'false'){
            this.patchFieldValueAndParameters(sectionForm.get('qlRemittanceFlag'), 'true', {});
          }else if(!sectionForm.get('qlRepricingOutstanding')?.value || sectionForm.get('qlRepricingOutstanding')?.value === ''){
            this.patchFieldValueAndParameters(sectionForm.get('qlRemittanceFlag'), 'false', {});
          }
          this.stateService.setStateSection(FccGlobalConstant.LN_QUICK_REPRICING, sectionForm, false, FccGlobalConstant.EVENT_STATE);
        }
      }
  }

  clearRemittanceInstructions(isDispaly: any) {
    this.patchFieldValueAndParameters(this.form.get('qlRemInstDescription'), '', {});
    this.patchFieldValueAndParameters(this.form.get('qlRemInstLocationCode'), '', {});
    this.patchFieldValueAndParameters(this.form.get('qlRemInstServicingGroupAlias'), '', {});
    this.patchFieldValueAndParameters(this.form.get('qlRemInstAccountNo'), '', {});
    this.patchFieldValueAndParameters(this.form.get('qlRemImtMessages'), '', {});
    this.patchFieldValueAndParameters(this.form.get('qlRemPaymentMethod'), '', {});
    this.form.get('qlRemittanceInst')[FccGlobalConstant.PARAMS][FccGlobalConstant.SELECTED_ROW] = {};
    this.form.get('qlRemittanceInst').setValidators([]);
    this.form.get('qlRemittanceInst').setErrors(null);
    if (this.mode === FccGlobalConstant.VIEW) {
      this.patchFieldValueAndParameters(this.form.get('qlRemittanceFlag'), isDispaly, {});
      this.stateService.setStateSection(FccGlobalConstant.LN_QUICK_REPRICING, this.form);
    }
    this.form.updateValueAndValidity();
  }
  
    /**
     * Validates the data entered as the Loan Amount.
     */
    validateLoanAmount() {
      if (this.form.get('qlRepricingOutstanding')) {
        this.validAmt = true;
        this.form.get('qlRepricingOutstanding').setValidators([Validators.pattern(this.commonService.getRegexBasedOnlanguage())]);
        const loanAmountWidget = this.form.get('qlRepricingOutstanding');
  
        const currency = this.form.get('qlRepricingCurrency')?.value;
        const riskType = this.form.get('qlRiskType');
        if (currency) {
          // Below variables are arrays
          let limit = 0;
          let borrowerCcylimitAmt = 0;
          let borrowerLevelLimitAmt = 0;
          let riskTypeLimitAmt = 0;
          let limitWithPendingLoans = 0;
          let swinglineLimit = 0;
          let sublimitRisklimit = 0;
  
          let selectedRiskType = this.commonService.isnonEMptyString(this.form.get('qlRiskType').value)
          ? this.form.get('qlRiskType').value : FccGlobalConstant.RISK_TYPE_LOANS;
  
          let limitAmountToDisplay = 0;
          if (this.loanRequestTypeOptions === FccGlobalConstant.LN_REQUEST_TYPE_SWNG) {
            selectedRiskType = FccGlobalConstant.RISK_TYPE_SWNG;
          }
          this.facilityData?.borrowers?.forEach(item => {
            if(item.fccReference === this.loanDetailsReference){
              const currencyData = item.currencies;
              currencyData.forEach(curItem => {
                if (currency === curItem.id && (curItem.riskType === selectedRiskType || 
                  (Array.isArray(curItem.riskType) && curItem.riskType.length > 0 && curItem.riskType.includes(selectedRiskType)))) {
                  limit = Number(curItem.limit);
                  borrowerCcylimitAmt = Number(curItem.borrowerCurrencyLimit);
                  borrowerLevelLimitAmt = Number(curItem.borrowerLimit);
                  swinglineLimit = Number(curItem.swinglineLimit);
                  limitWithPendingLoans = Number(curItem.limitWithPending);
                  riskTypeLimitAmt = Number(curItem.riskTypeLimit[selectedRiskType]);
                  sublimitRisklimit = Number(curItem.sublimitRisklimit);
                }
              });
            }
          });
          
          // Set the max limit initially.
          limitAmountToDisplay = limit;
          if (currency && this.amtVal) {
            const amt = this.commonService.replaceCurrency(this.amtVal);
            const valueupdated = this.customCommasInCurrenciesPipe.transform(amt, currency);
            this.form.get('qlRepricingOutstanding').setValue(valueupdated);
          }
  
          if (loanAmountWidget && loanAmountWidget.value) {
            const amountValue = this.commonService.replaceCurrency(loanAmountWidget.value);
            if (amountValue > borrowerLevelLimitAmt) {
              // validate borrower level limit
              if (borrowerLevelLimitAmt < limitAmountToDisplay) {
                limitAmountToDisplay = borrowerLevelLimitAmt;
  
                let limitAmountToDisplayUpdated = this.commonService.replaceCurrency(limitAmountToDisplay.toString());
                limitAmountToDisplayUpdated = this.currencyConverterPipe.transform(
                  limitAmountToDisplayUpdated.toString(), currency);
  
                if (borrowerLevelLimitAmt <= 0) {
                  this.form.get('qlRepricingOutstanding').setErrors({ noAmountForBorrowerLimitError: true });
                  this.validAmt = false;
                } else {
                  this.form.get('qlRepricingOutstanding').setErrors(
                    { loanAmountTooBigThanBorrowerLimitAmtError: { cur: currency, amt: limitAmountToDisplayUpdated } }
                  );
                  this.validAmt = false;
                }
              }
            }
            if (riskType && riskType.value) {
              if (amountValue > riskTypeLimitAmt) {
                // validate risk type limit
                if (riskTypeLimitAmt < limitAmountToDisplay) {
                  limitAmountToDisplay = riskTypeLimitAmt;
                  let limitAmountToDisplayUpdated = this.commonService.replaceCurrency(limitAmountToDisplay.toString());
                  limitAmountToDisplayUpdated = this.currencyConverterPipe.transform(
                    limitAmountToDisplayUpdated.toString(), currency);
                  if (riskTypeLimitAmt <= 0) {
                    if (this.loanRequestTypeOptions === FccGlobalConstant.LN_REQUEST_TYPE_SWNG) {
                      this.form.get('qlRepricingOutstanding').setErrors({ noAmountForSwingRiskLimitError: true });
                    } else {
                      this.form.get('qlRepricingOutstanding').setErrors({ noAmountForRiskLimitError: true });
                    }
                    this.validAmt = false;
                  } else {
                    this.form.get('qlRepricingOutstanding').setErrors(
                      {
                        loanAmountTooBigThanBorrowerRiskTypeLimitAmtError: {
                          cur: currency,
                          amt: limitAmountToDisplayUpdated
                        }
                      }
                    );
                    this.validAmt = false;
                  }
                }
              }
            }
            if (swinglineLimit && (amountValue > swinglineLimit)) {
              // validate Swingline global limit
              if (swinglineLimit < limitAmountToDisplay) {
                limitAmountToDisplay = swinglineLimit;
                let limitAmountToDisplayUpdated = this.commonService.replaceCurrency(limitAmountToDisplay.toString());
                limitAmountToDisplayUpdated = this.currencyConverterPipe.transform(
                  limitAmountToDisplayUpdated.toString(), currency);
                if (swinglineLimit <= 0) {
                  if (this.loanRequestTypeOptions === FccGlobalConstant.LN_REQUEST_TYPE_SWNG) {
                    this.form.get('qlRepricingOutstanding').setErrors({ noAmountForSwinglineLimitError: true });
                  } else {
                    this.form.get('qlRepricingOutstanding').setErrors({ noAmountForLoanSublimitLimitError: true });
                  }
                  this.validAmt = false;
                } else {
                  if (this.loanRequestTypeOptions === FccGlobalConstant.LN_REQUEST_TYPE_SWNG) {
                    this.form.get('qlRepricingOutstanding').setErrors(
                      { loanAmountTooBigThanSwinglineLimitAmtError: { cur: currency, amt: limitAmountToDisplayUpdated } }
                    );
                  } else {
                    this.form.get('qlRepricingOutstanding').setErrors(
                      { loanAmountTooBigLoanSublimitAmtError: { cur: currency, amt: limitAmountToDisplayUpdated } }
                    );
                  }
                  this.validAmt = false;
                }
              }
            }
            if (this.loanRequestTypeOptions === FccGlobalConstant.LN_REQUEST_TYPE_SWNG && sublimitRisklimit &&
              (amountValue > sublimitRisklimit)) {
              // validate Swingline risk limit
              if (sublimitRisklimit < limitAmountToDisplay) {
                limitAmountToDisplay = sublimitRisklimit;
                let limitAmountToDisplayUpdated = this.commonService.replaceCurrency(limitAmountToDisplay.toString());
                limitAmountToDisplayUpdated = this.currencyConverterPipe.transform(
                  limitAmountToDisplayUpdated.toString(), currency);
                if (swinglineLimit <= 0) {
                  this.form.get('qlRepricingOutstanding').setErrors({ noAmountForSublimitRiskLimitError: true });
                  this.validAmt = false;
                } else {
                  this.form.get('qlRepricingOutstanding').setErrors(
                    { loanAmountTooBigThanSublimitRiskAmtError: { cur: currency, amt: limitAmountToDisplayUpdated } }
                  );
                  this.validAmt = false;
                }
              }
            }
  
            if (borrowerCcylimitAmt && (amountValue > borrowerCcylimitAmt)) {
              // validate currency limit
              if (borrowerCcylimitAmt < limitAmountToDisplay) {
                limitAmountToDisplay = borrowerCcylimitAmt;
                let limitAmountToDisplayUpdated = this.commonService.replaceCurrency(limitAmountToDisplay.toString());
                limitAmountToDisplayUpdated = this.currencyConverterPipe.transform(
                  limitAmountToDisplayUpdated.toString(), currency);
                if (borrowerCcylimitAmt <= 0) {
                  this.form.get('qlRepricingOutstanding').setErrors({ noAmountForCurrencyLimitError: { cur: currency } });
                  this.validAmt = false;
                }
                else {
                  this.form.get('qlRepricingOutstanding').setErrors(
                    { loanAmountTooBigThanBorrowerCcyLimitAmtError: { cur: currency, amt: limitAmountToDisplayUpdated } }
                  );
                  this.validAmt = false;
                }
              }
            }
            if (limit && (amountValue > limit)) {
              // validate global limit
              if (limit <= limitAmountToDisplay) {
                limitAmountToDisplay = limit;
                let limitAmountToDisplayUpdated = this.commonService.replaceCurrency(limitAmountToDisplay.toString());
                limitAmountToDisplayUpdated = this.currencyConverterPipe.transform(
                  limitAmountToDisplayUpdated.toString(), currency);
                if (limitAmountToDisplay === 0) {
                  this.form.get('qlRepricingOutstanding').setErrors({ facilityFullyDrawnError: true });
                  this.validAmt = false;
                } else {
                  if (this.loanRequestTypeOptions === FccGlobalConstant.LN_REQUEST_TYPE_SWNG) {
                    this.form.get('qlRepricingOutstanding').setErrors(
                      { swinglineLoanAmountTooBigError: { cur: currency, amt: limitAmountToDisplayUpdated } }
                    );
                  } else {
                    this.form.get('qlRepricingOutstanding').setErrors(
                      { loanAmountTooBigError: { cur: currency, amt: limitAmountToDisplayUpdated } }
                    );
                  }
                  this.validAmt = false;
                }
              }
            }
  
            if (limitWithPendingLoans && (amountValue > limitWithPendingLoans)) {
              // validate facility available limit with pending loans.
              if (limitWithPendingLoans <= limitAmountToDisplay) {
                limitAmountToDisplay = limitWithPendingLoans;
                let limitAmountToDisplayUpdated = this.commonService.replaceCurrency(limitAmountToDisplay.toString());
                limitAmountToDisplayUpdated = this.currencyConverterPipe.transform(
                  limitAmountToDisplayUpdated.toString(), currency);
                if (limitAmountToDisplay <= 0) {
                  this.form.get('qlRepricingOutstanding').setErrors({ facilityFullyDrawnErrorWithPend: true });
                  this.validAmt = false;
                } else {
                  this.form.get('qlRepricingOutstanding').setErrors(
                    { loanAmountTooBigWithPendError: { cur: currency, amt: limitAmountToDisplayUpdated } }
                  );
                  this.validAmt = false;
                }
              }
            }
          }
          if (this.repricingdateValidation === 'true') {
            this.isLoanAmountGreaterThanCommitmentAmount();
            this.commitmentDataWithrepricingDate.subscribe(commitmentData => {
              if (commitmentData && commitmentData.get('limitViolated')) {
                const commitmentAmount = commitmentData.get('limitAmount');
                if (parseFloat(commitmentAmount) <= limitAmountToDisplay) {
                  limitAmountToDisplay = parseFloat(commitmentAmount);
                  let limitAmountToDisplayUpdated = this.commonService.replaceCurrency(limitAmountToDisplay.toString());
                  limitAmountToDisplayUpdated = this.currencyConverterPipe.transform(
                    limitAmountToDisplayUpdated.toString(), currency);
                  if (limitAmountToDisplay <= 0) {
                    this.form.get('qlRepricingOutstanding').setErrors({ commitmentScheduleFullyDrawnError: true });
                    this.validAmt = false;
                  } else {
                    this.form.get('qlRepricingOutstanding').setErrors(
                      { commitmentScheduleAmountErrorForDrawdown: { cur: currency, amt: limitAmountToDisplayUpdated } }
                    );
                    this.validAmt = false;
                  }
                  this.amountErrors = this.form.get('qlRepricingOutstanding').errors;
                  this.form.get('qlRepricingOutstanding').setValidators([Validators.required]);
                  this.form.get('qlRepricingOutstanding').setErrors(this.amountErrors);
                  this.form.get('qlRepricingOutstanding').markAsDirty();
                  this.form.get('qlRepricingOutstanding').markAsTouched();
                  this.form.setErrors({ invalid: true });
                  this.stateService.setStateSection(FccGlobalConstant.LN_QUICK_REPRICING, this.form);
                  this.leftSectionService.reEvaluateProgressBar.next(true);
                }
              }
            });
          }
        }
        return true;
      }
      return true;
    }
  
    isLoanAmountGreaterThanCommitmentAmount() {
      const repricingDate = this.form.get('qlRepricingDate').value;
      const loanAmount = this.form.get('qlRepricingOutstanding').value;
      const returnData = new Map();
      returnData.set('limitViolated', false);
      if (repricingDate !== '' && loanAmount) {
        this.getCommitmentScheduleAmount();
        this.validateAmountWithrepricingDate.subscribe(commitmentData => {
          if (commitmentData) {
            const commitmentAmount = commitmentData.commitmentSchAmount;
            const commitmentScheduled = commitmentData.commitmentScheduled;
  
            if (commitmentScheduled && commitmentScheduled === 'true'
              && (parseFloat(this.form.get('qlRepricingOutstanding').value.replace(/,/g, '')) > parseFloat(commitmentAmount))) {
              returnData.set('limitViolated', true);
              returnData.set('limitAmount', commitmentAmount);
              this.commitmentDataWithrepricingDate.next(returnData);
            } else {
              this.commitmentDataWithrepricingDate.next();
            }
          }
        });
      }
    }
  
    getCommitmentScheduleAmount() {
      let repricingDateValue = this.form.get('qlRepricingDate').value;
      if (this.dir === 'rtl') {
        repricingDateValue = this.datePipe.transform(repricingDateValue, this.utilityService.getRawDateFormat(), '', 'ar');
      } else {
        repricingDateValue = this.datePipe.transform(repricingDateValue, this.utilityService.getRawDateFormat());
      }
      if (this.form.get('qlRepricingCurrency') && this.form.get('qlRepricingCurrency').value && this.facilityID
        && repricingDateValue && this.form.get('qlRepricingOutstanding') 
        && this.form.get('qlRepricingOutstanding').value && this.facilityDetails) {
        const requestParams = {
          facilityId: this.facilityID,
          rolloverDate: repricingDateValue,
          facilityCurrency: this.commonService.isnonEMptyString(this.facilityDetails.mainCurrency)
          ? this.facilityDetails.mainCurrency : this.stateService.getSectionData('lnGeneralDetails').value.facCurCode,
          loanCurrency: this.form.get('qlRepricingCurrency').value,
          loanAmount: parseFloat(this.form.get('qlRepricingOutstanding').value.replace(/,/g, ''))
        };
        this.commonService.getCommitmentScheduledValues(requestParams).subscribe((res) => {
          if (res) {
            this.validateAmountWithrepricingDate.next(res.body);
          }
        });
      }
    }

    validateRequestAmount():any{
      return this.form.get('qlRepricingOutstanding') && this.form.get('qlRepricingOutstanding').value
       && this.form.get('qlRepricingOutstanding').value !== '' && this.form.get('qlRepricingOutstanding').value > 0;
    }
  ngOnDestroy() {
    if (this.form && this.form.get('qlEffectiveDate')) {
      this.form.get('qlEffectiveDate')[FccGlobalConstant.PARAMS][FccGlobalConstant.WARNING] = '';
    }
    if (this.form && this.form.get('qlRepricingDate')) {
      this.form.get('qlRepricingDate')[FccGlobalConstant.PARAMS][FccGlobalConstant.WARNING] = '';
    }
    // After screen load, If user directly go to preview section, that time validation error message handled.
    if (this.mode !== FccGlobalConstant.VIEW) {
      this.lendingService.getfacilityMaturityDate().subscribe(result => {
        if (result) {
          this.facilityMaturityDate.setValue(result);
          this.validateLoanEffectiveDate();
          this.validateLoanMaturityDate();
          this.form.get('qlRepricingDate').enable();
          this.validateLoanRepricingDate();
        }
      });
    }
  }
    
}