package com.misys.portal.cash.product.ab.common;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.xml.transform.stream.StreamSource;

import org.apache.commons.lang.StringUtils;
import org.apache.turbine.services.InstantiationException;
import org.apache.turbine.services.TurbineServices;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.bulk.BulkReference;
import com.misys.portal.common.bulk.BulkReferencesSet;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.services.XSLTService;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.product.util.EntityReference;
import com.misys.portal.services.resources.PortalResources;
import com.misys.portal.systemfeatures.entityreference.EntityReferenceSet;

public class ClientAccount extends Account {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void process() throws Exception {

		// account no unique validation happens before coming to this point.
		boolean isAccountExists = UserAccountSet.isAccountInAccountMasterTable(getAccount_no().getValue(),
				getBo_cust_number().getValue());
		saveIntoDB();
		saveConfiguredUserAccount(isAccountExists);
		for (AccountStatement currActStmt : this.statements) {
			currActStmt.getAccount_id().setValue(getAccount_id().getValue());
			currActStmt.process();
		}
		for (AccountHold accHold : this.account_holds) {
			accHold.process();
		}
		for (AccountNoticeWithdrawals accNtcWithdrawl : this.account_notice_withdrawl) {
			accNtcWithdrawl.process();
		}
		for (AccountAdditionalDetails accNtcWithdrawl : this.account_additional_details) {
			accNtcWithdrawl.setAccount_id(this.account_id);
			accNtcWithdrawl.process();
		}
		processAccountRelationship();
	}

	private boolean toUpdateAccount = true;

	@Override
	public void saveIntoDB() throws GTPException {
		String account_name = getAccountName();
		if (getAccount_id().isNull()) {
			toUpdateAccount = false;
			this.getAccount_id().setValue(generateId());
		}
		if (!StringUtils.isEmpty(account_name) && this.getAcct_name().isNull()) {
			this.getAcct_name().setValue(account_name);
		}
		if (toUpdateAccount) {
			super.update();
		} else {
			// to delete and insert.
			super.saveIntoDB();
		}
	}

	protected static final String ACCOUNT_STATEMENT_CLASS_NAME = "com.misys.portal.cash.product.ab.common.ClientAccountStatement";

	public void fillFileWith(Map<String, Object> bulkObjects) throws GTPException {
		// AccountStatement
		if (bulkObjects.get(ACCOUNT_STATEMENT_CLASS_NAME) != null) {

			for (Iterator<AccountStatement> ite = ((List) bulkObjects.get(ACCOUNT_STATEMENT_CLASS_NAME)).iterator(); ite
					.hasNext();) {
				AccountStatement ab = ite.next();
				// why do it now... it should be in the AccountStatement.process logic...
				/**
				 * if (ab.getStatement_id().isNull()) {
				 * 
				 * ab.getStatement_id().setValue(AccountStatement.generateId()); }
				 **/
				getStatements().add(ab);
			}
		}
		if (bulkObjects.get(TechnicalResourceProvider.CLASS_ACCOUNT_HOLD) != null) {
			for (Iterator<AccountHold> ite = ((List) bulkObjects.get(TechnicalResourceProvider.CLASS_ACCOUNT_HOLD))
					.iterator(); ite.hasNext();) {
				AccountHold ab = ite.next();
				getAccountHolds().add(ab);
			}
		}
		if (bulkObjects.get(TechnicalResourceProvider.CLASS_ACCOUNT_NOTICE_WITHDRAWL) != null) {
			for (Iterator<AccountNoticeWithdrawals> ite = ((List) bulkObjects
					.get(TechnicalResourceProvider.CLASS_ACCOUNT_NOTICE_WITHDRAWL)).iterator(); ite.hasNext();) {
				AccountNoticeWithdrawals ab = ite.next();
				getAccountNoticeWithdrawl().add(ab);
			}
		}
		if (bulkObjects.get(TechnicalResourceProvider.CLASS_ACCOUNT_ADDITIONAL_DETAILS) != null) {
			for (Iterator<AccountAdditionalDetails> ite = ((List) bulkObjects
					.get(TechnicalResourceProvider.CLASS_ACCOUNT_ADDITIONAL_DETAILS)).iterator(); ite.hasNext();) {
				AccountAdditionalDetails ad = ite.next();
				getAccountAdditionalDetails().add(ad);
			}
		}
	}

	private static final Logger LOG = LoggerFactory.getLogger(ClientAccount.class);

	/**
	 * Gets the account name for the particular account and user
	 *
	 * @param account
	 * @param user
	 * @return String
	 * @throws Exception
	 * 
	 *                   COPIED FROM PARANET AS IT'S PRIVATE
	 */
	protected String getAccountName() {
		StringBuilder xml = new StringBuilder();
		xml.append("<account>");
		xml.append(this.toXML("en"));
		xml.append("</account>");
		String stylesheetURL = URLAliasesResourceProvider.STYLESHEET_ACCOUNT_NAME_XSL;
		String accountName = EMPTY_STRING;
		try {
			accountName = ((XSLTService) TurbineServices.getInstance().getService(XSLTService.SERVICE_NAME)).transform(
					new StreamSource(new StringReader(xml.toString())), PortalResources.getResource(stylesheetURL),
					null);
		} catch (InstantiationException e) {
			LOG.debug("InstantiationException", e);
		} catch (IOException e) {
			LOG.debug("IOException", e);
		} catch (Exception e) {
			LOG.debug("Exception", e);
		}
		if (LOG.isDebugEnabled()) {
			LOG.debug("Account Name" + accountName);
		}
		return accountName;
	}

