/*
 * An XML document type.
 * Localname: getFTFullDetailsResponse
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.GetFTFullDetailsResponseDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one getFTFullDetailsResponse(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class GetFTFullDetailsResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.GetFTFullDetailsResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public GetFTFullDetailsResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName GETFTFULLDETAILSRESPONSE$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "getFTFullDetailsResponse");
    
    
    /**
     * Gets the "getFTFullDetailsResponse" element
     */
    public org.tempuri.GetFTFullDetailsResponseDocument.GetFTFullDetailsResponse getGetFTFullDetailsResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.GetFTFullDetailsResponseDocument.GetFTFullDetailsResponse target = null;
            target = (org.tempuri.GetFTFullDetailsResponseDocument.GetFTFullDetailsResponse)get_store().find_element_user(GETFTFULLDETAILSRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "getFTFullDetailsResponse" element
     */
    public void setGetFTFullDetailsResponse(org.tempuri.GetFTFullDetailsResponseDocument.GetFTFullDetailsResponse getFTFullDetailsResponse)
    {
        generatedSetterHelperImpl(getFTFullDetailsResponse, GETFTFULLDETAILSRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "getFTFullDetailsResponse" element
     */
    public org.tempuri.GetFTFullDetailsResponseDocument.GetFTFullDetailsResponse addNewGetFTFullDetailsResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.GetFTFullDetailsResponseDocument.GetFTFullDetailsResponse target = null;
            target = (org.tempuri.GetFTFullDetailsResponseDocument.GetFTFullDetailsResponse)get_store().add_element_user(GETFTFULLDETAILSRESPONSE$0);
            return target;
        }
    }
    /**
     * An XML getFTFullDetailsResponse(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class GetFTFullDetailsResponseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.GetFTFullDetailsResponseDocument.GetFTFullDetailsResponse
    {
        private static final long serialVersionUID = 1L;
        
        public GetFTFullDetailsResponseImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName GETFTFULLDETAILSRESULT$0 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "getFTFullDetailsResult");
        
        
        /**
         * Gets the "getFTFullDetailsResult" element
         */
        public org.tempuri.FtDetailObj getGetFTFullDetailsResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.FtDetailObj target = null;
                target = (org.tempuri.FtDetailObj)get_store().find_element_user(GETFTFULLDETAILSRESULT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "getFTFullDetailsResult" element
         */
        public boolean isSetGetFTFullDetailsResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(GETFTFULLDETAILSRESULT$0) != 0;
            }
        }
        
        /**
         * Sets the "getFTFullDetailsResult" element
         */
        public void setGetFTFullDetailsResult(org.tempuri.FtDetailObj getFTFullDetailsResult)
        {
            generatedSetterHelperImpl(getFTFullDetailsResult, GETFTFULLDETAILSRESULT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
        }
        
        /**
         * Appends and returns a new empty "getFTFullDetailsResult" element
         */
        public org.tempuri.FtDetailObj addNewGetFTFullDetailsResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.FtDetailObj target = null;
                target = (org.tempuri.FtDetailObj)get_store().add_element_user(GETFTFULLDETAILSRESULT$0);
                return target;
            }
        }
        
        /**
         * Unsets the "getFTFullDetailsResult" element
         */
        public void unsetGetFTFullDetailsResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(GETFTFULLDETAILSRESULT$0, 0);
            }
        }
    }
}
