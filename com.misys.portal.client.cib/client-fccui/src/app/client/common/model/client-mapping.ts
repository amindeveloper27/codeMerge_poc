import { ClientSeMfregGeneralDetailsComponent } from "../../common-services/se/email/initiation/client-se-mfreg-general-details/client-se-mfreg-general-details.component";
import { ClientSeSefiGeneralDetailsComponent } from "../../common-services/se/email/initiation/client-se-sefi-general-details/client-se-sefi-general-details.component";
import { IcFileUploadDetailsComponent } from "fccui";
import { IcAmountDetailsComponent } from "../../corporate/trade/ic/initiation/components/ic-amount-details/ic-amount-details.component";
import { IcBankDetailsComponent } from "../../corporate/trade/ic/initiation/components/ic-bank-details/ic-bank-details.component";
import { IcDrawerDraweeComponent } from "../../corporate/trade/ic/initiation/components/ic-drawer-drawee/ic-drawer-drawee.component";
import { IcGeneralDetailsClientComponent } from "../../corporate/trade/ic/initiation/components/ic-general-details-client/ic-general-details-client.component";
import { IcInstructionsToBankComponent } from "../../corporate/trade/ic/initiation/components/ic-instructions-to-bank/ic-instructions-to-bank.component";
import { IcShipmentDetailsComponent } from "../../corporate/trade/ic/initiation/components/ic-shipment-details/ic-shipment-details.component";
import { ClientUiInstructionsForBankComponent } from "../../corporate/trade/ui/initiation/components/client-ui-instructions-for-bank/client-ui-instructions-for-bank.component";
import { ClientCsfBeneficiaryGeneralDetailsComponent } from "../../components/client-csf-beneficiary-general-details/client-csf-beneficiary-general-details.component";
import { ClientFtCashMapping } from "./client-ft-cash-mapping";
import { ClientReviewTransactionDetailsComponent } from "../component/client-review-transaction-details/client-review-transaction-details.component";
import { ClientSeUploadGeneralDetailsComponent } from "../../common-services/se/upload/initiation/client-se-upload-general-details/client-se-upload-general-details.component";
import { ClientTdMapping } from "./client-td-mapping";

export class ClientMapping {
    static widgetMappings = {
    seMFREGGeneralDetails: ClientSeMfregGeneralDetailsComponent,
    seSEFIGeneralDetails: ClientSeSefiGeneralDetailsComponent,
    icgeneralDetails:IcGeneralDetailsClientComponent,
    icAmountDetails: IcAmountDetailsComponent,
    icDrawerDraweeDetails: IcDrawerDraweeComponent,
    icShipmentDetails: IcShipmentDetailsComponent,
    icBankDetails: IcBankDetailsComponent,
    icBankInstructions: IcInstructionsToBankComponent,
    icFileUploadDetails: IcFileUploadDetailsComponent,
    uiBankInstructions: ClientUiInstructionsForBankComponent,
    reviewTransactionDetailsComponent: ClientReviewTransactionDetailsComponent,
    seUploadGeneralDetailsComponent: ClientSeUploadGeneralDetailsComponent,

  };
    static clientMappings = {};
    static uaWidgetMappings = {};
    static beneficiaryWidgetMappings = {
        CSFBeneficiaryGeneralDetail : ClientCsfBeneficiaryGeneralDetailsComponent,
    };

    static mappings = Object.assign(ClientMapping.widgetMappings, ClientMapping.widgetMappings, ClientMapping.widgetMappings, ClientMapping.beneficiaryWidgetMappings, ClientFtCashMapping.ftCashWidgetMappings,ClientTdMapping.tdWidgetMappings);
}