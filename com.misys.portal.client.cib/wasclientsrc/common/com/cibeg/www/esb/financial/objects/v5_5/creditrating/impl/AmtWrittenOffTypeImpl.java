/*
 * XML Type:  AmtWrittenOffType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.creditrating.AmtWrittenOffType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.creditrating.impl;
/**
 * An XML AmtWrittenOffType(@http://www.cibeg.com/esb/financial/objects/v5.5/creditrating).
 *
 * This is a complex type.
 */
public class AmtWrittenOffTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.creditrating.AmtWrittenOffType
{
    private static final long serialVersionUID = 1L;
    
    public AmtWrittenOffTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AMT$0 = 
        new javax.xml.namespace.QName("", "Amt");
    private static final javax.xml.namespace.QName BUREAUREASON$2 = 
        new javax.xml.namespace.QName("", "BureauReason");
    private static final javax.xml.namespace.QName BUREAUREASONVALUE$4 = 
        new javax.xml.namespace.QName("", "BureauReasonValue");
    
    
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
     * Gets the "BureauReason" element
     */
    public java.lang.String getBureauReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUREAUREASON$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BureauReason" element
     */
    public org.apache.xmlbeans.XmlString xgetBureauReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BUREAUREASON$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "BureauReason" element
     */
    public boolean isSetBureauReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BUREAUREASON$2) != 0;
        }
    }
    
    /**
     * Sets the "BureauReason" element
     */
    public void setBureauReason(java.lang.String bureauReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUREAUREASON$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BUREAUREASON$2);
            }
            target.setStringValue(bureauReason);
        }
    }
    
    /**
     * Sets (as xml) the "BureauReason" element
     */
    public void xsetBureauReason(org.apache.xmlbeans.XmlString bureauReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BUREAUREASON$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BUREAUREASON$2);
            }
            target.set(bureauReason);
        }
    }
    
    /**
     * Unsets the "BureauReason" element
     */
    public void unsetBureauReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BUREAUREASON$2, 0);
        }
    }
    
    /**
     * Gets the "BureauReasonValue" element
     */
    public java.lang.String getBureauReasonValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUREAUREASONVALUE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BureauReasonValue" element
     */
    public org.apache.xmlbeans.XmlString xgetBureauReasonValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BUREAUREASONVALUE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "BureauReasonValue" element
     */
    public boolean isSetBureauReasonValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BUREAUREASONVALUE$4) != 0;
        }
    }
    
    /**
     * Sets the "BureauReasonValue" element
     */
    public void setBureauReasonValue(java.lang.String bureauReasonValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUREAUREASONVALUE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BUREAUREASONVALUE$4);
            }
            target.setStringValue(bureauReasonValue);
        }
    }
    
    /**
     * Sets (as xml) the "BureauReasonValue" element
     */
    public void xsetBureauReasonValue(org.apache.xmlbeans.XmlString bureauReasonValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BUREAUREASONVALUE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BUREAUREASONVALUE$4);
            }
            target.set(bureauReasonValue);
        }
    }
    
    /**
     * Unsets the "BureauReasonValue" element
     */
    public void unsetBureauReasonValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BUREAUREASONVALUE$4, 0);
        }
    }
}
