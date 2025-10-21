/*
 * An XML document type.
 * Localname: getFTDetailsResponse
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.GetFTDetailsResponseDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one getFTDetailsResponse(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class GetFTDetailsResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.GetFTDetailsResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public GetFTDetailsResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName GETFTDETAILSRESPONSE$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "getFTDetailsResponse");
    
    
    /**
     * Gets the "getFTDetailsResponse" element
     */
    public org.tempuri.GetFTDetailsResponseDocument.GetFTDetailsResponse getGetFTDetailsResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.GetFTDetailsResponseDocument.GetFTDetailsResponse target = null;
            target = (org.tempuri.GetFTDetailsResponseDocument.GetFTDetailsResponse)get_store().find_element_user(GETFTDETAILSRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "getFTDetailsResponse" element
     */
    public void setGetFTDetailsResponse(org.tempuri.GetFTDetailsResponseDocument.GetFTDetailsResponse getFTDetailsResponse)
    {
        generatedSetterHelperImpl(getFTDetailsResponse, GETFTDETAILSRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "getFTDetailsResponse" element
     */
    public org.tempuri.GetFTDetailsResponseDocument.GetFTDetailsResponse addNewGetFTDetailsResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.GetFTDetailsResponseDocument.GetFTDetailsResponse target = null;
            target = (org.tempuri.GetFTDetailsResponseDocument.GetFTDetailsResponse)get_store().add_element_user(GETFTDETAILSRESPONSE$0);
            return target;
        }
    }
    /**
     * An XML getFTDetailsResponse(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class GetFTDetailsResponseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.GetFTDetailsResponseDocument.GetFTDetailsResponse
    {
        private static final long serialVersionUID = 1L;
        
        public GetFTDetailsResponseImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName GETFTDETAILSRESULT$0 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "getFTDetailsResult");
        
        
        /**
         * Gets the "getFTDetailsResult" element
         */
        public org.tempuri.FtObj getGetFTDetailsResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.FtObj target = null;
                target = (org.tempuri.FtObj)get_store().find_element_user(GETFTDETAILSRESULT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "getFTDetailsResult" element
         */
        public boolean isSetGetFTDetailsResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(GETFTDETAILSRESULT$0) != 0;
            }
        }
        
        /**
         * Sets the "getFTDetailsResult" element
         */
        public void setGetFTDetailsResult(org.tempuri.FtObj getFTDetailsResult)
        {
            generatedSetterHelperImpl(getFTDetailsResult, GETFTDETAILSRESULT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
        }
        
        /**
         * Appends and returns a new empty "getFTDetailsResult" element
         */
        public org.tempuri.FtObj addNewGetFTDetailsResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.FtObj target = null;
                target = (org.tempuri.FtObj)get_store().add_element_user(GETFTDETAILSRESULT$0);
                return target;
            }
        }
        
        /**
         * Unsets the "getFTDetailsResult" element
         */
        public void unsetGetFTDetailsResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(GETFTDETAILSRESULT$0, 0);
            }
        }
    }
}
