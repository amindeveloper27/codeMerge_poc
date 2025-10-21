import { Injectable } from '@angular/core';
import { BeneConstants, FccGlobalConstant, ScreenMapping, TableService } from 'fccui';

@Injectable({
  providedIn: 'root'
})
export class ClientTableService extends TableService {
  MF = 'MF';
  ACCT_STMT_ADVICES_ACTIONS = [
    'ActStmtAction_DebitAdvice',
    'ActStmtAction_CreditAdvice',
    'ActStmtAction_SwiftConfirmation',
  ]
  ACCT_STMT_ADVICES_ACTIONS_MAPPING: { [key: string]: 'sw' | 'dr' | 'cr' } = {
    'ActStmtAction_DebitAdvice': 'dr',
    'ActStmtAction_CreditAdvice': 'cr',
    'ActStmtAction_SwiftConfirmation': 'sw',
  }
  ACCT_STMT_CUSTOM_ACTION = 'ActStmtAction';

  getProductCode(ref_id: string) {
    const extractedProductCode = ref_id.substring(FccGlobalConstant.LENGTH_0, FccGlobalConstant.LENGTH_2);
    return extractedProductCode === this.MF ? FccGlobalConstant.PRODUCT_FT : extractedProductCode;
  }

  onClickReturn(event, rowData) {
    this.router.navigate(['reviewScreen'], {
      queryParams: {
        tnxid: rowData.tnx_id, referenceid: rowData.ref_id,
        action: FccGlobalConstant.RETURN, mode: FccGlobalConstant.VIEW_MODE, tnxTypeCode: rowData.tnx_type_code,
        productCode: this.getProductCode(rowData.ref_id)/** MF customization */,
        subProductCode: rowData.sub_product_code, operation: FccGlobalConstant.LIST_INQUIRY
      }
    });
  }

