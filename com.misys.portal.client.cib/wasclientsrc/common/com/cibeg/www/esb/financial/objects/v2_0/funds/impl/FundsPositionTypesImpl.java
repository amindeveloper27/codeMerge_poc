/*
 * XML Type:  FundsPositionTypes
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/Funds
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.funds.FundsPositionTypes
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.funds.impl;
/**
 * An XML FundsPositionTypes(@http://www.cibeg.com/esb/financial/objects/v2.0/Funds).
 *
 * This is a complex type.
 */
public class FundsPositionTypesImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.funds.FundsPositionTypes
{
    
    public FundsPositionTypesImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FUNDCODE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v2.0/Funds", "FundCode");
    private static final javax.xml.namespace.QName CURCODE$2 = 
        new javax.xml.namespace.QName("", "CurCode");
    private static final javax.xml.namespace.QName NAV$4 = 
        new javax.xml.namespace.QName("", "NAV");
    private static final javax.xml.namespace.QName NUMOFUNITS$6 = 
        new javax.xml.namespace.QName("", "NumOfUnits");
    
    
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
     * Gets the "CurCode" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType getCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType)get_store().find_element_user(CURCODE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CurCode" element
     */
    public void setCurCode(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType curCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType)get_store().find_element_user(CURCODE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType)get_store().add_element_user(CURCODE$2);
            }
            target.set(curCode);
        }
    }
    
    /**
     * Appends and returns a new empty "CurCode" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType addNewCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType)get_store().add_element_user(CURCODE$2);
            return target;
        }
    }
    
    /**
     * Gets the "NAV" element
     */
    public java.math.BigDecimal getNAV()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAV$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "NAV" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type xgetNAV()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type)get_store().find_element_user(NAV$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "NAV" element
     */
    public void setNAV(java.math.BigDecimal nav)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAV$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAV$4);
            }
            target.setBigDecimalValue(nav);
        }
    }
    
    /**
     * Sets (as xml) the "NAV" element
     */
    public void xsetNAV(com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type nav)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type)get_store().find_element_user(NAV$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type)get_store().add_element_user(NAV$4);
            }
            target.set(nav);
        }
    }
    
    /**
     * Gets the "NumOfUnits" element
     */
    public java.lang.String getNumOfUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMOFUNITS$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "NumOfUnits" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC16Type xgetNumOfUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC16Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC16Type)get_store().find_element_user(NUMOFUNITS$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "NumOfUnits" element
     */
    public void setNumOfUnits(java.lang.String numOfUnits)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMOFUNITS$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NUMOFUNITS$6);
            }
            target.setStringValue(numOfUnits);
        }
    }
    
    /**
     * Sets (as xml) the "NumOfUnits" element
     */
    public void xsetNumOfUnits(com.cibeg.www.esb.common.v2_0.simpletypes.NC16Type numOfUnits)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC16Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC16Type)get_store().find_element_user(NUMOFUNITS$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC16Type)get_store().add_element_user(NUMOFUNITS$6);
            }
            target.set(numOfUnits);
        }
    }
}
