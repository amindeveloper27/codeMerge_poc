import { MatSidenavModule } from '@angular/material/sidenav';
/* tslint:disable */
 
import { ClientAppComponent } from './app.component';
import {
    FccTranslationService, CheckTimeoutService, DynamicContentComponent, ComponentService, FccCorporateModule,
    FccCommonModule, FccGlobalConstant, CalendarComponent, CheckboxComponent, InputTextComponent,
    AmountComponent, Interceptor, MultiselectComponent, FormResolverModule,
    InputtextareaComponent, FccRetrievecredentialModule, AppModule, UtilityService, LocaleService,
    CommonService,
    FccGlobalConstantService,
    CssLoaderService,
    ProductService,
    FormSubmitService,
    DynamicContentComponentService,
    PdfGeneratorService,
    GraphColorService,
    AccountLookupService,
    TableService,
    FTCommonService,
    ResolverService
} from 'fccui';
 
import { OverlayModule } from '@angular/cdk/overlay';
import { CheckboxModule } from 'primeng/checkbox';
import { CalendarModule } from 'primeng/calendar';
import { BrowserModule, Title } from '@angular/platform-browser';
import { CUSTOM_ELEMENTS_SCHEMA, LOCALE_ID, NgModule } from '@angular/core';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { RouterModule } from '@angular/router';
import { RecaptchaV3Module, RECAPTCHA_V3_SITE_KEY, RecaptchaModule, RecaptchaFormsModule, RECAPTCHA_SETTINGS, RecaptchaSettings } from 'ng-recaptcha';
import { MultiSelectModule } from 'primeng/multiselect';
import { TableModule } from 'primeng/table';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { RadioButtonModule } from 'primeng/radiobutton';
import { DropdownModule } from 'primeng/dropdown';
import { HTTP_INTERCEPTORS, HttpClient, HttpClientModule, HttpClientXsrfModule } from '@angular/common/http';
import { MessageModule } from 'primeng/message';
import { KeyFilterModule } from 'primeng/keyfilter';
import { InputSwitchModule } from 'primeng/inputswitch';
import { ProgressBarModule } from 'primeng/progressbar';
import { TabViewModule } from 'primeng/tabview';
import { SlideMenuModule } from 'primeng/slidemenu';
import { SidebarModule } from 'primeng/sidebar';
import { TranslateModule, TranslateLoader } from '@ngx-translate/core';
import { BreadcrumbModule } from 'primeng/breadcrumb';
import { MenubarModule } from 'primeng/menubar';
import { ToastModule } from 'primeng/toast';
const contextPath = window[FccGlobalConstant.CONTEXT_PATH];
import { OverlayPanelModule } from 'primeng/overlaypanel';
import { NgIdleModule } from '@ng-idle/core';
import { NgIdleKeepaliveModule } from '@ng-idle/keepalive';
import { MatIconModule } from '@angular/material/icon';
import { MatExpansionModule } from '@angular/material/expansion';
import { MAT_DATE_LOCALE } from '@angular/material/core';
import { CurrencyPipe, registerLocaleData } from '@angular/common';
import { MatLegacyTooltipModule as MatTooltipModule } from '@angular/material/legacy-tooltip';
import { MatLegacyRadioModule as MatRadioModule } from '@angular/material/legacy-radio';
import { MatLegacyCheckboxModule as MatCheckboxModule } from '@angular/material/legacy-checkbox';
import { MatLegacyFormFieldModule as MatFormFieldModule } from '@angular/material/legacy-form-field';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatLegacyInputModule as MatInputModule } from '@angular/material/legacy-input';
import { MatLegacySelectModule as MatSelectModule } from '@angular/material/legacy-select';
import { MatLegacyCardModule as MatCardModule } from '@angular/material/legacy-card';
import { MatButtonToggleModule } from '@angular/material/button-toggle';
import { MatLegacySlideToggleModule as MatSlideToggleModule } from '@angular/material/legacy-slide-toggle';
import { CardModule } from 'primeng/card';
import { InputTextModule } from 'primeng/inputtext';
import localeFr from '@angular/common/locales/fr';
import localeAr from '@angular/common/locales/ar';
import localeUS from '@angular/common/locales/en';
import { AppRoutingModule } from './app-routing.module';
import { AngularEditorModule } from '@kolkov/angular-editor';
import { RatingModule } from 'primeng/rating';
import { FullCalendarModule } from '@fullcalendar/angular';
import { ClientCommonService } from './client/common/services/client-common.service';
import { ClientFccGlobalConstantService } from './client/common/services/client-fcc-global-constant.service';
import { ClientFccTranslationService } from './client/common/services/client-fcc-translation.service';
import { ClientCssLoaderService } from './client/common/services/client-css-loader.service';
 
