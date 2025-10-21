import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientMfGeneralDetailsComponent } from './client-mf-general-details.component';

describe('ClientMfGeneralDetailsComponent', () => {
  let component: ClientMfGeneralDetailsComponent;
  let fixture: ComponentFixture<ClientMfGeneralDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientMfGeneralDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientMfGeneralDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
