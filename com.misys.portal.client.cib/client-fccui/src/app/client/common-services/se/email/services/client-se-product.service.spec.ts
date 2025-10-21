import { TestBed } from '@angular/core/testing';

import { ClientSeProductService } from './client-se-product.service';

describe('ClientSeProductService', () => {
  let service: ClientSeProductService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ClientSeProductService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
