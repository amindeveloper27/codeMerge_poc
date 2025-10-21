/*
 * XML Type:  FIDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/remittances
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.remittances.impl;
/**
 * An XML FIDataType(@http://www.cibeg.com/esb/financial/objects/v2.0/remittances).
 *
 * This is a complex type.
 */
public class FIDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType
{
    
    public FIDataTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName COUNTRY$0 = 
        new javax.xml.namespace.QName("", "Country");
    private static final javax.xml.namespace.QName BANKCODE$2 = 
        new javax.xml.namespace.QName("", "BankCode");
    private static final javax.xml.namespace.QName BANKNAME$4 = 
        new javax.xml.namespace.QName("", "BankName");
    private static final javax.xml.namespace.QName BRANCHCODE$6 = 
        new javax.xml.namespace.QName("", "BranchCode");
    private static final javax.xml.namespace.QName BRANCHNAME$8 = 
        new javax.xml.namespace.QName("", "BranchName");
    private static final javax.xml.namespace.QName POSTADDR$10 = 
        new javax.xml.namespace.QName("", "PostAddr");
    private static final javax.xml.namespace.QName BIC$12 = 
        new javax.xml.namespace.QName("", "BIC");
    
    
    /**
     * Gets the "Country" element
     */
    public java.lang.String getCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRY$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Country" element
     */
    public org.apache.xmlbeans.XmlString xgetCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COUNTRY$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Country" element
     */
    public boolean isSetCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COUNTRY$0) != 0;
        }
    }
    
    /**
     * Sets the "Country" element
     */
    public void setCountry(java.lang.String country)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRY$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COUNTRY$0);
            }
            target.setStringValue(country);
        }
    }
    
    /**
     * Sets (as xml) the "Country" element
     */
    public void xsetCountry(org.apache.xmlbeans.XmlString country)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COUNTRY$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COUNTRY$0);
            }
            target.set(country);
        }
    }
    
    /**
     * Unsets the "Country" element
     */
    public void unsetCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COUNTRY$0, 0);
        }
    }
    
    /**
     * Gets the "BankCode" element
     */
    public java.lang.String getBankCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKCODE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BankCode" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC22Type xgetBankCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC22Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC22Type)get_store().find_element_user(BANKCODE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "BankCode" element
     */
    public boolean isSetBankCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BANKCODE$2) != 0;
        }
    }
    
    /**
     * Sets the "BankCode" element
     */
    public void setBankCode(java.lang.String bankCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKCODE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BANKCODE$2);
            }
            target.setStringValue(bankCode);
        }
    }
    
    /**
     * Sets (as xml) the "BankCode" element
     */
    public void xsetBankCode(com.cibeg.www.esb.common.v2_0.simpletypes.NC22Type bankCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC22Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC22Type)get_store().find_element_user(BANKCODE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC22Type)get_store().add_element_user(BANKCODE$2);
            }
            target.set(bankCode);
        }
    }
    
    /**
     * Unsets the "BankCode" element
     */
    public void unsetBankCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BANKCODE$2, 0);
        }
    }
    
    /**
     * Gets the "BankName" element
     */
    public java.lang.String getBankName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKNAME$4, 0);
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
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C40Type)get_store().find_element_user(BANKNAME$4, 0);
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
            return get_store().count_elements(BANKNAME$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKNAME$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BANKNAME$4);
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
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C40Type)get_store().find_element_user(BANKNAME$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C40Type)get_store().add_element_user(BANKNAME$4);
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
            get_store().remove_element(BANKNAME$4, 0);
        }
    }
    
    /**
     * Gets the "BranchCode" element
     */
    public java.lang.String getBranchCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHCODE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BranchCode" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC22Type xgetBranchCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC22Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC22Type)get_store().find_element_user(BRANCHCODE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "BranchCode" element
     */
    public boolean isSetBranchCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRANCHCODE$6) != 0;
        }
    }
    
    /**
     * Sets the "BranchCode" element
     */
    public void setBranchCode(java.lang.String branchCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHCODE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHCODE$6);
            }
            target.setStringValue(branchCode);
        }
    }
    
    /**
     * Sets (as xml) the "BranchCode" element
     */
    public void xsetBranchCode(com.cibeg.www.esb.common.v2_0.simpletypes.NC22Type branchCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC22Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC22Type)get_store().find_element_user(BRANCHCODE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC22Type)get_store().add_element_user(BRANCHCODE$6);
            }
            target.set(branchCode);
        }
    }
    
    /**
     * Unsets the "BranchCode" element
     */
    public void unsetBranchCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRANCHCODE$6, 0);
        }
    }
    
    /**
     * Gets the "BranchName" element
     */
    public java.lang.String getBranchName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHNAME$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BranchName" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C40Type xgetBranchName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C40Type)get_store().find_element_user(BRANCHNAME$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "BranchName" element
     */
    public boolean isSetBranchName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRANCHNAME$8) != 0;
        }
    }
    
    /**
     * Sets the "BranchName" element
     */
    public void setBranchName(java.lang.String branchName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHNAME$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHNAME$8);
            }
            target.setStringValue(branchName);
        }
    }
    
    /**
     * Sets (as xml) the "BranchName" element
     */
    public void xsetBranchName(com.cibeg.www.esb.common.v2_0.simpletypes.C40Type branchName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C40Type)get_store().find_element_user(BRANCHNAME$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C40Type)get_store().add_element_user(BRANCHNAME$8);
            }
            target.set(branchName);
        }
    }
    
    /**
     * Unsets the "BranchName" element
     */
    public void unsetBranchName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRANCHNAME$8, 0);
        }
    }
    
    /**
     * Gets the "PostAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType getPostAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType)get_store().find_element_user(POSTADDR$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PostAddr" element
     */
    public boolean isSetPostAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POSTADDR$10) != 0;
        }
    }
    
    /**
     * Sets the "PostAddr" element
     */
    public void setPostAddr(com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType postAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType)get_store().find_element_user(POSTADDR$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType)get_store().add_element_user(POSTADDR$10);
            }
            target.set(postAddr);
        }
    }
    
    /**
     * Appends and returns a new empty "PostAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType addNewPostAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType)get_store().add_element_user(POSTADDR$10);
            return target;
        }
    }
    
    /**
     * Unsets the "PostAddr" element
     */
    public void unsetPostAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POSTADDR$10, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIC$12, 0);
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
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC811Type)get_store().find_element_user(BIC$12, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIC$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BIC$12);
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
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC811Type)get_store().find_element_user(BIC$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC811Type)get_store().add_element_user(BIC$12);
            }
            target.set(bic);
        }
    }
}
