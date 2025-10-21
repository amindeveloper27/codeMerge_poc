import { Component } from '@angular/core';
import { Validators } from '@angular/forms';
import { ConfirmationDialogComponent, FccGlobalConstant, HOST_COMPONENT, IntGeneralDetailsComponent } from 'fccui';
import { Subscription } from 'rxjs';

@Component({
  selector: 'app-client-int-general-details',
  templateUrl: './client-int-general-details.component.html',
  styleUrls: ['./client-int-general-details.component.scss'],
  providers: [{ provide: HOST_COMPONENT, useExisting: ClientIntGeneralDetailsComponent }]
})
export class ClientIntGeneralDetailsComponent extends IntGeneralDetailsComponent {
  swiftXCharSet = '';
  FT_PAYMENT_DETAILS_FOR_BENE = 'ftPaymentDetailsForBene';
  exchangeRateConfig: any;

  ngOnInit(): void {
    super.ngOnInit();
    this.commonService.loadDefaultConfiguration().subscribe(response => {
      if (response) {
        this.swiftXCharSet = response.swiftXCharacterSet;
        if(this.form.get(this.FT_PAYMENT_DETAILS_FOR_BENE) && this.swiftXCharSet){
          this.form.get(this.FT_PAYMENT_DETAILS_FOR_BENE).addValidators(Validators.pattern(this.swiftXCharSet));
        }
      }
    });

    this.getExchangeRateConfiguration();

    /*
    STARTS
      Notify Beneficiary customization copied from FT DOM (Core)
    STARTS
    */
    if (!this.childProductMode) {
      this.ftCommonService.checkNotifyBeneSection(this.form, this.notifyBeneMaxEmailCount);
    }

    this.commonService.beneDefaultEmailId.subscribe((value) => {
      this.beneDefaultEmailId = value;
      this.form.get('maxEmailMsg')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
      if (this.form.get('ftNotifyBeneficiaryToggle').value === 'Y') {
        this.onClickFtNotifyBeneficiaryToggle(null, true);
      }
    });

    this.commonService.loadDefaultConfiguration().subscribe(response => {
      if (response) {
        this.notifyBeneMaxEmailCount = response.notifyBeneMaxEmailCount;
        this.form.get(FccGlobalConstant.FT_BENE_EMAIL_TEXT)[this.params][FccGlobalConstant.LABEL] =
          `${this.translate.instant(FccGlobalConstant.FT_BENE_EMAIL_TEXT,
            { maxEmailCount: this.notifyBeneMaxEmailCount })}`;
        const opts = this.form.get(FccGlobalConstant.FT_BENE_EMAIL)[FccGlobalConstant.PARAMS][FccGlobalConstant.OPTIONS];
        if (opts?.length === this.notifyBeneMaxEmailCount) {
          this.form.get(FccGlobalConstant.MAX_EMAIL_MSG)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
          this.form.get(FccGlobalConstant.FT_BENE_EMAIL_TEXT)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          this.form.get(FccGlobalConstant.FT_BENE_EMAIL_ADDRESS_ADD_BUTTON)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        }
      }
    });
    /*
    ENDS
      Notify Beneficiary customization copied from FT DOM (Core)
    ENDS
    */
  }

  getExchangeRateConfiguration() {
    const params = {
      productCode: this.productCode,
      subProductCode: this.subProductCode
    };
    if (this.commonService.getExchangeRateConfiguration() === undefined) {
      this.commonService.getExchangeRateConfig(params).subscribe(res => {
        this.exchangeRateConfig = res;
        this.commonService.setExchangeRateConfiguration(res);
        this.rendererFXContractsFields()
      });
    } else {
      this.exchangeRateConfig = this.commonService.getExchangeRateConfiguration();
      this.rendererFXContractsFields()
    }
  }

  onClickFtCurCode(event) {
    super.onClickFtCurCode(event);
    this.rendererFXContractsFields()
  }

  onBlurFtAmt() {
    super.onBlurFtAmt();
    this.rendererFXContractsFields();
  }

  onClickForeignExchangeRates() {
    this.rendererFXContractsFields();
  }

