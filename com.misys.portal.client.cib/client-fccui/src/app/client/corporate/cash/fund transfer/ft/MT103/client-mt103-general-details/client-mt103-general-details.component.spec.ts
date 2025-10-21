import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientMt103GeneralDetailsComponent } from './client-mt103-general-details.component';

describe('ClientMt103GeneralDetailsComponent', () => {
  let component: ClientMt103GeneralDetailsComponent;
  let fixture: ComponentFixture<ClientMt103GeneralDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientMt103GeneralDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientMt103GeneralDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
