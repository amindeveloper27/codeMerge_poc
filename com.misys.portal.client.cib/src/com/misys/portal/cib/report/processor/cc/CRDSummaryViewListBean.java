package com.misys.portal.cib.report.processor.cc;

public class CRDSummaryViewListBean
{
	private String  card_number;
	private String  card_holder;
	private String  avail_balance;
	private String  avail_limit;
	private String currency;
	private String account_id;
	private String entity;
	
	public String getCardNumber()
	{
		return card_number;
	}
	public void setCardNumber(String card_number)
	{
		this.card_number = card_number;
	}
	public String getCardHolder()
	{
		return card_holder;
	}
	public void setCardHolder(String card_holder)
	{
		this.card_holder = card_holder;
	}
	public String getAvailBalance()
	{
		return avail_balance;
	}
	public void setAvailBalance(String avail_balance)
	{
		this.avail_balance = avail_balance;
	}
	public String getAvailLimit()
	{
		return avail_limit;
	}
	public void setAvailLimit(String avail_limit)
	{
		this.avail_limit = avail_limit;
	}
	public String getCurrency()
	{
		return currency;
	}
	public void setCurrency(String currency)
	{
		this.currency= currency;
	}
	public String getAccountID()
	{
		return account_id;
	}
	public void setAccountID(String accountID)
	{
		this.account_id= accountID;
	}
	public String getEntity()
	{
		return entity;
	}
	public void setEntity(String entity)
	{
		this.entity= entity;
	}

}
