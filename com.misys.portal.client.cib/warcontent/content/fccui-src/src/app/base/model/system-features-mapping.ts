import { CsfBeneficiaryGeneralDetailsComponent } from '../../corporate/system-features/csf-beneficiary-maintenance/csf-beneficiary-general-details/csf-beneficiary-general-details.component';
import { CsfBeneficiaryUploadGeneralDetailsComponent } from '../../corporate/system-features/csf-beneficiary-maintenance/csf-beneficiary-upload-general-details/csf-beneficiary-upload-general-details.component';
import { CsfStatementUploadGeneralDetailsComponent } from '../../corporate/system-features/external-accounts/statement-upload/csf-statement-upload-general-details/csf-statement-upload-general-details.component';

export class SystemFeaturesMapping {
  static systemFeaturesWidgetMappings = {
    CSFBeneficiaryGeneralDetail : CsfBeneficiaryGeneralDetailsComponent,
    CSFBeneficiaryUploadGeneralDetail: CsfBeneficiaryUploadGeneralDetailsComponent,
    CSFStatementUploadGeneralDetails: CsfStatementUploadGeneralDetailsComponent
  };
}
