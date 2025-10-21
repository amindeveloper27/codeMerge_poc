import { Component, OnInit } from '@angular/core';
import { ClientIcProductComponent } from '../client-ic-product/client-ic-product.component';
import { TranslateService } from '@ngx-translate/core';
import { CommonService, UtilityService, SessionValidateService, SearchLayoutService, ProductStateService, EventEmitterService, CustomCommasInCurrenciesPipe, FilelistService, ResolverService, DropDownAPIService, FccGlobalConstantService, CurrencyConverterPipe, IcProductService, FccGlobalConstant, FCCFormGroup, CurrencyRequest, ExchangeRateRequest, UserData, checkNonZeroTenorValue, zeroAmount, emptyCurrency } from 'fccui';
import { ConfirmationService, DynamicDialogRef, SelectItem } from 'primeng';
import { Validators } from '@angular/forms';


@Component({
  selector: 'app-ic-amount-details',
  templateUrl: './ic-amount-details.component.html',
  // templateUrl: './../../../../../base/model/form.model.html',
  styleUrls: ['./ic-amount-details.component.scss']
})
export class IcAmountDetailsComponent extends ClientIcProductComponent implements OnInit {

  form: FCCFormGroup;
  module = `${this.translateService.instant('icAmountDetails')}`;
  contextPath: any;
  tnxTypeCode: any;
  option:any;
   curRequest: CurrencyRequest = new CurrencyRequest();
  flagDecimalPlaces;
  iso;
  xchRequest: ExchangeRateRequest = new ExchangeRateRequest();
  isoamt = '';
  enteredCurMethod = false;
  val;
  allowedDecimals = -1;
  currency: SelectItem[] = [];
  // collectionTypeOptions: any;
  mode: any;

 constructor(protected commonService: CommonService, protected translateService: TranslateService,
    protected utilityService: UtilityService, protected sessionValidation: SessionValidateService,
    protected searchLayoutService: SearchLayoutService, protected confirmationService: ConfirmationService,
    protected stateService: ProductStateService,protected eventEmitterService: EventEmitterService, protected customCommasInCurrenciesPipe: CustomCommasInCurrenciesPipe,
    protected fileList: FilelistService, protected resolverService: ResolverService,protected dropdownAPIService: DropDownAPIService,
    protected dialogRef: DynamicDialogRef,public fccGlobalConstantService: FccGlobalConstantService, currencyConverterPipe: CurrencyConverterPipe,
    protected icProductService : IcProductService
  ) {
super(eventEmitterService, stateService, commonService, translateService, confirmationService, customCommasInCurrenciesPipe,
searchLayoutService, utilityService, resolverService, fileList, dialogRef,currencyConverterPipe,icProductService);
}

ngOnInit(): void {
  super.ngOnInit();
  window.scroll(0, 0);
  this.contextPath = this.fccGlobalConstantService.contextPath;
  this.tnxTypeCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.TNX_TYPE_CODE);
  this.option = this.commonService.getQueryParametersFromKey(FccGlobalConstant.OPTION);
  // this.collectionTypeOptions = this.stateService.getSectionData('icgeneralDetails').get('collectionTypeOptions').value;
  this.initializeFormGroup();
  // if ( this.stateService.getSectionData('ecLicenseDetails').get('license')[FccGlobalConstant.PARAMS].data !== null &&
  //       this.stateService.getSectionData('ecLicenseDetails').get('license')[FccGlobalConstant.PARAMS].data !== '' &&
  //       this.stateService.getSectionData('ecLicenseDetails').get('license')[FccGlobalConstant.PARAMS].data !== undefined) {
  // this.licenseData = this.stateService.getSectionData('ecLicenseDetails').get('license')[FccGlobalConstant.PARAMS].data;
  // }
  // if ( this.stateService.getSectionData('ecLicenseDetails').get('license')[FccGlobalConstant.PARAMS].sessionCols !== null &&
  //     this.stateService.getSectionData('ecLicenseDetails').get('license')[FccGlobalConstant.PARAMS].sessionCols !== '' &&
  //     this.stateService.getSectionData('ecLicenseDetails').get('license')[FccGlobalConstant.PARAMS].sessionCols !== undefined) {
  // this.sessionCols = this.stateService.getSectionData('ecLicenseDetails').get('license')[FccGlobalConstant.PARAMS].sessionCols;
  //     }
  // if ( this.stateService.getSectionData('ecLicenseDetails').get('linkedLicenses').value !== null &&
  //     this.stateService.getSectionData('ecLicenseDetails').get('linkedLicenses').value !== '' &&
  //       this.stateService.getSectionData('ecLicenseDetails').get('linkedLicenses').value !== undefined) {
  // this.licenseValue = this.stateService.getSectionData('ecLicenseDetails').get('linkedLicenses').value;
  //   }
  this.initiationofdata();
  this.xchRequest.userData = new UserData();
  this.xchRequest.userData.userSelectedLanguage = 'en';
  this.curRequest.userData = this.xchRequest.userData;
  this.onClickIcTermCode();
  this.onClickInputSelect();

