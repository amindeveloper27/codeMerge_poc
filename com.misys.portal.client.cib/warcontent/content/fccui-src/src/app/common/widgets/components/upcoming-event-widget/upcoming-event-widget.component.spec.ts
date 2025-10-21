import { ComponentFixture, TestBed } from '@angular/core/testing';

import { UpcomingEventWidgetComponent } from './upcoming-event-widget.component';

describe('UpcomingEventWidgetComponent', () => {
  let component: UpcomingEventWidgetComponent;
  let fixture: ComponentFixture<UpcomingEventWidgetComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ UpcomingEventWidgetComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(UpcomingEventWidgetComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
