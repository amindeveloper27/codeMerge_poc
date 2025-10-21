/*
 * An XML document type.
 * Localname: createStandingOrderResponse
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.CreateStandingOrderResponseDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one createStandingOrderResponse(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class CreateStandingOrderResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.CreateStandingOrderResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public CreateStandingOrderResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CREATESTANDINGORDERRESPONSE$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "createStandingOrderResponse");
    
    
    /**
     * Gets the "createStandingOrderResponse" element
     */
    public org.tempuri.CreateStandingOrderResponseDocument.CreateStandingOrderResponse getCreateStandingOrderResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.CreateStandingOrderResponseDocument.CreateStandingOrderResponse target = null;
            target = (org.tempuri.CreateStandingOrderResponseDocument.CreateStandingOrderResponse)get_store().find_element_user(CREATESTANDINGORDERRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "createStandingOrderResponse" element
     */
    public void setCreateStandingOrderResponse(org.tempuri.CreateStandingOrderResponseDocument.CreateStandingOrderResponse createStandingOrderResponse)
    {
        generatedSetterHelperImpl(createStandingOrderResponse, CREATESTANDINGORDERRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "createStandingOrderResponse" element
     */
    public org.tempuri.CreateStandingOrderResponseDocument.CreateStandingOrderResponse addNewCreateStandingOrderResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.CreateStandingOrderResponseDocument.CreateStandingOrderResponse target = null;
            target = (org.tempuri.CreateStandingOrderResponseDocument.CreateStandingOrderResponse)get_store().add_element_user(CREATESTANDINGORDERRESPONSE$0);
            return target;
        }
    }
    /**
     * An XML createStandingOrderResponse(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class CreateStandingOrderResponseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.CreateStandingOrderResponseDocument.CreateStandingOrderResponse
    {
        private static final long serialVersionUID = 1L;
        
        public CreateStandingOrderResponseImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName CREATESTANDINGORDERRESULT$0 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "createStandingOrderResult");
        
        
        /**
         * Gets the "createStandingOrderResult" element
         */
        public org.tempuri.StandingOrderOBJ getCreateStandingOrderResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.StandingOrderOBJ target = null;
                target = (org.tempuri.StandingOrderOBJ)get_store().find_element_user(CREATESTANDINGORDERRESULT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "createStandingOrderResult" element
         */
        public boolean isSetCreateStandingOrderResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(CREATESTANDINGORDERRESULT$0) != 0;
            }
        }
        
        /**
         * Sets the "createStandingOrderResult" element
         */
        public void setCreateStandingOrderResult(org.tempuri.StandingOrderOBJ createStandingOrderResult)
        {
            generatedSetterHelperImpl(createStandingOrderResult, CREATESTANDINGORDERRESULT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
        }
        
        /**
         * Appends and returns a new empty "createStandingOrderResult" element
         */
        public org.tempuri.StandingOrderOBJ addNewCreateStandingOrderResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.StandingOrderOBJ target = null;
                target = (org.tempuri.StandingOrderOBJ)get_store().add_element_user(CREATESTANDINGORDERRESULT$0);
                return target;
            }
        }
        
        /**
         * Unsets the "createStandingOrderResult" element
         */
        public void unsetCreateStandingOrderResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(CREATESTANDINGORDERRESULT$0, 0);
            }
        }
    }
}
