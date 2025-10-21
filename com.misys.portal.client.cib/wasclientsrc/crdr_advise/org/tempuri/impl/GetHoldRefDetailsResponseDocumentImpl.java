/*
 * An XML document type.
 * Localname: getHoldRefDetailsResponse
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.GetHoldRefDetailsResponseDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one getHoldRefDetailsResponse(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class GetHoldRefDetailsResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.GetHoldRefDetailsResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public GetHoldRefDetailsResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName GETHOLDREFDETAILSRESPONSE$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "getHoldRefDetailsResponse");
    
    
    /**
     * Gets the "getHoldRefDetailsResponse" element
     */
    public org.tempuri.GetHoldRefDetailsResponseDocument.GetHoldRefDetailsResponse getGetHoldRefDetailsResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.GetHoldRefDetailsResponseDocument.GetHoldRefDetailsResponse target = null;
            target = (org.tempuri.GetHoldRefDetailsResponseDocument.GetHoldRefDetailsResponse)get_store().find_element_user(GETHOLDREFDETAILSRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "getHoldRefDetailsResponse" element
     */
    public void setGetHoldRefDetailsResponse(org.tempuri.GetHoldRefDetailsResponseDocument.GetHoldRefDetailsResponse getHoldRefDetailsResponse)
    {
        generatedSetterHelperImpl(getHoldRefDetailsResponse, GETHOLDREFDETAILSRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "getHoldRefDetailsResponse" element
     */
    public org.tempuri.GetHoldRefDetailsResponseDocument.GetHoldRefDetailsResponse addNewGetHoldRefDetailsResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.GetHoldRefDetailsResponseDocument.GetHoldRefDetailsResponse target = null;
            target = (org.tempuri.GetHoldRefDetailsResponseDocument.GetHoldRefDetailsResponse)get_store().add_element_user(GETHOLDREFDETAILSRESPONSE$0);
            return target;
        }
    }
    /**
     * An XML getHoldRefDetailsResponse(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class GetHoldRefDetailsResponseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.GetHoldRefDetailsResponseDocument.GetHoldRefDetailsResponse
    {
        private static final long serialVersionUID = 1L;
        
        public GetHoldRefDetailsResponseImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName GETHOLDREFDETAILSRESULT$0 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "getHoldRefDetailsResult");
        
        
        /**
         * Gets the "getHoldRefDetailsResult" element
         */
        public org.tempuri.HoldObjDetail getGetHoldRefDetailsResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.HoldObjDetail target = null;
                target = (org.tempuri.HoldObjDetail)get_store().find_element_user(GETHOLDREFDETAILSRESULT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "getHoldRefDetailsResult" element
         */
        public boolean isSetGetHoldRefDetailsResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(GETHOLDREFDETAILSRESULT$0) != 0;
            }
        }
        
        /**
         * Sets the "getHoldRefDetailsResult" element
         */
        public void setGetHoldRefDetailsResult(org.tempuri.HoldObjDetail getHoldRefDetailsResult)
        {
            generatedSetterHelperImpl(getHoldRefDetailsResult, GETHOLDREFDETAILSRESULT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
        }
        
        /**
         * Appends and returns a new empty "getHoldRefDetailsResult" element
         */
        public org.tempuri.HoldObjDetail addNewGetHoldRefDetailsResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.HoldObjDetail target = null;
                target = (org.tempuri.HoldObjDetail)get_store().add_element_user(GETHOLDREFDETAILSRESULT$0);
                return target;
            }
        }
        
        /**
         * Unsets the "getHoldRefDetailsResult" element
         */
        public void unsetGetHoldRefDetailsResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(GETHOLDREFDETAILSRESULT$0, 0);
            }
        }
    }
}
