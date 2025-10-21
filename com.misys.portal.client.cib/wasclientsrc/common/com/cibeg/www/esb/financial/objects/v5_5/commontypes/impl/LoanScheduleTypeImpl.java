/*
 * XML Type:  LoanScheduleType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.commontypes.LoanScheduleType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.commontypes.impl;
/**
 * An XML LoanScheduleType(@http://www.cibeg.com/esb/financial/objects/v5.5/commontypes).
 *
 * This is a complex type.
 */
public class LoanScheduleTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.commontypes.LoanScheduleType
{
    private static final long serialVersionUID = 1L;
    
    public LoanScheduleTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCHEDGENMETHOD$0 = 
        new javax.xml.namespace.QName("", "SchedGenMethod");
    private static final javax.xml.namespace.QName BASEDTKEY$2 = 
        new javax.xml.namespace.QName("", "BaseDtKey");
    private static final javax.xml.namespace.QName SCHEDULE$4 = 
        new javax.xml.namespace.QName("", "Schedule");
    
    
    /**
     * Gets the "SchedGenMethod" element
     */
    public java.lang.String getSchedGenMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCHEDGENMETHOD$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SchedGenMethod" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.ForwardBackwardKeyOpenEnum xgetSchedGenMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.ForwardBackwardKeyOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.ForwardBackwardKeyOpenEnum)get_store().find_element_user(SCHEDGENMETHOD$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SchedGenMethod" element
     */
    public void setSchedGenMethod(java.lang.String schedGenMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCHEDGENMETHOD$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCHEDGENMETHOD$0);
            }
            target.setStringValue(schedGenMethod);
        }
    }
    
    /**
     * Sets (as xml) the "SchedGenMethod" element
     */
    public void xsetSchedGenMethod(com.cibeg.www.esb.common.v5_5.enums.ForwardBackwardKeyOpenEnum schedGenMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.ForwardBackwardKeyOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.ForwardBackwardKeyOpenEnum)get_store().find_element_user(SCHEDGENMETHOD$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.ForwardBackwardKeyOpenEnum)get_store().add_element_user(SCHEDGENMETHOD$0);
            }
            target.set(schedGenMethod);
        }
    }
    
    /**
     * Gets the "BaseDtKey" element
     */
    public java.lang.String getBaseDtKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BASEDTKEY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BaseDtKey" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.BaseDateKeyOpenEnum xgetBaseDtKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.BaseDateKeyOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.BaseDateKeyOpenEnum)get_store().find_element_user(BASEDTKEY$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "BaseDtKey" element
     */
    public void setBaseDtKey(java.lang.String baseDtKey)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BASEDTKEY$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BASEDTKEY$2);
            }
            target.setStringValue(baseDtKey);
        }
    }
    
    /**
     * Sets (as xml) the "BaseDtKey" element
     */
    public void xsetBaseDtKey(com.cibeg.www.esb.common.v5_5.enums.BaseDateKeyOpenEnum baseDtKey)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.BaseDateKeyOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.BaseDateKeyOpenEnum)get_store().find_element_user(BASEDTKEY$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.BaseDateKeyOpenEnum)get_store().add_element_user(BASEDTKEY$2);
            }
            target.set(baseDtKey);
        }
    }
    
    /**
     * Gets array of all "Schedule" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType[] getScheduleArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SCHEDULE$4, targetList);
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType[] result = new com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Schedule" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType getScheduleArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType)get_store().find_element_user(SCHEDULE$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Schedule" element
     */
    public int sizeOfScheduleArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCHEDULE$4);
        }
    }
    
    /**
     * Sets array of all "Schedule" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setScheduleArray(com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType[] scheduleArray)
    {
        check_orphaned();
        arraySetterHelper(scheduleArray, SCHEDULE$4);
    }
    
    /**
     * Sets ith "Schedule" element
     */
    public void setScheduleArray(int i, com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType schedule)
    {
        generatedSetterHelperImpl(schedule, SCHEDULE$4, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Schedule" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType insertNewSchedule(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType)get_store().insert_element_user(SCHEDULE$4, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Schedule" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType addNewSchedule()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType)get_store().add_element_user(SCHEDULE$4);
            return target;
        }
    }
    
    /**
     * Removes the ith "Schedule" element
     */
    public void removeSchedule(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCHEDULE$4, i);
        }
    }
}
