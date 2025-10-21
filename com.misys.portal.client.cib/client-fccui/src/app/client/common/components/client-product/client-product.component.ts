import { Component } from '@angular/core';
import { ProductComponent } from 'fccui';

@Component({
  selector: 'app-client-product',
  templateUrl: './client-product.component.html',
  styleUrls: ['./client-product.component.scss']
})
export class ClientProductComponent extends ProductComponent {

  ngOnInit(): void {
    super.ngOnInit();
  }
}
