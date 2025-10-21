/*
 * XML Type:  CardTransactionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/transactions
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.transactions.CardTransactionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.transactions.impl;
/**
 * An XML CardTransactionType(@http://www.cibeg.com/esb/financial/objects/v6.0/transactions).
 *
 * This is a complex type.
 */
public class CardTransactionTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.transactions.CardTransactionType
{
    private static final long serialVersionUID = 1L;
    
    public CardTransactionTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTNUM$0 = 
        new javax.xml.namespace.QName("", "AcctNum");
    private static final javax.xml.namespace.QName CARDIDENT$2 = 
        new javax.xml.namespace.QName("", "CardIdent");
    private static final javax.xml.namespace.QName CARDLASTDIGITS$4 = 
        new javax.xml.namespace.QName("", "CardLastDigits");
    private static final javax.xml.namespace.QName TRNREF$6 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/transactions", "TrnRef");
    private static final javax.xml.namespace.QName TRNDTTM$8 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/transactions", "TrnDtTm");
    private static final javax.xml.namespace.QName TRNNAME$10 = 
        new javax.xml.namespace.QName("", "TrnName");
    private static final javax.xml.namespace.QName TRCNUM$12 = 
        new javax.xml.namespace.QName("", "TrcNum");
    private static final javax.xml.namespace.QName INPUTDT$14 = 
        new javax.xml.namespace.QName("", "InputDt");
    private static final javax.xml.namespace.QName POSTEDDT$16 = 
        new javax.xml.namespace.QName("", "PostedDt");
    private static final javax.xml.namespace.QName DURATION$18 = 
        new javax.xml.namespace.QName("", "Duration");
    private static final javax.xml.namespace.QName TRNTYPE$20 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/commontypes", "TrnType");
    private static final javax.xml.namespace.QName TRNSTATUS$22 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/commontypes", "TrnStatus");
    private static final javax.xml.namespace.QName SYSTEMAUDITTRACENUM$24 = 
        new javax.xml.namespace.QName("", "SystemAuditTraceNum");
    private static final javax.xml.namespace.QName NETWORKTRNDATA$26 = 
        new javax.xml.namespace.QName("", "NetworkTrnData");
    private static final javax.xml.namespace.QName MEMO$28 = 
        new javax.xml.namespace.QName("", "Memo");
    private static final javax.xml.namespace.QName CURAMT$30 = 
        new javax.xml.namespace.QName("", "CurAmt");
    private static final javax.xml.namespace.QName EQUIVCURAMT$32 = 
        new javax.xml.namespace.QName("", "EquivCurAmt");
    private static final javax.xml.namespace.QName STLMTAMT$34 = 
        new javax.xml.namespace.QName("", "StlmtAmt");
    private static final javax.xml.namespace.QName SUPPLCARDID$36 = 
        new javax.xml.namespace.QName("", "SupplCardId");
    private static final javax.xml.namespace.QName CARDINDICATOR$38 = 
        new javax.xml.namespace.QName("", "CardIndicator");
    private static final javax.xml.namespace.QName TRNDEPOSITTYPE$40 = 
        new javax.xml.namespace.QName("", "TrnDepositType");
    private static final javax.xml.namespace.QName POINTOFSERVICEDATA$42 = 
        new javax.xml.namespace.QName("", "PointOfServiceData");
    private static final javax.xml.namespace.QName AUTHORIZATIONDATA$44 = 
        new javax.xml.namespace.QName("", "AuthorizationData");
    private static final javax.xml.namespace.QName AVAILBAL$46 = 
        new javax.xml.namespace.QName("", "AvailBal");
    private static final javax.xml.namespace.QName ACCEPTORNAME$48 = 
        new javax.xml.namespace.QName("", "AcceptorName");
    private static final javax.xml.namespace.QName MERCHANTID$50 = 
        new javax.xml.namespace.QName("", "MerchantID");
    private static final javax.xml.namespace.QName TXNCODE$52 = 
        new javax.xml.namespace.QName("", "TxnCode");
    
    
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctNum" element
     */
    public boolean isSetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTNUM$0) != 0;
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
    public void xsetAcctNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(ACCTNUM$0);
            }
            target.set(acctNum);
        }
    }
    
    /**
     * Unsets the "AcctNum" element
     */
    public void unsetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTNUM$0, 0);
        }
    }
    
    /**
     * Gets the "CardIdent" element
     */
    public java.lang.String getCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDIDENT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(CARDIDENT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardIdent" element
     */
    public boolean isSetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDIDENT$2) != 0;
        }
    }
    
    /**
     * Sets the "CardIdent" element
     */
    public void setCardIdent(java.lang.String cardIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDIDENT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDIDENT$2);
            }
            target.setStringValue(cardIdent);
        }
    }
    
    /**
     * Sets (as xml) the "CardIdent" element
     */
    public void xsetCardIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type cardIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(CARDIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(CARDIDENT$2);
            }
            target.set(cardIdent);
        }
    }
    
    /**
     * Unsets the "CardIdent" element
     */
    public void unsetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDIDENT$2, 0);
        }
    }
    
    /**
     * Gets the "CardLastDigits" element
     */
    public java.lang.String getCardLastDigits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDLASTDIGITS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardLastDigits" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C4Type xgetCardLastDigits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C4Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C4Type)get_store().find_element_user(CARDLASTDIGITS$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardLastDigits" element
     */
    public boolean isSetCardLastDigits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDLASTDIGITS$4) != 0;
        }
    }
    
    /**
     * Sets the "CardLastDigits" element
     */
    public void setCardLastDigits(java.lang.String cardLastDigits)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDLASTDIGITS$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDLASTDIGITS$4);
            }
            target.setStringValue(cardLastDigits);
        }
    }
    
    /**
     * Sets (as xml) the "CardLastDigits" element
     */
    public void xsetCardLastDigits(com.cibeg.www.esb.common.v6_0.simpletypes.C4Type cardLastDigits)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C4Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C4Type)get_store().find_element_user(CARDLASTDIGITS$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C4Type)get_store().add_element_user(CARDLASTDIGITS$4);
            }
            target.set(cardLastDigits);
        }
    }
    
    /**
     * Unsets the "CardLastDigits" element
     */
    public void unsetCardLastDigits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDLASTDIGITS$4, 0);
        }
    }
    
    /**
     * Gets the "TrnRef" element
     */
    public java.lang.String getTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNREF$6, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.C25Type xgetTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C25Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C25Type)get_store().find_element_user(TRNREF$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrnRef" element
     */
    public boolean isSetTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNREF$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNREF$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNREF$6);
            }
            target.setStringValue(trnRef);
        }
    }
    
    /**
     * Sets (as xml) the "TrnRef" element
     */
    public void xsetTrnRef(com.cibeg.www.esb.common.v6_0.simpletypes.C25Type trnRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C25Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C25Type)get_store().find_element_user(TRNREF$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C25Type)get_store().add_element_user(TRNREF$6);
            }
            target.set(trnRef);
        }
    }
    
    /**
     * Unsets the "TrnRef" element
     */
    public void unsetTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNREF$6, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNDTTM$8, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType xgetTrnDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType)get_store().find_element_user(TRNDTTM$8, 0);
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
            return get_store().count_elements(TRNDTTM$8) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNDTTM$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNDTTM$8);
            }
            target.setCalendarValue(trnDtTm);
        }
    }
    
    /**
     * Sets (as xml) the "TrnDtTm" element
     */
    public void xsetTrnDtTm(com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType trnDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType)get_store().find_element_user(TRNDTTM$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType)get_store().add_element_user(TRNDTTM$8);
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
            get_store().remove_element(TRNDTTM$8, 0);
        }
    }
    
    /**
     * Gets the "TrnName" element
     */
    public java.lang.String getTrnName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNNAME$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnName" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC13Type xgetTrnName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC13Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC13Type)get_store().find_element_user(TRNNAME$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrnName" element
     */
    public boolean isSetTrnName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNNAME$10) != 0;
        }
    }
    
    /**
     * Sets the "TrnName" element
     */
    public void setTrnName(java.lang.String trnName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNNAME$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNNAME$10);
            }
            target.setStringValue(trnName);
        }
    }
    
    /**
     * Sets (as xml) the "TrnName" element
     */
    public void xsetTrnName(com.cibeg.www.esb.common.v6_0.simpletypes.NC13Type trnName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC13Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC13Type)get_store().find_element_user(TRNNAME$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC13Type)get_store().add_element_user(TRNNAME$10);
            }
            target.set(trnName);
        }
    }
    
    /**
     * Unsets the "TrnName" element
     */
    public void unsetTrnName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNNAME$10, 0);
        }
    }
    
    /**
     * Gets the "TrcNum" element
     */
    public java.lang.String getTrcNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRCNUM$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrcNum" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetTrcNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(TRCNUM$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrcNum" element
     */
    public boolean isSetTrcNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRCNUM$12) != 0;
        }
    }
    
    /**
     * Sets the "TrcNum" element
     */
    public void setTrcNum(java.lang.String trcNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRCNUM$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRCNUM$12);
            }
            target.setStringValue(trcNum);
        }
    }
    
    /**
     * Sets (as xml) the "TrcNum" element
     */
    public void xsetTrcNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type trcNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(TRCNUM$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(TRCNUM$12);
            }
            target.set(trcNum);
        }
    }
    
    /**
     * Unsets the "TrcNum" element
     */
    public void unsetTrcNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRCNUM$12, 0);
        }
    }
    
    /**
     * Gets the "InputDt" element
     */
    public java.util.Calendar getInputDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INPUTDT$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "InputDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetInputDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(INPUTDT$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "InputDt" element
     */
    public boolean isSetInputDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INPUTDT$14) != 0;
        }
    }
    
    /**
     * Sets the "InputDt" element
     */
    public void setInputDt(java.util.Calendar inputDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INPUTDT$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INPUTDT$14);
            }
            target.setCalendarValue(inputDt);
        }
    }
    
    /**
     * Sets (as xml) the "InputDt" element
     */
    public void xsetInputDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType inputDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(INPUTDT$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(INPUTDT$14);
            }
            target.set(inputDt);
        }
    }
    
    /**
     * Unsets the "InputDt" element
     */
    public void unsetInputDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INPUTDT$14, 0);
        }
    }
    
    /**
     * Gets the "PostedDt" element
     */
    public java.util.Calendar getPostedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTEDDT$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "PostedDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetPostedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(POSTEDDT$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "PostedDt" element
     */
    public boolean isSetPostedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POSTEDDT$16) != 0;
        }
    }
    
    /**
     * Sets the "PostedDt" element
     */
    public void setPostedDt(java.util.Calendar postedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTEDDT$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POSTEDDT$16);
            }
            target.setCalendarValue(postedDt);
        }
    }
    
    /**
     * Sets (as xml) the "PostedDt" element
     */
    public void xsetPostedDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType postedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(POSTEDDT$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(POSTEDDT$16);
            }
            target.set(postedDt);
        }
    }
    
    /**
     * Unsets the "PostedDt" element
     */
    public void unsetPostedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POSTEDDT$16, 0);
        }
    }
    
    /**
     * Gets the "Duration" element
     */
    public java.lang.String getDuration()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DURATION$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Duration" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type xgetDuration()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type)get_store().find_element_user(DURATION$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "Duration" element
     */
    public boolean isSetDuration()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DURATION$18) != 0;
        }
    }
    
    /**
     * Sets the "Duration" element
     */
    public void setDuration(java.lang.String duration)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DURATION$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DURATION$18);
            }
            target.setStringValue(duration);
        }
    }
    
    /**
     * Sets (as xml) the "Duration" element
     */
    public void xsetDuration(com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type duration)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type)get_store().find_element_user(DURATION$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type)get_store().add_element_user(DURATION$18);
            }
            target.set(duration);
        }
    }
    
    /**
     * Unsets the "Duration" element
     */
    public void unsetDuration()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DURATION$18, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTYPE$20, 0);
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
    public com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType xgetTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$20, 0);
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
            return get_store().count_elements(TRNTYPE$20) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTYPE$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNTYPE$20);
            }
            target.setStringValue(trnType);
        }
    }
    
    /**
     * Sets (as xml) the "TrnType" element
     */
    public void xsetTrnType(com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType trnType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType)get_store().add_element_user(TRNTYPE$20);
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
            get_store().remove_element(TRNTYPE$20, 0);
        }
    }
    
    /**
     * Gets the "TrnStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.TrnStatusType getTrnStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.TrnStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TrnStatusType)get_store().find_element_user(TRNSTATUS$22, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TrnStatus" element
     */
    public boolean isSetTrnStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNSTATUS$22) != 0;
        }
    }
    
    /**
     * Sets the "TrnStatus" element
     */
    public void setTrnStatus(com.cibeg.www.esb.financial.objects.v6_0.commontypes.TrnStatusType trnStatus)
    {
        generatedSetterHelperImpl(trnStatus, TRNSTATUS$22, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TrnStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.TrnStatusType addNewTrnStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.TrnStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TrnStatusType)get_store().add_element_user(TRNSTATUS$22);
            return target;
        }
    }
    
    /**
     * Unsets the "TrnStatus" element
     */
    public void unsetTrnStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNSTATUS$22, 0);
        }
    }
    
    /**
     * Gets the "SystemAuditTraceNum" element
     */
    public java.lang.String getSystemAuditTraceNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SYSTEMAUDITTRACENUM$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SystemAuditTraceNum" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetSystemAuditTraceNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(SYSTEMAUDITTRACENUM$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "SystemAuditTraceNum" element
     */
    public boolean isSetSystemAuditTraceNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SYSTEMAUDITTRACENUM$24) != 0;
        }
    }
    
    /**
     * Sets the "SystemAuditTraceNum" element
     */
    public void setSystemAuditTraceNum(java.lang.String systemAuditTraceNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SYSTEMAUDITTRACENUM$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SYSTEMAUDITTRACENUM$24);
            }
            target.setStringValue(systemAuditTraceNum);
        }
    }
    
    /**
     * Sets (as xml) the "SystemAuditTraceNum" element
     */
    public void xsetSystemAuditTraceNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type systemAuditTraceNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(SYSTEMAUDITTRACENUM$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(SYSTEMAUDITTRACENUM$24);
            }
            target.set(systemAuditTraceNum);
        }
    }
    
    /**
     * Unsets the "SystemAuditTraceNum" element
     */
    public void unsetSystemAuditTraceNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SYSTEMAUDITTRACENUM$24, 0);
        }
    }
    
    /**
     * Gets the "NetworkTrnData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.transactions.NetworkTrnDataType getNetworkTrnData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.transactions.NetworkTrnDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.transactions.NetworkTrnDataType)get_store().find_element_user(NETWORKTRNDATA$26, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "NetworkTrnData" element
     */
    public boolean isSetNetworkTrnData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NETWORKTRNDATA$26) != 0;
        }
    }
    
    /**
     * Sets the "NetworkTrnData" element
     */
    public void setNetworkTrnData(com.cibeg.www.esb.financial.objects.v6_0.transactions.NetworkTrnDataType networkTrnData)
    {
        generatedSetterHelperImpl(networkTrnData, NETWORKTRNDATA$26, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "NetworkTrnData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.transactions.NetworkTrnDataType addNewNetworkTrnData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.transactions.NetworkTrnDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.transactions.NetworkTrnDataType)get_store().add_element_user(NETWORKTRNDATA$26);
            return target;
        }
    }
    
    /**
     * Unsets the "NetworkTrnData" element
     */
    public void unsetNetworkTrnData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NETWORKTRNDATA$26, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$28, 0);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().find_element_user(MEMO$28, 0);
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
            return get_store().count_elements(MEMO$28) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMO$28);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().find_element_user(MEMO$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().add_element_user(MEMO$28);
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
            get_store().remove_element(MEMO$28, 0);
        }
    }
    
    /**
     * Gets the "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(CURAMT$30, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CurAmt" element
     */
    public boolean isSetCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURAMT$30) != 0;
        }
    }
    
    /**
     * Sets the "CurAmt" element
     */
    public void setCurAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType curAmt)
    {
        generatedSetterHelperImpl(curAmt, CURAMT$30, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(CURAMT$30);
            return target;
        }
    }
    
    /**
     * Unsets the "CurAmt" element
     */
    public void unsetCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURAMT$30, 0);
        }
    }
    
    /**
     * Gets the "EquivCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.EquivCurAmtype getEquivCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.EquivCurAmtype target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.EquivCurAmtype)get_store().find_element_user(EQUIVCURAMT$32, 0);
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
            return get_store().count_elements(EQUIVCURAMT$32) != 0;
        }
    }
    
    /**
     * Sets the "EquivCurAmt" element
     */
    public void setEquivCurAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.EquivCurAmtype equivCurAmt)
    {
        generatedSetterHelperImpl(equivCurAmt, EQUIVCURAMT$32, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "EquivCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.EquivCurAmtype addNewEquivCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.EquivCurAmtype target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.EquivCurAmtype)get_store().add_element_user(EQUIVCURAMT$32);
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
            get_store().remove_element(EQUIVCURAMT$32, 0);
        }
    }
    
    /**
     * Gets the "StlmtAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getStlmtAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(STLMTAMT$34, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "StlmtAmt" element
     */
    public boolean isSetStlmtAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STLMTAMT$34) != 0;
        }
    }
    
    /**
     * Sets the "StlmtAmt" element
     */
    public void setStlmtAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType stlmtAmt)
    {
        generatedSetterHelperImpl(stlmtAmt, STLMTAMT$34, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "StlmtAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewStlmtAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(STLMTAMT$34);
            return target;
        }
    }
    
    /**
     * Unsets the "StlmtAmt" element
     */
    public void unsetStlmtAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STLMTAMT$34, 0);
        }
    }
    
    /**
     * Gets the "SupplCardId" element
     */
    public java.lang.String getSupplCardId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUPPLCARDID$36, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SupplCardId" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetSupplCardId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(SUPPLCARDID$36, 0);
            return target;
        }
    }
    
    /**
     * True if has "SupplCardId" element
     */
    public boolean isSetSupplCardId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SUPPLCARDID$36) != 0;
        }
    }
    
    /**
     * Sets the "SupplCardId" element
     */
    public void setSupplCardId(java.lang.String supplCardId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUPPLCARDID$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUPPLCARDID$36);
            }
            target.setStringValue(supplCardId);
        }
    }
    
    /**
     * Sets (as xml) the "SupplCardId" element
     */
    public void xsetSupplCardId(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type supplCardId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(SUPPLCARDID$36, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(SUPPLCARDID$36);
            }
            target.set(supplCardId);
        }
    }
    
    /**
     * Unsets the "SupplCardId" element
     */
    public void unsetSupplCardId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SUPPLCARDID$36, 0);
        }
    }
    
    /**
     * Gets the "CardIndicator" element
     */
    public java.lang.String getCardIndicator()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDINDICATOR$38, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardIndicator" element
     */
    public org.apache.xmlbeans.XmlString xgetCardIndicator()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDINDICATOR$38, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardIndicator" element
     */
    public boolean isSetCardIndicator()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDINDICATOR$38) != 0;
        }
    }
    
    /**
     * Sets the "CardIndicator" element
     */
    public void setCardIndicator(java.lang.String cardIndicator)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDINDICATOR$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDINDICATOR$38);
            }
            target.setStringValue(cardIndicator);
        }
    }
    
    /**
     * Sets (as xml) the "CardIndicator" element
     */
    public void xsetCardIndicator(org.apache.xmlbeans.XmlString cardIndicator)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDINDICATOR$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CARDINDICATOR$38);
            }
            target.set(cardIndicator);
        }
    }
    
    /**
     * Unsets the "CardIndicator" element
     */
    public void unsetCardIndicator()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDINDICATOR$38, 0);
        }
    }
    
    /**
     * Gets the "TrnDepositType" element
     */
    public java.lang.String getTrnDepositType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNDEPOSITTYPE$40, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnDepositType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType xgetTrnDepositType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNDEPOSITTYPE$40, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrnDepositType" element
     */
    public boolean isSetTrnDepositType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNDEPOSITTYPE$40) != 0;
        }
    }
    
    /**
     * Sets the "TrnDepositType" element
     */
    public void setTrnDepositType(java.lang.String trnDepositType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNDEPOSITTYPE$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNDEPOSITTYPE$40);
            }
            target.setStringValue(trnDepositType);
        }
    }
    
    /**
     * Sets (as xml) the "TrnDepositType" element
     */
    public void xsetTrnDepositType(com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType trnDepositType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNDEPOSITTYPE$40, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType)get_store().add_element_user(TRNDEPOSITTYPE$40);
            }
            target.set(trnDepositType);
        }
    }
    
    /**
     * Unsets the "TrnDepositType" element
     */
    public void unsetTrnDepositType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNDEPOSITTYPE$40, 0);
        }
    }
    
    /**
     * Gets the "PointOfServiceData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType getPointOfServiceData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType)get_store().find_element_user(POINTOFSERVICEDATA$42, 0);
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
            return get_store().count_elements(POINTOFSERVICEDATA$42) != 0;
        }
    }
    
    /**
     * Sets the "PointOfServiceData" element
     */
    public void setPointOfServiceData(com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType pointOfServiceData)
    {
        generatedSetterHelperImpl(pointOfServiceData, POINTOFSERVICEDATA$42, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PointOfServiceData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType addNewPointOfServiceData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType)get_store().add_element_user(POINTOFSERVICEDATA$42);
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
            get_store().remove_element(POINTOFSERVICEDATA$42, 0);
        }
    }
    
    /**
     * Gets the "AuthorizationData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec getAuthorizationData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec)get_store().find_element_user(AUTHORIZATIONDATA$44, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AuthorizationData" element
     */
    public boolean isSetAuthorizationData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AUTHORIZATIONDATA$44) != 0;
        }
    }
    
    /**
     * Sets the "AuthorizationData" element
     */
    public void setAuthorizationData(com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec authorizationData)
    {
        generatedSetterHelperImpl(authorizationData, AUTHORIZATIONDATA$44, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AuthorizationData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec addNewAuthorizationData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec)get_store().add_element_user(AUTHORIZATIONDATA$44);
            return target;
        }
    }
    
    /**
     * Unsets the "AuthorizationData" element
     */
    public void unsetAuthorizationData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AUTHORIZATIONDATA$44, 0);
        }
    }
    
    /**
     * Gets the "AvailBal" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType getAvailBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType)get_store().find_element_user(AVAILBAL$46, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AvailBal" element
     */
    public boolean isSetAvailBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AVAILBAL$46) != 0;
        }
    }
    
    /**
     * Sets the "AvailBal" element
     */
    public void setAvailBal(com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType availBal)
    {
        generatedSetterHelperImpl(availBal, AVAILBAL$46, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AvailBal" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType addNewAvailBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType)get_store().add_element_user(AVAILBAL$46);
            return target;
        }
    }
    
    /**
     * Unsets the "AvailBal" element
     */
    public void unsetAvailBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AVAILBAL$46, 0);
        }
    }
    
    /**
     * Gets the "AcceptorName" element
     */
    public java.lang.String getAcceptorName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCEPTORNAME$48, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcceptorName" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type xgetAcceptorName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type)get_store().find_element_user(ACCEPTORNAME$48, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcceptorName" element
     */
    public boolean isSetAcceptorName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCEPTORNAME$48) != 0;
        }
    }
    
    /**
     * Sets the "AcceptorName" element
     */
    public void setAcceptorName(java.lang.String acceptorName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCEPTORNAME$48, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCEPTORNAME$48);
            }
            target.setStringValue(acceptorName);
        }
    }
    
    /**
     * Sets (as xml) the "AcceptorName" element
     */
    public void xsetAcceptorName(com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type acceptorName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type)get_store().find_element_user(ACCEPTORNAME$48, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC40Type)get_store().add_element_user(ACCEPTORNAME$48);
            }
            target.set(acceptorName);
        }
    }
    
    /**
     * Unsets the "AcceptorName" element
     */
    public void unsetAcceptorName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCEPTORNAME$48, 0);
        }
    }
    
    /**
     * Gets the "MerchantID" element
     */
    public java.lang.String getMerchantID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MERCHANTID$50, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MerchantID" element
     */
    public org.apache.xmlbeans.XmlString xgetMerchantID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MERCHANTID$50, 0);
            return target;
        }
    }
    
    /**
     * True if has "MerchantID" element
     */
    public boolean isSetMerchantID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MERCHANTID$50) != 0;
        }
    }
    
    /**
     * Sets the "MerchantID" element
     */
    public void setMerchantID(java.lang.String merchantID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MERCHANTID$50, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MERCHANTID$50);
            }
            target.setStringValue(merchantID);
        }
    }
    
    /**
     * Sets (as xml) the "MerchantID" element
     */
    public void xsetMerchantID(org.apache.xmlbeans.XmlString merchantID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MERCHANTID$50, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MERCHANTID$50);
            }
            target.set(merchantID);
        }
    }
    
    /**
     * Unsets the "MerchantID" element
     */
    public void unsetMerchantID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MERCHANTID$50, 0);
        }
    }
    
    /**
     * Gets the "TxnCode" element
     */
    public java.lang.String getTxnCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TXNCODE$52, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TxnCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type xgetTxnCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(TXNCODE$52, 0);
            return target;
        }
    }
    
    /**
     * True if has "TxnCode" element
     */
    public boolean isSetTxnCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TXNCODE$52) != 0;
        }
    }
    
    /**
     * Sets the "TxnCode" element
     */
    public void setTxnCode(java.lang.String txnCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TXNCODE$52, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TXNCODE$52);
            }
            target.setStringValue(txnCode);
        }
    }
    
    /**
     * Sets (as xml) the "TxnCode" element
     */
    public void xsetTxnCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type txnCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(TXNCODE$52, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().add_element_user(TXNCODE$52);
            }
            target.set(txnCode);
        }
    }
    
    /**
     * Unsets the "TxnCode" element
     */
    public void unsetTxnCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TXNCODE$52, 0);
        }
    }
}
