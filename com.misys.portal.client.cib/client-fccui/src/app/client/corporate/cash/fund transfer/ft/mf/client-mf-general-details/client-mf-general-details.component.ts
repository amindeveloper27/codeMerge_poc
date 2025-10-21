import { DatePipe } from '@angular/common';
import { Component, inject } from '@angular/core';
import { AbstractControl, Validators } from '@angular/forms';
import { HOST_COMPONENT, IntProductComponent, CashCommonDataService, CorporateCommonService, FCCFormGroup, FccGlobalConstantService, FccTaskService, FccGlobalConstant, DropDownAPIService, CurrencyRequest, UserData, ExchangeRateRequest, SessionValidateService, MultiBankService, LcConstant, DropdownObj } from 'fccui';
import moment = require('moment');
import { SelectItem } from 'primeng';
import { ClientCommonService } from 'src/app/client/common/services/client-common.service';
import { ClientFtCashProductService } from '../../services/client-ft-cash-product.service';
import { ClientFtCommonService } from '../../services/client-ft-common.service';

@Component({
  selector: 'app-client-mf-general-details',
  templateUrl: './client-mf-general-details.component.html',
  styleUrls: ['./client-mf-general-details.component.scss'],
  providers: [{ provide: HOST_COMPONENT, useExisting: ClientMfGeneralDetailsComponent }]
})
export class ClientMfGeneralDetailsComponent extends IntProductComponent {
  childProductMode: boolean = false;
  option: any;
  form: FCCFormGroup;
  FT_MF_APPLICANT_ACC = 'ftMfApplicantAcc';
  FT_MF_CREDIT_ACC = 'ftMfCreditAcc';
  FT_CIB_CUSTOMER_NUMBER = 'ftCIBCustomerNumber';
  BANK = 'Bank';
  BUY = 'BUY_MF';
  SELL = 'SELL_MF';
  OPTION_BUY = 'BUY';
  OPTION_SELL = 'SELL';
  OPTION_OBJ = {
    [this.BUY]: this.OPTION_BUY,
    [this.SELL]: this.OPTION_SELL
  }
  FT_FUND = 'ftFund';
  FT_AMT = 'ftAmt';
  FT_CUR_CODE = 'ftCurCode';
  FT_UNIT_PRICE = 'FTUnitPrice';
  FT_UNITS_HELD = 'FTNumberOfUnitsHeld';
  FT_UNITS_SOLD = 'ftNumberOfUnitSold';
  FT_TOTAL_NUMBER = 'FTTotalNumber';
  bankDetails: any;
  refId: string;
  nonNumericCurrencyValidator: any;
  currencyDecimalplacesThree: any;
  currencyDecimalplacesZero: any;
  amountValidationConfig: any;
  productCode: any;
  subProductCode: any;
  childComponentParams: any;
  defaultReference = [];
  defaultReferenceVal;
  defaultReferenceSet = [];
  corporateReferences = [];
  // lcConstant = new LcConstant();
  // readonly = this.lcConstant.readonly;
  // disabled = this.lcConstant.disabled;
  entityName: any;

  curRequest: CurrencyRequest = new CurrencyRequest();
  currency: SelectItem[] = [];
  xchRequest: ExchangeRateRequest = new ExchangeRateRequest();

  MF_FUND_OPTIONS = [];
  nameOrAbbvName: any;
  corporateBanks = [];

  selectCustomerNumbeFirst = 'selectCustomerNumbeFirst';
  InvalidSELLQTY = 'InvalidSELLQTY';
  invalidFundDate = 'invalidFundDate';
  customErrorMessage = 'customErrorMessage';

  EGP = 'EGP';

  protected corporateCommonService = inject(CorporateCommonService);
  protected fccGlobalConstantService = inject(FccGlobalConstantService);
  protected cashCommonDataService = inject(CashCommonDataService);
  protected taskService = inject(FccTaskService);
  protected dropdownAPIService = inject(DropDownAPIService);
  protected sessionValidation = inject(SessionValidateService);
  protected multiBankService = inject(MultiBankService);
  protected datePipe = inject(DatePipe);
  protected clientCommonService = inject(ClientCommonService);

  protected cleintCashFtService = inject(ClientFtCashProductService);
  protected clientftCommonService = inject(ClientFtCommonService);

