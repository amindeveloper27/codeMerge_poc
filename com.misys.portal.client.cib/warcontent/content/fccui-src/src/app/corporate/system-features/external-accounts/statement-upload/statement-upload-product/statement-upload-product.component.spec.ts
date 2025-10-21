import { ComponentFixture, TestBed } from '@angular/core/testing';

import { StatementUploadProductComponent } from './statement-upload-product.component';

describe('StatementUploadProductComponent', () => {
  let component: StatementUploadProductComponent;
  let fixture: ComponentFixture<StatementUploadProductComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ StatementUploadProductComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(StatementUploadProductComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
