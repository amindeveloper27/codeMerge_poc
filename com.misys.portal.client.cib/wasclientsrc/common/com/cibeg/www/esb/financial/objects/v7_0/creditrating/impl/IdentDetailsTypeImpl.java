/*
 * XML Type:  IdentDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.creditrating.IdentDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.creditrating.impl;
/**
 * An XML IdentDetailsType(@http://www.cibeg.com/esb/financial/objects/v7.0/creditrating).
 *
 * This is a complex type.
 */
public class IdentDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.creditrating.IdentDetailsType
{
    private static final long serialVersionUID = 1L;
    
    public IdentDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName IDENTCODE$0 = 
        new javax.xml.namespace.QName("", "IdentCode");
    private static final javax.xml.namespace.QName IDENTVALUE$2 = 
        new javax.xml.namespace.QName("", "IdentValue");
    private static final javax.xml.namespace.QName IDENTDISNAME$4 = 
        new javax.xml.namespace.QName("", "IdentdisName");
    
    
    /**
     * Gets the "IdentCode" element
     */
    public java.lang.String getIdentCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IDENTCODE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IdentCode" element
     */
    public org.apache.xmlbeans.XmlString xgetIdentCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(IDENTCODE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "IdentCode" element
     */
    public boolean isSetIdentCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(IDENTCODE$0) != 0;
        }
    }
    
    /**
     * Sets the "IdentCode" element
     */
    public void setIdentCode(java.lang.String identCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IDENTCODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(IDENTCODE$0);
            }
            target.setStringValue(identCode);
        }
    }
    
    /**
     * Sets (as xml) the "IdentCode" element
     */
    public void xsetIdentCode(org.apache.xmlbeans.XmlString identCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(IDENTCODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(IDENTCODE$0);
            }
            target.set(identCode);
        }
    }
    
    /**
     * Unsets the "IdentCode" element
     */
    public void unsetIdentCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(IDENTCODE$0, 0);
        }
    }
    
    /**
     * Gets the "IdentValue" element
     */
    public java.lang.String getIdentValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IDENTVALUE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IdentValue" element
     */
    public org.apache.xmlbeans.XmlString xgetIdentValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(IDENTVALUE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "IdentValue" element
     */
    public boolean isSetIdentValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(IDENTVALUE$2) != 0;
        }
    }
    
    /**
     * Sets the "IdentValue" element
     */
    public void setIdentValue(java.lang.String identValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IDENTVALUE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(IDENTVALUE$2);
            }
            target.setStringValue(identValue);
        }
    }
    
    /**
     * Sets (as xml) the "IdentValue" element
     */
    public void xsetIdentValue(org.apache.xmlbeans.XmlString identValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(IDENTVALUE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(IDENTVALUE$2);
            }
            target.set(identValue);
        }
    }
    
    /**
     * Unsets the "IdentValue" element
     */
    public void unsetIdentValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(IDENTVALUE$2, 0);
        }
    }
    
    /**
     * Gets the "IdentdisName" element
     */
    public java.lang.String getIdentdisName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IDENTDISNAME$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IdentdisName" element
     */
    public org.apache.xmlbeans.XmlString xgetIdentdisName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(IDENTDISNAME$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "IdentdisName" element
     */
    public boolean isSetIdentdisName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(IDENTDISNAME$4) != 0;
        }
    }
    
    /**
     * Sets the "IdentdisName" element
     */
    public void setIdentdisName(java.lang.String identdisName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IDENTDISNAME$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(IDENTDISNAME$4);
            }
            target.setStringValue(identdisName);
        }
    }
    
    /**
     * Sets (as xml) the "IdentdisName" element
     */
    public void xsetIdentdisName(org.apache.xmlbeans.XmlString identdisName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(IDENTDISNAME$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(IDENTDISNAME$4);
            }
            target.set(identdisName);
        }
    }
    
    /**
     * Unsets the "IdentdisName" element
     */
    public void unsetIdentdisName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(IDENTDISNAME$4, 0);
        }
    }
}
