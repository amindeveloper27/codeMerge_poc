/*
 * XML Type:  CardsInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML CardsInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class CardsInfoDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType
{
    private static final long serialVersionUID = 1L;
    
    public CardsInfoDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDPARTYIDENT$0 = 
        new javax.xml.namespace.QName("", "CardPartyIdent");
    private static final javax.xml.namespace.QName CARDIDENT$2 = 
        new javax.xml.namespace.QName("", "CardIdent");
    private static final javax.xml.namespace.QName BRAND$4 = 
        new javax.xml.namespace.QName("", "Brand");
    private static final javax.xml.namespace.QName OWNERPARTY$6 = 
        new javax.xml.namespace.QName("", "OwnerParty");
    private static final javax.xml.namespace.QName CARDHOLDERNAME$8 = 
        new javax.xml.namespace.QName("", "CardHolderName");
    private static final javax.xml.namespace.QName EMBOSSNAME$10 = 
        new javax.xml.namespace.QName("", "EmbossName");
    private static final javax.xml.namespace.QName EMBOSSNAME2$12 = 
        new javax.xml.namespace.QName("", "EmbossName2");
    private static final javax.xml.namespace.QName AFFINITYNAME$14 = 
        new javax.xml.namespace.QName("", "AffinityName");
    private static final javax.xml.namespace.QName ACCTNUM$16 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v7.0/commontypes", "AcctNum");
    private static final javax.xml.namespace.QName SMSNOTIFYPHONE$18 = 
        new javax.xml.namespace.QName("", "SMSNotifyPhone");
    private static final javax.xml.namespace.QName CARDCUR$20 = 
        new javax.xml.namespace.QName("", "CardCur");
    private static final javax.xml.namespace.QName RELATEDACCOUNTS$22 = 
        new javax.xml.namespace.QName("", "RelatedAccounts");
    private static final javax.xml.namespace.QName PAYMENTMETH$24 = 
        new javax.xml.namespace.QName("", "PaymentMeth");
    private static final javax.xml.namespace.QName STARTDTFORDIERCTDEBIT$26 = 
        new javax.xml.namespace.QName("", "StartDtForDierctDebit");
    private static final javax.xml.namespace.QName ENDDTFORDIERCTDEB$28 = 
        new javax.xml.namespace.QName("", "EndDtForDierctDeb");
    private static final javax.xml.namespace.QName FIXEDAMT$30 = 
        new javax.xml.namespace.QName("", "FixedAmt");
    private static final javax.xml.namespace.QName IBAN$32 = 
        new javax.xml.namespace.QName("", "IBAN");
    private static final javax.xml.namespace.QName BANKIDENTCODE$34 = 
        new javax.xml.namespace.QName("", "BankIdentCode");
    private static final javax.xml.namespace.QName WITHDRAWALDAY$36 = 
        new javax.xml.namespace.QName("", "WithdrawalDay");
    private static final javax.xml.namespace.QName DIRECTDEBITPAYERNUM$38 = 
        new javax.xml.namespace.QName("", "DirectDebitPayerNum");
    private static final javax.xml.namespace.QName MANDATESTATUS$40 = 
        new javax.xml.namespace.QName("", "MandateStatus");
    private static final javax.xml.namespace.QName DTLATESTSTATUSCHANGE$42 = 
        new javax.xml.namespace.QName("", "DtLatestStatusChange");
    private static final javax.xml.namespace.QName ONHOLDUNTILDT$44 = 
        new javax.xml.namespace.QName("", "OnHoldUntilDt");
    private static final javax.xml.namespace.QName CARDSTATUS$46 = 
        new javax.xml.namespace.QName("", "CardStatus");
    private static final javax.xml.namespace.QName CARDSTATUSDESC$48 = 
        new javax.xml.namespace.QName("", "CardStatusDesc");
    private static final javax.xml.namespace.QName STOPCODE$50 = 
        new javax.xml.namespace.QName("", "StopCode");
    private static final javax.xml.namespace.QName CARDPIN$52 = 
        new javax.xml.namespace.QName("", "CardPIN");
    private static final javax.xml.namespace.QName CARDCATEGORY$54 = 
        new javax.xml.namespace.QName("", "CardCategory");
    private static final javax.xml.namespace.QName CARDBRANCH$56 = 
        new javax.xml.namespace.QName("", "CardBranch");
    private static final javax.xml.namespace.QName ISSUEDT$58 = 
        new javax.xml.namespace.QName("", "IssueDt");
    private static final javax.xml.namespace.QName EXPDT$60 = 
        new javax.xml.namespace.QName("", "ExpDt");
    private static final javax.xml.namespace.QName ARREARS$62 = 
        new javax.xml.namespace.QName("", "Arrears");
    private static final javax.xml.namespace.QName ARREARSTYPE$64 = 
        new javax.xml.namespace.QName("", "ArrearsType");
    private static final javax.xml.namespace.QName LATESTLETTER$66 = 
        new javax.xml.namespace.QName("", "LatestLetter");
    private static final javax.xml.namespace.QName DTLATESTLETTER$68 = 
        new javax.xml.namespace.QName("", "DtLatestLetter");
    private static final javax.xml.namespace.QName OVERRIDECODE$70 = 
        new javax.xml.namespace.QName("", "OverrideCode");
    private static final javax.xml.namespace.QName OVERRIDECODEDT$72 = 
        new javax.xml.namespace.QName("", "OverrideCodeDt");
    private static final javax.xml.namespace.QName LASTUPDATEDT$74 = 
        new javax.xml.namespace.QName("", "LastUpdateDt");
    private static final javax.xml.namespace.QName DEFAULTNOTICEDT$76 = 
        new javax.xml.namespace.QName("", "DefaultNoticeDt");
    private static final javax.xml.namespace.QName NXTREVIEWDT$78 = 
        new javax.xml.namespace.QName("", "NxtReviewDt");
    private static final javax.xml.namespace.QName COLLECTIONAGENCYID$80 = 
        new javax.xml.namespace.QName("", "CollectionAgencyId");
    private static final javax.xml.namespace.QName STMTPRINTINGOVERRIDE$82 = 
        new javax.xml.namespace.QName("", "StmtPrintingOverride");
    private static final javax.xml.namespace.QName CARDRENEWALOVERRIDE$84 = 
        new javax.xml.namespace.QName("", "CardRenewalOverride");
    private static final javax.xml.namespace.QName AUTHOVERRIDE$86 = 
        new javax.xml.namespace.QName("", "AuthOverride");
    private static final javax.xml.namespace.QName ANNUALFEEEXEMP$88 = 
        new javax.xml.namespace.QName("", "AnnualFeeExemp");
    private static final javax.xml.namespace.QName ADDITIONALSVCFEEEXEMP$90 = 
        new javax.xml.namespace.QName("", "AdditionalSvcFeeExemp");
    private static final javax.xml.namespace.QName INTERESTACCRUALSTOP$92 = 
        new javax.xml.namespace.QName("", "InterestAccrualStop");
    private static final javax.xml.namespace.QName INTERESTACCRUALREINSTATEMENTMODEL$94 = 
        new javax.xml.namespace.QName("", "InterestAccrualReinstatementModel");
    private static final javax.xml.namespace.QName PREVOVERRIDECODE$96 = 
        new javax.xml.namespace.QName("", "PrevOverrideCode");
    private static final javax.xml.namespace.QName OVERLIMIT$98 = 
        new javax.xml.namespace.QName("", "OverLimit");
    private static final javax.xml.namespace.QName NEXTISSUEDT$100 = 
        new javax.xml.namespace.QName("", "NextIssueDt");
    private static final javax.xml.namespace.QName AUTOREISSUE$102 = 
        new javax.xml.namespace.QName("", "AutoReissue");
    private static final javax.xml.namespace.QName AUTOREPLACEMENT$104 = 
        new javax.xml.namespace.QName("", "AutoReplacement");
    private static final javax.xml.namespace.QName REPLACEMENTDT$106 = 
        new javax.xml.namespace.QName("", "ReplacementDt");
    private static final javax.xml.namespace.QName NONREISSUERSN$108 = 
        new javax.xml.namespace.QName("", "NonReissueRsn");
    private static final javax.xml.namespace.QName ACTIVATIONIND$110 = 
        new javax.xml.namespace.QName("", "ActivationInd");
    private static final javax.xml.namespace.QName ACTIVATIONMETH$112 = 
        new javax.xml.namespace.QName("", "ActivationMeth");
    private static final javax.xml.namespace.QName ACTIVATIONDT$114 = 
        new javax.xml.namespace.QName("", "ActivationDt");
    private static final javax.xml.namespace.QName CARDTRNLIMIT$116 = 
        new javax.xml.namespace.QName("", "CardTrnLimit");
    private static final javax.xml.namespace.QName TOTALLIMIT$118 = 
        new javax.xml.namespace.QName("", "TotalLimit");
    private static final javax.xml.namespace.QName AVAILCRED$120 = 
        new javax.xml.namespace.QName("", "AvailCred");
    private static final javax.xml.namespace.QName TOTALCASHLIMIT$122 = 
        new javax.xml.namespace.QName("", "TotalCashLimit");
    private static final javax.xml.namespace.QName AVAILCASH$124 = 
        new javax.xml.namespace.QName("", "AvailCash");
    private static final javax.xml.namespace.QName CARDBAL$126 = 
        new javax.xml.namespace.QName("", "CardBal");
    private static final javax.xml.namespace.QName NEXTPAYMENTDUEDT$128 = 
        new javax.xml.namespace.QName("", "nextPaymentDueDt");
    private static final javax.xml.namespace.QName LASTSTATEMENTBALANCE$130 = 
        new javax.xml.namespace.QName("", "LastStatementBalance");
    private static final javax.xml.namespace.QName CARDTYPE$132 = 
        new javax.xml.namespace.QName("", "CardType");
    private static final javax.xml.namespace.QName LASTTRNDT$134 = 
        new javax.xml.namespace.QName("", "LastTrnDt");
    private static final javax.xml.namespace.QName DUEAMT$136 = 
        new javax.xml.namespace.QName("", "DueAmt");
    private static final javax.xml.namespace.QName INSTALLMENTPERCENT$138 = 
        new javax.xml.namespace.QName("", "InstallmentPercent");
    private static final javax.xml.namespace.QName CARDPRODTYPE$140 = 
        new javax.xml.namespace.QName("", "CardProdType");
    private static final javax.xml.namespace.QName CHARGEDT$142 = 
        new javax.xml.namespace.QName("", "ChargeDt");
    private static final javax.xml.namespace.QName BIRTHDT$144 = 
        new javax.xml.namespace.QName("", "BirthDt");
    private static final javax.xml.namespace.QName LEGALIDENT$146 = 
        new javax.xml.namespace.QName("", "LegalIdent");
    private static final javax.xml.namespace.QName MAILINGADDR$148 = 
        new javax.xml.namespace.QName("", "MailingAddr");
    private static final javax.xml.namespace.QName RESIDENCEADDR$150 = 
        new javax.xml.namespace.QName("", "ResidenceAddr");
    private static final javax.xml.namespace.QName CONTACTINFO$152 = 
        new javax.xml.namespace.QName("", "ContactInfo");
    private static final javax.xml.namespace.QName CARDNUMMASK$154 = 
        new javax.xml.namespace.QName("", "CardNumMask");
    private static final javax.xml.namespace.QName NEWCARDUSE$156 = 
        new javax.xml.namespace.QName("", "NewCardUse");
    private static final javax.xml.namespace.QName REMAININGDUEAMT$158 = 
        new javax.xml.namespace.QName("", "RemainingDueAmt");
    private static final javax.xml.namespace.QName LASTPAYMENTINFO$160 = 
        new javax.xml.namespace.QName("", "LastPaymentInfo");
    private static final javax.xml.namespace.QName APPLICATIONORIGIN$162 = 
        new javax.xml.namespace.QName("", "ApplicationOrigin");
    private static final javax.xml.namespace.QName ARREARSAMT$164 = 
        new javax.xml.namespace.QName("", "ArrearsAmt");
    private static final javax.xml.namespace.QName AGREEMENTSTATUS$166 = 
        new javax.xml.namespace.QName("", "AgreementStatus");
    private static final javax.xml.namespace.QName CLOSINGDT$168 = 
        new javax.xml.namespace.QName("", "ClosingDt");
    private static final javax.xml.namespace.QName GROUPACCT$170 = 
        new javax.xml.namespace.QName("", "GroupAcct");
    private static final javax.xml.namespace.QName PRODUCTID$172 = 
        new javax.xml.namespace.QName("", "ProductId");
    private static final javax.xml.namespace.QName PRODUCTNAME$174 = 
        new javax.xml.namespace.QName("", "ProductName");
    private static final javax.xml.namespace.QName PROCESSINGGROUP$176 = 
        new javax.xml.namespace.QName("", "ProcessingGroup");
    private static final javax.xml.namespace.QName RTLPARTYNUM$178 = 
        new javax.xml.namespace.QName("", "RtlPartyNum");
    private static final javax.xml.namespace.QName CORPARTYNUM$180 = 
        new javax.xml.namespace.QName("", "CorPartyNum");
    private static final javax.xml.namespace.QName COAPPLICANTNUM$182 = 
        new javax.xml.namespace.QName("", "CoApplicantNum");
    private static final javax.xml.namespace.QName GUARANTORPARTY$184 = 
        new javax.xml.namespace.QName("", "GuarantorParty");
    private static final javax.xml.namespace.QName ACCOUNTAGREEMENT$186 = 
        new javax.xml.namespace.QName("", "AccountAgreement");
    private static final javax.xml.namespace.QName SVCPROVIDER$188 = 
        new javax.xml.namespace.QName("", "SvcProvider");
    private static final javax.xml.namespace.QName EMBOSSDT$190 = 
        new javax.xml.namespace.QName("", "EmbossDt");
    private static final javax.xml.namespace.QName PEXDT$192 = 
        new javax.xml.namespace.QName("", "PExDt");
    private static final javax.xml.namespace.QName CARDIND$194 = 
        new javax.xml.namespace.QName("", "CardInd");
    private static final javax.xml.namespace.QName STOPLISTDT$196 = 
        new javax.xml.namespace.QName("", "StopListDt");
    private static final javax.xml.namespace.QName LIMITIND$198 = 
        new javax.xml.namespace.QName("", "LimitInd");
    private static final javax.xml.namespace.QName ACTIVATIONLVL$200 = 
        new javax.xml.namespace.QName("", "ActivationLvl");
    private static final javax.xml.namespace.QName STOPFROMDT$202 = 
        new javax.xml.namespace.QName("", "StopFromDt");
    private static final javax.xml.namespace.QName STOPTODT$204 = 
        new javax.xml.namespace.QName("", "StopToDt");
    private static final javax.xml.namespace.QName INTLSTOP$206 = 
        new javax.xml.namespace.QName("", "IntlStop");
    private static final javax.xml.namespace.QName STOPREASONCODE$208 = 
        new javax.xml.namespace.QName("", "StopReasonCode");
    private static final javax.xml.namespace.QName ACTIONCODE$210 = 
        new javax.xml.namespace.QName("", "ActionCode");
    private static final javax.xml.namespace.QName REJECTIONCODE$212 = 
        new javax.xml.namespace.QName("", "RejectionCode");
    private static final javax.xml.namespace.QName MULTISINGLECUR$214 = 
        new javax.xml.namespace.QName("", "MultiSingleCur");
    private static final javax.xml.namespace.QName DEVCODE$216 = 
        new javax.xml.namespace.QName("", "DevCode");
    private static final javax.xml.namespace.QName BALCARRIEDFWD$218 = 
        new javax.xml.namespace.QName("", "BalCarriedFwd");
    private static final javax.xml.namespace.QName DISPUTEAMT$220 = 
        new javax.xml.namespace.QName("", "DisputeAmt");
    private static final javax.xml.namespace.QName TOTALAMTPAID$222 = 
        new javax.xml.namespace.QName("", "TotalAmtPaid");
    private static final javax.xml.namespace.QName INSTALMENTAMT$224 = 
        new javax.xml.namespace.QName("", "InstalmentAmt");
    private static final javax.xml.namespace.QName NUMOFACTIVECARDS$226 = 
        new javax.xml.namespace.QName("", "NumofActiveCards");
    private static final javax.xml.namespace.QName PREFERREDMERCHANT$228 = 
        new javax.xml.namespace.QName("", "PreferredMerchant");
    private static final javax.xml.namespace.QName PICKUPCODE$230 = 
        new javax.xml.namespace.QName("", "PickupCode");
    private static final javax.xml.namespace.QName LATESTLIMITADJ$232 = 
        new javax.xml.namespace.QName("", "LatestLimitAdj");
    private static final javax.xml.namespace.QName NEXTCARDRENEWAL$234 = 
        new javax.xml.namespace.QName("", "NextCardRenewal");
    private static final javax.xml.namespace.QName DTCHANGEACCSTS$236 = 
        new javax.xml.namespace.QName("", "DtChangeAccSts");
    private static final javax.xml.namespace.QName DTCHANGEDAGREESTS$238 = 
        new javax.xml.namespace.QName("", "DtChangedAgreeSts");
    private static final javax.xml.namespace.QName DTLATESTAUTH$240 = 
        new javax.xml.namespace.QName("", "DtLatestAuth");
    private static final javax.xml.namespace.QName APPLICATIONNUM$242 = 
        new javax.xml.namespace.QName("", "ApplicationNum");
    private static final javax.xml.namespace.QName DEFAULTANNUALFEE$244 = 
        new javax.xml.namespace.QName("", "DefaultAnnualFee");
    private static final javax.xml.namespace.QName DEFAULTEXTRACARDFEE$246 = 
        new javax.xml.namespace.QName("", "DefaultExtraCardFee");
    private static final javax.xml.namespace.QName INTERESTTOACCNUM$248 = 
        new javax.xml.namespace.QName("", "InterestToAccNum");
    private static final javax.xml.namespace.QName CHARGESTOACCNUM$250 = 
        new javax.xml.namespace.QName("", "ChargesToAccNum");
    private static final javax.xml.namespace.QName FIRSTPAYMENTDT$252 = 
        new javax.xml.namespace.QName("", "FirstPaymentDt");
    private static final javax.xml.namespace.QName SCOREPT$254 = 
        new javax.xml.namespace.QName("", "ScorePt");
    private static final javax.xml.namespace.QName APPLICATIONDECISION$256 = 
        new javax.xml.namespace.QName("", "ApplicationDecision");
    private static final javax.xml.namespace.QName RISKCODE$258 = 
        new javax.xml.namespace.QName("", "RiskCode");
    private static final javax.xml.namespace.QName CAMPAIGNNUM$260 = 
        new javax.xml.namespace.QName("", "CampaignNum");
    private static final javax.xml.namespace.QName CARDSUBACCOUNTS$262 = 
        new javax.xml.namespace.QName("", "CardSubAccounts");
    private static final javax.xml.namespace.QName BANKCLEARINGNUM$264 = 
        new javax.xml.namespace.QName("", "BankClearingNum");
    private static final javax.xml.namespace.QName AGREEMENTSTATUSDESC$266 = 
        new javax.xml.namespace.QName("", "AgreementStatusDesc");
    private static final javax.xml.namespace.QName PROCESSINGGROUPDESC$268 = 
        new javax.xml.namespace.QName("", "ProcessingGroupDesc");
    private static final javax.xml.namespace.QName REGIONCODE$270 = 
        new javax.xml.namespace.QName("", "RegionCode");
    private static final javax.xml.namespace.QName STOPCODEDESC$272 = 
        new javax.xml.namespace.QName("", "StopCodeDesc");
    private static final javax.xml.namespace.QName CARDACTIVATIONSTATUS$274 = 
        new javax.xml.namespace.QName("", "CardActivationStatus");
    private static final javax.xml.namespace.QName CARDSEGMENTCODE$276 = 
        new javax.xml.namespace.QName("", "CardSegmentCode");
    private static final javax.xml.namespace.QName CARDSEGMENTDESC$278 = 
        new javax.xml.namespace.QName("", "CardSegmentDesc");
    private static final javax.xml.namespace.QName SECUREDFLAG$280 = 
        new javax.xml.namespace.QName("", "SecuredFlag");
    private static final javax.xml.namespace.QName RISKDESC$282 = 
        new javax.xml.namespace.QName("", "RiskDesc");
    private static final javax.xml.namespace.QName STOPMARKETINGIND$284 = 
        new javax.xml.namespace.QName("", "StopMarketingInd");
    private static final javax.xml.namespace.QName STOPARREARSIND$286 = 
        new javax.xml.namespace.QName("", "StopArrearsInd");
    private static final javax.xml.namespace.QName DIRECTDEBITACCOUNT$288 = 
        new javax.xml.namespace.QName("", "DirectDebitAccount");
    private static final javax.xml.namespace.QName DIRECTDEBITPERCENTAGE$290 = 
        new javax.xml.namespace.QName("", "DirectDebitPercentage");
    private static final javax.xml.namespace.QName INTERNATIONALLIMIT$292 = 
        new javax.xml.namespace.QName("", "InternationalLimit");
    
    
    /**
     * Gets the "CardPartyIdent" element
     */
    public java.lang.String getCardPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDPARTYIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardPartyIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardPartyIdent xgetCardPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardPartyIdent target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardPartyIdent)get_store().find_element_user(CARDPARTYIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardPartyIdent" element
     */
    public boolean isSetCardPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDPARTYIDENT$0) != 0;
        }
    }
    
    /**
     * Sets the "CardPartyIdent" element
     */
    public void setCardPartyIdent(java.lang.String cardPartyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDPARTYIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDPARTYIDENT$0);
            }
            target.setStringValue(cardPartyIdent);
        }
    }
    
    /**
     * Sets (as xml) the "CardPartyIdent" element
     */
    public void xsetCardPartyIdent(com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardPartyIdent cardPartyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardPartyIdent target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardPartyIdent)get_store().find_element_user(CARDPARTYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardPartyIdent)get_store().add_element_user(CARDPARTYIDENT$0);
            }
            target.set(cardPartyIdent);
        }
    }
    
    /**
     * Unsets the "CardPartyIdent" element
     */
    public void unsetCardPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDPARTYIDENT$0, 0);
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type xgetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type)get_store().find_element_user(CARDIDENT$2, 0);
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
    public void xsetCardIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type cardIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type)get_store().find_element_user(CARDIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type)get_store().add_element_user(CARDIDENT$2);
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
     * Gets the "Brand" element
     */
    public java.lang.String getBrand()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRAND$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Brand" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.CardBrandOpenEnumType xgetBrand()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.CardBrandOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.CardBrandOpenEnumType)get_store().find_element_user(BRAND$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "Brand" element
     */
    public boolean isSetBrand()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRAND$4) != 0;
        }
    }
    
    /**
     * Sets the "Brand" element
     */
    public void setBrand(java.lang.String brand)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRAND$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRAND$4);
            }
            target.setStringValue(brand);
        }
    }
    
    /**
     * Sets (as xml) the "Brand" element
     */
    public void xsetBrand(com.cibeg.www.esb.common.v7_0.enums.CardBrandOpenEnumType brand)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.CardBrandOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.CardBrandOpenEnumType)get_store().find_element_user(BRAND$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.CardBrandOpenEnumType)get_store().add_element_user(BRAND$4);
            }
            target.set(brand);
        }
    }
    
    /**
     * Unsets the "Brand" element
     */
    public void unsetBrand()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRAND$4, 0);
        }
    }
    
    /**
     * Gets the "OwnerParty" element
     */
    public java.lang.String getOwnerParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OWNERPARTY$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OwnerParty" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType xgetOwnerParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType)get_store().find_element_user(OWNERPARTY$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "OwnerParty" element
     */
    public boolean isSetOwnerParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OWNERPARTY$6) != 0;
        }
    }
    
    /**
     * Sets the "OwnerParty" element
     */
    public void setOwnerParty(java.lang.String ownerParty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OWNERPARTY$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OWNERPARTY$6);
            }
            target.setStringValue(ownerParty);
        }
    }
    
    /**
     * Sets (as xml) the "OwnerParty" element
     */
    public void xsetOwnerParty(com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType ownerParty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType)get_store().find_element_user(OWNERPARTY$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType)get_store().add_element_user(OWNERPARTY$6);
            }
            target.set(ownerParty);
        }
    }
    
    /**
     * Unsets the "OwnerParty" element
     */
    public void unsetOwnerParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OWNERPARTY$6, 0);
        }
    }
    
    /**
     * Gets the "CardHolderName" element
     */
    public java.lang.String getCardHolderName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDHOLDERNAME$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardHolderName" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.C80Type xgetCardHolderName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C80Type)get_store().find_element_user(CARDHOLDERNAME$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardHolderName" element
     */
    public boolean isSetCardHolderName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDHOLDERNAME$8) != 0;
        }
    }
    
    /**
     * Sets the "CardHolderName" element
     */
    public void setCardHolderName(java.lang.String cardHolderName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDHOLDERNAME$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDHOLDERNAME$8);
            }
            target.setStringValue(cardHolderName);
        }
    }
    
    /**
     * Sets (as xml) the "CardHolderName" element
     */
    public void xsetCardHolderName(com.cibeg.www.esb.common.v7_0.simpletypes.C80Type cardHolderName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C80Type)get_store().find_element_user(CARDHOLDERNAME$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.C80Type)get_store().add_element_user(CARDHOLDERNAME$8);
            }
            target.set(cardHolderName);
        }
    }
    
    /**
     * Unsets the "CardHolderName" element
     */
    public void unsetCardHolderName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDHOLDERNAME$8, 0);
        }
    }
    
    /**
     * Gets the "EmbossName" element
     */
    public java.lang.String getEmbossName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMBOSSNAME$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "EmbossName" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.C80Type xgetEmbossName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C80Type)get_store().find_element_user(EMBOSSNAME$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "EmbossName" element
     */
    public boolean isSetEmbossName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMBOSSNAME$10) != 0;
        }
    }
    
    /**
     * Sets the "EmbossName" element
     */
    public void setEmbossName(java.lang.String embossName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMBOSSNAME$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMBOSSNAME$10);
            }
            target.setStringValue(embossName);
        }
    }
    
    /**
     * Sets (as xml) the "EmbossName" element
     */
    public void xsetEmbossName(com.cibeg.www.esb.common.v7_0.simpletypes.C80Type embossName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C80Type)get_store().find_element_user(EMBOSSNAME$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.C80Type)get_store().add_element_user(EMBOSSNAME$10);
            }
            target.set(embossName);
        }
    }
    
    /**
     * Unsets the "EmbossName" element
     */
    public void unsetEmbossName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMBOSSNAME$10, 0);
        }
    }
    
    /**
     * Gets the "EmbossName2" element
     */
    public java.lang.String getEmbossName2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMBOSSNAME2$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "EmbossName2" element
     */
    public org.apache.xmlbeans.XmlString xgetEmbossName2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(EMBOSSNAME2$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "EmbossName2" element
     */
    public boolean isSetEmbossName2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMBOSSNAME2$12) != 0;
        }
    }
    
    /**
     * Sets the "EmbossName2" element
     */
    public void setEmbossName2(java.lang.String embossName2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMBOSSNAME2$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMBOSSNAME2$12);
            }
            target.setStringValue(embossName2);
        }
    }
    
    /**
     * Sets (as xml) the "EmbossName2" element
     */
    public void xsetEmbossName2(org.apache.xmlbeans.XmlString embossName2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(EMBOSSNAME2$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(EMBOSSNAME2$12);
            }
            target.set(embossName2);
        }
    }
    
    /**
     * Unsets the "EmbossName2" element
     */
    public void unsetEmbossName2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMBOSSNAME2$12, 0);
        }
    }
    
    /**
     * Gets the "AffinityName" element
     */
    public java.lang.String getAffinityName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AFFINITYNAME$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AffinityName" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.C80Type xgetAffinityName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C80Type)get_store().find_element_user(AFFINITYNAME$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "AffinityName" element
     */
    public boolean isSetAffinityName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AFFINITYNAME$14) != 0;
        }
    }
    
    /**
     * Sets the "AffinityName" element
     */
    public void setAffinityName(java.lang.String affinityName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AFFINITYNAME$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AFFINITYNAME$14);
            }
            target.setStringValue(affinityName);
        }
    }
    
    /**
     * Sets (as xml) the "AffinityName" element
     */
    public void xsetAffinityName(com.cibeg.www.esb.common.v7_0.simpletypes.C80Type affinityName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C80Type)get_store().find_element_user(AFFINITYNAME$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.C80Type)get_store().add_element_user(AFFINITYNAME$14);
            }
            target.set(affinityName);
        }
    }
    
    /**
     * Unsets the "AffinityName" element
     */
    public void unsetAffinityName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AFFINITYNAME$14, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$16, 0);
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
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$16, 0);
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
            return get_store().count_elements(ACCTNUM$16) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTNUM$16);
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
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(ACCTNUM$16);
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
            get_store().remove_element(ACCTNUM$16, 0);
        }
    }
    
    /**
     * Gets the "SMSNotifyPhone" element
     */
    public java.lang.String getSMSNotifyPhone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SMSNOTIFYPHONE$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SMSNotifyPhone" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type xgetSMSNotifyPhone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type)get_store().find_element_user(SMSNOTIFYPHONE$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "SMSNotifyPhone" element
     */
    public boolean isSetSMSNotifyPhone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SMSNOTIFYPHONE$18) != 0;
        }
    }
    
    /**
     * Sets the "SMSNotifyPhone" element
     */
    public void setSMSNotifyPhone(java.lang.String smsNotifyPhone)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SMSNOTIFYPHONE$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SMSNOTIFYPHONE$18);
            }
            target.setStringValue(smsNotifyPhone);
        }
    }
    
    /**
     * Sets (as xml) the "SMSNotifyPhone" element
     */
    public void xsetSMSNotifyPhone(com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type smsNotifyPhone)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type)get_store().find_element_user(SMSNOTIFYPHONE$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type)get_store().add_element_user(SMSNOTIFYPHONE$18);
            }
            target.set(smsNotifyPhone);
        }
    }
    
    /**
     * Unsets the "SMSNotifyPhone" element
     */
    public void unsetSMSNotifyPhone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SMSNOTIFYPHONE$18, 0);
        }
    }
    
    /**
     * Gets the "CardCur" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType getCardCur()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType)get_store().find_element_user(CARDCUR$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CardCur" element
     */
    public boolean isSetCardCur()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDCUR$20) != 0;
        }
    }
    
    /**
     * Sets the "CardCur" element
     */
    public void setCardCur(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType cardCur)
    {
        generatedSetterHelperImpl(cardCur, CARDCUR$20, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CardCur" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType addNewCardCur()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType)get_store().add_element_user(CARDCUR$20);
            return target;
        }
    }
    
    /**
     * Unsets the "CardCur" element
     */
    public void unsetCardCur()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDCUR$20, 0);
        }
    }
    
    /**
     * Gets array of all "RelatedAccounts" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails[] getRelatedAccountsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(RELATEDACCOUNTS$22, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails[] result = new com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "RelatedAccounts" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails getRelatedAccountsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails)get_store().find_element_user(RELATEDACCOUNTS$22, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "RelatedAccounts" element
     */
    public int sizeOfRelatedAccountsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RELATEDACCOUNTS$22);
        }
    }
    
    /**
     * Sets array of all "RelatedAccounts" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setRelatedAccountsArray(com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails[] relatedAccountsArray)
    {
        check_orphaned();
        arraySetterHelper(relatedAccountsArray, RELATEDACCOUNTS$22);
    }
    
    /**
     * Sets ith "RelatedAccounts" element
     */
    public void setRelatedAccountsArray(int i, com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails relatedAccounts)
    {
        generatedSetterHelperImpl(relatedAccounts, RELATEDACCOUNTS$22, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "RelatedAccounts" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails insertNewRelatedAccounts(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails)get_store().insert_element_user(RELATEDACCOUNTS$22, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "RelatedAccounts" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails addNewRelatedAccounts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails)get_store().add_element_user(RELATEDACCOUNTS$22);
            return target;
        }
    }
    
    /**
     * Removes the ith "RelatedAccounts" element
     */
    public void removeRelatedAccounts(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RELATEDACCOUNTS$22, i);
        }
    }
    
    /**
     * Gets the "PaymentMeth" element
     */
    public java.lang.String getPaymentMeth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PAYMENTMETH$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PaymentMeth" element
     */
    public org.apache.xmlbeans.XmlString xgetPaymentMeth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PAYMENTMETH$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "PaymentMeth" element
     */
    public boolean isSetPaymentMeth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PAYMENTMETH$24) != 0;
        }
    }
    
    /**
     * Sets the "PaymentMeth" element
     */
    public void setPaymentMeth(java.lang.String paymentMeth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PAYMENTMETH$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PAYMENTMETH$24);
            }
            target.setStringValue(paymentMeth);
        }
    }
    
    /**
     * Sets (as xml) the "PaymentMeth" element
     */
    public void xsetPaymentMeth(org.apache.xmlbeans.XmlString paymentMeth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PAYMENTMETH$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PAYMENTMETH$24);
            }
            target.set(paymentMeth);
        }
    }
    
    /**
     * Unsets the "PaymentMeth" element
     */
    public void unsetPaymentMeth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PAYMENTMETH$24, 0);
        }
    }
    
    /**
     * Gets the "StartDtForDierctDebit" element
     */
    public java.util.Calendar getStartDtForDierctDebit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STARTDTFORDIERCTDEBIT$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "StartDtForDierctDebit" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetStartDtForDierctDebit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(STARTDTFORDIERCTDEBIT$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "StartDtForDierctDebit" element
     */
    public boolean isSetStartDtForDierctDebit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STARTDTFORDIERCTDEBIT$26) != 0;
        }
    }
    
    /**
     * Sets the "StartDtForDierctDebit" element
     */
    public void setStartDtForDierctDebit(java.util.Calendar startDtForDierctDebit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STARTDTFORDIERCTDEBIT$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STARTDTFORDIERCTDEBIT$26);
            }
            target.setCalendarValue(startDtForDierctDebit);
        }
    }
    
    /**
     * Sets (as xml) the "StartDtForDierctDebit" element
     */
    public void xsetStartDtForDierctDebit(com.cibeg.www.esb.common.v7_0.simpletypes.DateType startDtForDierctDebit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(STARTDTFORDIERCTDEBIT$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(STARTDTFORDIERCTDEBIT$26);
            }
            target.set(startDtForDierctDebit);
        }
    }
    
    /**
     * Unsets the "StartDtForDierctDebit" element
     */
    public void unsetStartDtForDierctDebit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STARTDTFORDIERCTDEBIT$26, 0);
        }
    }
    
    /**
     * Gets the "EndDtForDierctDeb" element
     */
    public java.util.Calendar getEndDtForDierctDeb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENDDTFORDIERCTDEB$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "EndDtForDierctDeb" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetEndDtForDierctDeb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(ENDDTFORDIERCTDEB$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "EndDtForDierctDeb" element
     */
    public boolean isSetEndDtForDierctDeb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ENDDTFORDIERCTDEB$28) != 0;
        }
    }
    
    /**
     * Sets the "EndDtForDierctDeb" element
     */
    public void setEndDtForDierctDeb(java.util.Calendar endDtForDierctDeb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENDDTFORDIERCTDEB$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ENDDTFORDIERCTDEB$28);
            }
            target.setCalendarValue(endDtForDierctDeb);
        }
    }
    
    /**
     * Sets (as xml) the "EndDtForDierctDeb" element
     */
    public void xsetEndDtForDierctDeb(com.cibeg.www.esb.common.v7_0.simpletypes.DateType endDtForDierctDeb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(ENDDTFORDIERCTDEB$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(ENDDTFORDIERCTDEB$28);
            }
            target.set(endDtForDierctDeb);
        }
    }
    
    /**
     * Unsets the "EndDtForDierctDeb" element
     */
    public void unsetEndDtForDierctDeb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ENDDTFORDIERCTDEB$28, 0);
        }
    }
    
    /**
     * Gets the "FixedAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getFixedAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(FIXEDAMT$30, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "FixedAmt" element
     */
    public boolean isSetFixedAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FIXEDAMT$30) != 0;
        }
    }
    
    /**
     * Sets the "FixedAmt" element
     */
    public void setFixedAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType fixedAmt)
    {
        generatedSetterHelperImpl(fixedAmt, FIXEDAMT$30, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "FixedAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewFixedAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(FIXEDAMT$30);
            return target;
        }
    }
    
    /**
     * Unsets the "FixedAmt" element
     */
    public void unsetFixedAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FIXEDAMT$30, 0);
        }
    }
    
    /**
     * Gets the "IBAN" element
     */
    public java.lang.String getIBAN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IBAN$32, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IBAN" element
     */
    public org.apache.xmlbeans.XmlString xgetIBAN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(IBAN$32, 0);
            return target;
        }
    }
    
    /**
     * True if has "IBAN" element
     */
    public boolean isSetIBAN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(IBAN$32) != 0;
        }
    }
    
    /**
     * Sets the "IBAN" element
     */
    public void setIBAN(java.lang.String iban)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IBAN$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(IBAN$32);
            }
            target.setStringValue(iban);
        }
    }
    
    /**
     * Sets (as xml) the "IBAN" element
     */
    public void xsetIBAN(org.apache.xmlbeans.XmlString iban)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(IBAN$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(IBAN$32);
            }
            target.set(iban);
        }
    }
    
    /**
     * Unsets the "IBAN" element
     */
    public void unsetIBAN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(IBAN$32, 0);
        }
    }
    
    /**
     * Gets the "BankIdentCode" element
     */
    public java.lang.String getBankIdentCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKIDENTCODE$34, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BankIdentCode" element
     */
    public org.apache.xmlbeans.XmlString xgetBankIdentCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BANKIDENTCODE$34, 0);
            return target;
        }
    }
    
    /**
     * True if has "BankIdentCode" element
     */
    public boolean isSetBankIdentCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BANKIDENTCODE$34) != 0;
        }
    }
    
    /**
     * Sets the "BankIdentCode" element
     */
    public void setBankIdentCode(java.lang.String bankIdentCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKIDENTCODE$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BANKIDENTCODE$34);
            }
            target.setStringValue(bankIdentCode);
        }
    }
    
    /**
     * Sets (as xml) the "BankIdentCode" element
     */
    public void xsetBankIdentCode(org.apache.xmlbeans.XmlString bankIdentCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BANKIDENTCODE$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BANKIDENTCODE$34);
            }
            target.set(bankIdentCode);
        }
    }
    
    /**
     * Unsets the "BankIdentCode" element
     */
    public void unsetBankIdentCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BANKIDENTCODE$34, 0);
        }
    }
    
    /**
     * Gets the "WithdrawalDay" element
     */
    public java.lang.String getWithdrawalDay()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WITHDRAWALDAY$36, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "WithdrawalDay" element
     */
    public org.apache.xmlbeans.XmlString xgetWithdrawalDay()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(WITHDRAWALDAY$36, 0);
            return target;
        }
    }
    
    /**
     * True if has "WithdrawalDay" element
     */
    public boolean isSetWithdrawalDay()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(WITHDRAWALDAY$36) != 0;
        }
    }
    
    /**
     * Sets the "WithdrawalDay" element
     */
    public void setWithdrawalDay(java.lang.String withdrawalDay)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WITHDRAWALDAY$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(WITHDRAWALDAY$36);
            }
            target.setStringValue(withdrawalDay);
        }
    }
    
    /**
     * Sets (as xml) the "WithdrawalDay" element
     */
    public void xsetWithdrawalDay(org.apache.xmlbeans.XmlString withdrawalDay)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(WITHDRAWALDAY$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(WITHDRAWALDAY$36);
            }
            target.set(withdrawalDay);
        }
    }
    
    /**
     * Unsets the "WithdrawalDay" element
     */
    public void unsetWithdrawalDay()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(WITHDRAWALDAY$36, 0);
        }
    }
    
    /**
     * Gets the "DirectDebitPayerNum" element
     */
    public java.lang.String getDirectDebitPayerNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DIRECTDEBITPAYERNUM$38, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DirectDebitPayerNum" element
     */
    public org.apache.xmlbeans.XmlString xgetDirectDebitPayerNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DIRECTDEBITPAYERNUM$38, 0);
            return target;
        }
    }
    
    /**
     * True if has "DirectDebitPayerNum" element
     */
    public boolean isSetDirectDebitPayerNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DIRECTDEBITPAYERNUM$38) != 0;
        }
    }
    
    /**
     * Sets the "DirectDebitPayerNum" element
     */
    public void setDirectDebitPayerNum(java.lang.String directDebitPayerNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DIRECTDEBITPAYERNUM$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DIRECTDEBITPAYERNUM$38);
            }
            target.setStringValue(directDebitPayerNum);
        }
    }
    
    /**
     * Sets (as xml) the "DirectDebitPayerNum" element
     */
    public void xsetDirectDebitPayerNum(org.apache.xmlbeans.XmlString directDebitPayerNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DIRECTDEBITPAYERNUM$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DIRECTDEBITPAYERNUM$38);
            }
            target.set(directDebitPayerNum);
        }
    }
    
    /**
     * Unsets the "DirectDebitPayerNum" element
     */
    public void unsetDirectDebitPayerNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DIRECTDEBITPAYERNUM$38, 0);
        }
    }
    
    /**
     * Gets the "MandateStatus" element
     */
    public java.lang.String getMandateStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MANDATESTATUS$40, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MandateStatus" element
     */
    public org.apache.xmlbeans.XmlString xgetMandateStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MANDATESTATUS$40, 0);
            return target;
        }
    }
    
    /**
     * True if has "MandateStatus" element
     */
    public boolean isSetMandateStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MANDATESTATUS$40) != 0;
        }
    }
    
    /**
     * Sets the "MandateStatus" element
     */
    public void setMandateStatus(java.lang.String mandateStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MANDATESTATUS$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MANDATESTATUS$40);
            }
            target.setStringValue(mandateStatus);
        }
    }
    
    /**
     * Sets (as xml) the "MandateStatus" element
     */
    public void xsetMandateStatus(org.apache.xmlbeans.XmlString mandateStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MANDATESTATUS$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MANDATESTATUS$40);
            }
            target.set(mandateStatus);
        }
    }
    
    /**
     * Unsets the "MandateStatus" element
     */
    public void unsetMandateStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MANDATESTATUS$40, 0);
        }
    }
    
    /**
     * Gets the "DtLatestStatusChange" element
     */
    public java.util.Calendar getDtLatestStatusChange()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DTLATESTSTATUSCHANGE$42, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "DtLatestStatusChange" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetDtLatestStatusChange()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(DTLATESTSTATUSCHANGE$42, 0);
            return target;
        }
    }
    
    /**
     * True if has "DtLatestStatusChange" element
     */
    public boolean isSetDtLatestStatusChange()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DTLATESTSTATUSCHANGE$42) != 0;
        }
    }
    
    /**
     * Sets the "DtLatestStatusChange" element
     */
    public void setDtLatestStatusChange(java.util.Calendar dtLatestStatusChange)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DTLATESTSTATUSCHANGE$42, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DTLATESTSTATUSCHANGE$42);
            }
            target.setCalendarValue(dtLatestStatusChange);
        }
    }
    
    /**
     * Sets (as xml) the "DtLatestStatusChange" element
     */
    public void xsetDtLatestStatusChange(com.cibeg.www.esb.common.v7_0.simpletypes.DateType dtLatestStatusChange)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(DTLATESTSTATUSCHANGE$42, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(DTLATESTSTATUSCHANGE$42);
            }
            target.set(dtLatestStatusChange);
        }
    }
    
    /**
     * Unsets the "DtLatestStatusChange" element
     */
    public void unsetDtLatestStatusChange()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DTLATESTSTATUSCHANGE$42, 0);
        }
    }
    
    /**
     * Gets the "OnHoldUntilDt" element
     */
    public java.lang.String getOnHoldUntilDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ONHOLDUNTILDT$44, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OnHoldUntilDt" element
     */
    public org.apache.xmlbeans.XmlString xgetOnHoldUntilDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ONHOLDUNTILDT$44, 0);
            return target;
        }
    }
    
    /**
     * True if has "OnHoldUntilDt" element
     */
    public boolean isSetOnHoldUntilDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ONHOLDUNTILDT$44) != 0;
        }
    }
    
    /**
     * Sets the "OnHoldUntilDt" element
     */
    public void setOnHoldUntilDt(java.lang.String onHoldUntilDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ONHOLDUNTILDT$44, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ONHOLDUNTILDT$44);
            }
            target.setStringValue(onHoldUntilDt);
        }
    }
    
    /**
     * Sets (as xml) the "OnHoldUntilDt" element
     */
    public void xsetOnHoldUntilDt(org.apache.xmlbeans.XmlString onHoldUntilDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ONHOLDUNTILDT$44, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ONHOLDUNTILDT$44);
            }
            target.set(onHoldUntilDt);
        }
    }
    
    /**
     * Unsets the "OnHoldUntilDt" element
     */
    public void unsetOnHoldUntilDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ONHOLDUNTILDT$44, 0);
        }
    }
    
    /**
     * Gets the "CardStatus" element
     */
    public java.lang.String getCardStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSTATUS$46, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardStatus" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type xgetCardStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(CARDSTATUS$46, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardStatus" element
     */
    public boolean isSetCardStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDSTATUS$46) != 0;
        }
    }
    
    /**
     * Sets the "CardStatus" element
     */
    public void setCardStatus(java.lang.String cardStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSTATUS$46, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDSTATUS$46);
            }
            target.setStringValue(cardStatus);
        }
    }
    
    /**
     * Sets (as xml) the "CardStatus" element
     */
    public void xsetCardStatus(com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type cardStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(CARDSTATUS$46, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().add_element_user(CARDSTATUS$46);
            }
            target.set(cardStatus);
        }
    }
    
    /**
     * Unsets the "CardStatus" element
     */
    public void unsetCardStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDSTATUS$46, 0);
        }
    }
    
    /**
     * Gets the "CardStatusDesc" element
     */
    public java.lang.String getCardStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSTATUSDESC$48, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardStatusDesc" element
     */
    public org.apache.xmlbeans.XmlString xgetCardStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDSTATUSDESC$48, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardStatusDesc" element
     */
    public boolean isSetCardStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDSTATUSDESC$48) != 0;
        }
    }
    
    /**
     * Sets the "CardStatusDesc" element
     */
    public void setCardStatusDesc(java.lang.String cardStatusDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSTATUSDESC$48, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDSTATUSDESC$48);
            }
            target.setStringValue(cardStatusDesc);
        }
    }
    
    /**
     * Sets (as xml) the "CardStatusDesc" element
     */
    public void xsetCardStatusDesc(org.apache.xmlbeans.XmlString cardStatusDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDSTATUSDESC$48, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CARDSTATUSDESC$48);
            }
            target.set(cardStatusDesc);
        }
    }
    
    /**
     * Unsets the "CardStatusDesc" element
     */
    public void unsetCardStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDSTATUSDESC$48, 0);
        }
    }
    
    /**
     * Gets the "StopCode" element
     */
    public java.lang.String getStopCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPCODE$50, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StopCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type xgetStopCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(STOPCODE$50, 0);
            return target;
        }
    }
    
    /**
     * True if has "StopCode" element
     */
    public boolean isSetStopCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STOPCODE$50) != 0;
        }
    }
    
    /**
     * Sets the "StopCode" element
     */
    public void setStopCode(java.lang.String stopCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPCODE$50, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STOPCODE$50);
            }
            target.setStringValue(stopCode);
        }
    }
    
    /**
     * Sets (as xml) the "StopCode" element
     */
    public void xsetStopCode(com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type stopCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(STOPCODE$50, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().add_element_user(STOPCODE$50);
            }
            target.set(stopCode);
        }
    }
    
    /**
     * Unsets the "StopCode" element
     */
    public void unsetStopCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STOPCODE$50, 0);
        }
    }
    
    /**
     * Gets the "CardPIN" element
     */
    public java.lang.String getCardPIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDPIN$52, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardPIN" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetCardPIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(CARDPIN$52, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardPIN" element
     */
    public boolean isSetCardPIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDPIN$52) != 0;
        }
    }
    
    /**
     * Sets the "CardPIN" element
     */
    public void setCardPIN(java.lang.String cardPIN)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDPIN$52, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDPIN$52);
            }
            target.setStringValue(cardPIN);
        }
    }
    
    /**
     * Sets (as xml) the "CardPIN" element
     */
    public void xsetCardPIN(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type cardPIN)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(CARDPIN$52, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().add_element_user(CARDPIN$52);
            }
            target.set(cardPIN);
        }
    }
    
    /**
     * Unsets the "CardPIN" element
     */
    public void unsetCardPIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDPIN$52, 0);
        }
    }
    
    /**
     * Gets the "CardCategory" element
     */
    public java.lang.String getCardCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDCATEGORY$54, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardCategory" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.CardCategoryOpenEnumType xgetCardCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.CardCategoryOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.CardCategoryOpenEnumType)get_store().find_element_user(CARDCATEGORY$54, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardCategory" element
     */
    public boolean isSetCardCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDCATEGORY$54) != 0;
        }
    }
    
    /**
     * Sets the "CardCategory" element
     */
    public void setCardCategory(java.lang.String cardCategory)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDCATEGORY$54, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDCATEGORY$54);
            }
            target.setStringValue(cardCategory);
        }
    }
    
    /**
     * Sets (as xml) the "CardCategory" element
     */
    public void xsetCardCategory(com.cibeg.www.esb.common.v7_0.enums.CardCategoryOpenEnumType cardCategory)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.CardCategoryOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.CardCategoryOpenEnumType)get_store().find_element_user(CARDCATEGORY$54, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.CardCategoryOpenEnumType)get_store().add_element_user(CARDCATEGORY$54);
            }
            target.set(cardCategory);
        }
    }
    
    /**
     * Unsets the "CardCategory" element
     */
    public void unsetCardCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDCATEGORY$54, 0);
        }
    }
    
    /**
     * Gets the "CardBranch" element
     */
    public java.lang.String getCardBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDBRANCH$56, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardBranch" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetCardBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CARDBRANCH$56, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardBranch" element
     */
    public boolean isSetCardBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDBRANCH$56) != 0;
        }
    }
    
    /**
     * Sets the "CardBranch" element
     */
    public void setCardBranch(java.lang.String cardBranch)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDBRANCH$56, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDBRANCH$56);
            }
            target.setStringValue(cardBranch);
        }
    }
    
    /**
     * Sets (as xml) the "CardBranch" element
     */
    public void xsetCardBranch(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type cardBranch)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CARDBRANCH$56, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(CARDBRANCH$56);
            }
            target.set(cardBranch);
        }
    }
    
    /**
     * Unsets the "CardBranch" element
     */
    public void unsetCardBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDBRANCH$56, 0);
        }
    }
    
    /**
     * Gets the "IssueDt" element
     */
    public java.util.Calendar getIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUEDT$58, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "IssueDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(ISSUEDT$58, 0);
            return target;
        }
    }
    
    /**
     * True if has "IssueDt" element
     */
    public boolean isSetIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISSUEDT$58) != 0;
        }
    }
    
    /**
     * Sets the "IssueDt" element
     */
    public void setIssueDt(java.util.Calendar issueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUEDT$58, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSUEDT$58);
            }
            target.setCalendarValue(issueDt);
        }
    }
    
    /**
     * Sets (as xml) the "IssueDt" element
     */
    public void xsetIssueDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType issueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(ISSUEDT$58, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(ISSUEDT$58);
            }
            target.set(issueDt);
        }
    }
    
    /**
     * Unsets the "IssueDt" element
     */
    public void unsetIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISSUEDT$58, 0);
        }
    }
    
    /**
     * Gets the "ExpDt" element
     */
    public java.lang.String getExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPDT$60, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ExpDt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType xgetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType)get_store().find_element_user(EXPDT$60, 0);
            return target;
        }
    }
    
    /**
     * True if has "ExpDt" element
     */
    public boolean isSetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EXPDT$60) != 0;
        }
    }
    
    /**
     * Sets the "ExpDt" element
     */
    public void setExpDt(java.lang.String expDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPDT$60, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPDT$60);
            }
            target.setStringValue(expDt);
        }
    }
    
    /**
     * Sets (as xml) the "ExpDt" element
     */
    public void xsetExpDt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType expDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType)get_store().find_element_user(EXPDT$60, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType)get_store().add_element_user(EXPDT$60);
            }
            target.set(expDt);
        }
    }
    
    /**
     * Unsets the "ExpDt" element
     */
    public void unsetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EXPDT$60, 0);
        }
    }
    
    /**
     * Gets the "Arrears" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.Arrears getArrears()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.Arrears target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.Arrears)get_store().find_element_user(ARREARS$62, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Arrears" element
     */
    public boolean isSetArrears()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ARREARS$62) != 0;
        }
    }
    
    /**
     * Sets the "Arrears" element
     */
    public void setArrears(com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.Arrears arrears)
    {
        generatedSetterHelperImpl(arrears, ARREARS$62, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Arrears" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.Arrears addNewArrears()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.Arrears target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.Arrears)get_store().add_element_user(ARREARS$62);
            return target;
        }
    }
    
    /**
     * Unsets the "Arrears" element
     */
    public void unsetArrears()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ARREARS$62, 0);
        }
    }
    
    /**
     * Gets the "ArrearsType" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.ArrearsType getArrearsType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.ArrearsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.ArrearsType)get_store().find_element_user(ARREARSTYPE$64, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ArrearsType" element
     */
    public boolean isSetArrearsType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ARREARSTYPE$64) != 0;
        }
    }
    
    /**
     * Sets the "ArrearsType" element
     */
    public void setArrearsType(com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.ArrearsType arrearsType)
    {
        generatedSetterHelperImpl(arrearsType, ARREARSTYPE$64, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ArrearsType" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.ArrearsType addNewArrearsType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.ArrearsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.ArrearsType)get_store().add_element_user(ARREARSTYPE$64);
            return target;
        }
    }
    
    /**
     * Unsets the "ArrearsType" element
     */
    public void unsetArrearsType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ARREARSTYPE$64, 0);
        }
    }
    
    /**
     * Gets the "LatestLetter" element
     */
    public java.lang.String getLatestLetter()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LATESTLETTER$66, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LatestLetter" element
     */
    public org.apache.xmlbeans.XmlString xgetLatestLetter()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LATESTLETTER$66, 0);
            return target;
        }
    }
    
    /**
     * True if has "LatestLetter" element
     */
    public boolean isSetLatestLetter()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LATESTLETTER$66) != 0;
        }
    }
    
    /**
     * Sets the "LatestLetter" element
     */
    public void setLatestLetter(java.lang.String latestLetter)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LATESTLETTER$66, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LATESTLETTER$66);
            }
            target.setStringValue(latestLetter);
        }
    }
    
    /**
     * Sets (as xml) the "LatestLetter" element
     */
    public void xsetLatestLetter(org.apache.xmlbeans.XmlString latestLetter)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LATESTLETTER$66, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LATESTLETTER$66);
            }
            target.set(latestLetter);
        }
    }
    
    /**
     * Unsets the "LatestLetter" element
     */
    public void unsetLatestLetter()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LATESTLETTER$66, 0);
        }
    }
    
    /**
     * Gets the "DtLatestLetter" element
     */
    public java.util.Calendar getDtLatestLetter()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DTLATESTLETTER$68, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "DtLatestLetter" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetDtLatestLetter()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(DTLATESTLETTER$68, 0);
            return target;
        }
    }
    
    /**
     * True if has "DtLatestLetter" element
     */
    public boolean isSetDtLatestLetter()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DTLATESTLETTER$68) != 0;
        }
    }
    
    /**
     * Sets the "DtLatestLetter" element
     */
    public void setDtLatestLetter(java.util.Calendar dtLatestLetter)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DTLATESTLETTER$68, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DTLATESTLETTER$68);
            }
            target.setCalendarValue(dtLatestLetter);
        }
    }
    
    /**
     * Sets (as xml) the "DtLatestLetter" element
     */
    public void xsetDtLatestLetter(com.cibeg.www.esb.common.v7_0.simpletypes.DateType dtLatestLetter)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(DTLATESTLETTER$68, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(DTLATESTLETTER$68);
            }
            target.set(dtLatestLetter);
        }
    }
    
    /**
     * Unsets the "DtLatestLetter" element
     */
    public void unsetDtLatestLetter()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DTLATESTLETTER$68, 0);
        }
    }
    
    /**
     * Gets the "OverrideCode" element
     */
    public java.lang.String getOverrideCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVERRIDECODE$70, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OverrideCode" element
     */
    public org.apache.xmlbeans.XmlString xgetOverrideCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OVERRIDECODE$70, 0);
            return target;
        }
    }
    
    /**
     * True if has "OverrideCode" element
     */
    public boolean isSetOverrideCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVERRIDECODE$70) != 0;
        }
    }
    
    /**
     * Sets the "OverrideCode" element
     */
    public void setOverrideCode(java.lang.String overrideCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVERRIDECODE$70, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OVERRIDECODE$70);
            }
            target.setStringValue(overrideCode);
        }
    }
    
    /**
     * Sets (as xml) the "OverrideCode" element
     */
    public void xsetOverrideCode(org.apache.xmlbeans.XmlString overrideCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OVERRIDECODE$70, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OVERRIDECODE$70);
            }
            target.set(overrideCode);
        }
    }
    
    /**
     * Unsets the "OverrideCode" element
     */
    public void unsetOverrideCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVERRIDECODE$70, 0);
        }
    }
    
    /**
     * Gets the "OverrideCodeDt" element
     */
    public java.util.Calendar getOverrideCodeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVERRIDECODEDT$72, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "OverrideCodeDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetOverrideCodeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(OVERRIDECODEDT$72, 0);
            return target;
        }
    }
    
    /**
     * True if has "OverrideCodeDt" element
     */
    public boolean isSetOverrideCodeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVERRIDECODEDT$72) != 0;
        }
    }
    
    /**
     * Sets the "OverrideCodeDt" element
     */
    public void setOverrideCodeDt(java.util.Calendar overrideCodeDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVERRIDECODEDT$72, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OVERRIDECODEDT$72);
            }
            target.setCalendarValue(overrideCodeDt);
        }
    }
    
    /**
     * Sets (as xml) the "OverrideCodeDt" element
     */
    public void xsetOverrideCodeDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType overrideCodeDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(OVERRIDECODEDT$72, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(OVERRIDECODEDT$72);
            }
            target.set(overrideCodeDt);
        }
    }
    
    /**
     * Unsets the "OverrideCodeDt" element
     */
    public void unsetOverrideCodeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVERRIDECODEDT$72, 0);
        }
    }
    
    /**
     * Gets the "LastUpdateDt" element
     */
    public java.util.Calendar getLastUpdateDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTUPDATEDT$74, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "LastUpdateDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetLastUpdateDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(LASTUPDATEDT$74, 0);
            return target;
        }
    }
    
    /**
     * True if has "LastUpdateDt" element
     */
    public boolean isSetLastUpdateDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LASTUPDATEDT$74) != 0;
        }
    }
    
    /**
     * Sets the "LastUpdateDt" element
     */
    public void setLastUpdateDt(java.util.Calendar lastUpdateDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTUPDATEDT$74, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LASTUPDATEDT$74);
            }
            target.setCalendarValue(lastUpdateDt);
        }
    }
    
    /**
     * Sets (as xml) the "LastUpdateDt" element
     */
    public void xsetLastUpdateDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType lastUpdateDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(LASTUPDATEDT$74, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(LASTUPDATEDT$74);
            }
            target.set(lastUpdateDt);
        }
    }
    
    /**
     * Unsets the "LastUpdateDt" element
     */
    public void unsetLastUpdateDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LASTUPDATEDT$74, 0);
        }
    }
    
    /**
     * Gets the "DefaultNoticeDt" element
     */
    public java.util.Calendar getDefaultNoticeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEFAULTNOTICEDT$76, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "DefaultNoticeDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetDefaultNoticeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(DEFAULTNOTICEDT$76, 0);
            return target;
        }
    }
    
    /**
     * True if has "DefaultNoticeDt" element
     */
    public boolean isSetDefaultNoticeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DEFAULTNOTICEDT$76) != 0;
        }
    }
    
    /**
     * Sets the "DefaultNoticeDt" element
     */
    public void setDefaultNoticeDt(java.util.Calendar defaultNoticeDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEFAULTNOTICEDT$76, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DEFAULTNOTICEDT$76);
            }
            target.setCalendarValue(defaultNoticeDt);
        }
    }
    
    /**
     * Sets (as xml) the "DefaultNoticeDt" element
     */
    public void xsetDefaultNoticeDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType defaultNoticeDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(DEFAULTNOTICEDT$76, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(DEFAULTNOTICEDT$76);
            }
            target.set(defaultNoticeDt);
        }
    }
    
    /**
     * Unsets the "DefaultNoticeDt" element
     */
    public void unsetDefaultNoticeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DEFAULTNOTICEDT$76, 0);
        }
    }
    
    /**
     * Gets the "NxtReviewDt" element
     */
    public java.util.Calendar getNxtReviewDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NXTREVIEWDT$78, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "NxtReviewDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetNxtReviewDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(NXTREVIEWDT$78, 0);
            return target;
        }
    }
    
    /**
     * True if has "NxtReviewDt" element
     */
    public boolean isSetNxtReviewDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NXTREVIEWDT$78) != 0;
        }
    }
    
    /**
     * Sets the "NxtReviewDt" element
     */
    public void setNxtReviewDt(java.util.Calendar nxtReviewDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NXTREVIEWDT$78, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NXTREVIEWDT$78);
            }
            target.setCalendarValue(nxtReviewDt);
        }
    }
    
    /**
     * Sets (as xml) the "NxtReviewDt" element
     */
    public void xsetNxtReviewDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType nxtReviewDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(NXTREVIEWDT$78, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(NXTREVIEWDT$78);
            }
            target.set(nxtReviewDt);
        }
    }
    
    /**
     * Unsets the "NxtReviewDt" element
     */
    public void unsetNxtReviewDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NXTREVIEWDT$78, 0);
        }
    }
    
    /**
     * Gets the "CollectionAgencyId" element
     */
    public java.lang.String getCollectionAgencyId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COLLECTIONAGENCYID$80, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CollectionAgencyId" element
     */
    public org.apache.xmlbeans.XmlString xgetCollectionAgencyId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COLLECTIONAGENCYID$80, 0);
            return target;
        }
    }
    
    /**
     * True if has "CollectionAgencyId" element
     */
    public boolean isSetCollectionAgencyId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COLLECTIONAGENCYID$80) != 0;
        }
    }
    
    /**
     * Sets the "CollectionAgencyId" element
     */
    public void setCollectionAgencyId(java.lang.String collectionAgencyId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COLLECTIONAGENCYID$80, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COLLECTIONAGENCYID$80);
            }
            target.setStringValue(collectionAgencyId);
        }
    }
    
    /**
     * Sets (as xml) the "CollectionAgencyId" element
     */
    public void xsetCollectionAgencyId(org.apache.xmlbeans.XmlString collectionAgencyId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COLLECTIONAGENCYID$80, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COLLECTIONAGENCYID$80);
            }
            target.set(collectionAgencyId);
        }
    }
    
    /**
     * Unsets the "CollectionAgencyId" element
     */
    public void unsetCollectionAgencyId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COLLECTIONAGENCYID$80, 0);
        }
    }
    
    /**
     * Gets the "StmtPrintingOverride" element
     */
    public java.lang.String getStmtPrintingOverride()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STMTPRINTINGOVERRIDE$82, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StmtPrintingOverride" element
     */
    public org.apache.xmlbeans.XmlString xgetStmtPrintingOverride()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STMTPRINTINGOVERRIDE$82, 0);
            return target;
        }
    }
    
    /**
     * True if has "StmtPrintingOverride" element
     */
    public boolean isSetStmtPrintingOverride()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STMTPRINTINGOVERRIDE$82) != 0;
        }
    }
    
    /**
     * Sets the "StmtPrintingOverride" element
     */
    public void setStmtPrintingOverride(java.lang.String stmtPrintingOverride)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STMTPRINTINGOVERRIDE$82, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STMTPRINTINGOVERRIDE$82);
            }
            target.setStringValue(stmtPrintingOverride);
        }
    }
    
    /**
     * Sets (as xml) the "StmtPrintingOverride" element
     */
    public void xsetStmtPrintingOverride(org.apache.xmlbeans.XmlString stmtPrintingOverride)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STMTPRINTINGOVERRIDE$82, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(STMTPRINTINGOVERRIDE$82);
            }
            target.set(stmtPrintingOverride);
        }
    }
    
    /**
     * Unsets the "StmtPrintingOverride" element
     */
    public void unsetStmtPrintingOverride()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STMTPRINTINGOVERRIDE$82, 0);
        }
    }
    
    /**
     * Gets the "CardRenewalOverride" element
     */
    public java.lang.String getCardRenewalOverride()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDRENEWALOVERRIDE$84, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardRenewalOverride" element
     */
    public org.apache.xmlbeans.XmlString xgetCardRenewalOverride()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDRENEWALOVERRIDE$84, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardRenewalOverride" element
     */
    public boolean isSetCardRenewalOverride()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDRENEWALOVERRIDE$84) != 0;
        }
    }
    
    /**
     * Sets the "CardRenewalOverride" element
     */
    public void setCardRenewalOverride(java.lang.String cardRenewalOverride)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDRENEWALOVERRIDE$84, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDRENEWALOVERRIDE$84);
            }
            target.setStringValue(cardRenewalOverride);
        }
    }
    
    /**
     * Sets (as xml) the "CardRenewalOverride" element
     */
    public void xsetCardRenewalOverride(org.apache.xmlbeans.XmlString cardRenewalOverride)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDRENEWALOVERRIDE$84, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CARDRENEWALOVERRIDE$84);
            }
            target.set(cardRenewalOverride);
        }
    }
    
    /**
     * Unsets the "CardRenewalOverride" element
     */
    public void unsetCardRenewalOverride()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDRENEWALOVERRIDE$84, 0);
        }
    }
    
    /**
     * Gets the "AuthOverride" element
     */
    public java.lang.String getAuthOverride()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHOVERRIDE$86, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AuthOverride" element
     */
    public org.apache.xmlbeans.XmlString xgetAuthOverride()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AUTHOVERRIDE$86, 0);
            return target;
        }
    }
    
    /**
     * True if has "AuthOverride" element
     */
    public boolean isSetAuthOverride()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AUTHOVERRIDE$86) != 0;
        }
    }
    
    /**
     * Sets the "AuthOverride" element
     */
    public void setAuthOverride(java.lang.String authOverride)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHOVERRIDE$86, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AUTHOVERRIDE$86);
            }
            target.setStringValue(authOverride);
        }
    }
    
    /**
     * Sets (as xml) the "AuthOverride" element
     */
    public void xsetAuthOverride(org.apache.xmlbeans.XmlString authOverride)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AUTHOVERRIDE$86, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(AUTHOVERRIDE$86);
            }
            target.set(authOverride);
        }
    }
    
    /**
     * Unsets the "AuthOverride" element
     */
    public void unsetAuthOverride()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AUTHOVERRIDE$86, 0);
        }
    }
    
    /**
     * Gets the "AnnualFeeExemp" element
     */
    public java.lang.String getAnnualFeeExemp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ANNUALFEEEXEMP$88, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AnnualFeeExemp" element
     */
    public org.apache.xmlbeans.XmlString xgetAnnualFeeExemp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ANNUALFEEEXEMP$88, 0);
            return target;
        }
    }
    
    /**
     * True if has "AnnualFeeExemp" element
     */
    public boolean isSetAnnualFeeExemp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ANNUALFEEEXEMP$88) != 0;
        }
    }
    
    /**
     * Sets the "AnnualFeeExemp" element
     */
    public void setAnnualFeeExemp(java.lang.String annualFeeExemp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ANNUALFEEEXEMP$88, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ANNUALFEEEXEMP$88);
            }
            target.setStringValue(annualFeeExemp);
        }
    }
    
    /**
     * Sets (as xml) the "AnnualFeeExemp" element
     */
    public void xsetAnnualFeeExemp(org.apache.xmlbeans.XmlString annualFeeExemp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ANNUALFEEEXEMP$88, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ANNUALFEEEXEMP$88);
            }
            target.set(annualFeeExemp);
        }
    }
    
    /**
     * Unsets the "AnnualFeeExemp" element
     */
    public void unsetAnnualFeeExemp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ANNUALFEEEXEMP$88, 0);
        }
    }
    
    /**
     * Gets the "AdditionalSvcFeeExemp" element
     */
    public java.lang.String getAdditionalSvcFeeExemp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDITIONALSVCFEEEXEMP$90, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AdditionalSvcFeeExemp" element
     */
    public org.apache.xmlbeans.XmlString xgetAdditionalSvcFeeExemp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ADDITIONALSVCFEEEXEMP$90, 0);
            return target;
        }
    }
    
    /**
     * True if has "AdditionalSvcFeeExemp" element
     */
    public boolean isSetAdditionalSvcFeeExemp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDITIONALSVCFEEEXEMP$90) != 0;
        }
    }
    
    /**
     * Sets the "AdditionalSvcFeeExemp" element
     */
    public void setAdditionalSvcFeeExemp(java.lang.String additionalSvcFeeExemp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDITIONALSVCFEEEXEMP$90, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDITIONALSVCFEEEXEMP$90);
            }
            target.setStringValue(additionalSvcFeeExemp);
        }
    }
    
    /**
     * Sets (as xml) the "AdditionalSvcFeeExemp" element
     */
    public void xsetAdditionalSvcFeeExemp(org.apache.xmlbeans.XmlString additionalSvcFeeExemp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ADDITIONALSVCFEEEXEMP$90, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ADDITIONALSVCFEEEXEMP$90);
            }
            target.set(additionalSvcFeeExemp);
        }
    }
    
    /**
     * Unsets the "AdditionalSvcFeeExemp" element
     */
    public void unsetAdditionalSvcFeeExemp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDITIONALSVCFEEEXEMP$90, 0);
        }
    }
    
    /**
     * Gets the "InterestAccrualStop" element
     */
    public java.lang.String getInterestAccrualStop()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERESTACCRUALSTOP$92, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InterestAccrualStop" element
     */
    public org.apache.xmlbeans.XmlString xgetInterestAccrualStop()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INTERESTACCRUALSTOP$92, 0);
            return target;
        }
    }
    
    /**
     * True if has "InterestAccrualStop" element
     */
    public boolean isSetInterestAccrualStop()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTERESTACCRUALSTOP$92) != 0;
        }
    }
    
    /**
     * Sets the "InterestAccrualStop" element
     */
    public void setInterestAccrualStop(java.lang.String interestAccrualStop)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERESTACCRUALSTOP$92, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTERESTACCRUALSTOP$92);
            }
            target.setStringValue(interestAccrualStop);
        }
    }
    
    /**
     * Sets (as xml) the "InterestAccrualStop" element
     */
    public void xsetInterestAccrualStop(org.apache.xmlbeans.XmlString interestAccrualStop)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INTERESTACCRUALSTOP$92, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(INTERESTACCRUALSTOP$92);
            }
            target.set(interestAccrualStop);
        }
    }
    
    /**
     * Unsets the "InterestAccrualStop" element
     */
    public void unsetInterestAccrualStop()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTERESTACCRUALSTOP$92, 0);
        }
    }
    
    /**
     * Gets the "InterestAccrualReinstatementModel" element
     */
    public java.lang.String getInterestAccrualReinstatementModel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERESTACCRUALREINSTATEMENTMODEL$94, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InterestAccrualReinstatementModel" element
     */
    public org.apache.xmlbeans.XmlString xgetInterestAccrualReinstatementModel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INTERESTACCRUALREINSTATEMENTMODEL$94, 0);
            return target;
        }
    }
    
    /**
     * True if has "InterestAccrualReinstatementModel" element
     */
    public boolean isSetInterestAccrualReinstatementModel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTERESTACCRUALREINSTATEMENTMODEL$94) != 0;
        }
    }
    
    /**
     * Sets the "InterestAccrualReinstatementModel" element
     */
    public void setInterestAccrualReinstatementModel(java.lang.String interestAccrualReinstatementModel)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERESTACCRUALREINSTATEMENTMODEL$94, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTERESTACCRUALREINSTATEMENTMODEL$94);
            }
            target.setStringValue(interestAccrualReinstatementModel);
        }
    }
    
    /**
     * Sets (as xml) the "InterestAccrualReinstatementModel" element
     */
    public void xsetInterestAccrualReinstatementModel(org.apache.xmlbeans.XmlString interestAccrualReinstatementModel)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INTERESTACCRUALREINSTATEMENTMODEL$94, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(INTERESTACCRUALREINSTATEMENTMODEL$94);
            }
            target.set(interestAccrualReinstatementModel);
        }
    }
    
    /**
     * Unsets the "InterestAccrualReinstatementModel" element
     */
    public void unsetInterestAccrualReinstatementModel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTERESTACCRUALREINSTATEMENTMODEL$94, 0);
        }
    }
    
    /**
     * Gets the "PrevOverrideCode" element
     */
    public java.lang.String getPrevOverrideCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PREVOVERRIDECODE$96, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PrevOverrideCode" element
     */
    public org.apache.xmlbeans.XmlString xgetPrevOverrideCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PREVOVERRIDECODE$96, 0);
            return target;
        }
    }
    
    /**
     * True if has "PrevOverrideCode" element
     */
    public boolean isSetPrevOverrideCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PREVOVERRIDECODE$96) != 0;
        }
    }
    
    /**
     * Sets the "PrevOverrideCode" element
     */
    public void setPrevOverrideCode(java.lang.String prevOverrideCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PREVOVERRIDECODE$96, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PREVOVERRIDECODE$96);
            }
            target.setStringValue(prevOverrideCode);
        }
    }
    
    /**
     * Sets (as xml) the "PrevOverrideCode" element
     */
    public void xsetPrevOverrideCode(org.apache.xmlbeans.XmlString prevOverrideCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PREVOVERRIDECODE$96, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PREVOVERRIDECODE$96);
            }
            target.set(prevOverrideCode);
        }
    }
    
    /**
     * Unsets the "PrevOverrideCode" element
     */
    public void unsetPrevOverrideCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PREVOVERRIDECODE$96, 0);
        }
    }
    
    /**
     * Gets the "OverLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.OverLimit getOverLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.OverLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.OverLimit)get_store().find_element_user(OVERLIMIT$98, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OverLimit" element
     */
    public boolean isSetOverLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVERLIMIT$98) != 0;
        }
    }
    
    /**
     * Sets the "OverLimit" element
     */
    public void setOverLimit(com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.OverLimit overLimit)
    {
        generatedSetterHelperImpl(overLimit, OVERLIMIT$98, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "OverLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.OverLimit addNewOverLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.OverLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.OverLimit)get_store().add_element_user(OVERLIMIT$98);
            return target;
        }
    }
    
    /**
     * Unsets the "OverLimit" element
     */
    public void unsetOverLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVERLIMIT$98, 0);
        }
    }
    
    /**
     * Gets the "NextIssueDt" element
     */
    public java.util.Calendar getNextIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEXTISSUEDT$100, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "NextIssueDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetNextIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(NEXTISSUEDT$100, 0);
            return target;
        }
    }
    
    /**
     * True if has "NextIssueDt" element
     */
    public boolean isSetNextIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NEXTISSUEDT$100) != 0;
        }
    }
    
    /**
     * Sets the "NextIssueDt" element
     */
    public void setNextIssueDt(java.util.Calendar nextIssueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEXTISSUEDT$100, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEXTISSUEDT$100);
            }
            target.setCalendarValue(nextIssueDt);
        }
    }
    
    /**
     * Sets (as xml) the "NextIssueDt" element
     */
    public void xsetNextIssueDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType nextIssueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(NEXTISSUEDT$100, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(NEXTISSUEDT$100);
            }
            target.set(nextIssueDt);
        }
    }
    
    /**
     * Unsets the "NextIssueDt" element
     */
    public void unsetNextIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NEXTISSUEDT$100, 0);
        }
    }
    
    /**
     * Gets the "AutoReissue" element
     */
    public boolean getAutoReissue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTOREISSUE$102, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "AutoReissue" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetAutoReissue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(AUTOREISSUE$102, 0);
            return target;
        }
    }
    
    /**
     * True if has "AutoReissue" element
     */
    public boolean isSetAutoReissue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AUTOREISSUE$102) != 0;
        }
    }
    
    /**
     * Sets the "AutoReissue" element
     */
    public void setAutoReissue(boolean autoReissue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTOREISSUE$102, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AUTOREISSUE$102);
            }
            target.setBooleanValue(autoReissue);
        }
    }
    
    /**
     * Sets (as xml) the "AutoReissue" element
     */
    public void xsetAutoReissue(org.apache.xmlbeans.XmlBoolean autoReissue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(AUTOREISSUE$102, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(AUTOREISSUE$102);
            }
            target.set(autoReissue);
        }
    }
    
    /**
     * Unsets the "AutoReissue" element
     */
    public void unsetAutoReissue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AUTOREISSUE$102, 0);
        }
    }
    
    /**
     * Gets the "AutoReplacement" element
     */
    public boolean getAutoReplacement()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTOREPLACEMENT$104, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "AutoReplacement" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetAutoReplacement()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(AUTOREPLACEMENT$104, 0);
            return target;
        }
    }
    
    /**
     * True if has "AutoReplacement" element
     */
    public boolean isSetAutoReplacement()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AUTOREPLACEMENT$104) != 0;
        }
    }
    
    /**
     * Sets the "AutoReplacement" element
     */
    public void setAutoReplacement(boolean autoReplacement)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTOREPLACEMENT$104, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AUTOREPLACEMENT$104);
            }
            target.setBooleanValue(autoReplacement);
        }
    }
    
    /**
     * Sets (as xml) the "AutoReplacement" element
     */
    public void xsetAutoReplacement(org.apache.xmlbeans.XmlBoolean autoReplacement)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(AUTOREPLACEMENT$104, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(AUTOREPLACEMENT$104);
            }
            target.set(autoReplacement);
        }
    }
    
    /**
     * Unsets the "AutoReplacement" element
     */
    public void unsetAutoReplacement()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AUTOREPLACEMENT$104, 0);
        }
    }
    
    /**
     * Gets the "ReplacementDt" element
     */
    public java.util.Calendar getReplacementDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPLACEMENTDT$106, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReplacementDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetReplacementDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(REPLACEMENTDT$106, 0);
            return target;
        }
    }
    
    /**
     * True if has "ReplacementDt" element
     */
    public boolean isSetReplacementDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REPLACEMENTDT$106) != 0;
        }
    }
    
    /**
     * Sets the "ReplacementDt" element
     */
    public void setReplacementDt(java.util.Calendar replacementDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPLACEMENTDT$106, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REPLACEMENTDT$106);
            }
            target.setCalendarValue(replacementDt);
        }
    }
    
    /**
     * Sets (as xml) the "ReplacementDt" element
     */
    public void xsetReplacementDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType replacementDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(REPLACEMENTDT$106, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(REPLACEMENTDT$106);
            }
            target.set(replacementDt);
        }
    }
    
    /**
     * Unsets the "ReplacementDt" element
     */
    public void unsetReplacementDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REPLACEMENTDT$106, 0);
        }
    }
    
    /**
     * Gets the "NonReissueRsn" element
     */
    public java.lang.String getNonReissueRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NONREISSUERSN$108, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "NonReissueRsn" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.NonReissueRsnOpenEnumType xgetNonReissueRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.NonReissueRsnOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.NonReissueRsnOpenEnumType)get_store().find_element_user(NONREISSUERSN$108, 0);
            return target;
        }
    }
    
    /**
     * True if has "NonReissueRsn" element
     */
    public boolean isSetNonReissueRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NONREISSUERSN$108) != 0;
        }
    }
    
    /**
     * Sets the "NonReissueRsn" element
     */
    public void setNonReissueRsn(java.lang.String nonReissueRsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NONREISSUERSN$108, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NONREISSUERSN$108);
            }
            target.setStringValue(nonReissueRsn);
        }
    }
    
    /**
     * Sets (as xml) the "NonReissueRsn" element
     */
    public void xsetNonReissueRsn(com.cibeg.www.esb.common.v7_0.enums.NonReissueRsnOpenEnumType nonReissueRsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.NonReissueRsnOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.NonReissueRsnOpenEnumType)get_store().find_element_user(NONREISSUERSN$108, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.NonReissueRsnOpenEnumType)get_store().add_element_user(NONREISSUERSN$108);
            }
            target.set(nonReissueRsn);
        }
    }
    
    /**
     * Unsets the "NonReissueRsn" element
     */
    public void unsetNonReissueRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NONREISSUERSN$108, 0);
        }
    }
    
    /**
     * Gets the "ActivationInd" element
     */
    public boolean getActivationInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONIND$110, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActivationInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetActivationInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ACTIVATIONIND$110, 0);
            return target;
        }
    }
    
    /**
     * True if has "ActivationInd" element
     */
    public boolean isSetActivationInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTIVATIONIND$110) != 0;
        }
    }
    
    /**
     * Sets the "ActivationInd" element
     */
    public void setActivationInd(boolean activationInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONIND$110, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVATIONIND$110);
            }
            target.setBooleanValue(activationInd);
        }
    }
    
    /**
     * Sets (as xml) the "ActivationInd" element
     */
    public void xsetActivationInd(org.apache.xmlbeans.XmlBoolean activationInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ACTIVATIONIND$110, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(ACTIVATIONIND$110);
            }
            target.set(activationInd);
        }
    }
    
    /**
     * Unsets the "ActivationInd" element
     */
    public void unsetActivationInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTIVATIONIND$110, 0);
        }
    }
    
    /**
     * Gets the "ActivationMeth" element
     */
    public java.lang.String getActivationMeth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONMETH$112, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActivationMeth" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type xgetActivationMeth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type)get_store().find_element_user(ACTIVATIONMETH$112, 0);
            return target;
        }
    }
    
    /**
     * True if has "ActivationMeth" element
     */
    public boolean isSetActivationMeth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTIVATIONMETH$112) != 0;
        }
    }
    
    /**
     * Sets the "ActivationMeth" element
     */
    public void setActivationMeth(java.lang.String activationMeth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONMETH$112, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVATIONMETH$112);
            }
            target.setStringValue(activationMeth);
        }
    }
    
    /**
     * Sets (as xml) the "ActivationMeth" element
     */
    public void xsetActivationMeth(com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type activationMeth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type)get_store().find_element_user(ACTIVATIONMETH$112, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type)get_store().add_element_user(ACTIVATIONMETH$112);
            }
            target.set(activationMeth);
        }
    }
    
    /**
     * Unsets the "ActivationMeth" element
     */
    public void unsetActivationMeth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTIVATIONMETH$112, 0);
        }
    }
    
    /**
     * Gets the "ActivationDt" element
     */
    public java.util.Calendar getActivationDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONDT$114, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActivationDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetActivationDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(ACTIVATIONDT$114, 0);
            return target;
        }
    }
    
    /**
     * True if has "ActivationDt" element
     */
    public boolean isSetActivationDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTIVATIONDT$114) != 0;
        }
    }
    
    /**
     * Sets the "ActivationDt" element
     */
    public void setActivationDt(java.util.Calendar activationDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONDT$114, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVATIONDT$114);
            }
            target.setCalendarValue(activationDt);
        }
    }
    
    /**
     * Sets (as xml) the "ActivationDt" element
     */
    public void xsetActivationDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType activationDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(ACTIVATIONDT$114, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(ACTIVATIONDT$114);
            }
            target.set(activationDt);
        }
    }
    
    /**
     * Unsets the "ActivationDt" element
     */
    public void unsetActivationDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTIVATIONDT$114, 0);
        }
    }
    
    /**
     * Gets array of all "CardTrnLimit" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit[] getCardTrnLimitArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CARDTRNLIMIT$116, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit[] result = new com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CardTrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit getCardTrnLimitArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit)get_store().find_element_user(CARDTRNLIMIT$116, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CardTrnLimit" element
     */
    public int sizeOfCardTrnLimitArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDTRNLIMIT$116);
        }
    }
    
    /**
     * Sets array of all "CardTrnLimit" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setCardTrnLimitArray(com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit[] cardTrnLimitArray)
    {
        check_orphaned();
        arraySetterHelper(cardTrnLimitArray, CARDTRNLIMIT$116);
    }
    
    /**
     * Sets ith "CardTrnLimit" element
     */
    public void setCardTrnLimitArray(int i, com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit cardTrnLimit)
    {
        generatedSetterHelperImpl(cardTrnLimit, CARDTRNLIMIT$116, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CardTrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit insertNewCardTrnLimit(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit)get_store().insert_element_user(CARDTRNLIMIT$116, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CardTrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit addNewCardTrnLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit)get_store().add_element_user(CARDTRNLIMIT$116);
            return target;
        }
    }
    
    /**
     * Removes the ith "CardTrnLimit" element
     */
    public void removeCardTrnLimit(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDTRNLIMIT$116, i);
        }
    }
    
    /**
     * Gets the "TotalLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getTotalLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(TOTALLIMIT$118, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TotalLimit" element
     */
    public boolean isSetTotalLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOTALLIMIT$118) != 0;
        }
    }
    
    /**
     * Sets the "TotalLimit" element
     */
    public void setTotalLimit(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType totalLimit)
    {
        generatedSetterHelperImpl(totalLimit, TOTALLIMIT$118, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TotalLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewTotalLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(TOTALLIMIT$118);
            return target;
        }
    }
    
    /**
     * Unsets the "TotalLimit" element
     */
    public void unsetTotalLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOTALLIMIT$118, 0);
        }
    }
    
    /**
     * Gets the "AvailCred" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getAvailCred()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(AVAILCRED$120, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AvailCred" element
     */
    public boolean isSetAvailCred()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AVAILCRED$120) != 0;
        }
    }
    
    /**
     * Sets the "AvailCred" element
     */
    public void setAvailCred(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType availCred)
    {
        generatedSetterHelperImpl(availCred, AVAILCRED$120, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AvailCred" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewAvailCred()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(AVAILCRED$120);
            return target;
        }
    }
    
    /**
     * Unsets the "AvailCred" element
     */
    public void unsetAvailCred()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AVAILCRED$120, 0);
        }
    }
    
    /**
     * Gets the "TotalCashLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getTotalCashLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(TOTALCASHLIMIT$122, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TotalCashLimit" element
     */
    public boolean isSetTotalCashLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOTALCASHLIMIT$122) != 0;
        }
    }
    
    /**
     * Sets the "TotalCashLimit" element
     */
    public void setTotalCashLimit(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType totalCashLimit)
    {
        generatedSetterHelperImpl(totalCashLimit, TOTALCASHLIMIT$122, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TotalCashLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewTotalCashLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(TOTALCASHLIMIT$122);
            return target;
        }
    }
    
    /**
     * Unsets the "TotalCashLimit" element
     */
    public void unsetTotalCashLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOTALCASHLIMIT$122, 0);
        }
    }
    
    /**
     * Gets the "AvailCash" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getAvailCash()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(AVAILCASH$124, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AvailCash" element
     */
    public boolean isSetAvailCash()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AVAILCASH$124) != 0;
        }
    }
    
    /**
     * Sets the "AvailCash" element
     */
    public void setAvailCash(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType availCash)
    {
        generatedSetterHelperImpl(availCash, AVAILCASH$124, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AvailCash" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewAvailCash()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(AVAILCASH$124);
            return target;
        }
    }
    
    /**
     * Unsets the "AvailCash" element
     */
    public void unsetAvailCash()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AVAILCASH$124, 0);
        }
    }
    
    /**
     * Gets array of all "CardBal" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType[] getCardBalArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CARDBAL$126, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType[] result = new com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CardBal" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType getCardBalArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType)get_store().find_element_user(CARDBAL$126, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CardBal" element
     */
    public int sizeOfCardBalArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDBAL$126);
        }
    }
    
    /**
     * Sets array of all "CardBal" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setCardBalArray(com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType[] cardBalArray)
    {
        check_orphaned();
        arraySetterHelper(cardBalArray, CARDBAL$126);
    }
    
    /**
     * Sets ith "CardBal" element
     */
    public void setCardBalArray(int i, com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType cardBal)
    {
        generatedSetterHelperImpl(cardBal, CARDBAL$126, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CardBal" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType insertNewCardBal(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType)get_store().insert_element_user(CARDBAL$126, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CardBal" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType addNewCardBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType)get_store().add_element_user(CARDBAL$126);
            return target;
        }
    }
    
    /**
     * Removes the ith "CardBal" element
     */
    public void removeCardBal(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDBAL$126, i);
        }
    }
    
    /**
     * Gets the "nextPaymentDueDt" element
     */
    public java.util.Calendar getNextPaymentDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEXTPAYMENTDUEDT$128, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "nextPaymentDueDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetNextPaymentDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(NEXTPAYMENTDUEDT$128, 0);
            return target;
        }
    }
    
    /**
     * True if has "nextPaymentDueDt" element
     */
    public boolean isSetNextPaymentDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NEXTPAYMENTDUEDT$128) != 0;
        }
    }
    
    /**
     * Sets the "nextPaymentDueDt" element
     */
    public void setNextPaymentDueDt(java.util.Calendar nextPaymentDueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEXTPAYMENTDUEDT$128, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEXTPAYMENTDUEDT$128);
            }
            target.setCalendarValue(nextPaymentDueDt);
        }
    }
    
    /**
     * Sets (as xml) the "nextPaymentDueDt" element
     */
    public void xsetNextPaymentDueDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType nextPaymentDueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(NEXTPAYMENTDUEDT$128, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(NEXTPAYMENTDUEDT$128);
            }
            target.set(nextPaymentDueDt);
        }
    }
    
    /**
     * Unsets the "nextPaymentDueDt" element
     */
    public void unsetNextPaymentDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NEXTPAYMENTDUEDT$128, 0);
        }
    }
    
    /**
     * Gets the "LastStatementBalance" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType getLastStatementBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType)get_store().find_element_user(LASTSTATEMENTBALANCE$130, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LastStatementBalance" element
     */
    public boolean isSetLastStatementBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LASTSTATEMENTBALANCE$130) != 0;
        }
    }
    
    /**
     * Sets the "LastStatementBalance" element
     */
    public void setLastStatementBalance(com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType lastStatementBalance)
    {
        generatedSetterHelperImpl(lastStatementBalance, LASTSTATEMENTBALANCE$130, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LastStatementBalance" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType addNewLastStatementBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType)get_store().add_element_user(LASTSTATEMENTBALANCE$130);
            return target;
        }
    }
    
    /**
     * Unsets the "LastStatementBalance" element
     */
    public void unsetLastStatementBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LASTSTATEMENTBALANCE$130, 0);
        }
    }
    
    /**
     * Gets the "CardType" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType.Enum getCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDTYPE$132, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardType" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType xgetCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType)get_store().find_element_user(CARDTYPE$132, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardType" element
     */
    public boolean isSetCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDTYPE$132) != 0;
        }
    }
    
    /**
     * Sets the "CardType" element
     */
    public void setCardType(com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType.Enum cardType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDTYPE$132, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDTYPE$132);
            }
            target.setEnumValue(cardType);
        }
    }
    
    /**
     * Sets (as xml) the "CardType" element
     */
    public void xsetCardType(com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType cardType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType)get_store().find_element_user(CARDTYPE$132, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType)get_store().add_element_user(CARDTYPE$132);
            }
            target.set(cardType);
        }
    }
    
    /**
     * Unsets the "CardType" element
     */
    public void unsetCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDTYPE$132, 0);
        }
    }
    
    /**
     * Gets the "LastTrnDt" element
     */
    public java.util.Calendar getLastTrnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTTRNDT$134, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "LastTrnDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetLastTrnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(LASTTRNDT$134, 0);
            return target;
        }
    }
    
    /**
     * True if has "LastTrnDt" element
     */
    public boolean isSetLastTrnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LASTTRNDT$134) != 0;
        }
    }
    
    /**
     * Sets the "LastTrnDt" element
     */
    public void setLastTrnDt(java.util.Calendar lastTrnDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTTRNDT$134, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LASTTRNDT$134);
            }
            target.setCalendarValue(lastTrnDt);
        }
    }
    
    /**
     * Sets (as xml) the "LastTrnDt" element
     */
    public void xsetLastTrnDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType lastTrnDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(LASTTRNDT$134, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(LASTTRNDT$134);
            }
            target.set(lastTrnDt);
        }
    }
    
    /**
     * Unsets the "LastTrnDt" element
     */
    public void unsetLastTrnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LASTTRNDT$134, 0);
        }
    }
    
    /**
     * Gets the "DueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(DUEAMT$136, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "DueAmt" element
     */
    public boolean isSetDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DUEAMT$136) != 0;
        }
    }
    
    /**
     * Sets the "DueAmt" element
     */
    public void setDueAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType dueAmt)
    {
        generatedSetterHelperImpl(dueAmt, DUEAMT$136, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "DueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(DUEAMT$136);
            return target;
        }
    }
    
    /**
     * Unsets the "DueAmt" element
     */
    public void unsetDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DUEAMT$136, 0);
        }
    }
    
    /**
     * Gets the "InstallmentPercent" element
     */
    public java.math.BigDecimal getInstallmentPercent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTALLMENTPERCENT$138, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "InstallmentPercent" element
     */
    public org.apache.xmlbeans.XmlDecimal xgetInstallmentPercent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(INSTALLMENTPERCENT$138, 0);
            return target;
        }
    }
    
    /**
     * True if has "InstallmentPercent" element
     */
    public boolean isSetInstallmentPercent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSTALLMENTPERCENT$138) != 0;
        }
    }
    
    /**
     * Sets the "InstallmentPercent" element
     */
    public void setInstallmentPercent(java.math.BigDecimal installmentPercent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTALLMENTPERCENT$138, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTALLMENTPERCENT$138);
            }
            target.setBigDecimalValue(installmentPercent);
        }
    }
    
    /**
     * Sets (as xml) the "InstallmentPercent" element
     */
    public void xsetInstallmentPercent(org.apache.xmlbeans.XmlDecimal installmentPercent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(INSTALLMENTPERCENT$138, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(INSTALLMENTPERCENT$138);
            }
            target.set(installmentPercent);
        }
    }
    
    /**
     * Unsets the "InstallmentPercent" element
     */
    public void unsetInstallmentPercent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSTALLMENTPERCENT$138, 0);
        }
    }
    
    /**
     * Gets the "CardProdType" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardProdType.Enum getCardProdType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDPRODTYPE$140, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardProdType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardProdType" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardProdType xgetCardProdType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardProdType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardProdType)get_store().find_element_user(CARDPRODTYPE$140, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardProdType" element
     */
    public boolean isSetCardProdType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDPRODTYPE$140) != 0;
        }
    }
    
    /**
     * Sets the "CardProdType" element
     */
    public void setCardProdType(com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardProdType.Enum cardProdType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDPRODTYPE$140, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDPRODTYPE$140);
            }
            target.setEnumValue(cardProdType);
        }
    }
    
    /**
     * Sets (as xml) the "CardProdType" element
     */
    public void xsetCardProdType(com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardProdType cardProdType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardProdType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardProdType)get_store().find_element_user(CARDPRODTYPE$140, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardProdType)get_store().add_element_user(CARDPRODTYPE$140);
            }
            target.set(cardProdType);
        }
    }
    
    /**
     * Unsets the "CardProdType" element
     */
    public void unsetCardProdType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDPRODTYPE$140, 0);
        }
    }
    
    /**
     * Gets the "ChargeDt" element
     */
    public java.util.Calendar getChargeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEDT$142, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChargeDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetChargeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(CHARGEDT$142, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChargeDt" element
     */
    public boolean isSetChargeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGEDT$142) != 0;
        }
    }
    
    /**
     * Sets the "ChargeDt" element
     */
    public void setChargeDt(java.util.Calendar chargeDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEDT$142, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGEDT$142);
            }
            target.setCalendarValue(chargeDt);
        }
    }
    
    /**
     * Sets (as xml) the "ChargeDt" element
     */
    public void xsetChargeDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType chargeDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(CHARGEDT$142, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(CHARGEDT$142);
            }
            target.set(chargeDt);
        }
    }
    
    /**
     * Unsets the "ChargeDt" element
     */
    public void unsetChargeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGEDT$142, 0);
        }
    }
    
    /**
     * Gets the "BirthDt" element
     */
    public java.util.Calendar getBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHDT$144, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "BirthDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(BIRTHDT$144, 0);
            return target;
        }
    }
    
    /**
     * True if has "BirthDt" element
     */
    public boolean isSetBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BIRTHDT$144) != 0;
        }
    }
    
    /**
     * Sets the "BirthDt" element
     */
    public void setBirthDt(java.util.Calendar birthDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHDT$144, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BIRTHDT$144);
            }
            target.setCalendarValue(birthDt);
        }
    }
    
    /**
     * Sets (as xml) the "BirthDt" element
     */
    public void xsetBirthDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType birthDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(BIRTHDT$144, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(BIRTHDT$144);
            }
            target.set(birthDt);
        }
    }
    
    /**
     * Unsets the "BirthDt" element
     */
    public void unsetBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BIRTHDT$144, 0);
        }
    }
    
    /**
     * Gets the "LegalIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType getLegalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType)get_store().find_element_user(LEGALIDENT$146, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LegalIdent" element
     */
    public boolean isSetLegalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALIDENT$146) != 0;
        }
    }
    
    /**
     * Sets the "LegalIdent" element
     */
    public void setLegalIdent(com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType legalIdent)
    {
        generatedSetterHelperImpl(legalIdent, LEGALIDENT$146, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LegalIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType addNewLegalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType)get_store().add_element_user(LEGALIDENT$146);
            return target;
        }
    }
    
    /**
     * Unsets the "LegalIdent" element
     */
    public void unsetLegalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALIDENT$146, 0);
        }
    }
    
    /**
     * Gets the "MailingAddr" element
     */
    public java.lang.String getMailingAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAILINGADDR$148, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MailingAddr" element
     */
    public org.apache.xmlbeans.XmlString xgetMailingAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MAILINGADDR$148, 0);
            return target;
        }
    }
    
    /**
     * True if has "MailingAddr" element
     */
    public boolean isSetMailingAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MAILINGADDR$148) != 0;
        }
    }
    
    /**
     * Sets the "MailingAddr" element
     */
    public void setMailingAddr(java.lang.String mailingAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAILINGADDR$148, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MAILINGADDR$148);
            }
            target.setStringValue(mailingAddr);
        }
    }
    
    /**
     * Sets (as xml) the "MailingAddr" element
     */
    public void xsetMailingAddr(org.apache.xmlbeans.XmlString mailingAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MAILINGADDR$148, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MAILINGADDR$148);
            }
            target.set(mailingAddr);
        }
    }
    
    /**
     * Unsets the "MailingAddr" element
     */
    public void unsetMailingAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MAILINGADDR$148, 0);
        }
    }
    
    /**
     * Gets the "ResidenceAddr" element
     */
    public java.lang.String getResidenceAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESIDENCEADDR$150, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ResidenceAddr" element
     */
    public org.apache.xmlbeans.XmlString xgetResidenceAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RESIDENCEADDR$150, 0);
            return target;
        }
    }
    
    /**
     * True if has "ResidenceAddr" element
     */
    public boolean isSetResidenceAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RESIDENCEADDR$150) != 0;
        }
    }
    
    /**
     * Sets the "ResidenceAddr" element
     */
    public void setResidenceAddr(java.lang.String residenceAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESIDENCEADDR$150, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RESIDENCEADDR$150);
            }
            target.setStringValue(residenceAddr);
        }
    }
    
    /**
     * Sets (as xml) the "ResidenceAddr" element
     */
    public void xsetResidenceAddr(org.apache.xmlbeans.XmlString residenceAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RESIDENCEADDR$150, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RESIDENCEADDR$150);
            }
            target.set(residenceAddr);
        }
    }
    
    /**
     * Unsets the "ResidenceAddr" element
     */
    public void unsetResidenceAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RESIDENCEADDR$150, 0);
        }
    }
    
    /**
     * Gets array of all "ContactInfo" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType[] getContactInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CONTACTINFO$152, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType[] result = new com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "ContactInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType getContactInfoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType)get_store().find_element_user(CONTACTINFO$152, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "ContactInfo" element
     */
    public int sizeOfContactInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONTACTINFO$152);
        }
    }
    
    /**
     * Sets array of all "ContactInfo" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setContactInfoArray(com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType[] contactInfoArray)
    {
        check_orphaned();
        arraySetterHelper(contactInfoArray, CONTACTINFO$152);
    }
    
    /**
     * Sets ith "ContactInfo" element
     */
    public void setContactInfoArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType contactInfo)
    {
        generatedSetterHelperImpl(contactInfo, CONTACTINFO$152, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ContactInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType insertNewContactInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType)get_store().insert_element_user(CONTACTINFO$152, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ContactInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType addNewContactInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType)get_store().add_element_user(CONTACTINFO$152);
            return target;
        }
    }
    
    /**
     * Removes the ith "ContactInfo" element
     */
    public void removeContactInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONTACTINFO$152, i);
        }
    }
    
    /**
     * Gets the "CardNumMask" element
     */
    public java.lang.String getCardNumMask()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDNUMMASK$154, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardNumMask" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetCardNumMask()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(CARDNUMMASK$154, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardNumMask" element
     */
    public boolean isSetCardNumMask()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDNUMMASK$154) != 0;
        }
    }
    
    /**
     * Sets the "CardNumMask" element
     */
    public void setCardNumMask(java.lang.String cardNumMask)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDNUMMASK$154, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDNUMMASK$154);
            }
            target.setStringValue(cardNumMask);
        }
    }
    
    /**
     * Sets (as xml) the "CardNumMask" element
     */
    public void xsetCardNumMask(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type cardNumMask)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(CARDNUMMASK$154, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().add_element_user(CARDNUMMASK$154);
            }
            target.set(cardNumMask);
        }
    }
    
    /**
     * Unsets the "CardNumMask" element
     */
    public void unsetCardNumMask()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDNUMMASK$154, 0);
        }
    }
    
    /**
     * Gets the "NewCardUse" element
     */
    public boolean getNewCardUse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWCARDUSE$156, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "NewCardUse" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetNewCardUse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(NEWCARDUSE$156, 0);
            return target;
        }
    }
    
    /**
     * True if has "NewCardUse" element
     */
    public boolean isSetNewCardUse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NEWCARDUSE$156) != 0;
        }
    }
    
    /**
     * Sets the "NewCardUse" element
     */
    public void setNewCardUse(boolean newCardUse)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWCARDUSE$156, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEWCARDUSE$156);
            }
            target.setBooleanValue(newCardUse);
        }
    }
    
    /**
     * Sets (as xml) the "NewCardUse" element
     */
    public void xsetNewCardUse(org.apache.xmlbeans.XmlBoolean newCardUse)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(NEWCARDUSE$156, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(NEWCARDUSE$156);
            }
            target.set(newCardUse);
        }
    }
    
    /**
     * Unsets the "NewCardUse" element
     */
    public void unsetNewCardUse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NEWCARDUSE$156, 0);
        }
    }
    
    /**
     * Gets the "RemainingDueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getRemainingDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(REMAININGDUEAMT$158, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RemainingDueAmt" element
     */
    public boolean isSetRemainingDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REMAININGDUEAMT$158) != 0;
        }
    }
    
    /**
     * Sets the "RemainingDueAmt" element
     */
    public void setRemainingDueAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType remainingDueAmt)
    {
        generatedSetterHelperImpl(remainingDueAmt, REMAININGDUEAMT$158, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RemainingDueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewRemainingDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(REMAININGDUEAMT$158);
            return target;
        }
    }
    
    /**
     * Unsets the "RemainingDueAmt" element
     */
    public void unsetRemainingDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REMAININGDUEAMT$158, 0);
        }
    }
    
    /**
     * Gets the "LastPaymentInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.LastPaymentInfoType getLastPaymentInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.LastPaymentInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.LastPaymentInfoType)get_store().find_element_user(LASTPAYMENTINFO$160, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LastPaymentInfo" element
     */
    public boolean isSetLastPaymentInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LASTPAYMENTINFO$160) != 0;
        }
    }
    
    /**
     * Sets the "LastPaymentInfo" element
     */
    public void setLastPaymentInfo(com.cibeg.www.esb.financial.objects.v7_0.cards.LastPaymentInfoType lastPaymentInfo)
    {
        generatedSetterHelperImpl(lastPaymentInfo, LASTPAYMENTINFO$160, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LastPaymentInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.LastPaymentInfoType addNewLastPaymentInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.LastPaymentInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.LastPaymentInfoType)get_store().add_element_user(LASTPAYMENTINFO$160);
            return target;
        }
    }
    
    /**
     * Unsets the "LastPaymentInfo" element
     */
    public void unsetLastPaymentInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LASTPAYMENTINFO$160, 0);
        }
    }
    
    /**
     * Gets the "ApplicationOrigin" element
     */
    public java.lang.String getApplicationOrigin()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLICATIONORIGIN$162, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ApplicationOrigin" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC11Type xgetApplicationOrigin()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC11Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC11Type)get_store().find_element_user(APPLICATIONORIGIN$162, 0);
            return target;
        }
    }
    
    /**
     * True if has "ApplicationOrigin" element
     */
    public boolean isSetApplicationOrigin()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPLICATIONORIGIN$162) != 0;
        }
    }
    
    /**
     * Sets the "ApplicationOrigin" element
     */
    public void setApplicationOrigin(java.lang.String applicationOrigin)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLICATIONORIGIN$162, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPLICATIONORIGIN$162);
            }
            target.setStringValue(applicationOrigin);
        }
    }
    
    /**
     * Sets (as xml) the "ApplicationOrigin" element
     */
    public void xsetApplicationOrigin(com.cibeg.www.esb.common.v7_0.simpletypes.NC11Type applicationOrigin)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC11Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC11Type)get_store().find_element_user(APPLICATIONORIGIN$162, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC11Type)get_store().add_element_user(APPLICATIONORIGIN$162);
            }
            target.set(applicationOrigin);
        }
    }
    
    /**
     * Unsets the "ApplicationOrigin" element
     */
    public void unsetApplicationOrigin()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPLICATIONORIGIN$162, 0);
        }
    }
    
    /**
     * Gets the "ArrearsAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getArrearsAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(ARREARSAMT$164, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ArrearsAmt" element
     */
    public boolean isSetArrearsAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ARREARSAMT$164) != 0;
        }
    }
    
    /**
     * Sets the "ArrearsAmt" element
     */
    public void setArrearsAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType arrearsAmt)
    {
        generatedSetterHelperImpl(arrearsAmt, ARREARSAMT$164, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ArrearsAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewArrearsAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(ARREARSAMT$164);
            return target;
        }
    }
    
    /**
     * Unsets the "ArrearsAmt" element
     */
    public void unsetArrearsAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ARREARSAMT$164, 0);
        }
    }
    
    /**
     * Gets the "AgreementStatus" element
     */
    public java.lang.String getAgreementStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AGREEMENTSTATUS$166, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AgreementStatus" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type xgetAgreementStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(AGREEMENTSTATUS$166, 0);
            return target;
        }
    }
    
    /**
     * True if has "AgreementStatus" element
     */
    public boolean isSetAgreementStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AGREEMENTSTATUS$166) != 0;
        }
    }
    
    /**
     * Sets the "AgreementStatus" element
     */
    public void setAgreementStatus(java.lang.String agreementStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AGREEMENTSTATUS$166, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AGREEMENTSTATUS$166);
            }
            target.setStringValue(agreementStatus);
        }
    }
    
    /**
     * Sets (as xml) the "AgreementStatus" element
     */
    public void xsetAgreementStatus(com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type agreementStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(AGREEMENTSTATUS$166, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().add_element_user(AGREEMENTSTATUS$166);
            }
            target.set(agreementStatus);
        }
    }
    
    /**
     * Unsets the "AgreementStatus" element
     */
    public void unsetAgreementStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AGREEMENTSTATUS$166, 0);
        }
    }
    
    /**
     * Gets the "ClosingDt" element
     */
    public java.util.Calendar getClosingDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSINGDT$168, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ClosingDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetClosingDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(CLOSINGDT$168, 0);
            return target;
        }
    }
    
    /**
     * True if has "ClosingDt" element
     */
    public boolean isSetClosingDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLOSINGDT$168) != 0;
        }
    }
    
    /**
     * Sets the "ClosingDt" element
     */
    public void setClosingDt(java.util.Calendar closingDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSINGDT$168, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLOSINGDT$168);
            }
            target.setCalendarValue(closingDt);
        }
    }
    
    /**
     * Sets (as xml) the "ClosingDt" element
     */
    public void xsetClosingDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType closingDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(CLOSINGDT$168, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(CLOSINGDT$168);
            }
            target.set(closingDt);
        }
    }
    
    /**
     * Unsets the "ClosingDt" element
     */
    public void unsetClosingDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLOSINGDT$168, 0);
        }
    }
    
    /**
     * Gets the "GroupAcct" element
     */
    public java.lang.String getGroupAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GROUPACCT$170, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "GroupAcct" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetGroupAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(GROUPACCT$170, 0);
            return target;
        }
    }
    
    /**
     * True if has "GroupAcct" element
     */
    public boolean isSetGroupAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GROUPACCT$170) != 0;
        }
    }
    
    /**
     * Sets the "GroupAcct" element
     */
    public void setGroupAcct(java.lang.String groupAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GROUPACCT$170, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GROUPACCT$170);
            }
            target.setStringValue(groupAcct);
        }
    }
    
    /**
     * Sets (as xml) the "GroupAcct" element
     */
    public void xsetGroupAcct(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type groupAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(GROUPACCT$170, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().add_element_user(GROUPACCT$170);
            }
            target.set(groupAcct);
        }
    }
    
    /**
     * Unsets the "GroupAcct" element
     */
    public void unsetGroupAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GROUPACCT$170, 0);
        }
    }
    
    /**
     * Gets the "ProductId" element
     */
    public java.lang.String getProductId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTID$172, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProductId" element
     */
    public org.apache.xmlbeans.XmlString xgetProductId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PRODUCTID$172, 0);
            return target;
        }
    }
    
    /**
     * True if has "ProductId" element
     */
    public boolean isSetProductId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRODUCTID$172) != 0;
        }
    }
    
    /**
     * Sets the "ProductId" element
     */
    public void setProductId(java.lang.String productId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTID$172, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRODUCTID$172);
            }
            target.setStringValue(productId);
        }
    }
    
    /**
     * Sets (as xml) the "ProductId" element
     */
    public void xsetProductId(org.apache.xmlbeans.XmlString productId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PRODUCTID$172, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PRODUCTID$172);
            }
            target.set(productId);
        }
    }
    
    /**
     * Unsets the "ProductId" element
     */
    public void unsetProductId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRODUCTID$172, 0);
        }
    }
    
    /**
     * Gets the "ProductName" element
     */
    public java.lang.String getProductName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTNAME$174, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProductName" element
     */
    public org.apache.xmlbeans.XmlString xgetProductName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PRODUCTNAME$174, 0);
            return target;
        }
    }
    
    /**
     * True if has "ProductName" element
     */
    public boolean isSetProductName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRODUCTNAME$174) != 0;
        }
    }
    
    /**
     * Sets the "ProductName" element
     */
    public void setProductName(java.lang.String productName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTNAME$174, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRODUCTNAME$174);
            }
            target.setStringValue(productName);
        }
    }
    
    /**
     * Sets (as xml) the "ProductName" element
     */
    public void xsetProductName(org.apache.xmlbeans.XmlString productName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PRODUCTNAME$174, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PRODUCTNAME$174);
            }
            target.set(productName);
        }
    }
    
    /**
     * Unsets the "ProductName" element
     */
    public void unsetProductName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRODUCTNAME$174, 0);
        }
    }
    
    /**
     * Gets the "ProcessingGroup" element
     */
    public java.lang.String getProcessingGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSINGGROUP$176, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProcessingGroup" element
     */
    public org.apache.xmlbeans.XmlString xgetProcessingGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROCESSINGGROUP$176, 0);
            return target;
        }
    }
    
    /**
     * True if has "ProcessingGroup" element
     */
    public boolean isSetProcessingGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PROCESSINGGROUP$176) != 0;
        }
    }
    
    /**
     * Sets the "ProcessingGroup" element
     */
    public void setProcessingGroup(java.lang.String processingGroup)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSINGGROUP$176, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROCESSINGGROUP$176);
            }
            target.setStringValue(processingGroup);
        }
    }
    
    /**
     * Sets (as xml) the "ProcessingGroup" element
     */
    public void xsetProcessingGroup(org.apache.xmlbeans.XmlString processingGroup)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROCESSINGGROUP$176, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PROCESSINGGROUP$176);
            }
            target.set(processingGroup);
        }
    }
    
    /**
     * Unsets the "ProcessingGroup" element
     */
    public void unsetProcessingGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PROCESSINGGROUP$176, 0);
        }
    }
    
    /**
     * Gets the "RtlPartyNum" element
     */
    public java.lang.String getRtlPartyNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RTLPARTYNUM$178, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RtlPartyNum" element
     */
    public org.apache.xmlbeans.XmlString xgetRtlPartyNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RTLPARTYNUM$178, 0);
            return target;
        }
    }
    
    /**
     * True if has "RtlPartyNum" element
     */
    public boolean isSetRtlPartyNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RTLPARTYNUM$178) != 0;
        }
    }
    
    /**
     * Sets the "RtlPartyNum" element
     */
    public void setRtlPartyNum(java.lang.String rtlPartyNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RTLPARTYNUM$178, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RTLPARTYNUM$178);
            }
            target.setStringValue(rtlPartyNum);
        }
    }
    
    /**
     * Sets (as xml) the "RtlPartyNum" element
     */
    public void xsetRtlPartyNum(org.apache.xmlbeans.XmlString rtlPartyNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RTLPARTYNUM$178, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RTLPARTYNUM$178);
            }
            target.set(rtlPartyNum);
        }
    }
    
    /**
     * Unsets the "RtlPartyNum" element
     */
    public void unsetRtlPartyNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RTLPARTYNUM$178, 0);
        }
    }
    
    /**
     * Gets the "CorPartyNum" element
     */
    public java.lang.String getCorPartyNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORPARTYNUM$180, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CorPartyNum" element
     */
    public org.apache.xmlbeans.XmlString xgetCorPartyNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CORPARTYNUM$180, 0);
            return target;
        }
    }
    
    /**
     * True if has "CorPartyNum" element
     */
    public boolean isSetCorPartyNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CORPARTYNUM$180) != 0;
        }
    }
    
    /**
     * Sets the "CorPartyNum" element
     */
    public void setCorPartyNum(java.lang.String corPartyNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CORPARTYNUM$180, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CORPARTYNUM$180);
            }
            target.setStringValue(corPartyNum);
        }
    }
    
    /**
     * Sets (as xml) the "CorPartyNum" element
     */
    public void xsetCorPartyNum(org.apache.xmlbeans.XmlString corPartyNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CORPARTYNUM$180, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CORPARTYNUM$180);
            }
            target.set(corPartyNum);
        }
    }
    
    /**
     * Unsets the "CorPartyNum" element
     */
    public void unsetCorPartyNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CORPARTYNUM$180, 0);
        }
    }
    
    /**
     * Gets the "CoApplicantNum" element
     */
    public java.lang.String getCoApplicantNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COAPPLICANTNUM$182, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CoApplicantNum" element
     */
    public org.apache.xmlbeans.XmlString xgetCoApplicantNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COAPPLICANTNUM$182, 0);
            return target;
        }
    }
    
    /**
     * True if has "CoApplicantNum" element
     */
    public boolean isSetCoApplicantNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COAPPLICANTNUM$182) != 0;
        }
    }
    
    /**
     * Sets the "CoApplicantNum" element
     */
    public void setCoApplicantNum(java.lang.String coApplicantNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COAPPLICANTNUM$182, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COAPPLICANTNUM$182);
            }
            target.setStringValue(coApplicantNum);
        }
    }
    
    /**
     * Sets (as xml) the "CoApplicantNum" element
     */
    public void xsetCoApplicantNum(org.apache.xmlbeans.XmlString coApplicantNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COAPPLICANTNUM$182, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COAPPLICANTNUM$182);
            }
            target.set(coApplicantNum);
        }
    }
    
    /**
     * Unsets the "CoApplicantNum" element
     */
    public void unsetCoApplicantNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COAPPLICANTNUM$182, 0);
        }
    }
    
    /**
     * Gets the "GuarantorParty" element
     */
    public java.lang.String getGuarantorParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GUARANTORPARTY$184, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "GuarantorParty" element
     */
    public org.apache.xmlbeans.XmlString xgetGuarantorParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GUARANTORPARTY$184, 0);
            return target;
        }
    }
    
    /**
     * True if has "GuarantorParty" element
     */
    public boolean isSetGuarantorParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GUARANTORPARTY$184) != 0;
        }
    }
    
    /**
     * Sets the "GuarantorParty" element
     */
    public void setGuarantorParty(java.lang.String guarantorParty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GUARANTORPARTY$184, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GUARANTORPARTY$184);
            }
            target.setStringValue(guarantorParty);
        }
    }
    
    /**
     * Sets (as xml) the "GuarantorParty" element
     */
    public void xsetGuarantorParty(org.apache.xmlbeans.XmlString guarantorParty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GUARANTORPARTY$184, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(GUARANTORPARTY$184);
            }
            target.set(guarantorParty);
        }
    }
    
    /**
     * Unsets the "GuarantorParty" element
     */
    public void unsetGuarantorParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GUARANTORPARTY$184, 0);
        }
    }
    
    /**
     * Gets the "AccountAgreement" element
     */
    public java.lang.String getAccountAgreement()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTAGREEMENT$186, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AccountAgreement" element
     */
    public org.apache.xmlbeans.XmlString xgetAccountAgreement()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTAGREEMENT$186, 0);
            return target;
        }
    }
    
    /**
     * True if has "AccountAgreement" element
     */
    public boolean isSetAccountAgreement()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCOUNTAGREEMENT$186) != 0;
        }
    }
    
    /**
     * Sets the "AccountAgreement" element
     */
    public void setAccountAgreement(java.lang.String accountAgreement)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTAGREEMENT$186, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNTAGREEMENT$186);
            }
            target.setStringValue(accountAgreement);
        }
    }
    
    /**
     * Sets (as xml) the "AccountAgreement" element
     */
    public void xsetAccountAgreement(org.apache.xmlbeans.XmlString accountAgreement)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTAGREEMENT$186, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCOUNTAGREEMENT$186);
            }
            target.set(accountAgreement);
        }
    }
    
    /**
     * Unsets the "AccountAgreement" element
     */
    public void unsetAccountAgreement()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCOUNTAGREEMENT$186, 0);
        }
    }
    
    /**
     * Gets the "SvcProvider" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.SvcProvider getSvcProvider()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.SvcProvider target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.SvcProvider)get_store().find_element_user(SVCPROVIDER$188, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SvcProvider" element
     */
    public boolean isSetSvcProvider()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SVCPROVIDER$188) != 0;
        }
    }
    
    /**
     * Sets the "SvcProvider" element
     */
    public void setSvcProvider(com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.SvcProvider svcProvider)
    {
        generatedSetterHelperImpl(svcProvider, SVCPROVIDER$188, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "SvcProvider" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.SvcProvider addNewSvcProvider()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.SvcProvider target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.SvcProvider)get_store().add_element_user(SVCPROVIDER$188);
            return target;
        }
    }
    
    /**
     * Unsets the "SvcProvider" element
     */
    public void unsetSvcProvider()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SVCPROVIDER$188, 0);
        }
    }
    
    /**
     * Gets the "EmbossDt" element
     */
    public java.util.Calendar getEmbossDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMBOSSDT$190, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "EmbossDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetEmbossDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(EMBOSSDT$190, 0);
            return target;
        }
    }
    
    /**
     * True if has "EmbossDt" element
     */
    public boolean isSetEmbossDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMBOSSDT$190) != 0;
        }
    }
    
    /**
     * Sets the "EmbossDt" element
     */
    public void setEmbossDt(java.util.Calendar embossDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMBOSSDT$190, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMBOSSDT$190);
            }
            target.setCalendarValue(embossDt);
        }
    }
    
    /**
     * Sets (as xml) the "EmbossDt" element
     */
    public void xsetEmbossDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType embossDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(EMBOSSDT$190, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(EMBOSSDT$190);
            }
            target.set(embossDt);
        }
    }
    
    /**
     * Unsets the "EmbossDt" element
     */
    public void unsetEmbossDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMBOSSDT$190, 0);
        }
    }
    
    /**
     * Gets the "PExDt" element
     */
    public java.lang.String getPExDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PEXDT$192, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PExDt" element
     */
    public org.apache.xmlbeans.XmlString xgetPExDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PEXDT$192, 0);
            return target;
        }
    }
    
    /**
     * True if has "PExDt" element
     */
    public boolean isSetPExDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PEXDT$192) != 0;
        }
    }
    
    /**
     * Sets the "PExDt" element
     */
    public void setPExDt(java.lang.String pExDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PEXDT$192, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PEXDT$192);
            }
            target.setStringValue(pExDt);
        }
    }
    
    /**
     * Sets (as xml) the "PExDt" element
     */
    public void xsetPExDt(org.apache.xmlbeans.XmlString pExDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PEXDT$192, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PEXDT$192);
            }
            target.set(pExDt);
        }
    }
    
    /**
     * Unsets the "PExDt" element
     */
    public void unsetPExDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PEXDT$192, 0);
        }
    }
    
    /**
     * Gets the "CardInd" element
     */
    public java.lang.String getCardInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDIND$194, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardInd" element
     */
    public org.apache.xmlbeans.XmlString xgetCardInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDIND$194, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardInd" element
     */
    public boolean isSetCardInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDIND$194) != 0;
        }
    }
    
    /**
     * Sets the "CardInd" element
     */
    public void setCardInd(java.lang.String cardInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDIND$194, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDIND$194);
            }
            target.setStringValue(cardInd);
        }
    }
    
    /**
     * Sets (as xml) the "CardInd" element
     */
    public void xsetCardInd(org.apache.xmlbeans.XmlString cardInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDIND$194, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CARDIND$194);
            }
            target.set(cardInd);
        }
    }
    
    /**
     * Unsets the "CardInd" element
     */
    public void unsetCardInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDIND$194, 0);
        }
    }
    
    /**
     * Gets the "StopListDt" element
     */
    public java.util.Calendar getStopListDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPLISTDT$196, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "StopListDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetStopListDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(STOPLISTDT$196, 0);
            return target;
        }
    }
    
    /**
     * True if has "StopListDt" element
     */
    public boolean isSetStopListDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STOPLISTDT$196) != 0;
        }
    }
    
    /**
     * Sets the "StopListDt" element
     */
    public void setStopListDt(java.util.Calendar stopListDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPLISTDT$196, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STOPLISTDT$196);
            }
            target.setCalendarValue(stopListDt);
        }
    }
    
    /**
     * Sets (as xml) the "StopListDt" element
     */
    public void xsetStopListDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType stopListDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(STOPLISTDT$196, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(STOPLISTDT$196);
            }
            target.set(stopListDt);
        }
    }
    
    /**
     * Unsets the "StopListDt" element
     */
    public void unsetStopListDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STOPLISTDT$196, 0);
        }
    }
    
    /**
     * Gets the "LimitInd" element
     */
    public java.lang.String getLimitInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIMITIND$198, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LimitInd" element
     */
    public org.apache.xmlbeans.XmlString xgetLimitInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LIMITIND$198, 0);
            return target;
        }
    }
    
    /**
     * True if has "LimitInd" element
     */
    public boolean isSetLimitInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LIMITIND$198) != 0;
        }
    }
    
    /**
     * Sets the "LimitInd" element
     */
    public void setLimitInd(java.lang.String limitInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIMITIND$198, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LIMITIND$198);
            }
            target.setStringValue(limitInd);
        }
    }
    
    /**
     * Sets (as xml) the "LimitInd" element
     */
    public void xsetLimitInd(org.apache.xmlbeans.XmlString limitInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LIMITIND$198, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LIMITIND$198);
            }
            target.set(limitInd);
        }
    }
    
    /**
     * Unsets the "LimitInd" element
     */
    public void unsetLimitInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LIMITIND$198, 0);
        }
    }
    
    /**
     * Gets the "ActivationLvl" element
     */
    public java.lang.String getActivationLvl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONLVL$200, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActivationLvl" element
     */
    public org.apache.xmlbeans.XmlString xgetActivationLvl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACTIVATIONLVL$200, 0);
            return target;
        }
    }
    
    /**
     * True if has "ActivationLvl" element
     */
    public boolean isSetActivationLvl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTIVATIONLVL$200) != 0;
        }
    }
    
    /**
     * Sets the "ActivationLvl" element
     */
    public void setActivationLvl(java.lang.String activationLvl)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONLVL$200, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVATIONLVL$200);
            }
            target.setStringValue(activationLvl);
        }
    }
    
    /**
     * Sets (as xml) the "ActivationLvl" element
     */
    public void xsetActivationLvl(org.apache.xmlbeans.XmlString activationLvl)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACTIVATIONLVL$200, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACTIVATIONLVL$200);
            }
            target.set(activationLvl);
        }
    }
    
    /**
     * Unsets the "ActivationLvl" element
     */
    public void unsetActivationLvl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTIVATIONLVL$200, 0);
        }
    }
    
    /**
     * Gets the "StopFromDt" element
     */
    public java.util.Calendar getStopFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPFROMDT$202, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "StopFromDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetStopFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(STOPFROMDT$202, 0);
            return target;
        }
    }
    
    /**
     * True if has "StopFromDt" element
     */
    public boolean isSetStopFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STOPFROMDT$202) != 0;
        }
    }
    
    /**
     * Sets the "StopFromDt" element
     */
    public void setStopFromDt(java.util.Calendar stopFromDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPFROMDT$202, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STOPFROMDT$202);
            }
            target.setCalendarValue(stopFromDt);
        }
    }
    
    /**
     * Sets (as xml) the "StopFromDt" element
     */
    public void xsetStopFromDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType stopFromDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(STOPFROMDT$202, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(STOPFROMDT$202);
            }
            target.set(stopFromDt);
        }
    }
    
    /**
     * Unsets the "StopFromDt" element
     */
    public void unsetStopFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STOPFROMDT$202, 0);
        }
    }
    
    /**
     * Gets the "StopToDt" element
     */
    public java.util.Calendar getStopToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPTODT$204, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "StopToDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetStopToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(STOPTODT$204, 0);
            return target;
        }
    }
    
    /**
     * True if has "StopToDt" element
     */
    public boolean isSetStopToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STOPTODT$204) != 0;
        }
    }
    
    /**
     * Sets the "StopToDt" element
     */
    public void setStopToDt(java.util.Calendar stopToDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPTODT$204, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STOPTODT$204);
            }
            target.setCalendarValue(stopToDt);
        }
    }
    
    /**
     * Sets (as xml) the "StopToDt" element
     */
    public void xsetStopToDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType stopToDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(STOPTODT$204, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(STOPTODT$204);
            }
            target.set(stopToDt);
        }
    }
    
    /**
     * Unsets the "StopToDt" element
     */
    public void unsetStopToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STOPTODT$204, 0);
        }
    }
    
    /**
     * Gets the "IntlStop" element
     */
    public java.lang.String getIntlStop()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTLSTOP$206, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntlStop" element
     */
    public org.apache.xmlbeans.XmlString xgetIntlStop()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INTLSTOP$206, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntlStop" element
     */
    public boolean isSetIntlStop()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTLSTOP$206) != 0;
        }
    }
    
    /**
     * Sets the "IntlStop" element
     */
    public void setIntlStop(java.lang.String intlStop)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTLSTOP$206, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTLSTOP$206);
            }
            target.setStringValue(intlStop);
        }
    }
    
    /**
     * Sets (as xml) the "IntlStop" element
     */
    public void xsetIntlStop(org.apache.xmlbeans.XmlString intlStop)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INTLSTOP$206, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(INTLSTOP$206);
            }
            target.set(intlStop);
        }
    }
    
    /**
     * Unsets the "IntlStop" element
     */
    public void unsetIntlStop()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTLSTOP$206, 0);
        }
    }
    
    /**
     * Gets the "StopReasonCode" element
     */
    public java.lang.String getStopReasonCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPREASONCODE$208, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StopReasonCode" element
     */
    public org.apache.xmlbeans.XmlString xgetStopReasonCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STOPREASONCODE$208, 0);
            return target;
        }
    }
    
    /**
     * True if has "StopReasonCode" element
     */
    public boolean isSetStopReasonCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STOPREASONCODE$208) != 0;
        }
    }
    
    /**
     * Sets the "StopReasonCode" element
     */
    public void setStopReasonCode(java.lang.String stopReasonCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPREASONCODE$208, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STOPREASONCODE$208);
            }
            target.setStringValue(stopReasonCode);
        }
    }
    
    /**
     * Sets (as xml) the "StopReasonCode" element
     */
    public void xsetStopReasonCode(org.apache.xmlbeans.XmlString stopReasonCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STOPREASONCODE$208, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(STOPREASONCODE$208);
            }
            target.set(stopReasonCode);
        }
    }
    
    /**
     * Unsets the "StopReasonCode" element
     */
    public void unsetStopReasonCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STOPREASONCODE$208, 0);
        }
    }
    
    /**
     * Gets the "ActionCode" element
     */
    public java.lang.String getActionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIONCODE$210, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActionCode" element
     */
    public org.apache.xmlbeans.XmlString xgetActionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACTIONCODE$210, 0);
            return target;
        }
    }
    
    /**
     * True if has "ActionCode" element
     */
    public boolean isSetActionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTIONCODE$210) != 0;
        }
    }
    
    /**
     * Sets the "ActionCode" element
     */
    public void setActionCode(java.lang.String actionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIONCODE$210, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIONCODE$210);
            }
            target.setStringValue(actionCode);
        }
    }
    
    /**
     * Sets (as xml) the "ActionCode" element
     */
    public void xsetActionCode(org.apache.xmlbeans.XmlString actionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACTIONCODE$210, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACTIONCODE$210);
            }
            target.set(actionCode);
        }
    }
    
    /**
     * Unsets the "ActionCode" element
     */
    public void unsetActionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTIONCODE$210, 0);
        }
    }
    
    /**
     * Gets the "RejectionCode" element
     */
    public java.lang.String getRejectionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REJECTIONCODE$212, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RejectionCode" element
     */
    public org.apache.xmlbeans.XmlString xgetRejectionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REJECTIONCODE$212, 0);
            return target;
        }
    }
    
    /**
     * True if has "RejectionCode" element
     */
    public boolean isSetRejectionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REJECTIONCODE$212) != 0;
        }
    }
    
    /**
     * Sets the "RejectionCode" element
     */
    public void setRejectionCode(java.lang.String rejectionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REJECTIONCODE$212, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REJECTIONCODE$212);
            }
            target.setStringValue(rejectionCode);
        }
    }
    
    /**
     * Sets (as xml) the "RejectionCode" element
     */
    public void xsetRejectionCode(org.apache.xmlbeans.XmlString rejectionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REJECTIONCODE$212, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REJECTIONCODE$212);
            }
            target.set(rejectionCode);
        }
    }
    
    /**
     * Unsets the "RejectionCode" element
     */
    public void unsetRejectionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REJECTIONCODE$212, 0);
        }
    }
    
    /**
     * Gets the "MultiSingleCur" element
     */
    public java.lang.String getMultiSingleCur()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MULTISINGLECUR$214, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MultiSingleCur" element
     */
    public org.apache.xmlbeans.XmlString xgetMultiSingleCur()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MULTISINGLECUR$214, 0);
            return target;
        }
    }
    
    /**
     * True if has "MultiSingleCur" element
     */
    public boolean isSetMultiSingleCur()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MULTISINGLECUR$214) != 0;
        }
    }
    
    /**
     * Sets the "MultiSingleCur" element
     */
    public void setMultiSingleCur(java.lang.String multiSingleCur)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MULTISINGLECUR$214, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MULTISINGLECUR$214);
            }
            target.setStringValue(multiSingleCur);
        }
    }
    
    /**
     * Sets (as xml) the "MultiSingleCur" element
     */
    public void xsetMultiSingleCur(org.apache.xmlbeans.XmlString multiSingleCur)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MULTISINGLECUR$214, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MULTISINGLECUR$214);
            }
            target.set(multiSingleCur);
        }
    }
    
    /**
     * Unsets the "MultiSingleCur" element
     */
    public void unsetMultiSingleCur()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MULTISINGLECUR$214, 0);
        }
    }
    
    /**
     * Gets the "DevCode" element
     */
    public java.lang.String getDevCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEVCODE$216, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DevCode" element
     */
    public org.apache.xmlbeans.XmlString xgetDevCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DEVCODE$216, 0);
            return target;
        }
    }
    
    /**
     * True if has "DevCode" element
     */
    public boolean isSetDevCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DEVCODE$216) != 0;
        }
    }
    
    /**
     * Sets the "DevCode" element
     */
    public void setDevCode(java.lang.String devCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEVCODE$216, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DEVCODE$216);
            }
            target.setStringValue(devCode);
        }
    }
    
    /**
     * Sets (as xml) the "DevCode" element
     */
    public void xsetDevCode(org.apache.xmlbeans.XmlString devCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DEVCODE$216, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DEVCODE$216);
            }
            target.set(devCode);
        }
    }
    
    /**
     * Unsets the "DevCode" element
     */
    public void unsetDevCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DEVCODE$216, 0);
        }
    }
    
    /**
     * Gets the "BalCarriedFwd" element
     */
    public java.lang.String getBalCarriedFwd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BALCARRIEDFWD$218, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BalCarriedFwd" element
     */
    public org.apache.xmlbeans.XmlString xgetBalCarriedFwd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BALCARRIEDFWD$218, 0);
            return target;
        }
    }
    
    /**
     * True if has "BalCarriedFwd" element
     */
    public boolean isSetBalCarriedFwd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BALCARRIEDFWD$218) != 0;
        }
    }
    
    /**
     * Sets the "BalCarriedFwd" element
     */
    public void setBalCarriedFwd(java.lang.String balCarriedFwd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BALCARRIEDFWD$218, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BALCARRIEDFWD$218);
            }
            target.setStringValue(balCarriedFwd);
        }
    }
    
    /**
     * Sets (as xml) the "BalCarriedFwd" element
     */
    public void xsetBalCarriedFwd(org.apache.xmlbeans.XmlString balCarriedFwd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BALCARRIEDFWD$218, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BALCARRIEDFWD$218);
            }
            target.set(balCarriedFwd);
        }
    }
    
    /**
     * Unsets the "BalCarriedFwd" element
     */
    public void unsetBalCarriedFwd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BALCARRIEDFWD$218, 0);
        }
    }
    
    /**
     * Gets the "DisputeAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getDisputeAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(DISPUTEAMT$220, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "DisputeAmt" element
     */
    public boolean isSetDisputeAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DISPUTEAMT$220) != 0;
        }
    }
    
    /**
     * Sets the "DisputeAmt" element
     */
    public void setDisputeAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType disputeAmt)
    {
        generatedSetterHelperImpl(disputeAmt, DISPUTEAMT$220, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "DisputeAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewDisputeAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(DISPUTEAMT$220);
            return target;
        }
    }
    
    /**
     * Unsets the "DisputeAmt" element
     */
    public void unsetDisputeAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DISPUTEAMT$220, 0);
        }
    }
    
    /**
     * Gets the "TotalAmtPaid" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getTotalAmtPaid()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(TOTALAMTPAID$222, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TotalAmtPaid" element
     */
    public boolean isSetTotalAmtPaid()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOTALAMTPAID$222) != 0;
        }
    }
    
    /**
     * Sets the "TotalAmtPaid" element
     */
    public void setTotalAmtPaid(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType totalAmtPaid)
    {
        generatedSetterHelperImpl(totalAmtPaid, TOTALAMTPAID$222, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TotalAmtPaid" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewTotalAmtPaid()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(TOTALAMTPAID$222);
            return target;
        }
    }
    
    /**
     * Unsets the "TotalAmtPaid" element
     */
    public void unsetTotalAmtPaid()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOTALAMTPAID$222, 0);
        }
    }
    
    /**
     * Gets the "InstalmentAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getInstalmentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(INSTALMENTAMT$224, 0);
            if (target == null)
            {
                return null;
            }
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
            return get_store().count_elements(INSTALMENTAMT$224) != 0;
        }
    }
    
    /**
     * Sets the "InstalmentAmt" element
     */
    public void setInstalmentAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType instalmentAmt)
    {
        generatedSetterHelperImpl(instalmentAmt, INSTALMENTAMT$224, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "InstalmentAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewInstalmentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(INSTALMENTAMT$224);
            return target;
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
            get_store().remove_element(INSTALMENTAMT$224, 0);
        }
    }
    
    /**
     * Gets the "NumofActiveCards" element
     */
    public java.math.BigDecimal getNumofActiveCards()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMOFACTIVECARDS$226, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "NumofActiveCards" element
     */
    public org.apache.xmlbeans.XmlDecimal xgetNumofActiveCards()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(NUMOFACTIVECARDS$226, 0);
            return target;
        }
    }
    
    /**
     * True if has "NumofActiveCards" element
     */
    public boolean isSetNumofActiveCards()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NUMOFACTIVECARDS$226) != 0;
        }
    }
    
    /**
     * Sets the "NumofActiveCards" element
     */
    public void setNumofActiveCards(java.math.BigDecimal numofActiveCards)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMOFACTIVECARDS$226, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NUMOFACTIVECARDS$226);
            }
            target.setBigDecimalValue(numofActiveCards);
        }
    }
    
    /**
     * Sets (as xml) the "NumofActiveCards" element
     */
    public void xsetNumofActiveCards(org.apache.xmlbeans.XmlDecimal numofActiveCards)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(NUMOFACTIVECARDS$226, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(NUMOFACTIVECARDS$226);
            }
            target.set(numofActiveCards);
        }
    }
    
    /**
     * Unsets the "NumofActiveCards" element
     */
    public void unsetNumofActiveCards()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NUMOFACTIVECARDS$226, 0);
        }
    }
    
    /**
     * Gets the "PreferredMerchant" element
     */
    public java.lang.String getPreferredMerchant()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PREFERREDMERCHANT$228, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PreferredMerchant" element
     */
    public org.apache.xmlbeans.XmlString xgetPreferredMerchant()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PREFERREDMERCHANT$228, 0);
            return target;
        }
    }
    
    /**
     * True if has "PreferredMerchant" element
     */
    public boolean isSetPreferredMerchant()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PREFERREDMERCHANT$228) != 0;
        }
    }
    
    /**
     * Sets the "PreferredMerchant" element
     */
    public void setPreferredMerchant(java.lang.String preferredMerchant)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PREFERREDMERCHANT$228, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PREFERREDMERCHANT$228);
            }
            target.setStringValue(preferredMerchant);
        }
    }
    
    /**
     * Sets (as xml) the "PreferredMerchant" element
     */
    public void xsetPreferredMerchant(org.apache.xmlbeans.XmlString preferredMerchant)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PREFERREDMERCHANT$228, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PREFERREDMERCHANT$228);
            }
            target.set(preferredMerchant);
        }
    }
    
    /**
     * Unsets the "PreferredMerchant" element
     */
    public void unsetPreferredMerchant()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PREFERREDMERCHANT$228, 0);
        }
    }
    
    /**
     * Gets the "PickupCode" element
     */
    public java.lang.String getPickupCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PICKUPCODE$230, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PickupCode" element
     */
    public org.apache.xmlbeans.XmlString xgetPickupCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PICKUPCODE$230, 0);
            return target;
        }
    }
    
    /**
     * True if has "PickupCode" element
     */
    public boolean isSetPickupCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PICKUPCODE$230) != 0;
        }
    }
    
    /**
     * Sets the "PickupCode" element
     */
    public void setPickupCode(java.lang.String pickupCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PICKUPCODE$230, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PICKUPCODE$230);
            }
            target.setStringValue(pickupCode);
        }
    }
    
    /**
     * Sets (as xml) the "PickupCode" element
     */
    public void xsetPickupCode(org.apache.xmlbeans.XmlString pickupCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PICKUPCODE$230, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PICKUPCODE$230);
            }
            target.set(pickupCode);
        }
    }
    
    /**
     * Unsets the "PickupCode" element
     */
    public void unsetPickupCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PICKUPCODE$230, 0);
        }
    }
    
    /**
     * Gets the "LatestLimitAdj" element
     */
    public java.lang.String getLatestLimitAdj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LATESTLIMITADJ$232, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LatestLimitAdj" element
     */
    public org.apache.xmlbeans.XmlString xgetLatestLimitAdj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LATESTLIMITADJ$232, 0);
            return target;
        }
    }
    
    /**
     * True if has "LatestLimitAdj" element
     */
    public boolean isSetLatestLimitAdj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LATESTLIMITADJ$232) != 0;
        }
    }
    
    /**
     * Sets the "LatestLimitAdj" element
     */
    public void setLatestLimitAdj(java.lang.String latestLimitAdj)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LATESTLIMITADJ$232, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LATESTLIMITADJ$232);
            }
            target.setStringValue(latestLimitAdj);
        }
    }
    
    /**
     * Sets (as xml) the "LatestLimitAdj" element
     */
    public void xsetLatestLimitAdj(org.apache.xmlbeans.XmlString latestLimitAdj)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LATESTLIMITADJ$232, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LATESTLIMITADJ$232);
            }
            target.set(latestLimitAdj);
        }
    }
    
    /**
     * Unsets the "LatestLimitAdj" element
     */
    public void unsetLatestLimitAdj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LATESTLIMITADJ$232, 0);
        }
    }
    
    /**
     * Gets the "NextCardRenewal" element
     */
    public java.lang.String getNextCardRenewal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEXTCARDRENEWAL$234, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "NextCardRenewal" element
     */
    public org.apache.xmlbeans.XmlString xgetNextCardRenewal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NEXTCARDRENEWAL$234, 0);
            return target;
        }
    }
    
    /**
     * True if has "NextCardRenewal" element
     */
    public boolean isSetNextCardRenewal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NEXTCARDRENEWAL$234) != 0;
        }
    }
    
    /**
     * Sets the "NextCardRenewal" element
     */
    public void setNextCardRenewal(java.lang.String nextCardRenewal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEXTCARDRENEWAL$234, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEXTCARDRENEWAL$234);
            }
            target.setStringValue(nextCardRenewal);
        }
    }
    
    /**
     * Sets (as xml) the "NextCardRenewal" element
     */
    public void xsetNextCardRenewal(org.apache.xmlbeans.XmlString nextCardRenewal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NEXTCARDRENEWAL$234, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(NEXTCARDRENEWAL$234);
            }
            target.set(nextCardRenewal);
        }
    }
    
    /**
     * Unsets the "NextCardRenewal" element
     */
    public void unsetNextCardRenewal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NEXTCARDRENEWAL$234, 0);
        }
    }
    
    /**
     * Gets the "DtChangeAccSts" element
     */
    public java.util.Calendar getDtChangeAccSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DTCHANGEACCSTS$236, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "DtChangeAccSts" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetDtChangeAccSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(DTCHANGEACCSTS$236, 0);
            return target;
        }
    }
    
    /**
     * True if has "DtChangeAccSts" element
     */
    public boolean isSetDtChangeAccSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DTCHANGEACCSTS$236) != 0;
        }
    }
    
    /**
     * Sets the "DtChangeAccSts" element
     */
    public void setDtChangeAccSts(java.util.Calendar dtChangeAccSts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DTCHANGEACCSTS$236, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DTCHANGEACCSTS$236);
            }
            target.setCalendarValue(dtChangeAccSts);
        }
    }
    
    /**
     * Sets (as xml) the "DtChangeAccSts" element
     */
    public void xsetDtChangeAccSts(com.cibeg.www.esb.common.v7_0.simpletypes.DateType dtChangeAccSts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(DTCHANGEACCSTS$236, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(DTCHANGEACCSTS$236);
            }
            target.set(dtChangeAccSts);
        }
    }
    
    /**
     * Unsets the "DtChangeAccSts" element
     */
    public void unsetDtChangeAccSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DTCHANGEACCSTS$236, 0);
        }
    }
    
    /**
     * Gets the "DtChangedAgreeSts" element
     */
    public java.util.Calendar getDtChangedAgreeSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DTCHANGEDAGREESTS$238, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "DtChangedAgreeSts" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetDtChangedAgreeSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(DTCHANGEDAGREESTS$238, 0);
            return target;
        }
    }
    
    /**
     * True if has "DtChangedAgreeSts" element
     */
    public boolean isSetDtChangedAgreeSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DTCHANGEDAGREESTS$238) != 0;
        }
    }
    
    /**
     * Sets the "DtChangedAgreeSts" element
     */
    public void setDtChangedAgreeSts(java.util.Calendar dtChangedAgreeSts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DTCHANGEDAGREESTS$238, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DTCHANGEDAGREESTS$238);
            }
            target.setCalendarValue(dtChangedAgreeSts);
        }
    }
    
    /**
     * Sets (as xml) the "DtChangedAgreeSts" element
     */
    public void xsetDtChangedAgreeSts(com.cibeg.www.esb.common.v7_0.simpletypes.DateType dtChangedAgreeSts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(DTCHANGEDAGREESTS$238, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(DTCHANGEDAGREESTS$238);
            }
            target.set(dtChangedAgreeSts);
        }
    }
    
    /**
     * Unsets the "DtChangedAgreeSts" element
     */
    public void unsetDtChangedAgreeSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DTCHANGEDAGREESTS$238, 0);
        }
    }
    
    /**
     * Gets the "DtLatestAuth" element
     */
    public java.util.Calendar getDtLatestAuth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DTLATESTAUTH$240, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "DtLatestAuth" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetDtLatestAuth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(DTLATESTAUTH$240, 0);
            return target;
        }
    }
    
    /**
     * True if has "DtLatestAuth" element
     */
    public boolean isSetDtLatestAuth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DTLATESTAUTH$240) != 0;
        }
    }
    
    /**
     * Sets the "DtLatestAuth" element
     */
    public void setDtLatestAuth(java.util.Calendar dtLatestAuth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DTLATESTAUTH$240, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DTLATESTAUTH$240);
            }
            target.setCalendarValue(dtLatestAuth);
        }
    }
    
    /**
     * Sets (as xml) the "DtLatestAuth" element
     */
    public void xsetDtLatestAuth(com.cibeg.www.esb.common.v7_0.simpletypes.DateType dtLatestAuth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(DTLATESTAUTH$240, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(DTLATESTAUTH$240);
            }
            target.set(dtLatestAuth);
        }
    }
    
    /**
     * Unsets the "DtLatestAuth" element
     */
    public void unsetDtLatestAuth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DTLATESTAUTH$240, 0);
        }
    }
    
    /**
     * Gets the "ApplicationNum" element
     */
    public java.lang.String getApplicationNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLICATIONNUM$242, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ApplicationNum" element
     */
    public org.apache.xmlbeans.XmlString xgetApplicationNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(APPLICATIONNUM$242, 0);
            return target;
        }
    }
    
    /**
     * True if has "ApplicationNum" element
     */
    public boolean isSetApplicationNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPLICATIONNUM$242) != 0;
        }
    }
    
    /**
     * Sets the "ApplicationNum" element
     */
    public void setApplicationNum(java.lang.String applicationNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLICATIONNUM$242, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPLICATIONNUM$242);
            }
            target.setStringValue(applicationNum);
        }
    }
    
    /**
     * Sets (as xml) the "ApplicationNum" element
     */
    public void xsetApplicationNum(org.apache.xmlbeans.XmlString applicationNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(APPLICATIONNUM$242, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(APPLICATIONNUM$242);
            }
            target.set(applicationNum);
        }
    }
    
    /**
     * Unsets the "ApplicationNum" element
     */
    public void unsetApplicationNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPLICATIONNUM$242, 0);
        }
    }
    
    /**
     * Gets the "DefaultAnnualFee" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getDefaultAnnualFee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(DEFAULTANNUALFEE$244, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "DefaultAnnualFee" element
     */
    public boolean isSetDefaultAnnualFee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DEFAULTANNUALFEE$244) != 0;
        }
    }
    
    /**
     * Sets the "DefaultAnnualFee" element
     */
    public void setDefaultAnnualFee(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType defaultAnnualFee)
    {
        generatedSetterHelperImpl(defaultAnnualFee, DEFAULTANNUALFEE$244, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "DefaultAnnualFee" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewDefaultAnnualFee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(DEFAULTANNUALFEE$244);
            return target;
        }
    }
    
    /**
     * Unsets the "DefaultAnnualFee" element
     */
    public void unsetDefaultAnnualFee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DEFAULTANNUALFEE$244, 0);
        }
    }
    
    /**
     * Gets the "DefaultExtraCardFee" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getDefaultExtraCardFee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(DEFAULTEXTRACARDFEE$246, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "DefaultExtraCardFee" element
     */
    public boolean isSetDefaultExtraCardFee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DEFAULTEXTRACARDFEE$246) != 0;
        }
    }
    
    /**
     * Sets the "DefaultExtraCardFee" element
     */
    public void setDefaultExtraCardFee(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType defaultExtraCardFee)
    {
        generatedSetterHelperImpl(defaultExtraCardFee, DEFAULTEXTRACARDFEE$246, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "DefaultExtraCardFee" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewDefaultExtraCardFee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(DEFAULTEXTRACARDFEE$246);
            return target;
        }
    }
    
    /**
     * Unsets the "DefaultExtraCardFee" element
     */
    public void unsetDefaultExtraCardFee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DEFAULTEXTRACARDFEE$246, 0);
        }
    }
    
    /**
     * Gets the "InterestToAccNum" element
     */
    public java.lang.String getInterestToAccNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERESTTOACCNUM$248, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InterestToAccNum" element
     */
    public org.apache.xmlbeans.XmlString xgetInterestToAccNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INTERESTTOACCNUM$248, 0);
            return target;
        }
    }
    
    /**
     * True if has "InterestToAccNum" element
     */
    public boolean isSetInterestToAccNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTERESTTOACCNUM$248) != 0;
        }
    }
    
    /**
     * Sets the "InterestToAccNum" element
     */
    public void setInterestToAccNum(java.lang.String interestToAccNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERESTTOACCNUM$248, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTERESTTOACCNUM$248);
            }
            target.setStringValue(interestToAccNum);
        }
    }
    
    /**
     * Sets (as xml) the "InterestToAccNum" element
     */
    public void xsetInterestToAccNum(org.apache.xmlbeans.XmlString interestToAccNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INTERESTTOACCNUM$248, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(INTERESTTOACCNUM$248);
            }
            target.set(interestToAccNum);
        }
    }
    
    /**
     * Unsets the "InterestToAccNum" element
     */
    public void unsetInterestToAccNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTERESTTOACCNUM$248, 0);
        }
    }
    
    /**
     * Gets the "ChargesToAccNum" element
     */
    public java.lang.String getChargesToAccNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGESTOACCNUM$250, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChargesToAccNum" element
     */
    public org.apache.xmlbeans.XmlString xgetChargesToAccNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHARGESTOACCNUM$250, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChargesToAccNum" element
     */
    public boolean isSetChargesToAccNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGESTOACCNUM$250) != 0;
        }
    }
    
    /**
     * Sets the "ChargesToAccNum" element
     */
    public void setChargesToAccNum(java.lang.String chargesToAccNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGESTOACCNUM$250, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGESTOACCNUM$250);
            }
            target.setStringValue(chargesToAccNum);
        }
    }
    
    /**
     * Sets (as xml) the "ChargesToAccNum" element
     */
    public void xsetChargesToAccNum(org.apache.xmlbeans.XmlString chargesToAccNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHARGESTOACCNUM$250, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CHARGESTOACCNUM$250);
            }
            target.set(chargesToAccNum);
        }
    }
    
    /**
     * Unsets the "ChargesToAccNum" element
     */
    public void unsetChargesToAccNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGESTOACCNUM$250, 0);
        }
    }
    
    /**
     * Gets the "FirstPaymentDt" element
     */
    public java.util.Calendar getFirstPaymentDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIRSTPAYMENTDT$252, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "FirstPaymentDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetFirstPaymentDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(FIRSTPAYMENTDT$252, 0);
            return target;
        }
    }
    
    /**
     * True if has "FirstPaymentDt" element
     */
    public boolean isSetFirstPaymentDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FIRSTPAYMENTDT$252) != 0;
        }
    }
    
    /**
     * Sets the "FirstPaymentDt" element
     */
    public void setFirstPaymentDt(java.util.Calendar firstPaymentDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIRSTPAYMENTDT$252, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FIRSTPAYMENTDT$252);
            }
            target.setCalendarValue(firstPaymentDt);
        }
    }
    
    /**
     * Sets (as xml) the "FirstPaymentDt" element
     */
    public void xsetFirstPaymentDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType firstPaymentDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(FIRSTPAYMENTDT$252, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(FIRSTPAYMENTDT$252);
            }
            target.set(firstPaymentDt);
        }
    }
    
    /**
     * Unsets the "FirstPaymentDt" element
     */
    public void unsetFirstPaymentDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FIRSTPAYMENTDT$252, 0);
        }
    }
    
    /**
     * Gets the "ScorePt" element
     */
    public java.lang.String getScorePt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCOREPT$254, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ScorePt" element
     */
    public org.apache.xmlbeans.XmlString xgetScorePt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SCOREPT$254, 0);
            return target;
        }
    }
    
    /**
     * True if has "ScorePt" element
     */
    public boolean isSetScorePt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCOREPT$254) != 0;
        }
    }
    
    /**
     * Sets the "ScorePt" element
     */
    public void setScorePt(java.lang.String scorePt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SCOREPT$254, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SCOREPT$254);
            }
            target.setStringValue(scorePt);
        }
    }
    
    /**
     * Sets (as xml) the "ScorePt" element
     */
    public void xsetScorePt(org.apache.xmlbeans.XmlString scorePt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SCOREPT$254, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SCOREPT$254);
            }
            target.set(scorePt);
        }
    }
    
    /**
     * Unsets the "ScorePt" element
     */
    public void unsetScorePt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCOREPT$254, 0);
        }
    }
    
    /**
     * Gets the "ApplicationDecision" element
     */
    public java.lang.String getApplicationDecision()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLICATIONDECISION$256, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ApplicationDecision" element
     */
    public org.apache.xmlbeans.XmlString xgetApplicationDecision()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(APPLICATIONDECISION$256, 0);
            return target;
        }
    }
    
    /**
     * True if has "ApplicationDecision" element
     */
    public boolean isSetApplicationDecision()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPLICATIONDECISION$256) != 0;
        }
    }
    
    /**
     * Sets the "ApplicationDecision" element
     */
    public void setApplicationDecision(java.lang.String applicationDecision)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLICATIONDECISION$256, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPLICATIONDECISION$256);
            }
            target.setStringValue(applicationDecision);
        }
    }
    
    /**
     * Sets (as xml) the "ApplicationDecision" element
     */
    public void xsetApplicationDecision(org.apache.xmlbeans.XmlString applicationDecision)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(APPLICATIONDECISION$256, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(APPLICATIONDECISION$256);
            }
            target.set(applicationDecision);
        }
    }
    
    /**
     * Unsets the "ApplicationDecision" element
     */
    public void unsetApplicationDecision()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPLICATIONDECISION$256, 0);
        }
    }
    
    /**
     * Gets the "RiskCode" element
     */
    public java.lang.String getRiskCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RISKCODE$258, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RiskCode" element
     */
    public org.apache.xmlbeans.XmlString xgetRiskCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RISKCODE$258, 0);
            return target;
        }
    }
    
    /**
     * True if has "RiskCode" element
     */
    public boolean isSetRiskCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RISKCODE$258) != 0;
        }
    }
    
    /**
     * Sets the "RiskCode" element
     */
    public void setRiskCode(java.lang.String riskCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RISKCODE$258, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RISKCODE$258);
            }
            target.setStringValue(riskCode);
        }
    }
    
    /**
     * Sets (as xml) the "RiskCode" element
     */
    public void xsetRiskCode(org.apache.xmlbeans.XmlString riskCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RISKCODE$258, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RISKCODE$258);
            }
            target.set(riskCode);
        }
    }
    
    /**
     * Unsets the "RiskCode" element
     */
    public void unsetRiskCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RISKCODE$258, 0);
        }
    }
    
    /**
     * Gets the "CampaignNum" element
     */
    public java.math.BigDecimal getCampaignNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CAMPAIGNNUM$260, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "CampaignNum" element
     */
    public org.apache.xmlbeans.XmlDecimal xgetCampaignNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(CAMPAIGNNUM$260, 0);
            return target;
        }
    }
    
    /**
     * True if has "CampaignNum" element
     */
    public boolean isSetCampaignNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CAMPAIGNNUM$260) != 0;
        }
    }
    
    /**
     * Sets the "CampaignNum" element
     */
    public void setCampaignNum(java.math.BigDecimal campaignNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CAMPAIGNNUM$260, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CAMPAIGNNUM$260);
            }
            target.setBigDecimalValue(campaignNum);
        }
    }
    
    /**
     * Sets (as xml) the "CampaignNum" element
     */
    public void xsetCampaignNum(org.apache.xmlbeans.XmlDecimal campaignNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(CAMPAIGNNUM$260, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(CAMPAIGNNUM$260);
            }
            target.set(campaignNum);
        }
    }
    
    /**
     * Unsets the "CampaignNum" element
     */
    public void unsetCampaignNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CAMPAIGNNUM$260, 0);
        }
    }
    
    /**
     * Gets the "CardSubAccounts" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardSubAccounts getCardSubAccounts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardSubAccounts target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardSubAccounts)get_store().find_element_user(CARDSUBACCOUNTS$262, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CardSubAccounts" element
     */
    public boolean isSetCardSubAccounts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDSUBACCOUNTS$262) != 0;
        }
    }
    
    /**
     * Sets the "CardSubAccounts" element
     */
    public void setCardSubAccounts(com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardSubAccounts cardSubAccounts)
    {
        generatedSetterHelperImpl(cardSubAccounts, CARDSUBACCOUNTS$262, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CardSubAccounts" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardSubAccounts addNewCardSubAccounts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardSubAccounts target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardSubAccounts)get_store().add_element_user(CARDSUBACCOUNTS$262);
            return target;
        }
    }
    
    /**
     * Unsets the "CardSubAccounts" element
     */
    public void unsetCardSubAccounts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDSUBACCOUNTS$262, 0);
        }
    }
    
    /**
     * Gets the "BankClearingNum" element
     */
    public java.lang.String getBankClearingNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKCLEARINGNUM$264, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BankClearingNum" element
     */
    public org.apache.xmlbeans.XmlString xgetBankClearingNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BANKCLEARINGNUM$264, 0);
            return target;
        }
    }
    
    /**
     * True if has "BankClearingNum" element
     */
    public boolean isSetBankClearingNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BANKCLEARINGNUM$264) != 0;
        }
    }
    
    /**
     * Sets the "BankClearingNum" element
     */
    public void setBankClearingNum(java.lang.String bankClearingNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKCLEARINGNUM$264, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BANKCLEARINGNUM$264);
            }
            target.setStringValue(bankClearingNum);
        }
    }
    
    /**
     * Sets (as xml) the "BankClearingNum" element
     */
    public void xsetBankClearingNum(org.apache.xmlbeans.XmlString bankClearingNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BANKCLEARINGNUM$264, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BANKCLEARINGNUM$264);
            }
            target.set(bankClearingNum);
        }
    }
    
    /**
     * Unsets the "BankClearingNum" element
     */
    public void unsetBankClearingNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BANKCLEARINGNUM$264, 0);
        }
    }
    
    /**
     * Gets the "AgreementStatusDesc" element
     */
    public java.lang.String getAgreementStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AGREEMENTSTATUSDESC$266, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AgreementStatusDesc" element
     */
    public org.apache.xmlbeans.XmlString xgetAgreementStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AGREEMENTSTATUSDESC$266, 0);
            return target;
        }
    }
    
    /**
     * True if has "AgreementStatusDesc" element
     */
    public boolean isSetAgreementStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AGREEMENTSTATUSDESC$266) != 0;
        }
    }
    
    /**
     * Sets the "AgreementStatusDesc" element
     */
    public void setAgreementStatusDesc(java.lang.String agreementStatusDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AGREEMENTSTATUSDESC$266, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AGREEMENTSTATUSDESC$266);
            }
            target.setStringValue(agreementStatusDesc);
        }
    }
    
    /**
     * Sets (as xml) the "AgreementStatusDesc" element
     */
    public void xsetAgreementStatusDesc(org.apache.xmlbeans.XmlString agreementStatusDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AGREEMENTSTATUSDESC$266, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(AGREEMENTSTATUSDESC$266);
            }
            target.set(agreementStatusDesc);
        }
    }
    
    /**
     * Unsets the "AgreementStatusDesc" element
     */
    public void unsetAgreementStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AGREEMENTSTATUSDESC$266, 0);
        }
    }
    
    /**
     * Gets the "ProcessingGroupDesc" element
     */
    public java.lang.String getProcessingGroupDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSINGGROUPDESC$268, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProcessingGroupDesc" element
     */
    public org.apache.xmlbeans.XmlString xgetProcessingGroupDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROCESSINGGROUPDESC$268, 0);
            return target;
        }
    }
    
    /**
     * True if has "ProcessingGroupDesc" element
     */
    public boolean isSetProcessingGroupDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PROCESSINGGROUPDESC$268) != 0;
        }
    }
    
    /**
     * Sets the "ProcessingGroupDesc" element
     */
    public void setProcessingGroupDesc(java.lang.String processingGroupDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSINGGROUPDESC$268, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROCESSINGGROUPDESC$268);
            }
            target.setStringValue(processingGroupDesc);
        }
    }
    
    /**
     * Sets (as xml) the "ProcessingGroupDesc" element
     */
    public void xsetProcessingGroupDesc(org.apache.xmlbeans.XmlString processingGroupDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROCESSINGGROUPDESC$268, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PROCESSINGGROUPDESC$268);
            }
            target.set(processingGroupDesc);
        }
    }
    
    /**
     * Unsets the "ProcessingGroupDesc" element
     */
    public void unsetProcessingGroupDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PROCESSINGGROUPDESC$268, 0);
        }
    }
    
    /**
     * Gets the "RegionCode" element
     */
    public java.lang.String getRegionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGIONCODE$270, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RegionCode" element
     */
    public org.apache.xmlbeans.XmlString xgetRegionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REGIONCODE$270, 0);
            return target;
        }
    }
    
    /**
     * True if has "RegionCode" element
     */
    public boolean isSetRegionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REGIONCODE$270) != 0;
        }
    }
    
    /**
     * Sets the "RegionCode" element
     */
    public void setRegionCode(java.lang.String regionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGIONCODE$270, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REGIONCODE$270);
            }
            target.setStringValue(regionCode);
        }
    }
    
    /**
     * Sets (as xml) the "RegionCode" element
     */
    public void xsetRegionCode(org.apache.xmlbeans.XmlString regionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REGIONCODE$270, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REGIONCODE$270);
            }
            target.set(regionCode);
        }
    }
    
    /**
     * Unsets the "RegionCode" element
     */
    public void unsetRegionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REGIONCODE$270, 0);
        }
    }
    
    /**
     * Gets the "StopCodeDesc" element
     */
    public java.lang.String getStopCodeDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPCODEDESC$272, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StopCodeDesc" element
     */
    public org.apache.xmlbeans.XmlString xgetStopCodeDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STOPCODEDESC$272, 0);
            return target;
        }
    }
    
    /**
     * True if has "StopCodeDesc" element
     */
    public boolean isSetStopCodeDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STOPCODEDESC$272) != 0;
        }
    }
    
    /**
     * Sets the "StopCodeDesc" element
     */
    public void setStopCodeDesc(java.lang.String stopCodeDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPCODEDESC$272, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STOPCODEDESC$272);
            }
            target.setStringValue(stopCodeDesc);
        }
    }
    
    /**
     * Sets (as xml) the "StopCodeDesc" element
     */
    public void xsetStopCodeDesc(org.apache.xmlbeans.XmlString stopCodeDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STOPCODEDESC$272, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(STOPCODEDESC$272);
            }
            target.set(stopCodeDesc);
        }
    }
    
    /**
     * Unsets the "StopCodeDesc" element
     */
    public void unsetStopCodeDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STOPCODEDESC$272, 0);
        }
    }
    
    /**
     * Gets the "CardActivationStatus" element
     */
    public java.lang.String getCardActivationStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDACTIVATIONSTATUS$274, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardActivationStatus" element
     */
    public org.apache.xmlbeans.XmlString xgetCardActivationStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDACTIVATIONSTATUS$274, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardActivationStatus" element
     */
    public boolean isSetCardActivationStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDACTIVATIONSTATUS$274) != 0;
        }
    }
    
    /**
     * Sets the "CardActivationStatus" element
     */
    public void setCardActivationStatus(java.lang.String cardActivationStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDACTIVATIONSTATUS$274, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDACTIVATIONSTATUS$274);
            }
            target.setStringValue(cardActivationStatus);
        }
    }
    
    /**
     * Sets (as xml) the "CardActivationStatus" element
     */
    public void xsetCardActivationStatus(org.apache.xmlbeans.XmlString cardActivationStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDACTIVATIONSTATUS$274, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CARDACTIVATIONSTATUS$274);
            }
            target.set(cardActivationStatus);
        }
    }
    
    /**
     * Unsets the "CardActivationStatus" element
     */
    public void unsetCardActivationStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDACTIVATIONSTATUS$274, 0);
        }
    }
    
    /**
     * Gets the "CardSegmentCode" element
     */
    public java.lang.String getCardSegmentCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSEGMENTCODE$276, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardSegmentCode" element
     */
    public org.apache.xmlbeans.XmlString xgetCardSegmentCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDSEGMENTCODE$276, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardSegmentCode" element
     */
    public boolean isSetCardSegmentCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDSEGMENTCODE$276) != 0;
        }
    }
    
    /**
     * Sets the "CardSegmentCode" element
     */
    public void setCardSegmentCode(java.lang.String cardSegmentCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSEGMENTCODE$276, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDSEGMENTCODE$276);
            }
            target.setStringValue(cardSegmentCode);
        }
    }
    
    /**
     * Sets (as xml) the "CardSegmentCode" element
     */
    public void xsetCardSegmentCode(org.apache.xmlbeans.XmlString cardSegmentCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDSEGMENTCODE$276, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CARDSEGMENTCODE$276);
            }
            target.set(cardSegmentCode);
        }
    }
    
    /**
     * Unsets the "CardSegmentCode" element
     */
    public void unsetCardSegmentCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDSEGMENTCODE$276, 0);
        }
    }
    
    /**
     * Gets the "CardSegmentDesc" element
     */
    public java.lang.String getCardSegmentDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSEGMENTDESC$278, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardSegmentDesc" element
     */
    public org.apache.xmlbeans.XmlString xgetCardSegmentDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDSEGMENTDESC$278, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardSegmentDesc" element
     */
    public boolean isSetCardSegmentDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDSEGMENTDESC$278) != 0;
        }
    }
    
    /**
     * Sets the "CardSegmentDesc" element
     */
    public void setCardSegmentDesc(java.lang.String cardSegmentDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSEGMENTDESC$278, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDSEGMENTDESC$278);
            }
            target.setStringValue(cardSegmentDesc);
        }
    }
    
    /**
     * Sets (as xml) the "CardSegmentDesc" element
     */
    public void xsetCardSegmentDesc(org.apache.xmlbeans.XmlString cardSegmentDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDSEGMENTDESC$278, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CARDSEGMENTDESC$278);
            }
            target.set(cardSegmentDesc);
        }
    }
    
    /**
     * Unsets the "CardSegmentDesc" element
     */
    public void unsetCardSegmentDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDSEGMENTDESC$278, 0);
        }
    }
    
    /**
     * Gets the "SecuredFlag" element
     */
    public java.lang.String getSecuredFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECUREDFLAG$280, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SecuredFlag" element
     */
    public org.apache.xmlbeans.XmlString xgetSecuredFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SECUREDFLAG$280, 0);
            return target;
        }
    }
    
    /**
     * True if has "SecuredFlag" element
     */
    public boolean isSetSecuredFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SECUREDFLAG$280) != 0;
        }
    }
    
    /**
     * Sets the "SecuredFlag" element
     */
    public void setSecuredFlag(java.lang.String securedFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECUREDFLAG$280, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECUREDFLAG$280);
            }
            target.setStringValue(securedFlag);
        }
    }
    
    /**
     * Sets (as xml) the "SecuredFlag" element
     */
    public void xsetSecuredFlag(org.apache.xmlbeans.XmlString securedFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SECUREDFLAG$280, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SECUREDFLAG$280);
            }
            target.set(securedFlag);
        }
    }
    
    /**
     * Unsets the "SecuredFlag" element
     */
    public void unsetSecuredFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SECUREDFLAG$280, 0);
        }
    }
    
    /**
     * Gets the "RiskDesc" element
     */
    public java.lang.String getRiskDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RISKDESC$282, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RiskDesc" element
     */
    public org.apache.xmlbeans.XmlString xgetRiskDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RISKDESC$282, 0);
            return target;
        }
    }
    
    /**
     * True if has "RiskDesc" element
     */
    public boolean isSetRiskDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RISKDESC$282) != 0;
        }
    }
    
    /**
     * Sets the "RiskDesc" element
     */
    public void setRiskDesc(java.lang.String riskDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RISKDESC$282, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RISKDESC$282);
            }
            target.setStringValue(riskDesc);
        }
    }
    
    /**
     * Sets (as xml) the "RiskDesc" element
     */
    public void xsetRiskDesc(org.apache.xmlbeans.XmlString riskDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RISKDESC$282, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RISKDESC$282);
            }
            target.set(riskDesc);
        }
    }
    
    /**
     * Unsets the "RiskDesc" element
     */
    public void unsetRiskDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RISKDESC$282, 0);
        }
    }
    
    /**
     * Gets the "StopMarketingInd" element
     */
    public java.lang.String getStopMarketingInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPMARKETINGIND$284, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StopMarketingInd" element
     */
    public org.apache.xmlbeans.XmlString xgetStopMarketingInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STOPMARKETINGIND$284, 0);
            return target;
        }
    }
    
    /**
     * True if has "StopMarketingInd" element
     */
    public boolean isSetStopMarketingInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STOPMARKETINGIND$284) != 0;
        }
    }
    
    /**
     * Sets the "StopMarketingInd" element
     */
    public void setStopMarketingInd(java.lang.String stopMarketingInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPMARKETINGIND$284, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STOPMARKETINGIND$284);
            }
            target.setStringValue(stopMarketingInd);
        }
    }
    
    /**
     * Sets (as xml) the "StopMarketingInd" element
     */
    public void xsetStopMarketingInd(org.apache.xmlbeans.XmlString stopMarketingInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STOPMARKETINGIND$284, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(STOPMARKETINGIND$284);
            }
            target.set(stopMarketingInd);
        }
    }
    
    /**
     * Unsets the "StopMarketingInd" element
     */
    public void unsetStopMarketingInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STOPMARKETINGIND$284, 0);
        }
    }
    
    /**
     * Gets the "StopArrearsInd" element
     */
    public java.lang.String getStopArrearsInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPARREARSIND$286, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StopArrearsInd" element
     */
    public org.apache.xmlbeans.XmlString xgetStopArrearsInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STOPARREARSIND$286, 0);
            return target;
        }
    }
    
    /**
     * True if has "StopArrearsInd" element
     */
    public boolean isSetStopArrearsInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STOPARREARSIND$286) != 0;
        }
    }
    
    /**
     * Sets the "StopArrearsInd" element
     */
    public void setStopArrearsInd(java.lang.String stopArrearsInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPARREARSIND$286, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STOPARREARSIND$286);
            }
            target.setStringValue(stopArrearsInd);
        }
    }
    
    /**
     * Sets (as xml) the "StopArrearsInd" element
     */
    public void xsetStopArrearsInd(org.apache.xmlbeans.XmlString stopArrearsInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STOPARREARSIND$286, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(STOPARREARSIND$286);
            }
            target.set(stopArrearsInd);
        }
    }
    
    /**
     * Unsets the "StopArrearsInd" element
     */
    public void unsetStopArrearsInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STOPARREARSIND$286, 0);
        }
    }
    
    /**
     * Gets the "DirectDebitAccount" element
     */
    public java.lang.String getDirectDebitAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DIRECTDEBITACCOUNT$288, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DirectDebitAccount" element
     */
    public org.apache.xmlbeans.XmlString xgetDirectDebitAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DIRECTDEBITACCOUNT$288, 0);
            return target;
        }
    }
    
    /**
     * True if has "DirectDebitAccount" element
     */
    public boolean isSetDirectDebitAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DIRECTDEBITACCOUNT$288) != 0;
        }
    }
    
    /**
     * Sets the "DirectDebitAccount" element
     */
    public void setDirectDebitAccount(java.lang.String directDebitAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DIRECTDEBITACCOUNT$288, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DIRECTDEBITACCOUNT$288);
            }
            target.setStringValue(directDebitAccount);
        }
    }
    
    /**
     * Sets (as xml) the "DirectDebitAccount" element
     */
    public void xsetDirectDebitAccount(org.apache.xmlbeans.XmlString directDebitAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DIRECTDEBITACCOUNT$288, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DIRECTDEBITACCOUNT$288);
            }
            target.set(directDebitAccount);
        }
    }
    
    /**
     * Unsets the "DirectDebitAccount" element
     */
    public void unsetDirectDebitAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DIRECTDEBITACCOUNT$288, 0);
        }
    }
    
    /**
     * Gets the "DirectDebitPercentage" element
     */
    public java.lang.String getDirectDebitPercentage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DIRECTDEBITPERCENTAGE$290, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DirectDebitPercentage" element
     */
    public org.apache.xmlbeans.XmlString xgetDirectDebitPercentage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DIRECTDEBITPERCENTAGE$290, 0);
            return target;
        }
    }
    
    /**
     * True if has "DirectDebitPercentage" element
     */
    public boolean isSetDirectDebitPercentage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DIRECTDEBITPERCENTAGE$290) != 0;
        }
    }
    
    /**
     * Sets the "DirectDebitPercentage" element
     */
    public void setDirectDebitPercentage(java.lang.String directDebitPercentage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DIRECTDEBITPERCENTAGE$290, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DIRECTDEBITPERCENTAGE$290);
            }
            target.setStringValue(directDebitPercentage);
        }
    }
    
    /**
     * Sets (as xml) the "DirectDebitPercentage" element
     */
    public void xsetDirectDebitPercentage(org.apache.xmlbeans.XmlString directDebitPercentage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DIRECTDEBITPERCENTAGE$290, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DIRECTDEBITPERCENTAGE$290);
            }
            target.set(directDebitPercentage);
        }
    }
    
    /**
     * Unsets the "DirectDebitPercentage" element
     */
    public void unsetDirectDebitPercentage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DIRECTDEBITPERCENTAGE$290, 0);
        }
    }
    
    /**
     * Gets the "InternationalLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.InternationalLimitType getInternationalLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.InternationalLimitType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.InternationalLimitType)get_store().find_element_user(INTERNATIONALLIMIT$292, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "InternationalLimit" element
     */
    public boolean isSetInternationalLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTERNATIONALLIMIT$292) != 0;
        }
    }
    
    /**
     * Sets the "InternationalLimit" element
     */
    public void setInternationalLimit(com.cibeg.www.esb.financial.objects.v7_0.cards.InternationalLimitType internationalLimit)
    {
        generatedSetterHelperImpl(internationalLimit, INTERNATIONALLIMIT$292, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "InternationalLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.InternationalLimitType addNewInternationalLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.InternationalLimitType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.InternationalLimitType)get_store().add_element_user(INTERNATIONALLIMIT$292);
            return target;
        }
    }
    
    /**
     * Unsets the "InternationalLimit" element
     */
    public void unsetInternationalLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTERNATIONALLIMIT$292, 0);
        }
    }
    /**
     * An XML CardPartyIdent(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType$CardPartyIdent.
     */
    public static class CardPartyIdentImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardPartyIdent
    {
        private static final long serialVersionUID = 1L;
        
        public CardPartyIdentImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected CardPartyIdentImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML Arrears(@).
     *
     * This is a complex type.
     */
    public static class ArrearsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.Arrears
    {
        private static final long serialVersionUID = 1L;
        
        public ArrearsImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ARREARSLVL$0 = 
            new javax.xml.namespace.QName("", "ArrearsLvl");
        private static final javax.xml.namespace.QName ARREARSPATHID$2 = 
            new javax.xml.namespace.QName("", "ArrearsPathId");
        private static final javax.xml.namespace.QName NUMBEROFPERIODSINARREARS$4 = 
            new javax.xml.namespace.QName("", "NumberofPeriodsinArrears");
        private static final javax.xml.namespace.QName TOTALARREARSAMT$6 = 
            new javax.xml.namespace.QName("", "TotalArrearsAmt");
        
        
        /**
         * Gets the "ArrearsLvl" element
         */
        public java.lang.String getArrearsLvl()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ARREARSLVL$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "ArrearsLvl" element
         */
        public org.apache.xmlbeans.XmlString xgetArrearsLvl()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ARREARSLVL$0, 0);
                return target;
            }
        }
        
        /**
         * True if has "ArrearsLvl" element
         */
        public boolean isSetArrearsLvl()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(ARREARSLVL$0) != 0;
            }
        }
        
        /**
         * Sets the "ArrearsLvl" element
         */
        public void setArrearsLvl(java.lang.String arrearsLvl)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ARREARSLVL$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ARREARSLVL$0);
                }
                target.setStringValue(arrearsLvl);
            }
        }
        
        /**
         * Sets (as xml) the "ArrearsLvl" element
         */
        public void xsetArrearsLvl(org.apache.xmlbeans.XmlString arrearsLvl)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ARREARSLVL$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ARREARSLVL$0);
                }
                target.set(arrearsLvl);
            }
        }
        
        /**
         * Unsets the "ArrearsLvl" element
         */
        public void unsetArrearsLvl()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(ARREARSLVL$0, 0);
            }
        }
        
        /**
         * Gets the "ArrearsPathId" element
         */
        public java.lang.String getArrearsPathId()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ARREARSPATHID$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "ArrearsPathId" element
         */
        public org.apache.xmlbeans.XmlString xgetArrearsPathId()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ARREARSPATHID$2, 0);
                return target;
            }
        }
        
        /**
         * True if has "ArrearsPathId" element
         */
        public boolean isSetArrearsPathId()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(ARREARSPATHID$2) != 0;
            }
        }
        
        /**
         * Sets the "ArrearsPathId" element
         */
        public void setArrearsPathId(java.lang.String arrearsPathId)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ARREARSPATHID$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ARREARSPATHID$2);
                }
                target.setStringValue(arrearsPathId);
            }
        }
        
        /**
         * Sets (as xml) the "ArrearsPathId" element
         */
        public void xsetArrearsPathId(org.apache.xmlbeans.XmlString arrearsPathId)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ARREARSPATHID$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ARREARSPATHID$2);
                }
                target.set(arrearsPathId);
            }
        }
        
        /**
         * Unsets the "ArrearsPathId" element
         */
        public void unsetArrearsPathId()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(ARREARSPATHID$2, 0);
            }
        }
        
        /**
         * Gets the "NumberofPeriodsinArrears" element
         */
        public java.math.BigDecimal getNumberofPeriodsinArrears()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMBEROFPERIODSINARREARS$4, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getBigDecimalValue();
            }
        }
        
        /**
         * Gets (as xml) the "NumberofPeriodsinArrears" element
         */
        public org.apache.xmlbeans.XmlDecimal xgetNumberofPeriodsinArrears()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDecimal target = null;
                target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(NUMBEROFPERIODSINARREARS$4, 0);
                return target;
            }
        }
        
        /**
         * True if has "NumberofPeriodsinArrears" element
         */
        public boolean isSetNumberofPeriodsinArrears()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(NUMBEROFPERIODSINARREARS$4) != 0;
            }
        }
        
        /**
         * Sets the "NumberofPeriodsinArrears" element
         */
        public void setNumberofPeriodsinArrears(java.math.BigDecimal numberofPeriodsinArrears)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMBEROFPERIODSINARREARS$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NUMBEROFPERIODSINARREARS$4);
                }
                target.setBigDecimalValue(numberofPeriodsinArrears);
            }
        }
        
        /**
         * Sets (as xml) the "NumberofPeriodsinArrears" element
         */
        public void xsetNumberofPeriodsinArrears(org.apache.xmlbeans.XmlDecimal numberofPeriodsinArrears)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDecimal target = null;
                target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(NUMBEROFPERIODSINARREARS$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(NUMBEROFPERIODSINARREARS$4);
                }
                target.set(numberofPeriodsinArrears);
            }
        }
        
        /**
         * Unsets the "NumberofPeriodsinArrears" element
         */
        public void unsetNumberofPeriodsinArrears()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(NUMBEROFPERIODSINARREARS$4, 0);
            }
        }
        
        /**
         * Gets the "TotalArrearsAmt" element
         */
        public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getTotalArrearsAmt()
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
                target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(TOTALARREARSAMT$6, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "TotalArrearsAmt" element
         */
        public boolean isSetTotalArrearsAmt()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(TOTALARREARSAMT$6) != 0;
            }
        }
        
        /**
         * Sets the "TotalArrearsAmt" element
         */
        public void setTotalArrearsAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType totalArrearsAmt)
        {
            generatedSetterHelperImpl(totalArrearsAmt, TOTALARREARSAMT$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
        }
        
        /**
         * Appends and returns a new empty "TotalArrearsAmt" element
         */
        public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewTotalArrearsAmt()
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
                target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(TOTALARREARSAMT$6);
                return target;
            }
        }
        
        /**
         * Unsets the "TotalArrearsAmt" element
         */
        public void unsetTotalArrearsAmt()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(TOTALARREARSAMT$6, 0);
            }
        }
    }
    /**
     * An XML ArrearsType(@).
     *
     * This is a complex type.
     */
    public static class ArrearsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.ArrearsType
    {
        private static final long serialVersionUID = 1L;
        
        public ArrearsTypeImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ARREARSCOUNT$0 = 
            new javax.xml.namespace.QName("", "ArrearsCount");
        
        
        /**
         * Gets the "ArrearsCount" element
         */
        public java.math.BigDecimal getArrearsCount()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ARREARSCOUNT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getBigDecimalValue();
            }
        }
        
        /**
         * Gets (as xml) the "ArrearsCount" element
         */
        public org.apache.xmlbeans.XmlDecimal xgetArrearsCount()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDecimal target = null;
                target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(ARREARSCOUNT$0, 0);
                return target;
            }
        }
        
        /**
         * True if has "ArrearsCount" element
         */
        public boolean isSetArrearsCount()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(ARREARSCOUNT$0) != 0;
            }
        }
        
        /**
         * Sets the "ArrearsCount" element
         */
        public void setArrearsCount(java.math.BigDecimal arrearsCount)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ARREARSCOUNT$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ARREARSCOUNT$0);
                }
                target.setBigDecimalValue(arrearsCount);
            }
        }
        
        /**
         * Sets (as xml) the "ArrearsCount" element
         */
        public void xsetArrearsCount(org.apache.xmlbeans.XmlDecimal arrearsCount)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDecimal target = null;
                target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(ARREARSCOUNT$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(ARREARSCOUNT$0);
                }
                target.set(arrearsCount);
            }
        }
        
        /**
         * Unsets the "ArrearsCount" element
         */
        public void unsetArrearsCount()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(ARREARSCOUNT$0, 0);
            }
        }
    }
    /**
     * An XML OverLimit(@).
     *
     * This is a complex type.
     */
    public static class OverLimitImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.OverLimit
    {
        private static final long serialVersionUID = 1L;
        
        public OverLimitImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName TOTALOVERLIMIT$0 = 
            new javax.xml.namespace.QName("", "TotalOverLimit");
        private static final javax.xml.namespace.QName OVERLIMITCOUNT$2 = 
            new javax.xml.namespace.QName("", "OverLimitCount");
        private static final javax.xml.namespace.QName LASTOVERLIMITDT$4 = 
            new javax.xml.namespace.QName("", "LastOverLimitDt");
        
        
        /**
         * Gets the "TotalOverLimit" element
         */
        public java.math.BigDecimal getTotalOverLimit()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTALOVERLIMIT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getBigDecimalValue();
            }
        }
        
        /**
         * Gets (as xml) the "TotalOverLimit" element
         */
        public org.apache.xmlbeans.XmlDecimal xgetTotalOverLimit()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDecimal target = null;
                target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(TOTALOVERLIMIT$0, 0);
                return target;
            }
        }
        
        /**
         * True if has "TotalOverLimit" element
         */
        public boolean isSetTotalOverLimit()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(TOTALOVERLIMIT$0) != 0;
            }
        }
        
        /**
         * Sets the "TotalOverLimit" element
         */
        public void setTotalOverLimit(java.math.BigDecimal totalOverLimit)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTALOVERLIMIT$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOTALOVERLIMIT$0);
                }
                target.setBigDecimalValue(totalOverLimit);
            }
        }
        
        /**
         * Sets (as xml) the "TotalOverLimit" element
         */
        public void xsetTotalOverLimit(org.apache.xmlbeans.XmlDecimal totalOverLimit)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDecimal target = null;
                target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(TOTALOVERLIMIT$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(TOTALOVERLIMIT$0);
                }
                target.set(totalOverLimit);
            }
        }
        
        /**
         * Unsets the "TotalOverLimit" element
         */
        public void unsetTotalOverLimit()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(TOTALOVERLIMIT$0, 0);
            }
        }
        
        /**
         * Gets the "OverLimitCount" element
         */
        public java.math.BigDecimal getOverLimitCount()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVERLIMITCOUNT$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getBigDecimalValue();
            }
        }
        
        /**
         * Gets (as xml) the "OverLimitCount" element
         */
        public org.apache.xmlbeans.XmlDecimal xgetOverLimitCount()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDecimal target = null;
                target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(OVERLIMITCOUNT$2, 0);
                return target;
            }
        }
        
        /**
         * True if has "OverLimitCount" element
         */
        public boolean isSetOverLimitCount()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(OVERLIMITCOUNT$2) != 0;
            }
        }
        
        /**
         * Sets the "OverLimitCount" element
         */
        public void setOverLimitCount(java.math.BigDecimal overLimitCount)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVERLIMITCOUNT$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OVERLIMITCOUNT$2);
                }
                target.setBigDecimalValue(overLimitCount);
            }
        }
        
        /**
         * Sets (as xml) the "OverLimitCount" element
         */
        public void xsetOverLimitCount(org.apache.xmlbeans.XmlDecimal overLimitCount)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDecimal target = null;
                target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(OVERLIMITCOUNT$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(OVERLIMITCOUNT$2);
                }
                target.set(overLimitCount);
            }
        }
        
        /**
         * Unsets the "OverLimitCount" element
         */
        public void unsetOverLimitCount()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(OVERLIMITCOUNT$2, 0);
            }
        }
        
        /**
         * Gets the "LastOverLimitDt" element
         */
        public java.util.Calendar getLastOverLimitDt()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTOVERLIMITDT$4, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getCalendarValue();
            }
        }
        
        /**
         * Gets (as xml) the "LastOverLimitDt" element
         */
        public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetLastOverLimitDt()
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(LASTOVERLIMITDT$4, 0);
                return target;
            }
        }
        
        /**
         * True if has "LastOverLimitDt" element
         */
        public boolean isSetLastOverLimitDt()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(LASTOVERLIMITDT$4) != 0;
            }
        }
        
        /**
         * Sets the "LastOverLimitDt" element
         */
        public void setLastOverLimitDt(java.util.Calendar lastOverLimitDt)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTOVERLIMITDT$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LASTOVERLIMITDT$4);
                }
                target.setCalendarValue(lastOverLimitDt);
            }
        }
        
        /**
         * Sets (as xml) the "LastOverLimitDt" element
         */
        public void xsetLastOverLimitDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType lastOverLimitDt)
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(LASTOVERLIMITDT$4, 0);
                if (target == null)
                {
                    target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(LASTOVERLIMITDT$4);
                }
                target.set(lastOverLimitDt);
            }
        }
        
        /**
         * Unsets the "LastOverLimitDt" element
         */
        public void unsetLastOverLimitDt()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(LASTOVERLIMITDT$4, 0);
            }
        }
    }
    /**
     * An XML CardProdType(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType$CardProdType.
     */
    public static class CardProdTypeImpl extends org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx implements com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardProdType
    {
        private static final long serialVersionUID = 1L;
        
        public CardProdTypeImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected CardProdTypeImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML SvcProvider(@).
     *
     * This is a complex type.
     */
    public static class SvcProviderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.SvcProvider
    {
        private static final long serialVersionUID = 1L;
        
        public SvcProviderImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName PROVIDERID$0 = 
            new javax.xml.namespace.QName("", "ProviderId");
        private static final javax.xml.namespace.QName PROVIDERNAME$2 = 
            new javax.xml.namespace.QName("", "ProviderName");
        private static final javax.xml.namespace.QName SVCLVL$4 = 
            new javax.xml.namespace.QName("", "SvcLvl");
        
        
        /**
         * Gets the "ProviderId" element
         */
        public java.lang.String getProviderId()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROVIDERID$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "ProviderId" element
         */
        public org.apache.xmlbeans.XmlString xgetProviderId()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROVIDERID$0, 0);
                return target;
            }
        }
        
        /**
         * True if has "ProviderId" element
         */
        public boolean isSetProviderId()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(PROVIDERID$0) != 0;
            }
        }
        
        /**
         * Sets the "ProviderId" element
         */
        public void setProviderId(java.lang.String providerId)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROVIDERID$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROVIDERID$0);
                }
                target.setStringValue(providerId);
            }
        }
        
        /**
         * Sets (as xml) the "ProviderId" element
         */
        public void xsetProviderId(org.apache.xmlbeans.XmlString providerId)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROVIDERID$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PROVIDERID$0);
                }
                target.set(providerId);
            }
        }
        
        /**
         * Unsets the "ProviderId" element
         */
        public void unsetProviderId()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(PROVIDERID$0, 0);
            }
        }
        
        /**
         * Gets the "ProviderName" element
         */
        public java.lang.String getProviderName()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROVIDERNAME$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "ProviderName" element
         */
        public org.apache.xmlbeans.XmlString xgetProviderName()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROVIDERNAME$2, 0);
                return target;
            }
        }
        
        /**
         * True if has "ProviderName" element
         */
        public boolean isSetProviderName()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(PROVIDERNAME$2) != 0;
            }
        }
        
        /**
         * Sets the "ProviderName" element
         */
        public void setProviderName(java.lang.String providerName)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROVIDERNAME$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROVIDERNAME$2);
                }
                target.setStringValue(providerName);
            }
        }
        
        /**
         * Sets (as xml) the "ProviderName" element
         */
        public void xsetProviderName(org.apache.xmlbeans.XmlString providerName)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROVIDERNAME$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PROVIDERNAME$2);
                }
                target.set(providerName);
            }
        }
        
        /**
         * Unsets the "ProviderName" element
         */
        public void unsetProviderName()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(PROVIDERNAME$2, 0);
            }
        }
        
        /**
         * Gets the "SvcLvl" element
         */
        public java.lang.String getSvcLvl()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SVCLVL$4, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "SvcLvl" element
         */
        public org.apache.xmlbeans.XmlString xgetSvcLvl()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SVCLVL$4, 0);
                return target;
            }
        }
        
        /**
         * True if has "SvcLvl" element
         */
        public boolean isSetSvcLvl()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SVCLVL$4) != 0;
            }
        }
        
        /**
         * Sets the "SvcLvl" element
         */
        public void setSvcLvl(java.lang.String svcLvl)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SVCLVL$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SVCLVL$4);
                }
                target.setStringValue(svcLvl);
            }
        }
        
        /**
         * Sets (as xml) the "SvcLvl" element
         */
        public void xsetSvcLvl(org.apache.xmlbeans.XmlString svcLvl)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SVCLVL$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SVCLVL$4);
                }
                target.set(svcLvl);
            }
        }
        
        /**
         * Unsets the "SvcLvl" element
         */
        public void unsetSvcLvl()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SVCLVL$4, 0);
            }
        }
    }
    /**
     * An XML CardSubAccounts(@).
     *
     * This is a complex type.
     */
    public static class CardSubAccountsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType.CardSubAccounts
    {
        private static final long serialVersionUID = 1L;
        
        public CardSubAccountsImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName CARDSUBACCOUNT$0 = 
            new javax.xml.namespace.QName("", "CardSubAccount");
        
        
        /**
         * Gets array of all "CardSubAccount" elements
         */
        public com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType[] getCardSubAccountArray()
        {
            synchronized (monitor())
            {
                check_orphaned();
                java.util.List targetList = new java.util.ArrayList();
                get_store().find_all_element_users(CARDSUBACCOUNT$0, targetList);
                com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType[] result = new com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType[targetList.size()];
                targetList.toArray(result);
                return result;
            }
        }
        
        /**
         * Gets ith "CardSubAccount" element
         */
        public com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType getCardSubAccountArray(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType target = null;
                target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType)get_store().find_element_user(CARDSUBACCOUNT$0, i);
                if (target == null)
                {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        /**
         * Returns number of "CardSubAccount" element
         */
        public int sizeOfCardSubAccountArray()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(CARDSUBACCOUNT$0);
            }
        }
        
        /**
         * Sets array of all "CardSubAccount" element  WARNING: This method is not atomicaly synchronized.
         */
        public void setCardSubAccountArray(com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType[] cardSubAccountArray)
        {
            check_orphaned();
            arraySetterHelper(cardSubAccountArray, CARDSUBACCOUNT$0);
        }
        
        /**
         * Sets ith "CardSubAccount" element
         */
        public void setCardSubAccountArray(int i, com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType cardSubAccount)
        {
            generatedSetterHelperImpl(cardSubAccount, CARDSUBACCOUNT$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
        }
        
        /**
         * Inserts and returns a new empty value (as xml) as the ith "CardSubAccount" element
         */
        public com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType insertNewCardSubAccount(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType target = null;
                target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType)get_store().insert_element_user(CARDSUBACCOUNT$0, i);
                return target;
            }
        }
        
        /**
         * Appends and returns a new empty value (as xml) as the last "CardSubAccount" element
         */
        public com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType addNewCardSubAccount()
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType target = null;
                target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType)get_store().add_element_user(CARDSUBACCOUNT$0);
                return target;
            }
        }
        
        /**
         * Removes the ith "CardSubAccount" element
         */
        public void removeCardSubAccount(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(CARDSUBACCOUNT$0, i);
            }
        }
    }
}
