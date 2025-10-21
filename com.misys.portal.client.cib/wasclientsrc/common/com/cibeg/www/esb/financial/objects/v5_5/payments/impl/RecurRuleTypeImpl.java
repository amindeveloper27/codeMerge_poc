/*
 * XML Type:  RecurRuleType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.payments.RecurRuleType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.payments.impl;
/**
 * An XML RecurRuleType(@http://www.cibeg.com/esb/financial/objects/v5.5/payments).
 *
 * This is a complex type.
 */
public class RecurRuleTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.payments.RecurRuleType
{
    private static final long serialVersionUID = 1L;
    
    public RecurRuleTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RECURTYPE$0 = 
        new javax.xml.namespace.QName("", "RecurType");
    private static final javax.xml.namespace.QName RECUREINTERVAL$2 = 
        new javax.xml.namespace.QName("", "RecureInterval");
    private static final javax.xml.namespace.QName DAYOFWEEK$4 = 
        new javax.xml.namespace.QName("", "DayOfWeek");
    private static final javax.xml.namespace.QName DAYOFMONTH$6 = 
        new javax.xml.namespace.QName("", "DayOfMonth");
    private static final javax.xml.namespace.QName MONTH$8 = 
        new javax.xml.namespace.QName("", "Month");
    private static final javax.xml.namespace.QName TIMEOFDAY$10 = 
        new javax.xml.namespace.QName("", "TimeOfDay");
    private static final javax.xml.namespace.QName RECURSTARTDT$12 = 
        new javax.xml.namespace.QName("", "RecurStartDt");
    private static final javax.xml.namespace.QName OCCURRENCES$14 = 
        new javax.xml.namespace.QName("", "Occurrences");
    private static final javax.xml.namespace.QName RECURENDDT$16 = 
        new javax.xml.namespace.QName("", "RecurEndDt");
    private static final javax.xml.namespace.QName PREVIOUSOCCURENCEDT$18 = 
        new javax.xml.namespace.QName("", "PreviousOccurenceDt");
    private static final javax.xml.namespace.QName NEXTOCCURENCEDT$20 = 
        new javax.xml.namespace.QName("", "NextOccurenceDt");
    private static final javax.xml.namespace.QName FREQUENCY$22 = 
        new javax.xml.namespace.QName("", "Frequency");
    
    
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
    public com.cibeg.www.esb.common.v5_5.enums.RecurTypeOpenEnum xgetRecurType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.RecurTypeOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.RecurTypeOpenEnum)get_store().find_element_user(RECURTYPE$0, 0);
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
    public void xsetRecurType(com.cibeg.www.esb.common.v5_5.enums.RecurTypeOpenEnum recurType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.RecurTypeOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.RecurTypeOpenEnum)get_store().find_element_user(RECURTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.RecurTypeOpenEnum)get_store().add_element_user(RECURTYPE$0);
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
     * Gets the "DayOfWeek" element
     */
    public java.lang.String getDayOfWeek()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DAYOFWEEK$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DayOfWeek" element
     */
    public org.apache.xmlbeans.XmlString xgetDayOfWeek()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DAYOFWEEK$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "DayOfWeek" element
     */
    public boolean isSetDayOfWeek()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DAYOFWEEK$4) != 0;
        }
    }
    
    /**
     * Sets the "DayOfWeek" element
     */
    public void setDayOfWeek(java.lang.String dayOfWeek)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DAYOFWEEK$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DAYOFWEEK$4);
            }
            target.setStringValue(dayOfWeek);
        }
    }
    
    /**
     * Sets (as xml) the "DayOfWeek" element
     */
    public void xsetDayOfWeek(org.apache.xmlbeans.XmlString dayOfWeek)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DAYOFWEEK$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DAYOFWEEK$4);
            }
            target.set(dayOfWeek);
        }
    }
    
    /**
     * Unsets the "DayOfWeek" element
     */
    public void unsetDayOfWeek()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DAYOFWEEK$4, 0);
        }
    }
    
    /**
     * Gets the "DayOfMonth" element
     */
    public java.lang.String getDayOfMonth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DAYOFMONTH$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DayOfMonth" element
     */
    public org.apache.xmlbeans.XmlString xgetDayOfMonth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DAYOFMONTH$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "DayOfMonth" element
     */
    public boolean isSetDayOfMonth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DAYOFMONTH$6) != 0;
        }
    }
    
    /**
     * Sets the "DayOfMonth" element
     */
    public void setDayOfMonth(java.lang.String dayOfMonth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DAYOFMONTH$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DAYOFMONTH$6);
            }
            target.setStringValue(dayOfMonth);
        }
    }
    
    /**
     * Sets (as xml) the "DayOfMonth" element
     */
    public void xsetDayOfMonth(org.apache.xmlbeans.XmlString dayOfMonth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DAYOFMONTH$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DAYOFMONTH$6);
            }
            target.set(dayOfMonth);
        }
    }
    
    /**
     * Unsets the "DayOfMonth" element
     */
    public void unsetDayOfMonth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DAYOFMONTH$6, 0);
        }
    }
    
    /**
     * Gets the "Month" element
     */
    public long getMonth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MONTH$8, 0);
            if (target == null)
            {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    /**
     * Gets (as xml) the "Month" element
     */
    public org.apache.xmlbeans.XmlLong xgetMonth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(MONTH$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "Month" element
     */
    public boolean isSetMonth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MONTH$8) != 0;
        }
    }
    
    /**
     * Sets the "Month" element
     */
    public void setMonth(long month)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MONTH$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MONTH$8);
            }
            target.setLongValue(month);
        }
    }
    
    /**
     * Sets (as xml) the "Month" element
     */
    public void xsetMonth(org.apache.xmlbeans.XmlLong month)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(MONTH$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(MONTH$8);
            }
            target.set(month);
        }
    }
    
    /**
     * Unsets the "Month" element
     */
    public void unsetMonth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MONTH$8, 0);
        }
    }
    
    /**
     * Gets the "TimeOfDay" element
     */
    public java.util.Calendar getTimeOfDay()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TIMEOFDAY$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "TimeOfDay" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.TimeType xgetTimeOfDay()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.TimeType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.TimeType)get_store().find_element_user(TIMEOFDAY$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "TimeOfDay" element
     */
    public boolean isSetTimeOfDay()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TIMEOFDAY$10) != 0;
        }
    }
    
    /**
     * Sets the "TimeOfDay" element
     */
    public void setTimeOfDay(java.util.Calendar timeOfDay)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TIMEOFDAY$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TIMEOFDAY$10);
            }
            target.setCalendarValue(timeOfDay);
        }
    }
    
    /**
     * Sets (as xml) the "TimeOfDay" element
     */
    public void xsetTimeOfDay(com.cibeg.www.esb.common.v5_5.simpletypes.TimeType timeOfDay)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.TimeType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.TimeType)get_store().find_element_user(TIMEOFDAY$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.TimeType)get_store().add_element_user(TIMEOFDAY$10);
            }
            target.set(timeOfDay);
        }
    }
    
    /**
     * Unsets the "TimeOfDay" element
     */
    public void unsetTimeOfDay()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TIMEOFDAY$10, 0);
        }
    }
    
    /**
     * Gets the "RecurStartDt" element
     */
    public java.util.Calendar getRecurStartDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURSTARTDT$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "RecurStartDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetRecurStartDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(RECURSTARTDT$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "RecurStartDt" element
     */
    public boolean isSetRecurStartDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RECURSTARTDT$12) != 0;
        }
    }
    
    /**
     * Sets the "RecurStartDt" element
     */
    public void setRecurStartDt(java.util.Calendar recurStartDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURSTARTDT$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RECURSTARTDT$12);
            }
            target.setCalendarValue(recurStartDt);
        }
    }
    
    /**
     * Sets (as xml) the "RecurStartDt" element
     */
    public void xsetRecurStartDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType recurStartDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(RECURSTARTDT$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(RECURSTARTDT$12);
            }
            target.set(recurStartDt);
        }
    }
    
    /**
     * Unsets the "RecurStartDt" element
     */
    public void unsetRecurStartDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RECURSTARTDT$12, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OCCURRENCES$14, 0);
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
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(OCCURRENCES$14, 0);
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
            return get_store().count_elements(OCCURRENCES$14) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OCCURRENCES$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OCCURRENCES$14);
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
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(OCCURRENCES$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(OCCURRENCES$14);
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
            get_store().remove_element(OCCURRENCES$14, 0);
        }
    }
    
    /**
     * Gets the "RecurEndDt" element
     */
    public java.util.Calendar getRecurEndDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURENDDT$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "RecurEndDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetRecurEndDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(RECURENDDT$16, 0);
            return target;
        }
    }
    
    /**
     * Sets the "RecurEndDt" element
     */
    public void setRecurEndDt(java.util.Calendar recurEndDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURENDDT$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RECURENDDT$16);
            }
            target.setCalendarValue(recurEndDt);
        }
    }
    
    /**
     * Sets (as xml) the "RecurEndDt" element
     */
    public void xsetRecurEndDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType recurEndDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(RECURENDDT$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(RECURENDDT$16);
            }
            target.set(recurEndDt);
        }
    }
    
    /**
     * Gets the "PreviousOccurenceDt" element
     */
    public java.util.Calendar getPreviousOccurenceDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PREVIOUSOCCURENCEDT$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "PreviousOccurenceDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetPreviousOccurenceDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(PREVIOUSOCCURENCEDT$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "PreviousOccurenceDt" element
     */
    public boolean isSetPreviousOccurenceDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PREVIOUSOCCURENCEDT$18) != 0;
        }
    }
    
    /**
     * Sets the "PreviousOccurenceDt" element
     */
    public void setPreviousOccurenceDt(java.util.Calendar previousOccurenceDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PREVIOUSOCCURENCEDT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PREVIOUSOCCURENCEDT$18);
            }
            target.setCalendarValue(previousOccurenceDt);
        }
    }
    
    /**
     * Sets (as xml) the "PreviousOccurenceDt" element
     */
    public void xsetPreviousOccurenceDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType previousOccurenceDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(PREVIOUSOCCURENCEDT$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(PREVIOUSOCCURENCEDT$18);
            }
            target.set(previousOccurenceDt);
        }
    }
    
    /**
     * Unsets the "PreviousOccurenceDt" element
     */
    public void unsetPreviousOccurenceDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PREVIOUSOCCURENCEDT$18, 0);
        }
    }
    
    /**
     * Gets the "NextOccurenceDt" element
     */
    public java.util.Calendar getNextOccurenceDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEXTOCCURENCEDT$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "NextOccurenceDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetNextOccurenceDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(NEXTOCCURENCEDT$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "NextOccurenceDt" element
     */
    public boolean isSetNextOccurenceDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NEXTOCCURENCEDT$20) != 0;
        }
    }
    
    /**
     * Sets the "NextOccurenceDt" element
     */
    public void setNextOccurenceDt(java.util.Calendar nextOccurenceDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEXTOCCURENCEDT$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEXTOCCURENCEDT$20);
            }
            target.setCalendarValue(nextOccurenceDt);
        }
    }
    
    /**
     * Sets (as xml) the "NextOccurenceDt" element
     */
    public void xsetNextOccurenceDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType nextOccurenceDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(NEXTOCCURENCEDT$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(NEXTOCCURENCEDT$20);
            }
            target.set(nextOccurenceDt);
        }
    }
    
    /**
     * Unsets the "NextOccurenceDt" element
     */
    public void unsetNextOccurenceDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NEXTOCCURENCEDT$20, 0);
        }
    }
    
    /**
     * Gets the "Frequency" element
     */
    public java.lang.String getFrequency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FREQUENCY$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Frequency" element
     */
    public org.apache.xmlbeans.XmlString xgetFrequency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FREQUENCY$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "Frequency" element
     */
    public boolean isSetFrequency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FREQUENCY$22) != 0;
        }
    }
    
    /**
     * Sets the "Frequency" element
     */
    public void setFrequency(java.lang.String frequency)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FREQUENCY$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FREQUENCY$22);
            }
            target.setStringValue(frequency);
        }
    }
    
    /**
     * Sets (as xml) the "Frequency" element
     */
    public void xsetFrequency(org.apache.xmlbeans.XmlString frequency)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FREQUENCY$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FREQUENCY$22);
            }
            target.set(frequency);
        }
    }
    
    /**
     * Unsets the "Frequency" element
     */
    public void unsetFrequency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FREQUENCY$22, 0);
        }
    }
}
