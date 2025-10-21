import { Injectable } from '@angular/core';
import { CommonService } from '../../../common/services/common.service';
import { FCCFormControl } from '../../../base/model/fcc-control.model';
import { FccGlobalConstant } from '../../../common/core/fcc-global-constants';

@Injectable({
  providedIn: 'root'
})
export class ValidationService {
  private emailRegex = FccGlobalConstant.EMAIL_VALIDATION;

  constructor(protected commonService: CommonService) {
    this.loadDefaultConfiguration();
  }

  private loadDefaultConfiguration() {
    this.commonService.loadDefaultConfiguration().subscribe(
      (response) => {
      this.emailRegex = response.emailRegex ? response.emailRegex : FccGlobalConstant.EMAIL_VALIDATION;
    });
  }

  multipleEmailValidation(control: FCCFormControl) {
    let emailError = false;
    let msgTypeError = null;
    if (control && control.value !== '' && control.value !== undefined && control.value !== null) {
      const emaildIds: any = control.value.split(",");
      if (emaildIds.length > control.params.multiValueLimit) {
        msgTypeError = { maxEmailIDs: true };
      } else {
        emaildIds.forEach((email) => {
          if (!new RegExp(this.emailRegex).test(email)) {
            emailError = true;
          }
        });
        if (emailError) {
          msgTypeError = { validEmailIDs: true };
        }
      }
    }
    return msgTypeError;
  }
}