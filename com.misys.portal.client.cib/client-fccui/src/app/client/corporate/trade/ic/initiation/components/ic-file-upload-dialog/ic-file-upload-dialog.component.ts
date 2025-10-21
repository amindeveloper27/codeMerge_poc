import { Component, OnInit } from '@angular/core';
import { ClientIcProductComponent } from '../client-ic-product/client-ic-product.component';
import { TranslateService } from '@ngx-translate/core';
import { CommonService, UtilityService, SearchLayoutService, ProductStateService, EventEmitterService, CustomCommasInCurrenciesPipe, FilelistService, ResolverService, CurrencyConverterPipe, FccGlobalConstantService, FormModelService, FormControlService, IcProductService, FccGlobalConstant } from 'fccui';
import { ConfirmationService, DynamicDialogRef } from 'primeng';

@Component({
  selector: 'app-ic-file-upload-dialog',
  templateUrl: './../../../../../../base/model/form.render.html',
  styleUrls: ['./ic-file-upload-dialog.component.scss']
})
export class IcFileUploadDialogComponent extends ClientIcProductComponent implements OnInit {
 allFileExtensions: any;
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
    protected formModelService: FormModelService,
    protected formControlService: FormControlService,
    icProductService: IcProductService
  ) {
    super(eventEmitterService, stateService, commonService, translateService, confirmationService, customCommasInCurrenciesPipe,
      searchLayoutService, utilityService, resolverService, fileListService, dialogRef, currencyConverterPipe,icProductService);
  }

   ngOnInit(): void {
    super.ngOnInit();
    this.contextPath = this.fccGlobalConstantService.contextPath;
    window.scroll(0, 0);
    this.commonService.loadDefaultConfiguration().subscribe(response => {
      if (response) {
        this.allFileExtensions = response.validFileExtensions.split(',');
        this.sizeOfFileRegex = response.FileUploadMaxSize;
        this.validFileExtensions = [];
        this.allFileExtensions.forEach(element => {
          this.validFileExtensions.push(element.replace(/[\[\]"]/g, '').replace(/ /g, ''));
          this.errorMsgFileExtensions.push(element.replace(/[\[\]"]/g, '').toUpperCase());
        });
      }
    });
    this.initializeFormGroup();
  }
  initializeFormGroup() {
    const dialogmodel = JSON.parse(JSON.stringify(this.formModelService.getSubSectionModel()[FccGlobalConstant.FILE_DIALOG_MODEL]));
    this.form = this.formControlService.getFormControls(dialogmodel);
  }
}
