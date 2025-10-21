import { ComponentFixture, TestBed } from '@angular/core/testing';

import { QuickLoanRepricingComponent } from './quick-repricing.component';

describe('QuickLoanRepricingComponent', () => {
  let component: QuickLoanRepricingComponent;
  let fixture: ComponentFixture<QuickLoanRepricingComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ QuickLoanRepricingComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(QuickLoanRepricingComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});