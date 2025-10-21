import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientTptGeneralDetailsComponent } from './client-tpt-general-details.component';

describe('ClientTptGeneralDetailsComponent', () => {
  let component: ClientTptGeneralDetailsComponent;
  let fixture: ComponentFixture<ClientTptGeneralDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientTptGeneralDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientTptGeneralDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
