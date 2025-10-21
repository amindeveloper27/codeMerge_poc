/*
 * XML Type:  ProductApplInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.creditrating.ProductApplInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.creditrating.impl;
/**
 * An XML ProductApplInfoType(@http://www.cibeg.com/esb/financial/objects/v5.5/creditrating).
 *
 * This is a complex type.
 */
public class ProductApplInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.creditrating.ProductApplInfoType
{
    private static final long serialVersionUID = 1L;
    
    public ProductApplInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PRODUCTTYPE$0 = 
        new javax.xml.namespace.QName("", "ProductType");
    private static final javax.xml.namespace.QName APPLICATIONNUM$2 = 
        new javax.xml.namespace.QName("", "ApplicationNum");
    private static final javax.xml.namespace.QName APPLICATIONDT$4 = 
        new javax.xml.namespace.QName("", "ApplicationDt");
    private static final javax.xml.namespace.QName APPLICATIONAMT$6 = 
        new javax.xml.namespace.QName("", "ApplicationAmt");
    private static final javax.xml.namespace.QName LOANACCNUM$8 = 
        new javax.xml.namespace.QName("", "LoanAccNum");
    private static final javax.xml.namespace.QName BANKNAME$10 = 
        new javax.xml.namespace.QName("", "BankName");
    private static final javax.xml.namespace.QName BRANCHCODE$12 = 
        new javax.xml.namespace.QName("", "BranchCode");
    
    
    /**
     * Gets the "ProductType" element
     */
    public java.lang.String getProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTTYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProductType" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type xgetProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type)get_store().find_element_user(PRODUCTTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ProductType" element
     */
    public void setProductType(java.lang.String productType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRODUCTTYPE$0);
            }
            target.setStringValue(productType);
        }
    }
    
    /**
     * Sets (as xml) the "ProductType" element
     */
    public void xsetProductType(com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type productType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type)get_store().find_element_user(PRODUCTTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type)get_store().add_element_user(PRODUCTTYPE$0);
            }
            target.set(productType);
        }
    }
    
    /**
     * Gets the "ApplicationNum" element
     */
    public java.lang.String getApplicationNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLICATIONNUM$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ApplicationNum" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type xgetApplicationNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type)get_store().find_element_user(APPLICATIONNUM$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ApplicationNum" element
     */
    public void setApplicationNum(java.lang.String applicationNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLICATIONNUM$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPLICATIONNUM$2);
            }
            target.setStringValue(applicationNum);
        }
    }
    
    /**
     * Sets (as xml) the "ApplicationNum" element
     */
    public void xsetApplicationNum(com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type applicationNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type)get_store().find_element_user(APPLICATIONNUM$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type)get_store().add_element_user(APPLICATIONNUM$2);
            }
            target.set(applicationNum);
        }
    }
    
    /**
     * Gets the "ApplicationDt" element
     */
    public java.util.Calendar getApplicationDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLICATIONDT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ApplicationDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetApplicationDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(APPLICATIONDT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "ApplicationDt" element
     */
    public boolean isSetApplicationDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPLICATIONDT$4) != 0;
        }
    }
    
    /**
     * Sets the "ApplicationDt" element
     */
    public void setApplicationDt(java.util.Calendar applicationDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLICATIONDT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPLICATIONDT$4);
            }
            target.setCalendarValue(applicationDt);
        }
    }
    
    /**
     * Sets (as xml) the "ApplicationDt" element
     */
    public void xsetApplicationDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType applicationDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(APPLICATIONDT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(APPLICATIONDT$4);
            }
            target.set(applicationDt);
        }
    }
    
    /**
     * Unsets the "ApplicationDt" element
     */
    public void unsetApplicationDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPLICATIONDT$4, 0);
        }
    }
    
    /**
     * Gets the "ApplicationAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getApplicationAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(APPLICATIONAMT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ApplicationAmt" element
     */
    public boolean isSetApplicationAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPLICATIONAMT$6) != 0;
        }
    }
    
    /**
     * Sets the "ApplicationAmt" element
     */
    public void setApplicationAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType applicationAmt)
    {
        generatedSetterHelperImpl(applicationAmt, APPLICATIONAMT$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ApplicationAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewApplicationAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(APPLICATIONAMT$6);
            return target;
        }
    }
    
    /**
     * Unsets the "ApplicationAmt" element
     */
    public void unsetApplicationAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPLICATIONAMT$6, 0);
        }
    }
    
    /**
     * Gets the "LoanAccNum" element
     */
    public java.lang.String getLoanAccNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANACCNUM$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LoanAccNum" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type xgetLoanAccNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type)get_store().find_element_user(LOANACCNUM$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "LoanAccNum" element
     */
    public boolean isSetLoanAccNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANACCNUM$8) != 0;
        }
    }
    
    /**
     * Sets the "LoanAccNum" element
     */
    public void setLoanAccNum(java.lang.String loanAccNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANACCNUM$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANACCNUM$8);
            }
            target.setStringValue(loanAccNum);
        }
    }
    
    /**
     * Sets (as xml) the "LoanAccNum" element
     */
    public void xsetLoanAccNum(com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type loanAccNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type)get_store().find_element_user(LOANACCNUM$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type)get_store().add_element_user(LOANACCNUM$8);
            }
            target.set(loanAccNum);
        }
    }
    
    /**
     * Unsets the "LoanAccNum" element
     */
    public void unsetLoanAccNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANACCNUM$8, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKNAME$10, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetBankName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().find_element_user(BANKNAME$10, 0);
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
            return get_store().count_elements(BANKNAME$10) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKNAME$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BANKNAME$10);
            }
            target.setStringValue(bankName);
        }
    }
    
    /**
     * Sets (as xml) the "BankName" element
     */
    public void xsetBankName(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type bankName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().find_element_user(BANKNAME$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().add_element_user(BANKNAME$10);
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
            get_store().remove_element(BANKNAME$10, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHCODE$12, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetBranchCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().find_element_user(BRANCHCODE$12, 0);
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
            return get_store().count_elements(BRANCHCODE$12) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHCODE$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHCODE$12);
            }
            target.setStringValue(branchCode);
        }
    }
    
    /**
     * Sets (as xml) the "BranchCode" element
     */
    public void xsetBranchCode(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type branchCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().find_element_user(BRANCHCODE$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().add_element_user(BRANCHCODE$12);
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
            get_store().remove_element(BRANCHCODE$12, 0);
        }
    }
}
