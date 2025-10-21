/*
 * XML Type:  RetrieveFinancialPositionTrackingResponseType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * An XML RetrieveFinancialPositionTrackingResponseType(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping).
 *
 * This is a complex type.
 */
public class RetrieveFinancialPositionTrackingResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingResponseType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveFinancialPositionTrackingResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDMOVEMENTLIST$0 = 
        new javax.xml.namespace.QName("", "CardMovementList");
    private static final javax.xml.namespace.QName MUTUALFUNDMOVEMENTLIST$2 = 
        new javax.xml.namespace.QName("", "MutualFundMovementList");
    
    
    /**
     * Gets array of all "CardMovementList" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_5.transactions.CardTransactionType[] getCardMovementListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CARDMOVEMENTLIST$0, targetList);
            com.cibeg.www.esb.financial.objects.v5_5.transactions.CardTransactionType[] result = new com.cibeg.www.esb.financial.objects.v5_5.transactions.CardTransactionType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CardMovementList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.transactions.CardTransactionType getCardMovementListArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.transactions.CardTransactionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.transactions.CardTransactionType)get_store().find_element_user(CARDMOVEMENTLIST$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CardMovementList" element
     */
    public int sizeOfCardMovementListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDMOVEMENTLIST$0);
        }
    }
    
    /**
     * Sets array of all "CardMovementList" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setCardMovementListArray(com.cibeg.www.esb.financial.objects.v5_5.transactions.CardTransactionType[] cardMovementListArray)
    {
        check_orphaned();
        arraySetterHelper(cardMovementListArray, CARDMOVEMENTLIST$0);
    }
    
    /**
     * Sets ith "CardMovementList" element
     */
    public void setCardMovementListArray(int i, com.cibeg.www.esb.financial.objects.v5_5.transactions.CardTransactionType cardMovementList)
    {
        generatedSetterHelperImpl(cardMovementList, CARDMOVEMENTLIST$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CardMovementList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.transactions.CardTransactionType insertNewCardMovementList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.transactions.CardTransactionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.transactions.CardTransactionType)get_store().insert_element_user(CARDMOVEMENTLIST$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CardMovementList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.transactions.CardTransactionType addNewCardMovementList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.transactions.CardTransactionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.transactions.CardTransactionType)get_store().add_element_user(CARDMOVEMENTLIST$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "CardMovementList" element
     */
    public void removeCardMovementList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDMOVEMENTLIST$0, i);
        }
    }
    
    /**
     * Gets array of all "MutualFundMovementList" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_5.transactions.MutualFundTransactionType[] getMutualFundMovementListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(MUTUALFUNDMOVEMENTLIST$2, targetList);
            com.cibeg.www.esb.financial.objects.v5_5.transactions.MutualFundTransactionType[] result = new com.cibeg.www.esb.financial.objects.v5_5.transactions.MutualFundTransactionType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "MutualFundMovementList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.transactions.MutualFundTransactionType getMutualFundMovementListArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.transactions.MutualFundTransactionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.transactions.MutualFundTransactionType)get_store().find_element_user(MUTUALFUNDMOVEMENTLIST$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "MutualFundMovementList" element
     */
    public int sizeOfMutualFundMovementListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MUTUALFUNDMOVEMENTLIST$2);
        }
    }
    
    /**
     * Sets array of all "MutualFundMovementList" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setMutualFundMovementListArray(com.cibeg.www.esb.financial.objects.v5_5.transactions.MutualFundTransactionType[] mutualFundMovementListArray)
    {
        check_orphaned();
        arraySetterHelper(mutualFundMovementListArray, MUTUALFUNDMOVEMENTLIST$2);
    }
    
    /**
     * Sets ith "MutualFundMovementList" element
     */
    public void setMutualFundMovementListArray(int i, com.cibeg.www.esb.financial.objects.v5_5.transactions.MutualFundTransactionType mutualFundMovementList)
    {
        generatedSetterHelperImpl(mutualFundMovementList, MUTUALFUNDMOVEMENTLIST$2, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "MutualFundMovementList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.transactions.MutualFundTransactionType insertNewMutualFundMovementList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.transactions.MutualFundTransactionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.transactions.MutualFundTransactionType)get_store().insert_element_user(MUTUALFUNDMOVEMENTLIST$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "MutualFundMovementList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.transactions.MutualFundTransactionType addNewMutualFundMovementList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.transactions.MutualFundTransactionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.transactions.MutualFundTransactionType)get_store().add_element_user(MUTUALFUNDMOVEMENTLIST$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "MutualFundMovementList" element
     */
    public void removeMutualFundMovementList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MUTUALFUNDMOVEMENTLIST$2, i);
        }
    }
}
