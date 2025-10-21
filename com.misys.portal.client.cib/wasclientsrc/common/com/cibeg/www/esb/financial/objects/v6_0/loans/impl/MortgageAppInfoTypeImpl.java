/*
 * XML Type:  MortgageAppInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.loans.MortgageAppInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.loans.impl;
/**
 * An XML MortgageAppInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/loans).
 *
 * This is a complex type.
 */
public class MortgageAppInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.loans.MortgageAppInfoType
{
    private static final long serialVersionUID = 1L;
    
    public MortgageAppInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName APPLICATIONNUMBER$0 = 
        new javax.xml.namespace.QName("", "ApplicationNumber");
    private static final javax.xml.namespace.QName PARTYIDENT$2 = 
        new javax.xml.namespace.QName("", "PartyIdent");
    private static final javax.xml.namespace.QName APPRTNUM$4 = 
        new javax.xml.namespace.QName("", "ApprtNum");
    private static final javax.xml.namespace.QName PRODUCTTYPE$6 = 
        new javax.xml.namespace.QName("", "ProductType");
    private static final javax.xml.namespace.QName APPLRECIEVEDDT$8 = 
        new javax.xml.namespace.QName("", "ApplRecievedDt");
    private static final javax.xml.namespace.QName APPLREVISEDT$10 = 
        new javax.xml.namespace.QName("", "ApplReviseDt");
    private static final javax.xml.namespace.QName ORIGINALREVAPP$12 = 
        new javax.xml.namespace.QName("", "OriginalRevAPP");
    private static final javax.xml.namespace.QName APPSOURCECODE$14 = 
        new javax.xml.namespace.QName("", "AppSourceCode");
    private static final javax.xml.namespace.QName SALESAGENTCODE$16 = 
        new javax.xml.namespace.QName("", "SalesAgentCode");
    private static final javax.xml.namespace.QName BANKREMARKS$18 = 
        new javax.xml.namespace.QName("", "BankRemarks");
    private static final javax.xml.namespace.QName ISCORERATE$20 = 
        new javax.xml.namespace.QName("", "IscoreRate");
    private static final javax.xml.namespace.QName PROPERTYINFO$22 = 
        new javax.xml.namespace.QName("", "PropertyInfo");
    private static final javax.xml.namespace.QName COLLATERALINFO$24 = 
        new javax.xml.namespace.QName("", "CollateralInfo");
    private static final javax.xml.namespace.QName CCINFO$26 = 
        new javax.xml.namespace.QName("", "CCInfo");
    private static final javax.xml.namespace.QName PROGRAMCODE$28 = 
        new javax.xml.namespace.QName("", "ProgramCode");
    private static final javax.xml.namespace.QName SEGMENTCODE$30 = 
        new javax.xml.namespace.QName("", "SegmentCode");
    private static final javax.xml.namespace.QName CREDITPRODINFODETAILS$32 = 
        new javax.xml.namespace.QName("", "CreditProdInfoDetails");
    private static final javax.xml.namespace.QName TOTALLOANSEMI$34 = 
        new javax.xml.namespace.QName("", "TotalLoansEMI");
    private static final javax.xml.namespace.QName LTVRATIO$36 = 
        new javax.xml.namespace.QName("", "LTVRatio");
    private static final javax.xml.namespace.QName CIBINSTALL$38 = 
        new javax.xml.namespace.QName("", "CIBInstall");
    private static final javax.xml.namespace.QName OTHERBANKINSTALL$40 = 
        new javax.xml.namespace.QName("", "OtherBankInstall");
    private static final javax.xml.namespace.QName DBRRATIO$42 = 
        new javax.xml.namespace.QName("", "DBRRatio");
    private static final javax.xml.namespace.QName CALCDBRIND$44 = 
        new javax.xml.namespace.QName("", "CalcDBRInd");
    private static final javax.xml.namespace.QName RECIEVEDDOCUMENTS$46 = 
        new javax.xml.namespace.QName("", "RecievedDocuments");
    private static final javax.xml.namespace.QName POSTAPPROVALDOCUMENTS$48 = 
        new javax.xml.namespace.QName("", "PostApprovalDocuments");
    private static final javax.xml.namespace.QName BOOKREMARKS$50 = 
        new javax.xml.namespace.QName("", "BookRemarks");
    private static final javax.xml.namespace.QName BENEFICIARYNAME$52 = 
        new javax.xml.namespace.QName("", "BeneficiaryName");
    private static final javax.xml.namespace.QName BENEFICIARYAMT$54 = 
        new javax.xml.namespace.QName("", "BeneficiaryAmt");
    private static final javax.xml.namespace.QName DECISION$56 = 
        new javax.xml.namespace.QName("", "Decision");
    private static final javax.xml.namespace.QName DECISIONREASON$58 = 
        new javax.xml.namespace.QName("", "DecisionReason");
    private static final javax.xml.namespace.QName DECISIONDT$60 = 
        new javax.xml.namespace.QName("", "DecisionDt");
    private static final javax.xml.namespace.QName FINALDECISIONDT$62 = 
        new javax.xml.namespace.QName("", "FinalDecisionDt");
    private static final javax.xml.namespace.QName APPAUTHORIZER$64 = 
        new javax.xml.namespace.QName("", "AppAuthorizer");
    private static final javax.xml.namespace.QName APPINPUTTER$66 = 
        new javax.xml.namespace.QName("", "AppInputter");
    
    
    /**
     * Gets the "ApplicationNumber" element
     */
    public java.lang.String getApplicationNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLICATIONNUMBER$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ApplicationNumber" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetApplicationNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(APPLICATIONNUMBER$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "ApplicationNumber" element
     */
    public boolean isSetApplicationNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPLICATIONNUMBER$0) != 0;
        }
    }
    
    /**
     * Sets the "ApplicationNumber" element
     */
    public void setApplicationNumber(java.lang.String applicationNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLICATIONNUMBER$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPLICATIONNUMBER$0);
            }
            target.setStringValue(applicationNumber);
        }
    }
    
    /**
     * Sets (as xml) the "ApplicationNumber" element
     */
    public void xsetApplicationNumber(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type applicationNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(APPLICATIONNUMBER$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(APPLICATIONNUMBER$0);
            }
            target.set(applicationNumber);
        }
    }
    
    /**
     * Unsets the "ApplicationNumber" element
     */
    public void unsetApplicationNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPLICATIONNUMBER$0, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$2, 0);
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
    public void xsetPartyIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(PARTYIDENT$2);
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
     * Gets the "ApprtNum" element
     */
    public java.lang.String getApprtNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPRTNUM$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ApprtNum" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type xgetApprtNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type)get_store().find_element_user(APPRTNUM$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "ApprtNum" element
     */
    public boolean isSetApprtNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPRTNUM$4) != 0;
        }
    }
    
    /**
     * Sets the "ApprtNum" element
     */
    public void setApprtNum(java.lang.String apprtNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPRTNUM$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPRTNUM$4);
            }
            target.setStringValue(apprtNum);
        }
    }
    
    /**
     * Sets (as xml) the "ApprtNum" element
     */
    public void xsetApprtNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type apprtNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type)get_store().find_element_user(APPRTNUM$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type)get_store().add_element_user(APPRTNUM$4);
            }
            target.set(apprtNum);
        }
    }
    
    /**
     * Unsets the "ApprtNum" element
     */
    public void unsetApprtNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPRTNUM$4, 0);
        }
    }
    
    /**
     * Gets the "ProductType" element
     */
    public java.lang.String getProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTTYPE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProductType" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type xgetProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().find_element_user(PRODUCTTYPE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ProductType" element
     */
    public boolean isSetProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRODUCTTYPE$6) != 0;
        }
    }
    
    /**
     * Sets the "ProductType" element
     */
    public void setProductType(java.lang.String productType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTTYPE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRODUCTTYPE$6);
            }
            target.setStringValue(productType);
        }
    }
    
    /**
     * Sets (as xml) the "ProductType" element
     */
    public void xsetProductType(com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type productType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().find_element_user(PRODUCTTYPE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().add_element_user(PRODUCTTYPE$6);
            }
            target.set(productType);
        }
    }
    
    /**
     * Unsets the "ProductType" element
     */
    public void unsetProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRODUCTTYPE$6, 0);
        }
    }
    
    /**
     * Gets the "ApplRecievedDt" element
     */
    public java.util.Calendar getApplRecievedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLRECIEVEDDT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ApplRecievedDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetApplRecievedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(APPLRECIEVEDDT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "ApplRecievedDt" element
     */
    public boolean isSetApplRecievedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPLRECIEVEDDT$8) != 0;
        }
    }
    
    /**
     * Sets the "ApplRecievedDt" element
     */
    public void setApplRecievedDt(java.util.Calendar applRecievedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLRECIEVEDDT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPLRECIEVEDDT$8);
            }
            target.setCalendarValue(applRecievedDt);
        }
    }
    
    /**
     * Sets (as xml) the "ApplRecievedDt" element
     */
    public void xsetApplRecievedDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType applRecievedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(APPLRECIEVEDDT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(APPLRECIEVEDDT$8);
            }
            target.set(applRecievedDt);
        }
    }
    
    /**
     * Unsets the "ApplRecievedDt" element
     */
    public void unsetApplRecievedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPLRECIEVEDDT$8, 0);
        }
    }
    
    /**
     * Gets the "ApplReviseDt" element
     */
    public java.util.Calendar getApplReviseDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLREVISEDT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ApplReviseDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetApplReviseDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(APPLREVISEDT$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "ApplReviseDt" element
     */
    public boolean isSetApplReviseDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPLREVISEDT$10) != 0;
        }
    }
    
    /**
     * Sets the "ApplReviseDt" element
     */
    public void setApplReviseDt(java.util.Calendar applReviseDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLREVISEDT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPLREVISEDT$10);
            }
            target.setCalendarValue(applReviseDt);
        }
    }
    
    /**
     * Sets (as xml) the "ApplReviseDt" element
     */
    public void xsetApplReviseDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType applReviseDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(APPLREVISEDT$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(APPLREVISEDT$10);
            }
            target.set(applReviseDt);
        }
    }
    
    /**
     * Unsets the "ApplReviseDt" element
     */
    public void unsetApplReviseDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPLREVISEDT$10, 0);
        }
    }
    
    /**
     * Gets the "OriginalRevAPP" element
     */
    public java.lang.String getOriginalRevAPP()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORIGINALREVAPP$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OriginalRevAPP" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetOriginalRevAPP()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(ORIGINALREVAPP$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "OriginalRevAPP" element
     */
    public boolean isSetOriginalRevAPP()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORIGINALREVAPP$12) != 0;
        }
    }
    
    /**
     * Sets the "OriginalRevAPP" element
     */
    public void setOriginalRevAPP(java.lang.String originalRevAPP)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORIGINALREVAPP$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORIGINALREVAPP$12);
            }
            target.setStringValue(originalRevAPP);
        }
    }
    
    /**
     * Sets (as xml) the "OriginalRevAPP" element
     */
    public void xsetOriginalRevAPP(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type originalRevAPP)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(ORIGINALREVAPP$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(ORIGINALREVAPP$12);
            }
            target.set(originalRevAPP);
        }
    }
    
    /**
     * Unsets the "OriginalRevAPP" element
     */
    public void unsetOriginalRevAPP()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORIGINALREVAPP$12, 0);
        }
    }
    
    /**
     * Gets the "AppSourceCode" element
     */
    public java.lang.String getAppSourceCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPSOURCECODE$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AppSourceCode" element
     */
    public org.apache.xmlbeans.XmlString xgetAppSourceCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(APPSOURCECODE$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "AppSourceCode" element
     */
    public boolean isSetAppSourceCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPSOURCECODE$14) != 0;
        }
    }
    
    /**
     * Sets the "AppSourceCode" element
     */
    public void setAppSourceCode(java.lang.String appSourceCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPSOURCECODE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPSOURCECODE$14);
            }
            target.setStringValue(appSourceCode);
        }
    }
    
    /**
     * Sets (as xml) the "AppSourceCode" element
     */
    public void xsetAppSourceCode(org.apache.xmlbeans.XmlString appSourceCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(APPSOURCECODE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(APPSOURCECODE$14);
            }
            target.set(appSourceCode);
        }
    }
    
    /**
     * Unsets the "AppSourceCode" element
     */
    public void unsetAppSourceCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPSOURCECODE$14, 0);
        }
    }
    
    /**
     * Gets the "SalesAgentCode" element
     */
    public java.lang.String getSalesAgentCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SALESAGENTCODE$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SalesAgentCode" element
     */
    public org.apache.xmlbeans.XmlString xgetSalesAgentCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SALESAGENTCODE$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "SalesAgentCode" element
     */
    public boolean isSetSalesAgentCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SALESAGENTCODE$16) != 0;
        }
    }
    
    /**
     * Sets the "SalesAgentCode" element
     */
    public void setSalesAgentCode(java.lang.String salesAgentCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SALESAGENTCODE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SALESAGENTCODE$16);
            }
            target.setStringValue(salesAgentCode);
        }
    }
    
    /**
     * Sets (as xml) the "SalesAgentCode" element
     */
    public void xsetSalesAgentCode(org.apache.xmlbeans.XmlString salesAgentCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SALESAGENTCODE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SALESAGENTCODE$16);
            }
            target.set(salesAgentCode);
        }
    }
    
    /**
     * Unsets the "SalesAgentCode" element
     */
    public void unsetSalesAgentCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SALESAGENTCODE$16, 0);
        }
    }
    
    /**
     * Gets the "BankRemarks" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.PartyRemarksType getBankRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.PartyRemarksType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.PartyRemarksType)get_store().find_element_user(BANKREMARKS$18, 0);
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
            return get_store().count_elements(BANKREMARKS$18) != 0;
        }
    }
    
    /**
     * Sets the "BankRemarks" element
     */
    public void setBankRemarks(com.cibeg.www.esb.financial.objects.v6_0.loans.PartyRemarksType bankRemarks)
    {
        generatedSetterHelperImpl(bankRemarks, BANKREMARKS$18, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "BankRemarks" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.PartyRemarksType addNewBankRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.PartyRemarksType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.PartyRemarksType)get_store().add_element_user(BANKREMARKS$18);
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
            get_store().remove_element(BANKREMARKS$18, 0);
        }
    }
    
    /**
     * Gets the "IscoreRate" element
     */
    public java.lang.String getIscoreRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISCORERATE$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IscoreRate" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type xgetIscoreRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type)get_store().find_element_user(ISCORERATE$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "IscoreRate" element
     */
    public boolean isSetIscoreRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISCORERATE$20) != 0;
        }
    }
    
    /**
     * Sets the "IscoreRate" element
     */
    public void setIscoreRate(java.lang.String iscoreRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISCORERATE$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISCORERATE$20);
            }
            target.setStringValue(iscoreRate);
        }
    }
    
    /**
     * Sets (as xml) the "IscoreRate" element
     */
    public void xsetIscoreRate(com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type iscoreRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type)get_store().find_element_user(ISCORERATE$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type)get_store().add_element_user(ISCORERATE$20);
            }
            target.set(iscoreRate);
        }
    }
    
    /**
     * Unsets the "IscoreRate" element
     */
    public void unsetIscoreRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISCORERATE$20, 0);
        }
    }
    
    /**
     * Gets the "PropertyInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType getPropertyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType)get_store().find_element_user(PROPERTYINFO$22, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PropertyInfo" element
     */
    public boolean isSetPropertyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PROPERTYINFO$22) != 0;
        }
    }
    
    /**
     * Sets the "PropertyInfo" element
     */
    public void setPropertyInfo(com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType propertyInfo)
    {
        generatedSetterHelperImpl(propertyInfo, PROPERTYINFO$22, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PropertyInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType addNewPropertyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType)get_store().add_element_user(PROPERTYINFO$22);
            return target;
        }
    }
    
    /**
     * Unsets the "PropertyInfo" element
     */
    public void unsetPropertyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PROPERTYINFO$22, 0);
        }
    }
    
    /**
     * Gets the "CollateralInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CollateralInfoType getCollateralInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CollateralInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CollateralInfoType)get_store().find_element_user(COLLATERALINFO$24, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CollateralInfo" element
     */
    public boolean isSetCollateralInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COLLATERALINFO$24) != 0;
        }
    }
    
    /**
     * Sets the "CollateralInfo" element
     */
    public void setCollateralInfo(com.cibeg.www.esb.financial.objects.v6_0.loans.CollateralInfoType collateralInfo)
    {
        generatedSetterHelperImpl(collateralInfo, COLLATERALINFO$24, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CollateralInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CollateralInfoType addNewCollateralInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CollateralInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CollateralInfoType)get_store().add_element_user(COLLATERALINFO$24);
            return target;
        }
    }
    
    /**
     * Unsets the "CollateralInfo" element
     */
    public void unsetCollateralInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COLLATERALINFO$24, 0);
        }
    }
    
    /**
     * Gets the "CCInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CCType getCCInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CCType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CCType)get_store().find_element_user(CCINFO$26, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CCInfo" element
     */
    public boolean isSetCCInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CCINFO$26) != 0;
        }
    }
    
    /**
     * Sets the "CCInfo" element
     */
    public void setCCInfo(com.cibeg.www.esb.financial.objects.v6_0.loans.CCType ccInfo)
    {
        generatedSetterHelperImpl(ccInfo, CCINFO$26, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CCInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CCType addNewCCInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CCType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CCType)get_store().add_element_user(CCINFO$26);
            return target;
        }
    }
    
    /**
     * Unsets the "CCInfo" element
     */
    public void unsetCCInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CCINFO$26, 0);
        }
    }
    
    /**
     * Gets the "ProgramCode" element
     */
    public java.lang.String getProgramCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROGRAMCODE$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProgramCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type xgetProgramCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type)get_store().find_element_user(PROGRAMCODE$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "ProgramCode" element
     */
    public boolean isSetProgramCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PROGRAMCODE$28) != 0;
        }
    }
    
    /**
     * Sets the "ProgramCode" element
     */
    public void setProgramCode(java.lang.String programCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROGRAMCODE$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROGRAMCODE$28);
            }
            target.setStringValue(programCode);
        }
    }
    
    /**
     * Sets (as xml) the "ProgramCode" element
     */
    public void xsetProgramCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type programCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type)get_store().find_element_user(PROGRAMCODE$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type)get_store().add_element_user(PROGRAMCODE$28);
            }
            target.set(programCode);
        }
    }
    
    /**
     * Unsets the "ProgramCode" element
     */
    public void unsetProgramCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PROGRAMCODE$28, 0);
        }
    }
    
    /**
     * Gets the "SegmentCode" element
     */
    public java.lang.String getSegmentCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SEGMENTCODE$30, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SegmentCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type xgetSegmentCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(SEGMENTCODE$30, 0);
            return target;
        }
    }
    
    /**
     * True if has "SegmentCode" element
     */
    public boolean isSetSegmentCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SEGMENTCODE$30) != 0;
        }
    }
    
    /**
     * Sets the "SegmentCode" element
     */
    public void setSegmentCode(java.lang.String segmentCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SEGMENTCODE$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SEGMENTCODE$30);
            }
            target.setStringValue(segmentCode);
        }
    }
    
    /**
     * Sets (as xml) the "SegmentCode" element
     */
    public void xsetSegmentCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type segmentCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(SEGMENTCODE$30, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().add_element_user(SEGMENTCODE$30);
            }
            target.set(segmentCode);
        }
    }
    
    /**
     * Unsets the "SegmentCode" element
     */
    public void unsetSegmentCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SEGMENTCODE$30, 0);
        }
    }
    
    /**
     * Gets the "CreditProdInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType getCreditProdInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType)get_store().find_element_user(CREDITPRODINFODETAILS$32, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CreditProdInfoDetails" element
     */
    public boolean isSetCreditProdInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITPRODINFODETAILS$32) != 0;
        }
    }
    
    /**
     * Sets the "CreditProdInfoDetails" element
     */
    public void setCreditProdInfoDetails(com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType creditProdInfoDetails)
    {
        generatedSetterHelperImpl(creditProdInfoDetails, CREDITPRODINFODETAILS$32, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CreditProdInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType addNewCreditProdInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType)get_store().add_element_user(CREDITPRODINFODETAILS$32);
            return target;
        }
    }
    
    /**
     * Unsets the "CreditProdInfoDetails" element
     */
    public void unsetCreditProdInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITPRODINFODETAILS$32, 0);
        }
    }
    
    /**
     * Gets the "TotalLoansEMI" element
     */
    public java.lang.String getTotalLoansEMI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTALLOANSEMI$34, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TotalLoansEMI" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type xgetTotalLoansEMI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(TOTALLOANSEMI$34, 0);
            return target;
        }
    }
    
    /**
     * True if has "TotalLoansEMI" element
     */
    public boolean isSetTotalLoansEMI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOTALLOANSEMI$34) != 0;
        }
    }
    
    /**
     * Sets the "TotalLoansEMI" element
     */
    public void setTotalLoansEMI(java.lang.String totalLoansEMI)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTALLOANSEMI$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOTALLOANSEMI$34);
            }
            target.setStringValue(totalLoansEMI);
        }
    }
    
    /**
     * Sets (as xml) the "TotalLoansEMI" element
     */
    public void xsetTotalLoansEMI(com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type totalLoansEMI)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(TOTALLOANSEMI$34, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().add_element_user(TOTALLOANSEMI$34);
            }
            target.set(totalLoansEMI);
        }
    }
    
    /**
     * Unsets the "TotalLoansEMI" element
     */
    public void unsetTotalLoansEMI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOTALLOANSEMI$34, 0);
        }
    }
    
    /**
     * Gets the "LTVRatio" element
     */
    public java.lang.String getLTVRatio()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LTVRATIO$36, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LTVRatio" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type xgetLTVRatio()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type)get_store().find_element_user(LTVRATIO$36, 0);
            return target;
        }
    }
    
    /**
     * True if has "LTVRatio" element
     */
    public boolean isSetLTVRatio()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LTVRATIO$36) != 0;
        }
    }
    
    /**
     * Sets the "LTVRatio" element
     */
    public void setLTVRatio(java.lang.String ltvRatio)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LTVRATIO$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LTVRATIO$36);
            }
            target.setStringValue(ltvRatio);
        }
    }
    
    /**
     * Sets (as xml) the "LTVRatio" element
     */
    public void xsetLTVRatio(com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type ltvRatio)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type)get_store().find_element_user(LTVRATIO$36, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type)get_store().add_element_user(LTVRATIO$36);
            }
            target.set(ltvRatio);
        }
    }
    
    /**
     * Unsets the "LTVRatio" element
     */
    public void unsetLTVRatio()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LTVRATIO$36, 0);
        }
    }
    
    /**
     * Gets the "CIBInstall" element
     */
    public java.lang.String getCIBInstall()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CIBINSTALL$38, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CIBInstall" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type xgetCIBInstall()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(CIBINSTALL$38, 0);
            return target;
        }
    }
    
    /**
     * True if has "CIBInstall" element
     */
    public boolean isSetCIBInstall()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CIBINSTALL$38) != 0;
        }
    }
    
    /**
     * Sets the "CIBInstall" element
     */
    public void setCIBInstall(java.lang.String cibInstall)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CIBINSTALL$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CIBINSTALL$38);
            }
            target.setStringValue(cibInstall);
        }
    }
    
    /**
     * Sets (as xml) the "CIBInstall" element
     */
    public void xsetCIBInstall(com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type cibInstall)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(CIBINSTALL$38, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().add_element_user(CIBINSTALL$38);
            }
            target.set(cibInstall);
        }
    }
    
    /**
     * Unsets the "CIBInstall" element
     */
    public void unsetCIBInstall()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CIBINSTALL$38, 0);
        }
    }
    
    /**
     * Gets the "OtherBankInstall" element
     */
    public java.lang.String getOtherBankInstall()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHERBANKINSTALL$40, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OtherBankInstall" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type xgetOtherBankInstall()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(OTHERBANKINSTALL$40, 0);
            return target;
        }
    }
    
    /**
     * True if has "OtherBankInstall" element
     */
    public boolean isSetOtherBankInstall()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTHERBANKINSTALL$40) != 0;
        }
    }
    
    /**
     * Sets the "OtherBankInstall" element
     */
    public void setOtherBankInstall(java.lang.String otherBankInstall)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHERBANKINSTALL$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OTHERBANKINSTALL$40);
            }
            target.setStringValue(otherBankInstall);
        }
    }
    
    /**
     * Sets (as xml) the "OtherBankInstall" element
     */
    public void xsetOtherBankInstall(com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type otherBankInstall)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(OTHERBANKINSTALL$40, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().add_element_user(OTHERBANKINSTALL$40);
            }
            target.set(otherBankInstall);
        }
    }
    
    /**
     * Unsets the "OtherBankInstall" element
     */
    public void unsetOtherBankInstall()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTHERBANKINSTALL$40, 0);
        }
    }
    
    /**
     * Gets the "DBRRatio" element
     */
    public java.lang.String getDBRRatio()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DBRRATIO$42, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DBRRatio" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type xgetDBRRatio()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().find_element_user(DBRRATIO$42, 0);
            return target;
        }
    }
    
    /**
     * True if has "DBRRatio" element
     */
    public boolean isSetDBRRatio()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DBRRATIO$42) != 0;
        }
    }
    
    /**
     * Sets the "DBRRatio" element
     */
    public void setDBRRatio(java.lang.String dbrRatio)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DBRRATIO$42, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DBRRATIO$42);
            }
            target.setStringValue(dbrRatio);
        }
    }
    
    /**
     * Sets (as xml) the "DBRRatio" element
     */
    public void xsetDBRRatio(com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type dbrRatio)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().find_element_user(DBRRATIO$42, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().add_element_user(DBRRATIO$42);
            }
            target.set(dbrRatio);
        }
    }
    
    /**
     * Unsets the "DBRRatio" element
     */
    public void unsetDBRRatio()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DBRRATIO$42, 0);
        }
    }
    
    /**
     * Gets the "CalcDBRInd" element
     */
    public boolean getCalcDBRInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CALCDBRIND$44, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "CalcDBRInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetCalcDBRInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CALCDBRIND$44, 0);
            return target;
        }
    }
    
    /**
     * True if has "CalcDBRInd" element
     */
    public boolean isSetCalcDBRInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CALCDBRIND$44) != 0;
        }
    }
    
    /**
     * Sets the "CalcDBRInd" element
     */
    public void setCalcDBRInd(boolean calcDBRInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CALCDBRIND$44, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CALCDBRIND$44);
            }
            target.setBooleanValue(calcDBRInd);
        }
    }
    
    /**
     * Sets (as xml) the "CalcDBRInd" element
     */
    public void xsetCalcDBRInd(org.apache.xmlbeans.XmlBoolean calcDBRInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CALCDBRIND$44, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(CALCDBRIND$44);
            }
            target.set(calcDBRInd);
        }
    }
    
    /**
     * Unsets the "CalcDBRInd" element
     */
    public void unsetCalcDBRInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CALCDBRIND$44, 0);
        }
    }
    
    /**
     * Gets the "RecievedDocuments" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.RecievedDocsType getRecievedDocuments()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.RecievedDocsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.RecievedDocsType)get_store().find_element_user(RECIEVEDDOCUMENTS$46, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RecievedDocuments" element
     */
    public boolean isSetRecievedDocuments()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RECIEVEDDOCUMENTS$46) != 0;
        }
    }
    
    /**
     * Sets the "RecievedDocuments" element
     */
    public void setRecievedDocuments(com.cibeg.www.esb.financial.objects.v6_0.loans.RecievedDocsType recievedDocuments)
    {
        generatedSetterHelperImpl(recievedDocuments, RECIEVEDDOCUMENTS$46, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RecievedDocuments" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.RecievedDocsType addNewRecievedDocuments()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.RecievedDocsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.RecievedDocsType)get_store().add_element_user(RECIEVEDDOCUMENTS$46);
            return target;
        }
    }
    
    /**
     * Unsets the "RecievedDocuments" element
     */
    public void unsetRecievedDocuments()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RECIEVEDDOCUMENTS$46, 0);
        }
    }
    
    /**
     * Gets the "PostApprovalDocuments" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.RecievedDocsType getPostApprovalDocuments()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.RecievedDocsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.RecievedDocsType)get_store().find_element_user(POSTAPPROVALDOCUMENTS$48, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PostApprovalDocuments" element
     */
    public boolean isSetPostApprovalDocuments()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POSTAPPROVALDOCUMENTS$48) != 0;
        }
    }
    
    /**
     * Sets the "PostApprovalDocuments" element
     */
    public void setPostApprovalDocuments(com.cibeg.www.esb.financial.objects.v6_0.loans.RecievedDocsType postApprovalDocuments)
    {
        generatedSetterHelperImpl(postApprovalDocuments, POSTAPPROVALDOCUMENTS$48, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PostApprovalDocuments" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.RecievedDocsType addNewPostApprovalDocuments()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.RecievedDocsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.RecievedDocsType)get_store().add_element_user(POSTAPPROVALDOCUMENTS$48);
            return target;
        }
    }
    
    /**
     * Unsets the "PostApprovalDocuments" element
     */
    public void unsetPostApprovalDocuments()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POSTAPPROVALDOCUMENTS$48, 0);
        }
    }
    
    /**
     * Gets the "BookRemarks" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.BookRemarksType getBookRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.BookRemarksType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.BookRemarksType)get_store().find_element_user(BOOKREMARKS$50, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "BookRemarks" element
     */
    public boolean isSetBookRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BOOKREMARKS$50) != 0;
        }
    }
    
    /**
     * Sets the "BookRemarks" element
     */
    public void setBookRemarks(com.cibeg.www.esb.financial.objects.v6_0.loans.BookRemarksType bookRemarks)
    {
        generatedSetterHelperImpl(bookRemarks, BOOKREMARKS$50, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "BookRemarks" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.BookRemarksType addNewBookRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.BookRemarksType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.BookRemarksType)get_store().add_element_user(BOOKREMARKS$50);
            return target;
        }
    }
    
    /**
     * Unsets the "BookRemarks" element
     */
    public void unsetBookRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BOOKREMARKS$50, 0);
        }
    }
    
    /**
     * Gets the "BeneficiaryName" element
     */
    public java.lang.String getBeneficiaryName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFICIARYNAME$52, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BeneficiaryName" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type xgetBeneficiaryName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(BENEFICIARYNAME$52, 0);
            return target;
        }
    }
    
    /**
     * True if has "BeneficiaryName" element
     */
    public boolean isSetBeneficiaryName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BENEFICIARYNAME$52) != 0;
        }
    }
    
    /**
     * Sets the "BeneficiaryName" element
     */
    public void setBeneficiaryName(java.lang.String beneficiaryName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFICIARYNAME$52, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENEFICIARYNAME$52);
            }
            target.setStringValue(beneficiaryName);
        }
    }
    
    /**
     * Sets (as xml) the "BeneficiaryName" element
     */
    public void xsetBeneficiaryName(com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type beneficiaryName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(BENEFICIARYNAME$52, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().add_element_user(BENEFICIARYNAME$52);
            }
            target.set(beneficiaryName);
        }
    }
    
    /**
     * Unsets the "BeneficiaryName" element
     */
    public void unsetBeneficiaryName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BENEFICIARYNAME$52, 0);
        }
    }
    
    /**
     * Gets the "BeneficiaryAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getBeneficiaryAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(BENEFICIARYAMT$54, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "BeneficiaryAmt" element
     */
    public boolean isSetBeneficiaryAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BENEFICIARYAMT$54) != 0;
        }
    }
    
    /**
     * Sets the "BeneficiaryAmt" element
     */
    public void setBeneficiaryAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType beneficiaryAmt)
    {
        generatedSetterHelperImpl(beneficiaryAmt, BENEFICIARYAMT$54, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "BeneficiaryAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewBeneficiaryAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(BENEFICIARYAMT$54);
            return target;
        }
    }
    
    /**
     * Unsets the "BeneficiaryAmt" element
     */
    public void unsetBeneficiaryAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BENEFICIARYAMT$54, 0);
        }
    }
    
    /**
     * Gets the "Decision" element
     */
    public java.lang.String getDecision()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DECISION$56, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Decision" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type xgetDecision()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(DECISION$56, 0);
            return target;
        }
    }
    
    /**
     * True if has "Decision" element
     */
    public boolean isSetDecision()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DECISION$56) != 0;
        }
    }
    
    /**
     * Sets the "Decision" element
     */
    public void setDecision(java.lang.String decision)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DECISION$56, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DECISION$56);
            }
            target.setStringValue(decision);
        }
    }
    
    /**
     * Sets (as xml) the "Decision" element
     */
    public void xsetDecision(com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type decision)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(DECISION$56, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().add_element_user(DECISION$56);
            }
            target.set(decision);
        }
    }
    
    /**
     * Unsets the "Decision" element
     */
    public void unsetDecision()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DECISION$56, 0);
        }
    }
    
    /**
     * Gets the "DecisionReason" element
     */
    public java.lang.String getDecisionReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DECISIONREASON$58, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DecisionReason" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type xgetDecisionReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(DECISIONREASON$58, 0);
            return target;
        }
    }
    
    /**
     * True if has "DecisionReason" element
     */
    public boolean isSetDecisionReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DECISIONREASON$58) != 0;
        }
    }
    
    /**
     * Sets the "DecisionReason" element
     */
    public void setDecisionReason(java.lang.String decisionReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DECISIONREASON$58, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DECISIONREASON$58);
            }
            target.setStringValue(decisionReason);
        }
    }
    
    /**
     * Sets (as xml) the "DecisionReason" element
     */
    public void xsetDecisionReason(com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type decisionReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(DECISIONREASON$58, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().add_element_user(DECISIONREASON$58);
            }
            target.set(decisionReason);
        }
    }
    
    /**
     * Unsets the "DecisionReason" element
     */
    public void unsetDecisionReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DECISIONREASON$58, 0);
        }
    }
    
    /**
     * Gets the "DecisionDt" element
     */
    public java.util.Calendar getDecisionDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DECISIONDT$60, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "DecisionDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetDecisionDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(DECISIONDT$60, 0);
            return target;
        }
    }
    
    /**
     * True if has "DecisionDt" element
     */
    public boolean isSetDecisionDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DECISIONDT$60) != 0;
        }
    }
    
    /**
     * Sets the "DecisionDt" element
     */
    public void setDecisionDt(java.util.Calendar decisionDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DECISIONDT$60, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DECISIONDT$60);
            }
            target.setCalendarValue(decisionDt);
        }
    }
    
    /**
     * Sets (as xml) the "DecisionDt" element
     */
    public void xsetDecisionDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType decisionDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(DECISIONDT$60, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(DECISIONDT$60);
            }
            target.set(decisionDt);
        }
    }
    
    /**
     * Unsets the "DecisionDt" element
     */
    public void unsetDecisionDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DECISIONDT$60, 0);
        }
    }
    
    /**
     * Gets the "FinalDecisionDt" element
     */
    public java.util.Calendar getFinalDecisionDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FINALDECISIONDT$62, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "FinalDecisionDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetFinalDecisionDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(FINALDECISIONDT$62, 0);
            return target;
        }
    }
    
    /**
     * True if has "FinalDecisionDt" element
     */
    public boolean isSetFinalDecisionDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FINALDECISIONDT$62) != 0;
        }
    }
    
    /**
     * Sets the "FinalDecisionDt" element
     */
    public void setFinalDecisionDt(java.util.Calendar finalDecisionDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FINALDECISIONDT$62, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FINALDECISIONDT$62);
            }
            target.setCalendarValue(finalDecisionDt);
        }
    }
    
    /**
     * Sets (as xml) the "FinalDecisionDt" element
     */
    public void xsetFinalDecisionDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType finalDecisionDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(FINALDECISIONDT$62, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(FINALDECISIONDT$62);
            }
            target.set(finalDecisionDt);
        }
    }
    
    /**
     * Unsets the "FinalDecisionDt" element
     */
    public void unsetFinalDecisionDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FINALDECISIONDT$62, 0);
        }
    }
    
    /**
     * Gets the "AppAuthorizer" element
     */
    public java.lang.String getAppAuthorizer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPAUTHORIZER$64, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AppAuthorizer" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type xgetAppAuthorizer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(APPAUTHORIZER$64, 0);
            return target;
        }
    }
    
    /**
     * True if has "AppAuthorizer" element
     */
    public boolean isSetAppAuthorizer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPAUTHORIZER$64) != 0;
        }
    }
    
    /**
     * Sets the "AppAuthorizer" element
     */
    public void setAppAuthorizer(java.lang.String appAuthorizer)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPAUTHORIZER$64, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPAUTHORIZER$64);
            }
            target.setStringValue(appAuthorizer);
        }
    }
    
    /**
     * Sets (as xml) the "AppAuthorizer" element
     */
    public void xsetAppAuthorizer(com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type appAuthorizer)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(APPAUTHORIZER$64, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().add_element_user(APPAUTHORIZER$64);
            }
            target.set(appAuthorizer);
        }
    }
    
    /**
     * Unsets the "AppAuthorizer" element
     */
    public void unsetAppAuthorizer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPAUTHORIZER$64, 0);
        }
    }
    
    /**
     * Gets the "AppInputter" element
     */
    public java.lang.String getAppInputter()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPINPUTTER$66, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AppInputter" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type xgetAppInputter()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(APPINPUTTER$66, 0);
            return target;
        }
    }
    
    /**
     * True if has "AppInputter" element
     */
    public boolean isSetAppInputter()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPINPUTTER$66) != 0;
        }
    }
    
    /**
     * Sets the "AppInputter" element
     */
    public void setAppInputter(java.lang.String appInputter)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPINPUTTER$66, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPINPUTTER$66);
            }
            target.setStringValue(appInputter);
        }
    }
    
    /**
     * Sets (as xml) the "AppInputter" element
     */
    public void xsetAppInputter(com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type appInputter)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(APPINPUTTER$66, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().add_element_user(APPINPUTTER$66);
            }
            target.set(appInputter);
        }
    }
    
    /**
     * Unsets the "AppInputter" element
     */
    public void unsetAppInputter()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPINPUTTER$66, 0);
        }
    }
}
