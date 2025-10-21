import { Component, OnInit } from '@angular/core';
import { ClientIcProductComponent } from '../client-ic-product/client-ic-product.component';
import { CommonService, CurrencyConverterPipe, CustomCommasInCurrenciesPipe, DropDownAPIService, DropdownObj, EventEmitterService, FCCFormGroup, FccGlobalConstant, FccGlobalConstantService, FccTaskService, FilelistService, HOST_COMPONENT, IcProductService, LcConstant, MultiBankService, ProductStateService, ResolverService, SearchLayoutService, SessionValidateService, TabPanelService, UtilityService } from 'fccui';
import { TranslateService } from '@ngx-translate/core';
import { ConfirmationService, DynamicDialogRef } from 'primeng';

@Component({
  selector: 'app-ic-bank-details',
  // templateUrl: './../../../../../../base/model/form.render.html',
  templateUrl: './ic-bank-details.component.html',
  styleUrls: ['./ic-bank-details.component.scss'],
     providers: [{ provide: HOST_COMPONENT, useExisting: IcBankDetailsComponent }]
  
})
export class IcBankDetailsComponent extends ClientIcProductComponent implements OnInit{
  form: FCCFormGroup;
  corporateBanks = [];
  corporateReferences = [];
  option: any;
    entityName: any;
  presentingBankResponse;
  lcConstant = new LcConstant();
    hostComponentData: any;



  constructor(protected commonService: CommonService, protected translateService: TranslateService,
    protected utilityService: UtilityService, protected sessionValidation: SessionValidateService,
    protected searchLayoutService: SearchLayoutService, protected confirmationService: ConfirmationService,
    protected stateService: ProductStateService,protected eventEmitterService: EventEmitterService, protected customCommasInCurrenciesPipe: CustomCommasInCurrenciesPipe,
    protected fileList: FilelistService, protected resolverService: ResolverService,protected dropdownAPIService: DropDownAPIService,
    protected dialogRef: DynamicDialogRef,public fccGlobalConstantService: FccGlobalConstantService, currencyConverterPipe: CurrencyConverterPipe,
    protected multiBankService: MultiBankService,protected taskService: FccTaskService, protected icProductService : IcProductService,
    protected tabPanelService: TabPanelService
  ) {

    super(eventEmitterService, stateService, commonService, translateService, confirmationService, customCommasInCurrenciesPipe,
      searchLayoutService, utilityService, resolverService, fileList, dialogRef,currencyConverterPipe,icProductService);
           this.hostComponentData = HOST_COMPONENT;

   }

   ngOnInit(): void {
    
    window.scroll(0, 0);
    
    this.option = this.commonService.getQueryParametersFromKey(FccGlobalConstant.OPTION);
    this.form = this.stateService.getSectionData('icBankDetails');
    this.commonService.getBankDetails().subscribe(data => {
      // this.bankDetails = data as string[];
      // this.form.get('bankNameList').setValue(data.name);
      this.form.get('presentingName').setValue(data.name);
      this.form.get('presentingBankName').setValue(data.shortName);
      this.form.get('presentingAbbvName').setValue(data.shortName);
      this.form.get('presentingBankAbbvAame').setValue(data.shortName);
      this.form.get('presentingName').patchValue(data.name);
      this.form.get('presentingBankName').patchValue(data.shortName);
      this.form.get('presentingAbbvName').patchValue(data.shortName);
      this.form.get('presentingBankAbbvAame').patchValue(data.shortName);
      this.form.get('presentingName').updateValueAndValidity();
      this.form.get('presentingBankName').updateValueAndValidity();
      this.form.get('presentingAbbvName').updateValueAndValidity();
      this.form.get('presentingBankAbbvAame').updateValueAndValidity();
    });
    this.setBankNameList();

    const val = this.dropdownAPIService.getInputDropdownValue(this.corporateBanks, 'bankNameList', this.form);
    this.multiBankService.setCurrentBank(val);
    
    this.getCorporateReferences();
    if (this.option === FccGlobalConstant.TEMPLATE) {
      this.removeMandatoryForTemplate(['bankNameList']);
      this.form.get('bankNameList').setErrors({ required: false });
      this.form.get('bankNameList').clearValidators();
      this.form.get('issuerReferenceList').setErrors({ required: false });
      this.form.get('issuerReferenceList').clearValidators();
    }
    if (this.option === FccGlobalConstant.EXISTING) {
      this.form.get('issuerReferenceList').setValue(FccGlobalConstant.EMPTY_STRING);
      this.form.get('issuerReferenceList').setErrors({ required: false });
      this.form.get('issuerReferenceList').clearValidators();
    }
    // this.updateNarrativeCount();
    
  }



  setBankNameList() {
    this.corporateBanks = [];
    this.multiBankService.getBankList().forEach(bank => {
      this.corporateBanks.push(bank);
    });
    this.patchFieldParameters(this.form.get('bankNameList'), { options: this.corporateBanks });
  }

