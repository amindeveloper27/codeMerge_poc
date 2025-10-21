import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientMt101GeneralDetailsComponent } from './client-mt101-general-details.component';

describe('ClientMt101GeneralDetailsComponent', () => {
  let component: ClientMt101GeneralDetailsComponent;
  let fixture: ComponentFixture<ClientMt101GeneralDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientMt101GeneralDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientMt101GeneralDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
