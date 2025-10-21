import { TestBed } from '@angular/core/testing';

import { ClientDynamicContentComponentService } from './client-dynamic-content-component.service';

describe('ClientDynamicContentComponentService', () => {
  let service: ClientDynamicContentComponentService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ClientDynamicContentComponentService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
