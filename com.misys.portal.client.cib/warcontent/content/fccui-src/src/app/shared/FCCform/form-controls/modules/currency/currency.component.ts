import {
  AfterViewInit,
  Component,
  EventEmitter,
  Input,
  OnInit,
  Output,
} from '@angular/core';
import { FCCBase } from './../../../../../base/model/fcc-base';
import {
  FCCFormGroup,
  FCCMVFormControl,
} from './../../../../../base/model/fcc-control.model';
import {
  IDataEmittterModel,
  IUpdateFccBase,
} from '../../form-control-resolver/form-control-resolver.model';
import { FccGlobalConstant } from '../../../../../common/core/fcc-global-constants';
import { CommonService } from '../../../../../common/services/common.service';


@Component({
  selector: 'fcc-currency',
  templateUrl: './currency.component.html',
  styleUrls: ['./currency.component.scss'],
})
export class CurrencyComponent
  extends FCCBase
  implements OnInit, AfterViewInit, IUpdateFccBase
{
  @Input() control!: FCCMVFormControl;
  @Input() form!: FCCFormGroup;
  @Input() mode!: string;
  @Input() hostComponentData!: any | null;
  @Output() controlDataEmitter: EventEmitter<IDataEmittterModel> =
    new EventEmitter<IDataEmittterModel>();
  compData = new Map<string, any>();
  option: string;

  constructor(protected commonService: CommonService) {
    super();
  }
  ngAfterViewInit(): void {
    this.controlDataEmitter.emit({
      control: this.control,
      data: this.compData,
    });
  }

  parentEvent(evt,key){
    const eventType = evt?.type;
    this.option = this.commonService.getQueryParametersFromKey(FccGlobalConstant.OPTION);
    if(eventType === 'blur'){
      const amt = this.form?.get(key);
      if (amt?.value && typeof amt.value === 'string') {
        let val = amt.value;

        // Remove group separators
        const groupSeparator = this.commonService.getGroupSeparator();
        if (val.includes(groupSeparator)) {
          val = val.split(groupSeparator).join(FccGlobalConstant.EMPTY_STRING);
        }

        // Replace decimal separator with dot for internal processing
        const decimalSeparator = this.commonService.getDecimalSeparator();
        if (val.includes(decimalSeparator)) {
          val = val.replace(decimalSeparator, FccGlobalConstant.DOT);
        }

        // If dot is used as decimal and group separator is not dot, replace all dots with decimal separator
        if (
          val.includes(FccGlobalConstant.DOT) &&
          groupSeparator !== FccGlobalConstant.DOT
        ) {
          val = val.replace(FccGlobalConstant.DOT, decimalSeparator);
        }

        this.form.get(key).setValue(val);
      }

      if (((amt?.value === FccGlobalConstant.DOT || isNaN(amt.value)) && this.option === FccGlobalConstant.TEMPLATE) ){
        amt.setValue(null);
        return;
      }

      const isValueEmpty = this.commonService.isEmptyValue(amt.value) && this.option !== FccGlobalConstant.TEMPLATE;
      const isRequired = amt[FccGlobalConstant.PARAMS]?.required;

      if (isValueEmpty) {
        if (isRequired) {
          amt.markAsDirty();
          amt.setErrors({ required: true });
        } else {
          amt.setValue(null);
          amt.markAsPristine();
          amt.setErrors(null);
        }
        return;
      }

      if (((amt.value && amt.value <= FccGlobalConstant.ZERO) || !amt.value || amt?.value === FccGlobalConstant.DOT
            || isNaN(amt.value))&& this.option !== FccGlobalConstant.TEMPLATE){
        amt.setValue(null);
        amt.markAsDirty();
        amt.setErrors({ invalidAmount: true });
        return;
      }
      this.onEventRaised(evt, key);
    }
  }

  ngOnInit(): void {
    //eslint : no-empty-function
  }
}
