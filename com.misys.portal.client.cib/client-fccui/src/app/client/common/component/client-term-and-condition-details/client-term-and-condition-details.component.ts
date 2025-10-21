import { Component, OnInit } from '@angular/core';
import { ButtonControl, FCCFormGroup, ImageFormControl, MatCheckboxFormControl, SpacerControl, TermsAndConditionDetailsComponent, TextControl } from 'fccui';

@Component({
  selector: 'client-fcc-common-terms-and-condition-details',
  templateUrl: './../../../base/model/form.render.html',
  styleUrls: ['./client-term-and-condition-details.component.scss']
})
export class ClientTermAndConditionDetailsComponent extends TermsAndConditionDetailsComponent implements OnInit{



    ngOnInit(): void {
    super.ngOnInit();
    }

    initializeFormGroup() {
    this.form = new FCCFormGroup({
      spaces1: new SpacerControl(this.translateService, { layoutClass: 'p-col-12', rendered: true }),
      logoImage: new ImageFormControl('logoImage', this.translateService,
        {
          layoutClass: 'p-col-12 no-mr-pd logo-img logo-grid paddingb',
          anchorNeeded: true,
          rendered: true
        }),
      spaces2: new SpacerControl(this.translateService, { layoutClass: 'p-col-12', rendered: true }),
      fnb: new TextControl('fnb', this.translateService, {
        // CUSTOMIZATION //
        label: `${this.translateService.instant('MAIN_TITLE')}`,
        // CUSTOMIZATION //
        key: 'fnb',
        rendered: true,
        layoutClass: 'p-col-12 inputStyle',
        styleClass: 'header1 paddingb formheader fheader'
      }),
      cnb: new TextControl('cnb', this.translateService, {
      label: `${this.translateService.instant('corporatechannels')}`,
        key: 'cnb',
        rendered: true,
        layoutClass: 'p-col-12 inputStyle ',
        styleClass: 'header1 fontweight fheader'
      }),
      spaces3: new SpacerControl(this.translateService, { layoutClass: 'p-col-12', rendered: true }),
      tnc: new TextControl('tnc', this.translateService, {
        label: `${this.translateService.instant('N002_90')}`,
        key: 'tnc',
        rendered: true,
        layoutClass: 'p-col-12 inputStyle',
        styleClass: 'header1 fontsize paddingb formheader fheader'
      }),
      terms: new TextControl('terms', this.translateService, {
        label: '',
        key: 'terms',
        rendered: true,
        boxClass: 'side_bar',
        styleClass: ['indented-text-area-field-35 contentfont'],
        layoutClass: 'p-col-12 inputStyle fheader'
      }),
      spaces4: new SpacerControl(this.translateService, { layoutClass: 'p-col-12', rendered: true }),
      cb: new MatCheckboxFormControl('cb', '', this.translateService, {
        key: 'cb',
        options: [{
          value: 'cb', label: `${this.translateService.instant('N002_92')}`
        }],
        layoutClass: 'p-col-12',
        styleClass: 'margin-all-side leftwrapper bkcolor size',
        rendered: true,
        disabled: true
      }),
      cancel: new ButtonControl('cancel', this.translateService, {
        label: `${this.translateService.instant('cancel')}`,
        key: 'cancel',
        rendered: true,
        // CUSTOMIZATION //
        layoutClass: 'p-col-11',
        // CUSTOMIZATION //
        styleClass: this.dir === 'rtl' ? 'tertiaryButton tncButton leftDirect' : 'tertiaryButton tncButton rightDirect'
      }),
      submit: new ButtonControl('submit', this.translateService, {
        label: `${this.translateService.instant('submit')}`,
        key: 'submit',
        btndisable: true,
        rendered: true,
        layoutClass: 'p-col-2 submitStyle',
        styleClass: this.dir === 'rtl' ? 'primaryButton tncButton leftDirect' : 'primaryButton tncButton rightDirect'
      }),
    });
  }


}
