/*
 * XML Type:  RetrieveRecurPmtRqType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveRecurPmtRqType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * An XML RetrieveRecurPmtRqType(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment).
 *
 * This is a complex type.
 */
public class RetrieveRecurPmtRqTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveRecurPmtRqType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveRecurPmtRqTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTNUM$0 = 
        new javax.xml.namespace.QName("", "AcctNum");
    private static final javax.xml.namespace.QName STANDINGORDERID$2 = 
        new javax.xml.namespace.QName("", "StandingOrderId");
    
    
    /**
     * Gets the "AcctNum" element
     */
    public java.lang.String getAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctNum" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType xgetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType)get_store().find_element_user(ACCTNUM$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctNum" element
     */
    public boolean isSetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTNUM$0) != 0;
        }
    }
    
    /**
     * Sets the "AcctNum" element
     */
    public void setAcctNum(java.lang.String acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTNUM$0);
            }
            target.setStringValue(acctNum);
        }
    }
    
    /**
     * Sets (as xml) the "AcctNum" element
     */
    public void xsetAcctNum(com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType)get_store().add_element_user(ACCTNUM$0);
            }
            target.set(acctNum);
        }
    }
    
    /**
     * Unsets the "AcctNum" element
     */
    public void unsetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTNUM$0, 0);
        }
    }
    
    /**
     * Gets the "StandingOrderId" element
     */
    public java.lang.String getStandingOrderId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STANDINGORDERID$2, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetStandingOrderId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(STANDINGORDERID$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "StandingOrderId" element
     */
    public boolean isSetStandingOrderId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STANDINGORDERID$2) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STANDINGORDERID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STANDINGORDERID$2);
            }
            target.setStringValue(standingOrderId);
        }
    }
    
    /**
     * Sets (as xml) the "StandingOrderId" element
     */
    public void xsetStandingOrderId(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type standingOrderId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(STANDINGORDERID$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().add_element_user(STANDINGORDERID$2);
            }
            target.set(standingOrderId);
        }
    }
    
    /**
     * Unsets the "StandingOrderId" element
     */
    public void unsetStandingOrderId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STANDINGORDERID$2, 0);
        }
    }
}
