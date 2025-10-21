/*
 * XML Type:  ExecuteCurrentAccountFulfillmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.account.ExecuteCurrentAccountFulfillmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.account.impl;
/**
 * An XML ExecuteCurrentAccountFulfillmentRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/Account).
 *
 * This is a complex type.
 */
public class ExecuteCurrentAccountFulfillmentRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.account.ExecuteCurrentAccountFulfillmentRequestType
{
    private static final long serialVersionUID = 1L;
    
    public ExecuteCurrentAccountFulfillmentRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ADDACCOUNTINTEREST$0 = 
        new javax.xml.namespace.QName("", "AddAccountInterest");
    private static final javax.xml.namespace.QName CONTROLDATA$2 = 
        new javax.xml.namespace.QName("", "ControlData");
    
    
    /**
     * Gets the "AddAccountInterest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.AddAccountInterestType getAddAccountInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.AddAccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.AddAccountInterestType)get_store().find_element_user(ADDACCOUNTINTEREST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AddAccountInterest" element
     */
    public void setAddAccountInterest(com.cibeg.www.esb.financial.objects.v6_0.account.AddAccountInterestType addAccountInterest)
    {
        generatedSetterHelperImpl(addAccountInterest, ADDACCOUNTINTEREST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AddAccountInterest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.AddAccountInterestType addNewAddAccountInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.AddAccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.AddAccountInterestType)get_store().add_element_user(ADDACCOUNTINTEREST$0);
            return target;
        }
    }
    
    /**
     * Gets the "ControlData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType getControlData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType)get_store().find_element_user(CONTROLDATA$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ControlData" element
     */
    public boolean isSetControlData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONTROLDATA$2) != 0;
        }
    }
    
    /**
     * Sets the "ControlData" element
     */
    public void setControlData(com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType controlData)
    {
        generatedSetterHelperImpl(controlData, CONTROLDATA$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ControlData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType addNewControlData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType)get_store().add_element_user(CONTROLDATA$2);
            return target;
        }
    }
    
    /**
     * Unsets the "ControlData" element
     */
    public void unsetControlData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONTROLDATA$2, 0);
        }
    }
}
