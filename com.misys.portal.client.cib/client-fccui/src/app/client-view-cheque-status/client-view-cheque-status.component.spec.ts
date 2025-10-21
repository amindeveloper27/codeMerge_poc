import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientViewChequeStatusComponent } from './client-view-cheque-status.component';

describe('ClientViewChequeStatusComponent', () => {
  let component: ClientViewChequeStatusComponent;
  let fixture: ComponentFixture<ClientViewChequeStatusComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientViewChequeStatusComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientViewChequeStatusComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
