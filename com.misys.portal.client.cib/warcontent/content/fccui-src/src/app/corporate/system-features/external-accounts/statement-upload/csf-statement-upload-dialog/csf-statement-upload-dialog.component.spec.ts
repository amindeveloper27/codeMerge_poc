import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CsfStatementUploadDialogComponent } from './csf-statement-upload-dialog.component';

describe('CsfStatementUploadDialogComponent', () => {
  let component: CsfStatementUploadDialogComponent;
  let fixture: ComponentFixture<CsfStatementUploadDialogComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ CsfStatementUploadDialogComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CsfStatementUploadDialogComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
