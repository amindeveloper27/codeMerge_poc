/*
 * XML Type:  ReceiverBankType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.payments.impl;
/**
 * An XML ReceiverBankType(@http://www.cibeg.com/esb/financial/objects/v7.0/payments).
 *
 * This is a complex type.
 */
public class ReceiverBankTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.payments.ReceiverBankType
{
    private static final long serialVersionUID = 1L;
    
    public ReceiverBankTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RECEIVERCORRESPONDENTBANK$0 = 
        new javax.xml.namespace.QName("", "ReceiverCorrespondentBank");
    
    
    /**
     * Gets array of all "ReceiverCorrespondentBank" elements
     */
    public java.lang.String[] getReceiverCorrespondentBankArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(RECEIVERCORRESPONDENTBANK$0, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "ReceiverCorrespondentBank" element
     */
    public java.lang.String getReceiverCorrespondentBankArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECEIVERCORRESPONDENTBANK$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "ReceiverCorrespondentBank" elements
     */
    public org.apache.xmlbeans.XmlString[] xgetReceiverCorrespondentBankArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(RECEIVERCORRESPONDENTBANK$0, targetList);
            org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "ReceiverCorrespondentBank" element
     */
    public org.apache.xmlbeans.XmlString xgetReceiverCorrespondentBankArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RECEIVERCORRESPONDENTBANK$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "ReceiverCorrespondentBank" element
     */
    public int sizeOfReceiverCorrespondentBankArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RECEIVERCORRESPONDENTBANK$0);
        }
    }
    
    /**
     * Sets array of all "ReceiverCorrespondentBank" element
     */
    public void setReceiverCorrespondentBankArray(java.lang.String[] receiverCorrespondentBankArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(receiverCorrespondentBankArray, RECEIVERCORRESPONDENTBANK$0);
        }
    }
    
    /**
     * Sets ith "ReceiverCorrespondentBank" element
     */
    public void setReceiverCorrespondentBankArray(int i, java.lang.String receiverCorrespondentBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECEIVERCORRESPONDENTBANK$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(receiverCorrespondentBank);
        }
    }
    
    /**
     * Sets (as xml) array of all "ReceiverCorrespondentBank" element
     */
    public void xsetReceiverCorrespondentBankArray(org.apache.xmlbeans.XmlString[]receiverCorrespondentBankArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(receiverCorrespondentBankArray, RECEIVERCORRESPONDENTBANK$0);
        }
    }
    
    /**
     * Sets (as xml) ith "ReceiverCorrespondentBank" element
     */
    public void xsetReceiverCorrespondentBankArray(int i, org.apache.xmlbeans.XmlString receiverCorrespondentBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RECEIVERCORRESPONDENTBANK$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(receiverCorrespondentBank);
        }
    }
    
    /**
     * Inserts the value as the ith "ReceiverCorrespondentBank" element
     */
    public void insertReceiverCorrespondentBank(int i, java.lang.String receiverCorrespondentBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(RECEIVERCORRESPONDENTBANK$0, i);
            target.setStringValue(receiverCorrespondentBank);
        }
    }
    
    /**
     * Appends the value as the last "ReceiverCorrespondentBank" element
     */
    public void addReceiverCorrespondentBank(java.lang.String receiverCorrespondentBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RECEIVERCORRESPONDENTBANK$0);
            target.setStringValue(receiverCorrespondentBank);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ReceiverCorrespondentBank" element
     */
    public org.apache.xmlbeans.XmlString insertNewReceiverCorrespondentBank(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(RECEIVERCORRESPONDENTBANK$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ReceiverCorrespondentBank" element
     */
    public org.apache.xmlbeans.XmlString addNewReceiverCorrespondentBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RECEIVERCORRESPONDENTBANK$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "ReceiverCorrespondentBank" element
     */
    public void removeReceiverCorrespondentBank(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RECEIVERCORRESPONDENTBANK$0, i);
        }
    }
}
