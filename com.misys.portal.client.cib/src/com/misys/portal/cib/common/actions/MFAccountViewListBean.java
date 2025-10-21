package com.misys.portal.cib.common.actions;
// this is the structure class

public class MFAccountViewListBean
{
	private String  tanasction_date;
	private String  fund_type;
	private String  fund_mode;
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
	public String getFund_type()
	{
		return fund_type;
	}
	public void setFund_type(String fund_type)
	{
		this.fund_type = fund_type;
	}
	public String getFund_mode()
	{
		return fund_mode;
	}
	public void setFund_mode(String Fund_mode)
	{
		this.fund_mode = Fund_mode;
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

}
