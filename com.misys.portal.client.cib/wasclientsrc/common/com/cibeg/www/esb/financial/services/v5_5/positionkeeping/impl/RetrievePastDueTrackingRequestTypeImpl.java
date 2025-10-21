/*
 * XML Type:  RetrievePastDueTrackingRequestType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * An XML RetrievePastDueTrackingRequestType(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping).
 *
 * This is a complex type.
 */
public class RetrievePastDueTrackingRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingRequestType
{
    private static final long serialVersionUID = 1L;
    
    public RetrievePastDueTrackingRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PASTDUESELKEYS$0 = 
        new javax.xml.namespace.QName("", "PastDueSelKeys");
    
    
    /**
     * Gets the "PastDueSelKeys" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueSelKeysType getPastDueSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueSelKeysType)get_store().find_element_user(PASTDUESELKEYS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "PastDueSelKeys" element
     */
    public void setPastDueSelKeys(com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueSelKeysType pastDueSelKeys)
    {
        generatedSetterHelperImpl(pastDueSelKeys, PASTDUESELKEYS$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PastDueSelKeys" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueSelKeysType addNewPastDueSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueSelKeysType)get_store().add_element_user(PASTDUESELKEYS$0);
            return target;
        }
    }
}
