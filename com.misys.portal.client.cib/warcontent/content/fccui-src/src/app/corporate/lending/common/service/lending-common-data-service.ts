import { EventEmitterService } from './../../../../common/services/event-emitter-service';
import { LocationStrategy } from '@angular/common';
import { HttpClient, HttpHeaders, HttpParams, HttpUrlEncodingCodec } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Router } from '@angular/router';
import { TranslateService } from '@ngx-translate/core';
import { Observable, Subject, BehaviorSubject, forkJoin, of } from 'rxjs';

import { FccGlobalConstantService } from '../../../../common/core/fcc-global-constant.service';
import { FccGlobalConstant } from '../../../../common/core/fcc-global-constants';
import { ListDefService } from '../../../../common/services/listdef.service';
import { CommonService } from './../../../../common/services/common.service';
import { ConfirmationDialogComponent } from '../../../../../app/corporate/trade/lc/initiation/component/confirmation-dialog/confirmation-dialog.component';
import { DialogService } from 'primeng/dynamicdialog';
import { FormGroup, Validators } from '@angular/forms';
import { LeftSectionService } from '../../../../../app/corporate/common/services/leftSection.service';
import { CodeData } from '../../../../../app/common/model/codeData';
import { UtilityService } from '../../../../../app/corporate/trade/lc/initiation/services/utility.service';
import { map, tap } from 'rxjs/operators';
import { ReauthService } from '../../../../common/services/reauth.service';

@Injectable({
  providedIn: 'root'
})
export class LendingCommonDataService {

  contentType = 'Content-Type';
  cacheRequest = 'cache-request';
  increaseAmtrrorsCheck: boolean;
  allowedPaymentForReschedule: string[] = ["FLEX"];
  paymentAmtrrorsCheck: boolean;
  isChangeIncreaseDate: boolean;
  isChangeQuickRepriceDate: boolean;
  isChangePaymentDate: boolean;
  codeData = new CodeData();
  repaymentTypeCode = new Subject<string>();
  remittanceInstForRepayment: string;
  remittanceInst: string;
  pricingOptionRestrictionEnable: boolean;
  pricingOptionRestrictionList = new Map();
  selectedRowForRollover = [];
  remittanceInstForQLR: string;
  remittanceInstForIncrease: string;
  facilityMaturityDate = new BehaviorSubject<string>(null);

  constructor(protected http: HttpClient,
              public fccGlobalConstantService: FccGlobalConstantService,
              public translate: TranslateService,
              public locationStrategy: LocationStrategy,
              protected router: Router,
              protected listService: ListDefService,
              protected commonService: CommonService,
              protected eventEmitterService: EventEmitterService,
              protected translateService: TranslateService,
              protected dialogService: DialogService,
              protected reauthService: ReauthService,
              protected utilityService: UtilityService,
              protected leftSectionService: LeftSectionService) { }

  public getBorrowerDeals() {
    const obj = {};
    const headers = new HttpHeaders(obj);
    obj[this.contentType] = FccGlobalConstant.APP_JSON;
    const completePath = this.fccGlobalConstantService.getAllDeals;
    return this.http
      .get<any>(
        completePath, { headers });
  }

  getAllDeals(custReferences) {
    const obj = {};
    obj[this.contentType] = FccGlobalConstant.APP_JSON;
    obj['cache-request'] = 'true';
    const headers = new HttpHeaders(obj);
    const params = new HttpParams({
          fromObject: {
            custReferences
          } });
    return this.http.get<any>(this.fccGlobalConstantService.getAllDeals, { headers , params, observe: 'response' });
  }

  getAllFacilities(dealIds, custReferences) {
    const obj = {};
    obj[this.contentType] = FccGlobalConstant.APP_JSON;
    obj['cache-request'] = 'true';
    const headers = new HttpHeaders(obj);
    const params = new HttpParams({
          fromObject: {
            dealIds,
            custReferences,
            source: ''
          } });
    return this.http.get<any>(this.fccGlobalConstantService.getAllFacilities, { headers , params, observe: 'response' });
  }

  getFacilityDetails(facilityId, custReferences) {
    const obj = {};
    obj[this.contentType] = FccGlobalConstant.APP_JSON;
    obj['cache-request'] = 'true';
    const headers = new HttpHeaders(obj);
    const params = new HttpParams({
      fromObject: {
        custReferences
      } });
    return this.http.get<any>(this.fccGlobalConstantService.getFacilityDetails(encodeURIComponent(facilityId)), 
      { headers , params, observe: 'response' });
  }

  getDealDetails(dealId): Observable<any> {
    const obj = {};
    obj[this.contentType] = FccGlobalConstant.APP_JSON;
    obj['cache-request'] = 'true';
    const headers = new HttpHeaders(obj);
    return this.http.get<any>(this.fccGlobalConstantService.getDealDetails(encodeURIComponent(dealId)), { headers, observe: 'response' });
  }