import { ClientCsfBeneficiaryGeneralDetailsComponent } from './client/components/client-csf-beneficiary-general-details/client-csf-beneficiary-general-details.component';
import { ClientDynamicContentComponentService } from './client/common/services/client-dynamic-content-component.service';
import { FtCashProductService } from 'fccui/src/app/corporate/cash/ft/cash-fund-transfer/services/ft-cash-product.service';
import { ClientFtCashProductService } from './corporate/cash/ft/cash-fund-transfer/services/client-ft-cash-product.service';
 
import { ClientViewComponent } from './client/common/components/client-view/client-view.component';
import { ClientProductComponent } from './client/common/components/client-product/client-product.component';
import { ClientAdminComponent } from './client/common/components/client-admin/client-admin.component';
import { ClientDynamicComponent } from './client/base/services/client-dynamic.component';
import { ClientPdfGeneratorService } from './client/common/services/client-pdf-generator.service';
import { ClientLoginComponent } from './client/common/component/client-login/client-login.component';
import { ClientLogoutComponent } from './client/common/component/client-logout/client-logout.component';
import { ClientGraphService } from './client/common/services/client-graph.service';
import { ClientProductService } from './client/base/services/client-product.service';
import { ClientFormSubmitService } from './client/common/services/client-form-submit.service';
import { ClientSeMfregGeneralDetailsComponent } from './client/common-services/se/email/initiation/client-se-mfreg-general-details/client-se-mfreg-general-details.component';
import { ClientSessionWarningDialogComponent } from './client/common/component/client-session-warning-dialog/client-session-warning-dialog.component';
import { ClientReAuthComponent } from './client/common/component/client-re-auth/client-re-auth.component';
import { IcAmountDetailsComponent } from './client/corporate/trade/ic/initiation/components/ic-amount-details/ic-amount-details.component';
import { ClientIcProductComponent } from './client/corporate/trade/ic/initiation/components/client-ic-product/client-ic-product.component';
import { IcBankDetailsComponent } from './client/corporate/trade/ic/initiation/components/ic-bank-details/ic-bank-details.component';
import { IcDrawerDraweeComponent } from './client/corporate/trade/ic/initiation/components/ic-drawer-drawee/ic-drawer-drawee.component';
import { IcFileUploadDetailsComponent } from './client/corporate/trade/ic/initiation/components/ic-file-upload-details/ic-file-upload-details.component';
import { IcFileUploadDialogComponent } from './client/corporate/trade/ic/initiation/components/ic-file-upload-dialog/ic-file-upload-dialog.component';
import { IcGeneralDetailsClientComponent } from './client/corporate/trade/ic/initiation/components/ic-general-details-client/ic-general-details-client.component';
import { IcInstructionsToBankComponent } from './client/corporate/trade/ic/initiation/components/ic-instructions-to-bank/ic-instructions-to-bank.component';
import { IcShipmentDetailsComponent } from './client/corporate/trade/ic/initiation/components/ic-shipment-details/ic-shipment-details.component';
import { ClientUiInstructionsForBankComponent } from './client/corporate/trade/ui/initiation/components/client-ui-instructions-for-bank/client-ui-instructions-for-bank.component';
import { ClientAuditTrailsComponent } from './client/corporate/trade/common/components/client-audit-trails/client-audit-trails.component';
import { ClientHeaderComponent } from './client/common/component/client-header/client-header.component';
import { ClientTermAndConditionDetailsComponent } from './client/common/component/client-term-and-condition-details/client-term-and-condition-details.component';
import { ClientTermsAndConditionComponent } from './client/common/component/client-terms-and-condition/client-terms-and-condition.component';
import { ClientVascoStepOneComponent } from './client/common/component/client-vasco-step-one/client-vasco-step-one.component';
import { ClientVascoStepThreeComponent } from './client/common/component/client-vasco-step-three/client-vasco-step-three.component';
import { ClientVascoStepTwoComponent } from './client/common/component/client-vasco-step-two/client-vasco-step-two.component';
import { ClientIntGeneralDetailsComponent } from './client/corporate/cash/fund transfer/ft/internal/client-int-general-details/client-int-general-details.component';
import { ClientAccountsLookupService } from './client/common/services/client-accounts-lookup.service';
import { ClientMt101GeneralDetailsComponent } from './client/corporate/cash/fund transfer/ft/MT101/client-mt101-general-details/client-mt101-general-details.component';
import { ClientMt103GeneralDetailsComponent } from './client/corporate/cash/fund transfer/ft/MT103/client-mt103-general-details/client-mt103-general-details.component';
import { ClientDomGeneralDetailComponent } from './client/corporate/cash/fund transfer/ft/domestic/client-dom-general-detail/client-dom-general-detail.component';
import { ClientTptGeneralDetailsComponent } from './client/corporate/cash/fund transfer/ft/tpt/client-tpt-general-details/client-tpt-general-details.component';
import { ClientSeProductComponent } from './client/common-services/se/email/initiation/client-se-product/client-se-product.component';
import { ClientMfGeneralDetailsComponent } from './client/corporate/cash/fund transfer/ft/mf/client-mf-general-details/client-mf-general-details.component';
import { ClientCrdGeneralDetailsComponent } from './client/corporate/cash/fund transfer/ft/crd/client-crd-general-details/client-crd-general-details.component';
import { ClientSeSefiGeneralDetailsComponent } from './client/common-services/se/email/initiation/client-se-sefi-general-details/client-se-sefi-general-details.component';
import { ClientReviewScreenComponent } from './client/common/component/client-review-screen/client-review-screen.component';
import { MatTreeModule } from '@angular/material/tree';
import { ClientTableService } from './client/base/services/client-table.service';
import { ClientReviewTransactionDetailsComponent } from './client/common/component/client-review-transaction-details/client-review-transaction-details.component';
import { ClientSeUploadGeneralDetailsComponent } from './client/common-services/se/upload/initiation/client-se-upload-general-details/client-se-upload-general-details.component';
import { ClientFtCommonService } from './client/corporate/cash/fund transfer/ft/services/client-ft-common.service';
import { ClientTdCstdGeneralDetailsComponent } from './client/corporate/cash/td/initiation/td-cstd-general-details/client-td-cstd-general-details/client-td-cstd-general-details.component';
import { ClientViewChequeStatusComponent } from './client-view-cheque-status/client-view-cheque-status.component';
import { ClientResolverService } from './client/common/services/client-resolver.service';
import { ClientUtGeneralDetailsComponent } from './client/corporate/cash/upload_template/client-ut-general-details/client-ut-general-details.component';
import { ClientAccountDetailsComponent } from './client/common/components/client-account-details/client-account-details.component';
import { ClientViewAdvicesComponent } from './client/common/components/client-view-advices/client-view-advices.component';
 
 
 
 
registerLocaleData(localeFr);
registerLocaleData(localeAr);
registerLocaleData(localeUS);
 
