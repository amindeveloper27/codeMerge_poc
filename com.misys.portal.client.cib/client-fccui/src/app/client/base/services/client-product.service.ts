import { Injectable } from '@angular/core';
import { Title } from '@angular/platform-browser';
import { TranslateService } from '@ngx-translate/core';
import { CommonService, FccGlobalConstant, ProductService, TransactionDetailService } from 'fccui';
 
@Injectable({
  providedIn: 'root'
})
export class ClientProductService extends ProductService {
  SEFI_SUBPRODUCT_CODE = {
    DEL: 'DEL',
    SFWD: 'SFWD',
    SSWAP: 'SSWAP',
    EBSO: 'EBSO',
    TBIA: 'TBIA',
    TBSI: 'TBSI',
    TBOA: 'TBOA',
    TBSO: 'TBSO'
  }
  constructor(
    protected translateService: TranslateService,
    protected titleService: Title,
    protected transactionDetailService: TransactionDetailService,
    protected commonService: CommonService) {
    super(
      translateService,
      titleService,
      transactionDetailService,
      commonService
    )
  }
  handleSEPayload(subProductCode, tnxType) {
    let routeparams: any = localStorage.getItem('routeparams');
    routeparams = JSON.parse(routeparams);
    if(Object.values(this.SEFI_SUBPRODUCT_CODE).includes(routeparams.subProductCode)){
      subProductCode = routeparams.subProductCode;
    }
    let res: any = {};
    if (subProductCode === 'MFREG') {
      res.option = 'MFREG';
      if (tnxType === FccGlobalConstant.N002_INQUIRE) {
        res.mode = FccGlobalConstant.DRAFT_OPTION;;
      }
      return res;
    }
    if (Object.values(this.SEFI_SUBPRODUCT_CODE).includes(subProductCode)) {
      res.option = subProductCode;
      if (tnxType === FccGlobalConstant.N002_INQUIRE) {
        res.mode = FccGlobalConstant.DRAFT_OPTION;
      }
      return res;
    }
 
    if (subProductCode === 'SEFI') {
 
      res.option = 'SEFI';
      if (tnxType === FccGlobalConstant.N002_INQUIRE) {
        res.mode = FccGlobalConstant.DRAFT_OPTION;;
      }
      return res;
    }
    res = super.handleSEPayload(subProductCode, tnxType);
    return res;
  }
}
 