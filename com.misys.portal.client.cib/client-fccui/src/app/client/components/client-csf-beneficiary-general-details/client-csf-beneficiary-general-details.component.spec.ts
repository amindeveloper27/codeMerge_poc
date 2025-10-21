import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientCsfBeneficiaryGeneralDetailsComponent } from './client-csf-beneficiary-general-details.component';

describe('ClientCsfBeneficiaryGeneralDetailsComponent', () => {
  let component: ClientCsfBeneficiaryGeneralDetailsComponent;
  let fixture: ComponentFixture<ClientCsfBeneficiaryGeneralDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientCsfBeneficiaryGeneralDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientCsfBeneficiaryGeneralDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
