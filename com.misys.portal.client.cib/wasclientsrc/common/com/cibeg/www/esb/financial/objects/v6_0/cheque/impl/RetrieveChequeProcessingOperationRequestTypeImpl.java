/*
 * XML Type:  RetrieveChequeProcessingOperationRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cheque
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cheque.impl;
/**
 * An XML RetrieveChequeProcessingOperationRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/cheque).
 *
 * This is a complex type.
 */
public class RetrieveChequeProcessingOperationRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveChequeProcessingOperationRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYIDENT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/commontypes", "PartyIdent");
    private static final javax.xml.namespace.QName ACCTNUM$2 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/commontypes", "AcctNum");
    private static final javax.xml.namespace.QName CHKNUM$4 = 
        new javax.xml.namespace.QName("", "ChkNum");
    private static final javax.xml.namespace.QName DRAWEEBANKIDENT$6 = 
        new javax.xml.namespace.QName("", "DraweeBankIdent");
    private static final javax.xml.namespace.QName DRAWEEIDENT$8 = 
        new javax.xml.namespace.QName("", "DraweeIdent");
    private static final javax.xml.namespace.QName CHKSTATUS$10 = 
        new javax.xml.namespace.QName("", "ChkStatus");
    private static final javax.xml.namespace.QName CHKCURCODE$12 = 
        new javax.xml.namespace.QName("", "ChkCurCode");
    private static final javax.xml.namespace.QName MATURITYDT$14 = 
        new javax.xml.namespace.QName("", "MaturityDt");
    private static final javax.xml.namespace.QName LOANABLEAMOUNTONLY$16 = 
        new javax.xml.namespace.QName("", "LoanableAmountOnly");
    private static final javax.xml.namespace.QName PAYMENTAMT$18 = 
        new javax.xml.namespace.QName("", "PaymentAmt");
    private static final javax.xml.namespace.QName SELECTIONIND$20 = 
        new javax.xml.namespace.QName("", "SelectionInd");
    
    
    /**
     * Gets the "PartyIdent" element
     */
    public java.lang.String getPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$0, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$0, 0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYIDENT$0);
            }
            target.setStringValue(partyIdent);
        }
    }
    
    /**
     * Sets (as xml) the "PartyIdent" element
     */
    public void xsetPartyIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(PARTYIDENT$0);
            }
            target.set(partyIdent);
        }
    }
    
    /**
     * Gets the "AcctNum" element
     */
    public java.lang.String getAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$2, 0);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$2, 0);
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
            return get_store().count_elements(ACCTNUM$2) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTNUM$2);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(ACCTNUM$2);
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
            get_store().remove_element(ACCTNUM$2, 0);
        }
    }
    
    /**
     * Gets the "ChkNum" element
     */
    public java.lang.String getChkNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKNUM$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChkNum" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type xgetChkNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().find_element_user(CHKNUM$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChkNum" element
     */
    public boolean isSetChkNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHKNUM$4) != 0;
        }
    }
    
    /**
     * Sets the "ChkNum" element
     */
    public void setChkNum(java.lang.String chkNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKNUM$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHKNUM$4);
            }
            target.setStringValue(chkNum);
        }
    }
    
    /**
     * Sets (as xml) the "ChkNum" element
     */
    public void xsetChkNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type chkNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().find_element_user(CHKNUM$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().add_element_user(CHKNUM$4);
            }
            target.set(chkNum);
        }
    }
    
    /**
     * Unsets the "ChkNum" element
     */
    public void unsetChkNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHKNUM$4, 0);
        }
    }
    
    /**
     * Gets the "DraweeBankIdent" element
     */
    public java.lang.String getDraweeBankIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRAWEEBANKIDENT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DraweeBankIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type xgetDraweeBankIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type)get_store().find_element_user(DRAWEEBANKIDENT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "DraweeBankIdent" element
     */
    public boolean isSetDraweeBankIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DRAWEEBANKIDENT$6) != 0;
        }
    }
    
    /**
     * Sets the "DraweeBankIdent" element
     */
    public void setDraweeBankIdent(java.lang.String draweeBankIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRAWEEBANKIDENT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DRAWEEBANKIDENT$6);
            }
            target.setStringValue(draweeBankIdent);
        }
    }
    
    /**
     * Sets (as xml) the "DraweeBankIdent" element
     */
    public void xsetDraweeBankIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type draweeBankIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type)get_store().find_element_user(DRAWEEBANKIDENT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type)get_store().add_element_user(DRAWEEBANKIDENT$6);
            }
            target.set(draweeBankIdent);
        }
    }
    
    /**
     * Unsets the "DraweeBankIdent" element
     */
    public void unsetDraweeBankIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DRAWEEBANKIDENT$6, 0);
        }
    }
    
    /**
     * Gets the "DraweeIdent" element
     */
    public java.lang.String getDraweeIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRAWEEIDENT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DraweeIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type xgetDraweeIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type)get_store().find_element_user(DRAWEEIDENT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "DraweeIdent" element
     */
    public boolean isSetDraweeIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DRAWEEIDENT$8) != 0;
        }
    }
    
    /**
     * Sets the "DraweeIdent" element
     */
    public void setDraweeIdent(java.lang.String draweeIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRAWEEIDENT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DRAWEEIDENT$8);
            }
            target.setStringValue(draweeIdent);
        }
    }
    
    /**
     * Sets (as xml) the "DraweeIdent" element
     */
    public void xsetDraweeIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type draweeIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type)get_store().find_element_user(DRAWEEIDENT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type)get_store().add_element_user(DRAWEEIDENT$8);
            }
            target.set(draweeIdent);
        }
    }
    
    /**
     * Unsets the "DraweeIdent" element
     */
    public void unsetDraweeIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DRAWEEIDENT$8, 0);
        }
    }
    
    /**
     * Gets the "ChkStatus" element
     */
    public java.lang.String getChkStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKSTATUS$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChkStatus" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.ChequeTypeOpenEnumType xgetChkStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.ChequeTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.ChequeTypeOpenEnumType)get_store().find_element_user(CHKSTATUS$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChkStatus" element
     */
    public boolean isSetChkStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHKSTATUS$10) != 0;
        }
    }
    
    /**
     * Sets the "ChkStatus" element
     */
    public void setChkStatus(java.lang.String chkStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKSTATUS$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHKSTATUS$10);
            }
            target.setStringValue(chkStatus);
        }
    }
    
    /**
     * Sets (as xml) the "ChkStatus" element
     */
    public void xsetChkStatus(com.cibeg.www.esb.common.v6_0.enums.ChequeTypeOpenEnumType chkStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.ChequeTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.ChequeTypeOpenEnumType)get_store().find_element_user(CHKSTATUS$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.ChequeTypeOpenEnumType)get_store().add_element_user(CHKSTATUS$10);
            }
            target.set(chkStatus);
        }
    }
    
    /**
     * Unsets the "ChkStatus" element
     */
    public void unsetChkStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHKSTATUS$10, 0);
        }
    }
    
    /**
     * Gets the "ChkCurCode" element
     */
    public java.lang.String getChkCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKCURCODE$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChkCurCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType xgetChkCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType)get_store().find_element_user(CHKCURCODE$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChkCurCode" element
     */
    public boolean isSetChkCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHKCURCODE$12) != 0;
        }
    }
    
    /**
     * Sets the "ChkCurCode" element
     */
    public void setChkCurCode(java.lang.String chkCurCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKCURCODE$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHKCURCODE$12);
            }
            target.setStringValue(chkCurCode);
        }
    }
    
    /**
     * Sets (as xml) the "ChkCurCode" element
     */
    public void xsetChkCurCode(com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType chkCurCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType)get_store().find_element_user(CHKCURCODE$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType)get_store().add_element_user(CHKCURCODE$12);
            }
            target.set(chkCurCode);
        }
    }
    
    /**
     * Unsets the "ChkCurCode" element
     */
    public void unsetChkCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHKCURCODE$12, 0);
        }
    }
    
    /**
     * Gets the "MaturityDt" element
     */
    public java.util.Calendar getMaturityDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATURITYDT$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "MaturityDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetMaturityDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(MATURITYDT$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "MaturityDt" element
     */
    public boolean isSetMaturityDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MATURITYDT$14) != 0;
        }
    }
    
    /**
     * Sets the "MaturityDt" element
     */
    public void setMaturityDt(java.util.Calendar maturityDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATURITYDT$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MATURITYDT$14);
            }
            target.setCalendarValue(maturityDt);
        }
    }
    
    /**
     * Sets (as xml) the "MaturityDt" element
     */
    public void xsetMaturityDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType maturityDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(MATURITYDT$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(MATURITYDT$14);
            }
            target.set(maturityDt);
        }
    }
    
    /**
     * Unsets the "MaturityDt" element
     */
    public void unsetMaturityDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MATURITYDT$14, 0);
        }
    }
    
    /**
     * Gets the "LoanableAmountOnly" element
     */
    public java.lang.String getLoanableAmountOnly()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANABLEAMOUNTONLY$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LoanableAmountOnly" element
     */
    public org.apache.xmlbeans.XmlString xgetLoanableAmountOnly()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LOANABLEAMOUNTONLY$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "LoanableAmountOnly" element
     */
    public boolean isSetLoanableAmountOnly()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANABLEAMOUNTONLY$16) != 0;
        }
    }
    
    /**
     * Sets the "LoanableAmountOnly" element
     */
    public void setLoanableAmountOnly(java.lang.String loanableAmountOnly)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANABLEAMOUNTONLY$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANABLEAMOUNTONLY$16);
            }
            target.setStringValue(loanableAmountOnly);
        }
    }
    
    /**
     * Sets (as xml) the "LoanableAmountOnly" element
     */
    public void xsetLoanableAmountOnly(org.apache.xmlbeans.XmlString loanableAmountOnly)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LOANABLEAMOUNTONLY$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LOANABLEAMOUNTONLY$16);
            }
            target.set(loanableAmountOnly);
        }
    }
    
    /**
     * Unsets the "LoanableAmountOnly" element
     */
    public void unsetLoanableAmountOnly()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANABLEAMOUNTONLY$16, 0);
        }
    }
    
    /**
     * Gets the "PaymentAmt" element
     */
    public java.math.BigDecimal getPaymentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PAYMENTAMT$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "PaymentAmt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.ND222Type xgetPaymentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND222Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND222Type)get_store().find_element_user(PAYMENTAMT$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "PaymentAmt" element
     */
    public boolean isSetPaymentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PAYMENTAMT$18) != 0;
        }
    }
    
    /**
     * Sets the "PaymentAmt" element
     */
    public void setPaymentAmt(java.math.BigDecimal paymentAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PAYMENTAMT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PAYMENTAMT$18);
            }
            target.setBigDecimalValue(paymentAmt);
        }
    }
    
    /**
     * Sets (as xml) the "PaymentAmt" element
     */
    public void xsetPaymentAmt(com.cibeg.www.esb.common.v6_0.simpletypes.ND222Type paymentAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND222Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND222Type)get_store().find_element_user(PAYMENTAMT$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND222Type)get_store().add_element_user(PAYMENTAMT$18);
            }
            target.set(paymentAmt);
        }
    }
    
    /**
     * Unsets the "PaymentAmt" element
     */
    public void unsetPaymentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PAYMENTAMT$18, 0);
        }
    }
    
    /**
     * Gets the "SelectionInd" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.SelectionIndEnumType.Enum getSelectionInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SELECTIONIND$20, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.financial.objects.v6_0.cheque.SelectionIndEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "SelectionInd" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.SelectionIndEnumType xgetSelectionInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.SelectionIndEnumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.SelectionIndEnumType)get_store().find_element_user(SELECTIONIND$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "SelectionInd" element
     */
    public boolean isSetSelectionInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SELECTIONIND$20) != 0;
        }
    }
    
    /**
     * Sets the "SelectionInd" element
     */
    public void setSelectionInd(com.cibeg.www.esb.financial.objects.v6_0.cheque.SelectionIndEnumType.Enum selectionInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SELECTIONIND$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SELECTIONIND$20);
            }
            target.setEnumValue(selectionInd);
        }
    }
    
    /**
     * Sets (as xml) the "SelectionInd" element
     */
    public void xsetSelectionInd(com.cibeg.www.esb.financial.objects.v6_0.cheque.SelectionIndEnumType selectionInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.SelectionIndEnumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.SelectionIndEnumType)get_store().find_element_user(SELECTIONIND$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.SelectionIndEnumType)get_store().add_element_user(SELECTIONIND$20);
            }
            target.set(selectionInd);
        }
    }
    
    /**
     * Unsets the "SelectionInd" element
     */
    public void unsetSelectionInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SELECTIONIND$20, 0);
        }
    }
}
