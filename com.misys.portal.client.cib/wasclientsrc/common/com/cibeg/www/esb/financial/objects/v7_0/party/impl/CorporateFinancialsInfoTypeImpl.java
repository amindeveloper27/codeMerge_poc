/*
 * XML Type:  CorporateFinancialsInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party.impl;
/**
 * An XML CorporateFinancialsInfoType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public class CorporateFinancialsInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType
{
    private static final long serialVersionUID = 1L;
    
    public CorporateFinancialsInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TOTALASSETS$0 = 
        new javax.xml.namespace.QName("", "TotalAssets");
    private static final javax.xml.namespace.QName SALESVOLUME$2 = 
        new javax.xml.namespace.QName("", "SalesVolume");
    private static final javax.xml.namespace.QName BALANCESHEETDATE$4 = 
        new javax.xml.namespace.QName("", "BalanceSheetDate");
    private static final javax.xml.namespace.QName PAIDCAPITAL$6 = 
        new javax.xml.namespace.QName("", "PaidCapital");
    private static final javax.xml.namespace.QName TOTALPAIDCAPITAL$8 = 
        new javax.xml.namespace.QName("", "TotalPaidCapital");
    private static final javax.xml.namespace.QName TOTALFACILITIES$10 = 
        new javax.xml.namespace.QName("", "TotalFacilities");
    private static final javax.xml.namespace.QName TOTALCACHCOLLATERAL$12 = 
        new javax.xml.namespace.QName("", "TotalCachCollateral");
    private static final javax.xml.namespace.QName ANNUALSALES$14 = 
        new javax.xml.namespace.QName("", "AnnualSales");
    
    
    /**
     * Gets the "TotalAssets" element
     */
    public java.lang.String getTotalAssets()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTALASSETS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TotalAssets" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetTotalAssets()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(TOTALASSETS$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "TotalAssets" element
     */
    public boolean isSetTotalAssets()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOTALASSETS$0) != 0;
        }
    }
    
    /**
     * Sets the "TotalAssets" element
     */
    public void setTotalAssets(java.lang.String totalAssets)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTALASSETS$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOTALASSETS$0);
            }
            target.setStringValue(totalAssets);
        }
    }
    
    /**
     * Sets (as xml) the "TotalAssets" element
     */
    public void xsetTotalAssets(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type totalAssets)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(TOTALASSETS$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().add_element_user(TOTALASSETS$0);
            }
            target.set(totalAssets);
        }
    }
    
    /**
     * Unsets the "TotalAssets" element
     */
    public void unsetTotalAssets()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOTALASSETS$0, 0);
        }
    }
    
    /**
     * Gets the "SalesVolume" element
     */
    public java.lang.String getSalesVolume()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SALESVOLUME$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SalesVolume" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetSalesVolume()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(SALESVOLUME$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "SalesVolume" element
     */
    public boolean isSetSalesVolume()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SALESVOLUME$2) != 0;
        }
    }
    
    /**
     * Sets the "SalesVolume" element
     */
    public void setSalesVolume(java.lang.String salesVolume)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SALESVOLUME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SALESVOLUME$2);
            }
            target.setStringValue(salesVolume);
        }
    }
    
    /**
     * Sets (as xml) the "SalesVolume" element
     */
    public void xsetSalesVolume(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type salesVolume)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(SALESVOLUME$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().add_element_user(SALESVOLUME$2);
            }
            target.set(salesVolume);
        }
    }
    
    /**
     * Unsets the "SalesVolume" element
     */
    public void unsetSalesVolume()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SALESVOLUME$2, 0);
        }
    }
    
    /**
     * Gets the "BalanceSheetDate" element
     */
    public java.util.Calendar getBalanceSheetDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BALANCESHEETDATE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "BalanceSheetDate" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetBalanceSheetDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(BALANCESHEETDATE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "BalanceSheetDate" element
     */
    public boolean isSetBalanceSheetDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BALANCESHEETDATE$4) != 0;
        }
    }
    
    /**
     * Sets the "BalanceSheetDate" element
     */
    public void setBalanceSheetDate(java.util.Calendar balanceSheetDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BALANCESHEETDATE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BALANCESHEETDATE$4);
            }
            target.setCalendarValue(balanceSheetDate);
        }
    }
    
    /**
     * Sets (as xml) the "BalanceSheetDate" element
     */
    public void xsetBalanceSheetDate(com.cibeg.www.esb.common.v7_0.simpletypes.DateType balanceSheetDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(BALANCESHEETDATE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(BALANCESHEETDATE$4);
            }
            target.set(balanceSheetDate);
        }
    }
    
    /**
     * Unsets the "BalanceSheetDate" element
     */
    public void unsetBalanceSheetDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BALANCESHEETDATE$4, 0);
        }
    }
    
    /**
     * Gets the "PaidCapital" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getPaidCapital()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(PAIDCAPITAL$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PaidCapital" element
     */
    public boolean isSetPaidCapital()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PAIDCAPITAL$6) != 0;
        }
    }
    
    /**
     * Sets the "PaidCapital" element
     */
    public void setPaidCapital(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType paidCapital)
    {
        generatedSetterHelperImpl(paidCapital, PAIDCAPITAL$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PaidCapital" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewPaidCapital()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(PAIDCAPITAL$6);
            return target;
        }
    }
    
    /**
     * Unsets the "PaidCapital" element
     */
    public void unsetPaidCapital()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PAIDCAPITAL$6, 0);
        }
    }
    
    /**
     * Gets the "TotalPaidCapital" element
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType getTotalPaidCapital()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType target = null;
            target = (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType)get_store().find_element_user(TOTALPAIDCAPITAL$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TotalPaidCapital" element
     */
    public boolean isSetTotalPaidCapital()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOTALPAIDCAPITAL$8) != 0;
        }
    }
    
    /**
     * Sets the "TotalPaidCapital" element
     */
    public void setTotalPaidCapital(com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType totalPaidCapital)
    {
        generatedSetterHelperImpl(totalPaidCapital, TOTALPAIDCAPITAL$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TotalPaidCapital" element
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType addNewTotalPaidCapital()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType target = null;
            target = (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType)get_store().add_element_user(TOTALPAIDCAPITAL$8);
            return target;
        }
    }
    
    /**
     * Unsets the "TotalPaidCapital" element
     */
    public void unsetTotalPaidCapital()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOTALPAIDCAPITAL$8, 0);
        }
    }
    
    /**
     * Gets the "TotalFacilities" element
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType getTotalFacilities()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType target = null;
            target = (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType)get_store().find_element_user(TOTALFACILITIES$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TotalFacilities" element
     */
    public boolean isSetTotalFacilities()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOTALFACILITIES$10) != 0;
        }
    }
    
    /**
     * Sets the "TotalFacilities" element
     */
    public void setTotalFacilities(com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType totalFacilities)
    {
        generatedSetterHelperImpl(totalFacilities, TOTALFACILITIES$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TotalFacilities" element
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType addNewTotalFacilities()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType target = null;
            target = (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType)get_store().add_element_user(TOTALFACILITIES$10);
            return target;
        }
    }
    
    /**
     * Unsets the "TotalFacilities" element
     */
    public void unsetTotalFacilities()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOTALFACILITIES$10, 0);
        }
    }
    
    /**
     * Gets the "TotalCachCollateral" element
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType getTotalCachCollateral()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType target = null;
            target = (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType)get_store().find_element_user(TOTALCACHCOLLATERAL$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TotalCachCollateral" element
     */
    public boolean isSetTotalCachCollateral()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOTALCACHCOLLATERAL$12) != 0;
        }
    }
    
    /**
     * Sets the "TotalCachCollateral" element
     */
    public void setTotalCachCollateral(com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType totalCachCollateral)
    {
        generatedSetterHelperImpl(totalCachCollateral, TOTALCACHCOLLATERAL$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TotalCachCollateral" element
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType addNewTotalCachCollateral()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType target = null;
            target = (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType)get_store().add_element_user(TOTALCACHCOLLATERAL$12);
            return target;
        }
    }
    
    /**
     * Unsets the "TotalCachCollateral" element
     */
    public void unsetTotalCachCollateral()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOTALCACHCOLLATERAL$12, 0);
        }
    }
    
    /**
     * Gets the "AnnualSales" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getAnnualSales()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(ANNUALSALES$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AnnualSales" element
     */
    public boolean isSetAnnualSales()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ANNUALSALES$14) != 0;
        }
    }
    
    /**
     * Sets the "AnnualSales" element
     */
    public void setAnnualSales(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType annualSales)
    {
        generatedSetterHelperImpl(annualSales, ANNUALSALES$14, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AnnualSales" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewAnnualSales()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(ANNUALSALES$14);
            return target;
        }
    }
    
    /**
     * Unsets the "AnnualSales" element
     */
    public void unsetAnnualSales()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ANNUALSALES$14, 0);
        }
    }
}
