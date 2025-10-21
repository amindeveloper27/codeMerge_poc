import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientViewAdvicesComponent } from './client-view-advices.component';

describe('ClientViewAdvicesComponent', () => {
  let component: ClientViewAdvicesComponent;
  let fixture: ComponentFixture<ClientViewAdvicesComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientViewAdvicesComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientViewAdvicesComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
