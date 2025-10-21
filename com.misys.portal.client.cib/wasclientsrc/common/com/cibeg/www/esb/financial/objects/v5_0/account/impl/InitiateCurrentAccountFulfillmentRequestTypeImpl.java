/*
 * XML Type:  InitiateCurrentAccountFulfillmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.account.InitiateCurrentAccountFulfillmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.account.impl;
/**
 * An XML InitiateCurrentAccountFulfillmentRequestType(@http://www.cibeg.com/esb/financial/objects/v5.0/Account).
 *
 * This is a complex type.
 */
public class InitiateCurrentAccountFulfillmentRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.account.InitiateCurrentAccountFulfillmentRequestType
{
    private static final long serialVersionUID = 1L;
    
    public InitiateCurrentAccountFulfillmentRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTINFO$0 = 
        new javax.xml.namespace.QName("", "AcctInfo");
    
    
    /**
     * Gets the "AcctInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType getAcctInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType)get_store().find_element_user(ACCTINFO$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AcctInfo" element
     */
    public void setAcctInfo(com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType acctInfo)
    {
        generatedSetterHelperImpl(acctInfo, ACCTINFO$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AcctInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType addNewAcctInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType)get_store().add_element_user(ACCTINFO$0);
            return target;
        }
    }
}