  onClickIssuerReferenceList(event) {
    if (event.value) {
      // sync with task entity TODO: revisit
      this.patchFieldValueAndParameters(this.form.get('issuerReferenceList'), event.value, {});
      this.form.get('issuerReferenceList').setValue(event.value);
      this.form.get('issuerReferenceList').patchValue(event.value);
      this.form.get('issuerReferenceList').updateValueAndValidity();
    }
  }

  // getCorporateReferences() {
  //   this.patchFieldParameters(this.form.get('issuerReferenceList'), { options: [] });
  //   // this.entityName = this.stateService.getSectionData(FccGlobalConstant.DRAWER_DRAWEE).get('drawerEntity').value.shortName;
  //   // if (this.entityName !== undefined && this.entityName !== null  && this.entityName !== '') {
  //   //   this.form.get('issuerReferenceList')[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = false;
  //   // } else {
  //   //    this.form.get('issuerReferenceList')[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = true;
  //   // }
  //   this.form.get('issuerReferenceList')[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = false;
  //   this.setIssuerReferenceList();
  // }

  getCorporateReferences() {
  this.patchFieldParameters(this.form.get('issuerReferenceList'), { options: [] });
  this.entityName = this.stateService.getSectionData('icDrawerDraweeDetails').get('icDrawerEntity').value;
  // if (this.entityName === '') {
  //   this.form.get('issuerReferenceList')[this.params][this.readOnly] = true;
  // } else {
  //   this.form.get('issuerReferenceList')[this.params][this.readOnly] = false;
  // }
  this.setIssuerReferenceList();
}

// setIssuerReferenceList() {
//     this.corporateReferences = [];
//     let defaultReference = [];
//     let defaultReferenceVal = null;
//     let defaultReferenceSet = [];
//     let isDefaultRef = false;
//     const defaultRef = this.commonService.corporateDetails;
//     const referenceList = this.multiBankService.getReferenceList();
//     if(this.commonService.isNonEmptyValue(defaultRef)){
//         Object.keys(defaultRef).forEach(ref => {
//           if(ref === 'references') {
//             defaultReference.push(defaultRef.references);
//           }
//         });
//         defaultReference.forEach(ref => {
//           for (const value of ref) {
//               if(value.defaultReference) {
//                 defaultReferenceVal = value.reference;
//               }
//             }
//         });
//       }
//     referenceList.forEach(reference => {
//       this.corporateReferences.push(reference);
//       this.corporateReferences.forEach(ref => {
//         Object.keys(ref).forEach(value => {
//           if(this.form.get(FccGlobalConstant.ISSUER_REFERENCE_LIST) && this.form.get(FccGlobalConstant.ISSUER_REFERENCE_LIST).value !== ''){
//             return isDefaultRef =false;
//           }
//           else if(this.commonService.isNonEmptyValue(defaultReference) && ref.value === defaultReferenceVal) {
//             isDefaultRef =true;
//             return defaultReferenceSet.push(ref);
//           }
//         });
//       });
//     });
//     const isDefaultFirst = this.corporateReferences.length === FccGlobalConstant.LENGTH_1;
//     let val;
//     if(isDefaultRef) {
//       val = this.dropdownAPIService.
//       getInputDropdownValue(defaultReferenceSet, FccGlobalConstant.ISSUER_REFERENCE_LIST, this.form, isDefaultRef);
//     } else {
//       val = this.dropdownAPIService.
//                    getInputDropdownValue(this.corporateReferences, FccGlobalConstant.ISSUER_REFERENCE_LIST, this.form, isDefaultFirst);
//     }
//     this.patchFieldParameters(this.form.get('issuerReferenceList'), { options: this.corporateReferences });
//     val = this.multiBankService.updateRefonEntityChange && !isDefaultFirst ? '' : val;
//     this.form.get('issuerReferenceList').setValue(val);
//     if (this.mode == FccGlobalConstant.VIEW && this.operation == FccGlobalConstant.LIST_INQUIRY) {
//       const tabSectionControlMap = this.tabPanelService.getTabSectionControlMap();
//       this.patchFieldParameters(tabSectionControlMap.get(FccGlobalConstant.EC_BANK_DETAILS).get(FccGlobalConstant.BANK_NAME_LIST),
//       { options:this.corporateReferences });
//       const valObj : DropdownObj = { label: "", value: "" };
//       const valueDisplayed = this.dropdownAPIService
//       .getDropDownFilterValueObj(this.corporateReferences, FccGlobalConstant.BANK_NAME_LIST, this.form);
//        valObj.label = valueDisplayed[FccGlobalConstant.LABEL];
//        if (valObj && this.commonService.isnonEMptyString(valObj.label)) {
//          this.form.get(FccGlobalConstant.BANK_NAME_LIST).setValue(valObj.label);
//          if(this.stateService.getSectionData(FccGlobalConstant.EC_BANK_DETAILS, undefined, false, FccGlobalConstant.EVENT_STATE))
//          {
//            this.stateService.getSectionData(FccGlobalConstant.EC_BANK_DETAILS, undefined, false, FccGlobalConstant.EVENT_STATE)
//            .get(FccGlobalConstant.REMITTING_BANK).get(FccGlobalConstant.ISSUER_REFERENCE_LIST).setValue(valObj.label);
//           }
//         }
//       }
//       // if (this.corporateReferences.length === 1) {
//       //   this.form.get('issuerReferenceList')[this.params][this.disabled] = true;
//       // } else {
//       //   this.form.get('issuerReferenceList')[this.params][this.disabled] = false;
//       // }
//     // if (this.tnxTypeCode && this.tnxTypeCode === FccGlobalConstant.N002_AMEND
//     //   && this.form.get('issuerReferenceList').value !== FccGlobalConstant.EMPTY_STRING) {
//     //   this.patchFieldParameters(this.form.get('issuerReferenceList'), { amendPersistenceSave: true });
//     //   const valObj : DropdownObj = { label: "", value: "" };
//     //   const valueDisplayed = this.dropdownAPIService.getDropDownFilterValueObj(this.corporateReferences, 'issuerReferenceList', this.form);
//     //   valObj.label = valueDisplayed[FccGlobalConstant.LABEL];
//     //   if (valObj) {
//     //     this.form.get('issuerReferenceList').setValue(valObj.label);
//     //   }
//     // }
//     this.form.get('issuerReferenceList')[this.params]['isNotRequiredForComparison'] = true;
//   }
  //  getCorporateReferences() {
  //   this.patchFieldParameters(this.form.get('issuerReferenceList'), { options: [] });
  //   this.entityName = this.stateService.getSectionData(FccGlobalConstant.DRAWER_DRAWEE).get('drawerEntity').value ?
  //   this.stateService.getSectionData(FccGlobalConstant.DRAWER_DRAWEE).get('drawerEntity').value :
  //   this.stateService.getSectionData(FccGlobalConstant.DRAWER_DRAWEE).get('drawerEntity').value.shortName;
  //   if (this.entityName !== undefined && this.entityName !== null && this.entityName !== '') {
  //     this.form.get('issuerReferenceList')[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = false;
  //   } else {
  //      this.form.get('issuerReferenceList')[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = true;
  //   }
   
