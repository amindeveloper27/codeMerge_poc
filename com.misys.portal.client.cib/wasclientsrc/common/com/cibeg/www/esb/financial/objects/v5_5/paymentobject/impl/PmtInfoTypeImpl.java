/*
 * XML Type:  PmtInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/paymentObject
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.paymentobject.PmtInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.paymentobject.impl;
/**
 * An XML PmtInfoType(@http://www.cibeg.com/esb/financial/objects/v5.5/paymentObject).
 *
 * This is a complex type.
 */
public class PmtInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.paymentobject.PmtInfoType
{
    private static final long serialVersionUID = 1L;
    
    public PmtInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PMTCREDITDETAIL$0 = 
        new javax.xml.namespace.QName("", "PmtCreditDetail");
    private static final javax.xml.namespace.QName PRCDT$2 = 
        new javax.xml.namespace.QName("", "PrcDt");
    
    
    /**
     * Gets the "PmtCreditDetail" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.paymentobject.PmtCreditDetailType getPmtCreditDetail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.paymentobject.PmtCreditDetailType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.paymentobject.PmtCreditDetailType)get_store().find_element_user(PMTCREDITDETAIL$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "PmtCreditDetail" element
     */
    public void setPmtCreditDetail(com.cibeg.www.esb.financial.objects.v5_5.paymentobject.PmtCreditDetailType pmtCreditDetail)
    {
        generatedSetterHelperImpl(pmtCreditDetail, PMTCREDITDETAIL$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PmtCreditDetail" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.paymentobject.PmtCreditDetailType addNewPmtCreditDetail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.paymentobject.PmtCreditDetailType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.paymentobject.PmtCreditDetailType)get_store().add_element_user(PMTCREDITDETAIL$0);
            return target;
        }
    }
    
    /**
     * Gets the "PrcDt" element
     */
    public java.util.Calendar getPrcDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRCDT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "PrcDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetPrcDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(PRCDT$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PrcDt" element
     */
    public void setPrcDt(java.util.Calendar prcDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRCDT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRCDT$2);
            }
            target.setCalendarValue(prcDt);
        }
    }
    
    /**
     * Sets (as xml) the "PrcDt" element
     */
    public void xsetPrcDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType prcDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(PRCDT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(PRCDT$2);
            }
            target.set(prcDt);
        }
    }
}
