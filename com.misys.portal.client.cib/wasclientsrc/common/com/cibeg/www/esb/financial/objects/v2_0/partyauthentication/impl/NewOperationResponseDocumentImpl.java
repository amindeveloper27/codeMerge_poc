/*
 * An XML document type.
 * Localname: NewOperationResponse
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.impl;
/**
 * A document containing one NewOperationResponse(@http://www.cibeg.com/esb/financial/objects/v2.0/partyauthentication) element.
 *
 * This is a complex type.
 */
public class NewOperationResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationResponseDocument
{
    
    public NewOperationResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NEWOPERATIONRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v2.0/partyauthentication", "NewOperationResponse");
    
    
    /**
     * Gets the "NewOperationResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationResponseDocument.NewOperationResponse getNewOperationResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationResponseDocument.NewOperationResponse target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationResponseDocument.NewOperationResponse)get_store().find_element_user(NEWOPERATIONRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "NewOperationResponse" element
     */
    public void setNewOperationResponse(com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationResponseDocument.NewOperationResponse newOperationResponse)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationResponseDocument.NewOperationResponse target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationResponseDocument.NewOperationResponse)get_store().find_element_user(NEWOPERATIONRESPONSE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationResponseDocument.NewOperationResponse)get_store().add_element_user(NEWOPERATIONRESPONSE$0);
            }
            target.set(newOperationResponse);
        }
    }
    
    /**
     * Appends and returns a new empty "NewOperationResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationResponseDocument.NewOperationResponse addNewNewOperationResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationResponseDocument.NewOperationResponse target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationResponseDocument.NewOperationResponse)get_store().add_element_user(NEWOPERATIONRESPONSE$0);
            return target;
        }
    }
    /**
     * An XML NewOperationResponse(@http://www.cibeg.com/esb/financial/objects/v2.0/partyauthentication).
     *
     * This is a complex type.
     */
    public static class NewOperationResponseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationResponseDocument.NewOperationResponse
    {
        
        public NewOperationResponseImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName OUT$0 = 
            new javax.xml.namespace.QName("", "out");
        
        
        /**
         * Gets the "out" element
         */
        public java.lang.String getOut()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OUT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "out" element
         */
        public org.apache.xmlbeans.XmlString xgetOut()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OUT$0, 0);
                return target;
            }
        }
        
        /**
         * Sets the "out" element
         */
        public void setOut(java.lang.String out)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OUT$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OUT$0);
                }
                target.setStringValue(out);
            }
        }
        
        /**
         * Sets (as xml) the "out" element
         */
        public void xsetOut(org.apache.xmlbeans.XmlString out)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OUT$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OUT$0);
                }
                target.set(out);
            }
        }
    }
}
