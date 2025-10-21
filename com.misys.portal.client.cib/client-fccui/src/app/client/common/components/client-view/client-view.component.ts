import { Component, ViewChild } from '@angular/core';
import { FormControl } from '@angular/forms';
import { AdminCommonService, AmendCommonService, BulkPdfService, CommonService, FCCFormGroup, FccGlobalConstant, FccGlobalConstantService, FormAccordionPanelService, ListDefService, PdfGeneratorService, ProductMappingService, ProductStateService, TabPanelService, TransactionDetailService, ViewComponent } from 'fccui';
import { ClientProductComponent } from '../client-product/client-product.component';
import { ClientPdfGeneratorService } from '../../services/client-pdf-generator.service';
import { ActivatedRoute } from '@angular/router';
import { TranslateService } from '@ngx-translate/core';
import { MessageService } from 'primeng';

@Component({
  selector: 'app-client-view',
  templateUrl: './client-view.component.html',
  styleUrls: ['./client-view.component.scss']
})
export class ClientViewComponent extends ViewComponent {
  auditDataList = [];
  @ViewChild(ClientProductComponent) productComponent: ClientProductComponent;

  constructor(
    protected clientPdfGeneratorService: ClientPdfGeneratorService,
    protected activatedRoute: ActivatedRoute, protected stateService: ProductStateService,
    protected pdfGeneratorService: PdfGeneratorService, protected tabPanelService: TabPanelService,
    public translate: TranslateService, protected commonService: CommonService, protected listService: ListDefService,
    protected transactionDetailService: TransactionDetailService, protected bulkPdfService: BulkPdfService,
    protected formAccordionPanelService: FormAccordionPanelService, protected productMappingService: ProductMappingService,
    protected messageService: MessageService, protected fccGlobalConstantService: FccGlobalConstantService,
    protected adminService: AdminCommonService, protected amendCommonService: AmendCommonService) {
    super(activatedRoute, stateService, pdfGeneratorService, tabPanelService, translate, commonService, listService, transactionDetailService,
      bulkPdfService, formAccordionPanelService, productMappingService, messageService, fccGlobalConstantService, adminService,
      amendCommonService
    )
  }

  ngOnInit() {
    super.ngOnInit();
    this.getJourneyDetailsData();
  }
  // ngAfterViewInit() {
  //   // CUSTOMIZE START //
  //   this.translate.get('corporatechannels').subscribe((translated: string) => {
  //     this.productComponent.loadForEvent(this.referenceId, this.transactionId, this.tnxTypeCode, this.params, true);
  //   });
  //   // CUSTOMIZE END //
  //   const data = {
  //     productCode: this.queryParams[FccGlobalConstant.PRODUCT],
  //     category: this.queryParams[FccGlobalConstant.CATEGORY],
  //     option: this.queryParams[FccGlobalConstant.OPTION],
  //     refId: this.queryParams[FccGlobalConstant.REFERENCE_ID]
  //   };
  //   if (this.checkCashBulk(this.queryParams)) {
  //     this.commonService.loadDefaultConfiguration().subscribe(response => {
  //       if (response) {
  //         this.listDataDownloadLimit = response.listDataMaxRecordsDownload;
  //         this.getColumnsInBulkPDF(this.bulkPdfService.getBulkPreviewListdef());
  //         this.transactionDetailService.getBulkTransactionSummary(data.refId, this.queryParams[FccGlobalConstant.TNXID],
  //           FccGlobalConstant.PRODUCT_FT).subscribe((responseData) => {
  //           if (responseData) {
  //             this.commonService.setCashBulkCardData(responseData);
  //             this.bkCardData = responseData;
  //             this.bkCardData.body.totalFTRecordsView = String(this.bkCardData.body.totalFTRecordsView);
  //           }
  //         });
  //       }
  //     });
  //   }
  // }
  

  getJourneyDetailsData() {
    this.auditDataList = [];
    this.activatedRoute.queryParams.subscribe(params => {

      if (params['tnxid'] !== "") {
        this.commonService.getUserAuditByTnx(params['tnxid']).subscribe(resp => {
          if (resp?.body?.items) {
            console.log(resp);
            if (resp.body.items.length > 0) {
              let data = [];
              resp.body.items.forEach(element => {
                console.log(element);
                const obj = {};
                obj['username'] = element['fullName'];
                obj['datetime'] = element['date'];
                obj['description'] = element['role'];
                data.push(obj);
              });
              this.auditDataList = data;
            }

          }

        }, error => {

          console.log("error while retrieving tnx audit trail", error);
        });

      } else {
        this.commonService.getJourneyDetails(params['referenceid'], null).subscribe(response => {

          if (response.status === 200 && response.body['items'] && response.body['items'][0]) {
            if (response.body['items'][0].validationSteps) {

              let data = [];
              response.body['items'][0].validationSteps.forEach(element => {
                const obj = {};
                obj['username'] = element['fullName'];
                obj['datetime'] = element['date'];
                obj['description'] = element['description'];
                data.push(obj);
              });

              this.auditDataList = data;
            }
          }
        }, error => {
          console.log("error while retrieving master audit trail", error);
        });
      }
    });
  }



  populatePDFData() {
    super.populatePDFData();

    // Audit Trail customization starts
    let form = new FCCFormGroup({
      cols: new FormControl(''),
      dataList: new FormControl(''),
    });
    form.setValue({
      cols: ['usernameheader', 'datetimeheader', 'descriptionheader'],
      dataList: this.auditDataList
    });
    this.pdfData.set('audit', form);
    // Audit Trail customization ends
  }
}