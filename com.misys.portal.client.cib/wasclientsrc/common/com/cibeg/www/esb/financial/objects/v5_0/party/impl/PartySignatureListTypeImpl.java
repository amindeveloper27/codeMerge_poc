/*
 * XML Type:  PartySignatureListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.party.PartySignatureListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.party.impl;
/**
 * An XML PartySignatureListType(@http://www.cibeg.com/esb/financial/objects/v5.0/party).
 *
 * This is a complex type.
 */
public class PartySignatureListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.party.PartySignatureListType
{
    private static final long serialVersionUID = 1L;
    
    public PartySignatureListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SIGNATUREURI$0 = 
        new javax.xml.namespace.QName("", "SignatureURI");
    
    
    /**
     * Gets array of all "SignatureURI" elements
     */
    public java.lang.String[] getSignatureURIArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SIGNATUREURI$0, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "SignatureURI" element
     */
    public java.lang.String getSignatureURIArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SIGNATUREURI$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "SignatureURI" elements
     */
    public org.apache.xmlbeans.XmlString[] xgetSignatureURIArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SIGNATUREURI$0, targetList);
            org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "SignatureURI" element
     */
    public org.apache.xmlbeans.XmlString xgetSignatureURIArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SIGNATUREURI$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "SignatureURI" element
     */
    public int sizeOfSignatureURIArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SIGNATUREURI$0);
        }
    }
    
    /**
     * Sets array of all "SignatureURI" element
     */
    public void setSignatureURIArray(java.lang.String[] signatureURIArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(signatureURIArray, SIGNATUREURI$0);
        }
    }
    
    /**
     * Sets ith "SignatureURI" element
     */
    public void setSignatureURIArray(int i, java.lang.String signatureURI)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SIGNATUREURI$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(signatureURI);
        }
    }
    
    /**
     * Sets (as xml) array of all "SignatureURI" element
     */
    public void xsetSignatureURIArray(org.apache.xmlbeans.XmlString[]signatureURIArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(signatureURIArray, SIGNATUREURI$0);
        }
    }
    
    /**
     * Sets (as xml) ith "SignatureURI" element
     */
    public void xsetSignatureURIArray(int i, org.apache.xmlbeans.XmlString signatureURI)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SIGNATUREURI$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(signatureURI);
        }
    }
    
    /**
     * Inserts the value as the ith "SignatureURI" element
     */
    public void insertSignatureURI(int i, java.lang.String signatureURI)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(SIGNATUREURI$0, i);
            target.setStringValue(signatureURI);
        }
    }
    
    /**
     * Appends the value as the last "SignatureURI" element
     */
    public void addSignatureURI(java.lang.String signatureURI)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SIGNATUREURI$0);
            target.setStringValue(signatureURI);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SignatureURI" element
     */
    public org.apache.xmlbeans.XmlString insertNewSignatureURI(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(SIGNATUREURI$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SignatureURI" element
     */
    public org.apache.xmlbeans.XmlString addNewSignatureURI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SIGNATUREURI$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "SignatureURI" element
     */
    public void removeSignatureURI(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SIGNATUREURI$0, i);
        }
    }
}
