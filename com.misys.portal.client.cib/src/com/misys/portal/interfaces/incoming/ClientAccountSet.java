package com.misys.portal.interfaces.incoming;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cash.product.ab.common.Account;
import com.misys.portal.cash.product.ab.common.AccountAdditionalDetails;
import com.misys.portal.cash.product.ab.common.AccountHold;
import com.misys.portal.cash.product.ab.common.AccountNoticeWithdrawals;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tracer.GTPException;

public class ClientAccountSet extends AccountSet {

	private static final Logger LOG = LoggerFactory.getLogger(ClientAccountSet.class);
	public void process() throws Exception
	{
		super.process(); 
	}
	
	protected static final String ACCOUNT_CLASS_NAME = "com.misys.portal.cash.product.ab.common.ClientAccount";
	
	/*
	 * (non-Javadoc)
	 * @see com.misys.portal.interfaces.incoming.StaticData#fillWith(java.util.Map)
	 */
	public void fillFileWith(Map<String, Object> bulkObjects) throws GTPException
	{
		LOG.debug("AccountSet:fillFileWith");
		// Account
		Object acctList = bulkObjects.get(ACCOUNT_CLASS_NAME);
		if (acctList != null)
		{
			for (Iterator<Account> ite = ((List<Account>) acctList).iterator(); ite.hasNext();)
			{
				Account bulk = ite.next();
				// process the AccountBulk to construct the required internal object
				bulk.fillAccount();
				add(bulk);
			}
		}
		// Debit Card Information
		Object cardList = bulkObjects.get(TechnicalResourceProvider.CLASS_PARAMETER);
		if (cardList != null)
		{
			for (Iterator<Parameter> ite = ((List<Parameter>) cardList).iterator(); ite.hasNext();)
			{
				add(ite.next());
			}
		}
		Object accountHold = bulkObjects.get(TechnicalResourceProvider.CLASS_ACCOUNT_HOLD);
		if (accountHold != null)
		{
			for (Iterator<AccountHold> ite = ((List<AccountHold>) accountHold).iterator(); ite
					.hasNext();)
			{
				add(ite.next());
			}
		}
		Object accountAdditionalDetails = bulkObjects
				.get(TechnicalResourceProvider.CLASS_ACCOUNT_ADDITIONAL_DETAILS);
		if (accountAdditionalDetails != null)
		{
			for (Iterator<AccountAdditionalDetails> ite = ((List<AccountAdditionalDetails>) accountAdditionalDetails)
					.iterator(); ite.hasNext();)
			{
				add(ite.next());
			}
		}
		Object accountNoticeWithdrawls = bulkObjects
				.get(TechnicalResourceProvider.CLASS_ACCOUNT_NOTICE_WITHDRAWL);
		if (accountNoticeWithdrawls != null)
		{
			for (Iterator<AccountNoticeWithdrawals> ite = ((List<AccountNoticeWithdrawals>) accountNoticeWithdrawls)
					.iterator(); ite.hasNext();)
			{
				add(ite.next());
			}
		}
	}
	
}
