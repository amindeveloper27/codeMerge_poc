import { Injectable } from '@angular/core';
import { GraphColorService } from 'fccui';

@Injectable({
  providedIn: 'root'
})
export class ClientGraphService extends GraphColorService{

  constructor() {
    super();
   }
   firstSetColorArray = [
    '#1e4495',
    '#f5821f',
    '#f3bf92',
    '#6c7da1',
   ]
   secondSetColorArray = [
    '#1e4495',
    '#f5821f',
    '#f3bf92',
    '#6c7da1',
  ]
  colorsList = [ 
     '#1e4495',
    '#f5821f',
    '#f3bf92',
    '#6c7da1',

   ]
}
