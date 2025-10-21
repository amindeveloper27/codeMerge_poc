import { Injectable } from '@angular/core';
import { CommonService } from '../../../../../common/services/common.service';
import { TranslateService } from '@ngx-translate/core';
import { ProductStateService } from '../../../../trade/lc/common/services/product-state.service';
import { ProductMappingService } from '../../../../../common/services/productMapping.service';
import { TransactionDetailService } from '../../../../../common/services/transactionDetail.service';
import { LeftSectionService } from '../../../../common/services/leftSection.service';
import { FccGlobalConstant } from '../../../../../common/core/fcc-global-constants';
import { DropDownAPIService } from '../../../../../common/services/dropdownAPI.service';
import { FccTaskService } from '../../../../../common/services/fcc-task.service';
import { BulkMappingService } from '../../../../../common/services/bulk-mapping.service';
import { Subject } from 'rxjs';
import { CashCommonDataService } from '../../../services/cash-common-data.service';
import { FccConstants } from '../../../../../common/core/fcc-constants';
import { FormModelService } from '../../../../../common/services/form-model.service';
import { FtMT103ProductService } from './ft-mt103-product.service';
import { StructuredAddressService } from '../../../../common/services/structured-address.service';
import { FCCFormGroup } from '../../../../../base/model/fcc-control.model';
import { CurrencyConverterPipe } from './../../../../trade/lc/initiation/pipes/currency-converter.pipe';
import { Validators } from '@angular/forms';
import { RecurringTransferService } from './recurring-transfer.service';

@Injectable({
  providedIn: 'root'
})
export class FTCommonService {

  notifyAfterValuesFetched = new Subject<string>();

  commonFxFields = ["exchangeRate","exchangeRateEquiCurrency","exchangeRateEquiAmount","toleranceRate","toleranceRateEquiCurrency",
                    "toleranceRateEquiAmount","totalAmountToUtiliseCurrency","contractNumber1","amountToUtilise1","totalAmountToUtilise"];
  dataArray: any[];
  deliveryRes: any;
  bankName: any;
  collectorNameMaxLength: any;
  collectorIdMaxLength: any;

  constructor(protected commonService: CommonService,protected transactionDetailService: TransactionDetailService,
    protected leftSectionService: LeftSectionService, protected translateService: TranslateService,
    protected dropdownAPIService: DropDownAPIService, protected taskService: FccTaskService,
    protected stateService: ProductStateService, protected productMappingService: ProductMappingService,
    protected cashCommonDataService: CashCommonDataService, protected formModelService: FormModelService,
    protected ftMT103ProductService: FtMT103ProductService, protected currencyConverterPipe: CurrencyConverterPipe,
    protected bulkMappingService: BulkMappingService, protected recurringService: RecurringTransferService,
    protected structuredAddressService: StructuredAddressService,) { }

