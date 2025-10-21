/*
 * XML Type:  PmtInstructionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.payments.impl;
/**
 * An XML PmtInstructionType(@http://www.cibeg.com/esb/financial/objects/v5.0/payments).
 *
 * This is a complex type.
 */
public class PmtInstructionTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType
{
    private static final long serialVersionUID = 1L;
    
    public PmtInstructionTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PMTMETHOD$0 = 
        new javax.xml.namespace.QName("", "PmtMethod");
    private static final javax.xml.namespace.QName INTERMEDIARYBANK$2 = 
        new javax.xml.namespace.QName("", "IntermediaryBank");
    private static final javax.xml.namespace.QName ORDERINGCUSTOMERBANK$4 = 
        new javax.xml.namespace.QName("", "OrderingCustomerBank");
    private static final javax.xml.namespace.QName ORDERINGCUSTOMERACCTNUM$6 = 
        new javax.xml.namespace.QName("", "OrderingCustomerAcctNum");
    private static final javax.xml.namespace.QName PMTDETAILS$8 = 
        new javax.xml.namespace.QName("", "PmtDetails");
    private static final javax.xml.namespace.QName BANKTOBANKOUTINSTRUCTION$10 = 
        new javax.xml.namespace.QName("", "BankToBankOutInstruction");
    private static final javax.xml.namespace.QName CREDITACCTNUM$12 = 
        new javax.xml.namespace.QName("", "CreditAcctNum");
    private static final javax.xml.namespace.QName CUSTOMERSPREAD$14 = 
        new javax.xml.namespace.QName("", "CustomerSpread");
    private static final javax.xml.namespace.QName FREEMARKETCODE$16 = 
        new javax.xml.namespace.QName("", "FreeMarketCode");
    private static final javax.xml.namespace.QName REMARKS$18 = 
        new javax.xml.namespace.QName("", "Remarks");
    private static final javax.xml.namespace.QName MEMO$20 = 
        new javax.xml.namespace.QName("", "Memo");
    
    
    /**
     * Gets the "PmtMethod" element
     */
    public java.lang.String getPmtMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMTMETHOD$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PmtMethod" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.PmtMethodEnumOpenType xgetPmtMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.PmtMethodEnumOpenType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.PmtMethodEnumOpenType)get_store().find_element_user(PMTMETHOD$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "PmtMethod" element
     */
    public boolean isSetPmtMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PMTMETHOD$0) != 0;
        }
    }
    
    /**
     * Sets the "PmtMethod" element
     */
    public void setPmtMethod(java.lang.String pmtMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMTMETHOD$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PMTMETHOD$0);
            }
            target.setStringValue(pmtMethod);
        }
    }
    
    /**
     * Sets (as xml) the "PmtMethod" element
     */
    public void xsetPmtMethod(com.cibeg.www.esb.common.v5_0.enums.PmtMethodEnumOpenType pmtMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.PmtMethodEnumOpenType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.PmtMethodEnumOpenType)get_store().find_element_user(PMTMETHOD$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.PmtMethodEnumOpenType)get_store().add_element_user(PMTMETHOD$0);
            }
            target.set(pmtMethod);
        }
    }
    
    /**
     * Unsets the "PmtMethod" element
     */
    public void unsetPmtMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PMTMETHOD$0, 0);
        }
    }
    
    /**
     * Gets the "IntermediaryBank" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.remittances.IntermediaryBankType getIntermediaryBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.remittances.IntermediaryBankType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.remittances.IntermediaryBankType)get_store().find_element_user(INTERMEDIARYBANK$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "IntermediaryBank" element
     */
    public boolean isSetIntermediaryBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTERMEDIARYBANK$2) != 0;
        }
    }
    
    /**
     * Sets the "IntermediaryBank" element
     */
    public void setIntermediaryBank(com.cibeg.www.esb.financial.objects.v5_0.remittances.IntermediaryBankType intermediaryBank)
    {
        generatedSetterHelperImpl(intermediaryBank, INTERMEDIARYBANK$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "IntermediaryBank" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.remittances.IntermediaryBankType addNewIntermediaryBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.remittances.IntermediaryBankType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.remittances.IntermediaryBankType)get_store().add_element_user(INTERMEDIARYBANK$2);
            return target;
        }
    }
    
    /**
     * Unsets the "IntermediaryBank" element
     */
    public void unsetIntermediaryBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTERMEDIARYBANK$2, 0);
        }
    }
    
    /**
     * Gets the "OrderingCustomerBank" element
     */
    public java.lang.String getOrderingCustomerBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERINGCUSTOMERBANK$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OrderingCustomerBank" element
     */
    public org.apache.xmlbeans.XmlString xgetOrderingCustomerBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ORDERINGCUSTOMERBANK$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "OrderingCustomerBank" element
     */
    public boolean isSetOrderingCustomerBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORDERINGCUSTOMERBANK$4) != 0;
        }
    }
    
    /**
     * Sets the "OrderingCustomerBank" element
     */
    public void setOrderingCustomerBank(java.lang.String orderingCustomerBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERINGCUSTOMERBANK$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERINGCUSTOMERBANK$4);
            }
            target.setStringValue(orderingCustomerBank);
        }
    }
    
    /**
     * Sets (as xml) the "OrderingCustomerBank" element
     */
    public void xsetOrderingCustomerBank(org.apache.xmlbeans.XmlString orderingCustomerBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ORDERINGCUSTOMERBANK$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ORDERINGCUSTOMERBANK$4);
            }
            target.set(orderingCustomerBank);
        }
    }
    
    /**
     * Unsets the "OrderingCustomerBank" element
     */
    public void unsetOrderingCustomerBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORDERINGCUSTOMERBANK$4, 0);
        }
    }
    
    /**
     * Gets the "OrderingCustomerAcctNum" element
     */
    public java.lang.String getOrderingCustomerAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERINGCUSTOMERACCTNUM$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OrderingCustomerAcctNum" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType xgetOrderingCustomerAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType)get_store().find_element_user(ORDERINGCUSTOMERACCTNUM$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "OrderingCustomerAcctNum" element
     */
    public boolean isSetOrderingCustomerAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORDERINGCUSTOMERACCTNUM$6) != 0;
        }
    }
    
    /**
     * Sets the "OrderingCustomerAcctNum" element
     */
    public void setOrderingCustomerAcctNum(java.lang.String orderingCustomerAcctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERINGCUSTOMERACCTNUM$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERINGCUSTOMERACCTNUM$6);
            }
            target.setStringValue(orderingCustomerAcctNum);
        }
    }
    
    /**
     * Sets (as xml) the "OrderingCustomerAcctNum" element
     */
    public void xsetOrderingCustomerAcctNum(com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType orderingCustomerAcctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType)get_store().find_element_user(ORDERINGCUSTOMERACCTNUM$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType)get_store().add_element_user(ORDERINGCUSTOMERACCTNUM$6);
            }
            target.set(orderingCustomerAcctNum);
        }
    }
    
    /**
     * Unsets the "OrderingCustomerAcctNum" element
     */
    public void unsetOrderingCustomerAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORDERINGCUSTOMERACCTNUM$6, 0);
        }
    }
    
    /**
     * Gets the "PmtDetails" element
     */
    public java.lang.String getPmtDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMTDETAILS$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PmtDetails" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type xgetPmtDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().find_element_user(PMTDETAILS$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "PmtDetails" element
     */
    public boolean isSetPmtDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PMTDETAILS$8) != 0;
        }
    }
    
    /**
     * Sets the "PmtDetails" element
     */
    public void setPmtDetails(java.lang.String pmtDetails)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMTDETAILS$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PMTDETAILS$8);
            }
            target.setStringValue(pmtDetails);
        }
    }
    
    /**
     * Sets (as xml) the "PmtDetails" element
     */
    public void xsetPmtDetails(com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type pmtDetails)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().find_element_user(PMTDETAILS$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().add_element_user(PMTDETAILS$8);
            }
            target.set(pmtDetails);
        }
    }
    
    /**
     * Unsets the "PmtDetails" element
     */
    public void unsetPmtDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PMTDETAILS$8, 0);
        }
    }
    
    /**
     * Gets the "BankToBankOutInstruction" element
     */
    public java.lang.String getBankToBankOutInstruction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKTOBANKOUTINSTRUCTION$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BankToBankOutInstruction" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type xgetBankToBankOutInstruction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().find_element_user(BANKTOBANKOUTINSTRUCTION$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "BankToBankOutInstruction" element
     */
    public boolean isSetBankToBankOutInstruction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BANKTOBANKOUTINSTRUCTION$10) != 0;
        }
    }
    
    /**
     * Sets the "BankToBankOutInstruction" element
     */
    public void setBankToBankOutInstruction(java.lang.String bankToBankOutInstruction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKTOBANKOUTINSTRUCTION$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BANKTOBANKOUTINSTRUCTION$10);
            }
            target.setStringValue(bankToBankOutInstruction);
        }
    }
    
    /**
     * Sets (as xml) the "BankToBankOutInstruction" element
     */
    public void xsetBankToBankOutInstruction(com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type bankToBankOutInstruction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().find_element_user(BANKTOBANKOUTINSTRUCTION$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().add_element_user(BANKTOBANKOUTINSTRUCTION$10);
            }
            target.set(bankToBankOutInstruction);
        }
    }
    
    /**
     * Unsets the "BankToBankOutInstruction" element
     */
    public void unsetBankToBankOutInstruction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BANKTOBANKOUTINSTRUCTION$10, 0);
        }
    }
    
    /**
     * Gets the "CreditAcctNum" element
     */
    public java.lang.String getCreditAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITACCTNUM$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CreditAcctNum" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type xgetCreditAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().find_element_user(CREDITACCTNUM$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "CreditAcctNum" element
     */
    public boolean isSetCreditAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITACCTNUM$12) != 0;
        }
    }
    
    /**
     * Sets the "CreditAcctNum" element
     */
    public void setCreditAcctNum(java.lang.String creditAcctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITACCTNUM$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CREDITACCTNUM$12);
            }
            target.setStringValue(creditAcctNum);
        }
    }
    
    /**
     * Sets (as xml) the "CreditAcctNum" element
     */
    public void xsetCreditAcctNum(com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type creditAcctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().find_element_user(CREDITACCTNUM$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().add_element_user(CREDITACCTNUM$12);
            }
            target.set(creditAcctNum);
        }
    }
    
    /**
     * Unsets the "CreditAcctNum" element
     */
    public void unsetCreditAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITACCTNUM$12, 0);
        }
    }
    
    /**
     * Gets the "CustomerSpread" element
     */
    public java.lang.String getCustomerSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CUSTOMERSPREAD$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CustomerSpread" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type xgetCustomerSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().find_element_user(CUSTOMERSPREAD$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "CustomerSpread" element
     */
    public boolean isSetCustomerSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CUSTOMERSPREAD$14) != 0;
        }
    }
    
    /**
     * Sets the "CustomerSpread" element
     */
    public void setCustomerSpread(java.lang.String customerSpread)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CUSTOMERSPREAD$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CUSTOMERSPREAD$14);
            }
            target.setStringValue(customerSpread);
        }
    }
    
    /**
     * Sets (as xml) the "CustomerSpread" element
     */
    public void xsetCustomerSpread(com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type customerSpread)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().find_element_user(CUSTOMERSPREAD$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().add_element_user(CUSTOMERSPREAD$14);
            }
            target.set(customerSpread);
        }
    }
    
    /**
     * Unsets the "CustomerSpread" element
     */
    public void unsetCustomerSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CUSTOMERSPREAD$14, 0);
        }
    }
    
    /**
     * Gets the "FreeMarketCode" element
     */
    public java.lang.String getFreeMarketCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FREEMARKETCODE$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FreeMarketCode" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetFreeMarketCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(FREEMARKETCODE$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "FreeMarketCode" element
     */
    public boolean isSetFreeMarketCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FREEMARKETCODE$16) != 0;
        }
    }
    
    /**
     * Sets the "FreeMarketCode" element
     */
    public void setFreeMarketCode(java.lang.String freeMarketCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FREEMARKETCODE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FREEMARKETCODE$16);
            }
            target.setStringValue(freeMarketCode);
        }
    }
    
    /**
     * Sets (as xml) the "FreeMarketCode" element
     */
    public void xsetFreeMarketCode(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type freeMarketCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(FREEMARKETCODE$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().add_element_user(FREEMARKETCODE$16);
            }
            target.set(freeMarketCode);
        }
    }
    
    /**
     * Unsets the "FreeMarketCode" element
     */
    public void unsetFreeMarketCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FREEMARKETCODE$16, 0);
        }
    }
    
    /**
     * Gets the "Remarks" element
     */
    public java.lang.String getRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REMARKS$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Remarks" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type xgetRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().find_element_user(REMARKS$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "Remarks" element
     */
    public boolean isSetRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REMARKS$18) != 0;
        }
    }
    
    /**
     * Sets the "Remarks" element
     */
    public void setRemarks(java.lang.String remarks)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REMARKS$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REMARKS$18);
            }
            target.setStringValue(remarks);
        }
    }
    
    /**
     * Sets (as xml) the "Remarks" element
     */
    public void xsetRemarks(com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type remarks)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().find_element_user(REMARKS$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().add_element_user(REMARKS$18);
            }
            target.set(remarks);
        }
    }
    
    /**
     * Unsets the "Remarks" element
     */
    public void unsetRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REMARKS$18, 0);
        }
    }
    
    /**
     * Gets the "Memo" element
     */
    public java.lang.String getMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Memo" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type xgetMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().find_element_user(MEMO$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "Memo" element
     */
    public boolean isSetMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MEMO$20) != 0;
        }
    }
    
    /**
     * Sets the "Memo" element
     */
    public void setMemo(java.lang.String memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMO$20);
            }
            target.setStringValue(memo);
        }
    }
    
    /**
     * Sets (as xml) the "Memo" element
     */
    public void xsetMemo(com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().find_element_user(MEMO$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().add_element_user(MEMO$20);
            }
            target.set(memo);
        }
    }
    
    /**
     * Unsets the "Memo" element
     */
    public void unsetMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MEMO$20, 0);
        }
    }
}
