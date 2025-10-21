/*
 * XML Type:  InstalmentListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cards.impl;
/**
 * An XML InstalmentListType(@http://www.cibeg.com/esb/financial/objects/v6.0/cards).
 *
 * This is a complex type.
 */
public class InstalmentListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentListType
{
    private static final long serialVersionUID = 1L;
    
    public InstalmentListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INSTALMENT$0 = 
        new javax.xml.namespace.QName("", "Instalment");
    
    
    /**
     * Gets array of all "Instalment" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentType[] getInstalmentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INSTALMENT$0, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentType[] result = new com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Instalment" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentType getInstalmentArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentType)get_store().find_element_user(INSTALMENT$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Instalment" element
     */
    public int sizeOfInstalmentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSTALMENT$0);
        }
    }
    
    /**
     * Sets array of all "Instalment" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setInstalmentArray(com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentType[] instalmentArray)
    {
        check_orphaned();
        arraySetterHelper(instalmentArray, INSTALMENT$0);
    }
    
    /**
     * Sets ith "Instalment" element
     */
    public void setInstalmentArray(int i, com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentType instalment)
    {
        generatedSetterHelperImpl(instalment, INSTALMENT$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Instalment" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentType insertNewInstalment(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentType)get_store().insert_element_user(INSTALMENT$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Instalment" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentType addNewInstalment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentType)get_store().add_element_user(INSTALMENT$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "Instalment" element
     */
    public void removeInstalment(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSTALMENT$0, i);
        }
    }
}
