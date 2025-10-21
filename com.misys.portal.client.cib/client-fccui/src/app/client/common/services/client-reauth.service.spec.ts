import { TestBed } from '@angular/core/testing';

import { ClientReauthService } from './client-reauth.service';

describe('ClientReauthService', () => {
  let service: ClientReauthService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ClientReauthService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