  getLegalTextData(tnxId, productCode, facilityType, transactionType) {
    const obj = {};
    obj[this.contentType] = FccGlobalConstant.APP_JSON;
    obj['cache-request'] = 'true';
    const headers = new HttpHeaders(obj);
    const params = new HttpParams({
      fromObject: {
        tnxId,
        productCode,
        facilityType,
        transactionType,
      }
    });
    return this.http.get<any>(this.fccGlobalConstantService.getLegalTextDetails, { headers , params, observe: 'response' });
  }
  convertAccordionDataToTable(fileUploadControl) {
    switch (fileUploadControl[`key`]) {
      case 'feeCycleTable':
      return this.convertLoanAccordionDataToTable(fileUploadControl);
      default:
      return this.convertBKOldLoanAccordionDataToTable(fileUploadControl);
    }

  }

  convertLoanAccordionDataToTable(fileUploadControl) {
    let controledData = fileUploadControl.params.selectedRow;
    let returnData = [];
    const columnData = this.commonService.getQueryParametersFromKey(FccGlobalConstant.MODE) === 'view' ?
      this.getColumnfeeCycleTableView() : this.getColumnfeeCycleTable();
    if (controledData && (Object.keys(controledData).length > 0 || controledData.length > 0)) {
      controledData = controledData.map(e => {
        if (e[`prod_stat_code`]) {
          e[`prod_stat_code`] =
            e[`prod_stat_code`].length > 2
              ? e[`prod_stat_code`]
              : this.translate.instant(`N005_${e[`prod_stat_code`]}`);
        }
        return e;
      });
      returnData = [...returnData, ...controledData];
    }
    return { column: columnData, data: returnData };

  }

  convertBKOldLoanAccordionDataToTable( fileUploadControl) {
    const controledData = fileUploadControl.params.options;
    let tmpData = {};
    let returnData = [];
    const columnData = this.getColumns();
    if (Object.keys(controledData).length > 0 || controledData.length > 0) {
      controledData.forEach(element => {
      tmpData = { ...tmpData, facility: element.header.split('|')[1].trimStart() };
      element.data.forEach(opt => {
        opt.options.forEach(el => {
          tmpData = { ...tmpData,
            pricingOption: el.header.split('|')[0].trim(),
            alias : el.header.split('|')[1].trim(),
            ccy: el.description.split(' ')[0].trim(),
            currentOutStandingAmount : el.description.split(' ')[1].trim()
          };
          el.data.forEach(e => {
            columnData.forEach(col => {
              if (col.header === e.label){
                tmpData = { ...tmpData, [col.field]: e.value };
              }
            });
          });
        });
        returnData = [...returnData, tmpData];
      });
    });
  }
    return { column: columnData, data: returnData };
  }
  getColumnfeeCycleTableView() {
    return [
      {
        field: 'ref_id',
        header: `${this.translate.instant('ref_id')}`,
        width: '20%',
      },
      {
        field: 'fee_description',
        header: `${this.translate.instant('FEE')}`,
        width: '18%',
      },
      {
        field: 'cycle_start_date',
        header: `${this.translate.instant('startDate')}`,
        width: '12%',
      },
      {
        field: 'cycle_end_date',
        header: `${this.translate.instant('endDate')}`,
        width: '12%',
      },
      {
        field: 'cycle_due_date',
        header: `${this.translate.instant('DUE_DATE')}`,
        width: '12%',
      },
      {
        field: 'ft_cur_code',
        header: `${this.translate.instant('CURCODE')}`,
        width: '10%'
      },
      {
        field: 'fee_amt',
        header: `${this.translate.instant('FEE_AMOUNT')}`,
        width: '16%',
        align: 'right'
      },
      {
        field: 'cycle_paid_amt',
        header: `${this.translate.instant('FEE__PAID_TO_DATE_AMOUNT')}`,
        width: '12%',
        align: 'right'
      },
      {
        field: 'cycle_due_amt',
        header: `${this.translate.instant('FEE_AMOUNT_DUE')}`,
        width: '12%',
        align: 'right'
      },
      {
        field: 'ft_amt',
        header: `${this.translate.instant('FEE_AMOUNT_TO_PAY')}`,
        width: '12%',
        align: 'right'
      },
      {
        field: 'prod_stat_code',
        header: `${this.translate.instant('STATUS')}`,
        width: '14%',
      }
    ];
  }
  getColumnfeeCycleTable() {
    return [
      {
        field: 'feeDesc',
        header: `${this.translate.instant('FEE')}`,
        width: '16%',
      },
      {
        field: 'start_date',
        header: `${this.translate.instant('startDate')}`,
        width: '14%',
      },
      {
        field: 'end_date',
        header: `${this.translate.instant('endDate')}`,
        width: '14%',
      },
      {
        field: 'due_date',
        header: `${this.translate.instant('DUE_DATE')}`,
        width: '14%',
      },
      {
        field: 'ft_cur_code',
        header: `${this.translate.instant('CURCODE')}`,
        width: '11%'
      },
      {
        field: 'fee_amt',
        header: `${this.translate.instant('FEE_AMOUNT')}`,
        width: '16%',
        align: 'right'
      },
      {
        field: 'paid_to_date_amount',
        header: `${this.translate.instant('FEE__PAID_TO_DATE_AMOUNT')}`,
        width: '14%',
        align: 'right'
      },
      {
        field: 'amount_due',
        header: `${this.translate.instant('FEE_AMOUNT_DUE')}`,
        width: '20%',
        align: 'right'
      },
      {
        field: 'amt_to_pay',
        header: `${this.translate.instant('FEE_AMOUNT_TO_PAY')}`,
        width: '20%',
        align: 'right'
      }
    ];
  }
  getColumns() {
    return [
      {
        field: 'alias',
        header: `${this.translate.instant('alias')}`,
        width: '22%',
      },
      {
        field: 'channelReference',
        header: `${this.translate.instant('channelReference')}`,
        width: '26%',
      },
      {
        field: 'facility',
        header: `${this.translate.instant('facility')}`,
        width: '24%',
        direction: 'right',
      },
      {
        field: 'effectiveDate',
        header: `${this.translate.instant('effectiveDate')}`,
        width: '20%',
      },
      {
        field: 'rolloverDate',
        header: `${this.translate.instant('repricing_date')}`,
        width: '18%',
      },
      {
        field: 'pricingOption',
        header: `${this.translate.instant('pricingOption')}`,
        width: '20%',
      },
      {
        field: 'ccy',
        header: `${this.translate.instant('CURCODE')}`,
        width: '12%',
      },
      {
        field: 'currentOutStandingAmount',
        header: `${this.translate.instant('currentOutStandingAmount')}`,
        width: '25%',
        align: 'right'
      }
    ];
  }