  ngOnInit(): void {
    super.ngOnInit();
    this.commonService.loadDefaultConfiguration().subscribe(response => {
      if (response) {
        this.nameOrAbbvName = response.TradeIssuingBankNameOrAbbvName;
      }
    });
    this.option = this.commonService.getQueryParametersFromKey('option');
    this.initializeFormGroup();

    this.getCorporateBanks();
    this.getCorporateReferences();

    // this.corporateCommonService.getValues(this.fccGlobalConstantService.corporateBanks).subscribe(response => {
    //   if (response.status === 200) {
    //     this.bankDetails = response.body;
    //     if (this.refId) {
    //       if (this.form && this.form.value && this.form.value.ftAmt && this.form.value[this.FT_CUR_CODE] &&
    //         this.form.value.Bank) {
    //         let amount;
    //         if (this.commonService.isnonEMptyString(this.form.get(FccGlobalConstant.FT_AMOUNT_FIELD).value)) {
    //           amount = this.form.get(FccGlobalConstant.FT_AMOUNT_FIELD).value;
    //           amount = amount.replace(/,/g, '');
    //           amount = parseInt(amount).toString();
    //         }
    //         this.getCutoffTime(this.form.value[this.FT_CUR_CODE].shortName, amount, this.form.value.Bank.shortName);
    //       }
    //     }
    //   }
    // });
  }

  // Below work done for customer number(Isser Reference).
  onClickFtEntity(event: any) {
    if (event?.value) {
      this.form.get(FccGlobalConstant.FT_BANK).setValue(null);
      this.form.get(FccGlobalConstant.FT_ENTITY).setValue(event.value);
      this.form.get(FccGlobalConstant.FT_ENTITY_NAME).setValue(event?.value?.name);
      this.form.get(FccGlobalConstant.FT_BANK)[FccGlobalConstant.PARAMS][FccGlobalConstant.DISABLED] = false;
      this.form = this.cashCommonDataService.loadBankList(this.form, FccGlobalConstant.FT_BANK, FccGlobalConstant.FT_ENTITY, false);
      this.form.updateValueAndValidity();
      this.taskService.setTaskEntity(event.value);

      const entity = this.form.get(FccGlobalConstant.FT_ENTITY).value;
      this.multiBankService.setCurrentEntity(entity.shortName);
      this.getCorporateBanks();
      this.getCorporateReferences();
    }
  }

