/*
 * XML Type:  YearMonthType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.creditrating.YearMonthType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.creditrating.impl;
/**
 * An XML YearMonthType(@http://www.cibeg.com/esb/financial/objects/v5.5/creditrating).
 *
 * This is a complex type.
 */
public class YearMonthTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.creditrating.YearMonthType
{
    private static final long serialVersionUID = 1L;
    
    public YearMonthTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName MONTH$0 = 
        new javax.xml.namespace.QName("", "Month");
    
    
    /**
     * Gets array of all "Month" elements
     */
    public java.lang.String[] getMonthArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(MONTH$0, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "Month" element
     */
    public java.lang.String getMonthArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MONTH$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "Month" elements
     */
    public org.apache.xmlbeans.XmlString[] xgetMonthArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(MONTH$0, targetList);
            org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "Month" element
     */
    public org.apache.xmlbeans.XmlString xgetMonthArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MONTH$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Month" element
     */
    public int sizeOfMonthArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MONTH$0);
        }
    }
    
    /**
     * Sets array of all "Month" element
     */
    public void setMonthArray(java.lang.String[] monthArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(monthArray, MONTH$0);
        }
    }
    
    /**
     * Sets ith "Month" element
     */
    public void setMonthArray(int i, java.lang.String month)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MONTH$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(month);
        }
    }
    
    /**
     * Sets (as xml) array of all "Month" element
     */
    public void xsetMonthArray(org.apache.xmlbeans.XmlString[]monthArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(monthArray, MONTH$0);
        }
    }
    
    /**
     * Sets (as xml) ith "Month" element
     */
    public void xsetMonthArray(int i, org.apache.xmlbeans.XmlString month)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MONTH$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(month);
        }
    }
    
    /**
     * Inserts the value as the ith "Month" element
     */
    public void insertMonth(int i, java.lang.String month)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(MONTH$0, i);
            target.setStringValue(month);
        }
    }
    
    /**
     * Appends the value as the last "Month" element
     */
    public void addMonth(java.lang.String month)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MONTH$0);
            target.setStringValue(month);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Month" element
     */
    public org.apache.xmlbeans.XmlString insertNewMonth(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(MONTH$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Month" element
     */
    public org.apache.xmlbeans.XmlString addNewMonth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MONTH$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "Month" element
     */
    public void removeMonth(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MONTH$0, i);
        }
    }
}
