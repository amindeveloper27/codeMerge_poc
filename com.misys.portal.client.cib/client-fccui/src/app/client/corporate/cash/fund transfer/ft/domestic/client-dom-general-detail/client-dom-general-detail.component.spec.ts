import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientDomGeneralDetailComponent } from './client-dom-general-detail.component';

describe('ClientDomGeneralDetailComponent', () => {
  let component: ClientDomGeneralDetailComponent;
  let fixture: ComponentFixture<ClientDomGeneralDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientDomGeneralDetailComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientDomGeneralDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
