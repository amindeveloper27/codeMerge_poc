/*
 * XML Type:  ExecuteCurrentAccountFulfillmentResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.account.ExecuteCurrentAccountFulfillmentResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.account.impl;
/**
 * An XML ExecuteCurrentAccountFulfillmentResponseType(@http://www.cibeg.com/esb/financial/objects/v6.0/Account).
 *
 * This is a complex type.
 */
public class ExecuteCurrentAccountFulfillmentResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.account.ExecuteCurrentAccountFulfillmentResponseType
{
    private static final long serialVersionUID = 1L;
    
    public ExecuteCurrentAccountFulfillmentResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ADDACCOUNTDEBTIINTERESTRESULT$0 = 
        new javax.xml.namespace.QName("", "AddAccountDebtiInterestResult");
    
    
    /**
     * Gets the "AddAccountDebtiInterestResult" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.AddAccountInterestResultType getAddAccountDebtiInterestResult()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.AddAccountInterestResultType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.AddAccountInterestResultType)get_store().find_element_user(ADDACCOUNTDEBTIINTERESTRESULT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AddAccountDebtiInterestResult" element
     */
    public void setAddAccountDebtiInterestResult(com.cibeg.www.esb.financial.objects.v6_0.account.AddAccountInterestResultType addAccountDebtiInterestResult)
    {
        generatedSetterHelperImpl(addAccountDebtiInterestResult, ADDACCOUNTDEBTIINTERESTRESULT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AddAccountDebtiInterestResult" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.AddAccountInterestResultType addNewAddAccountDebtiInterestResult()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.AddAccountInterestResultType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.AddAccountInterestResultType)get_store().add_element_user(ADDACCOUNTDEBTIINTERESTRESULT$0);
            return target;
        }
    }
}
