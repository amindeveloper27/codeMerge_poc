import { Component } from '@angular/core';

@Component({
  selector: 'app-client-terms-and-condition',
  template: `<div class="p-grid entirePage">
  <div class="p-col-12 p-md-12 p-lg-12 left-form header1">
      <div>
          <client-fcc-common-terms-and-condition-details></client-fcc-common-terms-and-condition-details>
      </div>
  </div>
</div>`,
  styleUrls: ['./client-terms-and-condition.component.scss']
})
export class ClientTermsAndConditionComponent {

}
