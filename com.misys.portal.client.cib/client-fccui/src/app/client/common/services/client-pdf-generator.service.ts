import { DatePipe } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { AmendCommonService, CommonService, CurrencyConverterPipe, DashboardService, DropDownAPIService, FCCFormControl, FCCFormGroup, FccGlobalConstant, FccGlobalConstantService, FccPdfStylesService, FormControlService, FTCommonService, GroupClubService, LendingCommonDataService, MultiBankService, PdfConstants, PdfGeneratorService, PreviewService, ProductStateService, StructuredAddressService, UtilityService } from 'fccui';

interface FieldControlDetails {
  pdfParams?: {};
  isSubSection?: boolean;
  fieldControls?: FCCFormControl[];
  hideSubHeader?: boolean;
  isClubbedItem?: boolean;
}
interface FormDetails {
  pdfParams?: {};
  fieldsMap: Map<string, FieldControlDetails>;
  hasSubSection: boolean;
}

@Injectable({
  providedIn: 'root'
})
export class ClientPdfGeneratorService extends PdfGeneratorService {
  constructor(
    translate: TranslateService, 
    commonService: CommonService,
    pdfStylesService: FccPdfStylesService, 
    datePipe: DatePipe, 
    dashboardService: DashboardService,
    previewService: PreviewService,
    stateService: ProductStateService,
    currencyConverterPipe: CurrencyConverterPipe,
    formControlService: FormControlService,
    groupClubService: GroupClubService, 
    fccGlobalConstantService: FccGlobalConstantService,
    utilityService: UtilityService,
    lendingCommonDataService: LendingCommonDataService,
    http: HttpClient,
    structuredAddressService: StructuredAddressService,
    multiBankService: MultiBankService,
    dropdownAPIService: DropDownAPIService,
    amendCommonService: AmendCommonService,
    ftCommonService: FTCommonService,
  ) {
    super(translate, commonService, pdfStylesService, datePipe,dashboardService, previewService, stateService,currencyConverterPipe,formControlService,groupClubService,
      fccGlobalConstantService, utilityService,lendingCommonDataService,http, structuredAddressService, multiBankService, dropdownAPIService,amendCommonService,ftCommonService)
  }

  generatePdfWithData(pdfData) {
    this.tableName = FccGlobalConstant.EMPTY_STRING;
    this.pdfMode = FccGlobalConstant.EMPTY_STRING;
    this.formDataMap = new Map();
    this.allControlsMap = new Map();
    this.sectionNames = this.stateService.getSectionNames(this.isMaster, this.stateType);
    this.sectionNames.forEach(sectionName => {
      const value: FCCFormGroup = pdfData.get(sectionName);
      const pdfParams: any = value?.pdfParams;
      const hasSubSection = true;
      const sectionForm = this.stateService.getSectionData(sectionName, this.productCode, this.isMaster, this.stateType);
      if (sectionForm && sectionForm[this.rendered] !== false) {
        if (this.getAccordionSectionsList().length > 0 && this.getAccordionSectionsList().indexOf(sectionName) > -1) {
          const fieldsMap = new Map();
          Object.keys(value.controls).forEach(subSectionName => {
            // const subSectionForm = value.controls[subSectionName] as FCCFormGroup;
            const subSectionForm = sectionForm.controls[subSectionName] as FCCFormGroup;

            if (subSectionForm[this.rendered] !== false) {
              const fieldDetails = this.iterateMapControl(subSectionName, subSectionForm.controls, value.pdfParams);
              fieldsMap.set(subSectionName, fieldDetails);
            }
          });

          const formDetails: FormDetails = {
            pdfParams,
            fieldsMap,
            hasSubSection
          };
          this.formDataMap.set(sectionName, formDetails);
        } else {
          const formDetails = this.iterateMapControl(sectionName, value.controls, value.pdfParams);
          this.formDataMap.set(sectionName, formDetails);
        }
      }
    });

    this.generateEmptyFile();
    this.addDataToPdfFile(this.formDataMap);
    let sectionStyles;

    // Customization for AuditTableData starts
    if(pdfData.get('audit')?.value?.dataList && pdfData.get('audit').value.dataList.length > 0) {
      let sectionName = this.translate.instant('auditTails');
      this.populateAuditTableData(sectionName, sectionStyles, pdfData);
    }
    // Customization for AuditTableData ends

    this.saveFile();
  }

  populateAuditTableData(sectionHeader: any, sectionStyles: any, pdfData) { //New cutom function for Audit
    let tableHeaders: string[] = [];
    const tableData: any[] = [];
    const formData = pdfData.get('audit');
    const columnsList = formData.value.cols;
    let dataList = formData.value.dataList;
    pdfData.delete('audit');
    for (const columnName of columnsList) {
      const translatedValue = this.translate.instant(columnName);
      tableHeaders.push(translatedValue);
    }
    if (this.translate.currentLang === PdfConstants.LANGUAGE_AR) {
      tableHeaders = this.reverseTableContent(tableHeaders);
    }
    for (const fileData of dataList) {
      const row = [];
      row.push(fileData.username);
      row.push(fileData.datetime);
      row.push(fileData.description);
      if (this.translate.currentLang === PdfConstants.LANGUAGE_AR) {
        tableHeaders = this.reverseTableContent(tableHeaders);
      }
      tableData.push(row);
    }
    this.addSectionHeaderToPDF(sectionHeader, sectionStyles);
    this.createTable(tableHeaders, tableData);
    this.ycord = this.ycord + PdfConstants.ADD_30;
  }
}
