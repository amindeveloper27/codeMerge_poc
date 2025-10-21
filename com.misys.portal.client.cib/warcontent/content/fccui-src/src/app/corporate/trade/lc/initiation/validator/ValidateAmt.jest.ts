import { FormControl } from '@angular/forms';
import {
  validateAmtTwoDecimal,
  validateAmtThreeDecimal,
  validateAmtZeroDecimal,
  invalidTwoDecimalTransferAmt,
  invalidThreeDecimalTransferAmt,
  invalidZeroDecimalTransferAmt,
  invalidTwoDecimalReleaseAmt,
  invalidThreeDecimalReleaseAmt,
  invalidZeroDecimalReleaseAmt,
  validateAmtZeroDecimalEC
} from './ValidateAmt';

describe('ValidateAmt Functions', () => {
  it('should validate amounts with two decimals', () => {
    const control = new FormControl('1,234.56');
    expect(validateAmtTwoDecimal(control)).toBeNull();

    control.setValue('1234.567');
    expect(validateAmtTwoDecimal(control)).toEqual({ decimalvalidator: { parsedDomain: '1234.567' } });
  });

  it('should validate amounts with three decimals', () => {
    const control = new FormControl('1,234.567');
    expect(validateAmtThreeDecimal(control)).toBeNull();

    control.setValue('1234.5678');
    expect(validateAmtThreeDecimal(control)).toEqual({ decimalvalidator: { parsedDomain: '1234.5678' } });
  });

  it('should validate amounts with zero decimals', () => {
    const control = new FormControl('1,234');
    expect(validateAmtZeroDecimal(control)).toBeNull();

    control.setValue('1234.56');
    expect(validateAmtZeroDecimal(control)).toEqual({ decimalvalidator: { parsedDomain: '1234.56' } });
  });

  it('should validate invalid two decimal transfer amounts', () => {
    const control = new FormControl('1,234.56');
    expect(invalidTwoDecimalTransferAmt(control)).toBeNull();

    control.setValue('1234.567');
    expect(invalidTwoDecimalTransferAmt(control)).toEqual({ invalidAmt: true });
  });

  it('should validate invalid three decimal transfer amounts', () => {
    const control = new FormControl('1,234.567');
    expect(invalidThreeDecimalTransferAmt(control)).toBeNull();

    control.setValue('1234.5678');
    expect(invalidThreeDecimalTransferAmt(control)).toEqual({ invalidAmt: true });
  });

  it('should validate invalid zero decimal transfer amounts', () => {
    const control = new FormControl('1,234');
    expect(invalidZeroDecimalTransferAmt(control)).toBeNull();

    control.setValue('1234.56');
    expect(invalidZeroDecimalTransferAmt(control)).toEqual({ invalidAmt: true });
  });

  it('should validate invalid two decimal release amounts', () => {
    const control = new FormControl('1,234.56');
    expect(invalidTwoDecimalReleaseAmt(control)).toBeNull();

    control.setValue('1234.567');
    expect(invalidTwoDecimalReleaseAmt(control)).toEqual({ invalidAmt: true });
  });

  it('should validate invalid three decimal release amounts', () => {
    const control = new FormControl('1,234.567');
    expect(invalidThreeDecimalReleaseAmt(control)).toBeNull();

    control.setValue('1234.5678');
    expect(invalidThreeDecimalReleaseAmt(control)).toEqual({ invalidAmt: true });
  });

  it('should validate invalid zero decimal release amounts', () => {
    const control = new FormControl('1,234');
    expect(invalidZeroDecimalReleaseAmt(control)).toBeNull();

    control.setValue('1234.56');
    expect(invalidZeroDecimalReleaseAmt(control)).toEqual({ invalidAmt: true });
  });

  it('should validate zero decimal EC amounts', () => {
    const control = new FormControl('1,234');
    expect(validateAmtZeroDecimalEC(control)).toBeNull();

    control.setValue('1234.56');
    expect(validateAmtZeroDecimalEC(control)).toEqual({ invalidAmt: true });
  });
});
