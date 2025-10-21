/* eslint-disable @typescript-eslint/no-unused-vars */
import { Component, Input, OnInit } from '@angular/core';
import { Validators } from '@angular/forms';
import { TranslateService } from '@ngx-translate/core';
import { ConfirmationService, DynamicDialogRef } from 'primeng';
import { BehaviorSubject } from 'rxjs';
import { FccGlobalConfiguration } from '../../../../../../app/common/core/fcc-global-configuration';

import { ResolverService } from '../../../../../common/services/resolver.service';
import { ProductStateService } from '../../../lc/common/services/product-state.service';
import { CustomCommasInCurrenciesPipe } from '../../../lc/initiation/pipes/custom-commas-in-currencies.pipe';
import { FilelistService } from '../../../lc/initiation/services/filelist.service';
import { UtilityService } from '../../../lc/initiation/services/utility.service';
import { FCCFormControl,FCCFormGroup } from './../../../../../base/model/fcc-control.model';
import { FccGlobalConstant } from './../../../../../common/core/fcc-global-constants';
import { CommonService } from './../../../../../common/services/common.service';
import { EventEmitterService } from './../../../../../common/services/event-emitter-service';
import { SearchLayoutService } from './../../../../../common/services/search-layout.service';
import { EcProductComponent } from './../ec-product/ec-product.component';
import { CurrencyConverterPipe } from '../../../lc/initiation/pipes/currency-converter.pipe';
import { EcProductService } from '../../services/ec-product.service';
import { HOST_COMPONENT } from './../../../../../shared/FCCform/form/form-resolver/form-resolver.directive';
import { LcConstant } from '../../../lc/common/model/constant';
import { CountryList } from './../../../../../common/model/countryList';
import { StructuredAddressService } from './../../../../common/services/structured-address.service';
import { TradeCommonService } from './../../../common/service/trade-common.service';

@Component({
  selector: 'app-ec-collecting-bank',
  templateUrl: './ec-collecting-bank.component.html',
  styleUrls: ['./ec-collecting-bank.component.scss'],
  providers: [{ provide: HOST_COMPONENT, useExisting: EcCollectingBankComponent }]
})
export class EcCollectingBankComponent extends EcProductComponent implements OnInit {

  @Input() parentForm: FCCFormGroup;
  @Input() data;
  @Input() controlName;
  form: FCCFormGroup;
  module = '';
  swifCodeRegex: any;
  appBenAddressRegex: any;
  appBenNameLength: any;
  appBenNameRegex: any;
  collectingBankResponse;
  presentingResponse;
  configuredKeysList = 'MOBILE_FORMAT_MINLENGTH,MOBILE_FORMAT_REGEX,MOBILE_FORMAT_MAXLENGTH';
  keysNotFoundList: any[] = [];
  swiftXcharRegex: any;
  contactPerson;
  PersonNumberEnable;
  mobileRegEx: any;
  mobileNoMaxLength: any;
  mobileNoMinLength: any;
  lcConstant = new LcConstant();
  COLLECTING_BANK_NAME = 'collectingBankName';
  COLLECTING_BANK_COUNTRY = 'collectingBankcountry';
  maxlength = this.lcConstant.maximumlength;
  countryList: CountryList;
  country = [];
  collectingBankFullAddress = 'collectingBankFullAddress';
  collectingBankFirstAddress = 'collectingBankFirstAddress';
  collectingBankSecondAddress = 'collectingBankSecondAddress';
  collectingBankThirdAddress = 'collectingBankThirdAddress';
  collectingBankFourthAddress = 'collectingBankFourthAddress';
  collectingBankLEI = 'collectingBankLEI';
  collectingSwiftCode = 'collectingSwiftCode';
  collectingBankPhoneNumber = 'collectingBankPhoneNumber';
  collectingBankAddressValue: string;
  collectingBankContactPerson = 'collectingBankContactPerson';
  COLLECTING_BANK_PREFIX = 'collectingBank';
  isStructuredAddressEnabled: boolean;
  option: string;

