import { TestBed } from '@angular/core/testing';

import { ClientFccGlobalConstantService } from './client-fcc-global-constant.service';

describe('ClientFccGlobalConstantService', () => {
  let service: ClientFccGlobalConstantService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ClientFccGlobalConstantService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
