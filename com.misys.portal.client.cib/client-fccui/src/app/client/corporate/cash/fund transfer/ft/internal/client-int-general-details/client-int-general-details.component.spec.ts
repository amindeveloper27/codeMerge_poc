import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientIntGeneralDetailsComponent } from './client-int-general-details.component';

describe('ClientIntGeneralDetailsComponent', () => {
  let component: ClientIntGeneralDetailsComponent;
  let fixture: ComponentFixture<ClientIntGeneralDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientIntGeneralDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientIntGeneralDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
