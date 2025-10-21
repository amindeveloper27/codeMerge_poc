import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientUtGeneralDetailsComponent } from './client-ut-general-details.component';

describe('ClientUtGeneralDetailsComponent', () => {
  let component: ClientUtGeneralDetailsComponent;
  let fixture: ComponentFixture<ClientUtGeneralDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientUtGeneralDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientUtGeneralDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
