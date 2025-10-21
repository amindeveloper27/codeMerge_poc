/*
 * XML Type:  FinancialDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.FinancialDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML FinancialDataType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class FinancialDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.FinancialDataType
{
    private static final long serialVersionUID = 1L;
    
    public FinancialDataTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FINANCIALTYPE$0 = 
        new javax.xml.namespace.QName("", "FinancialType");
    private static final javax.xml.namespace.QName FINANCIALSUBTYPE$2 = 
        new javax.xml.namespace.QName("", "FinancialSubType");
    private static final javax.xml.namespace.QName FREQ$4 = 
        new javax.xml.namespace.QName("", "Freq");
    private static final javax.xml.namespace.QName FINANCIALAMT$6 = 
        new javax.xml.namespace.QName("", "FinancialAmt");
    private static final javax.xml.namespace.QName UPDT$8 = 
        new javax.xml.namespace.QName("", "UpDt");
    private static final javax.xml.namespace.QName DESC$10 = 
        new javax.xml.namespace.QName("", "Desc");
    private static final javax.xml.namespace.QName CREDITWORTH$12 = 
        new javax.xml.namespace.QName("", "CreditWorth");
    private static final javax.xml.namespace.QName PENSION$14 = 
        new javax.xml.namespace.QName("", "Pension");
    private static final javax.xml.namespace.QName ADDINCOME$16 = 
        new javax.xml.namespace.QName("", "AddIncome");
    private static final javax.xml.namespace.QName DIVIDENDS$18 = 
        new javax.xml.namespace.QName("", "Dividends");
    private static final javax.xml.namespace.QName MONTHLYRENTINCOME$20 = 
        new javax.xml.namespace.QName("", "MonthlyRentIncome");
    private static final javax.xml.namespace.QName MONTHLYOTHERINCOME$22 = 
        new javax.xml.namespace.QName("", "MonthlyOtherIncome");
    private static final javax.xml.namespace.QName MONTHLYRENTEXPENSES$24 = 
        new javax.xml.namespace.QName("", "MonthlyRentExpenses");
    private static final javax.xml.namespace.QName HOUSEEXPENSES$26 = 
        new javax.xml.namespace.QName("", "HouseExpenses");
    private static final javax.xml.namespace.QName MAINTANANCE$28 = 
        new javax.xml.namespace.QName("", "Maintanance");
    private static final javax.xml.namespace.QName OTHEREXPENSES$30 = 
        new javax.xml.namespace.QName("", "OtherExpenses");
    private static final javax.xml.namespace.QName TOTALEXPENSES$32 = 
        new javax.xml.namespace.QName("", "TotalExpenses");
    private static final javax.xml.namespace.QName ESTMONTHLYDPST$34 = 
        new javax.xml.namespace.QName("", "EstMonthlyDpst");
    private static final javax.xml.namespace.QName ESTMONTHLYTRANS$36 = 
        new javax.xml.namespace.QName("", "EstMonthlyTrans");
    private static final javax.xml.namespace.QName INCOME$38 = 
        new javax.xml.namespace.QName("", "Income");
    private static final javax.xml.namespace.QName TOTALINCOME$40 = 
        new javax.xml.namespace.QName("", "TotalIncome");
    private static final javax.xml.namespace.QName MONTHLYINVESTMENT$42 = 
        new javax.xml.namespace.QName("", "MonthlyInvestment");
    
    
    /**
     * Gets the "FinancialType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.FinancialTypeEnumType.Enum getFinancialType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FINANCIALTYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v6_0.enums.FinancialTypeEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "FinancialType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.FinancialTypeEnumType xgetFinancialType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.FinancialTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.FinancialTypeEnumType)get_store().find_element_user(FINANCIALTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "FinancialType" element
     */
    public boolean isSetFinancialType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FINANCIALTYPE$0) != 0;
        }
    }
    
    /**
     * Sets the "FinancialType" element
     */
    public void setFinancialType(com.cibeg.www.esb.common.v6_0.enums.FinancialTypeEnumType.Enum financialType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FINANCIALTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FINANCIALTYPE$0);
            }
            target.setEnumValue(financialType);
        }
    }
    
    /**
     * Sets (as xml) the "FinancialType" element
     */
    public void xsetFinancialType(com.cibeg.www.esb.common.v6_0.enums.FinancialTypeEnumType financialType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.FinancialTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.FinancialTypeEnumType)get_store().find_element_user(FINANCIALTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.FinancialTypeEnumType)get_store().add_element_user(FINANCIALTYPE$0);
            }
            target.set(financialType);
        }
    }
    
    /**
     * Unsets the "FinancialType" element
     */
    public void unsetFinancialType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FINANCIALTYPE$0, 0);
        }
    }
    
    /**
     * Gets the "FinancialSubType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.FinancialSubTypeEnumType.Enum getFinancialSubType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FINANCIALSUBTYPE$2, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v6_0.enums.FinancialSubTypeEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "FinancialSubType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.FinancialSubTypeEnumType xgetFinancialSubType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.FinancialSubTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.FinancialSubTypeEnumType)get_store().find_element_user(FINANCIALSUBTYPE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "FinancialSubType" element
     */
    public boolean isSetFinancialSubType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FINANCIALSUBTYPE$2) != 0;
        }
    }
    
    /**
     * Sets the "FinancialSubType" element
     */
    public void setFinancialSubType(com.cibeg.www.esb.common.v6_0.enums.FinancialSubTypeEnumType.Enum financialSubType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FINANCIALSUBTYPE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FINANCIALSUBTYPE$2);
            }
            target.setEnumValue(financialSubType);
        }
    }
    
    /**
     * Sets (as xml) the "FinancialSubType" element
     */
    public void xsetFinancialSubType(com.cibeg.www.esb.common.v6_0.enums.FinancialSubTypeEnumType financialSubType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.FinancialSubTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.FinancialSubTypeEnumType)get_store().find_element_user(FINANCIALSUBTYPE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.FinancialSubTypeEnumType)get_store().add_element_user(FINANCIALSUBTYPE$2);
            }
            target.set(financialSubType);
        }
    }
    
    /**
     * Unsets the "FinancialSubType" element
     */
    public void unsetFinancialSubType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FINANCIALSUBTYPE$2, 0);
        }
    }
    
    /**
     * Gets the "Freq" element
     */
    public java.lang.String getFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FREQ$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Freq" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType xgetFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType)get_store().find_element_user(FREQ$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "Freq" element
     */
    public boolean isSetFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FREQ$4) != 0;
        }
    }
    
    /**
     * Sets the "Freq" element
     */
    public void setFreq(java.lang.String freq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FREQ$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FREQ$4);
            }
            target.setStringValue(freq);
        }
    }
    
    /**
     * Sets (as xml) the "Freq" element
     */
    public void xsetFreq(com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType freq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType)get_store().find_element_user(FREQ$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType)get_store().add_element_user(FREQ$4);
            }
            target.set(freq);
        }
    }
    
    /**
     * Unsets the "Freq" element
     */
    public void unsetFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FREQ$4, 0);
        }
    }
    
    /**
     * Gets the "FinancialAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getFinancialAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(FINANCIALAMT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "FinancialAmt" element
     */
    public boolean isSetFinancialAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FINANCIALAMT$6) != 0;
        }
    }
    
    /**
     * Sets the "FinancialAmt" element
     */
    public void setFinancialAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType financialAmt)
    {
        generatedSetterHelperImpl(financialAmt, FINANCIALAMT$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "FinancialAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewFinancialAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(FINANCIALAMT$6);
            return target;
        }
    }
    
    /**
     * Unsets the "FinancialAmt" element
     */
    public void unsetFinancialAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FINANCIALAMT$6, 0);
        }
    }
    
    /**
     * Gets the "UpDt" element
     */
    public java.util.Calendar getUpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UPDT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "UpDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetUpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(UPDT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "UpDt" element
     */
    public boolean isSetUpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(UPDT$8) != 0;
        }
    }
    
    /**
     * Sets the "UpDt" element
     */
    public void setUpDt(java.util.Calendar upDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UPDT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(UPDT$8);
            }
            target.setCalendarValue(upDt);
        }
    }
    
    /**
     * Sets (as xml) the "UpDt" element
     */
    public void xsetUpDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType upDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(UPDT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(UPDT$8);
            }
            target.set(upDt);
        }
    }
    
    /**
     * Unsets the "UpDt" element
     */
    public void unsetUpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(UPDT$8, 0);
        }
    }
    
    /**
     * Gets the "Desc" element
     */
    public java.lang.String getDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Desc" element
     */
    public org.apache.xmlbeans.XmlString xgetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DESC$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "Desc" element
     */
    public boolean isSetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DESC$10) != 0;
        }
    }
    
    /**
     * Sets the "Desc" element
     */
    public void setDesc(java.lang.String desc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DESC$10);
            }
            target.setStringValue(desc);
        }
    }
    
    /**
     * Sets (as xml) the "Desc" element
     */
    public void xsetDesc(org.apache.xmlbeans.XmlString desc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DESC$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DESC$10);
            }
            target.set(desc);
        }
    }
    
    /**
     * Unsets the "Desc" element
     */
    public void unsetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DESC$10, 0);
        }
    }
    
    /**
     * Gets the "CreditWorth" element
     */
    public java.lang.String getCreditWorth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITWORTH$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CreditWorth" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetCreditWorth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(CREDITWORTH$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "CreditWorth" element
     */
    public boolean isSetCreditWorth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITWORTH$12) != 0;
        }
    }
    
    /**
     * Sets the "CreditWorth" element
     */
    public void setCreditWorth(java.lang.String creditWorth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITWORTH$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CREDITWORTH$12);
            }
            target.setStringValue(creditWorth);
        }
    }
    
    /**
     * Sets (as xml) the "CreditWorth" element
     */
    public void xsetCreditWorth(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type creditWorth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(CREDITWORTH$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(CREDITWORTH$12);
            }
            target.set(creditWorth);
        }
    }
    
    /**
     * Unsets the "CreditWorth" element
     */
    public void unsetCreditWorth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITWORTH$12, 0);
        }
    }
    
    /**
     * Gets the "Pension" element
     */
    public java.lang.String getPension()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PENSION$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Pension" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetPension()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(PENSION$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "Pension" element
     */
    public boolean isSetPension()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PENSION$14) != 0;
        }
    }
    
    /**
     * Sets the "Pension" element
     */
    public void setPension(java.lang.String pension)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PENSION$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PENSION$14);
            }
            target.setStringValue(pension);
        }
    }
    
    /**
     * Sets (as xml) the "Pension" element
     */
    public void xsetPension(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type pension)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(PENSION$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(PENSION$14);
            }
            target.set(pension);
        }
    }
    
    /**
     * Unsets the "Pension" element
     */
    public void unsetPension()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PENSION$14, 0);
        }
    }
    
    /**
     * Gets the "AddIncome" element
     */
    public java.lang.String getAddIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDINCOME$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AddIncome" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetAddIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(ADDINCOME$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "AddIncome" element
     */
    public boolean isSetAddIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDINCOME$16) != 0;
        }
    }
    
    /**
     * Sets the "AddIncome" element
     */
    public void setAddIncome(java.lang.String addIncome)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDINCOME$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDINCOME$16);
            }
            target.setStringValue(addIncome);
        }
    }
    
    /**
     * Sets (as xml) the "AddIncome" element
     */
    public void xsetAddIncome(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type addIncome)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(ADDINCOME$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(ADDINCOME$16);
            }
            target.set(addIncome);
        }
    }
    
    /**
     * Unsets the "AddIncome" element
     */
    public void unsetAddIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDINCOME$16, 0);
        }
    }
    
    /**
     * Gets the "Dividends" element
     */
    public java.lang.String getDividends()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DIVIDENDS$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Dividends" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetDividends()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(DIVIDENDS$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "Dividends" element
     */
    public boolean isSetDividends()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DIVIDENDS$18) != 0;
        }
    }
    
    /**
     * Sets the "Dividends" element
     */
    public void setDividends(java.lang.String dividends)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DIVIDENDS$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DIVIDENDS$18);
            }
            target.setStringValue(dividends);
        }
    }
    
    /**
     * Sets (as xml) the "Dividends" element
     */
    public void xsetDividends(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type dividends)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(DIVIDENDS$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(DIVIDENDS$18);
            }
            target.set(dividends);
        }
    }
    
    /**
     * Unsets the "Dividends" element
     */
    public void unsetDividends()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DIVIDENDS$18, 0);
        }
    }
    
    /**
     * Gets the "MonthlyRentIncome" element
     */
    public java.lang.String getMonthlyRentIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MONTHLYRENTINCOME$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MonthlyRentIncome" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetMonthlyRentIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(MONTHLYRENTINCOME$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "MonthlyRentIncome" element
     */
    public boolean isSetMonthlyRentIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MONTHLYRENTINCOME$20) != 0;
        }
    }
    
    /**
     * Sets the "MonthlyRentIncome" element
     */
    public void setMonthlyRentIncome(java.lang.String monthlyRentIncome)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MONTHLYRENTINCOME$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MONTHLYRENTINCOME$20);
            }
            target.setStringValue(monthlyRentIncome);
        }
    }
    
    /**
     * Sets (as xml) the "MonthlyRentIncome" element
     */
    public void xsetMonthlyRentIncome(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type monthlyRentIncome)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(MONTHLYRENTINCOME$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(MONTHLYRENTINCOME$20);
            }
            target.set(monthlyRentIncome);
        }
    }
    
    /**
     * Unsets the "MonthlyRentIncome" element
     */
    public void unsetMonthlyRentIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MONTHLYRENTINCOME$20, 0);
        }
    }
    
    /**
     * Gets the "MonthlyOtherIncome" element
     */
    public java.lang.String getMonthlyOtherIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MONTHLYOTHERINCOME$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MonthlyOtherIncome" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetMonthlyOtherIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(MONTHLYOTHERINCOME$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "MonthlyOtherIncome" element
     */
    public boolean isSetMonthlyOtherIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MONTHLYOTHERINCOME$22) != 0;
        }
    }
    
    /**
     * Sets the "MonthlyOtherIncome" element
     */
    public void setMonthlyOtherIncome(java.lang.String monthlyOtherIncome)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MONTHLYOTHERINCOME$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MONTHLYOTHERINCOME$22);
            }
            target.setStringValue(monthlyOtherIncome);
        }
    }
    
    /**
     * Sets (as xml) the "MonthlyOtherIncome" element
     */
    public void xsetMonthlyOtherIncome(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type monthlyOtherIncome)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(MONTHLYOTHERINCOME$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(MONTHLYOTHERINCOME$22);
            }
            target.set(monthlyOtherIncome);
        }
    }
    
    /**
     * Unsets the "MonthlyOtherIncome" element
     */
    public void unsetMonthlyOtherIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MONTHLYOTHERINCOME$22, 0);
        }
    }
    
    /**
     * Gets the "MonthlyRentExpenses" element
     */
    public java.lang.String getMonthlyRentExpenses()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MONTHLYRENTEXPENSES$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MonthlyRentExpenses" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetMonthlyRentExpenses()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(MONTHLYRENTEXPENSES$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "MonthlyRentExpenses" element
     */
    public boolean isSetMonthlyRentExpenses()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MONTHLYRENTEXPENSES$24) != 0;
        }
    }
    
    /**
     * Sets the "MonthlyRentExpenses" element
     */
    public void setMonthlyRentExpenses(java.lang.String monthlyRentExpenses)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MONTHLYRENTEXPENSES$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MONTHLYRENTEXPENSES$24);
            }
            target.setStringValue(monthlyRentExpenses);
        }
    }
    
    /**
     * Sets (as xml) the "MonthlyRentExpenses" element
     */
    public void xsetMonthlyRentExpenses(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type monthlyRentExpenses)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(MONTHLYRENTEXPENSES$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(MONTHLYRENTEXPENSES$24);
            }
            target.set(monthlyRentExpenses);
        }
    }
    
    /**
     * Unsets the "MonthlyRentExpenses" element
     */
    public void unsetMonthlyRentExpenses()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MONTHLYRENTEXPENSES$24, 0);
        }
    }
    
    /**
     * Gets the "HouseExpenses" element
     */
    public java.lang.String getHouseExpenses()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOUSEEXPENSES$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "HouseExpenses" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetHouseExpenses()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(HOUSEEXPENSES$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "HouseExpenses" element
     */
    public boolean isSetHouseExpenses()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HOUSEEXPENSES$26) != 0;
        }
    }
    
    /**
     * Sets the "HouseExpenses" element
     */
    public void setHouseExpenses(java.lang.String houseExpenses)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOUSEEXPENSES$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HOUSEEXPENSES$26);
            }
            target.setStringValue(houseExpenses);
        }
    }
    
    /**
     * Sets (as xml) the "HouseExpenses" element
     */
    public void xsetHouseExpenses(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type houseExpenses)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(HOUSEEXPENSES$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(HOUSEEXPENSES$26);
            }
            target.set(houseExpenses);
        }
    }
    
    /**
     * Unsets the "HouseExpenses" element
     */
    public void unsetHouseExpenses()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HOUSEEXPENSES$26, 0);
        }
    }
    
    /**
     * Gets the "Maintanance" element
     */
    public java.lang.String getMaintanance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAINTANANCE$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Maintanance" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetMaintanance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(MAINTANANCE$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "Maintanance" element
     */
    public boolean isSetMaintanance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MAINTANANCE$28) != 0;
        }
    }
    
    /**
     * Sets the "Maintanance" element
     */
    public void setMaintanance(java.lang.String maintanance)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAINTANANCE$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MAINTANANCE$28);
            }
            target.setStringValue(maintanance);
        }
    }
    
    /**
     * Sets (as xml) the "Maintanance" element
     */
    public void xsetMaintanance(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type maintanance)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(MAINTANANCE$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(MAINTANANCE$28);
            }
            target.set(maintanance);
        }
    }
    
    /**
     * Unsets the "Maintanance" element
     */
    public void unsetMaintanance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MAINTANANCE$28, 0);
        }
    }
    
    /**
     * Gets the "OtherExpenses" element
     */
    public java.lang.String getOtherExpenses()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHEREXPENSES$30, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OtherExpenses" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetOtherExpenses()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(OTHEREXPENSES$30, 0);
            return target;
        }
    }
    
    /**
     * True if has "OtherExpenses" element
     */
    public boolean isSetOtherExpenses()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTHEREXPENSES$30) != 0;
        }
    }
    
    /**
     * Sets the "OtherExpenses" element
     */
    public void setOtherExpenses(java.lang.String otherExpenses)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHEREXPENSES$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OTHEREXPENSES$30);
            }
            target.setStringValue(otherExpenses);
        }
    }
    
    /**
     * Sets (as xml) the "OtherExpenses" element
     */
    public void xsetOtherExpenses(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type otherExpenses)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(OTHEREXPENSES$30, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(OTHEREXPENSES$30);
            }
            target.set(otherExpenses);
        }
    }
    
    /**
     * Unsets the "OtherExpenses" element
     */
    public void unsetOtherExpenses()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTHEREXPENSES$30, 0);
        }
    }
    
    /**
     * Gets the "TotalExpenses" element
     */
    public java.lang.String getTotalExpenses()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTALEXPENSES$32, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TotalExpenses" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetTotalExpenses()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(TOTALEXPENSES$32, 0);
            return target;
        }
    }
    
    /**
     * True if has "TotalExpenses" element
     */
    public boolean isSetTotalExpenses()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOTALEXPENSES$32) != 0;
        }
    }
    
    /**
     * Sets the "TotalExpenses" element
     */
    public void setTotalExpenses(java.lang.String totalExpenses)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTALEXPENSES$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOTALEXPENSES$32);
            }
            target.setStringValue(totalExpenses);
        }
    }
    
    /**
     * Sets (as xml) the "TotalExpenses" element
     */
    public void xsetTotalExpenses(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type totalExpenses)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(TOTALEXPENSES$32, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(TOTALEXPENSES$32);
            }
            target.set(totalExpenses);
        }
    }
    
    /**
     * Unsets the "TotalExpenses" element
     */
    public void unsetTotalExpenses()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOTALEXPENSES$32, 0);
        }
    }
    
    /**
     * Gets the "EstMonthlyDpst" element
     */
    public java.lang.String getEstMonthlyDpst()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ESTMONTHLYDPST$34, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "EstMonthlyDpst" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type xgetEstMonthlyDpst()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type)get_store().find_element_user(ESTMONTHLYDPST$34, 0);
            return target;
        }
    }
    
    /**
     * True if has "EstMonthlyDpst" element
     */
    public boolean isSetEstMonthlyDpst()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ESTMONTHLYDPST$34) != 0;
        }
    }
    
    /**
     * Sets the "EstMonthlyDpst" element
     */
    public void setEstMonthlyDpst(java.lang.String estMonthlyDpst)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ESTMONTHLYDPST$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ESTMONTHLYDPST$34);
            }
            target.setStringValue(estMonthlyDpst);
        }
    }
    
    /**
     * Sets (as xml) the "EstMonthlyDpst" element
     */
    public void xsetEstMonthlyDpst(com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type estMonthlyDpst)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type)get_store().find_element_user(ESTMONTHLYDPST$34, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type)get_store().add_element_user(ESTMONTHLYDPST$34);
            }
            target.set(estMonthlyDpst);
        }
    }
    
    /**
     * Unsets the "EstMonthlyDpst" element
     */
    public void unsetEstMonthlyDpst()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ESTMONTHLYDPST$34, 0);
        }
    }
    
    /**
     * Gets the "EstMonthlyTrans" element
     */
    public java.lang.String getEstMonthlyTrans()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ESTMONTHLYTRANS$36, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "EstMonthlyTrans" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetEstMonthlyTrans()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(ESTMONTHLYTRANS$36, 0);
            return target;
        }
    }
    
    /**
     * True if has "EstMonthlyTrans" element
     */
    public boolean isSetEstMonthlyTrans()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ESTMONTHLYTRANS$36) != 0;
        }
    }
    
    /**
     * Sets the "EstMonthlyTrans" element
     */
    public void setEstMonthlyTrans(java.lang.String estMonthlyTrans)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ESTMONTHLYTRANS$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ESTMONTHLYTRANS$36);
            }
            target.setStringValue(estMonthlyTrans);
        }
    }
    
    /**
     * Sets (as xml) the "EstMonthlyTrans" element
     */
    public void xsetEstMonthlyTrans(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type estMonthlyTrans)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(ESTMONTHLYTRANS$36, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(ESTMONTHLYTRANS$36);
            }
            target.set(estMonthlyTrans);
        }
    }
    
    /**
     * Unsets the "EstMonthlyTrans" element
     */
    public void unsetEstMonthlyTrans()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ESTMONTHLYTRANS$36, 0);
        }
    }
    
    /**
     * Gets array of all "Income" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.IncomeType[] getIncomeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INCOME$38, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.party.IncomeType[] result = new com.cibeg.www.esb.financial.objects.v6_0.party.IncomeType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Income" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.IncomeType getIncomeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.IncomeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.IncomeType)get_store().find_element_user(INCOME$38, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Income" element
     */
    public int sizeOfIncomeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INCOME$38);
        }
    }
    
    /**
     * Sets array of all "Income" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setIncomeArray(com.cibeg.www.esb.financial.objects.v6_0.party.IncomeType[] incomeArray)
    {
        check_orphaned();
        arraySetterHelper(incomeArray, INCOME$38);
    }
    
    /**
     * Sets ith "Income" element
     */
    public void setIncomeArray(int i, com.cibeg.www.esb.financial.objects.v6_0.party.IncomeType income)
    {
        generatedSetterHelperImpl(income, INCOME$38, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Income" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.IncomeType insertNewIncome(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.IncomeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.IncomeType)get_store().insert_element_user(INCOME$38, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Income" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.IncomeType addNewIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.IncomeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.IncomeType)get_store().add_element_user(INCOME$38);
            return target;
        }
    }
    
    /**
     * Removes the ith "Income" element
     */
    public void removeIncome(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INCOME$38, i);
        }
    }
    
    /**
     * Gets the "TotalIncome" element
     */
    public java.lang.String getTotalIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTALINCOME$40, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TotalIncome" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type xgetTotalIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().find_element_user(TOTALINCOME$40, 0);
            return target;
        }
    }
    
    /**
     * True if has "TotalIncome" element
     */
    public boolean isSetTotalIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOTALINCOME$40) != 0;
        }
    }
    
    /**
     * Sets the "TotalIncome" element
     */
    public void setTotalIncome(java.lang.String totalIncome)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTALINCOME$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOTALINCOME$40);
            }
            target.setStringValue(totalIncome);
        }
    }
    
    /**
     * Sets (as xml) the "TotalIncome" element
     */
    public void xsetTotalIncome(com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type totalIncome)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().find_element_user(TOTALINCOME$40, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().add_element_user(TOTALINCOME$40);
            }
            target.set(totalIncome);
        }
    }
    
    /**
     * Unsets the "TotalIncome" element
     */
    public void unsetTotalIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOTALINCOME$40, 0);
        }
    }
    
    /**
     * Gets the "MonthlyInvestment" element
     */
    public java.lang.String getMonthlyInvestment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MONTHLYINVESTMENT$42, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MonthlyInvestment" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetMonthlyInvestment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(MONTHLYINVESTMENT$42, 0);
            return target;
        }
    }
    
    /**
     * True if has "MonthlyInvestment" element
     */
    public boolean isSetMonthlyInvestment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MONTHLYINVESTMENT$42) != 0;
        }
    }
    
    /**
     * Sets the "MonthlyInvestment" element
     */
    public void setMonthlyInvestment(java.lang.String monthlyInvestment)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MONTHLYINVESTMENT$42, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MONTHLYINVESTMENT$42);
            }
            target.setStringValue(monthlyInvestment);
        }
    }
    
    /**
     * Sets (as xml) the "MonthlyInvestment" element
     */
    public void xsetMonthlyInvestment(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type monthlyInvestment)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(MONTHLYINVESTMENT$42, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(MONTHLYINVESTMENT$42);
            }
            target.set(monthlyInvestment);
        }
    }
    
    /**
     * Unsets the "MonthlyInvestment" element
     */
    public void unsetMonthlyInvestment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MONTHLYINVESTMENT$42, 0);
        }
    }
}
