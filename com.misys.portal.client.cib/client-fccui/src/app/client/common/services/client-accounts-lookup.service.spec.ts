import { TestBed } from '@angular/core/testing';

import { ClientAccountsLookupService } from './client-accounts-lookup.service';

describe('ClientAccountsLookupService', () => {
  let service: ClientAccountsLookupService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ClientAccountsLookupService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