  getCorporateBanks() {
    this.setBankNameList();
    const defaultFirst = (this.corporateBanks && this.corporateBanks.length === 1) ? true : false;
    const val = this.dropdownAPIService.getInputDropdownValue(this.corporateBanks,
      this.BANK, this.form, defaultFirst);
    const valObj: DropdownObj = { label: "", value: "" };
    const valueDisplayed = this.dropdownAPIService
      .getDropDownFilterValueObj(this.corporateBanks, this.BANK, this.form);
    valObj.label = valueDisplayed == undefined ? '' : valueDisplayed[FccGlobalConstant.LABEL];
    valObj.value = valueDisplayed == undefined ? '' : valueDisplayed[FccGlobalConstant.VALUE];
    if (val && this.commonService.isnonEMptyString(val)) {
      this.form.get(this.BANK).setValue(valObj.value);
    }
    this.patchFieldParameters(this.form.get(this.BANK), { options: this.corporateBanks });
    if (val && this.commonService.isnonEMptyString(val)) {
      this.form.get(this.BANK).setValue(val);
    }
    if (this.corporateBanks.length === 1) {
      this.form.get(this.BANK)[FccGlobalConstant.PARAMS][FccGlobalConstant.DISABLED] = true;
    } else {
      this.form.get(this.BANK)[FccGlobalConstant.PARAMS][FccGlobalConstant.DISABLED] = false;
    }
    if (val && this.commonService.isnonEMptyString(val)) {
      this.multiBankService.setCurrentBank(val);
    }
    if (this.taskService.getTaskBank()) {
      if (this.corporateBanks && this.corporateBanks.length === 1) {
        this.form.get(this.BANK).setValue(this.taskService.getTaskBank().value);
        this.multiBankService.setCurrentBank(this.taskService.getTaskBank().value);
      } else if (this.corporateBanks && this.corporateBanks.length > 1
        && valObj.value && this.commonService.isnonEMptyString(valObj.value)) {
        const filteredBank = this.corporateBanks.filter(rec => rec.value === valObj.value);
        if (filteredBank && filteredBank.length > 0) {
          this.taskService.setTaskBank(filteredBank[0]);
          this.form.get(this.BANK).setValue(this.taskService.getTaskBank().value);
          this.multiBankService.setCurrentBank(this.taskService.getTaskBank().value);
        }
      }
    } else {
      // Creating issue in case of multibank customer. So checking multibank and if not setting first as default
      if (valObj.value && this.commonService.isnonEMptyString(valObj.value)) {
        const filteredBank = this.corporateBanks.filter(rec => rec.value === valObj.value);
        if (filteredBank && filteredBank.length > 0) {
          this.taskService.setTaskBank(filteredBank[0]);
        } else if (this.corporateBanks && this.corporateBanks.length === 1) {
          this.taskService.setTaskBank(this.corporateBanks[0]);
        }
      } else if (this.corporateBanks && this.corporateBanks.length === 1) {
        this.taskService.setTaskBank(this.corporateBanks[0]);
      }
    }
    // if (this.commonService.getUserDateTimezone() &&
    //   this.commonService.getUserDateTimezone().getValue() &&
    //   this.commonService.getUserDateTimezone().getValue() !== this.taskService.getTaskBank()?.timezone) {
    //   this.form.get('bankTimezoneMessage')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
    // } else {
    //   this.form.get('bankTimezoneMessage')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
    // }
    if (this.tnxTypeCode && this.tnxTypeCode === FccGlobalConstant.N002_AMEND
      && this.form.get(this.BANK).value !== FccGlobalConstant.EMPTY_STRING) {
      this.patchFieldParameters(this.form.get(this.BANK), { amendPersistenceSave: true });
      const valueDisplayed = this.dropdownAPIService.getDropDownFilterValueObj(this.corporateBanks, this.BANK, this.form);
      if (valueDisplayed) {
        this.form.get(this.BANK).setValue(valueDisplayed[FccGlobalConstant.LABEL]);
      }

    }
    if (this.mode === FccGlobalConstant.VIEW && (this.operation === FccGlobalConstant.LIST_INQUIRY
      || this.operation === FccGlobalConstant.PREVIEW) && this.corporateBanks.length > 0) {
      const valObj: DropdownObj = { label: "", value: "" };
      const valueDisplayed = this.dropdownAPIService
        .getDropDownFilterValueObj(this.corporateBanks, this.BANK, this.form);
      if (valueDisplayed !== undefined && valueDisplayed[FccGlobalConstant.LABEL] !== undefined) {
        valObj.label = valueDisplayed[FccGlobalConstant.LABEL];
        if (valObj) {
          this.form.get(this.BANK).setValue(valObj.label);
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

  getCorporateReferences() {
    this.patchFieldParameters(this.form.get(this.FT_CIB_CUSTOMER_NUMBER), { options: [] });
    if (this.entityName === '') {
      this.form.get(this.FT_CIB_CUSTOMER_NUMBER)[this.params][FccGlobalConstant.READONLY] = true;
    } else {
      this.form.get(this.FT_CIB_CUSTOMER_NUMBER)[this.params][FccGlobalConstant.READONLY] = false;
    }
    if (this.option !== FccGlobalConstant.TEMPLATE) {
      this.form.get(this.FT_CIB_CUSTOMER_NUMBER)[this.params][FccGlobalConstant.REQUIRED] = true;
    } else {
      this.form.get(this.FT_CIB_CUSTOMER_NUMBER)[this.params][FccGlobalConstant.REQUIRED] = false;
      this.form.get(this.FT_CIB_CUSTOMER_NUMBER).setErrors(null);
      this.form.get(this.FT_CIB_CUSTOMER_NUMBER).clearValidators();
    }
    this.setFtCIBCustomerNumber();
  }

  setFtCIBCustomerNumber() {
    this.corporateReferences = [];
    this.defaultReference = [];
    this.defaultReferenceSet = [];
    let isDefaultRef = false;
    const defaultRef = this.commonService.corporateDetails;
    const referenceList = this.multiBankService.getReferenceList();
    if (this.commonService.isNonEmptyValue(defaultRef)) {
      Object.keys(defaultRef).forEach(ref => {
        if (ref === 'references') {
          this.defaultReference.push(defaultRef.references);
        }
      });
      this.defaultReference.forEach(ref => {
        for (const value of ref) {
          if (value.defaultReference) {
            this.defaultReferenceVal = value.reference;
          }
        }
      });
    }
    referenceList.forEach(reference => {
      this.corporateReferences.push(reference);
      this.corporateReferences.forEach(ref => {
        Object.keys(ref).forEach(value => {
          if (this.form.get(this.FT_CIB_CUSTOMER_NUMBER) && this.form.get(this.FT_CIB_CUSTOMER_NUMBER).value !== '') {
            return isDefaultRef = false;
          }
          else if (this.commonService.isNonEmptyValue(this.defaultReference) && ref.value === this.defaultReferenceVal) {
            isDefaultRef = true;
            return this.defaultReferenceSet.push(ref);
          }
        });
      });
    });
    const isDefaultFirst = this.corporateReferences.length === FccGlobalConstant.LENGTH_1;
    let val;
    if (isDefaultRef) {
      val = this.dropdownAPIService.
        getInputDropdownValue(this.defaultReferenceSet, this.FT_CIB_CUSTOMER_NUMBER, this.form, isDefaultRef);
    } else {
      val = this.dropdownAPIService.
        getInputDropdownValue(this.corporateReferences, this.FT_CIB_CUSTOMER_NUMBER, this.form, isDefaultFirst);
    }
    this.patchFieldParameters(this.form.get(this.FT_CIB_CUSTOMER_NUMBER), { options: this.corporateReferences });
    val = this.multiBankService.updateRefonEntityChange && !isDefaultFirst ? '' : val;
    this.form.get(this.FT_CIB_CUSTOMER_NUMBER).setValue(val);
    if (this.corporateReferences.length === 1) {
      this.form.get(this.FT_CIB_CUSTOMER_NUMBER)[this.params][FccGlobalConstant.DISABLED] = true;
    } else {
      this.form.get(this.FT_CIB_CUSTOMER_NUMBER)[this.params][FccGlobalConstant.DISABLED] = false;
    }
    if (this.mode == FccGlobalConstant.VIEW && this.operation == FccGlobalConstant.LIST_INQUIRY ||
      this.operation == FccGlobalConstant.PREVIEW) {
      const valObj: DropdownObj = { label: "", value: "" };
      const valueDisplayed = this.dropdownAPIService
        .getDropDownFilterValueObj(this.corporateReferences, this.FT_CIB_CUSTOMER_NUMBER, this.form);
      valObj.label = valueDisplayed ? valueDisplayed[FccGlobalConstant.LABEL] : '';
      if (valObj) {
        this.form.get(this.FT_CIB_CUSTOMER_NUMBER).setValue(valObj.label);
        if (this.stateService
          .getSectionData(FccGlobalConstant.TF_APPLICANT_BANK_DETAILS_SECTION, undefined, false, FccGlobalConstant.EVENT_STATE)) {
          this.stateService.getSectionData(FccGlobalConstant.TF_APPLICANT_BANK_DETAILS_SECTION, undefined, false, FccGlobalConstant.EVENT_STATE)
            .get(this.FT_CIB_CUSTOMER_NUMBER).setValue(valObj.label);
        }
      }
    }
  }
  // Customer Number work ends

  initializeFormGroup() {
    const sectionName = 'mfGeneralDetails';
    this.form = this.stateService.getSectionData(sectionName);
    this.clientCommonService.upgradeControlsToClientFCC(this.form, [this.FT_FUND, this.FT_UNITS_SOLD]);
    this.refId = this.commonService.referenceId
    if (!this.refId) {
      this.form.markAsUntouched();
      this.form.setErrors(null);
    }
    this.form = this.cashCommonDataService.loadEntity(this.form, FccGlobalConstant.FT_ENTITY, FccGlobalConstant.FT_BANK);
    this.initializeFields();
  }

  initializeFields() {
    this.xchRequest.userData = new UserData();
    this.xchRequest.userData.userSelectedLanguage = FccGlobalConstant.LANGUAGE_EN;
    this.curRequest.userData = this.xchRequest.userData;
    this.getCurrencyDetail();
    const currentDate = new Date();
    this.form.get('ftTransferDate').setValue(currentDate);
    this.MF_FUND_OPTIONS = [
      { value: "2", label: this.translateService.instant("FUND_MF_FND_OSL") },
      { value: "3", label: this.translateService.instant("FUND_MF_ISTET") },
      { value: "4", label: this.translateService.instant("FUND_MF_LNG_AMN") },
      { value: "5", label: this.translateService.instant("FUND_MF_LNG_HEMY") },
      { value: "6", label: this.translateService.instant("FUND_MF_LNG_THAB") },
      { value: "7", label: this.translateService.instant("FUND_MF_LNG_MISR") },
      { value: "8", label: this.translateService.instant("FUND_MF_LNG_TAKA") }
    ]
    this.patchFieldParameters(this.form.get(this.FT_FUND), { options: this.MF_FUND_OPTIONS });
    if (this.option && this.form.get('ftMfMode')) {
      this.form.get('ftMfMode').setValue(this.OPTION_OBJ[this.option]);
    }

    if (this.option === this.BUY) {
      /** Toggle Buy Fields */
      this.toggleBuyFields(true);
      /** Toggle Sell Fields */
      this.toggleSellFields(false);

    } else if (this.option === this.SELL) {
      /** Toggle Sell Fields */
      this.toggleSellFields(true);
      /** Toggle Buy Fields */
      this.toggleBuyFields(false);
    }
    this.form.get('ftType').setValue("01");
    this.form.get('ftBeneficiaryCurCode').setValue("USD");
    this.form.get('productType').setValue(this.subProductCode);
  }

  toggleBuyFields(toggle: boolean) {
    /**
     * Render Buy Fields
    */
    this.form.get(this.FT_MF_APPLICANT_ACC)[this.params][FccGlobalConstant.RENDERED] = toggle;
    this.form.get('ftMfApplicantAccIcons')[this.params][FccGlobalConstant.RENDERED] = toggle;
    this.form.get('ftAvailableBalance')[this.params][FccGlobalConstant.RENDERED] = toggle;
    this.form.get(this.FT_CUR_CODE)[this.params][FccGlobalConstant.RENDERED] = toggle;
    this.form.get(this.FT_AMT)[this.params][FccGlobalConstant.RENDERED] = toggle;
    this.form.get(this.FT_TOTAL_NUMBER)[this.params][FccGlobalConstant.RENDERED] = toggle;
    /**
     * Required buy fields
    */
    this.form.get(this.FT_MF_APPLICANT_ACC)[this.params][FccGlobalConstant.REQUIRED] = toggle;
    this.form.get(this.FT_CUR_CODE)[this.params][FccGlobalConstant.REQUIRED] = toggle;
    this.form.get(this.FT_AMT)[this.params][FccGlobalConstant.REQUIRED] = toggle;
    this.form.get(this.FT_TOTAL_NUMBER)[this.params][FccGlobalConstant.REQUIRED] = toggle;
  }

  toggleSellFields(toggle: boolean) {
    /**
     * Render sell fields
    */
    this.form.get(this.FT_MF_CREDIT_ACC)[this.params][FccGlobalConstant.RENDERED] = toggle;
    this.form.get('ftMfCreditAccIcons')[this.params][FccGlobalConstant.RENDERED] = toggle;
    this.form.get(this.FT_UNITS_SOLD)[this.params][FccGlobalConstant.RENDERED] = toggle;
    this.form.get(this.FT_UNITS_HELD)[this.params][FccGlobalConstant.RENDERED] = toggle;
    /**
     * Required sell fields
    */
    this.form.get(this.FT_MF_CREDIT_ACC)[this.params][FccGlobalConstant.REQUIRED] = toggle;
    this.form.get(this.FT_UNITS_SOLD)[this.params][FccGlobalConstant.REQUIRED] = toggle;
    this.form.get(this.FT_UNITS_HELD)[this.params][FccGlobalConstant.REQUIRED] = toggle;
  }

  onClickFtCIBCustomerNumber() {
    if (this.option === this.SELL) {
      this.onClickFtFund();
    }

    if (this.form.get(this.FT_MF_APPLICANT_ACC)?.value) {
      this.form.get(this.FT_MF_APPLICANT_ACC).setValue(null);
    }
    if (this.form.get(this.FT_MF_CREDIT_ACC)?.value) {
      this.form.get(this.FT_MF_CREDIT_ACC).setValue(null);
    }
  }

  onClickFtFund() {
    if (this.form.get(this.FT_FUND).value) {
      const selectedFund = this.form.get(this.FT_FUND).value;

      if (this.option === this.BUY) {
        this.showFundUnitPrice(selectedFund)

      } else if (this.option === this.SELL) {
        this.showMFDetails(selectedFund);
      }
    } else {
      this.clientCommonService.removeError(this.form.get(this.FT_FUND), this.customErrorMessage);
    }
  }

  showFundUnitPrice(selectedFund) {
    this.clientCommonService.getUnitPrice(selectedFund).subscribe(res => {
      let displayMessage = '';
      if (res.error_MSG != null) {
        displayMessage = res.error_MSG;
        this.form.get(this.FT_UNIT_PRICE).setValue('');
        this.form.get(this.FT_FUND).setValue('');
        this.form.get(this.FT_FUND).setErrors({ [this.customErrorMessage]: { errorMessage: displayMessage } });
      } else if (res.Fund_Available === "false") {
        this.form.get(this.FT_UNIT_PRICE).setValue('');
        this.form.get(this.FT_FUND).setValue('');
        this.form.get(this.FT_FUND).setErrors({ [this.customErrorMessage]: { errorMessage: this.invalidFundDate } });
      } else {
        this.form.get(this.FT_UNIT_PRICE).setValue(res.MFType_UP);
      }
      this.form.get(this.FT_TOTAL_NUMBER).setValue('');
      this.form.get(this.FT_AMT).setValue('');
    })
  }

  showMFDetails(selectedFund) {
    let Fund: AbstractControl;
    let UnitPrice: AbstractControl;
    let UnitsHeld: AbstractControl;
    let UnitsSold: AbstractControl;
    if (this.form.get(this.FT_FUND)) {
      Fund = this.form.get(this.FT_FUND);
    }
    if (this.form.get(this.FT_UNIT_PRICE)) {
      UnitPrice = this.form.get(this.FT_UNIT_PRICE);
    }
    if (this.form.get(this.FT_UNITS_HELD)) {
      UnitsHeld = this.form.get(this.FT_UNITS_HELD);
    }
    if (this.form.get(this.FT_UNITS_SOLD)) {
      UnitsSold = this.form.get(this.FT_UNITS_SOLD);
    }
    const Cust_ref_id = this.form.get(this.FT_CIB_CUSTOMER_NUMBER)?.value;
    if (Cust_ref_id) {
      this.clientCommonService.getFundDetails({ Cust_ref_id, Fund_mf_sell: selectedFund }).subscribe(response => {
        let displayMessage = '';
        if (response.valid === false) {
          displayMessage = response.error_MSG;

          Fund.setValue("");
          UnitPrice.setValue("");
          UnitsHeld.setValue("");
          UnitsSold.setValue("");

          Fund.setErrors({ [this.customErrorMessage]: { errorMessage: displayMessage } });
        } else {
          UnitPrice.setValue(response.MFType_UP);
          UnitsHeld.setValue(response.MFType_UH);
        }
      })
    } else {
      Fund.setValue("");
      Fund.setErrors({ [this.customErrorMessage]: { errorMessage: this.selectCustomerNumbeFirst } });
    }
  }

  onChangeFtNumberOfUnitSold() {
    if(this.form.get(this.FT_UNITS_SOLD)?.value){
      this.validateSellMF();
    }
  }

  onChangeFtAmt() {
    var TotalNumber;
    var UnitPrice;
    var MFAmount;
    if (this.form.get(this.FT_UNIT_PRICE)) {
      UnitPrice = this.form.get(this.FT_UNIT_PRICE)?.value;
    }
    if (this.form.get(this.FT_AMT)) {
      MFAmount = this.form.get(this.FT_AMT).value;
    }
    TotalNumber = Math.floor(MFAmount / UnitPrice);
    this.form.get(this.FT_TOTAL_NUMBER).setValue(TotalNumber);
  }

  validateSellMF() {
    let UnitsHeld: AbstractControl;
    let UnitsSold: AbstractControl;
    if (this.option == this.SELL) {
      if (this.form.get(this.FT_UNITS_HELD)) {
        UnitsHeld = this.form.get(this.FT_UNITS_HELD);
      }
      if (this.form.get(this.FT_UNITS_SOLD)) {
        UnitsSold = this.form.get(this.FT_UNITS_SOLD);
      }
      if (Number(UnitsHeld.value) < Number(UnitsSold.value)) {
        UnitsSold.setValue("");
        UnitsSold.setErrors({ [this.customErrorMessage]: { errorMessage: this.InvalidSELLQTY } });
      } else if (this.form.get(this.FT_AMT) && UnitsSold.value) {

        // Below code is written due to ft amt is required in backend to submit ft but ft amt is not available in production for MF sell.
        const unitPrice = this.form.get(this.FT_UNIT_PRICE);
        if (unitPrice?.value) {
          const totalAmount = Number(unitPrice.value) * Number(UnitsSold.value);
          this.form.get(this.FT_AMT).setValue(totalAmount);
          this.onBlurFtAmt();
        }
      }
    }
  }

  toTitleCase(value) {
    return value.replace(
      /\w\S*/g,
      (txt) => txt.charAt(0).toUpperCase() + txt.substr(1).toLowerCase()
    );
  }

  getCurrencyDetail() {
    const mode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.MODE);
    if (this.form.get(this.FT_CUR_CODE)[FccGlobalConstant.OPTIONS] && this.form.get(this.FT_CUR_CODE)[FccGlobalConstant.OPTIONS].length === 0
      && this.currency?.length === 0) {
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
            this.commonService.setCurrencyDetails(this.currency);
            if (this.form.get(this.FT_CUR_CODE)[FccGlobalConstant.OPTIONS].length === 0) {
              this.patchFieldParameters(this.form.get(this.FT_CUR_CODE), { options: this.currency });
            }
          }

          const valObj = this.currency?.find(x => x.label === this.EGP);
          if (valObj) {
            this.form.get(this.FT_CUR_CODE).patchValue(valObj[`value`]);
            if (mode == FccGlobalConstant.DRAFT_OPTION || (this.childProductMode && mode == FccGlobalConstant.INITIATE)) {
              this.form = this.cashCommonDataService.updateCurrency(this.form);
              this.commonService.onChangeFtCurrency.next(valObj[`value`]);
            }
          }

          // if (this.form.get(this.FT_CUR_CODE).value !== FccGlobalConstant.EMPTY_STRING) {
          //   const valObj = this.dropdownAPIService.getDropDownFilterValueObj(this.currency, this.FT_CUR_CODE, this.form);
          //   if (valObj) {
          //     this.form.get(this.FT_CUR_CODE).patchValue(valObj[`value`]);
          //     if (mode == FccGlobalConstant.DRAFT_OPTION || (this.childProductMode && mode == FccGlobalConstant.INITIATE)) {
          //       this.form = this.cashCommonDataService.updateCurrency(this.form);
          //       this.commonService.onChangeFtCurrency.next(valObj[`value`]);
          //     }
          //   }
          // }
        });
    }
  }

