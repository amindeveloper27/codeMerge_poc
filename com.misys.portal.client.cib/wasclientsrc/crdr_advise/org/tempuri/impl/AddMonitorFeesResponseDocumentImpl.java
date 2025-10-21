/*
 * An XML document type.
 * Localname: AddMonitorFeesResponse
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.AddMonitorFeesResponseDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one AddMonitorFeesResponse(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class AddMonitorFeesResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.AddMonitorFeesResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public AddMonitorFeesResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ADDMONITORFEESRESPONSE$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "AddMonitorFeesResponse");
    
    
    /**
     * Gets the "AddMonitorFeesResponse" element
     */
    public org.tempuri.AddMonitorFeesResponseDocument.AddMonitorFeesResponse getAddMonitorFeesResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.AddMonitorFeesResponseDocument.AddMonitorFeesResponse target = null;
            target = (org.tempuri.AddMonitorFeesResponseDocument.AddMonitorFeesResponse)get_store().find_element_user(ADDMONITORFEESRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AddMonitorFeesResponse" element
     */
    public void setAddMonitorFeesResponse(org.tempuri.AddMonitorFeesResponseDocument.AddMonitorFeesResponse addMonitorFeesResponse)
    {
        generatedSetterHelperImpl(addMonitorFeesResponse, ADDMONITORFEESRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AddMonitorFeesResponse" element
     */
    public org.tempuri.AddMonitorFeesResponseDocument.AddMonitorFeesResponse addNewAddMonitorFeesResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.AddMonitorFeesResponseDocument.AddMonitorFeesResponse target = null;
            target = (org.tempuri.AddMonitorFeesResponseDocument.AddMonitorFeesResponse)get_store().add_element_user(ADDMONITORFEESRESPONSE$0);
            return target;
        }
    }
    /**
     * An XML AddMonitorFeesResponse(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class AddMonitorFeesResponseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.AddMonitorFeesResponseDocument.AddMonitorFeesResponse
    {
        private static final long serialVersionUID = 1L;
        
        public AddMonitorFeesResponseImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ADDMONITORFEESRESULT$0 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "AddMonitorFeesResult");
        
        
        /**
         * Gets the "AddMonitorFeesResult" element
         */
        public org.tempuri.MonitorFeesObj getAddMonitorFeesResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.MonitorFeesObj target = null;
                target = (org.tempuri.MonitorFeesObj)get_store().find_element_user(ADDMONITORFEESRESULT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "AddMonitorFeesResult" element
         */
        public boolean isSetAddMonitorFeesResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(ADDMONITORFEESRESULT$0) != 0;
            }
        }
        
        /**
         * Sets the "AddMonitorFeesResult" element
         */
        public void setAddMonitorFeesResult(org.tempuri.MonitorFeesObj addMonitorFeesResult)
        {
            generatedSetterHelperImpl(addMonitorFeesResult, ADDMONITORFEESRESULT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
        }
        
        /**
         * Appends and returns a new empty "AddMonitorFeesResult" element
         */
        public org.tempuri.MonitorFeesObj addNewAddMonitorFeesResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.MonitorFeesObj target = null;
                target = (org.tempuri.MonitorFeesObj)get_store().add_element_user(ADDMONITORFEESRESULT$0);
                return target;
            }
        }
        
        /**
         * Unsets the "AddMonitorFeesResult" element
         */
        public void unsetAddMonitorFeesResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(ADDMONITORFEESRESULT$0, 0);
            }
        }
    }
}
