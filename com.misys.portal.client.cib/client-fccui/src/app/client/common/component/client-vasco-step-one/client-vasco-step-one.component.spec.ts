import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientVascoStepOneComponent } from './client-vasco-step-one.component';

describe('ClientVascoStepOneComponent', () => {
  let component: ClientVascoStepOneComponent;
  let fixture: ComponentFixture<ClientVascoStepOneComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientVascoStepOneComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientVascoStepOneComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
