import { AfterViewInit, Component, OnInit } from '@angular/core';
import { Validators } from '@angular/forms';
import { TranslateService } from '@ngx-translate/core';
import { ConfirmationService, DynamicDialogRef } from 'primeng';
import { FCCFormGroup } from '../../../../../../base/model/fcc-control.model';
import { FccBusinessConstantsService } from '../../../../../../common/core/fcc-business-constants.service';
import { FccGlobalConstant } from '../../../../../../common/core/fcc-global-constants';
import { CodeData } from '../../../../../../common/model/codeData';
import { CommonService } from '../../../../../../common/services/common.service';
import { EventEmitterService } from '../../../../../../common/services/event-emitter-service';
import { ResolverService } from '../../../../../../common/services/resolver.service';
import { SearchLayoutService } from '../../../../../../common/services/search-layout.service';
import { LeftSectionService } from '../../../../../common/services/leftSection.service';
import { ProductStateService } from '../../../../lc/common/services/product-state.service';
import { CustomCommasInCurrenciesPipe } from '../../../../lc/initiation/pipes/custom-commas-in-currencies.pipe';
import { FilelistService } from '../../../../lc/initiation/services/filelist.service';
import { FccTradeFieldConstants } from './../../../../common/fcc-trade-field-constants';
import { UtilityService } from '../../../../lc/initiation/services/utility.service';
import { UiProductComponent } from '../ui-product/ui-product.component';
import { UiService } from '../../../common/services/ui-service';
import { CurrencyConverterPipe } from '../../../../lc/initiation/pipes/currency-converter.pipe';
import { UiProductService } from '../../../services/ui-product.service';
import { HOST_COMPONENT } from './../../../../../../shared/FCCform/form/form-resolver/form-resolver.directive';

@Component({
  selector: 'app-ui-cu-general-details',
  templateUrl: './ui-cu-general-details.component.html',
  styleUrls: ['./ui-cu-general-details.component.scss'],
  providers: [{ provide: HOST_COMPONENT, useExisting: UiCuGeneralDetailsComponent }]
})
export class UiCuGeneralDetailsComponent extends UiProductComponent implements OnInit, AfterViewInit {
  [x: string]: any;

  form: FCCFormGroup;
  swiftZChar;
  swiftXChar;
  module = ``;
  codeDataRequest = new CodeData();
  modeOfTransmission: any;
  option: any;
  maxLength;
  fetchMode: any;
  cuTransferConditionsField;
  constructor(protected translateService: TranslateService, protected eventEmitterService: EventEmitterService,
              protected productStateService: ProductStateService, protected commonService: CommonService,
              protected leftSectionService: LeftSectionService, protected confirmationService: ConfirmationService,
              protected customCommasInCurrenciesPipe: CustomCommasInCurrenciesPipe, protected searchLayoutService: SearchLayoutService,
              protected utilityService: UtilityService, protected resolverService: ResolverService, protected uiService: UiService,
              protected fileArray: FilelistService, protected dialogRef: DynamicDialogRef,
              protected currencyConverterPipe: CurrencyConverterPipe, protected uiProductService: UiProductService) {
    super(eventEmitterService, productStateService, commonService, translateService, confirmationService,
      customCommasInCurrenciesPipe, searchLayoutService, utilityService, resolverService, fileArray, dialogRef, currencyConverterPipe,
      uiProductService);
}

