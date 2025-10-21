import { Injectable } from '@angular/core';
import { MatDialog } from '@angular/material/dialog';
import { Router } from '@angular/router';
import { TranslateService } from '@ngx-translate/core';
import { CommonService, FccConstants, FccGlobalConstant, FormService, ListDefService, ResolverService } from 'fccui';
import { DialogService } from 'primeng';
import { ClientSessionWarningDialogComponent } from '../component/client-session-warning-dialog/client-session-warning-dialog.component';
import { ClientReAuthComponent } from '../component/client-re-auth/client-re-auth.component';
import { ViewChequestatusComponent } from 'fccui/src/app/common/components/view-chequestatus/view-chequestatus.component';
import { ClientViewChequeStatusComponent } from 'src/app/client-view-cheque-status/client-view-cheque-status.component';

@Injectable({
  providedIn: 'root'
})
export class ClientResolverService extends ResolverService {

  constructor(
    protected dialogService: DialogService, 
    protected commonService: CommonService,
    protected translateService: TranslateService,
    protected formService: FormService, 
    protected listDefService: ListDefService,
    protected router: Router, 
    protected dialog: MatDialog,) {
    super(
      dialogService, commonService, translateService, formService, listDefService, router, dialog
    )
  }


   openSessionDialog(flag) {
      if (flag) {
        this.dialogService.open(ClientSessionWarningDialogComponent, {
          header: `${this.translateService.instant('warning')}`,
          contentStyle: {
            overflow: 'auto',
            backgroundColor: '#fff'
          },
          styleClass: 'sessionClass',
          showHeader: true,
          baseZIndex: 9999,
          autoZIndex: true,
          dismissableMask: true,
          closeOnEscape: true
        });
      }
    }

    openReauthDialog(flag) {
      const dir = localStorage.getItem('langDir');
      if (flag) {
        this.dialogService.open(ClientReAuthComponent, {
          header: `${this.translateService.instant(this.CONFIRMATION)}`,
          contentStyle: {
            overflow: 'auto',
            backgroundColor: '#fff',
            width: '37em'
          },
          styleClass: 'reauthClass',
          style: {direction: dir},
          showHeader: true,
          baseZIndex: 9999,
          autoZIndex: true,
          dismissableMask: false,
          closeOnEscape: true
        });
      }
    }

    handleViewStatuspopup() {
    const headerField = `${this.translateService.instant(FccConstants.VIEW_CHECK_STATUS)}`;
    const filterParams = '';
    this.listDefService.getMetaData(FccConstants.VIEW_CHEQUE_STATUS_LISTDEF, FccGlobalConstant.PRODUCT_SE, filterParams)
      .subscribe(response => {
        this.displayableJsonValue = undefined;
        this.metadata = response;
        this.displayableJsonValue = this.formService.getFields(this.metadata, FccGlobalConstant.PRODUCT_SE);
        const dialogRef = this.dialogService.open(ClientViewChequeStatusComponent, {
          data: this.displayableJsonValue,
          header: headerField,
          width: '65em',
          contentStyle: {
            height: '29em',
            overflow: 'auto'
          },
          styleClass: 'filterButton searchLayoutClass',
          style: { direction: this.dir },
          showHeader: true,
          baseZIndex: 9999,
          autoZIndex: true,
          dismissableMask: false,
          closeOnEscape: true
        });
        dialogRef.onClose.subscribe((result: any) => {
          const controls = Object(result.controls);
          const map = Object.keys(controls).map(key => ({ type: key, value: controls[key] }));
          let index: any;
          const viewDetails: any[] = [];
          const viewEntries: any = {};
          this.inputParams = {};
          for (index = 0; index < map.length; index++) {
            if (this.commonService.isnonEMptyString(map[index].value.value) || this.chequeSpacer(map[index])) {
              if (map[index].value.value instanceof Object) {
                this.inputParams[map[index].type] = map[index].value.value.accountNo;
                viewEntries[FccGlobalConstant.KEY] = map[index].type;
                viewEntries[FccGlobalConstant.VALUE] = map[index].value.value.accountNo;
              } else {
                if (map[index].type === 'chequeno') {
                  viewEntries[FccGlobalConstant.KEY] = map[index].type;
                  switch (map[index].value.value) {
                    case '01':
                      viewEntries[FccGlobalConstant.VALUE] = 'Single';
                      break;
                      case '02':
                        viewEntries[FccGlobalConstant.VALUE] = 'Range';
                        break;
                        case '03':
                        viewEntries[FccGlobalConstant.VALUE] = 'Multiple';
                        break;
                    default:
                      viewEntries[FccGlobalConstant.VALUE] = map[index].value.value;
                      break;
                  }
                 } else {
                this.inputParams[map[index].type] = map[index].value.value;
                viewEntries[FccGlobalConstant.KEY] = map[index].type;
                viewEntries[FccGlobalConstant.VALUE] = map[index].value.value;
                  }
              }
              viewDetails.push({ ...viewEntries });
            }
          }
          this.commonService.isSpacerRequired = false;
          const filterParamValues = this.prepareFilterParamss();
          const formValues = {};
          formValues[FccConstants.VIEW_DETAILS] = viewDetails;
          formValues[FccConstants.FILTER_PARAM_VALUES] = filterParamValues;
          this.commonService.chequeViewDetailsLoad(formValues);
          localStorage.setItem('viewStatusData', JSON.stringify(formValues));
          this.router.navigateByUrl('/dummy', { skipLocationChange: true }).then(() => {
            this.router.navigate(['/statusListing']);
          });
        });
      });
  }

   prepareFilterParamss() {
    const filterParams = {};
    if (this.commonService.isnonEMptyString(this.inputParams.account_no)) {
      filterParams[FccConstants.ACCOUNT_NO] = this.inputParams.account_no;
    }
    if (this.commonService.isnonEMptyString(this.inputParams.chequeno_from)) {
      filterParams[FccConstants.CHEQUE_NOFROM] = this.inputParams.chequeno_from;
    }
    if (this.commonService.isnonEMptyString(this.inputParams.chequeno_to)) {
      filterParams[FccConstants.CHEQUE_NOTO] = this.inputParams.chequeno_to;
    }
    if (this.commonService.isnonEMptyString(this.inputParams.cheque_no)) {
      filterParams[FccConstants.CHEQUE_NO] = this.inputParams.cheque_no;
    }
    if (this.commonService.isnonEMptyString(this.inputParams.cheque_numbers)) {
      const inputString = this.inputParams.cheque_numbers;
      const usingSplit = inputString.split(',');
      let stringValue = '';
      usingSplit.forEach(element => {
        const trimmedValue: string = element;
        stringValue = stringValue + trimmedValue.trim() + '|';
      });
      stringValue = stringValue.substring(0, stringValue.length - 1);
      filterParams[FccConstants.CHEQUE_NOMULTIPLE] = stringValue;
    }
    if (this.commonService.isnonEMptyString(this.inputParams.entity)) {
      filterParams[FccGlobalConstant.ENTITY] = this.inputParams.entity;
    }
    return filterParams;
  }
}
