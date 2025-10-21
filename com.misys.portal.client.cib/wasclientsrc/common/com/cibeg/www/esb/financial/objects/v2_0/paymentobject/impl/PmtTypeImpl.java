/*
 * XML Type:  PmtType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/paymentObject
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.paymentobject.impl;
/**
 * An XML PmtType(@http://www.cibeg.com/esb/financial/objects/v2.0/paymentObject).
 *
 * This is a complex type.
 */
public class PmtTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtType
{
    
    public PmtTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PMTENVR$0 = 
        new javax.xml.namespace.QName("", "PmtEnvr");
    private static final javax.xml.namespace.QName PMTINFO$2 = 
        new javax.xml.namespace.QName("", "PmtInfo");
    
    
    /**
     * Gets the "PmtEnvr" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtEnvrType getPmtEnvr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtEnvrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtEnvrType)get_store().find_element_user(PMTENVR$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "PmtEnvr" element
     */
    public void setPmtEnvr(com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtEnvrType pmtEnvr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtEnvrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtEnvrType)get_store().find_element_user(PMTENVR$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtEnvrType)get_store().add_element_user(PMTENVR$0);
            }
            target.set(pmtEnvr);
        }
    }
    
    /**
     * Appends and returns a new empty "PmtEnvr" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtEnvrType addNewPmtEnvr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtEnvrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtEnvrType)get_store().add_element_user(PMTENVR$0);
            return target;
        }
    }
    
    /**
     * Gets the "PmtInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtInfoType getPmtInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtInfoType)get_store().find_element_user(PMTINFO$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "PmtInfo" element
     */
    public void setPmtInfo(com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtInfoType pmtInfo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtInfoType)get_store().find_element_user(PMTINFO$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtInfoType)get_store().add_element_user(PMTINFO$2);
            }
            target.set(pmtInfo);
        }
    }
    
    /**
     * Appends and returns a new empty "PmtInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtInfoType addNewPmtInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtInfoType)get_store().add_element_user(PMTINFO$2);
            return target;
        }
    }
}
