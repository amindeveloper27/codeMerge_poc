import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientTermAndConditionDetailsComponent } from './client-term-and-condition-details.component';

describe('ClientTermAndConditionDetailsComponent', () => {
  let component: ClientTermAndConditionDetailsComponent;
  let fixture: ComponentFixture<ClientTermAndConditionDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientTermAndConditionDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientTermAndConditionDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
