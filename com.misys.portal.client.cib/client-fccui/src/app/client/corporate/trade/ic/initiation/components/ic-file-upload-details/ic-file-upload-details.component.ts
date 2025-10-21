import { Component, OnInit, ViewChild } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { CommonService, UtilityService, SearchLayoutService, ProductStateService, EventEmitterService, CustomCommasInCurrenciesPipe, FilelistService, ResolverService, CurrencyConverterPipe, FccGlobalConstantService, FileHandlingService, HideShowDeleteWidgetsService, SaveDraftService, LcTemplateService, IcProductService, FccGlobalConstant, FileMap, DialogWindowControl, ConfirmationDialogComponent, SgFileUploadDialogComponent } from 'fccui';
import { ConfirmationService, DynamicDialogRef, DialogService, FileUpload } from 'primeng';
import { ClientIcProductComponent } from '../client-ic-product/client-ic-product.component';
import { IcFileUploadDialogComponent } from '../ic-file-upload-dialog/ic-file-upload-dialog.component';

@Component({
  selector: 'app-ic-file-upload-details',
  templateUrl: './../../../../../../base/model/form.render.html',
  styleUrls: ['./ic-file-upload-details.component.scss']
})
export class IcFileUploadDetailsComponent extends ClientIcProductComponent implements OnInit {

   allFileExtensions: any;
  numberOfFilesRegex = 0;
  tnxTypeCode: any;
  tableColumns = [];
  noOfFiles: number;
  btndisable = 'btndisable';
  messageSet: Set<number> = new Set<number>();
  numberOfFile: any;
  docId = [];
  dataParam = 'data';
  attachmentId = 'attachmentId';
  processingFiles: any = [];
  isFileSizeValid = false;
  isFileExtValid = false;
  isFileNameLengthValid = false;
  attachmentFileTitleRegex: any;

  constructor(
    protected commonService: CommonService,
    protected translateService: TranslateService,
    protected utilityService: UtilityService,
    protected searchLayoutService: SearchLayoutService,
    protected confirmationService: ConfirmationService,
    protected stateService: ProductStateService,
    protected eventEmitterService: EventEmitterService,
    protected customCommasInCurrenciesPipe: CustomCommasInCurrenciesPipe,
    protected fileListService: FilelistService,
    protected resolverService: ResolverService,
    protected dialogRef: DynamicDialogRef,
    currencyConverterPipe: CurrencyConverterPipe,
    protected fccGlobalConstantService: FccGlobalConstantService,
    protected fileHandlingService: FileHandlingService,
    public dialogService: DialogService,
    protected hideShowDeleteWidgetsService: HideShowDeleteWidgetsService,
    protected saveDraftService: SaveDraftService,
    protected lcTemplateService: LcTemplateService,
    icProductService: IcProductService
  ) {
    super(eventEmitterService, stateService, commonService, translateService, confirmationService, customCommasInCurrenciesPipe,
      searchLayoutService, utilityService, resolverService, fileListService, dialogRef, currencyConverterPipe,icProductService);
  }

    @ViewChild(IcFileUploadDialogComponent) fileDialogReference;


