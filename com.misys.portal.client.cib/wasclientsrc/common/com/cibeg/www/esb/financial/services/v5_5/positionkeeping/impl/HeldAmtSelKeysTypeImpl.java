/*
 * XML Type:  HeldAmtSelKeysType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtSelKeysType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * An XML HeldAmtSelKeysType(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping).
 *
 * This is a complex type.
 */
public class HeldAmtSelKeysTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtSelKeysType
{
    private static final long serialVersionUID = 1L;
    
    public HeldAmtSelKeysTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTNUM$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/commontypes", "AcctNum");
    private static final javax.xml.namespace.QName ACCTHOLDIDENT$2 = 
        new javax.xml.namespace.QName("", "AcctHoldIdent");
    
    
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$0, 0);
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
    public void xsetAcctNum(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(ACCTNUM$0);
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
     * Gets the "AcctHoldIdent" element
     */
    public java.lang.String getAcctHoldIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTHOLDIDENT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctHoldIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctHoldIdentType xgetAcctHoldIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctHoldIdentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctHoldIdentType)get_store().find_element_user(ACCTHOLDIDENT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctHoldIdent" element
     */
    public boolean isSetAcctHoldIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTHOLDIDENT$2) != 0;
        }
    }
    
    /**
     * Sets the "AcctHoldIdent" element
     */
    public void setAcctHoldIdent(java.lang.String acctHoldIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTHOLDIDENT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTHOLDIDENT$2);
            }
            target.setStringValue(acctHoldIdent);
        }
    }
    
    /**
     * Sets (as xml) the "AcctHoldIdent" element
     */
    public void xsetAcctHoldIdent(com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctHoldIdentType acctHoldIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctHoldIdentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctHoldIdentType)get_store().find_element_user(ACCTHOLDIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctHoldIdentType)get_store().add_element_user(ACCTHOLDIDENT$2);
            }
            target.set(acctHoldIdent);
        }
    }
    
    /**
     * Unsets the "AcctHoldIdent" element
     */
    public void unsetAcctHoldIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTHOLDIDENT$2, 0);
        }
    }
}
