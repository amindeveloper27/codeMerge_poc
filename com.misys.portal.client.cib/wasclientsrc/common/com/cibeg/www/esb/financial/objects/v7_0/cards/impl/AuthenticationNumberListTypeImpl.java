/*
 * XML Type:  AuthenticationNumberListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.AuthenticationNumberListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML AuthenticationNumberListType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class AuthenticationNumberListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.AuthenticationNumberListType
{
    private static final long serialVersionUID = 1L;
    
    public AuthenticationNumberListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AUTHENTICATIONID$0 = 
        new javax.xml.namespace.QName("", "AuthenticationID");
    
    
    /**
     * Gets the "AuthenticationID" element
     */
    public java.lang.String getAuthenticationID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHENTICATIONID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AuthenticationID" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type xgetAuthenticationID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().find_element_user(AUTHENTICATIONID$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AuthenticationID" element
     */
    public void setAuthenticationID(java.lang.String authenticationID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHENTICATIONID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AUTHENTICATIONID$0);
            }
            target.setStringValue(authenticationID);
        }
    }
    
    /**
     * Sets (as xml) the "AuthenticationID" element
     */
    public void xsetAuthenticationID(com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type authenticationID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().find_element_user(AUTHENTICATIONID$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().add_element_user(AUTHENTICATIONID$0);
            }
            target.set(authenticationID);
        }
    }
}
