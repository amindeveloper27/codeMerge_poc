/*
 * XML Type:  BankToBankInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/corprateloans
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.corprateloans.BankToBankInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.corprateloans.impl;
/**
 * An XML BankToBankInfoType(@http://www.cibeg.com/esb/financial/objects/v7.0/corprateloans).
 *
 * This is a complex type.
 */
public class BankToBankInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.corprateloans.BankToBankInfoType
{
    private static final long serialVersionUID = 1L;
    
    public BankToBankInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName MEMO$0 = 
        new javax.xml.namespace.QName("", "Memo");
    
    
    /**
     * Gets array of all "Memo" elements
     */
    public java.lang.String[] getMemoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(MEMO$0, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "Memo" element
     */
    public java.lang.String getMemoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "Memo" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] xgetMemoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(MEMO$0, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "Memo" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetMemoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(MEMO$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Memo" element
     */
    public int sizeOfMemoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MEMO$0);
        }
    }
    
    /**
     * Sets array of all "Memo" element
     */
    public void setMemoArray(java.lang.String[] memoArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(memoArray, MEMO$0);
        }
    }
    
    /**
     * Sets ith "Memo" element
     */
    public void setMemoArray(int i, java.lang.String memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(memo);
        }
    }
    
    /**
     * Sets (as xml) array of all "Memo" element
     */
    public void xsetMemoArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[]memoArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(memoArray, MEMO$0);
        }
    }
    
    /**
     * Sets (as xml) ith "Memo" element
     */
    public void xsetMemoArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(MEMO$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(memo);
        }
    }
    
    /**
     * Inserts the value as the ith "Memo" element
     */
    public void insertMemo(int i, java.lang.String memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(MEMO$0, i);
            target.setStringValue(memo);
        }
    }
    
    /**
     * Appends the value as the last "Memo" element
     */
    public void addMemo(java.lang.String memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMO$0);
            target.setStringValue(memo);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Memo" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type insertNewMemo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().insert_element_user(MEMO$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Memo" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type addNewMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(MEMO$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "Memo" element
     */
    public void removeMemo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MEMO$0, i);
        }
    }
}
