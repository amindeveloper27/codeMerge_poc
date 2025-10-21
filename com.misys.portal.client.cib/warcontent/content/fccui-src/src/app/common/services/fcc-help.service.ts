import { FccConstants } from './../core/fcc-constants';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { BehaviorSubject, Observable } from 'rxjs';
import { FccGlobalConstantService } from '../core/fcc-global-constant.service';
import { FccGlobalConstant } from '../core/fcc-global-constants';


@Injectable({
  providedIn: 'root'
})
export class FccHelpService {
key;
widgetCodeKey;
helpsectionId = new BehaviorSubject<string>('GD');

  sectionId: string;
  constructor(protected http: HttpClient, protected fccGlobalConstantService: FccGlobalConstantService) { }

  /**
   * API call for getting help contents of a section
   * access key configured to be used based on convention from component and db
   *
   * @param params - access key
   */
  public getHelpSection(params: any): Observable<any> {
    const headers = new HttpHeaders({ 'Content-Type': FccGlobalConstant.APP_JSON });
    const completePath = this.fccGlobalConstantService.getHelpSectionUrl(params);

    return this.http.get<any>(completePath, { headers, observe: 'body' });

  }

helpKeyProductListing(productCode, subProductCode) {
    if (subProductCode && subProductCode !== 'null' && subProductCode !== undefined &&
    subProductCode !== null && subProductCode !== FccGlobalConstant.EMPTY_STRING) {
      this.key = productCode.concat('_').concat(subProductCode).concat('_LP_UX');
    } else {
     this.key = productCode.concat('_LP_UX');
    }
    return this.key;
}

helpKeyTabPanelListing(widgetCode) {
  this.widgetCodeHelpKeys(widgetCode);
  this.key = this.widgetCodeKey.concat(FccConstants.LP_UX);
  return this.key;
}

helpKeyProductListingTemplate(productCode, subProductCode, type: any, category: any) {
  if (subProductCode && subProductCode !== 'null' && subProductCode !== undefined &&
   subProductCode !== null && subProductCode !== FccGlobalConstant.EMPTY_STRING) {
    this.key = productCode.concat('_').concat(subProductCode).concat('_TM_UX');
  } else if (productCode && productCode !== undefined && productCode !== null
    && productCode !== FccGlobalConstant.EMPTY_STRING && productCode === FccGlobalConstant.AL) {
    this.key = FccGlobalConstant.ALERTS_KEY.concat('_Template_UX');
  } else {
      if (type!= null && type !== undefined && type !== FccGlobalConstant.EMPTY_STRING) {
              this.key = productCode.concat('_TM_UX_').concat(type);
        } else if (category!= null && category !== undefined && category !== FccGlobalConstant.EMPTY_STRING) {
            this.key = productCode.concat('_TM_UX_').concat(category);
        }
        else{
          this.key = productCode.concat('_TM_UX');
        }
  
  }
  
  return this.key;
}
helpKeyBeneProductScreen(productCode, otherId) {
  this.helpsectionId.subscribe(value => {
    if (value) {
      this.sectionId = value;
    }
  });

  const isOtherIdValid = otherId && otherId !== 'null' && otherId !== FccGlobalConstant.EMPTY_STRING;
  const isPreviewDetails = this.sectionId === FccGlobalConstant.PREVIEW_DETAILS;

  if (isOtherIdValid) {
    this.key = `${productCode}_${otherId}_${isPreviewDetails ? 'PV' : this.sectionId}_UX`;
  } else {
    this.key = `${productCode}_${isPreviewDetails ? 'PV' : this.sectionId}_UX`;
  }

  return this.key;
}

helpKeyProductScreen(productCode, subProductCode) {
  this.helpsectionId.subscribe(value => {
    if (value) {
      this.sectionId = value;
    }}
  );
  if (subProductCode && subProductCode !== 'null' && subProductCode !== undefined &&
   subProductCode !== null && subProductCode !== FccGlobalConstant.EMPTY_STRING) {
    if (this.sectionId !== FccGlobalConstant.PREVIEW_DETAILS) {
      this.key = productCode.concat('_').concat(subProductCode).concat('_').concat(this.sectionId).concat('_UX');
    } else {
      this.key = productCode.concat('_').concat(subProductCode).concat('_').concat('PV').concat('_UX');
    }
  } else {
    if (this.sectionId !== FccGlobalConstant.PREVIEW_DETAILS) {
      this.key = productCode.concat('_').concat(this.sectionId).concat('_UX');
    } else {
      this.key = productCode.concat('_').concat('PV').concat('_UX');
    }
  }
  return this.key;
}

helpKeyStaticDataScreen(option) {
  this.helpsectionId.subscribe(value => {
    if (value) {
      this.sectionId = value;
     }
   });
   if (option) {
    this.key = option.concat('_').concat(this.sectionId).concat('_UX');
   }
   return this.key;
}

helpKeyReviewScreen(productCode, subProductCode) {
  if (subProductCode && subProductCode !== 'null' && subProductCode !== undefined &&
   subProductCode !== null && subProductCode !== FccGlobalConstant.EMPTY_STRING) {
    this.key = productCode.concat('_').concat(subProductCode).concat('_DETAIL_UX');
  } 
  else {
   this.key = productCode.concat('_DETAIL_UX');
  }
  return this.key;
  }

  
setProductKey(productCode: string): string {
  let key: string;
  
  if (productCode === FccGlobalConstant.ACCOUNT_DETAILS_TITLE) {
      key = FccConstants.ACC_DETAILS + '_UX';
  } else if (productCode === FccGlobalConstant.ACCOUNT_STATEMENT_PRODUCT_CODE) {
      key = FccConstants.ACC_STATEMENT + '_UX';
  }
  
  return key;
  }
    
  widgetCodeHelpKeys(widgetCode) {
    switch (widgetCode) {
      case FccConstants.ALL_ACCOUNTS:
      case FccConstants.DEPOSITACCOUNTS:
      case FccConstants.LOANACCOUNTS:
        this.widgetCodeKey = FccConstants.ACOUNT_SUMMARY;
        break;
      case FccConstants.CHEQUE_SERVICES:
        this.widgetCodeKey = FccConstants.CHEQUE_SERVICES_CODE;
        break;
      default:
        this.widgetCodeKey = FccGlobalConstant.EMPTY_STRING;
        break;
    }
    return this.widgetCodeKey;

  }

}