  setPDFTableData(fieldName, sectionForm) {
    let shallowParams = {};
    if ((fieldName === 'bulkLoansList')) {
      sectionForm[FccGlobalConstant.CONTROLS][fieldName][`params`][`pdfTableSize`] = FccGlobalConstant.LENGTH_7;
      sectionForm[FccGlobalConstant.CONTROLS][fieldName][`params`][`pdfTableHeaderSize`] = FccGlobalConstant.LENGTH_7;
      shallowParams = this.convertBKOldLoanAccordionDataToTable(sectionForm[FccGlobalConstant.CONTROLS][fieldName]);
    }
    if (fieldName === 'feeCycleTable') {
      shallowParams = this.convertLoanAccordionDataToTable(sectionForm[FccGlobalConstant.CONTROLS][fieldName]);
    }
    return { column: shallowParams[`column`], data: shallowParams[`data`] };
  }

  getInterestDetails(boRefID: string, ccy: string): Observable<any> {
    const filterValues = {};
    const boRefIdKey = 'borefid';
    filterValues[boRefIdKey] = boRefID;
    const loanCCYKey = 'loan_ccy';
    filterValues[loanCCYKey] = ccy;
    const listdefXml = 'loan/listdef/customer/LN/inquiryLNRolloverFormInterestDetails';
    const subject = new Subject<string>();
    this.listService.getTableData(listdefXml, JSON.stringify(filterValues), JSON.stringify({}))
      .subscribe(result => {
        if (result && result.rowDetails) {
          subject.next(result.rowDetails);
        }
      });
    return subject.asObservable();
  }
  
  getLoanCutoff( productCode: string, effectiveDate? :string, subProductCode? :string, tnxType?: string){
   const headers = new HttpHeaders({ 'Content-Type': FccGlobalConstant.APP_JSON });
   const reqURl = `${this.fccGlobalConstantService.loanCutOff}`;
   const cutOffPayload = {
     effectiveDate,
     productCode,
     subProductCode,
     tnxType
    };
    return this.http.post<any>(reqURl, cutOffPayload, { headers } );
  }

  checkLoanCutOff(productCode,subProductCode,tnxTypeCode){
    if(!this.commonService.isloanCutOffCall){
    this.getLoanCutoff(productCode,"",subProductCode,tnxTypeCode).subscribe(data => {
      if (data && data.time){
        this.commonService.loanCutOffTime = data.time;
        this.commonService.isLoanCuttOffPresent = true; 
        this.eventEmitterService.loanCutOffEvent(true);
      } else{
        this.commonService.isLoanCuttOffPresent = false;
        this.eventEmitterService.loanCutOffEvent(false);
        }
      });
      this.commonService.isloanCutOffCall = true;
  }
}

  // method to get loan repayment type for a given loan alias
  getRepaymentTypeCode(loanAlias): Promise<any> {
    return new Promise((resolve, reject) => {
      this.getRepaymentScheduleData(loanAlias)
        .subscribe(result => {
          const dataValue = result.rowDetails;
          if (result && dataValue && dataValue.length > 0) {
            const tmpdata = result.rowDetails.map((ele) => ele.index);
            tmpdata.map((el, index) => {
              el.map(e => {
                if (index === 0) {
                  if (e.name === FccGlobalConstant.REPAYTYPECODE) {
                    resolve(e.value);
                  }
                }
              });
            });
          } else {
            resolve('');
          }
        }, error => {
          reject(error);
        });
    });
  }

