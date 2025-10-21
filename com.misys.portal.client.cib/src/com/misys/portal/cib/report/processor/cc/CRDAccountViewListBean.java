package com.misys.portal.cib.report.processor.cc;

public class CRDAccountViewListBean
{
	private String  transaction_date;
	private String  transaction_id;
	private String  description;
	private String  withdrawal;
	private String deposit;
	
	public String getTransactionDate()
	{
		return transaction_date;
	}
	public void setTransactionDate(String transaction_date)
	{
		this.transaction_date = transaction_date;
	}
	public String getTransactionID()
	{
		return transaction_id;
	}
	public void setTransactionID(String transaction_id)
	{
		this.transaction_id = transaction_id;
	}
	public String getDescription()
	{
		return description;
	}
	public void setDescription(String description)
	{
		this.description = description;
	}
	public String getWithDrawal()
	{
		return withdrawal;
	}
	public void setWithDrawal(String withdrawal)
	{
		this.withdrawal = withdrawal;
	}
	public String getdeposit()
	{
		return deposit;
	}
	public void setdeposit(String deposit)
	{
		this.deposit= deposit;
	}

}
