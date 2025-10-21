/*
 * XML Type:  BeneficiaryBankDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/corprateloans
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.corprateloans.BeneficiaryBankDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.corprateloans.impl;
/**
 * An XML BeneficiaryBankDataType(@http://www.cibeg.com/esb/financial/objects/v7.0/corprateloans).
 *
 * This is a complex type.
 */
public class BeneficiaryBankDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.corprateloans.BeneficiaryBankDataType
{
    private static final long serialVersionUID = 1L;
    
    public BeneficiaryBankDataTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName BNFCRYBANKIDENT$0 = 
        new javax.xml.namespace.QName("", "BnfcryBankIdent");
    private static final javax.xml.namespace.QName OTHERBNFCRYBANKIDENT$2 = 
        new javax.xml.namespace.QName("", "OtherBnfcryBankIdent");
    private static final javax.xml.namespace.QName BNFCRYBANKNAME$4 = 
        new javax.xml.namespace.QName("", "BnfcryBankName");
    private static final javax.xml.namespace.QName PRINCBNFCRYACCT$6 = 
        new javax.xml.namespace.QName("", "PrincBnfcryAcct");
    
    
    /**
     * Gets the "BnfcryBankIdent" element
     */
    public java.lang.String getBnfcryBankIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BNFCRYBANKIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BnfcryBankIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetBnfcryBankIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(BNFCRYBANKIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "BnfcryBankIdent" element
     */
    public boolean isSetBnfcryBankIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BNFCRYBANKIDENT$0) != 0;
        }
    }
    
    /**
     * Sets the "BnfcryBankIdent" element
     */
    public void setBnfcryBankIdent(java.lang.String bnfcryBankIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BNFCRYBANKIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BNFCRYBANKIDENT$0);
            }
            target.setStringValue(bnfcryBankIdent);
        }
    }
    
    /**
     * Sets (as xml) the "BnfcryBankIdent" element
     */
    public void xsetBnfcryBankIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type bnfcryBankIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(BNFCRYBANKIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(BNFCRYBANKIDENT$0);
            }
            target.set(bnfcryBankIdent);
        }
    }
    
    /**
     * Unsets the "BnfcryBankIdent" element
     */
    public void unsetBnfcryBankIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BNFCRYBANKIDENT$0, 0);
        }
    }
    
    /**
     * Gets the "OtherBnfcryBankIdent" element
     */
    public java.lang.String getOtherBnfcryBankIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHERBNFCRYBANKIDENT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OtherBnfcryBankIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetOtherBnfcryBankIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(OTHERBNFCRYBANKIDENT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "OtherBnfcryBankIdent" element
     */
    public boolean isSetOtherBnfcryBankIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTHERBNFCRYBANKIDENT$2) != 0;
        }
    }
    
    /**
     * Sets the "OtherBnfcryBankIdent" element
     */
    public void setOtherBnfcryBankIdent(java.lang.String otherBnfcryBankIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHERBNFCRYBANKIDENT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OTHERBNFCRYBANKIDENT$2);
            }
            target.setStringValue(otherBnfcryBankIdent);
        }
    }
    
    /**
     * Sets (as xml) the "OtherBnfcryBankIdent" element
     */
    public void xsetOtherBnfcryBankIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type otherBnfcryBankIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(OTHERBNFCRYBANKIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(OTHERBNFCRYBANKIDENT$2);
            }
            target.set(otherBnfcryBankIdent);
        }
    }
    
    /**
     * Unsets the "OtherBnfcryBankIdent" element
     */
    public void unsetOtherBnfcryBankIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTHERBNFCRYBANKIDENT$2, 0);
        }
    }
    
    /**
     * Gets array of all "BnfcryBankName" elements
     */
    public java.lang.String[] getBnfcryBankNameArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(BNFCRYBANKNAME$4, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "BnfcryBankName" element
     */
    public java.lang.String getBnfcryBankNameArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BNFCRYBANKNAME$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "BnfcryBankName" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type[] xgetBnfcryBankNameArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(BNFCRYBANKNAME$4, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "BnfcryBankName" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetBnfcryBankNameArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(BNFCRYBANKNAME$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "BnfcryBankName" element
     */
    public int sizeOfBnfcryBankNameArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BNFCRYBANKNAME$4);
        }
    }
    
    /**
     * Sets array of all "BnfcryBankName" element
     */
    public void setBnfcryBankNameArray(java.lang.String[] bnfcryBankNameArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(bnfcryBankNameArray, BNFCRYBANKNAME$4);
        }
    }
    
    /**
     * Sets ith "BnfcryBankName" element
     */
    public void setBnfcryBankNameArray(int i, java.lang.String bnfcryBankName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BNFCRYBANKNAME$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(bnfcryBankName);
        }
    }
    
    /**
     * Sets (as xml) array of all "BnfcryBankName" element
     */
    public void xsetBnfcryBankNameArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type[]bnfcryBankNameArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(bnfcryBankNameArray, BNFCRYBANKNAME$4);
        }
    }
    
    /**
     * Sets (as xml) ith "BnfcryBankName" element
     */
    public void xsetBnfcryBankNameArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type bnfcryBankName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(BNFCRYBANKNAME$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(bnfcryBankName);
        }
    }
    
    /**
     * Inserts the value as the ith "BnfcryBankName" element
     */
    public void insertBnfcryBankName(int i, java.lang.String bnfcryBankName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(BNFCRYBANKNAME$4, i);
            target.setStringValue(bnfcryBankName);
        }
    }
    
    /**
     * Appends the value as the last "BnfcryBankName" element
     */
    public void addBnfcryBankName(java.lang.String bnfcryBankName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BNFCRYBANKNAME$4);
            target.setStringValue(bnfcryBankName);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "BnfcryBankName" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type insertNewBnfcryBankName(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().insert_element_user(BNFCRYBANKNAME$4, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "BnfcryBankName" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type addNewBnfcryBankName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(BNFCRYBANKNAME$4);
            return target;
        }
    }
    
    /**
     * Removes the ith "BnfcryBankName" element
     */
    public void removeBnfcryBankName(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BNFCRYBANKNAME$4, i);
        }
    }
    
    /**
     * Gets the "PrincBnfcryAcct" element
     */
    public java.lang.String getPrincBnfcryAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRINCBNFCRYACCT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PrincBnfcryAcct" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetPrincBnfcryAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(PRINCBNFCRYACCT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "PrincBnfcryAcct" element
     */
    public boolean isSetPrincBnfcryAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRINCBNFCRYACCT$6) != 0;
        }
    }
    
    /**
     * Sets the "PrincBnfcryAcct" element
     */
    public void setPrincBnfcryAcct(java.lang.String princBnfcryAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRINCBNFCRYACCT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRINCBNFCRYACCT$6);
            }
            target.setStringValue(princBnfcryAcct);
        }
    }
    
    /**
     * Sets (as xml) the "PrincBnfcryAcct" element
     */
    public void xsetPrincBnfcryAcct(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type princBnfcryAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(PRINCBNFCRYACCT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(PRINCBNFCRYACCT$6);
            }
            target.set(princBnfcryAcct);
        }
    }
    
    /**
     * Unsets the "PrincBnfcryAcct" element
     */
    public void unsetPrincBnfcryAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRINCBNFCRYACCT$6, 0);
        }
    }
}
