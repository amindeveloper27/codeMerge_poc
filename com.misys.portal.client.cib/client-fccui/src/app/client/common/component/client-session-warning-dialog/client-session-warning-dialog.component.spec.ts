import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientSessionWarningDialogComponent } from './client-session-warning-dialog.component';

describe('ClientSessionWarningDialogComponent', () => {
  let component: ClientSessionWarningDialogComponent;
  let fixture: ComponentFixture<ClientSessionWarningDialogComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientSessionWarningDialogComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientSessionWarningDialogComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
