/*
 * XML Type:  MutualFundDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/Funds
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.funds.impl;
/**
 * An XML MutualFundDetailsType(@http://www.cibeg.com/esb/financial/objects/v2.0/Funds).
 *
 * This is a complex type.
 */
public class MutualFundDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsType
{
    
    public MutualFundDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FUNDCODE$0 = 
        new javax.xml.namespace.QName("", "FundCode");
    private static final javax.xml.namespace.QName FUNDTITLE$2 = 
        new javax.xml.namespace.QName("", "FundTitle");
    private static final javax.xml.namespace.QName FUNDTYPE$4 = 
        new javax.xml.namespace.QName("", "FundType");
    private static final javax.xml.namespace.QName SUBADMINFEE$6 = 
        new javax.xml.namespace.QName("", "SubADMinFee");
    private static final javax.xml.namespace.QName REDADMINFEE$8 = 
        new javax.xml.namespace.QName("", "RedADMinFee");
    private static final javax.xml.namespace.QName MINUNITS$10 = 
        new javax.xml.namespace.QName("", "MinUnits");
    private static final javax.xml.namespace.QName ISBUY$12 = 
        new javax.xml.namespace.QName("", "IsBuy");
    private static final javax.xml.namespace.QName ISSELL$14 = 
        new javax.xml.namespace.QName("", "IsSell");
    private static final javax.xml.namespace.QName BUYVALUEDATE$16 = 
        new javax.xml.namespace.QName("", "BuyValueDate");
    private static final javax.xml.namespace.QName SELLVALUEDATE$18 = 
        new javax.xml.namespace.QName("", "SellValueDate");
    private static final javax.xml.namespace.QName STATUSREC$20 = 
        new javax.xml.namespace.QName("", "StatusRec");
    
    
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetFundCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(FUNDCODE$0, 0);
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
    public void xsetFundCode(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type fundCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(FUNDCODE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().add_element_user(FUNDCODE$0);
            }
            target.set(fundCode);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type xgetFundTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type)get_store().find_element_user(FUNDTITLE$2, 0);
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
    public void xsetFundTitle(com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type fundTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type)get_store().find_element_user(FUNDTITLE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type)get_store().add_element_user(FUNDTITLE$2);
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
     * Gets the "FundType" element
     */
    public java.lang.String getFundType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNDTYPE$4, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FUNDTYPE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "FundType" element
     */
    public boolean isSetFundType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FUNDTYPE$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNDTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FUNDTYPE$4);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FUNDTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FUNDTYPE$4);
            }
            target.set(fundType);
        }
    }
    
    /**
     * Unsets the "FundType" element
     */
    public void unsetFundType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FUNDTYPE$4, 0);
        }
    }
    
    /**
     * Gets the "SubADMinFee" element
     */
    public java.math.BigDecimal getSubADMinFee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBADMINFEE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "SubADMinFee" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.ND165Type xgetSubADMinFee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.ND165Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.ND165Type)get_store().find_element_user(SUBADMINFEE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "SubADMinFee" element
     */
    public boolean isSetSubADMinFee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SUBADMINFEE$6) != 0;
        }
    }
    
    /**
     * Sets the "SubADMinFee" element
     */
    public void setSubADMinFee(java.math.BigDecimal subADMinFee)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBADMINFEE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUBADMINFEE$6);
            }
            target.setBigDecimalValue(subADMinFee);
        }
    }
    
    /**
     * Sets (as xml) the "SubADMinFee" element
     */
    public void xsetSubADMinFee(com.cibeg.www.esb.common.v2_0.simpletypes.ND165Type subADMinFee)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.ND165Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.ND165Type)get_store().find_element_user(SUBADMINFEE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.ND165Type)get_store().add_element_user(SUBADMINFEE$6);
            }
            target.set(subADMinFee);
        }
    }
    
    /**
     * Unsets the "SubADMinFee" element
     */
    public void unsetSubADMinFee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SUBADMINFEE$6, 0);
        }
    }
    
    /**
     * Gets the "RedADMinFee" element
     */
    public java.math.BigDecimal getRedADMinFee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REDADMINFEE$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "RedADMinFee" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.ND165Type xgetRedADMinFee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.ND165Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.ND165Type)get_store().find_element_user(REDADMINFEE$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "RedADMinFee" element
     */
    public boolean isSetRedADMinFee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REDADMINFEE$8) != 0;
        }
    }
    
    /**
     * Sets the "RedADMinFee" element
     */
    public void setRedADMinFee(java.math.BigDecimal redADMinFee)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REDADMINFEE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REDADMINFEE$8);
            }
            target.setBigDecimalValue(redADMinFee);
        }
    }
    
    /**
     * Sets (as xml) the "RedADMinFee" element
     */
    public void xsetRedADMinFee(com.cibeg.www.esb.common.v2_0.simpletypes.ND165Type redADMinFee)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.ND165Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.ND165Type)get_store().find_element_user(REDADMINFEE$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.ND165Type)get_store().add_element_user(REDADMINFEE$8);
            }
            target.set(redADMinFee);
        }
    }
    
    /**
     * Unsets the "RedADMinFee" element
     */
    public void unsetRedADMinFee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REDADMINFEE$8, 0);
        }
    }
    
    /**
     * Gets the "MinUnits" element
     */
    public java.lang.String getMinUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MINUNITS$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MinUnits" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.N9Type xgetMinUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.N9Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.N9Type)get_store().find_element_user(MINUNITS$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "MinUnits" element
     */
    public boolean isSetMinUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MINUNITS$10) != 0;
        }
    }
    
    /**
     * Sets the "MinUnits" element
     */
    public void setMinUnits(java.lang.String minUnits)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MINUNITS$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MINUNITS$10);
            }
            target.setStringValue(minUnits);
        }
    }
    
    /**
     * Sets (as xml) the "MinUnits" element
     */
    public void xsetMinUnits(com.cibeg.www.esb.common.v2_0.simpletypes.N9Type minUnits)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.N9Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.N9Type)get_store().find_element_user(MINUNITS$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.N9Type)get_store().add_element_user(MINUNITS$10);
            }
            target.set(minUnits);
        }
    }
    
    /**
     * Unsets the "MinUnits" element
     */
    public void unsetMinUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MINUNITS$10, 0);
        }
    }
    
    /**
     * Gets the "IsBuy" element
     */
    public boolean getIsBuy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISBUY$12, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "IsBuy" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetIsBuy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ISBUY$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "IsBuy" element
     */
    public boolean isSetIsBuy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISBUY$12) != 0;
        }
    }
    
    /**
     * Sets the "IsBuy" element
     */
    public void setIsBuy(boolean isBuy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISBUY$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISBUY$12);
            }
            target.setBooleanValue(isBuy);
        }
    }
    
    /**
     * Sets (as xml) the "IsBuy" element
     */
    public void xsetIsBuy(org.apache.xmlbeans.XmlBoolean isBuy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ISBUY$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(ISBUY$12);
            }
            target.set(isBuy);
        }
    }
    
    /**
     * Unsets the "IsBuy" element
     */
    public void unsetIsBuy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISBUY$12, 0);
        }
    }
    
    /**
     * Gets the "IsSell" element
     */
    public boolean getIsSell()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSELL$14, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "IsSell" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetIsSell()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ISSELL$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "IsSell" element
     */
    public boolean isSetIsSell()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISSELL$14) != 0;
        }
    }
    
    /**
     * Sets the "IsSell" element
     */
    public void setIsSell(boolean isSell)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSELL$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSELL$14);
            }
            target.setBooleanValue(isSell);
        }
    }
    
    /**
     * Sets (as xml) the "IsSell" element
     */
    public void xsetIsSell(org.apache.xmlbeans.XmlBoolean isSell)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ISSELL$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(ISSELL$14);
            }
            target.set(isSell);
        }
    }
    
    /**
     * Unsets the "IsSell" element
     */
    public void unsetIsSell()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISSELL$14, 0);
        }
    }
    
    /**
     * Gets the "BuyValueDate" element
     */
    public boolean getBuyValueDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUYVALUEDATE$16, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "BuyValueDate" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetBuyValueDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(BUYVALUEDATE$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "BuyValueDate" element
     */
    public boolean isSetBuyValueDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BUYVALUEDATE$16) != 0;
        }
    }
    
    /**
     * Sets the "BuyValueDate" element
     */
    public void setBuyValueDate(boolean buyValueDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUYVALUEDATE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BUYVALUEDATE$16);
            }
            target.setBooleanValue(buyValueDate);
        }
    }
    
    /**
     * Sets (as xml) the "BuyValueDate" element
     */
    public void xsetBuyValueDate(org.apache.xmlbeans.XmlBoolean buyValueDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(BUYVALUEDATE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(BUYVALUEDATE$16);
            }
            target.set(buyValueDate);
        }
    }
    
    /**
     * Unsets the "BuyValueDate" element
     */
    public void unsetBuyValueDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BUYVALUEDATE$16, 0);
        }
    }
    
    /**
     * Gets the "SellValueDate" element
     */
    public boolean getSellValueDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SELLVALUEDATE$18, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "SellValueDate" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetSellValueDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SELLVALUEDATE$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "SellValueDate" element
     */
    public boolean isSetSellValueDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SELLVALUEDATE$18) != 0;
        }
    }
    
    /**
     * Sets the "SellValueDate" element
     */
    public void setSellValueDate(boolean sellValueDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SELLVALUEDATE$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SELLVALUEDATE$18);
            }
            target.setBooleanValue(sellValueDate);
        }
    }
    
    /**
     * Sets (as xml) the "SellValueDate" element
     */
    public void xsetSellValueDate(org.apache.xmlbeans.XmlBoolean sellValueDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SELLVALUEDATE$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(SELLVALUEDATE$18);
            }
            target.set(sellValueDate);
        }
    }
    
    /**
     * Unsets the "SellValueDate" element
     */
    public void unsetSellValueDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SELLVALUEDATE$18, 0);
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
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType)get_store().find_element_user(STATUSREC$20, 0);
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
            return get_store().count_elements(STATUSREC$20) != 0;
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
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType)get_store().find_element_user(STATUSREC$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType)get_store().add_element_user(STATUSREC$20);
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
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType)get_store().add_element_user(STATUSREC$20);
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
            get_store().remove_element(STATUSREC$20, 0);
        }
    }
}
