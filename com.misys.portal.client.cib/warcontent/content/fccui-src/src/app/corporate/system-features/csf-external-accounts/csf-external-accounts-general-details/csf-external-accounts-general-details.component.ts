import { AfterViewInit, Component, OnInit } from '@angular/core';
import { CsfExternalAccountsProductComponent } from '../csf-external-accounts-product/csf-external-accounts-product.component';
import { HOST_COMPONENT } from '../../../../shared/FCCform/form/form-resolver/form-resolver.directive';
import { ProductStateService } from '../../../trade/lc/common/services/product-state.service';
import { TranslateService } from '@ngx-translate/core';
import { FCCFormGroup } from '../../../../base/model/fcc-control.model';
import { SelectItem } from 'primeng/api/selectitem';
import { FccGlobalConstant } from '../../../../common/core/fcc-global-constants';
import { MultiBankService } from '../../../../common/services/multi-bank.service';
import { CommonService } from '../../../../common/services/common.service';
import { DropDownAPIService } from '../../../../common/services/dropdownAPI.service';
import { ConfirmationService, DynamicDialogRef } from 'primeng';
import { CorporateCommonService } from '../../../../corporate/common/services/common.service';
import { EventEmitterService } from '../../../../common/services/event-emitter-service';
import { ResolverService } from '../../../../common/services/resolver.service';
import { SearchLayoutService } from '../../../../common/services/search-layout.service';
import { CurrencyConverterPipe } from '../../../trade/lc/initiation/pipes/currency-converter.pipe';
import { CustomCommasInCurrenciesPipe } from '../../../trade/lc/initiation/pipes/custom-commas-in-currencies.pipe';
import { FilelistService } from '../../../trade/lc/initiation/services/filelist.service';
import { UtilityService } from '../../../trade/lc/initiation/services/utility.service';
import { ActivatedRoute } from '@angular/router';
import { AdminCommonService } from '../../../cash/services/admin-common.service';
import { ListDefService } from '../../../../common/services/listdef.service';
import { Validators } from '@angular/forms';
import { FtCashProductService } from '../../../cash/ft/cash-fund-transfer/services/ft-cash-product.service';
import { StructuredAddressService } from '../../../../corporate/common/services/structured-address.service';
import { FtMT103ProductService } from '../../../../corporate/cash/fund transfer/ft/services/ft-mt103-product.service';
import { FccGlobalConstantService } from '../../../../common/core/fcc-global-constant.service';
import { CodeData } from '../../../../common/model/codeData';
import { BehaviorSubject } from 'rxjs/internal/BehaviorSubject';

@Component({
  selector: 'app-csf-external-accounts-general-details',
  templateUrl: './csf-external-accounts-general-details.component.html',
  styleUrls: ['./csf-external-accounts-general-details.component.scss'],
  providers: [{ provide: HOST_COMPONENT, useExisting: CsfExternalAccountsGeneralDetailsComponent }]
})
export class CsfExternalAccountsGeneralDetailsComponent extends CsfExternalAccountsProductComponent implements OnInit,AfterViewInit{

  form: FCCFormGroup;
  module = `${this.translateService.instant(FccGlobalConstant.CSF_EXTERNAL_ACCOUNTS_GENERAL_DETAILS)}`;
  mode: any;
  isModify: any;
  isEntityDataLoaded = false;
  currencyList = [];
  countryList = [];
  eventDataArray = [];
  corporateReferences = [];
  selectedEntities = [];
  referenceList = [];
  prefix = FccGlobalConstant.EXTERNAL_ACCOUNT_PRODCODE;
  sortEntityList = new BehaviorSubject(null);
  entities = [];
  requiredFieldsArray = [];
  nonPABallowed = false;
  enableLei = false;
  accControl: any;
  swifCodeRegex: any;
  enableStructuredAddressCash = true;
  isReadOnlyEnabled = false;
  rendered = FccGlobalConstant.RENDERED;
  productCode: any;
  bankDetails: any;
  bankAbbvName: any;
  products: SelectItem[] = [];
  entityDataArray = [];
  hasOnlyOneReference = false;
  accountNumberFields: any[] = [];
  codeData = new CodeData();
  isIBANAccountNumberValidationEnabled: boolean;
  externalAccountNoValidationEnabled: boolean;
  externalAccountNoValidationRegex: any;

