/*
 * XML Type:  holdRefObj
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.HoldRefObj
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * An XML holdRefObj(@http://tempuri.org/).
 *
 * This is a complex type.
 */
public class HoldRefObjImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.HoldRefObj
{
    private static final long serialVersionUID = 1L;
    
    public HoldRefObjImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName HOLDREF$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "HOLD_REF");
    private static final javax.xml.namespace.QName DESCRIPTION$2 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "DESCRIPTION");
    private static final javax.xml.namespace.QName EXPIRYDATE$4 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "EXPIRY_DATE");
    private static final javax.xml.namespace.QName LOCKEDAMOUNT$6 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "LOCKED_AMOUNT");
    
    
    /**
     * Gets the "HOLD_REF" element
     */
    public java.lang.String getHOLDREF()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOLDREF$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "HOLD_REF" element
     */
    public org.apache.xmlbeans.XmlString xgetHOLDREF()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(HOLDREF$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "HOLD_REF" element
     */
    public boolean isSetHOLDREF()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HOLDREF$0) != 0;
        }
    }
    
    /**
     * Sets the "HOLD_REF" element
     */
    public void setHOLDREF(java.lang.String holdref)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOLDREF$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HOLDREF$0);
            }
            target.setStringValue(holdref);
        }
    }
    
    /**
     * Sets (as xml) the "HOLD_REF" element
     */
    public void xsetHOLDREF(org.apache.xmlbeans.XmlString holdref)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(HOLDREF$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(HOLDREF$0);
            }
            target.set(holdref);
        }
    }
    
    /**
     * Unsets the "HOLD_REF" element
     */
    public void unsetHOLDREF()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HOLDREF$0, 0);
        }
    }
    
    /**
     * Gets the "DESCRIPTION" element
     */
    public java.lang.String getDESCRIPTION()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESCRIPTION$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DESCRIPTION" element
     */
    public org.apache.xmlbeans.XmlString xgetDESCRIPTION()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DESCRIPTION$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "DESCRIPTION" element
     */
    public boolean isSetDESCRIPTION()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DESCRIPTION$2) != 0;
        }
    }
    
    /**
     * Sets the "DESCRIPTION" element
     */
    public void setDESCRIPTION(java.lang.String description)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESCRIPTION$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DESCRIPTION$2);
            }
            target.setStringValue(description);
        }
    }
    
    /**
     * Sets (as xml) the "DESCRIPTION" element
     */
    public void xsetDESCRIPTION(org.apache.xmlbeans.XmlString description)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DESCRIPTION$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DESCRIPTION$2);
            }
            target.set(description);
        }
    }
    
    /**
     * Unsets the "DESCRIPTION" element
     */
    public void unsetDESCRIPTION()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DESCRIPTION$2, 0);
        }
    }
    
    /**
     * Gets the "EXPIRY_DATE" element
     */
    public java.lang.String getEXPIRYDATE()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPIRYDATE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "EXPIRY_DATE" element
     */
    public org.apache.xmlbeans.XmlString xgetEXPIRYDATE()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(EXPIRYDATE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "EXPIRY_DATE" element
     */
    public boolean isSetEXPIRYDATE()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EXPIRYDATE$4) != 0;
        }
    }
    
    /**
     * Sets the "EXPIRY_DATE" element
     */
    public void setEXPIRYDATE(java.lang.String expirydate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPIRYDATE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPIRYDATE$4);
            }
            target.setStringValue(expirydate);
        }
    }
    
    /**
     * Sets (as xml) the "EXPIRY_DATE" element
     */
    public void xsetEXPIRYDATE(org.apache.xmlbeans.XmlString expirydate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(EXPIRYDATE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(EXPIRYDATE$4);
            }
            target.set(expirydate);
        }
    }
    
    /**
     * Unsets the "EXPIRY_DATE" element
     */
    public void unsetEXPIRYDATE()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EXPIRYDATE$4, 0);
        }
    }
    
    /**
     * Gets the "LOCKED_AMOUNT" element
     */
    public java.lang.String getLOCKEDAMOUNT()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOCKEDAMOUNT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LOCKED_AMOUNT" element
     */
    public org.apache.xmlbeans.XmlString xgetLOCKEDAMOUNT()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LOCKEDAMOUNT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "LOCKED_AMOUNT" element
     */
    public boolean isSetLOCKEDAMOUNT()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOCKEDAMOUNT$6) != 0;
        }
    }
    
    /**
     * Sets the "LOCKED_AMOUNT" element
     */
    public void setLOCKEDAMOUNT(java.lang.String lockedamount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOCKEDAMOUNT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOCKEDAMOUNT$6);
            }
            target.setStringValue(lockedamount);
        }
    }
    
    /**
     * Sets (as xml) the "LOCKED_AMOUNT" element
     */
    public void xsetLOCKEDAMOUNT(org.apache.xmlbeans.XmlString lockedamount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LOCKEDAMOUNT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LOCKEDAMOUNT$6);
            }
            target.set(lockedamount);
        }
    }
    
    /**
     * Unsets the "LOCKED_AMOUNT" element
     */
    public void unsetLOCKEDAMOUNT()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOCKEDAMOUNT$6, 0);
        }
    }
}
