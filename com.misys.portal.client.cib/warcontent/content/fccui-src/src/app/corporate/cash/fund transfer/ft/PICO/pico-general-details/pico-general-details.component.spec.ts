import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PicoGeneralDetailsComponent } from './pico-general-details.component';

describe('PiddGeneralDetailsComponent', () => {
  let component: PicoGeneralDetailsComponent;
  let fixture: ComponentFixture<PicoGeneralDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ PicoGeneralDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(PicoGeneralDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});