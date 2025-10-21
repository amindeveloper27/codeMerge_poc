/*
 * XML Type:  TerminateCurrentAccountFulfillmentResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.account.impl;
/**
 * An XML TerminateCurrentAccountFulfillmentResponseType(@http://www.cibeg.com/esb/financial/objects/v6.0/Account).
 *
 * This is a complex type.
 */
public class TerminateCurrentAccountFulfillmentResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentResponseType
{
    private static final long serialVersionUID = 1L;
    
    public TerminateCurrentAccountFulfillmentResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName STATUS$0 = 
        new javax.xml.namespace.QName("", "Status");
    
    
    /**
     * Gets the "Status" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType getStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType)get_store().find_element_user(STATUS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Status" element
     */
    public boolean isSetStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATUS$0) != 0;
        }
    }
    
    /**
     * Sets the "Status" element
     */
    public void setStatus(com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType status)
    {
        generatedSetterHelperImpl(status, STATUS$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Status" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType addNewStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType)get_store().add_element_user(STATUS$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Status" element
     */
    public void unsetStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATUS$0, 0);
        }
    }
}
