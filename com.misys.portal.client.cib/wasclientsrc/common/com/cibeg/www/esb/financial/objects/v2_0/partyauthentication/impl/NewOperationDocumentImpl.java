/*
 * An XML document type.
 * Localname: NewOperation
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.impl;
/**
 * A document containing one NewOperation(@http://www.cibeg.com/esb/financial/objects/v2.0/partyauthentication) element.
 *
 * This is a complex type.
 */
public class NewOperationDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationDocument
{
    
    public NewOperationDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NEWOPERATION$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v2.0/partyauthentication", "NewOperation");
    
    
    /**
     * Gets the "NewOperation" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationDocument.NewOperation getNewOperation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationDocument.NewOperation target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationDocument.NewOperation)get_store().find_element_user(NEWOPERATION$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "NewOperation" element
     */
    public void setNewOperation(com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationDocument.NewOperation newOperation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationDocument.NewOperation target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationDocument.NewOperation)get_store().find_element_user(NEWOPERATION$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationDocument.NewOperation)get_store().add_element_user(NEWOPERATION$0);
            }
            target.set(newOperation);
        }
    }
    
    /**
     * Appends and returns a new empty "NewOperation" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationDocument.NewOperation addNewNewOperation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationDocument.NewOperation target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationDocument.NewOperation)get_store().add_element_user(NEWOPERATION$0);
            return target;
        }
    }
    /**
     * An XML NewOperation(@http://www.cibeg.com/esb/financial/objects/v2.0/partyauthentication).
     *
     * This is a complex type.
     */
    public static class NewOperationImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.NewOperationDocument.NewOperation
    {
        
        public NewOperationImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName IN$0 = 
            new javax.xml.namespace.QName("", "in");
        
        
        /**
         * Gets the "in" element
         */
        public java.lang.String getIn()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IN$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "in" element
         */
        public org.apache.xmlbeans.XmlString xgetIn()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(IN$0, 0);
                return target;
            }
        }
        
        /**
         * Sets the "in" element
         */
        public void setIn(java.lang.String in)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IN$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(IN$0);
                }
                target.setStringValue(in);
            }
        }
        
        /**
         * Sets (as xml) the "in" element
         */
        public void xsetIn(org.apache.xmlbeans.XmlString in)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(IN$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(IN$0);
                }
                target.set(in);
            }
        }
    }
}
