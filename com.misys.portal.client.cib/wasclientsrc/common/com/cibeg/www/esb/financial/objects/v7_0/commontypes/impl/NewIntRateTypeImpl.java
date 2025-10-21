/*
 * XML Type:  NewIntRateType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.commontypes.NewIntRateType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.commontypes.impl;
/**
 * An XML NewIntRateType(@http://www.cibeg.com/esb/financial/objects/v7.0/commontypes).
 *
 * This is a complex type.
 */
public class NewIntRateTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.commontypes.NewIntRateType
{
    private static final long serialVersionUID = 1L;
    
    public NewIntRateTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INTRATE$0 = 
        new javax.xml.namespace.QName("", "IntRate");
    private static final javax.xml.namespace.QName DUEDT$2 = 
        new javax.xml.namespace.QName("", "DueDt");
    
    
    /**
     * Gets array of all "IntRate" elements
     */
    public java.math.BigDecimal[] getIntRateArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INTRATE$0, targetList);
            java.math.BigDecimal[] result = new java.math.BigDecimal[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getBigDecimalValue();
            return result;
        }
    }
    
    /**
     * Gets ith "IntRate" element
     */
    public java.math.BigDecimal getIntRateArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRATE$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "IntRate" elements
     */
    public org.apache.xmlbeans.XmlDecimal[] xgetIntRateArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INTRATE$0, targetList);
            org.apache.xmlbeans.XmlDecimal[] result = new org.apache.xmlbeans.XmlDecimal[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "IntRate" element
     */
    public org.apache.xmlbeans.XmlDecimal xgetIntRateArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(INTRATE$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "IntRate" element
     */
    public int sizeOfIntRateArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTRATE$0);
        }
    }
    
    /**
     * Sets array of all "IntRate" element
     */
    public void setIntRateArray(java.math.BigDecimal[] intRateArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(intRateArray, INTRATE$0);
        }
    }
    
    /**
     * Sets ith "IntRate" element
     */
    public void setIntRateArray(int i, java.math.BigDecimal intRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRATE$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setBigDecimalValue(intRate);
        }
    }
    
    /**
     * Sets (as xml) array of all "IntRate" element
     */
    public void xsetIntRateArray(org.apache.xmlbeans.XmlDecimal[]intRateArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(intRateArray, INTRATE$0);
        }
    }
    
    /**
     * Sets (as xml) ith "IntRate" element
     */
    public void xsetIntRateArray(int i, org.apache.xmlbeans.XmlDecimal intRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(INTRATE$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(intRate);
        }
    }
    
    /**
     * Inserts the value as the ith "IntRate" element
     */
    public void insertIntRate(int i, java.math.BigDecimal intRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(INTRATE$0, i);
            target.setBigDecimalValue(intRate);
        }
    }
    
    /**
     * Appends the value as the last "IntRate" element
     */
    public void addIntRate(java.math.BigDecimal intRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTRATE$0);
            target.setBigDecimalValue(intRate);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "IntRate" element
     */
    public org.apache.xmlbeans.XmlDecimal insertNewIntRate(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().insert_element_user(INTRATE$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "IntRate" element
     */
    public org.apache.xmlbeans.XmlDecimal addNewIntRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(INTRATE$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "IntRate" element
     */
    public void removeIntRate(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTRATE$0, i);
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(DUEDT$2, 0);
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
    public void xsetDueDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType dueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(DUEDT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(DUEDT$2);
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
