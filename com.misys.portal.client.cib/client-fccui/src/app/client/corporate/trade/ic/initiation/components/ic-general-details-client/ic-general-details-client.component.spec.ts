import { ComponentFixture, TestBed } from '@angular/core/testing';

import { IcGeneralDetailsClientComponent } from './ic-general-details-client.component';

describe('IcGeneralDetailsClientComponent', () => {
  let component: IcGeneralDetailsClientComponent;
  let fixture: ComponentFixture<IcGeneralDetailsClientComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ IcGeneralDetailsClientComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(IcGeneralDetailsClientComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
