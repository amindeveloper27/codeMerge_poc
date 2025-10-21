/*
 * XML Type:  ControlsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.payments.ControlsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.payments.impl;
/**
 * An XML ControlsType(@http://www.cibeg.com/esb/financial/objects/v5.5/payments).
 *
 * This is a complex type.
 */
public class ControlsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.payments.ControlsType
{
    private static final long serialVersionUID = 1L;
    
    public ControlsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ISGTS$0 = 
        new javax.xml.namespace.QName("", "IS_GTS");
    private static final javax.xml.namespace.QName AUTHFLAG$2 = 
        new javax.xml.namespace.QName("", "AuthFlag");
    private static final javax.xml.namespace.QName ISOVERDRAFT$4 = 
        new javax.xml.namespace.QName("", "IS_Overdraft");
    private static final javax.xml.namespace.QName PARTIALPAYMENT$6 = 
        new javax.xml.namespace.QName("", "Partial_Payment");
    
    
    /**
     * Gets the "IS_GTS" element
     */
    public java.lang.String getISGTS()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISGTS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IS_GTS" element
     */
    public org.apache.xmlbeans.XmlString xgetISGTS()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ISGTS$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "IS_GTS" element
     */
    public boolean isSetISGTS()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISGTS$0) != 0;
        }
    }
    
    /**
     * Sets the "IS_GTS" element
     */
    public void setISGTS(java.lang.String isgts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISGTS$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISGTS$0);
            }
            target.setStringValue(isgts);
        }
    }
    
    /**
     * Sets (as xml) the "IS_GTS" element
     */
    public void xsetISGTS(org.apache.xmlbeans.XmlString isgts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ISGTS$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ISGTS$0);
            }
            target.set(isgts);
        }
    }
    
    /**
     * Unsets the "IS_GTS" element
     */
    public void unsetISGTS()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISGTS$0, 0);
        }
    }
    
    /**
     * Gets the "AuthFlag" element
     */
    public java.lang.String getAuthFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHFLAG$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AuthFlag" element
     */
    public org.apache.xmlbeans.XmlString xgetAuthFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AUTHFLAG$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "AuthFlag" element
     */
    public boolean isSetAuthFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AUTHFLAG$2) != 0;
        }
    }
    
    /**
     * Sets the "AuthFlag" element
     */
    public void setAuthFlag(java.lang.String authFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHFLAG$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AUTHFLAG$2);
            }
            target.setStringValue(authFlag);
        }
    }
    
    /**
     * Sets (as xml) the "AuthFlag" element
     */
    public void xsetAuthFlag(org.apache.xmlbeans.XmlString authFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AUTHFLAG$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(AUTHFLAG$2);
            }
            target.set(authFlag);
        }
    }
    
    /**
     * Unsets the "AuthFlag" element
     */
    public void unsetAuthFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AUTHFLAG$2, 0);
        }
    }
    
    /**
     * Gets the "IS_Overdraft" element
     */
    public java.lang.String getISOverdraft()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISOVERDRAFT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IS_Overdraft" element
     */
    public org.apache.xmlbeans.XmlString xgetISOverdraft()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ISOVERDRAFT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "IS_Overdraft" element
     */
    public boolean isSetISOverdraft()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISOVERDRAFT$4) != 0;
        }
    }
    
    /**
     * Sets the "IS_Overdraft" element
     */
    public void setISOverdraft(java.lang.String isOverdraft)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISOVERDRAFT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISOVERDRAFT$4);
            }
            target.setStringValue(isOverdraft);
        }
    }
    
    /**
     * Sets (as xml) the "IS_Overdraft" element
     */
    public void xsetISOverdraft(org.apache.xmlbeans.XmlString isOverdraft)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ISOVERDRAFT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ISOVERDRAFT$4);
            }
            target.set(isOverdraft);
        }
    }
    
    /**
     * Unsets the "IS_Overdraft" element
     */
    public void unsetISOverdraft()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISOVERDRAFT$4, 0);
        }
    }
    
    /**
     * Gets the "Partial_Payment" element
     */
    public java.lang.String getPartialPayment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTIALPAYMENT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Partial_Payment" element
     */
    public org.apache.xmlbeans.XmlString xgetPartialPayment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTIALPAYMENT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "Partial_Payment" element
     */
    public boolean isSetPartialPayment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTIALPAYMENT$6) != 0;
        }
    }
    
    /**
     * Sets the "Partial_Payment" element
     */
    public void setPartialPayment(java.lang.String partialPayment)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTIALPAYMENT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTIALPAYMENT$6);
            }
            target.setStringValue(partialPayment);
        }
    }
    
    /**
     * Sets (as xml) the "Partial_Payment" element
     */
    public void xsetPartialPayment(org.apache.xmlbeans.XmlString partialPayment)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTIALPAYMENT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PARTIALPAYMENT$6);
            }
            target.set(partialPayment);
        }
    }
    
    /**
     * Unsets the "Partial_Payment" element
     */
    public void unsetPartialPayment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTIALPAYMENT$6, 0);
        }
    }
}
