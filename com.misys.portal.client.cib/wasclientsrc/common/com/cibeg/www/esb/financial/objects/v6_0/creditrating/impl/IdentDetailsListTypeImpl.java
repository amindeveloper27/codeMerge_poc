/*
 * XML Type:  IdentDetailsListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.creditrating.IdentDetailsListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.creditrating.impl;
/**
 * An XML IdentDetailsListType(@http://www.cibeg.com/esb/financial/objects/v6.0/creditrating).
 *
 * This is a complex type.
 */
public class IdentDetailsListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.creditrating.IdentDetailsListType
{
    private static final long serialVersionUID = 1L;
    
    public IdentDetailsListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName IDENTIFICATION$0 = 
        new javax.xml.namespace.QName("", "Identification");
    
    
    /**
     * Gets array of all "Identification" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.IdentDetailsType[] getIdentificationArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(IDENTIFICATION$0, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.IdentDetailsType[] result = new com.cibeg.www.esb.financial.objects.v6_0.creditrating.IdentDetailsType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Identification" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.IdentDetailsType getIdentificationArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.IdentDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.IdentDetailsType)get_store().find_element_user(IDENTIFICATION$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Identification" element
     */
    public int sizeOfIdentificationArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(IDENTIFICATION$0);
        }
    }
    
    /**
     * Sets array of all "Identification" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setIdentificationArray(com.cibeg.www.esb.financial.objects.v6_0.creditrating.IdentDetailsType[] identificationArray)
    {
        check_orphaned();
        arraySetterHelper(identificationArray, IDENTIFICATION$0);
    }
    
    /**
     * Sets ith "Identification" element
     */
    public void setIdentificationArray(int i, com.cibeg.www.esb.financial.objects.v6_0.creditrating.IdentDetailsType identification)
    {
        generatedSetterHelperImpl(identification, IDENTIFICATION$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Identification" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.IdentDetailsType insertNewIdentification(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.IdentDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.IdentDetailsType)get_store().insert_element_user(IDENTIFICATION$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Identification" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.IdentDetailsType addNewIdentification()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.IdentDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.IdentDetailsType)get_store().add_element_user(IDENTIFICATION$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "Identification" element
     */
    public void removeIdentification(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(IDENTIFICATION$0, i);
        }
    }
}
