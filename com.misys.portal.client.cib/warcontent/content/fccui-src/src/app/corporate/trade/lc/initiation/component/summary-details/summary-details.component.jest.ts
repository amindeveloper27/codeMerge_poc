import { SummaryDetailsComponent } from './summary-details.component';
import { TranslateService } from '@ngx-translate/core';
import { FccGlobalConstant } from '../../../../../../../app/common/core/fcc-global-constants';

describe('SummaryDetailsComponent - amendAccordionValues', () => {
  let component: SummaryDetailsComponent;
  let mockTranslateService: Partial<TranslateService>;

  beforeEach(() => {
    mockTranslateService = {
      instant: jest.fn((key: string) => key), // Mock translation function
    };

    component = new SummaryDetailsComponent(
      null, // 1
      mockTranslateService as TranslateService, // 2
      null, // 3
      null, // 4
      null, // 5
      null, // 6
      null, // 7
      null, // 8
      null, // 9
      null, // 10
      null, // 11
      null, // 12
      null, // 13
      null, // 14
      null, // 15
      null, // 16
      null, // 17
      null, // 18
      null, // 19
      null, // 20
      null, // 21
      null, // 22
      null, // 23
      null, // 24
      null, // 25
      null, // 26
      null, // 27
      null, // 28
      null, // 29
      null, // 30
      null, // 31
      null, // 32
      null, // 33
      null, // 34
      null, // 35
      null  // 36
    );
  });

  //Amend accordion values
  it('should set styles and values when masterVal and tnxVal are equal', () => {
    const masterVal = 'Test Value';
    const tnxVal = 'Test Value';

    component.amendAccordionValues(masterVal, tnxVal, 'sectionName', 'fieldName');

    expect(component.masterAccordionVal).toBe(masterVal);
    expect(component.tnxAccordionVal).toBe(FccGlobalConstant.EMPTY_STRING);
    expect(component.amendStyle).toBe('valueAccordionStyle');
    expect(component.amendTnxStyle).toBe('valueAccordionStyle');
  });

  it('should set styles and values when masterVal and tnxVal are different', () => {
    const masterVal = 'Master Value';
    const tnxVal = 'Transaction Value';

    component.amendAccordionValues(masterVal, tnxVal, 'sectionName', 'fieldName');

    expect(component.masterAccordionVal).toBe(masterVal);
    expect(component.tnxAccordionVal).toBe(tnxVal);
    expect(component.amendStyle).toBe('masterAccordionStyle');
    expect(component.amendTnxStyle).toBe('tnxAccordionStyle');
  });

  it('should set styles and values when masterVal is empty and tnxVal is not empty', () => {
    const masterVal = FccGlobalConstant.EMPTY_STRING;
    const tnxVal = 'Transaction Value';

    component.amendAccordionValues(masterVal, tnxVal, 'sectionName', 'fieldName');

    expect(component.masterAccordionVal).toBe('summarymasterempty');
    expect(component.tnxAccordionVal).toBe(tnxVal);
    expect(component.amendStyle).toBe('masterAccordionStyle');
    expect(component.amendTnxStyle).toBe('tnxAccordionStyle');
    expect(mockTranslateService.instant).toHaveBeenCalledWith('summarymasterempty');
  });

  it('should set styles and values when both masterVal and tnxVal are empty', () => {
    const masterVal = FccGlobalConstant.EMPTY_STRING;
    const tnxVal = FccGlobalConstant.EMPTY_STRING;

    component.amendAccordionValues(masterVal, tnxVal, 'sectionName', 'fieldName');

    expect(component.masterAccordionVal).toBe('summarymasterempty');
    expect(component.tnxAccordionVal).toBe(FccGlobalConstant.EMPTY_STRING);
    expect(component.amendStyle).toBe('valueAccordionStyle');
    expect(component.amendTnxStyle).toBe('valueAccordionStyle');
    expect(mockTranslateService.instant).toHaveBeenCalledWith('summarymasterempty');
  });

  it('should replace <br> with newline characters in masterVal', () => {
    const masterVal = 'Line1<br>Line2';
    const tnxVal = 'Line1\nLine2';

    component.amendAccordionValues(masterVal, tnxVal, 'sectionName', 'fieldName');

    expect(component.masterAccordionVal).toBe('Line1\nLine2');
  });
});