/*
 * XML Type:  SurrogateListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.creditrating.impl;
/**
 * An XML SurrogateListType(@http://www.cibeg.com/esb/financial/objects/v5.5/creditrating).
 *
 * This is a complex type.
 */
public class SurrogateListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateListType
{
    private static final long serialVersionUID = 1L;
    
    public SurrogateListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SURROGATE$0 = 
        new javax.xml.namespace.QName("", "Surrogate");
    
    
    /**
     * Gets array of all "Surrogate" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateType[] getSurrogateArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SURROGATE$0, targetList);
            com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateType[] result = new com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Surrogate" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateType getSurrogateArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateType)get_store().find_element_user(SURROGATE$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Surrogate" element
     */
    public int sizeOfSurrogateArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SURROGATE$0);
        }
    }
    
    /**
     * Sets array of all "Surrogate" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setSurrogateArray(com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateType[] surrogateArray)
    {
        check_orphaned();
        arraySetterHelper(surrogateArray, SURROGATE$0);
    }
    
    /**
     * Sets ith "Surrogate" element
     */
    public void setSurrogateArray(int i, com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateType surrogate)
    {
        generatedSetterHelperImpl(surrogate, SURROGATE$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Surrogate" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateType insertNewSurrogate(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateType)get_store().insert_element_user(SURROGATE$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Surrogate" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateType addNewSurrogate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateType)get_store().add_element_user(SURROGATE$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "Surrogate" element
     */
    public void removeSurrogate(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SURROGATE$0, i);
        }
    }
}
