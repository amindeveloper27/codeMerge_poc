import { Injectable } from '@angular/core';
import { Validators } from '@angular/forms';
import { TranslateService } from '@ngx-translate/core';
import { CommonService, TransactionDetailService, LeftSectionService, DropDownAPIService, FccTaskService, ProductStateService, ProductMappingService, CashCommonDataService, FormModelService, FtMT103ProductService, CurrencyConverterPipe, BulkMappingService, RecurringTransferService, StructuredAddressService, FccGlobalConstant, FCCFormGroup, FccConstants, FTCommonService } from 'fccui';
import { Subject } from 'rxjs';
import { ClientAccountsLookupService } from 'src/app/client/common/services/client-accounts-lookup.service';

@Injectable({
  providedIn: 'root'
})

export class ClientFtCommonService extends FTCommonService {

  constructor(protected commonService: CommonService, protected transactionDetailService: TransactionDetailService,
    protected leftSectionService: LeftSectionService, protected translateService: TranslateService,
    protected dropdownAPIService: DropDownAPIService, protected taskService: FccTaskService,
    protected stateService: ProductStateService, protected productMappingService: ProductMappingService,
    protected cashCommonDataService: CashCommonDataService, protected formModelService: FormModelService,
    protected ftMT103ProductService: FtMT103ProductService, protected currencyConverterPipe: CurrencyConverterPipe,
    protected bulkMappingService: BulkMappingService, protected recurringService: RecurringTransferService,
    protected structuredAddressService: StructuredAddressService,
    protected clientAccountsLookupService: ClientAccountsLookupService
  ) {
    super(
      commonService,
      transactionDetailService,
      leftSectionService,
      translateService,
      dropdownAPIService,
      taskService,
      stateService,
      productMappingService,
      cashCommonDataService,
      formModelService,
      ftMT103ProductService,
      currencyConverterPipe,
      bulkMappingService,
      recurringService,
      structuredAddressService
    )
  }

  mapFormValues(params, eventId, response, form) {
    const mode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.MODE);
    this.stateService.populateAllEmptySectionsInState(FccGlobalConstant.PRODUCT_FT);
    const category = FccGlobalConstant.CATEGORY_CASH;
    this.productMappingService.getApiModel(params.productCode, params.subProductCode, undefined, undefined, undefined, undefined, category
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
            this.resetRenderOnlyFields(form, this.commonFxFields, true);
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
          if (form.get(FccGlobalConstant.FT_CURRCODE) &&
            form.get(FccGlobalConstant.FT_CURRCODE)[FccConstants.PARAMS][FccGlobalConstant.OPTIONS_RESTRICTION_REQUIRED] === true) {
            form = this.cashCommonDataService.updateCurrency(form);
          }
          const emails = form.get('ftEmailAddressTextDummy')?.value;
          if (emails && form.get('ftNotifyBeneficiaryToggle')?.value === 'Y') {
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
          if (this.commonService.isnonEMptyString(form.get('ftBeneWarning')?.value)) {
            form.get('ftBeneWarning')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
            form.get('ftBeneWarning')[FccGlobalConstant.PARAMS]['message'] =
              this.translateService.instant(FccGlobalConstant.BENE_WARNING);
            if (mode === 'INITIATE' || mode === 'DRAFT') {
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

          /**
           * FT Currency Customization below
          */
          if (params.productCode === FccGlobalConstant.PRODUCT_FT) {
            if (
              [FccGlobalConstant.FT_DOM, FccGlobalConstant.FT_MT101].includes(params.subProductCode) &&
              form.get(FccGlobalConstant.FT_BENE_CUR_CODE)?.value?.label
            ) {
              this.clientAccountsLookupService.refreshFTCurrOption(form, params.subProductCode, form.get(FccGlobalConstant.FT_BENE_CUR_CODE)?.value.label, 'refresh');
            } else if (
              params.subProductCode === FccGlobalConstant.FT_MT103 &&
              form.get(FccGlobalConstant.FT_BENE_CUR_CODE)?.value?.label
            ){
              this.clientAccountsLookupService.refreshFTMT103Currency(form, form.get(FccGlobalConstant.FT_BENE_CUR_CODE).value.label)
            }
          }
        });
    });
  }
}
