import { Component } from '@angular/core';
import { Validators } from '@angular/forms';
import { FccGlobalConstant, HOST_COMPONENT, TptGeneralDetailsComponent } from 'fccui';

@Component({
  selector: 'app-client-tpt-general-details',
  templateUrl: './client-tpt-general-details.component.html',
  styleUrls: ['./client-tpt-general-details.component.scss'],
  providers: [{ provide: HOST_COMPONENT, useExisting: ClientTptGeneralDetailsComponent }]
})
export class ClientTptGeneralDetailsComponent extends TptGeneralDetailsComponent {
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

  onClickFtTransferFromIcons(_event: any) {
    this.cashCommonDataService.getTransferFromLookup(this.form, this.childProductMode, FccGlobalConstant.FT_TRANSFER_FROM); // customizing this function/line to pass paramater: FccGlobalConstant.FT_TRANSFER_FROM
  }
}
