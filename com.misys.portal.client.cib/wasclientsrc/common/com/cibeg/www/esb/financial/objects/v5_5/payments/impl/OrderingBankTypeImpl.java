/*
 * XML Type:  OrderingBankType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.payments.OrderingBankType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.payments.impl;
/**
 * An XML OrderingBankType(@http://www.cibeg.com/esb/financial/objects/v5.5/payments).
 *
 * This is a complex type.
 */
public class OrderingBankTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.payments.OrderingBankType
{
    private static final long serialVersionUID = 1L;
    
    public OrderingBankTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ORDERINGCUSTOMERBANK$0 = 
        new javax.xml.namespace.QName("", "OrderingCustomerBank");
    
    
    /**
     * Gets array of all "OrderingCustomerBank" elements
     */
    public java.lang.String[] getOrderingCustomerBankArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ORDERINGCUSTOMERBANK$0, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "OrderingCustomerBank" element
     */
    public java.lang.String getOrderingCustomerBankArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERINGCUSTOMERBANK$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "OrderingCustomerBank" elements
     */
    public org.apache.xmlbeans.XmlString[] xgetOrderingCustomerBankArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ORDERINGCUSTOMERBANK$0, targetList);
            org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "OrderingCustomerBank" element
     */
    public org.apache.xmlbeans.XmlString xgetOrderingCustomerBankArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ORDERINGCUSTOMERBANK$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "OrderingCustomerBank" element
     */
    public int sizeOfOrderingCustomerBankArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORDERINGCUSTOMERBANK$0);
        }
    }
    
    /**
     * Sets array of all "OrderingCustomerBank" element
     */
    public void setOrderingCustomerBankArray(java.lang.String[] orderingCustomerBankArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(orderingCustomerBankArray, ORDERINGCUSTOMERBANK$0);
        }
    }
    
    /**
     * Sets ith "OrderingCustomerBank" element
     */
    public void setOrderingCustomerBankArray(int i, java.lang.String orderingCustomerBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERINGCUSTOMERBANK$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(orderingCustomerBank);
        }
    }
    
    /**
     * Sets (as xml) array of all "OrderingCustomerBank" element
     */
    public void xsetOrderingCustomerBankArray(org.apache.xmlbeans.XmlString[]orderingCustomerBankArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(orderingCustomerBankArray, ORDERINGCUSTOMERBANK$0);
        }
    }
    
    /**
     * Sets (as xml) ith "OrderingCustomerBank" element
     */
    public void xsetOrderingCustomerBankArray(int i, org.apache.xmlbeans.XmlString orderingCustomerBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ORDERINGCUSTOMERBANK$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(orderingCustomerBank);
        }
    }
    
    /**
     * Inserts the value as the ith "OrderingCustomerBank" element
     */
    public void insertOrderingCustomerBank(int i, java.lang.String orderingCustomerBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(ORDERINGCUSTOMERBANK$0, i);
            target.setStringValue(orderingCustomerBank);
        }
    }
    
    /**
     * Appends the value as the last "OrderingCustomerBank" element
     */
    public void addOrderingCustomerBank(java.lang.String orderingCustomerBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERINGCUSTOMERBANK$0);
            target.setStringValue(orderingCustomerBank);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "OrderingCustomerBank" element
     */
    public org.apache.xmlbeans.XmlString insertNewOrderingCustomerBank(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(ORDERINGCUSTOMERBANK$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "OrderingCustomerBank" element
     */
    public org.apache.xmlbeans.XmlString addNewOrderingCustomerBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ORDERINGCUSTOMERBANK$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "OrderingCustomerBank" element
     */
    public void removeOrderingCustomerBank(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORDERINGCUSTOMERBANK$0, i);
        }
    }
}
