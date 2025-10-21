import {
  AfterViewInit,
  Component,
  EventEmitter,
  Output,
  Input,
  OnInit,
} from '@angular/core';
import { FCCBase } from './../../../../../base/model/fcc-base';
import {
  FCCMVFormControl,
  FCCFormGroup,
} from './../../../../../base/model/fcc-control.model';

import {
  IDataEmittterModel,
  IUpdateFccBase,
} from '../../form-control-resolver/form-control-resolver.model';
import { TranslateService } from '@ngx-translate/core';
import { CommonService } from '../../../../../common/services/common.service';
import { FormGroup } from '@angular/forms';

@Component({
  selector: 'fcc-input-dropdown.w-full',
  templateUrl: './input-dropdown.component.html',
  styleUrls: ['./input-dropdown.component.scss'],
})
export class InputDropdownComponent
  extends FCCBase
  implements OnInit, AfterViewInit, IUpdateFccBase
{
  @Input() control!: FCCMVFormControl;
  @Input() form!: FCCFormGroup;
  @Input() mode!: string;
  @Input() hostComponentData!: any | null;
  @Input() dir: string = 'ltr';
  @Output() controlDataEmitter: EventEmitter<IDataEmittterModel> =
    new EventEmitter<IDataEmittterModel>();
  compData = new Map<string, any>();
  enableHyperLink: boolean;
  hyperLinkControl: any;
  classValue: any;
  isAllSelected = false;

  constructor(protected commonService: CommonService, protected translateService: TranslateService ) {
    super();
  }

  ngOnInit(): void {
    this.hyperLinkControl = this.commonService.isNonEmptyValue(this.control.params) ? this.control.params.hyperlinkData : '';
    if (this.commonService.isnonEMptyString(this.hyperLinkControl)) {
      this.enableHyperLink = this.commonService.isNonEmptyValue(this.hyperLinkControl.showLink) ? this.hyperLinkControl.showLink : 'false';
    }
    const language = localStorage.getItem('language') || this.translateService.currentLang;
    this.dir = language === 'ar' ? 'rtl' : 'ltr';
    this.toggleDefault();
  }

  getClass() {
    if (this.enableHyperLink){
      this.classValue = this.hyperLinkControl.position === 'right' ? 'flex-row' : 'flex-col';
      return this.classValue;
    }
  }
  ngAfterViewInit(): void {
    this.controlDataEmitter.emit({
      control: this.control,
      data: this.compData,
    });
  }

  toggleDefault() {
    this.isAllSelected = false;
    const options = this.control?.params?.options;
    const optionsSelected = this.form.get(this.control.key)?.value || [];
    const areAllOptionsSelected = options?.length > 0 && optionsSelected?.length > 0 && options?.length === optionsSelected?.length;

    if(this.control?.params?.multiple && areAllOptionsSelected) {
      this.isAllSelected = true;
    }
  }

  onOptionClick(): void {
    if(this.control?.params?.multiple) {
      this.toggleDefault();
    }
  }

  toggleSelectAll(): void {
    const options = this.control.params.options.map((opt: any) => opt.value);
    const formControl = this.form.get(this.control.key);

    if (this.isAllSelected) {
      // Deselect all
      formControl?.setValue([]);
    } else {
      // Select all
      formControl?.setValue(options);
    }

    this.isAllSelected = !this.isAllSelected;
  }
}
