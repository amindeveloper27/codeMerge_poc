/*
 * XML Type:  CurAmtType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.commontypes.impl;
/**
 * An XML CurAmtType(@http://www.cibeg.com/esb/financial/objects/v5.5/commontypes).
 *
 * This is a complex type.
 */
public class CurAmtTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType
{
    private static final long serialVersionUID = 1L;
    
    public CurAmtTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AMT$0 = 
        new javax.xml.namespace.QName("", "Amt");
    private static final javax.xml.namespace.QName CURCODE$2 = 
        new javax.xml.namespace.QName("", "CurCode");
    
    
    /**
     * Gets the "Amt" element
     */
    public java.math.BigDecimal getAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "Amt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.ND165Type xgetAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND165Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND165Type)get_store().find_element_user(AMT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Amt" element
     */
    public void setAmt(java.math.BigDecimal amt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMT$0);
            }
            target.setBigDecimalValue(amt);
        }
    }
    
    /**
     * Sets (as xml) the "Amt" element
     */
    public void xsetAmt(com.cibeg.www.esb.common.v5_5.simpletypes.ND165Type amt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND165Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND165Type)get_store().find_element_user(AMT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND165Type)get_store().add_element_user(AMT$0);
            }
            target.set(amt);
        }
    }
    
    /**
     * Gets the "CurCode" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType getCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType)get_store().find_element_user(CURCODE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CurCode" element
     */
    public boolean isSetCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURCODE$2) != 0;
        }
    }
    
    /**
     * Sets the "CurCode" element
     */
    public void setCurCode(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType curCode)
    {
        generatedSetterHelperImpl(curCode, CURCODE$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurCode" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType addNewCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType)get_store().add_element_user(CURCODE$2);
            return target;
        }
    }
    
    /**
     * Unsets the "CurCode" element
     */
    public void unsetCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURCODE$2, 0);
        }
    }
}