  constructor(protected commonService: CommonService, protected searchLayoutService: SearchLayoutService,
                protected stateService: ProductStateService, protected translateService: TranslateService,
                protected eventEmitterService: EventEmitterService, protected resolverService: ResolverService,
                protected fccGlobalConfiguration: FccGlobalConfiguration,
                protected confirmationService: ConfirmationService, protected customCommasInCurrenciesPipe: CustomCommasInCurrenciesPipe,
                protected utilityService: UtilityService, protected fileList: FilelistService, protected dialogRef: DynamicDialogRef,
                protected currencyConverterPipe: CurrencyConverterPipe, protected ecProductService: EcProductService,
                protected structuredAddressService: StructuredAddressService, protected tradeCommonService: TradeCommonService
                ) {
      super(eventEmitterService, stateService, commonService, translateService, confirmationService, customCommasInCurrenciesPipe,
        searchLayoutService, utilityService, resolverService, fileList, dialogRef, currencyConverterPipe, ecProductService);
    }

  ngOnInit(): void {
    const obj = this.parentForm.controls[this.controlName];
    if (obj !== null) {
      this.form = obj as FCCFormGroup;
    }
    this.tnxTypeCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.TNX_TYPE_CODE);
    this.option = this.commonService.getQueryParametersFromKey(FccGlobalConstant.OPTION);
    this.commonService.loadDefaultConfiguration().subscribe(response => {
      if (response) {
        this.swifCodeRegex = response.bigSwiftCode;
        this.swiftXcharRegex = response.swiftXCharacterSet;
        this.appBenNameRegex = response.BeneficiaryNameRegex;
        this.appBenAddressRegex = response.BeneficiaryAddressRegex;
        this.appBenNameLength = response.BeneficiaryNameLength;
        this.PersonNumberEnable = response.ContactPersonPhoneNumber;
        this.isStructuredAddressEnabled = response.enableStructuredAddress;
        this.form.addFCCValidators('collectingBankContactPerson',
        Validators.compose([Validators.pattern(FccGlobalConstant.SPACE_REGEX)]), 0);
        this.form.addFCCValidators('collectingSwiftCode', Validators.pattern(this.swifCodeRegex), 0);
        this.form.addFCCValidators('collectingBankName', Validators.compose([Validators.maxLength(this.appBenNameLength)]), 1);
        this.form.addFCCValidators('collectingBankFirstAddress', Validators.compose([Validators.maxLength(this.appBenNameLength)]), 1);
        this.form.addFCCValidators('collectingBankSecondAddress', Validators.compose([Validators.maxLength(this.appBenNameLength)]), 1);
        this.form.addFCCValidators('collectingBankThirdAddress', Validators.compose([Validators.maxLength(this.appBenNameLength)]), 1);
        this.form.addFCCValidators('collectingBankFourthAddress',
        Validators.compose([Validators.maxLength(this.appBenNameLength)]), 1);
        this.form.addFCCValidators('collectingBankFullAddress',
        Validators.compose([Validators.maxLength(FccGlobalConstant.LENGTH_1024)]), 1);
      }
    });
    this.keysNotFoundList = this.configuredKeysList.split(',');
    if (this.keysNotFoundList.length !== 0) {
      this.commonService.getConfiguredValues(this.keysNotFoundList.toString()).subscribe(response => {
        if (response.response && response.response === FccGlobalConstant.REST_API_SUCCESS) {
          this.fccGlobalConfiguration.addConfigurationValues(response, this.keysNotFoundList);
          this.updateValues();
        }
      });
    } else {
      this.updateValues();
    }
    if (this.form.get('collectingBankContactPerson')) {
      this.form.get('collectingBankContactPerson')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] =
        this.PersonNumberEnable === 'true' ? true : false;
    }
    if (this.form.get('collectingBankPhoneNumber')) {
      this.form.get('collectingBankPhoneNumber')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] =
        this.PersonNumberEnable === 'true' ? true : false;
    }
    this.form.updateValueAndValidity();
    if (this.form.get('collectingBankFullAddress')) {
      this.form.get('collectingBankFullAddress')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
    }
    if (this.form.get('collectingBankFirstAddress')) {
      this.form.get('collectingBankFirstAddress')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
    } if (this.form.get('collectingBankSecondAddress')) {
      this.form.get('collectingBankSecondAddress')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
    } if (this.form.get('collectingBankThirdAddress')) {
      this.form.get('collectingBankThirdAddress')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
    } if (this.form.get('collectingBankFourthAddress')) {
      this.form.get('collectingBankFourthAddress')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
    } if (this.form.get('collectingBankFullAddress')) {
      this.form.get('collectingBankFullAddress').reset();
    }
    this.structuredAddressService
    .handleMTMXAddressfields(this.form, FccGlobalConstant.COLLECTING_BANK_PREFIX, this.PRODUCT_CODE, null, false);
    if (this.structuredAddressService.enableStructuredAddress) {
      this.structuredAddressService.handleBankNameValueChange(this.form, FccGlobalConstant.COLLECTING_BANK_PREFIX);
      this.form.get(this.COLLECTING_BANK_NAME)[this.params][this.maxlength] = FccGlobalConstant.LENGTH_140;
    }
    this.getCountryDetail();
    this.patchFieldParameters(this.form.get(this.COLLECTING_BANK_COUNTRY), { options: this.country });
    if (FccGlobalConstant.N002_AMEND === this.tnxTypeCode) {
      const addressDelimiter = ', ';
      this.handleAmendCollectingBank(addressDelimiter);
      if(this.isStructuredAddressEnabled) {
        this.structuredAddressService.handleReadOnlyStructuredFields(this.form, FccGlobalConstant.COLLECTING_BANK_PREFIX);
      }
    }
    if (!this.isStructuredAddressEnabled || this.option === FccGlobalConstant.TEMPLATE){
      this.form.get('collectingBankcountry')[FccGlobalConstant.PARAMS]['showClearIcon'] = true;
     }
    this.form.updateValueAndValidity();
  }

  onClickCollectingBankcountry(){
    this.onBlurCollectingBankName();
  }

  onBlurCollectingBankName(){
    if (this.isStructuredAddressEnabled && this.option !== FccGlobalConstant.TEMPLATE) {
      this.commonService.updateShowClearIcon(this.form, 'collectingBankName', 'collectingBankcountry');
    }
  }


  getCountryDetail() {
    this.commonService.getCountries().subscribe(data => {
     this.updateCountries(data);
     this.updateCountry();
     const tnxType = this.commonService.getQueryParametersFromKey(FccGlobalConstant.TNX_TYPE_CODE);
     if(tnxType === FccGlobalConstant.N002_AMEND) {
      this.addAmendLabelIcon(this.form.get(this.COLLECTING_BANK_COUNTRY), this.form.controls);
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

  updateCountry() {
    if (this.form.get(this.COLLECTING_BANK_COUNTRY) && this.form.get(this.COLLECTING_BANK_COUNTRY).value) {
      const applicantcountry = this.productStateService.getTabValue(this.form.get(this.COLLECTING_BANK_COUNTRY));
      const applicantcountryLabel = this.country.filter( task => task.value.label === applicantcountry);
      const applicantcountryName = this.country.filter( task => task.value.name === applicantcountry);
      if (applicantcountryLabel !== undefined && applicantcountryLabel !== null && applicantcountryLabel.length > 0) {
        this.form.get(this.COLLECTING_BANK_COUNTRY).setValue(applicantcountryLabel[0].value);
      } else if (applicantcountryName !== undefined && applicantcountryName !== null && applicantcountryName.length > 0) {
        this.form.get(this.COLLECTING_BANK_COUNTRY).setValue(applicantcountryName[0].value);
      }
  }
}

  updateValues() {
    if (this.PersonNumberEnable === 'true') {
    this.mobileRegEx = FccGlobalConfiguration.configurationValues.get(FccGlobalConstant.MOBILE_FORMAT_REGEX);
    this.mobileNoMaxLength = FccGlobalConfiguration.configurationValues.get(FccGlobalConstant.MOBILE_FORMAT_MAXLENGTH);
    this.mobileNoMinLength = FccGlobalConfiguration.configurationValues.get(FccGlobalConstant.MOBILE_FORMAT_MINLENGTH);
    this.patchFieldParameters(this.form.get(FccGlobalConstant.COLLECTING_BANK_PHONE_NUMBER), { maxlength: this.mobileNoMaxLength });
    this.patchFieldParameters(this.form.get(FccGlobalConstant.COLLECTING_BANK_PHONE_NUMBER), { minlength: this.mobileNoMinLength });
    this.form.addFCCValidators(FccGlobalConstant.COLLECTING_BANK_PHONE_NUMBER,
      Validators.compose([Validators.maxLength(this.mobileNoMaxLength),
      Validators.minLength(this.mobileNoMinLength), Validators.pattern(this.mobileRegEx)]), 0);
    }
  }

  onKeyupCollectingBankIcons(event) {
    const keycodeIs = event.which || event.keyCode;
    if (keycodeIs === this.lcConstant.thirteen) {
      this.onClickCollectingBankIcons();
    }
  }

  onKeyupCollectingSwiftCode() {
    this.tradeCommonService.handleKeyupSwiftCode(this.form, FccGlobalConstant.COLLECTING_SWIFT_CODE);
  }

  onBlurCollectingSwiftCode() {
    this.tradeCommonService.handleBlurSwiftCode(this.form, FccGlobalConstant.COLLECTING_SWIFT_CODE, this.swifCodeRegex); 
  }

  onClickCollectingBankIcons() {
    const header = `${this.translateService.instant('listOfBanks')}`;
    const productCode = 'productCode';
    const subProductCode = 'subProductCode';
    const headerDisplay = 'headerDisplay';
    const buttons = 'buttons';
    const savedList = 'savedList';
    const option = 'option';
    const downloadIconEnabled = 'downloadIconEnabled';
    const obj = {};
    obj[productCode] = '';
    obj[option] = 'staticBank';
    obj[subProductCode] = '';
    obj[buttons] = false;
    obj[savedList] = false;
    obj[headerDisplay] = false;
    obj[downloadIconEnabled] = false;
    const filterParams: any = {};
    const curEntity = this.stateService.getSectionData(FccGlobalConstant.DRAWER_DRAWEE)?.get(FccGlobalConstant.DRAWER_ENTITY)
      ?.value?.shortName;
    if (this.commonService.isnonEMptyString(curEntity)) {
      filterParams.entity = curEntity;
      obj[FccGlobalConstant.FILTER_PARAMS] = filterParams;
      this.commonService.setBankEntityFilterParams(filterParams);
    } else {
      this.commonService.setBankEntityFilterParams(null);
    }
    const urlOption = this.commonService.getQueryParametersFromKey(FccGlobalConstant.OPTION);
    const tnxType = this.commonService.getQueryParametersFromKey(FccGlobalConstant.TNX_TYPE_CODE);
    if (urlOption === FccGlobalConstant.TEMPLATE) {
      const templateCreation = 'templateCreation';
      obj[templateCreation] = true;
    }
    this.resolverService.getSearchData(header, obj);
    this.collectingBankResponse = this.searchLayoutService.searchLayoutDataSubject.subscribe((collectingResponse) => {
      if (collectingResponse && collectingResponse !== null && collectingResponse.responseData && collectingResponse.responseData !== null){
        collectingResponse.responseData.ISO_CODE ?
          this.form.get('collectingSwiftCode').patchValue(collectingResponse.responseData.ISO_CODE) :
        this.form.get('collectingSwiftCode').patchValue(collectingResponse.responseData[4]);
        collectingResponse.responseData.NAME ? this.form.get('collectingBankName').patchValue(collectingResponse.responseData.NAME) :
        this.form.get('collectingBankName').patchValue(collectingResponse.responseData[0]);
        if (this.structuredAddressService.enableStructuredAddress) {
          let addressJSON = undefined;
        const addressTypeCode = this.structuredAddressService.getAddressTypeCodeByConfig(this.commonService.addressType, false);
        if (addressTypeCode === FccGlobalConstant.POSTAL_ADDRESS_PA) {
          addressJSON = FccGlobalConstant.POSTAL_ADDRESS;
        } else if (addressTypeCode === FccGlobalConstant.SWIFT_ADDRESS_SA) {
          addressJSON = FccGlobalConstant.SWIFT_ADDRESS_LOWERCASE;
        }
          this.structuredAddressService.
          updateStructureFieldAddress(FccGlobalConstant.COLLECTING_BANK_PREFIX, this.form, collectingResponse.responseData,
            addressTypeCode, true);
        }
        else {
          collectingResponse.responseData.ADDRESS_LINE_1 ? this.form.get('collectingBankFirstAddress')
          .patchValue(collectingResponse.responseData.ADDRESS_LINE_1) :
          this.form.get('collectingBankFirstAddress').patchValue(collectingResponse.responseData[1]);
          collectingResponse.responseData.ADDRESS_LINE_2 ? this.form.get('collectingBankSecondAddress')
          .patchValue(collectingResponse.responseData.ADDRESS_LINE_2) :
          this.form.get('collectingBankSecondAddress').patchValue(collectingResponse.responseData[2]);
          collectingResponse.responseData.DOM ? this.form.get('collectingBankThirdAddress')
          .patchValue(collectingResponse.responseData.DOM) :
          this.form.get('collectingBankThirdAddress').patchValue(collectingResponse.responseData[3]);
          this.form.get('collectingBankFourthAddress').patchValue(collectingResponse.responseData.ADDRESS_LINE_4);
        }
        this.form.get(this.COLLECTING_BANK_NAME).markAsTouched();
        if (this.form.get(this.COLLECTING_BANK_COUNTRY)) {
          if (collectingResponse.responseData.COUNTRY) {
            this.form.get(this.COLLECTING_BANK_COUNTRY ).setValue(collectingResponse.responseData.COUNTRY);
            } else if (collectingResponse.responseData[8]) {
             this.form.get(this.COLLECTING_BANK_COUNTRY).setValue(collectingResponse.responseData[8]);
           }
           this.updateCountry();
         }
         if (this.PersonNumberEnable === 'true') {
          this.form.get('collectingBankContactPerson').patchValue(collectingResponse.responseData.CONTACT_NAME);
          this.form.get('collectingBankPhoneNumber').patchValue(collectingResponse.responseData.PHONE);
         }
        const val: string = this.form.get('collectingSwiftCode').value;
        const regex = new RegExp(this.swifCodeRegex);
        if(this.commonService.isnonEMptyString(val) && !regex.test(val)) {
          this.form.get('collectingSwiftCode').setErrors({ invalidBICError: true });
          this.form.get('collectingSwiftCode').markAsDirty();
          this.form.get('collectingSwiftCode').markAsTouched();
        }
        this.form.updateValueAndValidity();
        if (FccGlobalConstant.N002_AMEND === tnxType) {
          if ( this.form.get('collectingBankName').value == null || this.form.get('collectingBankName').value === '') {
            this.addAmendLabelIcon(this.form.get('collectingSwiftCode'), this.form.controls);
          } else {
            this.addAmendLabelIcon(this.form.get('collectingSwiftCode'), this.form.controls);
            this.addAmendLabelIconDataFromPopup(this.form.get('collectingSwiftCode'), this.form.controls);
          }
        }
        this.onBlurCollectingBankName();
      }
    });
  }

  handleAmendCollectingBank(addressDelimiter) {
    const fields = [
      this.collectingBankFullAddress,
      this.collectingBankFirstAddress,
      this.collectingBankSecondAddress,
      this.collectingBankThirdAddress,
      this.collectingBankFourthAddress,
      this.collectingBankLEI,
      this.COLLECTING_BANK_COUNTRY,
      this.collectingSwiftCode,
      this.collectingBankPhoneNumber,
      this.collectingBankContactPerson,
      this.COLLECTING_BANK_NAME
  ];

  fields.forEach(control => {
    const formControl = this.form.get(control);
    if(formControl && (control === this.collectingSwiftCode || control === this.COLLECTING_BANK_NAME ||
      control === this.collectingBankPhoneNumber || control === this.collectingBankContactPerson
    )) {
      formControl.clearValidators();
    } else if (formControl) {
        formControl[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        formControl.clearValidators();
    }
  });
  
    const collectingBankCountryValue = this.form.get(this.COLLECTING_BANK_COUNTRY)?.value;
    const clubbedControl = this.form.get('collectingBankclubbedAddress') as FCCFormControl;
    const iscollectiongBankMigrated =
    this.structuredAddressService.isNewAddressDataAvailable(clubbedControl, this.form.controls);
    if(this.isStructuredAddressEnabled && iscollectiongBankMigrated) {
      this.collectingBankAddressValue =
      this.structuredAddressService.getClubbedData(this.form, this.COLLECTING_BANK_PREFIX);
    } else {
        this.collectingBankAddressValue = this.structuredAddressService.
        getClubbedDataOldAddressFields(this.form, this.COLLECTING_BANK_PREFIX);
    }    
    if(!this.commonService.isBlankString(this.collectingBankAddressValue)) {
      if(!this.commonService.isBlankString(collectingBankCountryValue)) {
        if(typeof(collectingBankCountryValue) === FccGlobalConstant.OBJECT) {
          this.collectingBankAddressValue = this.collectingBankAddressValue.
          concat(addressDelimiter).concat(collectingBankCountryValue['label']);
        } else {
          this.collectingBankAddressValue = this.collectingBankAddressValue.concat(addressDelimiter).concat(collectingBankCountryValue);
        }
      }
    } else if(!this.commonService.isBlankString(collectingBankCountryValue)) {
      if(typeof(collectingBankCountryValue) === FccGlobalConstant.OBJECT) {
        this.collectingBankAddressValue = this.collectingBankAddressValue.concat(collectingBankCountryValue['label']);
      } else {
        this.collectingBankAddressValue = this.collectingBankAddressValue.concat(collectingBankCountryValue);
      }
    }
    const collectingSwiftCode = this.form.get(this.collectingSwiftCode);
    const collectiongBankName = this.form.get(this.COLLECTING_BANK_NAME);
    const collectingBankclubbedAddress = this.form.get('collectingBankclubbedAddress');
    const collectingBankHeader = this.form.get('collectingBankHeader');

    this.patchFieldValueAndParameters(collectingBankclubbedAddress, this.collectingBankAddressValue,
        { readonly: true });
      if(collectingBankclubbedAddress) {
        collectingBankclubbedAddress[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
        collectingBankclubbedAddress.clearValidators();
      }
      if (
        (collectingSwiftCode?.value.trim() === collectingSwiftCode?.['params']?.previousCompareValue.trim()) &&
        (collectiongBankName?.value.trim() === collectiongBankName?.['params']?.previousCompareValue.trim()) &&
        (collectingBankclubbedAddress?.value.trim() === collectingBankclubbedAddress?.['params']?.previousValue.trim())
    ) {
        this.removeAmendLabel(collectingBankHeader);
    }
    collectingBankclubbedAddress?.updateValueAndValidity();
  }

  removeAmendLabel(control){
    this.patchFieldParameters(control, { infoIcon: false, isAmendedLabel: false, });
  }

  ngOnDestroy() {
    this.parentForm.controls[this.controlName] = this.form;
    if (this.collectingBankResponse !== undefined) {
      this.collectingBankResponse.unsubscribe();
      this.collectingBankResponse = null;
      this.searchLayoutService.searchLayoutDataSubject = new BehaviorSubject(null);
    }
    this.commonService.setBankEntityFilterParams(null);
  }

}
