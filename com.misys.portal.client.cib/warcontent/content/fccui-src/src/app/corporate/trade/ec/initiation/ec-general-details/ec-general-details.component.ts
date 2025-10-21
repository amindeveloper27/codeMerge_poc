import { AfterViewInit, Component, EventEmitter, OnInit, Output } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { TranslateService } from '@ngx-translate/core';
import { ConfirmationService } from 'primeng';
import { DialogService, DynamicDialogRef } from 'primeng/dynamicdialog';
import { AmendCommonService } from './../../../../common/services/amend-common.service';
import { FccGlobalConstantService } from '../../../../../common/core/fcc-global-constant.service';
import { FccGlobalConstant } from '../../../../../common/core/fcc-global-constants';
import { FormModelService } from '../../../../../common/services/form-model.service';
import { ProductMappingService } from '../../../../../common/services/productMapping.service';
import { ResolverService } from '../../../../../common/services/resolver.service';
import { LcTemplateService } from '../../../../../common/services/lc-template.service';
import { SearchLayoutService } from '../../../../../common/services/search-layout.service';
import { TransactionDetailService } from '../../../../../common/services/transactionDetail.service';
import { FormControlService } from '../../../../../corporate/trade/lc/initiation/services/form-control.service';
import { LcConstant } from '../../../lc/common/model/constant';
import { ProductStateService } from '../../../lc/common/services/product-state.service';
import { SaveDraftService } from '../../../lc/common/services/save-draft.service';
import { CurrencyConverterPipe } from '../../../lc/initiation/pipes/currency-converter.pipe';
import { CustomCommasInCurrenciesPipe } from '../../../lc/initiation/pipes/custom-commas-in-currencies.pipe';
import { FilelistService } from '../../../lc/initiation/services/filelist.service';
import { PrevNextService } from '../../../lc/initiation/services/prev-next.service';
import { UtilityService } from '../../../lc/initiation/services/utility.service';
import { FCCFormGroup } from './../../../../../base/model/fcc-control.model';
import { CommonService } from './../../../../../common/services/common.service';
import { EventEmitterService } from './../../../../../common/services/event-emitter-service';
import { LeftSectionService } from './../../../../common/services/leftSection.service';
import {
  ConfirmationDialogComponent,
} from './../../../lc/initiation/component/confirmation-dialog/confirmation-dialog.component';
import { EcProductComponent } from './../ec-product/ec-product.component';
import { PhrasesService } from './../../../../../common/services/phrases.service';
import { EcProductService } from '../../services/ec-product.service';
import { HOST_COMPONENT } from './../../../../../shared/FCCform/form/form-resolver/form-resolver.directive';
import { FccTradeFieldConstants } from '../../../common/fcc-trade-field-constants';
import { Validators } from '@angular/forms';
import { FccGlobalConfiguration } from './../../../../../common/core/fcc-global-configuration';
import { FormatAmdNoService } from './../../../../../common/services/format-amd-no.service';
import { BehaviorSubject, Subscription } from 'rxjs';
import { FccTaskService } from '../../../../../common/services/fcc-task.service';
import { delay } from 'rxjs/operators';
import { TradeCommonService } from './../../../common/service/trade-common.service';
import { StructuredAddressService } from './../../../../../corporate/common/services/structured-address.service';
import { CollectionPaymentService } from '../../../common/service/collection-payment.service';

@Component({
  selector: 'app-ec-general-details',
  templateUrl: './ec-general-details.component.html',
  styleUrls: ['./ec-general-details.component.scss'],
  providers: [{ provide: HOST_COMPONENT, useExisting: EcGeneralDetailsComponent }]
})
export class EcGeneralDetailsComponent extends EcProductComponent implements OnInit, AfterViewInit {

  @Output() messageToEmit = new EventEmitter<string>();
  lcConstant = new LcConstant();
  form: FCCFormGroup;
  module = `${this.translateService.instant('generalDetails')}`;
  contextPath: any;
  progressivebar: number;
  tnxTypeCode: any;
  barLength: any;
  params = this.lcConstant.params;
  rendered = this.lcConstant.rendered;
  templateResponse;
  copyFromResponse;
  styleClass = this.lcConstant.styleClass;
  disabled = this.lcConstant.disabled;
  options = this.lcConstant.options;
  readonly = this.lcConstant.readonly;
  enteredCharCount = 'enteredCharCount';
  option: any;
  custRefLength;
  custRefRegex: string;
  mode: any;
  templateKey: string;
  refId: any;
  tnxStatCode: any;
  amdNoVal: any;
  templateIDSubProdCode: any;

  templteId;

  validCustRef: boolean;

  excludedFieldsNdSections: any;
  copyFromProductCode = '';
  excludingJsonFileKey = '';
  excludedfieldsArray = [];
  excludedSectionsArray = [];
  configuredKeysList = 'show.DA.tenor.description.text.area';
  keysNotFoundList: any[] = [];
  taskSubscription : Subscription;
  collectionOptionsValueArray = [];
  customerReferenceIdRegex: any;
  originalTemplateName;
  templPrevValue: any;
  isTenorDescriptionAreaEnabled = false;
  isMasterRequired: any;
  private templateSubject = new BehaviorSubject<boolean>(false);
  templateDelayedSubject$ = this.templateSubject.asObservable().pipe(delay(0));
  constructor(protected commonService: CommonService, protected leftSectionService: LeftSectionService,
              protected router: Router, protected translateService: TranslateService,
              protected prevNextService: PrevNextService,
              protected utilityService: UtilityService, protected saveDraftService: SaveDraftService,
              protected searchLayoutService: SearchLayoutService,
              protected lcTemplateService: LcTemplateService,
              protected formModelService: FormModelService, protected formControlService: FormControlService,
              protected stateService: ProductStateService, protected route: ActivatedRoute,
              protected eventEmitterService: EventEmitterService, protected transactionDetailService: TransactionDetailService,
              protected dialogService: DialogService, protected fccTaskService: FccTaskService,
              public fccGlobalConstantService: FccGlobalConstantService, protected productMappingService: ProductMappingService,
              protected fileList: FilelistService, protected dialogRef: DynamicDialogRef,
              protected confirmationService: ConfirmationService, protected customCommasInCurrenciesPipe: CustomCommasInCurrenciesPipe,
              protected resolverService: ResolverService, protected amendCommonService: AmendCommonService,
              public phrasesService: PhrasesService, protected fileListSvc: FilelistService,
              protected currencyConverterPipe: CurrencyConverterPipe, protected formatAmdNoService: FormatAmdNoService,
              protected fccGlobalConfiguration: FccGlobalConfiguration, protected ecProductService: EcProductService,
              protected tradeCommonService: TradeCommonService,
              protected structuredAddressService: StructuredAddressService, protected collectionPaymentService: CollectionPaymentService) {
      super(eventEmitterService, stateService, commonService, translateService, confirmationService, customCommasInCurrenciesPipe,
        searchLayoutService, utilityService, resolverService, fileList, dialogRef, currencyConverterPipe, ecProductService);
    }

