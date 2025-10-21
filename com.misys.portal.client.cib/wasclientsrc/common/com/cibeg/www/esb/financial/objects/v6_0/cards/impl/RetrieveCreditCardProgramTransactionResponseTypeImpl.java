/*
 * XML Type:  RetrieveCreditCardProgramTransactionResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardProgramTransactionResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cards.impl;
/**
 * An XML RetrieveCreditCardProgramTransactionResponseType(@http://www.cibeg.com/esb/financial/objects/v6.0/cards).
 *
 * This is a complex type.
 */
public class RetrieveCreditCardProgramTransactionResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardProgramTransactionResponseType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveCreditCardProgramTransactionResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRANSACTIONLIST$0 = 
        new javax.xml.namespace.QName("", "TransactionList");
    
    
    /**
     * Gets array of all "TransactionList" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.TransactionListType[] getTransactionListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(TRANSACTIONLIST$0, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.cards.TransactionListType[] result = new com.cibeg.www.esb.financial.objects.v6_0.cards.TransactionListType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "TransactionList" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.TransactionListType getTransactionListArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.TransactionListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.TransactionListType)get_store().find_element_user(TRANSACTIONLIST$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "TransactionList" element
     */
    public int sizeOfTransactionListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRANSACTIONLIST$0);
        }
    }
    
    /**
     * Sets array of all "TransactionList" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setTransactionListArray(com.cibeg.www.esb.financial.objects.v6_0.cards.TransactionListType[] transactionListArray)
    {
        check_orphaned();
        arraySetterHelper(transactionListArray, TRANSACTIONLIST$0);
    }
    
    /**
     * Sets ith "TransactionList" element
     */
    public void setTransactionListArray(int i, com.cibeg.www.esb.financial.objects.v6_0.cards.TransactionListType transactionList)
    {
        generatedSetterHelperImpl(transactionList, TRANSACTIONLIST$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "TransactionList" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.TransactionListType insertNewTransactionList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.TransactionListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.TransactionListType)get_store().insert_element_user(TRANSACTIONLIST$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "TransactionList" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.TransactionListType addNewTransactionList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.TransactionListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.TransactionListType)get_store().add_element_user(TRANSACTIONLIST$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "TransactionList" element
     */
    public void removeTransactionList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRANSACTIONLIST$0, i);
        }
    }
}