  onClickFtMfApplicantAccIcons(_event: any) {
    this.cashCommonDataService.getTransferFromLookup(this.form, this.childProductMode, this.FT_MF_APPLICANT_ACC);
  }
  onClickFtMfCreditAccIcons(_event: any) {
    this.cashCommonDataService.getTransferFromLookup(this.form, this.childProductMode, this.FT_MF_CREDIT_ACC);
  }
  onKeyupFtMfApplicantAccIcons(event: any) {
    const keycodeIs = event.which || event.keyCode;
    if (keycodeIs === FccGlobalConstant.LENGTH_13) {
      this.onClickFtMfApplicantAccIcons(event);
      this.onClickFtMfCreditAccIcons(event)
    }
  }

  checkFTAmt() {
    const amountVal = this.form?.get(FccGlobalConstant.FT_AMOUNT_FIELD).value;
    if (!this.commonService.isnonEMptyString(amountVal)) {
      this.form.get(FccGlobalConstant.FT_AMOUNT_FIELD).setErrors({ required: true });
      this.form.get(FccGlobalConstant.FT_AMOUNT_FIELD).updateValueAndValidity();
    }
    this.form.updateValueAndValidity();
  }

  onBlurFtAmt() {
    let currCode = null;
    let bankAbbvName = null;
    let amount = null;
    if (this.commonService.isnonEMptyString(this.form.get(FccGlobalConstant.FT_CURRCODE).value.label)) {
      currCode = this.form.get(FccGlobalConstant.FT_CURRCODE).value.label;
    }
    if (this.nonNumericCurrencyValidator) {
      if (!this.commonService.isValidAmountValue(this.form, FccGlobalConstant.FT_AMOUNT_FIELD,
        this.form.get(FccGlobalConstant.FT_AMOUNT_FIELD).value, currCode, this.currencyDecimalplacesZero,
        this.currencyDecimalplacesThree)) {
        return;
      }
      this.form.addFCCValidators(FccGlobalConstant.FT_AMOUNT_FIELD,
        Validators.compose([Validators.required, Validators.pattern(this.commonService.getRegexBasedOnlanguage())]), 0);
      this.checkFTAmt();
    }
    if (this.commonService.isnonEMptyString(this.form.get(FccGlobalConstant.FT_ENTITY).value.label)) {
      bankAbbvName = this.form.get(FccGlobalConstant.FT_BANK).value?.label;
    }

    if (this.commonService.isnonEMptyString(this.form.get(FccGlobalConstant.FT_AMOUNT_FIELD).value)) {
      amount = this.form.get(FccGlobalConstant.FT_AMOUNT_FIELD).value;
      amount = amount.replace(/,/g, '');
      amount = parseInt(amount).toString();
    }
    if (amount && currCode) {
      // this.getCutoffTime(currCode, amount, bankAbbvName);
    }

    /**
     * Using cleintCashFtService instead of cashFtService as core service is not been exported from fccui.
    */
    this.cleintCashFtService.onBlurAmt(this.form, FccGlobalConstant.FT_AMOUNT_FIELD);
    this.setAmountLengthValidator(FccGlobalConstant.FT_AMOUNT_FIELD);
    this.validateMaxAmount();
  }