  if (this.form.get('icTermCode') && (this.form.get('icTermCode').value === '03')) {
    this.onClickIcTenorType();
  }
  this.amountCurrencyValidation();
}
/**
 * Initialise the form from state servic
 */
initializeFormGroup() {
  const sectionName = 'icAmountDetails';
  this.form = this.stateService.getSectionData(sectionName);
  this.getCurrencyDetail();
  this.patchFieldParameters(this.form.get('currency'), { options: this.currency });
  if ((this.form.get('inputValNum') || this.form.get('inputDays') || this.form.get('inputFrom')
      || this.form.get('inputSelect') || this.form.get('icBaseDate'))
      && (this.form.get('inputValNum').value || this.form.get('inputDays').value || this.form.get('inputFrom').value
        || this.form.get('inputSelect').value || this.form.get('icBaseDate').value)) {
    this.form.get('icPaymentDraftOptions').setValue('02');
    this.calculateMaturityDate();
 } else if (this.commonService.isNonEmptyField('icMaturityDate', this.form) &&
     this.commonService.isNonEmptyValue(this.form.get('icMaturityDate').value) &&
     this.form.get('icMaturityDate').value !== FccGlobalConstant.EMPTY_STRING) {
      this.form.get('icPaymentDraftOptions').setValue(FccGlobalConstant.FIXED_MATURITY_DATE_VALUE);
  }
  this.mode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.MODE);
  const inputValueNumControl = this.form.get('inputValNum');
  if (inputValueNumControl && inputValueNumControl.value !== null && inputValueNumControl.value !== undefined &&
    this.mode === FccGlobalConstant.DRAFT_OPTION) {
    this.form.addFCCValidators('inputValNum', Validators.compose([Validators.pattern(FccGlobalConstant.numberPattern)]), 0);
    this.form.addFCCValidators('inputValNum', Validators.compose([checkNonZeroTenorValue]), 0);
  }
  this.form.updateValueAndValidity();
}

amountCurrencyValidation() {
  if (this.option === FccGlobalConstant.EXISTING) {
    this.form.get('currency').setValue(FccGlobalConstant.EMPTY_STRING);
    this.form.get('amount').setValue(null);
    this.form.get('amount').clearValidators();
  }
  if (this.form.get('currency').value === '' ||
      this.form.get('currency').value === null ||
      this.form.get('currency').value === undefined) {
    this.form.get('amount').setValue(null);
    this.form.get('amount').clearValidators();
    this.form.get('amount').setErrors(null);
  }
}

initiationofdata() {
  this.flagDecimalPlaces = -1;
  this.iso = '';
}

