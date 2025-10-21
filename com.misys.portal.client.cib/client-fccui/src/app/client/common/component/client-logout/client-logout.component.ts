import { Component } from '@angular/core';
import { UxLogoutComponent } from 'fccui';

@Component({
  selector: 'app-client-logout',
  templateUrl: './client-logout.component.html',
  styleUrls: ['./client-logout.component.scss']
})
export class ClientLogoutComponent extends UxLogoutComponent  {


  ngOnInit(): void {
super.ngOnInit();
  }
}
