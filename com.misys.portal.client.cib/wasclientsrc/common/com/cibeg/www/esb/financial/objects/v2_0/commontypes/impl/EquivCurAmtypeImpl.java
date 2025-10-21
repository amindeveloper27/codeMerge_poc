/*
 * XML Type:  EquivCurAmtype
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.commontypes.EquivCurAmtype
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.commontypes.impl;
/**
 * An XML EquivCurAmtype(@http://www.cibeg.com/esb/financial/objects/v2.0/commontypes).
 *
 * This is a complex type.
 */
public class EquivCurAmtypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.commontypes.EquivCurAmtype
{
    
    public EquivCurAmtypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CURAMT$0 = 
        new javax.xml.namespace.QName("", "CurAmt");
    private static final javax.xml.namespace.QName EXCHANGERATE$2 = 
        new javax.xml.namespace.QName("", "ExchangeRate");
    
    
    /**
     * Gets the "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType getCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(CURAMT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CurAmt" element
     */
    public void setCurAmt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType curAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(CURAMT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(CURAMT$0);
            }
            target.set(curAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType addNewCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(CURAMT$0);
            return target;
        }
    }
    
    /**
     * Gets the "ExchangeRate" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExchangeRateType getExchangeRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExchangeRateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExchangeRateType)get_store().find_element_user(EXCHANGERATE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ExchangeRate" element
     */
    public boolean isSetExchangeRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EXCHANGERATE$2) != 0;
        }
    }
    
    /**
     * Sets the "ExchangeRate" element
     */
    public void setExchangeRate(com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExchangeRateType exchangeRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExchangeRateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExchangeRateType)get_store().find_element_user(EXCHANGERATE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExchangeRateType)get_store().add_element_user(EXCHANGERATE$2);
            }
            target.set(exchangeRate);
        }
    }
    
    /**
     * Appends and returns a new empty "ExchangeRate" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExchangeRateType addNewExchangeRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExchangeRateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExchangeRateType)get_store().add_element_user(EXCHANGERATE$2);
            return target;
        }
    }
    
    /**
     * Unsets the "ExchangeRate" element
     */
    public void unsetExchangeRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EXCHANGERATE$2, 0);
        }
    }
}
