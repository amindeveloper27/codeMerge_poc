import { FccGlobalConstant } from './../../../core/fcc-global-constants';
import { CommonService } from './../../../services/common.service';
import { OPEN_CLOSE_ANIMATION } from './../../../model/animation';
import { HideShowDeleteWidgetsService } from './../../../services/hide-show-delete-widgets.service';
import { Component, Input, OnInit } from '@angular/core';
import { DashboardService } from '../../../services/dashboard.service';
import { FccGlobalConstantService } from './../../../core/fcc-global-constant.service';
import { TranslateService } from '@ngx-translate/core';
import { OutstandingBalanceService } from './../../../services/outstanding-balance.service';
import { SessionValidateService } from '../../../services/session-validate-service';
import { GlobalDashboardComponent } from './../../../components/global-dashboard/global-dashboard.component';
import { GraphColorService } from '../../../services/graph-color.service';
import { PdfGeneratorService } from './../../../services/pdf-generator.service';
import { UtilityService } from './../../../../corporate/trade/lc/initiation/services/utility.service';
import { Workbook } from 'exceljs';

import { saveAs } from 'file-saver';

@Component({
  selector: 'fcc-common-loans-outstanding',
  templateUrl: './loans-outstanding.component.html',
  styleUrls: ['../../../chart-balance.scss'],
  animations: [OPEN_CLOSE_ANIMATION]
})
export class LoansOutstandingComponent implements OnInit {
  tabIndex: string;
  tableData: any;
  refIdAmountArray: any[];
  selectedProduct: any;
  chartId: any;
  entityList = [];
  selectedPrimaryFilter = 'All';
  bankAbbvName = 'All';
  bankEntityCounts: { bankAbbvName: string, count: number }[] = [];
  totalBankCount: number;
  entityListTemp: string[];
  dontShowData = false;
  alignDropDown: string;
  loanProductArray: string[];
  productFilter = [];
  productFilterSelected:any;

  constructor(protected globalDashboardComponent: GlobalDashboardComponent,
              protected fccGlobalConstantService: FccGlobalConstantService,
              protected dashboardService: DashboardService,
              protected translateService: TranslateService,
              protected outstandingBalanceService: OutstandingBalanceService,
              protected sessionValidation: SessionValidateService,
              protected hideShowDeleteWidgetsService: HideShowDeleteWidgetsService,
              protected graphColorService: GraphColorService,
              protected commonService: CommonService, 
              protected pdfGeneratorService: PdfGeneratorService, 
              protected utilityService: UtilityService
  ) {
  }

