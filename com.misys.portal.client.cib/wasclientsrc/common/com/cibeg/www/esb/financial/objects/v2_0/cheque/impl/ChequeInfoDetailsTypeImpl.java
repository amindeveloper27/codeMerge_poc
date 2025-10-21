/*
 * XML Type:  ChequeInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/cheque
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.cheque.ChequeInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.cheque.impl;
/**
 * An XML ChequeInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v2.0/cheque).
 *
 * This is a complex type.
 */
public class ChequeInfoDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.cheque.ChequeInfoDetailsType
{
    
    public ChequeInfoDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CHKNUM$0 = 
        new javax.xml.namespace.QName("", "ChkNum");
    private static final javax.xml.namespace.QName CURAMT$2 = 
        new javax.xml.namespace.QName("", "CurAmt");
    private static final javax.xml.namespace.QName CHKREF$4 = 
        new javax.xml.namespace.QName("", "ChkRef");
    private static final javax.xml.namespace.QName REFTRX$6 = 
        new javax.xml.namespace.QName("", "RefTrx");
    private static final javax.xml.namespace.QName COMISSION$8 = 
        new javax.xml.namespace.QName("", "Comission");
    private static final javax.xml.namespace.QName MAILCHARGE$10 = 
        new javax.xml.namespace.QName("", "MailCharge");
    private static final javax.xml.namespace.QName BANKIDENT$12 = 
        new javax.xml.namespace.QName("", "BankIdent");
    private static final javax.xml.namespace.QName ORIGDT$14 = 
        new javax.xml.namespace.QName("", "OrigDt");
    private static final javax.xml.namespace.QName DUEDT$16 = 
        new javax.xml.namespace.QName("", "DueDt");
    private static final javax.xml.namespace.QName INPUTDT$18 = 
        new javax.xml.namespace.QName("", "InputDt");
    private static final javax.xml.namespace.QName CREDITORDATA$20 = 
        new javax.xml.namespace.QName("", "CreditorData");
    private static final javax.xml.namespace.QName ENTRYSRC$22 = 
        new javax.xml.namespace.QName("", "EntrySrc");
    private static final javax.xml.namespace.QName RETURNEDCHK$24 = 
        new javax.xml.namespace.QName("", "ReturnedChk");
    private static final javax.xml.namespace.QName RETURNREASON$26 = 
        new javax.xml.namespace.QName("", "ReturnReason");
    private static final javax.xml.namespace.QName PRODUCTTYPE$28 = 
        new javax.xml.namespace.QName("", "ProductType");
    private static final javax.xml.namespace.QName CHKBATCHDATA$30 = 
        new javax.xml.namespace.QName("", "ChkBatchData");
    private static final javax.xml.namespace.QName CHKSETTLEMENT$32 = 
        new javax.xml.namespace.QName("", "ChkSettlement");
    private static final javax.xml.namespace.QName IMMEDIATE$34 = 
        new javax.xml.namespace.QName("", "Immediate");
    private static final javax.xml.namespace.QName CASH$36 = 
        new javax.xml.namespace.QName("", "Cash");
    private static final javax.xml.namespace.QName MEMO$38 = 
        new javax.xml.namespace.QName("", "Memo");
    
    
    /**
     * Gets the "ChkNum" element
     */
    public java.lang.String getChkNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKNUM$0, 0);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC15Type xgetChkNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC15Type)get_store().find_element_user(CHKNUM$0, 0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKNUM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHKNUM$0);
            }
            target.setStringValue(chkNum);
        }
    }
    
    /**
     * Sets (as xml) the "ChkNum" element
     */
    public void xsetChkNum(com.cibeg.www.esb.common.v2_0.simpletypes.NC15Type chkNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC15Type)get_store().find_element_user(CHKNUM$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC15Type)get_store().add_element_user(CHKNUM$0);
            }
            target.set(chkNum);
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
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(CURAMT$2, 0);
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
            return get_store().count_elements(CURAMT$2) != 0;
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
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(CURAMT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(CURAMT$2);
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
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(CURAMT$2);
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
            get_store().remove_element(CURAMT$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKREF$4, 0);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetChkRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(CHKREF$4, 0);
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
            return get_store().count_elements(CHKREF$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKREF$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHKREF$4);
            }
            target.setStringValue(chkRef);
        }
    }
    
    /**
     * Sets (as xml) the "ChkRef" element
     */
    public void xsetChkRef(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type chkRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(CHKREF$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().add_element_user(CHKREF$4);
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
            get_store().remove_element(CHKREF$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFTRX$6, 0);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC25Type xgetRefTrx()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC25Type)get_store().find_element_user(REFTRX$6, 0);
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
            return get_store().count_elements(REFTRX$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFTRX$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REFTRX$6);
            }
            target.setStringValue(refTrx);
        }
    }
    
    /**
     * Sets (as xml) the "RefTrx" element
     */
    public void xsetRefTrx(com.cibeg.www.esb.common.v2_0.simpletypes.NC25Type refTrx)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC25Type)get_store().find_element_user(REFTRX$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC25Type)get_store().add_element_user(REFTRX$6);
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
            get_store().remove_element(REFTRX$6, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMISSION$8, 0);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type xgetComission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type)get_store().find_element_user(COMISSION$8, 0);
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
            return get_store().count_elements(COMISSION$8) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMISSION$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMISSION$8);
            }
            target.setBigDecimalValue(comission);
        }
    }
    
    /**
     * Sets (as xml) the "Comission" element
     */
    public void xsetComission(com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type comission)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type)get_store().find_element_user(COMISSION$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type)get_store().add_element_user(COMISSION$8);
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
            get_store().remove_element(COMISSION$8, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAILCHARGE$10, 0);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type xgetMailCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type)get_store().find_element_user(MAILCHARGE$10, 0);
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
            return get_store().count_elements(MAILCHARGE$10) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAILCHARGE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MAILCHARGE$10);
            }
            target.setBigDecimalValue(mailCharge);
        }
    }
    
    /**
     * Sets (as xml) the "MailCharge" element
     */
    public void xsetMailCharge(com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type mailCharge)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type)get_store().find_element_user(MAILCHARGE$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type)get_store().add_element_user(MAILCHARGE$10);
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
            get_store().remove_element(MAILCHARGE$10, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKIDENT$12, 0);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetBankIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(BANKIDENT$12, 0);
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
            return get_store().count_elements(BANKIDENT$12) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKIDENT$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BANKIDENT$12);
            }
            target.setStringValue(bankIdent);
        }
    }
    
    /**
     * Sets (as xml) the "BankIdent" element
     */
    public void xsetBankIdent(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type bankIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(BANKIDENT$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().add_element_user(BANKIDENT$12);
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
            get_store().remove_element(BANKIDENT$12, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORIGDT$14, 0);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetOrigDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(ORIGDT$14, 0);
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
            return get_store().count_elements(ORIGDT$14) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORIGDT$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORIGDT$14);
            }
            target.setCalendarValue(origDt);
        }
    }
    
    /**
     * Sets (as xml) the "OrigDt" element
     */
    public void xsetOrigDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType origDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(ORIGDT$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(ORIGDT$14);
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
            get_store().remove_element(ORIGDT$14, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUEDT$16, 0);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(DUEDT$16, 0);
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
            return get_store().count_elements(DUEDT$16) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUEDT$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DUEDT$16);
            }
            target.setCalendarValue(dueDt);
        }
    }
    
    /**
     * Sets (as xml) the "DueDt" element
     */
    public void xsetDueDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType dueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(DUEDT$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(DUEDT$16);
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
            get_store().remove_element(DUEDT$16, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INPUTDT$18, 0);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetInputDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(INPUTDT$18, 0);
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
            return get_store().count_elements(INPUTDT$18) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INPUTDT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INPUTDT$18);
            }
            target.setCalendarValue(inputDt);
        }
    }
    
    /**
     * Sets (as xml) the "InputDt" element
     */
    public void xsetInputDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType inputDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(INPUTDT$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(INPUTDT$18);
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
            get_store().remove_element(INPUTDT$18, 0);
        }
    }
    
    /**
     * Gets the "CreditorData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkCreditorDataType getCreditorData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkCreditorDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkCreditorDataType)get_store().find_element_user(CREDITORDATA$20, 0);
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
            return get_store().count_elements(CREDITORDATA$20) != 0;
        }
    }
    
    /**
     * Sets the "CreditorData" element
     */
    public void setCreditorData(com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkCreditorDataType creditorData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkCreditorDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkCreditorDataType)get_store().find_element_user(CREDITORDATA$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkCreditorDataType)get_store().add_element_user(CREDITORDATA$20);
            }
            target.set(creditorData);
        }
    }
    
    /**
     * Appends and returns a new empty "CreditorData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkCreditorDataType addNewCreditorData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkCreditorDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkCreditorDataType)get_store().add_element_user(CREDITORDATA$20);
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
            get_store().remove_element(CREDITORDATA$20, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENTRYSRC$22, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ENTRYSRC$22, 0);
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
            return get_store().count_elements(ENTRYSRC$22) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENTRYSRC$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ENTRYSRC$22);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ENTRYSRC$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ENTRYSRC$22);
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
            get_store().remove_element(ENTRYSRC$22, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETURNEDCHK$24, 0);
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
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(RETURNEDCHK$24, 0);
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
            return get_store().count_elements(RETURNEDCHK$24) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETURNEDCHK$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RETURNEDCHK$24);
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
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(RETURNEDCHK$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(RETURNEDCHK$24);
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
            get_store().remove_element(RETURNEDCHK$24, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETURNREASON$26, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RETURNREASON$26, 0);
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
            return get_store().count_elements(RETURNREASON$26) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETURNREASON$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RETURNREASON$26);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RETURNREASON$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RETURNREASON$26);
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
            get_store().remove_element(RETURNREASON$26, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTTYPE$28, 0);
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
    public com.cibeg.www.esb.common.v2_0.enums.ChequeProductTypeEnumType xgetProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.ChequeProductTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.ChequeProductTypeEnumType)get_store().find_element_user(PRODUCTTYPE$28, 0);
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
            return get_store().count_elements(PRODUCTTYPE$28) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTTYPE$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRODUCTTYPE$28);
            }
            target.setStringValue(productType);
        }
    }
    
    /**
     * Sets (as xml) the "ProductType" element
     */
    public void xsetProductType(com.cibeg.www.esb.common.v2_0.enums.ChequeProductTypeEnumType productType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.ChequeProductTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.ChequeProductTypeEnumType)get_store().find_element_user(PRODUCTTYPE$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.ChequeProductTypeEnumType)get_store().add_element_user(PRODUCTTYPE$28);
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
            get_store().remove_element(PRODUCTTYPE$28, 0);
        }
    }
    
    /**
     * Gets the "ChkBatchData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkBatchDataType getChkBatchData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkBatchDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkBatchDataType)get_store().find_element_user(CHKBATCHDATA$30, 0);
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
            return get_store().count_elements(CHKBATCHDATA$30) != 0;
        }
    }
    
    /**
     * Sets the "ChkBatchData" element
     */
    public void setChkBatchData(com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkBatchDataType chkBatchData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkBatchDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkBatchDataType)get_store().find_element_user(CHKBATCHDATA$30, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkBatchDataType)get_store().add_element_user(CHKBATCHDATA$30);
            }
            target.set(chkBatchData);
        }
    }
    
    /**
     * Appends and returns a new empty "ChkBatchData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkBatchDataType addNewChkBatchData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkBatchDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkBatchDataType)get_store().add_element_user(CHKBATCHDATA$30);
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
            get_store().remove_element(CHKBATCHDATA$30, 0);
        }
    }
    
    /**
     * Gets the "ChkSettlement" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkSettlementType getChkSettlement()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkSettlementType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkSettlementType)get_store().find_element_user(CHKSETTLEMENT$32, 0);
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
            return get_store().count_elements(CHKSETTLEMENT$32) != 0;
        }
    }
    
    /**
     * Sets the "ChkSettlement" element
     */
    public void setChkSettlement(com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkSettlementType chkSettlement)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkSettlementType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkSettlementType)get_store().find_element_user(CHKSETTLEMENT$32, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkSettlementType)get_store().add_element_user(CHKSETTLEMENT$32);
            }
            target.set(chkSettlement);
        }
    }
    
    /**
     * Appends and returns a new empty "ChkSettlement" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkSettlementType addNewChkSettlement()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkSettlementType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkSettlementType)get_store().add_element_user(CHKSETTLEMENT$32);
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
            get_store().remove_element(CHKSETTLEMENT$32, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IMMEDIATE$34, 0);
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
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(IMMEDIATE$34, 0);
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
            return get_store().count_elements(IMMEDIATE$34) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IMMEDIATE$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(IMMEDIATE$34);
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
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(IMMEDIATE$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(IMMEDIATE$34);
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
            get_store().remove_element(IMMEDIATE$34, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CASH$36, 0);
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
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CASH$36, 0);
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
            return get_store().count_elements(CASH$36) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CASH$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CASH$36);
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
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CASH$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(CASH$36);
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
            get_store().remove_element(CASH$36, 0);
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
            get_store().find_all_element_users(MEMO$38, targetList);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$38, i);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.C255Type[] xgetMemoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(MEMO$38, targetList);
            com.cibeg.www.esb.common.v2_0.simpletypes.C255Type[] result = new com.cibeg.www.esb.common.v2_0.simpletypes.C255Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "Memo" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C255Type xgetMemoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C255Type)get_store().find_element_user(MEMO$38, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (com.cibeg.www.esb.common.v2_0.simpletypes.C255Type)target;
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
            return get_store().count_elements(MEMO$38);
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
            arraySetterHelper(memoArray, MEMO$38);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$38, i);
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
    public void xsetMemoArray(com.cibeg.www.esb.common.v2_0.simpletypes.C255Type[]memoArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(memoArray, MEMO$38);
        }
    }
    
    /**
     * Sets (as xml) ith "Memo" element
     */
    public void xsetMemoArray(int i, com.cibeg.www.esb.common.v2_0.simpletypes.C255Type memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C255Type)get_store().find_element_user(MEMO$38, i);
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
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(MEMO$38, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMO$38);
            target.setStringValue(memo);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Memo" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C255Type insertNewMemo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C255Type)get_store().insert_element_user(MEMO$38, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Memo" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C255Type addNewMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C255Type)get_store().add_element_user(MEMO$38);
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
            get_store().remove_element(MEMO$38, i);
        }
    }
}
