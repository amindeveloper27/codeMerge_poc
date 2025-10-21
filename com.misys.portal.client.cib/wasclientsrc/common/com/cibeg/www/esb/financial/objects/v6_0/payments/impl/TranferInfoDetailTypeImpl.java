/*
 * XML Type:  TranferInfoDetailType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.payments.TranferInfoDetailType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.payments.impl;
/**
 * An XML TranferInfoDetailType(@http://www.cibeg.com/esb/financial/objects/v6.0/payments).
 *
 * This is a complex type.
 */
public class TranferInfoDetailTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.payments.TranferInfoDetailType
{
    private static final long serialVersionUID = 1L;
    
    public TranferInfoDetailTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRNTYPE$0 = 
        new javax.xml.namespace.QName("", "TrnType");
    private static final javax.xml.namespace.QName DEBITDT$2 = 
        new javax.xml.namespace.QName("", "DebitDt");
    private static final javax.xml.namespace.QName DEBITINFO$4 = 
        new javax.xml.namespace.QName("", "DebitInfo");
    private static final javax.xml.namespace.QName CREDITINFO$6 = 
        new javax.xml.namespace.QName("", "CreditInfo");
    private static final javax.xml.namespace.QName CREDITDT$8 = 
        new javax.xml.namespace.QName("", "CreditDt");
    private static final javax.xml.namespace.QName DUEDT$10 = 
        new javax.xml.namespace.QName("", "DueDt");
    private static final javax.xml.namespace.QName CURRENCYNO$12 = 
        new javax.xml.namespace.QName("", "CurrencyNo");
    private static final javax.xml.namespace.QName CURAMT$14 = 
        new javax.xml.namespace.QName("", "CurAmt");
    private static final javax.xml.namespace.QName AMTTYPE$16 = 
        new javax.xml.namespace.QName("", "AmtType");
    private static final javax.xml.namespace.QName NUMOFUPDATES$18 = 
        new javax.xml.namespace.QName("", "NumOfUpdates");
    private static final javax.xml.namespace.QName POSTEDDT$20 = 
        new javax.xml.namespace.QName("", "PostedDt");
    private static final javax.xml.namespace.QName BRANCH$22 = 
        new javax.xml.namespace.QName("", "Branch");
    private static final javax.xml.namespace.QName PMTINSTRUCTION$24 = 
        new javax.xml.namespace.QName("", "PmtInstruction");
    private static final javax.xml.namespace.QName PROFITCENTER$26 = 
        new javax.xml.namespace.QName("", "ProfitCenter");
    private static final javax.xml.namespace.QName CATEGORY$28 = 
        new javax.xml.namespace.QName("", "Category");
    private static final javax.xml.namespace.QName UTIL$30 = 
        new javax.xml.namespace.QName("", "UTIL");
    private static final javax.xml.namespace.QName BILLREF$32 = 
        new javax.xml.namespace.QName("", "BillRef");
    private static final javax.xml.namespace.QName CHARGE$34 = 
        new javax.xml.namespace.QName("", "Charge");
    private static final javax.xml.namespace.QName CONTROLS$36 = 
        new javax.xml.namespace.QName("", "Controls");
    
    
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
    public com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType xgetTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$0, 0);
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
    public void xsetTrnType(com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType trnType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType)get_store().add_element_user(TRNTYPE$0);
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
     * Gets the "DebitDt" element
     */
    public java.util.Calendar getDebitDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEBITDT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "DebitDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetDebitDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(DEBITDT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "DebitDt" element
     */
    public boolean isSetDebitDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DEBITDT$2) != 0;
        }
    }
    
    /**
     * Sets the "DebitDt" element
     */
    public void setDebitDt(java.util.Calendar debitDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEBITDT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DEBITDT$2);
            }
            target.setCalendarValue(debitDt);
        }
    }
    
    /**
     * Sets (as xml) the "DebitDt" element
     */
    public void xsetDebitDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType debitDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(DEBITDT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(DEBITDT$2);
            }
            target.set(debitDt);
        }
    }
    
    /**
     * Unsets the "DebitDt" element
     */
    public void unsetDebitDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DEBITDT$2, 0);
        }
    }
    
    /**
     * Gets the "DebitInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.DebitInfoType getDebitInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.DebitInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.DebitInfoType)get_store().find_element_user(DEBITINFO$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "DebitInfo" element
     */
    public void setDebitInfo(com.cibeg.www.esb.financial.objects.v6_0.payments.DebitInfoType debitInfo)
    {
        generatedSetterHelperImpl(debitInfo, DEBITINFO$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "DebitInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.DebitInfoType addNewDebitInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.DebitInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.DebitInfoType)get_store().add_element_user(DEBITINFO$4);
            return target;
        }
    }
    
    /**
     * Gets the "CreditInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.CreditInfoType getCreditInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.CreditInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.CreditInfoType)get_store().find_element_user(CREDITINFO$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CreditInfo" element
     */
    public void setCreditInfo(com.cibeg.www.esb.financial.objects.v6_0.payments.CreditInfoType creditInfo)
    {
        generatedSetterHelperImpl(creditInfo, CREDITINFO$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CreditInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.CreditInfoType addNewCreditInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.CreditInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.CreditInfoType)get_store().add_element_user(CREDITINFO$6);
            return target;
        }
    }
    
    /**
     * Gets the "CreditDt" element
     */
    public java.util.Calendar getCreditDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITDT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "CreditDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetCreditDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(CREDITDT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "CreditDt" element
     */
    public boolean isSetCreditDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITDT$8) != 0;
        }
    }
    
    /**
     * Sets the "CreditDt" element
     */
    public void setCreditDt(java.util.Calendar creditDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITDT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CREDITDT$8);
            }
            target.setCalendarValue(creditDt);
        }
    }
    
    /**
     * Sets (as xml) the "CreditDt" element
     */
    public void xsetCreditDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType creditDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(CREDITDT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(CREDITDT$8);
            }
            target.set(creditDt);
        }
    }
    
    /**
     * Unsets the "CreditDt" element
     */
    public void unsetCreditDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITDT$8, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUEDT$10, 0);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(DUEDT$10, 0);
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
            return get_store().count_elements(DUEDT$10) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUEDT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DUEDT$10);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(DUEDT$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(DUEDT$10);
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
            get_store().remove_element(DUEDT$10, 0);
        }
    }
    
    /**
     * Gets the "CurrencyNo" element
     */
    public java.lang.String getCurrencyNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCYNO$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CurrencyNo" element
     */
    public org.apache.xmlbeans.XmlString xgetCurrencyNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CURRENCYNO$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "CurrencyNo" element
     */
    public boolean isSetCurrencyNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURRENCYNO$12) != 0;
        }
    }
    
    /**
     * Sets the "CurrencyNo" element
     */
    public void setCurrencyNo(java.lang.String currencyNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCYNO$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURRENCYNO$12);
            }
            target.setStringValue(currencyNo);
        }
    }
    
    /**
     * Sets (as xml) the "CurrencyNo" element
     */
    public void xsetCurrencyNo(org.apache.xmlbeans.XmlString currencyNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CURRENCYNO$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CURRENCYNO$12);
            }
            target.set(currencyNo);
        }
    }
    
    /**
     * Unsets the "CurrencyNo" element
     */
    public void unsetCurrencyNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURRENCYNO$12, 0);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(CURAMT$14, 0);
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
            return get_store().count_elements(CURAMT$14) != 0;
        }
    }
    
    /**
     * Sets the "CurAmt" element
     */
    public void setCurAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType curAmt)
    {
        generatedSetterHelperImpl(curAmt, CURAMT$14, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(CURAMT$14);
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
            get_store().remove_element(CURAMT$14, 0);
        }
    }
    
    /**
     * Gets the "AmtType" element
     */
    public java.lang.String getAmtType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMTTYPE$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AmtType" element
     */
    public org.apache.xmlbeans.XmlString xgetAmtType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AMTTYPE$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "AmtType" element
     */
    public boolean isSetAmtType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AMTTYPE$16) != 0;
        }
    }
    
    /**
     * Sets the "AmtType" element
     */
    public void setAmtType(java.lang.String amtType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMTTYPE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMTTYPE$16);
            }
            target.setStringValue(amtType);
        }
    }
    
    /**
     * Sets (as xml) the "AmtType" element
     */
    public void xsetAmtType(org.apache.xmlbeans.XmlString amtType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AMTTYPE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(AMTTYPE$16);
            }
            target.set(amtType);
        }
    }
    
    /**
     * Unsets the "AmtType" element
     */
    public void unsetAmtType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AMTTYPE$16, 0);
        }
    }
    
    /**
     * Gets the "NumOfUpdates" element
     */
    public java.lang.String getNumOfUpdates()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMOFUPDATES$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "NumOfUpdates" element
     */
    public org.apache.xmlbeans.XmlString xgetNumOfUpdates()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NUMOFUPDATES$18, 0);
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
            return get_store().count_elements(NUMOFUPDATES$18) != 0;
        }
    }
    
    /**
     * Sets the "NumOfUpdates" element
     */
    public void setNumOfUpdates(java.lang.String numOfUpdates)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMOFUPDATES$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NUMOFUPDATES$18);
            }
            target.setStringValue(numOfUpdates);
        }
    }
    
    /**
     * Sets (as xml) the "NumOfUpdates" element
     */
    public void xsetNumOfUpdates(org.apache.xmlbeans.XmlString numOfUpdates)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NUMOFUPDATES$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(NUMOFUPDATES$18);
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
            get_store().remove_element(NUMOFUPDATES$18, 0);
        }
    }
    
    /**
     * Gets the "PostedDt" element
     */
    public java.util.Calendar getPostedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTEDDT$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "PostedDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetPostedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(POSTEDDT$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "PostedDt" element
     */
    public boolean isSetPostedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POSTEDDT$20) != 0;
        }
    }
    
    /**
     * Sets the "PostedDt" element
     */
    public void setPostedDt(java.util.Calendar postedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTEDDT$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POSTEDDT$20);
            }
            target.setCalendarValue(postedDt);
        }
    }
    
    /**
     * Sets (as xml) the "PostedDt" element
     */
    public void xsetPostedDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType postedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(POSTEDDT$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(POSTEDDT$20);
            }
            target.set(postedDt);
        }
    }
    
    /**
     * Unsets the "PostedDt" element
     */
    public void unsetPostedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POSTEDDT$20, 0);
        }
    }
    
    /**
     * Gets the "Branch" element
     */
    public java.lang.String getBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCH$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Branch" element
     */
    public org.apache.xmlbeans.XmlString xgetBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCH$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "Branch" element
     */
    public boolean isSetBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRANCH$22) != 0;
        }
    }
    
    /**
     * Sets the "Branch" element
     */
    public void setBranch(java.lang.String branch)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCH$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCH$22);
            }
            target.setStringValue(branch);
        }
    }
    
    /**
     * Sets (as xml) the "Branch" element
     */
    public void xsetBranch(org.apache.xmlbeans.XmlString branch)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCH$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BRANCH$22);
            }
            target.set(branch);
        }
    }
    
    /**
     * Unsets the "Branch" element
     */
    public void unsetBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRANCH$22, 0);
        }
    }
    
    /**
     * Gets the "PmtInstruction" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.PmtInstructionType getPmtInstruction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.PmtInstructionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.PmtInstructionType)get_store().find_element_user(PMTINSTRUCTION$24, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PmtInstruction" element
     */
    public boolean isSetPmtInstruction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PMTINSTRUCTION$24) != 0;
        }
    }
    
    /**
     * Sets the "PmtInstruction" element
     */
    public void setPmtInstruction(com.cibeg.www.esb.financial.objects.v6_0.payments.PmtInstructionType pmtInstruction)
    {
        generatedSetterHelperImpl(pmtInstruction, PMTINSTRUCTION$24, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PmtInstruction" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.PmtInstructionType addNewPmtInstruction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.PmtInstructionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.PmtInstructionType)get_store().add_element_user(PMTINSTRUCTION$24);
            return target;
        }
    }
    
    /**
     * Unsets the "PmtInstruction" element
     */
    public void unsetPmtInstruction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PMTINSTRUCTION$24, 0);
        }
    }
    
    /**
     * Gets the "ProfitCenter" element
     */
    public java.lang.String getProfitCenter()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROFITCENTER$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProfitCenter" element
     */
    public org.apache.xmlbeans.XmlString xgetProfitCenter()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROFITCENTER$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "ProfitCenter" element
     */
    public boolean isSetProfitCenter()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PROFITCENTER$26) != 0;
        }
    }
    
    /**
     * Sets the "ProfitCenter" element
     */
    public void setProfitCenter(java.lang.String profitCenter)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROFITCENTER$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROFITCENTER$26);
            }
            target.setStringValue(profitCenter);
        }
    }
    
    /**
     * Sets (as xml) the "ProfitCenter" element
     */
    public void xsetProfitCenter(org.apache.xmlbeans.XmlString profitCenter)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROFITCENTER$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PROFITCENTER$26);
            }
            target.set(profitCenter);
        }
    }
    
    /**
     * Unsets the "ProfitCenter" element
     */
    public void unsetProfitCenter()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PROFITCENTER$26, 0);
        }
    }
    
    /**
     * Gets the "Category" element
     */
    public java.lang.String getCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CATEGORY$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Category" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C40Type xgetCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C40Type)get_store().find_element_user(CATEGORY$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "Category" element
     */
    public boolean isSetCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CATEGORY$28) != 0;
        }
    }
    
    /**
     * Sets the "Category" element
     */
    public void setCategory(java.lang.String category)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CATEGORY$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CATEGORY$28);
            }
            target.setStringValue(category);
        }
    }
    
    /**
     * Sets (as xml) the "Category" element
     */
    public void xsetCategory(com.cibeg.www.esb.common.v6_0.simpletypes.C40Type category)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C40Type)get_store().find_element_user(CATEGORY$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C40Type)get_store().add_element_user(CATEGORY$28);
            }
            target.set(category);
        }
    }
    
    /**
     * Unsets the "Category" element
     */
    public void unsetCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CATEGORY$28, 0);
        }
    }
    
    /**
     * Gets the "UTIL" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.UTILType getUTIL()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.UTILType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.UTILType)get_store().find_element_user(UTIL$30, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "UTIL" element
     */
    public boolean isSetUTIL()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(UTIL$30) != 0;
        }
    }
    
    /**
     * Sets the "UTIL" element
     */
    public void setUTIL(com.cibeg.www.esb.financial.objects.v6_0.payments.UTILType util)
    {
        generatedSetterHelperImpl(util, UTIL$30, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "UTIL" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.UTILType addNewUTIL()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.UTILType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.UTILType)get_store().add_element_user(UTIL$30);
            return target;
        }
    }
    
    /**
     * Unsets the "UTIL" element
     */
    public void unsetUTIL()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(UTIL$30, 0);
        }
    }
    
    /**
     * Gets the "BillRef" element
     */
    public java.lang.String getBillRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BILLREF$32, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BillRef" element
     */
    public org.apache.xmlbeans.XmlString xgetBillRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BILLREF$32, 0);
            return target;
        }
    }
    
    /**
     * True if has "BillRef" element
     */
    public boolean isSetBillRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BILLREF$32) != 0;
        }
    }
    
    /**
     * Sets the "BillRef" element
     */
    public void setBillRef(java.lang.String billRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BILLREF$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BILLREF$32);
            }
            target.setStringValue(billRef);
        }
    }
    
    /**
     * Sets (as xml) the "BillRef" element
     */
    public void xsetBillRef(org.apache.xmlbeans.XmlString billRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BILLREF$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BILLREF$32);
            }
            target.set(billRef);
        }
    }
    
    /**
     * Unsets the "BillRef" element
     */
    public void unsetBillRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BILLREF$32, 0);
        }
    }
    
    /**
     * Gets the "Charge" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType getCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType)get_store().find_element_user(CHARGE$34, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Charge" element
     */
    public boolean isSetCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGE$34) != 0;
        }
    }
    
    /**
     * Sets the "Charge" element
     */
    public void setCharge(com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType charge)
    {
        generatedSetterHelperImpl(charge, CHARGE$34, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Charge" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType addNewCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType)get_store().add_element_user(CHARGE$34);
            return target;
        }
    }
    
    /**
     * Unsets the "Charge" element
     */
    public void unsetCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGE$34, 0);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType)get_store().find_element_user(CONTROLS$36, 0);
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
            return get_store().count_elements(CONTROLS$36) != 0;
        }
    }
    
    /**
     * Sets the "Controls" element
     */
    public void setControls(com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType controls)
    {
        generatedSetterHelperImpl(controls, CONTROLS$36, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType)get_store().add_element_user(CONTROLS$36);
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
            get_store().remove_element(CONTROLS$36, 0);
        }
    }
}
