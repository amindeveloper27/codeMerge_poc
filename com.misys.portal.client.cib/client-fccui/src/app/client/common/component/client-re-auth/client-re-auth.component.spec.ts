import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientReAuthComponent } from './client-re-auth.component';

describe('ClientReAuthComponent', () => {
  let component: ClientReAuthComponent;
  let fixture: ComponentFixture<ClientReAuthComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientReAuthComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientReAuthComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
