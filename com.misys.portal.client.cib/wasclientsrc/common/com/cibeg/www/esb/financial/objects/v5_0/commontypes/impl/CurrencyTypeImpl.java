/*
 * XML Type:  CurrencyType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.commontypes.impl;
/**
 * An XML CurrencyType(@http://www.cibeg.com/esb/financial/objects/v5.0/commontypes).
 *
 * This is a complex type.
 */
public class CurrencyTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType
{
    private static final long serialVersionUID = 1L;
    
    public CurrencyTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CURCODETYPE$0 = 
        new javax.xml.namespace.QName("", "CurCodeType");
    private static final javax.xml.namespace.QName CURCODEVALUE$2 = 
        new javax.xml.namespace.QName("", "CurCodeValue");
    
    
    /**
     * Gets the "CurCodeType" element
     */
    public java.lang.String getCurCodeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURCODETYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CurCodeType" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.CurrencyCodeTypeOpenEnumType xgetCurCodeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.CurrencyCodeTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.CurrencyCodeTypeOpenEnumType)get_store().find_element_user(CURCODETYPE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "CurCodeType" element
     */
    public boolean isSetCurCodeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURCODETYPE$0) != 0;
        }
    }
    
    /**
     * Sets the "CurCodeType" element
     */
    public void setCurCodeType(java.lang.String curCodeType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURCODETYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURCODETYPE$0);
            }
            target.setStringValue(curCodeType);
        }
    }
    
    /**
     * Sets (as xml) the "CurCodeType" element
     */
    public void xsetCurCodeType(com.cibeg.www.esb.common.v5_0.enums.CurrencyCodeTypeOpenEnumType curCodeType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.CurrencyCodeTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.CurrencyCodeTypeOpenEnumType)get_store().find_element_user(CURCODETYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.CurrencyCodeTypeOpenEnumType)get_store().add_element_user(CURCODETYPE$0);
            }
            target.set(curCodeType);
        }
    }
    
    /**
     * Unsets the "CurCodeType" element
     */
    public void unsetCurCodeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURCODETYPE$0, 0);
        }
    }
    
    /**
     * Gets the "CurCodeValue" element
     */
    public java.lang.String getCurCodeValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURCODEVALUE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CurCodeValue" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.CurrencyCodeValueType xgetCurCodeValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.CurrencyCodeValueType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.CurrencyCodeValueType)get_store().find_element_user(CURCODEVALUE$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CurCodeValue" element
     */
    public void setCurCodeValue(java.lang.String curCodeValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURCODEVALUE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURCODEVALUE$2);
            }
            target.setStringValue(curCodeValue);
        }
    }
    
    /**
     * Sets (as xml) the "CurCodeValue" element
     */
    public void xsetCurCodeValue(com.cibeg.www.esb.common.v5_0.simpletypes.CurrencyCodeValueType curCodeValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.CurrencyCodeValueType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.CurrencyCodeValueType)get_store().find_element_user(CURCODEVALUE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.CurrencyCodeValueType)get_store().add_element_user(CURCODEVALUE$2);
            }
            target.set(curCodeValue);
        }
    }
}
