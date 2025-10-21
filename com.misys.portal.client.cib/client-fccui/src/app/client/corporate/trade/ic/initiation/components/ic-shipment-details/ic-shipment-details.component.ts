import { Component, ElementRef, OnInit } from '@angular/core';
import { Validators } from '@angular/forms';
import { Router, ActivatedRoute } from '@angular/router';
import { TranslateService } from '@ngx-translate/core';
import { IcProductComponent, CommonService, LeftSectionService, PrevNextService, CorporateCommonService, UtilityService, SaveDraftService, SearchLayoutService, FormModelService, FormControlService, ProductStateService, EventEmitterService, TransactionDetailService, PhrasesService, ProductComponent, FccGlobalConstantService, ResolverService, FilelistService, CurrencyConverterPipe, IcProductService, CustomCommasInCurrenciesPipe, MultiBankService, FccGlobalConstant, FCCFormGroup, HOST_COMPONENT } from 'fccui';
import { DynamicDialogRef, ConfirmationService } from 'primeng';

@Component({
  selector: 'app-ic-shipment-details',
  templateUrl: './../../../../../../base/model/form.render.html',
  // templateUrl: './ic-shipment-details.component.html',
  styleUrls: ['./ic-shipment-details.component.scss'],
       providers: [{ provide: HOST_COMPONENT, useExisting: IcShipmentDetailsComponent }]
  
})
export class IcShipmentDetailsComponent extends IcProductComponent implements OnInit {

  // @Output() messageToEmit = new EventEmitter<string>();

  form: FCCFormGroup;
  module = `${this.translateService.instant('icShipmentDetails')}`;
  contextPath: any;
  tnxTypeCode: any;
  params = 'params';
  rendered = 'rendered';
  icNamedPlace = 'icNamedPlace';
  exwork = 'exwork';
  freecarrier = 'freecarrier';
  freealong = 'freealong';
  freeboard = 'freeboard';
  costandfreight = 'costandfreight';
  costinfreight = 'costinfreight';
  deleverdterminal = 'deleverdterminal';
  deleverdplace = 'deleverdplace';
  carriagepaid = 'carriagepaid';
  carriageinsurance = 'carriageinsurance';
  deleverdpaid = 'deleverdpaid';
  readonly = 'readonly';
  year2020 = '2020';
  year2010 = '2010';
  yearOther = 'OTHER';
  incoTermValues = [];
  incoTermsRules = [];
  icdescOfGoodsText = 'icdescOfGoodsText';
  option: any;
  enteredCharCount = 'enteredCharCount';
  incotermsDetails: any;
  termValues = [];
  bankName:any;
  entities = [];

  constructor(protected commonService: CommonService, protected leftSectionService: LeftSectionService,
    protected router: Router, protected translateService: TranslateService,
    protected prevNextService: PrevNextService, protected corporateCommonService: CorporateCommonService,
    protected utilityService: UtilityService, protected saveDraftService: SaveDraftService,
    protected searchLayoutService: SearchLayoutService,
    protected formModelService: FormModelService, protected formControlService: FormControlService,
    protected stateService: ProductStateService, protected route: ActivatedRoute,
    protected eventEmitterService: EventEmitterService, protected transactionDetailService: TransactionDetailService,
    protected phrasesService: PhrasesService, protected productComponent: ProductComponent, protected elementRef: ElementRef,
    public fccGlobalConstantService: FccGlobalConstantService, protected resolverService: ResolverService,
    protected fileList: FilelistService, protected dialogRef: DynamicDialogRef,
    protected currencyConverterPipe: CurrencyConverterPipe, protected icProductService: IcProductService,
    protected confirmationService: ConfirmationService, protected customCommasInCurrenciesPipe: CustomCommasInCurrenciesPipe,
    protected multiBankService: MultiBankService) {
    super(eventEmitterService, stateService, commonService, translateService, confirmationService, customCommasInCurrenciesPipe,
      searchLayoutService, utilityService, resolverService, fileList, dialogRef, currencyConverterPipe, icProductService);
  }

