import { ComponentFixture, TestBed } from '@angular/core/testing';

import { FacilityOutstandingListingComponent } from './facility-outstanding-listing.component';

describe('FacilityOutstandingListingComponent', () => {
  let component: FacilityOutstandingListingComponent;
  let fixture: ComponentFixture<FacilityOutstandingListingComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ FacilityOutstandingListingComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(FacilityOutstandingListingComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
