/*
 * XML Type:  TrnAuthRec
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/transactions
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnAuthRec
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.transactions.impl;
/**
 * An XML TrnAuthRec(@http://www.cibeg.com/esb/financial/objects/v2.0/transactions).
 *
 * This is a complex type.
 */
public class TrnAuthRecImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnAuthRec
{
    
    public TrnAuthRecImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ATHDT$0 = 
        new javax.xml.namespace.QName("", "AthDt");
    private static final javax.xml.namespace.QName ATHCODE$2 = 
        new javax.xml.namespace.QName("", "AthCode");
    private static final javax.xml.namespace.QName AUTHORIZATIONSTATUS$4 = 
        new javax.xml.namespace.QName("", "AuthorizationStatus");
    
    
    /**
     * Gets the "AthDt" element
     */
    public java.util.Calendar getAthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ATHDT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "AthDt" element
     */
    public org.apache.xmlbeans.XmlDate xgetAthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDate target = null;
            target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(ATHDT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "AthDt" element
     */
    public boolean isSetAthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ATHDT$0) != 0;
        }
    }
    
    /**
     * Sets the "AthDt" element
     */
    public void setAthDt(java.util.Calendar athDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ATHDT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ATHDT$0);
            }
            target.setCalendarValue(athDt);
        }
    }
    
    /**
     * Sets (as xml) the "AthDt" element
     */
    public void xsetAthDt(org.apache.xmlbeans.XmlDate athDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDate target = null;
            target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(ATHDT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDate)get_store().add_element_user(ATHDT$0);
            }
            target.set(athDt);
        }
    }
    
    /**
     * Unsets the "AthDt" element
     */
    public void unsetAthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ATHDT$0, 0);
        }
    }
    
    /**
     * Gets the "AthCode" element
     */
    public java.lang.String getAthCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ATHCODE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AthCode" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetAthCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(ATHCODE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "AthCode" element
     */
    public boolean isSetAthCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ATHCODE$2) != 0;
        }
    }
    
    /**
     * Sets the "AthCode" element
     */
    public void setAthCode(java.lang.String athCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ATHCODE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ATHCODE$2);
            }
            target.setStringValue(athCode);
        }
    }
    
    /**
     * Sets (as xml) the "AthCode" element
     */
    public void xsetAthCode(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type athCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(ATHCODE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().add_element_user(ATHCODE$2);
            }
            target.set(athCode);
        }
    }
    
    /**
     * Unsets the "AthCode" element
     */
    public void unsetAthCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ATHCODE$2, 0);
        }
    }
    
    /**
     * Gets the "AuthorizationStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.transactions.AuthorizationStatusType getAuthorizationStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.transactions.AuthorizationStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.transactions.AuthorizationStatusType)get_store().find_element_user(AUTHORIZATIONSTATUS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AuthorizationStatus" element
     */
    public boolean isSetAuthorizationStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AUTHORIZATIONSTATUS$4) != 0;
        }
    }
    
    /**
     * Sets the "AuthorizationStatus" element
     */
    public void setAuthorizationStatus(com.cibeg.www.esb.financial.objects.v2_0.transactions.AuthorizationStatusType authorizationStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.transactions.AuthorizationStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.transactions.AuthorizationStatusType)get_store().find_element_user(AUTHORIZATIONSTATUS$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.transactions.AuthorizationStatusType)get_store().add_element_user(AUTHORIZATIONSTATUS$4);
            }
            target.set(authorizationStatus);
        }
    }
    
    /**
     * Appends and returns a new empty "AuthorizationStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.transactions.AuthorizationStatusType addNewAuthorizationStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.transactions.AuthorizationStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.transactions.AuthorizationStatusType)get_store().add_element_user(AUTHORIZATIONSTATUS$4);
            return target;
        }
    }
    
    /**
     * Unsets the "AuthorizationStatus" element
     */
    public void unsetAuthorizationStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AUTHORIZATIONSTATUS$4, 0);
        }
    }
}
