/*
 * XML Type:  AccountPositionEXTType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.account.impl;
/**
 * An XML AccountPositionEXTType(@http://www.cibeg.com/esb/financial/objects/v7.0/Account).
 *
 * This is a complex type.
 */
public class AccountPositionEXTTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType
{
    private static final long serialVersionUID = 1L;
    
    public AccountPositionEXTTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTNUM$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v7.0/commontypes", "AcctNum");
    private static final javax.xml.namespace.QName ACCTIBAN$2 = 
        new javax.xml.namespace.QName("", "AcctIBAN");
    private static final javax.xml.namespace.QName ACCTSTATUS$4 = 
        new javax.xml.namespace.QName("", "AcctStatus");
    private static final javax.xml.namespace.QName ACCTTITLE$6 = 
        new javax.xml.namespace.QName("", "AcctTitle");
    private static final javax.xml.namespace.QName ACCTCAT$8 = 
        new javax.xml.namespace.QName("", "AcctCat");
    private static final javax.xml.namespace.QName CURCODE$10 = 
        new javax.xml.namespace.QName("", "CurCode");
    private static final javax.xml.namespace.QName ACCTBAL$12 = 
        new javax.xml.namespace.QName("", "AcctBal");
    private static final javax.xml.namespace.QName ACCTTRNLIMIT$14 = 
        new javax.xml.namespace.QName("", "AcctTrnLimit");
    private static final javax.xml.namespace.QName INTEREST$16 = 
        new javax.xml.namespace.QName("", "Interest");
    
    
    /**
     * Gets the "AcctNum" element
     */
    public java.lang.String getAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctNum" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AcctNum" element
     */
    public void setAcctNum(java.lang.String acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTNUM$0);
            }
            target.setStringValue(acctNum);
        }
    }
    
    /**
     * Sets (as xml) the "AcctNum" element
     */
    public void xsetAcctNum(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(ACCTNUM$0);
            }
            target.set(acctNum);
        }
    }
    
    /**
     * Gets the "AcctIBAN" element
     */
    public java.lang.String getAcctIBAN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTIBAN$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctIBAN" element
     */
    public org.apache.xmlbeans.XmlString xgetAcctIBAN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCTIBAN$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctIBAN" element
     */
    public boolean isSetAcctIBAN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTIBAN$2) != 0;
        }
    }
    
    /**
     * Sets the "AcctIBAN" element
     */
    public void setAcctIBAN(java.lang.String acctIBAN)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTIBAN$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTIBAN$2);
            }
            target.setStringValue(acctIBAN);
        }
    }
    
    /**
     * Sets (as xml) the "AcctIBAN" element
     */
    public void xsetAcctIBAN(org.apache.xmlbeans.XmlString acctIBAN)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCTIBAN$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCTIBAN$2);
            }
            target.set(acctIBAN);
        }
    }
    
    /**
     * Unsets the "AcctIBAN" element
     */
    public void unsetAcctIBAN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTIBAN$2, 0);
        }
    }
    
    /**
     * Gets the "AcctStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountStatusType getAcctStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountStatusType)get_store().find_element_user(ACCTSTATUS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AcctStatus" element
     */
    public boolean isSetAcctStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTSTATUS$4) != 0;
        }
    }
    
    /**
     * Sets the "AcctStatus" element
     */
    public void setAcctStatus(com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountStatusType acctStatus)
    {
        generatedSetterHelperImpl(acctStatus, ACCTSTATUS$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AcctStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountStatusType addNewAcctStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountStatusType)get_store().add_element_user(ACCTSTATUS$4);
            return target;
        }
    }
    
    /**
     * Unsets the "AcctStatus" element
     */
    public void unsetAcctStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTSTATUS$4, 0);
        }
    }
    
    /**
     * Gets the "AcctTitle" element
     */
    public java.lang.String getAcctTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTITLE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctTitle" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type xgetAcctTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type)get_store().find_element_user(ACCTTITLE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctTitle" element
     */
    public boolean isSetAcctTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTTITLE$6) != 0;
        }
    }
    
    /**
     * Sets the "AcctTitle" element
     */
    public void setAcctTitle(java.lang.String acctTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTITLE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTTITLE$6);
            }
            target.setStringValue(acctTitle);
        }
    }
    
    /**
     * Sets (as xml) the "AcctTitle" element
     */
    public void xsetAcctTitle(com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type acctTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type)get_store().find_element_user(ACCTTITLE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type)get_store().add_element_user(ACCTTITLE$6);
            }
            target.set(acctTitle);
        }
    }
    
    /**
     * Unsets the "AcctTitle" element
     */
    public void unsetAcctTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTTITLE$6, 0);
        }
    }
    
    /**
     * Gets the "AcctCat" element
     */
    public java.lang.String getAcctCat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTCAT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctCat" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC45Type xgetAcctCat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC45Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC45Type)get_store().find_element_user(ACCTCAT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctCat" element
     */
    public boolean isSetAcctCat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTCAT$8) != 0;
        }
    }
    
    /**
     * Sets the "AcctCat" element
     */
    public void setAcctCat(java.lang.String acctCat)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTCAT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTCAT$8);
            }
            target.setStringValue(acctCat);
        }
    }
    
    /**
     * Sets (as xml) the "AcctCat" element
     */
    public void xsetAcctCat(com.cibeg.www.esb.common.v7_0.simpletypes.NC45Type acctCat)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC45Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC45Type)get_store().find_element_user(ACCTCAT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC45Type)get_store().add_element_user(ACCTCAT$8);
            }
            target.set(acctCat);
        }
    }
    
    /**
     * Unsets the "AcctCat" element
     */
    public void unsetAcctCat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTCAT$8, 0);
        }
    }
    
    /**
     * Gets the "CurCode" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType getCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType)get_store().find_element_user(CURCODE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CurCode" element
     */
    public void setCurCode(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType curCode)
    {
        generatedSetterHelperImpl(curCode, CURCODE$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurCode" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType addNewCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType)get_store().add_element_user(CURCODE$10);
            return target;
        }
    }
    
    /**
     * Gets array of all "AcctBal" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType[] getAcctBalArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ACCTBAL$12, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType[] result = new com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "AcctBal" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType getAcctBalArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType)get_store().find_element_user(ACCTBAL$12, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "AcctBal" element
     */
    public int sizeOfAcctBalArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTBAL$12);
        }
    }
    
    /**
     * Sets array of all "AcctBal" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setAcctBalArray(com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType[] acctBalArray)
    {
        check_orphaned();
        arraySetterHelper(acctBalArray, ACCTBAL$12);
    }
    
    /**
     * Sets ith "AcctBal" element
     */
    public void setAcctBalArray(int i, com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType acctBal)
    {
        generatedSetterHelperImpl(acctBal, ACCTBAL$12, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AcctBal" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType insertNewAcctBal(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType)get_store().insert_element_user(ACCTBAL$12, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AcctBal" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType addNewAcctBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType)get_store().add_element_user(ACCTBAL$12);
            return target;
        }
    }
    
    /**
     * Removes the ith "AcctBal" element
     */
    public void removeAcctBal(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTBAL$12, i);
        }
    }
    
    /**
     * Gets array of all "AcctTrnLimit" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimitEXT[] getAcctTrnLimitArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ACCTTRNLIMIT$14, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimitEXT[] result = new com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimitEXT[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "AcctTrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimitEXT getAcctTrnLimitArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimitEXT target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimitEXT)get_store().find_element_user(ACCTTRNLIMIT$14, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "AcctTrnLimit" element
     */
    public int sizeOfAcctTrnLimitArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTTRNLIMIT$14);
        }
    }
    
    /**
     * Sets array of all "AcctTrnLimit" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setAcctTrnLimitArray(com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimitEXT[] acctTrnLimitArray)
    {
        check_orphaned();
        arraySetterHelper(acctTrnLimitArray, ACCTTRNLIMIT$14);
    }
    
    /**
     * Sets ith "AcctTrnLimit" element
     */
    public void setAcctTrnLimitArray(int i, com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimitEXT acctTrnLimit)
    {
        generatedSetterHelperImpl(acctTrnLimit, ACCTTRNLIMIT$14, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AcctTrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimitEXT insertNewAcctTrnLimit(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimitEXT target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimitEXT)get_store().insert_element_user(ACCTTRNLIMIT$14, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AcctTrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimitEXT addNewAcctTrnLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimitEXT target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimitEXT)get_store().add_element_user(ACCTTRNLIMIT$14);
            return target;
        }
    }
    
    /**
     * Removes the ith "AcctTrnLimit" element
     */
    public void removeAcctTrnLimit(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTTRNLIMIT$14, i);
        }
    }
    
    /**
     * Gets array of all "Interest" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType[] getInterestArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INTEREST$16, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType[] result = new com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Interest" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType getInterestArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType)get_store().find_element_user(INTEREST$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Interest" element
     */
    public int sizeOfInterestArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTEREST$16);
        }
    }
    
    /**
     * Sets array of all "Interest" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setInterestArray(com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType[] interestArray)
    {
        check_orphaned();
        arraySetterHelper(interestArray, INTEREST$16);
    }
    
    /**
     * Sets ith "Interest" element
     */
    public void setInterestArray(int i, com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType interest)
    {
        generatedSetterHelperImpl(interest, INTEREST$16, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Interest" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType insertNewInterest(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType)get_store().insert_element_user(INTEREST$16, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Interest" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType addNewInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType)get_store().add_element_user(INTEREST$16);
            return target;
        }
    }
    
    /**
     * Removes the ith "Interest" element
     */
    public void removeInterest(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTEREST$16, i);
        }
    }
}
