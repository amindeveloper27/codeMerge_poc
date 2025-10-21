/*
 * XML Type:  RetrieveCustomerCreditRatingMeasurementRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.creditrating.impl;
/**
 * An XML RetrieveCustomerCreditRatingMeasurementRequestType(@http://www.cibeg.com/esb/financial/objects/v5.5/creditrating).
 *
 * This is a complex type.
 */
public class RetrieveCustomerCreditRatingMeasurementRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveCustomerCreditRatingMeasurementRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName REPORTSELKEYS$0 = 
        new javax.xml.namespace.QName("", "ReportSelKeys");
    private static final javax.xml.namespace.QName PRODUCTAPPLINFO$2 = 
        new javax.xml.namespace.QName("", "ProductApplInfo");
    private static final javax.xml.namespace.QName CUSTOMERSELKEYS$4 = 
        new javax.xml.namespace.QName("", "CustomerSelKeys");
    
    
    /**
     * Gets the "ReportSelKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.creditrating.ReportSelKeysType getReportSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.creditrating.ReportSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.creditrating.ReportSelKeysType)get_store().find_element_user(REPORTSELKEYS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ReportSelKeys" element
     */
    public void setReportSelKeys(com.cibeg.www.esb.financial.objects.v5_5.creditrating.ReportSelKeysType reportSelKeys)
    {
        generatedSetterHelperImpl(reportSelKeys, REPORTSELKEYS$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ReportSelKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.creditrating.ReportSelKeysType addNewReportSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.creditrating.ReportSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.creditrating.ReportSelKeysType)get_store().add_element_user(REPORTSELKEYS$0);
            return target;
        }
    }
    
    /**
     * Gets the "ProductApplInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.creditrating.ProductApplInfoType getProductApplInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.creditrating.ProductApplInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.creditrating.ProductApplInfoType)get_store().find_element_user(PRODUCTAPPLINFO$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ProductApplInfo" element
     */
    public void setProductApplInfo(com.cibeg.www.esb.financial.objects.v5_5.creditrating.ProductApplInfoType productApplInfo)
    {
        generatedSetterHelperImpl(productApplInfo, PRODUCTAPPLINFO$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ProductApplInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.creditrating.ProductApplInfoType addNewProductApplInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.creditrating.ProductApplInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.creditrating.ProductApplInfoType)get_store().add_element_user(PRODUCTAPPLINFO$2);
            return target;
        }
    }
    
    /**
     * Gets the "CustomerSelKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerSelKeysType getCustomerSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerSelKeysType)get_store().find_element_user(CUSTOMERSELKEYS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CustomerSelKeys" element
     */
    public void setCustomerSelKeys(com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerSelKeysType customerSelKeys)
    {
        generatedSetterHelperImpl(customerSelKeys, CUSTOMERSELKEYS$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CustomerSelKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerSelKeysType addNewCustomerSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerSelKeysType)get_store().add_element_user(CUSTOMERSELKEYS$4);
            return target;
        }
    }
}
