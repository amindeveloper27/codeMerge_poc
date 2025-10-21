/*
 * XML Type:  RecordControlDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.commontypes.RecordControlDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.commontypes.impl;
/**
 * An XML RecordControlDataType(@http://www.cibeg.com/esb/financial/objects/v5.0/commontypes).
 *
 * This is a complex type.
 */
public class RecordControlDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.commontypes.RecordControlDataType
{
    private static final long serialVersionUID = 1L;
    
    public RecordControlDataTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AUTHLEVEL$0 = 
        new javax.xml.namespace.QName("", "AuthLevel");
    private static final javax.xml.namespace.QName OVRDEXCEPTIONSTAT$2 = 
        new javax.xml.namespace.QName("", "OvrdExceptionStat");
    
    
    /**
     * Gets the "AuthLevel" element
     */
    public java.lang.String getAuthLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHLEVEL$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AuthLevel" element
     */
    public org.apache.xmlbeans.XmlString xgetAuthLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AUTHLEVEL$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "AuthLevel" element
     */
    public boolean isSetAuthLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AUTHLEVEL$0) != 0;
        }
    }
    
    /**
     * Sets the "AuthLevel" element
     */
    public void setAuthLevel(java.lang.String authLevel)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHLEVEL$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AUTHLEVEL$0);
            }
            target.setStringValue(authLevel);
        }
    }
    
    /**
     * Sets (as xml) the "AuthLevel" element
     */
    public void xsetAuthLevel(org.apache.xmlbeans.XmlString authLevel)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AUTHLEVEL$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(AUTHLEVEL$0);
            }
            target.set(authLevel);
        }
    }
    
    /**
     * Unsets the "AuthLevel" element
     */
    public void unsetAuthLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AUTHLEVEL$0, 0);
        }
    }
    
    /**
     * Gets the "OvrdExceptionStat" element
     */
    public java.lang.String getOvrdExceptionStat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVRDEXCEPTIONSTAT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OvrdExceptionStat" element
     */
    public org.apache.xmlbeans.XmlString xgetOvrdExceptionStat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OVRDEXCEPTIONSTAT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "OvrdExceptionStat" element
     */
    public boolean isSetOvrdExceptionStat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVRDEXCEPTIONSTAT$2) != 0;
        }
    }
    
    /**
     * Sets the "OvrdExceptionStat" element
     */
    public void setOvrdExceptionStat(java.lang.String ovrdExceptionStat)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVRDEXCEPTIONSTAT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OVRDEXCEPTIONSTAT$2);
            }
            target.setStringValue(ovrdExceptionStat);
        }
    }
    
    /**
     * Sets (as xml) the "OvrdExceptionStat" element
     */
    public void xsetOvrdExceptionStat(org.apache.xmlbeans.XmlString ovrdExceptionStat)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OVRDEXCEPTIONSTAT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OVRDEXCEPTIONSTAT$2);
            }
            target.set(ovrdExceptionStat);
        }
    }
    
    /**
     * Unsets the "OvrdExceptionStat" element
     */
    public void unsetOvrdExceptionStat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVRDEXCEPTIONSTAT$2, 0);
        }
    }
}
