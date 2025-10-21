import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientAuditTrailsComponent } from './client-audit-trails.component';

describe('ClientAuditTrailsComponent', () => {
  let component: ClientAuditTrailsComponent;
  let fixture: ComponentFixture<ClientAuditTrailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientAuditTrailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientAuditTrailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
