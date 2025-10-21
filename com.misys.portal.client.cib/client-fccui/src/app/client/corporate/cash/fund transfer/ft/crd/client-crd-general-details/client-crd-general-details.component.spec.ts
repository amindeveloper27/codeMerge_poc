import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientCrdGeneralDetailsComponent } from './client-crd-general-details.component';

describe('ClientCrdGeneralDetailsComponent', () => {
  let component: ClientCrdGeneralDetailsComponent;
  let fixture: ComponentFixture<ClientCrdGeneralDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientCrdGeneralDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientCrdGeneralDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
