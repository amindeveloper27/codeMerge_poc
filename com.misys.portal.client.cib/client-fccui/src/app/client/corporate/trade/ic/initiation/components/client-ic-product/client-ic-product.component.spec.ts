import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientIcProductComponent } from './client-ic-product.component';

describe('ClientIcProductComponent', () => {
  let component: ClientIcProductComponent;
  let fixture: ComponentFixture<ClientIcProductComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientIcProductComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientIcProductComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
