import { Component, OnInit } from '@angular/core';
import { GlobalDynamicComponent } from 'fccui';

@Component({
    selector: 'client-dynamic-component-content',
    template: `<ng-container #container></ng-container>`
})
export class ClientDynamicComponent extends GlobalDynamicComponent implements OnInit {

}
