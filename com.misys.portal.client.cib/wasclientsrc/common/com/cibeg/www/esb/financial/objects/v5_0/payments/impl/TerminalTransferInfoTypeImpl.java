/*
 * XML Type:  TerminalTransferInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.payments.TerminalTransferInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.payments.impl;
/**
 * An XML TerminalTransferInfoType(@http://www.cibeg.com/esb/financial/objects/v5.0/payments).
 *
 * This is a complex type.
 */
public class TerminalTransferInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.payments.TerminalTransferInfoType
{
    private static final long serialVersionUID = 1L;
    
    public TerminalTransferInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRNREF$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.0/transactions", "TrnRef");
    private static final javax.xml.namespace.QName TRNSEQNO$2 = 
        new javax.xml.namespace.QName("", "TrnSeqNo");
    private static final javax.xml.namespace.QName TRNKEY$4 = 
        new javax.xml.namespace.QName("", "TrnKey");
    private static final javax.xml.namespace.QName CARDIDENT$6 = 
        new javax.xml.namespace.QName("", "CardIdent");
    private static final javax.xml.namespace.QName TRNTYPE$8 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.0/commontypes", "TrnType");
    private static final javax.xml.namespace.QName TRANSFERTYPE$10 = 
        new javax.xml.namespace.QName("", "TransferType");
    private static final javax.xml.namespace.QName CURAMT$12 = 
        new javax.xml.namespace.QName("", "CurAmt");
    private static final javax.xml.namespace.QName DEBITCREDIT$14 = 
        new javax.xml.namespace.QName("", "DebitCredit");
    private static final javax.xml.namespace.QName AVAILBAL$16 = 
        new javax.xml.namespace.QName("", "AvailBal");
    private static final javax.xml.namespace.QName ATHCODE$18 = 
        new javax.xml.namespace.QName("", "AthCode");
    private static final javax.xml.namespace.QName NUMOFUPDATES$20 = 
        new javax.xml.namespace.QName("", "NumOfUpdates");
    private static final javax.xml.namespace.QName NETWORKTRNDATA$22 = 
        new javax.xml.namespace.QName("", "NetworkTrnData");
    private static final javax.xml.namespace.QName POINTOFSERVICEDATA$24 = 
        new javax.xml.namespace.QName("", "PointOfServiceData");
    private static final javax.xml.namespace.QName BRANCHID$26 = 
        new javax.xml.namespace.QName("", "BranchId");
    
    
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.C25Type xgetTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C25Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C25Type)get_store().find_element_user(TRNREF$0, 0);
            return target;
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
    public void xsetTrnRef(com.cibeg.www.esb.common.v5_0.simpletypes.C25Type trnRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C25Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C25Type)get_store().find_element_user(TRNREF$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C25Type)get_store().add_element_user(TRNREF$0);
            }
            target.set(trnRef);
        }
    }
    
    /**
     * Gets the "TrnSeqNo" element
     */
    public java.lang.String getTrnSeqNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNSEQNO$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnSeqNo" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetTrnSeqNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(TRNSEQNO$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrnSeqNo" element
     */
    public boolean isSetTrnSeqNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNSEQNO$2) != 0;
        }
    }
    
    /**
     * Sets the "TrnSeqNo" element
     */
    public void setTrnSeqNo(java.lang.String trnSeqNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNSEQNO$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNSEQNO$2);
            }
            target.setStringValue(trnSeqNo);
        }
    }
    
    /**
     * Sets (as xml) the "TrnSeqNo" element
     */
    public void xsetTrnSeqNo(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type trnSeqNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(TRNSEQNO$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().add_element_user(TRNSEQNO$2);
            }
            target.set(trnSeqNo);
        }
    }
    
    /**
     * Unsets the "TrnSeqNo" element
     */
    public void unsetTrnSeqNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNSEQNO$2, 0);
        }
    }
    
    /**
     * Gets the "TrnKey" element
     */
    public java.lang.String getTrnKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNKEY$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnKey" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC16Type xgetTrnKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC16Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC16Type)get_store().find_element_user(TRNKEY$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrnKey" element
     */
    public boolean isSetTrnKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNKEY$4) != 0;
        }
    }
    
    /**
     * Sets the "TrnKey" element
     */
    public void setTrnKey(java.lang.String trnKey)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNKEY$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNKEY$4);
            }
            target.setStringValue(trnKey);
        }
    }
    
    /**
     * Sets (as xml) the "TrnKey" element
     */
    public void xsetTrnKey(com.cibeg.www.esb.common.v5_0.simpletypes.NC16Type trnKey)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC16Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC16Type)get_store().find_element_user(TRNKEY$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC16Type)get_store().add_element_user(TRNKEY$4);
            }
            target.set(trnKey);
        }
    }
    
    /**
     * Unsets the "TrnKey" element
     */
    public void unsetTrnKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNKEY$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDIDENT$6, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(CARDIDENT$6, 0);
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
            return get_store().count_elements(CARDIDENT$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDIDENT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDIDENT$6);
            }
            target.setStringValue(cardIdent);
        }
    }
    
    /**
     * Sets (as xml) the "CardIdent" element
     */
    public void xsetCardIdent(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type cardIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(CARDIDENT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().add_element_user(CARDIDENT$6);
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
            get_store().remove_element(CARDIDENT$6, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTYPE$8, 0);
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
    public com.cibeg.www.esb.common.v5_0.enums.TransactionTypeOpenEnumType xgetTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$8, 0);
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
            return get_store().count_elements(TRNTYPE$8) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTYPE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNTYPE$8);
            }
            target.setStringValue(trnType);
        }
    }
    
    /**
     * Sets (as xml) the "TrnType" element
     */
    public void xsetTrnType(com.cibeg.www.esb.common.v5_0.enums.TransactionTypeOpenEnumType trnType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.TransactionTypeOpenEnumType)get_store().add_element_user(TRNTYPE$8);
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
            get_store().remove_element(TRNTYPE$8, 0);
        }
    }
    
    /**
     * Gets the "TransferType" element
     */
    public java.lang.String getTransferType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERTYPE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TransferType" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC11Type xgetTransferType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC11Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC11Type)get_store().find_element_user(TRANSFERTYPE$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "TransferType" element
     */
    public boolean isSetTransferType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRANSFERTYPE$10) != 0;
        }
    }
    
    /**
     * Sets the "TransferType" element
     */
    public void setTransferType(java.lang.String transferType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERTYPE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRANSFERTYPE$10);
            }
            target.setStringValue(transferType);
        }
    }
    
    /**
     * Sets (as xml) the "TransferType" element
     */
    public void xsetTransferType(com.cibeg.www.esb.common.v5_0.simpletypes.NC11Type transferType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC11Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC11Type)get_store().find_element_user(TRANSFERTYPE$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC11Type)get_store().add_element_user(TRANSFERTYPE$10);
            }
            target.set(transferType);
        }
    }
    
    /**
     * Unsets the "TransferType" element
     */
    public void unsetTransferType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRANSFERTYPE$10, 0);
        }
    }
    
    /**
     * Gets the "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType)get_store().find_element_user(CURAMT$12, 0);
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
            return get_store().count_elements(CURAMT$12) != 0;
        }
    }
    
    /**
     * Sets the "CurAmt" element
     */
    public void setCurAmt(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType curAmt)
    {
        generatedSetterHelperImpl(curAmt, CURAMT$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType)get_store().add_element_user(CURAMT$12);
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
            get_store().remove_element(CURAMT$12, 0);
        }
    }
    
    /**
     * Gets the "DebitCredit" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.DebitCreditEnumType.Enum getDebitCredit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEBITCREDIT$14, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v5_0.enums.DebitCreditEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "DebitCredit" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.DebitCreditEnumType xgetDebitCredit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.DebitCreditEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.DebitCreditEnumType)get_store().find_element_user(DEBITCREDIT$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "DebitCredit" element
     */
    public boolean isSetDebitCredit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DEBITCREDIT$14) != 0;
        }
    }
    
    /**
     * Sets the "DebitCredit" element
     */
    public void setDebitCredit(com.cibeg.www.esb.common.v5_0.enums.DebitCreditEnumType.Enum debitCredit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEBITCREDIT$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DEBITCREDIT$14);
            }
            target.setEnumValue(debitCredit);
        }
    }
    
    /**
     * Sets (as xml) the "DebitCredit" element
     */
    public void xsetDebitCredit(com.cibeg.www.esb.common.v5_0.enums.DebitCreditEnumType debitCredit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.DebitCreditEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.DebitCreditEnumType)get_store().find_element_user(DEBITCREDIT$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.DebitCreditEnumType)get_store().add_element_user(DEBITCREDIT$14);
            }
            target.set(debitCredit);
        }
    }
    
    /**
     * Unsets the "DebitCredit" element
     */
    public void unsetDebitCredit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DEBITCREDIT$14, 0);
        }
    }
    
    /**
     * Gets the "AvailBal" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getAvailBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType)get_store().find_element_user(AVAILBAL$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AvailBal" element
     */
    public boolean isSetAvailBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AVAILBAL$16) != 0;
        }
    }
    
    /**
     * Sets the "AvailBal" element
     */
    public void setAvailBal(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType availBal)
    {
        generatedSetterHelperImpl(availBal, AVAILBAL$16, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AvailBal" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewAvailBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType)get_store().add_element_user(AVAILBAL$16);
            return target;
        }
    }
    
    /**
     * Unsets the "AvailBal" element
     */
    public void unsetAvailBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AVAILBAL$16, 0);
        }
    }
    
    /**
     * Gets the "AthCode" element
     */
    public java.lang.String getAthCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ATHCODE$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AthCode" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetAthCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(ATHCODE$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "AthCode" element
     */
    public boolean isSetAthCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ATHCODE$18) != 0;
        }
    }
    
    /**
     * Sets the "AthCode" element
     */
    public void setAthCode(java.lang.String athCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ATHCODE$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ATHCODE$18);
            }
            target.setStringValue(athCode);
        }
    }
    
    /**
     * Sets (as xml) the "AthCode" element
     */
    public void xsetAthCode(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type athCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(ATHCODE$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().add_element_user(ATHCODE$18);
            }
            target.set(athCode);
        }
    }
    
    /**
     * Unsets the "AthCode" element
     */
    public void unsetAthCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ATHCODE$18, 0);
        }
    }
    
    /**
     * Gets the "NumOfUpdates" element
     */
    public long getNumOfUpdates()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMOFUPDATES$20, 0);
            if (target == null)
            {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    /**
     * Gets (as xml) the "NumOfUpdates" element
     */
    public org.apache.xmlbeans.XmlLong xgetNumOfUpdates()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(NUMOFUPDATES$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "NumOfUpdates" element
     */
    public boolean isSetNumOfUpdates()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NUMOFUPDATES$20) != 0;
        }
    }
    
    /**
     * Sets the "NumOfUpdates" element
     */
    public void setNumOfUpdates(long numOfUpdates)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMOFUPDATES$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NUMOFUPDATES$20);
            }
            target.setLongValue(numOfUpdates);
        }
    }
    
    /**
     * Sets (as xml) the "NumOfUpdates" element
     */
    public void xsetNumOfUpdates(org.apache.xmlbeans.XmlLong numOfUpdates)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(NUMOFUPDATES$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(NUMOFUPDATES$20);
            }
            target.set(numOfUpdates);
        }
    }
    
    /**
     * Unsets the "NumOfUpdates" element
     */
    public void unsetNumOfUpdates()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NUMOFUPDATES$20, 0);
        }
    }
    
    /**
     * Gets the "NetworkTrnData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.transactions.NetworkTrnDataType getNetworkTrnData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.transactions.NetworkTrnDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.transactions.NetworkTrnDataType)get_store().find_element_user(NETWORKTRNDATA$22, 0);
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
            return get_store().count_elements(NETWORKTRNDATA$22) != 0;
        }
    }
    
    /**
     * Sets the "NetworkTrnData" element
     */
    public void setNetworkTrnData(com.cibeg.www.esb.financial.objects.v5_0.transactions.NetworkTrnDataType networkTrnData)
    {
        generatedSetterHelperImpl(networkTrnData, NETWORKTRNDATA$22, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "NetworkTrnData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.transactions.NetworkTrnDataType addNewNetworkTrnData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.transactions.NetworkTrnDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.transactions.NetworkTrnDataType)get_store().add_element_user(NETWORKTRNDATA$22);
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
            get_store().remove_element(NETWORKTRNDATA$22, 0);
        }
    }
    
    /**
     * Gets array of all "PointOfServiceData" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.PointOfServiceDataType[] getPointOfServiceDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(POINTOFSERVICEDATA$24, targetList);
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.PointOfServiceDataType[] result = new com.cibeg.www.esb.financial.objects.v5_0.commontypes.PointOfServiceDataType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "PointOfServiceData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.PointOfServiceDataType getPointOfServiceDataArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.PointOfServiceDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.PointOfServiceDataType)get_store().find_element_user(POINTOFSERVICEDATA$24, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PointOfServiceData" element
     */
    public int sizeOfPointOfServiceDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POINTOFSERVICEDATA$24);
        }
    }
    
    /**
     * Sets array of all "PointOfServiceData" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setPointOfServiceDataArray(com.cibeg.www.esb.financial.objects.v5_0.commontypes.PointOfServiceDataType[] pointOfServiceDataArray)
    {
        check_orphaned();
        arraySetterHelper(pointOfServiceDataArray, POINTOFSERVICEDATA$24);
    }
    
    /**
     * Sets ith "PointOfServiceData" element
     */
    public void setPointOfServiceDataArray(int i, com.cibeg.www.esb.financial.objects.v5_0.commontypes.PointOfServiceDataType pointOfServiceData)
    {
        generatedSetterHelperImpl(pointOfServiceData, POINTOFSERVICEDATA$24, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PointOfServiceData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.PointOfServiceDataType insertNewPointOfServiceData(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.PointOfServiceDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.PointOfServiceDataType)get_store().insert_element_user(POINTOFSERVICEDATA$24, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PointOfServiceData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.PointOfServiceDataType addNewPointOfServiceData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.PointOfServiceDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.PointOfServiceDataType)get_store().add_element_user(POINTOFSERVICEDATA$24);
            return target;
        }
    }
    
    /**
     * Removes the ith "PointOfServiceData" element
     */
    public void removePointOfServiceData(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POINTOFSERVICEDATA$24, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHID$26, 0);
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
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.BranchIdType xgetBranchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.BranchIdType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.BranchIdType)get_store().find_element_user(BRANCHID$26, 0);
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
            return get_store().count_elements(BRANCHID$26) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHID$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHID$26);
            }
            target.setStringValue(branchId);
        }
    }
    
    /**
     * Sets (as xml) the "BranchId" element
     */
    public void xsetBranchId(com.cibeg.www.esb.financial.objects.v5_0.commontypes.BranchIdType branchId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.BranchIdType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.BranchIdType)get_store().find_element_user(BRANCHID$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.BranchIdType)get_store().add_element_user(BRANCHID$26);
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
            get_store().remove_element(BRANCHID$26, 0);
        }
    }
}
