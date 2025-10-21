import { Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { AccountLookupService, CommonService, CurrencyConverterPipe, DropDownAPIService, FCCFormGroup, FccGlobalConstant, FtMT103ProductService, FtPiProductService, NarrativeService, ProductMappingService, ResolverService, SearchLayoutService } from 'fccui';
import { DialogService } from 'primeng';
import { ClientCommonService } from './client-common.service';
import { Validators } from '@angular/forms';

@Injectable({
  providedIn: 'root'
})
export class ClientAccountsLookupService extends AccountLookupService {
  HIDE_PAB_PRODUCTS = 'hidePABColumnForProducts';
  FT_AVAILABLE_BALANCE = 'ftAvailableBalance';
  AVAILABLE_BALANCE = 'AVAILABLE_BALANCE';
  FT_CRD = 'CRD';
  FT_MF = 'MF';
  FT_MF_APPLICANT_ACC = 'ftMfApplicantAcc';
  FT_MF_CREDIT_ACC = 'ftMfCreditAcc';
  TD_DEBIT_ACC = 'debitAccount';
  allCurrencies = []
  PARAMETER = 'parameter';
  CUSTOMER_NUMBER = 'ftCIBCustomerNumber';

  constructor(
    protected commonService: CommonService,
    protected translateService: TranslateService,
    protected searchLayoutService: SearchLayoutService,
    protected narrativeService: NarrativeService,
    protected productMappingService: ProductMappingService,
    protected resolverService: ResolverService,
    protected dialogService: DialogService,
    protected dropdownAPIService: DropDownAPIService,
    protected ftMT103ProductService: FtMT103ProductService,
    protected ftPIProductService: FtPiProductService,
    protected currencyConverterPipe: CurrencyConverterPipe,
    protected clientCommonService: ClientCommonService,
  ) {
    super(
      commonService,
      translateService,
      searchLayoutService,
      narrativeService,
      productMappingService,
      resolverService,
      dialogService,
      dropdownAPIService,
      ftMT103ProductService,
      ftPIProductService
    )
  }

  fetchAccountDetails(form: any, productCode: string, subProductCode: any, entityName: any, bankName: any, option: any,
    childContext = false, requestType?: any) {
    const header = `${this.translateService.instant('listOfAccounts')}`;
    const obj = {};
    obj[FccGlobalConstant.PRODUCT] = productCode;
    obj[FccGlobalConstant.BUTTONS] = false;
    obj[FccGlobalConstant.SAVED_LIST] = false;
    obj[FccGlobalConstant.HEADER_DISPLAY] = false;
    obj[FccGlobalConstant.DOWNLOAD_ICON_ENABLED] = false;
    obj[FccGlobalConstant.FILTER_PARAMS_REQUIRED] = true;
    obj[FccGlobalConstant.OPTION] = option;
    obj[FccGlobalConstant.CHILD_CONTEXT] = childContext;

    const productCodeValue = {};
    if (productCode !== undefined && productCode !== null && productCode !== '') {
      productCodeValue[FccGlobalConstant.PRODUCT] = productCode;
    }
    if (productCode !== undefined && productCode !== null && productCode !== '') {
      productCodeValue[FccGlobalConstant.PRODUCT_TYPES] = productCode.concat(':' + subProductCode);
    }
    if (entityName !== undefined && entityName !== null && entityName !== '') {
      productCodeValue[FccGlobalConstant.ENTITY] = entityName['shortName'];
    }
    if (bankName !== undefined && bankName !== null && bankName !== '') {
      productCodeValue[FccGlobalConstant.BANK_ABBV_NAME] = bankName['shortName'];
    }

    productCodeValue[FccGlobalConstant.OPTION] = option;

    // Credit Card customization starts
    if (productCode === FccGlobalConstant.PRODUCT_FT && subProductCode === this.FT_CRD && requestType === FccGlobalConstant.FT_TRANSFER_TO) {
      productCodeValue[FccGlobalConstant.DEBIT_CREDIT] = FccGlobalConstant.CREDIT;

    }
    else if(productCode === "SE" && subProductCode === "SEFI" && requestType === "creditAcc"){
      
      productCodeValue[FccGlobalConstant.DEBIT_CREDIT] = FccGlobalConstant.CREDIT;
    }
    else{
      productCodeValue[FccGlobalConstant.DEBIT_CREDIT] = FccGlobalConstant.DEBIT;
    }
    // Credit Card customization ends

    // Mutual Fund customization starts
    if (subProductCode === this.FT_MF && form.get(this.CUSTOMER_NUMBER)?.value) {
      const customerNumber = form.get(this.CUSTOMER_NUMBER)?.value;
      productCodeValue[this.PARAMETER] = customerNumber;
    }
    // Mutual Fund customization ends

    productCodeValue[FccGlobalConstant.ACTION] = FccGlobalConstant.STATIC_DATA_ACTION;
    if (form?.get(FccGlobalConstant.FT_TRANSFER_TO) && form?.get(FccGlobalConstant.FT_TRANSFER_FROM_ACT_NUMBER)
      && requestType === FccGlobalConstant.FT_TRANSFER_TO) {
      productCodeValue['excluded-value'] = form.get(FccGlobalConstant.FT_TRANSFER_FROM_ACT_NUMBER).value;
    }else if(form?.get(FccGlobalConstant.FT_TRANSFER_FROM_ACT_NUMBER)){
      productCodeValue['excluded-value'] = form.get(FccGlobalConstant.FT_TRANSFER_FROM_ACT_NUMBER).value;

    }
    obj[FccGlobalConstant.FILTER_PARAMS] = productCodeValue;

    this.accountLookupPopup.next(true);
    this.commonService.setftFilterParams(obj[FccGlobalConstant.FILTER_PARAMS]);

    this.resolverService.getSearchData(header, obj);

    //patch value
    this.searchLayoutService.searchLayoutDataSubject.subscribe((response) => {
      if (response) {
        const selectedAcc = response.responseData[FccGlobalConstant.ACCT_NAME];
        this.transferFrom = response.responseData[FccGlobalConstant.BENE_ACC_NO];
        this.isPAB = response.responseData[FccGlobalConstant.PAB];
        this.accountLookupPopup.next(false);


        // SE Treasury Customization //
     if (this.commonService.isEmptyValue(requestType) || requestType === 'creditAcc'  || requestType === 'DebitAcc' || requestType === 'creditAccNL' || requestType === 'debitAccNL' || requestType === 'debitAccFL' || requestType === 'creditAccFL' || requestType === 'debitAccTBAR'  ) {
              form.get(requestType)?.setValue(selectedAcc);
     }
              // SE Treasury Customization //


        // Available Balance Customization starts
        if (this.commonService.isNonEmptyValue(requestType) && [FccGlobalConstant.FT_TRANSFER_FROM, this.FT_MF_APPLICANT_ACC, this.FT_MF_CREDIT_ACC].includes(requestType)) {
          if (form.get(this.FT_AVAILABLE_BALANCE)) {
            let availableBalance = response.responseData[this.AVAILABLE_BALANCE];
            const iso = response.responseData[FccGlobalConstant.CURCODE];
            if (availableBalance) {
              availableBalance = this.commonService.removeAmountFormatting(availableBalance);
              let valueupdated = this.commonService.currencyReplace(availableBalance);
              valueupdated = this.currencyConverterPipe.transformation(valueupdated.toString(), iso);
              form.get(this.FT_AVAILABLE_BALANCE).setValue(valueupdated);
            } else {
              form.get(this.FT_AVAILABLE_BALANCE).setValue(FccGlobalConstant.EMPTY_STRING);
            }
          }
        }
        // Available Balance Customization ends

        if (form.get(FccGlobalConstant.TRANSFER_ACCOUNT_PAB_STATUS)) {
          form.get(FccGlobalConstant.TRANSFER_ACCOUNT_PAB_STATUS).setValue(this.isPAB);
        }

        // SEFI //
        if (this.commonService.isNonEmptyValue(requestType) && requestType === 'accountNumber') {
          form.get('accountNumber')?.setValue(selectedAcc);
        }
        // SEFI //


        if (this.commonService.isNonEmptyValue(requestType) && requestType === FccGlobalConstant.FT_DEBIT_ACC) {
          form.get(FccGlobalConstant.FT_DEBIT_ACC)?.setValue(selectedAcc);
          form.get(FccGlobalConstant.FT_DEBIT_ACC_NO)?.setValue(this.transferFrom);
          this.commonService.changeIconColor(true);
        } else {
          if (productCode === FccGlobalConstant.PRODUCT_BK) {
            form.get(FccGlobalConstant.BK_TRANSFER_FROM).setValue(selectedAcc);
            form.get(FccGlobalConstant.BK_CUR_CODE).setValue(response.responseData[FccGlobalConstant.CURCODE]);
            form.get(FccGlobalConstant.BK_TRANSFER_FROM_ACT_CURRENCY).setValue(response.responseData[FccGlobalConstant.CURCODE]);
            form.get(FccGlobalConstant.BK_TRANSFER_FROM_ACT_NUMBER).setValue(response.responseData[FccGlobalConstant.BENE_ACC_NO]);
            if (this.isPAB === FccGlobalConstant.YES) {
              this.commonService.getAccPAB = true;
              form.get(FccGlobalConstant.BULK_PAB)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
              form.get(FccGlobalConstant.BULK_PAB).setValue(FccGlobalConstant.CODE_Y);
              form.get(FccGlobalConstant.BULK_PRE_APPROVED).setValue(FccGlobalConstant.CODE_Y);
            } else {
              form.get(FccGlobalConstant.BULK_PAB).setValue(FccGlobalConstant.CODE_N);
              form.get(FccGlobalConstant.BULK_PRE_APPROVED).setValue(FccGlobalConstant.CODE_N);
              form.get(FccGlobalConstant.BULK_PAB)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
              const prodSubProdCode = productCode + subProductCode;
              if (sessionStorage.getItem(this.HIDE_PAB_PRODUCTS).indexOf(prodSubProdCode) > -1) {
                form.get(FccGlobalConstant.BULK_PAB)[FccGlobalConstant.PARAMS]['rendered'] = false;
                form.get(FccGlobalConstant.BULK_PAB).updateValueAndValidity();
              }
            }
            if (this.commonService.isEmptyValue(requestType) || requestType === FccGlobalConstant.BK_TRANSFER_FROM) {
              if (
                response.responseData[FccGlobalConstant.BK_TRANSFER_FROM_REF] !== null &&
                response.responseData[FccGlobalConstant.BK_TRANSFER_FROM_REF] !== undefined
              ) {
                form.get(FccGlobalConstant.BK_TRANSFER_FROM_REFERNCE)
                  ?.setValue(response.responseData[FccGlobalConstant.BK_TRANSFER_FROM_REF]);
              }
            }
            form.updateValueAndValidity();
            this.fetchedAccountDetails.next(response);
          } else {

            form?.get('bene_email_1')?.reset();
            form?.get('bene_email_2')?.reset();
            form?.get('ftEmailAddressText')?.reset();
            if (this.commonService.isnonEMptyString(form) &&
              this.commonService.isnonEMptyString(form.get('ftNotifyBeneficiaryToggle'))) {
              this.patchFieldParameters(form.get('ftEmailAddressChips'), { options: [] });
              this.commonService.beneDefaultEmailId.next(null);
              form.get('ftEmailAddressTextView')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
              const children = [
                'ftNotifyBeneficiaryEmailOptions',
                'ftEmailAddressText',
                'ftEmailAddressAddButton',
                'ftEmailAddressChips'
              ];
              children.forEach((key) => {
                form.get(key)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
                form.get(key).updateValueAndValidity();
              });
              form.get('ftEmailAddressText').setValue(null);
              form.get('ftNotifyBeneficiaryToggle').setValue('N');
            }
            form.get(FccGlobalConstant.FT_BENE_NAME)?.setErrors(null);
            form.get(FccGlobalConstant.FT_BENE_NAME)?.setValue(null);
            form.get(FccGlobalConstant.FT_BENE_ACC)?.setValue(null);
            form.get(FccGlobalConstant.FT_TRANSFER_TO)?.setValue(null);
            form.get(FccGlobalConstant.FT_TRANSFER_TO)?.setErrors(null);
            if (form.get('ftbankName')) {
              form.get('ftbankName')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
              form.get('ftbankName').setValue(null);
              form.get('ftbranchName')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
              form.get('ftbranchName').setValue(null);
              if (!this.commonService.isPIProduct(subProductCode)) {
                form.get('ftBankBranchCodeLookUpIcon')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
              }
              form.get('ftBankBranchCode')[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = false;
              form.get('ftBankBranchCode')[FccGlobalConstant.PARAMS][FccGlobalConstant.STYLECLASS] = '';
              form.get('ftBankBranchCode').setValue(null);
            }
            if (form.get(FccGlobalConstant.FT_NOTE)) {
              form.get(FccGlobalConstant.FT_NOTE)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
            }
            if (form.get(FccGlobalConstant.FT_BENE_NAME)) {
              form.get(FccGlobalConstant.FT_BENE_NAME)['params']['shortDescription']
                = FccGlobalConstant.EMPTY_STRING;
            }
            if (form.get(FccGlobalConstant.FT_BENE_FIRST_NAME)) {
              form.get(FccGlobalConstant.FT_BENE_FIRST_NAME)['params']['shortDescription']
                = FccGlobalConstant.EMPTY_STRING;
            }
            form.get(FccGlobalConstant.FT_BENE_CUR_CODE)?.setValue(null);
            const excludedSubProductCodes = [FccGlobalConstant.N047_BILLP, FccGlobalConstant.N047_BILLS, FccGlobalConstant.N047_PICO,
            FccGlobalConstant.N047_PIDD, this.FT_MF]; // Customization: added FT_MF in excludedSubProductCodes to not default the currency as it will be always EGP 
            if (!excludedSubProductCodes.includes(subProductCode)) {
              form.get(FccGlobalConstant.FT_CURRCODE)?.setValue(null);
              form.get(FccGlobalConstant.FT_CURRCODE)[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = false;
            }
            if (this.commonService.isRemittanceProduct(subProductCode)) {
              this.ftMT103ProductService.clearMT103Fields(form);
              form.get(FccGlobalConstant.FT_CURRCODE)?.setValue(null);
            }
            if (this.commonService.isPIProduct(subProductCode)) {
              this.ftPIProductService.clearBeneficiaryFields(form);
            }
            form.get(FccGlobalConstant.FT_AMOUNT_FIELD)?.setValue(null);
            if (this.commonService.isEmptyValue(requestType) || requestType === FccGlobalConstant.FT_TRANSFER_FROM) {
              form.get(FccGlobalConstant.FT_TRANSFER_FROM)?.setValue(selectedAcc);
              form.get(FccGlobalConstant.FT_TRANSFER_FROM_ACT_CURRENCY)?.setValue(response.responseData[FccGlobalConstant.CURCODE]);
              form.get(FccGlobalConstant.FT_TRANSFER_FROM_ACT_NUMBER)?.setValue(response.responseData[FccGlobalConstant.BENE_ACC_NO]);
              form.get(FccGlobalConstant.FT_TRANSFER_FROM_ACT_DESC)?.setValue(response.responseData[FccGlobalConstant.ACT_DESCRIPTION]);
              form.get(FccGlobalConstant.FT_TRANSFER_FROM_REFERNCE)?.setValue(
                response.responseData[FccGlobalConstant.FT_TRANSFER_FROM_REF]);
            }

            // Mutual Fund Account customization starts
            if (requestType && [this.FT_MF_APPLICANT_ACC, this.FT_MF_CREDIT_ACC].includes(requestType)) {
              form.get(requestType)?.setValue(selectedAcc);
              form.get(FccGlobalConstant.FT_TRANSFER_FROM_ACT_CURRENCY)?.setValue(response.responseData[FccGlobalConstant.CURCODE]);
              form.get(FccGlobalConstant.FT_TRANSFER_FROM_ACT_NUMBER)?.setValue(response.responseData[FccGlobalConstant.BENE_ACC_NO]);
              form.get(FccGlobalConstant.FT_TRANSFER_FROM_ACT_DESC)?.setValue(response.responseData[FccGlobalConstant.ACT_DESCRIPTION]);
              form.get(FccGlobalConstant.FT_TRANSFER_FROM_REFERNCE)?.setValue(
                response.responseData[FccGlobalConstant.FT_TRANSFER_FROM_REF]);
            }
            // Mutual Fund Account customization ends

            


            if (this.commonService.isNonEmptyValue(requestType) && requestType === FccGlobalConstant.FT_TRANSFER_TO) {
              form.get(FccGlobalConstant.FT_TRANSFER_TO)?.setValue(selectedAcc);
              form.get(FccGlobalConstant.FT_BENE_ACC).setValue(response.responseData[FccGlobalConstant.BENE_ACC_NO]);
              form.get(FccGlobalConstant.FT_BENE_CUR_CODE).setValue(response.responseData[FccGlobalConstant.CURCODE]);
            }
          }
          if (this.isPAB === FccGlobalConstant.YES) {
            if (form.get(FccGlobalConstant.FT_BENE_ACC)) {
              form.get(FccGlobalConstant.FT_BENE_ACC)[FccGlobalConstant.PARAMS][FccGlobalConstant.STYLECLASS] = 'readonly-input';
              form.get(FccGlobalConstant.FT_BENE_ACC)[FccGlobalConstant.PARAMS].readonly = true;
            }
            if (form.get(FccGlobalConstant.FT_BENE_CUR_CODE)) {
              form.get(FccGlobalConstant.FT_BENE_CUR_CODE)[FccGlobalConstant.PARAMS].disabled = true;
              form.get(FccGlobalConstant.FT_BENE_CUR_CODE)[FccGlobalConstant.PARAMS].readonly = true;
            }
            if (form.get(FccGlobalConstant.FT_BENE_NAME)) {
              form.get(FccGlobalConstant.FT_BENE_NAME)[FccGlobalConstant.PARAMS].readonly = true;
            }
            if (this.commonService.isPIProduct) {
              this.ftPIProductService.setReadOnlyFields(form, true);
            }
            if (subProductCode === FccGlobalConstant.FT_MT103) {
              const readOnly = true;
              this.ftMT103ProductService.markBeneFieldsReadOnly(form, readOnly, FccGlobalConstant.READONLY_INPUT_CLASS);
              this.ftMT103ProductService.markBeneBankFieldsReadOnly(form, readOnly, FccGlobalConstant.READONLY_INPUT_CLASS);

            }
          } else {
            if (FccGlobalConstant.FT_BENE_ACC && form.get(FccGlobalConstant.FT_BENE_ACC)?.[FccGlobalConstant.PARAMS]) {
              form.get(FccGlobalConstant.FT_BENE_ACC)[FccGlobalConstant.PARAMS][FccGlobalConstant.STYLECLASS] = '';
              form.get(FccGlobalConstant.FT_BENE_ACC)[FccGlobalConstant.PARAMS].readonly = false;
            }
            if (form.get(FccGlobalConstant.FT_BENE_CUR_CODE)) {
              form.get(FccGlobalConstant.FT_BENE_CUR_CODE)[FccGlobalConstant.PARAMS].disabled = false;
              form.get(FccGlobalConstant.FT_BENE_CUR_CODE)[FccGlobalConstant.PARAMS].readonly = false;
            }
            if (form.get(FccGlobalConstant.FT_BENE_NAME)) {
              form.get(FccGlobalConstant.FT_BENE_NAME)[FccGlobalConstant.PARAMS].readonly = false;
              form.get(FccGlobalConstant.FT_BENE_NAME)[FccGlobalConstant.PARAMS][FccGlobalConstant.STYLECLASS] = '';
            }
            if (subProductCode === FccGlobalConstant.FT_MT103) {
              let readOnly = false;
              if (this.ftMT103ProductService.ftRegularBeneficiaryAccess) {
                this.ftMT103ProductService.markBeneFieldsReadOnly(form, readOnly, FccGlobalConstant.EMPTY_STRING);
                this.ftMT103ProductService.markBeneBankFieldsReadOnly(form, readOnly, FccGlobalConstant.EMPTY_STRING);
                this.ftMT103ProductService.markBranchAddressFieldsReadOnly(form, readOnly, FccGlobalConstant.EMPTY_STRING);
                this.ftMT103ProductService.markInterBankFieldsReadOnly(form, readOnly, FccGlobalConstant.EMPTY_STRING);
              } else {
                readOnly = true;
                this.ftMT103ProductService.markBeneFieldsReadOnly(form, readOnly, FccGlobalConstant.READONLY_INPUT_CLASS);
                this.ftMT103ProductService.markBeneBankFieldsReadOnly(form, readOnly, FccGlobalConstant.READONLY_INPUT_CLASS);
              }
            }
          }
          if (requestType === FccGlobalConstant.FT_TRANSFER_TO &&
            this.commonService.isnonEMptyString(form.get(FccGlobalConstant.FT_BENE_CUR_CODE).value)) {
            this.updateCurrency(form);
          } else if (requestType !== FccGlobalConstant.FT_TRANSFER_TO) {
            this.commonService.resetCurrency.next({ reset: true, requestType: requestType });
          }
        }
      }
    });
  }

  fetchBeneficiaryDetails(form: any, productCode: string, subProductCode: any, entityName: any, bankName: any, option: any, childContext = false, tempOption?: any) {
    const header = `${this.translateService.instant('listOfBeneficiary')}`;
    const obj = {};
    obj[FccGlobalConstant.PRODUCT] = productCode;
    obj[FccGlobalConstant.SUB_PRODUCT_CODE] = subProductCode;
    obj[FccGlobalConstant.BUTTONS] = false;
    obj[FccGlobalConstant.SAVED_LIST] = false;
    obj[FccGlobalConstant.HEADER_DISPLAY] = false;
    obj[FccGlobalConstant.DOWNLOAD_ICON_ENABLED] = false;
    obj[FccGlobalConstant.FILTER_PARAMS_REQUIRED] = true;
    obj[FccGlobalConstant.OPTION] = option;
    obj[FccGlobalConstant.CHILD_CONTEXT] = childContext;

    const productCodeValue = {};
    if (productCode !== undefined && productCode !== null && productCode !== '') {
      productCodeValue[FccGlobalConstant.PRODUCT] = subProductCode;
    }
    if (productCode !== undefined && productCode !== null && productCode !== '') {
      productCodeValue[FccGlobalConstant.PRODUCT_TYPES] = subProductCode;
    }
    if (entityName !== undefined && entityName !== null && entityName !== '') {
      productCodeValue[FccGlobalConstant.ENTITYNAME] = entityName[FccGlobalConstant.SHORT_NAME];
    } else {
      productCodeValue[FccGlobalConstant.ENTITYNAME] = '';
    }
    if (bankName !== undefined && bankName !== null && bankName !== '') {
      productCodeValue[FccGlobalConstant.BANK_ABBV_NAME] = bankName[FccGlobalConstant.SHORT_NAME];
    }
    if (form.get(FccGlobalConstant.FT_TRANSFER_FROM).value !== undefined && form.get(FccGlobalConstant.FT_TRANSFER_FROM).value !== null) {
      if (form.get(FccGlobalConstant.FT_TRANSFER_FROM_ACT_NUMBER) && form.get(FccGlobalConstant.FT_TRANSFER_FROM_ACT_NUMBER).value) {
        productCodeValue[FccGlobalConstant.DEBIT_ACC_NO] = form.get(FccGlobalConstant.FT_TRANSFER_FROM_ACT_NUMBER).value;
      } else {
        productCodeValue[FccGlobalConstant.DEBIT_ACC_NO] = this.transferFrom;
      }
    }
    productCodeValue[FccGlobalConstant.OPTION] = option;
    productCodeValue[FccGlobalConstant.DEBIT_CREDIT] = FccGlobalConstant.CREDIT;

    productCodeValue[FccGlobalConstant.PAB_STAT] = (this.isPAB ===
      FccGlobalConstant.YES || this.commonService.getPABDetails()) ? FccGlobalConstant.CODE_Y : FccGlobalConstant.CODE_N;

    productCodeValue[FccGlobalConstant.ACTION] = FccGlobalConstant.STATIC_DATA_ACTION;

    obj[FccGlobalConstant.FILTER_PARAMS] = productCodeValue;
    this.accountLookupPopup.next(true);
    this.commonService.setftFilterParams(obj[FccGlobalConstant.FILTER_PARAMS]);


    this.resolverService.getSearchData(header, obj);

    //patch value
    this.searchLayoutService.searchLayoutDataSubject.subscribe((response) => {
      if (response) {
        this.accountLookupPopup.next(false);

        if (this.commonService.isRemittanceProduct(subProductCode)) {
          this.ftMT103ProductService.isPAB = this.isPAB;
          this.ftMT103ProductService.populateFieldValues(form, response, tempOption);
        } else {
          if (this.commonService.isPIProduct(subProductCode)) {
            if (form.get(FccGlobalConstant.TRANSFER_ACCOUNT_PAB_STATUS)) {
              form.get(FccGlobalConstant.TRANSFER_ACCOUNT_PAB_STATUS).setValue(
                response.responseData[FccGlobalConstant.beneActPab].toLowerCase() === FccGlobalConstant.CONFIRMATION_YES ?
                  FccGlobalConstant.CODE_Y : FccGlobalConstant.CODE_N);
            }
            this.ftPIProductService.isPAB = form.get(FccGlobalConstant.TRANSFER_ACCOUNT_PAB_STATUS).value;
            this.ftPIProductService.populateFieldValues(form, response, subProductCode);
            if (form.get('ftBeneWarning')) {
              form.get('ftBeneWarning').setValue(null);
            }
          }
          if (response.responseData && response.responseData[FccGlobalConstant.BANKNAME]) {
            form.get('ftbankName')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
            form.get('ftbankName').setValue(response.responseData[FccGlobalConstant.BANKNAME]);
            form.get('ftbranchName')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
            form.get('ftBankBranchCodeLookUpIcon')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
            form.get('ftbranchName').setValue(response.responseData[FccGlobalConstant.BRANCHNAME]);
            form.get('ftBankBranchCode')[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = true;
            form.get('ftBankBranchCode')[FccGlobalConstant.PARAMS][FccGlobalConstant.STYLECLASS] = 'readonly-input';
            form.get('ftBankCode').setValue(response.responseData[FccGlobalConstant.BANKCODE]);
            form.get('ftBranchCode').setValue(response.responseData[FccGlobalConstant.BRANCHCODE]);
            form.get('ftBankBranchCode').
              setValue(`${response.responseData[FccGlobalConstant.BANKCODE]}/${response.responseData[FccGlobalConstant.BRANCHCODE]}`);
          }
          form.get(FccGlobalConstant.FT_BENE_ACT_ID).setValue(response.responseData[FccGlobalConstant.beneActID]);
          const isBeneActPabYes = [FccGlobalConstant.CONFIRMATION_YES, FccGlobalConstant.YES,
          `${this.translateService.instant(FccGlobalConstant.CONFIRMATION_YES)}`]
            .includes(response.responseData[FccGlobalConstant.beneActPab]);
          form.get(FccGlobalConstant.FT_BENE_ACT_PAB).setValue(isBeneActPabYes ? FccGlobalConstant.CODE_Y : FccGlobalConstant.CODE_N);
          if (form.get(FccGlobalConstant.APPLICANT_ACT_PAB)) {
            form.get(FccGlobalConstant.APPLICANT_ACT_PAB).setValue(
              response.responseData[FccGlobalConstant.beneActPab].toLowerCase() === FccGlobalConstant.CONFIRMATION_YES ?
                FccGlobalConstant.CODE_Y : FccGlobalConstant.CODE_N);
          }
          form.get(FccGlobalConstant.FT_BENE_NAME)?.setValue(response.responseData[FccGlobalConstant.HEADER_BENE_NAME]);
          const defaultBeneEmail = this.commonService.isnonEMptyString(response.responseData[FccGlobalConstant.BENE_EMAIL_ID]) ?
            response.responseData[FccGlobalConstant.BENE_EMAIL_ID] : response.responseData[FccGlobalConstant.BENE_EMAIL_ID2];
          form.get('bene_email_1')?.setValue(response.responseData[FccGlobalConstant.BENE_EMAIL_ID]);
          form.get('bene_email_2')?.setValue(response.responseData[FccGlobalConstant.BENE_EMAIL_ID2]);
          form.get('ftEmailAddressText')?.reset();
          this.patchFieldParameters(form.get('ftEmailAddressChips'), { options: [] });
          form.get('ftEmailAddressText')?.updateValueAndValidity();
          this.commonService.beneDefaultEmailId.next(defaultBeneEmail);

          if (form.get(FccGlobalConstant.FT_CURRCODE)) {
            form.get(FccGlobalConstant.FT_CURRCODE).reset();
            form.get(FccGlobalConstant.FT_CURRCODE)['params'][FccGlobalConstant.READONLY] = false;
          }
          form.get(FccGlobalConstant.FT_AMOUNT_FIELD)?.reset();
          form.get(FccGlobalConstant.FT_BENE_ACC)?.setValue(response.responseData[FccGlobalConstant.BENE_ACC]);

          //if debit and credit = PAB
          if (response.responseData.HEADER_BENEFICIARY_PRE_APPROVED === FccGlobalConstant.YES && this.isPAB === FccGlobalConstant.YES) {
            form.get(FccGlobalConstant.FT_BENE_NAME)['params']['shortDescription']
              = `${this.translateService.instant(FccGlobalConstant.FT_PAB_MESSAGE)}`;
            this.setReadOnlyFields(form, [FccGlobalConstant.FT_BENE_CUR_CODE,
            FccGlobalConstant.FT_BENE_ACC, FccGlobalConstant.FT_BENE_NAME], true);
            this.setReadonlyClass(form, [FccGlobalConstant.FT_BENE_ACC, FccGlobalConstant.FT_BENE_NAME],
              FccGlobalConstant.READONLY_INPUT_CLASS);
          }

          //if debit = NonPAB, credit = PAB
          if (response.responseData.HEADER_BENEFICIARY_PRE_APPROVED === FccGlobalConstant.YES && this.isPAB === FccGlobalConstant.NO) {
            this.setReadOnlyFields(form, [FccGlobalConstant.FT_BENE_CUR_CODE, FccGlobalConstant.FT_BENE_ACC,
            FccGlobalConstant.FT_BENE_NAME, FccGlobalConstant.FT_BANK_BRANCH_CODE], false);
            this.setReadonlyClass(form, [FccGlobalConstant.FT_BENE_ACC, FccGlobalConstant.FT_BENE_NAME,
            FccGlobalConstant.FT_BANK_BRANCH_CODE], FccGlobalConstant.EMPTY_STRING);
            this.toggleControl(form, FccGlobalConstant.FT_BANK_BRANCH_CODE_LOOKUP_ICON, true);
            if (form.get(FccGlobalConstant.FT_BENE_NAME)) {
              form.get(FccGlobalConstant.FT_BENE_NAME)['params']['shortDescription']
                = `${this.translateService.instant(FccGlobalConstant.FT_PAB_MESSAGE)}`;
            }
          }

          //if debit, credit NonPAB
          if (response.responseData.HEADER_BENEFICIARY_PRE_APPROVED === FccGlobalConstant.NO && this.isPAB === FccGlobalConstant.NO) {
            this.setReadOnlyFields(form, [FccGlobalConstant.FT_BENE_CUR_CODE, FccGlobalConstant.FT_BENE_ACC,
            FccGlobalConstant.FT_BENE_NAME, FccGlobalConstant.FT_BANK_BRANCH_CODE], false);
            this.setReadonlyClass(form, [FccGlobalConstant.FT_BENE_ACC, FccGlobalConstant.FT_BENE_NAME,
            FccGlobalConstant.FT_BANK_BRANCH_CODE], FccGlobalConstant.EMPTY_STRING);
            this.toggleControl(form, FccGlobalConstant.FT_BANK_BRANCH_CODE_LOOKUP_ICON, true);
            form.get(FccGlobalConstant.FT_BENE_NAME)['params']['shortDescription']
              = FccGlobalConstant.EMPTY_STRING;
          }
          form.get(FccGlobalConstant.FT_BENE_CUR_CODE)?.setValue(response.responseData[FccGlobalConstant.BENE_CUR_CODE]);
          this.patchDropdownValue(FccGlobalConstant.FT_BENE_CUR_CODE, form);
          if (form.get('ftCurCode')) {
            if (form.get('ftCurCode')[FccGlobalConstant.PARAMS]['optionsRestrictionRequired'] === true) {
              this.updateCurrency(form);
            }
          }

          if (form.get('ftBeneWarning')) {
            form.get('ftBeneWarning').setValue(null);
          }

          form.updateValueAndValidity();
        }

        // MT103 customization starts
        if (productCode === FccGlobalConstant.PRODUCT_FT && subProductCode === FccGlobalConstant.FT_MT103 && response.responseData[FccGlobalConstant.BENE_CUR_CODE]) {
          if (form.get(FccGlobalConstant.FT_CURRCODE)) {
            this.refreshFTMT103Currency(form, response.responseData[FccGlobalConstant.BENE_CUR_CODE])
          }
        }
        // MT103 customization ends

        // DOM, MT101, TPT customization starts
        if (productCode === FccGlobalConstant.PRODUCT_FT && (
          [FccGlobalConstant.FT_DOM, FccGlobalConstant.FT_MT101, FccGlobalConstant.FT_TPT].includes(subProductCode)
        ) && response.responseData[FccGlobalConstant.BENE_CUR_CODE]) {
          const beneficiaryCurrency = response.responseData[FccGlobalConstant.BENE_CUR_CODE];
          this.refreshFTCurrOption(form, subProductCode, beneficiaryCurrency, 'select');
        }
        if (subProductCode === FccGlobalConstant.FT_TPT) {
          this.validateTPT(form, FccGlobalConstant.FT_BENE_ACC);
        }
        // DOM, MT101, TPT customization ends
      }
    });
    return false;
  }

  refreshFTMT103Currency(form: FCCFormGroup, beneficiaryCurrency: string) {
    const currencyValue = form.get(FccGlobalConstant.FT_CURRCODE)[FccGlobalConstant.OPTIONS]?.find(x => x.label === beneficiaryCurrency);
    if (currencyValue.value) {
      form.get(FccGlobalConstant.FT_CURRCODE).setValue(currencyValue.value);
      form.get(FccGlobalConstant.FT_CURRCODE)[FccGlobalConstant.PARAMS][FccGlobalConstant.DISABLED] = true;
      form.get(FccGlobalConstant.FT_CURRCODE)[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = true;
      form.get(FccGlobalConstant.FT_CURRCODE).disable();
      if(form.get(FccGlobalConstant.FT_BENE_CUR_CODE) && form.get(FccGlobalConstant.FT_BENE_CUR_CODE)?.value?.label !== currencyValue.value?.label){
        form.get(FccGlobalConstant.FT_BENE_CUR_CODE).setValue(currencyValue.value);
      }
    }
  }

  // DOM, MT101, TPT Refresh customization Start
  refreshFTCurrOption(form: FCCFormGroup, subProductCode: any, beneficiaryCurrency, from: 'select' | 'refresh') {
    if (form.get(FccGlobalConstant.FT_CURRCODE)) {
      if (this.allCurrencies.length < 1) {
        this.allCurrencies = form.get(FccGlobalConstant.FT_CURRCODE)[FccGlobalConstant.OPTIONS];
      }

      const beneficiaryCurrencyValue = this.allCurrencies?.find(x => x.label === beneficiaryCurrency);
      const transferFromCurrency = form.get(FccGlobalConstant.FT_TRANSFER_FROM_ACT_CURRENCY)?.value;
      const transferFromCurrencyValue = this.allCurrencies?.find(x => x.label === transferFromCurrency);

      if (beneficiaryCurrency === transferFromCurrency) {
        form.get(FccGlobalConstant.FT_CURRCODE)[FccGlobalConstant.PARAMS][FccGlobalConstant.DISABLED] = true;
        form.get(FccGlobalConstant.FT_CURRCODE)[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = true;
        form.get(FccGlobalConstant.FT_CURRCODE).disable();
        if (subProductCode !== FccGlobalConstant.FT_TPT) {
          form.get(FccGlobalConstant.FT_CURRCODE).setValue(transferFromCurrencyValue.value);
          const currencyArray = [transferFromCurrencyValue];
          this.patchFieldParameters(form.get(FccGlobalConstant.FT_CURRCODE), { options: currencyArray });
        }
      } else {
        form.get(FccGlobalConstant.FT_CURRCODE)[FccGlobalConstant.PARAMS][FccGlobalConstant.DISABLED] = false;
        form.get(FccGlobalConstant.FT_CURRCODE)[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = false;
        form.get(FccGlobalConstant.FT_CURRCODE).enable();
        if (subProductCode !== FccGlobalConstant.FT_TPT) {
          if (from === 'select') {
            form.get(FccGlobalConstant.FT_CURRCODE).setValue(null);
          }
          const currencyArray = [beneficiaryCurrencyValue, transferFromCurrencyValue];
          this.patchFieldParameters(form.get(FccGlobalConstant.FT_CURRCODE), { options: currencyArray });
        }
      }

    }
  }
  // DOM, MT101, TPT Refresh customization end

  validateTPT(form: FCCFormGroup, accountFieldName: string) {
    const beneAccountNumber = form.get(accountFieldName)?.value;
    // const beneAccountCuurency = form.get(FccGlobalConstant.FT_BENE_CUR_CODE)?.value;

    this.clientCommonService.validateAccount(beneAccountNumber).subscribe(
      (response) => {

        if (response.Status != "OK") {
          this.setAccountValidationError(form, accountFieldName);
        } else {
          this.clearAccNoValidationError(form, accountFieldName);
        }
      },
      () => {
        this.setAccountValidationError(form, accountFieldName);
      }
    );
  }

  setAccountValidationError(form: FCCFormGroup, accountFieldName: string) {
    const accountField = form.get(accountFieldName)
    if (!accountField.errors) {
      const validationError = { invalidAccNo: true };
      form.addFCCValidators(accountFieldName, Validators.compose([() => validationError]), 0);
      accountField.setErrors(validationError);
      accountField.markAsDirty();
      accountField.markAsTouched();
      accountField.updateValueAndValidity();
    }
  }

  clearAccNoValidationError(form: FCCFormGroup, accountFieldName: string) {
    const accountField = form.get(accountFieldName)
    const errors = accountField.errors;
    if (errors && errors.invalidIBANAccNo && Object.keys(errors).length === 1) {
      form.get(accountFieldName).clearValidators();
    }
    if (errors) {
      delete errors.invalidAccNo;
      if (Object.keys(errors).length === 0) {
        accountField.setErrors(null);
      } else {
        accountField.setErrors(errors);
      }
    }
    form.addFCCValidators(accountFieldName, Validators.required, 0);
  }

}
