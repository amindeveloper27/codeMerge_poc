import { Component, OnInit } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { AccountDetailsList, CommonService, UtilityService, SessionValidateService, SearchLayoutService, ProductStateService, EventEmitterService, CustomCommasInCurrenciesPipe, FilelistService, ResolverService, DropDownAPIService, FccGlobalConstantService, CurrencyConverterPipe, MultiBankService, FccTaskService, AmendCommonService, CorporateCommonService, DashboardService, FccGlobalConstant, IcProductService, FCCFormGroup, HOST_COMPONENT } from 'fccui';
import { ConfirmationService, DynamicDialogRef } from 'primeng';
import { ClientIcProductComponent } from '../client-ic-product/client-ic-product.component';

@Component({
  selector: 'app-ic-instructions-to-bank',
  // templateUrl: './../../../../../../base/model/form.render.html',
  templateUrl: './ic-instructions-to-bank.component.html',
  styleUrls: ['./ic-instructions-to-bank.component.scss'],
    providers: [{ provide: HOST_COMPONENT, useExisting: IcInstructionsToBankComponent }]
  
})
export class IcInstructionsToBankComponent extends ClientIcProductComponent implements OnInit {

  IC_PRINCIPAL_ACT_CONST = 'icPrincipalAct';
  IC_FEE_ACT_CONST = 'icFeeAct';
  form: FCCFormGroup;
  module = `${this.translateService.instant('icBankInstructions')}`;
  sectionName = 'icBankInstructions';
  tnxTypeCode: any;
  accounts = [];
  isStaticAccountEnabled: boolean;
  accountDetailsList: AccountDetailsList;
  entityName: any;
  entityNameRendered: any;
  entitiesList: any;

  constructor(protected commonService: CommonService, protected translateService: TranslateService,
    protected utilityService: UtilityService, protected sessionValidation: SessionValidateService,
    protected searchLayoutService: SearchLayoutService, protected confirmationService: ConfirmationService,
    protected stateService: ProductStateService, protected eventEmitterService: EventEmitterService,
    protected customCommasInCurrenciesPipe: CustomCommasInCurrenciesPipe,
    protected fileList: FilelistService, protected resolverService: ResolverService,
    protected dropdownAPIService: DropDownAPIService,
    protected dialogRef: DynamicDialogRef,
    public fccGlobalConstantService: FccGlobalConstantService,
    currencyConverterPipe: CurrencyConverterPipe,
    protected multiBankService: MultiBankService,
    protected taskService: FccTaskService,
    protected amendCommonService: AmendCommonService,
    protected corporateCommonService: CorporateCommonService,
    protected dashboardService: DashboardService, icProductService: IcProductService) {
    super(eventEmitterService, stateService, commonService, translateService, confirmationService, customCommasInCurrenciesPipe,
      searchLayoutService, utilityService, resolverService, fileList, dialogRef, currencyConverterPipe,icProductService);
  }

  ngOnInit(): void {
    super.ngOnInit();
    window.scroll(0, 0);
    this.tnxTypeCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.TNX_TYPE_CODE);
    this.initializeFormGroup();
    
