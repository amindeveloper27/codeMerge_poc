package com.misys.portal.client.product.ab.portlets;

import java.util.Arrays;
import java.util.List;

import org.apache.ecs.ConcreteElement;
import org.apache.ecs.ElementContainer;
import org.apache.turbine.util.RunData;

import com.misys.portal.cib.product.ab.portlets.CIBAccountSummarySearchPortlet;
import com.misys.portal.common.portlets.ActionPortlet;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.report.ClassPathInputSource;
import com.misys.portal.report.InputSource;
import com.misys.portal.report.ListDef;
import com.misys.portal.security.GTPUser;

public class AccountSummaryMutualFundsListPortlet
extends ActionPortlet {
    private static final String SAVINGS_ACCOUNT_SUMMARY = "accountSummaryInquiry";
    public static final String LISTDEF_FOLDER = "cash/listdef/customer/AB/";
    public static final String LISTDEF_EXT = ".xml";

    public ConcreteElement getContent(RunData data) {
        block5 : {
            String exportList;
            GTPUser user;
            String requestedEntity;
            block6 : {
                user = (GTPUser)data.getUser();
                try {
                    exportList = data.getParameters().getString("export_list");
                    requestedEntity = data.getParameters().get("entity");
                    Entity entity = user.getEntity(requestedEntity);
                    if (!CIBAccountSummarySearchPortlet.checkHasPermission(user, entity, "ab_current_account_summary_access")) break block5;
                    List<String> accountTypes = Arrays.asList("15");
                    if (Utils.hasAccountType((GTPUser)user, (String)requestedEntity, accountTypes, (String)"01")) break block6;
                    return null;
                }
                catch (Exception e) {
                    GTPException gtpException = new GTPException(data, "AccountSummaryMutualFundsListPortlet", (Throwable)e);
                    return gtpException.toECS(user.getLanguage(), "ERROR_MSG_GLOGAL_LIST");
                }
            }
            ListDef list = new ListDef((InputSource)new ClassPathInputSource("cash/listdef/customer/AB/accountSummaryMutual.xml"));
            if (exportList != null && !exportList.equals("") && !exportList.equalsIgnoreCase("screen")) {
                list.setDescription(this.getDescription());
            }
            list.setViewerType("com.misys.portal.report.viewer.ViewerDojoAccountSummary");
            list.setReportId("acct_summary_savings");
            if (user.getEntities().size() > 1 && (requestedEntity == null || "".equals(requestedEntity))) {
                list.setHugeMode(true);
            }
            return (ElementContainer)list.execute(data);
        }
        return null;
    }
}

