/*
 * XML Type:  ResponseStatusType
 * Namespace: http://www.cibeg.com/esb/common/v1.0/header
 * Java type: com.cibeg.www.esb.common.v1_0.header.ResponseStatusType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v1_0.header.impl;
/**
 * An XML ResponseStatusType(@http://www.cibeg.com/esb/common/v1.0/header).
 *
 * This is a complex type.
 */
public class ResponseStatusTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.common.v1_0.header.ResponseStatusType
{
    private static final long serialVersionUID = 1L;
    
    public ResponseStatusTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName GENERALSTATUSCODE$0 = 
        new javax.xml.namespace.QName("", "GeneralStatusCode");
    private static final javax.xml.namespace.QName GENERALSTATUSMSG$2 = 
        new javax.xml.namespace.QName("", "GeneralStatusMsg");
    private static final javax.xml.namespace.QName SVCPROVIDERSTATUS$4 = 
        new javax.xml.namespace.QName("", "SvcProviderStatus");
    
    
    /**
     * Gets the "GeneralStatusCode" element
     */
    public java.lang.String getGeneralStatusCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GENERALSTATUSCODE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "GeneralStatusCode" element
     */
    public org.apache.xmlbeans.XmlString xgetGeneralStatusCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GENERALSTATUSCODE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "GeneralStatusCode" element
     */
    public void setGeneralStatusCode(java.lang.String generalStatusCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GENERALSTATUSCODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GENERALSTATUSCODE$0);
            }
            target.setStringValue(generalStatusCode);
        }
    }
    
    /**
     * Sets (as xml) the "GeneralStatusCode" element
     */
    public void xsetGeneralStatusCode(org.apache.xmlbeans.XmlString generalStatusCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GENERALSTATUSCODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(GENERALSTATUSCODE$0);
            }
            target.set(generalStatusCode);
        }
    }
    
    /**
     * Gets the "GeneralStatusMsg" element
     */
    public java.lang.String getGeneralStatusMsg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GENERALSTATUSMSG$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "GeneralStatusMsg" element
     */
    public org.apache.xmlbeans.XmlString xgetGeneralStatusMsg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GENERALSTATUSMSG$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "GeneralStatusMsg" element
     */
    public void setGeneralStatusMsg(java.lang.String generalStatusMsg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GENERALSTATUSMSG$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GENERALSTATUSMSG$2);
            }
            target.setStringValue(generalStatusMsg);
        }
    }
    
    /**
     * Sets (as xml) the "GeneralStatusMsg" element
     */
    public void xsetGeneralStatusMsg(org.apache.xmlbeans.XmlString generalStatusMsg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GENERALSTATUSMSG$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(GENERALSTATUSMSG$2);
            }
            target.set(generalStatusMsg);
        }
    }
    
    /**
     * Gets array of all "SvcProviderStatus" elements
     */
    public com.cibeg.www.esb.common.v1_0.header.ServiceProviderResponseStatusType[] getSvcProviderStatusArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SVCPROVIDERSTATUS$4, targetList);
            com.cibeg.www.esb.common.v1_0.header.ServiceProviderResponseStatusType[] result = new com.cibeg.www.esb.common.v1_0.header.ServiceProviderResponseStatusType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "SvcProviderStatus" element
     */
    public com.cibeg.www.esb.common.v1_0.header.ServiceProviderResponseStatusType getSvcProviderStatusArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v1_0.header.ServiceProviderResponseStatusType target = null;
            target = (com.cibeg.www.esb.common.v1_0.header.ServiceProviderResponseStatusType)get_store().find_element_user(SVCPROVIDERSTATUS$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "SvcProviderStatus" element
     */
    public int sizeOfSvcProviderStatusArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SVCPROVIDERSTATUS$4);
        }
    }
    
    /**
     * Sets array of all "SvcProviderStatus" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setSvcProviderStatusArray(com.cibeg.www.esb.common.v1_0.header.ServiceProviderResponseStatusType[] svcProviderStatusArray)
    {
        check_orphaned();
        arraySetterHelper(svcProviderStatusArray, SVCPROVIDERSTATUS$4);
    }
    
    /**
     * Sets ith "SvcProviderStatus" element
     */
    public void setSvcProviderStatusArray(int i, com.cibeg.www.esb.common.v1_0.header.ServiceProviderResponseStatusType svcProviderStatus)
    {
        generatedSetterHelperImpl(svcProviderStatus, SVCPROVIDERSTATUS$4, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SvcProviderStatus" element
     */
    public com.cibeg.www.esb.common.v1_0.header.ServiceProviderResponseStatusType insertNewSvcProviderStatus(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v1_0.header.ServiceProviderResponseStatusType target = null;
            target = (com.cibeg.www.esb.common.v1_0.header.ServiceProviderResponseStatusType)get_store().insert_element_user(SVCPROVIDERSTATUS$4, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SvcProviderStatus" element
     */
    public com.cibeg.www.esb.common.v1_0.header.ServiceProviderResponseStatusType addNewSvcProviderStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v1_0.header.ServiceProviderResponseStatusType target = null;
            target = (com.cibeg.www.esb.common.v1_0.header.ServiceProviderResponseStatusType)get_store().add_element_user(SVCPROVIDERSTATUS$4);
            return target;
        }
    }
    
    /**
     * Removes the ith "SvcProviderStatus" element
     */
    public void removeSvcProviderStatus(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SVCPROVIDERSTATUS$4, i);
        }
    }
}