getCurrencyDetail() {
  if (this.form.get('currency')[FccGlobalConstant.OPTIONS].length === 0) {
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
        this.patchFieldParameters(this.form.get('currency'), { options: this.currency });
        this.updateCurrencyValue();
      }
    });
  }
  this.removeMandatoryForTemplate(['currency']);
}

toTitleCase(value) {
  return value.replace(
    /\w\S*/g,
    (txt) => {
      return txt.charAt(0).toUpperCase() + txt.substr(1).toLowerCase();
    }
  );
}

  updateCurrencyValue() {
    if (this.commonService.isNonEmptyField(FccGlobalConstant.CURRENCY, this.form) &&
    this.commonService.isNonEmptyValue(this.form.get(FccGlobalConstant.CURRENCY).value) &&
    this.currency.length > 0) {
      const currencyValue = this.form.get(FccGlobalConstant.CURRENCY).value;
      if (this.commonService.isNonEmptyValue(currencyValue) && currencyValue !== '') {
        const exists = this.currency.filter(
          task => task.value.shortName === currencyValue.shortName);
        if (this.commonService.isNonEmptyValue(exists) && exists.length > 0) {
          this.form.get(FccGlobalConstant.CURRENCY).setValue( this.currency.filter(
            task => task.value.shortName === currencyValue.shortName)[0].value);
        }
      }
    }
  }

  /* handleLinkedLicense() {
    if ((this.licenseData && this.licenseData.length > 0)
        || (this.sessionCols && this.sessionCols.length > 0) || this.licenseValue > 0) {
      const headerField = `${this.translateService.instant('deleteLinkedLicense')}`;
      const obj = {};
      const direction = 'direction';
      const dir = localStorage.getItem('langDir');
      const dialogRef = this.dialogService.open(ConfirmationDialogComponent, {
        data: obj,
        header: headerField,
        width: '35em',
        styleClass: 'fileUploadClass',
        style: {direction: dir}
      });
      dialogRef.onClose.subscribe((result: any) => {
        if (result.toLowerCase() === 'yes') {
          // this.onFocusYesButton();
        }
      });
    }
  } */

// onFocusYesButton() {
//   this.stateService.getSectionData('ecLicenseDetails').get('license')[FccGlobalConstant.PARAMS].data = null;
//   this.stateService.getSectionData('ecLicenseDetails').get('license')[FccGlobalConstant.PARAMS].sessionCols = null;
//   this.stateService.getSectionData('ecLicenseDetails').get('license')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
//   this.stateService.getSectionData('ecLicenseDetails').get('linkedLicenses').setValue(null) ;
//   this.searchLayoutService.searchLayoutDataSubject.unsubscribe();
//   this.searchLayoutService.searchLayoutDataSubject = new BehaviorSubject(null);
// }

onClickCurrency(event, key) {
  this.form.get(FccGlobalConstant.AMOUNT_FIELD).clearValidators();
  if (event.value !== undefined) {
    this.enteredCurMethod = true;
    this.iso = event.value.currencyCode;
    this.isoamt = this.iso;
    this.form.get('amount').setValue(null);
    const amt = this.form.get('amount');
    this.val = amt.value;
    // this.handleLinkedLicense();
    this.form.addFCCValidators(FccGlobalConstant.AMOUNT_FIELD,Validators.compose([Validators.required, Validators.pattern(this.commonService.getRegexBasedOnlanguage())]), 0);
    this.setMandatoryField(this.form, FccGlobalConstant.AMOUNT_FIELD, true);
    this.flagDecimalPlaces = 0;
    if (this.val !== '' && this.commonService.isNonEmptyValue(this.val) && this.val <= 0){
      this.form.get(FccGlobalConstant.AMOUNT_FIELD).setErrors({ amountCanNotBeZero: true });
      return;
    } else if (this.val !== '' && this.commonService.isNonEmptyValue(this.val)) {
        let valueupdated = this.commonService.replaceCurrency(this.val);
        valueupdated = this.currencyConverterPipe.transform(valueupdated.toString(), this.iso);
        this.form.get('amount').setValue(valueupdated);
      } else {
        this.form.get('amount').setErrors({ required: true });
      }
      this.form.get('amount').updateValueAndValidity();
      this.removeMandatoryForTemplate(['amount']);
    }
  }