  ngOnInit(): void {
    super.ngOnInit();
    this.contextPath = this.fccGlobalConstantService.contextPath;
    this.refId = this.commonService.getQueryParametersFromKey(FccGlobalConstant.REF_ID);
    this.tnxTypeCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.TNX_TYPE_CODE);
    this.option = this.commonService.getQueryParametersFromKey(FccGlobalConstant.OPTION);
    this.mode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.MODE);
    this.tnxStatCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.eventTnxStatCode);
    this.templteId = this.commonService.getQueryParametersFromKey(FccGlobalConstant.TEMPLATE_ID);
    this.operation = this.commonService.getQueryParametersFromKey('operation');
    this.commonService.loadDefaultConfiguration().subscribe(response => {
      if (response) {
        this.isTenorDescriptionAreaEnabled = response.isTenorDescriptionAreaEnabled;
        this.validCustRef = response.ValidationCustomerReference;
      }
    });
    this.commonService.loadDefaultConfiguration().subscribe(response => {
      if (response) {
        this.custRefRegex = response.customerReferenceTradeRegex;
        this.custRefLength = response.customerReferenceTradeLength;
        this.customerReferenceIdRegex = this.commonService.extractRegex(response.customerReferenceIdRegex,
           FccGlobalConstant.PRODUCT_EC, FccGlobalConstant.BANKREF);
      }
    });
    this.initializeFormGroup();
    this.updateBankReference();
    this.barLength = this.leftSectionService.progressBarPerIncrease(FccGlobalConstant.EC_GENERAL_DETAILS);
    this.leftSectionService.progressBarData.subscribe(
      data => {
        this.progressivebar = data;
      }
    );
    if (this.tnxTypeCode === FccGlobalConstant.N002_AMEND) {
      this.amendFormFields();
      // We need to patch the translated value for the docs send mode field to show properly in the Amend Screen
      // in view mode
      const val = this.form.get(FccGlobalConstant.EC_DOCS_SEND_MODE)?.value;
      this.form.get(FccGlobalConstant.EC_DOCS_SEND_MODE).setValue(`${this.translateService.instant(val)}`);
      this.form.get(FccGlobalConstant.EC_DOCS_SEND_MODE).updateValueAndValidity();
    }
    this.templateChanges();
    this.editModeDataPopulate();
    if (this.mode === FccGlobalConstant.DRAFT_OPTION && this.tnxTypeCode === FccGlobalConstant.N002_AMEND) {
      const productCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT);
      this.amendCommonService.compareTransactionAndMasterForAmend(productCode);
    }
    if (this.commonService.referenceId === undefined) {
      sessionStorage.removeItem(FccGlobalConstant.idempotencyKey);
    }
    this.setAmendmentNumbers();
    this.setAmendRequestNumber();
    this.getExcludedFieldsNdSections();
    this.templPrevValue = (this.commonService.isEmptyValue(localStorage.getItem('templPrevValue'))
    || localStorage.getItem('templPrevValue') === 'undefined')
    ? this.form.get('templateName').value : localStorage.getItem('templPrevValue');
    localStorage.getItem('templPrevValue');
    this.taskSubscription = this.fccTaskService.notifyTaskAfterSaveTnx$.subscribe(data => {
      if(data) {
        this.fccTaskService.notifyTaskAfterSaveTnx$.next(false);
      }
      });

    this.onBlurEcCustomerReference();
  }
  setAmendRequestNumber(){
    const amendReqNo = this.stateService.getSectionData(FccGlobalConstant.EC_GENERAL_DETAILS).get('amendmentReqNo');
    const amendReqNoValue = (amendReqNo && amendReqNo.value) ? amendReqNo.value: '';
    if(this.tnxTypeCode === FccGlobalConstant.N002_AMEND && this.commonService.isnonEMptyString(amendReqNoValue) )
      {
        amendReqNo[this.params][this.rendered] = true;
      }
      else{
        if (amendReqNo && amendReqNo[this.params]) {
          if (this.form.get('amendmentReqNo') && this.form.get('amendmentReqNo')[this.params]) {
            this.form.get('amendmentReqNo')[this.params][this.rendered] = false;
          }
          amendReqNo[this.params][this.rendered] = false;
        }
      }

      if(amendReqNo){
        amendReqNo.updateValueAndValidity();
      }
   }

   updateBankReference() {
    if (this.tnxTypeCode !== FccGlobalConstant.N002_AMEND &&
      this.commonService.currentStateTnxResponse?.BO_REF_ID?.value !== undefined &&
      this.commonService.currentStateTnxResponse?.BO_REF_ID?.value !== null
      && this.commonService.currentStateTnxResponse?.BO_REF_ID?.value !== " ") {
      this.form.get(FccTradeFieldConstants.BANK_REFERENCE)[this.params][this.rendered] = true;
    }
    else if (this.form.get(FccTradeFieldConstants.BANK_REFERENCE) &&
    this.commonService.isnonEMptyString(this.form.get(FccTradeFieldConstants.BANK_REFERENCE).value)
    && this.form.get(FccTradeFieldConstants.BANK_REFERENCE).value !== " ")
    {
      this.form.get(FccTradeFieldConstants.BANK_REFERENCE)[this.params][this.rendered] = true;
    }
    else {
      this.form.get(FccTradeFieldConstants.BANK_REFERENCE)[this.params][this.rendered] = false;
    }
    this.form.get(FccTradeFieldConstants.BANK_REFERENCE).updateValueAndValidity();
  }

  setAmendmentNumbers(){
    const amdReqNo = this.stateService.getSectionData(FccGlobalConstant.eventDetails).get('amendmentReqNo');
    const amendmentNo = this.stateService.getSectionData(FccGlobalConstant.eventDetails).get('amendmentNo');
    if ((this.tnxTypeCode === FccGlobalConstant.N002_AMEND ||
      ( (this.commonService?.currentStateTnxResponse !== undefined) && (this.commonService?.currentStateTnxResponse !== null)
        && this.commonService?.currentStateTnxResponse?.prod_stat_code === FccGlobalConstant.N005_AMENDED) && amendmentNo !== null)) {
      const amdReqNoValue = (amdReqNo && amdReqNo.value) ? amdReqNo.value: '';
      const amdNoAvl = (amendmentNo && amendmentNo.value) ? true :false;
      if (amdNoAvl) {
        amendmentNo[this.params][this.rendered] = false;
        this.amdNoVal = amendmentNo.value;
      }
      if ((this.tnxStatCode === FccGlobalConstant.N004_UNCONTROLLED || this.tnxStatCode === FccGlobalConstant.N004_INCOMPLETE ||
        ( this.commonService?.currentStateTnxResponse !== undefined
        && this.commonService.currentStateTnxResponse.tnx_stat_code === FccGlobalConstant.N004_UNCONTROLLED))
        && (amdReqNoValue === null || amdReqNoValue === undefined || amdReqNoValue === '')){
          if (amdReqNo) {
            amdReqNo.setValue(FccGlobalConstant.AMD_REQ_NOT_GENERATED);
            amdReqNo[this.params][this.rendered] = true;
          }
          if (amendmentNo) {
            amendmentNo[this.params][this.rendered] = false;
          } 
      } else if(( this.commonService?.currentStateTnxResponse !== undefined
          && this.commonService.currentStateTnxResponse.prod_stat_code === FccGlobalConstant.N005_REJECTED)
          || (amdReqNoValue && !amdNoAvl)){
        if (amdReqNo) {
          amdReqNo.setValue(this.formatAmdNoService.formatAmdNo(amdReqNoValue));
          amdReqNo[this.params][this.rendered] = true;
        }
        if (amendmentNo) {
          amendmentNo[this.params][this.rendered] = false;
        }    
      } else {
        if(amdNoAvl && ( this.commonService?.currentStateTnxResponse !== undefined
          && this.commonService.currentStateTnxResponse?.tnx_stat_code === FccGlobalConstant.N004_ACKNOWLEDGED)){
          amendmentNo.setValue(this.formatAmdNoService.formatAmdNo(this.amdNoVal));
        }
        if (amdReqNo) {
          amdReqNo[this.params][this.rendered] = false;
        }
      }
      if(amdReqNo) {
        amdReqNo.updateValueAndValidity();
      }
      if(amendmentNo){
        amendmentNo.updateValueAndValidity();
      }
      }
  }

 addValidators()
  {
    this.form.addFCCValidators('draweeReference', Validators.maxLength(this.custRefLength), 0);
    if(this.commonService.isnonEMptyString(this.customerReferenceIdRegex)) {
      this.form.addFCCValidators('ecCustomerReference',
        Validators.compose([Validators.maxLength(this.custRefLength),Validators.pattern(this.customerReferenceIdRegex)]), 0);
    } else {
      this.form.addFCCValidators('ecCustomerReference',
        Validators.compose([Validators.maxLength(this.custRefLength),Validators.pattern(this.custRefRegex)]), 0);
    }
    this.form.get('draweeReference').updateValueAndValidity();
    this.form.get('ecCustomerReference').updateValueAndValidity();
  }


  getExcludedFieldsNdSections() {
    const productCode = FccGlobalConstant.PRODUCT_EC;
    const subProductCode = '';
    this.transactionDetailService.getExcludedFieldsNdSections(productCode, subProductCode).subscribe(
      (response) => {
        this.excludedFieldsNdSections = response.body;
      }, (error) => {
        // eslint-disable-next-line no-console
        console.log(error);
      }
    );
  }

  onBlurEcCustomerReference() {
    this.tradeCommonService.checkDuplicateCustomerRef(this.form, 'ecCustomerReference', this.validCustRef);
  }

  /**
   * Initialise the form from state servic
   */
  initializeFormGroup() {
    const sectionName = 'ecGeneralDetails';
    this.form = this.stateService.getSectionData(sectionName, undefined, this.isMasterRequired);
    if (this.isTenorDescriptionAreaEnabled) {
      this.patchFieldValueAndParameters(this.form.get('enableDescTextArea'),
      'true', {});
      this.form.get('enableDescTextArea').markAsTouched();
      this.form.get('enableDescTextArea').markAsDirty();
    }
    if (this.option === FccGlobalConstant.TEMPLATE && ( this.templteId !== undefined && this.templteId !== null
      && this.mode === FccGlobalConstant.DRAFT_OPTION)) {
        this.originalTemplateName = this.form.get('templateName').value;
      }
    const tnxId = this.commonService.isNonEmptyValue(this.form.get('tnxId').value) ? this.form.get('tnxId').value :
                  this.commonService.getQueryParametersFromKey('tnxid');
    const collectionType = this.stateService.getSectionData('ecGeneralDetails').get('collectionTypeOptions');
    const collectionTypeOptions = collectionType[FccGlobalConstant.PARAMS][FccGlobalConstant.OPTIONS];
    // MPS-82059 Added permission check for template additionally
    const isInitiateOrDraftOption = this.mode === FccGlobalConstant.INITIATE || this.mode === FccGlobalConstant.DRAFT_OPTION;
    const isTemplate = this.option === FccGlobalConstant.TEMPLATE;
    if (isInitiateOrDraftOption || isTemplate) {
      const hasRegularPermission = this.commonService.getUserPermissionFlag('ec_regular');
      const hasDirectPermission = this.commonService.getUserPermissionFlag('ec_direct');
      const hasDirectAltPermission = this.commonService.getUserPermissionFlag('ec_direct_alt');
      if (collectionTypeOptions) {
          if (!hasRegularPermission) {
            this.removeOptionFromCollectionType(collectionTypeOptions, '01');
            if (this.form.get('collectionTypeOptions')[FccGlobalConstant.PARAMS][FccGlobalConstant.DEFAULT_VALUE] == '01') {
              this.patchFieldValueAndParameters(this.form.get(FccGlobalConstant.COLECTION_TYPE_OPTIONS), "02", { defaultValue: "02" });
            }
          }
          if (!hasDirectPermission) {
            this.removeOptionFromCollectionType(collectionTypeOptions, '02');
            if (this.form.get('collectionTypeOptions')[FccGlobalConstant.PARAMS][FccGlobalConstant.DEFAULT_VALUE] == '02') {
              this.patchFieldValueAndParameters(this.form.get(FccGlobalConstant.COLECTION_TYPE_OPTIONS), "03", { defaultValue: "03" });
            }
          }
          if (!hasDirectAltPermission) {
            this.removeOptionFromCollectionType(collectionTypeOptions, '03');
          }
          this.patchFieldParameters(this.form.get(FccGlobalConstant.COLECTION_TYPE_OPTIONS), { options: collectionTypeOptions });
        }
    }
      for (let i = 0; i < collectionTypeOptions.length; i++) {
        this.collectionOptionsValueArray.push(collectionTypeOptions[i].value);
      }
      const selectedCollectionType = this.form.get('collectionTypeOptions').value;
      if (collectionTypeOptions.length > 0) {
        const value = collectionTypeOptions[0].value;
        if((typeof selectedCollectionType !== FccGlobalConstant.OBJECT)
            && !(this.collectionOptionsValueArray).includes(selectedCollectionType)) {
          this.form.get('collectionTypeOptions').setValue(value);
          this.patchFieldParameters(this.form.get('collectionTypeOptions'), value);
          this.onClickCollectionTypeOptions(value);
        }
        if (selectedCollectionType == '02') {
           this.onClickCollectionTypeOptions(selectedCollectionType);
         }
      }

    if ((this.tnxTypeCode === FccGlobalConstant.N002_AMEND) && ((this.mode === 'EXISTING' && this.fileListSvc.clearMasterDocs) ||
      ((this.operation === FccGlobalConstant.LIST_INQUIRY || this.mode === FccGlobalConstant.VIEW) &&
      (tnxId === null || tnxId === undefined || tnxId === '')))) {
      this.fileListSvc.clearMasterDocs = false;
      this.fileListSvc.resetList();
      const docSectionName = 'ecDocumentDetails';
      const form : FCCFormGroup = this.stateService.getSectionData(docSectionName);
      form.get('attachments').setValue(null);
      this.stateService.setStateSection(docSectionName, form);
      if(this.form.get(FccGlobalConstant.DOCUMENTS) !== null && this.form.get(FccGlobalConstant.DOCUMENTS) !== undefined){
        this.form.get(FccGlobalConstant.DOCUMENTS).updateValueAndValidity();
      }
    }
    if (this.mode !== FccGlobalConstant.INITIATE && this.tnxTypeCode !== FccGlobalConstant.N002_AMEND) {
      const collectionType = this.stateService.getSectionData('ecGeneralDetails').get('collectionTypeOptions');
      if (collectionType) {
        const colTypeVal = collectionType.value;
        const collectionTypeOptions = collectionType[FccGlobalConstant.PARAMS][FccGlobalConstant.OPTIONS];
        //this.ecProductService.toggleCreateFormButtons(collectionTypeOptions, colTypeVal);
        this.onClickCollectionTypeOptions(collectionType);
      }
    }

        const createFromOptions = this.stateService.getSectionData('ecGeneralDetails').get(FccGlobalConstant.CREATE_FROM_OPERATIONS);
    if (createFromOptions && createFromOptions.value) {
      const collectionTypeOptions = createFromOptions[FccGlobalConstant.PARAMS][FccGlobalConstant.OPTIONS];
      this.disableCreateFormButtons(collectionTypeOptions, true);
    }
    // Since the field isn't present in incoming XMLs, it needs to be picked up from tnx details
    if (this.commonService.isnonEMptyString(tnxId)) {
      this.transactionDetailService.fetchTransactionDetails(tnxId, FccGlobalConstant.PRODUCT_EC, false).subscribe(responseData => {
        const responseObj = responseData.body;
        if (responseObj['ec_docs_send_mode'] == 'Y') {
          this.form.get(FccGlobalConstant.EC_DOCS_SEND_MODE).setValue('Y');
          this.form.get(FccGlobalConstant.EC_DOCS_SEND_MODE).updateValueAndValidity();
        } else {
          this.form.get(FccGlobalConstant.EC_DOCS_SEND_MODE).setValue('N');
          this.form.get(FccGlobalConstant.EC_DOCS_SEND_MODE).updateValueAndValidity();
        }
        this.onClickCollectionTypeOptions(collectionType);
        const val = this.form.get(FccGlobalConstant.EC_DOCS_SEND_MODE)?.value;
        if (this.tnxTypeCode === FccGlobalConstant.N002_AMEND && this.mode == FccGlobalConstant.DRAFT_OPTION) {
          this.form.get(FccGlobalConstant.EC_DOCS_SEND_MODE).setValue(`${this.translateService.instant(val)}`);
        }
        this.form.get(FccGlobalConstant.EC_DOCS_SEND_MODE).updateValueAndValidity();
      });
    }
    this.addValidators();
    this.commonService.formatForm(this.form);
    this.form.updateValueAndValidity();
  }

  // If toggle is off, mode of transmission is Not Applicable, else it is Courier (03)
  onClickEcDocsSendMode() {
    if (this.form.get(FccGlobalConstant.EC_DOCS_SEND_MODE).value === 'N') {
      this.form.get('docsSendMode').setValue('');
    } else {
      this.form.get('docsSendMode').setValue('03');
    }
    this.form.get('docsSendMode').updateValueAndValidity();
  }

  amendFormFields() {
    this.amendCommonService.amendFormFields(this.form,FccGlobalConstant.EC_GENERAL_DETAILS);
    
    this.amendCommonService.setValueFromMasterToPrevious('ecGeneralDetails');
    this.updateNarrativeCount();
    if (this.tnxTypeCode === FccGlobalConstant.N002_AMEND && this.mode === FccGlobalConstant.DRAFT_OPTION){
    if (this.form.get('ecCustomerReference') && this.form.get('ecCustomerReference').value)
      {
        this.form.get('ecCustomerReference')[this.params][this.rendered] = true;
        this.form.get('ecCustomerReference').updateValueAndValidity();
      }
      if (this.form.get('bankReference') && this.commonService.isnonEMptyString(this.form.get('bankReference').value)
      && this.form.get('bankReference').value !== " ")
        {
          this.form.get('bankReference')[this.params][this.rendered] = true;
          this.form.get('bankReference').updateValueAndValidity();
        }
        if (this.form.get('docsSendMode') && this.commonService.isnonEMptyString(this.form.get('docsSendMode').value)) {
          this.form.get(FccGlobalConstant.EC_DOCS_SEND_MODE)[this.params][this.rendered] = true;
          this.form.get(FccGlobalConstant.EC_DOCS_SEND_MODE).updateValueAndValidity();
        }
        if (this.form.get(FccGlobalConstant.DRAWEE_REFERENCE) &&
           this.commonService.isnonEMptyString(this.form.get(FccGlobalConstant.DRAWEE_REFERENCE).value)) {
          this.form.get(FccGlobalConstant.DRAWEE_REFERENCE).setValue(this.form.get(FccGlobalConstant.DRAWEE_REFERENCE).value);
          this.form.get(FccGlobalConstant.DRAWEE_REFERENCE)[this.params][this.rendered] = true;
          this.form.get(FccGlobalConstant.DRAWEE_REFERENCE).updateValueAndValidity();
        }
      }  
  }

  updateNarrativeCount() {
    if (this.form.get('amendmentNarrative').value) {
      const cols = this.form.get('amendmentNarrative')[this.params]['cols'];
      const count = this.commonService.counterOfPopulatedData(this.form.get('amendmentNarrative').value, cols);
      this.form.get('amendmentNarrative')[this.params][this.enteredCharCount] = count;
    }
  }

  saveFormOject() {
    this.stateService.setStateSection(FccGlobalConstant.EC_GENERAL_DETAILS, this.form);
  }

  onClickCollectionTypeOptions(event: any) {
    const value = typeof event === 'string' ? event : event.value;
    if (value === '02' || value === '03') {
      if (this.form.get('docsSendMode')) {
        this.form.get(FccGlobalConstant.EC_DOCS_SEND_MODE)[this.params][this.rendered] = false;
        this.form.get(FccGlobalConstant.EC_DOCS_SEND_MODE).setValue('N');
      }
    } else {
      if (this.form.get('docsSendMode')) {
        this.form.get(FccGlobalConstant.EC_DOCS_SEND_MODE)[this.params][this.rendered] = true;
      }
      if (this.form.get(FccTradeFieldConstants.MODE_OF_TRANSMISSION) &&
        !(this.tnxTypeCode === FccGlobalConstant.N002_AMEND &&
           this.commonService.isEmptyValue(this.form.get('docsSendMode')?.value))) {
        this.form.get(FccTradeFieldConstants.MODE_OF_TRANSMISSION)[this.params][this.rendered] = true;
      }
    }
    // To make Bank Details stepper red if Presenting bank not filled in case of 'Direct Bank'
    if (this.option !== FccGlobalConstant.TEMPLATE && this.isDirectBank(value)) {
      const form = this.stateService.getSectionData(FccGlobalConstant.EC_BANK_DETAILS);       
      this.setMandatoryField(form.get(FccGlobalConstant.PRESENTING_BANK_PREFIX),
       FccTradeFieldConstants.PRESENTING_BANK_NAME_FIELD, true);
      form.get(FccGlobalConstant.PRESENTING_BANK_PREFIX).get(
        FccTradeFieldConstants.PRESENTING_BANK_NAME_FIELD).setValidators(Validators.required);
      form.get(FccGlobalConstant.PRESENTING_BANK_PREFIX).get(
        FccTradeFieldConstants.PRESENTING_BANK_NAME_FIELD)[this.params][FccGlobalConstant.REQUIRED] = true;
      form.get(FccGlobalConstant.PRESENTING_BANK_PREFIX).get(
        FccTradeFieldConstants.PRESENTING_BANK_NAME_FIELD).markAsTouched();
      form.get(FccGlobalConstant.PRESENTING_BANK_PREFIX).get(
        FccTradeFieldConstants.PRESENTING_BANK_NAME_FIELD).markAsDirty();
      form.get(FccGlobalConstant.PRESENTING_BANK_PREFIX).get(
        FccTradeFieldConstants.PRESENTING_BANK_NAME_FIELD).updateValueAndValidity();
      this.saveFormOject();
      this.stateService.setStateSection(FccGlobalConstant.EC_BANK_DETAILS, form);
    }

    // To remove Presenting Bank mandatory field in case of Direct Customer or Regular
    if (this.option !== FccGlobalConstant.TEMPLATE && (this.isDirectCustomer(value)
    || this.isRegular(value))) {
      const bankForm = this.stateService.getSectionData(FccGlobalConstant.EC_BANK_DETAILS);  
      const presentingBankForm = bankForm.get(FccGlobalConstant.PRESENTING_BANK_PREFIX) as FCCFormGroup;
      const listOfFields = [FccTradeFieldConstants.PRESENTING_BANK_NAME_FIELD];
      this.setMandatoryField(presentingBankForm, listOfFields, false);
      listOfFields.forEach((field) => {
        this.removeMandatoryValidation(presentingBankForm, field);
      });
      if(this.commonService.getConfigurations()['enableStructuredAddress']) {
        const prefix = FccGlobalConstant.PRESENTING_BANK_PREFIX;
        this.structuredAddressService.handleMandatoryFields(presentingBankForm, prefix, false);
        const mandatoryFields = this.structuredAddressService.getMandatoryFieldsMap(prefix) || [];
        this.structuredAddressService.clearingFormValidators(presentingBankForm, mandatoryFields, prefix);
      }
       presentingBankForm.clearValidators();
       presentingBankForm.setErrors(null);
       presentingBankForm.markAsTouched();
       presentingBankForm.updateValueAndValidity();
       bankForm.setControl(FccGlobalConstant.PRESENTING_BANK_PREFIX, presentingBankForm);
       bankForm.markAsTouched();
       bankForm.updateValueAndValidity();
      this.stateService.setStateSection(FccGlobalConstant.EC_BANK_DETAILS, bankForm);
    }
  }

  isDirectBank(value) {
    return (this.commonService.isnonBlankString(value) && value === FccTradeFieldConstants.COLLECTION_TYPE_DIRECT_BANK);
  }

  isDirectCustomer(value) {
    return (this.commonService.isnonBlankString(value) && value === FccTradeFieldConstants.COLLECTION_TYPE_DIRECT_CUSTOMER);
  }

  isRegular(value) {
    return (this.commonService.isnonBlankString(value) && value === FccTradeFieldConstants.COLLECTION_TYPE_REGULAR);
  }

  onClickCreateFromOptions(data: any) {
    if (data.value === FccGlobalConstant.TEMPLATE_VALUE) {
      this.onClickExistingTemplate();
    } else if (data.value === FccGlobalConstant.COPY_FROM) {
      this.onClickCopyFrom();
    }
    const form = this.stateService.getSectionData(FccGlobalConstant.EC_PAYMENT_DETAILS);
    if (this.form.get('enableDescTextArea') && this.form.get('enableDescTextArea').value === 'true') {
      form.controls.ecTermCode['options'] = form.controls.ecTermCode['options'].filter(element => element.value !== '04');
      form.controls.ecTenorType['options'] = form.controls.ecTenorType['options'].filter(element => element.value !== '03');
      form.get(FccTradeFieldConstants.OTHER_EC_TENOR_DESC_TEXT_AREA)[this.params][FccGlobalConstant.RENDERED] = true;
      form.get(FccTradeFieldConstants.OTHER_EC_TENOR_DESC)[this.params][FccGlobalConstant.RENDERED] = false;
    } else if (this.form.get(FccTradeFieldConstants.OTHER_EC_TENOR_DESC_TEXT_AREA)) {
      form.get(FccTradeFieldConstants.OTHER_EC_TENOR_DESC_TEXT_AREA)[this.params][FccGlobalConstant.RENDERED] = false;
    }
    this.saveFormOject();
    this.stateService.setStateSection(FccGlobalConstant.EC_PAYMENT_DETAILS, form);
  }

  onBlurTemplateName() {
    if (this.commonService.isNonEmptyField(FccGlobalConstant.TEMPLATE_NAME, this.form)
    && (!this.form.get(FccGlobalConstant.TEMPLATE_NAME)[this.params][this.readonly])) {
      const templateName = this.form.get(FccGlobalConstant.TEMPLATE_NAME).value;
      this.form.get(FccGlobalConstant.TEMPLATE_NAME).setValue(templateName.trim());
      if ((this.mode !== FccGlobalConstant.DRAFT_OPTION) || ((this.mode === FccGlobalConstant.DRAFT_OPTION) &&
      (this.originalTemplateName.trim() !== templateName.trim()))) {
      this.lcTemplateService.isTemplateNameExists(templateName, FccGlobalConstant.PRODUCT_EC).subscribe( res => {
        const jsonContent = res.body as string[];
        const isTemplateIdExists = jsonContent[`isTemplateIdExists`];
        if (isTemplateIdExists && this.templPrevValue !== this.form.get('templateName').value) {
          this.form.get(FccGlobalConstant.TEMPLATE_NAME).setErrors({ duplicateTemplateName: { templateName } });
        } else {
          if (this.commonService.isEmptyValue(this.form.get('templateName')?.errors)) {
            this.form.get('templateName').setErrors(null);
          }
          this.commonService.announceMission('no');
        }
      });
     } else if(((this.mode === FccGlobalConstant.DRAFT_OPTION) &&
     (this.originalTemplateName.trim() === templateName.trim()))) {
       this.commonService.announceMission('no');
     }
    }
  }

  onClickExistingTemplate() {
    this.setFieldsArrayNdSectionsData(true, '');

     //const header = `${this.translateService.instant('ecTemplateListing')}`;
    const header = `${this.translateService.instant('createFromTemplateListingForEC')}`;
    const productCode = FccGlobalConstant.PRODUCT;
    const subProductCode = FccGlobalConstant.SUB_PRODUCT_CODE;
    const headerDisplay = FccGlobalConstant.HEADER_DISPLAY;
    const buttons = FccGlobalConstant.BUTTONS;
    const savedList = FccGlobalConstant.SAVED_LIST;
    const option = FccGlobalConstant.OPTION;
    const downloadIconEnabled = FccGlobalConstant.DOWNLOAD_ICON_ENABLED;
    const obj = {};
    obj[productCode] = FccGlobalConstant.PRODUCT_EC;
    obj[option] = FccGlobalConstant.CREATE_FROM_TEMPLATE;
    obj[subProductCode] = '';
    obj[buttons] = false;
    obj[savedList] = false;
    obj[headerDisplay] = false;
    obj[downloadIconEnabled] = false;
    this.commonService.actionsDisable = true;
    this.commonService.buttonsDisable = true;

    this.resolverService.getSearchData(header, obj);
    this.templateResponse = this.searchLayoutService.searchLayoutDataSubject.subscribe((response) => {
      if (response !== null) {
        this.searchLayoutService.searchLayoutDataSubject.next(null);
        this.templateIDSubProdCode = response.responseData.SUB_PRODUCT_CODE;
        this.getTemplateById(response.responseData.TEMPLATE_ID, response.responseData.EC_TYPE_CODE);
      }
    });

  }

  onClickCopyFrom() {
    this.revertCopyFromDetails();
    this.resetFormForCopyFromExisting();
    this.setFieldsArrayNdSectionsData(false, FccGlobalConstant.PRODUCT_EC);

    const header = `${this.translateService.instant('copyFromEC')}`;
    const productCode = FccGlobalConstant.PRODUCT;
    const subProductCode = FccGlobalConstant.SUB_PRODUCT_CODE;
    const headerDisplay = FccGlobalConstant.HEADER_DISPLAY;
    const buttons = FccGlobalConstant.BUTTONS;
    const savedList = FccGlobalConstant.SAVED_LIST;
    const option = FccGlobalConstant.OPTION;
    const downloadIconEnabled = FccGlobalConstant.DOWNLOAD_ICON_ENABLED;
    const obj = {};
    obj[productCode] = FccGlobalConstant.PRODUCT_EC;
    obj[option] = 'Existing';
    obj[subProductCode] = '';
    obj[buttons] = false;
    obj[savedList] = false;
    obj[headerDisplay] = false;
    obj[downloadIconEnabled] = false;

    this.resolverService.getSearchData(header, obj);
    this.copyFromResponse = this.searchLayoutService.searchLayoutDataSubject.subscribe((response) => {
      if (response !== null) {
        this.searchLayoutService.searchLayoutDataSubject.next(null);
        this.copyFromRef(response.responseData.TNX_ID, response.responseData.REF_ID, response.responseData.EC_TYPE_CODE);
      }
    });

  }

  copyFromRef(tnxId: any, refId: any, ecTypeCode: any) {
    this.stateService.populateAllEmptySectionsInState(FccGlobalConstant.PRODUCT_EC);
    const prodCode = (tnxId !== undefined && tnxId !== null
      && tnxId !== FccGlobalConstant.EMPTY_STRING ) ?
      FccGlobalConstant.PRODUCT_EC : undefined;
    const eventIdToPass = (tnxId !== undefined && tnxId !== null
      && tnxId !== FccGlobalConstant.EMPTY_STRING ) ?
      tnxId : refId;
    this.productMappingService.getApiModel(FccGlobalConstant.PRODUCT_EC).subscribe(apiMappingModel => {
    this.transactionDetailService.fetchTransactionDetails(eventIdToPass, prodCode, false).subscribe(responseData => {
      const responseObj = responseData.body;
      const setStateForProduct = {
        responseObject: responseObj,
        apiModel: apiMappingModel,
        isMaster: false,
        fieldsList: this.excludedfieldsArray,
        sectionsList: this.excludedSectionsArray,
        copyFromFlag: true
      };
      this.commonService.productState.next(setStateForProduct);
      const sectionName = FccGlobalConstant.EC_GENERAL_DETAILS;
      this.form = this.stateService.getSectionData(sectionName);
      this.form.get(FccGlobalConstant.CREATE_FROM_OPERATIONS)[this.params][this.rendered] = false;
      this.form.get('referenceSelected')[this.params][this.rendered] = true;
      this.form.get(FccGlobalConstant.FETCH_REF_VALUE)[this.params][this.rendered] = true;
      this.form.get('removeLabel')[this.params][this.rendered] = true;
      this.form.get(FccGlobalConstant.FETCH_REF_VALUE).patchValue(refId);
      this.form.get('parentReference').patchValue(refId);
      this.patchFieldParameters(this.form.get('fetchedRefValue'), { readonly: true });
      this.form.get('ecCustomerReference').setValue(FccGlobalConstant.EMPTY_STRING);
      this.form.addFCCValidators('ecCustomerReference',Validators.maxLength(this.custRefLength), 0);
      if (!this.excludedfieldsArray || this.excludedfieldsArray.length === 0) {
        this.form.get(FccTradeFieldConstants.BANK_REFERENCE).setValue(FccGlobalConstant.EMPTY_STRING);
      }
      this.patchFieldParameters(this.form.get('ecCustomerReference'), { readonly: false });
      this.patchFieldParameters(this.form.get(FccGlobalConstant.FETCHED_TEMPLATE), { readonly: true });
      this.form.get(FccGlobalConstant.COLECTION_TYPE_OPTIONS).setValue(ecTypeCode);
      const collectionType = this.stateService.getSectionData(sectionName).get(FccGlobalConstant.COLECTION_TYPE_OPTIONS);
      this.onClickCollectionTypeOptions(collectionType);
      this.removeUnwantedFieldsForExistingEC();
      const form = this.stateService.getSectionData(FccGlobalConstant.EC_DOCUMENT_DETAILS);
      if (form && form.get('documents') && form.get('documents').value) {
        form.get('documentTypes').setErrors(null);
        form.get('numberOfOriginals').setErrors(null);
        form.get('numberOfPhotocopies').setErrors(null);
        form.markAllAsTouched();
        form.updateValueAndValidity();
      }
      this.saveFormOject();
      this.stateService.setStateSection(FccGlobalConstant.EC_DOCUMENT_DETAILS, form);

    });
  });
  }

  removeUnwantedFieldsForExistingEC(){
    if (this.stateService.getSectionData(FccGlobalConstant.EC_PAYMENT_DETAILS)
      && this.stateService.getSectionData(FccGlobalConstant.EC_PAYMENT_DETAILS).get(FccGlobalConstant.AMOUNT_FIELD)){
        this.stateService.getSectionData(FccGlobalConstant.EC_PAYMENT_DETAILS).get(FccGlobalConstant.AMOUNT_FIELD)
          .setValue(FccGlobalConstant.EMPTY_STRING);
    }
    if (this.stateService.getSectionData(FccGlobalConstant.EC_PAYMENT_DETAILS)
      && this.stateService.getSectionData(FccGlobalConstant.EC_PAYMENT_DETAILS).get(FccGlobalConstant.EC_MATURITY_DATE)){
      this.stateService.getSectionData(FccGlobalConstant.EC_PAYMENT_DETAILS).get(FccGlobalConstant.EC_MATURITY_DATE).setValue(null);
    }
    if((this.stateService.getSectionData(FccGlobalConstant.EC_PAYMENT_DETAILS)
    && this.stateService.getSectionData(FccGlobalConstant.EC_PAYMENT_DETAILS).get('ecAvailableAmt')))
    {
      this.stateService.getSectionData(FccGlobalConstant.EC_PAYMENT_DETAILS).get('ecAvailableAmt')
      .setValue(FccGlobalConstant.EMPTY_STRING);
    }
    this.collectionPaymentService.removeAmountFromPaymentTable();
  }

  setFieldsArrayNdSectionsData(isTemplate: boolean, productCode: string) {
    this.revertCopyFromDetails();
    if (isTemplate) {
      this.excludingJsonFileKey = FccGlobalConstant.TEMPLATE.toLowerCase();
    } else {
      this.excludingJsonFileKey = productCode + FccGlobalConstant.TRANSACTION;
    }
    if (this.excludedFieldsNdSections) {
      this.excludedfieldsArray = this.excludedFieldsNdSections[this.excludingJsonFileKey].fields;
      this.excludedSectionsArray = this.excludedFieldsNdSections[this.excludingJsonFileKey].sections;
    }
  }

  revertCopyFromDetails() {
    this.copyFromProductCode = '';
    this.excludingJsonFileKey = '';
    this.excludedfieldsArray = [];
    this.excludedSectionsArray = [];
    this.form.get(FccTradeFieldConstants.PARENT_REFERENCE).setValue('');
    this.form.get(FccTradeFieldConstants.PARENT_REFERENCE).updateValueAndValidity();
  }

  onClickRemoveLabel() {
    this.revertCopyFromDetails();
    let headerField = `${this.translateService.instant('removeSelectedTransaction')}`;
    const obj = {};
    const locaKey = 'locaKey';
    if (this.templateKey) {
      obj[locaKey] = this.templateKey ? this.templateKey : FccGlobalConstant.COPYFROM_EC_KEY;
      headerField = `${this.translateService.instant('removeSelectedTemplate')}`;
    } else {
      obj[locaKey] = FccGlobalConstant.COPYFROM_KEY;
    }
    const dir = localStorage.getItem('langDir');
    const dialogRef = this.dialogService.open(ConfirmationDialogComponent, {
      data: obj,
      header: headerField,
      width: '35em',
      styleClass: 'fileUploadClass',
      style: { direction: dir }
    });
    dialogRef.onClose.subscribe((result: any) => {
      if (result.toLowerCase() === 'yes') {
        if (this.templateKey) {
          this.resetFormForCopyFromTemplate();
        } else {
          this.resetFormForCopyFromExisting();
        }
        this.fileListSvc.resetDocumentList();
        // delete the transaction from DB
        this.commonService.handleDeleteTransactionAfterRemoval();
        this.commonService.putQueryParameters(FccGlobalConstant.MODE, FccGlobalConstant.INITIATE);
        this.ngOnInit();
      }
      this.templateKey = null;
    });
  }

  onKeyupRemoveLabel() {
    this.onClickRemoveLabel();
  }
  onKeyupRemoveLabelTemplate() {
    this.onClickRemoveLabelTemplate();
  }


  toggleCreateFormButton(val, enable) {
    val.forEach( (element) => {
      element[this.disabled] = enable;
    });
  }

  removeUnwantedFieldsForTemplate() {
    if (!this.excludedfieldsArray || this.excludedfieldsArray.length === 0) {
      this.stateService.getSectionData(FccGlobalConstant.EC_BANK_DETAILS).get(FccGlobalConstant.REMITTING_BANK)
      .get(FccGlobalConstant.ISSUER_REFERENCE_LIST).setValue(FccGlobalConstant.EMPTY_STRING);
    }
    if (this.stateService.getSectionData(FccGlobalConstant.EC_SHIPMENT_DETAILS)
      && this.stateService.getSectionData(FccGlobalConstant.EC_SHIPMENT_DETAILS).get(FccGlobalConstant.EC_BOL_NUMBER)){
      this.stateService.getSectionData(FccGlobalConstant.EC_SHIPMENT_DETAILS).get(FccGlobalConstant.EC_BOL_NUMBER)
      .setValue(FccGlobalConstant.EMPTY_STRING);
    }
    if (this.stateService.getSectionData(FccGlobalConstant.EC_PAYMENT_DETAILS)
      && this.stateService.getSectionData(FccGlobalConstant.EC_PAYMENT_DETAILS).get(FccGlobalConstant.AMOUNT_FIELD)){
        this.stateService.getSectionData(FccGlobalConstant.EC_PAYMENT_DETAILS).get(FccGlobalConstant.AMOUNT_FIELD)
          .setValue(FccGlobalConstant.EMPTY_STRING);
    }
    this.collectionPaymentService.removeAmountFromPaymentTable();
  }
  getTemplateById(templateID, ecTypeCode) {
    this.stateService.populateAllEmptySectionsInState(FccGlobalConstant.PRODUCT_EC);
    this.transactionDetailService.
    fetchTransactionDetails(templateID, FccGlobalConstant.PRODUCT_EC, true, this.templateIDSubProdCode).subscribe(responseData => {
      const responseObj = responseData.body;
      this.productMappingService.getApiModel(FccGlobalConstant.PRODUCT_EC).subscribe(apiMappingModel => {
      const setStateForProduct = {
        responseObject: responseObj,
        apiModel: apiMappingModel,
        isMaster: false,
        fieldsList: this.excludedfieldsArray,
        sectionsList: this.excludedSectionsArray,
        copyFromFlag: true
      };
      this.commonService.productState.next(setStateForProduct);
      const sectionName = FccGlobalConstant.EC_GENERAL_DETAILS;
      this.form = this.stateService.getSectionData(sectionName);
      this.form.get(FccGlobalConstant.CREATE_FROM_OPERATIONS)[this.params][this.rendered] = false;
      this.form.get(FccGlobalConstant.TEMPLATE_SELECTION)[this.params][this.rendered] = true;
      this.form.get(FccGlobalConstant.FETCHED_TEMPLATE)[this.params][this.rendered] = true;
      this.form.get(FccGlobalConstant.REMOVE_LABEL_TEMPLATE)[this.params][this.rendered] = true;
      const element = document.createElement('div');
      element.innerHTML = templateID;
      templateID = element.textContent;
      this.form.get(FccGlobalConstant.FETCHED_TEMPLATE).patchValue(templateID);
      this.patchFieldParameters(this.form.get(FccGlobalConstant.FETCHED_TEMPLATE), { readonly: true });
      this.form.get(FccGlobalConstant.COLECTION_TYPE_OPTIONS).setValue(ecTypeCode);
      if(this.form.get('docsSendMode') && this.form.get('docsSendMode').value) {
        const docsModeOptions = this.form.get('docsSendMode')[FccGlobalConstant.OPTIONS];
        this.patchModeOfTransmissionIcon(docsModeOptions, 'docsSendMode', this.form);
      }
      let ecDraweeReference = setStateForProduct.responseObject.drawee_reference;
      ecDraweeReference = typeof ecDraweeReference != "undefined" ? ecDraweeReference.split('&#x2f;').join('/') :
      FccGlobalConstant.EMPTY_STRING;
      this.form.get(FccGlobalConstant.DRAWEE_REFERENCE).setValue(ecDraweeReference);
      const collectionType = this.stateService.getSectionData(sectionName).get(FccGlobalConstant.COLECTION_TYPE_OPTIONS);
      this.addValidators();
      this.onClickCollectionTypeOptions(collectionType);
      this.removeUnwantedFieldsForTemplate();
      this.templateSubject.next(true);
    });
  });
  }


  patchModeOfTransmissionIcon(options, ele, form) {
    if(options && options.length) {
      options.forEach((item) => {
        const label = item.label.split(' ').join('');
        if(item.value == form.get(ele).value) {
          document.getElementById(ele+label).classList.add('mat-button-toggle-checked');
        } else {
          document.getElementById(ele+label).classList.remove('mat-button-toggle-checked');
        }
      });
    }
  }

  ngAfterViewInit() {
    this.templateDelayedSubject$.subscribe(value => {
      if(value) {
        this.commonService.updateAllSectionInProduct.next(true);
        this.form.get(FccGlobalConstant.REMOVE_LABEL_TEMPLATE)[this.params][this.rendered] = true;
      }
    });
    }
  

  /**
   *  Reset fields for Copy From on click on confirmation from dialog box
   */
  resetFormForCopyFromExisting() {
    this.form.get(FccTradeFieldConstants.PARENT_REFERENCE).setValue('');
    this.form.get(FccTradeFieldConstants.PARENT_REFERENCE).updateValueAndValidity();
    this.form.get(FccGlobalConstant.CREATE_FROM_OPERATIONS)[this.params][this.rendered] = true;
    this.form.get('referenceSelected')[this.params][this.rendered] = false;
    this.form.get('fetchedRefValue')[this.params][this.rendered] = false;
    this.form.get('removeLabel')[this.params][this.rendered] = false;
    this.form.get('fetchedRefValue').setValue('');
    const val = this.form.get(FccGlobalConstant.CREATE_FROM_OPERATIONS)[this.params][this.options];
    const val1 = this.form.get(FccGlobalConstant.COLECTION_TYPE_OPTIONS)[this.params][this.options];
    this.toggleTemplateCreateFormButtons(val, val1, false);
    this.form.get(FccGlobalConstant.CREATE_FROM_OPERATIONS).setValue('');
    if(this.copyFromResponse != null && this.copyFromResponse != undefined){
      this.copyFromResponse.unsubscribe();
    }
    this.productStateService.clearState();
    this.formModelService.getFormAndSubSectionModel(FccGlobalConstant.PRODUCT_EC).subscribe(modelJson => {
      if (modelJson) {
        this.formModelService.subSectionJson = modelJson[1];
        this.productStateService.initializeState(FccGlobalConstant.PRODUCT_EC);
        this.productStateService.populateAllEmptySectionsInState();
        this.form.get('ecCustomerReference').setValue('');
        this.commonService.resetStepper.next(true);
      }
    });
  }

  onClickRemoveLabelTemplate() {
    this.templateKey = FccGlobalConstant.TEMPLATEFROM_KEY;
    this.onClickRemoveLabel();
  }

  resetFormForCopyFromTemplate() {
    if(this.templateResponse) {
      this.templateResponse.unsubscribe();
    }
    this.form.get(FccGlobalConstant.CREATE_FROM_OPERATIONS)[this.params][this.rendered] = true;
    this.form.get(FccGlobalConstant.TEMPLATE_SELECTION)[this.params][this.rendered] = false;
    this.form.get(FccGlobalConstant.FETCHED_TEMPLATE)[this.params][this.rendered] = false;
    this.form.get(FccGlobalConstant.REMOVE_LABEL_TEMPLATE)[this.params][this.rendered] = false;
    this.form.get(FccGlobalConstant.FETCHED_TEMPLATE).setValue('');
    const val = this.form.get(FccGlobalConstant.CREATE_FROM_OPERATIONS)[this.params][this.options];
    const val1 = this.form.get(FccGlobalConstant.COLECTION_TYPE_OPTIONS)[this.params][this.options];
    this.toggleTemplateCreateFormButtons(val, val1, false);
    this.form.get(FccGlobalConstant.CREATE_FROM_OPERATIONS).setValue('');
    this.productStateService.clearState();
    this.formModelService.getFormAndSubSectionModel(FccGlobalConstant.PRODUCT_EC).subscribe(modelJson => {
      if (modelJson) {
        this.formModelService.subSectionJson = modelJson[1];
        // this.productStateService.initializeProductModel(modelJson[0]); // probably not required again to initialize
        this.productStateService.initializeState(FccGlobalConstant.PRODUCT_EC);
        this.productStateService.populateAllEmptySectionsInState();
        this.commonService.resetStepper.next(true);
      }
    });
    this.initializeFormGroup();
    this.setAmendRequestNumber();
  }

  toggleTemplateCreateFormButtons(val, val1, enable) {
    val.forEach( (element) => {
      element[this.disabled] = enable;
    });
  }

  disableCreateFormButtons(val, enable) {
    val.forEach( (element) => {
      element[this.disabled] = enable;
    });
  }

  ngAfterViewChecked() {
    if (this.tnxTypeCode !== FccGlobalConstant.N002_AMEND) {
      this.resetCreatForm();
    }
  }
  resetCreatForm() {
    if ( this.form.get(FccGlobalConstant.FETCHED_TEMPLATE).value ) {
      this.form.get(FccGlobalConstant.CREATE_FROM_OPERATIONS).setValue(FccGlobalConstant.TEMPLATE_VALUE);
    }
    if ( this.form.get(FccGlobalConstant.FETCH_REF_VALUE).value ) {
      this.form.get(FccGlobalConstant.CREATE_FROM_OPERATIONS).setValue(FccGlobalConstant.COPY_FROM);
    }
    if ( (!this.form.get(FccGlobalConstant.FETCHED_TEMPLATE).value) && (!this.form.get(FccGlobalConstant.FETCH_REF_VALUE).value)) {
      this.form.get(FccGlobalConstant.CREATE_FROM_OPERATIONS).setValue(FccGlobalConstant.EMPTY_STRING);
    }
  }

  templateChanges() {
    if (this.option === FccGlobalConstant.TEMPLATE) {
      this.form.get(FccGlobalConstant.TEMPLATE_NAME)[this.params][this.rendered] = true;
      this.form.get(FccGlobalConstant.TEMPLATE_NAME)[this.params][FccGlobalConstant.REQUIRED] = true;
      this.form.addFCCValidators(FccGlobalConstant.TEMPLATE_NAME,
        Validators.compose([Validators.pattern(FccGlobalConstant.TEMPLATE_NAME_VALIDATION)]), 0);
      this.form.get(FccGlobalConstant.TEMPLATE_DESC)[this.params][this.rendered] = true;
      this.form.get(FccGlobalConstant.CREATE_FROM)[this.params][this.rendered] = false;
      this.form.get(FccGlobalConstant.CREATE_FROM_OPERATIONS)[this.params][this.rendered] = false;
      const docsSendMode = this.form.get('docsSendMode');
      const ecDocsSendMode = this.form.get(FccGlobalConstant.EC_DOCS_SEND_MODE);
      const templateDescription = this.form.get('templateDescription');
      if (docsSendMode && this.commonService.isnonEMptyString(docsSendMode.value) && docsSendMode.value === FccGlobalConstant.CODE_03) {
        ecDocsSendMode.setValue('Y');
        ecDocsSendMode.updateValueAndValidity();
      }
      if (templateDescription.value) {
        const count = this.commonService.counterOfPopulatedData(templateDescription.value);
        templateDescription[this.params][this.enteredCharCount] = count;
      }
      this.patchFieldValueAndParameters(this.form.get(FccGlobalConstant.SUB_PRODUCT_CODE), FccGlobalConstant.SUBPRODUCT_DEFAULT, {});
      if (this.mode !== FccGlobalConstant.DRAFT_OPTION && !this.form.get(FccGlobalConstant.TEMPLATE_NAME).value) {
        this.commonService.generateTemplateName(FccGlobalConstant.PRODUCT_EC).subscribe( res => {
          const jsonContent = res.body as string[];
          const templateName = jsonContent[`templateName`];
          this.form.get(FccGlobalConstant.TEMPLATE_NAME).setValue(templateName.trim());
        });
      }
      if ( this.templteId !== undefined && this.templteId !== null && this.mode === FccGlobalConstant.DRAFT_OPTION) {
        this.form.get('templateName')[this.params][this.readonly] = false;
      }
    }
  }

  editModeDataPopulate() {
    const parentRefID = this.form.get(FccTradeFieldConstants.PARENT_REFERENCE).value;
    if (this.mode === FccGlobalConstant.DRAFT_OPTION && this.commonService.isnonEMptyString(parentRefID)) {
        if (this.tnxTypeCode === FccGlobalConstant.N002_NEW) {
        this.form.get(FccGlobalConstant.CREATE_FROM)[this.params][this.rendered] = true;
        this.form.get(FccGlobalConstant.REFERENCE_SELECTED)[this.params][this.rendered] = true;
        this.form.get(FccGlobalConstant.FETCH_REF_VALUE)[this.params][this.rendered] = true;
        this.form.get(FccGlobalConstant.REMOVE_LABEL)[this.params][this.rendered] = false;
        this.form.get(FccGlobalConstant.FETCH_REF_VALUE).patchValue(parentRefID);
        this.form.get(FccTradeFieldConstants.PARENT_REFERENCE).patchValue(parentRefID);
        this.patchFieldParameters(this.form.get(FccGlobalConstant.FETCH_REF_VALUE), { readonly: true });
        if ( (!this.commonService.getIsReturnedTnx()) && this.showRemoveActionForDraftMode ) {
          this.form.get('removeLabel')[this.params][this.rendered] = true;
        }
      }
    }
    const templateName = this.commonService.isNonEmptyField(FccGlobalConstant.TEMPLATE_NAME, this.form) ?
                         this.form.get(FccGlobalConstant.TEMPLATE_NAME).value : undefined;
    if ((this.mode === FccGlobalConstant.DRAFT_OPTION &&
         this.option !== FccGlobalConstant.TEMPLATE) &&
         this.commonService.isNonEmptyValue(templateName) &&
         this.commonService.isNonEmptyField(FccGlobalConstant.CREATE_FROM_OPERATIONS, this.form) &&
         this.form.get(FccGlobalConstant.CREATE_FROM_OPERATIONS).value === FccGlobalConstant.EXISTING_TEMPLATE) {
      this.form.get(FccGlobalConstant.REFERENCE_SELECTED).patchValue(templateName);
      this.handleTemplateFields(templateName);
      if (this.commonService.isNonEmptyField(FccGlobalConstant.REMOVE_LABEL_TEMPLATE, this.form)) {
        this.form.get(FccGlobalConstant.REMOVE_LABEL_TEMPLATE)[this.params][this.rendered] = false;
      }
      if ( (!this.commonService.getIsReturnedTnx()) && this.showRemoveActionForDraftMode ) {
        this.form.get('removeLabelTemplate')[this.params][this.rendered] = true;
      }
    }
  }
  handleTemplateFields(templateID) {
    this.form.get(FccGlobalConstant.CREATE_FROM_OPERATIONS).patchValue(FccGlobalConstant.EXISTING_TEMPLATE);
    this.form.get(FccGlobalConstant.CREATE_FROM_OPERATIONS)[this.params][this.rendered] = false;
    this.form.get(FccGlobalConstant.CREATE_FROM)[this.params][this.rendered] = true;
    this.form.get(FccGlobalConstant.TEMPLATE_SELECTION)[this.params][this.rendered] = true;
    this.form.get(FccGlobalConstant.FETCHED_TEMPLATE)[this.params][this.rendered] = true;
    this.form.get(FccGlobalConstant.REMOVE_LABEL_TEMPLATE)[this.params][this.rendered] = true;
    const element = document.createElement('div');
    element.innerHTML = templateID;
    templateID = element.textContent;
    this.form.get(FccGlobalConstant.FETCHED_TEMPLATE).patchValue(templateID);
    this.patchFieldParameters(this.form.get(FccGlobalConstant.FETCHED_TEMPLATE), { readonly: true });
}

  ngOnDestroy() {
    // MPS-82035 skip replacing subProductCode in case of create/edit template
    if(this.option !== FccGlobalConstant.TEMPLATE) {
      if(this.form && this.form.get(FccGlobalConstant.CREATE_FROM_OPTIONS)?.value === FccGlobalConstant.TEMPLATE_VALUE){
        this.form.get('subProductCode').setValue('');
      }
    }
    localStorage.setItem('templPrevValue', this.templPrevValue);
    this.stateService.setStateSection(FccGlobalConstant.EC_GENERAL_DETAILS, this.form, this.isMasterRequired);
    this.templateResponse = null;
    this.copyFromResponse = null;
    this.commonService.actionsDisable = false;
    this.commonService.buttonsDisable = false;
    if(this.taskSubscription != null && this.taskSubscription != undefined){
       this.taskSubscription.unsubscribe();
      }
    // Remove the validation check from these fields if mode is AMEND else stepper will be in RED
    const form = this.stateService.getSectionData(FccGlobalConstant.EC_DOCUMENT_DETAILS);
    if (this.tnxTypeCode === FccGlobalConstant.N002_AMEND && (this.commonService.isEmptyValue(form.get('documentTypes').value) ||
    this.commonService.isEmptyValue(form.get('numberOfOriginals').value) ||
    this.commonService.isEmptyValue(form.get('numberOfPhotocopies').value))) {
    form.get('documentTypes').setErrors(null);
    form.get('numberOfOriginals').setErrors(null);
    form.get('numberOfPhotocopies').setErrors(null);
    form.markAllAsTouched();
    form.updateValueAndValidity();
    this.stateService.setStateSection(FccGlobalConstant.EC_DOCUMENT_DETAILS, form);
    }
  }

  onClickPhraseIcon(event: any, key: any) {
    this.phrasesService.getPhrasesDetails(this.form, FccGlobalConstant.PRODUCT_EC, key);
  }

  removeOptionFromCollectionType(collectionTypeOptions, codeValue) {
    for (let i = 0; i < collectionTypeOptions.length; i++) {
      const value = collectionTypeOptions[i].value;
      if (value === codeValue) {
        collectionTypeOptions.splice(i, 1);
        break;
      }
    }
  }

  /**
   * This method is used to clear the mandatory field in the form
   * @param form 
   * @param fieldName 
   */
  removeMandatoryValidation(form, fieldName) {
    const field = form.get(fieldName);
    if(field)
    {
      this.setMandatoryField(form,
        FccTradeFieldConstants.PRESENTING_BANK_NAME_FIELD, false);
        field.clearValidators();
        field[this.params][FccGlobalConstant.REQUIRED] = false;
        field.setErrors(null);
        field.markAsTouched();
        field.markAsDirty();
        field.updateValueAndValidity();
    }
  }
}