import {
  AfterViewInit,
  Component,
  EventEmitter,
  Output,
  Input,
  OnInit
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

@Component({
  selector: 'fcc-input-radio',
  templateUrl: './input-radio.component.html',
  styleUrls: ['./input-radio.component.scss'],
})
export class InputRadioComponent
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
  
  constructor() {
    super();
  }
  
  ngOnInit(): void {
    //eslint : no-empty-function
  }
  ngAfterViewInit(): void {
    this.controlDataEmitter.emit({
      control: this.control,
      data: this.compData,
    });
    if (this.control.options.length && this.control.options.length > 0 && !this.control?.params?.enrichment) {
      this.control.options.sort((optionPrev, optionNext) => optionPrev.value.localeCompare(optionNext.value));
    }
  }

  
  /**
   * Handles keyboard events for the input radio component.
   * 
   * This method listens for specific keyboard events (e.g., 'Enter' or 'Space') 
   * and updates the control's value accordingly. If the control has a `setValue` 
   * method, it is used to set the value. Additionally, it emits the updated 
   * control data through the `controlDataEmitter`.
   * 
   * @param event - The keyboard event triggered by user interaction.
   * @param optionValue - The value to set for the control when the event is triggered.
   */
  handleKeyboardEvent(event: KeyboardEvent, optionValue: string): void {
    if (event.key === 'Enter' || event.key === ' ') {
      if (typeof this.control.setValue === 'function') {
        this.control.setValue(optionValue); // Use a setter method if available
      } else {
        console.warn('Cannot update value: setValue method is not defined on control.');
      }
      this.controlDataEmitter.emit({
        control: this.control,
        data: this.compData,
      });
    }
  }
}