  getPricingOptionRestriction(bankAvName:string, subproductCode: string, fromApproveFlow: boolean){
    const corporateId = this.commonService.corporateDetails.id;
    const subject = new BehaviorSubject<boolean>(undefined);
    this.commonService.getParameterConfiguredValues(bankAvName, FccGlobalConstant.PARAM_P897,
      FccGlobalConstant.PRODUCT_LN, subproductCode, corporateId).subscribe(data => {
      if(data){
        if (data?.paramDataList?.length > 0) {
        if(fromApproveFlow){
          subject.next(data.paramDataList);
        }
        data.paramDataList.forEach(parameter => {
          if(parameter?.data_1 === "Y"){
            this.pricingOptionRestrictionEnable = true;
            this.pricingOptionRestrictionList.set(parameter?.key_4, { "pricingoption":parameter.data_2, "type":parameter.data_3 });
          }
        });   
        if(this.pricingOptionRestrictionEnable && !fromApproveFlow) {
          subject.next(true);
        }
      } else {
        subject.next(data);
      }
    }
    });
    return subject.asObservable();
  }

  getDuplicateTnxforPricingOption(pricingOption, dealId, facilityId){
    const filterValues = {};
    filterValues['bo_facility_id'] = facilityId;
    filterValues['bo_deal_id'] = dealId;
    filterValues['pricing_option'] = pricingOption;
    const listdefXml = 'loan/listdef/customer/LN/checkDuplicateLoan';
    const subject = new Subject<string>();
    this.listService.getTableData(listdefXml, JSON.stringify(filterValues), JSON.stringify({}))
      .subscribe(result => {
        if (result && result.rowDetails) {
          subject.next(result.rowDetails);
          subject.complete();
        }
      });
    return subject.asObservable();
  }


  public getRepaymentScheduleData(loanAlias) : Observable<any>{
    const obj = {};
    const xml = 'loan/listdef/customer/LN/inquiryLNRepaymentCycleInfo';
    const filterParam = JSON.stringify({ "borefid":loanAlias });
    obj[this.contentType] = FccGlobalConstant.APP_JSON;
    const headers = new HttpHeaders(obj);
    const params = new HttpParams({
      fromObject: {
        Name: xml,
        FilterValues: filterParam
      },
      encoder: new CustomUrlEncoder()
    });
    return this.http.get<any>(this.fccGlobalConstantService.tableDataListdef, { headers, params });
  }
  
  public getMultipleApproveAllowedList(multiTransactionSubmissionPayload: any): Observable<any> {
    const pricingOptionRestrictionList = new Map();
    const pOList: string[] = [];
    const restrictedPOList: string[] = [];
    const subject = new BehaviorSubject<any>(null);
    if (!this.commonService.isObjectEmpty(multiTransactionSubmissionPayload)) {
      this.getPricingOptionRestriction(multiTransactionSubmissionPayload[0]?.bankShortName, 
        FccGlobalConstant.SUB_PRODUCT_LNDR, true).subscribe((data: any) => {
        if (data) {
          this.populatePricingOptionRestrictionList(data, pricingOptionRestrictionList, restrictedPOList);
          this.getDuplicatePricingOptionList(multiTransactionSubmissionPayload, restrictedPOList, pOList, 
            pricingOptionRestrictionList, subject);
        }
      });
    } else {
      subject.complete();
    }
    return subject.asObservable();
  }

  private getDuplicatePricingOptionList(multiTransactionSubmissionPayload: any, restrictedPOList: any,
     pOList: any, pricingOptionRestrictionList: any, subject: BehaviorSubject<any>){
    this.getDuplicateMultiTxnForPricingOption(multiTransactionSubmissionPayload, restrictedPOList, pOList).subscribe(() => {
      if (pOList) {
        this.processPayloads(multiTransactionSubmissionPayload, pricingOptionRestrictionList,subject, pOList);
      } else {
        subject.complete();
      }
     });
  }

  private getDuplicateMultiTxnForPricingOption(multiTransactionSubmissionPayload: any[], restrictedPOList: any[], pOList: string[]) {
    const filteredPayloads = multiTransactionSubmissionPayload.filter(payload =>
      restrictedPOList.includes(payload?.pricingOption)
    );
    if (filteredPayloads.length === 0) {
      return of(null);
    }    
    const observables = filteredPayloads.map(payload =>
      this.getDuplicateTnxforPricingOption(payload?.pricingOption, payload?.dealId, payload?.facilityId).pipe(
        tap((data: any) => {
          if (data && data.length > 0) {
            pOList.push(payload?.pricingOption);
          }
        })
      )
    );    
    return forkJoin(observables).pipe(
      map(() => pOList)
    );
   }

  private populatePricingOptionRestrictionList(data: any, pricingOptionRestrictionList: Map<string, any>, restrictedPOList: any) {
    if (data && Array.isArray(data) && data.length > 0) {
      data?.forEach(parameter => {
        if (parameter.data_1 === "Y") {
          restrictedPOList.push(parameter.data_2);
          pricingOptionRestrictionList.set(parameter.key_4, {
            "pricingoption": parameter.data_2,
            "type": parameter.data_3
          });
        }
      });
    }
  }

