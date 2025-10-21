import { Component, OnInit, Injector } from '@angular/core';
import { FccGlobalConstant } from '../../../../../../common/core/fcc-global-constants';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { CommonService } from '../../../../../../common/services/common.service';
import { ActivatedRoute, Router } from '@angular/router';
import { FundTransferDto } from '../../model/FundTransferDto';
import { TranslateService } from '@ngx-translate/core';
import { CashCommonDataService } from '../../../../../../corporate/cash/services/cash-common-data.service';
import { FCCBase } from '../../../../../../base/model/fcc-base';
import { HOST_COMPONENT } from './../../../../../../shared/FCCform/form/form-resolver/form-resolver.directive';

@Component({
  selector: 'app-fund-transfer-popup-details',
  templateUrl: './fund-transfer-popup-details.component.html',
  styleUrls: ['./fund-transfer-popup-details.component.scss'],
  providers: [{ provide: HOST_COMPONENT, useExisting: FundTransferPopupDetailsComponent }]
})
export class FundTransferPopupDetailsComponent extends FCCBase implements OnInit {

  public dir: string;
  public dialogRef = null;
  public dialogData: any;
  public productCode: any;
  public transferOptList: FundTransferDto[] = [];
  public formControls :any;
  public contextPath: any;
  public option: any;
  public category: any;
  public dataSource: any;
  public dataId: any;
  public message:any;
  public formData:any;
  public icons_path: any = FccGlobalConstant.ICONS_PATH;
  public icons_path_suffix: any = FccGlobalConstant.ICONS_PATH_SUFFIX;
  payeeArray: any;
  serviceNameMap : any = new Map();
  module = '';
  mode;
  localLangugae;
  disableOk = true;
  

  constructor(protected injector: Injector, protected commonService: CommonService, protected activatedRoute: ActivatedRoute,
    public translate: TranslateService,protected cashService: CashCommonDataService, protected router: Router) {
    super();
    this.dir = localStorage.getItem(FccGlobalConstant.LANG_DIR);
    this.dialogRef = this.injector.get(MatDialogRef, null);
    this.dialogData = this.injector.get(MAT_DIALOG_DATA, null);
    this.dialogRef.disableClose = true;
    this.transferOptList = this.dialogData?.transferList;
    this.formControls = this.dialogData?.formControls;
    this.option = this.dialogData?.option;
    this.category = this.dialogData?.category;
    this.dataSource = this.dialogData?.dataSource;
    this.dataId = this.dialogData?.dataId;
    this.message = this.dialogData?.message;
    this.formData = this.dialogData?.formData;
  }

