import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Mt101GeneralDetailsComponent } from './mt101-general-details.component';

describe('Mt101GeneralDetailsComponent', () => {
  let component: Mt101GeneralDetailsComponent;
  let fixture: ComponentFixture<Mt101GeneralDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ Mt101GeneralDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(Mt101GeneralDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
