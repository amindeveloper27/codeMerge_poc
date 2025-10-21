/*
 * XML Type:  ChkDebtorDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/cheque
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkDebtorDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.cheque.impl;
/**
 * An XML ChkDebtorDataType(@http://www.cibeg.com/esb/financial/objects/v2.0/cheque).
 *
 * This is a complex type.
 */
public class ChkDebtorDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkDebtorDataType
{
    
    public ChkDebtorDataTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName BANKIDENT$0 = 
        new javax.xml.namespace.QName("", "BankIdent");
    private static final javax.xml.namespace.QName BENEFICIARYNAME$2 = 
        new javax.xml.namespace.QName("", "BeneficiaryName");
    private static final javax.xml.namespace.QName ACCTINFO$4 = 
        new javax.xml.namespace.QName("", "AcctInfo");
    
    
    /**
     * Gets the "BankIdent" element
     */
    public java.lang.String getBankIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BankIdent" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetBankIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(BANKIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "BankIdent" element
     */
    public boolean isSetBankIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BANKIDENT$0) != 0;
        }
    }
    
    /**
     * Sets the "BankIdent" element
     */
    public void setBankIdent(java.lang.String bankIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BANKIDENT$0);
            }
            target.setStringValue(bankIdent);
        }
    }
    
    /**
     * Sets (as xml) the "BankIdent" element
     */
    public void xsetBankIdent(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type bankIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(BANKIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().add_element_user(BANKIDENT$0);
            }
            target.set(bankIdent);
        }
    }
    
    /**
     * Unsets the "BankIdent" element
     */
    public void unsetBankIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BANKIDENT$0, 0);
        }
    }
    
    /**
     * Gets the "BeneficiaryName" element
     */
    public java.lang.String getBeneficiaryName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFICIARYNAME$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BeneficiaryName" element
     */
    public org.apache.xmlbeans.XmlString xgetBeneficiaryName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENEFICIARYNAME$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "BeneficiaryName" element
     */
    public boolean isSetBeneficiaryName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BENEFICIARYNAME$2) != 0;
        }
    }
    
    /**
     * Sets the "BeneficiaryName" element
     */
    public void setBeneficiaryName(java.lang.String beneficiaryName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFICIARYNAME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENEFICIARYNAME$2);
            }
            target.setStringValue(beneficiaryName);
        }
    }
    
    /**
     * Sets (as xml) the "BeneficiaryName" element
     */
    public void xsetBeneficiaryName(org.apache.xmlbeans.XmlString beneficiaryName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENEFICIARYNAME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BENEFICIARYNAME$2);
            }
            target.set(beneficiaryName);
        }
    }
    
    /**
     * Unsets the "BeneficiaryName" element
     */
    public void unsetBeneficiaryName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BENEFICIARYNAME$2, 0);
        }
    }
    
    /**
     * Gets array of all "AcctInfo" elements
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType[] getAcctInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ACCTINFO$4, targetList);
            com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType[] result = new com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "AcctInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType getAcctInfoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType)get_store().find_element_user(ACCTINFO$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "AcctInfo" element
     */
    public int sizeOfAcctInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTINFO$4);
        }
    }
    
    /**
     * Sets array of all "AcctInfo" element
     */
    public void setAcctInfoArray(com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType[] acctInfoArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(acctInfoArray, ACCTINFO$4);
        }
    }
    
    /**
     * Sets ith "AcctInfo" element
     */
    public void setAcctInfoArray(int i, com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType acctInfo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType)get_store().find_element_user(ACCTINFO$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(acctInfo);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AcctInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType insertNewAcctInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType)get_store().insert_element_user(ACCTINFO$4, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AcctInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType addNewAcctInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType)get_store().add_element_user(ACCTINFO$4);
            return target;
        }
    }
    
    /**
     * Removes the ith "AcctInfo" element
     */
    public void removeAcctInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTINFO$4, i);
        }
    }
}