  private processPayloads(multiTransactionSubmissionPayload: any[], pricingOptionRestrictionList: Map<string, any>,
    subject: BehaviorSubject<any>, pOList: any
  ) {
    const allowedTransactionList = [];
    const restrictedTransactionList = [];
    const restrictedRefPricingOpt = [];
    let borrowerValue;
    multiTransactionSubmissionPayload.forEach(payload => {
      borrowerValue = pricingOptionRestrictionList.get(payload.borrower) || pricingOptionRestrictionList.get('**');
      if (borrowerValue) {
        const restrictPricing = (borrowerValue.pricingoption === payload?.pricingOption || borrowerValue.pricingoption === "**") 
        && pOList.includes(payload?.pricingOption);
        if (restrictPricing) {
          restrictedTransactionList.push(payload);
          restrictedRefPricingOpt.push(`${payload?.id} - ${payload?.pricingOption}`);
        } else {
          allowedTransactionList.push(payload);
        }
      }
    });
    this.handleRestrictedTransactions(multiTransactionSubmissionPayload, restrictedTransactionList, allowedTransactionList,
      restrictedRefPricingOpt, borrowerValue, subject);
  }

  private handleRestrictedTransactions(multiTransactionSubmissionPayload: any, restrictedTransactionList: any[],
    allowedTransactionList: any[], restrictedRefPricingOpt: string[], borrowerValue: any,
    subject: BehaviorSubject<any>) {
    const requestObj = [];
    if (restrictedTransactionList.length > 0) {
      const messageType = borrowerValue?.type?.toLowerCase();
      const restrictedPricingOption = restrictedTransactionList?.[0]?.pricingOption;
      if (messageType === 'error') {
        this.handleErrorMessageType(allowedTransactionList, restrictedTransactionList,
          requestObj, restrictedRefPricingOpt, subject, restrictedPricingOption);
      } else if (messageType === 'warning') {
        this.handleWarningMessageType(multiTransactionSubmissionPayload, requestObj,
          restrictedRefPricingOpt, subject, restrictedPricingOption);
      }
    } else {
      requestObj.push(multiTransactionSubmissionPayload);
      subject.next(requestObj);
    }
  }

  private handleErrorMessageType(allowedTransactionList: any[], restrictedTransactionList: any[],
    requestObj: any[], restrictedRefPricingOpt: string[], subject: BehaviorSubject<any>,
    restrictedPricingOption: string) {
    
    let errorDialogRef;
    let locaKeyValue = '';
    this.commonService.setOpenDialog(1);
    if (allowedTransactionList.length > 0) {
      requestObj.push(allowedTransactionList);
      locaKeyValue = `${this.translateService.instant('pricingOptionErrorOnMultipleApprove',
        { transaction: restrictedRefPricingOpt.join('<br>'), restrictedPricingOption: restrictedPricingOption })}`;
        errorDialogRef = this.dialogService.open(ConfirmationDialogComponent, {
          header: `${this.translateService.instant('error')}`,
          width: '40em',
          styleClass: 'fileUploadClass',
          style: { direction: localStorage.getItem('langDir') },
          modal: true,
          closeOnEscape: true,
          data: {
            locaKey: locaKeyValue,
            showReturnButton: false,
            showCancelButton: false,
            showYesButton: true,
            showNoButton: true,
            showCloseButton: false
          },
          baseZIndex: 9999,
          autoZIndex: true
        });  
    } else {
      locaKeyValue = `${this.translateService.instant('pricingOptionErrorOnMultipleApproveWithNoAllowedTnx',
        { transaction: restrictedRefPricingOpt.join('<br>'), restrictedPricingOption: restrictedPricingOption })}`;
        errorDialogRef = this.dialogService.open(ConfirmationDialogComponent, {
          header: `${this.translateService.instant('error')}`,
          width: '40em',
          styleClass: 'fileUploadClass',
          style: { direction: localStorage.getItem('langDir') },
          modal: true,
          closeOnEscape: true,
          data: {
            locaKey: locaKeyValue,
            showCloseButton: true,
            showYesButton: false,
            showNoButton: false,
            isApproveFlow: true
          },
          baseZIndex: 9999,
          autoZIndex: true
        });
    }
    errorDialogRef.onClose.subscribe((result: any) => {
      if (result === 'yes') {
        this.commonService.setOpenDialog(1);
        this.commonService.responseMap.clear();
        this.commonService.responseMap.set(`${this.translateService.instant('pricingOptionErrorOnApproveMessage')}`, []);
        const responseDetailsArr: { refId: string, eventId: string }[] =
          this.commonService.responseMap.get(`${this.translateService.instant('pricingOptionErrorOnApproveMessage')}`);
        restrictedTransactionList.forEach(filterRes => {
          const responseObj: { refId: string, eventId: string } = {
            refId: filterRes.id,
            eventId: filterRes.eventId
          };
          responseDetailsArr.push(responseObj);
        });
        this.commonService.isResponse.next(true);
        errorDialogRef.destroy();
        subject.next(requestObj);
      } else if (result === 'no' || result === 'close') {
        this.commonService.isSubmitAllowed.next(true);
        this.commonService.isCommentSectionBtnEnabled.next(true);
        this.commonService.isApproveAllowed.next(true);
        this.commonService.setOpenDialog(0);
      }
    });
    errorDialogRef.onDestroy.subscribe(() => {
      this.handleDialogDestroy();
    });
  }

