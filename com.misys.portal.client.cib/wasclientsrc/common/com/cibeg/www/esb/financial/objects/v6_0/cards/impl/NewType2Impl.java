/*
 * XML Type:  NewType2
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cards.NewType2
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cards.impl;
/**
 * An XML NewType2(@http://www.cibeg.com/esb/financial/objects/v6.0/cards).
 *
 * This is a complex type.
 */
public class NewType2Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cards.NewType2
{
    private static final long serialVersionUID = 1L;
    
    public NewType2Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCOUNTDETAILS$0 = 
        new javax.xml.namespace.QName("", "AccountDetails");
    
    
    /**
     * Gets the "AccountDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.NewType3 getAccountDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.NewType3 target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.NewType3)get_store().find_element_user(ACCOUNTDETAILS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AccountDetails" element
     */
    public void setAccountDetails(com.cibeg.www.esb.financial.objects.v6_0.cards.NewType3 accountDetails)
    {
        generatedSetterHelperImpl(accountDetails, ACCOUNTDETAILS$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AccountDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.NewType3 addNewAccountDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.NewType3 target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.NewType3)get_store().add_element_user(ACCOUNTDETAILS$0);
            return target;
        }
    }
}
