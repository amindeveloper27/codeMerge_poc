package com.misys.portal.cib.common.actions;


public class CReturnVal
{
	public String  returnval;
	public String  returnOthval;
	public String  errormessage;
	public boolean retStatus;
	
	
	public String getReturnVal()
	{
		return returnval;
	}
	public void setReturnVal(String return_val)
	{
		this.returnval = return_val ;
	}
	public String getReturnOthVal()
	{
		return returnOthval;
	}
	public void setReturnOthVal(String return_Oth_val)
	{
		this.returnOthval = return_Oth_val ;
	}
	public String getErrorMessage()
	{
		return errormessage;
	}
	public void setErrorMessage(String error_message)
	{
		this.errormessage = error_message;
	}	
	public boolean getRetStatus()
	{
		return retStatus;
	}
	public void setRetStaus(boolean ret_status)
	{
		this.retStatus = ret_status ;
	}
}
