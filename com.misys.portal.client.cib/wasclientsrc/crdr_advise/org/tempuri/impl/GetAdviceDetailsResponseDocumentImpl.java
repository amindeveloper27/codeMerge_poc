/*
 * An XML document type.
 * Localname: getAdviceDetailsResponse
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.GetAdviceDetailsResponseDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one getAdviceDetailsResponse(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class GetAdviceDetailsResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.GetAdviceDetailsResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public GetAdviceDetailsResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName GETADVICEDETAILSRESPONSE$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "getAdviceDetailsResponse");
    
    
    /**
     * Gets the "getAdviceDetailsResponse" element
     */
    public org.tempuri.GetAdviceDetailsResponseDocument.GetAdviceDetailsResponse getGetAdviceDetailsResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.GetAdviceDetailsResponseDocument.GetAdviceDetailsResponse target = null;
            target = (org.tempuri.GetAdviceDetailsResponseDocument.GetAdviceDetailsResponse)get_store().find_element_user(GETADVICEDETAILSRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "getAdviceDetailsResponse" element
     */
    public void setGetAdviceDetailsResponse(org.tempuri.GetAdviceDetailsResponseDocument.GetAdviceDetailsResponse getAdviceDetailsResponse)
    {
        generatedSetterHelperImpl(getAdviceDetailsResponse, GETADVICEDETAILSRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "getAdviceDetailsResponse" element
     */
    public org.tempuri.GetAdviceDetailsResponseDocument.GetAdviceDetailsResponse addNewGetAdviceDetailsResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.GetAdviceDetailsResponseDocument.GetAdviceDetailsResponse target = null;
            target = (org.tempuri.GetAdviceDetailsResponseDocument.GetAdviceDetailsResponse)get_store().add_element_user(GETADVICEDETAILSRESPONSE$0);
            return target;
        }
    }
    /**
     * An XML getAdviceDetailsResponse(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class GetAdviceDetailsResponseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.GetAdviceDetailsResponseDocument.GetAdviceDetailsResponse
    {
        private static final long serialVersionUID = 1L;
        
        public GetAdviceDetailsResponseImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName GETADVICEDETAILSRESULT$0 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "getAdviceDetailsResult");
        
        
        /**
         * Gets the "getAdviceDetailsResult" element
         */
        public org.tempuri.AdviseDetailsObj getGetAdviceDetailsResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.AdviseDetailsObj target = null;
                target = (org.tempuri.AdviseDetailsObj)get_store().find_element_user(GETADVICEDETAILSRESULT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "getAdviceDetailsResult" element
         */
        public boolean isSetGetAdviceDetailsResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(GETADVICEDETAILSRESULT$0) != 0;
            }
        }
        
        /**
         * Sets the "getAdviceDetailsResult" element
         */
        public void setGetAdviceDetailsResult(org.tempuri.AdviseDetailsObj getAdviceDetailsResult)
        {
            generatedSetterHelperImpl(getAdviceDetailsResult, GETADVICEDETAILSRESULT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
        }
        
        /**
         * Appends and returns a new empty "getAdviceDetailsResult" element
         */
        public org.tempuri.AdviseDetailsObj addNewGetAdviceDetailsResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.AdviseDetailsObj target = null;
                target = (org.tempuri.AdviseDetailsObj)get_store().add_element_user(GETADVICEDETAILSRESULT$0);
                return target;
            }
        }
        
        /**
         * Unsets the "getAdviceDetailsResult" element
         */
        public void unsetGetAdviceDetailsResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(GETADVICEDETAILSRESULT$0, 0);
            }
        }
    }
}
