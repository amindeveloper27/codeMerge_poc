import { ComponentFixture, TestBed } from '@angular/core/testing';

import { IcAmountDetailsComponent } from './ic-amount-details.component';

describe('IcAmountDetailsComponent', () => {
  let component: IcAmountDetailsComponent;
  let fixture: ComponentFixture<IcAmountDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ IcAmountDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(IcAmountDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
