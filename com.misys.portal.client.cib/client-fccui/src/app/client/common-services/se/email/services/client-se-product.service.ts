import { Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { ProductValidator, EventEmitterService, ProductStateService, CommonService, FccGlobalConstant } from 'fccui';


@Injectable({
  providedIn: 'root'
})
export class ClientSeProductService implements ProductValidator {

  constructor(protected eventEmitterService: EventEmitterService,
              protected productStateService: ProductStateService,
              protected commonService: CommonService,
              protected translateService: TranslateService) { }

  beforeSaveValidation(): boolean {
    return true;
  }

  beforeSubmitValidation(): boolean {
    const isValid = this.validate();
    this.eventEmitterService.subFlag.next(isValid);
    return true;
  }

  /**
   * performs validations.
   * called from beforeSubmitValidation().
   */
    validate() {
      let isValid = false;
      const sectionname=this.getSectionNameForValidation();
      const sectionForm = this.productStateService.getSectionData(sectionname, FccGlobalConstant.PRODUCT_SE);
      // Do Business Validation
      if (sectionForm) {
        isValid = true;
      }
      return isValid;
    }
  

    getSectionNameForValidation(): string {
      const tnxTypeCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.TNX_TYPE_CODE);
      if (tnxTypeCode !== FccGlobalConstant.N002_INQUIRE) {
      const subProductCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.SUB_PRODUCT_CODE);

        if(subProductCode==="MFREG"){
          
          return 'seMFREGGeneralDetails';
        }else if(subProductCode==="SEFI"){
          return 'seSEFIGeneralDetails';

        }
          else{

          return FccGlobalConstant.SE_GENERAL_DETAILS;
        }
      }
      const subProductCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.SUB_PRODUCT_CODE);
      const sectionNameMap = new Map<string, string>([
        [FccGlobalConstant.SUB_PRODUCT_SEEML, FccGlobalConstant.SE_SEEML_MTB_GENERAL_DETAILS],
        [FccGlobalConstant.SUB_PRODUCT_ADVNO, FccGlobalConstant.SE_ADVNO_MTB_GENERAL_DETAILS],
        [FccGlobalConstant.SUB_PRODUCT_SEOTH, FccGlobalConstant.SE_OTHER_MTB_GENERAL_DETAILS]
      ]);
    if(subProductCode){
      return sectionNameMap.get(subProductCode); 
    }else{
      return FccGlobalConstant.SE_GENERAL_DETAILS;
    }
    }

}
