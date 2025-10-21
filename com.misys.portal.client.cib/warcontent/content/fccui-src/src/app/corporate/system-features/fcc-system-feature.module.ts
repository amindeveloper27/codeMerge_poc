import { FccCommonModule } from '../../common/fcc-common.module';
import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatSidenavModule } from '@angular/material/sidenav';
import { MatIconModule } from '@angular/material/icon';
import { CardModule } from 'primeng/card';
import { TabViewModule } from 'primeng/tabview';
import { MatExpansionModule } from '@angular/material/expansion';
import { TooltipModule } from 'primeng/tooltip';
import { ProgressSpinnerModule } from 'primeng/progressspinner';
import { MatLegacyTabsModule as MatTabsModule } from '@angular/material/legacy-tabs';
import { AngularEditorModule } from '@kolkov/angular-editor';
import { FormResolverModule } from '../../shared/FCCform/form/form-resolver/form-resolver.module';
import { BeneficiaryMaintenanceModule } from './beneficiary-maintenance/beneficiary-maintenance.module';
import { FCMBeneficiaryMaintenanceModule } from './fcm-beneficiary-maintenance/fcm-beneficiary-maintenance.module';
import { FccSystemFeatureRoutes } from './fcc-system-feature.routes';
import { CsfBeneficiaryMaintenanceModule } from './csf-beneficiary-maintenance/csf-beneficiary-maintenance.module';
import { CsfStatementUploadGeneralDetailsComponent } from './external-accounts/statement-upload/csf-statement-upload-general-details/csf-statement-upload-general-details.component';
import { CsfStatementUploadDialogComponent } from './external-accounts/statement-upload/csf-statement-upload-dialog/csf-statement-upload-dialog.component';
import { StatementUploadProductComponent } from './external-accounts/statement-upload/statement-upload-product/statement-upload-product.component';
import { CsfExternalAccountsModule } from './csf-external-accounts/csf-external-accounts.module';


@NgModule({
  declarations: [
    CsfStatementUploadGeneralDetailsComponent,
    CsfStatementUploadDialogComponent,
    StatementUploadProductComponent
  ],
  imports: [
    CommonModule,
    BeneficiaryMaintenanceModule,
    CsfBeneficiaryMaintenanceModule,
    CsfExternalAccountsModule,
    FccSystemFeatureRoutes,
    ProgressSpinnerModule,
    MatSidenavModule,
    MatIconModule,
    FccCommonModule,
    CardModule,
    TabViewModule,
    TooltipModule,
    MatExpansionModule,
    FormResolverModule,
    MatTabsModule,
    AngularEditorModule,
    FCMBeneficiaryMaintenanceModule
  ]
})
export class FccSystemFeatureModule { }
