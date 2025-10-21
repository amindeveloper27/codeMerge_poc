import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientSeProductComponent } from './client-se-product.component';

describe('ClientSeProductComponent', () => {
  let component: ClientSeProductComponent;
  let fixture: ComponentFixture<ClientSeProductComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientSeProductComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientSeProductComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
