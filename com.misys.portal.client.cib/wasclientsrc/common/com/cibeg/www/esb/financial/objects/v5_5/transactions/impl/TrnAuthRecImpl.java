/*
 * XML Type:  TrnAuthRec
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/transactions
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.transactions.TrnAuthRec
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.transactions.impl;
/**
 * An XML TrnAuthRec(@http://www.cibeg.com/esb/financial/objects/v5.5/transactions).
 *
 * This is a complex type.
 */
public class TrnAuthRecImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.transactions.TrnAuthRec
{
    private static final long serialVersionUID = 1L;
    
    public TrnAuthRecImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AUTHID$0 = 
        new javax.xml.namespace.QName("", "AuthId");
    private static final javax.xml.namespace.QName AUTHDT$2 = 
        new javax.xml.namespace.QName("", "AuthDt");
    private static final javax.xml.namespace.QName AUTHCODE$4 = 
        new javax.xml.namespace.QName("", "AuthCode");
    private static final javax.xml.namespace.QName AUTHORIZATIONSTATUS$6 = 
        new javax.xml.namespace.QName("", "AuthorizationStatus");
    private static final javax.xml.namespace.QName AUTHGROUP$8 = 
        new javax.xml.namespace.QName("", "AuthGroup");
    
    
    /**
     * Gets the "AuthId" element
     */
    public java.lang.String getAuthId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AuthId" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC6Type xgetAuthId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC6Type)get_store().find_element_user(AUTHID$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "AuthId" element
     */
    public boolean isSetAuthId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AUTHID$0) != 0;
        }
    }
    
    /**
     * Sets the "AuthId" element
     */
    public void setAuthId(java.lang.String authId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AUTHID$0);
            }
            target.setStringValue(authId);
        }
    }
    
    /**
     * Sets (as xml) the "AuthId" element
     */
    public void xsetAuthId(com.cibeg.www.esb.common.v5_5.simpletypes.NC6Type authId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC6Type)get_store().find_element_user(AUTHID$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC6Type)get_store().add_element_user(AUTHID$0);
            }
            target.set(authId);
        }
    }
    
    /**
     * Unsets the "AuthId" element
     */
    public void unsetAuthId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AUTHID$0, 0);
        }
    }
    
    /**
     * Gets the "AuthDt" element
     */
    public java.util.Calendar getAuthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHDT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "AuthDt" element
     */
    public org.apache.xmlbeans.XmlDate xgetAuthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDate target = null;
            target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(AUTHDT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "AuthDt" element
     */
    public boolean isSetAuthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AUTHDT$2) != 0;
        }
    }
    
    /**
     * Sets the "AuthDt" element
     */
    public void setAuthDt(java.util.Calendar authDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHDT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AUTHDT$2);
            }
            target.setCalendarValue(authDt);
        }
    }
    
    /**
     * Sets (as xml) the "AuthDt" element
     */
    public void xsetAuthDt(org.apache.xmlbeans.XmlDate authDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDate target = null;
            target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(AUTHDT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDate)get_store().add_element_user(AUTHDT$2);
            }
            target.set(authDt);
        }
    }
    
    /**
     * Unsets the "AuthDt" element
     */
    public void unsetAuthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AUTHDT$2, 0);
        }
    }
    
    /**
     * Gets the "AuthCode" element
     */
    public java.lang.String getAuthCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHCODE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AuthCode" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetAuthCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(AUTHCODE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "AuthCode" element
     */
    public boolean isSetAuthCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AUTHCODE$4) != 0;
        }
    }
    
    /**
     * Sets the "AuthCode" element
     */
    public void setAuthCode(java.lang.String authCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHCODE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AUTHCODE$4);
            }
            target.setStringValue(authCode);
        }
    }
    
    /**
     * Sets (as xml) the "AuthCode" element
     */
    public void xsetAuthCode(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type authCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(AUTHCODE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(AUTHCODE$4);
            }
            target.set(authCode);
        }
    }
    
    /**
     * Unsets the "AuthCode" element
     */
    public void unsetAuthCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AUTHCODE$4, 0);
        }
    }
    
    /**
     * Gets the "AuthorizationStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.transactions.AuthorizationStatusType getAuthorizationStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.transactions.AuthorizationStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.transactions.AuthorizationStatusType)get_store().find_element_user(AUTHORIZATIONSTATUS$6, 0);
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
            return get_store().count_elements(AUTHORIZATIONSTATUS$6) != 0;
        }
    }
    
    /**
     * Sets the "AuthorizationStatus" element
     */
    public void setAuthorizationStatus(com.cibeg.www.esb.financial.objects.v5_5.transactions.AuthorizationStatusType authorizationStatus)
    {
        generatedSetterHelperImpl(authorizationStatus, AUTHORIZATIONSTATUS$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AuthorizationStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.transactions.AuthorizationStatusType addNewAuthorizationStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.transactions.AuthorizationStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.transactions.AuthorizationStatusType)get_store().add_element_user(AUTHORIZATIONSTATUS$6);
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
            get_store().remove_element(AUTHORIZATIONSTATUS$6, 0);
        }
    }
    
    /**
     * Gets the "AuthGroup" element
     */
    public java.lang.String getAuthGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHGROUP$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AuthGroup" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type xgetAuthGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type)get_store().find_element_user(AUTHGROUP$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "AuthGroup" element
     */
    public boolean isSetAuthGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AUTHGROUP$8) != 0;
        }
    }
    
    /**
     * Sets the "AuthGroup" element
     */
    public void setAuthGroup(java.lang.String authGroup)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHGROUP$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AUTHGROUP$8);
            }
            target.setStringValue(authGroup);
        }
    }
    
    /**
     * Sets (as xml) the "AuthGroup" element
     */
    public void xsetAuthGroup(com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type authGroup)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type)get_store().find_element_user(AUTHGROUP$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type)get_store().add_element_user(AUTHGROUP$8);
            }
            target.set(authGroup);
        }
    }
    
    /**
     * Unsets the "AuthGroup" element
     */
    public void unsetAuthGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AUTHGROUP$8, 0);
        }
    }
}