    let draweeEntity = this.stateService.getSectionData('icDrawerDraweeDetails').get('icDraweeEntity');
    this.entityName = draweeEntity?.value?.shortName;
    this.entityNameRendered = draweeEntity['params'].rendered;
    this.entitiesList = draweeEntity['options'].length;
    this.getStaticAccounts();
    this.updateNarrativeCount();
  }

  updateNarrativeCount() {
    if (this.form.get('icOtherInst').value) {
      const count = this.commonService.counterOfPopulatedData(this.form.get('icOtherInst').value);
      this.form.get('icOtherInst')[this.params]['enteredCharCount'] = count;
    }
  }

  initializeFormGroup() {
    this.form = this.stateService.getSectionData(this.sectionName);
    if (this.tnxTypeCode === FccGlobalConstant.N002_NEW) {
      this.form.get('icOtherInst')[this.params][FccGlobalConstant.PHRASE_ENABLED] = true;
    } else {
      this.form.get('icOtherInst')[this.params][FccGlobalConstant.PHRASE_ENABLED] = false;
    }
    if (this.tnxTypeCode === FccGlobalConstant.N002_AMEND) {
      this.amendFormFields();
    }
  }

  amendFormFields() {
    this.amendCommonService.setValueFromMasterToPrevious(this.sectionName);
  }

  getStaticAccounts() {
    const productCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT);
    this.isStaticAccountEnabled = this.commonService.getIsStaticAccountEnabled();
    if (this.isStaticAccountEnabled) {
      this.corporateCommonService.getStaticAccounts(this.fccGlobalConstantService.getStaticDataLimit(), productCode)
        .subscribe(response => {
            this.updateAccounts(response.body);
        });
    } else {
      this.commonService.getUserProfileAccount(productCode, this.entityName).subscribe(
        accountsResponse => {
          this.updateAccounts(accountsResponse);
        });
    }
  }

  updateAccounts(body: any) {
    this.accountDetailsList = body;
    let emptyCheck = true;
    if (this.entityName !== undefined && this.entityName !== '') {
     this.accountDetailsList.items.forEach(value => {
      if ((this.isStaticAccountEnabled && (this.entityName === value.entityShortName || value.entityShortName === '*')) ||
      (!this.isStaticAccountEnabled)) {
          if (emptyCheck) {
            const empty: { label: string; value: any } = {
              label: '',
              value: ''
            };
            this.accounts.push(empty);
            emptyCheck = false;
          }
          const account: { label: string; value: any } = {
          label: value.number,
          value: value.number
        };
          this.accounts.push(account);
      }
      });
     this.patchFieldParameters(this.form.get(this.IC_PRINCIPAL_ACT_CONST), { options: this.getUpdatedAccounts() });
     this.patchFieldParameters(this.form.get(this.IC_FEE_ACT_CONST), { options: this.getUpdatedAccounts() });

    } else if (this.entityNameRendered !== undefined) {
    this.patchUpdatedAccounts(emptyCheck);
  } else {
    this.patchUpdatedAccounts(emptyCheck);
    }
    if (this.entityName === undefined && this.entitiesList > 1) {
      this.patchFieldParameters(this.form.get(this.IC_PRINCIPAL_ACT_CONST), { options: [] });
      this.patchFieldParameters(this.form.get(this.IC_FEE_ACT_CONST), { options: [] });
    }
    this.updateBankValue();
  }


  getUpdatedAccounts(): any[] {
    return this.accounts;
  }

  updateBankValue() {
    if (this.tnxTypeCode === FccGlobalConstant.N002_AMEND) {
      const principalAct = this.stateService.getValue(this.sectionName, this.IC_PRINCIPAL_ACT_CONST, false);
      const feeAct = this.stateService.getValue(this.sectionName, this.IC_FEE_ACT_CONST, false);
      let exists = this.accounts.filter(
        task => task.label === principalAct);
      if (exists.length > 0) {
        this.form.get(this.IC_PRINCIPAL_ACT_CONST).setValue(this.accounts.filter(
          task => task.label === principalAct)[0].value);
      }
      exists = this.accounts.filter(
        task => task.label === feeAct);
      if (exists.length > 0) {
        this.form.get(this.IC_FEE_ACT_CONST).setValue(this.accounts.filter(
          task => task.label === feeAct)[0].value);
      }
    }
  }

  patchUpdatedAccounts(emptyCheck) {
    this.accountDetailsList.items.forEach(value => {
      if (emptyCheck) {
        const empty: { label: string; value: any } = {
          label: '',
          value: {
            label: '' ,
            id: '',
            type: '',
            currency:  '',
            shortName: '' ,
            entity: ''
          }
        };
        this.accounts.push(empty);
        emptyCheck = false;
      }
      const account: { label: string; value: any } = {
        label: value.number,
        value: value.number
      };
      if (this.accountDetailsList.items && this.accountDetailsList.items.length !== this.accounts.length - 1) {
        this.accounts.push(account);
      }
    });
    this.patchFieldParameters(this.form.get(this.IC_PRINCIPAL_ACT_CONST), { options: this.getUpdatedAccounts() });
    this.patchFieldParameters(this.form.get(this.IC_FEE_ACT_CONST), { options: this.getUpdatedAccounts() });
  }
}

