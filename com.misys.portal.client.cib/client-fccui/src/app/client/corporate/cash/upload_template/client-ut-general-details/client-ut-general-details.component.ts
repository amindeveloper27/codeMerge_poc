import { Component } from '@angular/core';
import { FccGlobalConstant, HOST_COMPONENT, UTGeneralDetailsComponent } from 'fccui';

@Component({
  selector: 'app-client-ut-general-details',
  templateUrl: './client-ut-general-details.component.html',
  styleUrls: ['./client-ut-general-details.component.scss'],
  providers: [{ provide: HOST_COMPONENT, useExisting: ClientUtGeneralDetailsComponent }]
})
export class ClientUtGeneralDetailsComponent extends UTGeneralDetailsComponent {
  UT_PRODUCT_TYPES = [];
  $utEntityValue: any;
  $utBankValue: any;

  ngOnInit(): void {
    
    super.ngOnInit()
    if (this.form.get("utEntity")?.value) {
      if(this.form.get("Bank").value){
        this.defaultProductGroup();
      } else if(this.form.get("Bank")){
        this.$utBankValue = this.form.get("Bank").valueChanges.subscribe(bankVal => {
          if (bankVal) {
            this.defaultProductGroup();
            this.$utBankValue.unsubscribe();
          }
        })
      }
    } else if (this.form.get("utEntity") && this.form.get("Bank")) {
      this.$utEntityValue = this.form.get("utEntity").valueChanges.subscribe(val => {
        if (val) {
          this.$utBankValue = this.form.get("Bank").valueChanges.subscribe(bankVal => {
            if (bankVal) {
              this.defaultProductGroup();
              this.$utBankValue.unsubscribe();
            }
          })
          this.$utEntityValue.unsubscribe();
        }
      })
    }
  }

  onChangeutEntity(event) {
    super.onChangeutEntity(event);
    this.defaultProductGroup();
  }

  onClickUtUploadFormatOptions(event: any) {
    super.onClickUtUploadFormatOptions(event);

    const uploadFormat = this.form.get(FccGlobalConstant.UT_UPLOAD_FORMAT_OPTIONS).value;
    if (uploadFormat === FccGlobalConstant.MULTI_UPLOAD_FORMAT) {
      this.form.get(FccGlobalConstant.UT_PRODUCT_TYPE).setValue(FccGlobalConstant.SUBPRODUCT_DEFAULT);
      this.onChangeutProductType({value: this.form.get(FccGlobalConstant.UT_PRODUCT_TYPE).value})
      setTimeout(() => {
        this.defaultProductGroup();
      }, 10);

    } else {
      this.defaultProductGroup();
      this.initialiseUtProductTypes();
    }
  }

  defaultProductGroup() {
    this.form.get(FccGlobalConstant.UT_PRODUCT_GROUP).setValue({
      "code": "PAYMT",
      "label": "Payment"
    });
    super.onChangeutProductGroup({ value: { code: FccGlobalConstant.PAYMENT_PRODUCT_GROUP } });
  }

  initialiseUtProductTypes() {
    this.UT_PRODUCT_TYPES = [
      {
        label: this.translateService.instant("N047_PICO"),
        value: {
          code: "PICO",
          description: this.translateService.instant("N047_UPICO"),
          label: this.translateService.instant("N047_PICO"),
          subProductCode: "UPICO"
        }
      },
      {
        label: this.translateService.instant("N047_PIDD"),
        value: {
          code: "PIDD",
          description: this.translateService.instant("N047_UPIDD"),
          label: this.translateService.instant("N047_PIDD"),
          subProductCode: "UPIDD"
        }
      }
    ]
    this.patchFieldParameters(this.form.get(FccGlobalConstant.UT_PRODUCT_TYPE), { options: this.UT_PRODUCT_TYPES });
  }
}
