import { ClientCrdGeneralDetailsComponent } from "../../corporate/cash/fund transfer/ft/crd/client-crd-general-details/client-crd-general-details.component";
import { ClientDomGeneralDetailComponent } from "../../corporate/cash/fund transfer/ft/domestic/client-dom-general-detail/client-dom-general-detail.component";
import { ClientIntGeneralDetailsComponent } from "../../corporate/cash/fund transfer/ft/internal/client-int-general-details/client-int-general-details.component";
import { ClientMfGeneralDetailsComponent } from "../../corporate/cash/fund transfer/ft/mf/client-mf-general-details/client-mf-general-details.component";
import { ClientMt101GeneralDetailsComponent } from "../../corporate/cash/fund transfer/ft/MT101/client-mt101-general-details/client-mt101-general-details.component";
import { ClientMt103GeneralDetailsComponent } from "../../corporate/cash/fund transfer/ft/MT103/client-mt103-general-details/client-mt103-general-details.component";
import { ClientTptGeneralDetailsComponent } from "../../corporate/cash/fund transfer/ft/tpt/client-tpt-general-details/client-tpt-general-details.component";
import { ClientUtGeneralDetailsComponent } from "../../corporate/cash/upload_template/client-ut-general-details/client-ut-general-details.component";

export class ClientFtCashMapping {
  static ftCashWidgetMappings = {
    tptGeneralDetails : ClientTptGeneralDetailsComponent,
    intGeneralDetails: ClientIntGeneralDetailsComponent,
    domGeneralDetails: ClientDomGeneralDetailComponent,
    utGeneralDetails : ClientUtGeneralDetailsComponent,
    mt101GeneralDetails: ClientMt101GeneralDetailsComponent,
    mt103GeneralDetails: ClientMt103GeneralDetailsComponent,
    mfGeneralDetails: ClientMfGeneralDetailsComponent,
    crdGeneralDetails: ClientCrdGeneralDetailsComponent,
  };
}  