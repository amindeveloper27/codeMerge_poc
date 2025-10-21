/*
 * XML Type:  CardSettlementRs
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.cards.CardSettlementRs
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.cards.impl;
/**
 * An XML CardSettlementRs(@http://www.cibeg.com/esb/financial/objects/v2.0/cards).
 *
 * This is a complex type.
 */
public class CardSettlementRsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.cards.CardSettlementRs
{
    
    public CardSettlementRsImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SETTLEMENTIDENT$0 = 
        new javax.xml.namespace.QName("", "SettlementIdent");
    private static final javax.xml.namespace.QName SETTLEMENTDTTM$2 = 
        new javax.xml.namespace.QName("", "SettlementDtTm");
    private static final javax.xml.namespace.QName EQUIVAMT$4 = 
        new javax.xml.namespace.QName("", "EquivAmt");
    private static final javax.xml.namespace.QName SPOTRATE$6 = 
        new javax.xml.namespace.QName("", "SpotRate");
    private static final javax.xml.namespace.QName STATUSREC$8 = 
        new javax.xml.namespace.QName("", "StatusRec");
    
    
    /**
     * Gets the "SettlementIdent" element
     */
    public java.lang.String getSettlementIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTLEMENTIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SettlementIdent" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetSettlementIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(SETTLEMENTIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SettlementIdent" element
     */
    public void setSettlementIdent(java.lang.String settlementIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTLEMENTIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SETTLEMENTIDENT$0);
            }
            target.setStringValue(settlementIdent);
        }
    }
    
    /**
     * Sets (as xml) the "SettlementIdent" element
     */
    public void xsetSettlementIdent(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type settlementIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(SETTLEMENTIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().add_element_user(SETTLEMENTIDENT$0);
            }
            target.set(settlementIdent);
        }
    }
    
    /**
     * Gets the "SettlementDtTm" element
     */
    public java.util.Calendar getSettlementDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTLEMENTDTTM$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "SettlementDtTm" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType xgetSettlementDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType)get_store().find_element_user(SETTLEMENTDTTM$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "SettlementDtTm" element
     */
    public boolean isSetSettlementDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SETTLEMENTDTTM$2) != 0;
        }
    }
    
    /**
     * Sets the "SettlementDtTm" element
     */
    public void setSettlementDtTm(java.util.Calendar settlementDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTLEMENTDTTM$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SETTLEMENTDTTM$2);
            }
            target.setCalendarValue(settlementDtTm);
        }
    }
    
    /**
     * Sets (as xml) the "SettlementDtTm" element
     */
    public void xsetSettlementDtTm(com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType settlementDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType)get_store().find_element_user(SETTLEMENTDTTM$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType)get_store().add_element_user(SETTLEMENTDTTM$2);
            }
            target.set(settlementDtTm);
        }
    }
    
    /**
     * Unsets the "SettlementDtTm" element
     */
    public void unsetSettlementDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SETTLEMENTDTTM$2, 0);
        }
    }
    
    /**
     * Gets the "EquivAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType getEquivAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(EQUIVAMT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "EquivAmt" element
     */
    public boolean isSetEquivAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EQUIVAMT$4) != 0;
        }
    }
    
    /**
     * Sets the "EquivAmt" element
     */
    public void setEquivAmt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType equivAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(EQUIVAMT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(EQUIVAMT$4);
            }
            target.set(equivAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "EquivAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType addNewEquivAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(EQUIVAMT$4);
            return target;
        }
    }
    
    /**
     * Unsets the "EquivAmt" element
     */
    public void unsetEquivAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EQUIVAMT$4, 0);
        }
    }
    
    /**
     * Gets the "SpotRate" element
     */
    public java.math.BigDecimal getSpotRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SPOTRATE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "SpotRate" element
     */
    public org.apache.xmlbeans.XmlDecimal xgetSpotRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(SPOTRATE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "SpotRate" element
     */
    public boolean isSetSpotRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SPOTRATE$6) != 0;
        }
    }
    
    /**
     * Sets the "SpotRate" element
     */
    public void setSpotRate(java.math.BigDecimal spotRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SPOTRATE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SPOTRATE$6);
            }
            target.setBigDecimalValue(spotRate);
        }
    }
    
    /**
     * Sets (as xml) the "SpotRate" element
     */
    public void xsetSpotRate(org.apache.xmlbeans.XmlDecimal spotRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(SPOTRATE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(SPOTRATE$6);
            }
            target.set(spotRate);
        }
    }
    
    /**
     * Unsets the "SpotRate" element
     */
    public void unsetSpotRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SPOTRATE$6, 0);
        }
    }
    
    /**
     * Gets the "StatusRec" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType getStatusRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType)get_store().find_element_user(STATUSREC$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "StatusRec" element
     */
    public boolean isSetStatusRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATUSREC$8) != 0;
        }
    }
    
    /**
     * Sets the "StatusRec" element
     */
    public void setStatusRec(com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType statusRec)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType)get_store().find_element_user(STATUSREC$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType)get_store().add_element_user(STATUSREC$8);
            }
            target.set(statusRec);
        }
    }
    
    /**
     * Appends and returns a new empty "StatusRec" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType addNewStatusRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType)get_store().add_element_user(STATUSREC$8);
            return target;
        }
    }
    
    /**
     * Unsets the "StatusRec" element
     */
    public void unsetStatusRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATUSREC$8, 0);
        }
    }
}
