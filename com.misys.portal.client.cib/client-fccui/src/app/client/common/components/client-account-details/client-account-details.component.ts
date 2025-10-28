import { DatePipe, TitleCasePipe } from '@angular/common';
import { Component,OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { TranslateService } from '@ngx-translate/core';
import { AccountDetailsComponent, CashCommonDataService, CommonService, DashboardService, DropDownAPIService, FCCFormGroup, FccGlobalConstant, FccGlobalConstantService, FormControlService, FormModelService, HOST_COMPONENT, ProductMappingService } from 'fccui';
import { MessageService } from 'primeng';
import { Subscription } from 'rxjs';

@Component({
  selector: 'app-client-account-details',
  templateUrl: './client-account-details.component.html',
  styleUrls: ['./client-account-details.component.scss'],
  providers: [{ provide: HOST_COMPONENT, useExisting: ClientAccountDetailsComponent }]
})
export class ClientAccountDetailsComponent extends AccountDetailsComponent implements OnInit {
form: FCCFormGroup;
  params: string = 'params';
  module = `${this.translateService.instant('AccountDetailsComponent')}`;
  mode:any;
  detailsResponse;
  subscriptions: Subscription[] = [];
  apiModel;
  operation;
  option;
  useOnChange = true;
  accountTypeOptions = [];
  accounts = [];
  accountNumberSelectionNoteTxt : string;
  accountDetailsData : any;
  startPeriodDate: any;
  endPeriodDate: any;
  showStartPeriod: any;
  showEndPeriod: any;
  entityReq: any;
  accountOwnerType: any;
  userAccountBalance;
  hasStatementPermission : boolean = false;
  customStartDate: any;
  customEndDate: any;
  thresholdSearchPeriod: number;
  longerPeriodStartDate: any;
  fetching = true;
  longerPeriodEndDate: any;
  applicationDate: any;
  accountNumber: any;
  entityResponse: any;
  toastPosition = 'top-left';
  visible = false;
  position = 'top-left';
  requestAccountStatementSuccessMessage: any;
  requestAccountStatementSimilarMessage1: any;
  requestAccountStatementSimilarMessage2: any;
  successRequest = false;
  similarRequest = false;
  downloadCenter = 'downloadCenter';
  download = 'accountStatementDownload';
  makeNewRequest = 'makeNewRequest';
  selectedFormat: any;
  selectedEntity: any;
  dir = localStorage.getItem('langDir');
  contextPath: any;
  selectFormatOptions = [];
  longerPeriodValue: any;
  periodOptions = [];
  statementAttachmentId;
  statementFileName;
  statementStatus;
  preparingFile = false;
  requestAccountStatementprepdownloadMessage1: any;
  requestAccountStatementprepdownloadMessage2: any;
  dateRangePeriod: any;
  lastEmittedListdefInputParams: any = null;
  entityDataArray = [];
  entityId: string;
  multiEntity: boolean = true;

  constructor(
    protected commonService: CommonService,
    protected formControlService: FormControlService,
    protected translateService: TranslateService,
    protected productMappingService: ProductMappingService,
    protected router: Router,
    protected titleCasePipe: TitleCasePipe,
    protected dropdownAPIService: DropDownAPIService,
    protected datePipe: DatePipe,
    protected dashboardService: DashboardService,
    protected activatedRoute: ActivatedRoute,
    public translate: TranslateService,
    protected messageService: MessageService,
    protected fccGlobalConstantService: FccGlobalConstantService,
    protected cashCommonDataService: CashCommonDataService,
    protected formModelService: FormModelService
  ) {
    super(
      commonService,
      formControlService,
      translateService,
      productMappingService,
      router,
      titleCasePipe,
      dropdownAPIService,
      datePipe,
      dashboardService,
      activatedRoute,
      translate,
      messageService,
      fccGlobalConstantService,
      cashCommonDataService,
      formModelService
    );
  }

    ngOnInit(): void {
    super.ngOnInit();
  }

  setupAccountNumberListener() {
    const accountNumberCtrl = this.form?.get('accountNumber');
    if (accountNumberCtrl) {
      accountNumberCtrl.valueChanges.subscribe(() => {
        this.onChangeaccountNumber();
      });
    }
  }

  private setupAccountNameListener() {
    const accountNameCtrl = this.form?.get('accountName');
    if (accountNameCtrl) {
      accountNameCtrl.valueChanges.subscribe(() => {
        this.updateDerivedFields();
      });
    }
  }

  private setupAvailableBalanceListener() {
    const availableBalanceCtrl = this.form?.get('availableBalance');
    if (availableBalanceCtrl) {
      availableBalanceCtrl.valueChanges.subscribe(() => {
        this.updateDerivedFields();
      });
    }
  }

  setupEntityAccountForm(formData: any) {
    super.setupEntityAccountForm(formData);
  // Hide dependent fields initially
  this.setRenderedForFields(false);
    this.setupAccountNumberListener();
  this.setupAccountNameListener();
  this.setupAvailableBalanceListener();
    this.setupLedgerBalanceListener();
    this.setupCreditLeftListener();
  // Hide credit-card specific fields
  this.setRenderedForCreditFields(false);
  this.setupCardTypeListener();
  this.updateCreditCardFieldVisibility();
  }
  private setupLedgerBalanceListener() {
    const ledgerBalanceCtrl = this.form?.get('ledgerBalance');
    if (ledgerBalanceCtrl) {
      ledgerBalanceCtrl.valueChanges.subscribe(() => {
        this.updateDerivedFields();
      });
    }
  }

  private setupCreditLeftListener() {
    const creditLeftCtrl = this.form?.get('credit_Left_to_use');
    if (creditLeftCtrl) {
      creditLeftCtrl.valueChanges.subscribe(() => {
        this.updateDerivedFields();
      });
    }
  }

  // Listen for card type changes
  private setupCardTypeListener() {
    const cardTypeCtrl = this.form?.get('card_Type');
    if (cardTypeCtrl) {
      cardTypeCtrl.valueChanges.subscribe(() => {
        this.updateCreditCardFieldVisibility();
      });
    }
  }

  generateIBANFromAccountNumber() {
    const accountNumberCtrl = this.form.get('accountNumber');
    const ibanCtrl = this.form.get('IBAN_Number');
    const countryCodeCtrl = this.form.get('countryCode'); // Get countryCode from form by ID
    if (accountNumberCtrl && ibanCtrl && countryCodeCtrl) {
      const accountNumber = accountNumberCtrl.value;
      const countryCode = countryCodeCtrl.value || 'AE'; // Use value from form, fallback to 'AE'
      const iban = `${countryCode}00${accountNumber}`;
      ibanCtrl.setValue(iban);
      // eslint-disable-next-line no-console
      //console.log('Generated IBAN', iban);
    }
  }

  onChangeaccountNumber() {
    // Call parent logic if needed
    if (super.onChangeaccountNumber) {
      super.onChangeaccountNumber();
    }
    this.generateIBANFromAccountNumber();

    // Show or hide dependent fields based on accountNumber selection
    const accountNumberCtrl = this.form?.get('accountNumber');
    const hasSelection = !!accountNumberCtrl && !!accountNumberCtrl.value;
    this.setRenderedForFields(!!hasSelection);

    // Defer updating derived fields until backend-populated fields arrive
    this.scheduleDerivedFieldsUpdateAfterBackend();

  // Ensure credit fields visibility
  this.updateCreditCardFieldVisibility();
  }

  private accountNameWatcher: Subscription | null = null;

  private scheduleDerivedFieldsUpdateAfterBackend() {
    const accountNameCtrl = this.form?.get('accountName');
    if (!accountNameCtrl) { return; }

    if (accountNameCtrl.value) {
      this.updateDerivedFields();
      return;
    }

    if (this.accountNameWatcher) {
      this.accountNameWatcher.unsubscribe();
      this.accountNameWatcher = null;
    }

    this.accountNameWatcher = accountNameCtrl.valueChanges.subscribe(val => {
      if (val) {
        this.updateDerivedFields();
        if (this.accountNameWatcher) {
          this.accountNameWatcher.unsubscribe();
          this.accountNameWatcher = null;
        }
      }
    });
    this.subscriptions.push(this.accountNameWatcher);
  }

  private extractCardType(accountName: string): string | null {
    if (!accountName) { return null; }
    const regex = /^[A-Za-z]{3}\s+\d+\s+(.*)$/;
    const m = accountName.match(regex);
    if (m && m[1]) {
      return m[1].trim();
    }

    const numberSeq = /(\d{4,})/g; // sequences of 4+ digits
    let lastMatch: RegExpExecArray | null = null;
    let execRes: RegExpExecArray | null;
    while ((execRes = numberSeq.exec(accountName)) !== null) {
      lastMatch = execRes;
    }
    if (lastMatch) {
      return accountName.substring(lastMatch.index + lastMatch[0].length).trim() || null;
    }
    return null;
  }

  private updateDerivedFields() {
    if (!this.form) { return; }

  const accountNumberCtrl = this.form.get('accountNumber');
  const ccNumberCtrl = this.form.get('cc_Number');
  const accountNameCtrl = this.form.get('accountName');
  const cardTypeCtrl = this.form.get('card_Type');
  const psCtrl = this.form.get('ps');
  const availableBalanceCtrl = this.form.get('availableBalance');
  const creditLeftCtrl = this.form.get('credit_Left_to_use');
  const ledgerBalanceCtrl = this.form.get('ledgerBalance');
  const totalLimitCtrl = this.form.get('totalLimit');
  const creditLeftToUseCtrl = this.form.get('creditLeftToUse');
  const ccTotalLimitCtrl = this.form.get('cc_totalLimit');

    if (accountNameCtrl && ccNumberCtrl) {
      const rawName: string = accountNameCtrl.value || '';
      const parts = rawName.trim().split(/\s+/);
      if (parts.length >= 2) {
        const secondWord = parts[1];
        if (secondWord && ccNumberCtrl.value !== secondWord) {
          ccNumberCtrl.setValue(secondWord, { emitEvent: false });
        }
      }
    }

    let derivedCardType: string | null = null;
    if (accountNameCtrl) {
      derivedCardType = this.extractCardType(accountNameCtrl.value);
    }
    if (cardTypeCtrl && derivedCardType && cardTypeCtrl.value !== derivedCardType) {
      cardTypeCtrl.setValue(derivedCardType, { emitEvent: false });
    }

    const currentCardType = (cardTypeCtrl?.value || derivedCardType || '').toLowerCase();
    const isCreditCard = currentCardType === 'credit card account';

    if (psCtrl) {
      let psValue = 'SECONDARY';
      if (currentCardType === 'savings account' || currentCardType === 'current account') {
        psValue = 'PRIMARY';
      }
      if (psCtrl.value !== psValue) {
        psCtrl.setValue(psValue, { emitEvent: false });
      }
    }

    const hasAccountNumber = !!accountNumberCtrl && !!accountNumberCtrl.value;
    if (hasAccountNumber) {
      if (isCreditCard) {
        if (availableBalanceCtrl && creditLeftToUseCtrl) {
          const avail = availableBalanceCtrl.value;
          if (creditLeftToUseCtrl.value !== avail) {
            creditLeftToUseCtrl.setValue(avail, { emitEvent: false });
          }
        }
        if (ledgerBalanceCtrl && creditLeftToUseCtrl && ccTotalLimitCtrl) {
          const ledger = Number(ledgerBalanceCtrl.value) || 0;
          const credit = Number(creditLeftToUseCtrl.value) || 0;
          const sum = ledger + credit;
          if (ccTotalLimitCtrl.value !== sum) {
            ccTotalLimitCtrl.setValue(sum, { emitEvent: false });
          }
        }
      } else {
        creditLeftToUseCtrl?.setValue(null, { emitEvent: false });
        ccTotalLimitCtrl?.setValue(null, { emitEvent: false });
      }
    }

    if (isCreditCard) {
      if (availableBalanceCtrl && creditLeftCtrl) {
        const avail = availableBalanceCtrl.value;
        if (creditLeftCtrl.value !== avail) {
          creditLeftCtrl.setValue(avail, { emitEvent: false });
        }
      }
      if (ledgerBalanceCtrl && creditLeftCtrl && totalLimitCtrl) {
        const ledger = Number(ledgerBalanceCtrl.value) || 0;
        const credit = Number(creditLeftCtrl.value) || 0;
        const sum = ledger + credit;
        if (totalLimitCtrl.value !== sum) {
          totalLimitCtrl.setValue(sum, { emitEvent: false });
        }
      }
    } else {
      creditLeftCtrl?.setValue(null, { emitEvent: false });
      totalLimitCtrl?.setValue(null, { emitEvent: false });
    }

  this.updateCreditCardFieldVisibility();
  }

  private setRenderedForFields(rendered: boolean) {
    const ids = [
      'value_Date',
      'valueDateRange',
      'checkNumber',
      'from',
      'to',
      'description',
      'transactionType'
    ];

    ids.forEach(id => {
      const ctrl: any = this.form?.get(id);
      if (ctrl && ctrl[this.params] && typeof ctrl[this.params] === 'object') {
        ctrl[this.params][FccGlobalConstant.RENDERED] = rendered;
      }
    });
  }

  private setRenderedForCreditFields(rendered: boolean) {
    const ccIds = [
      'totalLimit',
      'card_Type',
      'credit_Left_to_use',
  'creditLeftToUse',
  'cc_totalLimit',
  'cc_Number',
      'ps',
      'expiryDate'
    ];

    ccIds.forEach(id => {
      const ctrl: any = this.form?.get(id);
      if (ctrl && ctrl[this.params] && typeof ctrl[this.params] === 'object') {
        ctrl[this.params][FccGlobalConstant.RENDERED] = rendered;
      }
    });
  }

  private updateCreditCardFieldVisibility() {
    const cardTypeCtrl = this.form?.get('card_Type');
    const value = (cardTypeCtrl?.value || '').toString().trim().toLowerCase();
    const isCreditCard = value === 'credit card account';
    this.setRenderedForCreditFields(isCreditCard);

    // Hide expiry_renewal_date when the account is a credit card
    const expiryRenewalCtrl: any = this.form?.get('expiry_renewal_date');
    if (expiryRenewalCtrl && expiryRenewalCtrl[this.params] && typeof expiryRenewalCtrl[this.params] === 'object') {
      expiryRenewalCtrl[this.params][FccGlobalConstant.RENDERED] = !isCreditCard;
    }
  }

}
