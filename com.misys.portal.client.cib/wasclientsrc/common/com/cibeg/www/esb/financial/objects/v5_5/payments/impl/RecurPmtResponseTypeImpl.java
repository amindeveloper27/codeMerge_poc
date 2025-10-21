/*
 * XML Type:  RecurPmtResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.payments.RecurPmtResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.payments.impl;
/**
 * An XML RecurPmtResponseType(@http://www.cibeg.com/esb/financial/objects/v5.5/payments).
 *
 * This is a complex type.
 */
public class RecurPmtResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.payments.RecurPmtResponseType
{
    private static final long serialVersionUID = 1L;
    
    public RecurPmtResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RECURPMTID$0 = 
        new javax.xml.namespace.QName("", "RecurPmtId");
    private static final javax.xml.namespace.QName RECURPMTSTATUS$2 = 
        new javax.xml.namespace.QName("", "RecurPmtStatus");
    
    
    /**
     * Gets the "RecurPmtId" element
     */
    public java.lang.String getRecurPmtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURPMTID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RecurPmtId" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C40Type xgetRecurPmtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C40Type)get_store().find_element_user(RECURPMTID$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "RecurPmtId" element
     */
    public void setRecurPmtId(java.lang.String recurPmtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURPMTID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RECURPMTID$0);
            }
            target.setStringValue(recurPmtId);
        }
    }
    
    /**
     * Sets (as xml) the "RecurPmtId" element
     */
    public void xsetRecurPmtId(com.cibeg.www.esb.common.v5_5.simpletypes.C40Type recurPmtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C40Type)get_store().find_element_user(RECURPMTID$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C40Type)get_store().add_element_user(RECURPMTID$0);
            }
            target.set(recurPmtId);
        }
    }
    
    /**
     * Gets the "RecurPmtStatus" element
     */
    public java.lang.String getRecurPmtStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURPMTSTATUS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RecurPmtStatus" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C255Type xgetRecurPmtStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C255Type)get_store().find_element_user(RECURPMTSTATUS$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "RecurPmtStatus" element
     */
    public boolean isSetRecurPmtStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RECURPMTSTATUS$2) != 0;
        }
    }
    
    /**
     * Sets the "RecurPmtStatus" element
     */
    public void setRecurPmtStatus(java.lang.String recurPmtStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURPMTSTATUS$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RECURPMTSTATUS$2);
            }
            target.setStringValue(recurPmtStatus);
        }
    }
    
    /**
     * Sets (as xml) the "RecurPmtStatus" element
     */
    public void xsetRecurPmtStatus(com.cibeg.www.esb.common.v5_5.simpletypes.C255Type recurPmtStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C255Type)get_store().find_element_user(RECURPMTSTATUS$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C255Type)get_store().add_element_user(RECURPMTSTATUS$2);
            }
            target.set(recurPmtStatus);
        }
    }
    
    /**
     * Unsets the "RecurPmtStatus" element
     */
    public void unsetRecurPmtStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RECURPMTSTATUS$2, 0);
        }
    }
}
