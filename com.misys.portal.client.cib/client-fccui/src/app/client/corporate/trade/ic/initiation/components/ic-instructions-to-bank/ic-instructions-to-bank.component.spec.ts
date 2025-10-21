import { ComponentFixture, TestBed } from '@angular/core/testing';

import { IcInstructionsToBankComponent } from './ic-instructions-to-bank.component';

describe('IcInstructionsToBankComponent', () => {
  let component: IcInstructionsToBankComponent;
  let fixture: ComponentFixture<IcInstructionsToBankComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ IcInstructionsToBankComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(IcInstructionsToBankComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
