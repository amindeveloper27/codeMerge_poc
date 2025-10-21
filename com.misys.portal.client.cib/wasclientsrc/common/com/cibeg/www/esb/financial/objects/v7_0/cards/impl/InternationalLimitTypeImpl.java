/*
 * XML Type:  InternationalLimitType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.InternationalLimitType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML InternationalLimitType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class InternationalLimitTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.InternationalLimitType
{
    private static final long serialVersionUID = 1L;
    
    public InternationalLimitTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName BALANCE$0 = 
        new javax.xml.namespace.QName("", "Balance");
    
    
    /**
     * Gets array of all "Balance" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType[] getBalanceArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(BALANCE$0, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType[] result = new com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Balance" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType getBalanceArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType)get_store().find_element_user(BALANCE$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Balance" element
     */
    public int sizeOfBalanceArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BALANCE$0);
        }
    }
    
    /**
     * Sets array of all "Balance" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setBalanceArray(com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType[] balanceArray)
    {
        check_orphaned();
        arraySetterHelper(balanceArray, BALANCE$0);
    }
    
    /**
     * Sets ith "Balance" element
     */
    public void setBalanceArray(int i, com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType balance)
    {
        generatedSetterHelperImpl(balance, BALANCE$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Balance" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType insertNewBalance(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType)get_store().insert_element_user(BALANCE$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Balance" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType addNewBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType)get_store().add_element_user(BALANCE$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "Balance" element
     */
    public void removeBalance(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BALANCE$0, i);
        }
    }
}
