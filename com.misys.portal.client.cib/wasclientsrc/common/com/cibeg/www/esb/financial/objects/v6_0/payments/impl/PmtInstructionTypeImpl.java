/*
 * XML Type:  PmtInstructionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.payments.PmtInstructionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.payments.impl;
/**
 * An XML PmtInstructionType(@http://www.cibeg.com/esb/financial/objects/v6.0/payments).
 *
 * This is a complex type.
 */
public class PmtInstructionTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.payments.PmtInstructionType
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
    private static final javax.xml.namespace.QName INTERMEDIARYBANKCODE$4 = 
        new javax.xml.namespace.QName("", "IntermediaryBankCode");
    private static final javax.xml.namespace.QName ORDERINGBANKTYPE$6 = 
        new javax.xml.namespace.QName("", "OrderingBankType");
    private static final javax.xml.namespace.QName ORDERINGCUSTOMERBANK$8 = 
        new javax.xml.namespace.QName("", "OrderingCustomerBank");
    private static final javax.xml.namespace.QName ORDERINGCUSTOMERACCTNUM$10 = 
        new javax.xml.namespace.QName("", "OrderingCustomerAcctNum");
    private static final javax.xml.namespace.QName BENEFICIARYBANK$12 = 
        new javax.xml.namespace.QName("", "BeneficiaryBank");
    private static final javax.xml.namespace.QName BENEFICIARYBANKACCTNUM$14 = 
        new javax.xml.namespace.QName("", "BeneficiaryBankAcctNum");
    private static final javax.xml.namespace.QName RECEIVERBANK$16 = 
        new javax.xml.namespace.QName("", "ReceiverBank");
    private static final javax.xml.namespace.QName RECEIVERCORRESPONDENTBANKACCT$18 = 
        new javax.xml.namespace.QName("", "ReceiverCorrespondentBankAcct");
    private static final javax.xml.namespace.QName SENDERCORRESPONDENT$20 = 
        new javax.xml.namespace.QName("", "SenderCorrespondent");
    private static final javax.xml.namespace.QName PMTDETAILS$22 = 
        new javax.xml.namespace.QName("", "PmtDetails");
    private static final javax.xml.namespace.QName BANKTOBANKOUTINSTRUCTION$24 = 
        new javax.xml.namespace.QName("", "BankToBankOutInstruction");
    private static final javax.xml.namespace.QName CREDITACCTNUM$26 = 
        new javax.xml.namespace.QName("", "CreditAcctNum");
    private static final javax.xml.namespace.QName CUSTOMERSPREAD$28 = 
        new javax.xml.namespace.QName("", "CustomerSpread");
    private static final javax.xml.namespace.QName FREEMARKETCODE$30 = 
        new javax.xml.namespace.QName("", "FreeMarketCode");
    private static final javax.xml.namespace.QName BORROWERCUSTOMER$32 = 
        new javax.xml.namespace.QName("", "BorrowerCustomer");
    private static final javax.xml.namespace.QName FINCOPY$34 = 
        new javax.xml.namespace.QName("", "FinCopy");
    private static final javax.xml.namespace.QName REMARKS$36 = 
        new javax.xml.namespace.QName("", "Remarks");
    private static final javax.xml.namespace.QName MEMO$38 = 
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
    public com.cibeg.www.esb.common.v6_0.enums.PmtMethodEnumOpenType xgetPmtMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.PmtMethodEnumOpenType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.PmtMethodEnumOpenType)get_store().find_element_user(PMTMETHOD$0, 0);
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
    public void xsetPmtMethod(com.cibeg.www.esb.common.v6_0.enums.PmtMethodEnumOpenType pmtMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.PmtMethodEnumOpenType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.PmtMethodEnumOpenType)get_store().find_element_user(PMTMETHOD$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.PmtMethodEnumOpenType)get_store().add_element_user(PMTMETHOD$0);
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
    public com.cibeg.www.esb.financial.objects.v6_0.remittances.IntermediaryBankType getIntermediaryBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.remittances.IntermediaryBankType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.remittances.IntermediaryBankType)get_store().find_element_user(INTERMEDIARYBANK$2, 0);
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
    public void setIntermediaryBank(com.cibeg.www.esb.financial.objects.v6_0.remittances.IntermediaryBankType intermediaryBank)
    {
        generatedSetterHelperImpl(intermediaryBank, INTERMEDIARYBANK$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "IntermediaryBank" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.remittances.IntermediaryBankType addNewIntermediaryBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.remittances.IntermediaryBankType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.remittances.IntermediaryBankType)get_store().add_element_user(INTERMEDIARYBANK$2);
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
     * Gets array of all "IntermediaryBankCode" elements
     */
    public java.lang.String[] getIntermediaryBankCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INTERMEDIARYBANKCODE$4, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "IntermediaryBankCode" element
     */
    public java.lang.String getIntermediaryBankCodeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERMEDIARYBANKCODE$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "IntermediaryBankCode" elements
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type[] xgetIntermediaryBankCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INTERMEDIARYBANKCODE$4, targetList);
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type[] result = new com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "IntermediaryBankCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type xgetIntermediaryBankCodeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().find_element_user(INTERMEDIARYBANKCODE$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "IntermediaryBankCode" element
     */
    public int sizeOfIntermediaryBankCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTERMEDIARYBANKCODE$4);
        }
    }
    
    /**
     * Sets array of all "IntermediaryBankCode" element
     */
    public void setIntermediaryBankCodeArray(java.lang.String[] intermediaryBankCodeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(intermediaryBankCodeArray, INTERMEDIARYBANKCODE$4);
        }
    }
    
    /**
     * Sets ith "IntermediaryBankCode" element
     */
    public void setIntermediaryBankCodeArray(int i, java.lang.String intermediaryBankCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERMEDIARYBANKCODE$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(intermediaryBankCode);
        }
    }
    
    /**
     * Sets (as xml) array of all "IntermediaryBankCode" element
     */
    public void xsetIntermediaryBankCodeArray(com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type[]intermediaryBankCodeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(intermediaryBankCodeArray, INTERMEDIARYBANKCODE$4);
        }
    }
    
    /**
     * Sets (as xml) ith "IntermediaryBankCode" element
     */
    public void xsetIntermediaryBankCodeArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type intermediaryBankCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().find_element_user(INTERMEDIARYBANKCODE$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(intermediaryBankCode);
        }
    }
    
    /**
     * Inserts the value as the ith "IntermediaryBankCode" element
     */
    public void insertIntermediaryBankCode(int i, java.lang.String intermediaryBankCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(INTERMEDIARYBANKCODE$4, i);
            target.setStringValue(intermediaryBankCode);
        }
    }
    
    /**
     * Appends the value as the last "IntermediaryBankCode" element
     */
    public void addIntermediaryBankCode(java.lang.String intermediaryBankCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTERMEDIARYBANKCODE$4);
            target.setStringValue(intermediaryBankCode);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "IntermediaryBankCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type insertNewIntermediaryBankCode(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().insert_element_user(INTERMEDIARYBANKCODE$4, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "IntermediaryBankCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type addNewIntermediaryBankCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().add_element_user(INTERMEDIARYBANKCODE$4);
            return target;
        }
    }
    
    /**
     * Removes the ith "IntermediaryBankCode" element
     */
    public void removeIntermediaryBankCode(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTERMEDIARYBANKCODE$4, i);
        }
    }
    
    /**
     * Gets the "OrderingBankType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.FIIdentTypeEnumType.Enum getOrderingBankType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERINGBANKTYPE$6, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v6_0.enums.FIIdentTypeEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "OrderingBankType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.FIIdentTypeEnumType xgetOrderingBankType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.FIIdentTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.FIIdentTypeEnumType)get_store().find_element_user(ORDERINGBANKTYPE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "OrderingBankType" element
     */
    public boolean isSetOrderingBankType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORDERINGBANKTYPE$6) != 0;
        }
    }
    
    /**
     * Sets the "OrderingBankType" element
     */
    public void setOrderingBankType(com.cibeg.www.esb.common.v6_0.enums.FIIdentTypeEnumType.Enum orderingBankType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERINGBANKTYPE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERINGBANKTYPE$6);
            }
            target.setEnumValue(orderingBankType);
        }
    }
    
    /**
     * Sets (as xml) the "OrderingBankType" element
     */
    public void xsetOrderingBankType(com.cibeg.www.esb.common.v6_0.enums.FIIdentTypeEnumType orderingBankType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.FIIdentTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.FIIdentTypeEnumType)get_store().find_element_user(ORDERINGBANKTYPE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.FIIdentTypeEnumType)get_store().add_element_user(ORDERINGBANKTYPE$6);
            }
            target.set(orderingBankType);
        }
    }
    
    /**
     * Unsets the "OrderingBankType" element
     */
    public void unsetOrderingBankType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORDERINGBANKTYPE$6, 0);
        }
    }
    
    /**
     * Gets array of all "OrderingCustomerBank" elements
     */
    public java.lang.String[] getOrderingCustomerBankArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ORDERINGCUSTOMERBANK$8, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "OrderingCustomerBank" element
     */
    public java.lang.String getOrderingCustomerBankArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERINGCUSTOMERBANK$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "OrderingCustomerBank" elements
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type[] xgetOrderingCustomerBankArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ORDERINGCUSTOMERBANK$8, targetList);
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type[] result = new com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "OrderingCustomerBank" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetOrderingCustomerBankArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(ORDERINGCUSTOMERBANK$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "OrderingCustomerBank" element
     */
    public int sizeOfOrderingCustomerBankArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORDERINGCUSTOMERBANK$8);
        }
    }
    
    /**
     * Sets array of all "OrderingCustomerBank" element
     */
    public void setOrderingCustomerBankArray(java.lang.String[] orderingCustomerBankArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(orderingCustomerBankArray, ORDERINGCUSTOMERBANK$8);
        }
    }
    
    /**
     * Sets ith "OrderingCustomerBank" element
     */
    public void setOrderingCustomerBankArray(int i, java.lang.String orderingCustomerBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERINGCUSTOMERBANK$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(orderingCustomerBank);
        }
    }
    
    /**
     * Sets (as xml) array of all "OrderingCustomerBank" element
     */
    public void xsetOrderingCustomerBankArray(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type[]orderingCustomerBankArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(orderingCustomerBankArray, ORDERINGCUSTOMERBANK$8);
        }
    }
    
    /**
     * Sets (as xml) ith "OrderingCustomerBank" element
     */
    public void xsetOrderingCustomerBankArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type orderingCustomerBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(ORDERINGCUSTOMERBANK$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(orderingCustomerBank);
        }
    }
    
    /**
     * Inserts the value as the ith "OrderingCustomerBank" element
     */
    public void insertOrderingCustomerBank(int i, java.lang.String orderingCustomerBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(ORDERINGCUSTOMERBANK$8, i);
            target.setStringValue(orderingCustomerBank);
        }
    }
    
    /**
     * Appends the value as the last "OrderingCustomerBank" element
     */
    public void addOrderingCustomerBank(java.lang.String orderingCustomerBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERINGCUSTOMERBANK$8);
            target.setStringValue(orderingCustomerBank);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "OrderingCustomerBank" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type insertNewOrderingCustomerBank(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().insert_element_user(ORDERINGCUSTOMERBANK$8, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "OrderingCustomerBank" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type addNewOrderingCustomerBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().add_element_user(ORDERINGCUSTOMERBANK$8);
            return target;
        }
    }
    
    /**
     * Removes the ith "OrderingCustomerBank" element
     */
    public void removeOrderingCustomerBank(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORDERINGCUSTOMERBANK$8, i);
        }
    }
    
    /**
     * Gets array of all "OrderingCustomerAcctNum" elements
     */
    public java.lang.String[] getOrderingCustomerAcctNumArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ORDERINGCUSTOMERACCTNUM$10, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "OrderingCustomerAcctNum" element
     */
    public java.lang.String getOrderingCustomerAcctNumArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERINGCUSTOMERACCTNUM$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "OrderingCustomerAcctNum" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType[] xgetOrderingCustomerAcctNumArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ORDERINGCUSTOMERACCTNUM$10, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType[] result = new com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "OrderingCustomerAcctNum" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType xgetOrderingCustomerAcctNumArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().find_element_user(ORDERINGCUSTOMERACCTNUM$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "OrderingCustomerAcctNum" element
     */
    public int sizeOfOrderingCustomerAcctNumArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORDERINGCUSTOMERACCTNUM$10);
        }
    }
    
    /**
     * Sets array of all "OrderingCustomerAcctNum" element
     */
    public void setOrderingCustomerAcctNumArray(java.lang.String[] orderingCustomerAcctNumArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(orderingCustomerAcctNumArray, ORDERINGCUSTOMERACCTNUM$10);
        }
    }
    
    /**
     * Sets ith "OrderingCustomerAcctNum" element
     */
    public void setOrderingCustomerAcctNumArray(int i, java.lang.String orderingCustomerAcctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERINGCUSTOMERACCTNUM$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(orderingCustomerAcctNum);
        }
    }
    
    /**
     * Sets (as xml) array of all "OrderingCustomerAcctNum" element
     */
    public void xsetOrderingCustomerAcctNumArray(com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType[]orderingCustomerAcctNumArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(orderingCustomerAcctNumArray, ORDERINGCUSTOMERACCTNUM$10);
        }
    }
    
    /**
     * Sets (as xml) ith "OrderingCustomerAcctNum" element
     */
    public void xsetOrderingCustomerAcctNumArray(int i, com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType orderingCustomerAcctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().find_element_user(ORDERINGCUSTOMERACCTNUM$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(orderingCustomerAcctNum);
        }
    }
    
    /**
     * Inserts the value as the ith "OrderingCustomerAcctNum" element
     */
    public void insertOrderingCustomerAcctNum(int i, java.lang.String orderingCustomerAcctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(ORDERINGCUSTOMERACCTNUM$10, i);
            target.setStringValue(orderingCustomerAcctNum);
        }
    }
    
    /**
     * Appends the value as the last "OrderingCustomerAcctNum" element
     */
    public void addOrderingCustomerAcctNum(java.lang.String orderingCustomerAcctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERINGCUSTOMERACCTNUM$10);
            target.setStringValue(orderingCustomerAcctNum);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "OrderingCustomerAcctNum" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType insertNewOrderingCustomerAcctNum(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().insert_element_user(ORDERINGCUSTOMERACCTNUM$10, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "OrderingCustomerAcctNum" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType addNewOrderingCustomerAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().add_element_user(ORDERINGCUSTOMERACCTNUM$10);
            return target;
        }
    }
    
    /**
     * Removes the ith "OrderingCustomerAcctNum" element
     */
    public void removeOrderingCustomerAcctNum(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORDERINGCUSTOMERACCTNUM$10, i);
        }
    }
    
    /**
     * Gets the "BeneficiaryBank" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.BeneficiaryBankType getBeneficiaryBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.BeneficiaryBankType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.BeneficiaryBankType)get_store().find_element_user(BENEFICIARYBANK$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "BeneficiaryBank" element
     */
    public boolean isSetBeneficiaryBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BENEFICIARYBANK$12) != 0;
        }
    }
    
    /**
     * Sets the "BeneficiaryBank" element
     */
    public void setBeneficiaryBank(com.cibeg.www.esb.financial.objects.v6_0.payments.BeneficiaryBankType beneficiaryBank)
    {
        generatedSetterHelperImpl(beneficiaryBank, BENEFICIARYBANK$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "BeneficiaryBank" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.BeneficiaryBankType addNewBeneficiaryBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.BeneficiaryBankType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.BeneficiaryBankType)get_store().add_element_user(BENEFICIARYBANK$12);
            return target;
        }
    }
    
    /**
     * Unsets the "BeneficiaryBank" element
     */
    public void unsetBeneficiaryBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BENEFICIARYBANK$12, 0);
        }
    }
    
    /**
     * Gets the "BeneficiaryBankAcctNum" element
     */
    public java.lang.String getBeneficiaryBankAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFICIARYBANKACCTNUM$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BeneficiaryBankAcctNum" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType xgetBeneficiaryBankAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().find_element_user(BENEFICIARYBANKACCTNUM$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "BeneficiaryBankAcctNum" element
     */
    public boolean isSetBeneficiaryBankAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BENEFICIARYBANKACCTNUM$14) != 0;
        }
    }
    
    /**
     * Sets the "BeneficiaryBankAcctNum" element
     */
    public void setBeneficiaryBankAcctNum(java.lang.String beneficiaryBankAcctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFICIARYBANKACCTNUM$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENEFICIARYBANKACCTNUM$14);
            }
            target.setStringValue(beneficiaryBankAcctNum);
        }
    }
    
    /**
     * Sets (as xml) the "BeneficiaryBankAcctNum" element
     */
    public void xsetBeneficiaryBankAcctNum(com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType beneficiaryBankAcctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().find_element_user(BENEFICIARYBANKACCTNUM$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().add_element_user(BENEFICIARYBANKACCTNUM$14);
            }
            target.set(beneficiaryBankAcctNum);
        }
    }
    
    /**
     * Unsets the "BeneficiaryBankAcctNum" element
     */
    public void unsetBeneficiaryBankAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BENEFICIARYBANKACCTNUM$14, 0);
        }
    }
    
    /**
     * Gets the "ReceiverBank" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ReceiverBankType getReceiverBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ReceiverBankType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ReceiverBankType)get_store().find_element_user(RECEIVERBANK$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ReceiverBank" element
     */
    public boolean isSetReceiverBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RECEIVERBANK$16) != 0;
        }
    }
    
    /**
     * Sets the "ReceiverBank" element
     */
    public void setReceiverBank(com.cibeg.www.esb.financial.objects.v6_0.payments.ReceiverBankType receiverBank)
    {
        generatedSetterHelperImpl(receiverBank, RECEIVERBANK$16, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ReceiverBank" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ReceiverBankType addNewReceiverBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ReceiverBankType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ReceiverBankType)get_store().add_element_user(RECEIVERBANK$16);
            return target;
        }
    }
    
    /**
     * Unsets the "ReceiverBank" element
     */
    public void unsetReceiverBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RECEIVERBANK$16, 0);
        }
    }
    
    /**
     * Gets the "ReceiverCorrespondentBankAcct" element
     */
    public java.lang.String getReceiverCorrespondentBankAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECEIVERCORRESPONDENTBANKACCT$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReceiverCorrespondentBankAcct" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType xgetReceiverCorrespondentBankAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().find_element_user(RECEIVERCORRESPONDENTBANKACCT$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "ReceiverCorrespondentBankAcct" element
     */
    public boolean isSetReceiverCorrespondentBankAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RECEIVERCORRESPONDENTBANKACCT$18) != 0;
        }
    }
    
    /**
     * Sets the "ReceiverCorrespondentBankAcct" element
     */
    public void setReceiverCorrespondentBankAcct(java.lang.String receiverCorrespondentBankAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECEIVERCORRESPONDENTBANKACCT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RECEIVERCORRESPONDENTBANKACCT$18);
            }
            target.setStringValue(receiverCorrespondentBankAcct);
        }
    }
    
    /**
     * Sets (as xml) the "ReceiverCorrespondentBankAcct" element
     */
    public void xsetReceiverCorrespondentBankAcct(com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType receiverCorrespondentBankAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().find_element_user(RECEIVERCORRESPONDENTBANKACCT$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().add_element_user(RECEIVERCORRESPONDENTBANKACCT$18);
            }
            target.set(receiverCorrespondentBankAcct);
        }
    }
    
    /**
     * Unsets the "ReceiverCorrespondentBankAcct" element
     */
    public void unsetReceiverCorrespondentBankAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RECEIVERCORRESPONDENTBANKACCT$18, 0);
        }
    }
    
    /**
     * Gets the "SenderCorrespondent" element
     */
    public java.lang.String getSenderCorrespondent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDERCORRESPONDENT$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SenderCorrespondent" element
     */
    public org.apache.xmlbeans.XmlString xgetSenderCorrespondent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SENDERCORRESPONDENT$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "SenderCorrespondent" element
     */
    public boolean isSetSenderCorrespondent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SENDERCORRESPONDENT$20) != 0;
        }
    }
    
    /**
     * Sets the "SenderCorrespondent" element
     */
    public void setSenderCorrespondent(java.lang.String senderCorrespondent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDERCORRESPONDENT$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDERCORRESPONDENT$20);
            }
            target.setStringValue(senderCorrespondent);
        }
    }
    
    /**
     * Sets (as xml) the "SenderCorrespondent" element
     */
    public void xsetSenderCorrespondent(org.apache.xmlbeans.XmlString senderCorrespondent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SENDERCORRESPONDENT$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SENDERCORRESPONDENT$20);
            }
            target.set(senderCorrespondent);
        }
    }
    
    /**
     * Unsets the "SenderCorrespondent" element
     */
    public void unsetSenderCorrespondent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SENDERCORRESPONDENT$20, 0);
        }
    }
    
    /**
     * Gets array of all "PmtDetails" elements
     */
    public java.lang.String[] getPmtDetailsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PMTDETAILS$22, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "PmtDetails" element
     */
    public java.lang.String getPmtDetailsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMTDETAILS$22, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "PmtDetails" elements
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type[] xgetPmtDetailsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PMTDETAILS$22, targetList);
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type[] result = new com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "PmtDetails" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type xgetPmtDetailsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().find_element_user(PMTDETAILS$22, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PmtDetails" element
     */
    public int sizeOfPmtDetailsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PMTDETAILS$22);
        }
    }
    
    /**
     * Sets array of all "PmtDetails" element
     */
    public void setPmtDetailsArray(java.lang.String[] pmtDetailsArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(pmtDetailsArray, PMTDETAILS$22);
        }
    }
    
    /**
     * Sets ith "PmtDetails" element
     */
    public void setPmtDetailsArray(int i, java.lang.String pmtDetails)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMTDETAILS$22, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(pmtDetails);
        }
    }
    
    /**
     * Sets (as xml) array of all "PmtDetails" element
     */
    public void xsetPmtDetailsArray(com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type[]pmtDetailsArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(pmtDetailsArray, PMTDETAILS$22);
        }
    }
    
    /**
     * Sets (as xml) ith "PmtDetails" element
     */
    public void xsetPmtDetailsArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type pmtDetails)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().find_element_user(PMTDETAILS$22, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(pmtDetails);
        }
    }
    
    /**
     * Inserts the value as the ith "PmtDetails" element
     */
    public void insertPmtDetails(int i, java.lang.String pmtDetails)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(PMTDETAILS$22, i);
            target.setStringValue(pmtDetails);
        }
    }
    
    /**
     * Appends the value as the last "PmtDetails" element
     */
    public void addPmtDetails(java.lang.String pmtDetails)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PMTDETAILS$22);
            target.setStringValue(pmtDetails);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PmtDetails" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type insertNewPmtDetails(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().insert_element_user(PMTDETAILS$22, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PmtDetails" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type addNewPmtDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().add_element_user(PMTDETAILS$22);
            return target;
        }
    }
    
    /**
     * Removes the ith "PmtDetails" element
     */
    public void removePmtDetails(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PMTDETAILS$22, i);
        }
    }
    
    /**
     * Gets array of all "BankToBankOutInstruction" elements
     */
    public java.lang.String[] getBankToBankOutInstructionArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(BANKTOBANKOUTINSTRUCTION$24, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "BankToBankOutInstruction" element
     */
    public java.lang.String getBankToBankOutInstructionArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKTOBANKOUTINSTRUCTION$24, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "BankToBankOutInstruction" elements
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type[] xgetBankToBankOutInstructionArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(BANKTOBANKOUTINSTRUCTION$24, targetList);
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type[] result = new com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "BankToBankOutInstruction" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type xgetBankToBankOutInstructionArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().find_element_user(BANKTOBANKOUTINSTRUCTION$24, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "BankToBankOutInstruction" element
     */
    public int sizeOfBankToBankOutInstructionArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BANKTOBANKOUTINSTRUCTION$24);
        }
    }
    
    /**
     * Sets array of all "BankToBankOutInstruction" element
     */
    public void setBankToBankOutInstructionArray(java.lang.String[] bankToBankOutInstructionArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(bankToBankOutInstructionArray, BANKTOBANKOUTINSTRUCTION$24);
        }
    }
    
    /**
     * Sets ith "BankToBankOutInstruction" element
     */
    public void setBankToBankOutInstructionArray(int i, java.lang.String bankToBankOutInstruction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKTOBANKOUTINSTRUCTION$24, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(bankToBankOutInstruction);
        }
    }
    
    /**
     * Sets (as xml) array of all "BankToBankOutInstruction" element
     */
    public void xsetBankToBankOutInstructionArray(com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type[]bankToBankOutInstructionArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(bankToBankOutInstructionArray, BANKTOBANKOUTINSTRUCTION$24);
        }
    }
    
    /**
     * Sets (as xml) ith "BankToBankOutInstruction" element
     */
    public void xsetBankToBankOutInstructionArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type bankToBankOutInstruction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().find_element_user(BANKTOBANKOUTINSTRUCTION$24, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(bankToBankOutInstruction);
        }
    }
    
    /**
     * Inserts the value as the ith "BankToBankOutInstruction" element
     */
    public void insertBankToBankOutInstruction(int i, java.lang.String bankToBankOutInstruction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(BANKTOBANKOUTINSTRUCTION$24, i);
            target.setStringValue(bankToBankOutInstruction);
        }
    }
    
    /**
     * Appends the value as the last "BankToBankOutInstruction" element
     */
    public void addBankToBankOutInstruction(java.lang.String bankToBankOutInstruction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BANKTOBANKOUTINSTRUCTION$24);
            target.setStringValue(bankToBankOutInstruction);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "BankToBankOutInstruction" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type insertNewBankToBankOutInstruction(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().insert_element_user(BANKTOBANKOUTINSTRUCTION$24, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "BankToBankOutInstruction" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type addNewBankToBankOutInstruction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().add_element_user(BANKTOBANKOUTINSTRUCTION$24);
            return target;
        }
    }
    
    /**
     * Removes the ith "BankToBankOutInstruction" element
     */
    public void removeBankToBankOutInstruction(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BANKTOBANKOUTINSTRUCTION$24, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITACCTNUM$26, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type xgetCreditAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().find_element_user(CREDITACCTNUM$26, 0);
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
            return get_store().count_elements(CREDITACCTNUM$26) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITACCTNUM$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CREDITACCTNUM$26);
            }
            target.setStringValue(creditAcctNum);
        }
    }
    
    /**
     * Sets (as xml) the "CreditAcctNum" element
     */
    public void xsetCreditAcctNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type creditAcctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().find_element_user(CREDITACCTNUM$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().add_element_user(CREDITACCTNUM$26);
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
            get_store().remove_element(CREDITACCTNUM$26, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CUSTOMERSPREAD$28, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type xgetCustomerSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().find_element_user(CUSTOMERSPREAD$28, 0);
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
            return get_store().count_elements(CUSTOMERSPREAD$28) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CUSTOMERSPREAD$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CUSTOMERSPREAD$28);
            }
            target.setStringValue(customerSpread);
        }
    }
    
    /**
     * Sets (as xml) the "CustomerSpread" element
     */
    public void xsetCustomerSpread(com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type customerSpread)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().find_element_user(CUSTOMERSPREAD$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().add_element_user(CUSTOMERSPREAD$28);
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
            get_store().remove_element(CUSTOMERSPREAD$28, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FREEMARKETCODE$30, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetFreeMarketCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(FREEMARKETCODE$30, 0);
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
            return get_store().count_elements(FREEMARKETCODE$30) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FREEMARKETCODE$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FREEMARKETCODE$30);
            }
            target.setStringValue(freeMarketCode);
        }
    }
    
    /**
     * Sets (as xml) the "FreeMarketCode" element
     */
    public void xsetFreeMarketCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type freeMarketCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(FREEMARKETCODE$30, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(FREEMARKETCODE$30);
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
            get_store().remove_element(FREEMARKETCODE$30, 0);
        }
    }
    
    /**
     * Gets the "BorrowerCustomer" element
     */
    public java.lang.String getBorrowerCustomer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWERCUSTOMER$32, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BorrowerCustomer" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetBorrowerCustomer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(BORROWERCUSTOMER$32, 0);
            return target;
        }
    }
    
    /**
     * True if has "BorrowerCustomer" element
     */
    public boolean isSetBorrowerCustomer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BORROWERCUSTOMER$32) != 0;
        }
    }
    
    /**
     * Sets the "BorrowerCustomer" element
     */
    public void setBorrowerCustomer(java.lang.String borrowerCustomer)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BORROWERCUSTOMER$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BORROWERCUSTOMER$32);
            }
            target.setStringValue(borrowerCustomer);
        }
    }
    
    /**
     * Sets (as xml) the "BorrowerCustomer" element
     */
    public void xsetBorrowerCustomer(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type borrowerCustomer)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(BORROWERCUSTOMER$32, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(BORROWERCUSTOMER$32);
            }
            target.set(borrowerCustomer);
        }
    }
    
    /**
     * Unsets the "BorrowerCustomer" element
     */
    public void unsetBorrowerCustomer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BORROWERCUSTOMER$32, 0);
        }
    }
    
    /**
     * Gets the "FinCopy" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.FinCopyClosedEnumType.Enum getFinCopy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FINCOPY$34, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v6_0.enums.FinCopyClosedEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "FinCopy" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.FinCopyClosedEnumType xgetFinCopy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.FinCopyClosedEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.FinCopyClosedEnumType)get_store().find_element_user(FINCOPY$34, 0);
            return target;
        }
    }
    
    /**
     * True if has "FinCopy" element
     */
    public boolean isSetFinCopy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FINCOPY$34) != 0;
        }
    }
    
    /**
     * Sets the "FinCopy" element
     */
    public void setFinCopy(com.cibeg.www.esb.common.v6_0.enums.FinCopyClosedEnumType.Enum finCopy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FINCOPY$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FINCOPY$34);
            }
            target.setEnumValue(finCopy);
        }
    }
    
    /**
     * Sets (as xml) the "FinCopy" element
     */
    public void xsetFinCopy(com.cibeg.www.esb.common.v6_0.enums.FinCopyClosedEnumType finCopy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.FinCopyClosedEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.FinCopyClosedEnumType)get_store().find_element_user(FINCOPY$34, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.FinCopyClosedEnumType)get_store().add_element_user(FINCOPY$34);
            }
            target.set(finCopy);
        }
    }
    
    /**
     * Unsets the "FinCopy" element
     */
    public void unsetFinCopy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FINCOPY$34, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REMARKS$36, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type xgetRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type)get_store().find_element_user(REMARKS$36, 0);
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
            return get_store().count_elements(REMARKS$36) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REMARKS$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REMARKS$36);
            }
            target.setStringValue(remarks);
        }
    }
    
    /**
     * Sets (as xml) the "Remarks" element
     */
    public void xsetRemarks(com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type remarks)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type)get_store().find_element_user(REMARKS$36, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type)get_store().add_element_user(REMARKS$36);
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
            get_store().remove_element(REMARKS$36, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$38, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type xgetMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().find_element_user(MEMO$38, 0);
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
            return get_store().count_elements(MEMO$38) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMO$38);
            }
            target.setStringValue(memo);
        }
    }
    
    /**
     * Sets (as xml) the "Memo" element
     */
    public void xsetMemo(com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().find_element_user(MEMO$38, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().add_element_user(MEMO$38);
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
            get_store().remove_element(MEMO$38, 0);
        }
    }
}
