import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CsfExternalAccountsProductComponent } from './csf-external-accounts-product.component';

describe('CsfExternalAccountsProductComponent', () => {
  let component: CsfExternalAccountsProductComponent;
  let fixture: ComponentFixture<CsfExternalAccountsProductComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ CsfExternalAccountsProductComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CsfExternalAccountsProductComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
