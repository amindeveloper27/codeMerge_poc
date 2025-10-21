import { AfterViewInit, Component, OnDestroy, OnInit } from '@angular/core';
import { FccGlobalConstant, ReviewTransactionDetailsComponent } from 'fccui';

@Component({
  selector: 'app-client-review-transaction-details',
  templateUrl: './client-review-transaction-details.component.html',
  styleUrls: ['./client-review-transaction-details.component.scss']
})
export class ClientReviewTransactionDetailsComponent extends ReviewTransactionDetailsComponent implements OnInit, OnDestroy, AfterViewInit {
  MF = 'MF'

  ngOnInit(): void {

    this.widgets = this.widgetDetails ? JSON.parse(this.widgetDetails) : '';
    if (this.widgetDetails === undefined || this.widgetDetails === '') {
      this.widgets = this.htmlwidgetDetails ? JSON.parse(this.htmlwidgetDetails) : '';
    }
    const tnxid = 'tnxid';
    const referenceid = 'referenceid';
    const modeValue = 'mode';
    const prodCode = 'productCode';
    const componentType = 'componentType';
    const accordionViewRequired = 'accordionViewRequired';
    const eventTypeCode = 'eventTypeCode';
    this.activatedRoute.queryParams.subscribe(params => {
      this.transactionId = params[tnxid];
      this.referenceId = params[referenceid];
      this.productCode = this.referenceId.substring(FccGlobalConstant.LENGTH_0, FccGlobalConstant.LENGTH_2);

      // MF customization
      if(this.productCode === this.MF){
        this.productCode = FccGlobalConstant.PRODUCT_FT;
      }
      // MF customization

      this.subProductCode = params[FccGlobalConstant.SUB_PRODUCT_CODE];
      this.tnxTypeCode = params[FccGlobalConstant.TNX_TYPE_CODE];
      this.operation = params[FccGlobalConstant.OPERATION];
      this.eventTnxStatCode = params[FccGlobalConstant.eventTnxStatCode];
      this.category = params[FccGlobalConstant.CATEGORY];
      this.queryParams = params;
    });
    this.mode = 'view';
    this.params[prodCode] = this.productCode;
    this.params[modeValue] = this.mode;
    this.params[FccGlobalConstant.CATEGORY] = this.category;
    this.params[FccGlobalConstant.refId] = this.referenceId;
    this.params[FccGlobalConstant.tnxId] = this.transactionId;
    this.params[componentType] = 'summaryDetails';
    this.params[accordionViewRequired] = true;
    this.params[FccGlobalConstant.eventRequired] = false;
    this.params[FccGlobalConstant.eventsForTransactionTab] = false;
    this.params[FccGlobalConstant.transactionTab] = true;
    this.params[FccGlobalConstant.eventTab] = false;
    if (this.eventRequiredForEnquiry === true) {
      this.params[FccGlobalConstant.eventRequired] = true;
    }
    if (this.transactionId !== undefined && this.transactionId !== '') {
      this.params[FccGlobalConstant.reviewTnxStateCode] = this.widgets.transactionCode.body.tnx_stat_code;
      this.params[FccGlobalConstant.SUB_TRANSACTION_TYPE_CODE] = String(this.widgets.transactionCode.body.sub_tnx_type_code);
      this.params[eventTypeCode] = String(this.widgets.transactionCode.body.tnx_type_code);
      this.params[FccGlobalConstant.reviewActionReqCode] = undefined;
      this.params[FccGlobalConstant.reviewprodStatCode] = this.widgets.transactionCode.body.prod_stat_code;
      if (this.widgets.transactionCode.body.tnx_type_code === FccGlobalConstant.N002_REPORTING ) {
      this.params[FccGlobalConstant.eventsForTransactionTab] = true;
      this.params[FccGlobalConstant.reviewActionReqCode] = this.widgets.transactionCode.body.action_req_code;
      }
    }
    this.ListDefForBKViewMode$ = this.commonService.ListDefForBKViewMode.subscribe(data=>{
      if(data){
        this.getColumnsInBulkPDF(data);
      }
    });
  }
}
