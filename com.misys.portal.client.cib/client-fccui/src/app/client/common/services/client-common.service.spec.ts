import { TestBed } from '@angular/core/testing';

import { ClientCommonService } from './client-common.service';

describe('ClientCommonService', () => {
  let service: ClientCommonService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ClientCommonService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
