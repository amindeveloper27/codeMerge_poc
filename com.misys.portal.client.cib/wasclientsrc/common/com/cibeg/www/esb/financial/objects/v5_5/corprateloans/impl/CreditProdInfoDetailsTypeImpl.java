/*
 * XML Type:  CreditProdInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/corprateloans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.corprateloans.impl;
/**
 * An XML CreditProdInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v5.5/corprateloans).
 *
 * This is a complex type.
 */
public class CreditProdInfoDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType
{
    private static final long serialVersionUID = 1L;
    
    public CreditProdInfoDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYIDENT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/commontypes", "PartyIdent");
    private static final javax.xml.namespace.QName LOANPRODUCTTYPE$2 = 
        new javax.xml.namespace.QName("", "LoanProductType");
    private static final javax.xml.namespace.QName LOANPRODUCTTYPEDESC$4 = 
        new javax.xml.namespace.QName("", "LoanProductTypeDesc");
    private static final javax.xml.namespace.QName STATUS$6 = 
        new javax.xml.namespace.QName("", "Status");
    private static final javax.xml.namespace.QName OVERDUESTATUS$8 = 
        new javax.xml.namespace.QName("", "OverDueStatus");
    private static final javax.xml.namespace.QName DRAWDNACCT$10 = 
        new javax.xml.namespace.QName("", "DrawDnAcct");
    private static final javax.xml.namespace.QName MATURITYDT$12 = 
        new javax.xml.namespace.QName("", "MaturityDt");
    private static final javax.xml.namespace.QName ORIGINATIONDT$14 = 
        new javax.xml.namespace.QName("", "OriginationDt");
    private static final javax.xml.namespace.QName AGREEMENTDT$16 = 
        new javax.xml.namespace.QName("", "AgreementDt");
    private static final javax.xml.namespace.QName FREQ$18 = 
        new javax.xml.namespace.QName("", "Freq");
    private static final javax.xml.namespace.QName ANNUITYPMTMETHOD$20 = 
        new javax.xml.namespace.QName("", "AnnuityPmtMethod");
    private static final javax.xml.namespace.QName TOTALPMTCOUNT$22 = 
        new javax.xml.namespace.QName("", "TotalPmtCount");
    private static final javax.xml.namespace.QName PURPOSEDESC$24 = 
        new javax.xml.namespace.QName("", "PurposeDesc");
    private static final javax.xml.namespace.QName COLLATERALDESC$26 = 
        new javax.xml.namespace.QName("", "CollateralDesc");
    private static final javax.xml.namespace.QName REGPMT$28 = 
        new javax.xml.namespace.QName("", "RegPmt");
    private static final javax.xml.namespace.QName SCHEDULED$30 = 
        new javax.xml.namespace.QName("", "Scheduled");
    private static final javax.xml.namespace.QName DUEDT$32 = 
        new javax.xml.namespace.QName("", "DueDt");
    private static final javax.xml.namespace.QName DRAWDNDUEDT$34 = 
        new javax.xml.namespace.QName("", "DrawDnDueDt");
    private static final javax.xml.namespace.QName NEXTPMT$36 = 
        new javax.xml.namespace.QName("", "NextPmt");
    private static final javax.xml.namespace.QName PASTDUEAMT$38 = 
        new javax.xml.namespace.QName("", "PastDueAmt");
    private static final javax.xml.namespace.QName OVERDUEAMT$40 = 
        new javax.xml.namespace.QName("", "OverDueAmt");
    private static final javax.xml.namespace.QName CREDITPRODBAL$42 = 
        new javax.xml.namespace.QName("", "CreditProdBal");
    private static final javax.xml.namespace.QName PREPAYPENALTY$44 = 
        new javax.xml.namespace.QName("", "PrepayPenalty");
    private static final javax.xml.namespace.QName LOCLOANDATA$46 = 
        new javax.xml.namespace.QName("", "LOCLoanData");
    private static final javax.xml.namespace.QName BASEDTKEY$48 = 
        new javax.xml.namespace.QName("", "BaseDtKey");
    private static final javax.xml.namespace.QName SCHEDGENMETHOD$50 = 
        new javax.xml.namespace.QName("", "SchedGenMethod");
    private static final javax.xml.namespace.QName WRITEOFFREASON$52 = 
        new javax.xml.namespace.QName("", "WriteOffReason");
    private static final javax.xml.namespace.QName WRITEOFFRESPPARTY$54 = 
        new javax.xml.namespace.QName("", "WriteOffRespParty");
    private static final javax.xml.namespace.QName APPREFNUM$56 = 
        new javax.xml.namespace.QName("", "AppRefNum");
    private static final javax.xml.namespace.QName APPORIGDT$58 = 
        new javax.xml.namespace.QName("", "AppOrigDt");
    private static final javax.xml.namespace.QName CATEGORY$60 = 
        new javax.xml.namespace.QName("", "Category");
    private static final javax.xml.namespace.QName CREDITASSESSIDENT$62 = 
        new javax.xml.namespace.QName("", "CreditAssessIdent");
    private static final javax.xml.namespace.QName CURRCODE$64 = 
        new javax.xml.namespace.QName("", "CurrCode");
    private static final javax.xml.namespace.QName LOANTYPE$66 = 
        new javax.xml.namespace.QName("", "LoanType");
    private static final javax.xml.namespace.QName LOANSUBTYPE$68 = 
        new javax.xml.namespace.QName("", "LoanSubType");
    private static final javax.xml.namespace.QName LOANSPREAD$70 = 
        new javax.xml.namespace.QName("", "LoanSpread");
    private static final javax.xml.namespace.QName PRINCIPALAMT$72 = 
        new javax.xml.namespace.QName("", "PrincipalAmt");
    private static final javax.xml.namespace.QName AMENDEDPRINCIPALAMTINFO$74 = 
        new javax.xml.namespace.QName("", "AmendedPrincipalAmtInfo");
    private static final javax.xml.namespace.QName BUSINESSDAYS$76 = 
        new javax.xml.namespace.QName("", "BusinessDays");
    private static final javax.xml.namespace.QName TERM$78 = 
        new javax.xml.namespace.QName("", "Term");
    private static final javax.xml.namespace.QName GRACEMONTHS$80 = 
        new javax.xml.namespace.QName("", "GraceMonths");
    private static final javax.xml.namespace.QName AUTOSCHEDIND$82 = 
        new javax.xml.namespace.QName("", "AutoSchedInd");
    private static final javax.xml.namespace.QName DEFINESCHEDIND$84 = 
        new javax.xml.namespace.QName("", "DefineSchedInd");
    private static final javax.xml.namespace.QName INSURANCEIND$86 = 
        new javax.xml.namespace.QName("", "InsuranceInd");
    private static final javax.xml.namespace.QName CAPITALIZEDINTIND$88 = 
        new javax.xml.namespace.QName("", "CapitalizedIntInd");
    private static final javax.xml.namespace.QName CAPITALIZEDINTREPAYIND$90 = 
        new javax.xml.namespace.QName("", "CapitalizedIntRepayInd");
    private static final javax.xml.namespace.QName SECUREDIND$92 = 
        new javax.xml.namespace.QName("", "SecuredInd");
    private static final javax.xml.namespace.QName SENDPAYMENTSIND$94 = 
        new javax.xml.namespace.QName("", "SendPaymentsInd");
    private static final javax.xml.namespace.QName ISSUEADVICEIND$96 = 
        new javax.xml.namespace.QName("", "IssueAdviceInd");
    private static final javax.xml.namespace.QName RETURNINTIND$98 = 
        new javax.xml.namespace.QName("", "ReturnIntInd");
    private static final javax.xml.namespace.QName OLDLOANREFLIST$100 = 
        new javax.xml.namespace.QName("", "OldLoanRefList");
    private static final javax.xml.namespace.QName OLDLOANIDENT$102 = 
        new javax.xml.namespace.QName("", "OldLoanIdent");
    private static final javax.xml.namespace.QName CROSSREFLIST$104 = 
        new javax.xml.namespace.QName("", "CrossRefList");
    private static final javax.xml.namespace.QName EMPLOYERCODE$106 = 
        new javax.xml.namespace.QName("", "EmployerCode");
    private static final javax.xml.namespace.QName BANKREMARKS$108 = 
        new javax.xml.namespace.QName("", "BankRemarks");
    private static final javax.xml.namespace.QName PARTYREMARKS$110 = 
        new javax.xml.namespace.QName("", "PartyRemarks");
    private static final javax.xml.namespace.QName PARTYREFNUM$112 = 
        new javax.xml.namespace.QName("", "PartyRefNum");
    private static final javax.xml.namespace.QName RELATIONSHIPMGR$114 = 
        new javax.xml.namespace.QName("", "RelationshipMgr");
    private static final javax.xml.namespace.QName SALESOFFICERIDENT$116 = 
        new javax.xml.namespace.QName("", "SalesOfficerIdent");
    private static final javax.xml.namespace.QName FACILITYIDENT$118 = 
        new javax.xml.namespace.QName("", "FacilityIdent");
    private static final javax.xml.namespace.QName COUNTRYRISKCODE$120 = 
        new javax.xml.namespace.QName("", "CountryRiskCode");
    private static final javax.xml.namespace.QName LEGALACTIONIND$122 = 
        new javax.xml.namespace.QName("", "LegalActionInd");
    private static final javax.xml.namespace.QName LEGALISSUEIND$124 = 
        new javax.xml.namespace.QName("", "LegalIssueInd");
    private static final javax.xml.namespace.QName ORGFACILITYIDENT$126 = 
        new javax.xml.namespace.QName("", "OrgFacilityIdent");
    private static final javax.xml.namespace.QName GUARPARTYIDENT$128 = 
        new javax.xml.namespace.QName("", "GuarPartyIdent");
    private static final javax.xml.namespace.QName ROUNDINGRULEIDENT$130 = 
        new javax.xml.namespace.QName("", "RoundingRuleIdent");
    private static final javax.xml.namespace.QName BENEFICIARYBANKDATA$132 = 
        new javax.xml.namespace.QName("", "BeneficiaryBankData");
    private static final javax.xml.namespace.QName BANKTOBANKINFO$134 = 
        new javax.xml.namespace.QName("", "BankToBankInfo");
    private static final javax.xml.namespace.QName PRINCLIQACCT$136 = 
        new javax.xml.namespace.QName("", "PrincLiqAcct");
    private static final javax.xml.namespace.QName INTERESTLIQACCT$138 = 
        new javax.xml.namespace.QName("", "InterestLiqAcct");
    private static final javax.xml.namespace.QName CHARGELIQACCT$140 = 
        new javax.xml.namespace.QName("", "ChargeLiqAcct");
    private static final javax.xml.namespace.QName COMMLIQACCT$142 = 
        new javax.xml.namespace.QName("", "CommLiqAcct");
    private static final javax.xml.namespace.QName FEEACCT$144 = 
        new javax.xml.namespace.QName("", "FeeAcct");
    private static final javax.xml.namespace.QName LIQMODE$146 = 
        new javax.xml.namespace.QName("", "LiqMode");
    private static final javax.xml.namespace.QName INTEREST$148 = 
        new javax.xml.namespace.QName("", "Interest");
    private static final javax.xml.namespace.QName CHARGE$150 = 
        new javax.xml.namespace.QName("", "Charge");
    private static final javax.xml.namespace.QName COMMISSION$152 = 
        new javax.xml.namespace.QName("", "Commission");
    private static final javax.xml.namespace.QName CREDITPRODSCHEDULEINFODETAILS$154 = 
        new javax.xml.namespace.QName("", "CreditProdScheduleInfoDetails");
    private static final javax.xml.namespace.QName ATHSTATUS$156 = 
        new javax.xml.namespace.QName("", "AthStatus");
    private static final javax.xml.namespace.QName PIRATEIND$158 = 
        new javax.xml.namespace.QName("", "PiRateInd");
    private static final javax.xml.namespace.QName BRANCHID$160 = 
        new javax.xml.namespace.QName("", "BranchId");
    private static final javax.xml.namespace.QName BUYERCODE$162 = 
        new javax.xml.namespace.QName("", "BuyerCode");
    private static final javax.xml.namespace.QName SUPPORTAMT$164 = 
        new javax.xml.namespace.QName("", "SupportAmt");
    private static final javax.xml.namespace.QName SUPPORTTENOR$166 = 
        new javax.xml.namespace.QName("", "SupportTenor");
    private static final javax.xml.namespace.QName INTERESTOFFACCT$168 = 
        new javax.xml.namespace.QName("", "InterestOffAcct");
    private static final javax.xml.namespace.QName PRINCIPLEOFFACCT$170 = 
        new javax.xml.namespace.QName("", "PrincipleOffAcct");
    private static final javax.xml.namespace.QName CHANNELINFO$172 = 
        new javax.xml.namespace.QName("", "ChannelInfo");
    
    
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$0, 0);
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
            return get_store().count_elements(PARTYIDENT$0) != 0;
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
    public void xsetPartyIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(PARTYIDENT$0);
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
            get_store().remove_element(PARTYIDENT$0, 0);
        }
    }
    
    /**
     * Gets the "LoanProductType" element
     */
    public java.lang.String getLoanProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANPRODUCTTYPE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LoanProductType" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.LoanProductTypeOpenEnum xgetLoanProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.LoanProductTypeOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.LoanProductTypeOpenEnum)get_store().find_element_user(LOANPRODUCTTYPE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "LoanProductType" element
     */
    public boolean isSetLoanProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANPRODUCTTYPE$2) != 0;
        }
    }
    
    /**
     * Sets the "LoanProductType" element
     */
    public void setLoanProductType(java.lang.String loanProductType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANPRODUCTTYPE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANPRODUCTTYPE$2);
            }
            target.setStringValue(loanProductType);
        }
    }
    
    /**
     * Sets (as xml) the "LoanProductType" element
     */
    public void xsetLoanProductType(com.cibeg.www.esb.common.v5_5.enums.LoanProductTypeOpenEnum loanProductType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.LoanProductTypeOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.LoanProductTypeOpenEnum)get_store().find_element_user(LOANPRODUCTTYPE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.LoanProductTypeOpenEnum)get_store().add_element_user(LOANPRODUCTTYPE$2);
            }
            target.set(loanProductType);
        }
    }
    
    /**
     * Unsets the "LoanProductType" element
     */
    public void unsetLoanProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANPRODUCTTYPE$2, 0);
        }
    }
    
    /**
     * Gets the "LoanProductTypeDesc" element
     */
    public java.lang.String getLoanProductTypeDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANPRODUCTTYPEDESC$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LoanProductTypeDesc" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C255Type xgetLoanProductTypeDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C255Type)get_store().find_element_user(LOANPRODUCTTYPEDESC$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "LoanProductTypeDesc" element
     */
    public boolean isSetLoanProductTypeDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANPRODUCTTYPEDESC$4) != 0;
        }
    }
    
    /**
     * Sets the "LoanProductTypeDesc" element
     */
    public void setLoanProductTypeDesc(java.lang.String loanProductTypeDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANPRODUCTTYPEDESC$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANPRODUCTTYPEDESC$4);
            }
            target.setStringValue(loanProductTypeDesc);
        }
    }
    
    /**
     * Sets (as xml) the "LoanProductTypeDesc" element
     */
    public void xsetLoanProductTypeDesc(com.cibeg.www.esb.common.v5_5.simpletypes.C255Type loanProductTypeDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C255Type)get_store().find_element_user(LOANPRODUCTTYPEDESC$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C255Type)get_store().add_element_user(LOANPRODUCTTYPEDESC$4);
            }
            target.set(loanProductTypeDesc);
        }
    }
    
    /**
     * Unsets the "LoanProductTypeDesc" element
     */
    public void unsetLoanProductTypeDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANPRODUCTTYPEDESC$4, 0);
        }
    }
    
    /**
     * Gets the "Status" element
     */
    public java.lang.String getStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUS$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Status" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C255Type xgetStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C255Type)get_store().find_element_user(STATUS$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "Status" element
     */
    public boolean isSetStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATUS$6) != 0;
        }
    }
    
    /**
     * Sets the "Status" element
     */
    public void setStatus(java.lang.String status)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUS$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STATUS$6);
            }
            target.setStringValue(status);
        }
    }
    
    /**
     * Sets (as xml) the "Status" element
     */
    public void xsetStatus(com.cibeg.www.esb.common.v5_5.simpletypes.C255Type status)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C255Type)get_store().find_element_user(STATUS$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C255Type)get_store().add_element_user(STATUS$6);
            }
            target.set(status);
        }
    }
    
    /**
     * Unsets the "Status" element
     */
    public void unsetStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATUS$6, 0);
        }
    }
    
    /**
     * Gets the "OverDueStatus" element
     */
    public java.lang.String getOverDueStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVERDUESTATUS$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OverDueStatus" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C255Type xgetOverDueStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C255Type)get_store().find_element_user(OVERDUESTATUS$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "OverDueStatus" element
     */
    public boolean isSetOverDueStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVERDUESTATUS$8) != 0;
        }
    }
    
    /**
     * Sets the "OverDueStatus" element
     */
    public void setOverDueStatus(java.lang.String overDueStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVERDUESTATUS$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OVERDUESTATUS$8);
            }
            target.setStringValue(overDueStatus);
        }
    }
    
    /**
     * Sets (as xml) the "OverDueStatus" element
     */
    public void xsetOverDueStatus(com.cibeg.www.esb.common.v5_5.simpletypes.C255Type overDueStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C255Type)get_store().find_element_user(OVERDUESTATUS$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C255Type)get_store().add_element_user(OVERDUESTATUS$8);
            }
            target.set(overDueStatus);
        }
    }
    
    /**
     * Unsets the "OverDueStatus" element
     */
    public void unsetOverDueStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVERDUESTATUS$8, 0);
        }
    }
    
    /**
     * Gets the "DrawDnAcct" element
     */
    public java.lang.String getDrawDnAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRAWDNACCT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DrawDnAcct" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetDrawDnAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(DRAWDNACCT$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "DrawDnAcct" element
     */
    public boolean isSetDrawDnAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DRAWDNACCT$10) != 0;
        }
    }
    
    /**
     * Sets the "DrawDnAcct" element
     */
    public void setDrawDnAcct(java.lang.String drawDnAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRAWDNACCT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DRAWDNACCT$10);
            }
            target.setStringValue(drawDnAcct);
        }
    }
    
    /**
     * Sets (as xml) the "DrawDnAcct" element
     */
    public void xsetDrawDnAcct(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type drawDnAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(DRAWDNACCT$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(DRAWDNACCT$10);
            }
            target.set(drawDnAcct);
        }
    }
    
    /**
     * Unsets the "DrawDnAcct" element
     */
    public void unsetDrawDnAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DRAWDNACCT$10, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATURITYDT$12, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetMaturityDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(MATURITYDT$12, 0);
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
            return get_store().count_elements(MATURITYDT$12) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATURITYDT$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MATURITYDT$12);
            }
            target.setCalendarValue(maturityDt);
        }
    }
    
    /**
     * Sets (as xml) the "MaturityDt" element
     */
    public void xsetMaturityDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType maturityDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(MATURITYDT$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(MATURITYDT$12);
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
            get_store().remove_element(MATURITYDT$12, 0);
        }
    }
    
    /**
     * Gets array of all "OriginationDt" elements
     */
    public java.util.Calendar[] getOriginationDtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ORIGINATIONDT$14, targetList);
            java.util.Calendar[] result = new java.util.Calendar[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getCalendarValue();
            return result;
        }
    }
    
    /**
     * Gets ith "OriginationDt" element
     */
    public java.util.Calendar getOriginationDtArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORIGINATIONDT$14, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "OriginationDt" elements
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType[] xgetOriginationDtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ORIGINATIONDT$14, targetList);
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType[] result = new com.cibeg.www.esb.common.v5_5.simpletypes.DateType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "OriginationDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetOriginationDtArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(ORIGINATIONDT$14, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "OriginationDt" element
     */
    public int sizeOfOriginationDtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORIGINATIONDT$14);
        }
    }
    
    /**
     * Sets array of all "OriginationDt" element
     */
    public void setOriginationDtArray(java.util.Calendar[] originationDtArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(originationDtArray, ORIGINATIONDT$14);
        }
    }
    
    /**
     * Sets ith "OriginationDt" element
     */
    public void setOriginationDtArray(int i, java.util.Calendar originationDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORIGINATIONDT$14, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setCalendarValue(originationDt);
        }
    }
    
    /**
     * Sets (as xml) array of all "OriginationDt" element
     */
    public void xsetOriginationDtArray(com.cibeg.www.esb.common.v5_5.simpletypes.DateType[]originationDtArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(originationDtArray, ORIGINATIONDT$14);
        }
    }
    
    /**
     * Sets (as xml) ith "OriginationDt" element
     */
    public void xsetOriginationDtArray(int i, com.cibeg.www.esb.common.v5_5.simpletypes.DateType originationDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(ORIGINATIONDT$14, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(originationDt);
        }
    }
    
    /**
     * Inserts the value as the ith "OriginationDt" element
     */
    public void insertOriginationDt(int i, java.util.Calendar originationDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(ORIGINATIONDT$14, i);
            target.setCalendarValue(originationDt);
        }
    }
    
    /**
     * Appends the value as the last "OriginationDt" element
     */
    public void addOriginationDt(java.util.Calendar originationDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORIGINATIONDT$14);
            target.setCalendarValue(originationDt);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "OriginationDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType insertNewOriginationDt(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().insert_element_user(ORIGINATIONDT$14, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "OriginationDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType addNewOriginationDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(ORIGINATIONDT$14);
            return target;
        }
    }
    
    /**
     * Removes the ith "OriginationDt" element
     */
    public void removeOriginationDt(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORIGINATIONDT$14, i);
        }
    }
    
    /**
     * Gets the "AgreementDt" element
     */
    public java.util.Calendar getAgreementDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AGREEMENTDT$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "AgreementDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetAgreementDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(AGREEMENTDT$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "AgreementDt" element
     */
    public boolean isSetAgreementDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AGREEMENTDT$16) != 0;
        }
    }
    
    /**
     * Sets the "AgreementDt" element
     */
    public void setAgreementDt(java.util.Calendar agreementDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AGREEMENTDT$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AGREEMENTDT$16);
            }
            target.setCalendarValue(agreementDt);
        }
    }
    
    /**
     * Sets (as xml) the "AgreementDt" element
     */
    public void xsetAgreementDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType agreementDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(AGREEMENTDT$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(AGREEMENTDT$16);
            }
            target.set(agreementDt);
        }
    }
    
    /**
     * Unsets the "AgreementDt" element
     */
    public void unsetAgreementDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AGREEMENTDT$16, 0);
        }
    }
    
    /**
     * Gets the "Freq" element
     */
    public java.lang.String getFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FREQ$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Freq" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.FreqOpenEnumType xgetFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.FreqOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.FreqOpenEnumType)get_store().find_element_user(FREQ$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "Freq" element
     */
    public boolean isSetFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FREQ$18) != 0;
        }
    }
    
    /**
     * Sets the "Freq" element
     */
    public void setFreq(java.lang.String freq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FREQ$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FREQ$18);
            }
            target.setStringValue(freq);
        }
    }
    
    /**
     * Sets (as xml) the "Freq" element
     */
    public void xsetFreq(com.cibeg.www.esb.common.v5_5.enums.FreqOpenEnumType freq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.FreqOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.FreqOpenEnumType)get_store().find_element_user(FREQ$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.FreqOpenEnumType)get_store().add_element_user(FREQ$18);
            }
            target.set(freq);
        }
    }
    
    /**
     * Unsets the "Freq" element
     */
    public void unsetFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FREQ$18, 0);
        }
    }
    
    /**
     * Gets the "AnnuityPmtMethod" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.AnnuityPmtMethodEnumType.Enum getAnnuityPmtMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ANNUITYPMTMETHOD$20, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v5_5.enums.AnnuityPmtMethodEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "AnnuityPmtMethod" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.AnnuityPmtMethodEnumType xgetAnnuityPmtMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.AnnuityPmtMethodEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.AnnuityPmtMethodEnumType)get_store().find_element_user(ANNUITYPMTMETHOD$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "AnnuityPmtMethod" element
     */
    public boolean isSetAnnuityPmtMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ANNUITYPMTMETHOD$20) != 0;
        }
    }
    
    /**
     * Sets the "AnnuityPmtMethod" element
     */
    public void setAnnuityPmtMethod(com.cibeg.www.esb.common.v5_5.enums.AnnuityPmtMethodEnumType.Enum annuityPmtMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ANNUITYPMTMETHOD$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ANNUITYPMTMETHOD$20);
            }
            target.setEnumValue(annuityPmtMethod);
        }
    }
    
    /**
     * Sets (as xml) the "AnnuityPmtMethod" element
     */
    public void xsetAnnuityPmtMethod(com.cibeg.www.esb.common.v5_5.enums.AnnuityPmtMethodEnumType annuityPmtMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.AnnuityPmtMethodEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.AnnuityPmtMethodEnumType)get_store().find_element_user(ANNUITYPMTMETHOD$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.AnnuityPmtMethodEnumType)get_store().add_element_user(ANNUITYPMTMETHOD$20);
            }
            target.set(annuityPmtMethod);
        }
    }
    
    /**
     * Unsets the "AnnuityPmtMethod" element
     */
    public void unsetAnnuityPmtMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ANNUITYPMTMETHOD$20, 0);
        }
    }
    
    /**
     * Gets the "TotalPmtCount" element
     */
    public long getTotalPmtCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTALPMTCOUNT$22, 0);
            if (target == null)
            {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    /**
     * Gets (as xml) the "TotalPmtCount" element
     */
    public org.apache.xmlbeans.XmlLong xgetTotalPmtCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(TOTALPMTCOUNT$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "TotalPmtCount" element
     */
    public boolean isSetTotalPmtCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOTALPMTCOUNT$22) != 0;
        }
    }
    
    /**
     * Sets the "TotalPmtCount" element
     */
    public void setTotalPmtCount(long totalPmtCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTALPMTCOUNT$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOTALPMTCOUNT$22);
            }
            target.setLongValue(totalPmtCount);
        }
    }
    
    /**
     * Sets (as xml) the "TotalPmtCount" element
     */
    public void xsetTotalPmtCount(org.apache.xmlbeans.XmlLong totalPmtCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(TOTALPMTCOUNT$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(TOTALPMTCOUNT$22);
            }
            target.set(totalPmtCount);
        }
    }
    
    /**
     * Unsets the "TotalPmtCount" element
     */
    public void unsetTotalPmtCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOTALPMTCOUNT$22, 0);
        }
    }
    
    /**
     * Gets the "PurposeDesc" element
     */
    public java.lang.String getPurposeDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PURPOSEDESC$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PurposeDesc" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C80Type xgetPurposeDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C80Type)get_store().find_element_user(PURPOSEDESC$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "PurposeDesc" element
     */
    public boolean isSetPurposeDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PURPOSEDESC$24) != 0;
        }
    }
    
    /**
     * Sets the "PurposeDesc" element
     */
    public void setPurposeDesc(java.lang.String purposeDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PURPOSEDESC$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PURPOSEDESC$24);
            }
            target.setStringValue(purposeDesc);
        }
    }
    
    /**
     * Sets (as xml) the "PurposeDesc" element
     */
    public void xsetPurposeDesc(com.cibeg.www.esb.common.v5_5.simpletypes.C80Type purposeDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C80Type)get_store().find_element_user(PURPOSEDESC$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C80Type)get_store().add_element_user(PURPOSEDESC$24);
            }
            target.set(purposeDesc);
        }
    }
    
    /**
     * Unsets the "PurposeDesc" element
     */
    public void unsetPurposeDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PURPOSEDESC$24, 0);
        }
    }
    
    /**
     * Gets the "CollateralDesc" element
     */
    public java.lang.String getCollateralDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COLLATERALDESC$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CollateralDesc" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C80Type xgetCollateralDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C80Type)get_store().find_element_user(COLLATERALDESC$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "CollateralDesc" element
     */
    public boolean isSetCollateralDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COLLATERALDESC$26) != 0;
        }
    }
    
    /**
     * Sets the "CollateralDesc" element
     */
    public void setCollateralDesc(java.lang.String collateralDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COLLATERALDESC$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COLLATERALDESC$26);
            }
            target.setStringValue(collateralDesc);
        }
    }
    
    /**
     * Sets (as xml) the "CollateralDesc" element
     */
    public void xsetCollateralDesc(com.cibeg.www.esb.common.v5_5.simpletypes.C80Type collateralDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C80Type)get_store().find_element_user(COLLATERALDESC$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C80Type)get_store().add_element_user(COLLATERALDESC$26);
            }
            target.set(collateralDesc);
        }
    }
    
    /**
     * Unsets the "CollateralDesc" element
     */
    public void unsetCollateralDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COLLATERALDESC$26, 0);
        }
    }
    
    /**
     * Gets the "RegPmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getRegPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(REGPMT$28, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RegPmt" element
     */
    public boolean isSetRegPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REGPMT$28) != 0;
        }
    }
    
    /**
     * Sets the "RegPmt" element
     */
    public void setRegPmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType regPmt)
    {
        generatedSetterHelperImpl(regPmt, REGPMT$28, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RegPmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewRegPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(REGPMT$28);
            return target;
        }
    }
    
    /**
     * Unsets the "RegPmt" element
     */
    public void unsetRegPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REGPMT$28, 0);
        }
    }
    
    /**
     * Gets the "Scheduled" element
     */
    public boolean getScheduled()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCHEDULED$30, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "Scheduled" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetScheduled()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SCHEDULED$30, 0);
            return target;
        }
    }
    
    /**
     * True if has "Scheduled" element
     */
    public boolean isSetScheduled()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCHEDULED$30) != 0;
        }
    }
    
    /**
     * Sets the "Scheduled" element
     */
    public void setScheduled(boolean scheduled)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCHEDULED$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCHEDULED$30);
            }
            target.setBooleanValue(scheduled);
        }
    }
    
    /**
     * Sets (as xml) the "Scheduled" element
     */
    public void xsetScheduled(org.apache.xmlbeans.XmlBoolean scheduled)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SCHEDULED$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(SCHEDULED$30);
            }
            target.set(scheduled);
        }
    }
    
    /**
     * Unsets the "Scheduled" element
     */
    public void unsetScheduled()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCHEDULED$30, 0);
        }
    }
    
    /**
     * Gets the "DueDt" element
     */
    public java.util.Calendar getDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUEDT$32, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "DueDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(DUEDT$32, 0);
            return target;
        }
    }
    
    /**
     * True if has "DueDt" element
     */
    public boolean isSetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DUEDT$32) != 0;
        }
    }
    
    /**
     * Sets the "DueDt" element
     */
    public void setDueDt(java.util.Calendar dueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUEDT$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DUEDT$32);
            }
            target.setCalendarValue(dueDt);
        }
    }
    
    /**
     * Sets (as xml) the "DueDt" element
     */
    public void xsetDueDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType dueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(DUEDT$32, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(DUEDT$32);
            }
            target.set(dueDt);
        }
    }
    
    /**
     * Unsets the "DueDt" element
     */
    public void unsetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DUEDT$32, 0);
        }
    }
    
    /**
     * Gets the "DrawDnDueDt" element
     */
    public java.util.Calendar getDrawDnDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRAWDNDUEDT$34, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "DrawDnDueDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetDrawDnDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(DRAWDNDUEDT$34, 0);
            return target;
        }
    }
    
    /**
     * True if has "DrawDnDueDt" element
     */
    public boolean isSetDrawDnDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DRAWDNDUEDT$34) != 0;
        }
    }
    
    /**
     * Sets the "DrawDnDueDt" element
     */
    public void setDrawDnDueDt(java.util.Calendar drawDnDueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRAWDNDUEDT$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DRAWDNDUEDT$34);
            }
            target.setCalendarValue(drawDnDueDt);
        }
    }
    
    /**
     * Sets (as xml) the "DrawDnDueDt" element
     */
    public void xsetDrawDnDueDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType drawDnDueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(DRAWDNDUEDT$34, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(DRAWDNDUEDT$34);
            }
            target.set(drawDnDueDt);
        }
    }
    
    /**
     * Unsets the "DrawDnDueDt" element
     */
    public void unsetDrawDnDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DRAWDNDUEDT$34, 0);
        }
    }
    
    /**
     * Gets the "NextPmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getNextPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(NEXTPMT$36, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "NextPmt" element
     */
    public boolean isSetNextPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NEXTPMT$36) != 0;
        }
    }
    
    /**
     * Sets the "NextPmt" element
     */
    public void setNextPmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType nextPmt)
    {
        generatedSetterHelperImpl(nextPmt, NEXTPMT$36, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "NextPmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewNextPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(NEXTPMT$36);
            return target;
        }
    }
    
    /**
     * Unsets the "NextPmt" element
     */
    public void unsetNextPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NEXTPMT$36, 0);
        }
    }
    
    /**
     * Gets the "PastDueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getPastDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(PASTDUEAMT$38, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PastDueAmt" element
     */
    public boolean isSetPastDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PASTDUEAMT$38) != 0;
        }
    }
    
    /**
     * Sets the "PastDueAmt" element
     */
    public void setPastDueAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType pastDueAmt)
    {
        generatedSetterHelperImpl(pastDueAmt, PASTDUEAMT$38, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PastDueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewPastDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(PASTDUEAMT$38);
            return target;
        }
    }
    
    /**
     * Unsets the "PastDueAmt" element
     */
    public void unsetPastDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PASTDUEAMT$38, 0);
        }
    }
    
    /**
     * Gets the "OverDueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getOverDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(OVERDUEAMT$40, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OverDueAmt" element
     */
    public boolean isSetOverDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVERDUEAMT$40) != 0;
        }
    }
    
    /**
     * Sets the "OverDueAmt" element
     */
    public void setOverDueAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType overDueAmt)
    {
        generatedSetterHelperImpl(overDueAmt, OVERDUEAMT$40, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "OverDueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewOverDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(OVERDUEAMT$40);
            return target;
        }
    }
    
    /**
     * Unsets the "OverDueAmt" element
     */
    public void unsetOverDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVERDUEAMT$40, 0);
        }
    }
    
    /**
     * Gets array of all "CreditProdBal" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType[] getCreditProdBalArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CREDITPRODBAL$42, targetList);
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType[] result = new com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CreditProdBal" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType getCreditProdBalArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType)get_store().find_element_user(CREDITPRODBAL$42, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CreditProdBal" element
     */
    public int sizeOfCreditProdBalArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITPRODBAL$42);
        }
    }
    
    /**
     * Sets array of all "CreditProdBal" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setCreditProdBalArray(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType[] creditProdBalArray)
    {
        check_orphaned();
        arraySetterHelper(creditProdBalArray, CREDITPRODBAL$42);
    }
    
    /**
     * Sets ith "CreditProdBal" element
     */
    public void setCreditProdBalArray(int i, com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType creditProdBal)
    {
        generatedSetterHelperImpl(creditProdBal, CREDITPRODBAL$42, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CreditProdBal" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType insertNewCreditProdBal(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType)get_store().insert_element_user(CREDITPRODBAL$42, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CreditProdBal" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType addNewCreditProdBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType)get_store().add_element_user(CREDITPRODBAL$42);
            return target;
        }
    }
    
    /**
     * Removes the ith "CreditProdBal" element
     */
    public void removeCreditProdBal(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITPRODBAL$42, i);
        }
    }
    
    /**
     * Gets the "PrepayPenalty" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getPrepayPenalty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(PREPAYPENALTY$44, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PrepayPenalty" element
     */
    public boolean isSetPrepayPenalty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PREPAYPENALTY$44) != 0;
        }
    }
    
    /**
     * Sets the "PrepayPenalty" element
     */
    public void setPrepayPenalty(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType prepayPenalty)
    {
        generatedSetterHelperImpl(prepayPenalty, PREPAYPENALTY$44, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PrepayPenalty" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewPrepayPenalty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(PREPAYPENALTY$44);
            return target;
        }
    }
    
    /**
     * Unsets the "PrepayPenalty" element
     */
    public void unsetPrepayPenalty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PREPAYPENALTY$44, 0);
        }
    }
    
    /**
     * Gets the "LOCLoanData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.LOCLoanDataType getLOCLoanData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.LOCLoanDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.LOCLoanDataType)get_store().find_element_user(LOCLOANDATA$46, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LOCLoanData" element
     */
    public boolean isSetLOCLoanData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOCLOANDATA$46) != 0;
        }
    }
    
    /**
     * Sets the "LOCLoanData" element
     */
    public void setLOCLoanData(com.cibeg.www.esb.financial.objects.v5_5.commontypes.LOCLoanDataType locLoanData)
    {
        generatedSetterHelperImpl(locLoanData, LOCLOANDATA$46, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LOCLoanData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.LOCLoanDataType addNewLOCLoanData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.LOCLoanDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.LOCLoanDataType)get_store().add_element_user(LOCLOANDATA$46);
            return target;
        }
    }
    
    /**
     * Unsets the "LOCLoanData" element
     */
    public void unsetLOCLoanData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOCLOANDATA$46, 0);
        }
    }
    
    /**
     * Gets the "BaseDtKey" element
     */
    public java.lang.String getBaseDtKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BASEDTKEY$48, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BaseDtKey" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.LoanBaseDateKeyOpenEnum xgetBaseDtKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.LoanBaseDateKeyOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.LoanBaseDateKeyOpenEnum)get_store().find_element_user(BASEDTKEY$48, 0);
            return target;
        }
    }
    
    /**
     * True if has "BaseDtKey" element
     */
    public boolean isSetBaseDtKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BASEDTKEY$48) != 0;
        }
    }
    
    /**
     * Sets the "BaseDtKey" element
     */
    public void setBaseDtKey(java.lang.String baseDtKey)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BASEDTKEY$48, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BASEDTKEY$48);
            }
            target.setStringValue(baseDtKey);
        }
    }
    
    /**
     * Sets (as xml) the "BaseDtKey" element
     */
    public void xsetBaseDtKey(com.cibeg.www.esb.common.v5_5.enums.LoanBaseDateKeyOpenEnum baseDtKey)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.LoanBaseDateKeyOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.LoanBaseDateKeyOpenEnum)get_store().find_element_user(BASEDTKEY$48, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.LoanBaseDateKeyOpenEnum)get_store().add_element_user(BASEDTKEY$48);
            }
            target.set(baseDtKey);
        }
    }
    
    /**
     * Unsets the "BaseDtKey" element
     */
    public void unsetBaseDtKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BASEDTKEY$48, 0);
        }
    }
    
    /**
     * Gets the "SchedGenMethod" element
     */
    public java.lang.String getSchedGenMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCHEDGENMETHOD$50, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SchedGenMethod" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.InterestCommForwardBackwardKeyOpenEnum xgetSchedGenMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.InterestCommForwardBackwardKeyOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.InterestCommForwardBackwardKeyOpenEnum)get_store().find_element_user(SCHEDGENMETHOD$50, 0);
            return target;
        }
    }
    
    /**
     * True if has "SchedGenMethod" element
     */
    public boolean isSetSchedGenMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCHEDGENMETHOD$50) != 0;
        }
    }
    
    /**
     * Sets the "SchedGenMethod" element
     */
    public void setSchedGenMethod(java.lang.String schedGenMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCHEDGENMETHOD$50, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCHEDGENMETHOD$50);
            }
            target.setStringValue(schedGenMethod);
        }
    }
    
    /**
     * Sets (as xml) the "SchedGenMethod" element
     */
    public void xsetSchedGenMethod(com.cibeg.www.esb.common.v5_5.enums.InterestCommForwardBackwardKeyOpenEnum schedGenMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.InterestCommForwardBackwardKeyOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.InterestCommForwardBackwardKeyOpenEnum)get_store().find_element_user(SCHEDGENMETHOD$50, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.InterestCommForwardBackwardKeyOpenEnum)get_store().add_element_user(SCHEDGENMETHOD$50);
            }
            target.set(schedGenMethod);
        }
    }
    
    /**
     * Unsets the "SchedGenMethod" element
     */
    public void unsetSchedGenMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCHEDGENMETHOD$50, 0);
        }
    }
    
    /**
     * Gets the "WriteOffReason" element
     */
    public java.lang.String getWriteOffReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WRITEOFFREASON$52, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "WriteOffReason" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C80Type xgetWriteOffReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C80Type)get_store().find_element_user(WRITEOFFREASON$52, 0);
            return target;
        }
    }
    
    /**
     * True if has "WriteOffReason" element
     */
    public boolean isSetWriteOffReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(WRITEOFFREASON$52) != 0;
        }
    }
    
    /**
     * Sets the "WriteOffReason" element
     */
    public void setWriteOffReason(java.lang.String writeOffReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WRITEOFFREASON$52, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(WRITEOFFREASON$52);
            }
            target.setStringValue(writeOffReason);
        }
    }
    
    /**
     * Sets (as xml) the "WriteOffReason" element
     */
    public void xsetWriteOffReason(com.cibeg.www.esb.common.v5_5.simpletypes.C80Type writeOffReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C80Type)get_store().find_element_user(WRITEOFFREASON$52, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C80Type)get_store().add_element_user(WRITEOFFREASON$52);
            }
            target.set(writeOffReason);
        }
    }
    
    /**
     * Unsets the "WriteOffReason" element
     */
    public void unsetWriteOffReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(WRITEOFFREASON$52, 0);
        }
    }
    
    /**
     * Gets the "WriteOffRespParty" element
     */
    public java.lang.String getWriteOffRespParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WRITEOFFRESPPARTY$54, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "WriteOffRespParty" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C80Type xgetWriteOffRespParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C80Type)get_store().find_element_user(WRITEOFFRESPPARTY$54, 0);
            return target;
        }
    }
    
    /**
     * True if has "WriteOffRespParty" element
     */
    public boolean isSetWriteOffRespParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(WRITEOFFRESPPARTY$54) != 0;
        }
    }
    
    /**
     * Sets the "WriteOffRespParty" element
     */
    public void setWriteOffRespParty(java.lang.String writeOffRespParty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WRITEOFFRESPPARTY$54, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(WRITEOFFRESPPARTY$54);
            }
            target.setStringValue(writeOffRespParty);
        }
    }
    
    /**
     * Sets (as xml) the "WriteOffRespParty" element
     */
    public void xsetWriteOffRespParty(com.cibeg.www.esb.common.v5_5.simpletypes.C80Type writeOffRespParty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C80Type)get_store().find_element_user(WRITEOFFRESPPARTY$54, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C80Type)get_store().add_element_user(WRITEOFFRESPPARTY$54);
            }
            target.set(writeOffRespParty);
        }
    }
    
    /**
     * Unsets the "WriteOffRespParty" element
     */
    public void unsetWriteOffRespParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(WRITEOFFRESPPARTY$54, 0);
        }
    }
    
    /**
     * Gets the "AppRefNum" element
     */
    public java.lang.String getAppRefNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPREFNUM$56, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AppRefNum" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C35Type xgetAppRefNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C35Type)get_store().find_element_user(APPREFNUM$56, 0);
            return target;
        }
    }
    
    /**
     * True if has "AppRefNum" element
     */
    public boolean isSetAppRefNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPREFNUM$56) != 0;
        }
    }
    
    /**
     * Sets the "AppRefNum" element
     */
    public void setAppRefNum(java.lang.String appRefNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPREFNUM$56, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPREFNUM$56);
            }
            target.setStringValue(appRefNum);
        }
    }
    
    /**
     * Sets (as xml) the "AppRefNum" element
     */
    public void xsetAppRefNum(com.cibeg.www.esb.common.v5_5.simpletypes.C35Type appRefNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C35Type)get_store().find_element_user(APPREFNUM$56, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C35Type)get_store().add_element_user(APPREFNUM$56);
            }
            target.set(appRefNum);
        }
    }
    
    /**
     * Unsets the "AppRefNum" element
     */
    public void unsetAppRefNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPREFNUM$56, 0);
        }
    }
    
    /**
     * Gets array of all "AppOrigDt" elements
     */
    public java.util.Calendar[] getAppOrigDtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(APPORIGDT$58, targetList);
            java.util.Calendar[] result = new java.util.Calendar[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getCalendarValue();
            return result;
        }
    }
    
    /**
     * Gets ith "AppOrigDt" element
     */
    public java.util.Calendar getAppOrigDtArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPORIGDT$58, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "AppOrigDt" elements
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType[] xgetAppOrigDtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(APPORIGDT$58, targetList);
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType[] result = new com.cibeg.www.esb.common.v5_5.simpletypes.DateType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "AppOrigDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetAppOrigDtArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(APPORIGDT$58, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "AppOrigDt" element
     */
    public int sizeOfAppOrigDtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPORIGDT$58);
        }
    }
    
    /**
     * Sets array of all "AppOrigDt" element
     */
    public void setAppOrigDtArray(java.util.Calendar[] appOrigDtArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(appOrigDtArray, APPORIGDT$58);
        }
    }
    
    /**
     * Sets ith "AppOrigDt" element
     */
    public void setAppOrigDtArray(int i, java.util.Calendar appOrigDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPORIGDT$58, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setCalendarValue(appOrigDt);
        }
    }
    
    /**
     * Sets (as xml) array of all "AppOrigDt" element
     */
    public void xsetAppOrigDtArray(com.cibeg.www.esb.common.v5_5.simpletypes.DateType[]appOrigDtArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(appOrigDtArray, APPORIGDT$58);
        }
    }
    
    /**
     * Sets (as xml) ith "AppOrigDt" element
     */
    public void xsetAppOrigDtArray(int i, com.cibeg.www.esb.common.v5_5.simpletypes.DateType appOrigDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(APPORIGDT$58, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(appOrigDt);
        }
    }
    
    /**
     * Inserts the value as the ith "AppOrigDt" element
     */
    public void insertAppOrigDt(int i, java.util.Calendar appOrigDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(APPORIGDT$58, i);
            target.setCalendarValue(appOrigDt);
        }
    }
    
    /**
     * Appends the value as the last "AppOrigDt" element
     */
    public void addAppOrigDt(java.util.Calendar appOrigDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPORIGDT$58);
            target.setCalendarValue(appOrigDt);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AppOrigDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType insertNewAppOrigDt(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().insert_element_user(APPORIGDT$58, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AppOrigDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType addNewAppOrigDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(APPORIGDT$58);
            return target;
        }
    }
    
    /**
     * Removes the ith "AppOrigDt" element
     */
    public void removeAppOrigDt(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPORIGDT$58, i);
        }
    }
    
    /**
     * Gets the "Category" element
     */
    public java.lang.String getCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CATEGORY$60, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Category" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C40Type xgetCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C40Type)get_store().find_element_user(CATEGORY$60, 0);
            return target;
        }
    }
    
    /**
     * True if has "Category" element
     */
    public boolean isSetCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CATEGORY$60) != 0;
        }
    }
    
    /**
     * Sets the "Category" element
     */
    public void setCategory(java.lang.String category)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CATEGORY$60, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CATEGORY$60);
            }
            target.setStringValue(category);
        }
    }
    
    /**
     * Sets (as xml) the "Category" element
     */
    public void xsetCategory(com.cibeg.www.esb.common.v5_5.simpletypes.C40Type category)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C40Type)get_store().find_element_user(CATEGORY$60, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C40Type)get_store().add_element_user(CATEGORY$60);
            }
            target.set(category);
        }
    }
    
    /**
     * Unsets the "Category" element
     */
    public void unsetCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CATEGORY$60, 0);
        }
    }
    
    /**
     * Gets the "CreditAssessIdent" element
     */
    public java.lang.String getCreditAssessIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITASSESSIDENT$62, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CreditAssessIdent" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C40Type xgetCreditAssessIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C40Type)get_store().find_element_user(CREDITASSESSIDENT$62, 0);
            return target;
        }
    }
    
    /**
     * True if has "CreditAssessIdent" element
     */
    public boolean isSetCreditAssessIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITASSESSIDENT$62) != 0;
        }
    }
    
    /**
     * Sets the "CreditAssessIdent" element
     */
    public void setCreditAssessIdent(java.lang.String creditAssessIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITASSESSIDENT$62, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CREDITASSESSIDENT$62);
            }
            target.setStringValue(creditAssessIdent);
        }
    }
    
    /**
     * Sets (as xml) the "CreditAssessIdent" element
     */
    public void xsetCreditAssessIdent(com.cibeg.www.esb.common.v5_5.simpletypes.C40Type creditAssessIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C40Type)get_store().find_element_user(CREDITASSESSIDENT$62, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C40Type)get_store().add_element_user(CREDITASSESSIDENT$62);
            }
            target.set(creditAssessIdent);
        }
    }
    
    /**
     * Unsets the "CreditAssessIdent" element
     */
    public void unsetCreditAssessIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITASSESSIDENT$62, 0);
        }
    }
    
    /**
     * Gets the "CurrCode" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType getCurrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType)get_store().find_element_user(CURRCODE$64, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CurrCode" element
     */
    public boolean isSetCurrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURRCODE$64) != 0;
        }
    }
    
    /**
     * Sets the "CurrCode" element
     */
    public void setCurrCode(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType currCode)
    {
        generatedSetterHelperImpl(currCode, CURRCODE$64, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurrCode" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType addNewCurrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType)get_store().add_element_user(CURRCODE$64);
            return target;
        }
    }
    
    /**
     * Unsets the "CurrCode" element
     */
    public void unsetCurrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURRCODE$64, 0);
        }
    }
    
    /**
     * Gets the "LoanType" element
     */
    public java.lang.String getLoanType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANTYPE$66, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LoanType" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type xgetLoanType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().find_element_user(LOANTYPE$66, 0);
            return target;
        }
    }
    
    /**
     * True if has "LoanType" element
     */
    public boolean isSetLoanType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANTYPE$66) != 0;
        }
    }
    
    /**
     * Sets the "LoanType" element
     */
    public void setLoanType(java.lang.String loanType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANTYPE$66, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANTYPE$66);
            }
            target.setStringValue(loanType);
        }
    }
    
    /**
     * Sets (as xml) the "LoanType" element
     */
    public void xsetLoanType(com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type loanType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().find_element_user(LOANTYPE$66, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().add_element_user(LOANTYPE$66);
            }
            target.set(loanType);
        }
    }
    
    /**
     * Unsets the "LoanType" element
     */
    public void unsetLoanType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANTYPE$66, 0);
        }
    }
    
    /**
     * Gets the "LoanSubType" element
     */
    public java.lang.String getLoanSubType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANSUBTYPE$68, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LoanSubType" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C40Type xgetLoanSubType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C40Type)get_store().find_element_user(LOANSUBTYPE$68, 0);
            return target;
        }
    }
    
    /**
     * True if has "LoanSubType" element
     */
    public boolean isSetLoanSubType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANSUBTYPE$68) != 0;
        }
    }
    
    /**
     * Sets the "LoanSubType" element
     */
    public void setLoanSubType(java.lang.String loanSubType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANSUBTYPE$68, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANSUBTYPE$68);
            }
            target.setStringValue(loanSubType);
        }
    }
    
    /**
     * Sets (as xml) the "LoanSubType" element
     */
    public void xsetLoanSubType(com.cibeg.www.esb.common.v5_5.simpletypes.C40Type loanSubType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C40Type)get_store().find_element_user(LOANSUBTYPE$68, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C40Type)get_store().add_element_user(LOANSUBTYPE$68);
            }
            target.set(loanSubType);
        }
    }
    
    /**
     * Unsets the "LoanSubType" element
     */
    public void unsetLoanSubType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANSUBTYPE$68, 0);
        }
    }
    
    /**
     * Gets the "LoanSpread" element
     */
    public java.math.BigDecimal getLoanSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANSPREAD$70, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "LoanSpread" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type xgetLoanSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().find_element_user(LOANSPREAD$70, 0);
            return target;
        }
    }
    
    /**
     * True if has "LoanSpread" element
     */
    public boolean isSetLoanSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANSPREAD$70) != 0;
        }
    }
    
    /**
     * Sets the "LoanSpread" element
     */
    public void setLoanSpread(java.math.BigDecimal loanSpread)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANSPREAD$70, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANSPREAD$70);
            }
            target.setBigDecimalValue(loanSpread);
        }
    }
    
    /**
     * Sets (as xml) the "LoanSpread" element
     */
    public void xsetLoanSpread(com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type loanSpread)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().find_element_user(LOANSPREAD$70, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().add_element_user(LOANSPREAD$70);
            }
            target.set(loanSpread);
        }
    }
    
    /**
     * Unsets the "LoanSpread" element
     */
    public void unsetLoanSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANSPREAD$70, 0);
        }
    }
    
    /**
     * Gets the "PrincipalAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getPrincipalAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(PRINCIPALAMT$72, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PrincipalAmt" element
     */
    public boolean isSetPrincipalAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRINCIPALAMT$72) != 0;
        }
    }
    
    /**
     * Sets the "PrincipalAmt" element
     */
    public void setPrincipalAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType principalAmt)
    {
        generatedSetterHelperImpl(principalAmt, PRINCIPALAMT$72, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PrincipalAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewPrincipalAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(PRINCIPALAMT$72);
            return target;
        }
    }
    
    /**
     * Unsets the "PrincipalAmt" element
     */
    public void unsetPrincipalAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRINCIPALAMT$72, 0);
        }
    }
    
    /**
     * Gets the "AmendedPrincipalAmtInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.corprateloans.AmendedPrincipleAmtInfoType getAmendedPrincipalAmtInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.corprateloans.AmendedPrincipleAmtInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.AmendedPrincipleAmtInfoType)get_store().find_element_user(AMENDEDPRINCIPALAMTINFO$74, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AmendedPrincipalAmtInfo" element
     */
    public boolean isSetAmendedPrincipalAmtInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AMENDEDPRINCIPALAMTINFO$74) != 0;
        }
    }
    
    /**
     * Sets the "AmendedPrincipalAmtInfo" element
     */
    public void setAmendedPrincipalAmtInfo(com.cibeg.www.esb.financial.objects.v5_5.corprateloans.AmendedPrincipleAmtInfoType amendedPrincipalAmtInfo)
    {
        generatedSetterHelperImpl(amendedPrincipalAmtInfo, AMENDEDPRINCIPALAMTINFO$74, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AmendedPrincipalAmtInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.corprateloans.AmendedPrincipleAmtInfoType addNewAmendedPrincipalAmtInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.corprateloans.AmendedPrincipleAmtInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.AmendedPrincipleAmtInfoType)get_store().add_element_user(AMENDEDPRINCIPALAMTINFO$74);
            return target;
        }
    }
    
    /**
     * Unsets the "AmendedPrincipalAmtInfo" element
     */
    public void unsetAmendedPrincipalAmtInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AMENDEDPRINCIPALAMTINFO$74, 0);
        }
    }
    
    /**
     * Gets the "BusinessDays" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType getBusinessDays()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType)get_store().find_element_user(BUSINESSDAYS$76, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "BusinessDays" element
     */
    public boolean isSetBusinessDays()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BUSINESSDAYS$76) != 0;
        }
    }
    
    /**
     * Sets the "BusinessDays" element
     */
    public void setBusinessDays(com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType businessDays)
    {
        generatedSetterHelperImpl(businessDays, BUSINESSDAYS$76, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "BusinessDays" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType addNewBusinessDays()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType)get_store().add_element_user(BUSINESSDAYS$76);
            return target;
        }
    }
    
    /**
     * Unsets the "BusinessDays" element
     */
    public void unsetBusinessDays()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BUSINESSDAYS$76, 0);
        }
    }
    
    /**
     * Gets the "Term" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.TermType getTerm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.TermType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.TermType)get_store().find_element_user(TERM$78, 0);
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
            return get_store().count_elements(TERM$78) != 0;
        }
    }
    
    /**
     * Sets the "Term" element
     */
    public void setTerm(com.cibeg.www.esb.financial.objects.v5_5.commontypes.TermType term)
    {
        generatedSetterHelperImpl(term, TERM$78, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Term" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.TermType addNewTerm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.TermType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.TermType)get_store().add_element_user(TERM$78);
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
            get_store().remove_element(TERM$78, 0);
        }
    }
    
    /**
     * Gets the "GraceMonths" element
     */
    public long getGraceMonths()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GRACEMONTHS$80, 0);
            if (target == null)
            {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    /**
     * Gets (as xml) the "GraceMonths" element
     */
    public org.apache.xmlbeans.XmlLong xgetGraceMonths()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(GRACEMONTHS$80, 0);
            return target;
        }
    }
    
    /**
     * True if has "GraceMonths" element
     */
    public boolean isSetGraceMonths()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GRACEMONTHS$80) != 0;
        }
    }
    
    /**
     * Sets the "GraceMonths" element
     */
    public void setGraceMonths(long graceMonths)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GRACEMONTHS$80, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GRACEMONTHS$80);
            }
            target.setLongValue(graceMonths);
        }
    }
    
    /**
     * Sets (as xml) the "GraceMonths" element
     */
    public void xsetGraceMonths(org.apache.xmlbeans.XmlLong graceMonths)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(GRACEMONTHS$80, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(GRACEMONTHS$80);
            }
            target.set(graceMonths);
        }
    }
    
    /**
     * Unsets the "GraceMonths" element
     */
    public void unsetGraceMonths()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GRACEMONTHS$80, 0);
        }
    }
    
    /**
     * Gets the "AutoSchedInd" element
     */
    public boolean getAutoSchedInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTOSCHEDIND$82, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "AutoSchedInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetAutoSchedInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(AUTOSCHEDIND$82, 0);
            return target;
        }
    }
    
    /**
     * True if has "AutoSchedInd" element
     */
    public boolean isSetAutoSchedInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AUTOSCHEDIND$82) != 0;
        }
    }
    
    /**
     * Sets the "AutoSchedInd" element
     */
    public void setAutoSchedInd(boolean autoSchedInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTOSCHEDIND$82, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AUTOSCHEDIND$82);
            }
            target.setBooleanValue(autoSchedInd);
        }
    }
    
    /**
     * Sets (as xml) the "AutoSchedInd" element
     */
    public void xsetAutoSchedInd(org.apache.xmlbeans.XmlBoolean autoSchedInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(AUTOSCHEDIND$82, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(AUTOSCHEDIND$82);
            }
            target.set(autoSchedInd);
        }
    }
    
    /**
     * Unsets the "AutoSchedInd" element
     */
    public void unsetAutoSchedInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AUTOSCHEDIND$82, 0);
        }
    }
    
    /**
     * Gets the "DefineSchedInd" element
     */
    public boolean getDefineSchedInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEFINESCHEDIND$84, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "DefineSchedInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetDefineSchedInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(DEFINESCHEDIND$84, 0);
            return target;
        }
    }
    
    /**
     * True if has "DefineSchedInd" element
     */
    public boolean isSetDefineSchedInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DEFINESCHEDIND$84) != 0;
        }
    }
    
    /**
     * Sets the "DefineSchedInd" element
     */
    public void setDefineSchedInd(boolean defineSchedInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEFINESCHEDIND$84, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DEFINESCHEDIND$84);
            }
            target.setBooleanValue(defineSchedInd);
        }
    }
    
    /**
     * Sets (as xml) the "DefineSchedInd" element
     */
    public void xsetDefineSchedInd(org.apache.xmlbeans.XmlBoolean defineSchedInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(DEFINESCHEDIND$84, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(DEFINESCHEDIND$84);
            }
            target.set(defineSchedInd);
        }
    }
    
    /**
     * Unsets the "DefineSchedInd" element
     */
    public void unsetDefineSchedInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DEFINESCHEDIND$84, 0);
        }
    }
    
    /**
     * Gets the "InsuranceInd" element
     */
    public boolean getInsuranceInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSURANCEIND$86, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "InsuranceInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetInsuranceInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(INSURANCEIND$86, 0);
            return target;
        }
    }
    
    /**
     * True if has "InsuranceInd" element
     */
    public boolean isSetInsuranceInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSURANCEIND$86) != 0;
        }
    }
    
    /**
     * Sets the "InsuranceInd" element
     */
    public void setInsuranceInd(boolean insuranceInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSURANCEIND$86, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSURANCEIND$86);
            }
            target.setBooleanValue(insuranceInd);
        }
    }
    
    /**
     * Sets (as xml) the "InsuranceInd" element
     */
    public void xsetInsuranceInd(org.apache.xmlbeans.XmlBoolean insuranceInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(INSURANCEIND$86, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(INSURANCEIND$86);
            }
            target.set(insuranceInd);
        }
    }
    
    /**
     * Unsets the "InsuranceInd" element
     */
    public void unsetInsuranceInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSURANCEIND$86, 0);
        }
    }
    
    /**
     * Gets the "CapitalizedIntInd" element
     */
    public boolean getCapitalizedIntInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CAPITALIZEDINTIND$88, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "CapitalizedIntInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetCapitalizedIntInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CAPITALIZEDINTIND$88, 0);
            return target;
        }
    }
    
    /**
     * True if has "CapitalizedIntInd" element
     */
    public boolean isSetCapitalizedIntInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CAPITALIZEDINTIND$88) != 0;
        }
    }
    
    /**
     * Sets the "CapitalizedIntInd" element
     */
    public void setCapitalizedIntInd(boolean capitalizedIntInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CAPITALIZEDINTIND$88, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CAPITALIZEDINTIND$88);
            }
            target.setBooleanValue(capitalizedIntInd);
        }
    }
    
    /**
     * Sets (as xml) the "CapitalizedIntInd" element
     */
    public void xsetCapitalizedIntInd(org.apache.xmlbeans.XmlBoolean capitalizedIntInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CAPITALIZEDINTIND$88, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(CAPITALIZEDINTIND$88);
            }
            target.set(capitalizedIntInd);
        }
    }
    
    /**
     * Unsets the "CapitalizedIntInd" element
     */
    public void unsetCapitalizedIntInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CAPITALIZEDINTIND$88, 0);
        }
    }
    
    /**
     * Gets the "CapitalizedIntRepayInd" element
     */
    public boolean getCapitalizedIntRepayInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CAPITALIZEDINTREPAYIND$90, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "CapitalizedIntRepayInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetCapitalizedIntRepayInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CAPITALIZEDINTREPAYIND$90, 0);
            return target;
        }
    }
    
    /**
     * True if has "CapitalizedIntRepayInd" element
     */
    public boolean isSetCapitalizedIntRepayInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CAPITALIZEDINTREPAYIND$90) != 0;
        }
    }
    
    /**
     * Sets the "CapitalizedIntRepayInd" element
     */
    public void setCapitalizedIntRepayInd(boolean capitalizedIntRepayInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CAPITALIZEDINTREPAYIND$90, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CAPITALIZEDINTREPAYIND$90);
            }
            target.setBooleanValue(capitalizedIntRepayInd);
        }
    }
    
    /**
     * Sets (as xml) the "CapitalizedIntRepayInd" element
     */
    public void xsetCapitalizedIntRepayInd(org.apache.xmlbeans.XmlBoolean capitalizedIntRepayInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CAPITALIZEDINTREPAYIND$90, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(CAPITALIZEDINTREPAYIND$90);
            }
            target.set(capitalizedIntRepayInd);
        }
    }
    
    /**
     * Unsets the "CapitalizedIntRepayInd" element
     */
    public void unsetCapitalizedIntRepayInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CAPITALIZEDINTREPAYIND$90, 0);
        }
    }
    
    /**
     * Gets the "SecuredInd" element
     */
    public boolean getSecuredInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECUREDIND$92, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "SecuredInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetSecuredInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SECUREDIND$92, 0);
            return target;
        }
    }
    
    /**
     * True if has "SecuredInd" element
     */
    public boolean isSetSecuredInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SECUREDIND$92) != 0;
        }
    }
    
    /**
     * Sets the "SecuredInd" element
     */
    public void setSecuredInd(boolean securedInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECUREDIND$92, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECUREDIND$92);
            }
            target.setBooleanValue(securedInd);
        }
    }
    
    /**
     * Sets (as xml) the "SecuredInd" element
     */
    public void xsetSecuredInd(org.apache.xmlbeans.XmlBoolean securedInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SECUREDIND$92, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(SECUREDIND$92);
            }
            target.set(securedInd);
        }
    }
    
    /**
     * Unsets the "SecuredInd" element
     */
    public void unsetSecuredInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SECUREDIND$92, 0);
        }
    }
    
    /**
     * Gets the "SendPaymentsInd" element
     */
    public boolean getSendPaymentsInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDPAYMENTSIND$94, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "SendPaymentsInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetSendPaymentsInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SENDPAYMENTSIND$94, 0);
            return target;
        }
    }
    
    /**
     * True if has "SendPaymentsInd" element
     */
    public boolean isSetSendPaymentsInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SENDPAYMENTSIND$94) != 0;
        }
    }
    
    /**
     * Sets the "SendPaymentsInd" element
     */
    public void setSendPaymentsInd(boolean sendPaymentsInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDPAYMENTSIND$94, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDPAYMENTSIND$94);
            }
            target.setBooleanValue(sendPaymentsInd);
        }
    }
    
    /**
     * Sets (as xml) the "SendPaymentsInd" element
     */
    public void xsetSendPaymentsInd(org.apache.xmlbeans.XmlBoolean sendPaymentsInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SENDPAYMENTSIND$94, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(SENDPAYMENTSIND$94);
            }
            target.set(sendPaymentsInd);
        }
    }
    
    /**
     * Unsets the "SendPaymentsInd" element
     */
    public void unsetSendPaymentsInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SENDPAYMENTSIND$94, 0);
        }
    }
    
    /**
     * Gets the "IssueAdviceInd" element
     */
    public boolean getIssueAdviceInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUEADVICEIND$96, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "IssueAdviceInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetIssueAdviceInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ISSUEADVICEIND$96, 0);
            return target;
        }
    }
    
    /**
     * True if has "IssueAdviceInd" element
     */
    public boolean isSetIssueAdviceInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISSUEADVICEIND$96) != 0;
        }
    }
    
    /**
     * Sets the "IssueAdviceInd" element
     */
    public void setIssueAdviceInd(boolean issueAdviceInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUEADVICEIND$96, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSUEADVICEIND$96);
            }
            target.setBooleanValue(issueAdviceInd);
        }
    }
    
    /**
     * Sets (as xml) the "IssueAdviceInd" element
     */
    public void xsetIssueAdviceInd(org.apache.xmlbeans.XmlBoolean issueAdviceInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ISSUEADVICEIND$96, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(ISSUEADVICEIND$96);
            }
            target.set(issueAdviceInd);
        }
    }
    
    /**
     * Unsets the "IssueAdviceInd" element
     */
    public void unsetIssueAdviceInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISSUEADVICEIND$96, 0);
        }
    }
    
    /**
     * Gets the "ReturnIntInd" element
     */
    public boolean getReturnIntInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETURNINTIND$98, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReturnIntInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetReturnIntInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(RETURNINTIND$98, 0);
            return target;
        }
    }
    
    /**
     * True if has "ReturnIntInd" element
     */
    public boolean isSetReturnIntInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RETURNINTIND$98) != 0;
        }
    }
    
    /**
     * Sets the "ReturnIntInd" element
     */
    public void setReturnIntInd(boolean returnIntInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETURNINTIND$98, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RETURNINTIND$98);
            }
            target.setBooleanValue(returnIntInd);
        }
    }
    
    /**
     * Sets (as xml) the "ReturnIntInd" element
     */
    public void xsetReturnIntInd(org.apache.xmlbeans.XmlBoolean returnIntInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(RETURNINTIND$98, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(RETURNINTIND$98);
            }
            target.set(returnIntInd);
        }
    }
    
    /**
     * Unsets the "ReturnIntInd" element
     */
    public void unsetReturnIntInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RETURNINTIND$98, 0);
        }
    }
    
    /**
     * Gets the "OldLoanRefList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.corprateloans.OldLoanRefListType getOldLoanRefList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.corprateloans.OldLoanRefListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.OldLoanRefListType)get_store().find_element_user(OLDLOANREFLIST$100, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OldLoanRefList" element
     */
    public boolean isSetOldLoanRefList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OLDLOANREFLIST$100) != 0;
        }
    }
    
    /**
     * Sets the "OldLoanRefList" element
     */
    public void setOldLoanRefList(com.cibeg.www.esb.financial.objects.v5_5.corprateloans.OldLoanRefListType oldLoanRefList)
    {
        generatedSetterHelperImpl(oldLoanRefList, OLDLOANREFLIST$100, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "OldLoanRefList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.corprateloans.OldLoanRefListType addNewOldLoanRefList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.corprateloans.OldLoanRefListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.OldLoanRefListType)get_store().add_element_user(OLDLOANREFLIST$100);
            return target;
        }
    }
    
    /**
     * Unsets the "OldLoanRefList" element
     */
    public void unsetOldLoanRefList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OLDLOANREFLIST$100, 0);
        }
    }
    
    /**
     * Gets the "OldLoanIdent" element
     */
    public java.lang.String getOldLoanIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OLDLOANIDENT$102, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OldLoanIdent" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetOldLoanIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(OLDLOANIDENT$102, 0);
            return target;
        }
    }
    
    /**
     * True if has "OldLoanIdent" element
     */
    public boolean isSetOldLoanIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OLDLOANIDENT$102) != 0;
        }
    }
    
    /**
     * Sets the "OldLoanIdent" element
     */
    public void setOldLoanIdent(java.lang.String oldLoanIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OLDLOANIDENT$102, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OLDLOANIDENT$102);
            }
            target.setStringValue(oldLoanIdent);
        }
    }
    
    /**
     * Sets (as xml) the "OldLoanIdent" element
     */
    public void xsetOldLoanIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type oldLoanIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(OLDLOANIDENT$102, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(OLDLOANIDENT$102);
            }
            target.set(oldLoanIdent);
        }
    }
    
    /**
     * Unsets the "OldLoanIdent" element
     */
    public void unsetOldLoanIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OLDLOANIDENT$102, 0);
        }
    }
    
    /**
     * Gets array of all "CrossRefList" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CrossRefListType[] getCrossRefListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CROSSREFLIST$104, targetList);
            com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CrossRefListType[] result = new com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CrossRefListType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CrossRefList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CrossRefListType getCrossRefListArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CrossRefListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CrossRefListType)get_store().find_element_user(CROSSREFLIST$104, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CrossRefList" element
     */
    public int sizeOfCrossRefListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CROSSREFLIST$104);
        }
    }
    
    /**
     * Sets array of all "CrossRefList" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setCrossRefListArray(com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CrossRefListType[] crossRefListArray)
    {
        check_orphaned();
        arraySetterHelper(crossRefListArray, CROSSREFLIST$104);
    }
    
    /**
     * Sets ith "CrossRefList" element
     */
    public void setCrossRefListArray(int i, com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CrossRefListType crossRefList)
    {
        generatedSetterHelperImpl(crossRefList, CROSSREFLIST$104, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CrossRefList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CrossRefListType insertNewCrossRefList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CrossRefListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CrossRefListType)get_store().insert_element_user(CROSSREFLIST$104, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CrossRefList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CrossRefListType addNewCrossRefList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CrossRefListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CrossRefListType)get_store().add_element_user(CROSSREFLIST$104);
            return target;
        }
    }
    
    /**
     * Removes the ith "CrossRefList" element
     */
    public void removeCrossRefList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CROSSREFLIST$104, i);
        }
    }
    
    /**
     * Gets the "EmployerCode" element
     */
    public java.lang.String getEmployerCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYERCODE$106, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "EmployerCode" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type xgetEmployerCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().find_element_user(EMPLOYERCODE$106, 0);
            return target;
        }
    }
    
    /**
     * True if has "EmployerCode" element
     */
    public boolean isSetEmployerCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMPLOYERCODE$106) != 0;
        }
    }
    
    /**
     * Sets the "EmployerCode" element
     */
    public void setEmployerCode(java.lang.String employerCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYERCODE$106, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMPLOYERCODE$106);
            }
            target.setStringValue(employerCode);
        }
    }
    
    /**
     * Sets (as xml) the "EmployerCode" element
     */
    public void xsetEmployerCode(com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type employerCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().find_element_user(EMPLOYERCODE$106, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().add_element_user(EMPLOYERCODE$106);
            }
            target.set(employerCode);
        }
    }
    
    /**
     * Unsets the "EmployerCode" element
     */
    public void unsetEmployerCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMPLOYERCODE$106, 0);
        }
    }
    
    /**
     * Gets the "BankRemarks" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BankRemarksType getBankRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BankRemarksType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BankRemarksType)get_store().find_element_user(BANKREMARKS$108, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "BankRemarks" element
     */
    public boolean isSetBankRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BANKREMARKS$108) != 0;
        }
    }
    
    /**
     * Sets the "BankRemarks" element
     */
    public void setBankRemarks(com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BankRemarksType bankRemarks)
    {
        generatedSetterHelperImpl(bankRemarks, BANKREMARKS$108, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "BankRemarks" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BankRemarksType addNewBankRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BankRemarksType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BankRemarksType)get_store().add_element_user(BANKREMARKS$108);
            return target;
        }
    }
    
    /**
     * Unsets the "BankRemarks" element
     */
    public void unsetBankRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BANKREMARKS$108, 0);
        }
    }
    
    /**
     * Gets the "PartyRemarks" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.corprateloans.PartyRemarksType getPartyRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.corprateloans.PartyRemarksType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.PartyRemarksType)get_store().find_element_user(PARTYREMARKS$110, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PartyRemarks" element
     */
    public boolean isSetPartyRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYREMARKS$110) != 0;
        }
    }
    
    /**
     * Sets the "PartyRemarks" element
     */
    public void setPartyRemarks(com.cibeg.www.esb.financial.objects.v5_5.corprateloans.PartyRemarksType partyRemarks)
    {
        generatedSetterHelperImpl(partyRemarks, PARTYREMARKS$110, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PartyRemarks" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.corprateloans.PartyRemarksType addNewPartyRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.corprateloans.PartyRemarksType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.PartyRemarksType)get_store().add_element_user(PARTYREMARKS$110);
            return target;
        }
    }
    
    /**
     * Unsets the "PartyRemarks" element
     */
    public void unsetPartyRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYREMARKS$110, 0);
        }
    }
    
    /**
     * Gets the "PartyRefNum" element
     */
    public java.lang.String getPartyRefNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYREFNUM$112, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyRefNum" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type xgetPartyRefNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type)get_store().find_element_user(PARTYREFNUM$112, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyRefNum" element
     */
    public boolean isSetPartyRefNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYREFNUM$112) != 0;
        }
    }
    
    /**
     * Sets the "PartyRefNum" element
     */
    public void setPartyRefNum(java.lang.String partyRefNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYREFNUM$112, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYREFNUM$112);
            }
            target.setStringValue(partyRefNum);
        }
    }
    
    /**
     * Sets (as xml) the "PartyRefNum" element
     */
    public void xsetPartyRefNum(com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type partyRefNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type)get_store().find_element_user(PARTYREFNUM$112, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type)get_store().add_element_user(PARTYREFNUM$112);
            }
            target.set(partyRefNum);
        }
    }
    
    /**
     * Unsets the "PartyRefNum" element
     */
    public void unsetPartyRefNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYREFNUM$112, 0);
        }
    }
    
    /**
     * Gets the "RelationshipMgr" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.RelationshipMgrType getRelationshipMgr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.RelationshipMgrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.RelationshipMgrType)get_store().find_element_user(RELATIONSHIPMGR$114, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RelationshipMgr" element
     */
    public boolean isSetRelationshipMgr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RELATIONSHIPMGR$114) != 0;
        }
    }
    
    /**
     * Sets the "RelationshipMgr" element
     */
    public void setRelationshipMgr(com.cibeg.www.esb.financial.objects.v5_5.commontypes.RelationshipMgrType relationshipMgr)
    {
        generatedSetterHelperImpl(relationshipMgr, RELATIONSHIPMGR$114, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RelationshipMgr" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.RelationshipMgrType addNewRelationshipMgr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.RelationshipMgrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.RelationshipMgrType)get_store().add_element_user(RELATIONSHIPMGR$114);
            return target;
        }
    }
    
    /**
     * Unsets the "RelationshipMgr" element
     */
    public void unsetRelationshipMgr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RELATIONSHIPMGR$114, 0);
        }
    }
    
    /**
     * Gets the "SalesOfficerIdent" element
     */
    public java.lang.String getSalesOfficerIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SALESOFFICERIDENT$116, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SalesOfficerIdent" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetSalesOfficerIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(SALESOFFICERIDENT$116, 0);
            return target;
        }
    }
    
    /**
     * True if has "SalesOfficerIdent" element
     */
    public boolean isSetSalesOfficerIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SALESOFFICERIDENT$116) != 0;
        }
    }
    
    /**
     * Sets the "SalesOfficerIdent" element
     */
    public void setSalesOfficerIdent(java.lang.String salesOfficerIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SALESOFFICERIDENT$116, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SALESOFFICERIDENT$116);
            }
            target.setStringValue(salesOfficerIdent);
        }
    }
    
    /**
     * Sets (as xml) the "SalesOfficerIdent" element
     */
    public void xsetSalesOfficerIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type salesOfficerIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(SALESOFFICERIDENT$116, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(SALESOFFICERIDENT$116);
            }
            target.set(salesOfficerIdent);
        }
    }
    
    /**
     * Unsets the "SalesOfficerIdent" element
     */
    public void unsetSalesOfficerIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SALESOFFICERIDENT$116, 0);
        }
    }
    
    /**
     * Gets the "FacilityIdent" element
     */
    public java.lang.String getFacilityIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FACILITYIDENT$118, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FacilityIdent" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetFacilityIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(FACILITYIDENT$118, 0);
            return target;
        }
    }
    
    /**
     * True if has "FacilityIdent" element
     */
    public boolean isSetFacilityIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FACILITYIDENT$118) != 0;
        }
    }
    
    /**
     * Sets the "FacilityIdent" element
     */
    public void setFacilityIdent(java.lang.String facilityIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FACILITYIDENT$118, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FACILITYIDENT$118);
            }
            target.setStringValue(facilityIdent);
        }
    }
    
    /**
     * Sets (as xml) the "FacilityIdent" element
     */
    public void xsetFacilityIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type facilityIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(FACILITYIDENT$118, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(FACILITYIDENT$118);
            }
            target.set(facilityIdent);
        }
    }
    
    /**
     * Unsets the "FacilityIdent" element
     */
    public void unsetFacilityIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FACILITYIDENT$118, 0);
        }
    }
    
    /**
     * Gets the "CountryRiskCode" element
     */
    public java.lang.String getCountryRiskCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRYRISKCODE$120, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CountryRiskCode" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C40Type xgetCountryRiskCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C40Type)get_store().find_element_user(COUNTRYRISKCODE$120, 0);
            return target;
        }
    }
    
    /**
     * True if has "CountryRiskCode" element
     */
    public boolean isSetCountryRiskCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COUNTRYRISKCODE$120) != 0;
        }
    }
    
    /**
     * Sets the "CountryRiskCode" element
     */
    public void setCountryRiskCode(java.lang.String countryRiskCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRYRISKCODE$120, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COUNTRYRISKCODE$120);
            }
            target.setStringValue(countryRiskCode);
        }
    }
    
    /**
     * Sets (as xml) the "CountryRiskCode" element
     */
    public void xsetCountryRiskCode(com.cibeg.www.esb.common.v5_5.simpletypes.C40Type countryRiskCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C40Type)get_store().find_element_user(COUNTRYRISKCODE$120, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C40Type)get_store().add_element_user(COUNTRYRISKCODE$120);
            }
            target.set(countryRiskCode);
        }
    }
    
    /**
     * Unsets the "CountryRiskCode" element
     */
    public void unsetCountryRiskCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COUNTRYRISKCODE$120, 0);
        }
    }
    
    /**
     * Gets the "LegalActionInd" element
     */
    public boolean getLegalActionInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALACTIONIND$122, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalActionInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetLegalActionInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(LEGALACTIONIND$122, 0);
            return target;
        }
    }
    
    /**
     * True if has "LegalActionInd" element
     */
    public boolean isSetLegalActionInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALACTIONIND$122) != 0;
        }
    }
    
    /**
     * Sets the "LegalActionInd" element
     */
    public void setLegalActionInd(boolean legalActionInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALACTIONIND$122, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALACTIONIND$122);
            }
            target.setBooleanValue(legalActionInd);
        }
    }
    
    /**
     * Sets (as xml) the "LegalActionInd" element
     */
    public void xsetLegalActionInd(org.apache.xmlbeans.XmlBoolean legalActionInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(LEGALACTIONIND$122, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(LEGALACTIONIND$122);
            }
            target.set(legalActionInd);
        }
    }
    
    /**
     * Unsets the "LegalActionInd" element
     */
    public void unsetLegalActionInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALACTIONIND$122, 0);
        }
    }
    
    /**
     * Gets the "LegalIssueInd" element
     */
    public boolean getLegalIssueInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALISSUEIND$124, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalIssueInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetLegalIssueInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(LEGALISSUEIND$124, 0);
            return target;
        }
    }
    
    /**
     * True if has "LegalIssueInd" element
     */
    public boolean isSetLegalIssueInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALISSUEIND$124) != 0;
        }
    }
    
    /**
     * Sets the "LegalIssueInd" element
     */
    public void setLegalIssueInd(boolean legalIssueInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALISSUEIND$124, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALISSUEIND$124);
            }
            target.setBooleanValue(legalIssueInd);
        }
    }
    
    /**
     * Sets (as xml) the "LegalIssueInd" element
     */
    public void xsetLegalIssueInd(org.apache.xmlbeans.XmlBoolean legalIssueInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(LEGALISSUEIND$124, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(LEGALISSUEIND$124);
            }
            target.set(legalIssueInd);
        }
    }
    
    /**
     * Unsets the "LegalIssueInd" element
     */
    public void unsetLegalIssueInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALISSUEIND$124, 0);
        }
    }
    
    /**
     * Gets the "OrgFacilityIdent" element
     */
    public java.lang.String getOrgFacilityIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORGFACILITYIDENT$126, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OrgFacilityIdent" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetOrgFacilityIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(ORGFACILITYIDENT$126, 0);
            return target;
        }
    }
    
    /**
     * True if has "OrgFacilityIdent" element
     */
    public boolean isSetOrgFacilityIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORGFACILITYIDENT$126) != 0;
        }
    }
    
    /**
     * Sets the "OrgFacilityIdent" element
     */
    public void setOrgFacilityIdent(java.lang.String orgFacilityIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORGFACILITYIDENT$126, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORGFACILITYIDENT$126);
            }
            target.setStringValue(orgFacilityIdent);
        }
    }
    
    /**
     * Sets (as xml) the "OrgFacilityIdent" element
     */
    public void xsetOrgFacilityIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type orgFacilityIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(ORGFACILITYIDENT$126, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(ORGFACILITYIDENT$126);
            }
            target.set(orgFacilityIdent);
        }
    }
    
    /**
     * Unsets the "OrgFacilityIdent" element
     */
    public void unsetOrgFacilityIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORGFACILITYIDENT$126, 0);
        }
    }
    
    /**
     * Gets the "GuarPartyIdent" element
     */
    public java.lang.String getGuarPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GUARPARTYIDENT$128, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "GuarPartyIdent" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetGuarPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(GUARPARTYIDENT$128, 0);
            return target;
        }
    }
    
    /**
     * True if has "GuarPartyIdent" element
     */
    public boolean isSetGuarPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GUARPARTYIDENT$128) != 0;
        }
    }
    
    /**
     * Sets the "GuarPartyIdent" element
     */
    public void setGuarPartyIdent(java.lang.String guarPartyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GUARPARTYIDENT$128, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GUARPARTYIDENT$128);
            }
            target.setStringValue(guarPartyIdent);
        }
    }
    
    /**
     * Sets (as xml) the "GuarPartyIdent" element
     */
    public void xsetGuarPartyIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type guarPartyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(GUARPARTYIDENT$128, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(GUARPARTYIDENT$128);
            }
            target.set(guarPartyIdent);
        }
    }
    
    /**
     * Unsets the "GuarPartyIdent" element
     */
    public void unsetGuarPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GUARPARTYIDENT$128, 0);
        }
    }
    
    /**
     * Gets the "RoundingRuleIdent" element
     */
    public java.lang.String getRoundingRuleIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ROUNDINGRULEIDENT$130, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RoundingRuleIdent" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetRoundingRuleIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(ROUNDINGRULEIDENT$130, 0);
            return target;
        }
    }
    
    /**
     * True if has "RoundingRuleIdent" element
     */
    public boolean isSetRoundingRuleIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ROUNDINGRULEIDENT$130) != 0;
        }
    }
    
    /**
     * Sets the "RoundingRuleIdent" element
     */
    public void setRoundingRuleIdent(java.lang.String roundingRuleIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ROUNDINGRULEIDENT$130, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ROUNDINGRULEIDENT$130);
            }
            target.setStringValue(roundingRuleIdent);
        }
    }
    
    /**
     * Sets (as xml) the "RoundingRuleIdent" element
     */
    public void xsetRoundingRuleIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type roundingRuleIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(ROUNDINGRULEIDENT$130, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(ROUNDINGRULEIDENT$130);
            }
            target.set(roundingRuleIdent);
        }
    }
    
    /**
     * Unsets the "RoundingRuleIdent" element
     */
    public void unsetRoundingRuleIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ROUNDINGRULEIDENT$130, 0);
        }
    }
    
    /**
     * Gets the "BeneficiaryBankData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BeneficiaryBankDataType getBeneficiaryBankData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BeneficiaryBankDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BeneficiaryBankDataType)get_store().find_element_user(BENEFICIARYBANKDATA$132, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "BeneficiaryBankData" element
     */
    public boolean isSetBeneficiaryBankData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BENEFICIARYBANKDATA$132) != 0;
        }
    }
    
    /**
     * Sets the "BeneficiaryBankData" element
     */
    public void setBeneficiaryBankData(com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BeneficiaryBankDataType beneficiaryBankData)
    {
        generatedSetterHelperImpl(beneficiaryBankData, BENEFICIARYBANKDATA$132, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "BeneficiaryBankData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BeneficiaryBankDataType addNewBeneficiaryBankData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BeneficiaryBankDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BeneficiaryBankDataType)get_store().add_element_user(BENEFICIARYBANKDATA$132);
            return target;
        }
    }
    
    /**
     * Unsets the "BeneficiaryBankData" element
     */
    public void unsetBeneficiaryBankData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BENEFICIARYBANKDATA$132, 0);
        }
    }
    
    /**
     * Gets the "BankToBankInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BankToBankInfoType getBankToBankInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BankToBankInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BankToBankInfoType)get_store().find_element_user(BANKTOBANKINFO$134, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "BankToBankInfo" element
     */
    public boolean isSetBankToBankInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BANKTOBANKINFO$134) != 0;
        }
    }
    
    /**
     * Sets the "BankToBankInfo" element
     */
    public void setBankToBankInfo(com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BankToBankInfoType bankToBankInfo)
    {
        generatedSetterHelperImpl(bankToBankInfo, BANKTOBANKINFO$134, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "BankToBankInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BankToBankInfoType addNewBankToBankInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BankToBankInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BankToBankInfoType)get_store().add_element_user(BANKTOBANKINFO$134);
            return target;
        }
    }
    
    /**
     * Unsets the "BankToBankInfo" element
     */
    public void unsetBankToBankInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BANKTOBANKINFO$134, 0);
        }
    }
    
    /**
     * Gets the "PrincLiqAcct" element
     */
    public java.lang.String getPrincLiqAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRINCLIQACCT$136, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PrincLiqAcct" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetPrincLiqAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(PRINCLIQACCT$136, 0);
            return target;
        }
    }
    
    /**
     * True if has "PrincLiqAcct" element
     */
    public boolean isSetPrincLiqAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRINCLIQACCT$136) != 0;
        }
    }
    
    /**
     * Sets the "PrincLiqAcct" element
     */
    public void setPrincLiqAcct(java.lang.String princLiqAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRINCLIQACCT$136, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRINCLIQACCT$136);
            }
            target.setStringValue(princLiqAcct);
        }
    }
    
    /**
     * Sets (as xml) the "PrincLiqAcct" element
     */
    public void xsetPrincLiqAcct(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type princLiqAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(PRINCLIQACCT$136, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(PRINCLIQACCT$136);
            }
            target.set(princLiqAcct);
        }
    }
    
    /**
     * Unsets the "PrincLiqAcct" element
     */
    public void unsetPrincLiqAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRINCLIQACCT$136, 0);
        }
    }
    
    /**
     * Gets the "InterestLiqAcct" element
     */
    public java.lang.String getInterestLiqAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERESTLIQACCT$138, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InterestLiqAcct" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetInterestLiqAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(INTERESTLIQACCT$138, 0);
            return target;
        }
    }
    
    /**
     * True if has "InterestLiqAcct" element
     */
    public boolean isSetInterestLiqAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTERESTLIQACCT$138) != 0;
        }
    }
    
    /**
     * Sets the "InterestLiqAcct" element
     */
    public void setInterestLiqAcct(java.lang.String interestLiqAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERESTLIQACCT$138, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTERESTLIQACCT$138);
            }
            target.setStringValue(interestLiqAcct);
        }
    }
    
    /**
     * Sets (as xml) the "InterestLiqAcct" element
     */
    public void xsetInterestLiqAcct(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type interestLiqAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(INTERESTLIQACCT$138, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(INTERESTLIQACCT$138);
            }
            target.set(interestLiqAcct);
        }
    }
    
    /**
     * Unsets the "InterestLiqAcct" element
     */
    public void unsetInterestLiqAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTERESTLIQACCT$138, 0);
        }
    }
    
    /**
     * Gets the "ChargeLiqAcct" element
     */
    public java.lang.String getChargeLiqAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGELIQACCT$140, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChargeLiqAcct" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetChargeLiqAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(CHARGELIQACCT$140, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChargeLiqAcct" element
     */
    public boolean isSetChargeLiqAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGELIQACCT$140) != 0;
        }
    }
    
    /**
     * Sets the "ChargeLiqAcct" element
     */
    public void setChargeLiqAcct(java.lang.String chargeLiqAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGELIQACCT$140, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGELIQACCT$140);
            }
            target.setStringValue(chargeLiqAcct);
        }
    }
    
    /**
     * Sets (as xml) the "ChargeLiqAcct" element
     */
    public void xsetChargeLiqAcct(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type chargeLiqAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(CHARGELIQACCT$140, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(CHARGELIQACCT$140);
            }
            target.set(chargeLiqAcct);
        }
    }
    
    /**
     * Unsets the "ChargeLiqAcct" element
     */
    public void unsetChargeLiqAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGELIQACCT$140, 0);
        }
    }
    
    /**
     * Gets the "CommLiqAcct" element
     */
    public java.lang.String getCommLiqAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMLIQACCT$142, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CommLiqAcct" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetCommLiqAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(COMMLIQACCT$142, 0);
            return target;
        }
    }
    
    /**
     * True if has "CommLiqAcct" element
     */
    public boolean isSetCommLiqAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMLIQACCT$142) != 0;
        }
    }
    
    /**
     * Sets the "CommLiqAcct" element
     */
    public void setCommLiqAcct(java.lang.String commLiqAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMLIQACCT$142, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMLIQACCT$142);
            }
            target.setStringValue(commLiqAcct);
        }
    }
    
    /**
     * Sets (as xml) the "CommLiqAcct" element
     */
    public void xsetCommLiqAcct(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type commLiqAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(COMMLIQACCT$142, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(COMMLIQACCT$142);
            }
            target.set(commLiqAcct);
        }
    }
    
    /**
     * Unsets the "CommLiqAcct" element
     */
    public void unsetCommLiqAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMLIQACCT$142, 0);
        }
    }
    
    /**
     * Gets the "FeeAcct" element
     */
    public java.lang.String getFeeAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FEEACCT$144, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FeeAcct" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetFeeAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(FEEACCT$144, 0);
            return target;
        }
    }
    
    /**
     * True if has "FeeAcct" element
     */
    public boolean isSetFeeAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FEEACCT$144) != 0;
        }
    }
    
    /**
     * Sets the "FeeAcct" element
     */
    public void setFeeAcct(java.lang.String feeAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FEEACCT$144, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FEEACCT$144);
            }
            target.setStringValue(feeAcct);
        }
    }
    
    /**
     * Sets (as xml) the "FeeAcct" element
     */
    public void xsetFeeAcct(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type feeAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(FEEACCT$144, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(FEEACCT$144);
            }
            target.set(feeAcct);
        }
    }
    
    /**
     * Unsets the "FeeAcct" element
     */
    public void unsetFeeAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FEEACCT$144, 0);
        }
    }
    
    /**
     * Gets the "LiqMode" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.InitialLiquidationModeOpenEnumType.Enum getLiqMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIQMODE$146, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v5_5.enums.InitialLiquidationModeOpenEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "LiqMode" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.InitialLiquidationModeOpenEnumType xgetLiqMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.InitialLiquidationModeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.InitialLiquidationModeOpenEnumType)get_store().find_element_user(LIQMODE$146, 0);
            return target;
        }
    }
    
    /**
     * True if has "LiqMode" element
     */
    public boolean isSetLiqMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LIQMODE$146) != 0;
        }
    }
    
    /**
     * Sets the "LiqMode" element
     */
    public void setLiqMode(com.cibeg.www.esb.common.v5_5.enums.InitialLiquidationModeOpenEnumType.Enum liqMode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIQMODE$146, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LIQMODE$146);
            }
            target.setEnumValue(liqMode);
        }
    }
    
    /**
     * Sets (as xml) the "LiqMode" element
     */
    public void xsetLiqMode(com.cibeg.www.esb.common.v5_5.enums.InitialLiquidationModeOpenEnumType liqMode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.InitialLiquidationModeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.InitialLiquidationModeOpenEnumType)get_store().find_element_user(LIQMODE$146, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.InitialLiquidationModeOpenEnumType)get_store().add_element_user(LIQMODE$146);
            }
            target.set(liqMode);
        }
    }
    
    /**
     * Unsets the "LiqMode" element
     */
    public void unsetLiqMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LIQMODE$146, 0);
        }
    }
    
    /**
     * Gets the "Interest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType getInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType)get_store().find_element_user(INTEREST$148, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Interest" element
     */
    public boolean isSetInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTEREST$148) != 0;
        }
    }
    
    /**
     * Sets the "Interest" element
     */
    public void setInterest(com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType interest)
    {
        generatedSetterHelperImpl(interest, INTEREST$148, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Interest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType addNewInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType)get_store().add_element_user(INTEREST$148);
            return target;
        }
    }
    
    /**
     * Unsets the "Interest" element
     */
    public void unsetInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTEREST$148, 0);
        }
    }
    
    /**
     * Gets array of all "Charge" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType[] getChargeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CHARGE$150, targetList);
            com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType[] result = new com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Charge" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType getChargeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType)get_store().find_element_user(CHARGE$150, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Charge" element
     */
    public int sizeOfChargeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGE$150);
        }
    }
    
    /**
     * Sets array of all "Charge" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setChargeArray(com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType[] chargeArray)
    {
        check_orphaned();
        arraySetterHelper(chargeArray, CHARGE$150);
    }
    
    /**
     * Sets ith "Charge" element
     */
    public void setChargeArray(int i, com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType charge)
    {
        generatedSetterHelperImpl(charge, CHARGE$150, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Charge" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType insertNewCharge(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType)get_store().insert_element_user(CHARGE$150, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Charge" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType addNewCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType)get_store().add_element_user(CHARGE$150);
            return target;
        }
    }
    
    /**
     * Removes the ith "Charge" element
     */
    public void removeCharge(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGE$150, i);
        }
    }
    
    /**
     * Gets the "Commission" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CommissionType getCommission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CommissionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CommissionType)get_store().find_element_user(COMMISSION$152, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Commission" element
     */
    public boolean isSetCommission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMISSION$152) != 0;
        }
    }
    
    /**
     * Sets the "Commission" element
     */
    public void setCommission(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CommissionType commission)
    {
        generatedSetterHelperImpl(commission, COMMISSION$152, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Commission" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CommissionType addNewCommission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CommissionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CommissionType)get_store().add_element_user(COMMISSION$152);
            return target;
        }
    }
    
    /**
     * Unsets the "Commission" element
     */
    public void unsetCommission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMISSION$152, 0);
        }
    }
    
    /**
     * Gets the "CreditProdScheduleInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdScheduleInfoDetailsType getCreditProdScheduleInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdScheduleInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdScheduleInfoDetailsType)get_store().find_element_user(CREDITPRODSCHEDULEINFODETAILS$154, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CreditProdScheduleInfoDetails" element
     */
    public boolean isSetCreditProdScheduleInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITPRODSCHEDULEINFODETAILS$154) != 0;
        }
    }
    
    /**
     * Sets the "CreditProdScheduleInfoDetails" element
     */
    public void setCreditProdScheduleInfoDetails(com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdScheduleInfoDetailsType creditProdScheduleInfoDetails)
    {
        generatedSetterHelperImpl(creditProdScheduleInfoDetails, CREDITPRODSCHEDULEINFODETAILS$154, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CreditProdScheduleInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdScheduleInfoDetailsType addNewCreditProdScheduleInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdScheduleInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdScheduleInfoDetailsType)get_store().add_element_user(CREDITPRODSCHEDULEINFODETAILS$154);
            return target;
        }
    }
    
    /**
     * Unsets the "CreditProdScheduleInfoDetails" element
     */
    public void unsetCreditProdScheduleInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITPRODSCHEDULEINFODETAILS$154, 0);
        }
    }
    
    /**
     * Gets the "AthStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.AuthorizationStatusType getAthStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.AuthorizationStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.AuthorizationStatusType)get_store().find_element_user(ATHSTATUS$156, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AthStatus" element
     */
    public boolean isSetAthStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ATHSTATUS$156) != 0;
        }
    }
    
    /**
     * Sets the "AthStatus" element
     */
    public void setAthStatus(com.cibeg.www.esb.financial.objects.v5_5.commontypes.AuthorizationStatusType athStatus)
    {
        generatedSetterHelperImpl(athStatus, ATHSTATUS$156, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AthStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.AuthorizationStatusType addNewAthStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.AuthorizationStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.AuthorizationStatusType)get_store().add_element_user(ATHSTATUS$156);
            return target;
        }
    }
    
    /**
     * Unsets the "AthStatus" element
     */
    public void unsetAthStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ATHSTATUS$156, 0);
        }
    }
    
    /**
     * Gets the "PiRateInd" element
     */
    public boolean getPiRateInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PIRATEIND$158, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "PiRateInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetPiRateInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(PIRATEIND$158, 0);
            return target;
        }
    }
    
    /**
     * True if has "PiRateInd" element
     */
    public boolean isSetPiRateInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PIRATEIND$158) != 0;
        }
    }
    
    /**
     * Sets the "PiRateInd" element
     */
    public void setPiRateInd(boolean piRateInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PIRATEIND$158, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PIRATEIND$158);
            }
            target.setBooleanValue(piRateInd);
        }
    }
    
    /**
     * Sets (as xml) the "PiRateInd" element
     */
    public void xsetPiRateInd(org.apache.xmlbeans.XmlBoolean piRateInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(PIRATEIND$158, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(PIRATEIND$158);
            }
            target.set(piRateInd);
        }
    }
    
    /**
     * Unsets the "PiRateInd" element
     */
    public void unsetPiRateInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PIRATEIND$158, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHID$160, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetBranchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(BRANCHID$160, 0);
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
            return get_store().count_elements(BRANCHID$160) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHID$160, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHID$160);
            }
            target.setStringValue(branchId);
        }
    }
    
    /**
     * Sets (as xml) the "BranchId" element
     */
    public void xsetBranchId(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type branchId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(BRANCHID$160, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(BRANCHID$160);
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
            get_store().remove_element(BRANCHID$160, 0);
        }
    }
    
    /**
     * Gets the "BuyerCode" element
     */
    public java.lang.String getBuyerCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUYERCODE$162, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BuyerCode" element
     */
    public org.apache.xmlbeans.XmlString xgetBuyerCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BUYERCODE$162, 0);
            return target;
        }
    }
    
    /**
     * True if has "BuyerCode" element
     */
    public boolean isSetBuyerCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BUYERCODE$162) != 0;
        }
    }
    
    /**
     * Sets the "BuyerCode" element
     */
    public void setBuyerCode(java.lang.String buyerCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUYERCODE$162, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BUYERCODE$162);
            }
            target.setStringValue(buyerCode);
        }
    }
    
    /**
     * Sets (as xml) the "BuyerCode" element
     */
    public void xsetBuyerCode(org.apache.xmlbeans.XmlString buyerCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BUYERCODE$162, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BUYERCODE$162);
            }
            target.set(buyerCode);
        }
    }
    
    /**
     * Unsets the "BuyerCode" element
     */
    public void unsetBuyerCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BUYERCODE$162, 0);
        }
    }
    
    /**
     * Gets the "SupportAmt" element
     */
    public java.lang.String getSupportAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUPPORTAMT$164, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SupportAmt" element
     */
    public org.apache.xmlbeans.XmlString xgetSupportAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SUPPORTAMT$164, 0);
            return target;
        }
    }
    
    /**
     * True if has "SupportAmt" element
     */
    public boolean isSetSupportAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SUPPORTAMT$164) != 0;
        }
    }
    
    /**
     * Sets the "SupportAmt" element
     */
    public void setSupportAmt(java.lang.String supportAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUPPORTAMT$164, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUPPORTAMT$164);
            }
            target.setStringValue(supportAmt);
        }
    }
    
    /**
     * Sets (as xml) the "SupportAmt" element
     */
    public void xsetSupportAmt(org.apache.xmlbeans.XmlString supportAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SUPPORTAMT$164, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SUPPORTAMT$164);
            }
            target.set(supportAmt);
        }
    }
    
    /**
     * Unsets the "SupportAmt" element
     */
    public void unsetSupportAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SUPPORTAMT$164, 0);
        }
    }
    
    /**
     * Gets the "SupportTenor" element
     */
    public java.lang.String getSupportTenor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUPPORTTENOR$166, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SupportTenor" element
     */
    public org.apache.xmlbeans.XmlString xgetSupportTenor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SUPPORTTENOR$166, 0);
            return target;
        }
    }
    
    /**
     * True if has "SupportTenor" element
     */
    public boolean isSetSupportTenor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SUPPORTTENOR$166) != 0;
        }
    }
    
    /**
     * Sets the "SupportTenor" element
     */
    public void setSupportTenor(java.lang.String supportTenor)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUPPORTTENOR$166, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUPPORTTENOR$166);
            }
            target.setStringValue(supportTenor);
        }
    }
    
    /**
     * Sets (as xml) the "SupportTenor" element
     */
    public void xsetSupportTenor(org.apache.xmlbeans.XmlString supportTenor)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SUPPORTTENOR$166, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SUPPORTTENOR$166);
            }
            target.set(supportTenor);
        }
    }
    
    /**
     * Unsets the "SupportTenor" element
     */
    public void unsetSupportTenor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SUPPORTTENOR$166, 0);
        }
    }
    
    /**
     * Gets the "InterestOffAcct" element
     */
    public java.lang.String getInterestOffAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERESTOFFACCT$168, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InterestOffAcct" element
     */
    public org.apache.xmlbeans.XmlString xgetInterestOffAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INTERESTOFFACCT$168, 0);
            return target;
        }
    }
    
    /**
     * True if has "InterestOffAcct" element
     */
    public boolean isSetInterestOffAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTERESTOFFACCT$168) != 0;
        }
    }
    
    /**
     * Sets the "InterestOffAcct" element
     */
    public void setInterestOffAcct(java.lang.String interestOffAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERESTOFFACCT$168, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTERESTOFFACCT$168);
            }
            target.setStringValue(interestOffAcct);
        }
    }
    
    /**
     * Sets (as xml) the "InterestOffAcct" element
     */
    public void xsetInterestOffAcct(org.apache.xmlbeans.XmlString interestOffAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INTERESTOFFACCT$168, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(INTERESTOFFACCT$168);
            }
            target.set(interestOffAcct);
        }
    }
    
    /**
     * Unsets the "InterestOffAcct" element
     */
    public void unsetInterestOffAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTERESTOFFACCT$168, 0);
        }
    }
    
    /**
     * Gets the "PrincipleOffAcct" element
     */
    public java.lang.String getPrincipleOffAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRINCIPLEOFFACCT$170, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PrincipleOffAcct" element
     */
    public org.apache.xmlbeans.XmlString xgetPrincipleOffAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PRINCIPLEOFFACCT$170, 0);
            return target;
        }
    }
    
    /**
     * True if has "PrincipleOffAcct" element
     */
    public boolean isSetPrincipleOffAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRINCIPLEOFFACCT$170) != 0;
        }
    }
    
    /**
     * Sets the "PrincipleOffAcct" element
     */
    public void setPrincipleOffAcct(java.lang.String principleOffAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRINCIPLEOFFACCT$170, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRINCIPLEOFFACCT$170);
            }
            target.setStringValue(principleOffAcct);
        }
    }
    
    /**
     * Sets (as xml) the "PrincipleOffAcct" element
     */
    public void xsetPrincipleOffAcct(org.apache.xmlbeans.XmlString principleOffAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PRINCIPLEOFFACCT$170, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PRINCIPLEOFFACCT$170);
            }
            target.set(principleOffAcct);
        }
    }
    
    /**
     * Unsets the "PrincipleOffAcct" element
     */
    public void unsetPrincipleOffAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRINCIPLEOFFACCT$170, 0);
        }
    }
    
    /**
     * Gets the "ChannelInfo" element
     */
    public java.lang.String getChannelInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHANNELINFO$172, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChannelInfo" element
     */
    public org.apache.xmlbeans.XmlString xgetChannelInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHANNELINFO$172, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChannelInfo" element
     */
    public boolean isSetChannelInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHANNELINFO$172) != 0;
        }
    }
    
    /**
     * Sets the "ChannelInfo" element
     */
    public void setChannelInfo(java.lang.String channelInfo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHANNELINFO$172, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHANNELINFO$172);
            }
            target.setStringValue(channelInfo);
        }
    }
    
    /**
     * Sets (as xml) the "ChannelInfo" element
     */
    public void xsetChannelInfo(org.apache.xmlbeans.XmlString channelInfo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHANNELINFO$172, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CHANNELINFO$172);
            }
            target.set(channelInfo);
        }
    }
    
    /**
     * Unsets the "ChannelInfo" element
     */
    public void unsetChannelInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHANNELINFO$172, 0);
        }
    }
}