  constructor(public stateService: ProductStateService,
    protected translateService: TranslateService,
    protected multiBankService: MultiBankService, protected commonService: CommonService,
    protected dropdownAPIService: DropDownAPIService, protected adminService: AdminCommonService,
    protected eventEmitterService: EventEmitterService,
    protected productStateService: ProductStateService,
    protected confirmationService: ConfirmationService,
    protected customCommasInCurrenciesPipe: CustomCommasInCurrenciesPipe,
    protected corporateCommonService: CorporateCommonService,
    protected searchLayoutService: SearchLayoutService,
    protected cashFtService: FtCashProductService,
    protected utilityService: UtilityService,
    protected resolverService: ResolverService,
    protected fileArray: FilelistService,
    protected dialogRef: DynamicDialogRef,
    protected currencyConverterPipe: CurrencyConverterPipe,
    protected route: ActivatedRoute,
    protected listService: ListDefService,
    protected ftMT103ProductService: FtMT103ProductService,
    protected structuredAddressService: StructuredAddressService,
    protected fccGlobalConstantService: FccGlobalConstantService
  ) {
    super(eventEmitterService,
      productStateService,
      commonService,
      translateService,
      confirmationService,
      customCommasInCurrenciesPipe,
      searchLayoutService,
      utilityService,
      resolverService,
      fileArray,
      dialogRef,
      currencyConverterPipe,
      adminService);
  }
  
  ngAfterViewInit(): void {
    if (this.mode === FccGlobalConstant.DRAFT_OPTION) {
      this.onClickExswiftCode();
      this.onClickExEntity();
    }
  }

