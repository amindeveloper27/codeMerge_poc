import { AbstractControl, ValidatorFn } from "@angular/forms";

export function validateIbanNumber(): ValidatorFn {
    return (control: AbstractControl): { [key: string]: any } | null => {
        const allowed = isIBAN(control.value);
        return !allowed ? {'': control.value} : null;
    };
};
export function isIBAN(sIban) {
    if (sIban) {
        return _getIBANchecksum(sIban, null) === 1;
    } else {
        return true;
    }
}

export function _getIBANchecksum(sIban, landcode) {
    var skipChars = ' .-_,/',
        sIbanDigits = '',
        sIbanMixed = '',
        sLCCS = '',
        curChar = '';
    if (sIban.length < 5 || sIban.length > 35) {
        return -1;
    }

    if (landcode == null || landcode === '') {
        sLCCS = sIban.substring(0, 4);
        sIbanMixed = sIban.substring(4, sIban.length) + sLCCS.toUpperCase();
    }
    else {
        sLCCS = landcode + '00';
        sIbanMixed = sIban + sLCCS.toUpperCase();
    }

    for (var i = 0; i < sIbanMixed.length; i++) {
        curChar = sIbanMixed.charAt(i);
        if (!isNaN(Number(curChar))) {
            sIbanDigits += '' + curChar;
        }
        else if (skipChars.indexOf(curChar) > 0) {
            continue;
        }
        else if (curChar.charCodeAt(0) < 65 || curChar.charCodeAt(0) > 90) {
            return -1;
        }
        else {
            sIbanDigits += curChar.charCodeAt(0) - 55;
        }
    }

    return (_largeModulus(sIbanDigits, 97));
}

export function _largeModulus(sNumber, modulus) {
    var i = 0, j = 0, sRebuild = new Array(), r = 0;
    for (i = 0; i < sNumber.length + 6; i += 6) {
        var sItem = sNumber.substring(i, i + 6);
        if (sItem !== '') {
            sRebuild[j++] = sNumber.substring(i, i + 6);
        }
    }
    for (i = 0; i < sRebuild.length; i++) {
        r = Number(r + '' + sRebuild[i]) % modulus;
    }
    return r;
}
