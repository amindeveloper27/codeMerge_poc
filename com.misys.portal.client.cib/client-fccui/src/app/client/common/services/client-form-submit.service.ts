import { Injectable } from '@angular/core';
import { CommonService, FormSubmitService } from 'fccui';

@Injectable({
  providedIn: 'root'
})
export class ClientFormSubmitService extends FormSubmitService {

  constructor(protected commonService: CommonService) {
    super(commonService);
     this.seSubProductsListForButtonName.push('MFREG'); 

   }
}