  ngOnInit(): void {
    this.contextPath = this.commonService.getContextPath();
    this.activatedRoute.queryParams.subscribe(params => {
      if (!this.commonService.isnonEMptyString(this.productCode)) {
        this.commonService.putQueryParameters(FccGlobalConstant.PRODUCT, params[FccGlobalConstant.PRODUCT]);
        this.productCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.PRODUCT);
      }
    });
    const dialogRef = this.dialogRef;
    const disableBtn = this.commonService.disableButton;
    if (!this.commonService.isEmptyValue(this.formControls) && this.formControls.controls) {
      this.loadConfiguration();
      this.processForm();
    }
    window.onkeydown = function( event ) {
      if ( event.keyCode == 27 ) {
          dialogRef.close(true);
          disableBtn.next(false);
      }
  };
  }

  loadConfiguration(){
    this.commonService.loadDefaultConfiguration().subscribe((response) => {
      if (response) {
        this.localLangugae = response.localLanguage;
      }
    });

  }
  close(event: KeyboardEvent): void {
    this.dialogRef.close(true);
    this.commonService.disableButton.next(false);
  }

  /**
   * On click specific card the card details will be passed and user will be 
   * navigated to particular page accordingly
   * @param request 
   */
  transferAction(request): void {
    if(this.commonService.isnonEMptyString(this.option) && this.option === FccGlobalConstant.TEMPLATE){
      this.router.navigate([FccGlobalConstant.PRODUCT_SCREEN], {
        queryParams: {
          productCode: request.productCode,
          subProductCode: request.subProductCode,
          option: FccGlobalConstant.TEMPLATE,
          tnxTypeCode: FccGlobalConstant.TNX_TYPE_CODE_01,
          category: this.category
        }
      });
    }
      else if(this.commonService.isSystemFeaturesScreen(this.category)) {
        this.router.navigate([FccGlobalConstant.ADMIN_SCREEN], {
          queryParams: {
            productCode: request.productCode,
            otherId: request.transferType,
            mode: FccGlobalConstant.INITIATE,
            tnxTypeCode: FccGlobalConstant.TNX_TYPE_CODE_01,
            category: this.category,
            option: this.option,
            subProductCode: request.subProductCe,
          }
        });
      

    } else {
      this.router.navigate([FccGlobalConstant.PRODUCT_SCREEN], {
        queryParams: {
          productCode: request.productCode,
          subProductCode: request.subProductCode,
          mode: FccGlobalConstant.INITIATE,
          tnxTypeCode: FccGlobalConstant.TNX_TYPE_CODE_01,
          category: this.category
        }
      });
    }
    
    this.dialogRef.close(true);
    this.commonService.disableButton.next(false);
  }

  /**
   * this function is responsible to manage form controls
   */
  processForm() {
    if (this.formControls.get(FccGlobalConstant.PAYEE_NAME)?.[FccGlobalConstant.PARAMS]) {
      this.formControls.get(FccGlobalConstant.PAYEE_NAME)?.disable();
      this.formControls.get(FccGlobalConstant.SERVICE_NAME)?.disable();
    }
    if (this.formControls.get('categoryName')) {
      this.cashService.patchFieldParameters(this.formControls.get('categoryName'), { options: this.formData });
    }
  }

  onKeyupCategoryName(event: any) {
    this.onChangecategoryName(event);
  }

  onChangecategoryName(event: any) {
    const category = this.formControls.get('categoryName').value?.shortName;
    if (!this.commonService.isnonEMptyString(category)) {
      return;
    }
    this.cashService.getMasterPayeeDetailsByCategory(category).subscribe(response => {
      this.formControls.get(FccGlobalConstant.SERVICE_NAME).disable();
      this.formControls.get(FccGlobalConstant.SERVICE_NAME).reset();
      this.formControls.get(FccGlobalConstant.PAYEE_NAME).reset();
      this.formControls.controls[FccGlobalConstant.PAYEE_NAME].setErrors({ invalid: true });
      this.formControls.controls[FccGlobalConstant.SERVICE_NAME].setErrors({ invalid: true });
      this.disableDropdown(FccGlobalConstant.SERVICE_NAME, true);
      this.formControls.controls[FccGlobalConstant.PAYEE_NAME].updateValueAndValidity();
      this.formControls.controls[FccGlobalConstant.SERVICE_NAME].updateValueAndValidity();
      const payees = this.extractPayees(response, category);
      if (payees.length > 0) {
        this.updatePayeeField(payees);
      } else {
        this.formControls.get(FccGlobalConstant.PAYEE_NAME).disable();
        this.disableDropdown(FccGlobalConstant.PAYEE_NAME, true);
      }
    });
  }

  /**
   * This function is responsible to aget payees name from selected category
   * @param response 
   * @param category 
   * @returns 
   */
  extractPayees(response: any, category: string): { label: string; value: any }[] {
    const payeeArray = [];
    let serviceArray = [];
    const payeeSet = new Set();
    this.serviceNameMap = new Map();

    if (response[category] && response[category].length !== 0) {
      response[category].forEach(item => {
        const payee = this.createPayee(item);
        if (!payeeSet.has(payee.label)) {
          payeeArray.push(payee);
          payeeSet.add(payee.label);
          serviceArray = [];
        }
        if (!this.serviceNameMap.has(payee.value?.shortName)) {
          serviceArray.push(this.createService(item));
          this.serviceNameMap.set(payee.value?.shortName, serviceArray);
        } else {
          const serviceArr = this.serviceNameMap.get(payee.value?.shortName);
          serviceArr.push(this.createService(item));
        }
      });
    }
    this.payeeArray = payeeArray;
    return payeeArray;
  }

  /**
   * 
   * @param item to create payee object
   * @returns 
   */
  createPayee(item: any): { label: string; value: any } {
    const payeeName = this.commonService.decodeHtml(item['payee_name']);
    const localPayeeName = this.commonService.decodeHtml(item['local_payee_name']);
    const language = localStorage.getItem('language');
    if (this.localLangugae === language && this.commonService.isnonEMptyString(localPayeeName)) {
      return {
        label: localPayeeName,
        value: {
          label: localPayeeName,
          shortName: payeeName
        }
      };
    }
    else {
      return {
        label: payeeName,
        value: {
          label: payeeName,
          shortName: payeeName
        }
      };
    }
  }

  /**
   * to create service object
   * @param item 
   * @returns 
   */
  createService(item: any): any{
    const serviceName = this.commonService.decodeHtml(item['service_name']);
    const localServiceName = this.commonService.decodeHtml(item['local_service_name']);
    const language = localStorage.getItem('language');
    if (this.localLangugae === language && this.commonService.isnonEMptyString(localServiceName)) {
      return {
        label: localServiceName,
        value: {
          label: localServiceName,
          shortName: item['master_payee_id']
        }
      };
    }
    else {
      return {
        label: serviceName,
        value: {
          label: serviceName,
          shortName: item['master_payee_id']
        }
      };
    }
  }

  /**
   * function to update payee dropdown
   * @param payees 
   */
  updatePayeeField(payees: { label: string; value: any }[]) {
    this.formControls.get(FccGlobalConstant.PAYEE_NAME).enable();
    this.disableDropdown(FccGlobalConstant.PAYEE_NAME, false);
    this.cashService.patchFieldParameters(this.formControls.get(FccGlobalConstant.PAYEE_NAME), { options: payees });
  }

  onKeyupMasterPayeeName(event: any) {
    this.onClickMasterPayeeName(event);
  }

  onClickMasterPayeeName(event: any) {
    const payeeval = this.formControls.get(FccGlobalConstant.PAYEE_NAME).value?.shortName;
    if (this.commonService.isnonEMptyString(payeeval)) {
      this.formControls.get(FccGlobalConstant.SERVICE_NAME).enable();
      this.disableDropdown(FccGlobalConstant.SERVICE_NAME, false);
      this.cashService.patchFieldParameters(this.formControls.get(FccGlobalConstant.SERVICE_NAME),
      { options: this.serviceNameMap.get(payeeval) });
    }
  }

  onChangeserviceName(event: any) {
    const serviceName = this.formControls.get(FccGlobalConstant.SERVICE_NAME).value?.shortName;
    this.disableOk = this.commonService.isnonEMptyString(serviceName) ? false : true;
  }

  onClickCancelBtn() {
    this.dialogRef.close();
  }

  onClickOkBtn() {
    this.dialogRef.close(this.formControls);
  }

  /**
   * this function responsible to disable dropdown with css class
   * @param controlName 
   * @param disable 
   */
  disableDropdown(controlName: string, disable: boolean) {
    if (disable) {
      document.getElementById(controlName).closest('.applicant_bene_entity_class')
        .classList.add(FccGlobalConstant.DROPDOWN_DISABLED);
    } else {
      document.getElementById(controlName).closest('.applicant_bene_entity_class')
        .classList.remove(FccGlobalConstant.DROPDOWN_DISABLED);
    }
  }
}