  private handleWarningMessageType(multiTransactionSubmissionPayload: any, requestObj: any[],
    restrictedRefPricingOpt: string[], subject: BehaviorSubject<any>, restrictedPricingOption: string) {
    requestObj.push(multiTransactionSubmissionPayload);
    this.commonService.setOpenDialog(1);
    const locaKeyValue = `${this.translateService.instant('pricingOptionWarningOnMultipleApprove',
      { transaction: restrictedRefPricingOpt.join('<br>'), restrictedPricingOption: restrictedPricingOption })}`;
    const errorDialogRef = this.dialogService.open(ConfirmationDialogComponent, {
      header: `${this.translateService.instant('warning')}`,
      width: '40em',
      styleClass: 'fileUploadClass',
      style: { direction: localStorage.getItem('langDir') },
      modal: true,
      closeOnEscape: true,
      data: {
        locaKey: locaKeyValue,
        showReturnButton: false,
        showCancelButton: false,
        showYesButton: true,
        showNoButton: true,
        showCloseButton: false
      },
      baseZIndex: 9999,
      autoZIndex: true
    });
    errorDialogRef.onClose.subscribe((result: any) => {
      if (result === 'yes') {
        errorDialogRef.destroy();
        subject.next(requestObj);
      } else if (result === 'no') {
        this.commonService.isSubmitAllowed.next(true);
        this.commonService.isCommentSectionBtnEnabled.next(true);
        this.commonService.isApproveAllowed.next(true);
        this.commonService.setOpenDialog(0);
      }
    });
    errorDialogRef.onDestroy.subscribe(() => {
      this.handleDialogDestroy();
    });
  }

  handlePricingOptionRestrictionForMultiselectApprove(requestData: any) {
    const subject = new BehaviorSubject<any>(null);
    const pricingOptionRestrictionList = new Map<string, any>();
    const restrictedPOList = [];
    this.getPricingOptionRestriction(requestData.issuerBankName, FccGlobalConstant.SUB_PRODUCT_LNDR, true)
      .subscribe((data: any) => {
        if (data){
            this.populatePricingOptionRestrictionList(data, pricingOptionRestrictionList, restrictedPOList);
            if (pricingOptionRestrictionList.size > 0) {
              this.processRequestData(requestData, pricingOptionRestrictionList, subject);
            } else {
              subject.next(requestData);
            }
          }
      });
    return subject.asObservable();
  }

  private processRequestData(requestData: any, pricingOptionRestrictionList: Map<string, any>,
    subject: BehaviorSubject<any>) {
    if (pricingOptionRestrictionList.size > 0) {
      const borrowerValue = pricingOptionRestrictionList.get(requestData.borrower) || pricingOptionRestrictionList.get('**');
      if (borrowerValue) {
        const restrictPricing = borrowerValue.pricingoption === requestData.pricingOption ||
          borrowerValue.pricingoption === "**";
        if (restrictPricing) {
          this.handleRestrictedPricing(requestData, borrowerValue, subject);
        } else {
          subject.next(requestData);
        }
      } else {
        subject.next(requestData);
		
		}
    }
  }

  private handleRestrictedPricing(requestData: any, borrowerValue: any, subject: BehaviorSubject<any>) {
    this.getDuplicateTnxforPricingOption(requestData.pricingOption, requestData.dealId, requestData.facilityId)
      .subscribe((data: any) => {
        if (data && data.length > 0) {
          const channelRef = data[0].index[0].value;
          this.showDialogBox(requestData, channelRef, subject, borrowerValue.type.toLowerCase());
        }
      });
  }

  private showDialogBox(requestData: any, channelRef: string, subject: BehaviorSubject<any>, validationType: string) {
    this.commonService.setOpenDialog(1);
    const validationDetails = this.getValidationDetails(validationType, channelRef, requestData?.pricingOption);
    const errorDialogRef = this.dialogService.open(ConfirmationDialogComponent, {
      header: `${this.translateService.instant(validationDetails?.['header'])}`,
      width: '40em',
      styleClass: 'fileUploadClass',
      style: { direction: localStorage.getItem('langDir') },
      modal: true,
      closeOnEscape: true,
      data: validationDetails?.['dialogData'],
      baseZIndex: 9999,
      autoZIndex: true
    });
    errorDialogRef.onClose.subscribe((result: any) => {
      this.handleDialogClose(result, requestData, subject);
    });
    errorDialogRef.onDestroy.subscribe(() => {
      this.handleDialogDestroy();
    });

    this.commonService.setOpenDialog(0);
  }

