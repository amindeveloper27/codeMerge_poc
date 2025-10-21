import { Injectable } from '@angular/core';
import { ClientMapping } from '../model/client-mapping';
import { DynamicContentComponentService, Mapping } from 'fccui';

@Injectable({
  providedIn: 'root'
})
export class ClientDynamicContentComponentService extends DynamicContentComponentService {
  UnknownDynamicComponent = 'UnknownDynamicComponent';
  
  constructor() {
    super();
  }

  getComponentType(typeName: string) {
    const type = ClientMapping.mappings[typeName] !== undefined ?ClientMapping.mappings[typeName] : Mapping.mappings[typeName] ; /***This will take mapping from client mappings if present else from the core mapping file***/
 
    return type || this.UnknownDynamicComponent;
  }
}
