/*
 * XML Type:  TimeFrameType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.commontypes.TimeFrameType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.commontypes.impl;
/**
 * An XML TimeFrameType(@http://www.cibeg.com/esb/financial/objects/v7.0/commontypes).
 *
 * This is a complex type.
 */
public class TimeFrameTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.commontypes.TimeFrameType
{
    private static final long serialVersionUID = 1L;
    
    public TimeFrameTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName STARTDT$0 = 
        new javax.xml.namespace.QName("", "StartDt");
    private static final javax.xml.namespace.QName ENDDT$2 = 
        new javax.xml.namespace.QName("", "EndDt");
    private static final javax.xml.namespace.QName DURATION$4 = 
        new javax.xml.namespace.QName("", "Duration");
    
    
    /**
     * Gets the "StartDt" element
     */
    public java.util.Calendar getStartDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STARTDT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "StartDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetStartDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(STARTDT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "StartDt" element
     */
    public boolean isSetStartDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STARTDT$0) != 0;
        }
    }
    
    /**
     * Sets the "StartDt" element
     */
    public void setStartDt(java.util.Calendar startDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STARTDT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STARTDT$0);
            }
            target.setCalendarValue(startDt);
        }
    }
    
    /**
     * Sets (as xml) the "StartDt" element
     */
    public void xsetStartDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType startDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(STARTDT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(STARTDT$0);
            }
            target.set(startDt);
        }
    }
    
    /**
     * Unsets the "StartDt" element
     */
    public void unsetStartDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STARTDT$0, 0);
        }
    }
    
    /**
     * Gets the "EndDt" element
     */
    public java.util.Calendar getEndDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENDDT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "EndDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetEndDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(ENDDT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "EndDt" element
     */
    public boolean isSetEndDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ENDDT$2) != 0;
        }
    }
    
    /**
     * Sets the "EndDt" element
     */
    public void setEndDt(java.util.Calendar endDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENDDT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ENDDT$2);
            }
            target.setCalendarValue(endDt);
        }
    }
    
    /**
     * Sets (as xml) the "EndDt" element
     */
    public void xsetEndDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType endDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(ENDDT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(ENDDT$2);
            }
            target.set(endDt);
        }
    }
    
    /**
     * Unsets the "EndDt" element
     */
    public void unsetEndDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ENDDT$2, 0);
        }
    }
    
    /**
     * Gets the "Duration" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.DurationType getDuration()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.DurationType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.DurationType)get_store().find_element_user(DURATION$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Duration" element
     */
    public boolean isSetDuration()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DURATION$4) != 0;
        }
    }
    
    /**
     * Sets the "Duration" element
     */
    public void setDuration(com.cibeg.www.esb.financial.objects.v7_0.commontypes.DurationType duration)
    {
        generatedSetterHelperImpl(duration, DURATION$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Duration" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.DurationType addNewDuration()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.DurationType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.DurationType)get_store().add_element_user(DURATION$4);
            return target;
        }
    }
    
    /**
     * Unsets the "Duration" element
     */
    public void unsetDuration()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DURATION$4, 0);
        }
    }
}
