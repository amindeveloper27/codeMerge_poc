/*
 * XML Type:  RecurRuleType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecurRuleType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.commontypes.impl;
/**
 * An XML RecurRuleType(@http://www.cibeg.com/esb/financial/objects/v6.0/commontypes).
 *
 * This is a complex type.
 */
public class RecurRuleTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecurRuleType
{
    private static final long serialVersionUID = 1L;
    
    public RecurRuleTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RECURTYPE$0 = 
        new javax.xml.namespace.QName("", "RecurType");
    private static final javax.xml.namespace.QName RECURINTERVAL$2 = 
        new javax.xml.namespace.QName("", "RecurInterval");
    private static final javax.xml.namespace.QName RECURINSTANCE$4 = 
        new javax.xml.namespace.QName("", "RecurInstance");
    private static final javax.xml.namespace.QName DAYOFWEEK$6 = 
        new javax.xml.namespace.QName("", "DayOfWeek");
    private static final javax.xml.namespace.QName DAYOFMONTH$8 = 
        new javax.xml.namespace.QName("", "DayOfMonth");
    private static final javax.xml.namespace.QName MONTH$10 = 
        new javax.xml.namespace.QName("", "Month");
    private static final javax.xml.namespace.QName TIMEOFDAY$12 = 
        new javax.xml.namespace.QName("", "TimeOfDay");
    private static final javax.xml.namespace.QName RECURSTARTDATE$14 = 
        new javax.xml.namespace.QName("", "RecurStartDate");
    private static final javax.xml.namespace.QName OCCURRENCES$16 = 
        new javax.xml.namespace.QName("", "Occurrences");
    private static final javax.xml.namespace.QName RECURENDDATE$18 = 
        new javax.xml.namespace.QName("", "RecurEndDate");
    private static final javax.xml.namespace.QName ADJDAYS$20 = 
        new javax.xml.namespace.QName("", "AdjDays");
    private static final javax.xml.namespace.QName ADJDAYSBASIS$22 = 
        new javax.xml.namespace.QName("", "AdjDaysBasis");
    
    
    /**
     * Gets the "RecurType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.RecurTypeEnum.Enum getRecurType()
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
            return (com.cibeg.www.esb.common.v6_0.enums.RecurTypeEnum.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "RecurType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.RecurTypeEnum xgetRecurType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.RecurTypeEnum target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.RecurTypeEnum)get_store().find_element_user(RECURTYPE$0, 0);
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
    public void setRecurType(com.cibeg.www.esb.common.v6_0.enums.RecurTypeEnum.Enum recurType)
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
            target.setEnumValue(recurType);
        }
    }
    
    /**
     * Sets (as xml) the "RecurType" element
     */
    public void xsetRecurType(com.cibeg.www.esb.common.v6_0.enums.RecurTypeEnum recurType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.RecurTypeEnum target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.RecurTypeEnum)get_store().find_element_user(RECURTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.RecurTypeEnum)get_store().add_element_user(RECURTYPE$0);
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
     * Gets the "RecurInterval" element
     */
    public long getRecurInterval()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURINTERVAL$2, 0);
            if (target == null)
            {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    /**
     * Gets (as xml) the "RecurInterval" element
     */
    public org.apache.xmlbeans.XmlLong xgetRecurInterval()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(RECURINTERVAL$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "RecurInterval" element
     */
    public boolean isSetRecurInterval()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RECURINTERVAL$2) != 0;
        }
    }
    
    /**
     * Sets the "RecurInterval" element
     */
    public void setRecurInterval(long recurInterval)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURINTERVAL$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RECURINTERVAL$2);
            }
            target.setLongValue(recurInterval);
        }
    }
    
    /**
     * Sets (as xml) the "RecurInterval" element
     */
    public void xsetRecurInterval(org.apache.xmlbeans.XmlLong recurInterval)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(RECURINTERVAL$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(RECURINTERVAL$2);
            }
            target.set(recurInterval);
        }
    }
    
    /**
     * Unsets the "RecurInterval" element
     */
    public void unsetRecurInterval()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RECURINTERVAL$2, 0);
        }
    }
    
    /**
     * Gets the "RecurInstance" element
     */
    public long getRecurInstance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURINSTANCE$4, 0);
            if (target == null)
            {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    /**
     * Gets (as xml) the "RecurInstance" element
     */
    public org.apache.xmlbeans.XmlLong xgetRecurInstance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(RECURINSTANCE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "RecurInstance" element
     */
    public boolean isSetRecurInstance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RECURINSTANCE$4) != 0;
        }
    }
    
    /**
     * Sets the "RecurInstance" element
     */
    public void setRecurInstance(long recurInstance)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURINSTANCE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RECURINSTANCE$4);
            }
            target.setLongValue(recurInstance);
        }
    }
    
    /**
     * Sets (as xml) the "RecurInstance" element
     */
    public void xsetRecurInstance(org.apache.xmlbeans.XmlLong recurInstance)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(RECURINSTANCE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(RECURINSTANCE$4);
            }
            target.set(recurInstance);
        }
    }
    
    /**
     * Unsets the "RecurInstance" element
     */
    public void unsetRecurInstance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RECURINSTANCE$4, 0);
        }
    }
    
    /**
     * Gets the "DayOfWeek" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.DayOfWeekEnum.Enum getDayOfWeek()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DAYOFWEEK$6, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v6_0.enums.DayOfWeekEnum.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "DayOfWeek" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.DayOfWeekEnum xgetDayOfWeek()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.DayOfWeekEnum target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.DayOfWeekEnum)get_store().find_element_user(DAYOFWEEK$6, 0);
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
            return get_store().count_elements(DAYOFWEEK$6) != 0;
        }
    }
    
    /**
     * Sets the "DayOfWeek" element
     */
    public void setDayOfWeek(com.cibeg.www.esb.common.v6_0.enums.DayOfWeekEnum.Enum dayOfWeek)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DAYOFWEEK$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DAYOFWEEK$6);
            }
            target.setEnumValue(dayOfWeek);
        }
    }
    
    /**
     * Sets (as xml) the "DayOfWeek" element
     */
    public void xsetDayOfWeek(com.cibeg.www.esb.common.v6_0.enums.DayOfWeekEnum dayOfWeek)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.DayOfWeekEnum target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.DayOfWeekEnum)get_store().find_element_user(DAYOFWEEK$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.DayOfWeekEnum)get_store().add_element_user(DAYOFWEEK$6);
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
            get_store().remove_element(DAYOFWEEK$6, 0);
        }
    }
    
    /**
     * Gets the "DayOfMonth" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.DayOfMonthEnum.Enum getDayOfMonth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DAYOFMONTH$8, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v6_0.enums.DayOfMonthEnum.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "DayOfMonth" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.DayOfMonthEnum xgetDayOfMonth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.DayOfMonthEnum target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.DayOfMonthEnum)get_store().find_element_user(DAYOFMONTH$8, 0);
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
            return get_store().count_elements(DAYOFMONTH$8) != 0;
        }
    }
    
    /**
     * Sets the "DayOfMonth" element
     */
    public void setDayOfMonth(com.cibeg.www.esb.common.v6_0.enums.DayOfMonthEnum.Enum dayOfMonth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DAYOFMONTH$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DAYOFMONTH$8);
            }
            target.setEnumValue(dayOfMonth);
        }
    }
    
    /**
     * Sets (as xml) the "DayOfMonth" element
     */
    public void xsetDayOfMonth(com.cibeg.www.esb.common.v6_0.enums.DayOfMonthEnum dayOfMonth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.DayOfMonthEnum target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.DayOfMonthEnum)get_store().find_element_user(DAYOFMONTH$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.DayOfMonthEnum)get_store().add_element_user(DAYOFMONTH$8);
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
            get_store().remove_element(DAYOFMONTH$8, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MONTH$10, 0);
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
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(MONTH$10, 0);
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
            return get_store().count_elements(MONTH$10) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MONTH$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MONTH$10);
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
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(MONTH$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(MONTH$10);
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
            get_store().remove_element(MONTH$10, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TIMEOFDAY$12, 0);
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
    public org.apache.xmlbeans.XmlTime xgetTimeOfDay()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlTime target = null;
            target = (org.apache.xmlbeans.XmlTime)get_store().find_element_user(TIMEOFDAY$12, 0);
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
            return get_store().count_elements(TIMEOFDAY$12) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TIMEOFDAY$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TIMEOFDAY$12);
            }
            target.setCalendarValue(timeOfDay);
        }
    }
    
    /**
     * Sets (as xml) the "TimeOfDay" element
     */
    public void xsetTimeOfDay(org.apache.xmlbeans.XmlTime timeOfDay)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlTime target = null;
            target = (org.apache.xmlbeans.XmlTime)get_store().find_element_user(TIMEOFDAY$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlTime)get_store().add_element_user(TIMEOFDAY$12);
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
            get_store().remove_element(TIMEOFDAY$12, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURSTARTDATE$14, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetRecurStartDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(RECURSTARTDATE$14, 0);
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
            return get_store().count_elements(RECURSTARTDATE$14) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURSTARTDATE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RECURSTARTDATE$14);
            }
            target.setCalendarValue(recurStartDate);
        }
    }
    
    /**
     * Sets (as xml) the "RecurStartDate" element
     */
    public void xsetRecurStartDate(com.cibeg.www.esb.common.v6_0.simpletypes.DateType recurStartDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(RECURSTARTDATE$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(RECURSTARTDATE$14);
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
            get_store().remove_element(RECURSTARTDATE$14, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OCCURRENCES$16, 0);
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
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(OCCURRENCES$16, 0);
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
            return get_store().count_elements(OCCURRENCES$16) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OCCURRENCES$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OCCURRENCES$16);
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
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(OCCURRENCES$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(OCCURRENCES$16);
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
            get_store().remove_element(OCCURRENCES$16, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURENDDATE$18, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetRecurEndDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(RECURENDDATE$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "RecurEndDate" element
     */
    public boolean isSetRecurEndDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RECURENDDATE$18) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURENDDATE$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RECURENDDATE$18);
            }
            target.setCalendarValue(recurEndDate);
        }
    }
    
    /**
     * Sets (as xml) the "RecurEndDate" element
     */
    public void xsetRecurEndDate(com.cibeg.www.esb.common.v6_0.simpletypes.DateType recurEndDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(RECURENDDATE$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(RECURENDDATE$18);
            }
            target.set(recurEndDate);
        }
    }
    
    /**
     * Unsets the "RecurEndDate" element
     */
    public void unsetRecurEndDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RECURENDDATE$18, 0);
        }
    }
    
    /**
     * Gets the "AdjDays" element
     */
    public long getAdjDays()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADJDAYS$20, 0);
            if (target == null)
            {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    /**
     * Gets (as xml) the "AdjDays" element
     */
    public org.apache.xmlbeans.XmlLong xgetAdjDays()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(ADJDAYS$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "AdjDays" element
     */
    public boolean isSetAdjDays()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADJDAYS$20) != 0;
        }
    }
    
    /**
     * Sets the "AdjDays" element
     */
    public void setAdjDays(long adjDays)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADJDAYS$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADJDAYS$20);
            }
            target.setLongValue(adjDays);
        }
    }
    
    /**
     * Sets (as xml) the "AdjDays" element
     */
    public void xsetAdjDays(org.apache.xmlbeans.XmlLong adjDays)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(ADJDAYS$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(ADJDAYS$20);
            }
            target.set(adjDays);
        }
    }
    
    /**
     * Unsets the "AdjDays" element
     */
    public void unsetAdjDays()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADJDAYS$20, 0);
        }
    }
    
    /**
     * Gets the "AdjDaysBasis" element
     */
    public java.lang.String getAdjDaysBasis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADJDAYSBASIS$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AdjDaysBasis" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.AdjDaysBasisOepnEnum xgetAdjDaysBasis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.AdjDaysBasisOepnEnum target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.AdjDaysBasisOepnEnum)get_store().find_element_user(ADJDAYSBASIS$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "AdjDaysBasis" element
     */
    public boolean isSetAdjDaysBasis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADJDAYSBASIS$22) != 0;
        }
    }
    
    /**
     * Sets the "AdjDaysBasis" element
     */
    public void setAdjDaysBasis(java.lang.String adjDaysBasis)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADJDAYSBASIS$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADJDAYSBASIS$22);
            }
            target.setStringValue(adjDaysBasis);
        }
    }
    
    /**
     * Sets (as xml) the "AdjDaysBasis" element
     */
    public void xsetAdjDaysBasis(com.cibeg.www.esb.common.v6_0.enums.AdjDaysBasisOepnEnum adjDaysBasis)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.AdjDaysBasisOepnEnum target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.AdjDaysBasisOepnEnum)get_store().find_element_user(ADJDAYSBASIS$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.AdjDaysBasisOepnEnum)get_store().add_element_user(ADJDAYSBASIS$22);
            }
            target.set(adjDaysBasis);
        }
    }
    
    /**
     * Unsets the "AdjDaysBasis" element
     */
    public void unsetAdjDaysBasis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADJDAYSBASIS$22, 0);
        }
    }
}
