import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientTermsAndConditionComponent } from './client-terms-and-condition.component';

describe('ClientTermsAndConditionComponent', () => {
  let component: ClientTermsAndConditionComponent;
  let fixture: ComponentFixture<ClientTermsAndConditionComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientTermsAndConditionComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientTermsAndConditionComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
