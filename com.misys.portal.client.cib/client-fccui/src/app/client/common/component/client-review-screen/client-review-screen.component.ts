import { Component, OnDestroy, OnInit } from '@angular/core';
import { FccGlobalConstant, ReviewScreenComponent } from 'fccui';

@Component({
  selector: 'app-client-review-screen',
  templateUrl: './client-review-screen.component.html',
  styleUrls: ['./client-review-screen.component.scss']
})
export class ClientReviewScreenComponent extends ReviewScreenComponent implements OnInit, OnDestroy {
  MF = 'MF'

  ngOnInit() {
    const tnxid = 'tnxid';
    const referenceid = 'referenceid';

    const subProductCode = 'subProductCode';

    this.commonService.getMenuValue().subscribe((value) => {
      this.menuToggleFlag = value;
    });

    this.route.queryParams.subscribe(params => {
      this.transactionId = params[tnxid];
      this.referenceId = params[referenceid];
      this.productCode = this.referenceId?.substring(0, FccGlobalConstant.LENGTH_2);

      // MF customization
      if(this.productCode === this.MF){
        this.productCode = FccGlobalConstant.PRODUCT_FT;
      }
      // MF customization

      this.subProductCode = params[subProductCode];
      this.category = params[FccGlobalConstant.CATEGORY] ? params[FccGlobalConstant.CATEGORY] : '';
      this.action = params[FccGlobalConstant.ACTION] ? params[FccGlobalConstant.ACTION] : '';
      this.option = params[FccGlobalConstant.OPTION] ? params[FccGlobalConstant.OPTION] : '';
      this.mode = params[FccGlobalConstant.MODE] ? params[FccGlobalConstant.MODE] : '';
      this.tnxStatCode = params[FccGlobalConstant.eventTnxStatCode] ? params[FccGlobalConstant.eventTnxStatCode] : '';
    });

    if (this.transactionId === '') {
      this.apiId = this.referenceId;
      if (FccGlobalConstant.subProdCode_for_actionCode.indexOf(this.subProductCode) > -1) {
        this.apiProductCode = this.productCode;
        this.apiSubProductCode = this.subProductCode;
        this.isRefId = true;
      } else {
        this.apiProductCode = undefined;
        this.apiSubProductCode = undefined;
      }
    } else {
      this.apiProductCode = this.productCode;
      this.apiId = this.transactionId;
      this.apiSubProductCode = this.subProductCode;
    }
    if (this.option === FccGlobalConstant.TRANSACTION_SEARCH &&
      this.mode === FccGlobalConstant.VIEW_SCREEN && this.tnxStatCode !== FccGlobalConstant.N004_INCOMPLETE) {
      this.transactionId = "";
    }
    this.commonService.getJourneyDetails(this.referenceId, this.transactionId).subscribe(response => {
      if (response.body.items) {
        this.populateTreeData(response.body.items);
      } else {
        this.populateTreeData([]);
      }
    });
    const permissionMap = new Map();
    this.enquiryService.getEnquiryModel(this.productCode, this.subProductCode, this.category).then(data => {
      const eventModelJson = data;
      const pagePermission = 'pagePermission';
      this.pagePermission = eventModelJson[pagePermission];
      permissionMap.set(this.pagePermission, false);

      this.commonService.getButtonPermission(permissionMap).subscribe(permission => {

        if (permission.get(this.pagePermission) === true) {

          this.transactionDetailService.fetchTransactionDetails(this.apiId, this.apiProductCode, false,
            this.apiSubProductCode, this.isRefId, FccGlobalConstant.CODE_N).toPromise().then(response => {
              // this.enquiryService.getEnquiryModel(this.productCode).then(data => {
              if (response && response.body && response.body.serverMessage) {
                this.commonService.isErrorTransactionPresent.next(true);
              }
              if (response && response.body) {
                const responseData = response.body;
                this.commonService.getBankDetailsRequest(responseData);
              }
              this.commonService.setOtherModelIdFromDetailsVal(this.productCode, this.subProductCode, response.body);
              const section = eventModelJson[this.productCode];
              for (const sectionData of section) {
                const widgetKeyArray = Object.keys(sectionData);
                widgetKeyArray.forEach(element => {
                  const largeCards: { 'widgetSelector': string, 'recordDetails': any, 'transactionCode': any, 'widgetData': any } = {
                    widgetSelector: element, recordDetails: {
                      transactionId: this.transactionId, referenceId: this.referenceId, productCode: this.productCode
                    }, transactionCode: response, widgetData: sectionData[element]
                  };
                  this.reviewScreenWidgets.push(largeCards);
                });
              }
              // });
            },
              () => {
                this.commonService.redirectPage();
              });
        } else {
          this.commonService.getDashboardUrl();
          this.router.navigate([this.commonService.globalDashboardUrl]);
        }
      });

    });
  }

}
