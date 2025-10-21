/*
 * XML Type:  AcctStmtListType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * An XML AcctStmtListType(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping).
 *
 * This is a complex type.
 */
public class AcctStmtListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtListType
{
    private static final long serialVersionUID = 1L;
    
    public AcctStmtListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTSTMT$0 = 
        new javax.xml.namespace.QName("", "AcctStmt");
    
    
    /**
     * Gets array of all "AcctStmt" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_5.transactions.AccountTransactionType[] getAcctStmtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ACCTSTMT$0, targetList);
            com.cibeg.www.esb.financial.objects.v5_5.transactions.AccountTransactionType[] result = new com.cibeg.www.esb.financial.objects.v5_5.transactions.AccountTransactionType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "AcctStmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.transactions.AccountTransactionType getAcctStmtArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.transactions.AccountTransactionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.transactions.AccountTransactionType)get_store().find_element_user(ACCTSTMT$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "AcctStmt" element
     */
    public int sizeOfAcctStmtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTSTMT$0);
        }
    }
    
    /**
     * Sets array of all "AcctStmt" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setAcctStmtArray(com.cibeg.www.esb.financial.objects.v5_5.transactions.AccountTransactionType[] acctStmtArray)
    {
        check_orphaned();
        arraySetterHelper(acctStmtArray, ACCTSTMT$0);
    }
    
    /**
     * Sets ith "AcctStmt" element
     */
    public void setAcctStmtArray(int i, com.cibeg.www.esb.financial.objects.v5_5.transactions.AccountTransactionType acctStmt)
    {
        generatedSetterHelperImpl(acctStmt, ACCTSTMT$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AcctStmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.transactions.AccountTransactionType insertNewAcctStmt(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.transactions.AccountTransactionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.transactions.AccountTransactionType)get_store().insert_element_user(ACCTSTMT$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AcctStmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.transactions.AccountTransactionType addNewAcctStmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.transactions.AccountTransactionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.transactions.AccountTransactionType)get_store().add_element_user(ACCTSTMT$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "AcctStmt" element
     */
    public void removeAcctStmt(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTSTMT$0, i);
        }
    }
}
