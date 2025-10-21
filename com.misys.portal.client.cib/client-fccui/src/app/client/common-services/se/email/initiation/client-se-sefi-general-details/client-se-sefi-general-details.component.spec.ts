import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientSeSefiGeneralDetailsComponent } from './client-se-sefi-general-details.component';

describe('ClientSeSefiGeneralDetailsComponent', () => {
  let component: ClientSeSefiGeneralDetailsComponent;
  let fixture: ComponentFixture<ClientSeSefiGeneralDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientSeSefiGeneralDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientSeSefiGeneralDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
