/*
 * XML Type:  FundOrderInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/Funds
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.funds.impl;
/**
 * An XML FundOrderInfoType(@http://www.cibeg.com/esb/financial/objects/v5.5/Funds).
 *
 * This is a complex type.
 */
public class FundOrderInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderInfoType
{
    private static final long serialVersionUID = 1L;
    
    public FundOrderInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYIDENT$0 = 
        new javax.xml.namespace.QName("", "PartyIdent");
    private static final javax.xml.namespace.QName ACCTNUM$2 = 
        new javax.xml.namespace.QName("", "AcctNum");
    private static final javax.xml.namespace.QName ACCTTYPE$4 = 
        new javax.xml.namespace.QName("", "AcctType");
    private static final javax.xml.namespace.QName FUNDCODE$6 = 
        new javax.xml.namespace.QName("", "FundCode");
    private static final javax.xml.namespace.QName FUNDTYPE$8 = 
        new javax.xml.namespace.QName("", "FundType");
    private static final javax.xml.namespace.QName NUMUNITS$10 = 
        new javax.xml.namespace.QName("", "NumUnits");
    private static final javax.xml.namespace.QName NETBAL$12 = 
        new javax.xml.namespace.QName("", "NetBal");
    
    
    /**
     * Gets the "PartyIdent" element
     */
    public java.lang.String getPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.PartyIdentType xgetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.PartyIdentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PartyIdentType)get_store().find_element_user(PARTYIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PartyIdent" element
     */
    public void setPartyIdent(java.lang.String partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYIDENT$0);
            }
            target.setStringValue(partyIdent);
        }
    }
    
    /**
     * Sets (as xml) the "PartyIdent" element
     */
    public void xsetPartyIdent(com.cibeg.www.esb.financial.objects.v5_5.commontypes.PartyIdentType partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.PartyIdentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PartyIdentType)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PartyIdentType)get_store().add_element_user(PARTYIDENT$0);
            }
            target.set(partyIdent);
        }
    }
    
    /**
     * Gets the "AcctNum" element
     */
    public java.lang.String getAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$2, 0);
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
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType xgetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType)get_store().find_element_user(ACCTNUM$2, 0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTNUM$2);
            }
            target.setStringValue(acctNum);
        }
    }
    
    /**
     * Sets (as xml) the "AcctNum" element
     */
    public void xsetAcctNum(com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType)get_store().find_element_user(ACCTNUM$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType)get_store().add_element_user(ACCTNUM$2);
            }
            target.set(acctNum);
        }
    }
    
    /**
     * Gets the "AcctType" element
     */
    public java.lang.String getAcctType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTYPE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctType" element
     */
    public org.apache.xmlbeans.XmlString xgetAcctType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCTTYPE$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AcctType" element
     */
    public void setAcctType(java.lang.String acctType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTTYPE$4);
            }
            target.setStringValue(acctType);
        }
    }
    
    /**
     * Sets (as xml) the "AcctType" element
     */
    public void xsetAcctType(org.apache.xmlbeans.XmlString acctType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCTTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCTTYPE$4);
            }
            target.set(acctType);
        }
    }
    
    /**
     * Gets the "FundCode" element
     */
    public java.lang.String getFundCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNDCODE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FundCode" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetFundCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(FUNDCODE$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "FundCode" element
     */
    public void setFundCode(java.lang.String fundCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNDCODE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FUNDCODE$6);
            }
            target.setStringValue(fundCode);
        }
    }
    
    /**
     * Sets (as xml) the "FundCode" element
     */
    public void xsetFundCode(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type fundCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(FUNDCODE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(FUNDCODE$6);
            }
            target.set(fundCode);
        }
    }
    
    /**
     * Gets the "FundType" element
     */
    public java.lang.String getFundType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNDTYPE$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FundType" element
     */
    public org.apache.xmlbeans.XmlString xgetFundType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FUNDTYPE$8, 0);
            return target;
        }
    }
    
    /**
     * Sets the "FundType" element
     */
    public void setFundType(java.lang.String fundType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNDTYPE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FUNDTYPE$8);
            }
            target.setStringValue(fundType);
        }
    }
    
    /**
     * Sets (as xml) the "FundType" element
     */
    public void xsetFundType(org.apache.xmlbeans.XmlString fundType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FUNDTYPE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FUNDTYPE$8);
            }
            target.set(fundType);
        }
    }
    
    /**
     * Gets the "NumUnits" element
     */
    public java.lang.String getNumUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMUNITS$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "NumUnits" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.N9Type xgetNumUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.N9Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.N9Type)get_store().find_element_user(NUMUNITS$10, 0);
            return target;
        }
    }
    
    /**
     * Sets the "NumUnits" element
     */
    public void setNumUnits(java.lang.String numUnits)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMUNITS$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NUMUNITS$10);
            }
            target.setStringValue(numUnits);
        }
    }
    
    /**
     * Sets (as xml) the "NumUnits" element
     */
    public void xsetNumUnits(com.cibeg.www.esb.common.v5_5.simpletypes.N9Type numUnits)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.N9Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.N9Type)get_store().find_element_user(NUMUNITS$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.N9Type)get_store().add_element_user(NUMUNITS$10);
            }
            target.set(numUnits);
        }
    }
    
    /**
     * Gets the "NetBal" element
     */
    public java.math.BigDecimal getNetBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NETBAL$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "NetBal" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type xgetNetBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().find_element_user(NETBAL$12, 0);
            return target;
        }
    }
    
    /**
     * Sets the "NetBal" element
     */
    public void setNetBal(java.math.BigDecimal netBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NETBAL$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NETBAL$12);
            }
            target.setBigDecimalValue(netBal);
        }
    }
    
    /**
     * Sets (as xml) the "NetBal" element
     */
    public void xsetNetBal(com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type netBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().find_element_user(NETBAL$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().add_element_user(NETBAL$12);
            }
            target.set(netBal);
        }
    }
}
