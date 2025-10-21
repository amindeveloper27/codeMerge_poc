/*
 * XML Type:  AmtForgivenType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.creditrating.AmtForgivenType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.creditrating.impl;
/**
 * An XML AmtForgivenType(@http://www.cibeg.com/esb/financial/objects/v7.0/creditrating).
 *
 * This is a complex type.
 */
public class AmtForgivenTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.creditrating.AmtForgivenType
{
    private static final long serialVersionUID = 1L;
    
    public AmtForgivenTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AMT$0 = 
        new javax.xml.namespace.QName("", "Amt");
    private static final javax.xml.namespace.QName REASON$2 = 
        new javax.xml.namespace.QName("", "Reason");
    private static final javax.xml.namespace.QName REASONVALUE$4 = 
        new javax.xml.namespace.QName("", "ReasonValue");
    
    
    /**
     * Gets the "Amt" element
     */
    public java.lang.String getAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Amt" element
     */
    public org.apache.xmlbeans.XmlString xgetAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AMT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Amt" element
     */
    public boolean isSetAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AMT$0) != 0;
        }
    }
    
    /**
     * Sets the "Amt" element
     */
    public void setAmt(java.lang.String amt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMT$0);
            }
            target.setStringValue(amt);
        }
    }
    
    /**
     * Sets (as xml) the "Amt" element
     */
    public void xsetAmt(org.apache.xmlbeans.XmlString amt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AMT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(AMT$0);
            }
            target.set(amt);
        }
    }
    
    /**
     * Unsets the "Amt" element
     */
    public void unsetAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AMT$0, 0);
        }
    }
    
    /**
     * Gets the "Reason" element
     */
    public java.lang.String getReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REASON$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Reason" element
     */
    public org.apache.xmlbeans.XmlString xgetReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REASON$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Reason" element
     */
    public boolean isSetReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REASON$2) != 0;
        }
    }
    
    /**
     * Sets the "Reason" element
     */
    public void setReason(java.lang.String reason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REASON$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REASON$2);
            }
            target.setStringValue(reason);
        }
    }
    
    /**
     * Sets (as xml) the "Reason" element
     */
    public void xsetReason(org.apache.xmlbeans.XmlString reason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REASON$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REASON$2);
            }
            target.set(reason);
        }
    }
    
    /**
     * Unsets the "Reason" element
     */
    public void unsetReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REASON$2, 0);
        }
    }
    
    /**
     * Gets the "ReasonValue" element
     */
    public java.lang.String getReasonValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REASONVALUE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReasonValue" element
     */
    public org.apache.xmlbeans.XmlString xgetReasonValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REASONVALUE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "ReasonValue" element
     */
    public boolean isSetReasonValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REASONVALUE$4) != 0;
        }
    }
    
    /**
     * Sets the "ReasonValue" element
     */
    public void setReasonValue(java.lang.String reasonValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REASONVALUE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REASONVALUE$4);
            }
            target.setStringValue(reasonValue);
        }
    }
    
    /**
     * Sets (as xml) the "ReasonValue" element
     */
    public void xsetReasonValue(org.apache.xmlbeans.XmlString reasonValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REASONVALUE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REASONVALUE$4);
            }
            target.set(reasonValue);
        }
    }
    
    /**
     * Unsets the "ReasonValue" element
     */
    public void unsetReasonValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REASONVALUE$4, 0);
        }
    }
}
