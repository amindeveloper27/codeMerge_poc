/*
 * XML Type:  AccountInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.account.AccountInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.account.impl;
/**
 * An XML AccountInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v6.0/Account).
 *
 * This is a complex type.
 */
public class AccountInfoDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.account.AccountInfoDetailsType
{
    private static final long serialVersionUID = 1L;
    
    public AccountInfoDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYIDENT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/commontypes", "PartyIdent");
    private static final javax.xml.namespace.QName MNEMONIC$2 = 
        new javax.xml.namespace.QName("", "Mnemonic");
    private static final javax.xml.namespace.QName ACCTNUM$4 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/commontypes", "AcctNum");
    private static final javax.xml.namespace.QName OPMODE$6 = 
        new javax.xml.namespace.QName("", "OpMode");
    private static final javax.xml.namespace.QName OPENDT$8 = 
        new javax.xml.namespace.QName("", "OpenDt");
    private static final javax.xml.namespace.QName CLOSEDDT$10 = 
        new javax.xml.namespace.QName("", "ClosedDt");
    private static final javax.xml.namespace.QName CURCODE$12 = 
        new javax.xml.namespace.QName("", "CurCode");
    private static final javax.xml.namespace.QName ACCTTITLE$14 = 
        new javax.xml.namespace.QName("", "AcctTitle");
    private static final javax.xml.namespace.QName ACCTSHORTTITLE$16 = 
        new javax.xml.namespace.QName("", "AcctShortTitle");
    private static final javax.xml.namespace.QName ACCTCAT$18 = 
        new javax.xml.namespace.QName("", "AcctCat");
    private static final javax.xml.namespace.QName BRANCHID$20 = 
        new javax.xml.namespace.QName("", "BranchId");
    private static final javax.xml.namespace.QName PRODUCTIDENT$22 = 
        new javax.xml.namespace.QName("", "ProductIdent");
    private static final javax.xml.namespace.QName ACCTTYPE$24 = 
        new javax.xml.namespace.QName("", "AcctType");
    private static final javax.xml.namespace.QName ACCTTYPEDESC$26 = 
        new javax.xml.namespace.QName("", "AcctTypeDesc");
    private static final javax.xml.namespace.QName ACCTPRODTYPE$28 = 
        new javax.xml.namespace.QName("", "AcctProdType");
    private static final javax.xml.namespace.QName ACCTBAL$30 = 
        new javax.xml.namespace.QName("", "AcctBal");
    private static final javax.xml.namespace.QName ACCTTAXTYPE$32 = 
        new javax.xml.namespace.QName("", "AcctTaxType");
    private static final javax.xml.namespace.QName ACCTSTATUS$34 = 
        new javax.xml.namespace.QName("", "AcctStatus");
    private static final javax.xml.namespace.QName ACCTTRNLIMIT$36 = 
        new javax.xml.namespace.QName("", "AcctTrnLimit");
    private static final javax.xml.namespace.QName OWNERSHIP$38 = 
        new javax.xml.namespace.QName("", "Ownership");
    private static final javax.xml.namespace.QName INTEREST$40 = 
        new javax.xml.namespace.QName("", "Interest");
    private static final javax.xml.namespace.QName STMTTIMEFRAME$42 = 
        new javax.xml.namespace.QName("", "StmtTimeFrame");
    private static final javax.xml.namespace.QName RELATIONSHIPMGR$44 = 
        new javax.xml.namespace.QName("", "RelationshipMgr");
    private static final javax.xml.namespace.QName OTHERRELATIONSHIPMGR$46 = 
        new javax.xml.namespace.QName("", "OtherRelationshipMgr");
    private static final javax.xml.namespace.QName LASTTRXDT$48 = 
        new javax.xml.namespace.QName("", "LastTrxDt");
    private static final javax.xml.namespace.QName LASTCREDITDT$50 = 
        new javax.xml.namespace.QName("", "LastCreditDt");
    private static final javax.xml.namespace.QName STLMTACCT$52 = 
        new javax.xml.namespace.QName("", "StlmtAcct");
    private static final javax.xml.namespace.QName CONTINGENT$54 = 
        new javax.xml.namespace.QName("", "CONTINGENT");
    private static final javax.xml.namespace.QName TIFLAG$56 = 
        new javax.xml.namespace.QName("", "TIFlag");
    private static final javax.xml.namespace.QName FACILITY$58 = 
        new javax.xml.namespace.QName("", "Facility");
    private static final javax.xml.namespace.QName CHQBKSENTRECIDNT$60 = 
        new javax.xml.namespace.QName("", "chqBkSentRecIdnt");
    private static final javax.xml.namespace.QName JOINTHOLDER$62 = 
        new javax.xml.namespace.QName("", "JointHolder");
    private static final javax.xml.namespace.QName INTERESTLIQTYPE$64 = 
        new javax.xml.namespace.QName("", "InterestLiqType");
    private static final javax.xml.namespace.QName INTERESTLIQACCT$66 = 
        new javax.xml.namespace.QName("", "InterestLiqAcct");
    private static final javax.xml.namespace.QName SALESREF$68 = 
        new javax.xml.namespace.QName("", "SalesRef");
    private static final javax.xml.namespace.QName CONTROLS$70 = 
        new javax.xml.namespace.QName("", "Controls");
    private static final javax.xml.namespace.QName LIMITDESC$72 = 
        new javax.xml.namespace.QName("", "LimitDesc");
    private static final javax.xml.namespace.QName CHARGEINFO$74 = 
        new javax.xml.namespace.QName("", "ChargeInfo");
    private static final javax.xml.namespace.QName ACCTBUSINESSUSE$76 = 
        new javax.xml.namespace.QName("", "AcctBusinessUse");
    private static final javax.xml.namespace.QName ACCTPURPOSE$78 = 
        new javax.xml.namespace.QName("", "AcctPurpose");
    private static final javax.xml.namespace.QName NOSTROACCTLIST$80 = 
        new javax.xml.namespace.QName("", "NostroAcctList");
    
    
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
     * Gets the "Mnemonic" element
     */
    public java.lang.String getMnemonic()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MNEMONIC$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Mnemonic" element
     */
    public org.apache.xmlbeans.XmlString xgetMnemonic()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MNEMONIC$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Mnemonic" element
     */
    public boolean isSetMnemonic()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MNEMONIC$2) != 0;
        }
    }
    
    /**
     * Sets the "Mnemonic" element
     */
    public void setMnemonic(java.lang.String mnemonic)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MNEMONIC$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MNEMONIC$2);
            }
            target.setStringValue(mnemonic);
        }
    }
    
    /**
     * Sets (as xml) the "Mnemonic" element
     */
    public void xsetMnemonic(org.apache.xmlbeans.XmlString mnemonic)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MNEMONIC$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MNEMONIC$2);
            }
            target.set(mnemonic);
        }
    }
    
    /**
     * Unsets the "Mnemonic" element
     */
    public void unsetMnemonic()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MNEMONIC$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$4, 0);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$4, 0);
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
            return get_store().count_elements(ACCTNUM$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTNUM$4);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(ACCTNUM$4);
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
            get_store().remove_element(ACCTNUM$4, 0);
        }
    }
    
    /**
     * Gets the "OpMode" element
     */
    public java.lang.String getOpMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPMODE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OpMode" element
     */
    public org.apache.xmlbeans.XmlString xgetOpMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OPMODE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "OpMode" element
     */
    public boolean isSetOpMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OPMODE$6) != 0;
        }
    }
    
    /**
     * Sets the "OpMode" element
     */
    public void setOpMode(java.lang.String opMode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPMODE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OPMODE$6);
            }
            target.setStringValue(opMode);
        }
    }
    
    /**
     * Sets (as xml) the "OpMode" element
     */
    public void xsetOpMode(org.apache.xmlbeans.XmlString opMode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OPMODE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OPMODE$6);
            }
            target.set(opMode);
        }
    }
    
    /**
     * Unsets the "OpMode" element
     */
    public void unsetOpMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OPMODE$6, 0);
        }
    }
    
    /**
     * Gets the "OpenDt" element
     */
    public java.util.Calendar getOpenDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPENDT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "OpenDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetOpenDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(OPENDT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "OpenDt" element
     */
    public boolean isSetOpenDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OPENDT$8) != 0;
        }
    }
    
    /**
     * Sets the "OpenDt" element
     */
    public void setOpenDt(java.util.Calendar openDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPENDT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OPENDT$8);
            }
            target.setCalendarValue(openDt);
        }
    }
    
    /**
     * Sets (as xml) the "OpenDt" element
     */
    public void xsetOpenDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType openDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(OPENDT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(OPENDT$8);
            }
            target.set(openDt);
        }
    }
    
    /**
     * Unsets the "OpenDt" element
     */
    public void unsetOpenDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OPENDT$8, 0);
        }
    }
    
    /**
     * Gets the "ClosedDt" element
     */
    public java.util.Calendar getClosedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSEDDT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ClosedDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetClosedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(CLOSEDDT$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "ClosedDt" element
     */
    public boolean isSetClosedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLOSEDDT$10) != 0;
        }
    }
    
    /**
     * Sets the "ClosedDt" element
     */
    public void setClosedDt(java.util.Calendar closedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSEDDT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLOSEDDT$10);
            }
            target.setCalendarValue(closedDt);
        }
    }
    
    /**
     * Sets (as xml) the "ClosedDt" element
     */
    public void xsetClosedDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType closedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(CLOSEDDT$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(CLOSEDDT$10);
            }
            target.set(closedDt);
        }
    }
    
    /**
     * Unsets the "ClosedDt" element
     */
    public void unsetClosedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLOSEDDT$10, 0);
        }
    }
    
    /**
     * Gets the "CurCode" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType getCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType)get_store().find_element_user(CURCODE$12, 0);
            if (target == null)
            {
                return null;
            }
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
    public void setCurCode(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType curCode)
    {
        generatedSetterHelperImpl(curCode, CURCODE$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurCode" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType addNewCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType)get_store().add_element_user(CURCODE$12);
            return target;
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
     * Gets array of all "AcctTitle" elements
     */
    public java.lang.String[] getAcctTitleArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ACCTTITLE$14, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "AcctTitle" element
     */
    public java.lang.String getAcctTitleArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTITLE$14, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "AcctTitle" elements
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C255Type[] xgetAcctTitleArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ACCTTITLE$14, targetList);
            com.cibeg.www.esb.common.v6_0.simpletypes.C255Type[] result = new com.cibeg.www.esb.common.v6_0.simpletypes.C255Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "AcctTitle" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C255Type xgetAcctTitleArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().find_element_user(ACCTTITLE$14, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "AcctTitle" element
     */
    public int sizeOfAcctTitleArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTTITLE$14);
        }
    }
    
    /**
     * Sets array of all "AcctTitle" element
     */
    public void setAcctTitleArray(java.lang.String[] acctTitleArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(acctTitleArray, ACCTTITLE$14);
        }
    }
    
    /**
     * Sets ith "AcctTitle" element
     */
    public void setAcctTitleArray(int i, java.lang.String acctTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTITLE$14, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(acctTitle);
        }
    }
    
    /**
     * Sets (as xml) array of all "AcctTitle" element
     */
    public void xsetAcctTitleArray(com.cibeg.www.esb.common.v6_0.simpletypes.C255Type[]acctTitleArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(acctTitleArray, ACCTTITLE$14);
        }
    }
    
    /**
     * Sets (as xml) ith "AcctTitle" element
     */
    public void xsetAcctTitleArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.C255Type acctTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().find_element_user(ACCTTITLE$14, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(acctTitle);
        }
    }
    
    /**
     * Inserts the value as the ith "AcctTitle" element
     */
    public void insertAcctTitle(int i, java.lang.String acctTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(ACCTTITLE$14, i);
            target.setStringValue(acctTitle);
        }
    }
    
    /**
     * Appends the value as the last "AcctTitle" element
     */
    public void addAcctTitle(java.lang.String acctTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTTITLE$14);
            target.setStringValue(acctTitle);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AcctTitle" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C255Type insertNewAcctTitle(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().insert_element_user(ACCTTITLE$14, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AcctTitle" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C255Type addNewAcctTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().add_element_user(ACCTTITLE$14);
            return target;
        }
    }
    
    /**
     * Removes the ith "AcctTitle" element
     */
    public void removeAcctTitle(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTTITLE$14, i);
        }
    }
    
    /**
     * Gets the "AcctShortTitle" element
     */
    public java.lang.String getAcctShortTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTSHORTTITLE$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctShortTitle" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C42Type xgetAcctShortTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C42Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C42Type)get_store().find_element_user(ACCTSHORTTITLE$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctShortTitle" element
     */
    public boolean isSetAcctShortTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTSHORTTITLE$16) != 0;
        }
    }
    
    /**
     * Sets the "AcctShortTitle" element
     */
    public void setAcctShortTitle(java.lang.String acctShortTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTSHORTTITLE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTSHORTTITLE$16);
            }
            target.setStringValue(acctShortTitle);
        }
    }
    
    /**
     * Sets (as xml) the "AcctShortTitle" element
     */
    public void xsetAcctShortTitle(com.cibeg.www.esb.common.v6_0.simpletypes.C42Type acctShortTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C42Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C42Type)get_store().find_element_user(ACCTSHORTTITLE$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C42Type)get_store().add_element_user(ACCTSHORTTITLE$16);
            }
            target.set(acctShortTitle);
        }
    }
    
    /**
     * Unsets the "AcctShortTitle" element
     */
    public void unsetAcctShortTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTSHORTTITLE$16, 0);
        }
    }
    
    /**
     * Gets the "AcctCat" element
     */
    public java.lang.String getAcctCat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTCAT$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctCat" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC45Type xgetAcctCat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC45Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC45Type)get_store().find_element_user(ACCTCAT$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctCat" element
     */
    public boolean isSetAcctCat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTCAT$18) != 0;
        }
    }
    
    /**
     * Sets the "AcctCat" element
     */
    public void setAcctCat(java.lang.String acctCat)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTCAT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTCAT$18);
            }
            target.setStringValue(acctCat);
        }
    }
    
    /**
     * Sets (as xml) the "AcctCat" element
     */
    public void xsetAcctCat(com.cibeg.www.esb.common.v6_0.simpletypes.NC45Type acctCat)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC45Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC45Type)get_store().find_element_user(ACCTCAT$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC45Type)get_store().add_element_user(ACCTCAT$18);
            }
            target.set(acctCat);
        }
    }
    
    /**
     * Unsets the "AcctCat" element
     */
    public void unsetAcctCat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTCAT$18, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHID$20, 0);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(BRANCHID$20, 0);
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
            return get_store().count_elements(BRANCHID$20) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHID$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHID$20);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(BRANCHID$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(BRANCHID$20);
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
            get_store().remove_element(BRANCHID$20, 0);
        }
    }
    
    /**
     * Gets the "ProductIdent" element
     */
    public java.lang.String getProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTIDENT$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProductIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C42Type xgetProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C42Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C42Type)get_store().find_element_user(PRODUCTIDENT$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "ProductIdent" element
     */
    public boolean isSetProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRODUCTIDENT$22) != 0;
        }
    }
    
    /**
     * Sets the "ProductIdent" element
     */
    public void setProductIdent(java.lang.String productIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTIDENT$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRODUCTIDENT$22);
            }
            target.setStringValue(productIdent);
        }
    }
    
    /**
     * Sets (as xml) the "ProductIdent" element
     */
    public void xsetProductIdent(com.cibeg.www.esb.common.v6_0.simpletypes.C42Type productIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C42Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C42Type)get_store().find_element_user(PRODUCTIDENT$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C42Type)get_store().add_element_user(PRODUCTIDENT$22);
            }
            target.set(productIdent);
        }
    }
    
    /**
     * Unsets the "ProductIdent" element
     */
    public void unsetProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRODUCTIDENT$22, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTYPE$24, 0);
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
            target = (com.cibeg.www.esb.common.v6_0.enums.AccountTypeOpenEnumType)get_store().find_element_user(ACCTTYPE$24, 0);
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
            return get_store().count_elements(ACCTTYPE$24) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTYPE$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTTYPE$24);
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
            target = (com.cibeg.www.esb.common.v6_0.enums.AccountTypeOpenEnumType)get_store().find_element_user(ACCTTYPE$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.AccountTypeOpenEnumType)get_store().add_element_user(ACCTTYPE$24);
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
            get_store().remove_element(ACCTTYPE$24, 0);
        }
    }
    
    /**
     * Gets the "AcctTypeDesc" element
     */
    public java.lang.String getAcctTypeDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTYPEDESC$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctTypeDesc" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C255Type xgetAcctTypeDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().find_element_user(ACCTTYPEDESC$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctTypeDesc" element
     */
    public boolean isSetAcctTypeDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTTYPEDESC$26) != 0;
        }
    }
    
    /**
     * Sets the "AcctTypeDesc" element
     */
    public void setAcctTypeDesc(java.lang.String acctTypeDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTYPEDESC$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTTYPEDESC$26);
            }
            target.setStringValue(acctTypeDesc);
        }
    }
    
    /**
     * Sets (as xml) the "AcctTypeDesc" element
     */
    public void xsetAcctTypeDesc(com.cibeg.www.esb.common.v6_0.simpletypes.C255Type acctTypeDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().find_element_user(ACCTTYPEDESC$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().add_element_user(ACCTTYPEDESC$26);
            }
            target.set(acctTypeDesc);
        }
    }
    
    /**
     * Unsets the "AcctTypeDesc" element
     */
    public void unsetAcctTypeDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTTYPEDESC$26, 0);
        }
    }
    
    /**
     * Gets the "AcctProdType" element
     */
    public java.lang.String getAcctProdType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTPRODTYPE$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctProdType" element
     */
    public org.apache.xmlbeans.XmlString xgetAcctProdType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCTPRODTYPE$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctProdType" element
     */
    public boolean isSetAcctProdType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTPRODTYPE$28) != 0;
        }
    }
    
    /**
     * Sets the "AcctProdType" element
     */
    public void setAcctProdType(java.lang.String acctProdType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTPRODTYPE$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTPRODTYPE$28);
            }
            target.setStringValue(acctProdType);
        }
    }
    
    /**
     * Sets (as xml) the "AcctProdType" element
     */
    public void xsetAcctProdType(org.apache.xmlbeans.XmlString acctProdType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCTPRODTYPE$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCTPRODTYPE$28);
            }
            target.set(acctProdType);
        }
    }
    
    /**
     * Unsets the "AcctProdType" element
     */
    public void unsetAcctProdType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTPRODTYPE$28, 0);
        }
    }
    
    /**
     * Gets array of all "AcctBal" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType[] getAcctBalArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ACCTBAL$30, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType[] result = new com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "AcctBal" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType getAcctBalArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType)get_store().find_element_user(ACCTBAL$30, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "AcctBal" element
     */
    public int sizeOfAcctBalArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTBAL$30);
        }
    }
    
    /**
     * Sets array of all "AcctBal" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setAcctBalArray(com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType[] acctBalArray)
    {
        check_orphaned();
        arraySetterHelper(acctBalArray, ACCTBAL$30);
    }
    
    /**
     * Sets ith "AcctBal" element
     */
    public void setAcctBalArray(int i, com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType acctBal)
    {
        generatedSetterHelperImpl(acctBal, ACCTBAL$30, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AcctBal" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType insertNewAcctBal(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType)get_store().insert_element_user(ACCTBAL$30, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AcctBal" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType addNewAcctBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType)get_store().add_element_user(ACCTBAL$30);
            return target;
        }
    }
    
    /**
     * Removes the ith "AcctBal" element
     */
    public void removeAcctBal(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTBAL$30, i);
        }
    }
    
    /**
     * Gets the "AcctTaxType" element
     */
    public java.lang.String getAcctTaxType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTAXTYPE$32, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctTaxType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.AccountTaxOpenEnumType xgetAcctTaxType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.AccountTaxOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.AccountTaxOpenEnumType)get_store().find_element_user(ACCTTAXTYPE$32, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctTaxType" element
     */
    public boolean isSetAcctTaxType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTTAXTYPE$32) != 0;
        }
    }
    
    /**
     * Sets the "AcctTaxType" element
     */
    public void setAcctTaxType(java.lang.String acctTaxType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTAXTYPE$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTTAXTYPE$32);
            }
            target.setStringValue(acctTaxType);
        }
    }
    
    /**
     * Sets (as xml) the "AcctTaxType" element
     */
    public void xsetAcctTaxType(com.cibeg.www.esb.common.v6_0.enums.AccountTaxOpenEnumType acctTaxType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.AccountTaxOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.AccountTaxOpenEnumType)get_store().find_element_user(ACCTTAXTYPE$32, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.AccountTaxOpenEnumType)get_store().add_element_user(ACCTTAXTYPE$32);
            }
            target.set(acctTaxType);
        }
    }
    
    /**
     * Unsets the "AcctTaxType" element
     */
    public void unsetAcctTaxType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTTAXTYPE$32, 0);
        }
    }
    
    /**
     * Gets the "AcctStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountStatusType getAcctStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountStatusType)get_store().find_element_user(ACCTSTATUS$34, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AcctStatus" element
     */
    public boolean isSetAcctStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTSTATUS$34) != 0;
        }
    }
    
    /**
     * Sets the "AcctStatus" element
     */
    public void setAcctStatus(com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountStatusType acctStatus)
    {
        generatedSetterHelperImpl(acctStatus, ACCTSTATUS$34, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AcctStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountStatusType addNewAcctStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountStatusType)get_store().add_element_user(ACCTSTATUS$34);
            return target;
        }
    }
    
    /**
     * Unsets the "AcctStatus" element
     */
    public void unsetAcctStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTSTATUS$34, 0);
        }
    }
    
    /**
     * Gets array of all "AcctTrnLimit" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit[] getAcctTrnLimitArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ACCTTRNLIMIT$36, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit[] result = new com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "AcctTrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit getAcctTrnLimitArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit)get_store().find_element_user(ACCTTRNLIMIT$36, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "AcctTrnLimit" element
     */
    public int sizeOfAcctTrnLimitArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTTRNLIMIT$36);
        }
    }
    
    /**
     * Sets array of all "AcctTrnLimit" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setAcctTrnLimitArray(com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit[] acctTrnLimitArray)
    {
        check_orphaned();
        arraySetterHelper(acctTrnLimitArray, ACCTTRNLIMIT$36);
    }
    
    /**
     * Sets ith "AcctTrnLimit" element
     */
    public void setAcctTrnLimitArray(int i, com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit acctTrnLimit)
    {
        generatedSetterHelperImpl(acctTrnLimit, ACCTTRNLIMIT$36, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AcctTrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit insertNewAcctTrnLimit(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit)get_store().insert_element_user(ACCTTRNLIMIT$36, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AcctTrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit addNewAcctTrnLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit)get_store().add_element_user(ACCTTRNLIMIT$36);
            return target;
        }
    }
    
    /**
     * Removes the ith "AcctTrnLimit" element
     */
    public void removeAcctTrnLimit(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTTRNLIMIT$36, i);
        }
    }
    
    /**
     * Gets the "Ownership" element
     */
    public java.lang.String getOwnership()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OWNERSHIP$38, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Ownership" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C42Type xgetOwnership()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C42Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C42Type)get_store().find_element_user(OWNERSHIP$38, 0);
            return target;
        }
    }
    
    /**
     * True if has "Ownership" element
     */
    public boolean isSetOwnership()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OWNERSHIP$38) != 0;
        }
    }
    
    /**
     * Sets the "Ownership" element
     */
    public void setOwnership(java.lang.String ownership)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OWNERSHIP$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OWNERSHIP$38);
            }
            target.setStringValue(ownership);
        }
    }
    
    /**
     * Sets (as xml) the "Ownership" element
     */
    public void xsetOwnership(com.cibeg.www.esb.common.v6_0.simpletypes.C42Type ownership)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C42Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C42Type)get_store().find_element_user(OWNERSHIP$38, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C42Type)get_store().add_element_user(OWNERSHIP$38);
            }
            target.set(ownership);
        }
    }
    
    /**
     * Unsets the "Ownership" element
     */
    public void unsetOwnership()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OWNERSHIP$38, 0);
        }
    }
    
    /**
     * Gets array of all "Interest" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType[] getInterestArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INTEREST$40, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType[] result = new com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Interest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType getInterestArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType)get_store().find_element_user(INTEREST$40, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Interest" element
     */
    public int sizeOfInterestArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTEREST$40);
        }
    }
    
    /**
     * Sets array of all "Interest" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setInterestArray(com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType[] interestArray)
    {
        check_orphaned();
        arraySetterHelper(interestArray, INTEREST$40);
    }
    
    /**
     * Sets ith "Interest" element
     */
    public void setInterestArray(int i, com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType interest)
    {
        generatedSetterHelperImpl(interest, INTEREST$40, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Interest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType insertNewInterest(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType)get_store().insert_element_user(INTEREST$40, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Interest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType addNewInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType)get_store().add_element_user(INTEREST$40);
            return target;
        }
    }
    
    /**
     * Removes the ith "Interest" element
     */
    public void removeInterest(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTEREST$40, i);
        }
    }
    
    /**
     * Gets the "StmtTimeFrame" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.StmtTimeFrameType getStmtTimeFrame()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.StmtTimeFrameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.StmtTimeFrameType)get_store().find_element_user(STMTTIMEFRAME$42, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "StmtTimeFrame" element
     */
    public boolean isSetStmtTimeFrame()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STMTTIMEFRAME$42) != 0;
        }
    }
    
    /**
     * Sets the "StmtTimeFrame" element
     */
    public void setStmtTimeFrame(com.cibeg.www.esb.financial.objects.v6_0.account.StmtTimeFrameType stmtTimeFrame)
    {
        generatedSetterHelperImpl(stmtTimeFrame, STMTTIMEFRAME$42, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "StmtTimeFrame" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.StmtTimeFrameType addNewStmtTimeFrame()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.StmtTimeFrameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.StmtTimeFrameType)get_store().add_element_user(STMTTIMEFRAME$42);
            return target;
        }
    }
    
    /**
     * Unsets the "StmtTimeFrame" element
     */
    public void unsetStmtTimeFrame()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STMTTIMEFRAME$42, 0);
        }
    }
    
    /**
     * Gets the "RelationshipMgr" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType getRelationshipMgr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType)get_store().find_element_user(RELATIONSHIPMGR$44, 0);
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
            return get_store().count_elements(RELATIONSHIPMGR$44) != 0;
        }
    }
    
    /**
     * Sets the "RelationshipMgr" element
     */
    public void setRelationshipMgr(com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType relationshipMgr)
    {
        generatedSetterHelperImpl(relationshipMgr, RELATIONSHIPMGR$44, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RelationshipMgr" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType addNewRelationshipMgr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType)get_store().add_element_user(RELATIONSHIPMGR$44);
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
            get_store().remove_element(RELATIONSHIPMGR$44, 0);
        }
    }
    
    /**
     * Gets array of all "OtherRelationshipMgr" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType[] getOtherRelationshipMgrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(OTHERRELATIONSHIPMGR$46, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType[] result = new com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "OtherRelationshipMgr" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType getOtherRelationshipMgrArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType)get_store().find_element_user(OTHERRELATIONSHIPMGR$46, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "OtherRelationshipMgr" element
     */
    public int sizeOfOtherRelationshipMgrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTHERRELATIONSHIPMGR$46);
        }
    }
    
    /**
     * Sets array of all "OtherRelationshipMgr" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setOtherRelationshipMgrArray(com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType[] otherRelationshipMgrArray)
    {
        check_orphaned();
        arraySetterHelper(otherRelationshipMgrArray, OTHERRELATIONSHIPMGR$46);
    }
    
    /**
     * Sets ith "OtherRelationshipMgr" element
     */
    public void setOtherRelationshipMgrArray(int i, com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType otherRelationshipMgr)
    {
        generatedSetterHelperImpl(otherRelationshipMgr, OTHERRELATIONSHIPMGR$46, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "OtherRelationshipMgr" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType insertNewOtherRelationshipMgr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType)get_store().insert_element_user(OTHERRELATIONSHIPMGR$46, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "OtherRelationshipMgr" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType addNewOtherRelationshipMgr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType)get_store().add_element_user(OTHERRELATIONSHIPMGR$46);
            return target;
        }
    }
    
    /**
     * Removes the ith "OtherRelationshipMgr" element
     */
    public void removeOtherRelationshipMgr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTHERRELATIONSHIPMGR$46, i);
        }
    }
    
    /**
     * Gets the "LastTrxDt" element
     */
    public java.util.Calendar getLastTrxDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTTRXDT$48, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "LastTrxDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetLastTrxDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(LASTTRXDT$48, 0);
            return target;
        }
    }
    
    /**
     * True if has "LastTrxDt" element
     */
    public boolean isSetLastTrxDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LASTTRXDT$48) != 0;
        }
    }
    
    /**
     * Sets the "LastTrxDt" element
     */
    public void setLastTrxDt(java.util.Calendar lastTrxDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTTRXDT$48, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LASTTRXDT$48);
            }
            target.setCalendarValue(lastTrxDt);
        }
    }
    
    /**
     * Sets (as xml) the "LastTrxDt" element
     */
    public void xsetLastTrxDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType lastTrxDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(LASTTRXDT$48, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(LASTTRXDT$48);
            }
            target.set(lastTrxDt);
        }
    }
    
    /**
     * Unsets the "LastTrxDt" element
     */
    public void unsetLastTrxDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LASTTRXDT$48, 0);
        }
    }
    
    /**
     * Gets the "LastCreditDt" element
     */
    public java.util.Calendar getLastCreditDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTCREDITDT$50, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "LastCreditDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetLastCreditDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(LASTCREDITDT$50, 0);
            return target;
        }
    }
    
    /**
     * True if has "LastCreditDt" element
     */
    public boolean isSetLastCreditDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LASTCREDITDT$50) != 0;
        }
    }
    
    /**
     * Sets the "LastCreditDt" element
     */
    public void setLastCreditDt(java.util.Calendar lastCreditDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTCREDITDT$50, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LASTCREDITDT$50);
            }
            target.setCalendarValue(lastCreditDt);
        }
    }
    
    /**
     * Sets (as xml) the "LastCreditDt" element
     */
    public void xsetLastCreditDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType lastCreditDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(LASTCREDITDT$50, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(LASTCREDITDT$50);
            }
            target.set(lastCreditDt);
        }
    }
    
    /**
     * Unsets the "LastCreditDt" element
     */
    public void unsetLastCreditDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LASTCREDITDT$50, 0);
        }
    }
    
    /**
     * Gets the "StlmtAcct" element
     */
    public java.lang.String getStlmtAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STLMTACCT$52, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StlmtAcct" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetStlmtAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(STLMTACCT$52, 0);
            return target;
        }
    }
    
    /**
     * True if has "StlmtAcct" element
     */
    public boolean isSetStlmtAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STLMTACCT$52) != 0;
        }
    }
    
    /**
     * Sets the "StlmtAcct" element
     */
    public void setStlmtAcct(java.lang.String stlmtAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STLMTACCT$52, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STLMTACCT$52);
            }
            target.setStringValue(stlmtAcct);
        }
    }
    
    /**
     * Sets (as xml) the "StlmtAcct" element
     */
    public void xsetStlmtAcct(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type stlmtAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(STLMTACCT$52, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(STLMTACCT$52);
            }
            target.set(stlmtAcct);
        }
    }
    
    /**
     * Unsets the "StlmtAcct" element
     */
    public void unsetStlmtAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STLMTACCT$52, 0);
        }
    }
    
    /**
     * Gets the "CONTINGENT" element
     */
    public java.lang.String getCONTINGENT()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTINGENT$54, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CONTINGENT" element
     */
    public org.apache.xmlbeans.XmlString xgetCONTINGENT()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CONTINGENT$54, 0);
            return target;
        }
    }
    
    /**
     * True if has "CONTINGENT" element
     */
    public boolean isSetCONTINGENT()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONTINGENT$54) != 0;
        }
    }
    
    /**
     * Sets the "CONTINGENT" element
     */
    public void setCONTINGENT(java.lang.String contingent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTINGENT$54, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONTINGENT$54);
            }
            target.setStringValue(contingent);
        }
    }
    
    /**
     * Sets (as xml) the "CONTINGENT" element
     */
    public void xsetCONTINGENT(org.apache.xmlbeans.XmlString contingent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CONTINGENT$54, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CONTINGENT$54);
            }
            target.set(contingent);
        }
    }
    
    /**
     * Unsets the "CONTINGENT" element
     */
    public void unsetCONTINGENT()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONTINGENT$54, 0);
        }
    }
    
    /**
     * Gets the "TIFlag" element
     */
    public java.lang.String getTIFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TIFLAG$56, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TIFlag" element
     */
    public org.apache.xmlbeans.XmlString xgetTIFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TIFLAG$56, 0);
            return target;
        }
    }
    
    /**
     * True if has "TIFlag" element
     */
    public boolean isSetTIFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TIFLAG$56) != 0;
        }
    }
    
    /**
     * Sets the "TIFlag" element
     */
    public void setTIFlag(java.lang.String tiFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TIFLAG$56, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TIFLAG$56);
            }
            target.setStringValue(tiFlag);
        }
    }
    
    /**
     * Sets (as xml) the "TIFlag" element
     */
    public void xsetTIFlag(org.apache.xmlbeans.XmlString tiFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TIFLAG$56, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TIFLAG$56);
            }
            target.set(tiFlag);
        }
    }
    
    /**
     * Unsets the "TIFlag" element
     */
    public void unsetTIFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TIFLAG$56, 0);
        }
    }
    
    /**
     * Gets the "Facility" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.FacilityType getFacility()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.FacilityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.FacilityType)get_store().find_element_user(FACILITY$58, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Facility" element
     */
    public boolean isSetFacility()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FACILITY$58) != 0;
        }
    }
    
    /**
     * Sets the "Facility" element
     */
    public void setFacility(com.cibeg.www.esb.financial.objects.v6_0.account.FacilityType facility)
    {
        generatedSetterHelperImpl(facility, FACILITY$58, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Facility" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.FacilityType addNewFacility()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.FacilityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.FacilityType)get_store().add_element_user(FACILITY$58);
            return target;
        }
    }
    
    /**
     * Unsets the "Facility" element
     */
    public void unsetFacility()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FACILITY$58, 0);
        }
    }
    
    /**
     * Gets the "chqBkSentRecIdnt" element
     */
    public boolean getChqBkSentRecIdnt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHQBKSENTRECIDNT$60, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "chqBkSentRecIdnt" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetChqBkSentRecIdnt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CHQBKSENTRECIDNT$60, 0);
            return target;
        }
    }
    
    /**
     * True if has "chqBkSentRecIdnt" element
     */
    public boolean isSetChqBkSentRecIdnt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHQBKSENTRECIDNT$60) != 0;
        }
    }
    
    /**
     * Sets the "chqBkSentRecIdnt" element
     */
    public void setChqBkSentRecIdnt(boolean chqBkSentRecIdnt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHQBKSENTRECIDNT$60, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHQBKSENTRECIDNT$60);
            }
            target.setBooleanValue(chqBkSentRecIdnt);
        }
    }
    
    /**
     * Sets (as xml) the "chqBkSentRecIdnt" element
     */
    public void xsetChqBkSentRecIdnt(org.apache.xmlbeans.XmlBoolean chqBkSentRecIdnt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CHQBKSENTRECIDNT$60, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(CHQBKSENTRECIDNT$60);
            }
            target.set(chqBkSentRecIdnt);
        }
    }
    
    /**
     * Unsets the "chqBkSentRecIdnt" element
     */
    public void unsetChqBkSentRecIdnt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHQBKSENTRECIDNT$60, 0);
        }
    }
    
    /**
     * Gets array of all "JointHolder" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType[] getJointHolderArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(JOINTHOLDER$62, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType[] result = new com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "JointHolder" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType getJointHolderArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType)get_store().find_element_user(JOINTHOLDER$62, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "JointHolder" element
     */
    public int sizeOfJointHolderArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(JOINTHOLDER$62);
        }
    }
    
    /**
     * Sets array of all "JointHolder" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setJointHolderArray(com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType[] jointHolderArray)
    {
        check_orphaned();
        arraySetterHelper(jointHolderArray, JOINTHOLDER$62);
    }
    
    /**
     * Sets ith "JointHolder" element
     */
    public void setJointHolderArray(int i, com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType jointHolder)
    {
        generatedSetterHelperImpl(jointHolder, JOINTHOLDER$62, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "JointHolder" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType insertNewJointHolder(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType)get_store().insert_element_user(JOINTHOLDER$62, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "JointHolder" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType addNewJointHolder()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType)get_store().add_element_user(JOINTHOLDER$62);
            return target;
        }
    }
    
    /**
     * Removes the ith "JointHolder" element
     */
    public void removeJointHolder(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(JOINTHOLDER$62, i);
        }
    }
    
    /**
     * Gets array of all "InterestLiqType" elements
     */
    public java.lang.String[] getInterestLiqTypeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INTERESTLIQTYPE$64, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "InterestLiqType" element
     */
    public java.lang.String getInterestLiqTypeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERESTLIQTYPE$64, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "InterestLiqType" elements
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type[] xgetInterestLiqTypeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INTERESTLIQTYPE$64, targetList);
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type[] result = new com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "InterestLiqType" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type xgetInterestLiqTypeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(INTERESTLIQTYPE$64, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "InterestLiqType" element
     */
    public int sizeOfInterestLiqTypeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTERESTLIQTYPE$64);
        }
    }
    
    /**
     * Sets array of all "InterestLiqType" element
     */
    public void setInterestLiqTypeArray(java.lang.String[] interestLiqTypeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(interestLiqTypeArray, INTERESTLIQTYPE$64);
        }
    }
    
    /**
     * Sets ith "InterestLiqType" element
     */
    public void setInterestLiqTypeArray(int i, java.lang.String interestLiqType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERESTLIQTYPE$64, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(interestLiqType);
        }
    }
    
    /**
     * Sets (as xml) array of all "InterestLiqType" element
     */
    public void xsetInterestLiqTypeArray(com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type[]interestLiqTypeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(interestLiqTypeArray, INTERESTLIQTYPE$64);
        }
    }
    
    /**
     * Sets (as xml) ith "InterestLiqType" element
     */
    public void xsetInterestLiqTypeArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type interestLiqType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(INTERESTLIQTYPE$64, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(interestLiqType);
        }
    }
    
    /**
     * Inserts the value as the ith "InterestLiqType" element
     */
    public void insertInterestLiqType(int i, java.lang.String interestLiqType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(INTERESTLIQTYPE$64, i);
            target.setStringValue(interestLiqType);
        }
    }
    
    /**
     * Appends the value as the last "InterestLiqType" element
     */
    public void addInterestLiqType(java.lang.String interestLiqType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTERESTLIQTYPE$64);
            target.setStringValue(interestLiqType);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "InterestLiqType" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type insertNewInterestLiqType(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().insert_element_user(INTERESTLIQTYPE$64, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "InterestLiqType" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type addNewInterestLiqType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().add_element_user(INTERESTLIQTYPE$64);
            return target;
        }
    }
    
    /**
     * Removes the ith "InterestLiqType" element
     */
    public void removeInterestLiqType(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTERESTLIQTYPE$64, i);
        }
    }
    
    /**
     * Gets array of all "InterestLiqAcct" elements
     */
    public java.lang.String[] getInterestLiqAcctArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INTERESTLIQACCT$66, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "InterestLiqAcct" element
     */
    public java.lang.String getInterestLiqAcctArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERESTLIQACCT$66, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "InterestLiqAcct" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType[] xgetInterestLiqAcctArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INTERESTLIQACCT$66, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType[] result = new com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "InterestLiqAcct" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType xgetInterestLiqAcctArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().find_element_user(INTERESTLIQACCT$66, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "InterestLiqAcct" element
     */
    public int sizeOfInterestLiqAcctArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTERESTLIQACCT$66);
        }
    }
    
    /**
     * Sets array of all "InterestLiqAcct" element
     */
    public void setInterestLiqAcctArray(java.lang.String[] interestLiqAcctArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(interestLiqAcctArray, INTERESTLIQACCT$66);
        }
    }
    
    /**
     * Sets ith "InterestLiqAcct" element
     */
    public void setInterestLiqAcctArray(int i, java.lang.String interestLiqAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERESTLIQACCT$66, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(interestLiqAcct);
        }
    }
    
    /**
     * Sets (as xml) array of all "InterestLiqAcct" element
     */
    public void xsetInterestLiqAcctArray(com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType[]interestLiqAcctArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(interestLiqAcctArray, INTERESTLIQACCT$66);
        }
    }
    
    /**
     * Sets (as xml) ith "InterestLiqAcct" element
     */
    public void xsetInterestLiqAcctArray(int i, com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType interestLiqAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().find_element_user(INTERESTLIQACCT$66, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(interestLiqAcct);
        }
    }
    
    /**
     * Inserts the value as the ith "InterestLiqAcct" element
     */
    public void insertInterestLiqAcct(int i, java.lang.String interestLiqAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(INTERESTLIQACCT$66, i);
            target.setStringValue(interestLiqAcct);
        }
    }
    
    /**
     * Appends the value as the last "InterestLiqAcct" element
     */
    public void addInterestLiqAcct(java.lang.String interestLiqAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTERESTLIQACCT$66);
            target.setStringValue(interestLiqAcct);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "InterestLiqAcct" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType insertNewInterestLiqAcct(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().insert_element_user(INTERESTLIQACCT$66, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "InterestLiqAcct" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType addNewInterestLiqAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().add_element_user(INTERESTLIQACCT$66);
            return target;
        }
    }
    
    /**
     * Removes the ith "InterestLiqAcct" element
     */
    public void removeInterestLiqAcct(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTERESTLIQACCT$66, i);
        }
    }
    
    /**
     * Gets the "SalesRef" element
     */
    public java.lang.String getSalesRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SALESREF$68, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SalesRef" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type xgetSalesRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type)get_store().find_element_user(SALESREF$68, 0);
            return target;
        }
    }
    
    /**
     * True if has "SalesRef" element
     */
    public boolean isSetSalesRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SALESREF$68) != 0;
        }
    }
    
    /**
     * Sets the "SalesRef" element
     */
    public void setSalesRef(java.lang.String salesRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SALESREF$68, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SALESREF$68);
            }
            target.setStringValue(salesRef);
        }
    }
    
    /**
     * Sets (as xml) the "SalesRef" element
     */
    public void xsetSalesRef(com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type salesRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type)get_store().find_element_user(SALESREF$68, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type)get_store().add_element_user(SALESREF$68);
            }
            target.set(salesRef);
        }
    }
    
    /**
     * Unsets the "SalesRef" element
     */
    public void unsetSalesRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SALESREF$68, 0);
        }
    }
    
    /**
     * Gets the "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType getControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType)get_store().find_element_user(CONTROLS$70, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Controls" element
     */
    public boolean isSetControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONTROLS$70) != 0;
        }
    }
    
    /**
     * Sets the "Controls" element
     */
    public void setControls(com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType controls)
    {
        generatedSetterHelperImpl(controls, CONTROLS$70, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType addNewControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType)get_store().add_element_user(CONTROLS$70);
            return target;
        }
    }
    
    /**
     * Unsets the "Controls" element
     */
    public void unsetControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONTROLS$70, 0);
        }
    }
    
    /**
     * Gets the "LimitDesc" element
     */
    public java.lang.String getLimitDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIMITDESC$72, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LimitDesc" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type xgetLimitDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().find_element_user(LIMITDESC$72, 0);
            return target;
        }
    }
    
    /**
     * True if has "LimitDesc" element
     */
    public boolean isSetLimitDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LIMITDESC$72) != 0;
        }
    }
    
    /**
     * Sets the "LimitDesc" element
     */
    public void setLimitDesc(java.lang.String limitDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIMITDESC$72, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LIMITDESC$72);
            }
            target.setStringValue(limitDesc);
        }
    }
    
    /**
     * Sets (as xml) the "LimitDesc" element
     */
    public void xsetLimitDesc(com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type limitDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().find_element_user(LIMITDESC$72, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().add_element_user(LIMITDESC$72);
            }
            target.set(limitDesc);
        }
    }
    
    /**
     * Unsets the "LimitDesc" element
     */
    public void unsetLimitDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LIMITDESC$72, 0);
        }
    }
    
    /**
     * Gets the "ChargeInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType getChargeInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType)get_store().find_element_user(CHARGEINFO$74, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ChargeInfo" element
     */
    public boolean isSetChargeInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGEINFO$74) != 0;
        }
    }
    
    /**
     * Sets the "ChargeInfo" element
     */
    public void setChargeInfo(com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType chargeInfo)
    {
        generatedSetterHelperImpl(chargeInfo, CHARGEINFO$74, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ChargeInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType addNewChargeInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType)get_store().add_element_user(CHARGEINFO$74);
            return target;
        }
    }
    
    /**
     * Unsets the "ChargeInfo" element
     */
    public void unsetChargeInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGEINFO$74, 0);
        }
    }
    
    /**
     * Gets the "AcctBusinessUse" element
     */
    public java.lang.String getAcctBusinessUse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTBUSINESSUSE$76, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctBusinessUse" element
     */
    public org.apache.xmlbeans.XmlString xgetAcctBusinessUse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCTBUSINESSUSE$76, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctBusinessUse" element
     */
    public boolean isSetAcctBusinessUse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTBUSINESSUSE$76) != 0;
        }
    }
    
    /**
     * Sets the "AcctBusinessUse" element
     */
    public void setAcctBusinessUse(java.lang.String acctBusinessUse)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTBUSINESSUSE$76, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTBUSINESSUSE$76);
            }
            target.setStringValue(acctBusinessUse);
        }
    }
    
    /**
     * Sets (as xml) the "AcctBusinessUse" element
     */
    public void xsetAcctBusinessUse(org.apache.xmlbeans.XmlString acctBusinessUse)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCTBUSINESSUSE$76, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCTBUSINESSUSE$76);
            }
            target.set(acctBusinessUse);
        }
    }
    
    /**
     * Unsets the "AcctBusinessUse" element
     */
    public void unsetAcctBusinessUse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTBUSINESSUSE$76, 0);
        }
    }
    
    /**
     * Gets the "AcctPurpose" element
     */
    public java.lang.String getAcctPurpose()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTPURPOSE$78, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctPurpose" element
     */
    public org.apache.xmlbeans.XmlString xgetAcctPurpose()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCTPURPOSE$78, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctPurpose" element
     */
    public boolean isSetAcctPurpose()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTPURPOSE$78) != 0;
        }
    }
    
    /**
     * Sets the "AcctPurpose" element
     */
    public void setAcctPurpose(java.lang.String acctPurpose)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTPURPOSE$78, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTPURPOSE$78);
            }
            target.setStringValue(acctPurpose);
        }
    }
    
    /**
     * Sets (as xml) the "AcctPurpose" element
     */
    public void xsetAcctPurpose(org.apache.xmlbeans.XmlString acctPurpose)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCTPURPOSE$78, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCTPURPOSE$78);
            }
            target.set(acctPurpose);
        }
    }
    
    /**
     * Unsets the "AcctPurpose" element
     */
    public void unsetAcctPurpose()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTPURPOSE$78, 0);
        }
    }
    
    /**
     * Gets the "NostroAcctList" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.NostroAcctListType getNostroAcctList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.NostroAcctListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.NostroAcctListType)get_store().find_element_user(NOSTROACCTLIST$80, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "NostroAcctList" element
     */
    public boolean isSetNostroAcctList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NOSTROACCTLIST$80) != 0;
        }
    }
    
    /**
     * Sets the "NostroAcctList" element
     */
    public void setNostroAcctList(com.cibeg.www.esb.financial.objects.v6_0.account.NostroAcctListType nostroAcctList)
    {
        generatedSetterHelperImpl(nostroAcctList, NOSTROACCTLIST$80, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "NostroAcctList" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.NostroAcctListType addNewNostroAcctList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.NostroAcctListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.NostroAcctListType)get_store().add_element_user(NOSTROACCTLIST$80);
            return target;
        }
    }
    
    /**
     * Unsets the "NostroAcctList" element
     */
    public void unsetNostroAcctList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NOSTROACCTLIST$80, 0);
        }
    }
}
