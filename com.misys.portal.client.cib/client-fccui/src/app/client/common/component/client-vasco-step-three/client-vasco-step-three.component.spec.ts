import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientVascoStepThreeComponent } from './client-vasco-step-three.component';

describe('ClientVascoStepThreeComponent', () => {
  let component: ClientVascoStepThreeComponent;
  let fixture: ComponentFixture<ClientVascoStepThreeComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientVascoStepThreeComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientVascoStepThreeComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
