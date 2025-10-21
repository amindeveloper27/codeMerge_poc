/*
 * XML Type:  LegalSelKeyTypes
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.commontypes.impl;
/**
 * An XML LegalSelKeyTypes(@http://www.cibeg.com/esb/financial/objects/v6.0/commontypes).
 *
 * This is a complex type.
 */
public class LegalSelKeyTypesImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes
{
    private static final long serialVersionUID = 1L;
    
    public LegalSelKeyTypesImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LEGALIDENTTYPE$0 = 
        new javax.xml.namespace.QName("", "LegalIdentType");
    private static final javax.xml.namespace.QName LEGALIDENTVALUE$2 = 
        new javax.xml.namespace.QName("", "LegalIdentValue");
    private static final javax.xml.namespace.QName FROMDT$4 = 
        new javax.xml.namespace.QName("", "FromDt");
    private static final javax.xml.namespace.QName TODT$6 = 
        new javax.xml.namespace.QName("", "ToDt");
    private static final javax.xml.namespace.QName RECCTRLIN$8 = 
        new javax.xml.namespace.QName("", "RecCtrlIn");
    
    
    /**
     * Gets the "LegalIdentType" element
     */
    public java.lang.String getLegalIdentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTTYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalIdentType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.LegalSelKeysEnumType xgetLegalIdentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.LegalSelKeysEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.LegalSelKeysEnumType)get_store().find_element_user(LEGALIDENTTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "LegalIdentType" element
     */
    public void setLegalIdentType(java.lang.String legalIdentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALIDENTTYPE$0);
            }
            target.setStringValue(legalIdentType);
        }
    }
    
    /**
     * Sets (as xml) the "LegalIdentType" element
     */
    public void xsetLegalIdentType(com.cibeg.www.esb.common.v6_0.enums.LegalSelKeysEnumType legalIdentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.LegalSelKeysEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.LegalSelKeysEnumType)get_store().find_element_user(LEGALIDENTTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.LegalSelKeysEnumType)get_store().add_element_user(LEGALIDENTTYPE$0);
            }
            target.set(legalIdentType);
        }
    }
    
    /**
     * Gets the "LegalIdentValue" element
     */
    public java.lang.String getLegalIdentValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTVALUE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalIdentValue" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetLegalIdentValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(LEGALIDENTVALUE$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "LegalIdentValue" element
     */
    public void setLegalIdentValue(java.lang.String legalIdentValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTVALUE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALIDENTVALUE$2);
            }
            target.setStringValue(legalIdentValue);
        }
    }
    
    /**
     * Sets (as xml) the "LegalIdentValue" element
     */
    public void xsetLegalIdentValue(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type legalIdentValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(LEGALIDENTVALUE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(LEGALIDENTVALUE$2);
            }
            target.set(legalIdentValue);
        }
    }
    
    /**
     * Gets the "FromDt" element
     */
    public java.util.Calendar getFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FROMDT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "FromDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(FROMDT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "FromDt" element
     */
    public boolean isSetFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FROMDT$4) != 0;
        }
    }
    
    /**
     * Sets the "FromDt" element
     */
    public void setFromDt(java.util.Calendar fromDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FROMDT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FROMDT$4);
            }
            target.setCalendarValue(fromDt);
        }
    }
    
    /**
     * Sets (as xml) the "FromDt" element
     */
    public void xsetFromDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType fromDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(FROMDT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(FROMDT$4);
            }
            target.set(fromDt);
        }
    }
    
    /**
     * Unsets the "FromDt" element
     */
    public void unsetFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FROMDT$4, 0);
        }
    }
    
    /**
     * Gets the "ToDt" element
     */
    public java.util.Calendar getToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TODT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ToDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(TODT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ToDt" element
     */
    public boolean isSetToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TODT$6) != 0;
        }
    }
    
    /**
     * Sets the "ToDt" element
     */
    public void setToDt(java.util.Calendar toDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TODT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TODT$6);
            }
            target.setCalendarValue(toDt);
        }
    }
    
    /**
     * Sets (as xml) the "ToDt" element
     */
    public void xsetToDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType toDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(TODT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(TODT$6);
            }
            target.set(toDt);
        }
    }
    
    /**
     * Unsets the "ToDt" element
     */
    public void unsetToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TODT$6, 0);
        }
    }
    
    /**
     * Gets the "RecCtrlIn" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecCtrlInType getRecCtrlIn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecCtrlInType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecCtrlInType)get_store().find_element_user(RECCTRLIN$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RecCtrlIn" element
     */
    public boolean isSetRecCtrlIn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RECCTRLIN$8) != 0;
        }
    }
    
    /**
     * Sets the "RecCtrlIn" element
     */
    public void setRecCtrlIn(com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecCtrlInType recCtrlIn)
    {
        generatedSetterHelperImpl(recCtrlIn, RECCTRLIN$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RecCtrlIn" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecCtrlInType addNewRecCtrlIn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecCtrlInType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecCtrlInType)get_store().add_element_user(RECCTRLIN$8);
            return target;
        }
    }
    
    /**
     * Unsets the "RecCtrlIn" element
     */
    public void unsetRecCtrlIn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RECCTRLIN$8, 0);
        }
    }
}
