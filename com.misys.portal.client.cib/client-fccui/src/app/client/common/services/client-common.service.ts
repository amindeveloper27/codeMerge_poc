import { LocationStrategy, DatePipe } from '@angular/common';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable, RendererFactory2 } from '@angular/core';
import { MatIconRegistry } from '@angular/material/icon';
import { DomSanitizer, Title } from '@angular/platform-browser';
import { Router, ActivatedRoute } from '@angular/router';
import { TranslateService } from '@ngx-translate/core';
import { AmountService, CommonService, CurrencyConverterPipe, DeepLinkingService, FccGlobalConstant, FccGlobalConstantService, FileUploadHandlerService, LicenseDetailsHandlerService, ListDefService, NudgesService, FCCFormGroup, FCCFormControl } from 'fccui';
import { DialogService, MessageService } from 'primeng';
import { Observable } from 'rxjs';
import { ClientFccGlobalConstantService } from './client-fcc-global-constant.service';
import { ClientDropdownFormControl, ClientInputTextControl } from '../../base/model/form-controls.model';

@Injectable({
  providedIn: 'root'
})
export class ClientCommonService extends CommonService {

  iconsPath = this.getContextPath() + '/content/FCCUI/assets/icons/';
  // Added for local Angular Server and Development. Please comment above code and uncomment below lines.
  // iconsPath = '/assets/icons/';
  MF = 'MF';

  constructor(
    protected http: HttpClient,
    public fccGlobalConstantService: FccGlobalConstantService,
    public translate: TranslateService,
    public locationStrategy: LocationStrategy,
    protected router: Router,
    protected matIconRegistry: MatIconRegistry,
    protected domSanitizer: DomSanitizer,
    public fileUploadHandlerService: FileUploadHandlerService,
    public licenseDetailsHandlerService: LicenseDetailsHandlerService,
    protected route: ActivatedRoute,
    protected titleService: Title,
    protected listDefService: ListDefService,
    protected dialogService: DialogService,
    protected nudgesService: NudgesService,
    protected deepLinkingSerice: DeepLinkingService,
    protected messageService: MessageService,
    protected currencyConverterPipe: CurrencyConverterPipe,
    protected datePipe: DatePipe,
    rendererFactory: RendererFactory2,
    protected amountService: AmountService,
    public clientFccGlobalConstantService: ClientFccGlobalConstantService
  ) {
    super(
      http,
      fccGlobalConstantService,
      translate,
      locationStrategy,
      router,
      matIconRegistry,
      domSanitizer,
      fileUploadHandlerService,
      licenseDetailsHandlerService,
      route,
      titleService,
      listDefService,
      dialogService,
      nudgesService,
      deepLinkingSerice,
      messageService,
      currencyConverterPipe,
      datePipe,
      rendererFactory,
      amountService
    );
  }

  getContextPath() {
    return this.fccGlobalConstantService.contextPath;
  }

  protected registerCustomMatIcon(iconName: string, iconFileName: string) {
    this.matIconRegistry.addSvgIcon(
      iconName,
      this.domSanitizer.bypassSecurityTrustResourceUrl(`${this.iconsPath}${iconFileName}`)
    );
  }

  // Customization - Login Function //
  login(data, lang: string, preferredMode?: any): Observable<any> {
    const headers = new HttpHeaders({ contentType: FccGlobalConstant.APP_JSON });
    data.mode = data.mode ? data.mode : '';
    data.tandcflag = data.tandcflag ? data.tandcflag : '';
    data.newUserName = data.newUserName ? data.newUserName : '';
    data.newPasswordValue = data.newPasswordValue ? data.newPasswordValue : '';
    data.newPasswordConfirm = data.newPasswordConfirm ? data.newPasswordConfirm : '';
    data.phone = data.phone ? data.phone : '';
    data.email = data.email ? data.email : '';
    data.nextScreen = data.nextScreen ? data.nextScreen : '';
    preferredMode = preferredMode ? preferredMode : '';
    //vaco datas
    data.vasco_primary_key_web = data.vasco_primary_key_web ? data.vasco_primary_key_web : '';
    data.vasco_serial_number_web = data.vasco_serial_number_web ? data.vasco_serial_number_web : '';
    data.vasco_mobile_number_web = data.vasco_mobile_number_web ? data.vasco_mobile_number_web : '';
    data.vasco_token_web = data.vasco_token_web ? data.vasco_token_web : '';
    data.vasco_account_name_web = data.vasco_account_name_web ? data.vasco_account_name_web : '';
    data.vasco_finger_print_web = data.vasco_finger_print_web ? data.vasco_finger_print_web : '';
    data.vasco_OTP_web = data.vasco_OTP_web ? data.vasco_OTP_web : '';

    const requestPayload = {
      userData: {
        username: data.username,
        company: data.corporateid,
        userSelectedLanguage: lang
      },
      requestData: {
        password: data.password,
        mode: data.mode,
        tandcflag: data.tandcflag,
        newUserName: data.newUserName,
        newPasswordValue: data.newPasswordValue,
        newPasswordConfirm: data.newPasswordConfirm,
        phone: data.phone,
        email: data.email,
        nextScreen: data.nextScreen,
        preferredMode
      },
      vascoData: {
        vasco_primary_key_web: data.vasco_primary_key_web,
        vasco_serial_number_web: data.vasco_serial_number_web,
        vasco_mobile_number_web: data.vasco_mobile_number_web,
        vasco_token_web: data.vasco_token_web,
        vasco_account_name_web: data.vasco_account_name_web,
        vasco_finger_print_web: data.vasco_finger_print_web,
        vasco_OTP_web: data.vasco_OTP_web
      },
    };
    return this.http.post<any>(
      this.fccGlobalConstantService.fccLogin,
      requestPayload,
      { headers, withCredentials: true }
    );
  }

