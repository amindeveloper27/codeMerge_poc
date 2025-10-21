/*
 * XML Type:  NostroAcctSelKeysType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.account.NostroAcctSelKeysType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.account.impl;
/**
 * An XML NostroAcctSelKeysType(@http://www.cibeg.com/esb/financial/objects/v6.0/Account).
 *
 * This is a complex type.
 */
public class NostroAcctSelKeysTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.account.NostroAcctSelKeysType
{
    private static final long serialVersionUID = 1L;
    
    public NostroAcctSelKeysTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CURCODE$0 = 
        new javax.xml.namespace.QName("", "CurCode");
    private static final javax.xml.namespace.QName RECCTRLIN$2 = 
        new javax.xml.namespace.QName("", "RecCtrlIn");
    
    
    /**
     * Gets the "CurCode" element
     */
    public java.lang.String getCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURCODE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CurCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType xgetCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType)get_store().find_element_user(CURCODE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CurCode" element
     */
    public void setCurCode(java.lang.String curCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURCODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURCODE$0);
            }
            target.setStringValue(curCode);
        }
    }
    
    /**
     * Sets (as xml) the "CurCode" element
     */
    public void xsetCurCode(com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType curCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType)get_store().find_element_user(CURCODE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType)get_store().add_element_user(CURCODE$0);
            }
            target.set(curCode);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecCtrlInType)get_store().find_element_user(RECCTRLIN$2, 0);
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
            return get_store().count_elements(RECCTRLIN$2) != 0;
        }
    }
    
    /**
     * Sets the "RecCtrlIn" element
     */
    public void setRecCtrlIn(com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecCtrlInType recCtrlIn)
    {
        generatedSetterHelperImpl(recCtrlIn, RECCTRLIN$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecCtrlInType)get_store().add_element_user(RECCTRLIN$2);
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
            get_store().remove_element(RECCTRLIN$2, 0);
        }
    }
}
