/*
 * XML Type:  AccountTransactionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/transactions
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.transactions.AccountTransactionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.transactions.impl;
/**
 * An XML AccountTransactionType(@http://www.cibeg.com/esb/financial/objects/v2.0/transactions).
 *
 * This is a complex type.
 */
public class AccountTransactionTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.transactions.AccountTransactionType
{
    
    public AccountTransactionTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRNREF$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v2.0/transactions", "TrnRef");
    private static final javax.xml.namespace.QName PARTYIDENT$2 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v2.0/commontypes", "PartyIdent");
    private static final javax.xml.namespace.QName TRNTYPE$4 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v2.0/commontypes", "TrnType");
    private static final javax.xml.namespace.QName TRNCURAMT$6 = 
        new javax.xml.namespace.QName("", "TrnCurAmt");
    private static final javax.xml.namespace.QName VALUEDT$8 = 
        new javax.xml.namespace.QName("", "ValueDt");
    private static final javax.xml.namespace.QName BOOKDT$10 = 
        new javax.xml.namespace.QName("", "BookDT");
    private static final javax.xml.namespace.QName ACCTBAL$12 = 
        new javax.xml.namespace.QName("", "AcctBal");
    private static final javax.xml.namespace.QName MEMO$14 = 
        new javax.xml.namespace.QName("", "Memo");
    private static final javax.xml.namespace.QName TRNDTTM$16 = 
        new javax.xml.namespace.QName("", "TrnDtTm");
    private static final javax.xml.namespace.QName POINTOFSERVICEDATA$18 = 
        new javax.xml.namespace.QName("", "PointOfServiceData");
    private static final javax.xml.namespace.QName EQUIVCURAMT$20 = 
        new javax.xml.namespace.QName("", "EquivCurAmt");
    private static final javax.xml.namespace.QName ATHSTATUS$22 = 
        new javax.xml.namespace.QName("", "AthStatus");
    
    
    /**
     * Gets the "TrnRef" element
     */
    public java.lang.String getTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNREF$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnRef" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C25Type xgetTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C25Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C25Type)get_store().find_element_user(TRNREF$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "TrnRef" element
     */
    public void setTrnRef(java.lang.String trnRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNREF$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNREF$0);
            }
            target.setStringValue(trnRef);
        }
    }
    
    /**
     * Sets (as xml) the "TrnRef" element
     */
    public void xsetTrnRef(com.cibeg.www.esb.common.v2_0.simpletypes.C25Type trnRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C25Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C25Type)get_store().find_element_user(TRNREF$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C25Type)get_store().add_element_user(TRNREF$0);
            }
            target.set(trnRef);
        }
    }
    
    /**
     * Gets the "PartyIdent" element
     */
    public java.lang.String getPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyIdent" element
     */
    public boolean isSetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYIDENT$2) != 0;
        }
    }
    
    /**
     * Sets the "PartyIdent" element
     */
    public void setPartyIdent(java.lang.String partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYIDENT$2);
            }
            target.setStringValue(partyIdent);
        }
    }
    
    /**
     * Sets (as xml) the "PartyIdent" element
     */
    public void xsetPartyIdent(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().add_element_user(PARTYIDENT$2);
            }
            target.set(partyIdent);
        }
    }
    
    /**
     * Unsets the "PartyIdent" element
     */
    public void unsetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYIDENT$2, 0);
        }
    }
    
    /**
     * Gets the "TrnType" element
     */
    public java.lang.String getTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTYPE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnType" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType xgetTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrnType" element
     */
    public boolean isSetTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNTYPE$4) != 0;
        }
    }
    
    /**
     * Sets the "TrnType" element
     */
    public void setTrnType(java.lang.String trnType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNTYPE$4);
            }
            target.setStringValue(trnType);
        }
    }
    
    /**
     * Sets (as xml) the "TrnType" element
     */
    public void xsetTrnType(com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType trnType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType)get_store().add_element_user(TRNTYPE$4);
            }
            target.set(trnType);
        }
    }
    
    /**
     * Unsets the "TrnType" element
     */
    public void unsetTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNTYPE$4, 0);
        }
    }
    
    /**
     * Gets the "TrnCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType getTrnCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(TRNCURAMT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "TrnCurAmt" element
     */
    public void setTrnCurAmt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType trnCurAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(TRNCURAMT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(TRNCURAMT$6);
            }
            target.set(trnCurAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "TrnCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType addNewTrnCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(TRNCURAMT$6);
            return target;
        }
    }
    
    /**
     * Gets the "ValueDt" element
     */
    public java.util.Calendar getValueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ValueDt" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetValueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(VALUEDT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "ValueDt" element
     */
    public boolean isSetValueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(VALUEDT$8) != 0;
        }
    }
    
    /**
     * Sets the "ValueDt" element
     */
    public void setValueDt(java.util.Calendar valueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VALUEDT$8);
            }
            target.setCalendarValue(valueDt);
        }
    }
    
    /**
     * Sets (as xml) the "ValueDt" element
     */
    public void xsetValueDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType valueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(VALUEDT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(VALUEDT$8);
            }
            target.set(valueDt);
        }
    }
    
    /**
     * Unsets the "ValueDt" element
     */
    public void unsetValueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(VALUEDT$8, 0);
        }
    }
    
    /**
     * Gets the "BookDT" element
     */
    public java.util.Calendar getBookDT()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BOOKDT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "BookDT" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetBookDT()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(BOOKDT$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "BookDT" element
     */
    public boolean isSetBookDT()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BOOKDT$10) != 0;
        }
    }
    
    /**
     * Sets the "BookDT" element
     */
    public void setBookDT(java.util.Calendar bookDT)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BOOKDT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BOOKDT$10);
            }
            target.setCalendarValue(bookDT);
        }
    }
    
    /**
     * Sets (as xml) the "BookDT" element
     */
    public void xsetBookDT(com.cibeg.www.esb.common.v2_0.simpletypes.DateType bookDT)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(BOOKDT$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(BOOKDT$10);
            }
            target.set(bookDT);
        }
    }
    
    /**
     * Unsets the "BookDT" element
     */
    public void unsetBookDT()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BOOKDT$10, 0);
        }
    }
    
    /**
     * Gets the "AcctBal" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType getAcctBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType)get_store().find_element_user(ACCTBAL$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AcctBal" element
     */
    public boolean isSetAcctBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTBAL$12) != 0;
        }
    }
    
    /**
     * Sets the "AcctBal" element
     */
    public void setAcctBal(com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType acctBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType)get_store().find_element_user(ACCTBAL$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType)get_store().add_element_user(ACCTBAL$12);
            }
            target.set(acctBal);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctBal" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType addNewAcctBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType)get_store().add_element_user(ACCTBAL$12);
            return target;
        }
    }
    
    /**
     * Unsets the "AcctBal" element
     */
    public void unsetAcctBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTBAL$12, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$14, 0);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type xgetMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type)get_store().find_element_user(MEMO$14, 0);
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
            return get_store().count_elements(MEMO$14) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMO$14);
            }
            target.setStringValue(memo);
        }
    }
    
    /**
     * Sets (as xml) the "Memo" element
     */
    public void xsetMemo(com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type)get_store().find_element_user(MEMO$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type)get_store().add_element_user(MEMO$14);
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
            get_store().remove_element(MEMO$14, 0);
        }
    }
    
    /**
     * Gets the "TrnDtTm" element
     */
    public java.util.Calendar getTrnDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNDTTM$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnDtTm" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetTrnDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(TRNDTTM$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrnDtTm" element
     */
    public boolean isSetTrnDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNDTTM$16) != 0;
        }
    }
    
    /**
     * Sets the "TrnDtTm" element
     */
    public void setTrnDtTm(java.util.Calendar trnDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNDTTM$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNDTTM$16);
            }
            target.setCalendarValue(trnDtTm);
        }
    }
    
    /**
     * Sets (as xml) the "TrnDtTm" element
     */
    public void xsetTrnDtTm(com.cibeg.www.esb.common.v2_0.simpletypes.DateType trnDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(TRNDTTM$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(TRNDTTM$16);
            }
            target.set(trnDtTm);
        }
    }
    
    /**
     * Unsets the "TrnDtTm" element
     */
    public void unsetTrnDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNDTTM$16, 0);
        }
    }
    
    /**
     * Gets the "PointOfServiceData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.PointOfServiceDataType getPointOfServiceData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.PointOfServiceDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PointOfServiceDataType)get_store().find_element_user(POINTOFSERVICEDATA$18, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PointOfServiceData" element
     */
    public boolean isSetPointOfServiceData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POINTOFSERVICEDATA$18) != 0;
        }
    }
    
    /**
     * Sets the "PointOfServiceData" element
     */
    public void setPointOfServiceData(com.cibeg.www.esb.financial.objects.v2_0.commontypes.PointOfServiceDataType pointOfServiceData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.PointOfServiceDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PointOfServiceDataType)get_store().find_element_user(POINTOFSERVICEDATA$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PointOfServiceDataType)get_store().add_element_user(POINTOFSERVICEDATA$18);
            }
            target.set(pointOfServiceData);
        }
    }
    
    /**
     * Appends and returns a new empty "PointOfServiceData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.PointOfServiceDataType addNewPointOfServiceData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.PointOfServiceDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PointOfServiceDataType)get_store().add_element_user(POINTOFSERVICEDATA$18);
            return target;
        }
    }
    
    /**
     * Unsets the "PointOfServiceData" element
     */
    public void unsetPointOfServiceData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POINTOFSERVICEDATA$18, 0);
        }
    }
    
    /**
     * Gets the "EquivCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.account.EquivCurAmt getEquivCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.account.EquivCurAmt target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.account.EquivCurAmt)get_store().find_element_user(EQUIVCURAMT$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "EquivCurAmt" element
     */
    public boolean isSetEquivCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EQUIVCURAMT$20) != 0;
        }
    }
    
    /**
     * Sets the "EquivCurAmt" element
     */
    public void setEquivCurAmt(com.cibeg.www.esb.financial.objects.v2_0.account.EquivCurAmt equivCurAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.account.EquivCurAmt target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.account.EquivCurAmt)get_store().find_element_user(EQUIVCURAMT$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.account.EquivCurAmt)get_store().add_element_user(EQUIVCURAMT$20);
            }
            target.set(equivCurAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "EquivCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.account.EquivCurAmt addNewEquivCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.account.EquivCurAmt target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.account.EquivCurAmt)get_store().add_element_user(EQUIVCURAMT$20);
            return target;
        }
    }
    
    /**
     * Unsets the "EquivCurAmt" element
     */
    public void unsetEquivCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EQUIVCURAMT$20, 0);
        }
    }
    
    /**
     * Gets the "AthStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.transactions.AthStatus getAthStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.transactions.AthStatus target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.transactions.AthStatus)get_store().find_element_user(ATHSTATUS$22, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AthStatus" element
     */
    public void setAthStatus(com.cibeg.www.esb.financial.objects.v2_0.transactions.AthStatus athStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.transactions.AthStatus target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.transactions.AthStatus)get_store().find_element_user(ATHSTATUS$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.transactions.AthStatus)get_store().add_element_user(ATHSTATUS$22);
            }
            target.set(athStatus);
        }
    }
    
    /**
     * Appends and returns a new empty "AthStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.transactions.AthStatus addNewAthStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.transactions.AthStatus target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.transactions.AthStatus)get_store().add_element_user(ATHSTATUS$22);
            return target;
        }
    }
}
