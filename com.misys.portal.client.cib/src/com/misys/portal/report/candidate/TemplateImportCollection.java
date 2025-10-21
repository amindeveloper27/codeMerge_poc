package com.misys.portal.report.candidate;

import java.util.Vector;

import org.apache.turbine.util.RunData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.bulk.BulkObject;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.report.Column;
import com.misys.portal.report.Criteria;
import com.misys.portal.report.Filter;
import com.misys.portal.report.field.ReferenceField;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.rundata.GTPRunData;

/**
 * Export Collection template candidate.
 */
public class TemplateImportCollection extends Template
{

	private static final Logger LOG = LoggerFactory.getLogger(TemplateImportCollection.class);

	private static final String PRODUCT_CODE = BusinessCodes.N001_IC;

	private static final String MAIN_BANK_ROLE_CODE = ProductFactory.getMainBankRoleCode(PRODUCT_CODE);

	private static String PRODUCT_CLASS_NAME = null;

	static
	{
		try
		{
			PRODUCT_CLASS_NAME = ProductFactory.newTemplate(PRODUCT_CODE).getClass().getName();
		}
		catch (Exception e)
		{
			LOG.error("List Framework, unable to initialize TemplateImportCollection");
		}
	}

	protected TemplateImportCollection()
	{
		super("template_import_collection");
		try
		{
			this.type = CandidateFactory.class.getClassLoader().loadClass(PRODUCT_CLASS_NAME);
			this.instance = (BulkObject) this.type.newInstance();
		}
		catch (Exception e)
		{
			// quietly ignore this event
			LOG.warn(
					"[Candidate TemplateImportCollection] The product TemplateImportCollection was not found in the classpath.");
		}
		// a constant filter always applied
		Filter filter = new Filter();
		// it is an AND filter
		filter.setGlobal(true);
		filter.add(Candidate.PRODUCT_CODE, Criteria.EQUAL, BusinessCodes.N001_IC);
		this.filters.add(filter);
		this.productCode = BusinessCodes.N001_IC;
	}

	/* @see Candidate#getAliases() */
	@Override
	public String[] getAliases()
	{
		Vector aliases = new Vector(3);
		aliases.add("TemplateImportCollection");
		aliases.add("template_import_collection");
		aliases.add(PRODUCT_CODE + "Template");
		return (String[]) aliases.toArray(new String[3]);
	}

	/**
	 * @see com.misys.portal.report.candidate.Candidate#getReference(java.lang.String)
	 */
	@Override
	public ReferenceField getReference(String fieldName)
	{
		String referenceName = fieldName.substring(0, fieldName.indexOf('@'));
		if (referenceName.equalsIgnoreCase(Candidate.MAIN_BANK))
		{
			Candidate bank = CandidateFactory.newCandidate("bank_template");
			Filter filter = new Filter();
			filter.setGlobal(true);
			filter.add("role_code", Criteria.EQUAL, MAIN_BANK_ROLE_CODE);
			bank.addFilter(filter);
			filter = new Filter();
			filter.addJoin(TEMPLATE_ID, bank, TEMPLATE_ID, Candidate.MAIN_BANK);
			filter.addJoin(COMPANY_ID, bank, COMPANY_ID, Candidate.MAIN_BANK);
			ReferenceField ref = new ReferenceField(Candidate.MAIN_BANK,
					bank.getField(new Column(fieldName.substring(fieldName.indexOf('@') + 1))), bank,
					filter);
			return ref;
		}
		return super.getReference(fieldName);
	}

	/*
	 * @see com.misys.portal.report.candidate.Candidate#getTranslatedFieldName(java.lang.String)
	 */
	@Override
	public String getTranslatedFieldName(String fieldName)
	{
		String returnValue;
		switch(fieldName)
		{
		case TechnicalResourceProvider.CPTY_NAME:
			returnValue = ProductFactory.getCounterpartyName(PRODUCT_CODE);
			break;
		case "counterparty_address_line_1":
			returnValue = "drawee_address_line_1";
			break;
		case "counterparty_address_line_2":
			returnValue = "drawee_address_line_2";
			break;
		case "counterparty_address_line_4":
			returnValue = "drawee_address_line_4";
			break;
		case "counterparty_dom":
			returnValue = "drawee_dom";
			break;
		case "counterparty_reference":
			returnValue = "drawee_reference";
			break;
		case "customer_name":
			returnValue = ProductFactory.getTemplateCounterpartyName(PRODUCT_CODE);
			break;
		case "customer_address_line_1":
			returnValue = "drawer_address_line_1";
			break;
		case "customer_address_line_2":
			returnValue = "drawer_address_line_2";
			break;
		case "customer_address_line_4":
			returnValue = "drawer_address_line_4";
			break;
		case "customer_dom":
			returnValue = "drawer_dom";
			break;
		case TechnicalResourceProvider.CUSTOMER_REFERENCE:
			returnValue = "drawer_reference";
			break;
		default:
			returnValue = fieldName;
			break;
		}
		return returnValue;
	}

	/*
	 * @see com.misys.portal.report.candidate.Candidate#hasPermission(org.apache.turbine.util.RunData)
	 */
	@Override
	public boolean hasPermission(RunData runData)
	{
		GTPUser user = (GTPUser) runData.getUser();
		// case of customer's user
		if (BusinessCodes.N010_CUSTOMER.equals(user.getCompanyType()))
		{
			return GTPSecurityCheck.hasPermission(
					((GTPRunData) runData).getUserAcl(),
						PermissionsResourceProvider.IC_ACCESS,
						((GTPUser) runData.getUser()).getEntities());
		}
		else if (BusinessCodes.N010_BANK.equals(user.getCompanyType())
				|| BusinessCodes.N010_BANK_GROUP.equals(user.getCompanyType()))
		{
			return GTPSecurityCheck.hasPermission(
					((GTPRunData) runData).getUserAcl(),
						PermissionsResourceProvider.TRADEADMIN_IC_ACCESS,
						((GTPUser) runData.getUser()).getEntities());
		}
		return false;
	}
}
