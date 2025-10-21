/*
 * XML Type:  DebitInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.payments.DebitInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.payments.impl;
/**
 * An XML DebitInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/payments).
 *
 * This is a complex type.
 */
public class DebitInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.payments.DebitInfoType
{
    private static final long serialVersionUID = 1L;
    
    public DebitInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DEBITTYPE$0 = 
        new javax.xml.namespace.QName("", "DebitType");
    private static final javax.xml.namespace.QName ACCTREF$2 = 
        new javax.xml.namespace.QName("", "AcctRef");
    private static final javax.xml.namespace.QName CURAMT$4 = 
        new javax.xml.namespace.QName("", "CurAmt");
    
    
    /**
     * Gets the "DebitType" element
     */
    public java.lang.String getDebitType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEBITTYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DebitType" element
     */
    public org.apache.xmlbeans.XmlString xgetDebitType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DEBITTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "DebitType" element
     */
    public boolean isSetDebitType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DEBITTYPE$0) != 0;
        }
    }
    
    /**
     * Sets the "DebitType" element
     */
    public void setDebitType(java.lang.String debitType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEBITTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DEBITTYPE$0);
            }
            target.setStringValue(debitType);
        }
    }
    
    /**
     * Sets (as xml) the "DebitType" element
     */
    public void xsetDebitType(org.apache.xmlbeans.XmlString debitType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DEBITTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DEBITTYPE$0);
            }
            target.set(debitType);
        }
    }
    
    /**
     * Unsets the "DebitType" element
     */
    public void unsetDebitType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DEBITTYPE$0, 0);
        }
    }
    
    /**
     * Gets the "AcctRef" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.AccountRefType getAcctRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.AccountRefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.AccountRefType)get_store().find_element_user(ACCTREF$2, 0);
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
    public void setAcctRef(com.cibeg.www.esb.financial.objects.v6_0.account.AccountRefType acctRef)
    {
        generatedSetterHelperImpl(acctRef, ACCTREF$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AcctRef" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.AccountRefType addNewAcctRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.AccountRefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.AccountRefType)get_store().add_element_user(ACCTREF$2);
            return target;
        }
    }
    
    /**
     * Gets the "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(CURAMT$4, 0);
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
            return get_store().count_elements(CURAMT$4) != 0;
        }
    }
    
    /**
     * Sets the "CurAmt" element
     */
    public void setCurAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType curAmt)
    {
        generatedSetterHelperImpl(curAmt, CURAMT$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(CURAMT$4);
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
            get_store().remove_element(CURAMT$4, 0);
        }
    }
}
