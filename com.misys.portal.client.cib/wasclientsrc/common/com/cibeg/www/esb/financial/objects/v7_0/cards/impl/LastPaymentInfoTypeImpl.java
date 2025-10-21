/*
 * XML Type:  LastPaymentInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.LastPaymentInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML LastPaymentInfoType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class LastPaymentInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.LastPaymentInfoType
{
    private static final long serialVersionUID = 1L;
    
    public LastPaymentInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LASTPAYMENTDT$0 = 
        new javax.xml.namespace.QName("", "LastPaymentDt");
    private static final javax.xml.namespace.QName LASTPAYMENTAMT$2 = 
        new javax.xml.namespace.QName("", "LastPaymentAmt");
    
    
    /**
     * Gets the "LastPaymentDt" element
     */
    public java.util.Calendar getLastPaymentDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTPAYMENTDT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "LastPaymentDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetLastPaymentDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(LASTPAYMENTDT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "LastPaymentDt" element
     */
    public boolean isSetLastPaymentDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LASTPAYMENTDT$0) != 0;
        }
    }
    
    /**
     * Sets the "LastPaymentDt" element
     */
    public void setLastPaymentDt(java.util.Calendar lastPaymentDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTPAYMENTDT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LASTPAYMENTDT$0);
            }
            target.setCalendarValue(lastPaymentDt);
        }
    }
    
    /**
     * Sets (as xml) the "LastPaymentDt" element
     */
    public void xsetLastPaymentDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType lastPaymentDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(LASTPAYMENTDT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(LASTPAYMENTDT$0);
            }
            target.set(lastPaymentDt);
        }
    }
    
    /**
     * Unsets the "LastPaymentDt" element
     */
    public void unsetLastPaymentDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LASTPAYMENTDT$0, 0);
        }
    }
    
    /**
     * Gets the "LastPaymentAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getLastPaymentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(LASTPAYMENTAMT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LastPaymentAmt" element
     */
    public boolean isSetLastPaymentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LASTPAYMENTAMT$2) != 0;
        }
    }
    
    /**
     * Sets the "LastPaymentAmt" element
     */
    public void setLastPaymentAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType lastPaymentAmt)
    {
        generatedSetterHelperImpl(lastPaymentAmt, LASTPAYMENTAMT$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LastPaymentAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewLastPaymentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(LASTPAYMENTAMT$2);
            return target;
        }
    }
    
    /**
     * Unsets the "LastPaymentAmt" element
     */
    public void unsetLastPaymentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LASTPAYMENTAMT$2, 0);
        }
    }
}
