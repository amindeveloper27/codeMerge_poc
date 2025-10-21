import { ComponentFixture, TestBed } from '@angular/core/testing';

import { IcFileUploadDialogComponent } from './ic-file-upload-dialog.component';

describe('IcFileUploadDialogComponent', () => {
  let component: IcFileUploadDialogComponent;
  let fixture: ComponentFixture<IcFileUploadDialogComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ IcFileUploadDialogComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(IcFileUploadDialogComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
