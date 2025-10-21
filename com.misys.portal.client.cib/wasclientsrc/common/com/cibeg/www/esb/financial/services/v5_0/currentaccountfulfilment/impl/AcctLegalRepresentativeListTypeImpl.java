/*
 * XML Type:  AcctLegalRepresentativeListType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * An XML AcctLegalRepresentativeListType(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment).
 *
 * This is a complex type.
 */
public class AcctLegalRepresentativeListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeListType
{
    private static final long serialVersionUID = 1L;
    
    public AcctLegalRepresentativeListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LEGALREPRESENTATIVEINFO$0 = 
        new javax.xml.namespace.QName("", "LegalRepresentativeInfo");
    
    
    /**
     * Gets array of all "LegalRepresentativeInfo" elements
     */
    public com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType[] getLegalRepresentativeInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(LEGALREPRESENTATIVEINFO$0, targetList);
            com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType[] result = new com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "LegalRepresentativeInfo" element
     */
    public com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType getLegalRepresentativeInfoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType)get_store().find_element_user(LEGALREPRESENTATIVEINFO$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "LegalRepresentativeInfo" element
     */
    public int sizeOfLegalRepresentativeInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALREPRESENTATIVEINFO$0);
        }
    }
    
    /**
     * Sets array of all "LegalRepresentativeInfo" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setLegalRepresentativeInfoArray(com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType[] legalRepresentativeInfoArray)
    {
        check_orphaned();
        arraySetterHelper(legalRepresentativeInfoArray, LEGALREPRESENTATIVEINFO$0);
    }
    
    /**
     * Sets ith "LegalRepresentativeInfo" element
     */
    public void setLegalRepresentativeInfoArray(int i, com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType legalRepresentativeInfo)
    {
        generatedSetterHelperImpl(legalRepresentativeInfo, LEGALREPRESENTATIVEINFO$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "LegalRepresentativeInfo" element
     */
    public com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType insertNewLegalRepresentativeInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType)get_store().insert_element_user(LEGALREPRESENTATIVEINFO$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "LegalRepresentativeInfo" element
     */
    public com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType addNewLegalRepresentativeInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType)get_store().add_element_user(LEGALREPRESENTATIVEINFO$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "LegalRepresentativeInfo" element
     */
    public void removeLegalRepresentativeInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALREPRESENTATIVEINFO$0, i);
        }
    }
}
