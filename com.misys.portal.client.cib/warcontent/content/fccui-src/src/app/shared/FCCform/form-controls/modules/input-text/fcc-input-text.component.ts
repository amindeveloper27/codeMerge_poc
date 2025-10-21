import {
  AfterViewInit,
  Component,
  EventEmitter,
  Output,
  Input,
  OnInit,
  ElementRef,
} from '@angular/core';
import { CommonService } from '../../../../../../app/common/services/common.service';

import { FCCBase } from '../../../../../base/model/fcc-base';
import {
  FCCMVFormControl,
  FCCFormGroup,
} from '../../../../../base/model/fcc-control.model';

import {
  IDataEmittterModel,
  IUpdateFccBase,
} from '../../form-control-resolver/form-control-resolver.model';

@Component({
  selector: 'fcc-input-text.w-full',
  templateUrl: './fcc-input-text.component.html',
  styleUrls: ['./fcc-input-text.component.scss'],
})
export class FCCInputTextComponent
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
  contextPath: any;
  enableBlockCopyPaste = false;
  private el: ElementRef;

  constructor(
    protected commonService: CommonService,
    protected elementRef: ElementRef
  ) {
    super();
  }

  ngOnInit(): void {
    //eslint : no-empty-function
    this.contextPath = this.commonService.getContextPath();
    this.enableBlockCopyPaste = this.control.params?.blockCopyPaste ?
    this.control.params?.blockCopyPaste : this.enableBlockCopyPaste;
  }

  onPaste(event) {
    if(this.enableBlockCopyPaste === true) {
      event.preventDefault();
    }
    this.preventWhiteSpace(event, true);
  }

  onCopy(event) {
    if(this.enableBlockCopyPaste === true) {
      event.preventDefault();
    }
  }

  onCut(event) {
    if(this.enableBlockCopyPaste === true) {
      event.preventDefault();
    }
  }

  preventWhiteSpace(event, isPaste = false){
    const inputElement = this.elementRef?.nativeElement?.querySelector(`#${this.control.key}`);
    if (event?.key === ' ' && inputElement?.selectionStart === 0) {
      event?.preventDefault();
    }
      if(this.control?.params?.required){
        if (event.keyCode === 32 && this.el?.nativeElement?.getElementsByTagName('input')[0]?.selectionStart === 0) {
          event.preventDefault();
          }
          // prevent paste of empty/blank string
          else if (isPaste){
            const clipboardData = (event as ClipboardEvent).clipboardData;
            const pastedText = clipboardData?.getData('text') || '';
            if(pastedText.trim() === ''){
              event.preventDefault();
            }
          }
          else if (this.control?.value?.trim()==='') {
            event.preventDefault(); 
          }
          else if (event?.type === 'paste') {
              const pasteData = event.clipboardData.getData('text');
              // eslint-disable-next-line no-console
              console.log("PasteData: " + pasteData);
              if (pasteData?.trim() === '') {
                  event.preventDefault();
              }
          }
      }
  }

  ngAfterViewInit(): void {
    this.controlDataEmitter.emit({
      control: this.control,
      data: this.compData,
    });
  }

  /**
   * Retrieves the info message label for a given control.
   * 
   * @param control - The control object which may contain parameters with an info message label.
   * @returns The info message label if it exists in the control's parameters, otherwise returns 'previousInfo'.
   */
  getInfoMessageLabel(control){
    let label = 'previousInfo';
    if(control?.params?.infoMessageLabel){
      label = control.params.infoMessageLabel;
    }
    return label;
  }
}