  ngOnInit() {
    this.mode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.MODE);
    this.isModify = this.commonService.getQueryParametersFromKey('isModify');
    this.productCode = this.commonService.getQueryParametersFromKey('productCode');
    this.tnxTypeCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.TNX_TYPE_CODE);
    this.initialiseFormGroup();
    this.adminService.updateCurrencyDetails().subscribe(currency => {
      this.currencyList = currency;
      this.patchFieldParameters(this.form.get(FccGlobalConstant.CURRENCY), {
        options: this.currencyList
      });
      this.patchDropdownValues();
      if (this.currencyList.length === 1) {
        this.form.get(FccGlobalConstant.CURRENCY).patchValue(this.currencyList[0].value);
        this.form.get(FccGlobalConstant.CURRENCY)[this.params][FccGlobalConstant.READONLY] = true;
      }
    });
    this.adminService.getCountryDetail().subscribe(country => {
      this.countryList = country;
      this.patchFieldParameters(this.form.get('excountry'), {
        options: this.countryList
      });
    });
    this.adminService.category = this.commonService.getQueryParametersFromKey('category');
    if (this.mode === FccGlobalConstant.DRAFT_OPTION) {
      this.adminService.accountId = this.commonService.getQueryParametersFromKey('accountId');
      this.onClickExswiftCode();
      this.onBlurAccountNumber();
      this.updateFormModelInViewMode();
    }
  }

  populateAccountFormat() {
    const accFormatControl = this.form.get('accountFormat');
    if(!accFormatControl) { return; }
    const accFormatParam = accFormatControl[this.params];
    this.codeData = {
      codeId: accFormatParam[FccGlobalConstant.CODE_ID],
      productCode: FccGlobalConstant.PRODUCT_DEFAULT,
      subProductCode: FccGlobalConstant.SUBPRODUCT_DEFAULT,
      language: localStorage.getItem('language') || '',
      longDesc: '',
      shortDesc: '',
      value: '',
      order: '',
      mode: '',
      tnxTypeCode: ''
    };
    if (accFormatParam[FccGlobalConstant.OPTIONS].length === 0 && this.commonService.isNonEmptyValue(this.codeData.codeId)) {
      this.commonService.getCodeDataDetails(this.codeData).subscribe(response => {
        response.body.items.forEach(responseValue => {
          const eventData: { label: string; value: any } = {
            label: responseValue.longDesc,
            value: responseValue.value
          };
          this.eventDataArray.push(eventData);
        });
        this.patchFieldParameters(accFormatControl, { options: this.eventDataArray });
        this.patchValuesToDropdownField(accFormatControl, this.eventDataArray);
      });
    }
  }

  patchValuesToDropdownField(control, optionsArray: any) {
    const controlValue = this.stateService.getValue(FccGlobalConstant.CSF_EXTERNAL_ACCOUNTS_GENERAL_DETAILS, 
          control.key, false);
    const exist = optionsArray.filter(task => task.value.label === controlValue);
    if (exist.length > 0) {
      control.patchValue(optionsArray.filter(task => task.value.label === controlValue)[0].value);
    }
  }

  populateDropdownOptionsForEntity(field) {
    const entityDataArray = [];
    const companyId = this.adminService.getCompanyID();
    this.multiBankService.getCorporateEntityDetails(companyId).subscribe(response => {
        response.items.forEach(
          value => {
            const entityData: { label: string; value: any } = {
              label: value.shortName,
              value: value.shortName
            };
            entityDataArray.push(entityData);
          });
        this.sortEntityList.next(true);
        this.renderEntityField(entityDataArray, this.form, field);
      },
    );
    this.sortEntityList.subscribe((val) => {
      if (val) {
        this.patchFieldParameters(this.form.get(field), { options: this.sortByAlphabeticalOrder(entityDataArray) });
        this.sortEntityList.next(false);
      }
    });
    this.patchFieldParameters(this.form.get(field), { options: this.sortByAlphabeticalOrder(entityDataArray) });
  }

  renderEntityField(entityDataArray, form, elementId) {
    if (entityDataArray.length === 0) {
      form.get(elementId)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
      form.get(elementId)[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = false;
      form.get(elementId).setErrors(null);
      form.get(elementId).clearValidators();
      this.commonService.entitySelection.next(true);
      this.commonService.noEntityUser = true;
    } else if (entityDataArray.length === 1) {
      form.get(elementId)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
      this.commonService.entitySelection.next(true);
      this.commonService.noEntityUser = false;
    } else {
      form.get(elementId)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
      this.commonService.noEntityUser = false;
    }
    form.updateValueAndValidity();
  }

  sortByAlphabeticalOrder(dropdownList: any){
    dropdownList.sort((a, b) => {
      const x = a.label.toLowerCase();
      const y = b.label.toLowerCase();
      if (x < y) { return -1; }
      if (x > y) { return 1; }
      return 0;
    });
    return dropdownList;
  }

  patchDropdownValues() {
    Object.keys(this.form.controls).forEach(control => {
      if (control != FccGlobalConstant.EX_ENTITY && this.form.get(control) && this.form.get(control)[FccGlobalConstant.PARAMS]
        && this.form.get(control)[FccGlobalConstant.PARAMS][FccGlobalConstant.OPTIONS]
          && (this.form.get(control)[FccGlobalConstant.PARAMS][FccGlobalConstant.OPTIONS].length > 0)
            && this.form.get(control).value !== FccGlobalConstant.EMPTY_STRING) {
        const valObj = this.dropdownAPIService.getDropDownFilterValueObj(
          this.form.controls[control][FccGlobalConstant.OPTIONS], control, this.form);
        if (valObj) {
          this.form.get(control).patchValue(valObj[`value`]);
        }
      }
    });
  }

  initialiseFormGroup(){
    const sectionName = FccGlobalConstant.CSF_EXTERNAL_ACCOUNTS_GENERAL_DETAILS;
    this.form = this.stateService.getSectionData(sectionName);
    this.populateDropdownOptionsForEntity(FccGlobalConstant.EX_ENTITY);
    this.loadConfiguration();
    this.loadCorporateReferences();
    this.populateAccountFormat();
    this.setDefaultValuesToHiddenFields();
    this.onClickExEntity();
    this.accControl = this.form.get('accountNumber');
    this.accountNumberFields.push(
      this.accControl, 
      this.form.get('alternateAccountNumber')
    );
    if (this.externalAccountNoValidationEnabled) {
      this.form.addFCCValidators('accountNumber', 
        Validators.compose([Validators.pattern(this.externalAccountNoValidationRegex)]), 0);
      this.form.addFCCValidators('alternateAccountNumber', 
        Validators.compose([Validators.pattern(this.externalAccountNoValidationRegex)]), 0);
    }
    
    this.structuredAddressService.hideClubbedAddress(this.form, FccGlobalConstant.EXTERNAL_ACCOUNT_PRODCODE);
    if (this.mode === FccGlobalConstant.VIEW) {
      this.updateFormModelInViewMode();
    }

    this.form.updateValueAndValidity();
  }

  setDefaultValuesToHiddenFields() {
    this.form.get('ownerType').setValue(FccGlobalConstant.DEFAULT_OWNER_TYPE);
    this.form.get('accountType').setValue(FccGlobalConstant.STRING_01);
  }

  loadConfiguration() {
    this.commonService.loadDefaultConfiguration().subscribe((response) => {
      if (response) {
        this.swifCodeRegex = response.bigSwiftCode;
        this.isReadOnlyEnabled = response.isBeneficiaryAddressReadOnly;
        this.enableStructuredAddressCash = response.enableStructuredAddressCash;
        this.structuredAddressService.enableStructuredAddress = response.enableStructuredAddressCash;
        this.isIBANAccountNumberValidationEnabled = response.isIBANAccountNumberValidationEnabled;
        this.externalAccountNoValidationEnabled = response.externalAccountNoValidationEnabled;
        this.externalAccountNoValidationRegex = response.externalAccountNoValidationRegex;
      }
    });
  }

/**Modify form fields for details page or in view mode */
  
  updateFormModelInViewMode() {
    this.form.get('exActiveFlag')[this.params][this.label] = `${this.translateService.instant('exActiveFlag')}`;
    this.form.updateValueAndValidity();
  }


  /**Request Object Creation Part */
  /**API MAPPING MODEL */
  buildApiModelReqObject(){
    const apiModelReqObject = {
      "productCode" : FccGlobalConstant.EXTERNAL_ACCOUNT_PRODCODE.toUpperCase(),
      "subProductCode" : "",
      "tnxType" : "",
      "mode" : "",
      "subTnxTypeCode" : "",
      "option" : 'ENTITY_EXT_ACCOUNT_MAINTENANCE_MC',
      "category" : FccGlobalConstant.CUSTOMER_CSF
    };
    return apiModelReqObject;
  }

  buildRequestObject(mappingModel,actionType,option,mode,refId,referenceId,eventId,tnxId,tnxType,moduleName){
    const requestObj = this.adminService.buildRequestObject(mappingModel,actionType,
      "ENTITY_EXT_ACCOUNT_MAINTENANCE_MC",mode,refId,referenceId,eventId,tnxId,
      tnxType,moduleName,FccGlobalConstant.EXTERNAL_ACCOUNT_PRODCODE.toUpperCase());
    return requestObj;
  }

  isAccountDuplicate(control: any) {
    const bicCode = this.form.get('exswiftCode')?.value;
    let duplicateAcc = false;
    if(control && this.commonService.isnonEMptyString(control.value) 
      && this.commonService.isnonEMptyString(bicCode)) {
      this.adminService.isDuplicateExternalAccount(control.value, bicCode).subscribe((res) => {
        if(res) {
          duplicateAcc = res.isDuplicateExternalAccount;
          if (duplicateAcc) {
            control.setErrors({ DuplicateAccountNumber: true });
            control.markAsDirty();
            control.markAsTouched();
          } else {
            if(control.errors?.DuplicateAccountNumber) {
              control.setErrors(null);
            }
          }
        }
      });
    }
    return duplicateAcc;
  }

  /**
   * Validates the IBAN (International Bank Account Number) based on the country, currency, and account number.
   * The validation is performed only if IBAN account number validation is enabled, the product type is included
   * and the country, currency, and account number are non-empty strings.
   * If the IBAN is invalid, an error is set on the 'Account details' control.
   * 
   * @returns {void}
   */
  validateIBAN(accountNumberFields) {
    const country = this.form.get('excountry')?.value?.shortName;
    const currency = this.form.get(FccGlobalConstant.CURRENCY)?.value?.shortName;
    accountNumberFields.forEach(accountNumberField => {
      if (accountNumberField && accountNumberField[this.params][FccGlobalConstant.RENDERED] 
        && this.commonService.isnonEMptyString(accountNumberField.value)) {
          const accountNo = accountNumberField?.value;
          if (this.form.get(FccGlobalConstant.ACC_FORMAT).value === FccGlobalConstant.N069_IBAN
            && this.isIBANAccountNumberValidationEnabled
            && this.commonService.isnonEMptyString(country)
            && this.commonService.isnonEMptyString(currency)
            && this.commonService.isnonEMptyString(accountNo)) {
            this.commonService.isIBANValid(country, currency, accountNo).subscribe(
              (response) => {
                if (response && !response.isIBANValid) {
                  this.setIBANValidationError(accountNumberField);
                } else {
                  this.clearIBANValidationError(accountNumberField);
                }
              },
              () => {
                this.setIBANValidationError(accountNumberField);
              }
            );
          } else {
            if (this.externalAccountNoValidationEnabled) {
              this.adminService.validateAccountNumberRegex(accountNumberField, this.form, this.externalAccountNoValidationRegex);
            }
          }
      } else {
        this.clearIBANValidationError(accountNumberField);
      }
    });
  }

  /**
   * Sets the IBAN validation error on the provided account number control.
   * @param accountNumberField - The form control for the account number.
   */
  setIBANValidationError(accountNumberField) {
    if (!accountNumberField.errors) {
      const validationError = { invalidIBANAccNo: true };
      this.form.addFCCValidators(accountNumberField.key, Validators.compose([() => validationError]), 0);
      accountNumberField.setErrors(validationError);
      accountNumberField.markAsDirty();
      accountNumberField.markAsTouched();
      accountNumberField.updateValueAndValidity();
    }
  }

  /**
  * Clears the 'invalidIBANAccNo' validation error for the given account number.
  * @param accountNumberField - The form control representing the account number.
  */
  clearIBANValidationError(accountNumberField) {
    const errors = accountNumberField.errors;
    if(errors && errors.invalidIBANAccNo && Object.keys(errors).length === 1) {
      accountNumberField.clearValidators();
    }
    if (errors) {
      delete errors.invalidIBANAccNo;
      if (Object.keys(errors).length === 0) {
        accountNumberField.setErrors(null);
      } else {
        accountNumberField.setErrors(errors);
      }
    }
    if (accountNumberField.key === 'accountNumber') {
      this.form.addFCCValidators(accountNumberField.key, Validators.required, 0);
    }
  }

  isEntityUser() {
    return this.form.get(FccGlobalConstant.EX_ENTITY) && this.form.get(FccGlobalConstant.EX_ENTITY)[this.params]['rendered'];
  }

  loadCorporateReferences() {
    this.adminService.getCorporateReferences().subscribe((res)=>{
      if(res) {
        if (this.referenceList.length === 0) {
          if (res.body?.items) {
            const entities = res.body.items;
            entities.forEach(entity => {
              this.referenceList.push(
                {
                  label: entity.reference,
                  value: {
                    label: entity.reference,
                    value: entity.reference,
                  }
                }
              );
            });
          }
        }
        this.referenceList = this.removeDuplicates(this.referenceList);
        this.patchFieldParameters(this.form.get('customerReference'), { options: this.referenceList });
        this.patchValuesToDropdownField(this.form.get('customerReference'), this.referenceList);
      }
    });
  }

  removeDuplicates(array: any[]): any[] {
    return array.filter((item, index) => array.findIndex(obj => JSON.stringify(obj) === JSON.stringify(item)) === index);
  }

  onClickExEntity() {
    this.selectedEntities = [];
    const selectedOptions = this.form.get(FccGlobalConstant.EX_ENTITY).value; // Get all selected options
    if (selectedOptions instanceof Array) {
      selectedOptions?.forEach((option) => {
        if (option) {
          this.selectedEntities.push({
            label: option,
            value: option
          });
        }
      });
    } else {
      this.selectedEntities.push({
            label: selectedOptions,
            value: selectedOptions
          });
    }
    if (this.form.get(FccGlobalConstant.EX_ENTITY).value !== FccGlobalConstant.EMPTY_STRING) {
      const valObj = this.dropdownAPIService.getDropDownFilterValueObjForMultiple(this.selectedEntities, 
        FccGlobalConstant.EX_ENTITY, this.form);
      if (valObj) {
        const options = valObj.map((opt: any) => opt.value);
        this.form.get(FccGlobalConstant.EX_ENTITY).setValue(options);
        this.form.get(FccGlobalConstant.EX_ENTITY).updateValueAndValidity();
      }
    }
  }
  
  onClickExswiftCode() {
    this.adminService.validateSwiftCodeField(this.form, this.swifCodeRegex, this.prefix);
    this.onClickExcountry();
    this.onClickAccountNumber();
    this.swiftCodePatchFields(event);
    this.validateIBAN(this.accountNumberFields);
    this.checkAccountNumberUniqueness(this.accControl);
  }
  
  onKeyupExswiftCode() {
    this.onClickExswiftCode();
  }

  onFocusExswiftCode() {
    this.onClickExswiftCode();
  }

  onBlurExswiftCode() {
    this.validateIBAN(this.accountNumberFields);
    this.checkAccountNumberUniqueness(this.accControl);
  }

  checkAccountNumberUniqueness(accControl: any) {
    const modifyMode = this.tnxTypeCode === FccGlobalConstant.CODE_02 
    || (this.isModify != undefined && this.isModify === FccGlobalConstant.CODE_Y);

    if(!modifyMode && 
      (this.commonService.isnonEMptyString(accControl?.value) 
      && this.commonService.isnonEMptyString(this.form.get('exswiftCode')?.value))) {
      this.isAccountDuplicate(accControl);
    } else {
      if(accControl.errors?.DuplicateAccountNumber) {
        accControl.setErrors(null);
      }
    }
  }
  
  swiftCodePatchFields($event) {
    let swiftCode;
    let value = $event?.target?.value?.replace(' ', '');
    value = value?.split('/');
    if(value?.length && value?.length == 1) {
      swiftCode = value[0];
    }
    if(this.commonService.isnonEMptyString(this.form.get('exswiftCode')?.value)) {
      swiftCode = this.form.get('exswiftCode')?.value;
    }
    const listdefName = 'core/listdef/systemfeatures/swiftBanks';
    const filterValues = {
      bic: swiftCode,
      action: FccGlobalConstant.STATIC_DATA_ACTION,
      internal: "N"
    };
    if(swiftCode && swiftCode.length){
      this.listService.getTableData(listdefName, JSON.stringify(filterValues), '', false).subscribe((data) => {
        if(data && data.rowDetails && data.rowDetails.length) {
          const response = JSON.parse(data.rowDetails[0].index[25].value).fieldValuePassbackParameters;
          this.patchSwiftCodeAddresses(response);
        } else {
          this.adminService.isBicCodeAvailable(this.form, this.prefix, this.enableStructuredAddressCash);
        }
        this.form.updateValueAndValidity();
      });
    } else {
      this.form.get(`${this.prefix}swiftCode`).setErrors(null);
      this.clearAddressFields();
    }
  }

  setReadOnlyFields(): void {
    if (this.isReadOnlyEnabled) {
      const oldAddressFields = ['Name','FirstAddress', 'SecondAddress', 'ThirdAddress', 'country'];
      oldAddressFields.forEach(element => {
          const field = this.form.get(FccGlobalConstant.EXTERNAL_ACCOUNT_PRODCODE.concat(element));
         if (field) {
             field['params'][FccGlobalConstant.READONLY] = true;
             field['params'][FccGlobalConstant.DISABLED] = true;
             field['params'][FccGlobalConstant.REQUIRED] = false;
         }
      });
    }
  }

  clearAddressFields() {
    const oldAddressFields = ['Name','FirstAddress', 'SecondAddress', 'ThirdAddress', 'country'];
    oldAddressFields.forEach(element => {
    const field = this.form.get(this.prefix.concat(element));
    if (field) {
      field.setValue('');
      field.reset();
      field['params'][FccGlobalConstant.READONLY] = false;
      field['params'][FccGlobalConstant.DISABLED] = false;
      field.updateValueAndValidity();
    }
    });
  }

  fetchSwiftBankDetails() {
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
    obj[option] = 'swiftBanks';
    obj[subProductCode] = '';
    obj[buttons] = false;
    obj[savedList] = false;
    obj[headerDisplay] = false;
    obj[downloadIconEnabled] = false;
    this.resolverService.getSearchData(header, obj);
    this.searchLayoutService.searchLayoutDataSubject.subscribe((response) => {
      if(response && response !== null && response.responseData && response.responseData !== null) {
        this.patchSwiftCodeAddresses(response);
        this.onBlurExswiftCode();
      }
    });
  }

  patchSwiftCodeAddresses(resp: any) {
    const response = resp.responseData ? resp.responseData : resp;
    this.form.get(`${this.prefix}swiftCode`).patchValue(response[4].toUpperCase());
    this.adminService.validateSwiftCodeField(this.form, this.swifCodeRegex, this.prefix);
    if (this.form.get(`${this.prefix}swiftCode`).errors?.bicCodeNotFound) {
      this.form.get(`${this.prefix}swiftCode`).setErrors(null);
    }
    const invalidSwiftCode = this.form.get(`${this.prefix}swiftCode`).errors;
    if (!invalidSwiftCode) {
      this.form.get(`${this.prefix}Name`).patchValue(response[0]);
      this.form.get(`${this.prefix}country`)?.setValue(this.adminService.checkAndReturnIfDataAvailable(response[8]));
      this.adminService.patchDropdownValue(`${this.prefix}country`, this.form);
      this.form.get(`${this.prefix}FirstAddress`)?.patchValue(response[1]);
      this.form.get(`${this.prefix}SecondAddress`)?.patchValue(response[2]);
      this.form.get(`${this.prefix}ThirdAddress`)?.patchValue(response[3]);
      this.setReadOnlyFields();
    }
  }

  onClickExcountry() {
    this.patchFieldParameters(this.form.get('excountry'), {
      options: this.countryList,
    });
  }

  onClickCurrency() {
    this.patchFieldParameters(this.form.get(FccGlobalConstant.CURRENCY), {
      options: this.currencyList,
    });
  }

  onClickAccountFormat(event: any) {
    if (event?.value) {
      const accFormatValue = event?.value;
      this.form.get('accountFormat').setValue(accFormatValue);
      if (accFormatValue === FccGlobalConstant.N069_IBAN) {
        this.validateIBAN(this.accountNumberFields);
      } else {
        this.accountNumberFields.forEach(accountNumberField => {
          this.clearIBANValidationError(accountNumberField);
        });
      }
    }
    this.form.get('accountFormat').updateValueAndValidity();
  }

  onChangecurrency() {
    this.validateIBAN(this.accountNumberFields);
  }

  onKeyupCurrency() {
    this.onClickCurrency();
  }

  validateAccountNumberField(accountNumberField: any) {
    if(accountNumberField && this.commonService.isnonEMptyString(accountNumberField.value)){
      this.adminService.handleAlikeAccountNumbers(accountNumberField, this.form);
    }
  }

  onClickAccountNumber() {
    const accountNoControl = this.form.get('accountNumber');
    if (this.commonService.isnonEMptyString(accountNoControl.value)) {
      this.validateAccountNumberField(accountNoControl);
      this.validateIBAN(this.accountNumberFields);
      this.checkAccountNumberUniqueness(accountNoControl);
    } else {
      accountNoControl.setErrors(null);
      this.commonService.validateNonEmptyRequiredField(accountNoControl);
    }
  }

  onBlurAccountNumber() {
    this.onClickAccountNumber();
    this.onClickAlternateAccountNumber();
  }

  onKeyupAccountNumber(event: any) {
    this.onClickAccountNumber();
    this.onClickAlternateAccountNumber();
  }

  onClickAlternateAccountNumber() {
    const altAccountNoControl = this.form.get('alternateAccountNumber');
    if (this.commonService.isnonEMptyString(altAccountNoControl.value)) {
      this.validateAccountNumberField(altAccountNoControl);
      this.validateIBAN(this.accountNumberFields);
    } else {
      altAccountNoControl.setErrors(null);
    }
  }

  onBlurAlternateAccountNumber() {
    this.onClickAlternateAccountNumber();
    this.onClickAccountNumber();
  }

  onKeyupAlternateAccountNumber(event: any) {
    this.onClickAlternateAccountNumber();
    this.onClickAccountNumber();
  }

  onClickLookUpIcon() {
    this.onClickExcountry();
    this.fetchSwiftBankDetails();
  }

  onKeyuplookUpIcon(event: any) {
    const keycodeIs = event.which || event.keyCode;
    if (keycodeIs == FccGlobalConstant.LENGTH_13) {
      this.onClickLookUpIcon();
    }
  }

  ngOnDestroy() {
    if (this.mode === FccGlobalConstant.DRAFT_OPTION) {
      this.adminService.accountId = null;
    }
  }
}