/*validation on change of amount field*/
onBlurAmount() {
  this.form.get('amount').clearValidators();
  const amt = this.form.get('amount');
  this.val = amt.value;
  if (this.val !== '') {
    if (this.flagDecimalPlaces === -1 && this.enteredCurMethod) {
      this.form.get('amount').setValidators(emptyCurrency);
    }
    if (this.iso !== '') {
      this.form.addFCCValidators('amount',
        Validators.compose([Validators.required, Validators.pattern(this.commonService.getRegexBasedOnlanguage())]), 0);
      this.form.get('amount').updateValueAndValidity();
      this.allowedDecimals = FccGlobalConstant.LENGTH_0;
        const amtValue = this.commonService.replaceCurrency(this.val);
        const valueupdated = this.currencyConverterPipe.transform(amtValue.toString(), this.iso);
        this.form.get('amount').setValue(valueupdated);
        this.amountValidation();
      }
      this.form.get('amount').updateValueAndValidity();
    }
  }

amountValidation() {
  const transferAmt = this.form.get('amount').value;
  const transferAmtFloatValue = parseFloat(transferAmt.toString());
  if (transferAmtFloatValue === 0) {
    this.form.get('amount').clearValidators();
    this.form.addFCCValidators('amount',
      Validators.compose([Validators.required, zeroAmount]), 0);
    this.form.get('amount').setErrors({ zeroAmount: true });
    this.form.get('amount').markAsDirty();
    this.form.get('amount').markAsTouched();
    this.form.get('amount').updateValueAndValidity();
  }
}

onClickIcTermCode() {
  const icTermCode = this.form.get('icTermCode');
  if (icTermCode && (icTermCode.value === '01')) {
    this.icTermCodeValidation('01');
    this.icTermCodeTenorTypeValidation('01');
    this.form.get('icPaymentDraftOptions')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
    const hideFields = ['otherICTenorDesc', 'icMaturityDate', 'inputValNum', 'inputDays',
    'inputValNum', 'inputDays', 'inputFrom', 'inputSelect', 'inputSelectOther', 'icBaseDate'];
    this.renderDependentFields([], hideFields, []);
    // this.sightOtherPayment();
    hideFields.forEach(element => {
      this.resettingValidators(element);
      });
  } else if (icTermCode && (icTermCode.value === '02')) {
    this.icTermCodeValidation('02');
    this.icTermCodeTenorTypeValidation('02');
    this.icPaymentOptionsTenorCodeValidations();
    // this.acceptancePourAvalPayment();
  } else if (icTermCode && (icTermCode.value === '04')) {
    this.icTermCodeValidation('04');
    this.icTermCodeTenorTypeValidation('03');
    this.icPaymentOptionsTenorCodeValidations();
    // this.acceptancePourAvalPayment();
  } else if (icTermCode && (icTermCode.value === '03')) {
    this.icTermCodeValidation('03');
    if (this.stateService.getSectionData('icAmountDetails').get('icTenorType')) {
      this.form.get('icTenorType').setValue(
        this.stateService.getSectionData('icAmountDetails').get('icTenorType').value);
    } else {
      this.form.get('icTenorType').setValue('01');
    }
    const icTenorTypeOptions = this.form.get('icTenorType')[FccGlobalConstant.PARAMS][FccGlobalConstant.OPTIONS];
    icTenorTypeOptions.forEach( (element) => {
      element[FccGlobalConstant.READONLY] = false;
    });
    let displayFields = [];
    let mandatoryFields = [];
    displayFields = ['otherICTenorDesc'];
    mandatoryFields = ['otherICTenorDesc'];
    this.renderDependentFields(displayFields, [], mandatoryFields);
    // this.sightOtherPayment();
  }
  this.form.get('icTermCode').updateValueAndValidity();
  this.form.get('icTenorType').updateValueAndValidity();
}

