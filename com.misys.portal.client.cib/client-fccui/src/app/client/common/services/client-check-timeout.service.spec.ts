import { TestBed } from '@angular/core/testing';

import { ClientCheckTimeoutService } from './client-check-timeout.service';

describe('ClientCheckTimeoutService', () => {
  let service: ClientCheckTimeoutService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ClientCheckTimeoutService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
