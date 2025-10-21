import { ComponentFixture, TestBed } from '@angular/core/testing';

import { IcShipmentDetailsComponent } from './ic-shipment-details.component';

describe('IcShipmentDetailsComponent', () => {
  let component: IcShipmentDetailsComponent;
  let fixture: ComponentFixture<IcShipmentDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ IcShipmentDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(IcShipmentDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
