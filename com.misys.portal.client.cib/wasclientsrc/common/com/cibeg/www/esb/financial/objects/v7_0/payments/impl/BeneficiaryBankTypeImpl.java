/*
 * XML Type:  BeneficiaryBankType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.payments.impl;
/**
 * An XML BeneficiaryBankType(@http://www.cibeg.com/esb/financial/objects/v7.0/payments).
 *
 * This is a complex type.
 */
public class BeneficiaryBankTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.payments.BeneficiaryBankType
{
    private static final long serialVersionUID = 1L;
    
    public BeneficiaryBankTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName BENEFICIARYBANKTYPE$0 = 
        new javax.xml.namespace.QName("", "BeneficiaryBankType");
    private static final javax.xml.namespace.QName BENEFICIARYCUSTOMERBANK$2 = 
        new javax.xml.namespace.QName("", "BeneficiaryCustomerBank");
    
    
    /**
     * Gets the "BeneficiaryBankType" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType.Enum getBeneficiaryBankType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFICIARYBANKTYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "BeneficiaryBankType" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType xgetBeneficiaryBankType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType)get_store().find_element_user(BENEFICIARYBANKTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "BeneficiaryBankType" element
     */
    public boolean isSetBeneficiaryBankType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BENEFICIARYBANKTYPE$0) != 0;
        }
    }
    
    /**
     * Sets the "BeneficiaryBankType" element
     */
    public void setBeneficiaryBankType(com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType.Enum beneficiaryBankType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFICIARYBANKTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENEFICIARYBANKTYPE$0);
            }
            target.setEnumValue(beneficiaryBankType);
        }
    }
    
    /**
     * Sets (as xml) the "BeneficiaryBankType" element
     */
    public void xsetBeneficiaryBankType(com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType beneficiaryBankType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType)get_store().find_element_user(BENEFICIARYBANKTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType)get_store().add_element_user(BENEFICIARYBANKTYPE$0);
            }
            target.set(beneficiaryBankType);
        }
    }
    
    /**
     * Unsets the "BeneficiaryBankType" element
     */
    public void unsetBeneficiaryBankType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BENEFICIARYBANKTYPE$0, 0);
        }
    }
    
    /**
     * Gets array of all "BeneficiaryCustomerBank" elements
     */
    public java.lang.String[] getBeneficiaryCustomerBankArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(BENEFICIARYCUSTOMERBANK$2, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "BeneficiaryCustomerBank" element
     */
    public java.lang.String getBeneficiaryCustomerBankArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFICIARYCUSTOMERBANK$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "BeneficiaryCustomerBank" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] xgetBeneficiaryCustomerBankArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(BENEFICIARYCUSTOMERBANK$2, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "BeneficiaryCustomerBank" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetBeneficiaryCustomerBankArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(BENEFICIARYCUSTOMERBANK$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "BeneficiaryCustomerBank" element
     */
    public int sizeOfBeneficiaryCustomerBankArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BENEFICIARYCUSTOMERBANK$2);
        }
    }
    
    /**
     * Sets array of all "BeneficiaryCustomerBank" element
     */
    public void setBeneficiaryCustomerBankArray(java.lang.String[] beneficiaryCustomerBankArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(beneficiaryCustomerBankArray, BENEFICIARYCUSTOMERBANK$2);
        }
    }
    
    /**
     * Sets ith "BeneficiaryCustomerBank" element
     */
    public void setBeneficiaryCustomerBankArray(int i, java.lang.String beneficiaryCustomerBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFICIARYCUSTOMERBANK$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(beneficiaryCustomerBank);
        }
    }
    
    /**
     * Sets (as xml) array of all "BeneficiaryCustomerBank" element
     */
    public void xsetBeneficiaryCustomerBankArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[]beneficiaryCustomerBankArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(beneficiaryCustomerBankArray, BENEFICIARYCUSTOMERBANK$2);
        }
    }
    
    /**
     * Sets (as xml) ith "BeneficiaryCustomerBank" element
     */
    public void xsetBeneficiaryCustomerBankArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type beneficiaryCustomerBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(BENEFICIARYCUSTOMERBANK$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(beneficiaryCustomerBank);
        }
    }
    
    /**
     * Inserts the value as the ith "BeneficiaryCustomerBank" element
     */
    public void insertBeneficiaryCustomerBank(int i, java.lang.String beneficiaryCustomerBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(BENEFICIARYCUSTOMERBANK$2, i);
            target.setStringValue(beneficiaryCustomerBank);
        }
    }
    
    /**
     * Appends the value as the last "BeneficiaryCustomerBank" element
     */
    public void addBeneficiaryCustomerBank(java.lang.String beneficiaryCustomerBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENEFICIARYCUSTOMERBANK$2);
            target.setStringValue(beneficiaryCustomerBank);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "BeneficiaryCustomerBank" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type insertNewBeneficiaryCustomerBank(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().insert_element_user(BENEFICIARYCUSTOMERBANK$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "BeneficiaryCustomerBank" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type addNewBeneficiaryCustomerBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(BENEFICIARYCUSTOMERBANK$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "BeneficiaryCustomerBank" element
     */
    public void removeBeneficiaryCustomerBank(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BENEFICIARYCUSTOMERBANK$2, i);
        }
    }
}
