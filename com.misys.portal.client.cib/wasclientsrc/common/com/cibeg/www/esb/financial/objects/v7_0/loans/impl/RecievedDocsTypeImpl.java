/*
 * XML Type:  RecievedDocsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.loans.RecievedDocsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.loans.impl;
/**
 * An XML RecievedDocsType(@http://www.cibeg.com/esb/financial/objects/v7.0/loans).
 *
 * This is a complex type.
 */
public class RecievedDocsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.loans.RecievedDocsType
{
    private static final long serialVersionUID = 1L;
    
    public RecievedDocsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DOCUMENT$0 = 
        new javax.xml.namespace.QName("", "Document");
    
    
    /**
     * Gets array of all "Document" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.loans.DocumentType[] getDocumentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(DOCUMENT$0, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.loans.DocumentType[] result = new com.cibeg.www.esb.financial.objects.v7_0.loans.DocumentType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Document" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.loans.DocumentType getDocumentArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.loans.DocumentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.loans.DocumentType)get_store().find_element_user(DOCUMENT$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Document" element
     */
    public int sizeOfDocumentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DOCUMENT$0);
        }
    }
    
    /**
     * Sets array of all "Document" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setDocumentArray(com.cibeg.www.esb.financial.objects.v7_0.loans.DocumentType[] documentArray)
    {
        check_orphaned();
        arraySetterHelper(documentArray, DOCUMENT$0);
    }
    
    /**
     * Sets ith "Document" element
     */
    public void setDocumentArray(int i, com.cibeg.www.esb.financial.objects.v7_0.loans.DocumentType document)
    {
        generatedSetterHelperImpl(document, DOCUMENT$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Document" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.loans.DocumentType insertNewDocument(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.loans.DocumentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.loans.DocumentType)get_store().insert_element_user(DOCUMENT$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Document" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.loans.DocumentType addNewDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.loans.DocumentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.loans.DocumentType)get_store().add_element_user(DOCUMENT$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "Document" element
     */
    public void removeDocument(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DOCUMENT$0, i);
        }
    }
}
