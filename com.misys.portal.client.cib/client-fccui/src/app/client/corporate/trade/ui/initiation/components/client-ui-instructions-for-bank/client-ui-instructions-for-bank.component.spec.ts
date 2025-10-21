import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientUiInstructionsForBankComponent } from './client-ui-instructions-for-bank.component';

describe('ClientUiInstructionsForBankComponent', () => {
  let component: ClientUiInstructionsForBankComponent;
  let fixture: ComponentFixture<ClientUiInstructionsForBankComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientUiInstructionsForBankComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientUiInstructionsForBankComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
