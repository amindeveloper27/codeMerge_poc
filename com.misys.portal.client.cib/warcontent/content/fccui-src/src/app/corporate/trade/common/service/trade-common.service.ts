import { FccBusinessConstantsService } from './../../../../common/core/fcc-business-constants.service';
import { CommonService } from '../../../../common/services/common.service';
import { Injectable } from '@angular/core';
import { FCCFormGroup } from './../../../../base/model/fcc-control.model';
import { FccGlobalConstant } from '../../../../common/core/fcc-global-constants';
import { StructuredAddressService } from '../../../common/services/structured-address.service';


@Injectable({ providedIn: 'root' })
export class TradeCommonService {

  constructor(protected commonService: CommonService,
    protected structuredAddressService: StructuredAddressService
  ) {

    }

  /**
   * Returns true if the transmission mode is SWIFT.
   * @param transmissionMode - is the mode of transmission
   */
  isSwiftTransmissionMode(transmissionMode: string): boolean{
    return this.commonService.isNonEmptyValue(transmissionMode) && transmissionMode === FccBusinessConstantsService.SWIFT;
  }

  // Common function for handling keyup events on Swift BIC code fields.
  handleKeyupSwiftCode(form:FCCFormGroup, fieldId: string): void {
    const control = form.get(fieldId);
    if (control) {
      const val: string = control.value.toUpperCase();
      control.patchValue(val);
      form.updateValueAndValidity();
    }
  }

  // Common function for handling blur events on Swift BIC code fields.
  handleBlurSwiftCode(form: FCCFormGroup, fieldId: string, swiftCodeRegex?: any): void {
    const control = form.get(fieldId);
    if (control) {
      if(!swiftCodeRegex) {
        this.commonService.loadDefaultConfiguration().subscribe(response => {
          if (response?.bigSwiftCode) {
            swiftCodeRegex = response.bigSwiftCode;
          }
        });
      }

      const val: string = control.value;
      const regex = new RegExp(swiftCodeRegex);
      if (this.commonService.isnonEMptyString(val) && !regex.test(val)) {
        control.setErrors({ invalidBICError: true });
      }
    }
  }

    public checkDuplicateCustomerRef(form: FCCFormGroup, fieldName: string, validCustRef: boolean){
      let customerReference = form.get(fieldName)?.value;
       // Remove leading, trailing, and extra spaces between words
      if (customerReference) {
        customerReference = customerReference.trim().replace(/\s+/g, ' ');
        form.get(fieldName).setValue(customerReference);
        form.get(fieldName).updateValueAndValidity();
      }
      const productCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT);
      const mode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.MODE);
      const tnxTypeCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.TNX_TYPE_CODE);
      if ((mode === FccGlobalConstant.DRAFT_OPTION || mode === FccGlobalConstant.INITIATE)
        && tnxTypeCode === FccGlobalConstant.N002_NEW && validCustRef && this.commonService.isNonEmptyValue(customerReference)) {
        this.commonService.validateCustomerReference(customerReference, productCode).subscribe(
          response => {
            const isCustRefValid = response.body.validCustomerReference;
            if (isCustRefValid === false) {
              form.get(fieldName).setErrors({ duplicateCustomerReference: { customerReference } });
            }
            else {
              if (this.commonService.isEmptyValue(form.get(fieldName)?.errors)) {
                form.get(fieldName).setErrors(null);
              }
            }
          });
      }
    }

    clearAmountFields(form) {
      const fields = ['currency', 'amount', 'percp', 'percm', 'addAmtTextArea'];
      fields.forEach(ele => {
        if(form.get(ele)) {
          form.get(ele).setValue('');
          form.get(ele).updateValueAndValidity();
        }
      });
    }
  
    clearShipmentFields(form) {
      const fields = ['shipmentForm', 'shipmentTo', 'shipmentPlaceOfLoading', 'shipmentPlaceOfDischarge', 'shipmentPeriodText',
        'incoTermsRules', 'purchaseTermsValue','shipmentEarliestDate','shipmentLastDate', 'namedPlace',
        'shipmentPeriodvalue', 'partialshipmentvalue', 'transhipmentvalue'];
      fields.forEach(ele => {
        if(form.get(ele)) {
        form.get(ele).setValue('');
        form.get(ele).updateValueAndValidity();
        }
      });
    }

    clearPaymentDetails(form, isStructuredAddressEnabled) {
    const fields = ['paymentDetailsBankEntity', 'paymentDetailsBankName',
        'paymentDetailsBankFirstAddress', 'paymentDetailsBankSecondAddress',
        'paymentDetailsBankThirdAddress', 'paymentDetailsBankFourthAddress'
      ];
    const nonRenderedFields = ['paymentDetailsBankFirstAddress', 'paymentDetailsBankSecondAddress',
      'paymentDetailsBankThirdAddress', 'paymentDetailsBankFourthAddress'];
      fields.forEach(ele => {
        if(form.get(ele)) {
        if(nonRenderedFields.includes(ele)) {
          form.get(ele)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        } else {
          form.get(ele).setValue('');
          form.get(ele).clearValidators();
          form.get(ele).updateValueAndValidity();
        }
        }
      });

      if(isStructuredAddressEnabled) {
        this.structuredAddressService.clearDefaultFieldsData(form, 
        FccGlobalConstant.PAYMENT_DETAILS_BANK_PREFIX);
      }
    }
}