  ngOnInit(): void {
    super.ngOnInit();
    this.modeOfTransmission = this.productStateService
    .getSectionData(
      FccGlobalConstant.UI_GENERAL_DETAIL,
      undefined,
      this.isMasterRequired
    ).get("advSendMode").value;
    this.initializeFormGroup();
    this.tnxTypeCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.TNX_TYPE_CODE);
    this.option = this.commonService.getQueryParametersFromKey(FccGlobalConstant.OPTION);
    this.fetchMode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.MODE);

    this.initializeDropdownValues();


    this.onClickCuSubProductCode();
    if (this.tnxTypeCode !== FccGlobalConstant.N002_AMEND) {
      this.onClickCuExpDateTypeCode();
    }
    this.onClickCuEffectiveDateTypeCode();
}
  initializeFormGroup() {
    const form = this.parentForm.controls[this.controlName];
    if (form !== null) {
      this.form = form as FCCFormGroup;
    }
    /**
     * Fetching from one time loaded properties.
     */
    if (this.commonService.getConfigurations()) {
      this.swiftZChar = this.commonService.getConfigurations()['swiftZChar'];
      this.swiftXChar = this.commonService.getConfigurations()['swiftXCharacterSet'];
    } else {
      this.commonService.loadDefaultConfiguration().subscribe(response => {
        if (response) {
          this.swiftZChar = response.swiftZChar;
          this.swiftXChar = response.swiftXCharacterSet;
        }
      });
    }
    this.cuTransferConditionsField = this.form.get('cuNarrativeTransferConditions');
    if (this.cuTransferConditionsField) {
      this.maxLength = this.cuTransferConditionsField[this.params]['maxlength'];
    }
    this.validateCuNarrativeTransferConditions();
  }

  onClickCuEffectiveDateTypeCode() {
    // show cuEffectiveDateTypeDetails field , when 04 is selected.
    if (this.form.get(FccTradeFieldConstants.CU_EFFECTIVE_DATE) && this.form.get(FccTradeFieldConstants.CU_EFFECTIVE_DATE).value === '99') {
      this.toggleControls(this.form, ['cuEffectiveDateTypeDetails'], true);
      this.togglePreviewScreen(this.form, [FccTradeFieldConstants.CU_EFFECTIVE_DATE], false);
      if (this.fetchMode === FccGlobalConstant.VIEW) {
        this.togglePreviewScreen(this.form, [FccTradeFieldConstants.CU_EFFECTIVE_DATE], true);
      }
    } else if ((this.tnxTypeCode === FccGlobalConstant.N002_AMEND && this.form.get(FccTradeFieldConstants.CU_EFFECTIVE_DATE) &&
      this.form.get(FccTradeFieldConstants.CU_EFFECTIVE_DATE).value[0] !== undefined &&
      this.form.get(FccTradeFieldConstants.CU_EFFECTIVE_DATE).value[0].value === '99')) {
      this.form.get(FccTradeFieldConstants.CU_EFFECTIVE_DATE_TYPE_DETAILS)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
      this.form.get(FccTradeFieldConstants.CU_EFFECTIVE_DATE_TYPE_CODE_LABEL)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
      this.togglePreviewScreen(this.form, [FccTradeFieldConstants.CU_EFFECTIVE_DATE], false);
    } else {
      this.toggleControls(this.form, ['cuEffectiveDateTypeDetails'], false);

    }
    this.onClickCuEffectiveDateTypeDetails();
  }
  onClickCuEffectiveDateTypeDetails() {
    let effectiveDate = this.form.get('cuEffectiveDateTypeDetails').value;
    let expDate: any;
    if (this.form.get('cuExpDate')) {
      expDate = this.form.get('cuExpDate').value;
      if (this.tnxTypeCode === FccGlobalConstant.N002_AMEND) {
        effectiveDate = this.utilityService.getDateFromAnyFormat(effectiveDate);
        expDate = this.utilityService.getDateFromAnyFormat(expDate);
      }
      if(this.tnxTypeCode !== FccGlobalConstant.N002_AMEND) {
      if (this.form.get('cuEffectiveDateTypeCode') && (this.form.get('cuEffectiveDateTypeCode').value === '99' )) {
      this.uiService.calculateCuExpiryDate(effectiveDate, expDate, this.form.get('cuExpDate'));
      } else {
        this.uiService.calculateCuExpiryDate('', expDate, this.form.get('cuExpDate'));
      }
    }
    }
   }

  onBlurCuNarrativeTransferConditions() {
    this.validateCuNarrativeTransferConditions();
   }

  onFocusCuNarrativeTransferConditions() {
    this.validateCuNarrativeTransferConditions();
  }

  onKeyupCuNarrativeTransferConditions() {
    this.validateCuNarrativeTransferConditions();
  }

  onKeydownCuNarrativeTransferConditions() {
    this.validateCuNarrativeTransferConditions();
  }

  onClickCuExpDate() {
    this.onClickCuEffectiveDateTypeDetails();
  }

  validateCuNarrativeTransferConditions() {
   if (this.cuTransferConditionsField) {
    const count = this.cuTransferConditionsField[this.params]['enteredCharCount'];
    const length = this.cuTransferConditionsField[this.params]['maxlength'];

    if (count > length) {
      const validationError = { maxlength: { actualLength: count, requiredLength: length } };
      this.form.addFCCValidators('cuNarrativeTransferConditions', Validators.compose([() => validationError]), 0);
      this.cuTransferConditionsField.setErrors({ maxlength: true });
    } else if (this.cuTransferConditionsField?.errors) {
      this.cuTransferConditionsField?.clearValidators();
      this.cuTransferConditionsField?.setErrors(null);
    }
    /**
     * Set Z char validation if SWIFT mode of transmission.
     */
    if (this.modeOfTransmission === FccBusinessConstantsService.SWIFT) {
      this.form.addFCCValidators('cuNarrativeTransferConditions', Validators.pattern(this.swiftZChar), 0);
    }

    if (this.commonService.isEmptyValue(this.cuTransferConditionsField.value) ||
      this.cuTransferConditionsField.value === "\n") {
      this.cuTransferConditionsField.setValue("");
    }
    this.cuTransferConditionsField.markAsDirty();
    this.cuTransferConditionsField.markAsTouched();
    this.cuTransferConditionsField.updateValueAndValidity();
    }
  }

  onClickCuExpDateTypeCode() {
    const formAccordionPanels = this.parentForm.get(FccGlobalConstant.UI_CU_COUNTER_UNDERTAKING_DETAILS)[
      FccGlobalConstant.PARAMS
    ][`formAccordionPanels`];

    this.form.get('cuExpDate').clearValidators();
    this.form.get('cuExpDate').updateValueAndValidity();
    if (this.form.get('cuExpDateTypeCode') && (this.form.get('cuExpDateTypeCode').value === '01' ||
    (this.tnxTypeCode === FccGlobalConstant.N002_AMEND && this.form.get('cuExpDateTypeCode').value[0]
      && this.form.get('cuExpDateTypeCode').value[0].value === '01'))) {
      // this.toggleFormFields(true, this.form, ['bgApproxExpiryDate', 'bgExpEvent']);
      this.toggleControls(this.form, ['cuApproxExpiryDate', 'cuExpEvent'], true);
      this.toggleControls(this.form, ['cuExpDate'], false);
      this.toggleRequired(false, this.form, ['cuExpDate', 'cuExpEvent']);
      // this.toggleControls(this.form, ['bgProjectedExpiryDate'], false);
      this.form.get('cuApproxExpiryDate')[FccGlobalConstant.PARAMS][FccGlobalConstant.LABEL] =
      `${this.translateService.instant('cuApproxExpiryDate')}`;
      if (this.tnxTypeCode !== FccGlobalConstant.N002_AMEND) {
        this.form.get('cuExpDate').reset();
      }
      this.validateExpiryEvent();
     // Hide Extension Details Section.
      this.toggelFormAccordionPanel(this.parentForm, formAccordionPanels, [FccGlobalConstant.UI_COUNTER_EXTENSION_DETAILS], false);
    } else if (this.form.get('cuExpDateTypeCode') && (this.form.get('cuExpDateTypeCode').value === '03' ||
    (this.tnxTypeCode === FccGlobalConstant.N002_AMEND && this.form.get('cuExpDateTypeCode').value[0]
     && this.form.get('cuExpDateTypeCode').value[0].value === '03'))) {
      this.toggleControls(this.form, ['cuApproxExpiryDate', 'cuExpEvent'], true);
      this.form.get('cuApproxExpiryDate')[FccGlobalConstant.PARAMS][FccGlobalConstant.LABEL] =
      `${this.translateService.instant('cuProjectedExpiryDate')}`;
      if (this.tnxTypeCode !== FccGlobalConstant.N002_AMEND) {
        this.form.get('cuExpDate').reset();
      }
      this.toggleRequired(false, this.form, ['cuExpEvent']);
      this.toggleControls(this.form, ['cuExpDate'], false);
      this.toggleRequired(false, this.form, ['cuExpDate']);
      this.toggelFormAccordionPanel(this.parentForm, formAccordionPanels, [FccGlobalConstant.UI_COUNTER_EXTENSION_DETAILS], false);
      this.validateExpiryEvent();
    } else if(this.form.get('cuExpDateTypeCode') && (this.form.get('cuExpDateTypeCode').value === '02' ||
    (this.tnxTypeCode === FccGlobalConstant.N002_AMEND && this.commonService.isnonEMptyString(this.form.get('cuExpDateTypeCode').value)
      && this.commonService.isnonEMptyString(this.form.get('cuExpDateTypeCode').value[0])
      && this.form.get('cuExpDateTypeCode').value[0].value === '02'))){
      this.toggleControls(this.form, ['cuExpDate'], true);
      this.toggleRequired(false, this.form, ['cuExpDate']);
      if (this.form && this.form.get('cuApproxExpiryDate')) {
        this.toggleControls(this.form, ['cuApproxExpiryDate', 'cuExpEvent'], false);
      }
      if (this.form && this.form.get('cuExpEvent')) {
        this.toggleRequired(false, this.form, ['cuExpEvent']);
      }
      if (this.tnxTypeCode !== FccGlobalConstant.N002_AMEND) {
      this.form.get('cuApproxExpiryDate').reset();
      }
      this.form.get(FccGlobalConstant.CU_EXPIRYEVENT).clearValidators();
      this.toggelFormAccordionPanel(this.parentForm, formAccordionPanels, [FccGlobalConstant.UI_COUNTER_EXTENSION_DETAILS], true);
    }
  }
  updatecusubprodcode(){
    if (this.form.get('cuSubProductCode').value === null) {
      this.codeDataRequest.subProductCode = FccGlobalConstant.SUBPRODUCT_DEFAULT;
    } else {
      this.codeDataRequest.subProductCode = this.form.get('cuSubProductCode').value;
    }
    this.codeDataRequest.language = localStorage.getItem(FccGlobalConstant.LANGUAGE) !== null ?
    localStorage.getItem(FccGlobalConstant.LANGUAGE) : '';

    const typeOfUndertakingArray = [];
    this.commonService.getCodeDataDetails(this.codeDataRequest).subscribe(response => {
      response.body.items.forEach(responseValue => {
          const typeOfUndertaking: { label: string; value: any } = {
              label: responseValue.longDesc,
              value: responseValue.value
          };
          if (responseValue.value !== '*' && responseValue.value !== '99') {
            typeOfUndertakingArray.push(typeOfUndertaking);
            }
        });
      if (this.form.get('cuTypeCode') !== null) {
        typeOfUndertakingArray.unshift(this.commonService.getEmptyField());
        this.form.get('cuTypeCode')[FccGlobalConstant.PARAMS][FccGlobalConstant.OPTIONS] = typeOfUndertakingArray;
      }
    });
  }
  initializeDropdownValues() {
    this.codeDataRequest.codeId = FccGlobalConstant.CODEDATA_UI_UNDERTAKING_TYPE_CODES_C082;
    this.codeDataRequest.productCode = FccGlobalConstant.PRODUCT_BG;

    const perms = ['bg_dgar_save', 'bg_stby_save'];
    const eventDataArray = [];
    perms.forEach(perKey => {
      const flag = this.commonService.getUserPermissionFlag(perKey);
      if (flag) {
        const eventData: { label: string; value: any } = {
          label: `${this.translateService.instant(perKey.split('_')[1].toUpperCase().toString())}`,
          value: `${perKey.split('_')[1].toUpperCase().toString()}`
        };
        eventDataArray.push(eventData);
      }
    });
    setTimeout(() => {
      this.form.get('cuSubProductCode')[FccGlobalConstant.OPTIONS] = eventDataArray;
      const val = this.form.get('cuSubProductCode').value;
      if (val === undefined || val === null || val === '') {
        this.form.get('cuSubProductCode').setValue(eventDataArray[0].value);
      }
      this.updatecusubprodcode();
      this.form.updateValueAndValidity();
      }, 100);
  }

  onClickCuSubProductCode() {
    this.updatecusubprodcode();
    const formAccordionPanels = this.parentForm
    .get(FccGlobalConstant.UI_CU_COUNTER_UNDERTAKING_DETAILS)[FccGlobalConstant.PARAMS][`formAccordionPanels`];
    const cuSubProductCodeControl = this.form.get('cuSubProductCode');

    if (this.tnxTypeCode !== FccGlobalConstant.N002_AMEND && this.commonService.isnonEMptyString(cuSubProductCodeControl?.value)) {
      const val = cuSubProductCodeControl.value;
      cuSubProductCodeControl.setValue(null);
      cuSubProductCodeControl.setValue(val);
    }

    if (this.commonService.isnonEMptyString(cuSubProductCodeControl?.value)) {
      if (cuSubProductCodeControl && (cuSubProductCodeControl.value === FccGlobalConstant.STBY ||
        (this.tnxTypeCode === FccGlobalConstant.N002_AMEND && cuSubProductCodeControl))) {
        this.toggleFormFields(true, this.form, ['confirmationOptions', 'confirmationInstruction', 'cuTransferIndicator']);
        const cuTransferIndicatorControl = this.form.get('cuTransferIndicator');
        if (cuTransferIndicatorControl && this.commonService.isnonEMptyString(cuTransferIndicatorControl?.value)
          && cuTransferIndicatorControl.value === ' ') {
          cuTransferIndicatorControl.setValue('N');
          cuTransferIndicatorControl.updateValueAndValidity();
        }
        this.onClickCuTransferIndicator();
        this.initializeDropdownValues();
        this.toggelFormAccordionPanel(this.parentForm, formAccordionPanels, [FccGlobalConstant.UI_COUNTER_PAYMENT_DETAILS], true);
      }
    }

    if (this.commonService.isnonEMptyString(cuSubProductCodeControl?.value) &&
        (cuSubProductCodeControl.value !== FccGlobalConstant.STBY)) {
      if (this.form.get('confirmationOptions')) {
        this.toggleFormFields(false, this.form, ['confirmationOptions']);
      }
      if (this.form.get('confirmationInstruction')) {
        this.toggleFormFields(false, this.form, ['confirmationInstruction']);
      }
      if (this.form.get('cuTransferIndicator')) {
        this.toggleFormFields(false, this.form, ['cuTransferIndicator']);
      }
      if (this.cuTransferConditionsField) {
        this.toggleFormFields(false, this.form, ['cuNarrativeTransferConditions']);
      }
      this.toggelFormAccordionPanel(this.parentForm, formAccordionPanels, [FccGlobalConstant.UI_COUNTER_PAYMENT_DETAILS], false);
    }
  }

  onClickConfirmationOptions() {
    this.amountForm =
    this.productStateService.getSectionData(FccGlobalConstant.UI_CU_COUNTER_UNDERTAKING_DETAILS, undefined, this.isMasterRequired).
      get('uiCuAmountChargeDetails');
    if (this.form.get('confirmationOptions') && this.form.get('confirmationOptions').value === '02' ||
    this.form.get('confirmationOptions').value === '01') {
      this.amountForm.get('cuConfirmationChargesLabel')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
     // this.amountForm.get('cuConfChrgBorneByCode')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
      this.amountForm.get('cuConfirmationChargesToBeneficiary')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;

    } else {
      this.amountForm.get('cuConfirmationChargesLabel')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
     // this.amountForm.get('cuConfChrgBorneByCode')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
      this.amountForm.get('cuConfirmationChargesToBeneficiary')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
    }
  }

  onClickCuTransferIndicator() {
    if (this.form.get('cuTransferIndicator') && this.form.get('cuTransferIndicator').value === 'Y') {
      this.cuTransferConditionsField[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
      this.togglePreviewScreen(this.form, [FccTradeFieldConstants.CU_TRANSFER_INDICATOR], true);
      if (this.modeOfTransmission === FccBusinessConstantsService.SWIFT) {
        this.form.addFCCValidators('cuNarrativeTransferConditions',
        Validators.compose([Validators.maxLength(this.maxLength), Validators.pattern(this.swiftZChar)]), 0);
        //this.cuTransferConditionsField[this.params][FccGlobalConstant.MAXLENGTH] = this.maxLength;
        //this.form.addFCCValidators('cuNarrativeTransferConditions', Validators.pattern(this.swiftZChar), 0);
      }
    } else {
      if(this.form.get(FccTradeFieldConstants.CU_TRANSFER_INDICATOR)) {
        this.togglePreviewScreen(this.form, [FccTradeFieldConstants.CU_TRANSFER_INDICATOR], false);
        }
        if (this.cuTransferConditionsField) {
        this.cuTransferConditionsField.setValue('');
        this.cuTransferConditionsField[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
      }
      this.form.clearValidators();
    }
    this.form.updateValueAndValidity();
  }

  validateExpiryEvent() {
    this.form.get(FccGlobalConstant.CU_EXPIRYEVENT).clearValidators();
    this.form.get(FccGlobalConstant.CU_EXPIRYEVENT).updateValueAndValidity();
    if (this.modeOfTransmission === FccBusinessConstantsService.SWIFT) {
      const characterValidation =
       this.form.get(FccGlobalConstant.CU_EXPIRYEVENT)[FccGlobalConstant.PARAMS]['applicableValidation'][0]['characterValidation'];
      let regexType = this.swiftXChar;
          if (characterValidation === FccGlobalConstant.SWIFT_Z) {
            regexType = this.swiftZChar;
          }
          if (this.commonService.validateProduct(this.form, FccGlobalConstant.CU_EXPIRYEVENT, this.productCode)) {
            this.form.addFCCValidators(FccGlobalConstant.CU_EXPIRYEVENT, Validators.pattern(regexType), 0);
            }
      this.form.get(FccGlobalConstant.CU_EXPIRYEVENT).updateValueAndValidity();
    }
  }

  ngAfterViewInit(): void {
    if(this.form.get('cuNarrativeTransferConditions')) {
      this.validateCuNarrativeTransferConditions();
    }
  }

  ngOnDestroy() {
    this.parentForm.controls[this.controlName] = this.form;
  }

}
