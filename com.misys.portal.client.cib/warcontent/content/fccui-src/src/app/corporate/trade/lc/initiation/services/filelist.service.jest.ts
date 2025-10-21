import { TestBed } from '@angular/core/testing';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { FilelistService } from './filelist.service';
import { FccGlobalConstantService } from '../../../../../common/core/fcc-global-constant.service';
import { FileMap } from './mfile';
import { BankFileMap } from './bankmfile';
import { ELMT700FileMap } from './elMT700mfile';
import { DocumentDetailsMap } from './documentmdetails';

describe('FilelistService', () => {
  let service: FilelistService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule],
      providers: [FccGlobalConstantService]
    });
    service = TestBed.inject(FilelistService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });

  it('should push files to fileMap', () => {
    const file = new File(['content'], 'test.txt');
    service.pushFiles(file, 'test.txt', 'Test Title', 'type', 'path', '100KB', 'attachID', 'docId', 'id', 'eventId', '2023-01-01');
    expect(service.getList().length).toBe(1);
  });

  it('should reset fileMap', () => {
    const file = new File(['content'], 'test.txt');
    service.pushFiles(file, 'test.txt', 'Test Title', 'type', 'path', '100KB', 'attachID', 'docId', 'id', 'eventId', '2023-01-01');
    service.resetList();
    expect(service.getList().length).toBe(0);
  });

  it('should add file to fileIdMap', () => {
    const fileMap = new FileMap(new File(['content'], 'test.txt'), 'test.txt', 'Test Title', 'type', 
    'path', '100KB', 'attachID', 'docId', 'id', 'eventId', '2023-01-01');
    service.addFileIdToMap(fileMap);
    expect(service.getFileById('attachID')).toEqual(fileMap);
  });

  it('should reset bankFileMap', () => {
    const bankFileMap = new BankFileMap(new File(['content'], 'bank.txt'), 'bank.txt', 'Bank Title', 
    'type', 'path', '200KB', 'attachID', 'docId', 'id', 'eventId', '2023-01-01');
    service.pushBankFile(bankFileMap);
    service.resetBankList();
    expect(service.getBankList().length).toBe(0);
  });

  it('should reset elMT700FileMap', () => {
    const elMT700FileMap = new ELMT700FileMap(new File(['content'], 'elmt700.txt'), 
    'elmt700.txt', 'ELMT700 Title', 'type', 'path', '300KB', 'attachID', 'docId', 'id', 'eventId', '2023-01-01');
    service.pushELMT700File(elMT700FileMap);
    service.resetELMT700List();
    expect(service.getELMT700List().length).toBe(0);
  });

  it('should push document details to documentDetailsMap', () => {
    const documentDetailsMap = new DocumentDetailsMap('docId', 'docName', 
        'docType', 'docPath',null,null,null,null,null,null,null);
    service.pushDocumentDetailsMap(documentDetailsMap);
    expect(service.getDocumentList().length).toBe(1);
  });

  it('should reset documentDetailsMap', () => {
    const documentDetailsMap = new DocumentDetailsMap('docId', 'docName', 
        'docType', 'docPath',null,null,null,null,null,null,null);
    service.pushDocumentDetailsMap(documentDetailsMap);
    service.resetDocumentList();
    expect(service.getDocumentList().length).toBe(0);
  });

  it('should set and get retrievedFileMap', () => {
    const fileMap = new FileMap(new File(['content'], 'test.txt'), 'test.txt', 
    'Test Title', 'type', 'path', '100KB', 'attachID', 'docId', 'id', 'eventId', '2023-01-01');
    service.setRetrievedFileMap([fileMap]);
    expect(service.getRetrievedFileMap().length).toBe(1);
  });

  it('should reset retrievedFileMap', () => {
    const fileMap = new FileMap(new File(['content'], 'test.txt'), 'test.txt', 
    'Test Title', 'type', 'path', '100KB', 'attachID', 'docId', 'id', 'eventId', '2023-01-01');
    service.setRetrievedFileMap([fileMap]);
    service.resetRetrievedFileMap();
    expect(service.getRetrievedFileMap().length).toBe(0);
  });
});
