import { TestBed } from '@angular/core/testing';

import { ClientFormSubmitService } from './client-form-submit.service';

describe('ClientFormSubmitService', () => {
  let service: ClientFormSubmitService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ClientFormSubmitService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
