import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientReviewScreenComponent } from './client-review-screen.component';

describe('ClientReviewScreenComponent', () => {
  let component: ClientReviewScreenComponent;
  let fixture: ComponentFixture<ClientReviewScreenComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientReviewScreenComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientReviewScreenComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
