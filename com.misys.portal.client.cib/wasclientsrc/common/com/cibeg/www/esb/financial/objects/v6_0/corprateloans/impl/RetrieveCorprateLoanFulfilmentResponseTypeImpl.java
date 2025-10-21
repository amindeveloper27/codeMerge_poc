/*
 * XML Type:  RetrieveCorprateLoanFulfilmentResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/corprateloans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.corprateloans.RetrieveCorprateLoanFulfilmentResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.corprateloans.impl;
/**
 * An XML RetrieveCorprateLoanFulfilmentResponseType(@http://www.cibeg.com/esb/financial/objects/v6.0/corprateloans).
 *
 * This is a complex type.
 */
public class RetrieveCorprateLoanFulfilmentResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.corprateloans.RetrieveCorprateLoanFulfilmentResponseType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveCorprateLoanFulfilmentResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CREDITPRODINFO$0 = 
        new javax.xml.namespace.QName("", "CreditProdInfo");
    private static final javax.xml.namespace.QName SCHEDULEINFO$2 = 
        new javax.xml.namespace.QName("", "ScheduleInfo");
    
    
    /**
     * Gets the "CreditProdInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CreditProdInfoDetailsType getCreditProdInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CreditProdInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CreditProdInfoDetailsType)get_store().find_element_user(CREDITPRODINFO$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CreditProdInfo" element
     */
    public boolean isSetCreditProdInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITPRODINFO$0) != 0;
        }
    }
    
    /**
     * Sets the "CreditProdInfo" element
     */
    public void setCreditProdInfo(com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CreditProdInfoDetailsType creditProdInfo)
    {
        generatedSetterHelperImpl(creditProdInfo, CREDITPRODINFO$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CreditProdInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CreditProdInfoDetailsType addNewCreditProdInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CreditProdInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CreditProdInfoDetailsType)get_store().add_element_user(CREDITPRODINFO$0);
            return target;
        }
    }
    
    /**
     * Unsets the "CreditProdInfo" element
     */
    public void unsetCreditProdInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITPRODINFO$0, 0);
        }
    }
    
    /**
     * Gets the "ScheduleInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanScheduleType getScheduleInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanScheduleType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanScheduleType)get_store().find_element_user(SCHEDULEINFO$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ScheduleInfo" element
     */
    public boolean isSetScheduleInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCHEDULEINFO$2) != 0;
        }
    }
    
    /**
     * Sets the "ScheduleInfo" element
     */
    public void setScheduleInfo(com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanScheduleType scheduleInfo)
    {
        generatedSetterHelperImpl(scheduleInfo, SCHEDULEINFO$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ScheduleInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanScheduleType addNewScheduleInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanScheduleType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanScheduleType)get_store().add_element_user(SCHEDULEINFO$2);
            return target;
        }
    }
    
    /**
     * Unsets the "ScheduleInfo" element
     */
    public void unsetScheduleInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCHEDULEINFO$2, 0);
        }
    }
}