  rendererFXContractsFields() {
    const transactionCurrency = this.form.get('ftCurCode').value;
    const transactionAMount = this.form.get('ftAmt').value;
    const foreignExchangeRatesValue = this.form.get("foreignExchangeRates")?.value;

    if (transactionCurrency && transactionAMount && this.exchangeRateConfig?.fxBankProperties[0] &&
      transactionCurrency.shortName !== this.form.get('ftTransferFromActCurrency').value &&
      foreignExchangeRatesValue === '02') {
      this.form.get('ftFxRate')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
      this.form.get(FccGlobalConstant.FX_AMOUNT_TO_UTILISE_FIELD)[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = true;
      this.form.get(FccGlobalConstant.FX_AMOUNT_TO_UTILISE_FIELD).setValue(transactionAMount);
      super.onBlurAmountToUtilise1({target: {id: FccGlobalConstant.FX_AMOUNT_TO_UTILISE_FIELD}});
    } else {
      this.form.get('ftFxRate')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
      this.form.get('ftFxRate').setValue(null);
      this.form.get(FccGlobalConstant.FX_AMOUNT_TO_UTILISE_FIELD).setValue(null);
    }
  }

  /*
  STARTS
    Notify Beneficiary customization copied from FT DOM (Core)
  STARTS
  */
  onClickFtNotifyBeneficiaryToggle(event?: any, checked?: any) {
    const opts = this.form.get('ftEmailAddressChips')[FccGlobalConstant.PARAMS]['options'];
    if (this.commonService.isEmptyValue(this.form.get('ftNotifyBeneficiaryEmailOptions').value)) {
      this.form.get('ftNotifyBeneficiaryEmailOptions').setValue('default_email');
      this.form.updateValueAndValidity();
    }

    if (opts?.length === this.notifyBeneMaxEmailCount) {
      this.form.get('maxEmailMsg')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
      this.form.get('ftEmailAddressText')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
      this.form.get('ftEmailAddressAddButton')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
    }

    if (event?.checked === false && (!this.commonService.isEmptyValue(this.form.get('ftEmailAddressText').value) ||
      opts?.length > 0) && this.form.get('ftNotifyBeneficiaryEmailOptions').value === 'email_alternative') {
      this.onClickFtNotifyBeneficiaryEmailOptions(null, true);
    } else {

      const children = [
        'ftNotifyBeneficiaryEmailOptions',
        'ftEmailAddressText',
        'ftEmailAddressAddButton',
        'ftEmailAddressChips'
      ];
      if (event?.checked || checked) {
        if (this.commonService.isnonEMptyString(this.beneDefaultEmailId) &&
          this.commonService.isEmptyValue(this.form.get('ftEmailAddressText').value) && opts?.length === 0) {
          this.form.get('ftEmailAddressTextView').setValue(this.beneDefaultEmailId);
          this.form.get('ftNotifyBeneficiaryEmailOptions').setValue('default_email');
        } else {
          this.form.get('ftNotifyBeneficiaryEmailOptions').setValue('email_alternative');
        }

        if (this.commonService.isEmptyValue(this.beneDefaultEmailId)) {
          this.form.get('ftNotifyBeneficiaryEmailOptions')[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = true;
        } else {
          this.form.get('ftNotifyBeneficiaryEmailOptions')[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = false;
        }

        if (this.form.get('ftNotifyBeneficiaryEmailOptions').value === 'default_email') {
          this.form.get('ftEmailAddressTextView')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
          this.form.get('ftEmailAddressText')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          this.form.get('ftNotifyBeneficiaryEmailOptions')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
          this.form.get('ftEmailAddressAddButton')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          this.form.get('ftEmailAddressChips')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          this.form.get('ftEmailAddressTextDummy').setValue(this.beneDefaultEmailId);
          this.patchFieldParameters(this.form.get('ftEmailAddressChips'), { options: [] });
        } else {
          this.form.get('ftEmailAddressTextView')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          children.forEach((key) => {
            this.form.get(key)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
            this.form.get(key).updateValueAndValidity();
          });
        }
      } else {
        this.form.get('ftEmailAddressTextView')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        children.forEach((key) => {
          this.form.get(key)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          this.form.get(key).updateValueAndValidity();
        });
      }
    }
    this.form.updateValueAndValidity();
  }

  onClickFtNotifyBeneficiaryEmailOptions(event?: any, ftToggle?: any) {
    const keys = ['ftEmailAddressAddButton', 'ftEmailAddressChips'];
    //this.patchFieldParameters(this.form.get('ftEmailAddressChips'), { options: [] });
    const opts = this.form.get('ftEmailAddressChips')[FccGlobalConstant.PARAMS]['options'];
    if (!this.commonService.isnonEMptyString(this.beneDefaultEmailId) && !ftToggle) {
      const dialogRef = this.dialogService.open(ConfirmationDialogComponent, {
        header: `${this.translateService.instant('errorTitle')}`,
        width: '40em',
        styleClass: 'fileUploadClass',
        style: { direction: localStorage.getItem('langDir') },
        modal: true,
        closeOnEscape: true,
        data: {
          locaKey: `${this.translateService.instant('noDefaultEmailErrMsg')}`,
          showCancelButton: false,
          showYesButton: false,
          showNoButton: false,
          showOkButtonPrimary: true
        },
        baseZIndex: 9999,
        autoZIndex: true
      });

      dialogRef.onDestroy.subscribe((result: any) => {
        this.form.get('ftNotifyBeneficiaryEmailOptions').setValue('email_alternative');
        this.form.updateValueAndValidity();
      });

    } else if (opts?.length > 0 || (this.form.get('ftNotifyBeneficiaryEmailOptions').value === 'default_email' &&
      this.commonService.isnonEMptyString(this.form.get('ftEmailAddressText').value)) || ftToggle) {
      const headerField = `${this.translate.instant('confirmation')}`;
      const message = `${this.translate.instant('notifyBeneEmailConfimartionMsg')}`;
      let confirmResult = false;
      const dir = localStorage.getItem('langDir');
      const dialogRef = this.dialogService.open(ConfirmationDialogComponent, {
        header: headerField,
        width: '35em',
        styleClass: 'fileUploadClass',
        style: { direction: dir },
        data: { locaKey: message }
      });

      dialogRef.onDestroy.subscribe((result: any) => {
        if (!confirmResult) {
          this.form.get('ftNotifyBeneficiaryEmailOptions').setValue('email_alternative');
          if (ftToggle) {
            this.form.get('ftNotifyBeneficiaryToggle').setValue('Y');
          }
        }
      });

      dialogRef.onClose.subscribe((result: any) => {
        if (result.toLowerCase() !== 'yes') {
          this.form.get('ftNotifyBeneficiaryEmailOptions').setValue('email_alternative');
          if (ftToggle) {
            this.form.get('ftNotifyBeneficiaryToggle').setValue('Y');
          }
        } else {
          confirmResult = true;
          this.form.get('maxEmailMsg')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          this.patchFieldParameters(this.form.get('ftEmailAddressChips'), { options: [] });
          this.form.get('ftEmailAddressChips').setValue(null);
          this.form.get('ftEmailAddressAddButton')[FccGlobalConstant.PARAMS][FccGlobalConstant.STYLECLASS] = 'iconStyleFtAddEmailDisable';
          this.form.get('ftEmailAddressText').reset();
          if (!ftToggle) {
            this.onClickFtNotifyBeneficiaryEmailOptions();
          } else {
            this.form.get('ftEmailAddressText').setValue(null);
            const children = ['ftNotifyBeneficiaryEmailOptions', 'ftEmailAddressText',
              'ftEmailAddressAddButton', 'ftEmailAddressChips'];
            children.forEach((key) => {
              this.form.get(key)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
              this.form.get(key).updateValueAndValidity();
            });
          }

        }
      });
    } else if (this.form.get('ftNotifyBeneficiaryEmailOptions').value === 'default_email') {
      keys.forEach((key) => {
        this.form.get(key)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        if (key === keys[1]) {
          this.patchFieldParameters(this.form.get(key), { options: [] });
        }
        this.form.get(key).updateValueAndValidity();
      });
      if (this.commonService.isnonEMptyString(this.beneDefaultEmailId)) {
        this.form.get('ftEmailAddressTextView').setValue(this.beneDefaultEmailId);
        this.form.get('ftEmailAddressText')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        this.form.get('ftEmailAddressTextView')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
      }
      this.form.get('ftEmailAddressTextDummy').setValue(this.beneDefaultEmailId);
      this.form.get('ftEmailAddressTextView')[FccGlobalConstant.PARAMS][FccGlobalConstant.PREVIEW_SCREEN] = true;
    } else {
      this.form.get('ftEmailAddressText')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
      this.form.get('ftEmailAddressTextView')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
      keys.forEach((key) => {
        this.form.get(key)[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
        this.form.get(key).updateValueAndValidity();
      });
      if (this.commonService.isnonEMptyString(this.beneDefaultEmailId)) {
        this.form.get('ftEmailAddressText').setValue(null);
      }
      this.form.get('ftEmailAddressTextView')[FccGlobalConstant.PARAMS][FccGlobalConstant.PREVIEW_SCREEN] = false;
      this.form.get('ftEmailAddressTextDummy').setValue(this.form.get('ftEmailAddressText').value);
    }

    this.form.updateValueAndValidity();
  }

  onBlurFtEmailAddressText(_event: any) {
    if (this.commonService.isnonEMptyString(this.form.get('ftEmailAddressText').value) &&
      this.form.get('ftNotifyBeneficiaryEmailOptions').value === 'default_email') {
      this.form.get('ftEmailAddressTextDummy').setValue(this.form.get('ftEmailAddressText').value);
    } else if (this.commonService.isnonEMptyString(this.form.get('ftEmailAddressText').value) &&
      this.form.get('ftNotifyBeneficiaryEmailOptions').value !== 'default_email') {
      const regex = new RegExp(FccGlobalConstant.EMAIL_VALIDATION);
      const isValid = regex.test(_event.target.value);
      if (!isValid) {
        this.form.get('ftEmailAddressAddButton')[FccGlobalConstant.PARAMS][FccGlobalConstant.STYLECLASS] = 'iconStyleFtAddEmailDisable';
        this.form.get('ftEmailAddressText').markAsDirty();
        this.form.get('ftEmailAddressText').markAsTouched();
        this.form.get('ftEmailAddressText').setErrors({ validEmail: true });
      } else {
        this.form.get('ftEmailAddressAddButton')[FccGlobalConstant.PARAMS][FccGlobalConstant.STYLECLASS] = 'iconStyleFtAddEmail';
        this.form.get('ftEmailAddressText').clearValidators();
      }

      this.form.updateValueAndValidity();
    }
  }

  onKeyupFtEmailAddressAddButton(event: any) {
    if (event.keyCode === FccGlobalConstant.LENGTH_13) {
      this.onClickFtEmailAddressAddButton(event);
    }
  }

  setEmailAddresses(values: string[]): void {
    const opts = values.map((val) => ({
      label: val,
      value: val,
      disabled: false,
      icon: undefined,
    }));
    this.patchFieldParameters(this.form.get('ftEmailAddressChips'), { options: opts });
    this.setEmailAddress(opts);
  }

  onClickFtEmailAddressAddButton(_event: any) {
    if (this.commonService.isnonEMptyString(this.form.get('ftEmailAddressText').value)) {
      const opts = this.form.get('ftEmailAddressChips')[FccGlobalConstant.PARAMS]['options'];
      this.form.get('ftEmailAddressAddButton')[FccGlobalConstant.PARAMS][FccGlobalConstant.STYLECLASS] = 'iconStyleFtAddEmailDisable';
      if (opts?.length) {
        opts.push({
          label: this.form.get('ftEmailAddressText').value,
          value: this.form.get('ftEmailAddressText').value,
          disabled: false,
          icon: undefined
        });
        this.patchFieldParameters(this.form.get('ftEmailAddressChips'), { options: opts });
        this.setEmailAddress(opts);
        if (opts?.length === this.notifyBeneMaxEmailCount) {
          this.form.get('maxEmailMsg')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
          this.form.get('ftEmailAddressText')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
          this.form.get('ftEmailAddressAddButton')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        }
        this.form.get('ftEmailAddressText').reset();
        this.form.updateValueAndValidity();
      } else {
        this.patchFieldParameters(this.form.get('ftEmailAddressChips'), { options: [] });
        opts.push({
          label: this.form.get('ftEmailAddressText').value,
          value: this.form.get('ftEmailAddressText').value,
          disabled: false,
          icon: undefined
        });
        this.patchFieldParameters(this.form.get('ftEmailAddressChips'), { options: opts });
        this.setEmailAddress(opts);
        this.form.get('ftEmailAddressText').reset();
        this.form.updateValueAndValidity();
      }
    }
  }

  setEmailAddress(opts: any[]) {
    let emailAddress = '';
    opts.forEach((opt, i) => {
      if (i === 0) {
        emailAddress = emailAddress.concat(opt.label);
      } else {
        emailAddress = emailAddress.concat(';').concat(opt.label);
      }
    });
    this.form.get('ftEmailAddressTextDummy').setValue(emailAddress);
  }

  onKeypressCancelIcon(event: any, value: any) {
    if (event.keyCode === FccGlobalConstant.LENGTH_13) {
      this.onClickCancelIcon(event, value);
    }
  }

  onClickCancelIcon(_event: any, value: any) {
    const target = _event.target || _event.srcElement || _event.currentTarget;
    const opts = this.form.get('ftEmailAddressChips')[FccGlobalConstant.PARAMS]['options'];
    opts.splice(target.attributes.id.value, 1);
    this.setEmailAddress(opts);
    this.patchFieldParameters(this.form.get('ftEmailAddressChips'), { options: [...opts] });
    if (opts?.length < this.notifyBeneMaxEmailCount) {
      this.form.get('ftEmailAddressText')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
      this.form.get('ftEmailAddressAddButton')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
      this.form.get('maxEmailMsg')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;

    }
    this.form.get('ftEmailAddressText').reset();
    this.form.updateValueAndValidity();
  }

  /*
  ENDS
    Notify Beneficiary customization copied from FT DOM (Core)
  ENDS
  */
}