  //   this.setIssuerReferenceList();
  // }

  removeMandatoryForTemplate(fields: any) {
    if (this.option === FccGlobalConstant.TEMPLATE) {
      this.setMandatoryFields(this.form, fields, false);
    }
  }

  setIssuerReferenceList() {
    this.corporateReferences = [];
    let defaultRef: any = this.commonService.corporateDetails;
    // const referenceList = this.multiBankService.getReferenceList();
    defaultRef.references.forEach(reference => {
      this.corporateReferences.push({label:reference.reference, value:reference.reference});
    });
    // const valObj : DropdownObj = { label: "", value: "" };
    const val = this.dropdownAPIService.getInputDropdownValue(this.corporateReferences, 'issuerReferenceList', this.form);
    this.patchFieldParameters(this.form.get('issuerReferenceList'), { options: this.corporateReferences });
    this.form.get('issuerReferenceList').setValue(val);
  }

  onKeyupRemittingBankNameIcons(event, key) {
    const keycodeIs = event.which || event.keyCode;
    if (keycodeIs === this.lcConstant.thirteen) {
      this.onClickIcRemittingBankNameIcons(event, key);
    }
  }

  onClickIcRemittingBankNameIcons(event, key) {
    const header = `${this.translateService.instant('listOfBanks')}`;
    const productCode = 'productCode';
    const subProductCode = 'subProductCode';
    const headerDisplay = 'headerDisplay';
    const buttons = 'buttons';
    const savedList = 'savedList';
    const option = 'option';
    const downloadIconEnabled = 'downloadIconEnabled';
    const obj = {};
    obj[productCode] = '';
    obj[option] = 'staticBank';
    obj[subProductCode] = '';
    obj[buttons] = false;
    obj[savedList] = false;
    obj[headerDisplay] = false;
    obj[downloadIconEnabled] = false;
    const urlOption = this.commonService.getQueryParametersFromKey(FccGlobalConstant.OPTION);
    const tnxType = this.commonService.getQueryParametersFromKey(FccGlobalConstant.TNX_TYPE_CODE);
    if (urlOption === FccGlobalConstant.TEMPLATE) {
      const templateCreation = 'templateCreation';
      obj[templateCreation] = true;
    }
    this.resolverService.getSearchData(header, obj);
    this.presentingBankResponse = this.searchLayoutService.searchLayoutDataSubject.subscribe((presentingResponse) => {
      
      if (presentingResponse && presentingResponse !== null && presentingResponse.responseData && presentingResponse.responseData !== null) {
        
        presentingResponse.responseData.NAME ? this.form.get('bankNameList').patchValue(presentingResponse.responseData.NAME) :
        this.form.get('bankNameList').patchValue(presentingResponse.responseData[0]);
        presentingResponse.responseData.ADDRESS_LINE_1 ? this.form.get('icRemittingBankAddress')
        .patchValue(presentingResponse.responseData.ADDRESS_LINE_1) :
        this.form.get('icRemittingBankAddress').patchValue(presentingResponse.responseData[1]);
      }
    });
  }
}
