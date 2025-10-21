import { TestBed } from '@angular/core/testing';

import { ClientPdfGeneratorService } from './client-pdf-generator.service';

describe('ClientPdfGeneratorService', () => {
  let service: ClientPdfGeneratorService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ClientPdfGeneratorService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
