import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PiddGeneralDetailsComponent } from './pidd-general-details.component';

describe('PiddGeneralDetailsComponent', () => {
  let component: PiddGeneralDetailsComponent;
  let fixture: ComponentFixture<PiddGeneralDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ PiddGeneralDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(PiddGeneralDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
