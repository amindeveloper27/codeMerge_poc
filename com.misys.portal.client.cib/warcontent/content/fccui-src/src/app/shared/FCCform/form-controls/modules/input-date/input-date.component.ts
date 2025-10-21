import {
  AfterViewInit,
  Component,
  EventEmitter,
  Output,
  Input,
  OnInit,
  ViewChild,
  Renderer2,
  ElementRef,
} from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { FCCBase } from './../../../../../base/model/fcc-base';
import {
  FCCMVFormControl,
  FCCFormGroup,
} from './../../../../../base/model/fcc-control.model';

import {
  IDataEmittterModel,
  IUpdateFccBase,
} from '../../form-control-resolver/form-control-resolver.model';
import { CommonService } from '../../../../../common/services/common.service';
import moment from 'moment';
import { MatDateRangePicker } from '@angular/material/datepicker';
import { UtilityService } from '../../../../../corporate/trade/lc/initiation/services/utility.service';

@Component({
  selector: 'fcc-input-date',
  templateUrl: './input-date.component.html',
  styleUrls: ['./input-date.component.scss'],
})
export class InputDateComponent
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

  startDate: any = null;
  endDate:any = null;
  startDateValue: Date | null = null;
  endDateValue: Date | null = null;
  isEndDateDisabled = true;
  dateFormate = this.utilityService.getDateFormat();

  // @ViewChild('calendar') calendar: any;
  @ViewChild('startDateInput') startDateInput: ElementRef;
  @ViewChild('endDateInput') endDateInput: ElementRef;
  @ViewChild('picker') picker: MatDateRangePicker<Date>;

  specialDates = [];
  constructor(
    protected commonService: CommonService,
    protected translateService: TranslateService,
    protected renderer: Renderer2,
    protected utilityService: UtilityService,
    protected el: ElementRef
  ) {
    super();
  }

  ngOnInit(): void {
    //eslint : no-empty-function
  }

  listeners = [];
  calendarOpened(event) {
    if(this.control.params.dateTitle){
      setTimeout(() => {
        this.listeners.forEach(v => {
          v();
        });

        this.listeners = [];

        const buttons
        = document.querySelectorAll('mat-calendar .mat-calendar-body-cell, mat-calendar button, mat-calendar .mat-icon-button');
        buttons.forEach(btn => {
          const x = this.renderer.listen(btn, 'click', () => {
            setTimeout(() => {
              this.calendarOpened(event);
            });
          });

          this.listeners.push(x);
        });
        this.updateDayStyles();
      });
  }
  }
  dateToString(date: any) {
    return (
      date.getFullYear() +
      "-" +
      ("0" + (date.getMonth() + 1)).slice(-2) +
      "-" +
      ("0" + date.getDate()).slice(-2)
    );
  }
