import { Directive, ElementRef, HostListener, Input, OnInit } from '@angular/core';
import { AbstractControl, Validators } from '@angular/forms';
import { FccGlobalConstant } from '../../../common/core/fcc-global-constants';
import { LcConstant } from '../../trade/lc/common/model/constant';
import { rowCountExceeded, rowCountMoreThanAllowed } from '../../trade/lc/initiation/validator/ValidateNarratives';
import { CommonService } from './../../../common/services/common.service';
import { FccConstants } from './../../../common/core/fcc-constants';
@ Directive({
  selector: '[fccCommonTextArea]'
})
export class FccCommonTextAreaDirective implements OnInit {

  lcConstant = new LcConstant();
  private strResult = '';
  private enteredCharCount = 0;
  params = this.lcConstant.params;
  maxlength = this.lcConstant.maxlength;
  maxRowCount = this.lcConstant.maxRowCount;
  enteredCharCounts = this.lcConstant.enteredCharCounts;
  rowCounts = this.lcConstant.rowCount;
  allowedCharCount = this.lcConstant.allowedCharCount;
  disableNextLineCharCount = this.lcConstant.disableNextLineCharCount;
  fieldSize = this.lcConstant.fieldSize;
  rows = this.lcConstant.rows;
  styleClass = this.lcConstant.styleClass;
  cols;
  definedCols;
  totalRowCount;
  maxRows;
  readonly = this.lcConstant.readonly;
  narrativeLinebreakEnable: boolean;
  charactercountNarrativeIncludingNewLine: boolean;
  readonly listOfExtndNarrativeFields: string[] = ['descOfGoodsText', 'docRequiredText', 'addInstructionText',
  'splPaymentBeneText', 'periodOfPresentationText','descOfGoodsAmendEditTextArea0','docRequiredAmendEditTextArea0',
    'addInstructionAmendEditTextArea0', 'splPaymentBeneAmendEditTextArea0', 'shipmentForm', 'shipmentTo',
    'shipmentPlaceOfLoading', 'shipmentPlaceOfDischarge', 'customerInstructionText'];
  @ Input() controlName: AbstractControl;
  currentValidators: any;
  constructor(protected el: ElementRef, protected commonService: CommonService) {

  }

  @ HostListener('keyup') onKeyUp() {
    this.updateCharacterCount();
  }
  @ HostListener('focus') onFocus() {
    this.updateCharacterCount();
  }

  @HostListener('blur') onBlur() {
    this.commonService.validateNonEmptyRequiredField(this.controlName);
    this.reformatNarrativeText();
  }

  ngOnInit(): void {
    this.commonService.loadDefaultConfiguration().subscribe(response => {
      if (response) {
        this.narrativeLinebreakEnable = response.narrativeLinebreakEnable;
        this.charactercountNarrativeIncludingNewLine = response.charactercountNarrativeIncludingNewLine;
      }
    });
    this.currentValidators = this.controlName.validator;
    this.updateCharacterCount();
    this.validateTextAreaOnLoad();

  }

  updateCharacterCount() {
    if (this.controlName?.[this.params]?.swift) {
      this.validateRowAndCharacterCount(this.controlName[this.params].swift);
    } else {
      this.validateRowAndCharacterCount();
    }
    this.reformatNarrativeText();
  }

