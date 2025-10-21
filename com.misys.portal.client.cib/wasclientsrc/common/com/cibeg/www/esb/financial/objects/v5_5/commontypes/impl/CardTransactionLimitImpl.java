/*
 * XML Type:  CardTransactionLimit
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.commontypes.impl;
/**
 * An XML CardTransactionLimit(@http://www.cibeg.com/esb/financial/objects/v5.5/commontypes).
 *
 * This is a complex type.
 */
public class CardTransactionLimitImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit
{
    private static final long serialVersionUID = 1L;
    
    public CardTransactionLimitImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRNTYPE$0 = 
        new javax.xml.namespace.QName("", "TrnType");
    private static final javax.xml.namespace.QName TRNSRC$2 = 
        new javax.xml.namespace.QName("", "TrnSrc");
    private static final javax.xml.namespace.QName TRNSUBTYPE$4 = 
        new javax.xml.namespace.QName("", "TrnSubType");
    private static final javax.xml.namespace.QName ACCTTRNUSE$6 = 
        new javax.xml.namespace.QName("", "AcctTrnUse");
    private static final javax.xml.namespace.QName LIMITTYPE$8 = 
        new javax.xml.namespace.QName("", "LimitType");
    private static final javax.xml.namespace.QName CURAMT$10 = 
        new javax.xml.namespace.QName("", "CurAmt");
    private static final javax.xml.namespace.QName LIMITCOUNT$12 = 
        new javax.xml.namespace.QName("", "LimitCount");
    
    
    /**
     * Gets the "TrnType" element
     */
    public java.lang.String getTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTYPE$0, 0);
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
    public com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType xgetTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$0, 0);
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
            return get_store().count_elements(TRNTYPE$0) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNTYPE$0);
            }
            target.setStringValue(trnType);
        }
    }
    
    /**
     * Sets (as xml) the "TrnType" element
     */
    public void xsetTrnType(com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType trnType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType)get_store().add_element_user(TRNTYPE$0);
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
            get_store().remove_element(TRNTYPE$0, 0);
        }
    }
    
    /**
     * Gets the "TrnSrc" element
     */
    public java.lang.String getTrnSrc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNSRC$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnSrc" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.TransactionSourceOpenEnumType xgetTrnSrc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.TransactionSourceOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.TransactionSourceOpenEnumType)get_store().find_element_user(TRNSRC$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrnSrc" element
     */
    public boolean isSetTrnSrc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNSRC$2) != 0;
        }
    }
    
    /**
     * Sets the "TrnSrc" element
     */
    public void setTrnSrc(java.lang.String trnSrc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNSRC$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNSRC$2);
            }
            target.setStringValue(trnSrc);
        }
    }
    
    /**
     * Sets (as xml) the "TrnSrc" element
     */
    public void xsetTrnSrc(com.cibeg.www.esb.common.v5_5.enums.TransactionSourceOpenEnumType trnSrc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.TransactionSourceOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.TransactionSourceOpenEnumType)get_store().find_element_user(TRNSRC$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.TransactionSourceOpenEnumType)get_store().add_element_user(TRNSRC$2);
            }
            target.set(trnSrc);
        }
    }
    
    /**
     * Unsets the "TrnSrc" element
     */
    public void unsetTrnSrc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNSRC$2, 0);
        }
    }
    
    /**
     * Gets the "TrnSubType" element
     */
    public java.lang.String getTrnSubType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNSUBTYPE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnSubType" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type xgetTrnSubType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type)get_store().find_element_user(TRNSUBTYPE$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "TrnSubType" element
     */
    public void setTrnSubType(java.lang.String trnSubType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNSUBTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNSUBTYPE$4);
            }
            target.setStringValue(trnSubType);
        }
    }
    
    /**
     * Sets (as xml) the "TrnSubType" element
     */
    public void xsetTrnSubType(com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type trnSubType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type)get_store().find_element_user(TRNSUBTYPE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type)get_store().add_element_user(TRNSUBTYPE$4);
            }
            target.set(trnSubType);
        }
    }
    
    /**
     * Gets the "AcctTrnUse" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.AccountTransactionUseEnumType.Enum getAcctTrnUse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTRNUSE$6, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v5_5.enums.AccountTransactionUseEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctTrnUse" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.AccountTransactionUseEnumType xgetAcctTrnUse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.AccountTransactionUseEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.AccountTransactionUseEnumType)get_store().find_element_user(ACCTTRNUSE$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AcctTrnUse" element
     */
    public void setAcctTrnUse(com.cibeg.www.esb.common.v5_5.enums.AccountTransactionUseEnumType.Enum acctTrnUse)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTRNUSE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTTRNUSE$6);
            }
            target.setEnumValue(acctTrnUse);
        }
    }
    
    /**
     * Sets (as xml) the "AcctTrnUse" element
     */
    public void xsetAcctTrnUse(com.cibeg.www.esb.common.v5_5.enums.AccountTransactionUseEnumType acctTrnUse)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.AccountTransactionUseEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.AccountTransactionUseEnumType)get_store().find_element_user(ACCTTRNUSE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.AccountTransactionUseEnumType)get_store().add_element_user(ACCTTRNUSE$6);
            }
            target.set(acctTrnUse);
        }
    }
    
    /**
     * Gets the "LimitType" element
     */
    public java.lang.String getLimitType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIMITTYPE$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LimitType" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.LimitTypeOpenEnumType xgetLimitType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.LimitTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.LimitTypeOpenEnumType)get_store().find_element_user(LIMITTYPE$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "LimitType" element
     */
    public boolean isSetLimitType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LIMITTYPE$8) != 0;
        }
    }
    
    /**
     * Sets the "LimitType" element
     */
    public void setLimitType(java.lang.String limitType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIMITTYPE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LIMITTYPE$8);
            }
            target.setStringValue(limitType);
        }
    }
    
    /**
     * Sets (as xml) the "LimitType" element
     */
    public void xsetLimitType(com.cibeg.www.esb.common.v5_5.enums.LimitTypeOpenEnumType limitType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.LimitTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.LimitTypeOpenEnumType)get_store().find_element_user(LIMITTYPE$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.LimitTypeOpenEnumType)get_store().add_element_user(LIMITTYPE$8);
            }
            target.set(limitType);
        }
    }
    
    /**
     * Unsets the "LimitType" element
     */
    public void unsetLimitType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LIMITTYPE$8, 0);
        }
    }
    
    /**
     * Gets the "CurAmt" element
     */
    public java.lang.String getCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURAMT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CurAmt" element
     */
    public org.apache.xmlbeans.XmlString xgetCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CURAMT$10, 0);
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
            return get_store().count_elements(CURAMT$10) != 0;
        }
    }
    
    /**
     * Sets the "CurAmt" element
     */
    public void setCurAmt(java.lang.String curAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURAMT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURAMT$10);
            }
            target.setStringValue(curAmt);
        }
    }
    
    /**
     * Sets (as xml) the "CurAmt" element
     */
    public void xsetCurAmt(org.apache.xmlbeans.XmlString curAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CURAMT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CURAMT$10);
            }
            target.set(curAmt);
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
            get_store().remove_element(CURAMT$10, 0);
        }
    }
    
    /**
     * Gets the "LimitCount" element
     */
    public long getLimitCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIMITCOUNT$12, 0);
            if (target == null)
            {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    /**
     * Gets (as xml) the "LimitCount" element
     */
    public org.apache.xmlbeans.XmlLong xgetLimitCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(LIMITCOUNT$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "LimitCount" element
     */
    public boolean isSetLimitCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LIMITCOUNT$12) != 0;
        }
    }
    
    /**
     * Sets the "LimitCount" element
     */
    public void setLimitCount(long limitCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIMITCOUNT$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LIMITCOUNT$12);
            }
            target.setLongValue(limitCount);
        }
    }
    
    /**
     * Sets (as xml) the "LimitCount" element
     */
    public void xsetLimitCount(org.apache.xmlbeans.XmlLong limitCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(LIMITCOUNT$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(LIMITCOUNT$12);
            }
            target.set(limitCount);
        }
    }
    
    /**
     * Unsets the "LimitCount" element
     */
    public void unsetLimitCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LIMITCOUNT$12, 0);
        }
    }
}
