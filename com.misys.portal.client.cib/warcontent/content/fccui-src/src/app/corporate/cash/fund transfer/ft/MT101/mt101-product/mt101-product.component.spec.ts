import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Mt101ProductComponent } from './mt101-product.component';

describe('Mt101ProductComponent', () => {
  let component: Mt101ProductComponent;
  let fixture: ComponentFixture<Mt101ProductComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ Mt101ProductComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(Mt101ProductComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
