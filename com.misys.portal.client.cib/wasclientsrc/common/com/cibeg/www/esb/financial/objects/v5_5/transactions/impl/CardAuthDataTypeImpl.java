/*
 * XML Type:  CardAuthDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/transactions
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.transactions.impl;
/**
 * An XML CardAuthDataType(@http://www.cibeg.com/esb/financial/objects/v5.5/transactions).
 *
 * This is a complex type.
 */
public class CardAuthDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType
{
    private static final long serialVersionUID = 1L;
    
    public CardAuthDataTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTNUM$0 = 
        new javax.xml.namespace.QName("", "AcctNum");
    private static final javax.xml.namespace.QName CARDIDENT$2 = 
        new javax.xml.namespace.QName("", "CardIdent");
    private static final javax.xml.namespace.QName TRNDTTM$4 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/transactions", "TrnDtTm");
    private static final javax.xml.namespace.QName TRNNAME$6 = 
        new javax.xml.namespace.QName("", "TrnName");
    private static final javax.xml.namespace.QName TRCNUM$8 = 
        new javax.xml.namespace.QName("", "TrcNum");
    private static final javax.xml.namespace.QName POSTEDDT$10 = 
        new javax.xml.namespace.QName("", "PostedDt");
    private static final javax.xml.namespace.QName TRNTYPE$12 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/commontypes", "TrnType");
    private static final javax.xml.namespace.QName SYSTEMAUDITTRACENUM$14 = 
        new javax.xml.namespace.QName("", "SystemAuditTraceNum");
    private static final javax.xml.namespace.QName NETWORKTRNDATA$16 = 
        new javax.xml.namespace.QName("", "NetworkTrnData");
    private static final javax.xml.namespace.QName MEMO$18 = 
        new javax.xml.namespace.QName("", "Memo");
    private static final javax.xml.namespace.QName CURAMT$20 = 
        new javax.xml.namespace.QName("", "CurAmt");
    private static final javax.xml.namespace.QName EQUIVCURAMT$22 = 
        new javax.xml.namespace.QName("", "EquivCurAmt");
    private static final javax.xml.namespace.QName SUPPLCARDID$24 = 
        new javax.xml.namespace.QName("", "SupplCardId");
    private static final javax.xml.namespace.QName CARDINDICATOR$26 = 
        new javax.xml.namespace.QName("", "CardIndicator");
    private static final javax.xml.namespace.QName TRNDEPOSITTYPE$28 = 
        new javax.xml.namespace.QName("", "TrnDepositType");
    private static final javax.xml.namespace.QName POINTOFSERVICEDATA$30 = 
        new javax.xml.namespace.QName("", "PointOfServiceData");
    private static final javax.xml.namespace.QName AUTHORIZATIONDATA$32 = 
        new javax.xml.namespace.QName("", "AuthorizationData");
    private static final javax.xml.namespace.QName CANCELDT$34 = 
        new javax.xml.namespace.QName("", "CancelDt");
    private static final javax.xml.namespace.QName PINENTERED$36 = 
        new javax.xml.namespace.QName("", "PINEntered");
    private static final javax.xml.namespace.QName COUNTRY$38 = 
        new javax.xml.namespace.QName("", "Country");
    private static final javax.xml.namespace.QName CAMID$40 = 
        new javax.xml.namespace.QName("", "CamId");
    private static final javax.xml.namespace.QName CARDLASTFOURDIGITS$42 = 
        new javax.xml.namespace.QName("", "CardLastFourDigits");
    
    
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$0, 0);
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
    public void xsetAcctNum(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(ACCTNUM$0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(CARDIDENT$2, 0);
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
    public void xsetCardIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type cardIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(CARDIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(CARDIDENT$2);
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
     * Gets the "TrnDtTm" element
     */
    public java.util.Calendar getTrnDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNDTTM$4, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateTimeType xgetTrnDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateTimeType)get_store().find_element_user(TRNDTTM$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNDTTM$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNDTTM$4);
            }
            target.setCalendarValue(trnDtTm);
        }
    }
    
    /**
     * Sets (as xml) the "TrnDtTm" element
     */
    public void xsetTrnDtTm(com.cibeg.www.esb.common.v5_5.simpletypes.DateTimeType trnDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateTimeType)get_store().find_element_user(TRNDTTM$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateTimeType)get_store().add_element_user(TRNDTTM$4);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNNAME$6, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC13Type xgetTrnName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC13Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC13Type)get_store().find_element_user(TRNNAME$6, 0);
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
            return get_store().count_elements(TRNNAME$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNNAME$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNNAME$6);
            }
            target.setStringValue(trnName);
        }
    }
    
    /**
     * Sets (as xml) the "TrnName" element
     */
    public void xsetTrnName(com.cibeg.www.esb.common.v5_5.simpletypes.NC13Type trnName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC13Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC13Type)get_store().find_element_user(TRNNAME$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC13Type)get_store().add_element_user(TRNNAME$6);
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
            get_store().remove_element(TRNNAME$6, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRCNUM$8, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetTrcNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(TRCNUM$8, 0);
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
            return get_store().count_elements(TRCNUM$8) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRCNUM$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRCNUM$8);
            }
            target.setStringValue(trcNum);
        }
    }
    
    /**
     * Sets (as xml) the "TrcNum" element
     */
    public void xsetTrcNum(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type trcNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(TRCNUM$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(TRCNUM$8);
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
            get_store().remove_element(TRCNUM$8, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTEDDT$10, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetPostedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(POSTEDDT$10, 0);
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
            return get_store().count_elements(POSTEDDT$10) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTEDDT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POSTEDDT$10);
            }
            target.setCalendarValue(postedDt);
        }
    }
    
    /**
     * Sets (as xml) the "PostedDt" element
     */
    public void xsetPostedDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType postedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(POSTEDDT$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(POSTEDDT$10);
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
            get_store().remove_element(POSTEDDT$10, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTYPE$12, 0);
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
    public com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType xgetTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$12, 0);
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
            return get_store().count_elements(TRNTYPE$12) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTYPE$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNTYPE$12);
            }
            target.setStringValue(trnType);
        }
    }
    
    /**
     * Sets (as xml) the "TrnType" element
     */
    public void xsetTrnType(com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType trnType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType)get_store().add_element_user(TRNTYPE$12);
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
            get_store().remove_element(TRNTYPE$12, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SYSTEMAUDITTRACENUM$14, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetSystemAuditTraceNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(SYSTEMAUDITTRACENUM$14, 0);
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
            return get_store().count_elements(SYSTEMAUDITTRACENUM$14) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SYSTEMAUDITTRACENUM$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SYSTEMAUDITTRACENUM$14);
            }
            target.setStringValue(systemAuditTraceNum);
        }
    }
    
    /**
     * Sets (as xml) the "SystemAuditTraceNum" element
     */
    public void xsetSystemAuditTraceNum(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type systemAuditTraceNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(SYSTEMAUDITTRACENUM$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(SYSTEMAUDITTRACENUM$14);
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
            get_store().remove_element(SYSTEMAUDITTRACENUM$14, 0);
        }
    }
    
    /**
     * Gets the "NetworkTrnData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.transactions.NetworkTrnDataType getNetworkTrnData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.transactions.NetworkTrnDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.transactions.NetworkTrnDataType)get_store().find_element_user(NETWORKTRNDATA$16, 0);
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
            return get_store().count_elements(NETWORKTRNDATA$16) != 0;
        }
    }
    
    /**
     * Sets the "NetworkTrnData" element
     */
    public void setNetworkTrnData(com.cibeg.www.esb.financial.objects.v5_5.transactions.NetworkTrnDataType networkTrnData)
    {
        generatedSetterHelperImpl(networkTrnData, NETWORKTRNDATA$16, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "NetworkTrnData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.transactions.NetworkTrnDataType addNewNetworkTrnData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.transactions.NetworkTrnDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.transactions.NetworkTrnDataType)get_store().add_element_user(NETWORKTRNDATA$16);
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
            get_store().remove_element(NETWORKTRNDATA$16, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$18, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type xgetMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type)get_store().find_element_user(MEMO$18, 0);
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
            return get_store().count_elements(MEMO$18) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMO$18);
            }
            target.setStringValue(memo);
        }
    }
    
    /**
     * Sets (as xml) the "Memo" element
     */
    public void xsetMemo(com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type)get_store().find_element_user(MEMO$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type)get_store().add_element_user(MEMO$18);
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
            get_store().remove_element(MEMO$18, 0);
        }
    }
    
    /**
     * Gets the "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(CURAMT$20, 0);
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
            return get_store().count_elements(CURAMT$20) != 0;
        }
    }
    
    /**
     * Sets the "CurAmt" element
     */
    public void setCurAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType curAmt)
    {
        generatedSetterHelperImpl(curAmt, CURAMT$20, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(CURAMT$20);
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
            get_store().remove_element(CURAMT$20, 0);
        }
    }
    
    /**
     * Gets the "EquivCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.EquivCurAmtype getEquivCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.EquivCurAmtype target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.EquivCurAmtype)get_store().find_element_user(EQUIVCURAMT$22, 0);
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
            return get_store().count_elements(EQUIVCURAMT$22) != 0;
        }
    }
    
    /**
     * Sets the "EquivCurAmt" element
     */
    public void setEquivCurAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.EquivCurAmtype equivCurAmt)
    {
        generatedSetterHelperImpl(equivCurAmt, EQUIVCURAMT$22, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "EquivCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.EquivCurAmtype addNewEquivCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.EquivCurAmtype target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.EquivCurAmtype)get_store().add_element_user(EQUIVCURAMT$22);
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
            get_store().remove_element(EQUIVCURAMT$22, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUPPLCARDID$24, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetSupplCardId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(SUPPLCARDID$24, 0);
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
            return get_store().count_elements(SUPPLCARDID$24) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUPPLCARDID$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUPPLCARDID$24);
            }
            target.setStringValue(supplCardId);
        }
    }
    
    /**
     * Sets (as xml) the "SupplCardId" element
     */
    public void xsetSupplCardId(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type supplCardId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(SUPPLCARDID$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(SUPPLCARDID$24);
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
            get_store().remove_element(SUPPLCARDID$24, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDINDICATOR$26, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDINDICATOR$26, 0);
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
            return get_store().count_elements(CARDINDICATOR$26) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDINDICATOR$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDINDICATOR$26);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDINDICATOR$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CARDINDICATOR$26);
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
            get_store().remove_element(CARDINDICATOR$26, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNDEPOSITTYPE$28, 0);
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
    public com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType xgetTrnDepositType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNDEPOSITTYPE$28, 0);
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
            return get_store().count_elements(TRNDEPOSITTYPE$28) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNDEPOSITTYPE$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNDEPOSITTYPE$28);
            }
            target.setStringValue(trnDepositType);
        }
    }
    
    /**
     * Sets (as xml) the "TrnDepositType" element
     */
    public void xsetTrnDepositType(com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType trnDepositType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNDEPOSITTYPE$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType)get_store().add_element_user(TRNDEPOSITTYPE$28);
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
            get_store().remove_element(TRNDEPOSITTYPE$28, 0);
        }
    }
    
    /**
     * Gets the "PointOfServiceData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.PointOfServiceDataType getPointOfServiceData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.PointOfServiceDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PointOfServiceDataType)get_store().find_element_user(POINTOFSERVICEDATA$30, 0);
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
            return get_store().count_elements(POINTOFSERVICEDATA$30) != 0;
        }
    }
    
    /**
     * Sets the "PointOfServiceData" element
     */
    public void setPointOfServiceData(com.cibeg.www.esb.financial.objects.v5_5.commontypes.PointOfServiceDataType pointOfServiceData)
    {
        generatedSetterHelperImpl(pointOfServiceData, POINTOFSERVICEDATA$30, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PointOfServiceData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.PointOfServiceDataType addNewPointOfServiceData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.PointOfServiceDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PointOfServiceDataType)get_store().add_element_user(POINTOFSERVICEDATA$30);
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
            get_store().remove_element(POINTOFSERVICEDATA$30, 0);
        }
    }
    
    /**
     * Gets the "AuthorizationData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.transactions.TrnAuthRec getAuthorizationData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.transactions.TrnAuthRec target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.transactions.TrnAuthRec)get_store().find_element_user(AUTHORIZATIONDATA$32, 0);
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
            return get_store().count_elements(AUTHORIZATIONDATA$32) != 0;
        }
    }
    
    /**
     * Sets the "AuthorizationData" element
     */
    public void setAuthorizationData(com.cibeg.www.esb.financial.objects.v5_5.transactions.TrnAuthRec authorizationData)
    {
        generatedSetterHelperImpl(authorizationData, AUTHORIZATIONDATA$32, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AuthorizationData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.transactions.TrnAuthRec addNewAuthorizationData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.transactions.TrnAuthRec target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.transactions.TrnAuthRec)get_store().add_element_user(AUTHORIZATIONDATA$32);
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
            get_store().remove_element(AUTHORIZATIONDATA$32, 0);
        }
    }
    
    /**
     * Gets the "CancelDt" element
     */
    public java.util.Calendar getCancelDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CANCELDT$34, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "CancelDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetCancelDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(CANCELDT$34, 0);
            return target;
        }
    }
    
    /**
     * True if has "CancelDt" element
     */
    public boolean isSetCancelDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CANCELDT$34) != 0;
        }
    }
    
    /**
     * Sets the "CancelDt" element
     */
    public void setCancelDt(java.util.Calendar cancelDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CANCELDT$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CANCELDT$34);
            }
            target.setCalendarValue(cancelDt);
        }
    }
    
    /**
     * Sets (as xml) the "CancelDt" element
     */
    public void xsetCancelDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType cancelDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(CANCELDT$34, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(CANCELDT$34);
            }
            target.set(cancelDt);
        }
    }
    
    /**
     * Unsets the "CancelDt" element
     */
    public void unsetCancelDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CANCELDT$34, 0);
        }
    }
    
    /**
     * Gets the "PINEntered" element
     */
    public java.lang.String getPINEntered()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PINENTERED$36, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PINEntered" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC1Type xgetPINEntered()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC1Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC1Type)get_store().find_element_user(PINENTERED$36, 0);
            return target;
        }
    }
    
    /**
     * True if has "PINEntered" element
     */
    public boolean isSetPINEntered()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PINENTERED$36) != 0;
        }
    }
    
    /**
     * Sets the "PINEntered" element
     */
    public void setPINEntered(java.lang.String pinEntered)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PINENTERED$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PINENTERED$36);
            }
            target.setStringValue(pinEntered);
        }
    }
    
    /**
     * Sets (as xml) the "PINEntered" element
     */
    public void xsetPINEntered(com.cibeg.www.esb.common.v5_5.simpletypes.NC1Type pinEntered)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC1Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC1Type)get_store().find_element_user(PINENTERED$36, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC1Type)get_store().add_element_user(PINENTERED$36);
            }
            target.set(pinEntered);
        }
    }
    
    /**
     * Unsets the "PINEntered" element
     */
    public void unsetPINEntered()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PINENTERED$36, 0);
        }
    }
    
    /**
     * Gets the "Country" element
     */
    public java.lang.String getCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRY$38, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Country" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type xgetCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type)get_store().find_element_user(COUNTRY$38, 0);
            return target;
        }
    }
    
    /**
     * True if has "Country" element
     */
    public boolean isSetCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COUNTRY$38) != 0;
        }
    }
    
    /**
     * Sets the "Country" element
     */
    public void setCountry(java.lang.String country)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRY$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COUNTRY$38);
            }
            target.setStringValue(country);
        }
    }
    
    /**
     * Sets (as xml) the "Country" element
     */
    public void xsetCountry(com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type country)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type)get_store().find_element_user(COUNTRY$38, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type)get_store().add_element_user(COUNTRY$38);
            }
            target.set(country);
        }
    }
    
    /**
     * Unsets the "Country" element
     */
    public void unsetCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COUNTRY$38, 0);
        }
    }
    
    /**
     * Gets the "CamId" element
     */
    public java.lang.String getCamId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CAMID$40, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CamId" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type xgetCamId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().find_element_user(CAMID$40, 0);
            return target;
        }
    }
    
    /**
     * True if has "CamId" element
     */
    public boolean isSetCamId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CAMID$40) != 0;
        }
    }
    
    /**
     * Sets the "CamId" element
     */
    public void setCamId(java.lang.String camId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CAMID$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CAMID$40);
            }
            target.setStringValue(camId);
        }
    }
    
    /**
     * Sets (as xml) the "CamId" element
     */
    public void xsetCamId(com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type camId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().find_element_user(CAMID$40, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().add_element_user(CAMID$40);
            }
            target.set(camId);
        }
    }
    
    /**
     * Unsets the "CamId" element
     */
    public void unsetCamId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CAMID$40, 0);
        }
    }
    
    /**
     * Gets the "CardLastFourDigits" element
     */
    public java.lang.String getCardLastFourDigits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDLASTFOURDIGITS$42, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardLastFourDigits" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type xgetCardLastFourDigits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type)get_store().find_element_user(CARDLASTFOURDIGITS$42, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardLastFourDigits" element
     */
    public boolean isSetCardLastFourDigits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDLASTFOURDIGITS$42) != 0;
        }
    }
    
    /**
     * Sets the "CardLastFourDigits" element
     */
    public void setCardLastFourDigits(java.lang.String cardLastFourDigits)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDLASTFOURDIGITS$42, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDLASTFOURDIGITS$42);
            }
            target.setStringValue(cardLastFourDigits);
        }
    }
    
    /**
     * Sets (as xml) the "CardLastFourDigits" element
     */
    public void xsetCardLastFourDigits(com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type cardLastFourDigits)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type)get_store().find_element_user(CARDLASTFOURDIGITS$42, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type)get_store().add_element_user(CARDLASTFOURDIGITS$42);
            }
            target.set(cardLastFourDigits);
        }
    }
    
    /**
     * Unsets the "CardLastFourDigits" element
     */
    public void unsetCardLastFourDigits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDLASTFOURDIGITS$42, 0);
        }
    }
}
