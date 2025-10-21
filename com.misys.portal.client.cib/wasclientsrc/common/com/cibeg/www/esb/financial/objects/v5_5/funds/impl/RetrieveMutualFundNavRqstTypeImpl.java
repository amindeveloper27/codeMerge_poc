/*
 * XML Type:  RetrieveMutualFundNavRqstType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/Funds
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.funds.RetrieveMutualFundNavRqstType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.funds.impl;
/**
 * An XML RetrieveMutualFundNavRqstType(@http://www.cibeg.com/esb/financial/objects/v5.5/Funds).
 *
 * This is a complex type.
 */
public class RetrieveMutualFundNavRqstTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.funds.RetrieveMutualFundNavRqstType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveMutualFundNavRqstTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FUNDCODE$0 = 
        new javax.xml.namespace.QName("", "FundCode");
    private static final javax.xml.namespace.QName POSTEDDT$2 = 
        new javax.xml.namespace.QName("", "PostedDt");
    
    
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
     * Gets the "PostedDt" element
     */
    public java.util.Calendar getPostedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTEDDT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "PostedDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetPostedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(POSTEDDT$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PostedDt" element
     */
    public void setPostedDt(java.util.Calendar postedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTEDDT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POSTEDDT$2);
            }
            target.setCalendarValue(postedDt);
        }
    }
    
    /**
     * Sets (as xml) the "PostedDt" element
     */
    public void xsetPostedDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType postedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(POSTEDDT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(POSTEDDT$2);
            }
            target.set(postedDt);
        }
    }
}
