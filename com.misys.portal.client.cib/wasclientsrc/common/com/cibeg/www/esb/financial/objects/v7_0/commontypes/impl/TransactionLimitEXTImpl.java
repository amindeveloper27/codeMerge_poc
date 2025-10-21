/*
 * XML Type:  TransactionLimitEXT
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimitEXT
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.commontypes.impl;
/**
 * An XML TransactionLimitEXT(@http://www.cibeg.com/esb/financial/objects/v7.0/commontypes).
 *
 * This is a complex type.
 */
public class TransactionLimitEXTImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimitEXT
{
    private static final long serialVersionUID = 1L;
    
    public TransactionLimitEXTImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRNTYPE$0 = 
        new javax.xml.namespace.QName("", "TrnType");
    private static final javax.xml.namespace.QName TRNSUBTYPE$2 = 
        new javax.xml.namespace.QName("", "TrnSubType");
    private static final javax.xml.namespace.QName TRNSRC$4 = 
        new javax.xml.namespace.QName("", "TrnSrc");
    private static final javax.xml.namespace.QName LIMITTYPE$6 = 
        new javax.xml.namespace.QName("", "LimitType");
    private static final javax.xml.namespace.QName CURAMT$8 = 
        new javax.xml.namespace.QName("", "CurAmt");
    private static final javax.xml.namespace.QName LIMITCOUNT$10 = 
        new javax.xml.namespace.QName("", "LimitCount");
    private static final javax.xml.namespace.QName LIMITMEMO$12 = 
        new javax.xml.namespace.QName("", "LimitMemo");
    private static final javax.xml.namespace.QName LIMITMEMOLIST$14 = 
        new javax.xml.namespace.QName("", "LimitMemolist");
    private static final javax.xml.namespace.QName EXPDT$16 = 
        new javax.xml.namespace.QName("", "ExpDt");
    
    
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
    public com.cibeg.www.esb.common.v7_0.enums.TransactionTypeOpenEnumType xgetTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$0, 0);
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
    public void xsetTrnType(com.cibeg.www.esb.common.v7_0.enums.TransactionTypeOpenEnumType trnType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.TransactionTypeOpenEnumType)get_store().add_element_user(TRNTYPE$0);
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
     * Gets the "TrnSubType" element
     */
    public java.lang.String getTrnSubType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNSUBTYPE$2, 0);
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type xgetTrnSubType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().find_element_user(TRNSUBTYPE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrnSubType" element
     */
    public boolean isSetTrnSubType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNSUBTYPE$2) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNSUBTYPE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNSUBTYPE$2);
            }
            target.setStringValue(trnSubType);
        }
    }
    
    /**
     * Sets (as xml) the "TrnSubType" element
     */
    public void xsetTrnSubType(com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type trnSubType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().find_element_user(TRNSUBTYPE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().add_element_user(TRNSUBTYPE$2);
            }
            target.set(trnSubType);
        }
    }
    
    /**
     * Unsets the "TrnSubType" element
     */
    public void unsetTrnSubType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNSUBTYPE$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNSRC$4, 0);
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
    public com.cibeg.www.esb.common.v7_0.enums.TransactionSourceOpenEnumType xgetTrnSrc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.TransactionSourceOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.TransactionSourceOpenEnumType)get_store().find_element_user(TRNSRC$4, 0);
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
            return get_store().count_elements(TRNSRC$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNSRC$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNSRC$4);
            }
            target.setStringValue(trnSrc);
        }
    }
    
    /**
     * Sets (as xml) the "TrnSrc" element
     */
    public void xsetTrnSrc(com.cibeg.www.esb.common.v7_0.enums.TransactionSourceOpenEnumType trnSrc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.TransactionSourceOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.TransactionSourceOpenEnumType)get_store().find_element_user(TRNSRC$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.TransactionSourceOpenEnumType)get_store().add_element_user(TRNSRC$4);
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
            get_store().remove_element(TRNSRC$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIMITTYPE$6, 0);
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
    public com.cibeg.www.esb.common.v7_0.enums.LimitTypeOpenEnumType xgetLimitType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.LimitTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.LimitTypeOpenEnumType)get_store().find_element_user(LIMITTYPE$6, 0);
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
            return get_store().count_elements(LIMITTYPE$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIMITTYPE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LIMITTYPE$6);
            }
            target.setStringValue(limitType);
        }
    }
    
    /**
     * Sets (as xml) the "LimitType" element
     */
    public void xsetLimitType(com.cibeg.www.esb.common.v7_0.enums.LimitTypeOpenEnumType limitType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.LimitTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.LimitTypeOpenEnumType)get_store().find_element_user(LIMITTYPE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.LimitTypeOpenEnumType)get_store().add_element_user(LIMITTYPE$6);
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
            get_store().remove_element(LIMITTYPE$6, 0);
        }
    }
    
    /**
     * Gets the "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(CURAMT$8, 0);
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
            return get_store().count_elements(CURAMT$8) != 0;
        }
    }
    
    /**
     * Sets the "CurAmt" element
     */
    public void setCurAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType curAmt)
    {
        generatedSetterHelperImpl(curAmt, CURAMT$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(CURAMT$8);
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
            get_store().remove_element(CURAMT$8, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIMITCOUNT$10, 0);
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
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(LIMITCOUNT$10, 0);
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
            return get_store().count_elements(LIMITCOUNT$10) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIMITCOUNT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LIMITCOUNT$10);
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
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(LIMITCOUNT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(LIMITCOUNT$10);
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
            get_store().remove_element(LIMITCOUNT$10, 0);
        }
    }
    
    /**
     * Gets the "LimitMemo" element
     */
    public java.lang.String getLimitMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIMITMEMO$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LimitMemo" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type xgetLimitMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type)get_store().find_element_user(LIMITMEMO$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "LimitMemo" element
     */
    public boolean isSetLimitMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LIMITMEMO$12) != 0;
        }
    }
    
    /**
     * Sets the "LimitMemo" element
     */
    public void setLimitMemo(java.lang.String limitMemo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIMITMEMO$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LIMITMEMO$12);
            }
            target.setStringValue(limitMemo);
        }
    }
    
    /**
     * Sets (as xml) the "LimitMemo" element
     */
    public void xsetLimitMemo(com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type limitMemo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type)get_store().find_element_user(LIMITMEMO$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type)get_store().add_element_user(LIMITMEMO$12);
            }
            target.set(limitMemo);
        }
    }
    
    /**
     * Unsets the "LimitMemo" element
     */
    public void unsetLimitMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LIMITMEMO$12, 0);
        }
    }
    
    /**
     * Gets the "LimitMemolist" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.LimitMemoListType getLimitMemolist()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.LimitMemoListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.LimitMemoListType)get_store().find_element_user(LIMITMEMOLIST$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LimitMemolist" element
     */
    public boolean isSetLimitMemolist()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LIMITMEMOLIST$14) != 0;
        }
    }
    
    /**
     * Sets the "LimitMemolist" element
     */
    public void setLimitMemolist(com.cibeg.www.esb.financial.objects.v7_0.commontypes.LimitMemoListType limitMemolist)
    {
        generatedSetterHelperImpl(limitMemolist, LIMITMEMOLIST$14, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LimitMemolist" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.LimitMemoListType addNewLimitMemolist()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.LimitMemoListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.LimitMemoListType)get_store().add_element_user(LIMITMEMOLIST$14);
            return target;
        }
    }
    
    /**
     * Unsets the "LimitMemolist" element
     */
    public void unsetLimitMemolist()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LIMITMEMOLIST$14, 0);
        }
    }
    
    /**
     * Gets the "ExpDt" element
     */
    public java.util.Calendar getExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPDT$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ExpDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(EXPDT$16, 0);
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
            return get_store().count_elements(EXPDT$16) != 0;
        }
    }
    
    /**
     * Sets the "ExpDt" element
     */
    public void setExpDt(java.util.Calendar expDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPDT$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPDT$16);
            }
            target.setCalendarValue(expDt);
        }
    }
    
    /**
     * Sets (as xml) the "ExpDt" element
     */
    public void xsetExpDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType expDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(EXPDT$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(EXPDT$16);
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
            get_store().remove_element(EXPDT$16, 0);
        }
    }
}
