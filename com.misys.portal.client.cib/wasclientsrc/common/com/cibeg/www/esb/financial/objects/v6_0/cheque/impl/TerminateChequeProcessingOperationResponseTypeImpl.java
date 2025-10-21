/*
 * XML Type:  TerminateChequeProcessingOperationResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cheque
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cheque.impl;
/**
 * An XML TerminateChequeProcessingOperationResponseType(@http://www.cibeg.com/esb/financial/objects/v6.0/cheque).
 *
 * This is a complex type.
 */
public class TerminateChequeProcessingOperationResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationResponseType
{
    private static final long serialVersionUID = 1L;
    
    public TerminateChequeProcessingOperationResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTNUM$0 = 
        new javax.xml.namespace.QName("", "AcctNum");
    private static final javax.xml.namespace.QName OVERRIDERETURN$2 = 
        new javax.xml.namespace.QName("", "OverrideReturn");
    
    
    /**
     * Gets the "AcctNum" element
     */
    public java.lang.String getAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctNum" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C12Type xgetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C12Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C12Type)get_store().find_element_user(ACCTNUM$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctNum" element
     */
    public boolean isSetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTNUM$0) != 0;
        }
    }
    
    /**
     * Sets the "AcctNum" element
     */
    public void setAcctNum(java.lang.String acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTNUM$0);
            }
            target.setStringValue(acctNum);
        }
    }
    
    /**
     * Sets (as xml) the "AcctNum" element
     */
    public void xsetAcctNum(com.cibeg.www.esb.common.v6_0.simpletypes.C12Type acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C12Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C12Type)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C12Type)get_store().add_element_user(ACCTNUM$0);
            }
            target.set(acctNum);
        }
    }
    
    /**
     * Unsets the "AcctNum" element
     */
    public void unsetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTNUM$0, 0);
        }
    }
    
    /**
     * Gets the "OverrideReturn" element
     */
    public java.lang.String getOverrideReturn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVERRIDERETURN$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OverrideReturn" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C255Type xgetOverrideReturn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().find_element_user(OVERRIDERETURN$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "OverrideReturn" element
     */
    public boolean isSetOverrideReturn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVERRIDERETURN$2) != 0;
        }
    }
    
    /**
     * Sets the "OverrideReturn" element
     */
    public void setOverrideReturn(java.lang.String overrideReturn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVERRIDERETURN$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OVERRIDERETURN$2);
            }
            target.setStringValue(overrideReturn);
        }
    }
    
    /**
     * Sets (as xml) the "OverrideReturn" element
     */
    public void xsetOverrideReturn(com.cibeg.www.esb.common.v6_0.simpletypes.C255Type overrideReturn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().find_element_user(OVERRIDERETURN$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().add_element_user(OVERRIDERETURN$2);
            }
            target.set(overrideReturn);
        }
    }
    
    /**
     * Unsets the "OverrideReturn" element
     */
    public void unsetOverrideReturn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVERRIDERETURN$2, 0);
        }
    }
}
