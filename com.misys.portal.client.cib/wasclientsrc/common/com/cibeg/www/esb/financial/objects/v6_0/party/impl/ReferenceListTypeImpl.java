/*
 * XML Type:  ReferenceListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.ReferenceListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML ReferenceListType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class ReferenceListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.ReferenceListType
{
    private static final long serialVersionUID = 1L;
    
    public ReferenceListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName REFERENCE$0 = 
        new javax.xml.namespace.QName("", "Reference");
    
    
    /**
     * Gets array of all "Reference" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.ReferenceType[] getReferenceArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(REFERENCE$0, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.party.ReferenceType[] result = new com.cibeg.www.esb.financial.objects.v6_0.party.ReferenceType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Reference" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.ReferenceType getReferenceArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.ReferenceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.ReferenceType)get_store().find_element_user(REFERENCE$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Reference" element
     */
    public int sizeOfReferenceArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REFERENCE$0);
        }
    }
    
    /**
     * Sets array of all "Reference" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setReferenceArray(com.cibeg.www.esb.financial.objects.v6_0.party.ReferenceType[] referenceArray)
    {
        check_orphaned();
        arraySetterHelper(referenceArray, REFERENCE$0);
    }
    
    /**
     * Sets ith "Reference" element
     */
    public void setReferenceArray(int i, com.cibeg.www.esb.financial.objects.v6_0.party.ReferenceType reference)
    {
        generatedSetterHelperImpl(reference, REFERENCE$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Reference" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.ReferenceType insertNewReference(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.ReferenceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.ReferenceType)get_store().insert_element_user(REFERENCE$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Reference" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.ReferenceType addNewReference()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.ReferenceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.ReferenceType)get_store().add_element_user(REFERENCE$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "Reference" element
     */
    public void removeReference(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REFERENCE$0, i);
        }
    }
}
