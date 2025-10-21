/*
 * XML Type:  CardTransactionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/transactions
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.transactions.CardTransactionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.transactions.impl;
/**
 * An XML CardTransactionType(@http://www.cibeg.com/esb/financial/objects/v2.0/transactions).
 *
 * This is a complex type.
 */
public class CardTransactionTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.transactions.CardTransactionType
{
    
    public CardTransactionTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTNUM$0 = 
        new javax.xml.namespace.QName("", "AcctNum");
    private static final javax.xml.namespace.QName CARDIDENT$2 = 
        new javax.xml.namespace.QName("", "CardIdent");
    private static final javax.xml.namespace.QName TRNREF$4 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v2.0/transactions", "TrnRef");
    private static final javax.xml.namespace.QName TRNDTTM$6 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v2.0/transactions", "TrnDtTm");
    private static final javax.xml.namespace.QName TRNNAME$8 = 
        new javax.xml.namespace.QName("", "TrnName");
    private static final javax.xml.namespace.QName TRCNUM$10 = 
        new javax.xml.namespace.QName("", "TrcNum");
    private static final javax.xml.namespace.QName POSTEDDT$12 = 
        new javax.xml.namespace.QName("", "PostedDt");
    private static final javax.xml.namespace.QName TRNTYPE$14 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v2.0/commontypes", "TrnType");
    private static final javax.xml.namespace.QName SYSTEMAUDITTRACENUM$16 = 
        new javax.xml.namespace.QName("", "SystemAuditTraceNum");
    private static final javax.xml.namespace.QName NETWORKTRNDATA$18 = 
        new javax.xml.namespace.QName("", "NetworkTrnData");
    private static final javax.xml.namespace.QName MEMO$20 = 
        new javax.xml.namespace.QName("", "Memo");
    private static final javax.xml.namespace.QName CURAMT$22 = 
        new javax.xml.namespace.QName("", "CurAmt");
    private static final javax.xml.namespace.QName EQUIVCURAMT$24 = 
        new javax.xml.namespace.QName("", "EquivCurAmt");
    private static final javax.xml.namespace.QName SUPPLCARDID$26 = 
        new javax.xml.namespace.QName("", "SupplCardId");
    private static final javax.xml.namespace.QName CARDINDICATOR$28 = 
        new javax.xml.namespace.QName("", "CardIndicator");
    private static final javax.xml.namespace.QName TRNDEPOSITTYPE$30 = 
        new javax.xml.namespace.QName("", "TrnDepositType");
    private static final javax.xml.namespace.QName POINTOFSERVICEDATA$32 = 
        new javax.xml.namespace.QName("", "PointOfServiceData");
    private static final javax.xml.namespace.QName AUTHORIZATIONDATA$34 = 
        new javax.xml.namespace.QName("", "AuthorizationData");
    
    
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.C12Type xgetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C12Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C12Type)get_store().find_element_user(ACCTNUM$0, 0);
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
    public void xsetAcctNum(com.cibeg.www.esb.common.v2_0.simpletypes.C12Type acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C12Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C12Type)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C12Type)get_store().add_element_user(ACCTNUM$0);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(CARDIDENT$2, 0);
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
    public void xsetCardIdent(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type cardIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(CARDIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().add_element_user(CARDIDENT$2);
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
     * Gets the "TrnRef" element
     */
    public java.lang.String getTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNREF$4, 0);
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
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C25Type)get_store().find_element_user(TRNREF$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNREF$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNREF$4);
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
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C25Type)get_store().find_element_user(TRNREF$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C25Type)get_store().add_element_user(TRNREF$4);
            }
            target.set(trnRef);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNDTTM$6, 0);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType xgetTrnDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType)get_store().find_element_user(TRNDTTM$6, 0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNDTTM$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNDTTM$6);
            }
            target.setCalendarValue(trnDtTm);
        }
    }
    
    /**
     * Sets (as xml) the "TrnDtTm" element
     */
    public void xsetTrnDtTm(com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType trnDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType)get_store().find_element_user(TRNDTTM$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateTimeType)get_store().add_element_user(TRNDTTM$6);
            }
            target.set(trnDtTm);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNNAME$8, 0);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC13Type xgetTrnName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC13Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC13Type)get_store().find_element_user(TRNNAME$8, 0);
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
            return get_store().count_elements(TRNNAME$8) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNNAME$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNNAME$8);
            }
            target.setStringValue(trnName);
        }
    }
    
    /**
     * Sets (as xml) the "TrnName" element
     */
    public void xsetTrnName(com.cibeg.www.esb.common.v2_0.simpletypes.NC13Type trnName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC13Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC13Type)get_store().find_element_user(TRNNAME$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC13Type)get_store().add_element_user(TRNNAME$8);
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
            get_store().remove_element(TRNNAME$8, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRCNUM$10, 0);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetTrcNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(TRCNUM$10, 0);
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
            return get_store().count_elements(TRCNUM$10) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRCNUM$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRCNUM$10);
            }
            target.setStringValue(trcNum);
        }
    }
    
    /**
     * Sets (as xml) the "TrcNum" element
     */
    public void xsetTrcNum(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type trcNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(TRCNUM$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().add_element_user(TRCNUM$10);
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
            get_store().remove_element(TRCNUM$10, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTEDDT$12, 0);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetPostedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(POSTEDDT$12, 0);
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
            return get_store().count_elements(POSTEDDT$12) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTEDDT$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POSTEDDT$12);
            }
            target.setCalendarValue(postedDt);
        }
    }
    
    /**
     * Sets (as xml) the "PostedDt" element
     */
    public void xsetPostedDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType postedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(POSTEDDT$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(POSTEDDT$12);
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
            get_store().remove_element(POSTEDDT$12, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTYPE$14, 0);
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
            target = (com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$14, 0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTYPE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNTYPE$14);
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
            target = (com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType)get_store().add_element_user(TRNTYPE$14);
            }
            target.set(trnType);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SYSTEMAUDITTRACENUM$16, 0);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetSystemAuditTraceNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(SYSTEMAUDITTRACENUM$16, 0);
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
            return get_store().count_elements(SYSTEMAUDITTRACENUM$16) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SYSTEMAUDITTRACENUM$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SYSTEMAUDITTRACENUM$16);
            }
            target.setStringValue(systemAuditTraceNum);
        }
    }
    
    /**
     * Sets (as xml) the "SystemAuditTraceNum" element
     */
    public void xsetSystemAuditTraceNum(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type systemAuditTraceNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(SYSTEMAUDITTRACENUM$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().add_element_user(SYSTEMAUDITTRACENUM$16);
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
            get_store().remove_element(SYSTEMAUDITTRACENUM$16, 0);
        }
    }
    
    /**
     * Gets the "NetworkTrnData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.transactions.NetworkTrnDataType getNetworkTrnData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.transactions.NetworkTrnDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.transactions.NetworkTrnDataType)get_store().find_element_user(NETWORKTRNDATA$18, 0);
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
            return get_store().count_elements(NETWORKTRNDATA$18) != 0;
        }
    }
    
    /**
     * Sets the "NetworkTrnData" element
     */
    public void setNetworkTrnData(com.cibeg.www.esb.financial.objects.v2_0.transactions.NetworkTrnDataType networkTrnData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.transactions.NetworkTrnDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.transactions.NetworkTrnDataType)get_store().find_element_user(NETWORKTRNDATA$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.transactions.NetworkTrnDataType)get_store().add_element_user(NETWORKTRNDATA$18);
            }
            target.set(networkTrnData);
        }
    }
    
    /**
     * Appends and returns a new empty "NetworkTrnData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.transactions.NetworkTrnDataType addNewNetworkTrnData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.transactions.NetworkTrnDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.transactions.NetworkTrnDataType)get_store().add_element_user(NETWORKTRNDATA$18);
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
            get_store().remove_element(NETWORKTRNDATA$18, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$20, 0);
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
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type)get_store().find_element_user(MEMO$20, 0);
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
            return get_store().count_elements(MEMO$20) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMO$20);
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
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type)get_store().find_element_user(MEMO$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type)get_store().add_element_user(MEMO$20);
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
            get_store().remove_element(MEMO$20, 0);
        }
    }
    
    /**
     * Gets the "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType getCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(CURAMT$22, 0);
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
            return get_store().count_elements(CURAMT$22) != 0;
        }
    }
    
    /**
     * Sets the "CurAmt" element
     */
    public void setCurAmt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType curAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(CURAMT$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(CURAMT$22);
            }
            target.set(curAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType addNewCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(CURAMT$22);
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
            get_store().remove_element(CURAMT$22, 0);
        }
    }
    
    /**
     * Gets the "EquivCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.EquivCurAmtype getEquivCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.EquivCurAmtype target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.EquivCurAmtype)get_store().find_element_user(EQUIVCURAMT$24, 0);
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
            return get_store().count_elements(EQUIVCURAMT$24) != 0;
        }
    }
    
    /**
     * Sets the "EquivCurAmt" element
     */
    public void setEquivCurAmt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.EquivCurAmtype equivCurAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.EquivCurAmtype target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.EquivCurAmtype)get_store().find_element_user(EQUIVCURAMT$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.EquivCurAmtype)get_store().add_element_user(EQUIVCURAMT$24);
            }
            target.set(equivCurAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "EquivCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.EquivCurAmtype addNewEquivCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.EquivCurAmtype target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.EquivCurAmtype)get_store().add_element_user(EQUIVCURAMT$24);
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
            get_store().remove_element(EQUIVCURAMT$24, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUPPLCARDID$26, 0);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetSupplCardId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(SUPPLCARDID$26, 0);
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
            return get_store().count_elements(SUPPLCARDID$26) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUPPLCARDID$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUPPLCARDID$26);
            }
            target.setStringValue(supplCardId);
        }
    }
    
    /**
     * Sets (as xml) the "SupplCardId" element
     */
    public void xsetSupplCardId(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type supplCardId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(SUPPLCARDID$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().add_element_user(SUPPLCARDID$26);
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
            get_store().remove_element(SUPPLCARDID$26, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDINDICATOR$28, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDINDICATOR$28, 0);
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
            return get_store().count_elements(CARDINDICATOR$28) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDINDICATOR$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDINDICATOR$28);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDINDICATOR$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CARDINDICATOR$28);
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
            get_store().remove_element(CARDINDICATOR$28, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNDEPOSITTYPE$30, 0);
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
    public com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType xgetTrnDepositType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNDEPOSITTYPE$30, 0);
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
            return get_store().count_elements(TRNDEPOSITTYPE$30) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNDEPOSITTYPE$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNDEPOSITTYPE$30);
            }
            target.setStringValue(trnDepositType);
        }
    }
    
    /**
     * Sets (as xml) the "TrnDepositType" element
     */
    public void xsetTrnDepositType(com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType trnDepositType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNDEPOSITTYPE$30, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType)get_store().add_element_user(TRNDEPOSITTYPE$30);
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
            get_store().remove_element(TRNDEPOSITTYPE$30, 0);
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
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PointOfServiceDataType)get_store().find_element_user(POINTOFSERVICEDATA$32, 0);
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
            return get_store().count_elements(POINTOFSERVICEDATA$32) != 0;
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
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PointOfServiceDataType)get_store().find_element_user(POINTOFSERVICEDATA$32, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PointOfServiceDataType)get_store().add_element_user(POINTOFSERVICEDATA$32);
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
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PointOfServiceDataType)get_store().add_element_user(POINTOFSERVICEDATA$32);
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
            get_store().remove_element(POINTOFSERVICEDATA$32, 0);
        }
    }
    
    /**
     * Gets the "AuthorizationData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnAuthRec getAuthorizationData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnAuthRec target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnAuthRec)get_store().find_element_user(AUTHORIZATIONDATA$34, 0);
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
            return get_store().count_elements(AUTHORIZATIONDATA$34) != 0;
        }
    }
    
    /**
     * Sets the "AuthorizationData" element
     */
    public void setAuthorizationData(com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnAuthRec authorizationData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnAuthRec target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnAuthRec)get_store().find_element_user(AUTHORIZATIONDATA$34, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnAuthRec)get_store().add_element_user(AUTHORIZATIONDATA$34);
            }
            target.set(authorizationData);
        }
    }
    
    /**
     * Appends and returns a new empty "AuthorizationData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnAuthRec addNewAuthorizationData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnAuthRec target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnAuthRec)get_store().add_element_user(AUTHORIZATIONDATA$34);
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
            get_store().remove_element(AUTHORIZATIONDATA$34, 0);
        }
    }
}
