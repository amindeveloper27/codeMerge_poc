import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientReviewTransactionDetailsComponent } from './client-review-transaction-details.component';

describe('ClientReviewTransactionDetailsComponent', () => {
  let component: ClientReviewTransactionDetailsComponent;
  let fixture: ComponentFixture<ClientReviewTransactionDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientReviewTransactionDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientReviewTransactionDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
