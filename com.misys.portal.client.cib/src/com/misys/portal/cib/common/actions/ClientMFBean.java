package com.misys.portal.cib.common.actions;


public class ClientMFBean
{
	private String  tanasction_date;
	private String  transaction_type;
	private String  order_number;
	private String  Customer_Number;
	private String  Quantity;
	private String  NAV_Value;
	private String  Total_Value;
	
	
	public String getTransaction_date()
	{
		return tanasction_date;
	}
	public void setTransaction_date(String transaction_date)
	{
		this.tanasction_date = transaction_date;
	}
	public String getTransaction_type()
	{
		return transaction_type;
	}
	public void setTransaction_type(String transaction_type)
	{
		this.transaction_type = transaction_type;
	}
	public String getOrder_Number()
	{
		return order_number;
	}
	public void setOrder_Number(String order_number)
	{
		this.order_number = order_number;
	}
	public String getCustomer_Number()
	{
		return Customer_Number;
	}
	public void setCustomer_Number(String Customer_Number)
	{
		this.Customer_Number = Customer_Number;
	}
	public String getQuantity()
	{
		return Quantity;
	}
	public void setQuantity(String Quantity)
	{
		this.Quantity = Quantity;
	}
	public String getNAV_Value()
	{
		return NAV_Value;
	}
	public void setNAV_Value(String NAV_Value)
	{
		this.NAV_Value = NAV_Value;
	}
	public String getTotal_Value()
	{
		return Total_Value;
	}
	public void setTotal_Value(String Total_Value)
	{
		this.Total_Value = Total_Value;
	}
// this is the structure class for webservice call and data types are define here.
}
