/*
 * XML Type:  TermType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.commontypes.TermType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.commontypes.impl;
/**
 * An XML TermType(@http://www.cibeg.com/esb/financial/objects/v5.5/commontypes).
 *
 * This is a complex type.
 */
public class TermTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.commontypes.TermType
{
    private static final long serialVersionUID = 1L;
    
    public TermTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName COUNT$0 = 
        new javax.xml.namespace.QName("", "Count");
    private static final javax.xml.namespace.QName TERMUNITS$2 = 
        new javax.xml.namespace.QName("", "TermUnits");
    private static final javax.xml.namespace.QName DESC$4 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/commontypes", "Desc");
    
    
    /**
     * Gets the "Count" element
     */
    public long getCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNT$0, 0);
            if (target == null)
            {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    /**
     * Gets (as xml) the "Count" element
     */
    public org.apache.xmlbeans.XmlLong xgetCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(COUNT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Count" element
     */
    public boolean isSetCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COUNT$0) != 0;
        }
    }
    
    /**
     * Sets the "Count" element
     */
    public void setCount(long count)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COUNT$0);
            }
            target.setLongValue(count);
        }
    }
    
    /**
     * Sets (as xml) the "Count" element
     */
    public void xsetCount(org.apache.xmlbeans.XmlLong count)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(COUNT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(COUNT$0);
            }
            target.set(count);
        }
    }
    
    /**
     * Unsets the "Count" element
     */
    public void unsetCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COUNT$0, 0);
        }
    }
    
    /**
     * Gets the "TermUnits" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.TermUnitsEnumType.Enum getTermUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TERMUNITS$2, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v5_5.enums.TermUnitsEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "TermUnits" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.TermUnitsEnumType xgetTermUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.TermUnitsEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.TermUnitsEnumType)get_store().find_element_user(TERMUNITS$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "TermUnits" element
     */
    public boolean isSetTermUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TERMUNITS$2) != 0;
        }
    }
    
    /**
     * Sets the "TermUnits" element
     */
    public void setTermUnits(com.cibeg.www.esb.common.v5_5.enums.TermUnitsEnumType.Enum termUnits)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TERMUNITS$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TERMUNITS$2);
            }
            target.setEnumValue(termUnits);
        }
    }
    
    /**
     * Sets (as xml) the "TermUnits" element
     */
    public void xsetTermUnits(com.cibeg.www.esb.common.v5_5.enums.TermUnitsEnumType termUnits)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.TermUnitsEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.TermUnitsEnumType)get_store().find_element_user(TERMUNITS$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.TermUnitsEnumType)get_store().add_element_user(TERMUNITS$2);
            }
            target.set(termUnits);
        }
    }
    
    /**
     * Unsets the "TermUnits" element
     */
    public void unsetTermUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TERMUNITS$2, 0);
        }
    }
    
    /**
     * Gets the "Desc" element
     */
    public java.lang.String getDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Desc" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC100Type xgetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC100Type)get_store().find_element_user(DESC$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "Desc" element
     */
    public boolean isSetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DESC$4) != 0;
        }
    }
    
    /**
     * Sets the "Desc" element
     */
    public void setDesc(java.lang.String desc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DESC$4);
            }
            target.setStringValue(desc);
        }
    }
    
    /**
     * Sets (as xml) the "Desc" element
     */
    public void xsetDesc(com.cibeg.www.esb.common.v5_5.simpletypes.NC100Type desc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC100Type)get_store().find_element_user(DESC$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC100Type)get_store().add_element_user(DESC$4);
            }
            target.set(desc);
        }
    }
    
    /**
     * Unsets the "Desc" element
     */
    public void unsetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DESC$4, 0);
        }
    }
}
