package com.misys.portal.interfaces.incoming;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cash.product.ab.common.Account;

public class ClientAccountStatementsSet extends AccountStatementsSet {

	private static final Logger LOG = LoggerFactory.getLogger(ClientAccountStatementsSet.class);
	public void process() throws Exception
	{
		super.process(); 
	}
	
	protected static final String ACCOUNT_CLASS_NAME = "com.misys.portal.cash.product.ab.common.ClientAccount";
	/*
	 * (non-Javadoc)
	 * @see com.misys.portal.interfaces.incoming.StaticData#fillWith(java.util.Map)
	 */
	public void fillFileWith(Map<String, Object> bulkObjects)
	{
		// Account
		Object acctList = bulkObjects.get(ACCOUNT_CLASS_NAME);
		if (acctList != null)
		{
			for (Iterator<Account> ite = ((List<Account>) acctList).iterator(); ite.hasNext();)
			{
				Account account = ite.next();
				add(account);
			}
		}
	}
}
