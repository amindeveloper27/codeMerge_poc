import { Component, Inject, OnInit, Optional } from '@angular/core';
import { Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { TranslateService } from '@ngx-translate/core';
import { CommonService, CorporateCommonService, CorporateDetails, CounterpartyDetailsList, CountryList, CurrencyConverterPipe, CustomCommasInCurrenciesPipe, DropDownAPIService, Entities, EventEmitterService, FccBusinessConstantsService, FCCFormGroup, FccGlobalConstant, FccGlobalConstantService, FccTaskService, FilelistService, FormControlService, FormModelService, HOST_COMPONENT, IcProductComponent, IcProductService, LeftSectionService, MultiBankService, PrevNextService, ProductComponent, ProductStateService, ResolverService, SaveDraftService, SearchLayoutService, TransactionDetailService, UtilityService } from 'fccui';
import { ConfirmationService, DialogService, DynamicDialogRef } from 'primeng';
import { validateIbanNumber } from 'src/app/client/common/validators/client-common-validator';
import { ClientIcProductComponent } from '../client-ic-product/client-ic-product.component';

@Component({
  selector: 'app-ic-drawer-drawee',
  templateUrl: './ic-drawer-drawee.component.html',
  styleUrls: ['./ic-drawer-drawee.component.scss'],
   providers: [{ provide: HOST_COMPONENT, useExisting: IcDrawerDraweeComponent }]
})
export class IcDrawerDraweeComponent extends ClientIcProductComponent implements OnInit {

  module = `${this.translateService.instant('icDraweeDrawerDetails')}`;
  tnxTypeCode: any;
  form: FCCFormGroup;
  contextPath: any;
  appBenNameRegex;
  appBenAddressRegex;
  appBenNameLength;
  appBenFullAddrLength: any;
  disableDropDown = false;
  length35 = FccGlobalConstant.LENGTH_35;
  entities = [];
  beneficiaries = [];
  updatedBeneficiaries = [];
  country = [];
  beneficiaryCountry = [];
  entity: Entities;
  countryList: CountryList;
  counterpartyDetailsList: CounterpartyDetailsList;
  corporateDetails: CorporateDetails;
  lcMode: string;
  responseStatusCode = 200;
  // licenseData: any;
  sessionCols: any;
  licenseValue: any;
  option: any;
  address = 'Address';
  addressLine1 = 'line1';
  addressLine2 = 'line2';
  addressLine3 = 'line3';
  addressLine4 = 'line4';
  benePreviousValue: any;
  // hostComponentData: any;

  constructor(protected commonService: CommonService, protected leftSectionService: LeftSectionService,
    protected router: Router, protected translateService: TranslateService,
    protected prevNextService: PrevNextService, protected corporateCommonService: CorporateCommonService,
    protected utilityService: UtilityService, protected saveDraftService: SaveDraftService,
    protected searchLayoutService: SearchLayoutService, protected dropdownAPIService: DropDownAPIService,
    protected formModelService: FormModelService, protected formControlService: FormControlService,
    protected stateService: ProductStateService, protected route: ActivatedRoute,
    protected eventEmitterService: EventEmitterService, protected transactionDetailService: TransactionDetailService,
    protected productComponent: ProductComponent, protected dialogService: DialogService,
    public fccGlobalConstantService: FccGlobalConstantService, protected multiBankService: MultiBankService,
    protected fileList: FilelistService, protected dialogRef: DynamicDialogRef,
    protected confirmationService: ConfirmationService, protected customCommasInCurrenciesPipe: CustomCommasInCurrenciesPipe,
    protected resolverService: ResolverService, protected taskService: FccTaskService, currencyConverterPipe: CurrencyConverterPipe, icProductService: IcProductService,
  // @Optional() @Inject(HOST_COMPONENT) hostComponentData: any | null
  ) {
    super(eventEmitterService, stateService, commonService, translateService, confirmationService, customCommasInCurrenciesPipe,
      searchLayoutService, utilityService, resolverService, fileList, dialogRef, currencyConverterPipe,icProductService,  
    );
    //  this.hostComponentData = HOST_COMPONENT;
    // this.hostComponentData = this;
  }

  ngOnInit(): void {
    this.tnxTypeCode = this.commonService.getQueryParametersFromKey(FccGlobalConstant.TNX_TYPE_CODE);
    this.option = this.commonService.getQueryParametersFromKey(FccGlobalConstant.OPTION);
    window.scroll(0, 0);

    this.initializeFormGroup();
    this.commonService.loadDefaultConfiguration().subscribe(response => {
      if (response) {
        this.appBenNameRegex = response.BeneficiaryNameRegex;
        this.appBenAddressRegex = response.BeneficiaryAddressRegex;
        this.appBenNameLength = response.BeneficiaryNameLength;
        this.appBenFullAddrLength = response.nonSwiftAddrLength;
        // this.form.addValidators('drawerName', Validators.pattern(this.appBenAddressRegex), 0 );
        this.form.addFCCValidators('icDraweeName', Validators.maxLength(this.appBenNameLength),0);
        // this.form.addValidators('drawerFirstAddress', Validators.pattern(this.appBenAddressRegex), 0 );
        this.form.addFCCValidators('icDraweeFirstAddress', Validators.maxLength(this.appBenNameLength), 0);
        // this.form.addValidators( 'drawerSecondAddress',  Validators.pattern(this.appBenAddressRegex),
        //   0
        // );
        this.form.addFCCValidators(
          'icDraweeSecondAddress',
          Validators.maxLength(this.appBenNameLength),
          0
        );
        // this.form.addValidators(
        //   'drawerThirdAddress',
        //   Validators.pattern(this.appBenAddressRegex),
        //   0
        // );
        this.form.addFCCValidators(
          'icDraweeThirdAddress',
          Validators.maxLength(this.appBenNameLength),
          0
        );
        // this.form.addValidators(
        //   'drawerFullAddress',
        //   Validators.pattern(this.appBenAddressRegex),
        //   0
        // );
        this.form.addFCCValidators(
          'icDraweeFullAddress',
          Validators.maxLength(this.appBenFullAddrLength),
          0
        );
        // this.form.addValidators(
        //   'draweeFirstAddress',
        //   Validators.pattern(this.appBenAddressRegex),
        //   0
        // );
        this.form.addFCCValidators(
          'icDrawerFirstAddress',
          Validators.maxLength(this.appBenNameLength),
          0
        );
        // this.form.addValidators(
        //   'draweeSecondAddress',
        //   Validators.pattern(this.appBenAddressRegex),
        //   0
        // );
        this.form.addFCCValidators(
          'icDrawerSecondAddress',
          Validators.maxLength(this.appBenNameLength),
          0
        );
        // this.form.addValidators(
        //   'draweeThirdAddress',
        //   Validators.pattern(this.appBenAddressRegex),
        //   0
        // );
        this.form.addFCCValidators(
          'icDrawerThirdAddress',
          Validators.maxLength(this.appBenNameLength),
          0
        );
        // this.form.addValidators(
        //   'draweeFullAddress',
        //   Validators.pattern(this.appBenAddressRegex),
        //   0
        // );
        this.form.addFCCValidators('icDrawerFullAddress', Validators.maxLength(this.appBenFullAddrLength), 0);
        this.form.addFCCValidators(
          'icDraweeFourthAddress',
          Validators.maxLength(this.appBenNameLength),
          0
        );
        this.form.addFCCValidators('icDrawerIbanAccountNo',
          Validators.compose([validateIbanNumber()]), 0);
      }
    });

    if (this.form.get('icDrawerEntity').value !== undefined && this.form.get('icDrawerEntity').value !== FccGlobalConstant.EMPTY_STRING) {
      this.benePreviousValue = this.form.get('icDrawerEntity').value;
    }
  }

  initializeFormGroup() {
    const sectionName = 'icDrawerDraweeDetails';
    this.form = this.stateService.getSectionData(sectionName);
    this.getBeneficiaries();
    this.getCountryDetail();
    this.patchFieldParameters(this.form.get('icDraweeEntity'), { options: this.entities });
    this.patchFieldParameters(this.form.get('icDrawerEntity'), { options: this.beneficiaries });
    this.patchFieldParameters(this.form.get('icDrawercountry'), { options: this.beneficiaryCountry });
  }

  getBeneficiaries() {
    this.corporateCommonService.getCounterparties(this.fccGlobalConstantService.getStaticDataLimit(), this.fccGlobalConstantService.counterparties)
      .subscribe(response => {
        if (response.status === this.responseStatusCode) {
          this.getBeneficiariesAsList(response.body);
        }
        this.getUserEntities();
      });
  }

  getUserEntities() {
    this.updateUserEntities();
  }

  updateUserEntities() {
    this.multiBankService.getEntityList().forEach(entity => {
      this.entities.push(entity);
    });

    const valObj = this.dropdownAPIService.getDropDownFilterValueObj(this.entities, 'icDraweeEntity', this.form);
    if (valObj && !this.taskService.getTaskEntity()) {
      this.form.get('icDraweeEntity').patchValue(valObj[FccGlobalConstant.VALUE]);
      this.multiBankService.setCurrentEntity(valObj[FccGlobalConstant.VALUE].name);
    } else if (this.taskService.getTaskEntity()) {
      this.form.get('icDraweeEntity').patchValue(this.taskService.getTaskEntity());
      this.form.get('icDraweeName').setValue(this.taskService.getTaskEntity().name);
    }

    if (this.entities.length === 0) {
      this.form.get('icDraweeName')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
      this.form.get('icDraweeFirstAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
      this.form.get('icDraweeSecondAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
      this.form.get('icDraweeThirdAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
      if (this.form.get('icDraweeEntity')) {
        this.form.get('icDraweeEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
        this.setMandatoryField(this.form, 'icDraweeEntity', false);
        this.form.get('icDraweeEntity').clearValidators();
        this.form.get('icDraweeEntity').updateValueAndValidity();
      }
      this.corporateCommonService.getValues(this.fccGlobalConstantService.corporateDetails).subscribe(response => {
        if (response.status === this.responseStatusCode) {
          this.corporateDetails = response.body;
          this.form.get('icDraweeName').setValue(this.corporateDetails.name);
          if (response.body.SWIFTAddress) {
            this.form.get('icDraweeFirstAddress').setValue(response.body.SWIFTAddress.line1);
            this.form.get('icDraweeSecondAddress').setValue(response.body.SWIFTAddress.line2);
            this.form.get('icDraweeThirdAddress').setValue(response.body.SWIFTAddress.line3);
          }
        }
      });
      this.patchFieldParameters(this.form.get('icDrawerEntity'), { options: this.updateBeneficiaries() });

    } else if (this.entities.length === 1) {
      this.form.get('icDraweeEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = true;
      this.form.get('icDraweeEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
      this.form.get('icDraweeEntity').setValue({
        label: this.entities[0].value.label, name: this.entities[0].value.name,
        shortName: this.entities[0].value.shortName
      });
      this.form.get('icDraweeEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.READONLY] = true;
      this.multiBankService.setCurrentEntity(this.entities[0].value.name);
      this.form.get('icDraweeName').setValue(this.entities[0].value.name);
      this.form.get('icDraweeName')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
      this.form.get('icDraweeFirstAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
      this.form.get('icDraweeSecondAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
      this.form.get('icDraweeThirdAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
      this.patchFieldParameters(this.form.get('icDrawerEntity'), { options: this.updateBeneficiaries() });

      if (this.updatedBeneficiaries.length === 1) {
        this.patchFieldParameters(this.form.get('icDrawerEntity'), { autoDisplayFirst: true });
        this.patchFieldParameters(this.form.get('icDrawerEntity'), { readonly: true });
        this.onClickIcDrawerEntity(this.updatedBeneficiaries[0], '');
      } else {
        this.patchFieldParameters(this.form.get('icDrawerEntity'), { readonly: false });
        this.patchFieldParameters(this.form.get('icDrawerEntity'), { autoDisplayFirst: false });
      }
      const address = this.multiBankService.getAddress(this.entities[0].value.name);
      this.patchFieldValueAndParameters(this.form.get('icDraweeFirstAddress'), address[this.address][this.addressLine1], {});
      this.patchFieldValueAndParameters(this.form.get('icDraweeSecondAddress'), address[this.address][this.addressLine2], {});
      this.patchFieldValueAndParameters(this.form.get('icDraweeThirdAddress'), address[this.address][this.addressLine3], {});
      this.patchFieldValueAndParameters(this.form.get('icDraweeFourthAddress'), address[this.address][this.addressLine4], {});
    } else if (this.entities.length > 1) {
      this.form.get('icDraweeEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.REQUIRED] = true;
      this.form.get('icDraweeEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = true;
      this.patchFieldParameters(this.form.get('icDrawerEntity'), { options: [] });
      this.form.get('icDraweeName')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
      this.form.get('icDraweeFirstAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
      this.form.get('icDraweeSecondAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_RIGHTWRAPPER;
      this.form.get('icDraweeThirdAddress')[FccGlobalConstant.PARAMS].layoutClass = FccGlobalConstant.LAYOUT_LEFTWRAPPER;
    }
    this.patchFieldParameters(this.form.get('icDrawerEntity'), { options: this.updateBeneficiaries() });
    this.updateEntityBeneValues();
    this.removeMandatoryForTemplate(['icDraweeEntity', 'icDraweeName', 'icDraweeFirstAddress']);
  }

  // onFocusYesButton() {
  //   this.stateService.getSectionData('ecLicenseDetails').get('license')[FccGlobalConstant.PARAMS].data = null;
  //   this.stateService.getSectionData('ecLicenseDetails').get('license')[FccGlobalConstant.PARAMS].sessionCols = null;
  //   this.stateService.getSectionData('ecLicenseDetails').get('license')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = false;
  //   this.stateService.getSectionData('ecLicenseDetails').get('linkedLicenses').setValue(null) ;
  //   this.searchLayoutService.searchLayoutDataSubject.unsubscribe();
  //   this.searchLayoutService.searchLayoutDataSubject = new BehaviorSubject(null);
  // }

  onClickIcDrawerEntity(event, key) {
    if (event.value) {
      this.form
        .get('icDrawerEntity')
        .setValue(event.value);
      this.form
        .get('icDrawerFirstAddress')
        .setValue(event.value.swiftAddressLine1);
      this.form
        .get('icDrawerSecondAddress')
        .setValue(event.value.swiftAddressLine2);
      this.form
        .get('icDrawerThirdAddress')
        .setValue(event.value.swiftAddressLine3);
      this.patchFieldValueAndParameters(
        this.form.get('icDrawercountry'), { label: event.value.country, shortName: event.value.country }, {});
      const exist = this.beneficiaryCountry.filter(task => task.label === this.form.get('icDrawercountry'));
      if (exist !== null && exist.length > 0) {
        this.form.get('icDrawercountry').setValue(this.beneficiaryCountry.filter(
          task => task.label === this.form.get('icDrawercountry').value.label)[0].value);
      }
      this.form.get('icDrawerEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.STYLECLASS] =
        FccGlobalConstant.APPLICANT_BENE_STYLE_CLASS;
      // this.handleLinkedLicense();
    }
  }

  // handleLinkedLicense() {
  //   if ((this.licenseData && this.licenseData.length > 0)
  //       || (this.sessionCols && this.sessionCols.length > 0) || this.licenseValue > 0) {
  //     const direction = 'direction';
  //     const dir = localStorage.getItem('langDir');
  //     const headerField = `${this.translateService.instant('deleteLinkedLicense')}`;
  //     const obj = {};
  //     const dialogRef = this.dialogService.open(ConfirmationDialogComponent, {
  //       data: obj,
  //       header: headerField,
  //       width: '35em',
  //       styleClass: 'fileUploadClass',
  //       style: {direction: dir}
  //     });
  //     dialogRef.onClose.subscribe((result: any) => {
  //       if (result.toLowerCase() === 'yes') {
  //         this.onFocusYesButton();
  //       }
  //     });
  //   }
  // }

  onClickIcDraweeEntity(event, key) {
    if (event.value) {
      this.multiBankService.setCurrentEntity(event.value.name);
      this.taskService.setTaskEntity(event.value);
      this.patchFieldValueAndParameters(this.form.get('icDraweeName'), event.value.name, {});
      this.entities.forEach(value => {
        if (event.value.shortName === value.value.shortName) {
          const address = this.multiBankService.getAddress(value.value.name);
          this.patchFieldValueAndParameters(this.form.get('icDraweeFirstAddress'),
            address[this.address][this.addressLine1], {});
          this.patchFieldValueAndParameters(this.form.get('icDraweeSecondAddress'),
            address[this.address][this.addressLine2], {});
          this.patchFieldValueAndParameters(this.form.get('icDraweeThirdAddress'),
            address[this.address][this.addressLine3], {});
          this.patchFieldValueAndParameters(this.form.get('icDraweeFourthAddress'),
            address[this.address][this.addressLine4], {});
        }
      });
      this.patchFieldParameters(this.form.get('icDrawerEntity'), { options: this.updateBeneficiaries() });
      // this.setValueToNull(['icDrawerFirstAddress', 'icDrawerSecondAddress', 'icDrawerThirdAddress', 'icDrawercountry', 'icDrawerEntity']);

      if (this.updatedBeneficiaries.length === 1) {
        this.patchFieldParameters(this.form.get('icDrawerEntity'), { autoDisplayFirst: true });
        this.patchFieldParameters(this.form.get('icDrawerEntity'), { readonly: true });
        this.onClickIcDrawerEntity(this.updatedBeneficiaries[0], '');
      } else {
        this.patchFieldParameters(this.form.get('icDrawerEntity'), { readonly: false });
        this.patchFieldParameters(this.form.get('icDrawerEntity'), { autoDisplayFirst: false });
        this.form.get('icDrawerEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.STYLECLASS] =
          FccGlobalConstant.SINGLE_BENE_STYLE_CLASS;
      }
      this.form.updateValueAndValidity();
      // this.handleLinkedLicense();
    }
    this.removeMandatoryForTemplate(['icDrawerEntity', 'icDrawerFirstAddress', 'icDrawercountry']);
  }

  updateBeneficiaries(): any[] {
    this.updatedBeneficiaries = [];
    if (!this.form.get('icDraweeEntity')[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED]) {
      this.beneficiaries.forEach(value => {
        if (value.value.entity === '&#x2a;') {
          const beneficiary: { label: string; value: any } = {
            label: value.label,
            value: value.value
          };
          this.updatedBeneficiaries.push(beneficiary);
        }
      });
    }
    if (this.form.get('icDraweeEntity').value.shortName !== undefined && this.form.get('icDraweeEntity').value.shortName !== '') {
      this.beneficiaries.forEach(value => {
        if (this.form.get('icDraweeEntity').value.shortName === value.value.entity || value.value.entity === '&#x2a;') {
          const beneficiary: { label: string; value: any } = {
            label: value.label,
            value: value.value
          };
          this.updatedBeneficiaries.push(beneficiary);
        }
      });
    }
    return this.updatedBeneficiaries;
  }

  getBeneficiariesAsList(body: any) {
    this.counterpartyDetailsList = body;
    this.counterpartyDetailsList.items.forEach(value => {
      const beneficiary: { label: string; value: any } = {
        label: this.commonService.decodeHtml(value.name),
        value: {
          label: this.commonService.decodeHtml(value.shortName),
          swiftAddressLine1: this.commonService.decodeHtml(value.swiftAddress.line1),
          swiftAddressLine2: this.commonService.decodeHtml(value.swiftAddress.line2),
          swiftAddressLine3: this.commonService.decodeHtml(value.swiftAddress.line3),
          country: value.country,
          entity: decodeURI(value.entityShortName),
          shortName: this.commonService.decodeHtml(value.shortName),
          name: this.commonService.decodeHtml(value.name)
        }
      };
      this.beneficiaries.push(beneficiary);
      this.updatedBeneficiaries.push(beneficiary);
    });
  }

  getCountryDetail() {
    this.commonService.getCountries().subscribe(data => {
      this.updateCountries(data);
    });
  }

  updateCountries(body: any) {
    this.countryList = body;
    this.countryList.countries.forEach(value => {
      const country: { label: string; value: any } = {
        label: value.alpha2code,
        value: {
          label: value.alpha2code,
          shortName: value.alpha2code,
          name: value.name
        }
      };
      this.country.push(country);
      const beneCountry: { label: string; value: any } = {
        label: value.alpha2code,
        value: {
          label: value.alpha2code,
          shortName: value.alpha2code,
          name: value.name
        }
      };
      this.beneficiaryCountry.push(beneCountry);
      this.updateCountryValues();
    });
  }

  setValueToNull(fieldName: any[]) {
    let index: any;
    for (index = 0; index < fieldName.length; index++) {
      this.form.controls[fieldName[index]].setValue(null);
    }
    this.form.updateValueAndValidity();
  }

  updateCountryValues() {
    if (this.commonService.isNonEmptyField('icDrawercountry', this.form) &&
     this.commonService.isNonEmptyValue(this.form.get('icDrawercountry').value) &&
     this.beneficiaryCountry.length > 0) {
      const draweecountry = this.form.get('icDrawercountry').value;
      if (this.commonService.isNonEmptyValue(draweecountry) && draweecountry !== '') {
        const exists = this.beneficiaryCountry.filter(
          task => task.value.shortName === draweecountry.shortName);
        if (this.commonService.isNonEmptyValue(exists) && exists.length > 0) {
          this.form.get('icDrawercountry').setValue( this.beneficiaryCountry.filter(
            task => task.value.shortName === draweecountry.shortName)[0].value);
        }
      }
    }
  }

  updateEntityBeneValues() {
    if (this.tnxTypeCode !== FccGlobalConstant.N002_AMEND) {
      if (this.form.get('icDraweeEntity') && this.form.get('icDraweeEntity').value) {
        const draweeEntity = this.stateService.getValue('icDrawerDraweeDetails', 'icDraweeEntity', false);
        if (draweeEntity ) {
          let drawee = this.entities.filter(
            task => task.label === draweeEntity);
          this.form.get('icDraweeEntity').setValue( drawee[0].value);
        }
      }
    }
    if (this.form.get('icDrawerEntity') && this.form.get('icDrawerEntity').value) {
      const draweeEntity = this.stateService.getValue('icDrawerDraweeDetails', 'icDrawerEntity', false);
      if (draweeEntity && this.updatedBeneficiaries !== undefined && this.updatedBeneficiaries.length > 0) {

        let drawer = this.updatedBeneficiaries.filter(
          task => task.label === draweeEntity);
        this.form.get('icDrawerEntity').setValue( drawer[0].label);
      }
    }
    else if (this.benePreviousValue !== undefined){
      this.form.get('icDrawerEntity').setValue(this.benePreviousValue);
    }
  }

  removeMandatoryForTemplate(fields: any) {
    if (this.option === FccGlobalConstant.TEMPLATE) {
      this.setMandatoryFields(this.form, fields, false);
    }
  }

  ngOnDestroy() {
    this.stateService.setStateSection('icDrawerDraweeDetails', this.form);
  }
}