  validateMaxAmount() {
    /**
     * Using cleintCashFtService instead of cashFtService as core service is not been exported from fccui.
    */
    this.clientftCommonService.validateMaxAmount(this.form, this.amountValidationConfig,
      this.currencyDecimalplacesThree, this.currencyDecimalplacesZero);
    this.form.get(FccGlobalConstant.FT_AMOUNT_FIELD)?.updateValueAndValidity();
  }

  // getCutoffTime(currCode, amount, bankAbbvName) {
  //   const bulkrefId = 'bulkRefId';
  //   this.cashCommonDataService.getHolidayCutoff(currCode, amount, this.productCode, this.subProductCode, bankAbbvName,
  //     this.bankDetails.timezone).subscribe((response) => {
  //       let cutOffTime;
  //       if (response && response.time && !this.childProductMode) {
  //         const timeZone = this.bankDetails.bankTimezone ? this.bankDetails.bankTimezone : this.bankDetails.timezone;
  //         cutOffTime = response.time.split(':')
  //           .map((item) => item.length == 1 ? FccGlobalConstant.ZERO_STRING + item : item).join(':');
  //         this.form.get(FccGlobalConstant.FT_NOTE)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
  //         this.form.get(FccGlobalConstant.FT_NOTE).setValue(`${this.translateService.instant(FccGlobalConstant.FT_NOTE,
  //           {
  //             cutOffTime: `${moment().tz(timeZone).
  //               format(FccGlobalConstant.DATE_FORMAT_1.toUpperCase())} ${cutOffTime}
  //         ${moment().tz(timeZone).format('z')}`
  //           })}`);
  //         if (this.childComponentParams && this.childComponentParams[bulkrefId]) {
  //           this.form.get('fiveSpace01')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
  //         }
  //       } else {
  //         this.form.get(FccGlobalConstant.FT_NOTE)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
  //         this.form.get(FccGlobalConstant.FT_NOTE).setValue(null);
  //         // Below code added for MPS-77615 commenting for space issue 
  //         // if(this.childComponentParams && this.childComponentParams[bulkrefId] && 
  //         //   this.form.get(FccGlobalConstant.FT_NOTE)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] == false){
  //         //   this.form.get('fiveSpace01')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
  //         // }
  //       }
  //       this.form.updateValueAndValidity();
  //     });
  // }

}
