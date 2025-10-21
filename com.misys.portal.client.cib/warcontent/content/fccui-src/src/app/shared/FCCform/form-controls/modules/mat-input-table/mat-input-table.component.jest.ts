import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MatInputTableComponent } from './mat-input-table.component';
import { CustomMatPaginatorIntl } from './mat-input-table.module';

describe('MatInputTableComponent', () => {
  let component: MatInputTableComponent;
  let fixture: ComponentFixture<MatInputTableComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ MatInputTableComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MatInputTableComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

describe('CustomMatPaginatorIntl', () => {
  let paginatorIntl: CustomMatPaginatorIntl;

  beforeEach(() => {
    paginatorIntl = new CustomMatPaginatorIntl();
  });

  it('should return "0 of 0" when length is 0', () => {
    expect(paginatorIntl.getRangeLabel(0, 10, 0)).toBe('0 of 0');
  });

  it('should return LTR label when langDir is not rtl', () => {
    localStorage.setItem('langDir', 'ltr');
    expect(paginatorIntl.getRangeLabel(1, 10, 50)).toBe('11 - 20 of 50');
  });

  it('should return RTL label when langDir is rtl', () => {
    localStorage.setItem('langDir', 'rtl');
    expect(paginatorIntl.getRangeLabel(1, 10, 50)).toBe('50 of 20 - 11');
  });
});
