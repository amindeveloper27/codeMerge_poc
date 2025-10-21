import { AfterViewInit, Component, ElementRef, OnDestroy, OnInit, Renderer2 } from '@angular/core';
import { StatementUploadProductComponent } from '../statement-upload-product/statement-upload-product.component';
import { FCCFormGroup } from '../../../../../base/model/fcc-control.model';
import { FccGlobalConstant } from '../../../../../common/core/fcc-global-constants';
import { ProductStateService } from '../../../../../corporate/trade/lc/common/services/product-state.service';
import { TranslateService } from '@ngx-translate/core';
import { CommonService } from '../../../../../common/services/common.service';
import { MultiBankService } from '../../../../../common/services/multi-bank.service';
import { AdminCommonService } from '../../../../../corporate/cash/services/admin-common.service';
import { DropDownAPIService } from '../../../../../common/services/dropdownAPI.service';
import { EventEmitterService } from '../../../../../common/services/event-emitter-service';
import { ConfirmationService, DynamicDialogRef, FileUpload } from 'primeng';
import { CustomCommasInCurrenciesPipe } from '../../../../../corporate/trade/lc/initiation/pipes/custom-commas-in-currencies.pipe';
import { SearchLayoutService } from '../../../../../common/services/search-layout.service';
import { FtCashProductService } from '../../../../../corporate/cash/ft/cash-fund-transfer/services/ft-cash-product.service';
import { UtilityService } from '../../../../../corporate/trade/lc/initiation/services/utility.service';
import { ResolverService } from '../../../../../common/services/resolver.service';
import { FilelistService } from '../../../../../corporate/trade/lc/initiation/services/filelist.service';
import { CurrencyConverterPipe } from '../../../../../corporate/trade/lc/initiation/pipes/currency-converter.pipe';
import { ActivatedRoute } from '@angular/router';
import { ListDefService } from '../../../../../common/services/listdef.service';
import { FtMT103ProductService } from '../../../../../corporate/cash/fund transfer/ft/services/ft-mt103-product.service';
import { StructuredAddressService } from '../../../../../corporate/common/services/structured-address.service';
import { CsfStatementUploadDialogComponent } from '../csf-statement-upload-dialog/csf-statement-upload-dialog.component';
import { HOST_COMPONENT } from '../../../../../shared/FCCform/form/form-resolver/form-resolver.directive';
import { DialogService } from 'primeng/dynamicdialog';
import { FccConstants } from '../../../../../common/core/fcc-constants';
import { FileMap } from '../../../../../corporate/trade/lc/initiation/services/mfile';
import { HttpErrorResponse } from '@angular/common/http';
import { Validators } from '@angular/forms';
import { SystemFeaturesAttachmentService } from '../../../../../corporate/cash/services/system-features-attachment.service';
import { ConfirmationDialogComponent } from '../../../../../corporate/trade/lc/initiation/component/confirmation-dialog/confirmation-dialog.component';
import { CodeData } from '../../../../../common/model/codeData';
import { map, switchMap } from 'rxjs/operators';
import { of } from 'rxjs';

@Component({
  selector: 'app-csf-statement-upload-general-details',
  templateUrl: './csf-statement-upload-general-details.component.html',
  styleUrls: ['./csf-statement-upload-general-details.component.scss'],
  providers: [{ provide: HOST_COMPONENT, useExisting: CsfStatementUploadGeneralDetailsComponent }]
})
export class CsfStatementUploadGeneralDetailsComponent extends StatementUploadProductComponent implements OnInit, OnDestroy, AfterViewInit{
  form: FCCFormGroup;
  module = `${this.translateService.instant('CSFStatementUploadGeneralDetails')}`;
  mode: any;
  attachmentExtensionsMap = new Map<string, any>();
  messageSet: Set<number> = new Set<number>();
  numberOfFile: number;
  attachmentId: any;
  isFileNonEmpty: boolean;
  isFileSizeValid: boolean;
  isFileExtValid: boolean;
  isFileNameCharValid: boolean;
  isFileNameValid: boolean;
  previousValue: any;
  codeData = new CodeData();
  isUploadCanceled: boolean = false;
  isFileUploaded: boolean = false;

