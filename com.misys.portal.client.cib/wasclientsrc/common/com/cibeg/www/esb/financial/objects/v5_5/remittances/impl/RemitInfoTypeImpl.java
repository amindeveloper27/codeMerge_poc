/*
 * XML Type:  RemitInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/remittances
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.remittances.RemitInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.remittances.impl;
/**
 * An XML RemitInfoType(@http://www.cibeg.com/esb/financial/objects/v5.5/remittances).
 *
 * This is a complex type.
 */
public class RemitInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.remittances.RemitInfoType
{
    private static final long serialVersionUID = 1L;
    
    public RemitInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CREDITORDATA$0 = 
        new javax.xml.namespace.QName("", "CreditorData");
    private static final javax.xml.namespace.QName PMTINFO$2 = 
        new javax.xml.namespace.QName("", "PmtInfo");
    
    
    /**
     * Gets the "CreditorData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.payments.CreditorDataType getCreditorData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.payments.CreditorDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.payments.CreditorDataType)get_store().find_element_user(CREDITORDATA$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CreditorData" element
     */
    public boolean isSetCreditorData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITORDATA$0) != 0;
        }
    }
    
    /**
     * Sets the "CreditorData" element
     */
    public void setCreditorData(com.cibeg.www.esb.financial.objects.v5_5.payments.CreditorDataType creditorData)
    {
        generatedSetterHelperImpl(creditorData, CREDITORDATA$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CreditorData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.payments.CreditorDataType addNewCreditorData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.payments.CreditorDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.payments.CreditorDataType)get_store().add_element_user(CREDITORDATA$0);
            return target;
        }
    }
    
    /**
     * Unsets the "CreditorData" element
     */
    public void unsetCreditorData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITORDATA$0, 0);
        }
    }
    
    /**
     * Gets the "PmtInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.payments.TranferInfoType getPmtInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.payments.TranferInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.payments.TranferInfoType)get_store().find_element_user(PMTINFO$2, 0);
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
    public void setPmtInfo(com.cibeg.www.esb.financial.objects.v5_5.payments.TranferInfoType pmtInfo)
    {
        generatedSetterHelperImpl(pmtInfo, PMTINFO$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PmtInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.payments.TranferInfoType addNewPmtInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.payments.TranferInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.payments.TranferInfoType)get_store().add_element_user(PMTINFO$2);
            return target;
        }
    }
}
