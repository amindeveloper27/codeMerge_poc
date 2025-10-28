/*
 * XML Type:  AccountInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.account.impl;
/**
 * An XML AccountInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v5.0/Account).
 *
 * This is a complex type.
 */
public class AccountInfoDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType
{
    private static final long serialVersionUID = 1L;
    
    public AccountInfoDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYIDENT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.0/commontypes", "PartyIdent");
    private static final javax.xml.namespace.QName MNEMONIC$2 = 
        new javax.xml.namespace.QName("", "Mnemonic");
    private static final javax.xml.namespace.QName ACCTNUM$4 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.0/commontypes", "AcctNum");
    private static final javax.xml.namespace.QName OPMODE$6 = 
        new javax.xml.namespace.QName("", "OpMode");
    private static final javax.xml.namespace.QName OPENDT$8 = 
        new javax.xml.namespace.QName("", "OpenDt");
    private static final javax.xml.namespace.QName CURCODE$10 = 
        new javax.xml.namespace.QName("", "CurCode");
    private static final javax.xml.namespace.QName ACCTTITLE$12 = 
        new javax.xml.namespace.QName("", "AcctTitle");
    private static final javax.xml.namespace.QName ACCTSHORTTITLE$14 = 
        new javax.xml.namespace.QName("", "AcctShortTitle");
    private static final javax.xml.namespace.QName ACCTCAT$16 = 
        new javax.xml.namespace.QName("", "AcctCat");
    private static final javax.xml.namespace.QName BRANCHID$18 = 
        new javax.xml.namespace.QName("", "BranchId");
    private static final javax.xml.namespace.QName PRODUCTIDENT$20 = 
        new javax.xml.namespace.QName("", "ProductIdent");
    private static final javax.xml.namespace.QName ACCTTYPE$22 = 
        new javax.xml.namespace.QName("", "AcctType");
    private static final javax.xml.namespace.QName ACCTTYPEDESC$24 = 
        new javax.xml.namespace.QName("", "AcctTypeDesc");
    private static final javax.xml.namespace.QName ACCTBAL$26 = 
        new javax.xml.namespace.QName("", "AcctBal");
    private static final javax.xml.namespace.QName ACCTTAXTYPE$28 = 
        new javax.xml.namespace.QName("", "AcctTaxType");
    private static final javax.xml.namespace.QName ACCTSTATUS$30 = 
        new javax.xml.namespace.QName("", "AcctStatus");
    private static final javax.xml.namespace.QName ACCTTRNLIMIT$32 = 
        new javax.xml.namespace.QName("", "AcctTrnLimit");
    private static final javax.xml.namespace.QName OWNERSHIP$34 = 
        new javax.xml.namespace.QName("", "Ownership");
    private static final javax.xml.namespace.QName INTEREST$36 = 
        new javax.xml.namespace.QName("", "Interest");
    private static final javax.xml.namespace.QName STMTTIMEFRAME$38 = 
        new javax.xml.namespace.QName("", "StmtTimeFrame");
    private static final javax.xml.namespace.QName RELATIONSHIPMGR$40 = 
        new javax.xml.namespace.QName("", "RelationshipMgr");
    private static final javax.xml.namespace.QName LASTTRXDT$42 = 
        new javax.xml.namespace.QName("", "LastTrxDt");
    private static final javax.xml.namespace.QName STLMTACCT$44 = 
        new javax.xml.namespace.QName("", "StlmtAcct");
    private static final javax.xml.namespace.QName CONTINGENT$46 = 
        new javax.xml.namespace.QName("", "CONTINGENT");
    private static final javax.xml.namespace.QName TIFLAG$48 = 
        new javax.xml.namespace.QName("", "TIFlag");
    private static final javax.xml.namespace.QName FACILITYIDENT$50 = 
        new javax.xml.namespace.QName("", "FacilityIdent");
    private static final javax.xml.namespace.QName NOSTROACCTLIST$52 = 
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$0, 0);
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
    public void xsetPartyIdent(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().add_element_user(PARTYIDENT$0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$4, 0);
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
    public void xsetAcctNum(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().add_element_user(ACCTNUM$4);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.DateType xgetOpenDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateType)get_store().find_element_user(OPENDT$8, 0);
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
    public void xsetOpenDt(com.cibeg.www.esb.common.v5_0.simpletypes.DateType openDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateType)get_store().find_element_user(OPENDT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateType)get_store().add_element_user(OPENDT$8);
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
     * Gets the "CurCode" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType getCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType)get_store().find_element_user(CURCODE$10, 0);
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
            return get_store().count_elements(CURCODE$10) != 0;
        }
    }
    
    /**
     * Sets the "CurCode" element
     */
    public void setCurCode(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType curCode)
    {
        generatedSetterHelperImpl(curCode, CURCODE$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurCode" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType addNewCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType)get_store().add_element_user(CURCODE$10);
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
            get_store().remove_element(CURCODE$10, 0);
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
            get_store().find_all_element_users(ACCTTITLE$12, targetList);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTITLE$12, i);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.C255Type[] xgetAcctTitleArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ACCTTITLE$12, targetList);
            com.cibeg.www.esb.common.v5_0.simpletypes.C255Type[] result = new com.cibeg.www.esb.common.v5_0.simpletypes.C255Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "AcctTitle" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C255Type xgetAcctTitleArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C255Type)get_store().find_element_user(ACCTTITLE$12, i);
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
            return get_store().count_elements(ACCTTITLE$12);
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
            arraySetterHelper(acctTitleArray, ACCTTITLE$12);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTITLE$12, i);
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
    public void xsetAcctTitleArray(com.cibeg.www.esb.common.v5_0.simpletypes.C255Type[]acctTitleArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(acctTitleArray, ACCTTITLE$12);
        }
    }
    
    /**
     * Sets (as xml) ith "AcctTitle" element
     */
    public void xsetAcctTitleArray(int i, com.cibeg.www.esb.common.v5_0.simpletypes.C255Type acctTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C255Type)get_store().find_element_user(ACCTTITLE$12, i);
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
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(ACCTTITLE$12, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTTITLE$12);
            target.setStringValue(acctTitle);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AcctTitle" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C255Type insertNewAcctTitle(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C255Type)get_store().insert_element_user(ACCTTITLE$12, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AcctTitle" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C255Type addNewAcctTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C255Type)get_store().add_element_user(ACCTTITLE$12);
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
            get_store().remove_element(ACCTTITLE$12, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTSHORTTITLE$14, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.C42Type xgetAcctShortTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C42Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C42Type)get_store().find_element_user(ACCTSHORTTITLE$14, 0);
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
            return get_store().count_elements(ACCTSHORTTITLE$14) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTSHORTTITLE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTSHORTTITLE$14);
            }
            target.setStringValue(acctShortTitle);
        }
    }
    
    /**
     * Sets (as xml) the "AcctShortTitle" element
     */
    public void xsetAcctShortTitle(com.cibeg.www.esb.common.v5_0.simpletypes.C42Type acctShortTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C42Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C42Type)get_store().find_element_user(ACCTSHORTTITLE$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C42Type)get_store().add_element_user(ACCTSHORTTITLE$14);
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
            get_store().remove_element(ACCTSHORTTITLE$14, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTCAT$16, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC45Type xgetAcctCat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC45Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC45Type)get_store().find_element_user(ACCTCAT$16, 0);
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
            return get_store().count_elements(ACCTCAT$16) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTCAT$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTCAT$16);
            }
            target.setStringValue(acctCat);
        }
    }
    
    /**
     * Sets (as xml) the "AcctCat" element
     */
    public void xsetAcctCat(com.cibeg.www.esb.common.v5_0.simpletypes.NC45Type acctCat)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC45Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC45Type)get_store().find_element_user(ACCTCAT$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC45Type)get_store().add_element_user(ACCTCAT$16);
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
            get_store().remove_element(ACCTCAT$16, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHID$18, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetBranchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(BRANCHID$18, 0);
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
            return get_store().count_elements(BRANCHID$18) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHID$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHID$18);
            }
            target.setStringValue(branchId);
        }
    }
    
    /**
     * Sets (as xml) the "BranchId" element
     */
    public void xsetBranchId(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type branchId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(BRANCHID$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().add_element_user(BRANCHID$18);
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
            get_store().remove_element(BRANCHID$18, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTIDENT$20, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.C42Type xgetProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C42Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C42Type)get_store().find_element_user(PRODUCTIDENT$20, 0);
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
            return get_store().count_elements(PRODUCTIDENT$20) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTIDENT$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRODUCTIDENT$20);
            }
            target.setStringValue(productIdent);
        }
    }
    
    /**
     * Sets (as xml) the "ProductIdent" element
     */
    public void xsetProductIdent(com.cibeg.www.esb.common.v5_0.simpletypes.C42Type productIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C42Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C42Type)get_store().find_element_user(PRODUCTIDENT$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C42Type)get_store().add_element_user(PRODUCTIDENT$20);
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
            get_store().remove_element(PRODUCTIDENT$20, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTYPE$22, 0);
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
    public com.cibeg.www.esb.common.v5_0.enums.AccountTypeOpenEnumType xgetAcctType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AccountTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AccountTypeOpenEnumType)get_store().find_element_user(ACCTTYPE$22, 0);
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
            return get_store().count_elements(ACCTTYPE$22) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTYPE$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTTYPE$22);
            }
            target.setStringValue(acctType);
        }
    }
    
    /**
     * Sets (as xml) the "AcctType" element
     */
    public void xsetAcctType(com.cibeg.www.esb.common.v5_0.enums.AccountTypeOpenEnumType acctType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AccountTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AccountTypeOpenEnumType)get_store().find_element_user(ACCTTYPE$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.AccountTypeOpenEnumType)get_store().add_element_user(ACCTTYPE$22);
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
            get_store().remove_element(ACCTTYPE$22, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTYPEDESC$24, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.C255Type xgetAcctTypeDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C255Type)get_store().find_element_user(ACCTTYPEDESC$24, 0);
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
            return get_store().count_elements(ACCTTYPEDESC$24) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTYPEDESC$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTTYPEDESC$24);
            }
            target.setStringValue(acctTypeDesc);
        }
    }
    
    /**
     * Sets (as xml) the "AcctTypeDesc" element
     */
    public void xsetAcctTypeDesc(com.cibeg.www.esb.common.v5_0.simpletypes.C255Type acctTypeDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C255Type)get_store().find_element_user(ACCTTYPEDESC$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C255Type)get_store().add_element_user(ACCTTYPEDESC$24);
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
            get_store().remove_element(ACCTTYPEDESC$24, 0);
        }
    }
    
    /**
     * Gets array of all "AcctBal" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType[] getAcctBalArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ACCTBAL$26, targetList);
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType[] result = new com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "AcctBal" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType getAcctBalArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType)get_store().find_element_user(ACCTBAL$26, i);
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
            return get_store().count_elements(ACCTBAL$26);
        }
    }
    
    /**
     * Sets array of all "AcctBal" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setAcctBalArray(com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType[] acctBalArray)
    {
        check_orphaned();
        arraySetterHelper(acctBalArray, ACCTBAL$26);
    }
    
    /**
     * Sets ith "AcctBal" element
     */
    public void setAcctBalArray(int i, com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType acctBal)
    {
        generatedSetterHelperImpl(acctBal, ACCTBAL$26, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AcctBal" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType insertNewAcctBal(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType)get_store().insert_element_user(ACCTBAL$26, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AcctBal" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType addNewAcctBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType)get_store().add_element_user(ACCTBAL$26);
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
            get_store().remove_element(ACCTBAL$26, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTAXTYPE$28, 0);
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
    public com.cibeg.www.esb.common.v5_0.enums.AccountTaxOpenEnumType xgetAcctTaxType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AccountTaxOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AccountTaxOpenEnumType)get_store().find_element_user(ACCTTAXTYPE$28, 0);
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
            return get_store().count_elements(ACCTTAXTYPE$28) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTAXTYPE$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTTAXTYPE$28);
            }
            target.setStringValue(acctTaxType);
        }
    }
    
    /**
     * Sets (as xml) the "AcctTaxType" element
     */
    public void xsetAcctTaxType(com.cibeg.www.esb.common.v5_0.enums.AccountTaxOpenEnumType acctTaxType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AccountTaxOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AccountTaxOpenEnumType)get_store().find_element_user(ACCTTAXTYPE$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.AccountTaxOpenEnumType)get_store().add_element_user(ACCTTAXTYPE$28);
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
            get_store().remove_element(ACCTTAXTYPE$28, 0);
        }
    }
    
    /**
     * Gets the "AcctStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountStatusType getAcctStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountStatusType)get_store().find_element_user(ACCTSTATUS$30, 0);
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
            return get_store().count_elements(ACCTSTATUS$30) != 0;
        }
    }
    
    /**
     * Sets the "AcctStatus" element
     */
    public void setAcctStatus(com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountStatusType acctStatus)
    {
        generatedSetterHelperImpl(acctStatus, ACCTSTATUS$30, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AcctStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountStatusType addNewAcctStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountStatusType)get_store().add_element_user(ACCTSTATUS$30);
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
            get_store().remove_element(ACCTSTATUS$30, 0);
        }
    }
    
    /**
     * Gets array of all "AcctTrnLimit" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.TransactionLimit[] getAcctTrnLimitArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ACCTTRNLIMIT$32, targetList);
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.TransactionLimit[] result = new com.cibeg.www.esb.financial.objects.v5_0.commontypes.TransactionLimit[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "AcctTrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.TransactionLimit getAcctTrnLimitArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.TransactionLimit)get_store().find_element_user(ACCTTRNLIMIT$32, i);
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
            return get_store().count_elements(ACCTTRNLIMIT$32);
        }
    }
    
    /**
     * Sets array of all "AcctTrnLimit" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setAcctTrnLimitArray(com.cibeg.www.esb.financial.objects.v5_0.commontypes.TransactionLimit[] acctTrnLimitArray)
    {
        check_orphaned();
        arraySetterHelper(acctTrnLimitArray, ACCTTRNLIMIT$32);
    }
    
    /**
     * Sets ith "AcctTrnLimit" element
     */
    public void setAcctTrnLimitArray(int i, com.cibeg.www.esb.financial.objects.v5_0.commontypes.TransactionLimit acctTrnLimit)
    {
        generatedSetterHelperImpl(acctTrnLimit, ACCTTRNLIMIT$32, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AcctTrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.TransactionLimit insertNewAcctTrnLimit(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.TransactionLimit)get_store().insert_element_user(ACCTTRNLIMIT$32, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AcctTrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.TransactionLimit addNewAcctTrnLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.TransactionLimit)get_store().add_element_user(ACCTTRNLIMIT$32);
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
            get_store().remove_element(ACCTTRNLIMIT$32, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OWNERSHIP$34, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.C42Type xgetOwnership()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C42Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C42Type)get_store().find_element_user(OWNERSHIP$34, 0);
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
            return get_store().count_elements(OWNERSHIP$34) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OWNERSHIP$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OWNERSHIP$34);
            }
            target.setStringValue(ownership);
        }
    }
    
    /**
     * Sets (as xml) the "Ownership" element
     */
    public void xsetOwnership(com.cibeg.www.esb.common.v5_0.simpletypes.C42Type ownership)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C42Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C42Type)get_store().find_element_user(OWNERSHIP$34, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C42Type)get_store().add_element_user(OWNERSHIP$34);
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
            get_store().remove_element(OWNERSHIP$34, 0);
        }
    }
    
    /**
     * Gets array of all "Interest" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType[] getInterestArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INTEREST$36, targetList);
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType[] result = new com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Interest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType getInterestArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType)get_store().find_element_user(INTEREST$36, i);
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
            return get_store().count_elements(INTEREST$36);
        }
    }
    
    /**
     * Sets array of all "Interest" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setInterestArray(com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType[] interestArray)
    {
        check_orphaned();
        arraySetterHelper(interestArray, INTEREST$36);
    }
    
    /**
     * Sets ith "Interest" element
     */
    public void setInterestArray(int i, com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType interest)
    {
        generatedSetterHelperImpl(interest, INTEREST$36, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Interest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType insertNewInterest(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType)get_store().insert_element_user(INTEREST$36, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Interest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType addNewInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType)get_store().add_element_user(INTEREST$36);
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
            get_store().remove_element(INTEREST$36, i);
        }
    }
    
    /**
     * Gets the "StmtTimeFrame" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.StmtTimeFrameType getStmtTimeFrame()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.StmtTimeFrameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.StmtTimeFrameType)get_store().find_element_user(STMTTIMEFRAME$38, 0);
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
            return get_store().count_elements(STMTTIMEFRAME$38) != 0;
        }
    }
    
    /**
     * Sets the "StmtTimeFrame" element
     */
    public void setStmtTimeFrame(com.cibeg.www.esb.financial.objects.v5_0.account.StmtTimeFrameType stmtTimeFrame)
    {
        generatedSetterHelperImpl(stmtTimeFrame, STMTTIMEFRAME$38, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "StmtTimeFrame" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.StmtTimeFrameType addNewStmtTimeFrame()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.StmtTimeFrameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.StmtTimeFrameType)get_store().add_element_user(STMTTIMEFRAME$38);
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
            get_store().remove_element(STMTTIMEFRAME$38, 0);
        }
    }
    
    /**
     * Gets the "RelationshipMgr" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.RelationshipMgrType getRelationshipMgr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.RelationshipMgrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.RelationshipMgrType)get_store().find_element_user(RELATIONSHIPMGR$40, 0);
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
            return get_store().count_elements(RELATIONSHIPMGR$40) != 0;
        }
    }
    
    /**
     * Sets the "RelationshipMgr" element
     */
    public void setRelationshipMgr(com.cibeg.www.esb.financial.objects.v5_0.commontypes.RelationshipMgrType relationshipMgr)
    {
        generatedSetterHelperImpl(relationshipMgr, RELATIONSHIPMGR$40, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RelationshipMgr" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.RelationshipMgrType addNewRelationshipMgr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.RelationshipMgrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.RelationshipMgrType)get_store().add_element_user(RELATIONSHIPMGR$40);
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
            get_store().remove_element(RELATIONSHIPMGR$40, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTTRXDT$42, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.DateType xgetLastTrxDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateType)get_store().find_element_user(LASTTRXDT$42, 0);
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
            return get_store().count_elements(LASTTRXDT$42) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTTRXDT$42, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LASTTRXDT$42);
            }
            target.setCalendarValue(lastTrxDt);
        }
    }
    
    /**
     * Sets (as xml) the "LastTrxDt" element
     */
    public void xsetLastTrxDt(com.cibeg.www.esb.common.v5_0.simpletypes.DateType lastTrxDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateType)get_store().find_element_user(LASTTRXDT$42, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateType)get_store().add_element_user(LASTTRXDT$42);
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
            get_store().remove_element(LASTTRXDT$42, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STLMTACCT$44, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetStlmtAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(STLMTACCT$44, 0);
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
            return get_store().count_elements(STLMTACCT$44) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STLMTACCT$44, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STLMTACCT$44);
            }
            target.setStringValue(stlmtAcct);
        }
    }
    
    /**
     * Sets (as xml) the "StlmtAcct" element
     */
    public void xsetStlmtAcct(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type stlmtAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(STLMTACCT$44, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().add_element_user(STLMTACCT$44);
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
            get_store().remove_element(STLMTACCT$44, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTINGENT$46, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CONTINGENT$46, 0);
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
            return get_store().count_elements(CONTINGENT$46) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTINGENT$46, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONTINGENT$46);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CONTINGENT$46, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CONTINGENT$46);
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
            get_store().remove_element(CONTINGENT$46, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TIFLAG$48, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TIFLAG$48, 0);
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
            return get_store().count_elements(TIFLAG$48) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TIFLAG$48, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TIFLAG$48);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TIFLAG$48, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TIFLAG$48);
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
            get_store().remove_element(TIFLAG$48, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FACILITYIDENT$50, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetFacilityIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(FACILITYIDENT$50, 0);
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
            return get_store().count_elements(FACILITYIDENT$50) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FACILITYIDENT$50, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FACILITYIDENT$50);
            }
            target.setStringValue(facilityIdent);
        }
    }
    
    /**
     * Sets (as xml) the "FacilityIdent" element
     */
    public void xsetFacilityIdent(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type facilityIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(FACILITYIDENT$50, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().add_element_user(FACILITYIDENT$50);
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
            get_store().remove_element(FACILITYIDENT$50, 0);
        }
    }
    
    /**
     * Gets the "NostroAcctList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctListType getNostroAcctList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctListType)get_store().find_element_user(NOSTROACCTLIST$52, 0);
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
            return get_store().count_elements(NOSTROACCTLIST$52) != 0;
        }
    }
    
    /**
     * Sets the "NostroAcctList" element
     */
    public void setNostroAcctList(com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctListType nostroAcctList)
    {
        generatedSetterHelperImpl(nostroAcctList, NOSTROACCTLIST$52, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "NostroAcctList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctListType addNewNostroAcctList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctListType)get_store().add_element_user(NOSTROACCTLIST$52);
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
            get_store().remove_element(NOSTROACCTLIST$52, 0);
        }
    }
}
