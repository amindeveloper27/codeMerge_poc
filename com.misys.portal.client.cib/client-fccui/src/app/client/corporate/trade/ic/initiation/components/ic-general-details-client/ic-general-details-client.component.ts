import { Component, EventEmitter, Inject, OnInit, Optional, Output } from '@angular/core';
import { ClientIcProductComponent } from '../client-ic-product/client-ic-product.component';
import { AccountDetailsList, BankFileMap, CommonService, CorporateCommonService, CurrencyConverterPipe, CustomCommasInCurrenciesPipe, EventEmitterService, FccGlobalConstant, FccGlobalConstantService, FilelistService, FormControlService, HOST_COMPONENT, IcProductService, LcConstant, LeftSectionService, PrevNextService, ProductComponent, ProductMappingService, ProductStateService, ResolverService, SaveDraftService, SearchLayoutService, TransactionDetailService, UtilityService } from 'fccui';
import { Router, ActivatedRoute } from '@angular/router';
import { TranslateService } from '@ngx-translate/core';
import { ConfirmationService, DynamicDialogRef } from 'primeng';

@Component({
  selector: 'app-ic-general-details-client',
  // templateUrl: './../../../../../../base/model/form.render.html',
  templateUrl: './ic-general-details-client.component.html',
  styleUrls: ['./ic-general-details-client.component.scss'],
  providers: [{ provide: HOST_COMPONENT, useExisting: IcGeneralDetailsClientComponent }]
})
export class IcGeneralDetailsClientComponent extends ClientIcProductComponent implements OnInit{
  @Output() messageToEmit = new EventEmitter();

  // form: FCCFormGroup;
  module = `${this.translateService.instant('icgeneralDetails')}`;
  option: any;
  lcConstant = new LcConstant();
  tableColumns = [];
  refId: any;
  tnxId: any;
  productCode: any;
  docId: any;
  data: any;
  bankFileModel: BankFileMap;
  contextPath: any;
  fileName: any;
  params = FccGlobalConstant.PARAMS;
  rendered = FccGlobalConstant.RENDERED;
  mode: any;
  subTnxTypeCode: any;
  actionReqCode: any;
  enteredCharCount = 'enteredCharCount';
  entityName: any;
  entityNameRendered: any;
  accounts = [];
  accountDetailsList: AccountDetailsList;
  customerInstructionText = 'customerInstructionText';
  templateResponse;
  copyFromResponse;
  disabled = this.lcConstant.disabled;
  // hostComponentData: any;

  constructor(protected commonService: CommonService, protected leftSectionService: LeftSectionService, protected productComponent: ProductComponent,
    protected router: Router, protected translateService: TranslateService,protected confirmationService: ConfirmationService,
    protected prevNextService: PrevNextService, protected utilityService: UtilityService, protected saveDraftService: SaveDraftService,
    protected searchLayoutService: SearchLayoutService, protected formControlService: FormControlService, protected productMappingService: ProductMappingService,
    protected stateService: ProductStateService, protected route: ActivatedRoute,protected dialogRef: DynamicDialogRef,
    protected eventEmitterService: EventEmitterService, public fccGlobalConstantService: FccGlobalConstantService,
    protected uploadFile: FilelistService,protected corporateCommonService: CorporateCommonService,  protected transactionDetailService: TransactionDetailService,
    protected customCommasInCurrenciesPipe: CustomCommasInCurrenciesPipe, protected resolverService: ResolverService,
    icProductService: IcProductService,
    protected currencyConverterPipe: CurrencyConverterPipe,
    // @Optional() @Inject(HOST_COMPONENT) hostComponentData: any | null
  ) {
    super(eventEmitterService, stateService, commonService, translateService, confirmationService,
      customCommasInCurrenciesPipe, searchLayoutService, utilityService, resolverService, uploadFile,
      dialogRef, currencyConverterPipe,icProductService);
    // this.hostComponentData = HOST_COMPONENT;
    // this.hostComponentData = this;
  }

