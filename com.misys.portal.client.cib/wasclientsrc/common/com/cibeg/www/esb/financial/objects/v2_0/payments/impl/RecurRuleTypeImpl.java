/*
 * XML Type:  RecurRuleType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.payments.impl;
/**
 * An XML RecurRuleType(@http://www.cibeg.com/esb/financial/objects/v2.0/payments).
 *
 * This is a complex type.
 */
public class RecurRuleTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType
{
    
    public RecurRuleTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RECURTYPE$0 = 
        new javax.xml.namespace.QName("", "RecurType");
    private static final javax.xml.namespace.QName RECUREINTERVAL$2 = 
        new javax.xml.namespace.QName("", "RecureInterval");
    private static final javax.xml.namespace.QName RECURSTARTDATE$4 = 
        new javax.xml.namespace.QName("", "RecurStartDate");
    private static final javax.xml.namespace.QName RECURENDDATE$6 = 
        new javax.xml.namespace.QName("", "RecurEndDate");
    private static final javax.xml.namespace.QName OCCURRENCES$8 = 
        new javax.xml.namespace.QName("", "Occurrences");
    
    
    /**
     * Gets the "RecurType" element
     */
    public java.lang.String getRecurType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURTYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RecurType" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.RecurTypeOpenEnum xgetRecurType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.RecurTypeOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.RecurTypeOpenEnum)get_store().find_element_user(RECURTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "RecurType" element
     */
    public boolean isSetRecurType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RECURTYPE$0) != 0;
        }
    }
    
    /**
     * Sets the "RecurType" element
     */
    public void setRecurType(java.lang.String recurType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RECURTYPE$0);
            }
            target.setStringValue(recurType);
        }
    }
    
    /**
     * Sets (as xml) the "RecurType" element
     */
    public void xsetRecurType(com.cibeg.www.esb.common.v2_0.enums.RecurTypeOpenEnum recurType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.RecurTypeOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.RecurTypeOpenEnum)get_store().find_element_user(RECURTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.RecurTypeOpenEnum)get_store().add_element_user(RECURTYPE$0);
            }
            target.set(recurType);
        }
    }
    
    /**
     * Unsets the "RecurType" element
     */
    public void unsetRecurType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RECURTYPE$0, 0);
        }
    }
    
    /**
     * Gets the "RecureInterval" element
     */
    public long getRecureInterval()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECUREINTERVAL$2, 0);
            if (target == null)
            {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    /**
     * Gets (as xml) the "RecureInterval" element
     */
    public org.apache.xmlbeans.XmlLong xgetRecureInterval()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(RECUREINTERVAL$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "RecureInterval" element
     */
    public boolean isSetRecureInterval()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RECUREINTERVAL$2) != 0;
        }
    }
    
    /**
     * Sets the "RecureInterval" element
     */
    public void setRecureInterval(long recureInterval)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECUREINTERVAL$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RECUREINTERVAL$2);
            }
            target.setLongValue(recureInterval);
        }
    }
    
    /**
     * Sets (as xml) the "RecureInterval" element
     */
    public void xsetRecureInterval(org.apache.xmlbeans.XmlLong recureInterval)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(RECUREINTERVAL$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(RECUREINTERVAL$2);
            }
            target.set(recureInterval);
        }
    }
    
    /**
     * Unsets the "RecureInterval" element
     */
    public void unsetRecureInterval()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RECUREINTERVAL$2, 0);
        }
    }
    
    /**
     * Gets the "RecurStartDate" element
     */
    public java.util.Calendar getRecurStartDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURSTARTDATE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "RecurStartDate" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetRecurStartDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(RECURSTARTDATE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "RecurStartDate" element
     */
    public boolean isSetRecurStartDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RECURSTARTDATE$4) != 0;
        }
    }
    
    /**
     * Sets the "RecurStartDate" element
     */
    public void setRecurStartDate(java.util.Calendar recurStartDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURSTARTDATE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RECURSTARTDATE$4);
            }
            target.setCalendarValue(recurStartDate);
        }
    }
    
    /**
     * Sets (as xml) the "RecurStartDate" element
     */
    public void xsetRecurStartDate(com.cibeg.www.esb.common.v2_0.simpletypes.DateType recurStartDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(RECURSTARTDATE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(RECURSTARTDATE$4);
            }
            target.set(recurStartDate);
        }
    }
    
    /**
     * Unsets the "RecurStartDate" element
     */
    public void unsetRecurStartDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RECURSTARTDATE$4, 0);
        }
    }
    
    /**
     * Gets the "RecurEndDate" element
     */
    public java.util.Calendar getRecurEndDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURENDDATE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "RecurEndDate" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetRecurEndDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(RECURENDDATE$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "RecurEndDate" element
     */
    public void setRecurEndDate(java.util.Calendar recurEndDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURENDDATE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RECURENDDATE$6);
            }
            target.setCalendarValue(recurEndDate);
        }
    }
    
    /**
     * Sets (as xml) the "RecurEndDate" element
     */
    public void xsetRecurEndDate(com.cibeg.www.esb.common.v2_0.simpletypes.DateType recurEndDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(RECURENDDATE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(RECURENDDATE$6);
            }
            target.set(recurEndDate);
        }
    }
    
    /**
     * Gets the "Occurrences" element
     */
    public long getOccurrences()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OCCURRENCES$8, 0);
            if (target == null)
            {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    /**
     * Gets (as xml) the "Occurrences" element
     */
    public org.apache.xmlbeans.XmlLong xgetOccurrences()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(OCCURRENCES$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "Occurrences" element
     */
    public boolean isSetOccurrences()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OCCURRENCES$8) != 0;
        }
    }
    
    /**
     * Sets the "Occurrences" element
     */
    public void setOccurrences(long occurrences)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OCCURRENCES$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OCCURRENCES$8);
            }
            target.setLongValue(occurrences);
        }
    }
    
    /**
     * Sets (as xml) the "Occurrences" element
     */
    public void xsetOccurrences(org.apache.xmlbeans.XmlLong occurrences)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(OCCURRENCES$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(OCCURRENCES$8);
            }
            target.set(occurrences);
        }
    }
    
    /**
     * Unsets the "Occurrences" element
     */
    public void unsetOccurrences()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OCCURRENCES$8, 0);
        }
    }
}