icTermCodeValidation(val: any) {
  const icTermCode = this.form.get('icTermCode')[FccGlobalConstant.PARAMS][FccGlobalConstant.OPTIONS];
  this.iterateOptions(icTermCode, val);
  this.form.get('icTermCode').setValue(val);
}

icTenorTypeChecked(val: any) {
  const icTenorTypeOptions = this.form.get('icTenorType')[FccGlobalConstant.PARAMS][FccGlobalConstant.OPTIONS];
  this.iterateOptions(icTenorTypeOptions, val);
}

iterateOptions(ecCode: any, val: any) {
  ecCode.forEach( (element) => {
    if (element.value === val) {
      element[FccGlobalConstant.CHECKED] = true;
    } else {
      element[FccGlobalConstant.CHECKED] = false;
    }
  });
}

icPaymentOptionsTenorCodeValidations() {
  let displayFields = [];
  let hideFields = [];
  let mandatoryFields = [];
  if (this.form.get('icPaymentDraftOptions') && (this.form.get('icPaymentDraftOptions').value === '02')) {
    displayFields = ['icPaymentDraftOptions', 'inputValNum', 'inputDays',
    'inputValNum', 'inputDays', 'inputFrom', 'inputSelect', 'icBaseDate', 'icMaturityDate'];
    hideFields = ['otherICTenorDesc'];
    mandatoryFields = ['inputValNum', 'inputDays',
    'inputValNum', 'inputDays', 'inputFrom', 'inputSelect', 'icBaseDate'];
  } else {
    displayFields = ['icPaymentDraftOptions', 'icMaturityDate'];
    hideFields = ['otherICTenorDesc', 'inputValNum', 'inputDays',
    'inputValNum', 'inputDays', 'inputFrom', 'inputSelect', 'icBaseDate'];
    mandatoryFields = ['icMaturityDate'];
    hideFields.forEach(element => {
      this.resettingValidators(element);
      });
  }
  this.renderDependentFields(displayFields, hideFields, mandatoryFields);
}

icTermCodeTenorTypeValidation(val: any) {
  const icTenorTypeOptions = this.form.get('icTenorType')[FccGlobalConstant.PARAMS][FccGlobalConstant.OPTIONS];
  icTenorTypeOptions.forEach( (element) => {
    if (element.value === val) {
      element[FccGlobalConstant.READONLY] = false;
      element[FccGlobalConstant.CHECKED] = true;
    } else {
      element[FccGlobalConstant.READONLY] = true;
      element[FccGlobalConstant.CHECKED] = false;
    }
  });
  this.form.get('icTenorType').setValue(val);
}

onClickIcTenorType() {
  const icTenorType = this.form.get('icTenorType');
  if (icTenorType && (icTenorType.value === '01')) {
    this.icTenorTypeChecked('01');
    this.form.get('icPaymentDraftOptions')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
    const hideFields = ['icMaturityDate', 'inputValNum', 'inputDays',
    'inputValNum', 'inputDays', 'inputFrom', 'inputSelect', 'inputSelectOther', 'icBaseDate'];
    this.renderDependentFields([], hideFields, []);
    // this.sightOtherPayment();
    hideFields.forEach(element => {
      this.resettingValidators(element);
      });
  } else if (icTenorType && (icTenorType.value === '02')) {
    this.icTenorTypeChecked('02');
    this.icPaymentDraftOptionsValidations();
    // this.acceptancePourAvalPayment();
  } else if (icTenorType && (icTenorType.value === '03')) {
    this.icTenorTypeChecked('03');
    this.icPaymentDraftOptionsValidations();
    // this.acceptancePourAvalPayment();
  }
    if (this.commonService.isNonEmptyField('icTermCode', this.form) &&
     this.commonService.isNonEmptyValue(this.form.get('icTermCode').value)) {
      this.icTermCodeValidation(this.form.get('icTermCode').value);
    }
  }

