import { ComponentFixture, TestBed } from '@angular/core/testing';

import { IcDrawerDraweeComponent } from './ic-drawer-drawee.component';

describe('IcDrawerDraweeComponent', () => {
  let component: IcDrawerDraweeComponent;
  let fixture: ComponentFixture<IcDrawerDraweeComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ IcDrawerDraweeComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(IcDrawerDraweeComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
