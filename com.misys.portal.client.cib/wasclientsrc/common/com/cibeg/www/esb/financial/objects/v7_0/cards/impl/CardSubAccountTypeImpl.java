/*
 * XML Type:  CardSubAccountType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML CardSubAccountType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class CardSubAccountTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType
{
    private static final long serialVersionUID = 1L;
    
    public CardSubAccountTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName GROUPACCOUNT$0 = 
        new javax.xml.namespace.QName("", "GroupAccount");
    private static final javax.xml.namespace.QName SUBACCOUNT$2 = 
        new javax.xml.namespace.QName("", "SubAccount");
    private static final javax.xml.namespace.QName PRIORITY$4 = 
        new javax.xml.namespace.QName("", "Priority");
    private static final javax.xml.namespace.QName BALANCE$6 = 
        new javax.xml.namespace.QName("", "Balance");
    private static final javax.xml.namespace.QName ISDEBIT$8 = 
        new javax.xml.namespace.QName("", "IsDebit");
    private static final javax.xml.namespace.QName ISCREDIT$10 = 
        new javax.xml.namespace.QName("", "IsCredit");
    private static final javax.xml.namespace.QName TRANSACTIONGROUP$12 = 
        new javax.xml.namespace.QName("", "TransactionGroup");
    
    
    /**
     * Gets the "GroupAccount" element
     */
    public java.lang.String getGroupAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GROUPACCOUNT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "GroupAccount" element
     */
    public org.apache.xmlbeans.XmlString xgetGroupAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GROUPACCOUNT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "GroupAccount" element
     */
    public boolean isSetGroupAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GROUPACCOUNT$0) != 0;
        }
    }
    
    /**
     * Sets the "GroupAccount" element
     */
    public void setGroupAccount(java.lang.String groupAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GROUPACCOUNT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GROUPACCOUNT$0);
            }
            target.setStringValue(groupAccount);
        }
    }
    
    /**
     * Sets (as xml) the "GroupAccount" element
     */
    public void xsetGroupAccount(org.apache.xmlbeans.XmlString groupAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GROUPACCOUNT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(GROUPACCOUNT$0);
            }
            target.set(groupAccount);
        }
    }
    
    /**
     * Unsets the "GroupAccount" element
     */
    public void unsetGroupAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GROUPACCOUNT$0, 0);
        }
    }
    
    /**
     * Gets the "SubAccount" element
     */
    public java.lang.String getSubAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACCOUNT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SubAccount" element
     */
    public org.apache.xmlbeans.XmlString xgetSubAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SUBACCOUNT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "SubAccount" element
     */
    public boolean isSetSubAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SUBACCOUNT$2) != 0;
        }
    }
    
    /**
     * Sets the "SubAccount" element
     */
    public void setSubAccount(java.lang.String subAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACCOUNT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUBACCOUNT$2);
            }
            target.setStringValue(subAccount);
        }
    }
    
    /**
     * Sets (as xml) the "SubAccount" element
     */
    public void xsetSubAccount(org.apache.xmlbeans.XmlString subAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SUBACCOUNT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SUBACCOUNT$2);
            }
            target.set(subAccount);
        }
    }
    
    /**
     * Unsets the "SubAccount" element
     */
    public void unsetSubAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SUBACCOUNT$2, 0);
        }
    }
    
    /**
     * Gets the "Priority" element
     */
    public java.lang.String getPriority()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRIORITY$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Priority" element
     */
    public org.apache.xmlbeans.XmlString xgetPriority()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PRIORITY$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "Priority" element
     */
    public boolean isSetPriority()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRIORITY$4) != 0;
        }
    }
    
    /**
     * Sets the "Priority" element
     */
    public void setPriority(java.lang.String priority)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRIORITY$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRIORITY$4);
            }
            target.setStringValue(priority);
        }
    }
    
    /**
     * Sets (as xml) the "Priority" element
     */
    public void xsetPriority(org.apache.xmlbeans.XmlString priority)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PRIORITY$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PRIORITY$4);
            }
            target.set(priority);
        }
    }
    
    /**
     * Unsets the "Priority" element
     */
    public void unsetPriority()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRIORITY$4, 0);
        }
    }
    
    /**
     * Gets the "Balance" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(BALANCE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Balance" element
     */
    public boolean isSetBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BALANCE$6) != 0;
        }
    }
    
    /**
     * Sets the "Balance" element
     */
    public void setBalance(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType balance)
    {
        generatedSetterHelperImpl(balance, BALANCE$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Balance" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(BALANCE$6);
            return target;
        }
    }
    
    /**
     * Unsets the "Balance" element
     */
    public void unsetBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BALANCE$6, 0);
        }
    }
    
    /**
     * Gets the "IsDebit" element
     */
    public java.lang.String getIsDebit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISDEBIT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IsDebit" element
     */
    public org.apache.xmlbeans.XmlString xgetIsDebit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ISDEBIT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "IsDebit" element
     */
    public boolean isSetIsDebit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISDEBIT$8) != 0;
        }
    }
    
    /**
     * Sets the "IsDebit" element
     */
    public void setIsDebit(java.lang.String isDebit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISDEBIT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISDEBIT$8);
            }
            target.setStringValue(isDebit);
        }
    }
    
    /**
     * Sets (as xml) the "IsDebit" element
     */
    public void xsetIsDebit(org.apache.xmlbeans.XmlString isDebit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ISDEBIT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ISDEBIT$8);
            }
            target.set(isDebit);
        }
    }
    
    /**
     * Unsets the "IsDebit" element
     */
    public void unsetIsDebit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISDEBIT$8, 0);
        }
    }
    
    /**
     * Gets the "IsCredit" element
     */
    public java.lang.String getIsCredit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISCREDIT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IsCredit" element
     */
    public org.apache.xmlbeans.XmlString xgetIsCredit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ISCREDIT$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "IsCredit" element
     */
    public boolean isSetIsCredit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISCREDIT$10) != 0;
        }
    }
    
    /**
     * Sets the "IsCredit" element
     */
    public void setIsCredit(java.lang.String isCredit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISCREDIT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISCREDIT$10);
            }
            target.setStringValue(isCredit);
        }
    }
    
    /**
     * Sets (as xml) the "IsCredit" element
     */
    public void xsetIsCredit(org.apache.xmlbeans.XmlString isCredit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ISCREDIT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ISCREDIT$10);
            }
            target.set(isCredit);
        }
    }
    
    /**
     * Unsets the "IsCredit" element
     */
    public void unsetIsCredit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISCREDIT$10, 0);
        }
    }
    
    /**
     * Gets the "TransactionGroup" element
     */
    public java.lang.String getTransactionGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSACTIONGROUP$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TransactionGroup" element
     */
    public org.apache.xmlbeans.XmlString xgetTransactionGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRANSACTIONGROUP$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "TransactionGroup" element
     */
    public boolean isSetTransactionGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRANSACTIONGROUP$12) != 0;
        }
    }
    
    /**
     * Sets the "TransactionGroup" element
     */
    public void setTransactionGroup(java.lang.String transactionGroup)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSACTIONGROUP$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRANSACTIONGROUP$12);
            }
            target.setStringValue(transactionGroup);
        }
    }
    
    /**
     * Sets (as xml) the "TransactionGroup" element
     */
    public void xsetTransactionGroup(org.apache.xmlbeans.XmlString transactionGroup)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRANSACTIONGROUP$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TRANSACTIONGROUP$12);
            }
            target.set(transactionGroup);
        }
    }
    
    /**
     * Unsets the "TransactionGroup" element
     */
    public void unsetTransactionGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRANSACTIONGROUP$12, 0);
        }
    }
}
