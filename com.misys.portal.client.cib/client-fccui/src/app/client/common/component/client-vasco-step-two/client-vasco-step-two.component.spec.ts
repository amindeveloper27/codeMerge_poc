import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientVascoStepTwoComponent } from './client-vasco-step-two.component';

describe('ClientVascoStepTwoComponent', () => {
  let component: ClientVascoStepTwoComponent;
  let fixture: ComponentFixture<ClientVascoStepTwoComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientVascoStepTwoComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientVascoStepTwoComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
