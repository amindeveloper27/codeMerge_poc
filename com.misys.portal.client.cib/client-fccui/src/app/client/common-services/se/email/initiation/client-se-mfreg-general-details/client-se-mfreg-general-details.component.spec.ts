import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientSeMfregGeneralDetailsComponent } from './client-se-mfreg-general-details.component';

describe('ClientSeMfregGeneralDetailsComponent', () => {
  let component: ClientSeMfregGeneralDetailsComponent;
  let fixture: ComponentFixture<ClientSeMfregGeneralDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientSeMfregGeneralDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientSeMfregGeneralDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
