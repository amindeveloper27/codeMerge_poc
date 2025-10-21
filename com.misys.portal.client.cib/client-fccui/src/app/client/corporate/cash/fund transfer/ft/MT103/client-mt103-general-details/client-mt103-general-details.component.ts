import { Component, inject } from '@angular/core';
import { Validators } from '@angular/forms';
import { FccGlobalConstant, HOST_COMPONENT, Mt103GeneralDetailsComponent } from 'fccui';
import { ClientAccountsLookupService } from 'src/app/client/common/services/client-accounts-lookup.service';
import { ClientCommonService } from 'src/app/client/common/services/client-common.service';

@Component({
  selector: 'app-client-mt103-general-details',
  templateUrl: './client-mt103-general-details.component.html',
  styleUrls: ['./client-mt103-general-details.component.scss'],
  providers: [{ provide: HOST_COMPONENT, useExisting: ClientMt103GeneralDetailsComponent }]
})
export class ClientMt103GeneralDetailsComponent extends Mt103GeneralDetailsComponent {
  swiftXCharSet = '';
  iBANAccoutNumberRegex = '';
  FT_PAYMENT_DETAILS_FOR_BENE = 'ftPaymentDetailsForBene';
  FT_IBAN_CHECKER = 'ftIbanChecker';
  exchangeRateConfig: any;

  protected clientCommonService = inject(ClientCommonService);
  protected clientAccountsLookupService = inject(ClientAccountsLookupService);

  ngOnInit(): void {
    super.ngOnInit();
    this.commonService.loadDefaultConfiguration().subscribe(response => {
      if (response) {
        this.iBANAccoutNumberRegex = response.iBANAccoutNumberRegex;
        this.swiftXCharSet = response.swiftXCharacterSet;
        if(this.form.get(this.FT_PAYMENT_DETAILS_FOR_BENE) && this.swiftXCharSet){
          this.form.get(this.FT_PAYMENT_DETAILS_FOR_BENE).addValidators(Validators.pattern(this.swiftXCharSet));
        }
        if(this.form.get(this.FT_IBAN_CHECKER) && this.iBANAccoutNumberRegex){
          this.form.get(this.FT_IBAN_CHECKER).addValidators(Validators.pattern(this.iBANAccoutNumberRegex));
        }
      }
    });
    this.getExchangeRateConfiguration();
    if(this.form.get(FccGlobalConstant.FT_BENE_CUR_CODE)?.value?.label || this.form.get(FccGlobalConstant.FT_CURRCODE)?.value?.label){
      const currencyCode = this.form.get(FccGlobalConstant.FT_BENE_CUR_CODE)?.value?.label ?? this.form.get(FccGlobalConstant.FT_CURRCODE)?.value?.label;
      this.clientAccountsLookupService.refreshFTMT103Currency(this.form, currencyCode);
    }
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

  onChangeFtIbanChecker(){
    this.clientCommonService.validateIbanChecker(this.form, this.FT_IBAN_CHECKER);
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
      super.onBlurAmountToUtilise1();
      super.handleAmountToUtilise({target: {id: FccGlobalConstant.FX_AMOUNT_TO_UTILISE_FIELD}});
    } else {
      this.form.get('ftFxRate')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
      this.form.get('ftFxRate').setValue(null);
      this.form.get(FccGlobalConstant.FX_AMOUNT_TO_UTILISE_FIELD).setValue(null);
    }
  }
}
