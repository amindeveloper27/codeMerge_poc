/*
 * XML Type:  PartySignatureListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.party.PartySignatureListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.party.impl;
/**
 * An XML PartySignatureListType(@http://www.cibeg.com/esb/financial/objects/v5.5/party).
 *
 * This is a complex type.
 */
public class PartySignatureListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.party.PartySignatureListType
{
    private static final long serialVersionUID = 1L;
    
    public PartySignatureListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SIGNATUREURI$0 = 
        new javax.xml.namespace.QName("", "SignatureURI");
    private static final javax.xml.namespace.QName EXPDT$2 = 
        new javax.xml.namespace.QName("", "ExpDt");
    
    
    /**
     * Gets the "SignatureURI" element
     */
    public java.lang.String getSignatureURI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SIGNATUREURI$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SignatureURI" element
     */
    public org.apache.xmlbeans.XmlString xgetSignatureURI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SIGNATUREURI$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SignatureURI" element
     */
    public void setSignatureURI(java.lang.String signatureURI)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SIGNATUREURI$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SIGNATUREURI$0);
            }
            target.setStringValue(signatureURI);
        }
    }
    
    /**
     * Sets (as xml) the "SignatureURI" element
     */
    public void xsetSignatureURI(org.apache.xmlbeans.XmlString signatureURI)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SIGNATUREURI$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SIGNATUREURI$0);
            }
            target.set(signatureURI);
        }
    }
    
    /**
     * Gets the "ExpDt" element
     */
    public java.util.Calendar getExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPDT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ExpDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(EXPDT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "ExpDt" element
     */
    public boolean isSetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EXPDT$2) != 0;
        }
    }
    
    /**
     * Sets the "ExpDt" element
     */
    public void setExpDt(java.util.Calendar expDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPDT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPDT$2);
            }
            target.setCalendarValue(expDt);
        }
    }
    
    /**
     * Sets (as xml) the "ExpDt" element
     */
    public void xsetExpDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType expDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(EXPDT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(EXPDT$2);
            }
            target.set(expDt);
        }
    }
    
    /**
     * Unsets the "ExpDt" element
     */
    public void unsetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EXPDT$2, 0);
        }
    }
}
