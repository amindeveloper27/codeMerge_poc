import { FccGlobalConstant } from '../../../common/core/fcc-global-constants';
import { Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { CommonService } from '../../../common/services/common.service';
import { FCCFormGroup } from './../../../base/model/fcc-control.model';
import { MultiBankService } from './../../../common/services/multi-bank.service';
import { FccGlobalConstantService } from '../../../common/core/fcc-global-constant.service';
import { AccountLookupService } from '../../../common/services/accounts-lookup.service';
import { BulkMappingService } from '../../../common/services/bulk-mapping.service';
import { DropDownAPIService } from './../../../common/services/dropdownAPI.service';
import { FccTaskService } from './../../../common/services/fcc-task.service';
import { HttpClient, HttpHeaders, HttpParams } from '@angular/common/http';
import moment from 'moment';
import { FccConstants } from '../../../common/core/fcc-constants';
import { Subject, Observable } from 'rxjs';
import { BulkUploadMappingService } from './../../../common/services/bulk-upload-mapping.service';
import { StructuredAddressService } from '../../common/services/structured-address.service';
import { CorporateDetails } from './../../../common/model/corporateDetails';
import { FtMT103ProductService } from './../fund transfer/ft/services/ft-mt103-product.service';
import { TransactionDetailService } from '../../../common/services/transactionDetail.service';
import { CurrencyConverterPipe } from '../../trade/lc/initiation/pipes/currency-converter.pipe';



@Injectable({
  providedIn: 'root'
})
export class CashCommonDataService {
  prevCurVal: any;
  emptyString = 'KEY_EMPTYSTRING';
  entityBankMap = new Map<string, any[]>();
  billpCurCode;
  dateFieldHasErrors: boolean = false;
  dateFieldWithErrors: any;
  billpPayeeName;
  public cashBulkCardData = new Subject();
  private readonly VALUE = 'value';
  mode: any;
  tnxTypeCode: any;
  option : any;
  params = FccGlobalConstant.PARAMS;

  address = 'Address';
  addressLine1 = 'line1';
  addressLine2 = 'line2';
  addressLine3 = 'line3';
  addressLine4 = 'line4';
  corporateDetails: CorporateDetails;
 
  constructor(protected translateService: TranslateService, protected http: HttpClient, protected commonService: CommonService,
    protected multiBankService: MultiBankService, protected fccGlobalConstantService: FccGlobalConstantService,
    protected accountLookupService: AccountLookupService, protected bulkMappingService: BulkMappingService,
    protected dropdownAPIService: DropDownAPIService,protected taskService: FccTaskService,
    protected bulkUploadMappingService : BulkUploadMappingService, protected structuredAddressService: StructuredAddressService,
    protected ftMT103ProductService : FtMT103ProductService,
   protected transactionDetailService: TransactionDetailService, protected currencyConverterPipe: CurrencyConverterPipe) { }

  public getStopChequeReasonParamData(response: any, bankName: string, language: string, elementId: any, product: string) {
    let stopChequeReasonList = [];
    const paramDetails = response.largeParamDetails;
    for (let i = 0; i < paramDetails.length; i++) {
      const keyDetails = paramDetails[i].largeParamKeyDetails;
      if (keyDetails.key_1 !== null) {
        if (keyDetails.key_1 !== '*' && keyDetails.key_2 === product && keyDetails.key_1 === bankName &&
          keyDetails.key_4 === language) {
          for (let j = 0; j < paramDetails[i].largeParamDataList.length; j++) {
            if (paramDetails[i].largeParamDataList[j].data_2 === FccGlobalConstant.CODE_Y) {
              if (stopChequeReasonList.length === FccGlobalConstant.ZERO) {
                stopChequeReasonList = [{ label: paramDetails[i].largeParamDataList[j].data_1,
                value: paramDetails[i].largeParamDataList[j].data_1 }];
              } else if (stopChequeReasonList.length > 0 && stopChequeReasonList[0].value !== '' ||
                          stopChequeReasonList[0].value !== null) {
                stopChequeReasonList.push({ label: paramDetails[i].largeParamDataList[j].data_1,
                value: paramDetails[i].largeParamDataList[j].data_1,
                id: elementId.concat('_').concat(paramDetails[i].largeParamDataList[j].data_1) });
              }
            }

          }
        } else if (keyDetails.key_1 === '*' && keyDetails.key_2 === product && keyDetails.key_4 === language) {
            for (let j = 0; j < paramDetails[i].largeParamDataList.length; j++) {
                if (stopChequeReasonList.length === FccGlobalConstant.ZERO) {
                  stopChequeReasonList = [{ label: paramDetails[i].largeParamDataList[j].data_1,
                  value: paramDetails[i].largeParamDataList[j].data_1 }];
                } else if (stopChequeReasonList.length > 0 && stopChequeReasonList[0].value !== '' ||
                            stopChequeReasonList[0].value !== null) {
                  stopChequeReasonList.push({ label: paramDetails[i].largeParamDataList[j].data_1,
                  value: paramDetails[i].largeParamDataList[j].data_1,
                  id: elementId.concat('_').concat(paramDetails[i].largeParamDataList[j].data_1) });
                }
            }
          }
      }
    }
    return stopChequeReasonList;
  }

  getDepositTypeList(paramDataList: any): any {
    return [...new Set(paramDataList.map(x => x.data_1))];
  }

  getTenorPeriodList(paramDataList: any, eventValue: any): any {
    const list = paramDataList.filter(value => (value.data_1 === eventValue)).map(a => a.data_4.concat(a.data_5));
    list.sort((a, b) => FccGlobalConstant.TENOR_PERIOD_ARR.indexOf(a) - FccGlobalConstant.TENOR_PERIOD_ARR.indexOf(b));
    return [...new Set(list)];
  }

  setReadOnlyBasedOnPAB(form: FCCFormGroup) {
    if (form.get('ftBeneActPab')?.value === FccGlobalConstant.CODE_Y) {
      form.get(FccGlobalConstant.TRANSFER_ACCOUNT_PAB_STATUS)?.setValue(FccGlobalConstant.YES);
      form.get(FccGlobalConstant.FT_BENE_NAME)[FccGlobalConstant.PARAMS]['shortDescription']
        = `${this.translateService.instant(FccGlobalConstant.FT_PAB_MESSAGE)}`;
    }
    if (this.commonService.getAccPAB || (form.get(FccGlobalConstant.TRANSFER_ACCOUNT_PAB_STATUS)?.value == FccGlobalConstant.YES)) {
      if (form.get(FccGlobalConstant.FT_BENE_ACC)?.[FccGlobalConstant.PARAMS]) {
        form.get(FccGlobalConstant.FT_BENE_ACC)[FccGlobalConstant.PARAMS][FccGlobalConstant.STYLECLASS] = 'readonly-input';
        form.get(FccGlobalConstant.FT_BENE_ACC)[FccGlobalConstant.PARAMS].readonly = true;
      }
      if (form.get(FccGlobalConstant.FT_BENE_CUR_CODE)?.[FccGlobalConstant.PARAMS]) {
        form.get(FccGlobalConstant.FT_BENE_CUR_CODE)[FccGlobalConstant.PARAMS].disabled = true;
        form.get(FccGlobalConstant.FT_BENE_CUR_CODE)[FccGlobalConstant.PARAMS].readonly = true;
      }
      if (form.get(FccGlobalConstant.FT_BENE_NAME)?.[FccGlobalConstant.PARAMS]) {
        form.get(FccGlobalConstant.FT_BENE_NAME)[FccGlobalConstant.PARAMS].readonly = true;
      }
    } else {
      if (form.get(FccGlobalConstant.FT_BENE_NAME)?.[FccGlobalConstant.PARAMS]) {
        form.get(FccGlobalConstant.FT_BENE_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.STYLECLASS] = '';
        form.get(FccGlobalConstant.FT_BENE_NAME)[FccGlobalConstant.PARAMS].readonly = false;
      }
      if (form.get(FccGlobalConstant.FT_BENE_ACC)?.[FccGlobalConstant.PARAMS]) {
        form.get(FccGlobalConstant.FT_BENE_ACC)[FccGlobalConstant.PARAMS][FccGlobalConstant.STYLECLASS] = '';
        form.get(FccGlobalConstant.FT_BENE_ACC)[FccGlobalConstant.PARAMS].readonly = false;
      }
      if (form.get(FccGlobalConstant.FT_BENE_CUR_CODE)?.[FccGlobalConstant.PARAMS]) {
        form.get(FccGlobalConstant.FT_BENE_CUR_CODE)[FccGlobalConstant.PARAMS].disabled = false;
        form.get(FccGlobalConstant.FT_BENE_CUR_CODE)[FccGlobalConstant.PARAMS].readonly = false;
      }
    }
  }

  getCurrencyList(paramDataList: any, eventValue: any, selectedDT: any): any {
    const tpNum = eventValue.substr(0, eventValue.length - 1);
    const tpCode = eventValue.substr(eventValue.length - 1);
    const curList = paramDataList?.filter(value => value.data_1 === selectedDT && value.data_4 === tpNum && value.data_5 === tpCode)
    .map(a => a.data_6);
    return [...new Set(curList)];
  }

  getMaturityInstList(paramDataList: any, selectedDT: any): any {
    const tds = 'TDS';
    let miList;
    if (this.commonService.isNonEmptyValue(selectedDT)) {
      miList = paramDataList?.filter(value => value.data_1 === selectedDT && value.data_2 === tds).map(a => a.data_3);
    }
    else {
      miList = paramDataList?.filter(value => value.data_2 === tds).map(a => a.data_3);
    }
    return [...new Set(miList)];
  }

  getMaturityCreditEnable(paramDataList: any, selectedDT: any, maturityInst: any): any {
    const tds = 'TDS';
    let maturityCreditEnable;
    if (this.commonService.isNonEmptyValue(selectedDT)) {
      maturityCreditEnable = paramDataList.filter(
          value => value.data_1 === selectedDT && value.data_2 === tds && value.data_3 === maturityInst).map(a => a.data_5);
    }
    return maturityCreditEnable;
  }

  resetAmount(form: FCCFormGroup, curControlName, amtControlName) {
    if (this.commonService.isEmptyValue(this.prevCurVal)) {
      this.prevCurVal = form.get(curControlName).value;
    } else if (this.prevCurVal?.label !== form.get(curControlName)?.value.label) {
      this.prevCurVal = form.get(curControlName).value;
      form.get(amtControlName).reset();
      form.get(amtControlName).markAsTouched();
      form.get(amtControlName).markAsDirty();
      this.commonService.resetOriginalAmountValue.next(amtControlName);
    }
  }

  handleSwiftBicCodeField(form, prefix) {
    const bicCode = form.get(`${prefix}swiftCode`).value;
    if(this.commonService.isNonEmptyValue(bicCode)){
    this.fetchBankDetailsByBicCode(bicCode)
    .subscribe(response => {
    if(response) {
    this.ftMT103ProductService.handleMT103BanksBySwiftCode(form, response, prefix);
    }
    });
    }
  }

  fetchBankDetailsByBicCode(bicCode){
     return this.commonService.getDetailsBySwiftCode(bicCode);
    }

  patchFieldParameters(control: any, params: object) {
    if (control == null || control === undefined) {
      return;
    }
    control.params = Object.assign(control.params, params);
    Object.keys(params).forEach(element => {
      if ('updateOptions' in control && element === 'options' ) {
        control.updateOptions();
      }
    });
  }

  loadBankList(form: FCCFormGroup, elementId: string, entityKey: string, disableBankDropdown = true,
    subProductCode?: string): FCCFormGroup {
    let elementValue = form.get(elementId)?.value;
    let bankDisplay = false;
    const subProdCode = subProductCode ?? FccGlobalConstant.FT_TPT;
    if (elementValue === null) {
      elementValue = FccGlobalConstant.EMPTY_STRING;
    }
    if (!elementValue.length) {
      let bankList = [];
      let entity = '';
      if(this.multiBankService.bankdetailsSub$){
        this.multiBankService.bankdetailsSub$.unsubscribe();
      }
      this.multiBankService.bankdetailsSub$ = this.multiBankService.getCustomerBankDetailsAPI(FccGlobalConstant.PRODUCT_FT,
        subProdCode, FccGlobalConstant.REQUEST_INTERNAL).subscribe((result) => {
        if(result?.items?.length > 0) {
          result.items.forEach((item) => {
            bankList = [];
            item.banks.forEach((bank) => {
              const bankDetails: {label: string, value: any} = {
                label: this.commonService.decodeHtml(bank.bankShortName),
                value: {
                  label: this.commonService.decodeHtml(bank.bankShortName),
                  value: this.commonService.decodeHtml(bank.bankName),
                  shortName: this.commonService.decodeHtml(bank.bankShortName)
                }
              };
              bankList.push(bankDetails);
              entity = item.entityShortName || FccGlobalConstant.EMPTY_STRING;
            });
            if (bankList?.length > 1) {
              bankDisplay = true;
            }
            this.entityBankMap.set(entity, bankList);
          });
          let banks;
          if(this.commonService.isEmptyValue(form.get(entityKey).value)) {
            banks = this.entityBankMap.get(form.get(entityKey)?.value);
          } else {
            banks = this.entityBankMap.get(form.get(entityKey)?.value?.shortName);
          }

          if (this.commonService.isEmptyValue(form.get(entityKey).value) && banks && banks.length === 0 ) {
            this.patchFieldParameters(form.get(elementId), { options: [] });
            if (form.get(entityKey)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED]) {
              form.get(elementId)[FccGlobalConstant.PARAMS][FccGlobalConstant.DISABLED] = disableBankDropdown;
            }
          } else if (banks && banks.length) {
            this.patchFieldParameters(form.get(elementId), { options: [...banks] });
          }

          if(banks?.length === 0){
            form.get(elementId)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
            form.get(elementId)[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = false;
            form.get(elementId).setErrors(null);
            form.get(elementId).clearValidators();
            form.updateValueAndValidity();
          } else if(banks?.length === 1){
            form.get(elementId)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
            form.get(elementId)[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = false;
            form.get(elementId).setValue(banks[0].value);
            form.get(elementId).setErrors(null);
            form.get(elementId).clearValidators();
            form.updateValueAndValidity();
          } else {
            if (bankDisplay) {
              form.get(elementId)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
              form.get(elementId)[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = true;
            } else {
              form.get(elementId)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
              form.get(elementId)[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = false;
            }
          }

          if (form.get(elementId) && form.get(elementId)[FccGlobalConstant.PARAMS]
            && form.get(elementId)[FccGlobalConstant.PARAMS][FccGlobalConstant.OPTIONS]
              && (form.get(elementId)[FccGlobalConstant.PARAMS][FccGlobalConstant.OPTIONS].length > 0)
                && form.get(elementId).value !== FccGlobalConstant.EMPTY_STRING) {
            const valObj = this.dropdownAPIService.getDropDownFilterValueObj(form.controls[elementId]['options'], elementId, form);
            if (valObj) {
              form.get(elementId).patchValue(valObj[`value`]);
            }
          }
          form.updateValueAndValidity();
        }
      });
      return form;
    }
  }

  loadEntity(form: FCCFormGroup, elementId: string, bankKey: string): FCCFormGroup {
    let elementValue = form.get(elementId).value;
    if (this.commonService.isEmptyValue(elementValue)) {
      elementValue = FccGlobalConstant.EMPTY_STRING;
    }
    if (!elementValue.length) {
      const entityDataArray = [];
      if (form.get(elementId)['options'].length === 0) {
        let productCode = this.commonService.getQueryParametersFromKey(
          FccGlobalConstant.PRODUCT
        );
        let subProductCode = this.commonService.getQueryParametersFromKey(
          FccGlobalConstant.SUB_PRODUCT_CODE
        );
        const category = this.commonService.getQueryParametersFromKey(
          FccGlobalConstant.CATEGORY
        );
        const operation = this.commonService.getQueryParametersFromKey(
          FccGlobalConstant.OPERATION
        );
        if(this.isAccountsScreen(operation)){
          productCode = '*';
          subProductCode = '';
        }
        if(category == FccGlobalConstant.CATEGORY_CASH && productCode === FccGlobalConstant.PRODUCT_BK) {
          this.commonService.getFormValues(this.fccGlobalConstantService.getStaticDataLimit(), this.fccGlobalConstantService.userEntities)
            .subscribe(result => {
            result.body.items.forEach(value => {
            const entity: { label: string; value: any } = {
              label: this.commonService.decodeHtml(value?.shortName),
              value: {
                label: this.commonService.decodeHtml(value?.shortName),
                name: this.commonService.decodeHtml(value?.name),
                shortName: this.commonService.decodeHtml(value?.shortName)
              }
            };
            entityDataArray.push(entity);
          });
          this.setEntityDropDown(form, entityDataArray, elementId);
        });
        } else {
          this.multiBankService.getCustomerBankDetailsAPI(productCode,
            subProductCode,
            FccGlobalConstant.REQUEST_INTERNAL).subscribe((result) => {
              result.items.forEach(value => {
                if(value?.entityShortName || value?.entityName) {
                  const entity: { label: string; value: any } = {
                    label: this.commonService.decodeHtml(value?.entityShortName),
                    value: {
                      label: this.commonService.decodeHtml(value?.entityShortName),
                      name: this.commonService.decodeHtml(value?.entityName),
                      shortName: this.commonService.decodeHtml(value?.entityShortName)
                    }
                  };
                  entityDataArray.push(entity);
                }
              });
              this.setEntityDropDown(form, entityDataArray, elementId);
            });
            this.taskService.notifySaveTransactionfromTask$.subscribe(
              taskObj => {
                if (taskObj && productCode !== FccGlobalConstant.PRODUCT_BK) {
                  form.get(elementId)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED]=true;
                  const entityVal = this.taskService.getTaskEntity()? this.taskService.getTaskEntity() :
                  this.taskService.getTnxResponseObj().entity;
                  if (typeof entityVal === 'object') {
                    form.get(elementId).setValue(entityVal);
                    form.get(FccGlobalConstant.FT_ENTITY_NAME).setValue(entityVal?.name);
                  }
                  form.get(elementId).updateValueAndValidity();
                }
              });
        }

      }
    }
    return form;
  }
  
   isAccountsScreen(operation: string): boolean {
    return operation === FccGlobalConstant.ACCOUNT_STATEMENT || operation === FccGlobalConstant.ACCOUNT_DETAILS;
  }

  setEntityDropDown(form, entityDataArray, elementId) {
    entityDataArray.sort((a, b) => {
      const x = a.label.toLowerCase();
      const y = b.label.toLowerCase();
      if (x < y) {
        return -1;
      }
      if (x > y) {
        return 1;
      }
      return 0;
    });
    this.patchFieldParameters(form.get(elementId), { options: entityDataArray });
    const valObj = this.dropdownAPIService.getDropDownFilterValueObj(entityDataArray, elementId, form);
if (valObj && valObj[this.VALUE] && !this.taskService.getTaskEntity())
{
form.get(elementId).patchValue(valObj[this.VALUE]);
this.multiBankService.setCurrentEntity(valObj[this.VALUE].name);
}

form.updateValueAndValidity();
    if(entityDataArray.length === 0){
      form.get(elementId)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED]=false;
      form.get(elementId)[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED]=false;
      form.get(elementId).setErrors(null);
      form.get(elementId).clearValidators();
      this.commonService.entitySelection.next(true);
      this.setApplicantAddressWithoutEntity(form);
    } else if(entityDataArray.length === 1){
      form.get(elementId)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED]=true;
      form.get(elementId).setValue(entityDataArray[0].value);
      this.setApplicantAddressWithEntity(entityDataArray[0],form);
      form.get(elementId)[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY]=true;
      form.get(elementId)[FccGlobalConstant.PARAMS][FccGlobalConstant.DISABLED] = true;
      if(elementId === FccGlobalConstant.BK_ENTITY){
        const category = this.commonService.getQueryParametersFromKey(
          FccGlobalConstant.CATEGORY
        );
        if(this.commonService.isnonEMptyString(category)){
          this.bulkMappingService.getDropdownValues(form,entityDataArray[0].value.shortName, category);
        }
      }
      if (form.get(FccGlobalConstant.FT_ENTITY_NAME)) {
        form.get(FccGlobalConstant.FT_ENTITY_NAME).setValue(entityDataArray[0]?.value?.name);
      }
      if(elementId === FccGlobalConstant.BU_ENTITY){
          this.bulkUploadMappingService.getDropdownValues(form,entityDataArray[0].value.shortName,this.commonService.bulkUploadFileFormat);
      }
      this.commonService.entitySelection.next(true);
    } else {
      form.get(elementId)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED]=true;
    }
  }
  setApplicantAddressWithoutEntity(form: any) {
    let entityAddressType;
    if (this.corporateDetails && this.corporateDetails !== null) {
      if (this.commonService.addressType && this.commonService.addressType === FccGlobalConstant.POSTAL_ADDRESS_PA) {
        entityAddressType = FccGlobalConstant.POSTAL_ADDRESS;
      } else {
        entityAddressType = FccGlobalConstant.SWIFT_ADDRESS;
      }
      if (this.corporateDetails[entityAddressType]) {
        if (this.structuredAddressService.enableStructuredAddress) {
          const selectedddressTypeCode = this.structuredAddressService
            .getAddressTypeCodeByConfig(this.commonService.addressType, false);
          if (selectedddressTypeCode === FccGlobalConstant.POSTAL_ADDRESS_PA) {
            entityAddressType = FccGlobalConstant.POSTAL_ADDRESS;
          }
          else if (selectedddressTypeCode === FccGlobalConstant.SWIFT_ADDRESS_SA) {
            entityAddressType = FccGlobalConstant.SWIFT_ADDRESS;
          }
          if (!this.structuredAddressService.isSNAFieldsHasValue(form, 'ftApplicant')) {
            this.structuredAddressService.updateStructureFieldAddress('ftApplicant',
              form, this.corporateDetails[entityAddressType], selectedddressTypeCode);
          }
        } else {
          if (!form.get(FccGlobalConstant.FT_APPLICANT_ADDRESS_1).value) {
            if (this.commonService.decodeHtml(this.corporateDetails[entityAddressType].line1) !== "undefined") {
              form.get(FccGlobalConstant.FT_APPLICANT_ADDRESS_1)
                .setValue(this.commonService.decodeHtml(this.corporateDetails[entityAddressType].line1));
            }
          }

          if (!form.get(FccGlobalConstant.FT_APPLICANT_ADDRESS_2).value) {
            if (this.commonService.decodeHtml(this.corporateDetails[entityAddressType].line2) !== "undefined") {
              form.get(FccGlobalConstant.FT_APPLICANT_ADDRESS_2)
                .setValue(this.commonService.decodeHtml(this.corporateDetails[entityAddressType].line2));
            }
          }
          if (!form.get(FccGlobalConstant.FT_APPLICANT_ADDRESS_3).value) {
            if (this.commonService.decodeHtml(this.corporateDetails[entityAddressType].line3) !== "undefined") {
              form.get(FccGlobalConstant.FT_APPLICANT_ADDRESS_3)
                .setValue(this.commonService.decodeHtml(this.corporateDetails[entityAddressType].line3));
            }
          }
        }
        form.get(FccGlobalConstant.FT_APPLICANT_COUNTRY).setValue(this.corporateDetails?.country);
        form.get('ftApplicantLEI').setValue(this.corporateDetails?.leiCode);
      }
    }
  }

  getTransferFromLookup(form, childContext = false, requestType?: any){
    let productCode;
    let subProductCode;
    if(!childContext){
       productCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT);
       subProductCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.SUB_PRODUCT_CODE);
    }else{
      productCode = this.commonService.getChildParametersFromKey(FccGlobalConstant.BULK_CHILD_PRODUCT_CODE);
      subProductCode = this.commonService.getChildParametersFromKey(FccGlobalConstant.BULK_CHILD_SUBPRODUCT_CODE);
    }
    const entityName = form.get(FccGlobalConstant.FT_ENTITY).value;
    const bankName = form.get(FccGlobalConstant.FT_BANK).value;
    this.accountLookupService.fetchAccountDetails(form, productCode, subProductCode, entityName,
      bankName,FccGlobalConstant.USER_ACCOUNT, childContext, requestType);
  }
  patchFieldValueAndParameters(control: any, value: any, params: any) {
    control.patchValue(value);
    control.updateValueAndValidity();
    this.patchFieldParameters(control, params);
  }

  updateCurrency(form) {
    const curList = [FccGlobalConstant.FT_TRANSFER_FROM_ACT_CURRENCY, FccGlobalConstant.FT_BENE_CUR_CODE];
    const valList = [];
    const options = form.get(FccGlobalConstant.FT_CURRCODE)[FccGlobalConstant.PARAMS][FccGlobalConstant.OPTIONS];
    curList.forEach((val) => {
      const curVal = form.get(val)?.value;
      if (this.commonService.isnonEMptyString(curVal) && typeof(curVal) !== 'object') {
        valList.push(curVal);
      } else if (this.commonService.isnonEMptyString(curVal) && typeof(curVal) === 'object'){
        valList.push(curVal.label);
      }
    });
    const filteredValue = options.filter((o) => valList.indexOf(o.label) > -1);
    this.patchFieldParameters(form.get(FccGlobalConstant.FT_CURRCODE), { options: filteredValue });
    if (filteredValue.length === 1) {
      form.get(FccGlobalConstant.FT_CURRCODE).setValue(filteredValue[0].value);
    }
    form.updateValueAndValidity();
    return form;
  }
  getBulkTransferFromLookup(form, entity, bank, subProductCode){
    const productCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT);
    const entityName = form.get(entity).value;
    const bankName = form.get(bank).value;
    this.accountLookupService.fetchAccountDetails(form, productCode, subProductCode, entityName,
      bankName,FccGlobalConstant.USER_ACCOUNT,false, FccGlobalConstant.BK_TRANSFER_FROM);
  }

  getTranserToLookup(form, childContext = false, option?: any){
    let productCode;
    let subProductCode;
    if(!childContext){
       productCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT);
       subProductCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.SUB_PRODUCT_CODE);
    }else{
      productCode = this.commonService.getChildParametersFromKey(FccGlobalConstant.BULK_CHILD_PRODUCT_CODE);
      subProductCode = this.commonService.getChildParametersFromKey(FccGlobalConstant.BULK_CHILD_SUBPRODUCT_CODE);
    }
    const entityName = form.get(FccGlobalConstant.FT_ENTITY).value;
    const bankName = form.get(FccGlobalConstant.FT_BANK).value;
    this.accountLookupService.fetchBeneficiaryDetails(form, productCode, subProductCode,
      entityName, bankName, FccGlobalConstant.BENEACCOUNTS, childContext, option);
  }

  bankBranchLookup(form , childContext = false) {
    let prodCode;
    let subProdCode;
    if(!childContext){
      prodCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT);
      subProdCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.SUB_PRODUCT_CODE);
    }else{
      prodCode = this.commonService.getChildParametersFromKey(FccGlobalConstant.BULK_CHILD_PRODUCT_CODE);
      subProdCode = this.commonService.getChildParametersFromKey(FccGlobalConstant.BULK_CHILD_SUBPRODUCT_CODE);
    }
    const category = this.commonService.getQueryParametersFromKey(FccGlobalConstant.CATEGORY);
    this.accountLookupService.fetchBranchBankCode(form, prodCode, subProdCode,category);
  }

  swiftBanksLookup(form, prefix) {
    this.accountLookupService.fetchSwiftBankDetails(form, prefix);
  }

  setDateFieldAutofwdError(form) {
    const dateFieldControl = form.get(this.dateFieldWithErrors);
    if(dateFieldControl?.value && this.dateFieldHasErrors){
      dateFieldControl.setErrors({ businessCutOffError:true });
      dateFieldControl.markAsTouched();
      dateFieldControl.markAsDirty();
    }
  }

  resetErrorsOnValueChange(form, field): void {
    const ftTransferDateControl = form.get(field)?.value;
    if (ftTransferDateControl) {
      this.dateFieldHasErrors = false;
      if( ftTransferDateControl.errors && ftTransferDateControl.errors.businessCutOffError){
        ftTransferDateControl.valueChanges.subscribe(() => {
          ftTransferDateControl.setErrors(null);
        });
      }
    }
  }

  checkAmountValidation(issuingBank, currency, accountId){
      const headers = new HttpHeaders({ 'Content-Type': FccGlobalConstant.APP_JSON });
      const reqURl =
       `${this.fccGlobalConstantService.pabAmountValidationUrl}`;
      const params = new HttpParams({
        fromObject: {
          issuingBank,
          currency,
          accountId
        }
      });
      return this.http.get<any>(
        reqURl,
        { headers, params }
      );
    }


  getHolidayCutoff( currency?: string, amount?: string,productCode?: string, subProductCode?: string, bankShortName?: string,
     timezone?: string){
      const headers = new HttpHeaders({ 'Content-Type': FccGlobalConstant.APP_JSON, 'cache-post-read-request': 'true' });
    const reqURl = `${this.fccGlobalConstantService.holidayCutOffs}`;
    const holidayAndCutoffPayload = {
      issueDate: timezone ? moment().locale('en').tz(timezone).format('YYYY-MM-DD') : moment(new Date()).locale('en').format('YYYY-MM-DD'),
      amount,
      currency,
      productCode,
      subProductCode,
      isHolidayCutoffValid: true,
      bankShortName: bankShortName || ''
    };

    return this.http.post<any>(reqURl, holidayAndCutoffPayload, { headers } );
  }

  resetFieldValue(form, field){
    form.get(field).setValue(null);
  }

  calculateCharacterCount(form, field, count){
    if(form.get(field) && form.get(field).value){
      form.get(field)[FccGlobalConstant.PARAMS]['enteredCharCount'] = count;
    }
  }

  partition(array, filter) {
    const BULKFILE = [], FTFILE = [];
    array.forEach((e, idx, arr) => (filter(e, idx, arr) ? BULKFILE : FTFILE).push(e));
    return [BULKFILE, FTFILE];
  }

  nonMandatoryFields(array) {
    return array.filter(e => (e.mandatory == "N"));
  }

  mandatoryFields(array) {
    return array.filter(e => (e.mandatory == "Y"));
  }

  getLocalization(items) {
    items.forEach((item) => {
      item.displayKey = this.translateService.instant(item.localizationKey);
    });
    return items;
  }

  setDataForCoulumn(type, form, item, field) {
    const uploadData = new Map();
    item.headerFields = item.headerFields.sort((a,b) => a.order - b.order);
    item.transactionFields = item.transactionFields.sort((a,b) => a.order - b.order);
    item.localisedHeaderFields = this.getLocalization(item.headerFields);
    item.localisedTransactionFields = this.getLocalization(item.transactionFields);
    if(type == 'Single') {
      const headerNonMandatoryFields = this.nonMandatoryFields(item.headerFields);
      const transactionNonMandatoryFields = this.nonMandatoryFields(item.transactionFields);
      const headerMandatoryFields = this.mandatoryFields(item.headerFields);
      const transactionMandatoryFields = this.mandatoryFields(item.transactionFields);

      uploadData.set('leftSectionBulkHeader',headerNonMandatoryFields);
      uploadData.set('leftSectionTransactionHeader',transactionNonMandatoryFields);
      uploadData.set('rightSectionBulkHeader',headerMandatoryFields);
      uploadData.set('rightSectionTransactionHeader',transactionMandatoryFields);

    } else {
      const transactionNonMandatoryFields = this.nonMandatoryFields(item.transactionFields);
      const transactionMandatoryFields = this.mandatoryFields(item.transactionFields);
      uploadData.set('leftSectionTransactionHeader',transactionNonMandatoryFields);
      uploadData.set('rightSectionTransactionHeader',transactionMandatoryFields);
    }

    form.get(field)[FccConstants.PARAMS][FccConstants.DATA] = uploadData;
    form.get(field)[FccConstants.PARAMS][FccGlobalConstant.RENDERED] = true;
    form.updateValueAndValidity();
  }

  setBillPCurCode(curCode) {
    this.billpCurCode = curCode;
  }

  getBillPCurCode() {
    return this.billpCurCode;
  }

  setBillPPayeeName(payeeName) {
    this.billpPayeeName = payeeName;
  }

  getBillPPayeeName() {
    return this.billpPayeeName;
  }

  getCustomerPayeeDetails(payeeId: any){
    const headers = new HttpHeaders({ 'Content-Type': FccGlobalConstant.APP_JSON });
    let reqURl = `${this.fccGlobalConstantService.customerPayeeDetailsUrl}?`;
    if(this.commonService.isnonEMptyString(payeeId)){
      reqURl = reqURl + `customerPayeeId=${payeeId}`;
    }
    return this.http.get<any>(reqURl, { headers } );
  }

  getMasterPayeeDetails(payeeId: any) {
    const headers = new HttpHeaders({ 'Content-Type': FccGlobalConstant.APP_JSON });
    let reqURl = `${this.fccGlobalConstantService.masterPayeeDetailsUrl}?`;
    if (this.commonService.isnonEMptyString(payeeId)) {
      reqURl = reqURl + `masterPayeeId=${payeeId}`;
      return this.http.get<any>(reqURl, { headers });
    }
  }

  getMasterPayeeDetailsByCategory(payeeCategory: any) {
    const headers = new HttpHeaders({ 'Content-Type': FccGlobalConstant.APP_JSON });
    let reqURl = `${this.fccGlobalConstantService.masterPayeeDetailsByCategoryUrl}?`;
    if (this.commonService.isnonEMptyString(payeeCategory)) {
      reqURl = reqURl + `payeeCategory=${payeeCategory}`;
    }
    return this.http.get<any>(reqURl, { headers });
  }

  setApplicantAddressWithEntity(entity1: any, form: any) {
    const address = this.multiBankService.getAddress(entity1.value.shortName);
    if (this.commonService.isNonEmptyValue(address)) {
      if (this.structuredAddressService.enableStructuredAddress) {
      this.structuredAddressService.updateStructureFieldAddress(
        "ftApplicant",
        form,
        address[this.address],
        this.structuredAddressService.getAddressTypeCodeByConfig(address[FccGlobalConstant.ADDRESS_TYPE], true)
      );
      } else {
      const addressFields = [
        FccGlobalConstant.FT_APPLICANT_ADDRESS_1,
        FccGlobalConstant.FT_APPLICANT_ADDRESS_2,
        FccGlobalConstant.FT_APPLICANT_ADDRESS_3,
        FccGlobalConstant.FT_APPLICANT_ADDRESS_4
      ];
      addressFields.forEach((field, index) => {
        if (this.commonService.isNonEmptyValue(form.get(field))) {
        this.patchFieldValueAndParameters(form.get(field), address[this.address][`line${index + 1}`], {});
        }
      });
      }
      if (this.commonService.isNonEmptyValue(form.get(FccGlobalConstant.FT_APPLICANT_COUNTRY))) {
      this.patchFieldValueAndParameters(form.get(FccGlobalConstant.FT_APPLICANT_COUNTRY), address[this.address]['country'], {});
      }
    }
  } 

  editModeDataPopulate(form: FCCFormGroup, showRemoveActionForDraftMode: any, childProductMode: boolean) {
    this.mode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.MODE);
    this.tnxTypeCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.TNX_TYPE_CODE);
    this.option=this.commonService.getQueryParametersFromKey(FccGlobalConstant.OPTION);
    if (this.mode === FccGlobalConstant.DRAFT_OPTION && this.tnxTypeCode === FccGlobalConstant.N002_NEW && 
      this.option != FccGlobalConstant.TEMPLATE && !childProductMode) {
 
      if (this.commonService.isnonEMptyString(form.get(FccGlobalConstant.FETCH_REF_VALUE)?.value)) {
        const parentRefID = form.get(FccGlobalConstant.PARENT_REF)?.value;
        form.get(FccGlobalConstant.CREATE_FROM)[this.params][FccGlobalConstant.RENDERED] = false;
        form.get(FccGlobalConstant.CREATE_FROM_OPTIONS)[this.params][FccGlobalConstant.RENDERED] = false;
        form.get(FccGlobalConstant.REFERENCE_SELECTED)[this.params][FccGlobalConstant.RENDERED] = true;
        form.get(FccGlobalConstant.FETCH_REF_VALUE)[this.params][FccGlobalConstant.RENDERED] = true;
        form.get(FccGlobalConstant.REMOVE_LABEL)[this.params][FccGlobalConstant.RENDERED] = false;
        if (this.commonService.isnonEMptyString(parentRefID)) {
          form.get(FccGlobalConstant.PARENT_REF).patchValue(parentRefID);
          form.get(FccGlobalConstant.FETCH_REF_VALUE).patchValue(parentRefID);
        }
        if ( (!this.commonService.getIsReturnedTnx()) && showRemoveActionForDraftMode ) {
          form.get(FccGlobalConstant.REMOVE_LABEL)[this.params][FccGlobalConstant.RENDERED] = true;
        }
        this.patchFieldParameters(form.get(FccGlobalConstant.FETCH_REF_VALUE), { readonly: true });
      }
      if (this.commonService.isnonEMptyString(form.get(FccGlobalConstant.FETCHED_TEMPLATE)?.value)) {
        form.get(FccGlobalConstant.CREATE_FROM)[this.params][FccGlobalConstant.RENDERED] = false;
        form.get(FccGlobalConstant.CREATE_FROM_OPTIONS)[this.params][FccGlobalConstant.RENDERED] = false;
        form.get(FccGlobalConstant.TEMPLATE_SELECTION)[this.params][FccGlobalConstant.RENDERED] = true;
        form.get(FccGlobalConstant.FETCHED_TEMPLATE)[this.params][FccGlobalConstant.RENDERED] = true;
        if ( (!this.commonService.getIsReturnedTnx()) && showRemoveActionForDraftMode ) {
          form.get(FccGlobalConstant.REMOVE_LABEL_TEMPLATE)[this.params][FccGlobalConstant.RENDERED] = true;
        }
        this.patchFieldParameters(form.get(FccGlobalConstant.FETCHED_TEMPLATE), { readonly: true });
      }
    }
  }

  /**
 * Checks if the subProductCodeType does not start with specific prefixes.
 * 
 * @param subProductCodeType - The value of the subProductCodeType field.
 * @returns {boolean} - Returns true if the subProductCodeType does not start with the specified prefixes.
 */
