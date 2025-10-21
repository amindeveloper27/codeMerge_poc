/*
 * XML Type:  ChequesListType
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/chequeprocessing
 * Java type: com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.ChequesListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.impl;
/**
 * An XML ChequesListType(@http://www.cibeg.com/esb/financial/services/v6.0/chequeprocessing).
 *
 * This is a complex type.
 */
public class ChequesListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.ChequesListType
{
    private static final long serialVersionUID = 1L;
    
    public ChequesListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CHEQUEINFODETAILS$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/chequeprocessing", "ChequeInfoDetails");
    
    
    /**
     * Gets array of all "ChequeInfoDetails" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType[] getChequeInfoDetailsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CHEQUEINFODETAILS$0, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType[] result = new com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "ChequeInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType getChequeInfoDetailsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType)get_store().find_element_user(CHEQUEINFODETAILS$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "ChequeInfoDetails" element
     */
    public int sizeOfChequeInfoDetailsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHEQUEINFODETAILS$0);
        }
    }
    
    /**
     * Sets array of all "ChequeInfoDetails" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setChequeInfoDetailsArray(com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType[] chequeInfoDetailsArray)
    {
        check_orphaned();
        arraySetterHelper(chequeInfoDetailsArray, CHEQUEINFODETAILS$0);
    }
    
    /**
     * Sets ith "ChequeInfoDetails" element
     */
    public void setChequeInfoDetailsArray(int i, com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType chequeInfoDetails)
    {
        generatedSetterHelperImpl(chequeInfoDetails, CHEQUEINFODETAILS$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ChequeInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType insertNewChequeInfoDetails(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType)get_store().insert_element_user(CHEQUEINFODETAILS$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ChequeInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType addNewChequeInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType)get_store().add_element_user(CHEQUEINFODETAILS$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "ChequeInfoDetails" element
     */
    public void removeChequeInfoDetails(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHEQUEINFODETAILS$0, i);
        }
    }
}
