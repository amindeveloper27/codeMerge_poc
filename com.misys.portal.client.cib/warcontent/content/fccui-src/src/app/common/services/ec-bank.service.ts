import { Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { FCCBase } from '../../base/model/fcc-base';
import { AmendCommonService } from '../../corporate/common/services/amend-common.service';
import { FccGlobalConstant } from '../core/fcc-global-constants';

@Injectable({
  providedIn: 'root'
})
export class EcBankService extends FCCBase {

  rendered = 'rendered';

  constructor(public amendCommonService: AmendCommonService, public translateService: TranslateService) {
    super();
  }

  afterViewMethod(option, collectionTypeOptions, event, tnxTypeCode) {
    // Commenting this code to maintain consistency,though no other products 
    // are having astrik in their bank details tab header and causing other issues as well
    // if (option !== FccGlobalConstant.TEMPLATE) {
    //   const addAstrisk = '<span class="mandatory-filed">*</span>';
      
    //   const updateHeader = (index: number, translationKey: string) => {
    //     if (event.has('bankDetailsTab') && event.get('bankDetailsTab').has('querySelectorAllValue')) {
    //       const header = this.translateService.instant(translationKey);
    //       event.get('bankDetailsTab').get('querySelectorAllValue')[index].innerHTML = header + addAstrisk;
    //     }
    //   };
    
    //     updateHeader(0, 'remittingBank');
      
    //   if (collectionTypeOptions === '02') {
    //     updateHeader(1, 'presentingBank');
    //   }
    // }
    if (tnxTypeCode === FccGlobalConstant.N002_AMEND) {
      this.amendFormFields();
    }
  }

  amendFormFields() {
    this.amendCommonService.setValueFromMasterToPrevious('ecbankDetails');
  }
}
