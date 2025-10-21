/*
 * XML Type:  CreditInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.payments.CreditInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.payments.impl;
/**
 * An XML CreditInfoType(@http://www.cibeg.com/esb/financial/objects/v5.0/payments).
 *
 * This is a complex type.
 */
public class CreditInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.payments.CreditInfoType
{
    private static final long serialVersionUID = 1L;
    
    public CreditInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CREDITTYPE$0 = 
        new javax.xml.namespace.QName("", "CreditType");
    private static final javax.xml.namespace.QName CURAMT$2 = 
        new javax.xml.namespace.QName("", "CurAmt");
    private static final javax.xml.namespace.QName ACCTREF$4 = 
        new javax.xml.namespace.QName("", "AcctRef");
    
    
    /**
     * Gets the "CreditType" element
     */
    public java.lang.String getCreditType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITTYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CreditType" element
     */
    public org.apache.xmlbeans.XmlString xgetCreditType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CREDITTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "CreditType" element
     */
    public boolean isSetCreditType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITTYPE$0) != 0;
        }
    }
    
    /**
     * Sets the "CreditType" element
     */
    public void setCreditType(java.lang.String creditType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CREDITTYPE$0);
            }
            target.setStringValue(creditType);
        }
    }
    
    /**
     * Sets (as xml) the "CreditType" element
     */
    public void xsetCreditType(org.apache.xmlbeans.XmlString creditType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CREDITTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CREDITTYPE$0);
            }
            target.set(creditType);
        }
    }
    
    /**
     * Unsets the "CreditType" element
     */
    public void unsetCreditType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITTYPE$0, 0);
        }
    }
    
    /**
     * Gets the "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType)get_store().find_element_user(CURAMT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CurAmt" element
     */
    public boolean isSetCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURAMT$2) != 0;
        }
    }
    
    /**
     * Sets the "CurAmt" element
     */
    public void setCurAmt(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType curAmt)
    {
        generatedSetterHelperImpl(curAmt, CURAMT$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType)get_store().add_element_user(CURAMT$2);
            return target;
        }
    }
    
    /**
     * Unsets the "CurAmt" element
     */
    public void unsetCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURAMT$2, 0);
        }
    }
    
    /**
     * Gets the "AcctRef" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.AccountRefType getAcctRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.AccountRefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.AccountRefType)get_store().find_element_user(ACCTREF$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AcctRef" element
     */
    public void setAcctRef(com.cibeg.www.esb.financial.objects.v5_0.account.AccountRefType acctRef)
    {
        generatedSetterHelperImpl(acctRef, ACCTREF$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AcctRef" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.AccountRefType addNewAcctRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.AccountRefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.AccountRefType)get_store().add_element_user(ACCTREF$4);
            return target;
        }
    }
}
