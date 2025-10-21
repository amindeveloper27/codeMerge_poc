/*
 * XML Type:  CustomerFacilitySummaryType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.creditrating.CustomerFacilitySummaryType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.creditrating.impl;
/**
 * An XML CustomerFacilitySummaryType(@http://www.cibeg.com/esb/financial/objects/v6.0/creditrating).
 *
 * This is a complex type.
 */
public class CustomerFacilitySummaryTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.creditrating.CustomerFacilitySummaryType
{
    private static final long serialVersionUID = 1L;
    
    public CustomerFacilitySummaryTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName GUARTYPEDESC$0 = 
        new javax.xml.namespace.QName("", "GuarTypeDesc");
    private static final javax.xml.namespace.QName GUARTYPE$2 = 
        new javax.xml.namespace.QName("", "GuarType");
    private static final javax.xml.namespace.QName NUMOFBANKS$4 = 
        new javax.xml.namespace.QName("", "NumOfBanks");
    private static final javax.xml.namespace.QName CURRENCY$6 = 
        new javax.xml.namespace.QName("", "Currency");
    private static final javax.xml.namespace.QName CURRENCYVALUE$8 = 
        new javax.xml.namespace.QName("", "CurrencyValue");
    private static final javax.xml.namespace.QName REPOTEDDT$10 = 
        new javax.xml.namespace.QName("", "RepotedDt");
    private static final javax.xml.namespace.QName LATESTMONTH$12 = 
        new javax.xml.namespace.QName("", "LatestMonth");
    private static final javax.xml.namespace.QName ACCEPTEDAMT$14 = 
        new javax.xml.namespace.QName("", "AcceptedAmt");
    private static final javax.xml.namespace.QName USEDAMT$16 = 
        new javax.xml.namespace.QName("", "UsedAmt");
    
    
    /**
     * Gets the "GuarTypeDesc" element
     */
    public java.lang.String getGuarTypeDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GUARTYPEDESC$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "GuarTypeDesc" element
     */
    public org.apache.xmlbeans.XmlString xgetGuarTypeDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GUARTYPEDESC$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "GuarTypeDesc" element
     */
    public boolean isSetGuarTypeDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GUARTYPEDESC$0) != 0;
        }
    }
    
    /**
     * Sets the "GuarTypeDesc" element
     */
    public void setGuarTypeDesc(java.lang.String guarTypeDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GUARTYPEDESC$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GUARTYPEDESC$0);
            }
            target.setStringValue(guarTypeDesc);
        }
    }
    
    /**
     * Sets (as xml) the "GuarTypeDesc" element
     */
    public void xsetGuarTypeDesc(org.apache.xmlbeans.XmlString guarTypeDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GUARTYPEDESC$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(GUARTYPEDESC$0);
            }
            target.set(guarTypeDesc);
        }
    }
    
    /**
     * Unsets the "GuarTypeDesc" element
     */
    public void unsetGuarTypeDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GUARTYPEDESC$0, 0);
        }
    }
    
    /**
     * Gets the "GuarType" element
     */
    public java.lang.String getGuarType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GUARTYPE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "GuarType" element
     */
    public org.apache.xmlbeans.XmlString xgetGuarType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GUARTYPE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "GuarType" element
     */
    public boolean isSetGuarType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GUARTYPE$2) != 0;
        }
    }
    
    /**
     * Sets the "GuarType" element
     */
    public void setGuarType(java.lang.String guarType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GUARTYPE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GUARTYPE$2);
            }
            target.setStringValue(guarType);
        }
    }
    
    /**
     * Sets (as xml) the "GuarType" element
     */
    public void xsetGuarType(org.apache.xmlbeans.XmlString guarType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GUARTYPE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(GUARTYPE$2);
            }
            target.set(guarType);
        }
    }
    
    /**
     * Unsets the "GuarType" element
     */
    public void unsetGuarType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GUARTYPE$2, 0);
        }
    }
    
    /**
     * Gets the "NumOfBanks" element
     */
    public java.lang.String getNumOfBanks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMOFBANKS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "NumOfBanks" element
     */
    public org.apache.xmlbeans.XmlString xgetNumOfBanks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NUMOFBANKS$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "NumOfBanks" element
     */
    public boolean isSetNumOfBanks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NUMOFBANKS$4) != 0;
        }
    }
    
    /**
     * Sets the "NumOfBanks" element
     */
    public void setNumOfBanks(java.lang.String numOfBanks)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMOFBANKS$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NUMOFBANKS$4);
            }
            target.setStringValue(numOfBanks);
        }
    }
    
    /**
     * Sets (as xml) the "NumOfBanks" element
     */
    public void xsetNumOfBanks(org.apache.xmlbeans.XmlString numOfBanks)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NUMOFBANKS$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(NUMOFBANKS$4);
            }
            target.set(numOfBanks);
        }
    }
    
    /**
     * Unsets the "NumOfBanks" element
     */
    public void unsetNumOfBanks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NUMOFBANKS$4, 0);
        }
    }
    
    /**
     * Gets the "Currency" element
     */
    public java.lang.String getCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCY$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Currency" element
     */
    public org.apache.xmlbeans.XmlString xgetCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CURRENCY$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "Currency" element
     */
    public boolean isSetCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURRENCY$6) != 0;
        }
    }
    
    /**
     * Sets the "Currency" element
     */
    public void setCurrency(java.lang.String currency)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCY$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURRENCY$6);
            }
            target.setStringValue(currency);
        }
    }
    
    /**
     * Sets (as xml) the "Currency" element
     */
    public void xsetCurrency(org.apache.xmlbeans.XmlString currency)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CURRENCY$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CURRENCY$6);
            }
            target.set(currency);
        }
    }
    
    /**
     * Unsets the "Currency" element
     */
    public void unsetCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURRENCY$6, 0);
        }
    }
    
    /**
     * Gets the "CurrencyValue" element
     */
    public java.lang.String getCurrencyValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCYVALUE$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CurrencyValue" element
     */
    public org.apache.xmlbeans.XmlString xgetCurrencyValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CURRENCYVALUE$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "CurrencyValue" element
     */
    public boolean isSetCurrencyValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURRENCYVALUE$8) != 0;
        }
    }
    
    /**
     * Sets the "CurrencyValue" element
     */
    public void setCurrencyValue(java.lang.String currencyValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCYVALUE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURRENCYVALUE$8);
            }
            target.setStringValue(currencyValue);
        }
    }
    
    /**
     * Sets (as xml) the "CurrencyValue" element
     */
    public void xsetCurrencyValue(org.apache.xmlbeans.XmlString currencyValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CURRENCYVALUE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CURRENCYVALUE$8);
            }
            target.set(currencyValue);
        }
    }
    
    /**
     * Unsets the "CurrencyValue" element
     */
    public void unsetCurrencyValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURRENCYVALUE$8, 0);
        }
    }
    
    /**
     * Gets the "RepotedDt" element
     */
    public java.lang.String getRepotedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPOTEDDT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RepotedDt" element
     */
    public org.apache.xmlbeans.XmlString xgetRepotedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REPOTEDDT$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "RepotedDt" element
     */
    public boolean isSetRepotedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REPOTEDDT$10) != 0;
        }
    }
    
    /**
     * Sets the "RepotedDt" element
     */
    public void setRepotedDt(java.lang.String repotedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPOTEDDT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REPOTEDDT$10);
            }
            target.setStringValue(repotedDt);
        }
    }
    
    /**
     * Sets (as xml) the "RepotedDt" element
     */
    public void xsetRepotedDt(org.apache.xmlbeans.XmlString repotedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REPOTEDDT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REPOTEDDT$10);
            }
            target.set(repotedDt);
        }
    }
    
    /**
     * Unsets the "RepotedDt" element
     */
    public void unsetRepotedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REPOTEDDT$10, 0);
        }
    }
    
    /**
     * Gets the "LatestMonth" element
     */
    public java.lang.String getLatestMonth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LATESTMONTH$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LatestMonth" element
     */
    public org.apache.xmlbeans.XmlString xgetLatestMonth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LATESTMONTH$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "LatestMonth" element
     */
    public boolean isSetLatestMonth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LATESTMONTH$12) != 0;
        }
    }
    
    /**
     * Sets the "LatestMonth" element
     */
    public void setLatestMonth(java.lang.String latestMonth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LATESTMONTH$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LATESTMONTH$12);
            }
            target.setStringValue(latestMonth);
        }
    }
    
    /**
     * Sets (as xml) the "LatestMonth" element
     */
    public void xsetLatestMonth(org.apache.xmlbeans.XmlString latestMonth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LATESTMONTH$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LATESTMONTH$12);
            }
            target.set(latestMonth);
        }
    }
    
    /**
     * Unsets the "LatestMonth" element
     */
    public void unsetLatestMonth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LATESTMONTH$12, 0);
        }
    }
    
    /**
     * Gets the "AcceptedAmt" element
     */
    public java.lang.String getAcceptedAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCEPTEDAMT$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcceptedAmt" element
     */
    public org.apache.xmlbeans.XmlString xgetAcceptedAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCEPTEDAMT$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcceptedAmt" element
     */
    public boolean isSetAcceptedAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCEPTEDAMT$14) != 0;
        }
    }
    
    /**
     * Sets the "AcceptedAmt" element
     */
    public void setAcceptedAmt(java.lang.String acceptedAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCEPTEDAMT$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCEPTEDAMT$14);
            }
            target.setStringValue(acceptedAmt);
        }
    }
    
    /**
     * Sets (as xml) the "AcceptedAmt" element
     */
    public void xsetAcceptedAmt(org.apache.xmlbeans.XmlString acceptedAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCEPTEDAMT$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCEPTEDAMT$14);
            }
            target.set(acceptedAmt);
        }
    }
    
    /**
     * Unsets the "AcceptedAmt" element
     */
    public void unsetAcceptedAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCEPTEDAMT$14, 0);
        }
    }
    
    /**
     * Gets the "UsedAmt" element
     */
    public java.lang.String getUsedAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(USEDAMT$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "UsedAmt" element
     */
    public org.apache.xmlbeans.XmlString xgetUsedAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(USEDAMT$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "UsedAmt" element
     */
    public boolean isSetUsedAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(USEDAMT$16) != 0;
        }
    }
    
    /**
     * Sets the "UsedAmt" element
     */
    public void setUsedAmt(java.lang.String usedAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(USEDAMT$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(USEDAMT$16);
            }
            target.setStringValue(usedAmt);
        }
    }
    
    /**
     * Sets (as xml) the "UsedAmt" element
     */
    public void xsetUsedAmt(org.apache.xmlbeans.XmlString usedAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(USEDAMT$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(USEDAMT$16);
            }
            target.set(usedAmt);
        }
    }
    
    /**
     * Unsets the "UsedAmt" element
     */
    public void unsetUsedAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(USEDAMT$16, 0);
        }
    }
}
