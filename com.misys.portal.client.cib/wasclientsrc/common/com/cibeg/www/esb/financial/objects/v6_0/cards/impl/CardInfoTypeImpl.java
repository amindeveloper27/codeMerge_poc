/*
 * XML Type:  CardInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cards.CardInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cards.impl;
/**
 * An XML CardInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/cards).
 *
 * This is a complex type.
 */
public class CardInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cards.CardInfoType
{
    private static final long serialVersionUID = 1L;
    
    public CardInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RELATEDACCT$0 = 
        new javax.xml.namespace.QName("", "RelatedAcct");
    private static final javax.xml.namespace.QName RELATEDSTATUS$2 = 
        new javax.xml.namespace.QName("", "RelatedStatus");
    private static final javax.xml.namespace.QName CARDSTATUSMOD$4 = 
        new javax.xml.namespace.QName("", "CardStatusMod");
    private static final javax.xml.namespace.QName ACCTTITLE$6 = 
        new javax.xml.namespace.QName("", "AcctTitle");
    private static final javax.xml.namespace.QName ACCTTYPE$8 = 
        new javax.xml.namespace.QName("", "AcctType");
    private static final javax.xml.namespace.QName BRANCHID$10 = 
        new javax.xml.namespace.QName("", "BranchId");
    private static final javax.xml.namespace.QName CURCODE$12 = 
        new javax.xml.namespace.QName("", "CurCode");
    private static final javax.xml.namespace.QName ACCOUNTLIST$14 = 
        new javax.xml.namespace.QName("", "AccountList");
    
    
    /**
     * Gets array of all "RelatedAcct" elements
     */
    public java.lang.String[] getRelatedAcctArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(RELATEDACCT$0, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "RelatedAcct" element
     */
    public java.lang.String getRelatedAcctArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDACCT$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "RelatedAcct" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType[] xgetRelatedAcctArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(RELATEDACCT$0, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType[] result = new com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "RelatedAcct" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType xgetRelatedAcctArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().find_element_user(RELATEDACCT$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "RelatedAcct" element
     */
    public int sizeOfRelatedAcctArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RELATEDACCT$0);
        }
    }
    
