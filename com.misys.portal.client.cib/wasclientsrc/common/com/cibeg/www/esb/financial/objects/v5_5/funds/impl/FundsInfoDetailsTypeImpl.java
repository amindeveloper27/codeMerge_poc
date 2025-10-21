/*
 * XML Type:  FundsInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/Funds
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.funds.impl;
/**
 * An XML FundsInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v5.5/Funds).
 *
 * This is a complex type.
 */
public class FundsInfoDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType
{
    private static final long serialVersionUID = 1L;
    
    public FundsInfoDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FUNDCODE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/Funds", "FundCode");
    private static final javax.xml.namespace.QName FUNDTITLE$2 = 
        new javax.xml.namespace.QName("", "FundTitle");
    private static final javax.xml.namespace.QName CURRCODE$4 = 
        new javax.xml.namespace.QName("", "CurrCode");
    private static final javax.xml.namespace.QName NUMUNITS$6 = 
        new javax.xml.namespace.QName("", "NumUnits");
    private static final javax.xml.namespace.QName NAV$8 = 
        new javax.xml.namespace.QName("", "Nav");
    private static final javax.xml.namespace.QName CURRENTBAL$10 = 
        new javax.xml.namespace.QName("", "CurrentBal");
    private static final javax.xml.namespace.QName HOLDUNITS$12 = 
        new javax.xml.namespace.QName("", "HoldUnits");
    private static final javax.xml.namespace.QName HOLDAMT$14 = 
        new javax.xml.namespace.QName("", "HoldAmt");
    private static final javax.xml.namespace.QName NETBAL$16 = 
        new javax.xml.namespace.QName("", "NetBal");
    private static final javax.xml.namespace.QName AVAILUNITS$18 = 
        new javax.xml.namespace.QName("", "AvailUnits");
    private static final javax.xml.namespace.QName HOLDEXPDT$20 = 
        new javax.xml.namespace.QName("", "HoldExpDt");
    private static final javax.xml.namespace.QName FUNDFEES$22 = 
        new javax.xml.namespace.QName("", "FundFees");
    private static final javax.xml.namespace.QName FUNDSLIST$24 = 
        new javax.xml.namespace.QName("", "FundsList");
    
    
    /**
     * Gets the "FundCode" element
     */
    public java.lang.String getFundCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNDCODE$0, 0);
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
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(FUNDCODE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "FundCode" element
     */
    public boolean isSetFundCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FUNDCODE$0) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNDCODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FUNDCODE$0);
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
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(FUNDCODE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(FUNDCODE$0);
            }
            target.set(fundCode);
        }
    }
    
    /**
     * Unsets the "FundCode" element
     */
    public void unsetFundCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FUNDCODE$0, 0);
        }
    }
    
    /**
     * Gets the "FundTitle" element
     */
    public java.lang.String getFundTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNDTITLE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FundTitle" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type xgetFundTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type)get_store().find_element_user(FUNDTITLE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "FundTitle" element
     */
    public boolean isSetFundTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FUNDTITLE$2) != 0;
        }
    }
    
    /**
     * Sets the "FundTitle" element
     */
    public void setFundTitle(java.lang.String fundTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNDTITLE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FUNDTITLE$2);
            }
            target.setStringValue(fundTitle);
        }
    }
    
    /**
     * Sets (as xml) the "FundTitle" element
     */
    public void xsetFundTitle(com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type fundTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type)get_store().find_element_user(FUNDTITLE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type)get_store().add_element_user(FUNDTITLE$2);
            }
            target.set(fundTitle);
        }
    }
    
    /**
     * Unsets the "FundTitle" element
     */
    public void unsetFundTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FUNDTITLE$2, 0);
        }
    }
    
    /**
     * Gets the "CurrCode" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType getCurrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType)get_store().find_element_user(CURRCODE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CurrCode" element
     */
    public boolean isSetCurrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURRCODE$4) != 0;
        }
    }
    
    /**
     * Sets the "CurrCode" element
     */
    public void setCurrCode(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType currCode)
    {
        generatedSetterHelperImpl(currCode, CURRCODE$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurrCode" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType addNewCurrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType)get_store().add_element_user(CURRCODE$4);
            return target;
        }
    }
    
    /**
     * Unsets the "CurrCode" element
     */
    public void unsetCurrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURRCODE$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMUNITS$6, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type xgetNumUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type)get_store().find_element_user(NUMUNITS$6, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMUNITS$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NUMUNITS$6);
            }
            target.setStringValue(numUnits);
        }
    }
    
    /**
     * Sets (as xml) the "NumUnits" element
     */
    public void xsetNumUnits(com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type numUnits)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type)get_store().find_element_user(NUMUNITS$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type)get_store().add_element_user(NUMUNITS$6);
            }
            target.set(numUnits);
        }
    }
    
    /**
     * Gets the "Nav" element
     */
    public java.math.BigDecimal getNav()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAV$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "Nav" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type xgetNav()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().find_element_user(NAV$8, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Nav" element
     */
    public void setNav(java.math.BigDecimal nav)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAV$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAV$8);
            }
            target.setBigDecimalValue(nav);
        }
    }
    
    /**
     * Sets (as xml) the "Nav" element
     */
    public void xsetNav(com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type nav)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().find_element_user(NAV$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().add_element_user(NAV$8);
            }
            target.set(nav);
        }
    }
    
    /**
     * Gets the "CurrentBal" element
     */
    public java.math.BigDecimal getCurrentBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENTBAL$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "CurrentBal" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type xgetCurrentBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().find_element_user(CURRENTBAL$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "CurrentBal" element
     */
    public boolean isSetCurrentBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURRENTBAL$10) != 0;
        }
    }
    
    /**
     * Sets the "CurrentBal" element
     */
    public void setCurrentBal(java.math.BigDecimal currentBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENTBAL$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURRENTBAL$10);
            }
            target.setBigDecimalValue(currentBal);
        }
    }
    
    /**
     * Sets (as xml) the "CurrentBal" element
     */
    public void xsetCurrentBal(com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type currentBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().find_element_user(CURRENTBAL$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().add_element_user(CURRENTBAL$10);
            }
            target.set(currentBal);
        }
    }
    
    /**
     * Unsets the "CurrentBal" element
     */
    public void unsetCurrentBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURRENTBAL$10, 0);
        }
    }
    
    /**
     * Gets the "HoldUnits" element
     */
    public java.lang.String getHoldUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOLDUNITS$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "HoldUnits" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type xgetHoldUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type)get_store().find_element_user(HOLDUNITS$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "HoldUnits" element
     */
    public boolean isSetHoldUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HOLDUNITS$12) != 0;
        }
    }
    
    /**
     * Sets the "HoldUnits" element
     */
    public void setHoldUnits(java.lang.String holdUnits)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOLDUNITS$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HOLDUNITS$12);
            }
            target.setStringValue(holdUnits);
        }
    }
    
    /**
     * Sets (as xml) the "HoldUnits" element
     */
    public void xsetHoldUnits(com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type holdUnits)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type)get_store().find_element_user(HOLDUNITS$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type)get_store().add_element_user(HOLDUNITS$12);
            }
            target.set(holdUnits);
        }
    }
    
    /**
     * Unsets the "HoldUnits" element
     */
    public void unsetHoldUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HOLDUNITS$12, 0);
        }
    }
    
    /**
     * Gets the "HoldAmt" element
     */
    public java.math.BigDecimal getHoldAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOLDAMT$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "HoldAmt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type xgetHoldAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().find_element_user(HOLDAMT$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "HoldAmt" element
     */
    public boolean isSetHoldAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HOLDAMT$14) != 0;
        }
    }
    
    /**
     * Sets the "HoldAmt" element
     */
    public void setHoldAmt(java.math.BigDecimal holdAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOLDAMT$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HOLDAMT$14);
            }
            target.setBigDecimalValue(holdAmt);
        }
    }
    
    /**
     * Sets (as xml) the "HoldAmt" element
     */
    public void xsetHoldAmt(com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type holdAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().find_element_user(HOLDAMT$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().add_element_user(HOLDAMT$14);
            }
            target.set(holdAmt);
        }
    }
    
    /**
     * Unsets the "HoldAmt" element
     */
    public void unsetHoldAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HOLDAMT$14, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NETBAL$16, 0);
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
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().find_element_user(NETBAL$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "NetBal" element
     */
    public boolean isSetNetBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NETBAL$16) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NETBAL$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NETBAL$16);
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
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().find_element_user(NETBAL$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().add_element_user(NETBAL$16);
            }
            target.set(netBal);
        }
    }
    
    /**
     * Unsets the "NetBal" element
     */
    public void unsetNetBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NETBAL$16, 0);
        }
    }
    
    /**
     * Gets the "AvailUnits" element
     */
    public java.lang.String getAvailUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AVAILUNITS$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AvailUnits" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type xgetAvailUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type)get_store().find_element_user(AVAILUNITS$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "AvailUnits" element
     */
    public boolean isSetAvailUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AVAILUNITS$18) != 0;
        }
    }
    
    /**
     * Sets the "AvailUnits" element
     */
    public void setAvailUnits(java.lang.String availUnits)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AVAILUNITS$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AVAILUNITS$18);
            }
            target.setStringValue(availUnits);
        }
    }
    
    /**
     * Sets (as xml) the "AvailUnits" element
     */
    public void xsetAvailUnits(com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type availUnits)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type)get_store().find_element_user(AVAILUNITS$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type)get_store().add_element_user(AVAILUNITS$18);
            }
            target.set(availUnits);
        }
    }
    
    /**
     * Unsets the "AvailUnits" element
     */
    public void unsetAvailUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AVAILUNITS$18, 0);
        }
    }
    
    /**
     * Gets the "HoldExpDt" element
     */
    public java.util.Calendar getHoldExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOLDEXPDT$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "HoldExpDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetHoldExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(HOLDEXPDT$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "HoldExpDt" element
     */
    public boolean isSetHoldExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HOLDEXPDT$20) != 0;
        }
    }
    
    /**
     * Sets the "HoldExpDt" element
     */
    public void setHoldExpDt(java.util.Calendar holdExpDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOLDEXPDT$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HOLDEXPDT$20);
            }
            target.setCalendarValue(holdExpDt);
        }
    }
    
    /**
     * Sets (as xml) the "HoldExpDt" element
     */
    public void xsetHoldExpDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType holdExpDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(HOLDEXPDT$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(HOLDEXPDT$20);
            }
            target.set(holdExpDt);
        }
    }
    
    /**
     * Unsets the "HoldExpDt" element
     */
    public void unsetHoldExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HOLDEXPDT$20, 0);
        }
    }
    
    /**
     * Gets the "FundFees" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.FeeType getFundFees()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.FeeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.FeeType)get_store().find_element_user(FUNDFEES$22, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "FundFees" element
     */
    public boolean isSetFundFees()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FUNDFEES$22) != 0;
        }
    }
    
    /**
     * Sets the "FundFees" element
     */
    public void setFundFees(com.cibeg.www.esb.financial.objects.v5_5.commontypes.FeeType fundFees)
    {
        generatedSetterHelperImpl(fundFees, FUNDFEES$22, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "FundFees" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.FeeType addNewFundFees()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.FeeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.FeeType)get_store().add_element_user(FUNDFEES$22);
            return target;
        }
    }
    
    /**
     * Unsets the "FundFees" element
     */
    public void unsetFundFees()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FUNDFEES$22, 0);
        }
    }
    
    /**
     * Gets array of all "FundsList" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType[] getFundsListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(FUNDSLIST$24, targetList);
            com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType[] result = new com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "FundsList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType getFundsListArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType)get_store().find_element_user(FUNDSLIST$24, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "FundsList" element
     */
    public int sizeOfFundsListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FUNDSLIST$24);
        }
    }
    
    /**
     * Sets array of all "FundsList" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setFundsListArray(com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType[] fundsListArray)
    {
        check_orphaned();
        arraySetterHelper(fundsListArray, FUNDSLIST$24);
    }
    
    /**
     * Sets ith "FundsList" element
     */
    public void setFundsListArray(int i, com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType fundsList)
    {
        generatedSetterHelperImpl(fundsList, FUNDSLIST$24, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "FundsList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType insertNewFundsList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType)get_store().insert_element_user(FUNDSLIST$24, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "FundsList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType addNewFundsList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType)get_store().add_element_user(FUNDSLIST$24);
            return target;
        }
    }
    
    /**
     * Removes the ith "FundsList" element
     */
    public void removeFundsList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FUNDSLIST$24, i);
        }
    }
}
