import { ComponentFixture, TestBed } from '@angular/core/testing';

import { BillServiceGeneralDetailsComponent } from './bills-general-detail.component';

describe('BillsGeneralDetailComponent', () => {
  let component: BillServiceGeneralDetailsComponent;
  let fixture: ComponentFixture<BillServiceGeneralDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ BillServiceGeneralDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(BillServiceGeneralDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
