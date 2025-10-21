import { ComponentFixture, TestBed } from '@angular/core/testing';

import { BillsProductComponent } from './bills-product.component';

describe('BillsProductComponent', () => {
  let component: BillsProductComponent;
  let fixture: ComponentFixture<BillsProductComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ BillsProductComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(BillsProductComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
