import { FormGroup, FormControl } from '@angular/forms';
import { AmendCommonService } from './amend-common.service';
import { FccGlobalConstant } from '../../../common/core/fcc-global-constants';

describe('AmendCommonService', () => {
    let service: AmendCommonService;
    let mockStateService: any;
    let mockCommonService: any;
    let mockTabPanelService: any;
    let mockFormAccordionPanelService: any;
    let mockTranslateService: any;

    beforeEach(() => {
        mockStateService = {
            getAmendFormSectionControls: jest.fn(),
            getSectionNames: jest.fn(),
            getSectionData: jest.fn(),
            getSubControl: jest.fn(),
            getSubControlValue: jest.fn(),
            getNonLocalizedTabValue: jest.fn(),
            getValue: jest.fn(),
            getControl: jest.fn(),
            getTabValue: jest.fn(),
        };

        mockCommonService = {
            checkPendingClientBankViewForAmendTnx: jest.fn(),
            isNonEmptyValue: jest.fn(),
        };

        mockTabPanelService = {
            initializeMaps: jest.fn(),
            getTabSectionControlMap: jest.fn(),
        };

        mockFormAccordionPanelService = {
            getAccordionSubSectionListMap: jest.fn(),
        };

        mockTranslateService = {
            instant: jest.fn(),
        };

        service = new AmendCommonService(
            mockCommonService,
            mockTabPanelService,
            mockStateService,
            mockFormAccordionPanelService,
            mockTranslateService
        );
    });

    describe('amendFormFields', () => {
        let form: FormGroup;

        beforeEach(() => {
            form = new FormGroup({
                control1: new FormControl(),
                control2: new FormControl(),
            });
        });

        it('should log a warning and return if amendFormControlsModel is null', () => {
            console.warn = jest.fn();
            mockStateService.getAmendFormSectionControls.mockReturnValue(null);

            service.amendFormFields(form, 'section1');

            expect(console.warn).toHaveBeenCalledWith('No form controls found for section: section1');
        });

        it('should log a warning and return if formControls[sectionName] is undefined', () => {
            console.warn = jest.fn();
            mockStateService.getAmendFormSectionControls.mockReturnValue({ formControls: {} });

            service.amendFormFields(form, 'section1');

            expect(console.warn).toHaveBeenCalledWith('No form controls found for section: section1');
        });

        it('should do nothing if controlList is empty', () => {
            mockStateService.getAmendFormSectionControls.mockReturnValue({
                formControls: { section1: {} },
            });

            service.amendFormFields(form, 'section1');

            expect(mockStateService.getAmendFormSectionControls).toHaveBeenCalled();
        });

        it('should update form controls with rendered values', () => {
            mockStateService.getAmendFormSectionControls.mockReturnValue({
                formControls: {
                    section1: {
                        control1: 'renderedValue1',
                        control2: 'renderedValue2',
                    },
                },
            });

            form.get('control1')[FccGlobalConstant.PARAMS] = {};
            form.get('control2')[FccGlobalConstant.PARAMS] = {};

            service.amendFormFields(form, 'section1');

            expect(form.get('control1')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED]).toEqual('renderedValue1');
            expect(form.get('control2')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED]).toEqual('renderedValue2');
        });

        it('should skip updating if form control does not exist', () => {
            mockStateService.getAmendFormSectionControls.mockReturnValue({
                formControls: {
                    section1: {
                        control3: 'renderedValue3',
                    },
                },
            });

            service.amendFormFields(form, 'section1');

            expect(form.get('control3')).toBeNull();
        });
    });

    describe('setValueFromMasterToPrevious', () => {
        it('should call updateFieldControlPreviousValue for a specific section', () => {
            const updateFieldControlPreviousValueSpy = jest.spyOn(service as any, 'updateFieldControlPreviousValue');
            mockCommonService.checkPendingClientBankViewForAmendTnx.mockReturnValue(true);

            service.setValueFromMasterToPrevious('section1', 'productCode1');

            expect(updateFieldControlPreviousValueSpy).toHaveBeenCalledWith('section1', 'productCode1');
        });

        it('should call updateFieldControlPreviousValue for all sections if sectionName is not provided', () => {
            const updateFieldControlPreviousValueSpy = jest.spyOn(service as any, 'updateFieldControlPreviousValue');
            mockCommonService.checkPendingClientBankViewForAmendTnx.mockReturnValue(true);
            mockStateService.getSectionNames.mockReturnValue(['section1', 'section2']);

            service.setValueFromMasterToPrevious(undefined, 'productCode1');

            expect(updateFieldControlPreviousValueSpy).toHaveBeenCalledWith('section1', 'productCode1');
            expect(updateFieldControlPreviousValueSpy).toHaveBeenCalledWith('section2', 'productCode1');
        });

        it('should not call updateFieldControlPreviousValue if checkPendingClientBankViewForAmendTnx returns false', () => {
            const updateFieldControlPreviousValueSpy = jest.spyOn(service as any, 'updateFieldControlPreviousValue');
            mockCommonService.checkPendingClientBankViewForAmendTnx.mockReturnValue(false);

            service.setValueFromMasterToPrevious('section1', 'productCode1');

            expect(updateFieldControlPreviousValueSpy).not.toHaveBeenCalled();
        });
    });

    describe('handleTenorMaster', () => {
        it('should set EC_PAYMENT_DRAFT_OPTIONS to "02" if inputValNum has a value', () => {
            const form = new FormGroup({
                inputValNum: new FormControl('someValue'),
                [FccGlobalConstant.EC_PAYMENT_DRAFT_OPTIONS]: new FormControl(),
            });

            service.handleTenorMaster(form);

            expect(form.controls[FccGlobalConstant.EC_PAYMENT_DRAFT_OPTIONS].value).toBe('02');
        });

        it('should do nothing if inputValNum does not have a value', () => {
            const form = new FormGroup({
                inputValNum: new FormControl(null),
                [FccGlobalConstant.EC_PAYMENT_DRAFT_OPTIONS]: new FormControl(),
            });

            service.handleTenorMaster(form);

            expect(form.controls[FccGlobalConstant.EC_PAYMENT_DRAFT_OPTIONS].value).toBeNull();
        });
    });


    describe('setInstructionToBankSectionInPDFAmend', () => {
      let pdfDataMock: any;
    
      beforeEach(() => {
        pdfDataMock = {
          get: jest.fn().mockReturnValue({
            controls: {
              [FccGlobalConstant.PRINCIPAL_ACT]: {
                value: { info: 'None', label: '', shortName: '' },
                patchValue: jest.fn(),
                [FccGlobalConstant.PARAMS]: { [FccGlobalConstant.PREVIOUSVALUE]: '' },
              },
              [FccGlobalConstant.FEE_ACT]: {
                value: { info: 'None', label: '', shortName: '' },
                patchValue: jest.fn(),
                [FccGlobalConstant.PARAMS]: { [FccGlobalConstant.PREVIOUSVALUE]: '' },
              },
            },
          }),
        };
      });
    
      it('should handle PRODUCT_LC and update fields correctly', () => {
        service.setInstructionToBankSectionInPDFAmend(pdfDataMock, FccGlobalConstant.PRODUCT_LC);
    
        expect(pdfDataMock.get).toHaveBeenCalledWith(FccGlobalConstant.INSTRUCTIONS_FOR_THE_BANK_ONLY);
        expect(mockTranslateService.instant).toHaveBeenCalledWith(FccGlobalConstant.NOT_ENTERED);
        expect(pdfDataMock.get(FccGlobalConstant.INSTRUCTIONS_FOR_THE_BANK_ONLY)
          .controls[FccGlobalConstant.PRINCIPAL_ACT].patchValue).toHaveBeenCalledWith(FccGlobalConstant.NOT_ENTERED);
      });
    
      it('should handle PRODUCT_SI and update fields correctly', () => {
        service.setInstructionToBankSectionInPDFAmend(pdfDataMock, FccGlobalConstant.PRODUCT_SI);
    
        expect(pdfDataMock.get).toHaveBeenCalledWith(FccGlobalConstant.SI_INSTRUCTIONS_TO_BANK);
        expect(mockTranslateService.instant).toHaveBeenCalledWith(FccGlobalConstant.NOT_ENTERED);
        expect(pdfDataMock.get(FccGlobalConstant.SI_INSTRUCTIONS_TO_BANK)
          .controls[FccGlobalConstant.FEE_ACT].patchValue).toHaveBeenCalledWith(FccGlobalConstant.NOT_ENTERED);
      });
    
      it('should set NOT_ENTERED when isNone is true and previousValue is not empty', () => {
        pdfDataMock.get(FccGlobalConstant.INSTRUCTIONS_FOR_THE_BANK_ONLY)
          .controls[FccGlobalConstant.PRINCIPAL_ACT][FccGlobalConstant.PARAMS][FccGlobalConstant.PREVIOUSVALUE] = 'SomeValue';
    
        service.setInstructionToBankSectionInPDFAmend(pdfDataMock, FccGlobalConstant.PRODUCT_LC);
    
        expect(mockTranslateService.instant).toHaveBeenCalledWith(FccGlobalConstant.NOT_ENTERED);
        expect(pdfDataMock.get(FccGlobalConstant.INSTRUCTIONS_FOR_THE_BANK_ONLY)
          .controls[FccGlobalConstant.PRINCIPAL_ACT].patchValue).toHaveBeenCalledWith(FccGlobalConstant.NOT_ENTERED);
      });
    
      it('should set NOT_ENTERED when isNone is true and previousValue is empty', () => {
        service.setInstructionToBankSectionInPDFAmend(pdfDataMock, FccGlobalConstant.PRODUCT_LC);
    
        expect(mockTranslateService.instant).toHaveBeenCalledWith(FccGlobalConstant.NOT_ENTERED);
        expect(pdfDataMock.get(FccGlobalConstant.INSTRUCTIONS_FOR_THE_BANK_ONLY)
          .controls[FccGlobalConstant.PRINCIPAL_ACT].patchValue).toHaveBeenCalledWith(FccGlobalConstant.NOT_ENTERED);
      });
    
      it('should update control value when isNone is false and previousValue is empty', () => {
        pdfDataMock.get(FccGlobalConstant.INSTRUCTIONS_FOR_THE_BANK_ONLY)
          .controls[FccGlobalConstant.PRINCIPAL_ACT].value = { info: '', label: 'Label', shortName: 'ShortName' };
    
        service.setInstructionToBankSectionInPDFAmend(pdfDataMock, FccGlobalConstant.PRODUCT_LC);
    
        expect(pdfDataMock.get(FccGlobalConstant.INSTRUCTIONS_FOR_THE_BANK_ONLY)
          .controls[FccGlobalConstant.PRINCIPAL_ACT].patchValue).toHaveBeenCalledWith({ info: '', label: 'Label', shortName: 'ShortName' });
      });
    
      it('should handle PRODUCT_BG and update fields correctly', () => {
        pdfDataMock.get = jest.fn().mockReturnValue({
          controls: {
            [FccGlobalConstant.UI_PRINCIPAL_ACT]: {
              value: { info: 'None', label: '', shortName: '' },
              patchValue: jest.fn(),
              [FccGlobalConstant.PARAMS]: { [FccGlobalConstant.PREVIOUSVALUE]: '' },
            },
            [FccGlobalConstant.UI_FEE_ACT]: {
              value: { info: 'None', label: '', shortName: '' },
              patchValue: jest.fn(),
              [FccGlobalConstant.PARAMS]: { [FccGlobalConstant.PREVIOUSVALUE]: '' },
            },
          },
        });
    
        service.setInstructionToBankSectionInPDFAmend(pdfDataMock, FccGlobalConstant.PRODUCT_BG);
    
        expect(pdfDataMock.get).toHaveBeenCalledWith(FccGlobalConstant.UI_INSTRUCTIONS_FOR_BANK);
        expect(mockTranslateService.instant).toHaveBeenCalledWith(FccGlobalConstant.NOT_ENTERED);
        expect(pdfDataMock.get(FccGlobalConstant.UI_INSTRUCTIONS_FOR_BANK)
          .controls[FccGlobalConstant.UI_PRINCIPAL_ACT].patchValue).toHaveBeenCalledWith(FccGlobalConstant.NOT_ENTERED);
      });
    });


    describe('handleAmendPDFDeleteSectionValues', () => {
      let service: AmendCommonService;
      let mockStateService: any;
      let mockTranslateService: any;
    
      beforeEach(() => {
        mockStateService = {
          getSectionNames: jest.fn(),
        };
    
        mockTranslateService = {
          instant: jest.fn(),
        };
    
        service = new AmendCommonService(
          {} as any, // mockCommonService
          {} as any, // mockTabPanelService
          mockStateService,
          {} as any, // mockFormAccordionPanelService
          mockTranslateService
        );
    
        service.amendPdfMapData = new Map();
      });
    
      it('should return early if productCode is not PRODUCT_LC or PRODUCT_SI', () => {
        const pdfData = new Map();
        service.handleAmendPDFDeleteSectionValues(pdfData, 'NON_LC_PRODUCT');
        expect(mockStateService.getSectionNames).not.toHaveBeenCalled();
      });
    
      it('should process sections when productCode is PRODUCT_LC', () => {
        const pdfData = new Map();
        const sectionName = 'section1';
        const fieldName = 'field1';
        const mockFormGroup = {
          controls: {
            [fieldName]: {
              value: '',
              patchValue: jest.fn(),
              [FccGlobalConstant.PARAMS]: {
                [FccGlobalConstant.RENDERED]: false,
                [FccGlobalConstant.PREVIOUSVALUE]: '',
              },
            },
            [FccGlobalConstant.PERIOD_OF_PRESENTATION_TEXT]: {},
            [FccGlobalConstant.PERIOD_OF_PRESENTATION_NO_DAYS]: {},
          },
        };
    
        service.amendPdfMapData.set(sectionName, {
          fieldName: fieldName,
          tnxVal: '',
          masterVal: 'masterValue',
        });
    
        pdfData.set(sectionName, mockFormGroup);
        mockStateService.getSectionNames.mockReturnValue([sectionName]);
        mockTranslateService.instant.mockReturnValue('Not Entered');
    
        service.handleAmendPDFDeleteSectionValues(pdfData, FccGlobalConstant.PRODUCT_LC);
    
        expect(mockStateService.getSectionNames).toHaveBeenCalled();
        expect(mockFormGroup.controls[fieldName][FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED]).toBe(true);
        expect(mockFormGroup.controls[fieldName].patchValue).toHaveBeenCalledWith('Not Entered');
        expect(mockFormGroup.controls[fieldName][FccGlobalConstant.PARAMS][FccGlobalConstant.PREVIOUSVALUE]).toBe(
          'masterValue'
        );
      });
    
      it('should not patch value if tnxVal is not blank', () => {
        const pdfData = new Map();
        const sectionName = 'section1';
        const fieldName = 'field1';
        const mockFormGroup = {
          controls: {
            [fieldName]: {
              value: '',
              patchValue: jest.fn(),
              [FccGlobalConstant.PARAMS]: {
                [FccGlobalConstant.RENDERED]: false,
              },
            },
            [FccGlobalConstant.PERIOD_OF_PRESENTATION_TEXT]: {},
            [FccGlobalConstant.PERIOD_OF_PRESENTATION_NO_DAYS]: {},
          },
        };
    
        service.amendPdfMapData.set(sectionName, {
          fieldName: fieldName,
          tnxVal: 'nonBlankValue',
        });
    
        pdfData.set(sectionName, mockFormGroup);
        mockStateService.getSectionNames.mockReturnValue([sectionName]);
    
        service.handleAmendPDFDeleteSectionValues(pdfData, FccGlobalConstant.PRODUCT_LC);
    
        expect(mockFormGroup.controls[fieldName].patchValue).not.toHaveBeenCalled();
      });
    
      it('should skip processing if sectionName is not NARRATIVE_DETAILS or SI_NARRATIVE_DETAILS', () => {
        const pdfData = new Map();
        const sectionName = 'otherSection';
        const fieldName = 'field1';
        const mockFormGroup = {
          controls: {
            [fieldName]: {
              value: '',
              patchValue: jest.fn(),
              [FccGlobalConstant.PARAMS]: {
                [FccGlobalConstant.RENDERED]: false,
              },
            },
            [FccGlobalConstant.PERIOD_OF_PRESENTATION_TEXT]: {},
            [FccGlobalConstant.PERIOD_OF_PRESENTATION_NO_DAYS]: {},
          },
        };
    
        service.amendPdfMapData.set(sectionName, {
          fieldName: fieldName,
          tnxVal: '',
        });
    
        pdfData.set(sectionName, mockFormGroup);
        mockStateService.getSectionNames.mockReturnValue([sectionName]);
    
        service.handleAmendPDFDeleteSectionValues(pdfData, FccGlobalConstant.PRODUCT_LC);
    
        expect(mockFormGroup.controls[fieldName].patchValue).not.toHaveBeenCalled();
      });
    });

});