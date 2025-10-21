import { TestBed } from '@angular/core/testing';

import { ClientGraphService } from './client-graph.service';

describe('ClientGraphService', () => {
  let service: ClientGraphService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ClientGraphService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