  ngOnInit(): void {
    super.ngOnInit();
    this.initializeFormGroup();
    this.tnxTypeCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.TNX_TYPE_CODE);
    this.contextPath = this.fccGlobalConstantService.contextPath;
    window.scroll(0, 0);
    this.commonService.loadDefaultConfiguration().subscribe(response => {
      if (response) {
        this.numberOfFilesRegex = response.FileUploadMaxLimit;
        this.sizeOfFileRegex = response.FileUploadMaxSize;
        this.attachmentFileTitleRegex = response.attachmentFileTitleRegex;
        this.form.get('fileMaxLimits')[this.params][this.label] = `${this.translateService.instant('Maximum_')}` + this.numberOfFilesRegex
          + `${this.translateService.instant('_files_and_')}` + this.sizeOfFileRegex
          + `${this.translateService.instant('_MB_each')}`;
        this.allFileExtensions = response.validFileExtensions.split(',');
        this.validFileExtensions = [];
        this.allFileExtensions.forEach(element => {
          if (this.validFileExtensions.indexOf(element.replace(/[\[\]"]/g, '').toUpperCase()) === -1) {
            this.validFileExtensions.push(element.replace(/[\[\]"]/g, '').toUpperCase());
          }
        });
        this.patchFieldParameters(this.form.get('fileExtnText'), {
          label: `${this.translateService.instant('fileUploadExtn')}` +
            `${this.validFileExtensions}` + `.`
        });
        this.showUploadedFiles();
      }
    });
    this.addEventsForDragDropArea();
  }

  ngOnDestroy() {
    if (this.form.get('fileUploadTable') && this.form.get('attachments')) {
      this.docId = [];
      const files = this.form.get('fileUploadTable')[this.params][this.dataParam];
      for (const index in files) {
        if (files[index]) {
          this.docId.push(files[index][this.attachmentId]);
        }
      }
      const attachments = { docId: this.docId };
      this.form.get('attachments').setValue(attachments);
    }
    this.stateService.setStateSection(FccGlobalConstant.FILE_UPLOAD, this.form);
  }

  initializeFormGroup() {
    const sectionName = 'icFileUploadDetails';
    let bankType = true;
    this.form = this.stateService.getSectionData(sectionName);
    if (this.tnxTypeCode === FccGlobalConstant.N002_INQUIRE) {
      bankType = true;
    }
    const flag = bankType;
    if (flag) {
      this.patchFieldParameters(this.form.get('fileUploadTable'), { columns: this.getColumns() });
      this.patchFieldParameters(this.form.get('fileUploadTable'), { data: this.fileList() });
    }
    const operation = this.commonService.getQueryParametersFromKey('operation');
    const eventTab = this.commonService.getQueryParametersFromKey('eventTab');
    const transactionTab = this.commonService.getQueryParametersFromKey('transactionTab');
    const eventTnxId = this.commonService.getQueryParametersFromKey('eventTnxId');
    const reviewTnxId = this.commonService.getQueryParametersFromKey('reviewTnxId');
    const refID = this.commonService.getQueryParametersFromKey('referenceid');
    let tnxId;

    if (operation !== undefined && operation === 'LIST_INQUIRY') {

      if (reviewTnxId && transactionTab) {
        tnxId = reviewTnxId;
      } else if (eventTab && eventTnxId) {
        tnxId = eventTnxId;
      }

      if (tnxId && tnxId !== '') {
        this.fileHandlingService.getFileAttachment(tnxId, this.form);
      } else {
        this.fileHandlingService.getFileAttachmentWithID(refID, this.form);
      }
    } else {
      let tnxid = this.commonService.eventId ? this.commonService.eventId : this.commonService.getQueryParametersFromKey('tnxid');
      tnxid = this.commonService.isNonEmptyValue(tnxid) ? tnxid :
        this.commonService.getQueryParametersFromKey(FccGlobalConstant.TRANSACTION_ID);
      this.fileHandlingService.getFileAttachment(tnxid, this.form);
    }

  }

  showUploadedFiles() {
    this.noOfFiles = this.fileListService.numberOfFiles;
    this.renderBrowseButton(this.noOfFiles);
    if (this.noOfFiles !== 0) {
      this.patchFieldParameters(this.form.get('fileUploadTable'), { hasData: true });
      this.form.updateValueAndValidity();
      this.form.get('fileUploadTable').updateValueAndValidity();
    } else {
      this.patchFieldParameters(this.form.get('fileUploadTable'), { hasData: false });
    }
  }
  addEventsForDragDropArea() {
    setTimeout(() => {
      const doc = document.getElementsByClassName('ui-fileupload-content')[0] as HTMLElement;
      const innerDoc = document.getElementsByClassName('dragDropInner')[0] as HTMLElement;
      if (doc === undefined || doc === null) {
        return;
      }
      doc.addEventListener('drop', (event) => {
        doc.style.borderColor = FccGlobalConstant.FILEUPLOAD_DEFAULT_COLOR;
        innerDoc.style.opacity = '1';
      });
      doc.addEventListener('dragover', (event) => {
        doc.style.borderColor = FccGlobalConstant.FILEUPLOAD_HIGHLIGTED_COLOR;
        innerDoc.style.opacity = FccGlobalConstant.FILEUPLOAD_STYLE_OPACITY;
      });
      doc.addEventListener('dragleave', (event) => {
        doc.style.borderColor = FccGlobalConstant.FILEUPLOAD_DEFAULT_COLOR;
        innerDoc.style.opacity = '1';
      });
    }, FccGlobalConstant.LENGTH_2000);
  }
  getColumns() {
    this.tableColumns = [
      {
        field: 'typePath',
        header: `${this.translateService.instant('fileType')}`,
        width: '10%'
      },
      {
        field: 'title',
        header: `${this.translateService.instant('title')}`,
        width: '30%'
      },
      {
        field: 'fileName',
        header: `${this.translateService.instant('fileName')}`,
        width: '30%'
      },
      {
        field: 'fileSize',
        header: `${this.translateService.instant('fileSize')}`,
        width: '10%'
      }];
    return this.tableColumns;
  }
  fileList() {
    return this.fileListService.getList();
  }
  renderBrowseButton(numberOfFiles) {
    if (numberOfFiles < this.numberOfFilesRegex) {
      this.form.get('browseButton')[this.params][this.btndisable] = false;
    }
  }

  onClickTrashIcon(event, key, index) {
    const direction = 'direction';
    const dir = localStorage.getItem('langDir');
    const dialogRef = this.dialogService.open(ConfirmationDialogComponent, {
      header: `${this.translateService.instant('deleteFile')}`,
      width: '35em',
      styleClass: 'fileUploadClass',
      style: { direction: dir }
    });
    dialogRef.onClose.subscribe((result: any) => {
      if (result.toLowerCase() === 'yes') {
        const a = this.fileList()[index].attachmentId;
        this.commonService.deleteAttachments(a).subscribe();
        this.removeSelectedRow(a);
        const numberOfFiles = this.fileListService.numberOfFiles;
        if (numberOfFiles < this.numberOfFilesRegex) {
          this.patchFieldParameters(this.form.get('fileUploadTable'), { hasError: false });
          this.patchFieldParameters(this.form.get('fileUploadTable'), { message: '' });
          this.form.updateValueAndValidity();
        }
      }
    });
  }

  getFileExtPath(fileName: string) {
    const a = fileName.split('.').pop().toLowerCase();
    let path = `${this.contextPath}`;
    path = (path !== 'undefined') ? path + `/content/FCCUI/assets/images/` : `/content/FCCUI/assets/images/`;
    const imageStartTag = `<img src="`;
    const imageEndTag = `"/>`;
    switch (a) {
      case 'pdf':
        return imageStartTag + path + `file_pdf.gif` + imageEndTag;
      case 'docx':
      case 'doc':
        return imageStartTag + path + `file_docx.gif` + imageEndTag;
      case 'xls':
        return imageStartTag + path + `file_xls.gif` + imageEndTag;
      case 'xlsx':
        return imageStartTag + path + `file_xlsx.gif` + imageEndTag;
      case 'png':
        return imageStartTag + path + `file_png.gif` + imageEndTag;
      case 'jpg':
        return imageStartTag + path + `file_jpeg.gif` + imageEndTag;
      case 'jpeg':
        return imageStartTag + path + `file_jpeg.gif` + imageEndTag;
      case 'txt':
        return imageStartTag + path + `file_txt.gif` + imageEndTag;
      case 'zip':
        return imageStartTag + path + `file_zip.gif` + imageEndTag;
      case 'rtf':
        return imageStartTag + path + `file_rtf.gif` + imageEndTag;
      case 'csv':
        return imageStartTag + path + `file_csv.gif` + imageEndTag;
      default:
        return a;
    }
  }

  getFileSize(fileSize: any) {
    const a = fileSize / FccGlobalConstant.LENGTH_1000;
    return a + 'KB';
  }
  removeSelectedRow(deleteID: string) {
    let attids = null;
    let removeIndex = null;
    for (let i = 0; i < this.fileListService.fileMap.length; ++i) {
      if (this.fileListService.fileMap[i].attachmentId !== deleteID) {
        if (attids === null) {
          attids = this.fileListService.fileMap[i].attachmentId;
        } else {
          attids = `${attids} | ${this.fileListService.fileMap[i].attachmentId}`;
        }
      } else {
        removeIndex = i;
      }
    }
    if (removeIndex !== null) {
      this.fileListService.fileMap.splice(removeIndex, 1);
    }
    if (this.fileListService.fileMap.length === 0) {
      this.patchFieldParameters(this.form.get('fileUploadTable'), { hasData: false });
    }
    this.renderBrowseButton(this.fileListService.numberOfFiles);
    this.showUploadedFiles();
  }

  onClickDownloadIcon(event, key, index) {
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
  }

  onClickBrowseButton() {
    this.messageSet.clear();
    const lcNumber = this.commonService.referenceId;
    const eventId = this.commonService.eventId;
    if (lcNumber === undefined || lcNumber === null || lcNumber === ''
      || eventId === undefined || eventId === null || eventId === '') {
      this.messageSet.add(FccGlobalConstant.LENGTH_3);
      this.showMessage();
      return;
    }
    this.numberOfFile = this.fileListService.numberOfFiles;
    if (this.numberOfFile >= this.numberOfFilesRegex) {
      this.patchFieldParameters(this.form.get('fileUploadTable'), { hasError: true });
      this.patchFieldParameters(this.form.get('fileUploadTable'), { message: `${this.translateService.instant('MaxFileReached')}` });
      this.form.updateValueAndValidity();
      return;
    } else {
      this.patchFieldParameters(this.form.get('fileUploadTable'), { hasError: false });
      // this.hideShowDeleteWidgetsService.customiseSubject.next(true);
      const direction = 'direction';
      const dir = localStorage.getItem('langDir');
      const dialogRef = this.dialogService.open(SgFileUploadDialogComponent, {
        header: `${this.translateService.instant('fileDetails')}`,
        width: '35em',
        styleClass: 'fileUploadClass',
        style: { direction: dir }
      });
      dialogRef.onClose.subscribe((result: any) => {
        this.hideShowDeleteWidgetsService.customiseSubject.next(false);
        this.showUploadedFiles();
      });
    }
  }

  saveFormObject() {
    this.stateService.setStateSection(
      FccGlobalConstant.FILE_UPLOAD,
      this.form
    );
  }
  showMessage() {
    if (this.messageSet.has(0)) {
      this.patchFieldParameters(this.form.get('fileUploadTable'), { message: `${this.translateService.instant('MaxFileReached')}` });
    } else if (this.messageSet.has(1)) {
      this.patchFieldParameters(this.form.get('fileUploadTable'), {
        message: `${this.translateService.instant('fileAttachmentFailed')}` +
          this.sizeOfFileRegex + ` MB.`
      });
    } else if (this.messageSet.has(FccGlobalConstant.LENGTH_2)) {
      const errorMsg = `${this.translateService.instant('fileValidExtnError')} `
        + this.validFileExtensions + `${this.translateService.instant('.')}`;
      this.patchFieldParameters(this.form.get('fileUploadTable'), { message: errorMsg });
      this.form.updateValueAndValidity();
    } else if (this.messageSet.has(FccGlobalConstant.LENGTH_3)) {
      this.patchFieldParameters(this.form.get('fileUploadTable'), { message: `${this.translateService.instant('entityNotSelected')}` });
    }
    if (this.messageSet.size !== 0) {
      this.patchFieldParameters(this.form.get('fileUploadTable'), { hasError: true });
      setTimeout(() => {
        this.patchFieldParameters(this.form.get('fileUploadTable'), { hasError: false });
        this.patchFieldParameters(this.form.get('fileUploadTable'), { message: '' });
      }, FccGlobalConstant.LENGTH_5000);
    }
  }
  startProcessing() {
    this.form.addControl('dialogWindow',
      new DialogWindowControl('dialogWindow', '', this.translateService, {
        label: `${this.translateService.instant('uploading')}`,
        displayPosition: true,
        rendered: true,
        columns: [
          {
            field: 'fileName',
            header: 'FILE NAME'
          }],
        data: this.getProcessingFiles(),
        showSpinner: true,
        positionLeft: 0,
        positionTop: 0,
        styleClass: 'dialogStyle',
        SpinnerStyle: this.getSpinnerStyle(),
        dialogStyleClass: 'dialogStyleClass'
      }),
    );
    this.form.updateValueAndValidity();
  }
  endProcessing() {
    this.form.removeControl('dialogWindow');
    this.showUploadedFiles();
  }

  getProcessingFiles() {
    return this.processingFiles;
  }

  addFilesToDialog(filesArray) {
    this.processingFiles = [];
    filesArray.forEach(element => {
      const file = { fileName: element.name };
      this.processingFiles.push(file);
    });
  }

  async onAutoUploadHandler(event, uploader: FileUpload) {
    this.messageSet.clear();
    this.patchFieldParameters(this.form.get('fileUploadTable'), { hasError: false });
    if (this.fileListService.numberOfFiles >= this.numberOfFilesRegex) {
      uploader.clear();
      this.messageSet.add(0);
      this.showMessage();
      return;
    }
    const filesLength = event.files.length;
    const filesArray = event.files;
    this.addFilesToDialog(filesArray);
    uploader.clear();
    const mode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.MODE);
    let lcNumber = this.commonService.referenceId;
    let eventId = this.commonService.eventId;
    if (!(this.commonService.isNonEmptyValue(lcNumber) && lcNumber === '')
    && mode === FccGlobalConstant.DRAFT_OPTION) {
      lcNumber = this.commonService.getQueryParametersFromKey(FccGlobalConstant.REF_ID);
    }
    if (!(this.commonService.isNonEmptyValue(eventId) && eventId === '')
    && mode === FccGlobalConstant.DRAFT_OPTION) {
      eventId = this.commonService.getQueryParametersFromKey(FccGlobalConstant.TNX_ID);
    }
    if (lcNumber === undefined || lcNumber === null || lcNumber === ''
      || eventId === undefined || eventId === null || eventId === '') {
      this.messageSet.add(FccGlobalConstant.LENGTH_3);
      this.showMessage();
      return;
    }
    for (let i = 0; i < filesLength; i++) {
      if (this.fileListService.numberOfFiles < this.numberOfFilesRegex) {
        this.isFileSizeValid = this.checkValidFile(filesArray[i]);
        this.isFileExtValid = this.checkFileExt(filesArray[i]);
        this.isFileNameValid = this.checkValidFileName(filesArray[i], this.attachmentFileTitleRegex);
        this.isFileNameLengthValid = this.checkValidFileNameLength(filesArray[i]);
        this.fileModel = new FileMap(filesArray[i], filesArray[i].name, filesArray[i].name, this.getFileExt(filesArray[i].name),
          this.getFileExtPath(filesArray[i].name), this.getFileSize(filesArray[i].size), null, null, null, null, null);
        if (this.isFileSizeValid && this.isFileExtValid && this.isFileNameValid) {
          if (!this.isFileNameLengthValid && this.fileModel.title !== null && this.fileModel.title !== ' ' ) {
            this.fileModel.title = this.fileModel.title.substring(0, 35);
          }
          this.fileModel.file = new File([this.fileModel.file], encodeURIComponent(this.fileModel.fileName),
          { type: this.fileModel.file.type, lastModified: this.fileModel.file.lastModified });
          await this.commonService.uploadAttachments(this.fileModel.file, this.fileModel.title, lcNumber, eventId).toPromise().then(
            response => {
              this.fileModel.attachmentId = response.docId;
              this.fileListService.pushFile(this.fileModel);
            });
        } else if (!this.isFileSizeValid) {
          this.messageSet.add(1);
        } else if (!this.isFileExtValid) {
          this.messageSet.add(FccGlobalConstant.LENGTH_2);
        }
      } else {
        this.messageSet.add(0);
        break;
      }
    }
    this.endProcessing();
    this.showMessage();
  }
  checkValidFileNameLength(file: any) {
    if (file.name.length > 35) {
      return false;
    }
    return true;
  }

  checkValidFileName(file: any, regex: any) {
    if (!file.name.match(regex)) {
      return false;
    }
    return true;
  }


  getFileExt(fileName: string) {
    return fileName.split('.').pop();
  }

  checkValidFile(file) {
    const maxFileSize = FccGlobalConstant.FILEUPLOAD_MB_BYTE * this.sizeOfFileRegex;
    if (file.size === 0) {
      return false;
    } else if (file.size > maxFileSize) {
      return false;
    }
    return true;
  }

  checkValidFileExt(fileExt): boolean {
    for (let i = 0; i < this.validFileExtensions.length; i++) {
      const ext: string = this.validFileExtensions[i].toLowerCase();
      if (ext.trim() === fileExt.toLowerCase()) {
        return true;
      }
    }
    return false;
  }

  checkFileExt(file: any) {
    return this.checkValidFileExt(this.getFileExt(file.name));
  }

  getSpinnerStyle() {
    const langDir = localStorage.getItem('langDir');
    if (langDir === 'rtl') {
      return 'spinnerRightStyle';
    } else {
      return 'spinnerLeftStyle';
    }
  }

  onClickNext(event) {
    this.saveFormObject();
    this.saveDraftService.changeSaveStatus(FccGlobalConstant.FILE_UPLOAD,
      this.stateService.getSectionData(FccGlobalConstant.FILE_UPLOAD));
  }

  onClickPrevious(event) {
    this.saveFormObject();
    if (!CommonService.isTemplateCreation) {
      this.saveDraftService.changeSaveStatus(FccGlobalConstant.FILE_UPLOAD,
        this.stateService.getSectionData(FccGlobalConstant.FILE_UPLOAD));
    }
  }


  onClickCancel(event) {
    this.lcTemplateService.getConfirmaton();
  }
  

}
