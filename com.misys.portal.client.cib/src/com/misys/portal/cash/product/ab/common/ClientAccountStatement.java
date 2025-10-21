package com.misys.portal.cash.product.ab.common;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tracer.GTPException;

public class ClientAccountStatement extends AccountStatement {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	boolean updateStatement = true; 
	/*
	 * (non-Javadoc)
	 * @see com.misys.portal.interfaces.incoming.StaticData#process()
	 */
	public void process() throws Exception
	{
		if (this.statement_id.getValue() != null)
		{			
			if (getObjectData().getField("remove_from_date") != null)
			{
				Object removeFromDateValue = getObjectData().getField("remove_from_date").getValue();
				if (removeFromDateValue != null)
				{
					String removeFromDate = removeFromDateValue.toString();
					executeDeleteLineFromDate(this.statement_id.getValue(), removeFromDate);
				}
			}
			//no need to delete and insert... just update
			super.update();
		}
		else
		{
			updateStatement = false; 
			//to use delete and insert. 
			if (this.account_id.getValue() != null)
			{
				saveIntoDB();
			}
		}
		//to update balance only for later... 
		for (AccountBalance bulk : this.listOfBalances)
		{
			bulk.getStatement_id().setValue(this.statement_id.getValue());
			bulk.process();
		}
		for (AccountStatementLine bulk : this.listOfStatementLines)
		{
			bulk.getStatement_id().setValue(this.statement_id.getValue());
			bulk.process();
		}
	}
	
	protected static final String ACCOUNT_BALANCE_CLASS_NAME = "com.misys.portal.cash.product.ab.common.ClientAccountBalance";
	
	/*
	 * (non-Javadoc)
	 * @see com.misys.portal.common.bulk.BulkObjectHolder#fillFileWith(java.util.Map)
	 */
	public void fillFileWith(Map<String, Object> bulkObjects) throws GTPException
	{
		// AccountBalance
		if (bulkObjects.get(ACCOUNT_BALANCE_CLASS_NAME) != null)
		{
			for (Iterator ite = ((List) bulkObjects.get(ACCOUNT_BALANCE_CLASS_NAME))
					.iterator(); ite.hasNext();)
			{
				AccountBalance acctBalance = (AccountBalance) ite.next();
				//don't do it here, delegate to the Account Balance itself. 
//				if (acctBalance.getBalance_id().isNull())
//				{
//					acctBalance.getBalance_id().setValue(AccountBalance.generateId());
//				}
				getListOfBalances().add(acctBalance);
			}
		}
		// AccountStatementLine
		if (bulkObjects.get(TechnicalResourceProvider.CLASS_ACCOUNT_STATEMENT_LINE) != null)
		{
			for (Iterator ite = ((List) bulkObjects
					.get(TechnicalResourceProvider.CLASS_ACCOUNT_STATEMENT_LINE)).iterator(); ite
							.hasNext();)
			{
				AccountStatementLine line = (AccountStatementLine) ite.next();
				//should also delegate to the AccountStatementLine itself, but leave it for now 
				if (line.getLine_id().isNull())
				{
					line.getLine_id().setValue(AccountStatementLine.generateId());
				}
				getListOfStatementLines().add(line);
			}
		}
	}

}
