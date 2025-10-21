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

public class AccountSummaryCreditCardListPortlet
extends ActionPortlet {
    private static final String _06 = "06";
	private static final String ACCT_SUMMARY_SAVINGS = "acct_summary_savings";
	private static final String COM_MISYS_PORTAL_REPORT_VIEWER_VIEWER_DOJO_ACCOUNT_SUMMARY = "com.misys.portal.report.viewer.ViewerDojoAccountSummary";
	private static final String SCREEN = "screen";
	private static final String CASH_LISTDEF_CUSTOMER_AB_ACCOUNT_SUMMARY_CREDIT_CARD_XML = "cash/listdef/customer/AB/accountSummaryCreditCard.xml";
	private static final String ERROR_MSG_GLOGAL_LIST = "ERROR_MSG_GLOGAL_LIST";
	private static final String ACCOUNT_SUMMARY_CREDIT_CARD_LIST_PORTLET = "AccountSummaryCreditCardListPortlet";
	private static final String _01 = "01";
	private static final String AB_CURRENT_ACCOUNT_SUMMARY_ACCESS = "ab_current_account_summary_access";
	private static final String ENTITY = "entity";
	private static final String EXPORT_LIST = "export_list";	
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
                    exportList = data.getParameters().getString(EXPORT_LIST);
                    requestedEntity = data.getParameters().get(ENTITY);
                    Entity entity = user.getEntity(requestedEntity);
                    if (!CIBAccountSummarySearchPortlet.checkHasPermission(user, entity, AB_CURRENT_ACCOUNT_SUMMARY_ACCESS)) break block5;
                    List<String> accountTypes = Arrays.asList(_06);
                    if (Utils.hasAccountType((GTPUser)user, (String)requestedEntity, accountTypes, (String)_01)) break block6;
                    return null;
                }
                catch (Exception e) {
                    GTPException gtpException = new GTPException(data, ACCOUNT_SUMMARY_CREDIT_CARD_LIST_PORTLET, (Throwable)e);
                    return gtpException.toECS(user.getLanguage(), ERROR_MSG_GLOGAL_LIST);
                }
            }
            ListDef list = new ListDef((InputSource)new ClassPathInputSource(CASH_LISTDEF_CUSTOMER_AB_ACCOUNT_SUMMARY_CREDIT_CARD_XML));
            if (exportList != null && !exportList.equals("") && !exportList.equalsIgnoreCase(SCREEN)) {
                list.setDescription(this.getDescription());
            }
            list.setViewerType(COM_MISYS_PORTAL_REPORT_VIEWER_VIEWER_DOJO_ACCOUNT_SUMMARY);
            list.setReportId(ACCT_SUMMARY_SAVINGS);
            if (user.getEntities().size() > 1 && (requestedEntity == null || "".equals(requestedEntity))) {
                list.setHugeMode(true);
            }
            return (ElementContainer)list.execute(data);
        }
        return null;
    }
}

