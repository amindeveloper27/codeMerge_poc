/*
 * XML Type:  IntermediaryBankType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/remittances
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.remittances.impl;
/**
 * An XML IntermediaryBankType(@http://www.cibeg.com/esb/financial/objects/v2.0/remittances).
 *
 * This is a complex type.
 */
public class IntermediaryBankTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType
{
    
    public IntermediaryBankTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName BANKNAME$0 = 
        new javax.xml.namespace.QName("", "BankName");
    private static final javax.xml.namespace.QName BIC$2 = 
        new javax.xml.namespace.QName("", "BIC");
    private static final javax.xml.namespace.QName INTERMEDIARYACCTNUM$4 = 
        new javax.xml.namespace.QName("", "IntermediaryAcctNum");
    private static final javax.xml.namespace.QName CLEARINGTYPE$6 = 
        new javax.xml.namespace.QName("", "ClearingType");
    
    
    /**
     * Gets the "BankName" element
     */
    public java.lang.String getBankName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKNAME$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BankName" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C40Type xgetBankName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C40Type)get_store().find_element_user(BANKNAME$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "BankName" element
     */
    public boolean isSetBankName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BANKNAME$0) != 0;
        }
    }
    
    /**
     * Sets the "BankName" element
     */
    public void setBankName(java.lang.String bankName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKNAME$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BANKNAME$0);
            }
            target.setStringValue(bankName);
        }
    }
    
    /**
     * Sets (as xml) the "BankName" element
     */
    public void xsetBankName(com.cibeg.www.esb.common.v2_0.simpletypes.C40Type bankName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C40Type)get_store().find_element_user(BANKNAME$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C40Type)get_store().add_element_user(BANKNAME$0);
            }
            target.set(bankName);
        }
    }
    
    /**
     * Unsets the "BankName" element
     */
    public void unsetBankName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BANKNAME$0, 0);
        }
    }
    
    /**
     * Gets the "BIC" element
     */
    public java.lang.String getBIC()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIC$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BIC" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC811Type xgetBIC()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC811Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC811Type)get_store().find_element_user(BIC$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "BIC" element
     */
    public void setBIC(java.lang.String bic)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIC$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BIC$2);
            }
            target.setStringValue(bic);
        }
    }
    
    /**
     * Sets (as xml) the "BIC" element
     */
    public void xsetBIC(com.cibeg.www.esb.common.v2_0.simpletypes.NC811Type bic)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC811Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC811Type)get_store().find_element_user(BIC$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC811Type)get_store().add_element_user(BIC$2);
            }
            target.set(bic);
        }
    }
    
    /**
     * Gets the "IntermediaryAcctNum" element
     */
    public java.lang.String getIntermediaryAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERMEDIARYACCTNUM$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntermediaryAcctNum" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType xgetIntermediaryAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType)get_store().find_element_user(INTERMEDIARYACCTNUM$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntermediaryAcctNum" element
     */
    public boolean isSetIntermediaryAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTERMEDIARYACCTNUM$4) != 0;
        }
    }
    
    /**
     * Sets the "IntermediaryAcctNum" element
     */
    public void setIntermediaryAcctNum(java.lang.String intermediaryAcctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERMEDIARYACCTNUM$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTERMEDIARYACCTNUM$4);
            }
            target.setStringValue(intermediaryAcctNum);
        }
    }
    
    /**
     * Sets (as xml) the "IntermediaryAcctNum" element
     */
    public void xsetIntermediaryAcctNum(com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType intermediaryAcctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType)get_store().find_element_user(INTERMEDIARYACCTNUM$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType)get_store().add_element_user(INTERMEDIARYACCTNUM$4);
            }
            target.set(intermediaryAcctNum);
        }
    }
    
    /**
     * Unsets the "IntermediaryAcctNum" element
     */
    public void unsetIntermediaryAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTERMEDIARYACCTNUM$4, 0);
        }
    }
    
    /**
     * Gets the "ClearingType" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.ClearingType getClearingType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.ClearingType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.ClearingType)get_store().find_element_user(CLEARINGTYPE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ClearingType" element
     */
    public boolean isSetClearingType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLEARINGTYPE$6) != 0;
        }
    }
    
    /**
     * Sets the "ClearingType" element
     */
    public void setClearingType(com.cibeg.www.esb.financial.objects.v2_0.payments.ClearingType clearingType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.ClearingType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.ClearingType)get_store().find_element_user(CLEARINGTYPE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.payments.ClearingType)get_store().add_element_user(CLEARINGTYPE$6);
            }
            target.set(clearingType);
        }
    }
    
    /**
     * Appends and returns a new empty "ClearingType" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.ClearingType addNewClearingType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.ClearingType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.ClearingType)get_store().add_element_user(CLEARINGTYPE$6);
            return target;
        }
    }
    
    /**
     * Unsets the "ClearingType" element
     */
    public void unsetClearingType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLEARINGTYPE$6, 0);
        }
    }
}
