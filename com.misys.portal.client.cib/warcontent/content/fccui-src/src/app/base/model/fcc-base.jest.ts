import { FCCBase } from './fcc-base';

describe('FCCBase', () => {
    let fccBase: FCCBase;

    beforeEach(() => {
        fccBase = new FCCBase();
    });

    describe('addAmendLabelIcon', () => {
        it('should handle array or object fields correctly', () => {
            const control = {
                value: [],
                params: {
                    previousCompareValue: [],
                },
            };
            const form = {};

            jest.spyOn(fccBase, 'isArrayOrObjectField').mockReturnValue(true);
            jest.spyOn(fccBase, 'patchFieldParameters');

            fccBase.addAmendLabelIcon(control, form);

            expect(fccBase.isArrayOrObjectField).toHaveBeenCalledWith(control, control.value, control.params.previousCompareValue, form);
            expect(fccBase.patchFieldParameters).not.toHaveBeenCalled();
        });

        it('should handle grouphead fields correctly', () => {
            const control = {
                value: 'test',
                params: {
                    grouphead: 'group1',
                },
            };
            const form = {
                group1: {
                    key: 'group1',
                },
            };

            jest.spyOn(fccBase, 'isArrayOrObjectField').mockReturnValue(false);
            jest.spyOn(fccBase, 'groupAmendLabel');

            fccBase.addAmendLabelIcon(control, form);

            expect(fccBase.groupAmendLabel).toHaveBeenCalledWith(control, control.value, form, form.group1);
        });

        it('should set isAmendedLabel to true when conditions are met', () => {
            const control = {
                value: 'newValue',
                params: {
                    isEmptyField: true,
                    previousCompareValue: 'oldValue',
                },
            };
            const form = {};

            jest.spyOn(fccBase, 'isArrayOrObjectField').mockReturnValue(false);
            jest.spyOn(fccBase, 'patchFieldParameters');

            fccBase.addAmendLabelIcon(control, form);

            expect(fccBase.patchFieldParameters).toHaveBeenCalledWith(control, { isAmendedLabel: true });
        });

        it('should set infoIcon to true when conditions are met', () => {
            const control = {
                value: 'newValue',
                params: {
                    previousCompareValue: 'oldValue',
                    groupHeaderForLabel: 'header1',
                },
            };
            const form = {
                header1: {},
            };

            jest.spyOn(fccBase, 'isArrayOrObjectField').mockReturnValue(false);
            jest.spyOn(fccBase, 'patchFieldParameters');

            fccBase.addAmendLabelIcon(control, form);

            expect(fccBase.patchFieldParameters).toHaveBeenCalledWith(form.header1, { infoIcon: true, infolabel: 'AMENDED' });
        });

        it('should set infoIcon to false when conditions are not met', () => {
            const control = {
                value: 'sameValue',
                params: {
                    previousCompareValue: 'sameValue',
                    groupHeaderForLabel: 'header1',
                },
            };
            const form = {
                header1: {},
            };

            jest.spyOn(fccBase, 'isArrayOrObjectField').mockReturnValue(false);
            jest.spyOn(fccBase, 'patchFieldParameters');

            fccBase.addAmendLabelIcon(control, form);

            expect(fccBase.patchFieldParameters).toHaveBeenCalledWith(form.header1, { infoIcon: false, isAmendedLabel: false });
        });
    });
});