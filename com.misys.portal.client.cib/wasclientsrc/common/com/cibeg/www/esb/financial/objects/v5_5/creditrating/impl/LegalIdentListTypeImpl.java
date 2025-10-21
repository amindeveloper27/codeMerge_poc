/*
 * XML Type:  LegalIdentListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.creditrating.impl;
/**
 * An XML LegalIdentListType(@http://www.cibeg.com/esb/financial/objects/v5.5/creditrating).
 *
 * This is a complex type.
 */
public class LegalIdentListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentListType
{
    private static final long serialVersionUID = 1L;
    
    public LegalIdentListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LEGALIDENT$0 = 
        new javax.xml.namespace.QName("", "LegalIdent");
    
    
    /**
     * Gets array of all "LegalIdent" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentType[] getLegalIdentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(LEGALIDENT$0, targetList);
            com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentType[] result = new com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "LegalIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentType getLegalIdentArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentType)get_store().find_element_user(LEGALIDENT$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "LegalIdent" element
     */
    public int sizeOfLegalIdentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALIDENT$0);
        }
    }
    
    /**
     * Sets array of all "LegalIdent" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setLegalIdentArray(com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentType[] legalIdentArray)
    {
        check_orphaned();
        arraySetterHelper(legalIdentArray, LEGALIDENT$0);
    }
    
    /**
     * Sets ith "LegalIdent" element
     */
    public void setLegalIdentArray(int i, com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentType legalIdent)
    {
        generatedSetterHelperImpl(legalIdent, LEGALIDENT$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "LegalIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentType insertNewLegalIdent(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentType)get_store().insert_element_user(LEGALIDENT$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "LegalIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentType addNewLegalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.creditrating.LegalIdentType)get_store().add_element_user(LEGALIDENT$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "LegalIdent" element
     */
    public void removeLegalIdent(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALIDENT$0, i);
        }
    }
}
