/*
 * XML Type:  TrnInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/transactions
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.transactions.impl;
/**
 * An XML TrnInfoType(@http://www.cibeg.com/esb/financial/objects/v2.0/transactions).
 *
 * This is a complex type.
 */
public class TrnInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnInfoType
{
    
    public TrnInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRNREF$0 = 
        new javax.xml.namespace.QName("", "TrnRef");
    private static final javax.xml.namespace.QName TRNTYPE$2 = 
        new javax.xml.namespace.QName("", "TrnType");
    private static final javax.xml.namespace.QName BOOKDT$4 = 
        new javax.xml.namespace.QName("", "BookDt");
    private static final javax.xml.namespace.QName VALUEDT$6 = 
        new javax.xml.namespace.QName("", "ValueDt");
    private static final javax.xml.namespace.QName MEMO$8 = 
        new javax.xml.namespace.QName("", "Memo");
    private static final javax.xml.namespace.QName EXCHRATE$10 = 
        new javax.xml.namespace.QName("", "ExchRate");
    private static final javax.xml.namespace.QName BILLREFTEXT$12 = 
        new javax.xml.namespace.QName("", "BillRefText");
    
    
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.C25Type xgetTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C25Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C25Type)get_store().find_element_user(TRNREF$0, 0);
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
    public void xsetTrnRef(com.cibeg.www.esb.common.v2_0.simpletypes.C25Type trnRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C25Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C25Type)get_store().find_element_user(TRNREF$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C25Type)get_store().add_element_user(TRNREF$0);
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
     * Gets the "TrnType" element
     */
    public java.lang.String getTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTYPE$2, 0);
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
    public com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType xgetTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$2, 0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTYPE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNTYPE$2);
            }
            target.setStringValue(trnType);
        }
    }
    
    /**
     * Sets (as xml) the "TrnType" element
     */
    public void xsetTrnType(com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType trnType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType)get_store().add_element_user(TRNTYPE$2);
            }
            target.set(trnType);
        }
    }
    
    /**
     * Gets the "BookDt" element
     */
    public java.util.Calendar getBookDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BOOKDT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "BookDt" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetBookDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(BOOKDT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "BookDt" element
     */
    public boolean isSetBookDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BOOKDT$4) != 0;
        }
    }
    
    /**
     * Sets the "BookDt" element
     */
    public void setBookDt(java.util.Calendar bookDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BOOKDT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BOOKDT$4);
            }
            target.setCalendarValue(bookDt);
        }
    }
    
    /**
     * Sets (as xml) the "BookDt" element
     */
    public void xsetBookDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType bookDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(BOOKDT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(BOOKDT$4);
            }
            target.set(bookDt);
        }
    }
    
    /**
     * Unsets the "BookDt" element
     */
    public void unsetBookDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BOOKDT$4, 0);
        }
    }
    
    /**
     * Gets the "ValueDt" element
     */
    public java.util.Calendar getValueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ValueDt" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetValueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(VALUEDT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ValueDt" element
     */
    public boolean isSetValueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(VALUEDT$6) != 0;
        }
    }
    
    /**
     * Sets the "ValueDt" element
     */
    public void setValueDt(java.util.Calendar valueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VALUEDT$6);
            }
            target.setCalendarValue(valueDt);
        }
    }
    
    /**
     * Sets (as xml) the "ValueDt" element
     */
    public void xsetValueDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType valueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(VALUEDT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(VALUEDT$6);
            }
            target.set(valueDt);
        }
    }
    
    /**
     * Unsets the "ValueDt" element
     */
    public void unsetValueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(VALUEDT$6, 0);
        }
    }
    
    /**
     * Gets the "Memo" element
     */
    public java.lang.String getMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Memo" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type xgetMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type)get_store().find_element_user(MEMO$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "Memo" element
     */
    public boolean isSetMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MEMO$8) != 0;
        }
    }
    
    /**
     * Sets the "Memo" element
     */
    public void setMemo(java.lang.String memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMO$8);
            }
            target.setStringValue(memo);
        }
    }
    
    /**
     * Sets (as xml) the "Memo" element
     */
    public void xsetMemo(com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type)get_store().find_element_user(MEMO$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type)get_store().add_element_user(MEMO$8);
            }
            target.set(memo);
        }
    }
    
    /**
     * Unsets the "Memo" element
     */
    public void unsetMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MEMO$8, 0);
        }
    }
    
    /**
     * Gets the "ExchRate" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExchangeRateType getExchRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExchangeRateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExchangeRateType)get_store().find_element_user(EXCHRATE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ExchRate" element
     */
    public boolean isSetExchRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EXCHRATE$10) != 0;
        }
    }
    
    /**
     * Sets the "ExchRate" element
     */
    public void setExchRate(com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExchangeRateType exchRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExchangeRateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExchangeRateType)get_store().find_element_user(EXCHRATE$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExchangeRateType)get_store().add_element_user(EXCHRATE$10);
            }
            target.set(exchRate);
        }
    }
    
    /**
     * Appends and returns a new empty "ExchRate" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExchangeRateType addNewExchRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExchangeRateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExchangeRateType)get_store().add_element_user(EXCHRATE$10);
            return target;
        }
    }
    
    /**
     * Unsets the "ExchRate" element
     */
    public void unsetExchRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EXCHRATE$10, 0);
        }
    }
    
    /**
     * Gets the "BillRefText" element
     */
    public java.lang.String getBillRefText()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BILLREFTEXT$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BillRefText" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C80Type xgetBillRefText()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C80Type)get_store().find_element_user(BILLREFTEXT$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "BillRefText" element
     */
    public boolean isSetBillRefText()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BILLREFTEXT$12) != 0;
        }
    }
    
    /**
     * Sets the "BillRefText" element
     */
    public void setBillRefText(java.lang.String billRefText)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BILLREFTEXT$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BILLREFTEXT$12);
            }
            target.setStringValue(billRefText);
        }
    }
    
    /**
     * Sets (as xml) the "BillRefText" element
     */
    public void xsetBillRefText(com.cibeg.www.esb.common.v2_0.simpletypes.C80Type billRefText)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C80Type)get_store().find_element_user(BILLREFTEXT$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C80Type)get_store().add_element_user(BILLREFTEXT$12);
            }
            target.set(billRefText);
        }
    }
    
    /**
     * Unsets the "BillRefText" element
     */
    public void unsetBillRefText()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BILLREFTEXT$12, 0);
        }
    }
}
