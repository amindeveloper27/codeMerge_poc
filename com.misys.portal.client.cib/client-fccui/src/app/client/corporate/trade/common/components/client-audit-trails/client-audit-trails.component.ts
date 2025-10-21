import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { CommonService } from 'fccui';

@Component({
  selector: 'app-client-audit-trails',
  templateUrl: './client-audit-trails.component.html',
  styleUrls: ['./client-audit-trails.component.scss']
})
export class ClientAuditTrailsComponent {
auditData = [];
  panelOpenState = true;
  constructor(
    protected commonService: CommonService,
    protected activatedRoute: ActivatedRoute
  ) { }

  ngOnInit(): void {

    window.scroll(0, 0);
    this.getJourneyDetailsData();
  }
  getJourneyDetailsData() {
    this.auditData = [];
    this.activatedRoute.queryParams.subscribe(params => {

      this.commonService.getJourneyDetails(params['referenceid'], null).subscribe(response => {

        if (response.status === 200 && response.body['items'] && response.body['items'][0]) {
          if (response.body['items'][0].validationSteps) {

            let data = [];
            response.body['items'][0].validationSteps.forEach(element => {
              const obj = {};
              obj['username'] = element['fullName'];
              obj['datetime'] = element['date'];
              obj['description'] = element['description'];
              data.push(obj);
            });
            
            this.auditData = data;
          }
        }
      });
    });
  }
}
