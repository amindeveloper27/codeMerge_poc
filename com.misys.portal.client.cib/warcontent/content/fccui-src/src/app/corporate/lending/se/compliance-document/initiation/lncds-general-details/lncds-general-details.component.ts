import { ActivatedRoute } from '@angular/router';
import { Component, OnDestroy, OnInit } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { ConfirmationService, DynamicDialogRef } from 'primeng';
import { LncdsProductComponent } from '../lncds-product/lncds-product.component';
import { FCCFormGroup } from './../../../../../../base/model/fcc-control.model';
import { FccGlobalConstantService } from './../../../../../../common/core/fcc-global-constant.service';
import { FccGlobalConstant } from './../../../../../../common/core/fcc-global-constants';
import { CommonService } from './../../../../../../common/services/common.service';
import { EventEmitterService } from './../../../../../../common/services/event-emitter-service';
import { ResolverService } from './../../../../../../common/services/resolver.service';
import { SearchLayoutService } from './../../../../../../common/services/search-layout.service';
import { HOST_COMPONENT } from './../../../../../../shared/FCCform/form/form-resolver/form-resolver.directive';
import { ProductStateService } from './../../../../../trade/lc/common/services/product-state.service';
import { CurrencyConverterPipe } from './../../../../../trade/lc/initiation/pipes/currency-converter.pipe';
import { CustomCommasInCurrenciesPipe } from './../../../../../trade/lc/initiation/pipes/custom-commas-in-currencies.pipe';
import { FilelistService } from './../../../../../trade/lc/initiation/services/filelist.service';
import { UtilityService } from './../../../../../trade/lc/initiation/services/utility.service';
import { Subscription } from 'rxjs';
import { Validators } from '@angular/forms';
import { MultiBankService } from './../../../../../../common/services/multi-bank.service';
import { DropDownAPIService } from './../../../../../../common/services/dropdownAPI.service';
import { CorporateCommonService } from './../../../../../../corporate/common/services/common.service';

@Component({
    selector: 'app-lncds-general-details',
    templateUrl: './lncds-general-details.component.html',
    styleUrls: ['./lncds-general-details.component.scss'],
    providers: [{ provide: HOST_COMPONENT, useExisting: LncdsGeneralDetailsComponent }]
})
export class LncdsGeneralDetailsComponent extends LncdsProductComponent implements OnInit, OnDestroy {

    form: FCCFormGroup;
    module = `${this.translateService.instant('lncdsGeneralDetails')}`;
    contextPath: any;
    tnxTypeCode: any;
    mode: any;
    option: any;
    generalDetailsData: any;
    appBenNameRegex: any;
    appBenAddressRegex: any;
    appBenNameLength: any;
    appBenFullAddrLength: any;
    subscriptionArray: Subscription[] = [];
    entities =[];
    borrowerReferenceList= [];
    complianceDocRef=[];
    showSpinner :boolean;
    constructor(
        protected commonService: CommonService,
        protected stateService: ProductStateService, protected translateService: TranslateService,
        protected eventEmitterService: EventEmitterService,
        public fccGlobalConstantService: FccGlobalConstantService, protected confirmationService: ConfirmationService,
        protected customCommasInCurrenciesPipe: CustomCommasInCurrenciesPipe, protected searchLayoutService: SearchLayoutService,
        protected utilityService: UtilityService, protected resolverService: ResolverService,
        protected dialogRef: DynamicDialogRef,
        protected fileArray: FilelistService,
        protected currencyConverterPipe: CurrencyConverterPipe,
        protected activatedRoute: ActivatedRoute,
        protected multiBankService: MultiBankService,
        protected dropdownAPIService: DropDownAPIService, protected corporateCommonService: CorporateCommonService,
    ) {
        super(eventEmitterService, stateService, commonService, translateService, confirmationService,
            customCommasInCurrenciesPipe, searchLayoutService, utilityService, resolverService, fileArray,
            dialogRef, currencyConverterPipe);
    }

