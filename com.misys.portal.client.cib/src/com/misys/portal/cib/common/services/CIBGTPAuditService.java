package com.misys.portal.cib.common.services;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.security.DataBackendException;
import org.apache.turbine.util.security.UnknownEntityException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.actions.LoginUtils;
import com.misys.portal.common.currency.DBMultiplePivotCurrencyBoardRateService;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.services.GTPAuditService;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.Audit;
import com.misys.portal.common.tracer.AuditItem;
import com.misys.portal.common.tracer.Auditable;
import com.misys.portal.common.tracer.CompanyNotFoundException;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;

public class CIBGTPAuditService extends GTPAuditService{
	
	private static final Logger LOG = LoggerFactory.getLogger(CIBGTPAuditService.class);
	
	private Audit getItem(RunData data)
	{
		Audit item = null;
		// The Audit item has already been built and stored in data
		if (data.getTemplateInfo().getTemp(TechnicalResourceProvider.AUDIT_ITEM) != null)
		{
			item = (Audit) data.getTemplateInfo().getTemp(TechnicalResourceProvider.AUDIT_ITEM);
		}
		else // We build the audit item from scratch
		{
			item = buildAuditItem(data);
		}
		return item;
	}
	
	
	private Integer generateAuditItemId() throws GTPException
	{
		try
		{
			return new Integer(Utils.getNextId(TechnicalResourceProvider.SEQUENCE_AUDIT_ITEM));
		}
		catch (Exception e)
		{
			throw new GTPException(null, "error in generating sequence for AuditItem", e);
		}
	}
	