updateDayStyles() {
  const elements = document.querySelectorAll(".endDate");
  const x: any = elements.length > 0 ? elements[0].querySelectorAll('.mat-calendar-body-cell') : [];
  x.forEach((y, index) => {
    // eslint-disable-next-line @typescript-eslint/no-unused-vars
    const dateArr = this.commonService.convertNumbertoEng(y.getAttribute("aria-label")).split('/');
    const tempDate = this.commonService.convertDateFormat(
      this.commonService.convertNumbertoEng(y.getAttribute("aria-label")));
    const dateSearch = this.dateToString(tempDate);
    const data = this.specialDates?.find(f => f.date == dateSearch);
    if (data) {
        const div = document.querySelectorAll('.mat-calendar-body-cell')[index];
        if (div) {
          div.classList.add('tooltip');
        }
        const span = document.createElement('span');
        span.innerHTML = data.title;
        span.ariaLabel = data.title;
        span.classList.add('tooltiptext');
        div.appendChild(span);
    }
  });
}
  holidayDateFilter = (d :Date): boolean => {
    this.specialDates = this.control.params.holidayTitleList;
    const date:any = moment(d);
    const holidayList = this.control.params.holidayList;
    if (holidayList) {
      return !holidayList.find(x => moment(x).isSame(date, 'day'));
    } else{
      return date;
    }
  };


  ngAfterViewInit() {
    // if (this.commonService.isNonEmptyValue(this.calendar)) {
    //   this.calendar.el.nativeElement
    //     .getElementsByClassName(FccGlobalConstant.UI_CALENDAR_BUTTON)[0]
    //     .setAttribute(
    //       'title',
    //       this.translateService.instant(FccGlobalConstant.CALENDAR)
    //     );
    //   this.compData.set('calendar', this.calendar);
    // }
    // this.controlDataEmitter.emit({
    //   control: this.control,
    //   data: this.compData,
    // });
    // if(this.calendar)
    // {
    //   this.calendar.el.nativeElement.getElementsByTagName('input')[0]
    //   .addEventListener('focus', this.onSelect.bind(this));
    // }
    if(this.control.params.selectionMode === 'range' && this.control.value)
    {
      this.patchValueToRangeControl();
    }
  }

  // @HostListener('document:keydown.escape', ['$event']) onKeydownHandler(event) {
  //   if (event && ( event.target.localName === 'select' || event.target.localName === 'body')){
  //       this.calendar.hideOverlay();
  //   }
  // }

  // onClose() {
  //   this.calendar.el.nativeElement.getElementsByClassName(FccGlobalConstant.UI_CALENDAR_BUTTON)[0].focus();
  // }

  // onSelect(event): void {
  //   // const calBtns = this.calendar.el.nativeElement.getElementsByTagName('td');
  //   if(typeof calBtns != 'undefined' && calBtns.length != 0){
  //     for(let i=0;i<calBtns.length;i++){
  //       const childEle = calBtns[i].getElementsByTagName('a');
  //       if(childEle.length != 0){
  //         calBtns[i].firstChild.setAttribute('tabindex',i);
  //       }
  //     }
  //   }
  //   event.stopPropagation();
  // }

  getSelectedMonthEvents(e) {
    this.commonService.getSelectedMonthEvents();
 }

  onDateRangeChange($event, type) {
    let date, eventEmpty = false;
    if($event.target.value === null){
     const dateValue = type === 'startDate' ? this.startDateInput.nativeElement.value : this.endDateInput.nativeElement.value;
     date = moment(dateValue, this.dateFormate).toDate();
     eventEmpty = true;
    } else {
      date = $event.target.value;
    }
    const valiDate = this.isDateValid(date, type);
    const dateRangeInput = this.el.nativeElement.querySelector('mat-date-range-input');
    const separator = dateRangeInput.querySelector('.mat-date-range-input-separator');
    if(valiDate){
      if(type === 'startDate' && ($event.target.value || eventEmpty)) {
        this.startDateValue = date;
        this.control.setValue([this.startDateValue, this.endDateValue]);
        this.isEndDateDisabled = false;
        if(eventEmpty){
          this.picker.select(date);
        }
        if (separator && !this.endDateValue) {
          separator.hidden = true;
        }
      }
      if(type === 'endDate' && ($event.target.value || eventEmpty)) {
        if(this.startDateValue && this.isDateValid(this.startDateValue, 'startDate')){
          this.endDateValue = date;
          this.control.setValue([this.startDateValue, this.endDateValue]);
          if(eventEmpty){
            this.picker.select(date);
          }
          if (separator) {
            separator.hidden = false;
          }
        }
      }
    } else{
      if(type === 'startDate'){
        this.startDateInput.nativeElement.value = null;
        this.endDateInput.nativeElement.value = null;
        this.startDateValue = null;
        this.endDateValue = null;
        this.isEndDateDisabled = true;
        this.picker.select(null);
        this.control.setValue(null);
      }else{
        this.endDateInput.nativeElement.value = null;
        this.endDateValue = null;
        this.picker.select(null);
        this.control.setValue([this.startDateValue]);
        if(this.startDateValue && separator){
            separator.hidden = true;
        }
      }
    }
  }

  patchValueToRangeControl(){
    let date = []; 
      if(!Array.isArray(this.control.value) && typeof(this.control.value) === 'string'){
       date = this.control.value.split (' - ');
      } else {
        const dateArr= this.control.value;
        date = dateArr.map((date) => date ? moment(date).format(this.dateFormate) : null);
      }
      if(date.length > 1){
        this.startDateInput.nativeElement.value = date[0];
        this.endDateInput.nativeElement.value = date[1];
        this.startDateValue = date[0] ? moment(date[0], this.dateFormate).toDate() : null;
        this.endDateValue = date[1] ? moment(date[1], this.dateFormate).toDate() : null;
        this.isEndDateDisabled = false;
        this.picker.select(this.startDateValue);
        this.endDateValue ? this.picker.select(this.endDateValue) : null;
      } else if(date.length === 1){
        this.startDateValue = moment(date[0], this.dateFormate).toDate();
        this.startDateInput.nativeElement.value = date[0];
        this.isEndDateDisabled = false;
        this.picker.select(this.startDateValue);
      }
  }

  isDateValid(value, type) : boolean{
    const date = new Date(value);
    if (!value || date.toLocaleString() === 'Invalid Date') {
      return false;
    } else if(type === 'endDate'){
      return this.startDateValue ? date >= this.startDateValue : false;
    } else if(type === 'startDate' && this.endDateValue){
      return this.endDateValue ? date <= this.endDateValue : true;
    }
    return true;
  }
  

  onClickInputDate($event, key){
    if($event.target.value && $event.target.value ==='Invalid Date'){
    this[key] = '';
    }
  }

  onClickEnter(e) {
    e.preventDefault();
  }
}
