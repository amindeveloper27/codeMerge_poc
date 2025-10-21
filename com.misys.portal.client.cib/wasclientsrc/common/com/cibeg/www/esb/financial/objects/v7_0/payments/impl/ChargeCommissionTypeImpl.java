/*
 * XML Type:  ChargeCommissionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeCommissionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.payments.impl;
/**
 * An XML ChargeCommissionType(@http://www.cibeg.com/esb/financial/objects/v7.0/payments).
 *
 * This is a complex type.
 */
public class ChargeCommissionTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeCommissionType
{
    private static final long serialVersionUID = 1L;
    
    public ChargeCommissionTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName COMMISSIONCODE$0 = 
        new javax.xml.namespace.QName("", "CommissionCode");
    private static final javax.xml.namespace.QName COMMISSIONTYPE$2 = 
        new javax.xml.namespace.QName("", "CommissionType");
    private static final javax.xml.namespace.QName COMMISSIONAMT$4 = 
        new javax.xml.namespace.QName("", "CommissionAmt");
    private static final javax.xml.namespace.QName COMMISSIONRATE$6 = 
        new javax.xml.namespace.QName("", "CommissionRate");
    private static final javax.xml.namespace.QName COMMISSIONFOR$8 = 
        new javax.xml.namespace.QName("", "CommissionFor");
    
    
    /**
     * Gets the "CommissionCode" element
     */
    public java.lang.String getCommissionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONCODE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CommissionCode" element
     */
    public org.apache.xmlbeans.XmlString xgetCommissionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONCODE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "CommissionCode" element
     */
    public boolean isSetCommissionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMISSIONCODE$0) != 0;
        }
    }
    
    /**
     * Sets the "CommissionCode" element
     */
    public void setCommissionCode(java.lang.String commissionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONCODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONCODE$0);
            }
            target.setStringValue(commissionCode);
        }
    }
    
    /**
     * Sets (as xml) the "CommissionCode" element
     */
    public void xsetCommissionCode(org.apache.xmlbeans.XmlString commissionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONCODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COMMISSIONCODE$0);
            }
            target.set(commissionCode);
        }
    }
    
    /**
     * Unsets the "CommissionCode" element
     */
    public void unsetCommissionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMISSIONCODE$0, 0);
        }
    }
    
    /**
     * Gets array of all "CommissionType" elements
     */
    public java.lang.String[] getCommissionTypeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(COMMISSIONTYPE$2, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "CommissionType" element
     */
    public java.lang.String getCommissionTypeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONTYPE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "CommissionType" elements
     */
    public org.apache.xmlbeans.XmlString[] xgetCommissionTypeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(COMMISSIONTYPE$2, targetList);
            org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "CommissionType" element
     */
    public org.apache.xmlbeans.XmlString xgetCommissionTypeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONTYPE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CommissionType" element
     */
    public int sizeOfCommissionTypeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMISSIONTYPE$2);
        }
    }
    
    /**
     * Sets array of all "CommissionType" element
     */
    public void setCommissionTypeArray(java.lang.String[] commissionTypeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(commissionTypeArray, COMMISSIONTYPE$2);
        }
    }
    
    /**
     * Sets ith "CommissionType" element
     */
    public void setCommissionTypeArray(int i, java.lang.String commissionType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONTYPE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(commissionType);
        }
    }
    
    /**
     * Sets (as xml) array of all "CommissionType" element
     */
    public void xsetCommissionTypeArray(org.apache.xmlbeans.XmlString[]commissionTypeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(commissionTypeArray, COMMISSIONTYPE$2);
        }
    }
    
    /**
     * Sets (as xml) ith "CommissionType" element
     */
    public void xsetCommissionTypeArray(int i, org.apache.xmlbeans.XmlString commissionType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONTYPE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(commissionType);
        }
    }
    
    /**
     * Inserts the value as the ith "CommissionType" element
     */
    public void insertCommissionType(int i, java.lang.String commissionType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(COMMISSIONTYPE$2, i);
            target.setStringValue(commissionType);
        }
    }
    
    /**
     * Appends the value as the last "CommissionType" element
     */
    public void addCommissionType(java.lang.String commissionType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONTYPE$2);
            target.setStringValue(commissionType);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CommissionType" element
     */
    public org.apache.xmlbeans.XmlString insertNewCommissionType(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(COMMISSIONTYPE$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CommissionType" element
     */
    public org.apache.xmlbeans.XmlString addNewCommissionType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COMMISSIONTYPE$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "CommissionType" element
     */
    public void removeCommissionType(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMISSIONTYPE$2, i);
        }
    }
    
    /**
     * Gets array of all "CommissionAmt" elements
     */
    public java.lang.String[] getCommissionAmtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(COMMISSIONAMT$4, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "CommissionAmt" element
     */
    public java.lang.String getCommissionAmtArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONAMT$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "CommissionAmt" elements
     */
    public org.apache.xmlbeans.XmlString[] xgetCommissionAmtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(COMMISSIONAMT$4, targetList);
            org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "CommissionAmt" element
     */
    public org.apache.xmlbeans.XmlString xgetCommissionAmtArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONAMT$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CommissionAmt" element
     */
    public int sizeOfCommissionAmtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMISSIONAMT$4);
        }
    }
    
    /**
     * Sets array of all "CommissionAmt" element
     */
    public void setCommissionAmtArray(java.lang.String[] commissionAmtArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(commissionAmtArray, COMMISSIONAMT$4);
        }
    }
    
    /**
     * Sets ith "CommissionAmt" element
     */
    public void setCommissionAmtArray(int i, java.lang.String commissionAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONAMT$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(commissionAmt);
        }
    }
    
    /**
     * Sets (as xml) array of all "CommissionAmt" element
     */
    public void xsetCommissionAmtArray(org.apache.xmlbeans.XmlString[]commissionAmtArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(commissionAmtArray, COMMISSIONAMT$4);
        }
    }
    
    /**
     * Sets (as xml) ith "CommissionAmt" element
     */
    public void xsetCommissionAmtArray(int i, org.apache.xmlbeans.XmlString commissionAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONAMT$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(commissionAmt);
        }
    }
    
    /**
     * Inserts the value as the ith "CommissionAmt" element
     */
    public void insertCommissionAmt(int i, java.lang.String commissionAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(COMMISSIONAMT$4, i);
            target.setStringValue(commissionAmt);
        }
    }
    
    /**
     * Appends the value as the last "CommissionAmt" element
     */
    public void addCommissionAmt(java.lang.String commissionAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONAMT$4);
            target.setStringValue(commissionAmt);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CommissionAmt" element
     */
    public org.apache.xmlbeans.XmlString insertNewCommissionAmt(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(COMMISSIONAMT$4, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CommissionAmt" element
     */
    public org.apache.xmlbeans.XmlString addNewCommissionAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COMMISSIONAMT$4);
            return target;
        }
    }
    
    /**
     * Removes the ith "CommissionAmt" element
     */
    public void removeCommissionAmt(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMISSIONAMT$4, i);
        }
    }
    
    /**
     * Gets the "CommissionRate" element
     */
    public java.lang.String getCommissionRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONRATE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CommissionRate" element
     */
    public org.apache.xmlbeans.XmlString xgetCommissionRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONRATE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "CommissionRate" element
     */
    public boolean isSetCommissionRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMISSIONRATE$6) != 0;
        }
    }
    
    /**
     * Sets the "CommissionRate" element
     */
    public void setCommissionRate(java.lang.String commissionRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONRATE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONRATE$6);
            }
            target.setStringValue(commissionRate);
        }
    }
    
    /**
     * Sets (as xml) the "CommissionRate" element
     */
    public void xsetCommissionRate(org.apache.xmlbeans.XmlString commissionRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONRATE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COMMISSIONRATE$6);
            }
            target.set(commissionRate);
        }
    }
    
    /**
     * Unsets the "CommissionRate" element
     */
    public void unsetCommissionRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMISSIONRATE$6, 0);
        }
    }
    
    /**
     * Gets the "CommissionFor" element
     */
    public java.lang.String getCommissionFor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONFOR$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CommissionFor" element
     */
    public org.apache.xmlbeans.XmlString xgetCommissionFor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONFOR$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "CommissionFor" element
     */
    public boolean isSetCommissionFor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMISSIONFOR$8) != 0;
        }
    }
    
    /**
     * Sets the "CommissionFor" element
     */
    public void setCommissionFor(java.lang.String commissionFor)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONFOR$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONFOR$8);
            }
            target.setStringValue(commissionFor);
        }
    }
    
    /**
     * Sets (as xml) the "CommissionFor" element
     */
    public void xsetCommissionFor(org.apache.xmlbeans.XmlString commissionFor)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONFOR$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COMMISSIONFOR$8);
            }
            target.set(commissionFor);
        }
    }
    
    /**
     * Unsets the "CommissionFor" element
     */
    public void unsetCommissionFor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMISSIONFOR$8, 0);
        }
    }
}
