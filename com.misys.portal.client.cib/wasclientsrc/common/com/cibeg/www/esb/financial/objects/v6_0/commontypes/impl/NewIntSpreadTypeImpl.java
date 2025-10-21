/*
 * XML Type:  NewIntSpreadType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.commontypes.NewIntSpreadType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.commontypes.impl;
/**
 * An XML NewIntSpreadType(@http://www.cibeg.com/esb/financial/objects/v6.0/commontypes).
 *
 * This is a complex type.
 */
public class NewIntSpreadTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.commontypes.NewIntSpreadType
{
    private static final long serialVersionUID = 1L;
    
    public NewIntSpreadTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INTSPREAD$0 = 
        new javax.xml.namespace.QName("", "IntSpread");
    private static final javax.xml.namespace.QName DUEDT$2 = 
        new javax.xml.namespace.QName("", "DueDt");
    
    
    /**
     * Gets the "IntSpread" element
     */
    public java.lang.String getIntSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTSPREAD$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntSpread" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C15Type xgetIntSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C15Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C15Type)get_store().find_element_user(INTSPREAD$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntSpread" element
     */
    public boolean isSetIntSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTSPREAD$0) != 0;
        }
    }
    
    /**
     * Sets the "IntSpread" element
     */
    public void setIntSpread(java.lang.String intSpread)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTSPREAD$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTSPREAD$0);
            }
            target.setStringValue(intSpread);
        }
    }
    
    /**
     * Sets (as xml) the "IntSpread" element
     */
    public void xsetIntSpread(com.cibeg.www.esb.common.v6_0.simpletypes.C15Type intSpread)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C15Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C15Type)get_store().find_element_user(INTSPREAD$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C15Type)get_store().add_element_user(INTSPREAD$0);
            }
            target.set(intSpread);
        }
    }
    
    /**
     * Unsets the "IntSpread" element
     */
    public void unsetIntSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTSPREAD$0, 0);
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
