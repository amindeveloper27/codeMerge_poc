/*
 * XML Type:  ProdIntRateInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.account.ProdIntRateInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.account.impl;
/**
 * An XML ProdIntRateInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/Account).
 *
 * This is a complex type.
 */
public class ProdIntRateInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.account.ProdIntRateInfoType
{
    private static final long serialVersionUID = 1L;
    
    public ProdIntRateInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PRODUCTIDENT$0 = 
        new javax.xml.namespace.QName("", "ProductIdent");
    private static final javax.xml.namespace.QName ACCTTYPE$2 = 
        new javax.xml.namespace.QName("", "AcctType");
    private static final javax.xml.namespace.QName INTERESTTYPE$4 = 
        new javax.xml.namespace.QName("", "InterestType");
    private static final javax.xml.namespace.QName TERM$6 = 
        new javax.xml.namespace.QName("", "Term");
    private static final javax.xml.namespace.QName INTRATEDATA$8 = 
        new javax.xml.namespace.QName("", "IntRateData");
    private static final javax.xml.namespace.QName RATECHANGE$10 = 
        new javax.xml.namespace.QName("", "RateChange");
    private static final javax.xml.namespace.QName BRANCHID$12 = 
        new javax.xml.namespace.QName("", "BranchId");
    
    
    /**
     * Gets the "ProductIdent" element
     */
    public java.lang.String getProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProductIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PRODUCTIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ProductIdent" element
     */
    public void setProductIdent(java.lang.String productIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRODUCTIDENT$0);
            }
            target.setStringValue(productIdent);
        }
    }
    
    /**
     * Sets (as xml) the "ProductIdent" element
     */
    public void xsetProductIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type productIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PRODUCTIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(PRODUCTIDENT$0);
            }
            target.set(productIdent);
        }
    }
    
    /**
     * Gets the "AcctType" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.AcctType getAcctType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.AcctType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.AcctType)get_store().find_element_user(ACCTTYPE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AcctType" element
     */
    public boolean isSetAcctType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTTYPE$2) != 0;
        }
    }
    
    /**
     * Sets the "AcctType" element
     */
    public void setAcctType(com.cibeg.www.esb.financial.objects.v6_0.account.AcctType acctType)
    {
        generatedSetterHelperImpl(acctType, ACCTTYPE$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AcctType" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.AcctType addNewAcctType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.AcctType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.AcctType)get_store().add_element_user(ACCTTYPE$2);
            return target;
        }
    }
    
    /**
     * Unsets the "AcctType" element
     */
    public void unsetAcctType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTTYPE$2, 0);
        }
    }
    
    /**
     * Gets the "InterestType" element
     */
    public java.lang.String getInterestType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERESTTYPE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InterestType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.InterestTypeEnumType xgetInterestType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.InterestTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.InterestTypeEnumType)get_store().find_element_user(INTERESTTYPE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "InterestType" element
     */
    public boolean isSetInterestType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTERESTTYPE$4) != 0;
        }
    }
    
    /**
     * Sets the "InterestType" element
     */
    public void setInterestType(java.lang.String interestType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERESTTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTERESTTYPE$4);
            }
            target.setStringValue(interestType);
        }
    }
    
    /**
     * Sets (as xml) the "InterestType" element
     */
    public void xsetInterestType(com.cibeg.www.esb.common.v6_0.enums.InterestTypeEnumType interestType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.InterestTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.InterestTypeEnumType)get_store().find_element_user(INTERESTTYPE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.InterestTypeEnumType)get_store().add_element_user(INTERESTTYPE$4);
            }
            target.set(interestType);
        }
    }
    
    /**
     * Unsets the "InterestType" element
     */
    public void unsetInterestType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTERESTTYPE$4, 0);
        }
    }
    
    /**
     * Gets the "Term" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.TermType getTerm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.TermType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TermType)get_store().find_element_user(TERM$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Term" element
     */
    public boolean isSetTerm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TERM$6) != 0;
        }
    }
    
    /**
     * Sets the "Term" element
     */
    public void setTerm(com.cibeg.www.esb.financial.objects.v6_0.commontypes.TermType term)
    {
        generatedSetterHelperImpl(term, TERM$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Term" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.TermType addNewTerm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.TermType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TermType)get_store().add_element_user(TERM$6);
            return target;
        }
    }
    
    /**
     * Unsets the "Term" element
     */
    public void unsetTerm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TERM$6, 0);
        }
    }
    
    /**
     * Gets array of all "IntRateData" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.IntRateDataType[] getIntRateDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INTRATEDATA$8, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.account.IntRateDataType[] result = new com.cibeg.www.esb.financial.objects.v6_0.account.IntRateDataType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "IntRateData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.IntRateDataType getIntRateDataArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.IntRateDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.IntRateDataType)get_store().find_element_user(INTRATEDATA$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "IntRateData" element
     */
    public int sizeOfIntRateDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTRATEDATA$8);
        }
    }
    
    /**
     * Sets array of all "IntRateData" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setIntRateDataArray(com.cibeg.www.esb.financial.objects.v6_0.account.IntRateDataType[] intRateDataArray)
    {
        check_orphaned();
        arraySetterHelper(intRateDataArray, INTRATEDATA$8);
    }
    
    /**
     * Sets ith "IntRateData" element
     */
    public void setIntRateDataArray(int i, com.cibeg.www.esb.financial.objects.v6_0.account.IntRateDataType intRateData)
    {
        generatedSetterHelperImpl(intRateData, INTRATEDATA$8, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "IntRateData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.IntRateDataType insertNewIntRateData(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.IntRateDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.IntRateDataType)get_store().insert_element_user(INTRATEDATA$8, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "IntRateData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.IntRateDataType addNewIntRateData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.IntRateDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.IntRateDataType)get_store().add_element_user(INTRATEDATA$8);
            return target;
        }
    }
    
    /**
     * Removes the ith "IntRateData" element
     */
    public void removeIntRateData(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTRATEDATA$8, i);
        }
    }
    
    /**
     * Gets the "RateChange" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.RateChangeType getRateChange()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.RateChangeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.RateChangeType)get_store().find_element_user(RATECHANGE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RateChange" element
     */
    public boolean isSetRateChange()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RATECHANGE$10) != 0;
        }
    }
    
    /**
     * Sets the "RateChange" element
     */
    public void setRateChange(com.cibeg.www.esb.financial.objects.v6_0.account.RateChangeType rateChange)
    {
        generatedSetterHelperImpl(rateChange, RATECHANGE$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RateChange" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.RateChangeType addNewRateChange()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.RateChangeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.RateChangeType)get_store().add_element_user(RATECHANGE$10);
            return target;
        }
    }
    
    /**
     * Unsets the "RateChange" element
     */
    public void unsetRateChange()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RATECHANGE$10, 0);
        }
    }
    
    /**
     * Gets the "BranchId" element
     */
    public java.lang.String getBranchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHID$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BranchId" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC9Type xgetBranchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC9Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC9Type)get_store().find_element_user(BRANCHID$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "BranchId" element
     */
    public boolean isSetBranchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRANCHID$12) != 0;
        }
    }
    
    /**
     * Sets the "BranchId" element
     */
    public void setBranchId(java.lang.String branchId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHID$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHID$12);
            }
            target.setStringValue(branchId);
        }
    }
    
    /**
     * Sets (as xml) the "BranchId" element
     */
    public void xsetBranchId(com.cibeg.www.esb.common.v6_0.simpletypes.NC9Type branchId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC9Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC9Type)get_store().find_element_user(BRANCHID$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC9Type)get_store().add_element_user(BRANCHID$12);
            }
            target.set(branchId);
        }
    }
    
    /**
     * Unsets the "BranchId" element
     */
    public void unsetBranchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRANCHID$12, 0);
        }
    }
}