  constructor(public stateService: ProductStateService,
      protected translateService: TranslateService,
      protected multiBankService: MultiBankService, protected commonService: CommonService,
      protected dropdownAPIService: DropDownAPIService, protected adminService: AdminCommonService,
      protected eventEmitterService: EventEmitterService,
      protected productStateService: ProductStateService,
      protected confirmationService: ConfirmationService,
      protected customCommasInCurrenciesPipe: CustomCommasInCurrenciesPipe,
      protected searchLayoutService: SearchLayoutService,
      protected cashFtService: FtCashProductService,
      protected utilityService: UtilityService,
      protected resolverService: ResolverService,
      protected uploadFile: FilelistService,
      protected dialogRef: DynamicDialogRef,
      protected dialogService: DialogService,
      protected currencyConverterPipe: CurrencyConverterPipe,
      protected route: ActivatedRoute,
      protected listService: ListDefService,
      protected ftMT103ProductService: FtMT103ProductService,
      protected structuredAddressService: StructuredAddressService,
      protected attachmentService: SystemFeaturesAttachmentService,
      protected el: ElementRef, protected renderer: Renderer2
    ) {
      super(eventEmitterService,
        productStateService,
        commonService,
        translateService,
        confirmationService,
        customCommasInCurrenciesPipe,
        searchLayoutService,
        utilityService,
        resolverService,
        uploadFile,
        dialogRef,
        currencyConverterPipe,
        adminService);
    }
  
    ngAfterViewInit(): void {
      this.removeClass();
    }
  
  ngOnDestroy(): void {
    this.commonService.uploadFormat = '';
    this.previousValue = '';
    this.attachmentService.hideBrowseButton.next(false);
    this.commonService.checkSubmitButton.next(false);
  }

  ngOnInit(): void {
    this.initialiseFormGroup();
    this.onClickEuUploadFormatOptions(null);
    this.previousValue = this.form.get('euUploadFormatOptions').value;
    const keyMap = new Map<string, string>();
    keyMap.set(FccGlobalConstant.PARAMETER_KEY_2, FccGlobalConstant.PRODUCT_EU);
    this.commonService.getDBParameterConfiguredValues(FccGlobalConstant.PARAMETER_P810, keyMap).pipe(
      switchMap(response => {
        if (!this.commonService.isNonEmptyValue(response) || !this.commonService.isNonEmptyValue(response.paramDataList)) {
          return of(null);
        }
        return this.commonService.loadDefaultConfiguration().pipe(
          map(resp => ({
            response, maxFileSize: resp?.FileUploadMaxSize || FccGlobalConstant.LENGTH_1,
            fileUploadRegex: this.commonService.decodeHtml(resp?.FileUploadRegex)
          }))
        );
      })
    ).subscribe(result => {
      if (!result) {
        return;
      }
      const { response, maxFileSize } = result;
      this.fileUploadRegex = result.fileUploadRegex;
      response?.paramDataList?.forEach(item => {
        this.attachmentExtensionsMap.set(item.key_7, {
          allowed_file_extensions: item.data_1?.toUpperCase()?.split(',') || [],
          max_file_size: maxFileSize,
          no_of_allowed_files: FccGlobalConstant.LENGTH_1
        });
      });
      const selectedFormat = this.form.get('euUploadFormatOptions').value;
      const extConfig = this.attachmentExtensionsMap.get(selectedFormat) || {};
      this.form.get(FccConstants.FILE_MAX_LIMITS)[this.params][this.label] = this.translateService.instant(
        'BulkFileUploadLimitMBMsg',
        { filesize: extConfig.max_file_size }
      );
      this.patchFieldParameters(this.form.get(FccConstants.FILE_EXTN_TEXT), {
        label: `${this.translateService.instant('fileUploadExtn')}${extConfig.allowed_file_extensions || ''}.`
      });
    });
    this.attachmentService.hideBrowseButton.subscribe((flag) => {
      if (flag) {
        this.setRenderOnlyFields(this.form, [FccGlobalConstant.FILE_MAX_LIMITS, FccGlobalConstant.FILE_EXTN_TEXT,
        FccGlobalConstant.FILE_DRAG_DROP, FccGlobalConstant.BROWSE_BUTTON], !flag);
        this.setRenderOnlyFields(this.form, ['stmtfileUploadTable'], flag);

        this.showHidePreviousAttachmentFields(false);
        // to remove previous attachment
        this.form.controls.attachments.value.docId?.splice(0);
        this.form.get('stmtfileUploadTable').reset();
      }
    });
    this.attachmentService.saveState.subscribe((flag) => {
      if (flag) {
        this.stateService.setStateSection('CSFStatementUploadGeneralDetails', this.form);
      }
    });
  }

