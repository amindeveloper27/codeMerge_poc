/*
 * XML Type:  NegativeListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.creditrating.NegativeListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.creditrating.impl;
/**
 * An XML NegativeListType(@http://www.cibeg.com/esb/financial/objects/v5.5/creditrating).
 *
 * This is a complex type.
 */
public class NegativeListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.creditrating.NegativeListType
{
    private static final long serialVersionUID = 1L;
    
    public NegativeListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName BANKNAME$0 = 
        new javax.xml.namespace.QName("", "BankName");
    private static final javax.xml.namespace.QName BANKNAMEVALUE$2 = 
        new javax.xml.namespace.QName("", "BankNameValue");
    private static final javax.xml.namespace.QName BRANCHNAME$4 = 
        new javax.xml.namespace.QName("", "BranchName");
    private static final javax.xml.namespace.QName BRANCHNAMEVALUE$6 = 
        new javax.xml.namespace.QName("", "BranchNameValue");
    private static final javax.xml.namespace.QName SANCTIONDT$8 = 
        new javax.xml.namespace.QName("", "SanctionDt");
    private static final javax.xml.namespace.QName BUREAULOANTYPE$10 = 
        new javax.xml.namespace.QName("", "BureauLoanType");
    private static final javax.xml.namespace.QName BUREAULOANTYPEVALUE$12 = 
        new javax.xml.namespace.QName("", "BureauLoanTypeValue");
    private static final javax.xml.namespace.QName SANCTIONAMT$14 = 
        new javax.xml.namespace.QName("", "SanctionAmt");
    private static final javax.xml.namespace.QName MAINACTIONCODE$16 = 
        new javax.xml.namespace.QName("", "MainActionCode");
    private static final javax.xml.namespace.QName MAINACTIONVALUE$18 = 
        new javax.xml.namespace.QName("", "MainActionValue");
    private static final javax.xml.namespace.QName SUBACTIONCODE$20 = 
        new javax.xml.namespace.QName("", "SubActionCode");
    private static final javax.xml.namespace.QName SUBACTIONVALUE$22 = 
        new javax.xml.namespace.QName("", "SubActionValue");
    private static final javax.xml.namespace.QName REPOTEDDT$24 = 
        new javax.xml.namespace.QName("", "RepotedDt");
    private static final javax.xml.namespace.QName LIABILITYIND$26 = 
        new javax.xml.namespace.QName("", "LiabilityInd");
    private static final javax.xml.namespace.QName LIABILITYINDVALUE$28 = 
        new javax.xml.namespace.QName("", "LiabilityIndValue");
    
    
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
    public org.apache.xmlbeans.XmlString xgetBankName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BANKNAME$0, 0);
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
    public void xsetBankName(org.apache.xmlbeans.XmlString bankName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BANKNAME$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BANKNAME$0);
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
     * Gets the "BankNameValue" element
     */
    public java.lang.String getBankNameValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKNAMEVALUE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BankNameValue" element
     */
    public org.apache.xmlbeans.XmlString xgetBankNameValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BANKNAMEVALUE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "BankNameValue" element
     */
    public boolean isSetBankNameValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BANKNAMEVALUE$2) != 0;
        }
    }
    
    /**
     * Sets the "BankNameValue" element
     */
    public void setBankNameValue(java.lang.String bankNameValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKNAMEVALUE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BANKNAMEVALUE$2);
            }
            target.setStringValue(bankNameValue);
        }
    }
    
    /**
     * Sets (as xml) the "BankNameValue" element
     */
    public void xsetBankNameValue(org.apache.xmlbeans.XmlString bankNameValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BANKNAMEVALUE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BANKNAMEVALUE$2);
            }
            target.set(bankNameValue);
        }
    }
    
    /**
     * Unsets the "BankNameValue" element
     */
    public void unsetBankNameValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BANKNAMEVALUE$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHNAME$4, 0);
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
    public org.apache.xmlbeans.XmlString xgetBranchName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHNAME$4, 0);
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
            return get_store().count_elements(BRANCHNAME$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHNAME$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHNAME$4);
            }
            target.setStringValue(branchName);
        }
    }
    
    /**
     * Sets (as xml) the "BranchName" element
     */
    public void xsetBranchName(org.apache.xmlbeans.XmlString branchName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHNAME$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BRANCHNAME$4);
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
            get_store().remove_element(BRANCHNAME$4, 0);
        }
    }
    
    /**
     * Gets the "BranchNameValue" element
     */
    public java.lang.String getBranchNameValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHNAMEVALUE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BranchNameValue" element
     */
    public org.apache.xmlbeans.XmlString xgetBranchNameValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHNAMEVALUE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "BranchNameValue" element
     */
    public boolean isSetBranchNameValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRANCHNAMEVALUE$6) != 0;
        }
    }
    
    /**
     * Sets the "BranchNameValue" element
     */
    public void setBranchNameValue(java.lang.String branchNameValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHNAMEVALUE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHNAMEVALUE$6);
            }
            target.setStringValue(branchNameValue);
        }
    }
    
    /**
     * Sets (as xml) the "BranchNameValue" element
     */
    public void xsetBranchNameValue(org.apache.xmlbeans.XmlString branchNameValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHNAMEVALUE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BRANCHNAMEVALUE$6);
            }
            target.set(branchNameValue);
        }
    }
    
    /**
     * Unsets the "BranchNameValue" element
     */
    public void unsetBranchNameValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRANCHNAMEVALUE$6, 0);
        }
    }
    
    /**
     * Gets the "SanctionDt" element
     */
    public java.lang.String getSanctionDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SANCTIONDT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SanctionDt" element
     */
    public org.apache.xmlbeans.XmlString xgetSanctionDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SANCTIONDT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "SanctionDt" element
     */
    public boolean isSetSanctionDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SANCTIONDT$8) != 0;
        }
    }
    
    /**
     * Sets the "SanctionDt" element
     */
    public void setSanctionDt(java.lang.String sanctionDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SANCTIONDT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SANCTIONDT$8);
            }
            target.setStringValue(sanctionDt);
        }
    }
    
    /**
     * Sets (as xml) the "SanctionDt" element
     */
    public void xsetSanctionDt(org.apache.xmlbeans.XmlString sanctionDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SANCTIONDT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SANCTIONDT$8);
            }
            target.set(sanctionDt);
        }
    }
    
    /**
     * Unsets the "SanctionDt" element
     */
    public void unsetSanctionDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SANCTIONDT$8, 0);
        }
    }
    
    /**
     * Gets the "BureauLoanType" element
     */
    public java.lang.String getBureauLoanType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUREAULOANTYPE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BureauLoanType" element
     */
    public org.apache.xmlbeans.XmlString xgetBureauLoanType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BUREAULOANTYPE$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "BureauLoanType" element
     */
    public boolean isSetBureauLoanType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BUREAULOANTYPE$10) != 0;
        }
    }
    
    /**
     * Sets the "BureauLoanType" element
     */
    public void setBureauLoanType(java.lang.String bureauLoanType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUREAULOANTYPE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BUREAULOANTYPE$10);
            }
            target.setStringValue(bureauLoanType);
        }
    }
    
    /**
     * Sets (as xml) the "BureauLoanType" element
     */
    public void xsetBureauLoanType(org.apache.xmlbeans.XmlString bureauLoanType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BUREAULOANTYPE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BUREAULOANTYPE$10);
            }
            target.set(bureauLoanType);
        }
    }
    
    /**
     * Unsets the "BureauLoanType" element
     */
    public void unsetBureauLoanType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BUREAULOANTYPE$10, 0);
        }
    }
    
    /**
     * Gets the "BureauLoanTypeValue" element
     */
    public java.lang.String getBureauLoanTypeValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUREAULOANTYPEVALUE$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BureauLoanTypeValue" element
     */
    public org.apache.xmlbeans.XmlString xgetBureauLoanTypeValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BUREAULOANTYPEVALUE$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "BureauLoanTypeValue" element
     */
    public boolean isSetBureauLoanTypeValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BUREAULOANTYPEVALUE$12) != 0;
        }
    }
    
    /**
     * Sets the "BureauLoanTypeValue" element
     */
    public void setBureauLoanTypeValue(java.lang.String bureauLoanTypeValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUREAULOANTYPEVALUE$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BUREAULOANTYPEVALUE$12);
            }
            target.setStringValue(bureauLoanTypeValue);
        }
    }
    
    /**
     * Sets (as xml) the "BureauLoanTypeValue" element
     */
    public void xsetBureauLoanTypeValue(org.apache.xmlbeans.XmlString bureauLoanTypeValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BUREAULOANTYPEVALUE$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BUREAULOANTYPEVALUE$12);
            }
            target.set(bureauLoanTypeValue);
        }
    }
    
    /**
     * Unsets the "BureauLoanTypeValue" element
     */
    public void unsetBureauLoanTypeValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BUREAULOANTYPEVALUE$12, 0);
        }
    }
    
    /**
     * Gets the "SanctionAmt" element
     */
    public java.lang.String getSanctionAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SANCTIONAMT$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SanctionAmt" element
     */
    public org.apache.xmlbeans.XmlString xgetSanctionAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SANCTIONAMT$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "SanctionAmt" element
     */
    public boolean isSetSanctionAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SANCTIONAMT$14) != 0;
        }
    }
    
    /**
     * Sets the "SanctionAmt" element
     */
    public void setSanctionAmt(java.lang.String sanctionAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SANCTIONAMT$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SANCTIONAMT$14);
            }
            target.setStringValue(sanctionAmt);
        }
    }
    
    /**
     * Sets (as xml) the "SanctionAmt" element
     */
    public void xsetSanctionAmt(org.apache.xmlbeans.XmlString sanctionAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SANCTIONAMT$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SANCTIONAMT$14);
            }
            target.set(sanctionAmt);
        }
    }
    
    /**
     * Unsets the "SanctionAmt" element
     */
    public void unsetSanctionAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SANCTIONAMT$14, 0);
        }
    }
    
    /**
     * Gets the "MainActionCode" element
     */
    public java.lang.String getMainActionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAINACTIONCODE$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MainActionCode" element
     */
    public org.apache.xmlbeans.XmlString xgetMainActionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MAINACTIONCODE$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "MainActionCode" element
     */
    public boolean isSetMainActionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MAINACTIONCODE$16) != 0;
        }
    }
    
    /**
     * Sets the "MainActionCode" element
     */
    public void setMainActionCode(java.lang.String mainActionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAINACTIONCODE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MAINACTIONCODE$16);
            }
            target.setStringValue(mainActionCode);
        }
    }
    
    /**
     * Sets (as xml) the "MainActionCode" element
     */
    public void xsetMainActionCode(org.apache.xmlbeans.XmlString mainActionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MAINACTIONCODE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MAINACTIONCODE$16);
            }
            target.set(mainActionCode);
        }
    }
    
    /**
     * Unsets the "MainActionCode" element
     */
    public void unsetMainActionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MAINACTIONCODE$16, 0);
        }
    }
    
    /**
     * Gets the "MainActionValue" element
     */
    public java.lang.String getMainActionValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAINACTIONVALUE$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MainActionValue" element
     */
    public org.apache.xmlbeans.XmlString xgetMainActionValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MAINACTIONVALUE$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "MainActionValue" element
     */
    public boolean isSetMainActionValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MAINACTIONVALUE$18) != 0;
        }
    }
    
    /**
     * Sets the "MainActionValue" element
     */
    public void setMainActionValue(java.lang.String mainActionValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAINACTIONVALUE$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MAINACTIONVALUE$18);
            }
            target.setStringValue(mainActionValue);
        }
    }
    
    /**
     * Sets (as xml) the "MainActionValue" element
     */
    public void xsetMainActionValue(org.apache.xmlbeans.XmlString mainActionValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MAINACTIONVALUE$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MAINACTIONVALUE$18);
            }
            target.set(mainActionValue);
        }
    }
    
    /**
     * Unsets the "MainActionValue" element
     */
    public void unsetMainActionValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MAINACTIONVALUE$18, 0);
        }
    }
    
    /**
     * Gets the "SubActionCode" element
     */
    public java.lang.String getSubActionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACTIONCODE$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SubActionCode" element
     */
    public org.apache.xmlbeans.XmlString xgetSubActionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SUBACTIONCODE$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "SubActionCode" element
     */
    public boolean isSetSubActionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SUBACTIONCODE$20) != 0;
        }
    }
    
    /**
     * Sets the "SubActionCode" element
     */
    public void setSubActionCode(java.lang.String subActionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACTIONCODE$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUBACTIONCODE$20);
            }
            target.setStringValue(subActionCode);
        }
    }
    
    /**
     * Sets (as xml) the "SubActionCode" element
     */
    public void xsetSubActionCode(org.apache.xmlbeans.XmlString subActionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SUBACTIONCODE$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SUBACTIONCODE$20);
            }
            target.set(subActionCode);
        }
    }
    
    /**
     * Unsets the "SubActionCode" element
     */
    public void unsetSubActionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SUBACTIONCODE$20, 0);
        }
    }
    
    /**
     * Gets the "SubActionValue" element
     */
    public java.lang.String getSubActionValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACTIONVALUE$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SubActionValue" element
     */
    public org.apache.xmlbeans.XmlString xgetSubActionValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SUBACTIONVALUE$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "SubActionValue" element
     */
    public boolean isSetSubActionValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SUBACTIONVALUE$22) != 0;
        }
    }
    
    /**
     * Sets the "SubActionValue" element
     */
    public void setSubActionValue(java.lang.String subActionValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACTIONVALUE$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUBACTIONVALUE$22);
            }
            target.setStringValue(subActionValue);
        }
    }
    
    /**
     * Sets (as xml) the "SubActionValue" element
     */
    public void xsetSubActionValue(org.apache.xmlbeans.XmlString subActionValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SUBACTIONVALUE$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SUBACTIONVALUE$22);
            }
            target.set(subActionValue);
        }
    }
    
    /**
     * Unsets the "SubActionValue" element
     */
    public void unsetSubActionValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SUBACTIONVALUE$22, 0);
        }
    }
    
    /**
     * Gets the "RepotedDt" element
     */
    public java.lang.String getRepotedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPOTEDDT$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RepotedDt" element
     */
    public org.apache.xmlbeans.XmlString xgetRepotedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REPOTEDDT$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "RepotedDt" element
     */
    public boolean isSetRepotedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REPOTEDDT$24) != 0;
        }
    }
    
    /**
     * Sets the "RepotedDt" element
     */
    public void setRepotedDt(java.lang.String repotedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPOTEDDT$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REPOTEDDT$24);
            }
            target.setStringValue(repotedDt);
        }
    }
    
    /**
     * Sets (as xml) the "RepotedDt" element
     */
    public void xsetRepotedDt(org.apache.xmlbeans.XmlString repotedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REPOTEDDT$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REPOTEDDT$24);
            }
            target.set(repotedDt);
        }
    }
    
    /**
     * Unsets the "RepotedDt" element
     */
    public void unsetRepotedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REPOTEDDT$24, 0);
        }
    }
    
    /**
     * Gets the "LiabilityInd" element
     */
    public java.lang.String getLiabilityInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIABILITYIND$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LiabilityInd" element
     */
    public org.apache.xmlbeans.XmlString xgetLiabilityInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LIABILITYIND$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "LiabilityInd" element
     */
    public boolean isSetLiabilityInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LIABILITYIND$26) != 0;
        }
    }
    
    /**
     * Sets the "LiabilityInd" element
     */
    public void setLiabilityInd(java.lang.String liabilityInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIABILITYIND$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LIABILITYIND$26);
            }
            target.setStringValue(liabilityInd);
        }
    }
    
    /**
     * Sets (as xml) the "LiabilityInd" element
     */
    public void xsetLiabilityInd(org.apache.xmlbeans.XmlString liabilityInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LIABILITYIND$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LIABILITYIND$26);
            }
            target.set(liabilityInd);
        }
    }
    
    /**
     * Unsets the "LiabilityInd" element
     */
    public void unsetLiabilityInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LIABILITYIND$26, 0);
        }
    }
    
    /**
     * Gets the "LiabilityIndValue" element
     */
    public java.lang.String getLiabilityIndValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIABILITYINDVALUE$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LiabilityIndValue" element
     */
    public org.apache.xmlbeans.XmlString xgetLiabilityIndValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LIABILITYINDVALUE$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "LiabilityIndValue" element
     */
    public boolean isSetLiabilityIndValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LIABILITYINDVALUE$28) != 0;
        }
    }
    
    /**
     * Sets the "LiabilityIndValue" element
     */
    public void setLiabilityIndValue(java.lang.String liabilityIndValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIABILITYINDVALUE$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LIABILITYINDVALUE$28);
            }
            target.setStringValue(liabilityIndValue);
        }
    }
    
    /**
     * Sets (as xml) the "LiabilityIndValue" element
     */
    public void xsetLiabilityIndValue(org.apache.xmlbeans.XmlString liabilityIndValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LIABILITYINDVALUE$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LIABILITYINDVALUE$28);
            }
            target.set(liabilityIndValue);
        }
    }
    
    /**
     * Unsets the "LiabilityIndValue" element
     */
    public void unsetLiabilityIndValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LIABILITYINDVALUE$28, 0);
        }
    }
}
