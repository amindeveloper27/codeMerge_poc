package com.misys.portal.cib.common.actions;
// this is the structure class

public class MFAccountStatmentListBean
{
	private String  tnx_date;
	private String  tnx_ref_id;
	private String  mode;
	private String  order_number;
	private String  Customer_Number;
	private String  Quantity;
	private String  NAV_Value;
	private String  Total_Value;
	private String  bo_ref_id;
	
	public String getbo_ref_id()
	{
		return bo_ref_id;
	}
	public void setbo_ref_id(String bo_ref_id)
	{
		this.bo_ref_id = bo_ref_id;
	}
	public String getTnx_date()
	{
		return tnx_date;
	}
	public void setTnx_date(String tnx_date)
	{
		this.tnx_date = tnx_date;
	}
	public String getTnx_Ref_ID()
	{
		return tnx_ref_id;
	}
	public void setTnx_Ref_ID(String tnx_ref_id)
	{
		this.tnx_ref_id = tnx_ref_id;
	}
	public String get_Mode()
	{
		return mode;
	}
	public void setMode(String mode)
	{
		this.mode = mode;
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
