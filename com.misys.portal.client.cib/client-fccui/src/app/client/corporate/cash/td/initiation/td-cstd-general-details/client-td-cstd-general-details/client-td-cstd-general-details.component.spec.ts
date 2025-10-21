import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientTdCstdGeneralDetailsComponent } from './client-td-cstd-general-details.component';

describe('ClientTdCstdGeneralDetailsComponent', () => {
  let component: ClientTdCstdGeneralDetailsComponent;
  let fixture: ComponentFixture<ClientTdCstdGeneralDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientTdCstdGeneralDetailsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientTdCstdGeneralDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
