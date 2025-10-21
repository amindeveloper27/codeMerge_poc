/*
 * XML Type:  PropertyAppraisalInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/loans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.loans.impl;
/**
 * An XML PropertyAppraisalInfoType(@http://www.cibeg.com/esb/financial/objects/v5.5/loans).
 *
 * This is a complex type.
 */
public class PropertyAppraisalInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType
{
    private static final long serialVersionUID = 1L;
    
    public PropertyAppraisalInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName VALUE$0 = 
        new javax.xml.namespace.QName("", "Value");
    private static final javax.xml.namespace.QName FORIEGNVALUE$2 = 
        new javax.xml.namespace.QName("", "ForiegnValue");
    private static final javax.xml.namespace.QName LISTEDNAME$4 = 
        new javax.xml.namespace.QName("", "ListedName");
    private static final javax.xml.namespace.QName LISTEDNUMBER$6 = 
        new javax.xml.namespace.QName("", "ListedNumber");
    private static final javax.xml.namespace.QName APPRDT$8 = 
        new javax.xml.namespace.QName("", "ApprDt");
    
    
    /**
     * Gets the "Value" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(VALUE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Value" element
     */
    public boolean isSetValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(VALUE$0) != 0;
        }
    }
    
    /**
     * Sets the "Value" element
     */
    public void setValue(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType value)
    {
        generatedSetterHelperImpl(value, VALUE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Value" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(VALUE$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Value" element
     */
    public void unsetValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(VALUE$0, 0);
        }
    }
    
    /**
     * Gets the "ForiegnValue" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getForiegnValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(FORIEGNVALUE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ForiegnValue" element
     */
    public boolean isSetForiegnValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FORIEGNVALUE$2) != 0;
        }
    }
    
    /**
     * Sets the "ForiegnValue" element
     */
    public void setForiegnValue(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType foriegnValue)
    {
        generatedSetterHelperImpl(foriegnValue, FORIEGNVALUE$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ForiegnValue" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewForiegnValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(FORIEGNVALUE$2);
            return target;
        }
    }
    
    /**
     * Unsets the "ForiegnValue" element
     */
    public void unsetForiegnValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FORIEGNVALUE$2, 0);
        }
    }
    
    /**
     * Gets the "ListedName" element
     */
    public java.lang.String getListedName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LISTEDNAME$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ListedName" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetListedName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(LISTEDNAME$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "ListedName" element
     */
    public boolean isSetListedName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LISTEDNAME$4) != 0;
        }
    }
    
    /**
     * Sets the "ListedName" element
     */
    public void setListedName(java.lang.String listedName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LISTEDNAME$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LISTEDNAME$4);
            }
            target.setStringValue(listedName);
        }
    }
    
    /**
     * Sets (as xml) the "ListedName" element
     */
    public void xsetListedName(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type listedName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(LISTEDNAME$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(LISTEDNAME$4);
            }
            target.set(listedName);
        }
    }
    
    /**
     * Unsets the "ListedName" element
     */
    public void unsetListedName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LISTEDNAME$4, 0);
        }
    }
    
    /**
     * Gets the "ListedNumber" element
     */
    public java.lang.String getListedNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LISTEDNUMBER$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ListedNumber" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetListedNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(LISTEDNUMBER$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ListedNumber" element
     */
    public boolean isSetListedNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LISTEDNUMBER$6) != 0;
        }
    }
    
    /**
     * Sets the "ListedNumber" element
     */
    public void setListedNumber(java.lang.String listedNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LISTEDNUMBER$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LISTEDNUMBER$6);
            }
            target.setStringValue(listedNumber);
        }
    }
    
    /**
     * Sets (as xml) the "ListedNumber" element
     */
    public void xsetListedNumber(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type listedNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(LISTEDNUMBER$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(LISTEDNUMBER$6);
            }
            target.set(listedNumber);
        }
    }
    
    /**
     * Unsets the "ListedNumber" element
     */
    public void unsetListedNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LISTEDNUMBER$6, 0);
        }
    }
    
    /**
     * Gets the "ApprDt" element
     */
    public java.util.Calendar getApprDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPRDT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ApprDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetApprDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(APPRDT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "ApprDt" element
     */
    public boolean isSetApprDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPRDT$8) != 0;
        }
    }
    
    /**
     * Sets the "ApprDt" element
     */
    public void setApprDt(java.util.Calendar apprDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPRDT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPRDT$8);
            }
            target.setCalendarValue(apprDt);
        }
    }
    
    /**
     * Sets (as xml) the "ApprDt" element
     */
    public void xsetApprDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType apprDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(APPRDT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(APPRDT$8);
            }
            target.set(apprDt);
        }
    }
    
    /**
     * Unsets the "ApprDt" element
     */
    public void unsetApprDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPRDT$8, 0);
        }
    }
}