    /**
     * Sets array of all "RelatedAcct" element
     */
    public void setRelatedAcctArray(java.lang.String[] relatedAcctArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(relatedAcctArray, RELATEDACCT$0);
        }
    }
    
    /**
     * Sets ith "RelatedAcct" element
     */
    public void setRelatedAcctArray(int i, java.lang.String relatedAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDACCT$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(relatedAcct);
        }
    }
    
    /**
     * Sets (as xml) array of all "RelatedAcct" element
     */
    public void xsetRelatedAcctArray(com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType[]relatedAcctArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(relatedAcctArray, RELATEDACCT$0);
        }
    }
    
    /**
     * Sets (as xml) ith "RelatedAcct" element
     */
    public void xsetRelatedAcctArray(int i, com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType relatedAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().find_element_user(RELATEDACCT$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(relatedAcct);
        }
    }
    
    /**
     * Inserts the value as the ith "RelatedAcct" element
     */
    public void insertRelatedAcct(int i, java.lang.String relatedAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(RELATEDACCT$0, i);
            target.setStringValue(relatedAcct);
        }
    }
    
    /**
     * Appends the value as the last "RelatedAcct" element
     */
    public void addRelatedAcct(java.lang.String relatedAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDACCT$0);
            target.setStringValue(relatedAcct);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "RelatedAcct" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType insertNewRelatedAcct(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().insert_element_user(RELATEDACCT$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "RelatedAcct" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType addNewRelatedAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().add_element_user(RELATEDACCT$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "RelatedAcct" element
     */
    public void removeRelatedAcct(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RELATEDACCT$0, i);
        }
    }
    
    /**
     * Gets the "RelatedStatus" element
     */
    public java.lang.String getRelatedStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDSTATUS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RelatedStatus" element
     */
    public org.apache.xmlbeans.XmlString xgetRelatedStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RELATEDSTATUS$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "RelatedStatus" element
     */
    public boolean isSetRelatedStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RELATEDSTATUS$2) != 0;
        }
    }
    
    /**
     * Sets the "RelatedStatus" element
     */
    public void setRelatedStatus(java.lang.String relatedStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDSTATUS$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDSTATUS$2);
            }
            target.setStringValue(relatedStatus);
        }
    }
    
    /**
     * Sets (as xml) the "RelatedStatus" element
     */
    public void xsetRelatedStatus(org.apache.xmlbeans.XmlString relatedStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RELATEDSTATUS$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RELATEDSTATUS$2);
            }
            target.set(relatedStatus);
        }
    }
    
    /**
     * Unsets the "RelatedStatus" element
     */
    public void unsetRelatedStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RELATEDSTATUS$2, 0);
        }
    }
    
    /**
     * Gets the "CardStatusMod" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType getCardStatusMod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType)get_store().find_element_user(CARDSTATUSMOD$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CardStatusMod" element
     */
    public boolean isSetCardStatusMod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDSTATUSMOD$4) != 0;
        }
    }
    
    /**
     * Sets the "CardStatusMod" element
     */
    public void setCardStatusMod(com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType cardStatusMod)
    {
        generatedSetterHelperImpl(cardStatusMod, CARDSTATUSMOD$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CardStatusMod" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType addNewCardStatusMod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRqType)get_store().add_element_user(CARDSTATUSMOD$4);
            return target;
        }
    }
    
    /**
     * Unsets the "CardStatusMod" element
     */
    public void unsetCardStatusMod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDSTATUSMOD$4, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type xgetAcctTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().find_element_user(ACCTTITLE$6, 0);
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
    public void xsetAcctTitle(com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type acctTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().find_element_user(ACCTTITLE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().add_element_user(ACCTTITLE$6);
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
     * Gets the "AcctType" element
     */
    public java.lang.String getAcctType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTYPE$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.AccountTypeOpenEnumType xgetAcctType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.AccountTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.AccountTypeOpenEnumType)get_store().find_element_user(ACCTTYPE$8, 0);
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
            return get_store().count_elements(ACCTTYPE$8) != 0;
        }
    }
    
    /**
     * Sets the "AcctType" element
     */
    public void setAcctType(java.lang.String acctType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTYPE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTTYPE$8);
            }
            target.setStringValue(acctType);
        }
    }
    
    /**
     * Sets (as xml) the "AcctType" element
     */
    public void xsetAcctType(com.cibeg.www.esb.common.v6_0.enums.AccountTypeOpenEnumType acctType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.AccountTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.AccountTypeOpenEnumType)get_store().find_element_user(ACCTTYPE$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.AccountTypeOpenEnumType)get_store().add_element_user(ACCTTYPE$8);
            }
            target.set(acctType);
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
            get_store().remove_element(ACCTTYPE$8, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHID$10, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetBranchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(BRANCHID$10, 0);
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
            return get_store().count_elements(BRANCHID$10) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHID$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHID$10);
            }
            target.setStringValue(branchId);
        }
    }
    
    /**
     * Sets (as xml) the "BranchId" element
     */
    public void xsetBranchId(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type branchId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(BRANCHID$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(BRANCHID$10);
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
            get_store().remove_element(BRANCHID$10, 0);
        }
    }
    
    /**
     * Gets the "CurCode" element
     */
    public java.lang.String getCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURCODE$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CurCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType xgetCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType)get_store().find_element_user(CURCODE$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "CurCode" element
     */
    public boolean isSetCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURCODE$12) != 0;
        }
    }
    
    /**
     * Sets the "CurCode" element
     */
    public void setCurCode(java.lang.String curCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURCODE$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURCODE$12);
            }
            target.setStringValue(curCode);
        }
    }
    
    /**
     * Sets (as xml) the "CurCode" element
     */
    public void xsetCurCode(com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType curCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType)get_store().find_element_user(CURCODE$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType)get_store().add_element_user(CURCODE$12);
            }
            target.set(curCode);
        }
    }
    
    /**
     * Unsets the "CurCode" element
     */
    public void unsetCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURCODE$12, 0);
        }
    }
    
    /**
     * Gets array of all "AccountList" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.NewType2[] getAccountListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ACCOUNTLIST$14, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.cards.NewType2[] result = new com.cibeg.www.esb.financial.objects.v6_0.cards.NewType2[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "AccountList" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.NewType2 getAccountListArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.NewType2 target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.NewType2)get_store().find_element_user(ACCOUNTLIST$14, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "AccountList" element
     */
    public int sizeOfAccountListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCOUNTLIST$14);
        }
    }
    
    /**
     * Sets array of all "AccountList" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setAccountListArray(com.cibeg.www.esb.financial.objects.v6_0.cards.NewType2[] accountListArray)
    {
        check_orphaned();
        arraySetterHelper(accountListArray, ACCOUNTLIST$14);
    }
    
    /**
     * Sets ith "AccountList" element
     */
    public void setAccountListArray(int i, com.cibeg.www.esb.financial.objects.v6_0.cards.NewType2 accountList)
    {
        generatedSetterHelperImpl(accountList, ACCOUNTLIST$14, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AccountList" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.NewType2 insertNewAccountList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.NewType2 target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.NewType2)get_store().insert_element_user(ACCOUNTLIST$14, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AccountList" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.NewType2 addNewAccountList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.NewType2 target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.NewType2)get_store().add_element_user(ACCOUNTLIST$14);
            return target;
        }
    }
    
    /**
     * Removes the ith "AccountList" element
     */
    public void removeAccountList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCOUNTLIST$14, i);
        }
    }
}
