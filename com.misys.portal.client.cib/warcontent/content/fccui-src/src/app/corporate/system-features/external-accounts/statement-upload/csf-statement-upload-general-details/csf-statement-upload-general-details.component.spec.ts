import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CsfStatementUploadGeneralDetailsComponent } from './csf-statement-upload-general-details.component';

describe('CsfStatementUploadGeneralDetailsComponent', () => {
  let component: CsfStatementUploadGeneralDetailsComponent;
  let fixture: ComponentFixture<CsfStatementUploadGeneralDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ CsfStatementUploadGeneralDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CsfStatementUploadGeneralDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