  ngOnInit(): void {
    super.ngOnInit();
    this.contextPath = this.fccGlobalConstantService.contextPath;
    this.tnxTypeCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.TNX_TYPE_CODE);
    this.option = this.commonService.getQueryParametersFromKey(FccGlobalConstant.OPTION);
    if(this.bankName){
      this.getIncotermsDetails();
      this.setIncoTerms();
    }else{
      this.setEntitiesList();
    }
    
    this.initializeFormGroup();
    this.form.get('icIncoTerms')[this.params][this.readonly] =
      this.form.get(FccGlobalConstant.INCO_TERMS_RULES).value ? false : true;
    // if (this.form.get('icNamedPlace').value || this.form.get('icIncoTerms').value.label) {
    //   this.form.get('icNamedPlace')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
    // } else {
    //   this.form.get('icNamedPlace')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
    // }
    // this.commonService.checkForBankName(this.stateService, this.form, 'icBankDetails',
    //   FccGlobalConstant.REMITTING_BANK, FccGlobalConstant.INCO_TERMS_RULES,
    //   FccGlobalConstant.INCO_TERM_RULES_MESSAGE_FOR_REMITTING_BANK);
    this.updateNarrativeCount();
  }

  setEntitiesList(){

    const productCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT);
    let subProductCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.SUB_PRODUCT_CODE);
    
    subProductCode = subProductCode ? subProductCode : '';
    this.multiBankService.getCustomerBankDetails(productCode, subProductCode).subscribe(
      res => {
        this.entities = [];
        res?.items.forEach(entity => {
          this.entities.push(entity);
        });
        this.setBankName();
      }
    );
   
    
  }
  setBankName(){
    let entityName = this.stateService.getSectionData('icDrawerDraweeDetails').get('icDraweeEntity')?.value;
    let selectedEntity = '';
    if(entityName){
      selectedEntity = this.entities.find((data)=>data['entityName'] == entityName.name);
      this.bankName = selectedEntity['banks'][0]?.bankShortName;
    }else{
      entityName = this.stateService.getSectionData('icDrawerDraweeDetails').get('icDraweeName')?.value;
      if(entityName){
        selectedEntity = this.entities[0];
        this.bankName = selectedEntity['banks'][0]?.bankShortName;
      }
    }
    this.getIncotermsDetails();
    this.setIncoTerms();
  }

  updateNarrativeCount() {
    if (this.form.get('icdescOfGoodsText').value) {
      const count = this.commonService.counterOfPopulatedData(this.form.get('icdescOfGoodsText').value);
      this.form.get('icdescOfGoodsText')[this.params][this.enteredCharCount] = count;
    }
  }

  /**
   * Initialise the form from state servic
   */
  initializeFormGroup() {
    const sectionName = 'icShipmentDetails';
    this.form = this.stateService.getSectionData(sectionName);
    this.patchFieldParameters(this.form.get(FccGlobalConstant.INCO_TERMS_RULES), { options: this.incoTermsRules });
    if (this.tnxTypeCode === FccGlobalConstant.N002_NEW) {
      this.form.get(this.icdescOfGoodsText)[FccGlobalConstant.PARAMS][FccGlobalConstant.PHRASE_ENABLED] = true;
    } else {
      this.form.get(this.icdescOfGoodsText)[FccGlobalConstant.PARAMS][FccGlobalConstant.PHRASE_ENABLED] = false;
    }
    // if (this.tnxTypeCode === FccGlobalConstant.N002_AMEND) {
    //   this.amendFormFields();
    // }
  }

  onClickIncoTermsRules(event) {
    if (this.form.get(FccGlobalConstant.INCO_TERMS_RULES).value) {
      this.form.get('icIncoTerms')[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = false;
      this.setMandatoryField(this.form, 'icIncoTerms', true);
      this.setIncoTerms();
    }
    this.removeMandatoryForTemplate(['icIncoTerms']);
  }


  onClickIncoTerms(event) {
    const termsValue = event.value.label;
    if (termsValue !== undefined) {
      if (termsValue !== '') {
        this.setMandatoryField(this.form, 'icNamedPlace', true);
        // this.form.get('icNamedPlace')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
      } else if (termsValue === '') {
        this.form.get('icNamedPlace').reset();
        this.setMandatoryField(this.form, 'icNamedPlace', false);
        this.form.get('icNamedPlace').setValidators([Validators.maxLength(FccGlobalConstant.LENGTH_60)]);
        // this.form.get('icNamedPlace')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
      }
      this.form.get('icNamedPlace').updateValueAndValidity();
    }
    this.removeMandatoryForTemplate(['icNamedPlace']);
  }

  onClickPhraseIcon(event: any, key: any) {
    this.phrasesService.getPhrasesDetails(this.form, 'IC', key);
  }

  removeMandatoryForTemplate(fields: any) {
    if (this.option === FccGlobalConstant.TEMPLATE) {
      this.setMandatoryFields(this.form, fields, false);
    }
  }
  ngOnDestroy() {
    this.stateService.setStateSection('icShipmentDetails', this.form);
  }

  getIncotermsDetails() {
    this.corporateCommonService.getValues(this.fccGlobalConstantService.incotermDetails).subscribe(
      response => {
        if (response.status === FccGlobalConstant.LENGTH_200) {
          let sectionForm: FCCFormGroup;
          
          sectionForm = this.stateService.getSectionData("icBankDetails");
          // sectionForm2 = sectionForm.get(FccGlobalConstant.REMITTING_BANK) as FCCFormGroup;
          // bankName = sectionForm.get(FccGlobalConstant.BANK_NAME_LIST).value;
          if (this.bankName !== undefined || this.bankName !== '') {
            this.handleIncoTerms(response, this.bankName);
          }
        }
      });
  }

  private handleIncoTerms(response: any, bankName: any) {
    this.incotermsDetails = response.body.incotermDetailsList;
    if (this.incotermsDetails !== undefined && this.incotermsDetails.length > 0) {
      for (const i of this.incotermsDetails) {
        const respBank = i.bankName;
        if (bankName === respBank) {
          const largeParamKeyListarr = i.largeParamKeyList;
        for (const j of largeParamKeyListarr) {
            const incoRules = j.incotermsRules;
            this.incoTermsRules.push({ label: incoRules, value: incoRules });
           }
        }
      }
    }
  }

  setIncoTerms() {
    const incotermValue = this.form?.get(FccGlobalConstant.INCO_TERMS_RULES).value;
    let sectionForm: FCCFormGroup;
    let sectionForm2: FCCFormGroup;
    // let bankName;
    // sectionForm = this.stateService.getSectionData('icBankDetails');
    // bankName = sectionForm.get(FccGlobalConstant.BANK_NAME_LIST).value;
       if (this.bankName !== undefined || this.bankName !== '') {
      this.addIncoTermValues(incotermValue, this.bankName);
    }
    this.patchFieldParameters(this.form?.get('icIncoTerms'), { options: this.termValues });
  }

  addIncoTermValues(incotermValue: any, bankName: any) {
    if (this.incotermsDetails !== undefined && this.incotermsDetails.length > 0) {
      for (let i = 0; i < this.incotermsDetails.length; i++) {
        const respBank = this.incotermsDetails[i].bankName;
        if (bankName === respBank) {
          const largeParamKeyListarr = this.incotermsDetails[i].largeParamKeyList;
          for (let j = 0; j < largeParamKeyListarr.length; j++) {
            const incoRules = largeParamKeyListarr[j].incotermsRules;
            if (incotermValue === incoRules) {
              this.termValues = [];
              const incoparams = largeParamKeyListarr[j].incotermValues;
              for (let k = 0; k < incoparams.length; k++) {
                this.termValues.push({ label: `${this.translateService.instant(incoparams[k])}`, value: incoparams[k] });
              }

            }
          }
        }
      }
    }
  }

  onChangeIncoTermsRules(event, key) {
    this.form.get('icIncoTerms').setValue('');
    this.form.get('icNamedPlace').setValue('');
    this.setMandatoryField(this.form, 'icNamedPlace', false);
    this.form.get('icNamedPlace').updateValueAndValidity();

  }
} {

}