  protected reformatNarrativeText() {
    if(this.narrativeLinebreakEnable && !(this.listOfExtndNarrativeFields.indexOf(this.controlName[this.params].key) > -1)) {
    this.strResult = '';
    let strInput = this.el.nativeElement.value;
    this.cols = this.el.nativeElement.cols;
    this.definedCols = this.lcConstant.sixtySix;
    if(this.commonService.isEmptyValue(strInput)) {
      strInput = this.controlName.value;
    }
    if(strInput.length > 0) {
      const lines = strInput.split('\n');
      const modifiedLines = lines.map(line => line.length > this.cols ?
        this.commonService.wrapAndReplaceText(line, this.cols) : line);
      this.strResult = modifiedLines.join('\n');
    }
    if (this.strResult !== '') {
      if(this.charactercountNarrativeIncludingNewLine){
        this.enteredCharCount = this.commonService.counterOfPopulatedDataForExtendedNarrative(this.strResult);
      } else if (this.cols === FccGlobalConstant.LENGTH_35) {
        this.enteredCharCount = this.commonService.countInputChars(this.strResult);
      } else {
        this.enteredCharCount = this.commonService.counterOfPopulatedData(this.strResult);
      }

    this.controlName.setValue(this.strResult);
    this.controlName[this.params][this.enteredCharCounts] = this.enteredCharCount;
    }
      //this.controlName.setValue(this.strResult);
    }
  }
  // to count character and validate maximum rows
  protected validateRowAndCharacterCount(swift = true) {
    this.strResult = '';
    let intCountCol = 0;
    let strInput = this.el.nativeElement.value;
    let rowCount = 1;
    this.cols = this.el.nativeElement.cols;
    this.definedCols = this.lcConstant.sixtySix;
    const maxrows = this.controlName[this.params][this.maxRowCount];
    const skipMaxRowCountValidation = this.controlName[this.params]?.[FccConstants.FCM_SKIP_MAX_ROW_COUNT_VALIDATION] ?? false;
    if(this.commonService.isEmptyValue(strInput)) {
      strInput = this.controlName.value;
    }
    const disableNextLineCount = this.controlName[this.params][this.disableNextLineCharCount];
        for (let k = 0; k < strInput?.length; k++) {
      const strCurrentChar = strInput?.charAt(k);

      if ((strCurrentChar === '\r' ) || (strCurrentChar === '\n')) {
        this.strResult += '\n';
        rowCount++;
        intCountCol = 0;
        if (strCurrentChar === '\r') {
          k++;
        }
      } else if (intCountCol === this.cols) {
        intCountCol = 1;
        this.strResult += strCurrentChar;
        rowCount++;
      } else {
        // Otherwise we simply copy the character and increment the counter:
          this.strResult += strCurrentChar;
          intCountCol++;
      }
    }
    this.totalRowCount = rowCount;
    this.maxRows = maxrows;
    this.setStyleClass(rowCount, maxrows);
    this.enteredCharCount = 0;
    if (this.strResult !== '' && disableNextLineCount ) {
      this.getCharCount();
    } else if (this.strResult !== '') {
      if (this.cols === FccGlobalConstant.LENGTH_35) {
        this.enteredCharCount = this.commonService.countInputChars(this.strResult);
      } else {
        this.enteredCharCount = this.commonService.counterOfPopulatedData(this.strResult, undefined, swift);
      }
    }
    this.controlName.setValue(this.strResult);
    this.controlName[this.params][this.enteredCharCounts] = this.enteredCharCount;
    const val = this.controlName[this.params][this.readonly];
    if (!val){
    const currentValidators = this.currentValidators;
    if (this.controlName[this.params][this.enteredCharCounts] > this.controlName[this.params][this.allowedCharCount]) {
      const validationError = {
        maxlength: { actualLength: this.controlName[this.params][this.enteredCharCounts],
          requiredLength: this.controlName[this.params][this.allowedCharCount] } };
      this.controlName.setValidators(Validators.compose([currentValidators, () =>validationError]));
      this.controlName.markAsDirty();
      this.controlName.markAsTouched();
      this.controlName.updateValueAndValidity();
    } else if (maxrows !== '' && rowCount > maxrows && disableNextLineCount && !skipMaxRowCountValidation) {
      this.controlName.setValidators(Validators.compose([currentValidators, rowCountExceeded(rowCount, maxrows)]));
      // this.controlName.setErrors({rowCountExceeded: {enteredRow: rowCount, maxRows: maxrows}});
      this.controlName.markAsDirty();
      this.controlName.markAsTouched();
      this.controlName.updateValueAndValidity();
    } else if (maxrows !== '' && rowCount > maxrows && !skipMaxRowCountValidation) {
      this.controlName.setValidators(Validators.compose([currentValidators, rowCountMoreThanAllowed(rowCount, maxrows, this.cols)]));
      // this.controlName.setErrors({rowCountMoreThanAllowed: {enteredRow: rowCount, maxRows: maxrows, charPerRow: this.cols}});
      this.controlName.markAsDirty();
      this.controlName.markAsTouched();
      this.controlName.updateValueAndValidity();
    } else {
      if (this.controlName.hasError('rowCountExceeded') || this.controlName.hasError('rowCountMoreThanAllowed')
      || this.controlName.hasError('maxlength')) {
        this.controlName.clearValidators();
        this.controlName.setErrors(null);
        if (this.controlName[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED]) {
          this.controlName.setValidators([Validators.required]);
        }
        if (this.controlName[FccGlobalConstant.PARAMS][FccGlobalConstant.APPLICABLE_VALIDATION] &&
          this.controlName[FccGlobalConstant.PARAMS][FccGlobalConstant.APPLICABLE_VALIDATION][0] &&
          this.controlName[FccGlobalConstant.PARAMS][FccGlobalConstant.APPLICABLE_VALIDATION][0].messageKey
          === FccGlobalConstant.INVALID_SWIFT_REGEX) {
           this.controlName.setValidators(Validators.compose([this.currentValidators]));
        }
        this.controlName.updateValueAndValidity();
      }
      if (this.enteredCharCount === 0) {
        this.controlName[this.params][this.rowCounts] = 0;
      } else {
        this.controlName[this.params][this.rowCounts] = rowCount;
      }
  }
}
 }

