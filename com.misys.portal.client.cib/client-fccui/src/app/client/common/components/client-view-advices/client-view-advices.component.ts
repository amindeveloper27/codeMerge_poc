import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { ClientCommonService } from '../../services/client-common.service';

@Component({
  selector: 'app-client-view-advices',
  templateUrl: './client-view-advices.component.html',
  styleUrls: ['./client-view-advices.component.scss']
})
export class ClientViewAdvicesComponent {
  adviceData = '';

  constructor(
    private route: ActivatedRoute,
    private clientCommonService: ClientCommonService
  ){}

  ngOnInit(){
    const queryParams = this.route.snapshot.queryParams;
    const bo_ref_id = queryParams.bo_ref_id;
    const adviceType: 'sw' | 'dr' | 'cr' = queryParams.adviceType;
    if(bo_ref_id && adviceType){
      this.clientCommonService.getAdvices(bo_ref_id, adviceType).subscribe(res => {
        if (res.adviceData) {
          this.adviceData = res.adviceData;
          console.log("Advice Response => ", res);
        };
      })
    }
  }
}