  setRenderOnlyFields(form: FCCFormGroup, ids: string[], flag: boolean): void {
    ids.forEach(id => {
      const control = form.get(id);
      if (!control) {
        return;
      }
      if (!flag) {
        control.setValue(null);
        control.setErrors(null);
        control.updateValueAndValidity();
      }
      this.patchFieldParameters(control, { rendered: flag });
    });
  }

  initialiseFormGroup() {
    const sectionName = 'CSFStatementUploadGeneralDetails';
    this.form = this.stateService.getSectionData(sectionName);
    this.mode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.MODE);
    this.populateUploadFormatOptions();
    if (this.mode === FccGlobalConstant.INITIATE) {
      this.setRenderOnlyFields(this.form, ['uploadedFileName', 'makerName', 'buDesc', 'fileUploadDate',
        'noOfStmtProcessed', 'extAccountNumber', 'previousAttachementNote', 'stmtUploadAttachment'], false);
    }
    if (this.mode === FccGlobalConstant.DRAFT_OPTION) {
      this.updateFormModelInDraftMode();
    }
  }

  onClickDownloadIcon(event, key, index) {
    this.adminService.onClickDownloadIcon(event, key, index, this.form, this.fileList());
  }

  fileList() {
    return this.uploadFile.getList();
  }
  
  onClickTrashIcon(event, key, index) {
    this.adminService.onClickTrashIcon(event, key, index, this.dialogService, this.form, this.fileList(), this);
  }

  populateUploadFormatOptions(): void {
    const euUploadFormatOptions = this.form.get('euUploadFormatOptions');
    const euUploadFormat = this.form.get('euUploadFormat');
    this.codeData = {
      ...this.codeData,
      codeId: euUploadFormatOptions[FccGlobalConstant.PARAMS][FccGlobalConstant.CODE_ID],
      productCode: FccGlobalConstant.PRODUCT_EU,
      subProductCode: FccGlobalConstant.SUBPRODUCT_DEFAULT,
      language: localStorage.getItem('language') || ''
    };

    this.commonService.getCodeDataDetails(this.codeData).subscribe(response => {
      const items = response?.body?.items || [];
      items.sort((a, b) => a.order - b.order);

      const uploadFormatOptions = items.map(item => ({
        label: item.longDesc,
        value: item.value,
        id: `euUploadFormatOptions_${item.value}`
      }));

      this.patchFieldParameters(euUploadFormatOptions, { options: uploadFormatOptions });

      if (uploadFormatOptions.length === 0) {
        euUploadFormatOptions.setValue(null);
        this.patchFieldParameters(euUploadFormat, {
          [FccGlobalConstant.RENDERED]: false
        });
        this.patchFieldParameters(euUploadFormatOptions, {
          [FccGlobalConstant.RENDERED]: false,
          [FccGlobalConstant.REQUIRED]: false
        });
      } else if (uploadFormatOptions.length === FccGlobalConstant.LENGTH_1) {
        uploadFormatOptions[0].checked = true;
        euUploadFormatOptions.setValue(uploadFormatOptions[0].value);
        this.patchFieldParameters(euUploadFormat, {
          [FccGlobalConstant.RENDERED]: false
        });
        this.patchFieldParameters(euUploadFormatOptions, {
          [FccGlobalConstant.RENDERED]: false,
          [FccGlobalConstant.REQUIRED]: true
        });
        this.onClickEuUploadFormatOptions(uploadFormatOptions[0]);
      } else {
        this.patchFieldParameters(euUploadFormat, {
          [FccGlobalConstant.RENDERED]: true
        });
        this.patchFieldParameters(euUploadFormatOptions, {
          [FccGlobalConstant.RENDERED]: true,
          [FccGlobalConstant.REQUIRED]: true
        });
      }
      euUploadFormatOptions.updateValueAndValidity();
      this.form.updateValueAndValidity();
    });
  }

  onClickBrowseButton() {
     const hasUploadedFiles = this.form?.get('stmtfileUploadTable')?.[FccGlobalConstant.PARAMS]?.[FccGlobalConstant.DATA]?.length > 0;
    if (this.mode === FccGlobalConstant.DRAFT_OPTION && (this.form.controls.attachments.value.docId.length !== 0
      && hasUploadedFiles)) {
      this.editConfirmation();
    } else {
      this.browseButtonAction();
    }
  }

  onClickEuUploadFormatOptions(event) {
    if (!event?.value) {
      this.updateUploadFormat();
      return;
    }
    if (this.previousValue === event.value) {
      return;
    }
    const hasUploadedFiles = this.form?.get('stmtfileUploadTable')?.[FccGlobalConstant.PARAMS]?.[FccGlobalConstant.DATA]?.length > 0;
    if (hasUploadedFiles) {
      this.showConfirmationDialog(event.value);
    } else {
      this.updateUploadFormat(event.value);
    }
  }

  /**
   * Displays a confirmation dialog to the user when the upload format is changed.
   * 
   * @param newValue - The new value of the upload format to be set if the user confirms the change.
   * 
   * The dialog includes a warning message and provides the user with "Yes" and "No" options.
   * If the user selects "Yes", the `resetUploadFormat` method is called with the new value.
   * If the user selects "No" or the dialog is destroyed, the `revertUploadFormat` method is called
   * to revert the upload format to its previous state.
   * 
   * The dialog's header and message are localized using the `translateService`, and its direction
   * is determined by the `langDir` value stored in local storage.
   */
  showConfirmationDialog(newValue: string): void {
    const headerField = this.translateService.instant('WARNINGTEXT');
    const message = this.translateService.instant('changeUploadFormatMsg');
    const dir = localStorage.getItem('langDir');

    const dialogRef = this.dialogService.open(ConfirmationDialogComponent, {
      header: headerField,
      width: '35em',
      styleClass: 'fileUploadClass',
      style: { direction: dir },
      autoZIndex: true,
      closeOnEscape: true,
      baseZIndex: 9000,
      data: {
        locaKey: message,
        showNoButton: true,
        showYesButton: true
      }
    });

    dialogRef.onClose.subscribe((result: string) => {
      if (result?.toLowerCase() === 'yes') {
        this.resetUploadFormat(newValue);
        this.removeClass();
      } else {
        this.revertUploadFormat();
      }
    });

    dialogRef.onDestroy.subscribe(() => {
      this.revertUploadFormat();
    });
  }

  /**
   * Updates the upload format and associated parameters in the form.
   *
   * @param newValue - (Optional) The new upload format value to set. If not provided,
   *                   the value is retrieved from the form's 'euUploadFormatOptions' field.
   *
   * This method performs the following actions:
   * - Updates the `previousValue` property with the provided `newValue` or the current form value.
   * - Sets the `uploadFormat` property in the `commonService` to the updated value.
   * - Retrieves the maximum file size and allowed file extensions for the selected upload format
   *   from the `attachmentExtensionsMap`.
   * - Updates the form's file size limit message using the `translateService` with the retrieved
   *   maximum file size.
   * - Patches the form's file extension field with a label containing the allowed file extensions.
   */
  updateUploadFormat(newValue?: string) {
    this.previousValue = newValue || this.form.get('euUploadFormatOptions').value;
    this.commonService.uploadFormat = this.previousValue;

    const maxFileSize = this.attachmentExtensionsMap?.get(this.previousValue)?.max_file_size;
    const allowedExtensions = this.attachmentExtensionsMap?.get(this.previousValue)?.allowed_file_extensions;

    const stmtFileUploadTable = this.form.get('stmtfileUploadTable');
    this.patchFieldParameters(stmtFileUploadTable, { rendered: false });
    this.patchFieldParameters(stmtFileUploadTable, { hasError: false });
    this.form.get('stmtfileUploadTable').updateValueAndValidity();

    this.form.get(FccConstants.FILE_MAX_LIMITS)[this.params][this.label] =
      this.translateService.instant('BulkFileUploadLimitMBMsg', { filesize: maxFileSize });

    this.patchFieldParameters(this.form.get(FccConstants.FILE_EXTN_TEXT), {
      label: `${this.translateService.instant('fileUploadExtn')}${allowedExtensions}.`
    });
  }

  /**
   * Resets the upload format and updates the associated form fields and parameters.
   *
   * @param newValue - The new value to set for the upload format.
   *
   * This method performs the following actions:
   * - Updates the upload format using the provided `newValue`.
   * - Resets the parameters of the `stmtfileUploadTable` form field, including clearing its data, columns, and error state.
   * - Sets specific fields in the form to render-only mode.
   * - Enables the browse button by updating its `btndisable` parameter.
   * - Clears the message set to remove any existing messages.
   * - Triggers validation for the `stmtfileUploadTable` form field to ensure its state is updated.
   */
  private resetUploadFormat(newValue: string) {
    this.updateUploadFormat(newValue);
    this.uploadFile.fileMap = [];
    this.patchFieldParameters(this.form.get('stmtfileUploadTable'), {
      hasError: false,
      hasData: false,
      message: '',
      fileUploadError: '',
      data: [],
      columns: [],
      rendered: false
    });

    this.setRenderOnlyFields(this.form, [
      FccGlobalConstant.FILE_MAX_LIMITS,
      FccGlobalConstant.FILE_EXTN_TEXT,
      FccGlobalConstant.FILE_DRAG_DROP,
      FccGlobalConstant.BROWSE_BUTTON
    ], true);
    this.showHidePreviousAttachmentFields(false);
    this.form.get(FccGlobalConstant.BROWSE_BUTTON)[this.params]['btndisable'] = false;
    this.messageSet.clear();
    this.form.get('stmtfileUploadTable').updateValueAndValidity();
  }

  /**
   * Reverts the upload format selection to its previous value and updates the upload format accordingly.
   * 
   * This method retrieves the previously selected value for the upload format
   * from the `previousValue` property and sets it back to the form control
   * associated with `euUploadFormatOptions`. After reverting the value, it
   * triggers the `updateUploadFormat` method to apply any necessary updates
   * based on the reverted selection.
   */
  revertUploadFormat() {
    this.form.get('euUploadFormatOptions').setValue(this.previousValue);
    this.updateUploadFormat();
  }

  browseButtonAction() {
    this.messageSet.clear();
    this.numberOfFile = this.uploadFile.numberOfFiles;
    this.patchFieldParameters(this.form.get('stmtfileUploadTable'), { hasError: false });
    const dir = localStorage.getItem('langDir');
    const dialogRef = this.dialogService.open(CsfStatementUploadDialogComponent, {
      header: `${this.translateService.instant('fileDetails')}`,
      data: {
        uploadFormat: this.form.get('euUploadFormatOptions').value,
        fileType: this.form.get('fileType')?.value,
        numberOfFiles: this.numberOfFile,
        maxFileSize: this.attachmentExtensionsMap.get(this.form.get('euUploadFormatOptions').value)?.max_file_size,
        allowedFileExtensions: this.attachmentExtensionsMap.get(this.form.get('euUploadFormatOptions').value)?.allowed_file_extensions,
        noOfAllowedFiles: this.attachmentExtensionsMap.get(this.form.get('euUploadFormatOptions').value)?.no_of_allowed_files
      },
      width: '35em',
      styleClass: 'fileUploadClass',
      style: { direction: dir },
      autoZIndex: true,
      closeOnEscape: true,
      baseZIndex: 9000
    });
    dialogRef.onClose.subscribe(() => {
      this.showUploadedFiles();
    });
  }

  showUploadedFiles() {
      const noOfFiles = this.uploadFile.numberOfFiles;
      this.renderBrowseButton(noOfFiles);
      if (noOfFiles !== 0) {
        this.patchFieldParameters(this.form.get('stmtfileUploadTable'), { columns: this.getColumns() });
        this.patchFieldParameters(this.form.get('stmtfileUploadTable'), { data: this.getFileList() });
        this.patchFieldParameters(this.form.get('stmtfileUploadTable'), { hasData: true });
        this.form.updateValueAndValidity();
        this.form.get('stmtfileUploadTable').updateValueAndValidity();
        this.setAttachmentIds(this.getFileList(), this.form);
        this.attachmentService.saveState.next(true);
      } else {
        this.patchFieldParameters(this.form.get('stmtfileUploadTable'), { hasData: false });
        this.patchFieldParameters(this.form.get('stmtfileUploadTable'), { data: this.getFileList() });
        this.form.updateValueAndValidity();
        this.form.get('stmtfileUploadTable').updateValueAndValidity();
        this.setAttachmentIds(this.getFileList(), this.form);
      }
  }

  renderBrowseButton(numberOfFiles: number): void {
    const maxFiles = this.attachmentExtensionsMap.get(
      this.form.get('euUploadFormatOptions').value)?.no_of_allowed_files || FccGlobalConstant.LENGTH_1;
    this.patchFieldParameters(this.form.get('browseButton'), { btndisable: numberOfFiles >= maxFiles });
  }

  async onAutoUploadHandler(event, uploader: FileUpload) {
    const hasUploadedFiles = this.form?.get('stmtfileUploadTable')?.[FccGlobalConstant.PARAMS]?.[FccGlobalConstant.DATA]?.length > 0;
    if (this.mode === FccGlobalConstant.DRAFT_OPTION && (this.form.controls.attachments.value.docId.length !== 0
      && hasUploadedFiles)) {
      this.isFileUploaded = true;
      this.editConfirmation(event, uploader);
    } else {
      this.dragDrop(event, uploader);
    }
  }

  checkFileExt(file: any) {
    return this.checkValidFileExt(this.getFileExt(file?.name));
  }

  checkValidFileSize(inputFileSize: number): boolean {
    const selectedFormat = this.form.get('euUploadFormatOptions').value;
    const maxFileSizeMb = this.attachmentExtensionsMap.get(selectedFormat)?.max_file_size ?? FccGlobalConstant.LENGTH_1;
    const maxFileSizeBytes = FccGlobalConstant.FILEUPLOAD_MB_BYTE * maxFileSizeMb;
    return inputFileSize <= maxFileSizeBytes;
  }

  checkValidFileExt(fileExt: string): boolean {
    const validFileExtensions = this.attachmentExtensionsMap.get(this.form.get('euUploadFormatOptions').value)?.allowed_file_extensions;
    return validFileExtensions?.some(ext => ext.trim().toLowerCase() === fileExt.toLowerCase()) ?? false;
  }

  checkValidFileName(file: any): boolean {
    return !!file?.name && file.name.length <= FccGlobalConstant.LENGTH_255;
  }

  checkAllowedCharInFileName(event, validFileNameRegex: RegExp): boolean {
    const fileName = event?.files?.[0]?.name || '';
    return validFileNameRegex.test(fileName);
  }

  async dragDrop(event, uploader: FileUpload) {
    this.messageSet.clear();
    this.patchFieldParameters(this.form.get('stmtfileUploadTable'), { hasError: false });

    if (event?.files?.length > this.attachmentExtensionsMap.get(this.form.get('euUploadFormatOptions').value)?.no_of_allowed_files) {
      uploader.clear();
      this.messageSet.add(0);
      this.showMessage();
      return;
    }

    uploader.clear();

    for (const file of event.files) {
      if (this.uploadFile.numberOfFiles >=
        this.attachmentExtensionsMap.get(this.form.get('euUploadFormatOptions').value)?.no_of_allowed_files) {
        this.messageSet.add(0);
        this.showMessage();
        break;
      }
      this.isFileNonEmpty = this.attachmentService.checkNonEmptyFile(file.size);
      this.isFileSizeValid = this.checkValidFileSize(file.size);
      this.isFileExtValid = this.checkFileExt(file);
      this.isFileNameValid = this.checkValidFileName(file);
      this.isFileNameCharValid = this.checkAllowedCharInFileName(event, new RegExp(this.fileUploadRegex));

      if (!this.isFileNonEmpty || !this.isFileSizeValid || !this.isFileExtValid || !this.isFileNameValid || !this.isFileNameCharValid) {
        this.handleInvalidFile();
        break;
      }

      this.fileModel = new FileMap(
        file,
        file.name,
        file.name,
        this.getFileExt(file.name),
        this.getFileExtPath(file.name),
        this.getFileSize(file.size),
        null,
        null,
        null,
        null,
        null
      );

      if (this.fileModel.title?.trim()) {
        this.fileModel.title = this.fileModel.title.substring(0, 35);
      }

      this.fileModel.file = new File([this.fileModel.file], encodeURIComponent(this.fileModel.fileName), {
        type: this.fileModel.file.type,
        lastModified: this.fileModel.file.lastModified,
      });

      try {
        const response = await this.commonService.uploadAttachmentsForSystemFeature(
          this.fileModel.file, this.fileModel.title, FccGlobalConstant.PRODUCT_EU,
          this.form.get('euUploadFormatOptions').value).toPromise();
        this.handleSuccessfulUpload(response);
      } catch (error) {
        this.handleUploadError(error);
      }
    }
  }

  handleInvalidFile() {
    if (!this.isFileSizeValid) {
      this.messageSet.add(FccGlobalConstant.LENGTH_1);
    } else if (!this.isFileExtValid) {
      this.messageSet.add(FccGlobalConstant.LENGTH_2);
    } else if (!this.isFileNameValid) {
      this.messageSet.add(FccGlobalConstant.LENGTH_3);
    } else if (!this.isFileNameCharValid) {
      this.messageSet.add(FccGlobalConstant.LENGTH_4);
    } else if (!this.isFileNonEmpty){
      this.messageSet.add(FccGlobalConstant.LENGTH_6);
    }
    this.showMessage();
  }

  handleSuccessfulUpload(response) {
      this.isUploadEnable = true;
      this.attachmentId = response.docId;
      this.setDocId(response);
      this.process();
      this.attachmentService.hideBrowseButton.next(true);
      this.commonService.checkSubmitButton.next(true);
      this.attachmentService.showUploadedFiles(this.form, 'stmtfileUploadTable');
      this.attachmentService.saveState.next(true);
  }

  handleUploadError(error: HttpErrorResponse) {
    this.isUploadEnable = true;
    this.commonService.checkSubmitButton.next(false);

    if (error.status === FccGlobalConstant.HTTP_RESPONSE_BAD_REQUEST && error.error?.detail) {
      if (error.error.detail.includes(FccGlobalConstant.MALICIOUS)) {
        this.commonService.fileUploadHandlerService.antiVirusCheck(true, this.form);
        this.messageSet.add(FccGlobalConstant.LENGTH_5);
      } else {
        this.form.addFCCValidators(FccGlobalConstant.FILE_UPLOAD_TITLE,
          Validators.compose([Validators.required, Validators.pattern(this.fileTitleRegex)]), 0);
        const message = error.error.detail.split(':').pop().trim();
        this.erroreMsgMaxFile = message;
        this.form.get('fileUploadError')[this.params][this.label] = this.erroreMsgMaxFile;
        this.form.get('fileUploadError')[this.params][FccGlobalConstant.RENDERED] = true;
      }
      this.form.updateValueAndValidity();
      this.showMessage();
    }
  }

  showMessage() {
    const selectedFormat = this.form.get('euUploadFormatOptions').value;
    const extMap = this.attachmentExtensionsMap.get(selectedFormat) || {};
    const messages = new Map<number, string>([
      [0, this.translateService.instant('MaxFileReached')],
      [FccGlobalConstant.LENGTH_1, `${this.translateService.instant('fileAttachmentFailed')}${extMap.max_file_size} MB.`],
      [FccGlobalConstant.LENGTH_2, `${this.translateService.instant('fileValidExtnError')}`
        + ` ${extMap.allowed_file_extensions}${this.translateService.instant('.')}`],
      [FccGlobalConstant.LENGTH_3, this.translateService.instant('fileTitleLengthError', { maxLen: FccGlobalConstant.LENGTH_35 })],
      [FccGlobalConstant.LENGTH_4, `${this.translateService.instant('fileNameInvalidCharError')} ` +
        `${this.fileUploadRegex}${this.translateService.instant('.')}`],
      [FccGlobalConstant.LENGTH_5, this.translateService.instant('maliciousContentError')],
      [FccGlobalConstant.LENGTH_6, this.translateService.instant('fileEmptyError')]
    ]);

    const stmtFileUploadTable = this.form.get('stmtfileUploadTable');

    for (const key of this.messageSet) {
      const message = messages.get(key);
      if (message) {
        this.patchFieldParameters(stmtFileUploadTable, { message, rendered: true });
        break;
      }
    }
    if (this.messageSet.size > 0) {
      this.patchFieldParameters(stmtFileUploadTable, { hasError: true });
    }

    stmtFileUploadTable.updateValueAndValidity();
    this.form.updateValueAndValidity();
  }

  removeClass() {
    const button = this.el?.nativeElement?.querySelector?.('#browseButton');
    if (button) {
      this.renderer?.removeClass?.(button, 'mat-stroked-button');
    }
  }

  updateFormModelInDraftMode() {
    if (this.form.get(FccGlobalConstant.STMT_FILE_UPLOAD_TABLE) &&
      this.form.get(FccGlobalConstant.STMT_FILE_UPLOAD_TABLE)[this.params]['data'].length !== 0) {
      this.form.controls.attachments.value.docId = [];
      this.form.controls.attachments.value.docId.push(
        this.form.get(FccGlobalConstant.STMT_FILE_UPLOAD_TABLE)[this.params]['data'][0].attachmentId);
      this.patchFieldParameters(this.form.get(FccGlobalConstant.STMT_FILE_UPLOAD_TABLE), { hasError: false });
    }
    this.setRenderOnlyFields(this.form, ['makerName', 'buDesc', 'fileUploadDate',
      'noOfStmtProcessed', 'extAccountNumber'], false);

    this.showHidePreviousAttachmentFields(true);
    this.form.updateValueAndValidity();
  }

  showHidePreviousAttachmentFields(val: boolean) {
    this.form.get('stmtUploadPreviousAttachment')[this.params][FccGlobalConstant.RENDERED] = val;
    this.form.get('uploadedFileName')[this.params][FccGlobalConstant.RENDERED] = val;
    this.form.get('stmtUploadAttachment')[this.params][FccGlobalConstant.RENDERED] = val;
    this.form.get('previousAttachementNote')[this.params][FccGlobalConstant.RENDERED] = val;
  }

  editConfirmation(event?, uploader?: FileUpload) {

    const headerField = `${this.translateService.instant('warning')}`;
    const message = this.translateService.instant('editConfirmationMsgForBeneficiaryUpload');

    const dir = localStorage.getItem('langDir');
    const dialogRef = this.dialogService.open(ConfirmationDialogComponent, {
      header: headerField,
      width: '35em',
      styleClass: 'fileUploadClass',
      style: { direction: dir },
      data: {
        locaKey: message,
        showNoButton: false,
        showYesButton: false,
        showCancelButtonTertiary: true,
        showContinueButtonPrimary: true
      }
    });
    dialogRef.onClose.subscribe((result: any) => {
      if (result.toLowerCase() === 'cancel') {
        this.isUploadCanceled = true;
        uploader?.clear();
        return;
      }
    });
    dialogRef.onDestroy.subscribe((result: any) => {
      if (this.commonService.getOpenDialog() === 0 && !this.isUploadCanceled && this.commonService.isconfirmationPopupClosed) {
        this.commonService.setOpenDialog(1);
        if (this.isFileUploaded) {
          this.dragDrop(event, uploader);
        } else {
          this.browseButtonAction();
        }
      }
      uploader?.clear();
      this.isFileUploaded = false;
      this.isUploadCanceled = false;
      this.commonService.isconfirmationPopupClosed = false;
    });
  }
}