isBulkUploadSubProd(subProductCodeType: string): boolean {
  return subProductCodeType && FccGlobalConstant.BULK_UPLOAD_PREFIX_LIST.some(prefix => subProductCodeType.startsWith(prefix));
}

  /**
   * Sets a hyperlink to a specified control in the form.
   *
   * @param form - The form object containing the control.
   * @param field - The field name of the control to which the hyperlink will be set.
   * @param url - The URL to be set as the hyperlink.
   */
  setHyperlinkToControl(form, field, url) {
    if(this.commonService.isnonEMptyString(url)){
      form.get(field)[this.params][FccGlobalConstant.HYPERLINK_DATA][FccGlobalConstant.SHOW_LINK] = true;
      form.get(field)[this.params][FccGlobalConstant.HYPERLINK_DATA][FccGlobalConstant.LINK_PARAM] = url;
      form.get(field).markAsTouched();
      form.get(field).updateValueAndValidity();
    }

  }

  /**
   * Handles the logic for validating and processing the "Amount to Utilise" field in a form.
   *
   * @param form - The form group containing the fields to be validated and updated.
   * @param event - The event triggered by the user interaction, typically a change or input event.
   * @param currencyDecimalplacesZero - The number of decimal places allowed for currencies with zero decimal places.
   * @param currencyDecimalplacesThree - The number of decimal places allowed for currencies with three decimal places.
   * @param currencyField - The field name of the currency field in the form.
   */
  handleAmountToUtilise(form: FCCFormGroup, event: any, currencyDecimalplacesZero: any,
    currencyDecimalplacesThree: any, currencyField?: string) {
    let currCode = null;
    const curField = currencyField ?? FccGlobalConstant.FT_CURRCODE;
    if (this.commonService.isnonEMptyString(form.get(curField).value.label)) {
      currCode = form.get(curField).value.label;
    }
    if (!this.commonService.isValidAmountValue(form, event.target.id, 
      form.get(event.target.id).value, currCode, currencyDecimalplacesZero, 
      currencyDecimalplacesThree)) {
      return;
    }
    this.commonService.onChangeAmountToUtilise.next(event.target.id);
    const amt = form.get(event.target.id).value;
    if (this.commonService.isnonEMptyString(amt)) {
      form.get(event.target.id).setValue(this.currencyConverterPipe.transform(amt, currCode));
    }
    form.updateValueAndValidity();
  }

  /**
   * Handles the validation of a contract number field in a form.
   * This method checks if the value of the contract number field matches
   * an alphanumeric pattern defined by `FccGlobalConstant.ALPA_NUM_REGEX`.
   * 
   * @param form - The form group containing the contract number field.
   * @param event - The event triggered by the user interaction, containing
   *                the target field's ID.
   */
  handleContractNumber(form: FCCFormGroup, event: any) {
    const contractNumberField = form.get(event.target.id);
    if (contractNumberField) {
      const alphaNumericRegex = new RegExp(FccGlobalConstant.ALPA_NUM_REGEX);
      if (!alphaNumericRegex.test(contractNumberField.value)) {
        contractNumberField.setErrors({ alphaNumericError: true });
        contractNumberField.markAsDirty();
        contractNumberField.markAsTouched();
      } else {
        contractNumberField.setErrors(null);
      }
      form.updateValueAndValidity();
    }
  }
  /**
     * Fetches and processes failed or successful records based on the provided status.
     * 
     * @param status - A string indicating the status of the records to fetch. 
     *                 It can be either `FccGlobalConstant.STATUS_SUCCESS` for successful records 
     *                 or another status for error records.
     * 
     * This function retrieves bulk file upload details using the `transactionDetailService` 
     * and processes the response to format the data for display. Depending on the status:
     * 
     * - If the status is `FccGlobalConstant.STATUS_SUCCESS`, it processes the successful records 
     *   and sets the columns and data for display using `commonService`.
     * - If the status indicates errors, it processes the error records and sets the corresponding 
     *   columns and data for display.
     * 
     * The function handles both single and multiple records in the response and ensures the data 
     * is formatted with appropriate classes for display.
     */
    fetchFailedRecords(status:string, referenceId:string, tnxId: string) {
      this.transactionDetailService.getFileUploadBulkDetails(referenceId, tnxId, status).subscribe((response) => {
        if (response && response.body) {
          if (status === FccGlobalConstant.STATUS_SUCCESS) {
            const records = response.body?.bkftrecords?.bkftrecord;
            const columns = [
              { col: 'line_number', class: FccGlobalConstant.ERROR_FIELD_CLASS_1 },
              { col: 'FT_REFERENCEID', class: FccGlobalConstant.ERROR_FIELD_CLASS_1 },
              { col: 'bulkRefId', class: FccGlobalConstant.ERROR_FIELD_CLASS_2 }
            ];
            if (records?.length > 1) {
              const recordsTemp = records.map(rec =>({
                line_number: { value: rec.line_number, class: 'column-1' },
                FT_REFERENCEID: { value: rec.ftref, class: 'column-1' },
                bulkRefId: { value: rec.bkref, class: 'column-2' }
              }));
              this.commonService.setColumns(columns);
              this.commonService.setData(recordsTemp);
            } else {
              const singleRecord = {
              line_number: { value: records.line_number, class: 'column-1' },
              FT_REFERENCEID: { value: records.ftref, class: 'column-1' },
              bulkRefId: { value: records.bkref, class: 'column-2' }
            };
              this.commonService.setColumns(columns);
              this.commonService.setData([singleRecord]);
            }
          } else {
              const columns = [
              { col: 'line_number', class: FccGlobalConstant.ERROR_FIELD_CLASS_1 },
              { col: 'column_number', class: FccGlobalConstant.ERROR_FIELD_CLASS_1 },
              { col: 'error_value', class: FccGlobalConstant.ERROR_FIELD_CLASS_2 }
              ];
              this.commonService.setColumns(columns);
  
              const errorRecords = Array.isArray(response.body?.error_log?.errors?.error)
              ? response.body.error_log.errors.error
              : [response.body?.error_log?.errors?.error];
  
              const data = errorRecords.map(rec => ({
              line_number: { value: rec.line_number, class: 'column-1' },
              column_number: { value: rec.column_number, class: 'column-1' },
              error_value: { value: rec.error_value, class: 'column-2' }
              }));
            this.commonService.setData(data);
          }
        }
      });
    }

    public getBaseCurrency( toCurrency: string): Observable<any> {
      const headers = new HttpHeaders({ contentType: FccGlobalConstant.APP_JSON });
      const requestPayload = {
        currency: toCurrency
      };
      return this.http.post<any>(this.fccGlobalConstantService.getAvailableAmount, requestPayload, { headers });
    }

    validateAmountField(form, currencyDecimalplacesZero, currencyDecimalplacesThree) {
      const amt = form.get(FccGlobalConstant.AMOUNT_FIELD);
      const curCode = form.get(FccGlobalConstant.CURRENCY);
      if (form && this.commonService.isnonEMptyString(amt?.value)) {
        const currencyValue = curCode.value;
        const iso = currencyValue && currencyValue.currencyCode ? currencyValue.currencyCode : null;
        if (!this.commonService.isValidAmountValue(form, FccGlobalConstant.AMOUNT_FIELD, amt.value,
          iso, currencyDecimalplacesZero,currencyDecimalplacesThree)) {
            amt.markAsTouched();
            amt.markAsDirty();
          }
          curCode.setErrors(amt.errors ? amt.errors : null);
          form.updateValueAndValidity();
      }
    }
  
}