  getIsStaticAccountEnabled(): boolean {
    return this.isStaticAccountEnabled;
  }
  // Customization - Login Function //

  validateProductCodeWithRefId(productCode: any, refId: any) {
    if (refId !== undefined && refId !== null && refId !== '') {
      const prodCodeFromRefId = refId.substring(FccGlobalConstant.LENGTH_0, FccGlobalConstant.LENGTH_2);
      if (productCode && prodCodeFromRefId !== productCode && prodCodeFromRefId != this.MF) {/** Customization for FT MF ( && prodCodeFromRefId != this.MF) */
        this.router.navigateByUrl('/dummy', { skipLocationChange: true }).then(() => {
          this.getDashboardUrl();
          this.router.navigate([this.globalDashboardUrl]);
        });
      }
    }
  }

  getUnitPrice(Fund_mf: string) {
    const url = this.clientFccGlobalConstantService.getUnitPrice;
    const headers = this.getCacheEnabledHeaders();
    return this.http.post<{
      MFType_UP: string,
      Fund_Available?: 'false' | 'true',
      error_MSG?: string
    }>(url, { Fund_mf }, { headers });
  }

  getFundDetails(body: { Cust_ref_id: string, Fund_mf_sell: string }) {
    const url = this.clientFccGlobalConstantService.getFundDetails;
    const headers = this.getCacheEnabledHeaders();
    return this.http.post<{
      MFType_UP: string,
      MFType_UH: string,
      error_MSG?: string,
      valid?: boolean
    }>(url, body, { headers });
  }

  validateAccount(accountNo?: string): Observable<any> {
    const url = this.clientFccGlobalConstantService.getAccountValid;
    const headers = this.getCacheEnabledHeaders();
    const reqURl = { account_number: accountNo };
    return this.http.post<any>(url, reqURl, { headers });
  }

  validateIbanChecker(form: FCCFormGroup, fieldName: string) {
    if (form?.get(fieldName)) {
      form.get(fieldName).setErrors(null);
      if (form?.get(fieldName)?.value) {
        const sIban = form?.get(fieldName)?.value
        const isIbanValid = this.isIBAN(sIban);
        if (!isIbanValid) {
          form.get(fieldName).setErrors({ InvalidIBANNo: true });
        }
      }
    }
  }

  isIBAN(sIban): boolean {
    return this._getIBANchecksum(sIban) === 1;
  }

  _getIBANchecksum(sIban, landcode = '') {
    var skipChars = " .-_,/",
      sIbanDigits = "",
      sIbanMixed = "",
      sLCCS = "",
      curChar: any = "";
    if (sIban.length < 5 || sIban.length > 35) {
      return -1;
    }

    if (landcode == null || landcode === "") {
      sLCCS = sIban.substring(0, 4);
      sIbanMixed = sIban.substring(4, sIban.length) + sLCCS.toUpperCase();
    }
    else {
      sLCCS = landcode + "00";
      sIbanMixed = sIban + sLCCS.toUpperCase();
    }

    for (var i = 0; i < sIbanMixed.length; i++) {
      curChar = sIbanMixed.charAt(i);
      if (!isNaN(curChar)) {
        sIbanDigits += "" + curChar;
      }
      else if (skipChars.indexOf(curChar) > 0) {
        continue;
      }
      else if (curChar.charCodeAt(0) < 65 || curChar.charCodeAt(0) > 90) {
        return -1;
      }
      else {
        sIbanDigits += curChar.charCodeAt(0) - 55;
      }
    }

    return (this._largeModulus(sIbanDigits, 97));
  }

  _largeModulus(sNumber, modulus: number) {
    let i: number = 0;
    let j: number = 0;
    let sRebuild: any = new Array();
    let r: number = 0;

    for (i = 0; i < sNumber.length + 6; i += 6) {
      var sItem = sNumber.substring(i, i + 6);
      if (sItem !== "") {
        sRebuild[j++] = sNumber.substring(i, i + 6);
      }
    }
    for (i = 0; i < sRebuild.length; i++) {
      r = Number(r + "" + sRebuild[i]) % modulus;
    }
    return r;
  }

  upgradeControlsToClientFCC(form: FCCFormGroup, controls: string[]): void {
    controls.forEach(controlName => {
      const originalControl = form.get(controlName);
      const fieldType = originalControl['type'];
      const value = originalControl.value;


      let clientControl;
      switch (fieldType) {
        case 'input-dropdown':
          clientControl = new ClientDropdownFormControl(controlName, value, this.translate, originalControl['params']);
          break;
        case 'input-text':
          clientControl = new ClientInputTextControl(controlName, value, this.translate, originalControl['params']);
          break;
      }

      if (clientControl) {
        if (originalControl.disabled) {
          clientControl.disable({ emitEvent: false });
        }

        (form as any).controls[controlName] = clientControl
      }
    })
  }

  removeError(field: any, error) {
    const errors = field?.errors;
    if (errors && errors[error]) {
      delete errors[error];

      // If there are no more errors, set null; otherwise, update the remaining errors
      field.setErrors(Object.keys(errors).length ? errors : null);
    }
  }

  getAccountStatementBalance(accountId: string) {
    const url = this.clientFccGlobalConstantService.getAccountStatementBalance;
    const headers = this.getCacheEnabledHeaders();
    return this.http.post<{
      availableBalance: string,
    }>(url, { accountId }, { headers });
  }

  getAdvices(refId: string, adviceType: 'sw' | 'dr' | 'cr') {
    const url = this.clientFccGlobalConstantService.getAdvices;
    const headers = this.getCacheEnabledHeaders();
    return this.http.post<{adviceData: string}>(url, { refId, adviceType }, { headers });
  }

}