onClickIcPaymentDraftOptions() {
  const creditAvailBy = this.form.get('icTermCode');
  const paymentDraftAt = this.form.get('icPaymentDraftOptions');
  if (paymentDraftAt.value === '01' && (creditAvailBy.value === '02' ||
    creditAvailBy.value === '04' || creditAvailBy.value === '03')) {
      this.form.get('icMaturityDate').enable();
    const fixedMaturityFields = ['icMaturityDate'];
    const calculatedMatFields = [ 'inputValNum', 'inputDays', 'inputFrom', 'inputSelect', 'inputSelectOther', 'icBaseDate'];
    this.setValueToNull(['icMaturityDate']);
    paymentDraftAt[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
    this.renderCreditAvailableDependentFields(fixedMaturityFields, calculatedMatFields);
  } else if (paymentDraftAt.value === '02'
  && (creditAvailBy.value === '02' ||
    creditAvailBy.value === '04' || creditAvailBy.value === '03')) {
      this.form.get('icMaturityDate').disable();
    // const fixedMaturityFields = ['icMaturityDate'];
    const calculatedMatFields = [ 'inputValNum', 'inputDays', 'inputFrom', 'inputSelect', 'icBaseDate', 'icMaturityDate'];
    this.setValueToNull(['icMaturityDate']);
    paymentDraftAt[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
    this.renderCreditAvailableDependentFields(calculatedMatFields, []);
    this.form.addFCCValidators('inputValNum', Validators.compose([Validators.pattern(FccGlobalConstant.numberPattern)]), 0);
    this.form.addFCCValidators('inputValNum', Validators.compose([checkNonZeroTenorValue]), 0);
  }
}

icPaymentDraftOptionsValidations() {
  let displayFields = [];
  let hideFields = [];
  let mandatoryFields = [];
  if (this.form.get('icPaymentDraftOptions') && (this.form.get('icPaymentDraftOptions').value === '02')) {
    displayFields = ['icPaymentDraftOptions', 'inputValNum', 'inputDays',
    'inputValNum', 'inputDays', 'inputFrom', 'inputSelect', 'icBaseDate', 'icMaturityDate'];
    // hideFields = ['icMaturityDate'];
    mandatoryFields = ['inputValNum', 'inputDays',
    'inputValNum', 'inputDays', 'inputFrom', 'inputSelect', 'icBaseDate'];
    this.form.addFCCValidators('inputValNum', Validators.compose([Validators.pattern(FccGlobalConstant.numberPattern)]), 0);
  } else {
      this.form.get('icPaymentDraftOptions').setValue(FccGlobalConstant.FIXED_MATURITY_DATE_VALUE);
    displayFields = ['icPaymentDraftOptions', 'icMaturityDate'];
    hideFields = ['inputValNum', 'inputDays',
    'inputValNum', 'inputDays', 'inputFrom', 'inputSelect', 'icBaseDate'];
    hideFields.forEach(element => {
      this.resettingValidators(element);
      });
    mandatoryFields = ['icMaturityDate'];
  }
  this.renderDependentFields(displayFields, hideFields, mandatoryFields);
}

private renderCreditAvailableDependentFields(displayFields: any, hideFields: any) {
  this.toggleControls(this.form, displayFields, true);
  this.toggleControls(this.form, hideFields, false);
  this.setValueToNull(displayFields);
  this.setValueToNull(hideFields);
  hideFields.forEach(element => {
  this.resettingValidators(element);
  });
  this.setMandatoryFields(this.form, displayFields, true);
  this.setMandatoryFields(this.form, hideFields, false);
  if (displayFields.length > FccGlobalConstant.LENGTH_0) {
    this.removeMandatoryForTemplate([displayFields]);
  }
}

private renderDependentFields(displayFields: any, hideFields: any, mandatoryFields: any) {
  this.toggleControls(this.form, displayFields, true);
  this.toggleControls(this.form, hideFields, false);
  this.setValueToNull(hideFields);
  hideFields.forEach(element => {
    this.resettingValidators(element);
  });
  this.setMandatoryFields(this.form, mandatoryFields, true);
  if (mandatoryFields.length > FccGlobalConstant.LENGTH_0) {
    this.removeMandatoryForTemplate([mandatoryFields]);
  }
}

setValueToNull(fieldName: any[]) {
  let index: any;
  for (index = 0; index < fieldName.length; index++) {
    this.form.controls[fieldName[index]].setValue('');
  }
}

resettingValidators(fieldvalue) {
  this.setMandatoryField(this.form, fieldvalue, false);
  this.form.get(fieldvalue).clearValidators();
  this.form.get(fieldvalue).updateValueAndValidity();
}

onClickInputSelect() {
    if (this.form && this.form.get('inputSelect').value && this.form.get('inputSelect').value === 'O') {
    this.toggleControl(this.form, 'inputSelectOther', true);
    this.setMandatoryField(this.form, 'inputSelectOther', true);
  } else {
    this.toggleControl(this.form, 'inputSelectOther', false);
    this.resettingValidators('inputSelectOther');
    this.setValueToNull(['inputSelectOther']);
  }
  this.removeMandatoryForTemplate(['inputSelectOther']);
}



holdErrors() {
  const curr = this.form.get('currency').value;
  if (curr) {
    this.form.get('amount').setValidators([Validators.required]);
    this.form.get('amount').setErrors({ required: true });
    this.form.get('amount').markAsDirty();
    this.form.get('amount').markAsTouched();
    this.form.get('amount').updateValueAndValidity();
  }
}

removeMandatoryForTemplate(fields: any) {
  if (this.option === FccGlobalConstant.TEMPLATE) {
    this.setMandatoryFields(this.form, fields, false);
  }
}

onKeyupInputValNum() {
  this.calculateMaturityDate();
}

onClickInputDays() {
  this.calculateMaturityDate();
}

onClickIcBaseDate() {
  this.calculateMaturityDate();
}

onClickInputFrom() {
  this.calculateMaturityDate();
}

ngOnDestroy() {
  this.holdErrors();
  this.stateService.setStateSection('icAmountDetails', this.form);
}

calculateMaturityDate() {
  const baseDate = this.form.get('icBaseDate').value;
	const tenorDays = 1 * this.form.get('inputValNum').value;
	const tenorPeriod = this.form.get('inputDays').value;
  const tenorFromAfter = this.form.get('inputFrom').value;
  let maturityDate = new Date();
  if (this.form.get('icBaseDate').value && this.form.get('inputValNum').value && this.form.get('inputDays').value && this.form.get('inputFrom').value) {
    switch(tenorPeriod){
      case "D": 
          let dateD = new Date(baseDate);
          dateD.setDate(dateD.getDate() + tenorDays);
          maturityDate = dateD;
          break;
      case "W": 
          let dateY = new Date(baseDate);
          dateY.setDate(dateY.getDate() + tenorDays * 7);
          maturityDate = dateY;
          break;
      case "M": 
          let dateM = new Date(baseDate);
          dateM.setMonth(dateM.getMonth() + tenorDays);
          maturityDate = dateM;
          break;
      case "Y": 
          let dateW = new Date(baseDate);
          dateW.setFullYear(dateW.getFullYear() + tenorDays);
          maturityDate = dateW;
          break;
          
      default:
        maturityDate = null;
        break;
        
      }
      if (tenorFromAfter === 'F' && maturityDate) {
        maturityDate.setDate(maturityDate.getDate() - 1);
      }
      console.log(maturityDate)
      this.form.get('icMaturityDate').setValue(maturityDate);
  }
}


}
