import { FccGlobalConstant } from '../../../../../common/core/fcc-global-constants';
import { CommonService } from '../../../../../common/services/common.service';
import { Component, OnInit, Input } from '@angular/core';
import { Router, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'fcc-facility-outstanding-listing',
  templateUrl: './facility-outstanding-listing.component.html',
  styleUrls: ['./facility-outstanding-listing.component.scss']
})
export class FacilityOutstandingListingComponent implements OnInit {

  menuToggleFlag: any;
  dir: string = localStorage.getItem('langDir');
  @Input() inputParams;
  params: any = {};
  defaultFilterCriteria: any = {};
  option = 'FACILITYOUTSTAND';
  constructor(protected commonService: CommonService,
    protected router: Router,
    public activatedRoute: ActivatedRoute) { }    
    facilityData: any;
    borrowers;
    borrowersIDS = '';     

  ngOnInit(): void {
    const productCode = 'ProductCode';
    const option = 'Option';
    Object.keys(this.inputParams).forEach(entryKey => {
      this.params[entryKey] = this.inputParams[entryKey];
    });
    this.facilityData = this.inputParams.facilityDetailsResponse;
      this.borrowers = this.facilityData !== undefined ? this.facilityData.borrowers : [];
      this.borrowers.map((ele, index) => {
        this.borrowersIDS = (index === 0) ? ele.borrowerId : `${this.borrowersIDS},${ele.borrowerId}`;
      });
    this.params[productCode] = this.inputParams[FccGlobalConstant.PRODUCT];
    this.params[option] = 'FACILITYOUTSTAND';  
    this.commonService.putQueryParameters('option',FccGlobalConstant.FACILITYOUTSTAND);
    this.params[FccGlobalConstant.PASSBACK_ENABLED] = true;
    this.params[FccGlobalConstant.BUTTONS] = false;
    this.params[FccGlobalConstant.SAVED_LIST] = false;
    this.params[FccGlobalConstant.HEADER_DISPLAY] = false;
    this.params[FccGlobalConstant.DOWNLOAD_ICON_ENABLED] = true;
    this.params[FccGlobalConstant.FILTER_PARAMS_REQUIRED] = true;    
    this.setDefaultFilterCriteria();
    this.params[FccGlobalConstant.DEFAULT_CRITERIA] = this.defaultFilterCriteria;
   
  }

  setDefaultFilterCriteria() {
   this.defaultFilterCriteria[FccGlobalConstant.BORROWER_ID] = this.borrowersIDS;
   this.defaultFilterCriteria[FccGlobalConstant.FACILITY_ID] = this.inputParams[FccGlobalConstant.FACILITY_ID];  
    this.defaultFilterCriteria[FccGlobalConstant.BO_FACILITY_NAME] = this.inputParams[FccGlobalConstant.FACILITY_NAME];
    this.defaultFilterCriteria[FccGlobalConstant.BO_DEAL_NAME] = this.inputParams[FccGlobalConstant.DEAL_NAME];
  }

}