import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PicoProductComponent } from './pico-product.component';

describe('PiddProductComponent', () => {
  let component: PicoProductComponent;
  let fixture: ComponentFixture<PicoProductComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ PicoProductComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(PicoProductComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});