  contextPath: any;
  loanAmount: any[] = [];
  currencyList: any[] = [];
  product = this.outstandingBalanceService.product;
  currency = this.outstandingBalanceService.currency;
  amount = this.outstandingBalanceService.amount;
  loansOutstanding = 'loansOutstanding';
  doughnutChart = this.outstandingBalanceService.doughnutChart;
  barChart = this.outstandingBalanceService.barChart;
  logarithmicChart = this.outstandingBalanceService.logarithmicChart;
  gridView = this.outstandingBalanceService.gridView;
  notAvailable = this.outstandingBalanceService.notAvailable;
  logarithmic = this.outstandingBalanceService.logarithmic;
  baseCurrency: string;
  toCurrency: string;
  chartDataPie: any;
  chartDataBar: any;
  chartDataLogarithmic: any;
  loanAmountExists = false;
  showChart = true;
  showPie = false;
  showBar = true;
  showLogarithmic = false;
  checkCustomise;
  hideShowCard;
  doghnutChartOptions = this.outstandingBalanceService.doghnutChartOptions;
  barChartOptions = this.outstandingBalanceService.barChartOptions;
  logarithmicChartOptions = this.outstandingBalanceService.logarithmicChartOptions;
  cols = this.outstandingBalanceService.cols;
  classCheck;
  dir: string = localStorage.getItem('langDir');
  dirClassStyle;
  @Input() widgetDetails: any;
  nudges: any;
  currencySymbolDisplayEnabled = false;
  filterOption: any =[];
  outstandingAmount = 'outstandingAmount';
  filterEntity:any;
  fetching: boolean = true;
  entityDataArray: any[] = [];
  noRecordsFound = 'noRecordsFound';
  entityGridDisplayLength = 3;
  entityLabel = this.translateService.instant('Entity');
  filterEntityAll = this.outstandingBalanceService.FILTERENTITY_ALL;

ngOnInit() {
    this.commonService.getNudges(this.widgetDetails).then(data => {
      this.nudges = data;
    });
    this.commonService.getBankContextParameterConfiguredValues(FccGlobalConstant.PARAMETER_P809).subscribe(
      (response) => {
        if (this.commonService.isNonEmptyValue(response) && this.commonService.isNonEmptyValue(response.paramDataList)
        && response.paramDataList[0]) {
          this.currencySymbolDisplayEnabled = response.paramDataList[0][FccGlobalConstant.DATA_1] === 'y';
        }
      }
    );
    this.contextPath = this.fccGlobalConstantService.contextPath;
    this.currencyList = this.outstandingBalanceService.getCurrencyList();
      this.loanProductArray = ['LN','TF','LC','EC','EL','BG','BR','IC','SI','SR','SG'];
    this.selectedProduct = [];
    this.getData();
    this.hideShowDeleteWidgetsService.customiseSubject.subscribe(data => {
      this.checkCustomise = data;
      if (this.checkCustomise) {
        this.tabIndex = '-1';
      }
    });
    this.commonService.dashboardOptionsSubject.subscribe(data => {
      this.classCheck = data;
    });
    if (this.dir === 'rtl') {
      this.dirClassStyle = 'header-style-direction';
      this.alignDropDown = 'dirDropDownStyle';
    } else {
      this.dirClassStyle = 'header-style';
      this.alignDropDown = 'outStandingDetailsDropDownRight';
    }
}

getData(bankName?: string) {
  if (bankName) {
    this.bankAbbvName = bankName;
  }
  this.dontShowData = false;
  this.dashboardService.getOutstandingDetails(this.toCurrency)
    .subscribe(
      responseData => {
        if (responseData.errorMessage && responseData.errorMessage === 'SESSION_INVALID') {
          this.sessionValidation.IsSessionValid();
        } else if (responseData.response && responseData.response === 'REST_API_SUCCESS') {
          this.baseCurrency = responseData.baseCurrency;
          this.toCurrency = responseData.baseCurrency;
          this.tableData = responseData;
          let entityListWithAll = [];
          this.productFilter = [];
          this.productFilterSelected = [];
          this.loanProductArray = Array.from(new Set(responseData.outstandingDetails.map(product => product.product)));
          this.loanProductArray.forEach(value => {
            this.productFilter.push({
              label: this.translateService.instant(value),
              value: {
                productCode: value,
                name: this.translateService.instant(value)
              }
            });
          });
          if (
            (this.selectedProduct === 'All' ||
              (Array.isArray(this.selectedProduct) && this.selectedProduct.length === 0))
          ) {
            this.productFilterSelected = this.productFilter.map(filter => filter.value);
          } else {
            this.productFilterSelected = this.selectedProduct;
          }
          responseData.entities?.forEach((value) => {
            entityListWithAll = responseData.entities?.map(value => ({
              label: value,
              value: value,
            }));
            if (entityListWithAll?.length > 1) {
              entityListWithAll?.unshift({ label: this.translateService.instant('allEntities'), value: 'all' });
            }
            this.entityList = entityListWithAll;
          });

          if(this.entityList?.length === 0 || this.entityList?.length > 1) {
            this.filterEntity = 'all';
          } else if(this.entityList?.length === 1) {
            this.filterEntity = this.entityList[0].value;
          }
            // Set the entity column to hidden if entityList length is 0
            if (this.entityList?.length === 0 && Array.isArray(this.cols)) {
                const updatedCols = this.cols.filter(col => col.field !== 'entity');
              this.cols = updatedCols;
            }   
          this.updateBankEntityCounts();
          this.totalBankCount = this.bankEntityCounts.reduce((sum, bank) => sum + bank.count, 0);
          if((this.bankEntityCounts && !(this.bankEntityCounts.length > 1)) && Array.isArray(this.cols)) {
            const updatedCols = this.cols.filter(col => col.field !== 'bank');
            this.cols = updatedCols;
          }  
          this.loanAmount = this.outstandingBalanceService.arrangeDetailedData(
            responseData.outstandingDetails,
            this.productFilterSelected,
            this.toCurrency,
            this.filterEntity,
            this.bankAbbvName
          );
          this.prepareChartData();
        }
      },
      () => {
        //eslint : no-empty-function
      }
    );
}

productFilterSelectedChange() {
  this.dontShowData = false;
  this.productFilterSelected = [];
  if ( (Array.isArray(this.selectedProduct) && this.selectedProduct.length === 0)) {
    this.productFilterSelected = this.productFilter.map(filter => filter.value);
  } else {
    this.productFilterSelected = this.selectedProduct;
  }  
  this.updateBankEntityCounts();
  this.totalBankCount = this.bankEntityCounts.reduce((sum, bank) => sum + bank.count, 0);
  this.loanAmount = this.outstandingBalanceService.arrangeDetailedData(
    this.tableData.outstandingDetails,
    this.productFilterSelected,
    this.toCurrency,
    this.filterEntity,
    this.bankAbbvName
    );
  this.prepareChartData();
}

