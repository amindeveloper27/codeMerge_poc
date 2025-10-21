import { FCCFormGroup } from '../../../../../base/model/fcc-control.model';
import { Injectable } from '@angular/core';
import { FccGlobalConstant } from '../../../../../common/core/fcc-global-constants';
import { DropDownAPIService } from '../../../../../common/services/dropdownAPI.service';
import { CommonService } from '../../../../../common/services/common.service';
import { TranslateService } from '@ngx-translate/core';

@Injectable({ providedIn: 'root' })
export class FtPiProductService{
  readonlyFields = [
    'ftBeneficiaryFirstName',
        'ftBeneficiaryMiddleName',
        'ftBeneficiaryLastName',
        'ftBeneficiaryclubbedAddress',
        'ftBeneficiaryFirstAddress',
        'ftBeneficiarySecondAddress',
        'ftBeneficiaryThirdAddress',
        'ftBeneficiaryFourthAddress',
        'ftpiBeneficiarypostCode',
        'ftBeneficiarycountry'
  ];
  templateNonMandatoryFields = [
    FccGlobalConstant.FT_BENE_FIRST_ADD,
    FccGlobalConstant.FT_DEL_MODE_OPTIONS,
    FccGlobalConstant.FT_BANK_BRANCH_CODE,
    FccGlobalConstant.FT_COLLECTOR_NAME,
    FccGlobalConstant.FT_COLLECTOR_ID,
    FccGlobalConstant.FT_DRAWN_ON_COUNTRY
  ];
  isPAB: string;
  form: FCCFormGroup;

  constructor(
    protected dropdownAPIService: DropDownAPIService,
    protected commonService: CommonService,
    protected translateService: TranslateService
  ) {}

  populateFieldValues(form, response, subProductCode?: any) {
    const { HEADER_BENEFICIARY_PRE_APPROVED: beneficiaryPABStatus } = response.responseData;
    form.get(FccGlobalConstant.FT_BENE_ACT_PAB).setValue(
      beneficiaryPABStatus === FccGlobalConstant.YES ? FccGlobalConstant.CODE_Y : FccGlobalConstant.CODE_N
    );
    this.populateBeneficiaryFields(form, response);
    form.updateValueAndValidity();
  }
  populateBeneficiaryFields(form, response) {
    form.get(FccGlobalConstant.FT_BENE_FIRST_NAME)?.setValue(response.responseData[FccGlobalConstant.HEADER_BENE_NAME]);
    form.get(FccGlobalConstant.FT_BENE_MIDDLE_NAME)?.setValue(response.responseData[FccGlobalConstant.BENEFICIARY_NAME_2]);
    form.get(FccGlobalConstant.FT_BENE_LAST_NAME)?.setValue(response.responseData[FccGlobalConstant.BENEFICIARY_NAME_3]);
    form.get(FccGlobalConstant.FT_BENE_FIRST_ADD)?.setValue(response.responseData[FccGlobalConstant.COUNTERPARTY_ADDRESS_LINE_1]);
    form.get(FccGlobalConstant.FT_BENE_SECOND_ADD)?.setValue(response.responseData[FccGlobalConstant.COUNTERPARTY_ADDRESS_LINE_2]);
    form.get(FccGlobalConstant.FT_BENE_THIRD_ADD)?.setValue(response.responseData[FccGlobalConstant.COUNTERPARTY_ADDRESS_LINE_3]);
    form.get(FccGlobalConstant.FT_BENE_FOURTH_ADD)?.setValue(response.responseData[FccGlobalConstant.BENEFICIARY_ADDRESS_LINE_4]);
    form.get(FccGlobalConstant.FT_PI_POSTAL_CODE)?.setValue(response.responseData[FccGlobalConstant.BENEFICIARY_POSTAL_CODE]);
      form.get(FccGlobalConstant.FT_PI_BENE_COUNTRY)?.setValue(this.
        checkAndReturnIfDataAvailable(response.responseData[FccGlobalConstant.BEN_COUNTRY]));
    this.patchDropdownValue(FccGlobalConstant.FT_PI_BENE_COUNTRY, form);
     this.patchDropdownValue(FccGlobalConstant.FT_PI_BENE_COUNTRY, this.form);
    this.isPAB = this.isPAB === FccGlobalConstant.CODE_Y ? FccGlobalConstant.YES : FccGlobalConstant.NO;
     this.handlePABStatus(form, this.isPAB, response.responseData.HEADER_BENEFICIARY_PRE_APPROVED);
     this.form.updateValueAndValidity();
    form.updateValueAndValidity();
  }

