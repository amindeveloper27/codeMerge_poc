/*
 * XML Type:  CustomerCreditFacilityDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.creditrating.impl;
/**
 * An XML CustomerCreditFacilityDetailsType(@http://www.cibeg.com/esb/financial/objects/v7.0/creditrating).
 *
 * This is a complex type.
 */
public class CustomerCreditFacilityDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType
{
    private static final long serialVersionUID = 1L;
    
    public CustomerCreditFacilityDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName IDENTIFIER$0 = 
        new javax.xml.namespace.QName("", "Identifier");
    private static final javax.xml.namespace.QName LIABILITYIND$2 = 
        new javax.xml.namespace.QName("", "LiabilityInd");
    private static final javax.xml.namespace.QName LIABILITYINDVALUE$4 = 
        new javax.xml.namespace.QName("", "LiabilityIndValue");
    private static final javax.xml.namespace.QName BANKCODE$6 = 
        new javax.xml.namespace.QName("", "BankCode");
    private static final javax.xml.namespace.QName ACCOUNTSTATUS$8 = 
        new javax.xml.namespace.QName("", "AccountStatus");
    private static final javax.xml.namespace.QName ACCOUNTSTATVALUE$10 = 
        new javax.xml.namespace.QName("", "AccountStatValue");
    private static final javax.xml.namespace.QName INSTALOVERDUENUM$12 = 
        new javax.xml.namespace.QName("", "InstalOverdueNum");
    private static final javax.xml.namespace.QName LASTAMTPAID$14 = 
        new javax.xml.namespace.QName("", "LastAmtPaid");
    private static final javax.xml.namespace.QName AMENDMENTDT$16 = 
        new javax.xml.namespace.QName("", "AmendmentDt");
    private static final javax.xml.namespace.QName SETTLEMENTDT$18 = 
        new javax.xml.namespace.QName("", "SettlementDt");
    private static final javax.xml.namespace.QName INSTALMENTAMT$20 = 
        new javax.xml.namespace.QName("", "InstalmentAmt");
    private static final javax.xml.namespace.QName CREDITFACILITY$22 = 
        new javax.xml.namespace.QName("", "CreditFacility");
    private static final javax.xml.namespace.QName CREDITFACILITYVALUE$24 = 
        new javax.xml.namespace.QName("", "CreditFacilityValue");
    private static final javax.xml.namespace.QName LOANTERM$26 = 
        new javax.xml.namespace.QName("", "LoanTerm");
    private static final javax.xml.namespace.QName DAYSDUE$28 = 
        new javax.xml.namespace.QName("", "DaysDue");
    private static final javax.xml.namespace.QName APPROVALAMOUNT$30 = 
        new javax.xml.namespace.QName("", "ApprovalAmount");
    private static final javax.xml.namespace.QName REPAYMENTTYPE$32 = 
        new javax.xml.namespace.QName("", "RepaymentType");
    private static final javax.xml.namespace.QName REPAYMENTTYPEVALUE$34 = 
        new javax.xml.namespace.QName("", "RepaymentTypeValue");
    private static final javax.xml.namespace.QName CURRENCY$36 = 
        new javax.xml.namespace.QName("", "Currency");
    private static final javax.xml.namespace.QName CURRENCYVALUE$38 = 
        new javax.xml.namespace.QName("", "CurrencyValue");
    private static final javax.xml.namespace.QName FIRSTDISBURSEMENTDT$40 = 
        new javax.xml.namespace.QName("", "FirstDisbursementDt");
    private static final javax.xml.namespace.QName LATESTPAYRECEIVEDDT$42 = 
        new javax.xml.namespace.QName("", "latestPayReceivedDt");
    private static final javax.xml.namespace.QName APPROVALDT$44 = 
        new javax.xml.namespace.QName("", "ApprovalDt");
    private static final javax.xml.namespace.QName CURRENTBALANCE$46 = 
        new javax.xml.namespace.QName("", "CurrentBalance");
    private static final javax.xml.namespace.QName SPECIALCOMMENTS$48 = 
        new javax.xml.namespace.QName("", "SpecialComments");
    private static final javax.xml.namespace.QName SPECIALCOMMENTSVALUE$50 = 
        new javax.xml.namespace.QName("", "SpecialCommentsValue");
    private static final javax.xml.namespace.QName OVERDUEAMOUNT$52 = 
        new javax.xml.namespace.QName("", "OverdueAmount");
    private static final javax.xml.namespace.QName ACCCLOSEDT$54 = 
        new javax.xml.namespace.QName("", "AccCloseDt");
    private static final javax.xml.namespace.QName HIGHESTCREDIT$56 = 
        new javax.xml.namespace.QName("", "HighestCredit");
    private static final javax.xml.namespace.QName LEGALACTION$58 = 
        new javax.xml.namespace.QName("", "LegalAction");
    private static final javax.xml.namespace.QName LEGALACTIONVALUE$60 = 
        new javax.xml.namespace.QName("", "LegalActionValue");
    private static final javax.xml.namespace.QName ASSETCLASSIFICATION$62 = 
        new javax.xml.namespace.QName("", "AssetClassification");
    private static final javax.xml.namespace.QName ASSETCLASSIFICATIONVALUE$64 = 
        new javax.xml.namespace.QName("", "AssetClassificationValue");
    private static final javax.xml.namespace.QName PROTESTNOTIFICATION$66 = 
        new javax.xml.namespace.QName("", "ProtestNotification");
    private static final javax.xml.namespace.QName PROTESTNOTIFICATIONVALUE$68 = 
        new javax.xml.namespace.QName("", "ProtestNotificationValue");
    private static final javax.xml.namespace.QName PROTESTNOTIFICATIONDT$70 = 
        new javax.xml.namespace.QName("", "ProtestNotificationDt");
    private static final javax.xml.namespace.QName AMTWRITTENOFF$72 = 
        new javax.xml.namespace.QName("", "AmtWrittenOff");
    private static final javax.xml.namespace.QName AMOUNTFORGIVEN$74 = 
        new javax.xml.namespace.QName("", "AmountForgiven");
    private static final javax.xml.namespace.QName CLOSUREREASON$76 = 
        new javax.xml.namespace.QName("", "ClosureReason");
    private static final javax.xml.namespace.QName CLOSUREREASONVALUE$78 = 
        new javax.xml.namespace.QName("", "ClosureReasonValue");
    private static final javax.xml.namespace.QName REPORTEDDT$80 = 
        new javax.xml.namespace.QName("", "ReportedDt");
    private static final javax.xml.namespace.QName MAXNUMDAYSDUE$82 = 
        new javax.xml.namespace.QName("", "MaxNumDaysDue");
    private static final javax.xml.namespace.QName MAXREPORTEDDT$84 = 
        new javax.xml.namespace.QName("", "MaxReportedDt");
    private static final javax.xml.namespace.QName DISPUTE$86 = 
        new javax.xml.namespace.QName("", "Dispute");
    private static final javax.xml.namespace.QName YEARMONTH$88 = 
        new javax.xml.namespace.QName("", "YearMonth");
    private static final javax.xml.namespace.QName LONGTERMHIST$90 = 
        new javax.xml.namespace.QName("", "LongTermHist");
    
    
    /**
     * Gets the "Identifier" element
     */
    public java.lang.String getIdentifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IDENTIFIER$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Identifier" element
     */
    public org.apache.xmlbeans.XmlString xgetIdentifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(IDENTIFIER$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Identifier" element
     */
    public boolean isSetIdentifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(IDENTIFIER$0) != 0;
        }
    }
    
    /**
     * Sets the "Identifier" element
     */
    public void setIdentifier(java.lang.String identifier)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IDENTIFIER$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(IDENTIFIER$0);
            }
            target.setStringValue(identifier);
        }
    }
    
    /**
     * Sets (as xml) the "Identifier" element
     */
    public void xsetIdentifier(org.apache.xmlbeans.XmlString identifier)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(IDENTIFIER$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(IDENTIFIER$0);
            }
            target.set(identifier);
        }
    }
    
    /**
     * Unsets the "Identifier" element
     */
    public void unsetIdentifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(IDENTIFIER$0, 0);
        }
    }
    
    /**
     * Gets the "LiabilityInd" element
     */
    public java.lang.String getLiabilityInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIABILITYIND$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LiabilityInd" element
     */
    public org.apache.xmlbeans.XmlString xgetLiabilityInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LIABILITYIND$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "LiabilityInd" element
     */
    public boolean isSetLiabilityInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LIABILITYIND$2) != 0;
        }
    }
    
    /**
     * Sets the "LiabilityInd" element
     */
    public void setLiabilityInd(java.lang.String liabilityInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIABILITYIND$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LIABILITYIND$2);
            }
            target.setStringValue(liabilityInd);
        }
    }
    
    /**
     * Sets (as xml) the "LiabilityInd" element
     */
    public void xsetLiabilityInd(org.apache.xmlbeans.XmlString liabilityInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LIABILITYIND$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LIABILITYIND$2);
            }
            target.set(liabilityInd);
        }
    }
    
    /**
     * Unsets the "LiabilityInd" element
     */
    public void unsetLiabilityInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LIABILITYIND$2, 0);
        }
    }
    
    /**
     * Gets the "LiabilityIndValue" element
     */
    public java.lang.String getLiabilityIndValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIABILITYINDVALUE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LiabilityIndValue" element
     */
    public org.apache.xmlbeans.XmlString xgetLiabilityIndValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LIABILITYINDVALUE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "LiabilityIndValue" element
     */
    public boolean isSetLiabilityIndValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LIABILITYINDVALUE$4) != 0;
        }
    }
    
    /**
     * Sets the "LiabilityIndValue" element
     */
    public void setLiabilityIndValue(java.lang.String liabilityIndValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIABILITYINDVALUE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LIABILITYINDVALUE$4);
            }
            target.setStringValue(liabilityIndValue);
        }
    }
    
    /**
     * Sets (as xml) the "LiabilityIndValue" element
     */
    public void xsetLiabilityIndValue(org.apache.xmlbeans.XmlString liabilityIndValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LIABILITYINDVALUE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LIABILITYINDVALUE$4);
            }
            target.set(liabilityIndValue);
        }
    }
    
    /**
     * Unsets the "LiabilityIndValue" element
     */
    public void unsetLiabilityIndValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LIABILITYINDVALUE$4, 0);
        }
    }
    
    /**
     * Gets the "BankCode" element
     */
    public java.lang.String getBankCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKCODE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BankCode" element
     */
    public org.apache.xmlbeans.XmlString xgetBankCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BANKCODE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "BankCode" element
     */
    public boolean isSetBankCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BANKCODE$6) != 0;
        }
    }
    
    /**
     * Sets the "BankCode" element
     */
    public void setBankCode(java.lang.String bankCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKCODE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BANKCODE$6);
            }
            target.setStringValue(bankCode);
        }
    }
    
    /**
     * Sets (as xml) the "BankCode" element
     */
    public void xsetBankCode(org.apache.xmlbeans.XmlString bankCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BANKCODE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BANKCODE$6);
            }
            target.set(bankCode);
        }
    }
    
    /**
     * Unsets the "BankCode" element
     */
    public void unsetBankCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BANKCODE$6, 0);
        }
    }
    
    /**
     * Gets the "AccountStatus" element
     */
    public java.lang.String getAccountStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTSTATUS$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AccountStatus" element
     */
    public org.apache.xmlbeans.XmlString xgetAccountStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTSTATUS$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "AccountStatus" element
     */
    public boolean isSetAccountStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCOUNTSTATUS$8) != 0;
        }
    }
    
    /**
     * Sets the "AccountStatus" element
     */
    public void setAccountStatus(java.lang.String accountStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTSTATUS$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNTSTATUS$8);
            }
            target.setStringValue(accountStatus);
        }
    }
    
    /**
     * Sets (as xml) the "AccountStatus" element
     */
    public void xsetAccountStatus(org.apache.xmlbeans.XmlString accountStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTSTATUS$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCOUNTSTATUS$8);
            }
            target.set(accountStatus);
        }
    }
    
    /**
     * Unsets the "AccountStatus" element
     */
    public void unsetAccountStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCOUNTSTATUS$8, 0);
        }
    }
    
    /**
     * Gets the "AccountStatValue" element
     */
    public java.lang.String getAccountStatValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTSTATVALUE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AccountStatValue" element
     */
    public org.apache.xmlbeans.XmlString xgetAccountStatValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTSTATVALUE$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "AccountStatValue" element
     */
    public boolean isSetAccountStatValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCOUNTSTATVALUE$10) != 0;
        }
    }
    
    /**
     * Sets the "AccountStatValue" element
     */
    public void setAccountStatValue(java.lang.String accountStatValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTSTATVALUE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNTSTATVALUE$10);
            }
            target.setStringValue(accountStatValue);
        }
    }
    
    /**
     * Sets (as xml) the "AccountStatValue" element
     */
    public void xsetAccountStatValue(org.apache.xmlbeans.XmlString accountStatValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTSTATVALUE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCOUNTSTATVALUE$10);
            }
            target.set(accountStatValue);
        }
    }
    
    /**
     * Unsets the "AccountStatValue" element
     */
    public void unsetAccountStatValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCOUNTSTATVALUE$10, 0);
        }
    }
    
    /**
     * Gets the "InstalOverdueNum" element
     */
    public java.lang.String getInstalOverdueNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTALOVERDUENUM$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InstalOverdueNum" element
     */
    public org.apache.xmlbeans.XmlString xgetInstalOverdueNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INSTALOVERDUENUM$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "InstalOverdueNum" element
     */
    public boolean isSetInstalOverdueNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSTALOVERDUENUM$12) != 0;
        }
    }
    
    /**
     * Sets the "InstalOverdueNum" element
     */
    public void setInstalOverdueNum(java.lang.String instalOverdueNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTALOVERDUENUM$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTALOVERDUENUM$12);
            }
            target.setStringValue(instalOverdueNum);
        }
    }
    
    /**
     * Sets (as xml) the "InstalOverdueNum" element
     */
    public void xsetInstalOverdueNum(org.apache.xmlbeans.XmlString instalOverdueNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INSTALOVERDUENUM$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(INSTALOVERDUENUM$12);
            }
            target.set(instalOverdueNum);
        }
    }
    
    /**
     * Unsets the "InstalOverdueNum" element
     */
    public void unsetInstalOverdueNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSTALOVERDUENUM$12, 0);
        }
    }
    
    /**
     * Gets the "LastAmtPaid" element
     */
    public java.lang.String getLastAmtPaid()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTAMTPAID$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LastAmtPaid" element
     */
    public org.apache.xmlbeans.XmlString xgetLastAmtPaid()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LASTAMTPAID$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "LastAmtPaid" element
     */
    public boolean isSetLastAmtPaid()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LASTAMTPAID$14) != 0;
        }
    }
    
    /**
     * Sets the "LastAmtPaid" element
     */
    public void setLastAmtPaid(java.lang.String lastAmtPaid)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTAMTPAID$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LASTAMTPAID$14);
            }
            target.setStringValue(lastAmtPaid);
        }
    }
    
    /**
     * Sets (as xml) the "LastAmtPaid" element
     */
    public void xsetLastAmtPaid(org.apache.xmlbeans.XmlString lastAmtPaid)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LASTAMTPAID$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LASTAMTPAID$14);
            }
            target.set(lastAmtPaid);
        }
    }
    
    /**
     * Unsets the "LastAmtPaid" element
     */
    public void unsetLastAmtPaid()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LASTAMTPAID$14, 0);
        }
    }
    
    /**
     * Gets the "AmendmentDt" element
     */
    public java.lang.String getAmendmentDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMENDMENTDT$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AmendmentDt" element
     */
    public org.apache.xmlbeans.XmlString xgetAmendmentDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AMENDMENTDT$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "AmendmentDt" element
     */
    public boolean isSetAmendmentDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AMENDMENTDT$16) != 0;
        }
    }
    
    /**
     * Sets the "AmendmentDt" element
     */
    public void setAmendmentDt(java.lang.String amendmentDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMENDMENTDT$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMENDMENTDT$16);
            }
            target.setStringValue(amendmentDt);
        }
    }
    
    /**
     * Sets (as xml) the "AmendmentDt" element
     */
    public void xsetAmendmentDt(org.apache.xmlbeans.XmlString amendmentDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AMENDMENTDT$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(AMENDMENTDT$16);
            }
            target.set(amendmentDt);
        }
    }
    
    /**
     * Unsets the "AmendmentDt" element
     */
    public void unsetAmendmentDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AMENDMENTDT$16, 0);
        }
    }
    
    /**
     * Gets the "SettlementDt" element
     */
    public java.lang.String getSettlementDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTLEMENTDT$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SettlementDt" element
     */
    public org.apache.xmlbeans.XmlString xgetSettlementDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SETTLEMENTDT$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "SettlementDt" element
     */
    public boolean isSetSettlementDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SETTLEMENTDT$18) != 0;
        }
    }
    
    /**
     * Sets the "SettlementDt" element
     */
    public void setSettlementDt(java.lang.String settlementDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTLEMENTDT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SETTLEMENTDT$18);
            }
            target.setStringValue(settlementDt);
        }
    }
    
    /**
     * Sets (as xml) the "SettlementDt" element
     */
    public void xsetSettlementDt(org.apache.xmlbeans.XmlString settlementDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SETTLEMENTDT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SETTLEMENTDT$18);
            }
            target.set(settlementDt);
        }
    }
    
    /**
     * Unsets the "SettlementDt" element
     */
    public void unsetSettlementDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SETTLEMENTDT$18, 0);
        }
    }
    
    /**
     * Gets the "InstalmentAmt" element
     */
    public java.lang.String getInstalmentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTALMENTAMT$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InstalmentAmt" element
     */
    public org.apache.xmlbeans.XmlString xgetInstalmentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INSTALMENTAMT$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "InstalmentAmt" element
     */
    public boolean isSetInstalmentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSTALMENTAMT$20) != 0;
        }
    }
    
    /**
     * Sets the "InstalmentAmt" element
     */
    public void setInstalmentAmt(java.lang.String instalmentAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTALMENTAMT$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTALMENTAMT$20);
            }
            target.setStringValue(instalmentAmt);
        }
    }
    
    /**
     * Sets (as xml) the "InstalmentAmt" element
     */
    public void xsetInstalmentAmt(org.apache.xmlbeans.XmlString instalmentAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INSTALMENTAMT$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(INSTALMENTAMT$20);
            }
            target.set(instalmentAmt);
        }
    }
    
    /**
     * Unsets the "InstalmentAmt" element
     */
    public void unsetInstalmentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSTALMENTAMT$20, 0);
        }
    }
    
    /**
     * Gets the "CreditFacility" element
     */
    public java.lang.String getCreditFacility()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITFACILITY$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CreditFacility" element
     */
    public org.apache.xmlbeans.XmlString xgetCreditFacility()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CREDITFACILITY$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "CreditFacility" element
     */
    public boolean isSetCreditFacility()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITFACILITY$22) != 0;
        }
    }
    
    /**
     * Sets the "CreditFacility" element
     */
    public void setCreditFacility(java.lang.String creditFacility)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITFACILITY$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CREDITFACILITY$22);
            }
            target.setStringValue(creditFacility);
        }
    }
    
    /**
     * Sets (as xml) the "CreditFacility" element
     */
    public void xsetCreditFacility(org.apache.xmlbeans.XmlString creditFacility)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CREDITFACILITY$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CREDITFACILITY$22);
            }
            target.set(creditFacility);
        }
    }
    
    /**
     * Unsets the "CreditFacility" element
     */
    public void unsetCreditFacility()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITFACILITY$22, 0);
        }
    }
    
    /**
     * Gets the "CreditFacilityValue" element
     */
    public java.lang.String getCreditFacilityValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITFACILITYVALUE$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CreditFacilityValue" element
     */
    public org.apache.xmlbeans.XmlString xgetCreditFacilityValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CREDITFACILITYVALUE$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "CreditFacilityValue" element
     */
    public boolean isSetCreditFacilityValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITFACILITYVALUE$24) != 0;
        }
    }
    
    /**
     * Sets the "CreditFacilityValue" element
     */
    public void setCreditFacilityValue(java.lang.String creditFacilityValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITFACILITYVALUE$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CREDITFACILITYVALUE$24);
            }
            target.setStringValue(creditFacilityValue);
        }
    }
    
    /**
     * Sets (as xml) the "CreditFacilityValue" element
     */
    public void xsetCreditFacilityValue(org.apache.xmlbeans.XmlString creditFacilityValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CREDITFACILITYVALUE$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CREDITFACILITYVALUE$24);
            }
            target.set(creditFacilityValue);
        }
    }
    
    /**
     * Unsets the "CreditFacilityValue" element
     */
    public void unsetCreditFacilityValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITFACILITYVALUE$24, 0);
        }
    }
    
    /**
     * Gets the "LoanTerm" element
     */
    public java.lang.String getLoanTerm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANTERM$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LoanTerm" element
     */
    public org.apache.xmlbeans.XmlString xgetLoanTerm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LOANTERM$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "LoanTerm" element
     */
    public boolean isSetLoanTerm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANTERM$26) != 0;
        }
    }
    
    /**
     * Sets the "LoanTerm" element
     */
    public void setLoanTerm(java.lang.String loanTerm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANTERM$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANTERM$26);
            }
            target.setStringValue(loanTerm);
        }
    }
    
    /**
     * Sets (as xml) the "LoanTerm" element
     */
    public void xsetLoanTerm(org.apache.xmlbeans.XmlString loanTerm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LOANTERM$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LOANTERM$26);
            }
            target.set(loanTerm);
        }
    }
    
    /**
     * Unsets the "LoanTerm" element
     */
    public void unsetLoanTerm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANTERM$26, 0);
        }
    }
    
    /**
     * Gets the "DaysDue" element
     */
    public java.lang.String getDaysDue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DAYSDUE$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DaysDue" element
     */
    public org.apache.xmlbeans.XmlString xgetDaysDue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DAYSDUE$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "DaysDue" element
     */
    public boolean isSetDaysDue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DAYSDUE$28) != 0;
        }
    }
    
    /**
     * Sets the "DaysDue" element
     */
    public void setDaysDue(java.lang.String daysDue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DAYSDUE$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DAYSDUE$28);
            }
            target.setStringValue(daysDue);
        }
    }
    
    /**
     * Sets (as xml) the "DaysDue" element
     */
    public void xsetDaysDue(org.apache.xmlbeans.XmlString daysDue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DAYSDUE$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DAYSDUE$28);
            }
            target.set(daysDue);
        }
    }
    
    /**
     * Unsets the "DaysDue" element
     */
    public void unsetDaysDue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DAYSDUE$28, 0);
        }
    }
    
    /**
     * Gets the "ApprovalAmount" element
     */
    public java.lang.String getApprovalAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPROVALAMOUNT$30, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ApprovalAmount" element
     */
    public org.apache.xmlbeans.XmlString xgetApprovalAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(APPROVALAMOUNT$30, 0);
            return target;
        }
    }
    
    /**
     * True if has "ApprovalAmount" element
     */
    public boolean isSetApprovalAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPROVALAMOUNT$30) != 0;
        }
    }
    
    /**
     * Sets the "ApprovalAmount" element
     */
    public void setApprovalAmount(java.lang.String approvalAmount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPROVALAMOUNT$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPROVALAMOUNT$30);
            }
            target.setStringValue(approvalAmount);
        }
    }
    
    /**
     * Sets (as xml) the "ApprovalAmount" element
     */
    public void xsetApprovalAmount(org.apache.xmlbeans.XmlString approvalAmount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(APPROVALAMOUNT$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(APPROVALAMOUNT$30);
            }
            target.set(approvalAmount);
        }
    }
    
    /**
     * Unsets the "ApprovalAmount" element
     */
    public void unsetApprovalAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPROVALAMOUNT$30, 0);
        }
    }
    
    /**
     * Gets the "RepaymentType" element
     */
    public java.lang.String getRepaymentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPAYMENTTYPE$32, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RepaymentType" element
     */
    public org.apache.xmlbeans.XmlString xgetRepaymentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REPAYMENTTYPE$32, 0);
            return target;
        }
    }
    
    /**
     * True if has "RepaymentType" element
     */
    public boolean isSetRepaymentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REPAYMENTTYPE$32) != 0;
        }
    }
    
    /**
     * Sets the "RepaymentType" element
     */
    public void setRepaymentType(java.lang.String repaymentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPAYMENTTYPE$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REPAYMENTTYPE$32);
            }
            target.setStringValue(repaymentType);
        }
    }
    
    /**
     * Sets (as xml) the "RepaymentType" element
     */
    public void xsetRepaymentType(org.apache.xmlbeans.XmlString repaymentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REPAYMENTTYPE$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REPAYMENTTYPE$32);
            }
            target.set(repaymentType);
        }
    }
    
    /**
     * Unsets the "RepaymentType" element
     */
    public void unsetRepaymentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REPAYMENTTYPE$32, 0);
        }
    }
    
    /**
     * Gets the "RepaymentTypeValue" element
     */
    public java.lang.String getRepaymentTypeValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPAYMENTTYPEVALUE$34, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RepaymentTypeValue" element
     */
    public org.apache.xmlbeans.XmlString xgetRepaymentTypeValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REPAYMENTTYPEVALUE$34, 0);
            return target;
        }
    }
    
    /**
     * True if has "RepaymentTypeValue" element
     */
    public boolean isSetRepaymentTypeValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REPAYMENTTYPEVALUE$34) != 0;
        }
    }
    
    /**
     * Sets the "RepaymentTypeValue" element
     */
    public void setRepaymentTypeValue(java.lang.String repaymentTypeValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPAYMENTTYPEVALUE$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REPAYMENTTYPEVALUE$34);
            }
            target.setStringValue(repaymentTypeValue);
        }
    }
    
    /**
     * Sets (as xml) the "RepaymentTypeValue" element
     */
    public void xsetRepaymentTypeValue(org.apache.xmlbeans.XmlString repaymentTypeValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REPAYMENTTYPEVALUE$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REPAYMENTTYPEVALUE$34);
            }
            target.set(repaymentTypeValue);
        }
    }
    
    /**
     * Unsets the "RepaymentTypeValue" element
     */
    public void unsetRepaymentTypeValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REPAYMENTTYPEVALUE$34, 0);
        }
    }
    
    /**
     * Gets the "Currency" element
     */
    public java.lang.String getCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCY$36, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Currency" element
     */
    public org.apache.xmlbeans.XmlString xgetCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CURRENCY$36, 0);
            return target;
        }
    }
    
    /**
     * True if has "Currency" element
     */
    public boolean isSetCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURRENCY$36) != 0;
        }
    }
    
    /**
     * Sets the "Currency" element
     */
    public void setCurrency(java.lang.String currency)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCY$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURRENCY$36);
            }
            target.setStringValue(currency);
        }
    }
    
    /**
     * Sets (as xml) the "Currency" element
     */
    public void xsetCurrency(org.apache.xmlbeans.XmlString currency)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CURRENCY$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CURRENCY$36);
            }
            target.set(currency);
        }
    }
    
    /**
     * Unsets the "Currency" element
     */
    public void unsetCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURRENCY$36, 0);
        }
    }
    
    /**
     * Gets the "CurrencyValue" element
     */
    public java.lang.String getCurrencyValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCYVALUE$38, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CurrencyValue" element
     */
    public org.apache.xmlbeans.XmlString xgetCurrencyValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CURRENCYVALUE$38, 0);
            return target;
        }
    }
    
    /**
     * True if has "CurrencyValue" element
     */
    public boolean isSetCurrencyValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURRENCYVALUE$38) != 0;
        }
    }
    
    /**
     * Sets the "CurrencyValue" element
     */
    public void setCurrencyValue(java.lang.String currencyValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCYVALUE$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURRENCYVALUE$38);
            }
            target.setStringValue(currencyValue);
        }
    }
    
    /**
     * Sets (as xml) the "CurrencyValue" element
     */
    public void xsetCurrencyValue(org.apache.xmlbeans.XmlString currencyValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CURRENCYVALUE$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CURRENCYVALUE$38);
            }
            target.set(currencyValue);
        }
    }
    
    /**
     * Unsets the "CurrencyValue" element
     */
    public void unsetCurrencyValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURRENCYVALUE$38, 0);
        }
    }
    
    /**
     * Gets the "FirstDisbursementDt" element
     */
    public java.lang.String getFirstDisbursementDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIRSTDISBURSEMENTDT$40, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FirstDisbursementDt" element
     */
    public org.apache.xmlbeans.XmlString xgetFirstDisbursementDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FIRSTDISBURSEMENTDT$40, 0);
            return target;
        }
    }
    
    /**
     * True if has "FirstDisbursementDt" element
     */
    public boolean isSetFirstDisbursementDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FIRSTDISBURSEMENTDT$40) != 0;
        }
    }
    
    /**
     * Sets the "FirstDisbursementDt" element
     */
    public void setFirstDisbursementDt(java.lang.String firstDisbursementDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIRSTDISBURSEMENTDT$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FIRSTDISBURSEMENTDT$40);
            }
            target.setStringValue(firstDisbursementDt);
        }
    }
    
    /**
     * Sets (as xml) the "FirstDisbursementDt" element
     */
    public void xsetFirstDisbursementDt(org.apache.xmlbeans.XmlString firstDisbursementDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FIRSTDISBURSEMENTDT$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FIRSTDISBURSEMENTDT$40);
            }
            target.set(firstDisbursementDt);
        }
    }
    
    /**
     * Unsets the "FirstDisbursementDt" element
     */
    public void unsetFirstDisbursementDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FIRSTDISBURSEMENTDT$40, 0);
        }
    }
    
    /**
     * Gets the "latestPayReceivedDt" element
     */
    public java.lang.String getLatestPayReceivedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LATESTPAYRECEIVEDDT$42, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "latestPayReceivedDt" element
     */
    public org.apache.xmlbeans.XmlString xgetLatestPayReceivedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LATESTPAYRECEIVEDDT$42, 0);
            return target;
        }
    }
    
    /**
     * True if has "latestPayReceivedDt" element
     */
    public boolean isSetLatestPayReceivedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LATESTPAYRECEIVEDDT$42) != 0;
        }
    }
    
    /**
     * Sets the "latestPayReceivedDt" element
     */
    public void setLatestPayReceivedDt(java.lang.String latestPayReceivedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LATESTPAYRECEIVEDDT$42, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LATESTPAYRECEIVEDDT$42);
            }
            target.setStringValue(latestPayReceivedDt);
        }
    }
    
    /**
     * Sets (as xml) the "latestPayReceivedDt" element
     */
    public void xsetLatestPayReceivedDt(org.apache.xmlbeans.XmlString latestPayReceivedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LATESTPAYRECEIVEDDT$42, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LATESTPAYRECEIVEDDT$42);
            }
            target.set(latestPayReceivedDt);
        }
    }
    
    /**
     * Unsets the "latestPayReceivedDt" element
     */
    public void unsetLatestPayReceivedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LATESTPAYRECEIVEDDT$42, 0);
        }
    }
    
    /**
     * Gets the "ApprovalDt" element
     */
    public java.lang.String getApprovalDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPROVALDT$44, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ApprovalDt" element
     */
    public org.apache.xmlbeans.XmlString xgetApprovalDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(APPROVALDT$44, 0);
            return target;
        }
    }
    
    /**
     * True if has "ApprovalDt" element
     */
    public boolean isSetApprovalDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPROVALDT$44) != 0;
        }
    }
    
    /**
     * Sets the "ApprovalDt" element
     */
    public void setApprovalDt(java.lang.String approvalDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPROVALDT$44, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPROVALDT$44);
            }
            target.setStringValue(approvalDt);
        }
    }
    
    /**
     * Sets (as xml) the "ApprovalDt" element
     */
    public void xsetApprovalDt(org.apache.xmlbeans.XmlString approvalDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(APPROVALDT$44, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(APPROVALDT$44);
            }
            target.set(approvalDt);
        }
    }
    
    /**
     * Unsets the "ApprovalDt" element
     */
    public void unsetApprovalDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPROVALDT$44, 0);
        }
    }
    
    /**
     * Gets the "CurrentBalance" element
     */
    public java.lang.String getCurrentBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENTBALANCE$46, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CurrentBalance" element
     */
    public org.apache.xmlbeans.XmlString xgetCurrentBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CURRENTBALANCE$46, 0);
            return target;
        }
    }
    
    /**
     * True if has "CurrentBalance" element
     */
    public boolean isSetCurrentBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURRENTBALANCE$46) != 0;
        }
    }
    
    /**
     * Sets the "CurrentBalance" element
     */
    public void setCurrentBalance(java.lang.String currentBalance)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENTBALANCE$46, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURRENTBALANCE$46);
            }
            target.setStringValue(currentBalance);
        }
    }
    
    /**
     * Sets (as xml) the "CurrentBalance" element
     */
    public void xsetCurrentBalance(org.apache.xmlbeans.XmlString currentBalance)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CURRENTBALANCE$46, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CURRENTBALANCE$46);
            }
            target.set(currentBalance);
        }
    }
    
    /**
     * Unsets the "CurrentBalance" element
     */
    public void unsetCurrentBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURRENTBALANCE$46, 0);
        }
    }
    
    /**
     * Gets the "SpecialComments" element
     */
    public java.lang.String getSpecialComments()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SPECIALCOMMENTS$48, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SpecialComments" element
     */
    public org.apache.xmlbeans.XmlString xgetSpecialComments()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SPECIALCOMMENTS$48, 0);
            return target;
        }
    }
    
    /**
     * True if has "SpecialComments" element
     */
    public boolean isSetSpecialComments()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SPECIALCOMMENTS$48) != 0;
        }
    }
    
    /**
     * Sets the "SpecialComments" element
     */
    public void setSpecialComments(java.lang.String specialComments)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SPECIALCOMMENTS$48, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SPECIALCOMMENTS$48);
            }
            target.setStringValue(specialComments);
        }
    }
    
    /**
     * Sets (as xml) the "SpecialComments" element
     */
    public void xsetSpecialComments(org.apache.xmlbeans.XmlString specialComments)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SPECIALCOMMENTS$48, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SPECIALCOMMENTS$48);
            }
            target.set(specialComments);
        }
    }
    
    /**
     * Unsets the "SpecialComments" element
     */
    public void unsetSpecialComments()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SPECIALCOMMENTS$48, 0);
        }
    }
    
    /**
     * Gets the "SpecialCommentsValue" element
     */
    public java.lang.String getSpecialCommentsValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SPECIALCOMMENTSVALUE$50, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SpecialCommentsValue" element
     */
    public org.apache.xmlbeans.XmlString xgetSpecialCommentsValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SPECIALCOMMENTSVALUE$50, 0);
            return target;
        }
    }
    
    /**
     * True if has "SpecialCommentsValue" element
     */
    public boolean isSetSpecialCommentsValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SPECIALCOMMENTSVALUE$50) != 0;
        }
    }
    
    /**
     * Sets the "SpecialCommentsValue" element
     */
    public void setSpecialCommentsValue(java.lang.String specialCommentsValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SPECIALCOMMENTSVALUE$50, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SPECIALCOMMENTSVALUE$50);
            }
            target.setStringValue(specialCommentsValue);
        }
    }
    
    /**
     * Sets (as xml) the "SpecialCommentsValue" element
     */
    public void xsetSpecialCommentsValue(org.apache.xmlbeans.XmlString specialCommentsValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SPECIALCOMMENTSVALUE$50, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SPECIALCOMMENTSVALUE$50);
            }
            target.set(specialCommentsValue);
        }
    }
    
    /**
     * Unsets the "SpecialCommentsValue" element
     */
    public void unsetSpecialCommentsValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SPECIALCOMMENTSVALUE$50, 0);
        }
    }
    
    /**
     * Gets the "OverdueAmount" element
     */
    public java.lang.String getOverdueAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVERDUEAMOUNT$52, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OverdueAmount" element
     */
    public org.apache.xmlbeans.XmlString xgetOverdueAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OVERDUEAMOUNT$52, 0);
            return target;
        }
    }
    
    /**
     * True if has "OverdueAmount" element
     */
    public boolean isSetOverdueAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVERDUEAMOUNT$52) != 0;
        }
    }
    
    /**
     * Sets the "OverdueAmount" element
     */
    public void setOverdueAmount(java.lang.String overdueAmount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVERDUEAMOUNT$52, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OVERDUEAMOUNT$52);
            }
            target.setStringValue(overdueAmount);
        }
    }
    
    /**
     * Sets (as xml) the "OverdueAmount" element
     */
    public void xsetOverdueAmount(org.apache.xmlbeans.XmlString overdueAmount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OVERDUEAMOUNT$52, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OVERDUEAMOUNT$52);
            }
            target.set(overdueAmount);
        }
    }
    
    /**
     * Unsets the "OverdueAmount" element
     */
    public void unsetOverdueAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVERDUEAMOUNT$52, 0);
        }
    }
    
    /**
     * Gets the "AccCloseDt" element
     */
    public java.lang.String getAccCloseDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCCLOSEDT$54, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AccCloseDt" element
     */
    public org.apache.xmlbeans.XmlString xgetAccCloseDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCCLOSEDT$54, 0);
            return target;
        }
    }
    
    /**
     * True if has "AccCloseDt" element
     */
    public boolean isSetAccCloseDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCCLOSEDT$54) != 0;
        }
    }
    
    /**
     * Sets the "AccCloseDt" element
     */
    public void setAccCloseDt(java.lang.String accCloseDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCCLOSEDT$54, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCCLOSEDT$54);
            }
            target.setStringValue(accCloseDt);
        }
    }
    
    /**
     * Sets (as xml) the "AccCloseDt" element
     */
    public void xsetAccCloseDt(org.apache.xmlbeans.XmlString accCloseDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCCLOSEDT$54, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCCLOSEDT$54);
            }
            target.set(accCloseDt);
        }
    }
    
    /**
     * Unsets the "AccCloseDt" element
     */
    public void unsetAccCloseDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCCLOSEDT$54, 0);
        }
    }
    
    /**
     * Gets the "HighestCredit" element
     */
    public java.lang.String getHighestCredit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HIGHESTCREDIT$56, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "HighestCredit" element
     */
    public org.apache.xmlbeans.XmlString xgetHighestCredit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(HIGHESTCREDIT$56, 0);
            return target;
        }
    }
    
    /**
     * True if has "HighestCredit" element
     */
    public boolean isSetHighestCredit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HIGHESTCREDIT$56) != 0;
        }
    }
    
    /**
     * Sets the "HighestCredit" element
     */
    public void setHighestCredit(java.lang.String highestCredit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HIGHESTCREDIT$56, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HIGHESTCREDIT$56);
            }
            target.setStringValue(highestCredit);
        }
    }
    
    /**
     * Sets (as xml) the "HighestCredit" element
     */
    public void xsetHighestCredit(org.apache.xmlbeans.XmlString highestCredit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(HIGHESTCREDIT$56, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(HIGHESTCREDIT$56);
            }
            target.set(highestCredit);
        }
    }
    
    /**
     * Unsets the "HighestCredit" element
     */
    public void unsetHighestCredit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HIGHESTCREDIT$56, 0);
        }
    }
    
    /**
     * Gets the "LegalAction" element
     */
    public java.lang.String getLegalAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALACTION$58, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalAction" element
     */
    public org.apache.xmlbeans.XmlString xgetLegalAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LEGALACTION$58, 0);
            return target;
        }
    }
    
    /**
     * True if has "LegalAction" element
     */
    public boolean isSetLegalAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALACTION$58) != 0;
        }
    }
    
    /**
     * Sets the "LegalAction" element
     */
    public void setLegalAction(java.lang.String legalAction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALACTION$58, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALACTION$58);
            }
            target.setStringValue(legalAction);
        }
    }
    
    /**
     * Sets (as xml) the "LegalAction" element
     */
    public void xsetLegalAction(org.apache.xmlbeans.XmlString legalAction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LEGALACTION$58, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LEGALACTION$58);
            }
            target.set(legalAction);
        }
    }
    
    /**
     * Unsets the "LegalAction" element
     */
    public void unsetLegalAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALACTION$58, 0);
        }
    }
    
    /**
     * Gets the "LegalActionValue" element
     */
    public java.lang.String getLegalActionValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALACTIONVALUE$60, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalActionValue" element
     */
    public org.apache.xmlbeans.XmlString xgetLegalActionValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LEGALACTIONVALUE$60, 0);
            return target;
        }
    }
    
    /**
     * True if has "LegalActionValue" element
     */
    public boolean isSetLegalActionValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALACTIONVALUE$60) != 0;
        }
    }
    
    /**
     * Sets the "LegalActionValue" element
     */
    public void setLegalActionValue(java.lang.String legalActionValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALACTIONVALUE$60, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALACTIONVALUE$60);
            }
            target.setStringValue(legalActionValue);
        }
    }
    
    /**
     * Sets (as xml) the "LegalActionValue" element
     */
    public void xsetLegalActionValue(org.apache.xmlbeans.XmlString legalActionValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LEGALACTIONVALUE$60, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LEGALACTIONVALUE$60);
            }
            target.set(legalActionValue);
        }
    }
    
    /**
     * Unsets the "LegalActionValue" element
     */
    public void unsetLegalActionValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALACTIONVALUE$60, 0);
        }
    }
    
    /**
     * Gets the "AssetClassification" element
     */
    public java.lang.String getAssetClassification()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ASSETCLASSIFICATION$62, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AssetClassification" element
     */
    public org.apache.xmlbeans.XmlString xgetAssetClassification()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ASSETCLASSIFICATION$62, 0);
            return target;
        }
    }
    
    /**
     * True if has "AssetClassification" element
     */
    public boolean isSetAssetClassification()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ASSETCLASSIFICATION$62) != 0;
        }
    }
    
    /**
     * Sets the "AssetClassification" element
     */
    public void setAssetClassification(java.lang.String assetClassification)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ASSETCLASSIFICATION$62, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ASSETCLASSIFICATION$62);
            }
            target.setStringValue(assetClassification);
        }
    }
    
    /**
     * Sets (as xml) the "AssetClassification" element
     */
    public void xsetAssetClassification(org.apache.xmlbeans.XmlString assetClassification)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ASSETCLASSIFICATION$62, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ASSETCLASSIFICATION$62);
            }
            target.set(assetClassification);
        }
    }
    
    /**
     * Unsets the "AssetClassification" element
     */
    public void unsetAssetClassification()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ASSETCLASSIFICATION$62, 0);
        }
    }
    
    /**
     * Gets the "AssetClassificationValue" element
     */
    public java.lang.String getAssetClassificationValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ASSETCLASSIFICATIONVALUE$64, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AssetClassificationValue" element
     */
    public org.apache.xmlbeans.XmlString xgetAssetClassificationValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ASSETCLASSIFICATIONVALUE$64, 0);
            return target;
        }
    }
    
    /**
     * True if has "AssetClassificationValue" element
     */
    public boolean isSetAssetClassificationValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ASSETCLASSIFICATIONVALUE$64) != 0;
        }
    }
    
    /**
     * Sets the "AssetClassificationValue" element
     */
    public void setAssetClassificationValue(java.lang.String assetClassificationValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ASSETCLASSIFICATIONVALUE$64, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ASSETCLASSIFICATIONVALUE$64);
            }
            target.setStringValue(assetClassificationValue);
        }
    }
    
    /**
     * Sets (as xml) the "AssetClassificationValue" element
     */
    public void xsetAssetClassificationValue(org.apache.xmlbeans.XmlString assetClassificationValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ASSETCLASSIFICATIONVALUE$64, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ASSETCLASSIFICATIONVALUE$64);
            }
            target.set(assetClassificationValue);
        }
    }
    
    /**
     * Unsets the "AssetClassificationValue" element
     */
    public void unsetAssetClassificationValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ASSETCLASSIFICATIONVALUE$64, 0);
        }
    }
    
    /**
     * Gets the "ProtestNotification" element
     */
    public java.lang.String getProtestNotification()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROTESTNOTIFICATION$66, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProtestNotification" element
     */
    public org.apache.xmlbeans.XmlString xgetProtestNotification()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROTESTNOTIFICATION$66, 0);
            return target;
        }
    }
    
    /**
     * True if has "ProtestNotification" element
     */
    public boolean isSetProtestNotification()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PROTESTNOTIFICATION$66) != 0;
        }
    }
    
    /**
     * Sets the "ProtestNotification" element
     */
    public void setProtestNotification(java.lang.String protestNotification)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROTESTNOTIFICATION$66, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROTESTNOTIFICATION$66);
            }
            target.setStringValue(protestNotification);
        }
    }
    
    /**
     * Sets (as xml) the "ProtestNotification" element
     */
    public void xsetProtestNotification(org.apache.xmlbeans.XmlString protestNotification)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROTESTNOTIFICATION$66, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PROTESTNOTIFICATION$66);
            }
            target.set(protestNotification);
        }
    }
    
    /**
     * Unsets the "ProtestNotification" element
     */
    public void unsetProtestNotification()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PROTESTNOTIFICATION$66, 0);
        }
    }
    
    /**
     * Gets the "ProtestNotificationValue" element
     */
    public java.lang.String getProtestNotificationValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROTESTNOTIFICATIONVALUE$68, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProtestNotificationValue" element
     */
    public org.apache.xmlbeans.XmlString xgetProtestNotificationValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROTESTNOTIFICATIONVALUE$68, 0);
            return target;
        }
    }
    
    /**
     * True if has "ProtestNotificationValue" element
     */
    public boolean isSetProtestNotificationValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PROTESTNOTIFICATIONVALUE$68) != 0;
        }
    }
    
    /**
     * Sets the "ProtestNotificationValue" element
     */
    public void setProtestNotificationValue(java.lang.String protestNotificationValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROTESTNOTIFICATIONVALUE$68, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROTESTNOTIFICATIONVALUE$68);
            }
            target.setStringValue(protestNotificationValue);
        }
    }
    
    /**
     * Sets (as xml) the "ProtestNotificationValue" element
     */
    public void xsetProtestNotificationValue(org.apache.xmlbeans.XmlString protestNotificationValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROTESTNOTIFICATIONVALUE$68, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PROTESTNOTIFICATIONVALUE$68);
            }
            target.set(protestNotificationValue);
        }
    }
    
    /**
     * Unsets the "ProtestNotificationValue" element
     */
    public void unsetProtestNotificationValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PROTESTNOTIFICATIONVALUE$68, 0);
        }
    }
    
    /**
     * Gets the "ProtestNotificationDt" element
     */
    public java.lang.String getProtestNotificationDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROTESTNOTIFICATIONDT$70, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProtestNotificationDt" element
     */
    public org.apache.xmlbeans.XmlString xgetProtestNotificationDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROTESTNOTIFICATIONDT$70, 0);
            return target;
        }
    }
    
    /**
     * True if has "ProtestNotificationDt" element
     */
    public boolean isSetProtestNotificationDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PROTESTNOTIFICATIONDT$70) != 0;
        }
    }
    
    /**
     * Sets the "ProtestNotificationDt" element
     */
    public void setProtestNotificationDt(java.lang.String protestNotificationDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROTESTNOTIFICATIONDT$70, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROTESTNOTIFICATIONDT$70);
            }
            target.setStringValue(protestNotificationDt);
        }
    }
    
    /**
     * Sets (as xml) the "ProtestNotificationDt" element
     */
    public void xsetProtestNotificationDt(org.apache.xmlbeans.XmlString protestNotificationDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROTESTNOTIFICATIONDT$70, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PROTESTNOTIFICATIONDT$70);
            }
            target.set(protestNotificationDt);
        }
    }
    
    /**
     * Unsets the "ProtestNotificationDt" element
     */
    public void unsetProtestNotificationDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PROTESTNOTIFICATIONDT$70, 0);
        }
    }
    
    /**
     * Gets the "AmtWrittenOff" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.AmtWrittenOffType getAmtWrittenOff()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.AmtWrittenOffType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.AmtWrittenOffType)get_store().find_element_user(AMTWRITTENOFF$72, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AmtWrittenOff" element
     */
    public boolean isSetAmtWrittenOff()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AMTWRITTENOFF$72) != 0;
        }
    }
    
    /**
     * Sets the "AmtWrittenOff" element
     */
    public void setAmtWrittenOff(com.cibeg.www.esb.financial.objects.v7_0.creditrating.AmtWrittenOffType amtWrittenOff)
    {
        generatedSetterHelperImpl(amtWrittenOff, AMTWRITTENOFF$72, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AmtWrittenOff" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.AmtWrittenOffType addNewAmtWrittenOff()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.AmtWrittenOffType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.AmtWrittenOffType)get_store().add_element_user(AMTWRITTENOFF$72);
            return target;
        }
    }
    
    /**
     * Unsets the "AmtWrittenOff" element
     */
    public void unsetAmtWrittenOff()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AMTWRITTENOFF$72, 0);
        }
    }
    
    /**
     * Gets the "AmountForgiven" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.AmtForgivenType getAmountForgiven()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.AmtForgivenType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.AmtForgivenType)get_store().find_element_user(AMOUNTFORGIVEN$74, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AmountForgiven" element
     */
    public boolean isSetAmountForgiven()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AMOUNTFORGIVEN$74) != 0;
        }
    }
    
    /**
     * Sets the "AmountForgiven" element
     */
    public void setAmountForgiven(com.cibeg.www.esb.financial.objects.v7_0.creditrating.AmtForgivenType amountForgiven)
    {
        generatedSetterHelperImpl(amountForgiven, AMOUNTFORGIVEN$74, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AmountForgiven" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.AmtForgivenType addNewAmountForgiven()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.AmtForgivenType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.AmtForgivenType)get_store().add_element_user(AMOUNTFORGIVEN$74);
            return target;
        }
    }
    
    /**
     * Unsets the "AmountForgiven" element
     */
    public void unsetAmountForgiven()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AMOUNTFORGIVEN$74, 0);
        }
    }
    
    /**
     * Gets the "ClosureReason" element
     */
    public java.lang.String getClosureReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSUREREASON$76, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ClosureReason" element
     */
    public org.apache.xmlbeans.XmlString xgetClosureReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CLOSUREREASON$76, 0);
            return target;
        }
    }
    
    /**
     * True if has "ClosureReason" element
     */
    public boolean isSetClosureReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLOSUREREASON$76) != 0;
        }
    }
    
    /**
     * Sets the "ClosureReason" element
     */
    public void setClosureReason(java.lang.String closureReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSUREREASON$76, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLOSUREREASON$76);
            }
            target.setStringValue(closureReason);
        }
    }
    
    /**
     * Sets (as xml) the "ClosureReason" element
     */
    public void xsetClosureReason(org.apache.xmlbeans.XmlString closureReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CLOSUREREASON$76, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CLOSUREREASON$76);
            }
            target.set(closureReason);
        }
    }
    
    /**
     * Unsets the "ClosureReason" element
     */
    public void unsetClosureReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLOSUREREASON$76, 0);
        }
    }
    
    /**
     * Gets the "ClosureReasonValue" element
     */
    public java.lang.String getClosureReasonValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSUREREASONVALUE$78, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ClosureReasonValue" element
     */
    public org.apache.xmlbeans.XmlString xgetClosureReasonValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CLOSUREREASONVALUE$78, 0);
            return target;
        }
    }
    
    /**
     * True if has "ClosureReasonValue" element
     */
    public boolean isSetClosureReasonValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLOSUREREASONVALUE$78) != 0;
        }
    }
    
    /**
     * Sets the "ClosureReasonValue" element
     */
    public void setClosureReasonValue(java.lang.String closureReasonValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSUREREASONVALUE$78, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLOSUREREASONVALUE$78);
            }
            target.setStringValue(closureReasonValue);
        }
    }
    
    /**
     * Sets (as xml) the "ClosureReasonValue" element
     */
    public void xsetClosureReasonValue(org.apache.xmlbeans.XmlString closureReasonValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CLOSUREREASONVALUE$78, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CLOSUREREASONVALUE$78);
            }
            target.set(closureReasonValue);
        }
    }
    
    /**
     * Unsets the "ClosureReasonValue" element
     */
    public void unsetClosureReasonValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLOSUREREASONVALUE$78, 0);
        }
    }
    
    /**
     * Gets the "ReportedDt" element
     */
    public java.lang.String getReportedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPORTEDDT$80, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReportedDt" element
     */
    public org.apache.xmlbeans.XmlString xgetReportedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REPORTEDDT$80, 0);
            return target;
        }
    }
    
    /**
     * True if has "ReportedDt" element
     */
    public boolean isSetReportedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REPORTEDDT$80) != 0;
        }
    }
    
    /**
     * Sets the "ReportedDt" element
     */
    public void setReportedDt(java.lang.String reportedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPORTEDDT$80, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REPORTEDDT$80);
            }
            target.setStringValue(reportedDt);
        }
    }
    
    /**
     * Sets (as xml) the "ReportedDt" element
     */
    public void xsetReportedDt(org.apache.xmlbeans.XmlString reportedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REPORTEDDT$80, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REPORTEDDT$80);
            }
            target.set(reportedDt);
        }
    }
    
    /**
     * Unsets the "ReportedDt" element
     */
    public void unsetReportedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REPORTEDDT$80, 0);
        }
    }
    
    /**
     * Gets the "MaxNumDaysDue" element
     */
    public java.lang.String getMaxNumDaysDue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAXNUMDAYSDUE$82, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MaxNumDaysDue" element
     */
    public org.apache.xmlbeans.XmlString xgetMaxNumDaysDue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MAXNUMDAYSDUE$82, 0);
            return target;
        }
    }
    
    /**
     * True if has "MaxNumDaysDue" element
     */
    public boolean isSetMaxNumDaysDue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MAXNUMDAYSDUE$82) != 0;
        }
    }
    
    /**
     * Sets the "MaxNumDaysDue" element
     */
    public void setMaxNumDaysDue(java.lang.String maxNumDaysDue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAXNUMDAYSDUE$82, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MAXNUMDAYSDUE$82);
            }
            target.setStringValue(maxNumDaysDue);
        }
    }
    
    /**
     * Sets (as xml) the "MaxNumDaysDue" element
     */
    public void xsetMaxNumDaysDue(org.apache.xmlbeans.XmlString maxNumDaysDue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MAXNUMDAYSDUE$82, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MAXNUMDAYSDUE$82);
            }
            target.set(maxNumDaysDue);
        }
    }
    
    /**
     * Unsets the "MaxNumDaysDue" element
     */
    public void unsetMaxNumDaysDue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MAXNUMDAYSDUE$82, 0);
        }
    }
    
    /**
     * Gets the "MaxReportedDt" element
     */
    public java.lang.String getMaxReportedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAXREPORTEDDT$84, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MaxReportedDt" element
     */
    public org.apache.xmlbeans.XmlString xgetMaxReportedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MAXREPORTEDDT$84, 0);
            return target;
        }
    }
    
    /**
     * True if has "MaxReportedDt" element
     */
    public boolean isSetMaxReportedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MAXREPORTEDDT$84) != 0;
        }
    }
    
    /**
     * Sets the "MaxReportedDt" element
     */
    public void setMaxReportedDt(java.lang.String maxReportedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAXREPORTEDDT$84, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MAXREPORTEDDT$84);
            }
            target.setStringValue(maxReportedDt);
        }
    }
    
    /**
     * Sets (as xml) the "MaxReportedDt" element
     */
    public void xsetMaxReportedDt(org.apache.xmlbeans.XmlString maxReportedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MAXREPORTEDDT$84, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MAXREPORTEDDT$84);
            }
            target.set(maxReportedDt);
        }
    }
    
    /**
     * Unsets the "MaxReportedDt" element
     */
    public void unsetMaxReportedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MAXREPORTEDDT$84, 0);
        }
    }
    
    /**
     * Gets the "Dispute" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.DisputeType getDispute()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.DisputeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.DisputeType)get_store().find_element_user(DISPUTE$86, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Dispute" element
     */
    public boolean isSetDispute()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DISPUTE$86) != 0;
        }
    }
    
    /**
     * Sets the "Dispute" element
     */
    public void setDispute(com.cibeg.www.esb.financial.objects.v7_0.creditrating.DisputeType dispute)
    {
        generatedSetterHelperImpl(dispute, DISPUTE$86, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Dispute" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.DisputeType addNewDispute()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.DisputeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.DisputeType)get_store().add_element_user(DISPUTE$86);
            return target;
        }
    }
    
    /**
     * Unsets the "Dispute" element
     */
    public void unsetDispute()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DISPUTE$86, 0);
        }
    }
    
    /**
     * Gets the "YearMonth" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.YearMonthType getYearMonth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.YearMonthType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.YearMonthType)get_store().find_element_user(YEARMONTH$88, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "YearMonth" element
     */
    public boolean isSetYearMonth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(YEARMONTH$88) != 0;
        }
    }
    
    /**
     * Sets the "YearMonth" element
     */
    public void setYearMonth(com.cibeg.www.esb.financial.objects.v7_0.creditrating.YearMonthType yearMonth)
    {
        generatedSetterHelperImpl(yearMonth, YEARMONTH$88, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "YearMonth" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.YearMonthType addNewYearMonth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.YearMonthType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.YearMonthType)get_store().add_element_user(YEARMONTH$88);
            return target;
        }
    }
    
    /**
     * Unsets the "YearMonth" element
     */
    public void unsetYearMonth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(YEARMONTH$88, 0);
        }
    }
    
    /**
     * Gets the "LongTermHist" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.LongTermHistType getLongTermHist()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.LongTermHistType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.LongTermHistType)get_store().find_element_user(LONGTERMHIST$90, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LongTermHist" element
     */
    public boolean isSetLongTermHist()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LONGTERMHIST$90) != 0;
        }
    }
    
    /**
     * Sets the "LongTermHist" element
     */
    public void setLongTermHist(com.cibeg.www.esb.financial.objects.v7_0.creditrating.LongTermHistType longTermHist)
    {
        generatedSetterHelperImpl(longTermHist, LONGTERMHIST$90, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LongTermHist" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.LongTermHistType addNewLongTermHist()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.LongTermHistType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.LongTermHistType)get_store().add_element_user(LONGTERMHIST$90);
            return target;
        }
    }
    
    /**
     * Unsets the "LongTermHist" element
     */
    public void unsetLongTermHist()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LONGTERMHIST$90, 0);
        }
    }
}