	@Override
	public void saveContext(RunData data)
	{
		Object[] values = null;
		Connection connection = null;
		Map<String, PreparedStatement> psMap = null;
		try
		{
			if (data.getTemplateInfo().getTemp(TechnicalResourceProvider.AUDIT_ITEMS) != null)
			{
				Audit audit = getItem(data);
				if (audit == null)
				{
					return;
				}
				if ("InitINFromUploadSimple".equals(audit.getAction_code())
						|| "InitIPFromUploadSimple".equals(audit.getAction_code())
							|| "InitINFromUpload".equals(audit.getAction_code())
							|| "InitIPFromUpload".equals(audit.getAction_code()))
				{
					return;
				}
				Map items = (LinkedHashMap) data.getTemplateInfo()
						.getTemp(TechnicalResourceProvider.AUDIT_ITEMS);
				PoolBrokerService.beginTransaction();
				String companyParam = data.getParameters().getString(TechnicalResourceProvider.COMPANY);
				GTPCompany company = null;
				/*
				 * For Interface Processing audit, the user Id and company Id are set in the context and
				 * the same are updated here.
				 */
				if (TechnicalResourceProvider.INTERFACE_PROCESSING.equals(audit.getAction_code())
						|| TechnicalResourceProvider.COMPANY_PROVISIONING.equals(audit.getAction_code())
							|| TechnicalResourceProvider.USER_PROVISIONING.equals(audit.getAction_code())
							|| TechnicalResourceProvider.DEACTIVATE_INACTIVE_USER_PROFILE.equals(audit.getAction_code())
							|| TechnicalResourceProvider.RETRIEVE_DATA_FROM_LISTDEF
									.equals(audit.getAction_code()))
				{
					audit.setUser_id(new BigDecimal(data.getUser().getId()));
					if (!StringUtils.isEmpty(companyParam))
					{
						company = GTPSecurity.getCompany(companyParam);
					}
					audit.setCompany_id(company.getIdAsBigDecimal());
					audit.saveIntoDB();
				}
				// if only 1 item, update audit record before to avoid foreign key constraint flag it as
				// master.
				if ((items.values().size() == 1)
						&& (audit.getResult() != null)
							&& !audit.getResult()
									.equals(((Object[]) items.values().toArray()[0])[1].toString()))
				{
					audit.retrieve(new BigDecimal(audit.getAudit_id()));
					audit.setResult(((Object[]) items.values().toArray()[0])[1].toString());
					GTPUser gtpUser = null;
					String username = "";
					// [MPS-20135]: Start : Capture login failure in case of valid username, valid
					// companyid but wrong password * If User Id and Company ID are missing, retrieve
					// them from existing request * parameters Retrieve User by username and company and
					// include the userid and * company id in the audit trail If an exception is thrown
					// (due to invalid company id * or username), no changes are done
					if (!(TechnicalResourceProvider.INTERFACE_PROCESSING.equals(audit.getAction_code())
							|| TechnicalResourceProvider.COMPANY_PROVISIONING
									.equals(audit.getAction_code())
								|| TechnicalResourceProvider.USER_PROVISIONING
										.equals(audit.getAction_code())
								|| TechnicalResourceProvider.RETRIEVE_DATA_FROM_LISTDEF
										.equals(audit.getAction_code()))
							&& ((audit.getUser_id() == null) || (audit.getUser_id() == BigDecimal.ZERO))
								&& ((audit.getCompany_id() == null)
										|| (audit.getCompany_id() == BigDecimal.ZERO)))
					{
						try
						{
							username = LoginUtils.getUserNameFromDataParameters(data);
							if (!StringUtils.isEmpty(companyParam))
							{
								company = GTPSecurity.getCompany(companyParam);
							}
							if (!StringUtils.isEmpty(username) && (company != null))
							{
								gtpUser = GTPSecurity.getUser(username, company);
							}
							if ((company != null) && (gtpUser != null))
							{
								audit.setUser_id(new BigDecimal(gtpUser.getId()));
								audit.setCompany_id(new BigDecimal(gtpUser.getCompanyId()));
							}
						}
						catch (GTPException e)
						{
							LOG.error("Error while getting user and company details.", e);
						}
						catch (UnknownEntityException ee)
						{
							LOG.error(ee.getMessage(), ee);
						}
						catch (DataBackendException e1)
						{
							LOG.error(e1.getMessage(), e1);
						}
					}
					// [MPS-20135]: End
					audit.saveIntoDB();
				}
				
				if (((audit.getUser_id() == null) || (audit.getUser_id() == BigDecimal.ZERO) || (data.getUser() == null)) &&
						((StringUtils.isNotBlank(data.getMessage()) && data.getMessage().equals("PasswordMismatchException")) || (StringUtils.isNotBlank(data.getMessage()) && data.getMessage().equals("Unknown User"))
								|| (StringUtils.isNotBlank(data.getMessage()) && data.getMessage().equals("CompanyNotFoundException"))))
				{
					GTPUser gtpUser = null;
					String username = "";
					GTPCompany bankGroup = null;
					try
					{
						username = LoginUtils.getUserNameFromDataParameters(data);
						if (!StringUtils.isEmpty(companyParam))
						{
							String bankGroupName = DBMultiplePivotCurrencyBoardRateService.getBankGroupName();
							bankGroup = GTPSecurity.getCompany(bankGroupName);
							company = GTPSecurity.getCompany(companyParam);
						}
						if (!StringUtils.isEmpty(username) && (company != null))
						{
							gtpUser = GTPSecurity.getUser(username, company);
						}
						if ((company != null) && (gtpUser != null))
						{
							audit.setUser_id(new BigDecimal(gtpUser.getId()));
							audit.setCompany_id(new BigDecimal(gtpUser.getCompanyId()));
						}
					}
					catch (CompanyNotFoundException ce)
					{
						audit.setUser_id(BigDecimal.ZERO);
						audit.setCompany_id(new BigDecimal(bankGroup.getIdAsInt()));
						LOG.error(ce.getMessage(), ce);
					}
					catch (GTPException e)
					{
						LOG.error("Error while getting user and company details.", e);
					}
					catch (UnknownEntityException ee)
					{
						LOG.error(ee.getMessage(), ee);
					}
					catch (DataBackendException e1)
					{
						if (e1.getMessage().contains("Unknown User"))
						{
							audit.setUser_id(BigDecimal.ZERO);
							audit.setCompany_id(new BigDecimal(bankGroup.getIdAsInt()));
							LOG.error(e1.getMessage(), e1);
						}
					}
					audit.saveIntoDB();
				}
				
				// Save all items.
				psMap = new HashMap<String, PreparedStatement>();
				connection = PoolBrokerService.getConnection();
				for (Iterator ite = items.values().iterator(); ite.hasNext();)
				{
					AuditItem auditItem = null;
					values = (Object[]) ite.next();
					if (!(values[0] instanceof AuditItem))
					{
						auditItem = new AuditItem((Auditable) values[0], data);
					}
					else
					{
						auditItem = (AuditItem) values[0];
						auditItem.getContext().setValue(auditItem.getAuditText(data));
					}
					auditItem.getResult().setValue((String) values[1]);
					if (items.values().size() == 1)
					{
						auditItem.getMaster().setValue(BusinessCodes.N034_YES);
					}
					else
					{
						auditItem.getMaster().setValue((String) values[2]);
					}
					auditItem.getAudit_item_id().setValue(generateAuditItemId());
					auditItem.getAudit_id().setValue(audit.getAudit_id());
					if (TechnicalResourceProvider.SUBMIT_BATCH_MC.equals(audit.getAction_code())
							|| TechnicalResourceProvider.RUN_BATCH.equals(audit.getAction_code())
								|| TechnicalResourceProvider.OPEN_BATCH_INFO
										.equals(audit.getAction_code()))
					{
						String batchId = data.getParameters()
								.getString(TechnicalResourceProvider.FEATURE_ID, null);
						if (batchId == null)
						{
							batchId = data.getParameters()
									.getString(TechnicalResourceProvider.BATCH_ID, null);
						}
						auditItem.getMaster().setValue(BusinessCodes.N034_YES);
						auditItem.getItem_id1().setValue(batchId);
					}
					auditItem.saveIntoBatch(connection, psMap);
				}
				Utils.persistPreparedStatements(psMap);
				PoolBrokerService.commitTransaction();
			}
		} // do never propagate
		catch (Exception t)
		{
			if (values != null)
			{
				LOG.error("Unable to save audit item:" + ((Auditable) values[0]).getAuditText(data), t);
			}
			else
			{
				LOG.error("Unable to save audit item (null)", t);
			}
			try
			{
				PoolBrokerService.rollbackTransaction();
			}
			catch (Exception tt)
			{
				LOG.error("Error while rolling back the transaction", tt);
			}
		}
		finally
		{
			Utils.closeResources(connection);
			Utils.closePreparedStatementsMap(psMap);
		}
	}
}
