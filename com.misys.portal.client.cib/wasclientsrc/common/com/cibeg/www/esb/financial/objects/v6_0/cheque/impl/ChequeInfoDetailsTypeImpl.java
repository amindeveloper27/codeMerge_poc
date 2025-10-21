/*
 * XML Type:  ChequeInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cheque
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cheque.impl;
/**
 * An XML ChequeInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v6.0/cheque).
 *
 * This is a complex type.
 */
public class ChequeInfoDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType
{
    private static final long serialVersionUID = 1L;
    
    public ChequeInfoDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRNREF$0 = 
        new javax.xml.namespace.QName("", "TrnRef");
    private static final javax.xml.namespace.QName CHKNUM$2 = 
        new javax.xml.namespace.QName("", "ChkNum");
    private static final javax.xml.namespace.QName CURAMT$4 = 
        new javax.xml.namespace.QName("", "CurAmt");
    private static final javax.xml.namespace.QName LOANABLEAMT$6 = 
        new javax.xml.namespace.QName("", "LoanableAmt");
    private static final javax.xml.namespace.QName AVAILAMT$8 = 
        new javax.xml.namespace.QName("", "AvailAmt");
    private static final javax.xml.namespace.QName CHKREF$10 = 
        new javax.xml.namespace.QName("", "ChkRef");
    private static final javax.xml.namespace.QName REFTRX$12 = 
        new javax.xml.namespace.QName("", "RefTrx");
    private static final javax.xml.namespace.QName COMISSION$14 = 
        new javax.xml.namespace.QName("", "Comission");
    private static final javax.xml.namespace.QName MAILCHARGE$16 = 
        new javax.xml.namespace.QName("", "MailCharge");
    private static final javax.xml.namespace.QName BANKIDENT$18 = 
        new javax.xml.namespace.QName("", "BankIdent");
    private static final javax.xml.namespace.QName BRANCHCODE$20 = 
        new javax.xml.namespace.QName("", "BranchCode");
    private static final javax.xml.namespace.QName MATURITYDT$22 = 
        new javax.xml.namespace.QName("", "MaturityDt");
    private static final javax.xml.namespace.QName ORIGDT$24 = 
        new javax.xml.namespace.QName("", "OrigDt");
    private static final javax.xml.namespace.QName DUEDT$26 = 
        new javax.xml.namespace.QName("", "DueDt");
    private static final javax.xml.namespace.QName INPUTDT$28 = 
        new javax.xml.namespace.QName("", "InputDt");
    private static final javax.xml.namespace.QName CREDITORDATA$30 = 
        new javax.xml.namespace.QName("", "CreditorData");
    private static final javax.xml.namespace.QName ENTRYSRC$32 = 
        new javax.xml.namespace.QName("", "EntrySrc");
    private static final javax.xml.namespace.QName RETURNEDCHK$34 = 
        new javax.xml.namespace.QName("", "ReturnedChk");
    private static final javax.xml.namespace.QName RETURNEDDT$36 = 
        new javax.xml.namespace.QName("", "ReturnedDt");
    private static final javax.xml.namespace.QName RETURNREASON$38 = 
        new javax.xml.namespace.QName("", "ReturnReason");
    private static final javax.xml.namespace.QName PRODUCTTYPE$40 = 
        new javax.xml.namespace.QName("", "ProductType");
    private static final javax.xml.namespace.QName CHKBATCHDATA$42 = 
        new javax.xml.namespace.QName("", "ChkBatchData");
    private static final javax.xml.namespace.QName CHKSETTLEMENT$44 = 
        new javax.xml.namespace.QName("", "ChkSettlement");
    private static final javax.xml.namespace.QName IMMEDIATE$46 = 
        new javax.xml.namespace.QName("", "Immediate");
    private static final javax.xml.namespace.QName CASH$48 = 
        new javax.xml.namespace.QName("", "Cash");
    private static final javax.xml.namespace.QName MARGIN$50 = 
        new javax.xml.namespace.QName("", "Margin");
    private static final javax.xml.namespace.QName MEMO$52 = 
        new javax.xml.namespace.QName("", "Memo");
    private static final javax.xml.namespace.QName TRNLIMIT$54 = 
        new javax.xml.namespace.QName("", "TrnLimit");
    private static final javax.xml.namespace.QName CHARGES$56 = 
        new javax.xml.namespace.QName("", "Charges");
    private static final javax.xml.namespace.QName RELATIONSHIPMGR$58 = 
        new javax.xml.namespace.QName("", "RelationshipMgr");
    private static final javax.xml.namespace.QName DRAWEEIDENT$60 = 
        new javax.xml.namespace.QName("", "DraweeIdent");
    private static final javax.xml.namespace.QName DRAWEENAME$62 = 
        new javax.xml.namespace.QName("", "DraweeName");
    private static final javax.xml.namespace.QName DRAWEEBANKIDENT$64 = 
        new javax.xml.namespace.QName("", "DraweeBankIdent");
    private static final javax.xml.namespace.QName DRAWEEBANKNAME$66 = 
        new javax.xml.namespace.QName("", "DraweeBankName");
    private static final javax.xml.namespace.QName RESERVEDAMOUNT$68 = 
        new javax.xml.namespace.QName("", "ReservedAmount");
    private static final javax.xml.namespace.QName ORIGINALAMOUNT$70 = 
        new javax.xml.namespace.QName("", "OriginalAmount");
    private static final javax.xml.namespace.QName COLLECTIONDATE$72 = 
        new javax.xml.namespace.QName("", "CollectionDate");
    
    
    /**
     * Gets the "TrnRef" element
     */
    public java.lang.String getTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNREF$0, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(TRNREF$0, 0);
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
            return get_store().count_elements(TRNREF$0) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNREF$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNREF$0);
            }
            target.setStringValue(trnRef);
        }
    }
    
    /**
     * Sets (as xml) the "TrnRef" element
     */
    public void xsetTrnRef(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type trnRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(TRNREF$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(TRNREF$0);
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
            get_store().remove_element(TRNREF$0, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKNUM$2, 0);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().find_element_user(CHKNUM$2, 0);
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
            return get_store().count_elements(CHKNUM$2) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKNUM$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHKNUM$2);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().find_element_user(CHKNUM$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().add_element_user(CHKNUM$2);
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
            get_store().remove_element(CHKNUM$2, 0);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(CURAMT$4, 0);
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
            return get_store().count_elements(CURAMT$4) != 0;
        }
    }
    
    /**
     * Sets the "CurAmt" element
     */
    public void setCurAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType curAmt)
    {
        generatedSetterHelperImpl(curAmt, CURAMT$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(CURAMT$4);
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
            get_store().remove_element(CURAMT$4, 0);
        }
    }
    
    /**
     * Gets the "LoanableAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getLoanableAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(LOANABLEAMT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LoanableAmt" element
     */
    public boolean isSetLoanableAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANABLEAMT$6) != 0;
        }
    }
    
    /**
     * Sets the "LoanableAmt" element
     */
    public void setLoanableAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType loanableAmt)
    {
        generatedSetterHelperImpl(loanableAmt, LOANABLEAMT$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LoanableAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewLoanableAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(LOANABLEAMT$6);
            return target;
        }
    }
    
    /**
     * Unsets the "LoanableAmt" element
     */
    public void unsetLoanableAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANABLEAMT$6, 0);
        }
    }
    
    /**
     * Gets the "AvailAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getAvailAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(AVAILAMT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AvailAmt" element
     */
    public boolean isSetAvailAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AVAILAMT$8) != 0;
        }
    }
    
    /**
     * Sets the "AvailAmt" element
     */
    public void setAvailAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType availAmt)
    {
        generatedSetterHelperImpl(availAmt, AVAILAMT$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AvailAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewAvailAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(AVAILAMT$8);
            return target;
        }
    }
    
    /**
     * Unsets the "AvailAmt" element
     */
    public void unsetAvailAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AVAILAMT$8, 0);
        }
    }
    
    /**
     * Gets the "ChkRef" element
     */
    public java.lang.String getChkRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKREF$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChkRef" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetChkRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(CHKREF$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChkRef" element
     */
    public boolean isSetChkRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHKREF$10) != 0;
        }
    }
    
    /**
     * Sets the "ChkRef" element
     */
    public void setChkRef(java.lang.String chkRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKREF$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHKREF$10);
            }
            target.setStringValue(chkRef);
        }
    }
    
    /**
     * Sets (as xml) the "ChkRef" element
     */
    public void xsetChkRef(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type chkRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(CHKREF$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(CHKREF$10);
            }
            target.set(chkRef);
        }
    }
    
    /**
     * Unsets the "ChkRef" element
     */
    public void unsetChkRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHKREF$10, 0);
        }
    }
    
    /**
     * Gets the "RefTrx" element
     */
    public java.lang.String getRefTrx()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFTRX$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RefTrx" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type xgetRefTrx()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type)get_store().find_element_user(REFTRX$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "RefTrx" element
     */
    public boolean isSetRefTrx()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REFTRX$12) != 0;
        }
    }
    
    /**
     * Sets the "RefTrx" element
     */
    public void setRefTrx(java.lang.String refTrx)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFTRX$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REFTRX$12);
            }
            target.setStringValue(refTrx);
        }
    }
    
    /**
     * Sets (as xml) the "RefTrx" element
     */
    public void xsetRefTrx(com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type refTrx)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type)get_store().find_element_user(REFTRX$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type)get_store().add_element_user(REFTRX$12);
            }
            target.set(refTrx);
        }
    }
    
    /**
     * Unsets the "RefTrx" element
     */
    public void unsetRefTrx()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REFTRX$12, 0);
        }
    }
    
    /**
     * Gets the "Comission" element
     */
    public java.math.BigDecimal getComission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMISSION$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "Comission" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type xgetComission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().find_element_user(COMISSION$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "Comission" element
     */
    public boolean isSetComission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMISSION$14) != 0;
        }
    }
    
    /**
     * Sets the "Comission" element
     */
    public void setComission(java.math.BigDecimal comission)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMISSION$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMISSION$14);
            }
            target.setBigDecimalValue(comission);
        }
    }
    
    /**
     * Sets (as xml) the "Comission" element
     */
    public void xsetComission(com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type comission)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().find_element_user(COMISSION$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().add_element_user(COMISSION$14);
            }
            target.set(comission);
        }
    }
    
    /**
     * Unsets the "Comission" element
     */
    public void unsetComission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMISSION$14, 0);
        }
    }
    
    /**
     * Gets the "MailCharge" element
     */
    public java.math.BigDecimal getMailCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAILCHARGE$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "MailCharge" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type xgetMailCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().find_element_user(MAILCHARGE$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "MailCharge" element
     */
    public boolean isSetMailCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MAILCHARGE$16) != 0;
        }
    }
    
    /**
     * Sets the "MailCharge" element
     */
    public void setMailCharge(java.math.BigDecimal mailCharge)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAILCHARGE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MAILCHARGE$16);
            }
            target.setBigDecimalValue(mailCharge);
        }
    }
    
    /**
     * Sets (as xml) the "MailCharge" element
     */
    public void xsetMailCharge(com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type mailCharge)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().find_element_user(MAILCHARGE$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().add_element_user(MAILCHARGE$16);
            }
            target.set(mailCharge);
        }
    }
    
    /**
     * Unsets the "MailCharge" element
     */
    public void unsetMailCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MAILCHARGE$16, 0);
        }
    }
    
    /**
     * Gets the "BankIdent" element
     */
    public java.lang.String getBankIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKIDENT$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BankIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetBankIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(BANKIDENT$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "BankIdent" element
     */
    public boolean isSetBankIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BANKIDENT$18) != 0;
        }
    }
    
    /**
     * Sets the "BankIdent" element
     */
    public void setBankIdent(java.lang.String bankIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKIDENT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BANKIDENT$18);
            }
            target.setStringValue(bankIdent);
        }
    }
    
    /**
     * Sets (as xml) the "BankIdent" element
     */
    public void xsetBankIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type bankIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(BANKIDENT$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(BANKIDENT$18);
            }
            target.set(bankIdent);
        }
    }
    
    /**
     * Unsets the "BankIdent" element
     */
    public void unsetBankIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BANKIDENT$18, 0);
        }
    }
    
    /**
     * Gets the "BranchCode" element
     */
    public java.lang.String getBranchCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHCODE$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BranchCode" element
     */
    public org.apache.xmlbeans.XmlString xgetBranchCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHCODE$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "BranchCode" element
     */
    public boolean isSetBranchCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRANCHCODE$20) != 0;
        }
    }
    
    /**
     * Sets the "BranchCode" element
     */
    public void setBranchCode(java.lang.String branchCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHCODE$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHCODE$20);
            }
            target.setStringValue(branchCode);
        }
    }
    
    /**
     * Sets (as xml) the "BranchCode" element
     */
    public void xsetBranchCode(org.apache.xmlbeans.XmlString branchCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHCODE$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BRANCHCODE$20);
            }
            target.set(branchCode);
        }
    }
    
    /**
     * Unsets the "BranchCode" element
     */
    public void unsetBranchCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRANCHCODE$20, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATURITYDT$22, 0);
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
    public org.apache.xmlbeans.XmlDate xgetMaturityDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDate target = null;
            target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(MATURITYDT$22, 0);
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
            return get_store().count_elements(MATURITYDT$22) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATURITYDT$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MATURITYDT$22);
            }
            target.setCalendarValue(maturityDt);
        }
    }
    
    /**
     * Sets (as xml) the "MaturityDt" element
     */
    public void xsetMaturityDt(org.apache.xmlbeans.XmlDate maturityDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDate target = null;
            target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(MATURITYDT$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDate)get_store().add_element_user(MATURITYDT$22);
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
            get_store().remove_element(MATURITYDT$22, 0);
        }
    }
    
    /**
     * Gets the "OrigDt" element
     */
    public java.util.Calendar getOrigDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORIGDT$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "OrigDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetOrigDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(ORIGDT$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "OrigDt" element
     */
    public boolean isSetOrigDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORIGDT$24) != 0;
        }
    }
    
    /**
     * Sets the "OrigDt" element
     */
    public void setOrigDt(java.util.Calendar origDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORIGDT$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORIGDT$24);
            }
            target.setCalendarValue(origDt);
        }
    }
    
    /**
     * Sets (as xml) the "OrigDt" element
     */
    public void xsetOrigDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType origDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(ORIGDT$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(ORIGDT$24);
            }
            target.set(origDt);
        }
    }
    
    /**
     * Unsets the "OrigDt" element
     */
    public void unsetOrigDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORIGDT$24, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUEDT$26, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(DUEDT$26, 0);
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
            return get_store().count_elements(DUEDT$26) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUEDT$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DUEDT$26);
            }
            target.setCalendarValue(dueDt);
        }
    }
    
    /**
     * Sets (as xml) the "DueDt" element
     */
    public void xsetDueDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType dueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(DUEDT$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(DUEDT$26);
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
            get_store().remove_element(DUEDT$26, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INPUTDT$28, 0);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(INPUTDT$28, 0);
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
            return get_store().count_elements(INPUTDT$28) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INPUTDT$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INPUTDT$28);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(INPUTDT$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(INPUTDT$28);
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
            get_store().remove_element(INPUTDT$28, 0);
        }
    }
    
    /**
     * Gets the "CreditorData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkCreditorDataType getCreditorData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkCreditorDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkCreditorDataType)get_store().find_element_user(CREDITORDATA$30, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CreditorData" element
     */
    public boolean isSetCreditorData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITORDATA$30) != 0;
        }
    }
    
    /**
     * Sets the "CreditorData" element
     */
    public void setCreditorData(com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkCreditorDataType creditorData)
    {
        generatedSetterHelperImpl(creditorData, CREDITORDATA$30, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CreditorData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkCreditorDataType addNewCreditorData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkCreditorDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkCreditorDataType)get_store().add_element_user(CREDITORDATA$30);
            return target;
        }
    }
    
    /**
     * Unsets the "CreditorData" element
     */
    public void unsetCreditorData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITORDATA$30, 0);
        }
    }
    
    /**
     * Gets the "EntrySrc" element
     */
    public java.lang.String getEntrySrc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENTRYSRC$32, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "EntrySrc" element
     */
    public org.apache.xmlbeans.XmlString xgetEntrySrc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ENTRYSRC$32, 0);
            return target;
        }
    }
    
    /**
     * True if has "EntrySrc" element
     */
    public boolean isSetEntrySrc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ENTRYSRC$32) != 0;
        }
    }
    
    /**
     * Sets the "EntrySrc" element
     */
    public void setEntrySrc(java.lang.String entrySrc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENTRYSRC$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ENTRYSRC$32);
            }
            target.setStringValue(entrySrc);
        }
    }
    
    /**
     * Sets (as xml) the "EntrySrc" element
     */
    public void xsetEntrySrc(org.apache.xmlbeans.XmlString entrySrc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ENTRYSRC$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ENTRYSRC$32);
            }
            target.set(entrySrc);
        }
    }
    
    /**
     * Unsets the "EntrySrc" element
     */
    public void unsetEntrySrc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ENTRYSRC$32, 0);
        }
    }
    
    /**
     * Gets the "ReturnedChk" element
     */
    public boolean getReturnedChk()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETURNEDCHK$34, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReturnedChk" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetReturnedChk()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(RETURNEDCHK$34, 0);
            return target;
        }
    }
    
    /**
     * True if has "ReturnedChk" element
     */
    public boolean isSetReturnedChk()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RETURNEDCHK$34) != 0;
        }
    }
    
    /**
     * Sets the "ReturnedChk" element
     */
    public void setReturnedChk(boolean returnedChk)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETURNEDCHK$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RETURNEDCHK$34);
            }
            target.setBooleanValue(returnedChk);
        }
    }
    
    /**
     * Sets (as xml) the "ReturnedChk" element
     */
    public void xsetReturnedChk(org.apache.xmlbeans.XmlBoolean returnedChk)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(RETURNEDCHK$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(RETURNEDCHK$34);
            }
            target.set(returnedChk);
        }
    }
    
    /**
     * Unsets the "ReturnedChk" element
     */
    public void unsetReturnedChk()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RETURNEDCHK$34, 0);
        }
    }
    
    /**
     * Gets the "ReturnedDt" element
     */
    public java.util.Calendar getReturnedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETURNEDDT$36, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReturnedDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetReturnedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(RETURNEDDT$36, 0);
            return target;
        }
    }
    
    /**
     * True if has "ReturnedDt" element
     */
    public boolean isSetReturnedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RETURNEDDT$36) != 0;
        }
    }
    
    /**
     * Sets the "ReturnedDt" element
     */
    public void setReturnedDt(java.util.Calendar returnedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETURNEDDT$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RETURNEDDT$36);
            }
            target.setCalendarValue(returnedDt);
        }
    }
    
    /**
     * Sets (as xml) the "ReturnedDt" element
     */
    public void xsetReturnedDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType returnedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(RETURNEDDT$36, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(RETURNEDDT$36);
            }
            target.set(returnedDt);
        }
    }
    
    /**
     * Unsets the "ReturnedDt" element
     */
    public void unsetReturnedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RETURNEDDT$36, 0);
        }
    }
    
    /**
     * Gets the "ReturnReason" element
     */
    public java.lang.String getReturnReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETURNREASON$38, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReturnReason" element
     */
    public org.apache.xmlbeans.XmlString xgetReturnReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RETURNREASON$38, 0);
            return target;
        }
    }
    
    /**
     * True if has "ReturnReason" element
     */
    public boolean isSetReturnReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RETURNREASON$38) != 0;
        }
    }
    
    /**
     * Sets the "ReturnReason" element
     */
    public void setReturnReason(java.lang.String returnReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETURNREASON$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RETURNREASON$38);
            }
            target.setStringValue(returnReason);
        }
    }
    
    /**
     * Sets (as xml) the "ReturnReason" element
     */
    public void xsetReturnReason(org.apache.xmlbeans.XmlString returnReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RETURNREASON$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RETURNREASON$38);
            }
            target.set(returnReason);
        }
    }
    
    /**
     * Unsets the "ReturnReason" element
     */
    public void unsetReturnReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RETURNREASON$38, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTTYPE$40, 0);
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
    public com.cibeg.www.esb.common.v6_0.enums.ChequeProductTypeEnumType xgetProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.ChequeProductTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.ChequeProductTypeEnumType)get_store().find_element_user(PRODUCTTYPE$40, 0);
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
            return get_store().count_elements(PRODUCTTYPE$40) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTTYPE$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRODUCTTYPE$40);
            }
            target.setStringValue(productType);
        }
    }
    
    /**
     * Sets (as xml) the "ProductType" element
     */
    public void xsetProductType(com.cibeg.www.esb.common.v6_0.enums.ChequeProductTypeEnumType productType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.ChequeProductTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.ChequeProductTypeEnumType)get_store().find_element_user(PRODUCTTYPE$40, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.ChequeProductTypeEnumType)get_store().add_element_user(PRODUCTTYPE$40);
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
            get_store().remove_element(PRODUCTTYPE$40, 0);
        }
    }
    
    /**
     * Gets the "ChkBatchData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkBatchDataType getChkBatchData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkBatchDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkBatchDataType)get_store().find_element_user(CHKBATCHDATA$42, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ChkBatchData" element
     */
    public boolean isSetChkBatchData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHKBATCHDATA$42) != 0;
        }
    }
    
    /**
     * Sets the "ChkBatchData" element
     */
    public void setChkBatchData(com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkBatchDataType chkBatchData)
    {
        generatedSetterHelperImpl(chkBatchData, CHKBATCHDATA$42, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ChkBatchData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkBatchDataType addNewChkBatchData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkBatchDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkBatchDataType)get_store().add_element_user(CHKBATCHDATA$42);
            return target;
        }
    }
    
    /**
     * Unsets the "ChkBatchData" element
     */
    public void unsetChkBatchData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHKBATCHDATA$42, 0);
        }
    }
    
    /**
     * Gets the "ChkSettlement" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkSettlementType getChkSettlement()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkSettlementType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkSettlementType)get_store().find_element_user(CHKSETTLEMENT$44, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ChkSettlement" element
     */
    public boolean isSetChkSettlement()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHKSETTLEMENT$44) != 0;
        }
    }
    
    /**
     * Sets the "ChkSettlement" element
     */
    public void setChkSettlement(com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkSettlementType chkSettlement)
    {
        generatedSetterHelperImpl(chkSettlement, CHKSETTLEMENT$44, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ChkSettlement" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkSettlementType addNewChkSettlement()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkSettlementType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkSettlementType)get_store().add_element_user(CHKSETTLEMENT$44);
            return target;
        }
    }
    
    /**
     * Unsets the "ChkSettlement" element
     */
    public void unsetChkSettlement()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHKSETTLEMENT$44, 0);
        }
    }
    
    /**
     * Gets the "Immediate" element
     */
    public boolean getImmediate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IMMEDIATE$46, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "Immediate" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetImmediate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(IMMEDIATE$46, 0);
            return target;
        }
    }
    
    /**
     * True if has "Immediate" element
     */
    public boolean isSetImmediate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(IMMEDIATE$46) != 0;
        }
    }
    
    /**
     * Sets the "Immediate" element
     */
    public void setImmediate(boolean immediate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IMMEDIATE$46, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(IMMEDIATE$46);
            }
            target.setBooleanValue(immediate);
        }
    }
    
    /**
     * Sets (as xml) the "Immediate" element
     */
    public void xsetImmediate(org.apache.xmlbeans.XmlBoolean immediate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(IMMEDIATE$46, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(IMMEDIATE$46);
            }
            target.set(immediate);
        }
    }
    
    /**
     * Unsets the "Immediate" element
     */
    public void unsetImmediate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(IMMEDIATE$46, 0);
        }
    }
    
    /**
     * Gets the "Cash" element
     */
    public boolean getCash()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CASH$48, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "Cash" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetCash()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CASH$48, 0);
            return target;
        }
    }
    
    /**
     * True if has "Cash" element
     */
    public boolean isSetCash()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CASH$48) != 0;
        }
    }
    
    /**
     * Sets the "Cash" element
     */
    public void setCash(boolean cash)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CASH$48, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CASH$48);
            }
            target.setBooleanValue(cash);
        }
    }
    
    /**
     * Sets (as xml) the "Cash" element
     */
    public void xsetCash(org.apache.xmlbeans.XmlBoolean cash)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CASH$48, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(CASH$48);
            }
            target.set(cash);
        }
    }
    
    /**
     * Unsets the "Cash" element
     */
    public void unsetCash()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CASH$48, 0);
        }
    }
    
    /**
     * Gets the "Margin" element
     */
    public java.lang.String getMargin()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MARGIN$50, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Margin" element
     */
    public org.apache.xmlbeans.XmlString xgetMargin()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MARGIN$50, 0);
            return target;
        }
    }
    
    /**
     * True if has "Margin" element
     */
    public boolean isSetMargin()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MARGIN$50) != 0;
        }
    }
    
    /**
     * Sets the "Margin" element
     */
    public void setMargin(java.lang.String margin)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MARGIN$50, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MARGIN$50);
            }
            target.setStringValue(margin);
        }
    }
    
    /**
     * Sets (as xml) the "Margin" element
     */
    public void xsetMargin(org.apache.xmlbeans.XmlString margin)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MARGIN$50, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MARGIN$50);
            }
            target.set(margin);
        }
    }
    
    /**
     * Unsets the "Margin" element
     */
    public void unsetMargin()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MARGIN$50, 0);
        }
    }
    
    /**
     * Gets array of all "Memo" elements
     */
    public java.lang.String[] getMemoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(MEMO$52, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "Memo" element
     */
    public java.lang.String getMemoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$52, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "Memo" elements
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C255Type[] xgetMemoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(MEMO$52, targetList);
            com.cibeg.www.esb.common.v6_0.simpletypes.C255Type[] result = new com.cibeg.www.esb.common.v6_0.simpletypes.C255Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "Memo" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C255Type xgetMemoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().find_element_user(MEMO$52, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Memo" element
     */
    public int sizeOfMemoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MEMO$52);
        }
    }
    
    /**
     * Sets array of all "Memo" element
     */
    public void setMemoArray(java.lang.String[] memoArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(memoArray, MEMO$52);
        }
    }
    
    /**
     * Sets ith "Memo" element
     */
    public void setMemoArray(int i, java.lang.String memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$52, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(memo);
        }
    }
    
    /**
     * Sets (as xml) array of all "Memo" element
     */
    public void xsetMemoArray(com.cibeg.www.esb.common.v6_0.simpletypes.C255Type[]memoArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(memoArray, MEMO$52);
        }
    }
    
    /**
     * Sets (as xml) ith "Memo" element
     */
    public void xsetMemoArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.C255Type memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().find_element_user(MEMO$52, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(memo);
        }
    }
    
    /**
     * Inserts the value as the ith "Memo" element
     */
    public void insertMemo(int i, java.lang.String memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(MEMO$52, i);
            target.setStringValue(memo);
        }
    }
    
    /**
     * Appends the value as the last "Memo" element
     */
    public void addMemo(java.lang.String memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMO$52);
            target.setStringValue(memo);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Memo" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C255Type insertNewMemo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().insert_element_user(MEMO$52, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Memo" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C255Type addNewMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().add_element_user(MEMO$52);
            return target;
        }
    }
    
    /**
     * Removes the ith "Memo" element
     */
    public void removeMemo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MEMO$52, i);
        }
    }
    
    /**
     * Gets array of all "TrnLimit" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit[] getTrnLimitArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(TRNLIMIT$54, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit[] result = new com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "TrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit getTrnLimitArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit)get_store().find_element_user(TRNLIMIT$54, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "TrnLimit" element
     */
    public int sizeOfTrnLimitArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNLIMIT$54);
        }
    }
    
    /**
     * Sets array of all "TrnLimit" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setTrnLimitArray(com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit[] trnLimitArray)
    {
        check_orphaned();
        arraySetterHelper(trnLimitArray, TRNLIMIT$54);
    }
    
    /**
     * Sets ith "TrnLimit" element
     */
    public void setTrnLimitArray(int i, com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit trnLimit)
    {
        generatedSetterHelperImpl(trnLimit, TRNLIMIT$54, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "TrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit insertNewTrnLimit(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit)get_store().insert_element_user(TRNLIMIT$54, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "TrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit addNewTrnLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit)get_store().add_element_user(TRNLIMIT$54);
            return target;
        }
    }
    
    /**
     * Removes the ith "TrnLimit" element
     */
    public void removeTrnLimit(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNLIMIT$54, i);
        }
    }
    
    /**
     * Gets array of all "Charges" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType[] getChargesArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CHARGES$56, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType[] result = new com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Charges" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType getChargesArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType)get_store().find_element_user(CHARGES$56, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Charges" element
     */
    public int sizeOfChargesArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGES$56);
        }
    }
    
    /**
     * Sets array of all "Charges" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setChargesArray(com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType[] chargesArray)
    {
        check_orphaned();
        arraySetterHelper(chargesArray, CHARGES$56);
    }
    
    /**
     * Sets ith "Charges" element
     */
    public void setChargesArray(int i, com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType charges)
    {
        generatedSetterHelperImpl(charges, CHARGES$56, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Charges" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType insertNewCharges(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType)get_store().insert_element_user(CHARGES$56, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Charges" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType addNewCharges()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType)get_store().add_element_user(CHARGES$56);
            return target;
        }
    }
    
    /**
     * Removes the ith "Charges" element
     */
    public void removeCharges(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGES$56, i);
        }
    }
    
    /**
     * Gets array of all "RelationshipMgr" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType[] getRelationshipMgrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(RELATIONSHIPMGR$58, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType[] result = new com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "RelationshipMgr" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType getRelationshipMgrArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType)get_store().find_element_user(RELATIONSHIPMGR$58, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "RelationshipMgr" element
     */
    public int sizeOfRelationshipMgrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RELATIONSHIPMGR$58);
        }
    }
    
    /**
     * Sets array of all "RelationshipMgr" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setRelationshipMgrArray(com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType[] relationshipMgrArray)
    {
        check_orphaned();
        arraySetterHelper(relationshipMgrArray, RELATIONSHIPMGR$58);
    }
    
    /**
     * Sets ith "RelationshipMgr" element
     */
    public void setRelationshipMgrArray(int i, com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType relationshipMgr)
    {
        generatedSetterHelperImpl(relationshipMgr, RELATIONSHIPMGR$58, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "RelationshipMgr" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType insertNewRelationshipMgr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType)get_store().insert_element_user(RELATIONSHIPMGR$58, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "RelationshipMgr" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType addNewRelationshipMgr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType)get_store().add_element_user(RELATIONSHIPMGR$58);
            return target;
        }
    }
    
    /**
     * Removes the ith "RelationshipMgr" element
     */
    public void removeRelationshipMgr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RELATIONSHIPMGR$58, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRAWEEIDENT$60, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetDraweeIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(DRAWEEIDENT$60, 0);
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
            return get_store().count_elements(DRAWEEIDENT$60) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRAWEEIDENT$60, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DRAWEEIDENT$60);
            }
            target.setStringValue(draweeIdent);
        }
    }
    
    /**
     * Sets (as xml) the "DraweeIdent" element
     */
    public void xsetDraweeIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type draweeIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(DRAWEEIDENT$60, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(DRAWEEIDENT$60);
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
            get_store().remove_element(DRAWEEIDENT$60, 0);
        }
    }
    
    /**
     * Gets the "DraweeName" element
     */
    public java.lang.String getDraweeName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRAWEENAME$62, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DraweeName" element
     */
    public org.apache.xmlbeans.XmlString xgetDraweeName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DRAWEENAME$62, 0);
            return target;
        }
    }
    
    /**
     * True if has "DraweeName" element
     */
    public boolean isSetDraweeName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DRAWEENAME$62) != 0;
        }
    }
    
    /**
     * Sets the "DraweeName" element
     */
    public void setDraweeName(java.lang.String draweeName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRAWEENAME$62, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DRAWEENAME$62);
            }
            target.setStringValue(draweeName);
        }
    }
    
    /**
     * Sets (as xml) the "DraweeName" element
     */
    public void xsetDraweeName(org.apache.xmlbeans.XmlString draweeName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DRAWEENAME$62, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DRAWEENAME$62);
            }
            target.set(draweeName);
        }
    }
    
    /**
     * Unsets the "DraweeName" element
     */
    public void unsetDraweeName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DRAWEENAME$62, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRAWEEBANKIDENT$64, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetDraweeBankIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(DRAWEEBANKIDENT$64, 0);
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
            return get_store().count_elements(DRAWEEBANKIDENT$64) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRAWEEBANKIDENT$64, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DRAWEEBANKIDENT$64);
            }
            target.setStringValue(draweeBankIdent);
        }
    }
    
    /**
     * Sets (as xml) the "DraweeBankIdent" element
     */
    public void xsetDraweeBankIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type draweeBankIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(DRAWEEBANKIDENT$64, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(DRAWEEBANKIDENT$64);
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
            get_store().remove_element(DRAWEEBANKIDENT$64, 0);
        }
    }
    
    /**
     * Gets the "DraweeBankName" element
     */
    public java.lang.String getDraweeBankName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRAWEEBANKNAME$66, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DraweeBankName" element
     */
    public org.apache.xmlbeans.XmlString xgetDraweeBankName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DRAWEEBANKNAME$66, 0);
            return target;
        }
    }
    
    /**
     * True if has "DraweeBankName" element
     */
    public boolean isSetDraweeBankName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DRAWEEBANKNAME$66) != 0;
        }
    }
    
    /**
     * Sets the "DraweeBankName" element
     */
    public void setDraweeBankName(java.lang.String draweeBankName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRAWEEBANKNAME$66, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DRAWEEBANKNAME$66);
            }
            target.setStringValue(draweeBankName);
        }
    }
    
    /**
     * Sets (as xml) the "DraweeBankName" element
     */
    public void xsetDraweeBankName(org.apache.xmlbeans.XmlString draweeBankName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DRAWEEBANKNAME$66, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DRAWEEBANKNAME$66);
            }
            target.set(draweeBankName);
        }
    }
    
    /**
     * Unsets the "DraweeBankName" element
     */
    public void unsetDraweeBankName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DRAWEEBANKNAME$66, 0);
        }
    }
    
    /**
     * Gets the "ReservedAmount" element
     */
    public java.lang.String getReservedAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESERVEDAMOUNT$68, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReservedAmount" element
     */
    public org.apache.xmlbeans.XmlString xgetReservedAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RESERVEDAMOUNT$68, 0);
            return target;
        }
    }
    
    /**
     * True if has "ReservedAmount" element
     */
    public boolean isSetReservedAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RESERVEDAMOUNT$68) != 0;
        }
    }
    
    /**
     * Sets the "ReservedAmount" element
     */
    public void setReservedAmount(java.lang.String reservedAmount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESERVEDAMOUNT$68, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RESERVEDAMOUNT$68);
            }
            target.setStringValue(reservedAmount);
        }
    }
    
    /**
     * Sets (as xml) the "ReservedAmount" element
     */
    public void xsetReservedAmount(org.apache.xmlbeans.XmlString reservedAmount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RESERVEDAMOUNT$68, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RESERVEDAMOUNT$68);
            }
            target.set(reservedAmount);
        }
    }
    
    /**
     * Unsets the "ReservedAmount" element
     */
    public void unsetReservedAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RESERVEDAMOUNT$68, 0);
        }
    }
    
    /**
     * Gets the "OriginalAmount" element
     */
    public java.lang.String getOriginalAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORIGINALAMOUNT$70, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OriginalAmount" element
     */
    public org.apache.xmlbeans.XmlString xgetOriginalAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ORIGINALAMOUNT$70, 0);
            return target;
        }
    }
    
    /**
     * True if has "OriginalAmount" element
     */
    public boolean isSetOriginalAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORIGINALAMOUNT$70) != 0;
        }
    }
    
    /**
     * Sets the "OriginalAmount" element
     */
    public void setOriginalAmount(java.lang.String originalAmount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORIGINALAMOUNT$70, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORIGINALAMOUNT$70);
            }
            target.setStringValue(originalAmount);
        }
    }
    
    /**
     * Sets (as xml) the "OriginalAmount" element
     */
    public void xsetOriginalAmount(org.apache.xmlbeans.XmlString originalAmount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ORIGINALAMOUNT$70, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ORIGINALAMOUNT$70);
            }
            target.set(originalAmount);
        }
    }
    
    /**
     * Unsets the "OriginalAmount" element
     */
    public void unsetOriginalAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORIGINALAMOUNT$70, 0);
        }
    }
    
    /**
     * Gets the "CollectionDate" element
     */
    public java.util.Calendar getCollectionDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COLLECTIONDATE$72, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "CollectionDate" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetCollectionDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(COLLECTIONDATE$72, 0);
            return target;
        }
    }
    
    /**
     * True if has "CollectionDate" element
     */
    public boolean isSetCollectionDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COLLECTIONDATE$72) != 0;
        }
    }
    
    /**
     * Sets the "CollectionDate" element
     */
    public void setCollectionDate(java.util.Calendar collectionDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COLLECTIONDATE$72, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COLLECTIONDATE$72);
            }
            target.setCalendarValue(collectionDate);
        }
    }
    
    /**
     * Sets (as xml) the "CollectionDate" element
     */
    public void xsetCollectionDate(com.cibeg.www.esb.common.v6_0.simpletypes.DateType collectionDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(COLLECTIONDATE$72, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(COLLECTIONDATE$72);
            }
            target.set(collectionDate);
        }
    }
    
    /**
     * Unsets the "CollectionDate" element
     */
    public void unsetCollectionDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COLLECTIONDATE$72, 0);
        }
    }
}
