import { Component } from "@angular/core";
import { ListDefService } from "../../../services/listdef.service";
import { FccGlobalConstant } from "../../../core/fcc-global-constants";
import { CorporateCommonService } from "../../../../corporate/common/services/common.service";
import { FccGlobalConstantService } from "../../../core/fcc-global-constant.service";
import { CommonService } from "../../../services/common.service";
import { TranslateService } from '@ngx-translate/core';
import { Router } from "@angular/router";
import { MultiBankService } from "../../../services/multi-bank.service";

@Component({
  selector: "app-upcoming-event-widget",
  templateUrl: "./upcoming-event-widget.component.html",
  styleUrls: ["./upcoming-event-widget.component.scss"],
})
export class UpcomingEventWidgetComponent {
  
  selectedListdef: string = "";
  inputParams: any = {};
  resultDataArray: any[] = [];
  showSpinner: boolean = true;
  tabOptions: string[] = ["complianceDocument"];
  selectedOption: string = this.tabOptions[0];
  viewAllTnxPermission: boolean = true;
  entityMap: Record<string, string[]> = {};
  backOfficeMap: Record<string, string> = {};

  constructor(
    protected listDefService: ListDefService,
    protected translate: TranslateService,
    protected fccGlobalConstantService: FccGlobalConstantService,
    protected corporateCommonService: CorporateCommonService,
    protected commonService: CommonService,
    protected router: Router,
    protected multiBankService: MultiBankService
  ) {}

  ngOnInit() {
    this.selectedListdef =
      "loan/listdef/customer/LN/upcomingEventsComplianceDocument";
    this.getMetaData();
  }

  onToggleChange(event: any) {
    this.selectedOption = event.value;
  }

  getResponsesForListDef(filterparams: any, paginatorParams: any) {
    this.listDefService
      .getTableData(
        this.selectedListdef,
        JSON.stringify(filterparams),
        JSON.stringify(paginatorParams)
      )
      .subscribe((listdata: any) => {
         this.multiBankService.getCustomerBankDetailsAPI(FccGlobalConstant.PRODUCT_LN, '', FccGlobalConstant.REQUEST_INTERNAL, true)
         .subscribe(corporateResponse => {
          this.processCorporateResponse(corporateResponse);
            if (corporateResponse && listdata.rowDetails && listdata.rowDetails.length > 0) {
              const resultData = this.formatResult(listdata);
              this.inputParams.totalRecords = resultData;
              this.resultDataArray = resultData;
              this.inputParams.chartTableData = true;
              this.inputParams.listdefName = this.selectedListdef;
              if (this.resultDataArray && this.resultDataArray.length > 0) {
                this.showSpinner = false;
              }
            } else {
              this.showSpinner = false;
            }
          });
      });
  }

  getMetaData() {
    this.listDefService
      .getMetaData(
        this.selectedListdef,
        FccGlobalConstant.EMPTY_STRING,
        FccGlobalConstant.EMPTY_STRING
      )
      .subscribe((response: any) => {
        this.getResponsesForListDef(
          { dashboardType: "LOAN", daterange: "15" },
          { first: 0, rows: 20, sortOrder: 1 }
        );
        this.inputParams.metadata = response;
        this.inputParams.showSpinner = false;
        // this.inputParams.metadata.Column.map((ele) => {
        //   ele.name =
        //     ele.name.indexOf("_") > -1
        //       ? this.underscoreToCamelcase(ele.name)
        //       : ele.name;
        // });
        this.inputParams[FccGlobalConstant.DRILL_DOWN_ENABLED] = true;
        this.inputParams[FccGlobalConstant.SHOW_FILTER_SECTION] = false;
        this.inputParams.allowColumnCustomization = false;
      });
  }

  underscoreToCamelcase(name: string) {
    return name
      .toLowerCase()
      .replace(/[^a-zA-Z0-9]+(.)/g, (m, chr) => chr.toUpperCase());
  }

  formatResult(listdata) {
    const tempTableData = listdata.rowDetails;
    const data = [];
    if (tempTableData) {
      tempTableData.forEach((element) => {
        const obj = {};
        const borrowerId = element.index.find(item => item.name === 'borrower_id');
        element.index.forEach((ele) => {
          // const formattedName =
          //   ele.name.indexOf("_") > -1 ? this.toCamelCase(ele.name) : ele.name;
          let value = ele.value;
          if (ele.name === "entity" &&(value === "" || value === null || value === undefined)) {
            value = this.entityMap[borrowerId.value] ? this.entityMap[borrowerId.value].join(', ') : '';
          } else if ((ele.name === "status" || ele.name === "fullType") && value) {
            value = value.replaceAll("&#x28;", "(");
            value = value.replaceAll("&#x29;", ")");
          } else if ((ele.name === "borrower_id") && value) {
            value = this.backOfficeMap[borrowerId.value] ;
          }
          else {
            value = this.commonService.decodeHtml(value);
          } 
          obj[ele.name] = value;
        });
        data.push(obj);
      });
    }
    return data;
  }

  toCamelCase(str: string) {
    return str
      .toLowerCase()
      .replace(/[^a-zA-Z0-9]+(.)/g, (m, chr) => chr.toUpperCase());
  }

  onClickViewAllTransactions(){
    if(this.selectedOption === "complianceDocument") {
       this.router.navigate(['productListing'], { queryParams: { productCode: 'LN', option:'DT' } });
    }
  }

  processCorporateResponse(corporateResponse: any) {
    for (const entity of corporateResponse.items) {
    for (const bank of entity.banks) {
      for (const ref of bank.references) {
        if (ref.backOfficeReference3) {
          // Map backOfficeReference3 to entityShortName
          if (!this.entityMap[ref.backOfficeReference3]) {
            this.entityMap[ref.backOfficeReference3] = [];
          }
          if (!this.entityMap[ref.backOfficeReference3].includes(entity.entityShortName)) {
            this.entityMap[ref.backOfficeReference3].push(entity.entityShortName);
          }
          // Map backOfficeReference3 to referenceKey
          this.backOfficeMap[ref.backOfficeReference3] = ref.referenceKey;
        }
      }
    }
  }
  }

}

