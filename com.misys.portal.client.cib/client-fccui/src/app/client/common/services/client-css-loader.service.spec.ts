import { TestBed } from '@angular/core/testing';

import { ClientCssLoaderService } from './client-css-loader.service';

describe('ClientCssLoaderService', () => {
  let service: ClientCssLoaderService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ClientCssLoaderService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
