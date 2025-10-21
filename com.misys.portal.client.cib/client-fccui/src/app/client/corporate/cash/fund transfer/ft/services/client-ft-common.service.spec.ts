import { TestBed } from '@angular/core/testing';

import { ClientFtCommonService } from './client-ft-common.service';

describe('ClientFtCommonService', () => {
  let service: ClientFtCommonService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ClientFtCommonService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
