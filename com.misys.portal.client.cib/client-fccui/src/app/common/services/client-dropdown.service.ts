import { Injectable } from '@angular/core';
import { FCCFormGroup, DropDownAPIService,FccGlobalConstant } from 'fccui';

@Injectable({
    providedIn: 'root'
})
export class ClientDropDownAPIService extends DropDownAPIService {

    constructor() { super() }



    getInputDropdownValue(options: any[], fieldName: string, form: FCCFormGroup): string {

        //to check if it's about issuer reference
        if(fieldName == FccGlobalConstant.ISSUER_REF_LIST) {
            return this.getInputDropdownValueCustom(options,fieldName,form);
        }

        if (!options || options.length === 0) {
            return '';
        }
        let val = form.get(fieldName).value ?
            form.get(fieldName).value : options[0].value;
        let flag = false;
        options.forEach(e => {
            if (e.value === val) {
                flag = true;
            }
        });
        if (!flag) {
            val = options[0].value;
        }
        return val;
    }

    /**
     * the custom code... 
     * @param options 
     * @param fieldName 
     * @param form 
     * @returns 
     */
    getInputDropdownValueCustom(options: any[], fieldName: string, form: FCCFormGroup): string {
     //ec: issuerReferenceList
     //lc: issuerReferenceList
     //sg: FccGlobalConstant.ISSUER_REF_LIST  --issuerReferenceList
     //si: FccGlobalConstant.ISSUER_REFERENCE_LIST, --issuerReferenceList
     //tf: issuerReferenceList
     //ui: issuerReferenceList



        if (!options || options.length === 0) {
            return '';
        }
        let val = form.get(fieldName).value ?
            form.get(fieldName).value : ((options.length == 1)? options[0].value: ''); //just response with empty, but for the only one sceario, add as default, logic changed as there is an error if there is only one reference
        let flag = false;
        options.forEach(e => {
            if (e.value === val) {
                flag = true;
            }
        });
        if (!flag) {
            val = ((options.length == 1)? options[0].value: ''); //just response with empty, but for the only one sceario, add as default, logic changed as there is an error if there is only one reference
        }
        return val;
    }

}
