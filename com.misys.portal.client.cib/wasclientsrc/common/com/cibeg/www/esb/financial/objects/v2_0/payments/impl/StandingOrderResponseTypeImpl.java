/*
 * XML Type:  StandingOrderResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.payments.StandingOrderResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.payments.impl;
/**
 * An XML StandingOrderResponseType(@http://www.cibeg.com/esb/financial/objects/v2.0/payments).
 *
 * This is a complex type.
 */
public class StandingOrderResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.payments.StandingOrderResponseType
{
    
    public StandingOrderResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName STANDINGORDERID$0 = 
        new javax.xml.namespace.QName("", "StandingOrderId");
    private static final javax.xml.namespace.QName STANDINGORDERSTATUS$2 = 
        new javax.xml.namespace.QName("", "StandingOrderStatus");
    
    
    /**
     * Gets the "StandingOrderId" element
     */
    public java.lang.String getStandingOrderId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STANDINGORDERID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StandingOrderId" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C40Type xgetStandingOrderId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C40Type)get_store().find_element_user(STANDINGORDERID$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "StandingOrderId" element
     */
    public void setStandingOrderId(java.lang.String standingOrderId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STANDINGORDERID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STANDINGORDERID$0);
            }
            target.setStringValue(standingOrderId);
        }
    }
    
    /**
     * Sets (as xml) the "StandingOrderId" element
     */
    public void xsetStandingOrderId(com.cibeg.www.esb.common.v2_0.simpletypes.C40Type standingOrderId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C40Type)get_store().find_element_user(STANDINGORDERID$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C40Type)get_store().add_element_user(STANDINGORDERID$0);
            }
            target.set(standingOrderId);
        }
    }
    
    /**
     * Gets the "StandingOrderStatus" element
     */
    public java.lang.String getStandingOrderStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STANDINGORDERSTATUS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StandingOrderStatus" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C255Type xgetStandingOrderStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C255Type)get_store().find_element_user(STANDINGORDERSTATUS$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "StandingOrderStatus" element
     */
    public boolean isSetStandingOrderStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STANDINGORDERSTATUS$2) != 0;
        }
    }
    
    /**
     * Sets the "StandingOrderStatus" element
     */
    public void setStandingOrderStatus(java.lang.String standingOrderStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STANDINGORDERSTATUS$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STANDINGORDERSTATUS$2);
            }
            target.setStringValue(standingOrderStatus);
        }
    }
    
    /**
     * Sets (as xml) the "StandingOrderStatus" element
     */
    public void xsetStandingOrderStatus(com.cibeg.www.esb.common.v2_0.simpletypes.C255Type standingOrderStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C255Type)get_store().find_element_user(STANDINGORDERSTATUS$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C255Type)get_store().add_element_user(STANDINGORDERSTATUS$2);
            }
            target.set(standingOrderStatus);
        }
    }
    
    /**
     * Unsets the "StandingOrderStatus" element
     */
    public void unsetStandingOrderStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STANDINGORDERSTATUS$2, 0);
        }
    }
}
