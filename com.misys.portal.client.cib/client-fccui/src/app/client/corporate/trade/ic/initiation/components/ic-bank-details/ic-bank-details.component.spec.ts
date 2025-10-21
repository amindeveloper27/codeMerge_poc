import { ComponentFixture, TestBed } from '@angular/core/testing';

import { IcBankDetailsComponent } from './ic-bank-details.component';

describe('IcBankDetailsComponent', () => {
  let component: IcBankDetailsComponent;
  let fixture: ComponentFixture<IcBankDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ IcBankDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(IcBankDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