declare global {
    interface Navigator {
     msSaveOrOpenBlob: (blob: Blob,fileName?:any) => void
   }
 }
 
const globalSettings = window[FccGlobalConstant.SITE_KEY];
@NgModule({
    declarations: [
        ClientAppComponent,
        ClientCsfBeneficiaryGeneralDetailsComponent,
        ClientViewComponent,
        ClientProductComponent,
        ClientAdminComponent,
        ClientDynamicComponent,
        ClientLoginComponent,
        ClientLogoutComponent,
        ClientSeMfregGeneralDetailsComponent,
        ClientSessionWarningDialogComponent,
        ClientReAuthComponent,
        ClientIcProductComponent,
        IcAmountDetailsComponent,
        IcBankDetailsComponent,
        IcDrawerDraweeComponent,
        IcFileUploadDetailsComponent,
        IcFileUploadDialogComponent,
        IcGeneralDetailsClientComponent,
        IcInstructionsToBankComponent,
        IcShipmentDetailsComponent,
        ClientUiInstructionsForBankComponent,
        ClientAuditTrailsComponent,
        ClientHeaderComponent,
        ClientTermAndConditionDetailsComponent,
        ClientTermsAndConditionComponent,
        ClientVascoStepOneComponent,
        ClientVascoStepThreeComponent,
        ClientVascoStepTwoComponent,
        ClientIntGeneralDetailsComponent,
        ClientMt101GeneralDetailsComponent,
        ClientMt103GeneralDetailsComponent,
        ClientDomGeneralDetailComponent,
        ClientTptGeneralDetailsComponent,
        ClientSeProductComponent,
        ClientSeProductComponent,
        ClientMfGeneralDetailsComponent,
        ClientCrdGeneralDetailsComponent,
        ClientSeSefiGeneralDetailsComponent,
        ClientReviewScreenComponent,
        ClientReviewTransactionDetailsComponent,
        ClientSeUploadGeneralDetailsComponent,
        ClientTdCstdGeneralDetailsComponent,
        ClientViewChequeStatusComponent,
        ClientUtGeneralDetailsComponent,
        ClientAccountDetailsComponent,
        ClientViewAdvicesComponent
 
    ],
    imports: [
        AppRoutingModule,
        AppModule,
        RatingModule,
        MatSlideToggleModule,
        CardModule,
        MatRadioModule,
        MatCheckboxModule,
        MatFormFieldModule,
        MatDatepickerModule,
        MatInputModule,
        MatSelectModule,
        MatButtonToggleModule,
        MatIconModule,
        MatTooltipModule,
        MatCardModule,
        InputTextModule,
        ReactiveFormsModule,
        BrowserModule,
        RecaptchaModule,
        RecaptchaFormsModule,
        BrowserAnimationsModule,
        FccCommonModule,
        MultiSelectModule,
        TableModule,
        FormsModule,
        CalendarModule,
        MessageModule,
        TabViewModule,
        CheckboxModule,
        RadioButtonModule,
        RecaptchaV3Module,
        DropdownModule,
        FccCorporateModule,
        InputSwitchModule,
        ProgressBarModule,
        RouterModule.forRoot([], { useHash: true }),
        OverlayModule,
        HttpClientModule,
        SidebarModule,
        SlideMenuModule,
        FccRetrievecredentialModule,
        TranslateModule.forRoot({
            loader: {
                provide: TranslateLoader,
                useClass: FccTranslationService,
                // useClass: ClientFccTranslationService,
                deps: [HttpClient]
            }
        }),
        BreadcrumbModule,
        MenubarModule,
        OverlayPanelModule,
        ToastModule,
        HttpClientXsrfModule.withOptions({
            cookieName: 'XSRF-TOKEN',
            headerName: 'x-xsrf-token'
        }),
        NgIdleModule.forRoot(),
        NgIdleKeepaliveModule.forRoot(),
        MatExpansionModule,
        MatSidenavModule,
        AngularEditorModule,
        FormResolverModule,
        FullCalendarModule,
        MatTreeModule
    ],
    providers: [CheckTimeoutService, ComponentService, CurrencyPipe, UtilityService, LocaleService,
        // { provide: FccTranslationService, useClass: ClientFccTranslationService },
        // { provide: CssLoaderService, useClass: ClientCssLoaderService },
        // Enable above for DEV only
       
        { provide: FccGlobalConstantService, useClass: ClientFccGlobalConstantService },
        { provide: TableService, useClass: ClientTableService },
        { provide: AccountLookupService, useClass: ClientAccountsLookupService },
        { provide: CommonService, useClass: ClientCommonService },
        { provide: PdfGeneratorService, useClass: ClientPdfGeneratorService },
        { provide: GraphColorService, useClass: ClientGraphService },
        { provide: ProductService, useClass: ClientProductService },
        { provide: FormSubmitService, useClass: ClientFormSubmitService },
        { provide: DynamicContentComponentService, useClass: ClientDynamicContentComponentService },
        { provide: ClientFtCashProductService, useClass: ClientFtCashProductService },
        { provide: FTCommonService, useClass: ClientFtCommonService },
        {provide: ResolverService, useExisting: ClientResolverService},
        // {provide: LoginService, useExisting: ClientLoginService},
        // {provide: CheckTimeoutService, useExisting: ClientCheckTimeoutService},
        // {provide: ReauthService, useExisting: ClientReauthService},
        { provide: HTTP_INTERCEPTORS, useClass: Interceptor, multi: true },
        { provide: RECAPTCHA_V3_SITE_KEY, useValue: globalSettings },
        { provide: RECAPTCHA_SETTINGS, useValue: { siteKey: globalSettings } as RecaptchaSettings },
        { provide: MAT_DATE_LOCALE, useValue: 'en-GB' },
        { provide: LOCALE_ID, useValue: 'fr' },
        { provide: LOCALE_ID, useValue: 'ar' },
        { provide: LOCALE_ID, useValue: 'en' },
        Title
    ],
    exports:[ClientHeaderComponent],
    bootstrap: [ClientAppComponent],
    schemas:[CUSTOM_ELEMENTS_SCHEMA]
})
export class ClientAppModule {
 
}
 