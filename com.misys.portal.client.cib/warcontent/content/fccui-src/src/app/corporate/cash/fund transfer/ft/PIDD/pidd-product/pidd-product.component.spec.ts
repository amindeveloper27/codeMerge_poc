import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PiddProductComponent } from './pidd-product.component';

describe('PiddProductComponent', () => {
  let component: PiddProductComponent;
  let fixture: ComponentFixture<PiddProductComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ PiddProductComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(PiddProductComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