	/**
	 * This method saves the configured account type in User Account Table for
	 * incoming Accounts
	 * 
	 * COPIED FROM PARENT CLASS DUE TO IT'S PRIVATE.
	 */
	protected void saveConfiguredUserAccount(boolean isAccountExists) {
		List<String> banksList = new ArrayList<>();
		banksList.add(this.bank_abbv_name.toString());

		try {
			if (DefaultResourceProvider.REFERENCE_BACK_OFFICE_DUPLICATE) {

				// Retrieve list of all customers with given bank and BO Reference
				List<Integer> companyId = Utils
						.getListofCustomerIdFromCustomerReference(this.bo_cust_number.getStringValue(), banksList);

				for (Iterator<Integer> companyItr = companyId.iterator(); companyItr.hasNext();) {

					Integer companyInfos = null;
					companyInfos = companyItr.next();
					// Cross bank check
					CustomerAccountSet.defaultAccountInAccountSummary(companyInfos.toString(), this, isAccountExists);
					if (DefaultResourceProvider.SHOW_AUTOMATIC_TD_WITHDRAW_UPDATE && StringUtils
							.equals(this.getType().getStringValue(), BusinessCodes.N068_TERM_DEPOSIT_ACCOUNT)) {
						CustomerAccountSet.defaultAccountTdUpdateWithdrawl(companyInfos.toString(), this,
								isAccountExists);
					}
				}
			} else {
				Integer companyInfos = null;
				companyInfos = Utils.getCustomerIdFromCustomerReference(this.bo_cust_number.toString(), banksList);
				CustomerAccountSet.defaultAccountInAccountSummary(companyInfos.toString(), this, isAccountExists);
				if (DefaultResourceProvider.SHOW_AUTOMATIC_TD_WITHDRAW_UPDATE && StringUtils
						.equals(this.getType().getStringValue(), BusinessCodes.N068_TERM_DEPOSIT_ACCOUNT)) {
					CustomerAccountSet.defaultAccountTdUpdateWithdrawl(companyInfos.toString(), this, isAccountExists);
				}
			}

		} catch (Exception e) {
			GTPException.log("Error retriveing companyInfos and configured Account", e);
		}
	}

	/*
	 * This method process the account relation ship with customer and entity
	 * 
	 * COPIED FROM PARENT CLASS DUE TO IT'S PRIVATE.
	 */
	protected void processAccountRelationship() throws GTPException {
		CustomerAccount customerAccount = new CustomerAccount();
		BulkReferencesSet caReferencesSet = new BulkReferencesSet();
		List<String> referenceList = new ArrayList<>();
		referenceList.add(this.getBo_cust_number().getStringValue());
		Map<String, List<String>> referenceCompanyMap = Utils.getReferenceCompanyMap(referenceList,
				this.bank_abbv_name.getValue());
		for (String localCustomerId : referenceCompanyMap.get(this.getBo_cust_number().getStringValue())) {
			caReferencesSet.add(new BulkReference("customer_id", localCustomerId));
			caReferencesSet.add(new BulkReference(ACCOUNT_ID_FIELD, this.getAccount_id().getStringValue()));
			if (!customerAccount.retrieveFromDB(caReferencesSet)) {
				customerAccount.getAccount_id().setValue(this.getAccount_id().getValue());
				customerAccount.getCustomer_id().setValue(Integer.parseInt(localCustomerId));
				customerAccount.getRefence().setValue(this.bo_cust_number.getValue());
				customerAccount.saveIntoDB();
			}
		}
		// if the customer reference is linked to entity then adding accounts to
		// gtp_entity_account table
		EntityReferenceSet entityReferenceSet = new EntityReferenceSet();
		entityReferenceSet.retrieveEntityReferenceFromCustomerReferenceAndBank(this.bo_cust_number.getValue(),
				this.bank_abbv_name.getValue());
		for (EntityReference entityReference : entityReferenceSet.getListEntityReference()) {
			// now three scenario //insert/update or delete
			EntityAccount ea = new EntityAccount();
			BulkReferencesSet eaReferencesSet = new BulkReferencesSet();
			eaReferencesSet.add(new BulkReference("entity_id", entityReference.getEntity_id().getStringValue()));
			eaReferencesSet.add(new BulkReference(ACCOUNT_ID_FIELD, this.account_id.getStringValue()));
			// if entity account does not exist insert
			if (!ea.retrieveFromDB(eaReferencesSet)) {
				ea.getAccount_id().setValue(this.account_id.getValue());
				ea.getEntity_id().setValue(entityReference.getEntity_id().getValue());
				ea.getReference().setValue(this.bo_cust_number.getValue());
				ea.saveIntoDB();
			}
		}
	}

	private static final String ACCOUNT_ID_FIELD = "account_id";

}
