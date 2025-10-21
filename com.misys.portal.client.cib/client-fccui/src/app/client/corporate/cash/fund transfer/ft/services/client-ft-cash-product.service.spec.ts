import { TestBed } from '@angular/core/testing';

import { ClientFtCashProductService } from './client-ft-cash-product.service';

describe('ClientFtCashProductService', () => {
  let service: ClientFtCashProductService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ClientFtCashProductService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