    mapFormValues(params, eventId, response, form) {
        const mode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.MODE);
        this.stateService.populateAllEmptySectionsInState(FccGlobalConstant.PRODUCT_FT);
        const category = FccGlobalConstant.CATEGORY_CASH;
        this.productMappingService.getApiModel(params.productCode, params.subProductCode,undefined,undefined,undefined,undefined,category
          ).subscribe(apiMappingModel => {
          this.transactionDetailService.fetchTransactionDetails(eventId, params.prodCode, params.isTemplate, params.subProductCode)
          .subscribe(responseData => {
          const responseObj = responseData.body;
          const setStateForProduct = {
            responseObject: responseObj,
            apiModel: apiMappingModel,
            isMaster: false,
            fieldsList: params.fieldsArray,
            sectionsList: []
          };
          let eventType = '';
          this.commonService.productState.next(setStateForProduct);
          form = this.stateService.getSectionData(params.sectionName);
          const tnxRemarksControl = document.getElementById(FccGlobalConstant.FT_TRNSACTION_REMARKS);
          if (tnxRemarksControl) {
            tnxRemarksControl.focus();
            tnxRemarksControl.blur();
            window.scroll(0, 0);
          }
          this.patchDropdownValues(form);
          // Code to bind input values on selection of existing transaction
          Object.keys(form.controls).forEach((el) => {
            this.setFormValue(el, form);
            if (this.commonService.isPIProduct(params.subProductCode) && el === 'ftdeliveryModeOptions') {
              this.configureDeliveryMode(form);
            }
          });

          this.taskService.notifyTaskAfterSaveTnx$.next(false);
          if (params.value == 'ftCopyFrom') {
            form.get(FccGlobalConstant.CREATE_FROM)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
            form.get('createFromOptions')[FccGlobalConstant.PARAMS]['rendered'] = false;
            form.get('referenceSelected')[FccGlobalConstant.PARAMS]['rendered'] = true;
            form.get('fetchedRefValue')[FccGlobalConstant.PARAMS]['rendered'] = true;
            form.get('removeLabel')[FccGlobalConstant.PARAMS]['rendered'] = true;
            form.get('fetchedRefValue').patchValue(response.responseData.REF_ID);
            form.get(FccGlobalConstant.PARENT_REF).patchValue(response.responseData.REF_ID);
            eventType = FccGlobalConstant.COPY_FROM;
            form.get('attachmentDetailsButton')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
          } else {
            form.get('templateSelection')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
            form.get('fetchedTemplate')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
            form.get('removeLabelTemplate')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
            const element = document.createElement('div');
            element.innerHTML = eventId;
            eventId = element.textContent;
            form.get('fetchedTemplate').patchValue(eventId);
            this.patchFieldParameters(form.get('fetchedTemplate'), { readonly: true });
            form.get(FccGlobalConstant.CREATE_FROM)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
            form.get('createFromOptions')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
            form.get('createFromOptions').setValue('');
            this.resetRenderOnlyFields(form,this.commonFxFields,true);
            eventType = FccGlobalConstant.TEMPLATE;
            form.get('attachmentDetailsButton')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
          }
          // if (form.get(FccGlobalConstant.FT_BENE_CUR_CODE) &&
          // this.commonService.isEmptyValue(form.get(FccGlobalConstant.FT_BENE_CUR_CODE).value)) {
          //   form.get(FccGlobalConstant.FT_BENE_CUR_CODE).setValue(form.get(FccGlobalConstant.FT_TRANSFER_TO).value.substring(0,3));
          // }
          if (form.get(FccGlobalConstant.FT_BENE_CUR_CODE) &&
          this.commonService.isEmptyValue(form.get(FccGlobalConstant.FT_BENE_CUR_CODE).value) &&
                form.get(FccGlobalConstant.FT_TRANSFER_TO) &&
                    form.get(FccGlobalConstant.FT_TRANSFER_TO).value) {
                    form.get(FccGlobalConstant.FT_BENE_CUR_CODE).setValue(
                        form.get(FccGlobalConstant.FT_TRANSFER_TO).value.substring(0, 3));
          }
          if(form.get(FccGlobalConstant.FT_CURRCODE) &&
            form.get(FccGlobalConstant.FT_CURRCODE)[FccConstants.PARAMS][FccGlobalConstant.OPTIONS_RESTRICTION_REQUIRED] === true){
            form = this.cashCommonDataService.updateCurrency(form);
          }
          const emails = form.get('ftEmailAddressTextDummy')?.value;
          if(emails && form.get('ftNotifyBeneficiaryToggle')?.value === 'Y') {
            const opts = [];
            emails.split(';').forEach((val) => {
              opts.push({
                label: val,
                value: val,
                disabled: false,
                icon: undefined
              });
            });
            form.get('ftEmailAddressChips')[FccConstants.PARAMS][FccGlobalConstant.RENDERED] = true;
            this.patchFieldParameters(form.get('ftEmailAddressChips'), { options: opts });
          }
          this.leftSectionService.reEvaluateProgressBar.next(true);
          if(this.commonService.isnonEMptyString(form.get('ftBeneWarning')?.value)){
            form.get('ftBeneWarning')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
            form.get('ftBeneWarning')[FccGlobalConstant.PARAMS]['message'] =
            this.translateService.instant(FccGlobalConstant.BENE_WARNING);
            if(mode === 'INITIATE' || mode === 'DRAFT'){
              form.get('ftBeneficiaryName').setValue(null);
              form.get(FccGlobalConstant.FT_BENE_NAME)['params']['shortDescription'] = null;
              form.get('ftBeneficiaryAccount').setValue(null);
              form.get('ftBeneficiaryCurCode').setValue(null);
              form.get('ftBeneficiaryCurCode').markAsUntouched();
            }
          }
          this.checkAndToggleFormControls(form);
          form.updateValueAndValidity();
          this.notifyAfterValuesFetched.next(eventType);
          });
        });
      }

      configureDeliveryMode(form: FCCFormGroup){
        if (form.get(FccConstants.FT_DELIVERY_MODE_OPTIONS)?.value){
          form.get(FccConstants.FT_DELIVERY_MODE_OPTIONS).setValue(form.get(FccConstants.FT_DELIVERY_MODE_OPTIONS).value);
          form.get(FccConstants.FT_DELIVERYMODE).setValue(form.get(FccConstants.FT_DELIVERY_MODE_OPTIONS).value);
        }
        if (form.get(FccConstants.FT_DELIVERY_MODE_OPTIONS).value === FccGlobalConstant.CODE_08) {
          form.get(FccConstants.BANK_BRANCH_CODE_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
          form.get(FccConstants.FT_COLLECTORS_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
          form.get(FccConstants.FT_BRANCH_CODE_ICONS)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
          form.get(FccConstants.FT_COLLECTORS_IDENTFICATION)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
          form.get(FccConstants.BANK_BRANCH_CODE_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = true;
          form.get(FccConstants.FT_COLLECTORS_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = true;
          form.get(FccConstants.FT_BRANCH_CODE_ICONS)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
          form.get(FccConstants.FT_COLLECTORS_IDENTFICATION)[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = true;
          this.maxLengthValidationDeliveryOptionCollector(form);
    } else {
          form.get(FccConstants.BANK_BRANCH_CODE_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          form.get(FccConstants.FT_COLLECTORS_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          form.get(FccConstants.FT_BRANCH_CODE_ICONS)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          form.get(FccConstants.FT_COLLECTORS_IDENTFICATION)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
    }
      }

      maxLengthValidationDeliveryOptionCollector(form: FCCFormGroup) {
        form.get(FccConstants.FT_COLLECTORS_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.MAXLENGTH]
          = this.collectorNameMaxLength;
        form.get(FccConstants.FT_COLLECTORS_IDENTFICATION)[FccGlobalConstant.PARAMS][FccGlobalConstant.MAXLENGTH]
          = this.collectorIdMaxLength;
      }


      /**
       * Checks the values of specific form controls and toggles corresponding controls based on their values.
       * Additionally, it invokes service methods to handle specific logic for certain controls.
       *
       * @param form - The form group containing the controls to be checked and toggled.
       */
      checkAndToggleFormControls(form: FCCFormGroup): void {
        const beneficiaryPABStatus = form.get(FccGlobalConstant.FT_BENE_ACT_PAB)?.value;
        const applicantActPAB = form.get(FccGlobalConstant.APPLICANT_ACT_PAB)?.value;
        const controlsToCheck = [
            {
                control: FccGlobalConstant.FT_INTERMEDIARY_BANK_BIC,
                toggle: FccGlobalConstant.FT_INTERMEDIARY_BANK_TOGGLE,
                serviceMethod: () => {
                    this.ftMT103ProductService.toggleInterBankFields(form, FccGlobalConstant.PRODUCT_FT, null, true);
                    if (form.get(FccGlobalConstant.FT_BENE_ACT_PAB).value === FccGlobalConstant.CODE_Y) {
                      const readOnly = true;
                      this.ftMT103ProductService.markInterBankFieldsReadOnly(form, readOnly, FccGlobalConstant.READONLY_INPUT_CLASS);
                      form.get(FccGlobalConstant.FT_INTERMEDIARY_BANK_LOOKUP)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
                    }
                }
            },
            {
                control: FccGlobalConstant.BENEFICIARY_BANK_BRANCH_FIRST_ADD,
                toggle: FccGlobalConstant.BENEFICIARY_BANK_BRANCH_ADD_FLAG,
                serviceMethod: () => this.ftMT103ProductService.toggleBankBranchFields(form, null, true)
            },
            {
                control: FccConstants.FT_NOTIFY_BENE_TOGGLE,
                toggle: FccConstants.FT_NOTIFY_BENE_EMAIL_OPTIONS,
                rendered: true,
                additionalControls: [FccConstants.FT_EMAIL_ADDRESS_TEXT],
                isControlToggle: true
            }
        ];
        this.ftMT103ProductService.handlePABStatus(form, applicantActPAB, beneficiaryPABStatus);

        controlsToCheck.forEach(({ control, toggle, serviceMethod, rendered, additionalControls, isControlToggle }) => {
            const controlValue = form.get(control)?.value;
            if ((this.commonService.isnonEMptyString(controlValue) && !isControlToggle) || controlValue === FccGlobalConstant.CODE_Y) {
                if (isControlToggle) {
                    this.toggleControl(form, toggle, rendered, additionalControls);
                } else {
                    form.get(toggle)?.setValue(FccGlobalConstant.CODE_Y);
                }
                serviceMethod?.();
            }
        });

        this.displayAdditionalFields(form, [
            FccGlobalConstant.FT_BENEFICIARY,
            FccGlobalConstant.FT_Beneficiary_BANK
        ]);
    }

    /**
     * Toggles the rendered state of a form control and optionally additional controls.
     *
     * @param form - The form group containing the controls to be toggled.
     * @param toggle - The name of the control to be toggled.
     * @param rendered - The rendered state to set for the control(s).
     * @param additionalControls - An optional array of additional control names to be toggled.
     */
    toggleControl(form: FCCFormGroup, toggle: string, rendered: boolean, additionalControls?: string[]): void {
        form.get(toggle)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = rendered;
        additionalControls?.forEach(additionalControl => {
            form.get(additionalControl)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = rendered;
        });
    }

    /**
     * Displays additional fields in the form based on the provided prefixes.
     *
     * @param form - The form group where additional fields will be displayed.
     * @param prefixes - An array of string prefixes used to determine which additional fields to display.
     * @returns void
     */
    displayAdditionalFields(form: FCCFormGroup, prefixes: string[]): void {
      prefixes.forEach(prefix => {
            this.structuredAddressService.displayAdditionalFields(form, prefix);
        });
    }


      patchDropdownValues(form) {
        Object.keys(form.controls).forEach(control => {
          if(form.get(control).key === FccGlobalConstant.BK_ENTITY) {
            this.bulkMappingService.loadProductGroup(form,
              this.commonService.isnonEMptyString(form.get(FccGlobalConstant.BK_ENTITY).value) ?
              form.get(FccGlobalConstant.BK_ENTITY).value.shortName : '*', FccGlobalConstant.BK_PRODUCT_GRP);
          }
          if (form.get(control) && form.get(control)[FccGlobalConstant.PARAMS]
            && form.get(control)[FccGlobalConstant.PARAMS][FccGlobalConstant.OPTIONS]
              && (form.get(control)[FccGlobalConstant.PARAMS][FccGlobalConstant.OPTIONS].length > 0)
                && form.get(control).value !== FccGlobalConstant.EMPTY_STRING) {
            const valObj = this.dropdownAPIService.getDropDownFilterValueObj(form.controls[control]['options'], control, form);
            if (valObj) {
              form.get(control).patchValue(valObj[`value`]);
            }
          }
        });
      }

      patchFieldParameters(control: any, params: any) {
        if (control == null || control === undefined) {
          return;
        }
        control.params = Object.assign(control.params, params);
        Object.keys(params).forEach(element => {
          if ('updateOptions' in control && element === 'options') {
            control.updateOptions();
          }
        });
      }

      resetRenderOnlyFields(form, fields, resetDefaultValue){
        fields.forEach(field => {
          if(resetDefaultValue){
            const value = form.get(field)?.params?.defautValue;
            this.resetValue(form, field, value);
          } else {
            this.resetValue(form, field, null);
          }
          form.get(field).markAsUntouched();
          form.get(field).markAsPristine();
          form.get(field).updateValueAndValidity();
        });
      }

      resetValue(sectionForm, fieldName, value) {
        if (sectionForm.get(fieldName)) {
          sectionForm.get(fieldName).setValue(value);
          sectionForm.get(fieldName).updateValueAndValidity();
        }
      }

      mapBKFormValues(params, eventId, response, form , bulkResData) {
        this.stateService.populateAllEmptySectionsInState(params.productcode);
        this.productMappingService.getApiModel(params.productCode, params.subProductCode,null,null,null,null,'CASH')
        .subscribe(apiMappingModel => {
          const responseObj = bulkResData.body;
          const setStateForProduct = {
            responseObject: responseObj,
            apiModel: apiMappingModel,
            isMaster: false,
            fieldsList: params.fieldsArray,
            sectionsList: []
          };
          let eventType = '';
          this.commonService.productState.next(setStateForProduct);
          form = this.stateService.getSectionData(params.sectionName);
          form = this.cashCommonDataService.loadEntity(form, FccGlobalConstant.BK_ENTITY, FccGlobalConstant.BK_BANK);
          form = this.cashCommonDataService.loadBankList(form, FccGlobalConstant.BK_BANK, FccGlobalConstant.BK_ENTITY, false);
          this.bulkMappingService.getSubProductCode(form, form.get(FccGlobalConstant.BK_ENTITY)?.value?.shortName,
          form.get(FccGlobalConstant.BK_PRODUCT_GRP)?.value?.shortName, FccGlobalConstant.BK_PRODUCT_TYPE);
          this.bulkMappingService.getDropdownValues(form, form.get(FccGlobalConstant.BK_ENTITY).value.shortName);
          this.patchDropdownValues(form);
          // Code to bind input values on selection of existing transaction
          Object.keys(form.controls).forEach((el) => {
            this.setFormValue(el, form);
          });
          this.taskService.notifyTaskAfterSaveTnx$.next(false);
          if (params.value == 'bkCopyFrom') {
            form.get('bkCreateFromOptions')[FccGlobalConstant.PARAMS]['rendered'] = false;
            form.get('referenceSelected')[FccGlobalConstant.PARAMS]['rendered'] = true;
            form.get('fetchedRefValue')[FccGlobalConstant.PARAMS]['rendered'] = true;
            form.get('removeLabel')[FccGlobalConstant.PARAMS]['rendered'] = true;
            form.get('fetchedRefValue').patchValue(response.responseData.REF_ID);
            form.get(FccGlobalConstant.PARENT_REF).patchValue(response.responseData.REF_ID);
          } else {
            form.get('templateSelection')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
            form.get('fetchedTemplate')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
            form.get('removeLabelTemplate')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
            const element = document.createElement('div');
            element.innerHTML = responseObj['template_id'];
            eventId = element.textContent;
            form.get('fetchedTemplate').patchValue(eventId);
            this.patchFieldParameters(form.get('fetchedTemplate'), { readonly: true });
            form.get('bkCreateFromOptions')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
            form.get('bkCreateFromOptions').setValue('');
            eventType = FccGlobalConstant.TEMPLATE;
          }
          this.leftSectionService.reEvaluateProgressBar.next(true);
          this.updateEnteredCharCount(form, FccGlobalConstant.BK_BULK_DETAILS);
          form.updateValueAndValidity();
          this.notifyAfterValuesFetched.next(eventType);
          });
      }

      setTemplateRemarksCount(form){
        if(form.get(FccGlobalConstant.TEMPLATE_DESC) &&
        form.get(FccGlobalConstant.TEMPLATE_DESC).value) {
          form.get(FccGlobalConstant.TEMPLATE_DESC)[FccGlobalConstant.PARAMS]['enteredCharCount'] =
          form.get(FccGlobalConstant.TEMPLATE_DESC).value.length;
          form.updateValueAndValidity();
        }
      }

       getDeliveryOptions(elementId, form) {
    const subProductCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.SUB_PRODUCT_CODE);
    this.commonService.getBankDetails().subscribe(
        bankRes => {
          this.bankName = bankRes.shortName;
          this.commonService.getParameterConfiguredValues(this.bankName,
            FccGlobalConstant.PARAMETER_P999, subProductCode, FccGlobalConstant.PRODUCT_FT).subscribe(responseData => {
              if (this.commonService.isNonEmptyValue(responseData) && this.commonService.isNonEmptyValue(responseData.paramDataList)) {
                this.deliveryRes = responseData.paramDataList;
                this.getDataForDeliveryOption(elementId, form);
              }
            });
        });
  }

    getDataForDeliveryOption(elementId, form) {
      this.dataArray = [];
      this.deliveryRes.forEach(element => {
          if (element.data_1 === FccGlobalConstant.CODE_Y) {
            const deliveryOptions: { label: string; value: any; id: any } = {
              label: this.translateService.instant('deliveryModeOptions_06'),
              value: FccGlobalConstant.CODE_06,
              id: 'deliveryModeOptions_06'
            };
            this.dataArray.push(deliveryOptions);
          }
          if (element.data_2 === FccGlobalConstant.CODE_Y) {
            const deliveryOptions: { label: string; value: any; id: any } = {
              label: this.translateService.instant('deliveryModeOptions_07'),
              value: FccGlobalConstant.CODE_07,
              id: 'deliveryModeOptions_07'
            };
            this.dataArray.push(deliveryOptions);
          }
          if (element.data_3 === FccGlobalConstant.CODE_Y) {
            const deliveryOptions: { label: string; value: any; id: any } = {
              label: this.translateService.instant('deliveryModeOptions_08'),
              value: FccGlobalConstant.CODE_08,
              id: 'deliveryModeOptions_08'
            };
            this.dataArray.push(deliveryOptions);
          }
        });
      this.patchFieldParameters(form.get(elementId), { options: this.dataArray });
      form.get(elementId).updateValueAndValidity();
      }

      getLookupPayloadData(productCode, category, params) {
        const obj = {};
        obj[FccConstants.PRODUCT_CODE] = productCode;
        obj[FccGlobalConstant.OPTION] = params.value;
        obj[FccGlobalConstant.SUB_PRODUCT_CODE] = params.subProductCode;
        obj[FccGlobalConstant.BUTTONS] = false;
        obj[FccGlobalConstant.CATEGORY] = category;
        obj[FccGlobalConstant.SAVED_LIST] = false;
        obj[FccGlobalConstant.HEADER_DISPLAY] = false;
        obj[FccGlobalConstant.DOWNLOAD_ICON_ENABLED] = false;
        obj[FccGlobalConstant.DEFAULT_CRITERIA] = params.defaultFilterParams;
        return obj;
      }

      resetFieldsForCopyFromTemplate(section, thisRef) {
        thisRef.stateService.clearState();
        thisRef.formModelService.getFormModel(FccGlobalConstant.PRODUCT_FT).subscribe(modelJson => {
          thisRef.stateService.initializeProductModel(modelJson);
          thisRef.stateService.initializeState(FccGlobalConstant.PRODUCT_FT);
          thisRef.stateService.populateAllEmptySectionsInState();
          this.commonService.resetStepper.next(true);
          thisRef.form = this.stateService.getSectionData(section);
          this.recurringService.getstartDateForRecurring(thisRef.form,thisRef.productCode,thisRef.subProductCode);
          thisRef.form.get(FccGlobalConstant.CREATE_FROM)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
          thisRef.form.get('createFromOptions')[FccGlobalConstant.PARAMS]['rendered'] = true;
          thisRef.form.get('referenceSelected')[FccGlobalConstant.PARAMS]['rendered'] = false;
          thisRef.form.get('fetchedRefValue')[FccGlobalConstant.PARAMS]['rendered'] = false;
          thisRef.form.get('removeLabel')[FccGlobalConstant.PARAMS]['rendered'] = false;
          thisRef.form.get('fetchedRefValue').setValue('');
          thisRef.form.get('customerReference').setValue('');
          thisRef.form.get('createFromOptions').setValue('');
        });
        this.initializeRecurringTransfer(section,thisRef);
      }

      checkCopyFromTemplateRefValue(form){
        if(this.commonService.isNonEmptyValue(form) &&
        ((form.get(FccGlobalConstant.FETCH_REF_VALUE) && form.get(FccGlobalConstant.FETCH_REF_VALUE).value)
        || (form.get(FccGlobalConstant.TEMPLATE_NAME) && form.get(FccGlobalConstant.TEMPLATE_NAME).value) )){
            return true;
          }else{
            return false;
          }
      }

      setFormValue(el, form) {
        if(el && form.get(el) && form.get(el).value) {
          form.get(el).setValue(form.get(el).value);
        }
      }

      /**
   * This function is responsible to check if ftEmailAddressChips option in notify bene section
   * has reched max count
   */
  checkNotifyBeneSection(form,notifyBeneMaxEmailCount) {
    form.get('ftEmailAddressText')[FccGlobalConstant.PARAMS]['label'] = `${this.translateService.instant('ftEmailAddressText',
      { maxEmailCount: notifyBeneMaxEmailCount })}`;
    const opts = form.get('ftEmailAddressChips')[FccGlobalConstant.PARAMS]['options'];
    if (opts?.length === notifyBeneMaxEmailCount) {
      form.get('maxEmailMsg')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED]= true;
      form.get('ftEmailAddressText')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED]= false;
      form.get('ftEmailAddressAddButton')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED]= false;
    }
  }

  /**
   * this fucntion is responsible to make changes in form if selected bene is PAB yes.
   * to show short description below FT_BENE_NAME
   * to make FT_BENE_NAME read only
   * to make FT_BENE_ACC and FT_BENE_CUR_CODE disabled
   */
  checkIfBenePAB(form) {
    if(form.get('applicantActPAB').value === 'Y') {
      if(form.get('ftBeneActPab').value === 'Y') {
        form.get(FccGlobalConstant.FT_BENE_NAME)['params']['shortDescription']
        = `${this.translateService.instant(FccGlobalConstant.FT_PAB_MESSAGE)}`;
      }
      form.get(FccGlobalConstant.FT_BENE_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.STYLECLASS] = 'readonly-input';
      form.get(FccGlobalConstant.FT_BENE_ACC)[FccGlobalConstant.PARAMS][FccGlobalConstant.STYLECLASS] = 'readonly-input';
      form.get(FccGlobalConstant.FT_BENE_NAME)[FccGlobalConstant.PARAMS].readonly = true;
      form.get(FccGlobalConstant.FT_BENE_ACC)[FccGlobalConstant.PARAMS].readonly = true;
      form.get(FccGlobalConstant.FT_BENE_CUR_CODE)[FccGlobalConstant.PARAMS].readonly = true;
      form.get(FccGlobalConstant.FT_BENE_CUR_CODE)[FccGlobalConstant.PARAMS].disabled = true;
    } else {
      form.get(FccGlobalConstant.FT_BENE_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.STYLECLASS] = '';
      form.get(FccGlobalConstant.FT_BENE_ACC)[FccGlobalConstant.PARAMS][FccGlobalConstant.STYLECLASS] = '';
      form.get(FccGlobalConstant.FT_BENE_NAME)[FccGlobalConstant.PARAMS].readonly = false;
      form.get(FccGlobalConstant.FT_BENE_ACC)[FccGlobalConstant.PARAMS].readonly = false;
      form.get(FccGlobalConstant.FT_BENE_CUR_CODE)[FccGlobalConstant.PARAMS].readonly = false;
      form.get(FccGlobalConstant.FT_BENE_CUR_CODE)[FccGlobalConstant.PARAMS].disabled = false;
    }
  }

  roundAmountValue(curCode: string, amt: number, currencyDecimalplacesThree, currencyDecimalplacesZero): number {
    if (!curCode || !amt) {
      return amt;
    }
    const decimalPlaces = currencyDecimalplacesThree.includes(curCode) ? 1000 :
                          currencyDecimalplacesZero.includes(curCode) ? 1 : 100;
    return Math.floor(amt * decimalPlaces) / decimalPlaces;
  }

  validateMaxAmount(form, amountValidationConfig, currencyDecimalplacesThree, currencyDecimalplacesZero, amount?, subProductCode?){
    const amt = amount ?? form.get(FccGlobalConstant.FT_AMOUNT_FIELD)?.value;
    const configCurrency = amountValidationConfig?.currency;
    const configAmt = amountValidationConfig?.maxAmount;
    const formattedAmt = this.commonService.removeAmountFormatting(amt);
    const field = this.commonService.isPIProduct(subProductCode) ?
    FccGlobalConstant.FT_REM_AMT : FccGlobalConstant.FT_AMOUNT_FIELD;
    if (configAmt && formattedAmt > configAmt) {
      const validationError = {
        pabMaxAmountValidation: {
          currency: configCurrency,
          maxAmount: this.currencyConverterPipe.transform(
            this.roundAmountValue(configCurrency, configAmt,
              currencyDecimalplacesThree, currencyDecimalplacesZero).toString(),configCurrency)
        }
      };
      form.addFCCValidators(field, Validators.compose([() => validationError]), 0);
      this.commonService.isAmtInvalid = true;
    } else {
      this.commonService.isAmtInvalid = false;
    }
    form.get(field)?.updateValueAndValidity();
  }

  /**
   * Initializes the recurring transfer process.
   *
   * @param section - The section of the form being processed.
   * @param thisRef - Reference to the current form and its properties.
   *
   * This method performs the following actions:
   * - Marks all form controls as touched if the form is invalid and in draft mode.
   * - Initializes the recurring transfer service if the current option is not a template.
   * - Updates the progress bar length based on the section.
   * - Validates the number of transactions for the recurring transfer.
   */
  initializeRecurringTransfer(section,thisRef){
    if(thisRef.form.status === FccGlobalConstant.FORM_INVALID
      && thisRef.mode === FccGlobalConstant.DRAFT_OPTION
    ) {
      thisRef.form.markAllAsTouched();
    }
    if (thisRef.commonService.getQueryParametersFromKey(FccGlobalConstant.OPTION) !== FccGlobalConstant.TEMPLATE) {
      this.recurringService.initialize(thisRef.form,thisRef.productCode,thisRef.subProductCode,
        FccGlobalConstant.FT_RECURRING_TRANSFER_TOGGLE);
        thisRef.form = this.recurringService.recurringftFrequency(thisRef.form);
    }
    thisRef.form.updateValueAndValidity();
    thisRef.barLength = this.leftSectionService.progressBarPerIncrease(section);
    thisRef.recurringService.ValidateNoOfTransactions(thisRef.form);
    thisRef.recurringService.getstartDateForRecurring(thisRef.form,thisRef.productCode,thisRef.subProductCode);
    thisRef.leftSectionService.progressBarData.subscribe(
      data => {
        thisRef.progressivebar = data;
      }
    );
    if(thisRef.mode !== FccGlobalConstant.DRAFT_OPTION) {
      thisRef.onClickFtRecurringTransferToggle('');
  }
  }

  /**
 * Updates the entered character count for a specific form control and validates the form.
 *
 * @param form - The form group containing the control to update.
 * @param controlName - The name of the control to update.
 */
  updateEnteredCharCount(form: FCCFormGroup, controlName: string): void {
    const value = form.get(controlName)?.value;
    if (value && value.length > 0) {
      form.get(controlName)[FccGlobalConstant.PARAMS]['enteredCharCount'] = value.length;
      form.get(controlName).updateValueAndValidity();
    }
  }

  /**
 * Handles the visibility and state of recurring transfer-related fields in the form.
 *
 * This method checks if the recurring transfer toggle is enabled (`ftRecurringTransferToggle` set to 'Y')
 * and updates the visibility and state of specific recurring transfer fields accordingly.
 *
 * @param sectionControls - The form controls object containing the fields to be updated.
 * @param controls - The name of the control to be checked and updated.
 *
 * Functionality:
 * - If the `ftRecurringTransferToggle` is enabled:
 *   - Hides the `ftTransferDate` field by setting its `RENDERED` parameter to `false`.
 *   - Hides the specified control's PDF display value by setting its `PDF_DISPLAY_HIDDEN_VALUE` parameter to `false`.
 * - For specific recurring transfer fields (`recurringftStartDate`, `recurringftFrequency`
 *   , `recurringftEndDate`, `recurringftNoOfTransactions`):
 *   - If the field has a non-empty value, it is made visible (`RENDERED` set to `true`) and its PDF display value is enabled.
 *   - The field is also enabled for user interaction.
 *
 * Usage:
 * This method is used to dynamically manage the visibility and state of recurring transfer fields
 * based on the toggle value and the presence of valid input in the fields.
 */
  handleRecurringFields(sectionControls: any, controls: string) {
    if (sectionControls['ftRecurringTransferToggle'] && sectionControls['ftRecurringTransferToggle'].value === 'Y') {
      sectionControls['ftTransferDate']['params'][FccGlobalConstant.RENDERED] = false;
      sectionControls[controls]['params'][FccGlobalConstant.PDF_DISPLAY_HIDDEN_VALUE] = false;
      const recurFields = ['recurringftStartDate',
        'recurringftFrequency',
        'recurringftEndDate',
        'recurringftNoOfTransactions'];
      if (recurFields.includes(controls) && this.commonService.isnonEMptyString(sectionControls[controls].value)) {
        sectionControls[controls]['params'][FccGlobalConstant.RENDERED] = true;
        sectionControls[controls]['params'][FccGlobalConstant.PDF_DISPLAY_HIDDEN_VALUE] = true;
        sectionControls[controls].enable();
      }
    }
  }

  /**
 * Handles the visibility and state of the "Notify Beneficiary Email" fields in the form.
 *
 * This method checks if the "Notify Beneficiary" toggle is enabled (`ftNotifyBeneficiaryToggle` set to 'Y')
 * and updates the visibility, state, and interactivity of the email-related fields accordingly.
 *
 * @param sectionControls - The form controls object containing the fields to be updated.
 *
 * Functionality:
 * - If the "Notify Beneficiary" toggle is enabled:
 *   - Checks the value of the `ftNotifyBeneficiaryEmailOptions` field.
 *   - If the value is `email_alternative`:
 *     - Displays the `ftEmailAddressChips` field by setting its `RENDERED` parameter to `true`.
 *     - Enables the `ftEmailAddressChips` field for user interaction.
 *     - Ensures the field's PDF display value is visible by setting its `PDF_DISPLAY_HIDDEN_VALUE` parameter to `true`.
 *   - Otherwise:
 *     - Displays the `ftEmailAddressTextView` field by setting its `RENDERED` parameter to `true`.
 *     - Enables the `ftEmailAddressTextView` field for user interaction.
 *     - Ensures the field's PDF display value is visible by setting its `PDF_DISPLAY_HIDDEN_VALUE` parameter to `true`.
 *
 * Usage:
 * This method is used to dynamically manage the visibility and interactivity of email-related fields
 * in the "Notify Beneficiary" section based on the toggle and email option values.
 */
  handleNotifyBeneficiaryEmailFields(sectionControls: any) {
    if (sectionControls['ftNotifyBeneficiaryToggle'] && sectionControls['ftNotifyBeneficiaryToggle'].value === 'Y') {
      if (sectionControls['ftNotifyBeneficiaryEmailOptions'].value === 'email_alternative') {
        sectionControls['ftEmailAddressChips']['params'][FccGlobalConstant.RENDERED] = true;
        sectionControls['ftEmailAddressChips']['params'][FccGlobalConstant.PDF_DISPLAY_HIDDEN_VALUE] = true;
        sectionControls['ftEmailAddressChips'].enable();
      } else {
        sectionControls['ftEmailAddressTextView']['params'][FccGlobalConstant.RENDERED] = true;
        sectionControls['ftEmailAddressTextView']['params'][FccGlobalConstant.PDF_DISPLAY_HIDDEN_VALUE] = true;
        sectionControls['ftEmailAddressTextView'].enable();
      }
    }
  }
}
