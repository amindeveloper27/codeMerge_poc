/*
 * XML Type:  NewCommissionRateType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.commontypes.NewCommissionRateType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.commontypes.impl;
/**
 * An XML NewCommissionRateType(@http://www.cibeg.com/esb/financial/objects/v6.0/commontypes).
 *
 * This is a complex type.
 */
public class NewCommissionRateTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.commontypes.NewCommissionRateType
{
    private static final long serialVersionUID = 1L;
    
    public NewCommissionRateTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName COMMISSIONRATE$0 = 
        new javax.xml.namespace.QName("", "CommissionRate");
    private static final javax.xml.namespace.QName DUEDT$2 = 
        new javax.xml.namespace.QName("", "DueDt");
    
    
    /**
     * Gets array of all "CommissionRate" elements
     */
    public java.math.BigDecimal[] getCommissionRateArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(COMMISSIONRATE$0, targetList);
            java.math.BigDecimal[] result = new java.math.BigDecimal[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getBigDecimalValue();
            return result;
        }
    }
    
    /**
     * Gets ith "CommissionRate" element
     */
    public java.math.BigDecimal getCommissionRateArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONRATE$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "CommissionRate" elements
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type[] xgetCommissionRateArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(COMMISSIONRATE$0, targetList);
            com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type[] result = new com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "CommissionRate" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type xgetCommissionRateArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().find_element_user(COMMISSIONRATE$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CommissionRate" element
     */
    public int sizeOfCommissionRateArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMISSIONRATE$0);
        }
    }
    
    /**
     * Sets array of all "CommissionRate" element
     */
    public void setCommissionRateArray(java.math.BigDecimal[] commissionRateArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(commissionRateArray, COMMISSIONRATE$0);
        }
    }
    
    /**
     * Sets ith "CommissionRate" element
     */
    public void setCommissionRateArray(int i, java.math.BigDecimal commissionRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONRATE$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setBigDecimalValue(commissionRate);
        }
    }
    
    /**
     * Sets (as xml) array of all "CommissionRate" element
     */
    public void xsetCommissionRateArray(com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type[]commissionRateArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(commissionRateArray, COMMISSIONRATE$0);
        }
    }
    
    /**
     * Sets (as xml) ith "CommissionRate" element
     */
    public void xsetCommissionRateArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type commissionRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().find_element_user(COMMISSIONRATE$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(commissionRate);
        }
    }
    
    /**
     * Inserts the value as the ith "CommissionRate" element
     */
    public void insertCommissionRate(int i, java.math.BigDecimal commissionRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(COMMISSIONRATE$0, i);
            target.setBigDecimalValue(commissionRate);
        }
    }
    
    /**
     * Appends the value as the last "CommissionRate" element
     */
    public void addCommissionRate(java.math.BigDecimal commissionRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONRATE$0);
            target.setBigDecimalValue(commissionRate);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CommissionRate" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type insertNewCommissionRate(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().insert_element_user(COMMISSIONRATE$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CommissionRate" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type addNewCommissionRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().add_element_user(COMMISSIONRATE$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "CommissionRate" element
     */
    public void removeCommissionRate(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMISSIONRATE$0, i);
        }
    }
    
    /**
     * Gets the "DueDt" element
     */
    public java.util.Calendar getDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUEDT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "DueDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(DUEDT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "DueDt" element
     */
    public boolean isSetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DUEDT$2) != 0;
        }
    }
    
    /**
     * Sets the "DueDt" element
     */
    public void setDueDt(java.util.Calendar dueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUEDT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DUEDT$2);
            }
            target.setCalendarValue(dueDt);
        }
    }
    
    /**
     * Sets (as xml) the "DueDt" element
     */
    public void xsetDueDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType dueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(DUEDT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(DUEDT$2);
            }
            target.set(dueDt);
        }
    }
    
    /**
     * Unsets the "DueDt" element
     */
    public void unsetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DUEDT$2, 0);
        }
    }
}
