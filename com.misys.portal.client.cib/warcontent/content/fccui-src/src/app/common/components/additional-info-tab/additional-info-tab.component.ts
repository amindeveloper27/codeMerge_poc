import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { TranslateService } from '@ngx-translate/core';

import { FccGlobalConstant } from './../../core/fcc-global-constants';
@Component({
  selector: 'app-additional-info-tab',
  templateUrl: './additional-info-tab.component.html',
  styleUrls: ['./additional-info-tab.component.scss']
})
export class AdditionalInfoTabComponent implements OnInit {
  cols: any[];
  col1 = ['fdsfd', 'fdsfds', 'fdsfsd'];
  dir: string = localStorage.getItem('langDir');
  widgetDetails: any;
  items;
  referenceId;
  productCode;
  subProductCode;
  category: any;

  constructor( protected activatedRoute: ActivatedRoute, 
    protected translateService: TranslateService, 
    protected fccGlobalConstant: FccGlobalConstant) { }

  ngOnInit(): void {
    this.items = this.widgetDetails ? JSON.parse(this.widgetDetails) : '';
    const productCode = 'productCode';
    const referenceid = 'referenceid';
    const subProductCode = 'subProductCode';
    this.activatedRoute.queryParams.subscribe(params => {
      this.referenceId = params[referenceid];
      this.productCode = this.referenceId.substring(FccGlobalConstant.LENGTH_0, FccGlobalConstant.LENGTH_2);
      this.subProductCode = params[subProductCode];
      this.category = params[FccGlobalConstant.CATEGORY];
    });
    this.setApplicableSections(productCode);
  }


  /**
   * Configures the `cols` property based on the provided product code and other related conditions.
   *
   * @param productCode - The product code used to determine the applicable sections.
   *
   * The method evaluates several conditions based on the `productCode`, `category`, `subProductCode`,
   * and `recordDetails` properties to decide the structure of the `cols` array. The `cols` array
   * defines the headers for the additional information table component.
   *
   * Conditions:
   * - If the product is a loan (`PRODUCT_LN`), not a cash-backed product (`PRODUCT_BK` with a non-cash category),
   *   or a specific sub-product (`PRODUCT_SE` with `SUB_PRODUCT_LNCDS`), the `cols` array will contain a single
   *   column for attachments.
   * - If the product is one of `PRODUCT_EC`, `PRODUCT_IC`, or `PRODUCT_EL`, the `cols` array will include
   *   headers for bank attachments, attachments, documents, and fees and charges.
   * - If the product is a trade finance product (`PRODUCT_FT`) with specific sub-products excluded, or a
   *   specific sub-product of `PRODUCT_SE`, the `cols` array will include headers for bank attachments
   *   and fees and charges.
   * - For all other cases, the `cols` array will include headers for bank attachments, attachments,
   *   and fees and charges.
   *
   * This method ensures that the table headers are dynamically adjusted based on the product and
   * sub-product details, providing a flexible and context-sensitive configuration.
   */
  private setApplicableSections(productCode: string) {
    const isLN = this.items.recordDetails[productCode] === FccGlobalConstant.PRODUCT_LN;
    const isNotCashBK = this.items.recordDetails[productCode] === FccGlobalConstant.PRODUCT_BK &&
      this.category !== FccGlobalConstant.CATEGORY_CASH;
    const isSELNCDS = this.items.recordDetails[productCode] === FccGlobalConstant.PRODUCT_SE &&
      this.subProductCode === FccGlobalConstant.SUB_PRODUCT_LNCDS;

    const isECorICorEL = [FccGlobalConstant.PRODUCT_EC, FccGlobalConstant.PRODUCT_IC,
    FccGlobalConstant.PRODUCT_EL].includes(this.productCode);
    const isNotTradeFT = this.productCode === FccGlobalConstant.PRODUCT_FT &&
      ![FccGlobalConstant.FT_TTPT, FccGlobalConstant.FT_TINT].includes(this.subProductCode);
    const isSEWithSpecificSubProduct = this.productCode === FccGlobalConstant.PRODUCT_SE &&
      [FccGlobalConstant.SE_SUB_PRODUCT_CODE, FccGlobalConstant.SE_SUB_PRODUCT_CODE_COCQS].includes(this.subProductCode);

    if (isLN || isNotCashBK || isSELNCDS) {
      this.cols = [
        { field: 'additionalInfoTableComponent', header: 'Attachment' }
      ];
    } else if (isECorICorEL) {
      this.cols = [
        { field: 'additionalInfoTableComponent', header: FccGlobalConstant.BANK_ATTACHMENT },
        { field: 'additionalInfoTableComponent', header: FccGlobalConstant.ATTACHMENT },
        { field: 'additionalInfoTableComponent', header: this.translateService.instant("documents") },
        { field: 'additionalInfoTableComponent', header: FccGlobalConstant.FEES_AND_CHARGES }
      ];
    } else if (isNotTradeFT || isSEWithSpecificSubProduct) {
      this.cols = [
        { field: 'additionalInfoTableComponent', header: FccGlobalConstant.BANK_ATTACHMENT },
        { field: 'additionalInfoTableComponent', header: FccGlobalConstant.FEES_AND_CHARGES }
      ];
    } else {
      this.cols = [
        { field: 'additionalInfoTableComponent', header: FccGlobalConstant.BANK_ATTACHMENT },
        { field: 'additionalInfoTableComponent', header: FccGlobalConstant.ATTACHMENT },
        { field: 'additionalInfoTableComponent', header: FccGlobalConstant.FEES_AND_CHARGES }
      ];
    }
  }
}
