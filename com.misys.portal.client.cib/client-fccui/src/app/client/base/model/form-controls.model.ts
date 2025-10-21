import { TranslateService } from "@ngx-translate/core";
import { ClientFCCFormControl, ClientFCCMVFormControl } from "./client-fcc-control.model";

export class ClientDropdownFormControl extends ClientFCCMVFormControl {
    constructor(id: string, value: any, translate: TranslateService, params: {} = {}, pdfParams?: {}) {
        super('input-dropdown', id, value, translate, params, pdfParams);
    }
}

export class ClientInputTextControl extends ClientFCCFormControl {
    constructor(id: string, value: any, translate: TranslateService, params: {} = {}, pdfParams?: {}) {
        super('input-text', id, value, translate, params, pdfParams, pdfParams);
    }
}