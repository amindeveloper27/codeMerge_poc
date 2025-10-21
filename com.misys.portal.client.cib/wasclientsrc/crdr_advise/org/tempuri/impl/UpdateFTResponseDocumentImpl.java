/*
 * An XML document type.
 * Localname: updateFTResponse
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.UpdateFTResponseDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one updateFTResponse(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class UpdateFTResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.UpdateFTResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public UpdateFTResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName UPDATEFTRESPONSE$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "updateFTResponse");
    
    
    /**
     * Gets the "updateFTResponse" element
     */
    public org.tempuri.UpdateFTResponseDocument.UpdateFTResponse getUpdateFTResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.UpdateFTResponseDocument.UpdateFTResponse target = null;
            target = (org.tempuri.UpdateFTResponseDocument.UpdateFTResponse)get_store().find_element_user(UPDATEFTRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "updateFTResponse" element
     */
    public void setUpdateFTResponse(org.tempuri.UpdateFTResponseDocument.UpdateFTResponse updateFTResponse)
    {
        generatedSetterHelperImpl(updateFTResponse, UPDATEFTRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "updateFTResponse" element
     */
    public org.tempuri.UpdateFTResponseDocument.UpdateFTResponse addNewUpdateFTResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.UpdateFTResponseDocument.UpdateFTResponse target = null;
            target = (org.tempuri.UpdateFTResponseDocument.UpdateFTResponse)get_store().add_element_user(UPDATEFTRESPONSE$0);
            return target;
        }
    }
    /**
     * An XML updateFTResponse(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class UpdateFTResponseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.UpdateFTResponseDocument.UpdateFTResponse
    {
        private static final long serialVersionUID = 1L;
        
        public UpdateFTResponseImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName UPDATEFTRESULT$0 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "updateFTResult");
        
        
        /**
         * Gets the "updateFTResult" element
         */
        public org.tempuri.UpdateFtObj getUpdateFTResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.UpdateFtObj target = null;
                target = (org.tempuri.UpdateFtObj)get_store().find_element_user(UPDATEFTRESULT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "updateFTResult" element
         */
        public boolean isSetUpdateFTResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(UPDATEFTRESULT$0) != 0;
            }
        }
        
        /**
         * Sets the "updateFTResult" element
         */
        public void setUpdateFTResult(org.tempuri.UpdateFtObj updateFTResult)
        {
            generatedSetterHelperImpl(updateFTResult, UPDATEFTRESULT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
        }
        
        /**
         * Appends and returns a new empty "updateFTResult" element
         */
        public org.tempuri.UpdateFtObj addNewUpdateFTResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.UpdateFtObj target = null;
                target = (org.tempuri.UpdateFtObj)get_store().add_element_user(UPDATEFTRESULT$0);
                return target;
            }
        }
        
        /**
         * Unsets the "updateFTResult" element
         */
        public void unsetUpdateFTResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(UPDATEFTRESULT$0, 0);
            }
        }
    }
}