  onEntityChange() {
    this.dontShowData = false;
    this.updateBankEntityCounts();
  this.totalBankCount = this.bankEntityCounts.reduce((sum, bank) => sum + bank.count, 0);
  this.loanAmount = this.outstandingBalanceService.arrangeDetailedData(
    this.tableData.outstandingDetails,
    this.productFilterSelected,
    this.toCurrency,
    this.filterEntity,
    this.bankAbbvName
    );
  this.prepareChartData();
  }

onBankChange(bankName: string) {
  this.dontShowData = false;
  if (bankName) {
    this.bankAbbvName = bankName;
  }
  this.loanAmount = this.outstandingBalanceService.arrangeDetailedData(
    this.tableData.outstandingDetails,
    this.productFilterSelected,
    this.toCurrency,
    this.filterEntity,
    this.bankAbbvName
    );
  this.prepareChartData();
}
/**
* Prepares chart data for pie, bar, and logarithmic charts.
*/
prepareChartData(): void {
  const labelArray: string[] = [];
  const labelArrayPie: string[] = [];
  const dataArray1: string[] = [];
  const dataArray2: string[] = [];
  const valueWithCurrency: string[] = [];
  const language = localStorage.getItem(FccGlobalConstant.LANGUAGE);
  this.loanAmount.forEach(value => {
    labelArrayPie.push(value.product + ':' + ' ' + '(' + value.totalAmount + ')');
    labelArray.push(value.product);
    valueWithCurrency.push(this.currencySymbolDisplayEnabled ?
      this.commonService.getCurrencySymbolForDownloads(value.currency, value.totalAmount) : value.totalAmount);
    // Multi-language support
    // removed hardcoding removeAmountFormatting
    const totalAmountFormatted = this.commonService.removeAmountFormatting(value.totalAmount);
    dataArray1.push(totalAmountFormatted);
    if (!isNaN(value.acceptedAmount)) {
      const acceptedAmountFormatted = this.commonService.removeAmountFormatting(value.acceptedAmount);
      dataArray2.push(acceptedAmountFormatted);
    }
    // till here
  });

  if (labelArray.length !== 0) {
    this.loanAmountExists = true;
  }

  if (dataArray1?.length === 0) {
    this.dontShowData = true;
  }

  const legendNamePie = `${this.translateService.instant(this.loansOutstanding)} ${this.translateService.instant(this.doughnutChart)}`;
  const legendNameBar = `${this.translateService.instant(this.loansOutstanding)} ${this.translateService.instant(this.barChart)}`;
  const legendNameLogarithmic = 
  `${this.translateService.instant(this.loansOutstanding)} ${this.translateService.instant(this.logarithmicChart)}`;

  const firstSetColor: any[] = [];
  const secondSetColor: any[] = [];
  const firstSetColorArray = this.graphColorService.firstSetColorArray;
  const secondSetColorArray = this.graphColorService.secondSetColorArray;
  for (let i = 0; i < labelArray.length; i++) {
    firstSetColor.push(firstSetColorArray[i]);
    secondSetColor.push(secondSetColorArray[i]);
  }

  this.chartDataPie =
    this.outstandingBalanceService.getChartDataPie(labelArrayPie, dataArray1, legendNamePie, firstSetColor, firstSetColor);
  this.chartDataBar = this.outstandingBalanceService.getChartData(
    labelArray,
    dataArray1,
    legendNameBar,
    firstSetColor,
    firstSetColor,
    dataArray2,
    legendNameBar,
    secondSetColor,
    secondSetColor,
    valueWithCurrency
  );

  this.chartDataLogarithmic = this.outstandingBalanceService.getChartData(
    labelArray,
    dataArray1,
    legendNameLogarithmic,
    firstSetColor,
    firstSetColor,
    dataArray2,
    legendNameBar,
    secondSetColor,
    secondSetColor,
    valueWithCurrency
  );
}
deleteCards() {
    this.hideShowDeleteWidgetsService.loansOutstandingCardHideShow.next(true);
    this.hideShowDeleteWidgetsService.loansOutstandingCardHideShow.subscribe(res => {
      this.hideShowCard = res;
    });
    setTimeout(() => {
      this.hideShowDeleteWidgetsService.getSmallWidgetActions(JSON.parse(this.widgetDetails).widgetName,
      JSON.parse(this.widgetDetails).widgetPosition);
      this.globalDashboardComponent.deleteCardLayout(JSON.parse(this.widgetDetails).widgetName);
    }, FccGlobalConstant.DELETE_TIMER_INTERVAL);
 }

processProductResponse(type, mode) {
const entityList = this.filterEntity === 'all' ? 
this.entityList.filter(item=>item.value !== 'all').map(item => item.value) : [this.filterEntity];
const bankName = this.bankAbbvName === 'All' ? '' : this.bankAbbvName;
let productCodes = [];
if(Array.isArray(this.productFilterSelected)) {
  productCodes = this.productFilterSelected.map(product => product.productCode);
} else {
  productCodes = this.productFilterSelected.map(product => product.value.productCode);
}
this.dashboardService.getOutstandingDetailsForDownload(this.toCurrency, 
  productCodes, entityList, bankName)
  .subscribe(responseData => {
    if (responseData.errorMessage && responseData.errorMessage === 'SESSION_INVALID') {
      this.sessionValidation.IsSessionValid();
    } else if (responseData.response && responseData.response === 'REST_API_SUCCESS') {
      this.baseCurrency = responseData.baseCurrency;
      this.toCurrency = responseData.baseCurrency;
      const response = responseData;
  if (!response || !response.outstandingDetails) {
    console.error('Invalid response data');
    return;
  }
  this.filterOption = [];
  const groupedData = response.outstandingDetails.reduce((acc, product) => {
  if (product && product.amount) {
      const totalValue = product.amount;
      this.filterOption.push({
        label: this.translateService.instant(product.product),
        value: {
          productCode: product.product,
          name: this.translateService.instant(product.product)
        }
      });

      acc.push({
        productName: this.translateService.instant(product.product),
        displayTotalOutstandingAmtBalance: product.ccy + ' ' + totalValue,
        currency: product.ccy,
        refIdDetails: product.refIdDetails.map(refIdDetails => ({
          refId: refIdDetails.refId,
          amount: refIdDetails.amount,
          boRefId: refIdDetails.boRefId,
          // Only include entity if entityList is not empty
          ...(entityList && entityList.length > 0 && refIdDetails.entity
        ? { entity: refIdDetails.entity }
        : {}),
          // Only include bankAbbvName if bankEntityCounts.length > 1
          ...(this.bankEntityCounts && this.bankEntityCounts.length > 1 ? { bankAbbvName: refIdDetails.bankAbbvName } : {}),
          counterPartyName: refIdDetails.counterPartyName,
          currency: refIdDetails.currency,
          productAmtCurrency: refIdDetails.currency,
          productAmount: refIdDetails.productAmt
        })),
        excelData: product.refIdDetails.map(refIdDetails => [
          refIdDetails.refId,
          refIdDetails.boRefId,
          ...(entityList && entityList.length > 0
        ? [refIdDetails.entity ? refIdDetails.entity : '']
        : []), // Only include entity column if entityList is not empty
          ...(this.bankEntityCounts && this.bankEntityCounts.length > 1
        ? [refIdDetails.bankAbbvName]
        : []), // Only include bankAbbvName if bankEntityCounts.length > 1
          refIdDetails.counterPartyName,
          refIdDetails.currency,
          refIdDetails.productAmt,
          refIdDetails.currency,
          refIdDetails.amount
        ])
      });
    }
    return acc;
  }, []);

  groupedData['groupTitle'] =
   `${this.translateService.instant(this.outstandingAmount)} ${this.utilityService.transformDateFormat(new Date())}`;
        
  const isAccountStatementDownload = false;
  const isListLevelAccSummaryDownload = false;
  // Dynamically build tableHeaders based on whether entityList is empty
  const tableHeaders = [
    this.translateService.instant('Reference'),
    this.translateService.instant('BO_REFERENCEID'),
    ...(this.entityList && this.entityList.length > 0 ? [this.translateService.instant('ENTITY')]: ''),
    ...(this.entityList && this.bankEntityCounts.length > 1 ? [this.translateService.instant('BANK_NAME')]: ''),
    this.translateService.instant('COUNTER_PARTY_NAME'),
    this.translateService.instant('CUR_CODE'),
    this.translateService.instant('AMOUNT'),
    this.translateService.instant('CUR_CODE'),
    this.translateService.instant('liabAmount')
  ];
  // Determine if entity column should be included based on entityList
  const includeEntity = this.entityList && this.entityList.length > 0;
  const includeBankAbbvName = this.bankEntityCounts && this.bankEntityCounts.length > 1;

  const headers = [
    { field: "refId", key: "Reference" },
    { field: "boRefId", key: "BO_REFERENCEID" },
    ...(includeEntity ? [{ field: "entity", key: "ENTITY" }] : []),
    ...(includeBankAbbvName ? [{ field: "bankAbbvName", key: "BANK_NAME" }] : []),
    { field: "counterPartyName", key: "COUNTER_PARTY_NAME" },
    { field: "productAmtCurrency", key: "CUR_CODE" },
    { field: "productAmount", key: "AMOUNT" },
    { field: "currency", key: "CUR_CODE" },
    { field: "amount", key: "liabAmount" }
  ];

  const columnHeader = headers
    .map((header, index) => ({
      align: header.field === 'amount' || header.field === 'productAmount' ? 'right' : 'left',
      clubbedFieldsList: null,
      codeId: null,
      colorCode: null,
      columnFilterType: null,
      field: header.field,
      frozen: false,
      groupedValues: null,
      header: this.translateService.instant(header.key),
      hidden: false,
      index: index,
      isClubbedField: false,
      isCodeField: false,
      isColumnSortDisabled: false,
      localizationkey: header.key,
      maskable: null,
      orderType: "",
      remarkApplicabilityList: null,
      remarkValueColumn: null,
      selected: [],
      separator: null,
      showAbbvAmt: false,
      showAsDefault: true,
      showDisplayValue: null,
      showFavIcon: null,
      showInThreeDotsOnly: false,
      sortBy: null,
      title: "Select Row",
      width: "15em"
    }));

   if(type === 'pdf'){
    let chartElement: HTMLElement = null;

    const pieCharts = document.getElementsByClassName('pie-chart-outstanding');
    const barCharts = document.getElementsByClassName('bar-chart-outstanding');
    const logCharts = document.getElementsByClassName('logarithimic-chart-outstanding');

    if (pieCharts.length > 0) {
      chartElement = pieCharts[0] as HTMLElement;
      this.chartId = chartElement.classList[0];
    } else if (barCharts.length > 0) {
      chartElement = barCharts[0] as HTMLElement;
      this.chartId = chartElement.classList[0];
    } else if (logCharts.length > 0) {
      chartElement = logCharts[0] as HTMLElement;
      this.chartId = chartElement.classList[0];
    }

  if (!this.showChart && this.gridView) {
    this.chartId = FccGlobalConstant.GRID_OUTSTANDING;
  }
    

  let prodValue = 'All';
  if (Array.isArray(this.selectedProduct) && this.selectedProduct.length > 0) {
    prodValue = this.selectedProduct.map(p => p.name || p).join(', ');
  }

  const bankValue = (this.bankEntityCounts && this.bankEntityCounts.length > 1) ? this.bankAbbvName: this.bankEntityCounts[0]?.bankAbbvName;
  const filters = {
    entity: this.entityList.length === 0 ? 'N/A' : this.filterEntity === 'all' ? this.translateService.instant('allEntities') 
            : this.filterEntity,
    currency: this.toCurrency,
    prod: prodValue,
    bank: bankValue === 'all' ? 'All' : bankValue
  };

  const tableName = FccGlobalConstant.WIDGET_TABLE_OUTSTANDING_AMOUNT;
  this.pdfGeneratorService.createListDataPDF('l', columnHeader, groupedData, columnHeader,
    groupedData,tableName,true,groupedData,null,isListLevelAccSummaryDownload,null,
    groupedData['groupTitle'],
        isAccountStatementDownload,null,null,this.chartId,true,filters);
  } else {
    this.createGroupListDataExcel(groupedData, tableHeaders, mode);
  }
} 
  });
}

onClickExcel(mode){
  this.processProductResponse('excel', mode);
}

onClickOverviewDownload() {
  let chartElement: HTMLElement = null;

  const pieCharts = document.getElementsByClassName('pie-chart-outstanding');
  const barCharts = document.getElementsByClassName('bar-chart-outstanding');
  const logCharts = document.getElementsByClassName('logarithimic-chart-outstanding');

  if (pieCharts.length > 0) {
    chartElement = pieCharts[0] as HTMLElement;
    this.chartId = chartElement.classList[0];
  } else if (barCharts.length > 0) {
    chartElement = barCharts[0] as HTMLElement;
    this.chartId = chartElement.classList[0];
  } else if (logCharts.length > 0) {
    chartElement = logCharts[0] as HTMLElement;
    this.chartId = chartElement.classList[0];
  }

  if (!this.showChart && this.gridView) {
    this.chartId = FccGlobalConstant.GRID_OUTSTANDING;
  }

  const tableName = FccGlobalConstant.WIDGET_TABLE_OUTSTANDING_AMOUNT;

  // Product filter value to print in PDF
  let prodValue = 'All';
  const groupedData = {};
  groupedData['groupTitle'] = `${this.translateService.instant(this.outstandingAmount)} 
  ${this.utilityService.transformDateFormat(new Date())}`;
  if (Array.isArray(this.selectedProduct) && this.selectedProduct.length > 0) {
    prodValue = this.selectedProduct.map(p => p.name || p).join(', ');
  }
  if(this.selectedProduct === 'All' || this.selectedProduct.length === 0) {
    groupedData['length'] = this.productFilter.length;
  } else if(Array.isArray(this.selectedProduct) && this.selectedProduct.length > 0) {
    groupedData['length'] = this.selectedProduct.length;
  }

  const bankValue = (this.bankEntityCounts && this.bankEntityCounts.length > 1) ? this.bankAbbvName: this.bankEntityCounts[0]?.bankAbbvName;
  const entityValue = this.entityList.length === 0 ? 'N/A' : this.filterEntity === 'all' ? this.translateService.instant('allEntities') 
                      : this.filterEntity;
  const filters = {
    entity: entityValue,
    currency: this.toCurrency,
    prod: prodValue,
    bank: bankValue === 'all' ? 'All' : bankValue
  };

  this.pdfGeneratorService.createListDataPDFforOverview(
  'l', null, null, null, null, tableName, null, groupedData, null, null, null, null, null, null, null, this.chartId, true,filters);
}

createGroupListDataExcel(groupDetails, columnHeader, mode) {
  const workbook = new Workbook();
  const worksheet = [];
    const language = localStorage.getItem(FccGlobalConstant.LANGUAGE);

  worksheet[0] = workbook.addWorksheet(this.translateService.instant('Summary'));
  worksheet[0].mergeCells('A1:R1');
  const titleRow = worksheet[0].addRow([this.translateService.instant(this.outstandingAmount)]);
  titleRow.font = {
    size: 16,
    bold: true
  };

  // Add product-wise data to the first worksheet
  const pivotData = [];
// Removed unused variables entityValues and bankValues
  groupDetails.forEach(group => {
        // Create a list of entities for each product by iterating over refIdDetails
        const entitySet = new Set<string>();
        const bankSet = new Set<string>();
        group.refIdDetails.forEach(detail => {
        if (detail.entity) {
            entitySet.add(detail.entity);
          }
          if( detail.bankAbbvName) {
            bankSet.add(detail.bankAbbvName);
          }
        });
        pivotData.push({
        Product: group.productName,
        Entity: Array.from(entitySet).join(', '),
        Bank: Array.from(bankSet).join(', '),
        Amount: group.displayTotalOutstandingAmtBalance,
      });
  });

  worksheet[0].addRow([]);
  // Add header row, conditionally including 'Entity' if entityList is not empty
  const headerRow = [
    this.translateService.instant('product'),
    ...(this.entityList && this.entityList.length > 0 ? [this.translateService.instant('Entity')] : []),
    ...(this.bankEntityCounts && this.bankEntityCounts.length > 1 ? [this.translateService.instant('BANK_NAME')] : []),
    this.translateService.instant('AMOUNT')
  ];
  worksheet[0].addRow(headerRow);
  pivotData.forEach(data => {
    if (this.entityList && this.entityList.length > 0 && this.bankEntityCounts && this.bankEntityCounts.length > 1) {
      worksheet[0].addRow([data.Product, data.Entity, data.Bank, data.Amount]);
    } else if (this.entityList && this.entityList.length > 0) {
      worksheet[0].addRow([data.Product, data.Entity, data.Amount]);
    } else if (this.bankEntityCounts && this.bankEntityCounts.length > 1) {
      worksheet[0].addRow([data.Product, data.Bank, data.Amount]);
    } else {
      worksheet[0].addRow([data.Product, data.Amount]);
    }
  });
  if (language === FccGlobalConstant.LANGUAGE_AR) {
  worksheet[0].views = [
    { rightToLeft: true },
  ];
  } else {
      worksheet[0].views = [{ showGridLines: false }];
  }
    // Add a note to create a pie chart manually
    const noteRow = worksheet[0].addRow([]);
    noteRow.getCell(1).value = this.translateService.instant('outstandingAmountExcelChartNote');
    noteRow.font = { italic: true, color: { argb: 'FF0000' } };

  if(mode === 'full_data') {
  // worksheet[0].addChart(chart, 'E5:M20');
  for (let i = 0; i < groupDetails.length; i++) {
    worksheet[i + 1] = workbook.addWorksheet(this.translateService.instant(groupDetails[i].productName));
    const titleRow = worksheet[i + 1].addRow([this.translateService.instant(FccGlobalConstant.WIDGET_TABLE_OUTSTANDING_AMOUNT)]);
    worksheet[i + 1].mergeCells('A1:R1');
    titleRow.font = {
      size: 16,
      bold: true
    };
    titleRow.alignment = {
      vertical: 'middle', horizontal: 'center'
    };


    const balanceRow = worksheet[i + 1].addRow([this.translateService.instant(groupDetails[i].productName),
    groupDetails[i].displayTotalOutstandingAmtBalance]);
    balanceRow.font = { size: 14, bold: true };

    worksheet[i + 1].addRow([]);
    worksheet[i + 1].addRow(columnHeader);
    worksheet[i + 1].addRows(groupDetails[i].excelData);

    if (language === FccGlobalConstant.LANGUAGE_AR) {
      worksheet[i + 1].views = [
        { rightToLeft: true }
      ];
    }
  }
}

  this.santizeForXssInjection(workbook);
  if(mode === 'full_data') {
  workbook.eachSheet((worksheet, sheetId) => {
    if (worksheet.name === this.translateService.instant('TF')) {
      const columnIndex = columnHeader.findIndex(header => header === this.translateService.instant('COUNTER_PARTY_NAME')) + 1;
      if (columnIndex > 0) {
        worksheet.spliceColumns(columnIndex, 1);
      }
    }
  });
}
  workbook.xlsx.writeBuffer().then((data: any) => {
    const blob = new Blob([data], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' });
    saveAs(blob, `${this.translateService.instant(groupDetails[FccGlobalConstant.GROUP_TITLE])}.xlsx`);
  });
}

  santizeForXssInjection(workbook : Workbook){
    if(workbook){
      workbook.eachSheet(worksheet => {
        worksheet.eachRow(row => {
          row.eachCell(cell =>{
            if(cell.value && cell.value.toString().length>=1){
              const leadingChar = cell.value.toString().trim().charAt(0);
              if('+' == leadingChar || '-' == leadingChar || '=' == leadingChar || '@' == leadingChar || '|' == leadingChar){
                cell.value = "'"+cell.value.toString();
              }
            }
          });
        });
      });
    }
  }

onPanelShowHandler(): void {
  const multiSelectClose = Array.from(document.getElementsByClassName('ui-multiselect-close'));
  multiSelectClose.forEach(element => {
    element[FccGlobalConstant.ARIA_LABEL] = this.translateService.instant("close");
    element[FccGlobalConstant.TITLE] = this.translateService.instant("close");
  });
}

 onClickDownload() {
  this.processProductResponse('pdf', null);
  
 }

 getTransactionCountByBankForEntityProduct(outstandingDetails: any, filterEntity: string, productFilter: any): 
 { bankAbbvName: string, count: number }[] {
    const result: { [bank: string]: Set<string> } = {};
    const filterAll = filterEntity && filterEntity.toLowerCase() === this.filterEntityAll;
    if (Array.isArray(outstandingDetails)) {
      outstandingDetails.forEach(product => {
          if (Array.isArray(product.refIdDetails)) {
        product.refIdDetails.forEach(ref => {
          const bank = ref.bankAbbvName;
          const entity = ref.entity;
          const refId = ref.refId;
          if (!result[bank]) {
            result[bank] = new Set();
          }
        if (this.productFilterSelected.some(filter => filter.productCode === product.product)) {
          if (filterAll) {
            // For 'all', count all refIdDetails for the bank (not unique entities)
            result[bank].add(refId); // Add a unique value for each occurrence
          } else if (filterEntity === entity) {
            result[bank].add(refId);
          }
        }
        });
          }
      });
    }
    const bankCounts = Object.keys(result).map(bank => ({
      bankAbbvName: bank,
      count: result[bank].size
    }));
    return bankCounts;
  }
  updateBankEntityCounts() {
    if (this.tableData && this.tableData.outstandingDetails && this.filterEntity) {
      this.bankEntityCounts = this.getTransactionCountByBankForEntityProduct(this.tableData.outstandingDetails, this.filterEntity
        , this.productFilterSelected);
    } else {
      this.bankEntityCounts = [];

    }
  }
}

