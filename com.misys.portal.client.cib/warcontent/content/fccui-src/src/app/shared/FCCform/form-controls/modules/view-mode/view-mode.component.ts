import { AfterViewInit, Component, EventEmitter, Input, OnInit, Output, SimpleChanges } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';

import { IDataEmittterModel, IUpdateFccBase } from '../../form-control-resolver/form-control-resolver.model';
import { FCCBase } from './../../../../../base/model/fcc-base';
import { FCCFormGroup, FCCMVFormControl } from './../../../../../base/model/fcc-control.model';
import { CommonService } from './../../../../../../app/common/services/common.service';

@Component({
  selector: 'fcc-view-mode',
  templateUrl: './view-mode.component.html',
  styleUrls: ['./view-mode.component.scss'],
})
export class ViewModeComponent
  extends FCCBase
  implements OnInit, AfterViewInit, IUpdateFccBase {
  @Input() control!: FCCMVFormControl;
  @Input() form!: FCCFormGroup;
  @Input() mode!: string;
  @Input() hostComponentData!: any | null;
  @Output() controlDataEmitter: EventEmitter<IDataEmittterModel> =
    new EventEmitter<IDataEmittterModel>();
  compData = new Map<string, any>();
  errorHeader = `${this.translateService.instant('errorTitle')}`;
  hyperLinkControl: any;
  enableHyperLink: boolean;

  constructor(
    protected translateService: TranslateService, protected commonService: CommonService) {
    super();
  }

  ngOnInit(): void {
    this.setHyperLinkValue();
    this.form?.get(this.control.key)?.valueChanges.subscribe(() => {
      this.setHyperLinkValue();
    });
  }
  ngAfterViewInit(): void {
    if(this.control?.params?.defaultValue){
      this.form?.get(this.control.key)?.setValue(this.control.params.defaultValue);
    }
    this.controlDataEmitter.emit({
      control: this.control,
      data: this.compData,
    });
  }
  onClickView(_event, refId, control) {
    if (control.params.isHyperLink) {
      this.commonService.navigateToView(refId);
    }
  }

  /**
   * Sets the value of the hyperlink control based on the control parameters.
   * 
   * This method checks if the control parameters are non-empty and assigns the
   * hyperlink data to the `hyperLinkControl` property. If the `hyperLinkControl`
   * is a non-empty string, it enables the hyperlink by setting the `enableHyperLink`
   * property based on the `showLink` property of the `hyperLinkControl`.
   * 
   * @returns {void}
   */
  setHyperLinkValue() {
    this.hyperLinkControl = this.commonService.isNonEmptyValue(this.control.params) ? this.control.params.hyperlinkData : '';
    if (this.commonService.isnonEMptyString(this.hyperLinkControl)){
      this.enableHyperLink = this.commonService.isNonEmptyValue(this.hyperLinkControl.showLink) ? this.hyperLinkControl.showLink : 'false';
    }
  }
}