    ngOnInit(): void {
        super.ngOnInit();
        window.scroll(0, 0);
        this.contextPath = this.fccGlobalConstantService.contextPath;
        this.tnxTypeCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.TNX_TYPE_CODE);
        this.option = this.commonService.getQueryParametersFromKey(FccGlobalConstant.OPTION);
        this.mode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.MODE);
        const isEntityUser = this.multiBankService.getIsEntity();
        this.initializeFormGroup();
        this.fetchBankDetails();
        if (this.mode !== FccGlobalConstant.VIEW_MODE ) {
            this.showSpinner = true;
            if (!this.commonService.referenceId){
                this.getMultiBankData();
            } else {
                if (this.mode === FccGlobalConstant.INITIATE && isEntityUser) {
                    this.multiBankService.getLendingEntityList().forEach(entity => {
                        this.entities.push(entity);
                    });
                }
                this.showSpinner = false;
            }
            this.subscriptionArray.push(this.commonService.loadDefaultConfiguration().subscribe(response => {
                if (response) {
                    this.appBenNameRegex = response.BeneficiaryNameRegex;
                    this.appBenAddressRegex = response.BeneficiaryAddressRegex;
                    this.appBenNameLength = response.BeneficiaryNameLength;
                    this.appBenFullAddrLength = response.nonSwiftAddrLength;
                    this.form.addFCCValidators('applicantDetailsName', Validators.pattern(this.appBenAddressRegex), 0 );
                    this.form.addFCCValidators('applicantDetailsName', Validators.maxLength(this.appBenNameLength), 0 );
                    this.form.addFCCValidators('applicantDetailsFirstAddress', Validators.pattern(this.appBenAddressRegex), 0 );
                    this.form.addFCCValidators('applicantDetailsFirstAddress', Validators.maxLength(this.appBenNameLength), 0 );
                    this.form.addFCCValidators('applicantDetailsSecondAddress', Validators.pattern(this.appBenAddressRegex), 0 );
                    this.form.addFCCValidators('applicantDetailsSecondAddress', Validators.maxLength(this.appBenNameLength), 0 );
                    this.form.addFCCValidators('applicantDetailsThirdAddress', Validators.pattern(this.appBenAddressRegex), 0 );
                    this.form.addFCCValidators('applicantDetailsThirdAddress', Validators.maxLength(this.appBenNameLength), 0 );
                    this.form.addFCCValidators('applicantDetailsFullAddress', Validators.pattern(this.appBenAddressRegex), 0 );
                    this.form.addFCCValidators('applicantDetailsFullAddress', Validators.maxLength(this.appBenFullAddrLength), 0 );
                }
            }));
        } 
        else if( !isEntityUser && this.form?.get('applicantDetailsEntity')) {
            this.form.get('applicantDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        }
    }

    fetchBankDetails(): void {
        this.commonService.getBankDetails().subscribe(bankDetails => {
            const bankName = this.commonService.encodeHtml(bankDetails[`name`]);
            this.patchFieldValueAndParameters(this.form.get(`issuingBankName`), bankName, {});
            this.patchFieldValueAndParameters(this.form.get(`issuingBankAbbvName`), bankDetails[`shortName`], {});
        });
    }

    /**
     * Initialise the form from state service
     */
    initializeFormGroup() {
        this.form = this.stateService.getSectionData(FccGlobalConstant.LNCDS_GENERAL_DETAILS);
        if(this.mode !== FccGlobalConstant.VIEW_MODE){
            this.setGeneralDetails();
        }
        this.form.updateValueAndValidity();
    }

    ngOnDestroy() {
        if (this.subscriptionArray && this.subscriptionArray.length > 0){
            this.subscriptionArray.forEach(sub => {
                sub.unsubscribe();
            });
        }
        this.stateService.setStateSection(FccGlobalConstant.LNCDS_GENERAL_DETAILS, this.form);
    }

   setGeneralDetails(): void {
        this.activatedRoute.queryParams.subscribe(params => {
        const paramsRowData = JSON.parse(params.rowData);
        const customerRefence = paramsRowData.custReference ? paramsRowData.custReference : paramsRowData.borrower_id;
        this.generalDetailsData =
        {
            complianceDocumentId: paramsRowData.document_id,
            complianceDocumentType: paramsRowData.document_type,
            complianceDocumentDate: paramsRowData.docDate,
            complianceDocumentDueDate: paramsRowData.docDueDate,
            complianceDocumentBorrowerRef: customerRefence,
            complianceDocumentCustomer: paramsRowData.customer ? paramsRowData.customer : paramsRowData.borrower_name,
            complianceDocumentDealName: paramsRowData['deal/name'] === '-NE-' ? null : 
            paramsRowData['deal/name'] ? paramsRowData['deal/name'] : paramsRowData.bo_deal_name,
        };

        this.complianceDocRef.push(customerRefence);
        });
        Object.keys(this.generalDetailsData).forEach(key => {
            this.patchFieldValueAndParameters(this.form.get(key), this.generalDetailsData[key], {});
        });
        this.commonService.formatForm(this.form);
        this.form.updateValueAndValidity();
    }

    getMultiBankData() {
        this.subscriptionArray.push(
        this.multiBankService.getCustomerBankDetailsAPI(FccGlobalConstant.PRODUCT_LN, '', FccGlobalConstant.REQUEST_INTERNAL, true)
        .subscribe(res => {
            this.multiBankService.initializeLendingProcess(res);
            this.multiBankService.setCurrentBorrowerRefBank(this.complianceDocRef[0]);
            this.multiBankService.getLendingEntityList().forEach(entity => {
                this.entities.push(entity);
              });
              this.patchFieldParameters(this.form.get('applicantDetailsEntity'), { options: this.entities });
              if (this.entities.length === 0) {
                this.form.get('threeSpace01')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
                this.form.get('applicantDetailsName')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
                this.form.get('applicantDetailsFirstAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
                this.form.get('applicantDetailsSecondAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
                this.form.get('applicantDetailsThirdAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
                if (this.form.get('applicantDetailsEntity')) {
                  this.form.get('applicantDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
                  this.setMandatoryField(this.form, 'applicantDetailsEntity', false);
                  this.form.get('applicantDetailsEntity').clearValidators();
                  this.form.get('applicantDetailsEntity').updateValueAndValidity();
                }
                this.subscriptionArray.push(this.corporateCommonService.getValues(
                  this.fccGlobalConstantService.corporateDetails
                  ).subscribe(response => {
                  if (response.status === FccGlobalConstant.HTTP_RESPONSE_SUCCESS) {
                    const corporateDetails = response.body;
                    this.form.get('applicantDetailsName').setValue(corporateDetails.name);
                    this.form.get('applicantDetailsName')[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = true;
                    if (response.body.postalAddress) {
                        this.form.get('applicantDetailsFirstAddress').setValue(response.body.postalAddress.line1);
                        this.form.get('applicantDetailsSecondAddress').setValue(response.body.postalAddress.line2);
                        this.form.get('applicantDetailsThirdAddress').setValue(response.body.postalAddress.line3);
                    }
                  }
                }));
            } 
            else if (this.entities.length === 1) {
                this.form.get('threeSpace01')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
                this.form.get('applicantDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = true;
                this.form.get('applicantDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
                this.form.get('applicantDetailsEntity').setValue({ label: this.entities[0].value.label, name: this.entities[0].value.name,
                  shortName: this.entities[0].value.shortName });
                this.form.get('applicantDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = true;
                this.form.get('applicantDetailsName').setValue(this.entities[0].value.name);
                this.form.get('applicantDetailsName')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
                this.form.get('applicantDetailsFirstAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
                this.form.get('applicantDetailsSecondAddress')[FccGlobalConstant.PARAMS]
                .layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
                this.form.get('applicantDetailsThirdAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
                const address = this.multiBankService.getAddress(this.entities[0].value.shortName);
                this.patchFieldValueAndParameters(this.form.get('applicantDetailsFirstAddress'),
                    address[FccGlobalConstant.ADDRESS][FccGlobalConstant.ADDRESS_LINE_1], '');
                this.patchFieldValueAndParameters(this.form.get('applicantDetailsSecondAddress'),
                    address[FccGlobalConstant.ADDRESS][FccGlobalConstant.ADDRESS_LINE_2], '');
                this.patchFieldValueAndParameters(this.form.get('applicantDetailsThirdAddress'),
                    address[FccGlobalConstant.ADDRESS][FccGlobalConstant.ADDRESS_LINE_3], '');
            } else if (this.entities.length > 1 && this.form.get('applicantDetailsEntity')) {
                this.form.get('threeSpace01')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
                this.form.get('applicantDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = true;
                this.form.get('applicantDetailsEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
                this.form.get('applicantDetailsName')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
                this.form.get('applicantDetailsFirstAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
                this.form.get('applicantDetailsSecondAddress')[FccGlobalConstant.PARAMS]
                .layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
                this.form.get('applicantDetailsThirdAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
            }
            this.multiBankService.getBorrowerReferenceInternalList().forEach(reference => {
                this.complianceDocRef.forEach(borrower => {
                  if (borrower === reference.value) {
                    this.borrowerReferenceList.push(reference);
                  } 
                  else if(reference.id === borrower){
                    const tempRef = { label: reference.label, value: reference.value };
                    this.borrowerReferenceList.push(tempRef);
                  }
                });
              });
               this.patchFieldParameters(this.form.get('applicantDetailsReference'), { options: this.borrowerReferenceList });
            if(this.borrowerReferenceList.length === 1){
                const val = this.dropdownAPIService.getInputDropdownValue(
                    this.borrowerReferenceList, 'applicantDetailsReference', this.form);
                this.form.get('applicantDetailsReference').setValue(val);
                this.form.get('applicantDetailsReference')[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = true;
            }
            this.showSpinner = false;
        }));
    }

    onClickApplicantDetailsEntity(event) {
        if (event.value) {
            this.multiBankService.setCurrentEntity(event.value.name);
            this.patchFieldValueAndParameters(this.form.get('applicantDetailsName'), event.value.name, '');
            this.entities.forEach(value => {
                if (event.value.shortName === value.value.shortName) {
                const address = this.multiBankService.getAddress(value.value.shortName);
                this.patchFieldValueAndParameters(this.form.get('applicantDetailsFirstAddress'),
                    address[FccGlobalConstant.ADDRESS][FccGlobalConstant.ADDRESS_LINE_1], '');
                this.patchFieldValueAndParameters(this.form.get('applicantDetailsSecondAddress'),
                    address[FccGlobalConstant.ADDRESS][FccGlobalConstant.ADDRESS_LINE_2], '');
                this.patchFieldValueAndParameters(this.form.get('applicantDetailsThirdAddress'),
                    address[FccGlobalConstant.ADDRESS][FccGlobalConstant.ADDRESS_LINE_3], '');
                }
            });
        }
    }

}