import { ActivatedRoute } from '@angular/router';
import {
  AfterViewInit,
  Component,
  EventEmitter,
  Output,
  Input,
  OnInit,
  ViewChildren,
  QueryList,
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
import { FccGlobalConstant } from '../../../../../common/core/fcc-global-constants';

@Component({
  selector: 'fcc-select-button.w-full',
  templateUrl: './select-button.component.html',
  styleUrls: ['./select-button.component.scss'],
})
export class SelectButtonComponent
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
  language = localStorage.getItem('language');
  @ViewChildren('selBtn') myDivElementRef: QueryList<any>;

  isAlert: boolean = false;
  isCashProduct: boolean = false;
  // eslint-disable-next-line @typescript-eslint/no-parameter-properties
  constructor(private route: ActivatedRoute) {
    super();
  }

  ngOnInit(): void {
    this.route.queryParams.subscribe(queryParam =>{
      if(queryParam.option == 'ALERT'){
        this.isAlert = true;
      }
      if(queryParam.category == FccGlobalConstant.CATEGORY_CASH){
        this.isCashProduct = true;
      }
    });
  }
  ngAfterViewInit(): void {
    this.compData.set('myDivElementRef', this.myDivElementRef);
    this.controlDataEmitter.emit({
      control: this.control,
      data: this.compData,
    });
   }

  isNotTimeFrame(control){
    if(control?.params?.srcElementId?.toLowerCase() !== 'timeframe'){
      return true;
    }
    return false;
  }  
}
