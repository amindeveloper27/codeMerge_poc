/*
 * XML Type:  RetrieveHeldAmountTrackingRequestType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * An XML RetrieveHeldAmountTrackingRequestType(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping).
 *
 * This is a complex type.
 */
public class RetrieveHeldAmountTrackingRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingRequestType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveHeldAmountTrackingRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName HELDAMTSELKEYS$0 = 
        new javax.xml.namespace.QName("", "HeldAmtSelKeys");
    
    
    /**
     * Gets the "HeldAmtSelKeys" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtSelKeysType getHeldAmtSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtSelKeysType)get_store().find_element_user(HELDAMTSELKEYS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "HeldAmtSelKeys" element
     */
    public void setHeldAmtSelKeys(com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtSelKeysType heldAmtSelKeys)
    {
        generatedSetterHelperImpl(heldAmtSelKeys, HELDAMTSELKEYS$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "HeldAmtSelKeys" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtSelKeysType addNewHeldAmtSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtSelKeysType)get_store().add_element_user(HELDAMTSELKEYS$0);
            return target;
        }
    }
}