 processText(input: string, index: number): string {
  const result: string[] = [];
  let currentIndex = 0;

  while (currentIndex < input.length) {
    const breakIndex = currentIndex + index;

    if (breakIndex >= input.length) {
      result.push(input.substring(currentIndex).trim());
      break;
    }

    // Find the nearest space before the break index
    let spaceIndex = input.lastIndexOf(' ', breakIndex);

    // If no space is found, break at the index
    if (spaceIndex <= currentIndex) {
      spaceIndex = breakIndex;
    }

    // Ensure the segment length is within the limit
    if (spaceIndex - currentIndex > index) {
      spaceIndex = currentIndex + index;
    }

    result.push(input.substring(currentIndex, spaceIndex).trim());
    currentIndex = spaceIndex + 1;
  }

  // Join the array into a single string with a newline character
  return result.join('\n');
}

setStyleClass(rowCount, maxrows) {
  const styleClass = this.controlName[this.params][this.styleClass];
  if (this.controlName[this.params][this.fieldSize] === FccGlobalConstant.LENGTH_35) {
    if (rowCount > maxrows) {
      this.el.nativeElement.rows = maxrows;
      this.controlName[this.params][this.rows] = maxrows;
      this.controlName[this.params][this.styleClass] = `${styleClass} indented-text-area-field-35-with-scrollbar`;
    } else {
      this.el.nativeElement.rows = rowCount;
      this.controlName[this.params][this.rows] = rowCount;
      this.controlName[this.params][this.styleClass] = `${styleClass} indented-text-area-field-35`;
    }
  } else if (this.controlName[this.params][this.fieldSize] === FccGlobalConstant.LENGTH_65) {
      const rows = 15;
      if (rowCount > rows) {
        this.el.nativeElement.rows = rows;
        this.controlName[this.params][this.rows] = rows;
        this.controlName[this.params][this.styleClass] = `${styleClass} indented-text-area-field-65-with-scrollbar`;
      } else {
        this.el.nativeElement.rows = rowCount;
        this.controlName[this.params][this.rows] = rowCount;
        this.controlName[this.params][this.styleClass] = `${styleClass} indented-text-area-field-65`;
      }
  } else if (this.controlName[this.params][this.fieldSize] === FccGlobalConstant.LENGTH_64) {
    const rows = 5;
    if (rowCount > rows) {
      this.el.nativeElement.rows = rows;
      this.controlName[this.params][this.rows] = rows;
      this.controlName[this.params][this.styleClass] = `${styleClass} indented-text-area-field-64-with-scrollbar`;
    } else {
      this.el.nativeElement.rows = rowCount;
      this.controlName[this.params][this.rows] = rowCount;
      this.controlName[this.params][this.styleClass] = `${styleClass} indented-text-area-field-64`;
    }
}
 }
 strResultNotSpace() {
  if (this.strResult.indexOf('\n') > -1 || this.strResult.indexOf('\r') > -1) {
    const strInputArray = this.strResult.split('\n');
    let k = 0;
    for (let i = 0; i < strInputArray.length - 1; i++) {
        const strInputText = strInputArray[i];
        this.enteredCharCount += ((Math.trunc(strInputText.length / this.definedCols)) + 1) * this.cols;
        k++;
    }
    if (k === strInputArray.length - 1) {
      this.enteredCharCount += strInputArray[k].length;
    }
  } else {
    this.enteredCharCount = this.strResult.length;
  }
 }
 getCharCount() {
  this.enteredCharCount = this.strResult.length;
 }

 validateTextAreaOnLoad() {
  const currentValidators = this.controlName.validator;
  if (this.controlName.hasError('rowCountExceeded')) {
    // this.controlName.markAsDirty();
    // this.controlName.markAsTouched();
    this.controlName.setValidators(Validators.compose([currentValidators, rowCountExceeded(this.totalRowCount, this.maxRows)]));
    // this.controlName.setValidators([rowCountExceeded(this.totalRowCount, this.maxRows)]);
    // this.controlName.setErrors({ rowCountExceeded: {enteredRow: this.totalRowCount, maxRows: this.maxRows} });
    this.controlName.markAsDirty();
    this.controlName.markAsTouched();
    this.controlName.updateValueAndValidity();
  } else if (this.controlName.hasError('rowCountMoreThanAllowed')) {
    this.controlName.markAsDirty();
    this.controlName.markAsTouched();
    this.controlName.setValidators(Validators.compose(
      [currentValidators, rowCountMoreThanAllowed(this.totalRowCount, this.maxRows, this.cols)]));
    // this.controlName.setValidators([rowCountMoreThanAllowed(this.totalRowCount, this.maxRows, this.cols)]);
    // this.controlName.setErrors(
    //  { rowCountMoreThanAllowed:{enteredRow: this.totalRowCount, maxRows: this.maxRows, charPerRow: this.cols}});
    this.controlName.markAsDirty();
    this.controlName.markAsTouched();
    this.controlName.updateValueAndValidity();
  }
}

}
