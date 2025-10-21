import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class FccConfigurationConstants {

    static SWIFT_Z_CHAR = 'swiftZChar';
    static NON_NUMERIC_CCY_VALIDATOR = 'nonNumericCurrencyValidator';
    static CCY_DECIMAL_PLACES_THREE = 'currencyDecimalplacesThree';
    static CCY_DECIMAL_PLACES_ZERO = 'currencyDecimalplacesZero';

}