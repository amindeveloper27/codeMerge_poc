/*
 * XML Type:  LongTermHistType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.creditrating.LongTermHistType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.creditrating.impl;
/**
 * An XML LongTermHistType(@http://www.cibeg.com/esb/financial/objects/v6.0/creditrating).
 *
 * This is a complex type.
 */
public class LongTermHistTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.creditrating.LongTermHistType
{
    private static final long serialVersionUID = 1L;
    
    public LongTermHistTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName MONTH$0 = 
        new javax.xml.namespace.QName("", "Month");
    
    
    /**
     * Gets array of all "Month" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.MonthHistType[] getMonthArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(MONTH$0, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.MonthHistType[] result = new com.cibeg.www.esb.financial.objects.v6_0.creditrating.MonthHistType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Month" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.MonthHistType getMonthArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.MonthHistType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.MonthHistType)get_store().find_element_user(MONTH$0, i);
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
     * Sets array of all "Month" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setMonthArray(com.cibeg.www.esb.financial.objects.v6_0.creditrating.MonthHistType[] monthArray)
    {
        check_orphaned();
        arraySetterHelper(monthArray, MONTH$0);
    }
    
    /**
     * Sets ith "Month" element
     */
    public void setMonthArray(int i, com.cibeg.www.esb.financial.objects.v6_0.creditrating.MonthHistType month)
    {
        generatedSetterHelperImpl(month, MONTH$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Month" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.MonthHistType insertNewMonth(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.MonthHistType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.MonthHistType)get_store().insert_element_user(MONTH$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Month" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.MonthHistType addNewMonth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.MonthHistType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.MonthHistType)get_store().add_element_user(MONTH$0);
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
