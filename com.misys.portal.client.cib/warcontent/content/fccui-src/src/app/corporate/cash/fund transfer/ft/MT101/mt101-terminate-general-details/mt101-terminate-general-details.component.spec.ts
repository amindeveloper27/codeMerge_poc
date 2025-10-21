import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Mt101TerminateGeneralDetailsComponent } from './mt101-terminate-general-details.component';

describe('Mt101TerminateGeneralDetailsComponent', () => {
  let component: Mt101TerminateGeneralDetailsComponent;
  let fixture: ComponentFixture<Mt101TerminateGeneralDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ Mt101TerminateGeneralDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(Mt101TerminateGeneralDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
