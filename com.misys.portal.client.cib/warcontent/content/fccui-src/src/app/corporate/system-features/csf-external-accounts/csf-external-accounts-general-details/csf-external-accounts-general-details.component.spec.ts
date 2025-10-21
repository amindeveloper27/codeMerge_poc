import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CsfExternalAccountsGeneralDetailsComponent } from './csf-external-accounts-general-details.component';

describe('CsfExternalAccountsGeneralDetailsComponent', () => {
  let component: CsfExternalAccountsGeneralDetailsComponent;
  let fixture: ComponentFixture<CsfExternalAccountsGeneralDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ CsfExternalAccountsGeneralDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CsfExternalAccountsGeneralDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