  onClickApprove(event: any, rowData: any, option: any, widgetCode?: any) {
    const category = this.commonService.getQueryParametersFromKey(FccGlobalConstant.CATEGORY);
    rowData[FccGlobalConstant.CATEGORY] = category;
    const productCode = rowData.product_code ? rowData.product_code :
      this.commonService.getQueryParametersFromKey('productCode');
    const subProductCode = rowData.sub_product_code;
    if (!rowData?.ref_id) {
      rowData.ref_id = rowData['CrossReference@child_ref_id'];
    }
    const isCashProduct = this.commonService.checkCashProduct(productCode, subProductCode);
    if (this.commonService.isAngularProductUrl(productCode, subProductCode)) {
      if (this.commonService.isnonEMptyString(widgetCode) || this.optionsForApprove.indexOf(option) > -1) {
        this.router.navigate(['reviewScreen'], {
          queryParams: {
            tnxid: rowData.tnx_id, referenceid: rowData.ref_id,
            action: FccGlobalConstant.APPROVE, mode: FccGlobalConstant.VIEW_MODE,
            subTnxStatCode: this.getSubTnxStatCode(rowData.sub_tnx_stat_code, category),
            subTnxTypeCode: rowData.sub_tnx_type_code,
            tnxTypeCode: rowData.tnx_type_code.toLowerCase() === FccGlobalConstant.NEW.toLowerCase() ?
              FccGlobalConstant.N002_NEW : rowData.tnx_type_code,
            eventTnxStatCode: rowData.tnx_stat_code,
            productCode: this.getProductCode(rowData.ref_id)/** MF customization */,
            subProductCode: rowData.sub_product_code, operation: FccGlobalConstant.LIST_INQUIRY,
            option: this.getOption(rowData) ? FccGlobalConstant.ACTION_TERMINATE : '',
            category: isCashProduct ? FccGlobalConstant.CATEGORY_CASH : category
          }
        });
      } else if (option === FccGlobalConstant.BULK_TEMPLATE) {
        this.router.navigate(['adminReviewScreen'], {
          queryParams: {
            tnxid: rowData.tnx_id,
            action: FccGlobalConstant.APPROVE,
            mode: FccGlobalConstant.VIEW_MODE,
            tnxStatCode: rowData.tnx_stat_code,
            tnxTypeCode: rowData.tnx_type_code,
            productCode: productCode,
            operation: FccGlobalConstant.LIST_INQUIRY,
            option: FccGlobalConstant.BULK_TEMPLATE_MAINTAINANCE,
            category: category
          }
        });
      }
      else if (option === FccGlobalConstant.BENEFICIARY_MASTER_MAINTENANCE_MC) {
        this.router.navigate(['adminReviewScreen'], {
          queryParams: {
            tnxid: rowData.tnx_id,
            accountId: rowData.account_id,
            action: FccGlobalConstant.APPROVE,
            mode: FccGlobalConstant.VIEW_MODE,
            tnxStatCode: rowData.tnx_stat_code,
            tnxTypeCode: rowData.tnx_type_code,
            productCode: productCode,
            operation: FccGlobalConstant.LIST_INQUIRY,
            option: FccGlobalConstant.BENEFICIARY_MASTER_MAINTENANCE_MC,
            category: category,
            otherId: rowData['otherId'] == BeneConstants.PROD_DD ? FccGlobalConstant.N047_PICO : rowData['otherId']
          }

        });
      } else if (option === FccGlobalConstant.ENTITY_EXT_ACCOUNT_MAINTENANCE_MC) {
        this.router.navigate([FccGlobalConstant.ADMIN_REVIEW_SCREEN], {
          queryParams: {
            tnxid: rowData.tnx_id,
            accountId: rowData.account_id,
            referenceid: FccGlobalConstant.PRODUCT_EX,
            action: FccGlobalConstant.APPROVE,
            mode: FccGlobalConstant.VIEW_MODE,
            tnxStatCode: rowData.tnx_stat_code,
            tnxTypeCode: rowData.tnx_type_code,
            productCode: this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT),
            operation: FccGlobalConstant.LIST_INQUIRY,
            option: FccGlobalConstant.ENTITY_EXT_ACCOUNT_MAINTENANCE_MC,
            category: this.activatedRoute.snapshot.queryParams[FccGlobalConstant.CATEGORY]
          }
        });
      } else if (option === FccGlobalConstant.BENEFICIARY_FILE_UPLOAD_MC) {
        this.router.navigate(['adminReviewScreen'], {
          queryParams: {
            tnxid: rowData.tnx_id,
            accountId: rowData.feature_id,
            action: FccGlobalConstant.APPROVE,
            mode: FccGlobalConstant.VIEW_MODE,
            tnxStatCode: rowData.tnx_stat_code,
            tnxTypeCode: rowData.tnx_type_code,
            productCode: productCode,
            operation: FccGlobalConstant.LIST_INQUIRY,
            option: FccGlobalConstant.BENEFICIARY_FILE_UPLOAD_MC,
            category: category,
            otherId: rowData.other_id == BeneConstants.PROD_DD ? FccGlobalConstant.N047_PICO : rowData.other_id,
          }
        });
      } else if (option === FccGlobalConstant.MT940_FILE_UPLOAD_MC) {
        this.router.navigate(['adminReviewScreen'], {
          queryParams: {
            tnxid: rowData.tnx_id,
            accountId: rowData.statement_upload_id,
            action: FccGlobalConstant.APPROVE,
            mode: FccGlobalConstant.VIEW_MODE,
            tnxStatCode: rowData.tnx_stat_code,
            tnxTypeCode: rowData.tnx_type_code,
            productCode: productCode,
            operation: FccGlobalConstant.LIST_INQUIRY,
            option: FccGlobalConstant.MT940_FILE_UPLOAD_MC,
            category: category
          }
        });
      }
    } else {
      this.redirectToDojoScreenApproval(rowData, FccGlobalConstant.UNSIGNED);
    }
  }

  onClickDetail(event, rowData, queryParams) {
    if (!rowData?.ref_id) {
      rowData.ref_id = rowData['CrossReference@child_ref_id'];
    }
    const productCode = rowData.product_code;
    const subProductCode = rowData.sub_product_code;
    const referenceId = rowData.ref_id;
    const transactionId = rowData.tnx_id != undefined ? rowData.tnx_id : '';
    const subTnxTypeCodeValue = rowData.sub_tnx_type_code;
    const subTnxStatCodeValue = rowData.sub_tnx_stat_code;
    const tnxStatCode = rowData.tnx_stat_code ?? rowData['tnx@tnx_stat_code'];
    const customerReference = rowData['cust_ref_id'];
    const otherId = rowData['otherId'];
    const option = this.getOption(rowData) ? FccGlobalConstant.ACTION_TERMINATE :
      this.commonService.getQueryParametersFromKey(FccGlobalConstant.OPTION);
    const category = this.commonService.isnonEMptyString(
      this.commonService.getQueryParametersFromKey(FccGlobalConstant.CATEGORY)) ?
      this.commonService.getQueryParametersFromKey(FccGlobalConstant.CATEGORY) : null;
    this.commonService.getSwiftVersionValue();

    let isAngularProductURL = this.commonService.isAngularProductUrl(productCode, subProductCode);
    const isCashProduct = this.commonService.checkCashProduct(productCode, subProductCode);
    const data = {
      productCode: queryParams[FccGlobalConstant.PRODUCT],
      category: queryParams[FccGlobalConstant.CATEGORY],
      option: queryParams[FccGlobalConstant.OPTION],
      refId: queryParams[FccGlobalConstant.REFERENCE_ID]
    };
    if (this.commonService.getBulkCashStatus(data) && isAngularProductURL) {
      if (data.option) {
        this.router.navigate([FccGlobalConstant.REVIEW_SCREEN], {
          queryParams: {
            tnxid: rowData.tnx_id,
            referenceid: rowData.ref_id,
            productCode: FccGlobalConstant.PRODUCT_BK,
            subProductCode: subProductCode,
            mode: FccGlobalConstant.VIEW_MODE,
            operation: FccGlobalConstant.LIST_INQUIRY,
            tnxTypeCode: FccGlobalConstant.N002_NEW,
            category: FccGlobalConstant.CATEGORY_CASH,
            subTnxStatCode: subTnxStatCodeValue
          },
        });
      }
    } else if (option === FccGlobalConstant.BULK_TEMPLATE) {
      this.router.navigate(['adminReviewScreen'], {
        queryParams: {
          tnxid: rowData.tnx_id,
          referenceid: rowData.template_id,
          mode: FccGlobalConstant.VIEW_MODE,
          tnxStatCode: rowData.tnx_stat_code,
          tnxTypeCode: rowData.tnx_type_code,
          productCode: productCode,
          operation: FccGlobalConstant.LIST_INQUIRY,
          option: FccGlobalConstant.BULK_TEMPLATE_MAINTAINANCE,
          category: category
        }
      });
    } else if (option === FccGlobalConstant.BENEFICIARY_MASTER_MAINTENANCE_MC) {
      this.router.navigate(['adminReviewScreen'], {
        queryParams: {
          tnxid: rowData.tnx_id,
          accountId: rowData.account_id,
          referenceid: rowData.tnx_id ? '' : this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT),
          mode: FccGlobalConstant.VIEW_MODE,
          tnxStatCode: rowData.tnx_stat_code,
          tnxTypeCode: rowData.tnx_type_code,
          productCode: this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT),
          operation: FccGlobalConstant.LIST_INQUIRY,
          option: FccGlobalConstant.BENEFICIARY_MASTER_MAINTENANCE_MC,
          category: this.activatedRoute.snapshot.queryParams[FccGlobalConstant.CATEGORY],
          otherId: otherId === BeneConstants.PROD_DD ? FccGlobalConstant.N047_PICO : otherId
        }
      });
    } else if (option === FccGlobalConstant.ENTITY_EXT_ACCOUNT_MAINTENANCE_MC) {
      this.router.navigate([FccGlobalConstant.ADMIN_REVIEW_SCREEN], {
        queryParams: {
          tnxid: rowData.tnx_id,
          accountId: rowData.account_id,
          referenceid: FccGlobalConstant.PRODUCT_EX,
          mode: FccGlobalConstant.VIEW_MODE,
          tnxStatCode: rowData.tnx_stat_code,
          tnxTypeCode: rowData.tnx_type_code,
          productCode: this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT),
          operation: FccGlobalConstant.LIST_INQUIRY,
          option: FccGlobalConstant.ENTITY_EXT_ACCOUNT_MAINTENANCE_MC,
          category: this.activatedRoute.snapshot.queryParams[FccGlobalConstant.CATEGORY]
        }
      });
    } else if (option === FccGlobalConstant.BENEFICIARY_FILE_UPLOAD_MC) {
      this.router.navigate(['adminReviewScreen'], {
        queryParams: {
          tnxid: rowData.tnx_id,
          accountId: rowData.bene_upload_id,
          referenceid: rowData.tnx_id ? '' : this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT),
          mode: FccGlobalConstant.VIEW_MODE,
          tnxStatCode: rowData.tnx_stat_code,
          tnxTypeCode: rowData.tnx_type_code,
          productCode: this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT),
          operation: FccGlobalConstant.LIST_INQUIRY,
          option: FccGlobalConstant.BENEFICIARY_FILE_UPLOAD_MC,
          category: this.activatedRoute.snapshot.queryParams[FccGlobalConstant.CATEGORY],
          otherId: rowData.other_id == BeneConstants.PROD_DD ? FccGlobalConstant.N047_PICO : rowData.other_id,
          fetchMaster: rowData.tnx_type_code ? rowData.tnx_type_code === FccGlobalConstant.DELETE_EVENT ? FccGlobalConstant.CODE_Y : FccGlobalConstant.CODE_N : FccGlobalConstant.CODE_N
        }
      });
    } else if (option === FccGlobalConstant.MT940_FILE_UPLOAD_MC) {
      const val = {
        tnxid: rowData.tnx_id,
        accountId: rowData.statement_upload_id,
        referenceid: rowData.tnx_id ? '' : this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT),
        mode: FccGlobalConstant.VIEW_MODE,
        tnxStatCode: tnxStatCode,
        tnxTypeCode: rowData['tnx_type_code'] ?? rowData['tnx@tnx_type_code'],
        productCode: this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT),
        operation: FccGlobalConstant.LIST_INQUIRY,
        option: FccGlobalConstant.MT940_FILE_UPLOAD_MC,
        category: this.activatedRoute.snapshot.queryParams[FccGlobalConstant.CATEGORY],
        fetchMaster: rowData.tnx_type_code ? rowData.tnx_type_code === FccGlobalConstant.DELETE_EVENT ? FccGlobalConstant.CODE_Y : FccGlobalConstant.CODE_N : FccGlobalConstant.CODE_N
      };
      if (!val.tnxid) {
        delete val['tnxid'];
      }
      this.router.navigate(['adminReviewScreen'], { queryParams: val });
    } else if (isAngularProductURL &&
      (!(this.commonService.swiftVersion < FccGlobalConstant.SWIFT_2021 &&
        (productCode === FccGlobalConstant.PRODUCT_BG || productCode === FccGlobalConstant.PRODUCT_BR)))) {
      this.router.navigate(['reviewScreen'], {
        queryParams: {
          tnxid: transactionId, referenceid: referenceId,
          productCode: this.getProductCode(referenceId)/** MF customization */, eventTnxStatCode: tnxStatCode,
          subProductCode: rowData.sub_product_code, mode: FccGlobalConstant.VIEW_MODE, operation: 'LIST_INQUIRY',
          subTnxTypeCode: subTnxTypeCodeValue, subTnxStatCode: subTnxStatCodeValue, tnxTypeCode: rowData.tnx_type_code ?
            rowData.tnx_type_code : isCashProduct ? FccGlobalConstant.N002_NEW : rowData.tnx_type_code,
          custRef: customerReference, option: option,
          category: isCashProduct ? FccGlobalConstant.CATEGORY_CASH : category
        }
      });
    } else {
      const consolidateViewUrlInitial = 'screen/!?productcode=';
      const consolidateViewUrlMiddle = '&operation=LIST_INQUIRY&referenceid=';
      const consolidateViewUrlEnd = '&option=HISTORY';
      const consolidateViewUrlSubProdCode = '&subproductcode=';
      const screenName = ScreenMapping.screenmappings[productCode];
      let consolidateViewUrl = '';
      this.contextPath = this.commonService.getContextPath();
      if (this.commonService.isnonEMptyString(this.contextPath)) {
        consolidateViewUrl = this.contextPath;
      }
      consolidateViewUrl += this.fccGlobalConstantService.servletName + '/'
        .concat(consolidateViewUrlInitial.replace('!', screenName))
        .concat(productCode).concat(consolidateViewUrlMiddle).concat(referenceId).concat(consolidateViewUrlEnd);
      if (this.commonService.isnonEMptyString(subProductCode)) {
        consolidateViewUrl += consolidateViewUrlSubProdCode.concat(subProductCode);
      }
      this.router.navigate([]).then(result => { window.open(consolidateViewUrl, '_self'); });
    }
  }

  //For implementing custom action logic
  handleCustomAction(rowData: any, element: any): void {
    super.handleCustomAction(rowData, element);
    
    if (this.ACCT_STMT_ADVICES_ACTIONS.includes(element.actionName) && element.urlType === this.ACCT_STMT_CUSTOM_ACTION) {
      const url = this.router.serializeUrl(
        this.router.createUrlTree(['view-advices'], {
          queryParams: {
            adviceType: this.ACCT_STMT_ADVICES_ACTIONS_MAPPING[element.actionName],
            bo_ref_id: rowData['line@bo_ref_id']
          }
        })
      );
      const popup = window.open('#' + url, '_blank', 'top=100,left=200,height=400,width=900,toolbar=no,resizable=no');
      const productId = `${this.translate.instant('accountStatement')}`;
      const actionName = `${this.translate.instant(element.actionName)}`;
      popup.onload = () => {
        popup.document.title = productId.concat(' - ').concat(actionName);
      };
    }
  }
}