  ngOnInit(): void {
    super.ngOnInit();
    this.contextPath = this.fccGlobalConstantService.contextPath;
    this.refId = this.commonService.getQueryParametersFromKey(FccGlobalConstant.REF_ID);
    this.mode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.MODE);
    this.option = this.commonService.getQueryParametersFromKey('option');
    this.tnxId = this.commonService.getQueryParametersFromKey(FccGlobalConstant.tnxId);
    this.productCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT);
    this.subTnxTypeCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.SUB_TRANSACTION_TYPE_CODE);
    if (this.mode === 'DRAFT') {
      this.actionReqCode = this.commonService.getQueryParametersFromKey('actionReqCode');
    }
    this.initializeFormGroup();
    // this.iterateFields(FccGlobalConstant.IC_GENERAL_DETAILS, this.form.controls);
    this.updateNarrativeCount();
    this.templateChanges();
    if (this.commonService.referenceId === undefined) {
      sessionStorage.removeItem(FccGlobalConstant.idempotencyKey);
    }
  }

  templateChanges() {
    if (this.option === FccGlobalConstant.TEMPLATE) {
      this.form.get(FccGlobalConstant.TEMPLATE_NAME)[this.params][this.rendered] = true;
      this.form.get(FccGlobalConstant.TEMPLATE_NAME)[this.params][FccGlobalConstant.REQUIRED] = true;
      this.form.get(FccGlobalConstant.TEMPLATE_DESC)[this.params][this.rendered] = true;
      this.form.get(FccGlobalConstant.CREATE_FROM)[this.params][this.rendered] = false;
      this.form.get(FccGlobalConstant.CREATE_FROM_OPERATIONS)[this.params][this.rendered] = false;
      this.patchFieldValueAndParameters(this.form.get(FccGlobalConstant.SUB_PRODUCT_CODE), FccGlobalConstant.SUBPRODUCT_DEFAULT, {});
      if (this.mode !== FccGlobalConstant.DRAFT_OPTION && !this.form.get(FccGlobalConstant.TEMPLATE_NAME).value) {
        this.commonService.generateTemplateName(FccGlobalConstant.PRODUCT_IC).subscribe( res => {
          const jsonContent = res.body as string[];
          const templateName = jsonContent[`templateName`];
          this.form.get(FccGlobalConstant.TEMPLATE_NAME).setValue(templateName);
        });
      }
    }
  }

  updateNarrativeCount() {
    if (this.form.get(this.customerInstructionText) && this.form.get(this.customerInstructionText).value) {
      const count = this.commonService.counterOfPopulatedData(this.form.get(this.customerInstructionText).value);
      this.form.get(this.customerInstructionText)[this.params][this.enteredCharCount] = count;
    }
  }


  initializeFormGroup() {
    const sectionName = 'icgeneralDetails';
    this.form = this.stateService.getSectionData(sectionName);
    this.commonService.formatForm(this.form);
    // this.form.get('consentResponse')[this.params][this.rendered] = false;
    // this.form.get('consentResponsevalue')[this.params][this.rendered] = false;
    // if ((this.subTnxTypeCode !== null && this.subTnxTypeCode !== '' && this.subTnxTypeCode !== FccGlobalConstant.N003_SETTLEMENT_REQUEST)
    //   || this.option === FccGlobalConstant.ACTION_REQUIRED || this.actionReqCode) {
    //   this.form.get('settlementAmount')[this.params][this.rendered] = false;
    //   this.form.get('currency')[this.params][this.rendered] = false;
    //   this.form.get('amount')[this.params][this.rendered] = false;
    //   this.form.get('forwardContract')[this.params][this.rendered] = false;
    //   this.form.get('principalAct')[this.params][this.rendered] = false;
    //   this.form.get('feeAct')[this.params][this.rendered] = false;
    //   this.form.updateValueAndValidity();
    //   this.form.get('amount').clearValidators();
    //   this.setMandatoryField(this.form, 'amount', false);
    // }
    /* if (this.option !== FccGlobalConstant.ACTION_REQUIRED) {
      if (this.subTnxTypeCode === undefined || this.subTnxTypeCode === null || this.subTnxTypeCode === '') {
        this.subTnxTypeCode = FccGlobalConstant.N003_CORRESPONDENCE;
      }
      this.patchFieldValueAndParameters(this.form.get(FccGlobalConstant.SUB_TRANSACTION_TYPE_CODE), this.subTnxTypeCode, {});
    } else if (this.option === FccGlobalConstant.ACTION_REQUIRED) {
      this.patchFieldValueAndParameters(this.form.get(FccGlobalConstant.SUB_TRANSACTION_TYPE_CODE), this.subTnxTypeCode, {});
    }
    // this.form.get(FccGlobalConstant.BANK_ATTACHMENT)[this.params][this.rendered] = false;
    // this.form.get('bankComments')[this.params][this.rendered] = false;
    this.mode = this.commonService.getQueryParametersFromKey('mode');
    if (this.option === FccGlobalConstant.ACTION_REQUIRED || this.actionReqCode) {
      this.commonService.getFileDetails(this.refId).subscribe(
        response1 => {
          for (const values of response1.body.items) {
            if (values.type === 'BANK') {
              this.uploadFile.resetBankList();
              this.form.get(FccGlobalConstant.BANK_ATTACHMENT)[this.params][this.rendered] = true;
              this.docId = values.docId;
              this.bankFileModel = new BankFileMap(null, values.fileName, values.title, values.type,
                this.getFileExtPath(values.fileName), null, this.docId, null, null, null, null);
              this.uploadFile.pushBankFile(this.bankFileModel);
              this.patchFieldParameters(this.form.get(FccGlobalConstant.FILE_ATTACHMENT_TABLE), { columns: this.getColumns() });
              this.patchFieldParameters(this.form.get(FccGlobalConstant.FILE_ATTACHMENT_TABLE), { data: this.fileList() });
              this.patchFieldParameters(this.form.get(FccGlobalConstant.FILE_ATTACHMENT_TABLE), { hasData: true });
              this.form.get('bankAttachmentType').setValue(values.type);
              this.form.get(FccGlobalConstant.FILE_ATTACHMENT_TABLE).updateValueAndValidity();
              this.form.updateValueAndValidity();
            }
          }
        }
      );
      if (this.form.get('bankComments').value && this.form.get('bankComments').value !== ' ') {
        this.form.get('bankComments')[this.params][this.rendered] = true;
      }
      this.renderedDraftFields();
    }
    this.commonService.checkSettlementCurAndBaseCur(this.form);*/
  } 

  /* renderedDraftFields() {
    if (this.mode === 'DRAFT') {
      this.form.get('consentResponse')[this.params][this.rendered] = false;
      this.form.get('consentResponsevalue')[this.params][this.rendered] = false;
      this.form.updateValueAndValidity();
    }
  } */

  /* onClickDownloadIcon(event, key, index) {
    const id = this.fileList()[index].attachmentId;
    const fileName = this.fileList()[index].fileName;
    this.commonService.downloadAttachments(id).subscribe(
      response => {
        let fileType;
        if (response.type) {
          fileType = response.type;
        } else {
          fileType = 'application/octet-stream';
        }
        const newBlob = new Blob([response.body], { type: fileType });

        // IE doesn't allow using a blob object directly as link href
        // instead it is necessary to use msSaveOrOpenBlob
        if (window.navigator && window.navigator.msSaveOrOpenBlob) {
          window.navigator.msSaveOrOpenBlob(newBlob, fileName);
          return;
        }

        const data = window.URL.createObjectURL(newBlob);
        const link = document.createElement('a');
        link.href = data;
        link.download = fileName;
        // this is necessary as link.click() does not work on the latest firefox
        link.dispatchEvent(new MouseEvent('click', { bubbles: true, cancelable: true, view: window }));

        window.URL.revokeObjectURL(data);
        link.remove();
      });
  } */

  /* getFileExtPath(fileName: string) {
    const fileExtn = fileName.split('.').pop().toLowerCase();
    const path = `${this.contextPath}`;
    const imgSrcStartTag = '<img src="';
    const endTag = '"/>';
    const pdfFilePath = imgSrcStartTag.concat(path).concat(FccGlobalConstant.PDF_IMG_PATH).concat(endTag);
    const docFilePath = imgSrcStartTag.concat(path).concat(FccGlobalConstant.DOC_IMG_PATH).concat(endTag);
    const xlsFilePath = imgSrcStartTag.concat(path).concat(FccGlobalConstant.XLS_IMG_PATH).concat(endTag);
    const xlsxFilePath = imgSrcStartTag.concat(path).concat(FccGlobalConstant.XLSX_IMG_PATH).concat(endTag);
    const pngFilePath = imgSrcStartTag.concat(path).concat(FccGlobalConstant.PNG_IMG_PATH).concat(endTag);
    const jpgFilePath = imgSrcStartTag.concat(path).concat(FccGlobalConstant.JPG_IMG_PATH).concat(endTag);
    const txtFilePath = imgSrcStartTag.concat(path).concat(FccGlobalConstant.TXT_IMG_PATH).concat(endTag);
    const zipFilePath = imgSrcStartTag.concat(path).concat(FccGlobalConstant.ZIP_IMG_PATH).concat(endTag);
    const rtgFilePath = imgSrcStartTag.concat(path).concat(FccGlobalConstant.RTF_IMG_PATH).concat(endTag);
    const csvFilePath = imgSrcStartTag.concat(path).concat(FccGlobalConstant.CSV_IMG_PATH).concat(endTag);
    switch (fileExtn) {
      case 'pdf':
        return pdfFilePath;
      case 'docx':
      case 'doc':
        return docFilePath;
      case 'xls':
        return xlsFilePath;
      case 'xlsx':
        return xlsxFilePath;
      case 'png':
        return pngFilePath;
      case 'jpg':
        return jpgFilePath;
      case 'jpeg':
        return jpgFilePath;
      case 'txt':
        return txtFilePath;
      case 'zip':
        return zipFilePath;
      case 'rtf':
        return rtgFilePath;
      case 'csv':
        return csvFilePath;
      default:
        return fileExtn;
    }
  }
 */
  saveFormOject() {
    this.stateService.setStateSection('icgeneralDetails', this.form);
  }

  onClickCreateFromOptions(data: any) {
    if (data.value === 'copyfromIC') {
      this.onClickCopyFrom();
    } else if (data.value === 'template') {
      this.onClickExistingTemplate();
    }
  }

  onClickExistingTemplate() {
    const header = `${this.translateService.instant('icTemplateListing')}`;
    const productCode = FccGlobalConstant.PRODUCT;
    const subProductCode = FccGlobalConstant.SUB_PRODUCT_CODE;
    const headerDisplay = FccGlobalConstant.HEADER_DISPLAY;
    const buttons = FccGlobalConstant.BUTTONS;
    const savedList = FccGlobalConstant.SAVED_LIST;
    const option = FccGlobalConstant.OPTION;
    const downloadIconEnabled = FccGlobalConstant.DOWNLOAD_ICON_ENABLED;
    const obj = {};
    obj[productCode] = FccGlobalConstant.PRODUCT_IC;
    obj[option] = 'Template';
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
        this.getTemplateById(response.responseData.TEMPLATE_ID, response.responseData.IC_TYPE_CODE);
      }
    });

  }

  onClickCopyFrom() {
    const header = `${this.translateService.instant('copyFromIC')}`;
    const productCode = FccGlobalConstant.PRODUCT;
    const subProductCode = FccGlobalConstant.SUB_PRODUCT_CODE;
    const headerDisplay = FccGlobalConstant.HEADER_DISPLAY;
    const buttons = FccGlobalConstant.BUTTONS;
    const savedList = FccGlobalConstant.SAVED_LIST;
    const option = FccGlobalConstant.OPTION;
    const downloadIconEnabled = FccGlobalConstant.DOWNLOAD_ICON_ENABLED;
    const obj = {};
    obj[productCode] = FccGlobalConstant.PRODUCT_IC;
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
        this.copyFromRef(response.responseData.TNX_ID, response.responseData.REF_ID, response.responseData.IC_TYPE_CODE);
      }
    });

  }

  copyFromRef(tnxId: any, refId: any, icTypeCode: any) {
    this.stateService.populateAllEmptySectionsInState(FccGlobalConstant.PRODUCT_IC);
    const prodCode = (tnxId !== undefined && tnxId !== null
      && tnxId !== FccGlobalConstant.EMPTY_STRING) ?
      FccGlobalConstant.PRODUCT_IC : undefined;
    const eventIdToPass = (tnxId !== undefined && tnxId !== null
      && tnxId !== FccGlobalConstant.EMPTY_STRING) ?
      tnxId : refId;
    this.productMappingService.getApiModel(FccGlobalConstant.PRODUCT_IC).subscribe(apiMappingModel => {
      this.transactionDetailService.fetchTransactionDetails(eventIdToPass, prodCode, false).subscribe(responseData => {
        const responseObj = responseData.body;
        this.productComponent.setState(responseObj, apiMappingModel, false);
        // const sectionName = FccGlobalConstant.EC_GENERAL_DETAILS;
        // this.form = this.stateService.getSectionData(sectionName);
        // this.form.get('referenceSelected')[this.params][this.rendered] = true;
        // this.form.get('fetchedRefValue')[this.params][this.rendered] = true;
        // this.form.get('removeLabel')[this.params][this.rendered] = true;
        // this.form.get('fetchedRefValue').patchValue(refId);
        // this.patchFieldParameters(this.form.get('fetchedRefValue'), { readonly: true });
        // this.form.get('ecCustomerReference').setValue(FccGlobalConstant.EMPTY_STRING);
        // this.patchFieldParameters(this.form.get('ecCustomerReference'), { readonly: false });
        // this.patchFieldParameters(this.form.get(FccGlobalConstant.FETCHED_TEMPLATE), { readonly: true });
        // this.form.get(FccGlobalConstant.COLECTION_TYPE_OPTIONS).setValue(icTypeCode);
      });
    });
  }

  getTemplateById(templateID, icTypeCode) {
    this.stateService.populateAllEmptySectionsInState(FccGlobalConstant.PRODUCT_IC);
    this.transactionDetailService.fetchTransactionDetails(templateID, FccGlobalConstant.PRODUCT_IC, true).subscribe(responseData => {
      const responseObj = responseData.body;
      this.productMappingService.getApiModel(FccGlobalConstant.PRODUCT_IC).subscribe(apiMappingModel => {
        this.productComponent.setState(responseObj, apiMappingModel, false);

        // this.form = this.stateService.getSectionData('icGeneralDetails');
        // this.form.get(FccGlobalConstant.TEMPLATE_SELECTION)[this.params][this.rendered] = true;
        // this.form.get(FccGlobalConstant.FETCHED_TEMPLATE)[this.params][this.rendered] = true;
        // this.form.get(FccGlobalConstant.REMOVE_LABEL_TEMPLATE)[this.params][this.rendered] = true;
        // this.form.get(FccGlobalConstant.FETCHED_TEMPLATE).patchValue(templateID);
        // this.patchFieldParameters(this.form.get(FccGlobalConstant.FETCHED_TEMPLATE), { readonly: true });
        // this.form.get(FccGlobalConstant.COLECTION_TYPE_OPTIONS).setValue(icTypeCode);
        // const collectionType = this.stateService.getSectionData('icGeneralDetails').get(FccGlobalConstant.COLECTION_TYPE_OPTIONS);
        // this.onClickCollectionTypeOptions(collectionType);
        this.removeUnwantedFieldsForTemplate();
      });
    });
  }

  removeUnwantedFieldsForTemplate() {
    this.stateService.getSectionData('icBankDetails')
      .get(FccGlobalConstant.ISSUER_REFERENCE_LIST).setValue(FccGlobalConstant.EMPTY_STRING);
  }

  toggleCreateFormButtons(val, val1, enable) {
    val.forEach((element) => {
      element[this.disabled] = enable;
    });
  }
 /*  getColumns() {
    this.tableColumns = [
      {
        field: 'typePath',
        header: `${this.translateService.instant('fileType')}`,
        width: '10%'
      },
      {
        field: 'title',
        header: `${this.translateService.instant('title')}`,
        width: '40%'
      },
      {
        field: 'fileName',
        header: `${this.translateService.instant('fileName')}`,
        width: '40%'
      }];
    return this.tableColumns;
  }
 */

  /* fileList() {
    return this.uploadFile.getBankList();
  } */

 /*  onBlurAmount() {
    const iso = this.form.get(FccGlobalConstant.CURRENCY).value;
    const settlementamt = parseFloat(this.commonService.replaceCurrency(this.form.get(FccGlobalConstant.AMOUNT_FIELD).value));
    const tnxAmt = parseFloat(this.commonService.replaceCurrency(this.form.get(FccGlobalConstant.COLLECTION_AMOUNT).value));
    if (this.form.get(FccGlobalConstant.AMOUNT_FIELD) && this.form.get(FccGlobalConstant.AMOUNT_FIELD).value) {
      let valueupdated = this.commonService.replaceCurrency(this.form.get(FccGlobalConstant.AMOUNT_FIELD).value);
      valueupdated = this.currencyConverterPipe.transform(valueupdated.toString(), iso);
      this.form.get(FccGlobalConstant.AMOUNT_FIELD).setValue(valueupdated);
    }
    if (settlementamt !== null && settlementamt !== undefined && (settlementamt <= FccGlobalConstant.ZERO)) {
      this.form.get(FccGlobalConstant.AMOUNT_FIELD).setErrors({ amountCanNotBeZero: true });
    }
    if ((settlementamt && tnxAmt) && (settlementamt > tnxAmt)) {
      this.form.get('amount').setErrors({ settlementAmtLessThanLCAmt: true });
    }
    if (!this.form.get(FccGlobalConstant.AMOUNT_FIELD).value) {
      this.form.get(FccGlobalConstant.AMOUNT_FIELD).setErrors({ required: true });
    }
  }
 */
  /* iterateControls(title, mapValue) {
    let value;
    if (mapValue !== undefined) {
      Object.keys(mapValue).forEach((key, index, mapKey) => {
        if (index === 0) {
          value = mapValue.controls;
          this.iterateFields(title, value);
        }
      });
    } else {
    }
  }

  iterateFields(title, myvalue) {
    Object.keys(myvalue).forEach((key, index) => {
      if (myvalue[key].key === FccGlobalConstant.DRAWER_MESSAGE_ENTITY) {
        this.entityName = myvalue[key].value;
        this.entityNameRendered = myvalue[key].params.rendered;
      }
    });
  }  */

  /* getStaticAccounts() {
    if (this.form.get('principalAct')[FccGlobalConstant.OPTIONS].length === 0
      || this.form.get('feeAct')[FccGlobalConstant.OPTIONS].length === 0) {
      this.corporateCommonService.getStaticAccounts(FccGlobalConstant.STATIC_DATA_LIMIT, this.productCode)
        .subscribe(response => {
          this.updateAccounts(response.body);
        });
    }
  }
 */
  /* updateAccounts(body: any) {
    this.accounts = [];
    this.accountDetailsList = body;
    let emptyCheck = true;
    if (this.entityName !== undefined && this.entityName !== '') {
      this.accountDetailsList.items.forEach(value => {
        if (this.entityName === value.entityShortName || value.entityShortName === '*') {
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
      this.patchFieldParameters(this.form.get('principalAct'), { options: this.getUpdatedAccounts() });
      this.patchFieldParameters(this.form.get('feeAct'), { options: this.getUpdatedAccounts() });
    } else if (this.entityNameRendered !== undefined) {
      this.accountDetailsList.items.forEach(value => {
        if (emptyCheck) {
          const empty: { label: string; value: any } = {
            label: '',
            value: {
              label: '',
              id: '',
              type: '',
              currency: '',
              shortName: '',
              entity: ''
            }
          };
          this.accounts.push(empty);
          emptyCheck = false;
        }
        if (value.entityShortName === '*') {
          const account: { label: string; value: any } = {
            label: value.number,
            value: value.number
          };
          this.accounts.push(account);
        }
      });
      this.patchFieldParameters(this.form.get('principalAct'), { options: this.getUpdatedAccounts() });
      this.patchFieldParameters(this.form.get('feeAct'), { options: this.getUpdatedAccounts() });
    } else {
      this.accountDetailsList.items.forEach(value => {
        if (emptyCheck) {
          const empty: { label: string; value: any } = {
            label: '',
            value: {
              label: '',
              id: '',
              type: '',
              currency: '',
              shortName: '',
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
        this.accounts.push(account);
      });
      this.patchFieldParameters(this.form.get('principalAct'), { options: this.getUpdatedAccounts() });
      this.patchFieldParameters(this.form.get('feeAct'), { options: this.getUpdatedAccounts() });
    }
    if (this.entityName === undefined) {
      this.patchFieldParameters(this.form.get('principalAct'), { options: [] });
      this.patchFieldParameters(this.form.get('feeAct'), { options: [] });
    }
    this.updateBankValue();
  }
 */
 /*  getUpdatedAccounts(): any[] {
    return this.accounts;
  } */

 /*  updateBankValue() {
    if ((this.form.get('principalAct') && this.form.get('principalAct').value) ||
      (this.form.get('feeAct') && this.form.get('feeAct').value)) {
      const principalAct = this.form.get('principalAct').value;
      const feeAct = this.form.get('feeAct').value;
      let exists = this.accounts.filter(
        task => task.label === principalAct);
      if (exists.length > 0) {
        this.form.get('principalAct').setValue(this.accounts.filter(
          task => task.label === principalAct)[0].value);
      }
      exists = this.accounts.filter(
        task => task.label === feeAct);
      if (exists.length > 0) {
        this.form.get('feeAct').setValue(this.accounts.filter(
          task => task.label === feeAct)[0].value);
      }
    }
  }
 */
  onClickNext(event) {
    this.saveFormOject();
    if (!CommonService.isTemplateCreation) {
      this.leftSectionService.addSummarySection();
      this.saveDraftService.changeSaveStatus('icgeneralDetails',
        this.stateService.getSectionData('icgeneralDetails'));
    }
    if (this.form.valid && !CommonService.isTemplateCreation) {
      this.leftSectionService.addSummarySection();
    }
    if (this.form.invalid) {
      this.leftSectionService.removeSummarySection();
    }
  }

}