  private getValidationDetails(validationType: string, channelRef: string, restrictedPricingOption: string) {
    const validationDetails = {};
    if (validationType === 'error') {
      const locaKeyValue = this.translateService.instant('pricingOptionErrorOnApprove',
        { channelRef: channelRef, restrictedPricingOption: restrictedPricingOption });
      validationDetails['header'] = validationType,
        validationDetails['dialogData'] = {
          locaKey: locaKeyValue,
          showYesButton: false,
          showNoButton: false,
          showReturnButton: true,
          showCloseButton: true
        };
    } else {
      const locaKeyValue = this.translateService.instant('pricingOptionWarningOnApprove',
        { channelRef: channelRef, restrictedPricingOption: restrictedPricingOption });
      validationDetails['header'] = validationType,
        validationDetails['dialogData'] = {
          locaKey: locaKeyValue,
          showReturnButton: true,
          showYesButton: false,
          showNoButton: false,
          showCloseButton: true,
          showProceedButton: true
        };
    }
    return validationDetails;
  }

  private handleDialogClose(result: any, requestData: any, subject: BehaviorSubject<any>) {
    if (result === 'return') {
      const commentSectionElement = document.getElementById('comments') as HTMLInputElement;
      const commentSection = commentSectionElement.value;
      if (this.commonService.isnonEMptyString(commentSection)) {
        requestData['rejectComment'] = commentSection;
        requestData['action'] = FccGlobalConstant.RETURN;
        this.reauthService.reauthenticate(requestData, FccGlobalConstant.reAuthComponentKey);
      } else {
        document.getElementById('comments').focus();
        this.commonService.isCommentSectionBtnEnabled.next(true);
        this.commonService.isApproveAllowed.next(true);
      }
    } else if (result === 'proceed') {
      subject.next(requestData);
    } else {
      this.commonService.isCommentSectionBtnEnabled.next(true);
      this.commonService.isApproveAllowed.next(true);
    }
  }

  private handleDialogDestroy() {
    if (this.commonService.openDialogs === 0) {
      this.commonService.isSubmitAllowed.next(true);
      this.commonService.isCommentSectionBtnEnabled.next(true);
      this.commonService.isApproveAllowed.next(true);
    }
    this.commonService.setOpenDialog(0);
  }


  patchFieldValueAndParameters(field, value, params) {
    field.setValue(value);
    field.patchValue(value);
    field.updateValueAndValidity();
    this.patchFieldParameters(field, params);
  }

  setMandatoryField(form: FormGroup, fieldName: string, isMandatory: boolean) {
    const field = form.get(fieldName);
    if (isMandatory) {
      field.setValidators([Validators.required]);
    } else {
      field.clearValidators();
    }
    field.updateValueAndValidity();
  }

  setMandatoryFields(form, ids: string[], flag) {
    ids.forEach(id => this.setMandatoryField(form, id, flag));
  }

  removeValidators(form: FormGroup, fieldNames: string[]) {
    fieldNames.forEach(fieldName => {
      const field = form.get(fieldName);
      field.clearValidators();
      field.updateValueAndValidity();
    });
  }

  patchFieldParameters(field, params) {
    if (field == null || field === undefined) {
      return;
    }
    field.params = Object.assign(field.params, params);
    Object.keys(params).forEach(element => {
      if ('updateOptions' in field && element === 'options') {
        field.updateOptions();
      }
    });
  }
  updateLoanMaturityDate(form: FormGroup, element, maturityDateFieldName: string, 
    facilityMaturityDate: string, maturityDateMandatory: boolean) {
    const loanMaturityDateField = form.get(maturityDateFieldName);
    if (element && loanMaturityDateField && !loanMaturityDateField.value) {
      loanMaturityDateField.disable();
    }
    if (element.maturityDateMandatory === 'Y') {
      loanMaturityDateField.enable();
      this.setMandatoryField(form, maturityDateFieldName, true);
      if (!loanMaturityDateField.value && facilityMaturityDate) {
        const facilityMaturityDateValue = this.utilityService.transformddMMyyyytoDate(facilityMaturityDate);
        this.patchFieldValueAndParameters(loanMaturityDateField, facilityMaturityDateValue, {});
      }
      loanMaturityDateField.setValidators([Validators.required]);
      loanMaturityDateField.updateValueAndValidity();
    } else if (element.maturityDateMandatory === 'N') {
      if (!loanMaturityDateField.hasError('loanMatDateGreaterThanFacMatDateError') &&
       !loanMaturityDateField.hasError('loanMatDateLessThanLoanEffDateError') &&
       !loanMaturityDateField.hasError('loanMatDateGreaterThanLoanRepDateError')) {
        loanMaturityDateField.enable();
        this.setMandatoryField(form, maturityDateFieldName, false);
        this.removeValidators(form, [maturityDateFieldName]);
        loanMaturityDateField.setErrors(null);
      }
    }
  }

