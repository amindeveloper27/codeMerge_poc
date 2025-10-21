/*
 * XML Type:  ExecuteCurrentAccountFulfillmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.account.ExecuteCurrentAccountFulfillmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.account.impl;
/**
 * An XML ExecuteCurrentAccountFulfillmentRequestType(@http://www.cibeg.com/esb/financial/objects/v5.0/Account).
 *
 * This is a complex type.
 */
public class ExecuteCurrentAccountFulfillmentRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.account.ExecuteCurrentAccountFulfillmentRequestType
{
    private static final long serialVersionUID = 1L;
    
    public ExecuteCurrentAccountFulfillmentRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ADDACCOUNTINTEREST$0 = 
        new javax.xml.namespace.QName("", "AddAccountInterest");
    
    
    /**
     * Gets the "AddAccountInterest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.AddAccountInterestType getAddAccountInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.AddAccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.AddAccountInterestType)get_store().find_element_user(ADDACCOUNTINTEREST$0, 0);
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
    public void setAddAccountInterest(com.cibeg.www.esb.financial.objects.v5_0.account.AddAccountInterestType addAccountInterest)
    {
        generatedSetterHelperImpl(addAccountInterest, ADDACCOUNTINTEREST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AddAccountInterest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.AddAccountInterestType addNewAddAccountInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.AddAccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.AddAccountInterestType)get_store().add_element_user(ADDACCOUNTINTEREST$0);
            return target;
        }
    }
}
