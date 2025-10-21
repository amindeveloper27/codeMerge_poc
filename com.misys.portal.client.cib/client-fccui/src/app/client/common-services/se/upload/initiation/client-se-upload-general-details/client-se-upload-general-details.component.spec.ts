import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientSeUploadGeneralDetailsComponent } from './client-se-upload-general-details.component';

describe('ClientSeUploadGeneralDetailsComponent', () => {
  let component: ClientSeUploadGeneralDetailsComponent;
  let fixture: ComponentFixture<ClientSeUploadGeneralDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientSeUploadGeneralDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientSeUploadGeneralDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
