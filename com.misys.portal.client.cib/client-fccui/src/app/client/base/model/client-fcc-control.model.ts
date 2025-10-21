import { TranslateService } from "@ngx-translate/core";
import { FCCFormControl, FccGlobalConstant } from "fccui";

export class ClientFCCFormControl extends FCCFormControl {

    getValidationMessages() {
        let messages: string[] = super.getValidationMessages();
        if (this.errors) {
            for (const errorName in this.errors) {
                switch (errorName) {
                    case 'customErrorMessage':
                        const defaultErrorMessage1 = `${this.translate.instant('invalidField', {
                            field: this.params[FccGlobalConstant.LABEL],
                            error: errorName
                        })}`
                        if (messages.includes(defaultErrorMessage1) && Object.keys(this.errors).length === 1) {
                            messages = [];
                        }
                        if (this.errors[errorName]?.errorMessage) {
                            messages.push(this.errors[errorName].errorMessage);
                        }
                        break;
                }
            }
        }
        return messages
    }
}

export abstract class ClientFCCMVFormControl extends ClientFCCFormControl {
    options: {
        value: string, label: string, id?: string, readonly?: boolean,
        checked?: boolean, layout_Class?: string, valueStyleClass?: string
    }[] = [];
    sectionHeader: string;

    constructor(fieldType: string, id: string, translate: TranslateService, value: any, params: {} = {}, pdfParams?: {}) {
        super(fieldType, id, translate, value, params, pdfParams);
        this.options = params[FccGlobalConstant.OPTIONS];
        this.sectionHeader = params[FccGlobalConstant.SECTION_HEADER];
    }

    updateOptions() {
        this.options = this.params[FccGlobalConstant.OPTIONS];
    }
}