import { TestBed } from '@angular/core/testing';

import { ClientFccTranslationService } from './client-fcc-translation.service';

describe('ClientFccTranslationService', () => {
  let service: ClientFccTranslationService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ClientFccTranslationService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