  checkAndReturnIfDataAvailable(data): string | null {
    return this.commonService.isnonEMptyString(data) ? data : null;
  }

  patchDropdownValue(key, form) {
    const formControl = form.get(key);
    if (formControl && formControl.value !== FccGlobalConstant.EMPTY_STRING) {
      const valObj = this.dropdownAPIService.getDropDownFilterValueObj(form.controls[key]['options'], key, form);
      if (valObj) {
        formControl.patchValue(valObj[`value`]);
      }
    }
  }

  handlePABStatus(form, applicantActPAB, beneficiaryPABStatus) {
    if (beneficiaryPABStatus === FccGlobalConstant.YES && applicantActPAB === FccGlobalConstant.YES) {
      form.get(FccGlobalConstant.FT_BENE_FIRST_NAME)['params']['shortDescription'] =
        `${this.translateService.instant(FccGlobalConstant.FT_PAB_MESSAGE)}`;
    }
    else if (beneficiaryPABStatus === FccGlobalConstant.YES && applicantActPAB === FccGlobalConstant.NO) {
     form.get(FccGlobalConstant.FT_BENE_FIRST_NAME)['params']['shortDescription'] =
        `${this.translateService.instant(FccGlobalConstant.FT_PAB_MESSAGE)}`;
    }
    else {
      form.get(FccGlobalConstant.FT_BENE_FIRST_NAME)['params']['shortDescription'] = FccGlobalConstant.EMPTY_STRING;
    }

    const readOnly = applicantActPAB === FccGlobalConstant.YES;
    this.setReadOnlyFields(form, readOnly);
  }

  setReadonlyClass(form, arr, className) {
    arr?.forEach((id) => {
      if (form && form.get(id)) {
        form.get(id)[FccGlobalConstant.PARAMS][FccGlobalConstant.STYLECLASS] = className;
      }
    });
  }

  setReadOnlyFields(form, isReadOnly) {
    this.readonlyFields.forEach((field) => {
      if (form.get(field)) {
        form.get(field)[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = isReadOnly;
      }
    });
  }

  clearBeneficiaryFields(form) {
    const beneFields = this.readonlyFields;
    beneFields.forEach((field) => {
      if (form.get(field)) {
      this.clearFieldValue(field, form);
      }
    });
  }

  clearFieldValue(fieldName: string, form: FCCFormGroup) {
    if(this.commonService.isNonEmptyField(fieldName, form)) {
      form.get(fieldName).setValue(null);
    }
   }
   configureTemplateFields(form: FCCFormGroup) {
    this.templateNonMandatoryFields.forEach((field) => {
      if (form.get(field)) {
        form.get(field)[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = false;
        form.get(field).clearValidators();
      }
    });
   }

    sanitizeBankBranchCode(form: FCCFormGroup) {
  const bankCode = form.get(FccGlobalConstant.FT_BANK_CODE)?.value;
  const branchCode = form.get(FccGlobalConstant.FT_BRANCH_CODE)?.value;
  const currentBranchCode = form.get(FccGlobalConstant.FT_BANK_BRANCH_CODE)?.value;

  if (bankCode && branchCode && currentBranchCode) {
    const expectedBranchCode = `${bankCode}/${branchCode}`;
    if (currentBranchCode !== expectedBranchCode) {
      form.get(FccGlobalConstant.FT_BANK_BRANCH_CODE)?.setValue(expectedBranchCode);
    }
  }
}
}