  updateMatchFunding(form: FormGroup, element, matchFundingFieldName: string) {
    const matchFundingField = form.get(matchFundingFieldName);
    if (matchFundingField) {
      const matchFundedValue = element.matchFundedIndicator === 'Y' ? 'Y' : 'N';
      this.patchFieldValueAndParameters(matchFundingField, matchFundedValue, {});
    }
  }

  populateRepricingFrequency(form: FormGroup, facilityDetails, pricingOptionsFieldName: string, 
    repricingFrequencyFieldName: string, repricingDateFieldName: string, repricingFreqCodeData: any, 
    codeData: any, commonService: any) {
    if (facilityDetails && facilityDetails.pricingOptions) {
      const selectedPricingOption = facilityDetails.pricingOptions.find(
        option => option.id === form.get(pricingOptionsFieldName).value
      );
      if (selectedPricingOption) {
        this.processRepricingFrequency(form, selectedPricingOption, repricingFrequencyFieldName, 
          repricingDateFieldName, repricingFreqCodeData, codeData, commonService);
      }
    }
  }

  processRepricingFrequency(form: FormGroup, element, repricingFrequencyFieldName: string, 
    repricingDateFieldName: string, repricingFreqCodeData: any, codeData: any, commonService: any) {
    const repricingFrequency = [];
    if (element.repricingFrequencies.length === 0) {
      const mandatoryFields = [repricingFrequencyFieldName, repricingDateFieldName];
      this.setMandatoryFields(form, mandatoryFields, false);
      this.patchFieldValueAndParameters(form.get(repricingDateFieldName), null, {});
      this.patchFieldValueAndParameters(form.get(repricingFrequencyFieldName), null, {});
      this.patchFieldParameters(form.get(repricingFrequencyFieldName), { options: [] });
      form.get(repricingDateFieldName).disable();
      form.get(repricingFrequencyFieldName).disable();
    } else {
      this.fetchRepricingFrequencyCodes(form, element, repricingFrequencyFieldName, repricingDateFieldName, 
        repricingFrequency, repricingFreqCodeData, codeData, commonService);
    }
  }

  fetchRepricingFrequencyCodes(form: FormGroup, element, repricingFrequencyFieldName: string, 
    repricingDateFieldName: string, repricingFrequency: any[], repricingFreqCodeData: any, codeData: any, commonService: any) {
    if (repricingFreqCodeData) {
      this.codeDataProcessor(form, element, repricingFrequencyFieldName, repricingDateFieldName, 
        repricingFrequency, repricingFreqCodeData, codeData);
    } else {
      codeData.codeId = FccGlobalConstant.CODEDATA_REPRICING_FREQUENCY_CODES_C031;
      codeData.language = localStorage.getItem(FccGlobalConstant.LANGUAGE) || '';
      commonService.getCodeDataDetails(codeData).subscribe(response => {
        repricingFreqCodeData = response.body.items;
        this.codeDataProcessor(form, element, repricingFrequencyFieldName, repricingDateFieldName, 
          repricingFrequency, repricingFreqCodeData, codeData);
      });
    }
  }

  codeDataProcessor(form: FormGroup, element, repricingFrequencyFieldName: string, 
    repricingDateFieldName: string, repricingFrequency: any[], repricingFreqCodeData: any, codeData: any) {
    const dataFor = repricingFreqCodeData;
    if (element && element.repricingFrequencies && dataFor) {
      element.repricingFrequencies.forEach(ele => {
        dataFor.forEach(responseValue => {
          if (responseValue.shortDesc === ele.name && responseValue.language === codeData.language) {
            repricingFrequency.push({ label: ele.desc, value: ele.id });
          }
        });
      });
    }
    this.patchFieldParameters(form.get(repricingFrequencyFieldName), { options: repricingFrequency });
    if (element.repricingFrequencies.length === 1 && repricingFrequency.length === 1) {
      form.get(repricingFrequencyFieldName).setValue(repricingFrequency[0].value);
      form.get(repricingFrequencyFieldName).disable();
    } else {
      form.get(repricingFrequencyFieldName).enable();
      form.updateValueAndValidity();
    }
  }
  getRepricingFrequencyCodeData(): Observable<any> {
    this.codeData.codeId = FccGlobalConstant.CODEDATA_REPRICING_FREQUENCY_CODES_C031;
    this.codeData.language = localStorage.getItem(FccGlobalConstant.LANGUAGE) !== null ?
      localStorage.getItem(FccGlobalConstant.LANGUAGE) : '';
    return this.commonService.getCodeDataDetails(this.codeData);
  }

  putfacilityMaturityDate(value) {
    this.facilityMaturityDate = value;
  }

  getfacilityMaturityDate() {
    return this.facilityMaturityDate.asObservable();
  }

}

class CustomUrlEncoder implements HttpUrlEncodingCodec { // eslint-disable-line max-classes-per-file
  encodeKey(key: string): string {
    return encodeURIComponent(key);
  }
  encodeValue(value: string): string {
    return encodeURIComponent(value);
  }
  decodeKey(key: string): string {
    return decodeURIComponent(key);
  }
  decodeValue(value: string): string {
    return decodeURIComponent(value);
  }
}
