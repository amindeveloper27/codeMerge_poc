/*
 * XML Type:  FinancialDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.party.impl;
/**
 * An XML FinancialDataType(@http://www.cibeg.com/esb/financial/objects/v2.0/party).
 *
 * This is a complex type.
 */
public class FinancialDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType
{
    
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
    
    
    /**
     * Gets the "FinancialType" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.FinancialTypeEnumType.Enum getFinancialType()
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
            return (com.cibeg.www.esb.common.v2_0.enums.FinancialTypeEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "FinancialType" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.FinancialTypeEnumType xgetFinancialType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.FinancialTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.FinancialTypeEnumType)get_store().find_element_user(FINANCIALTYPE$0, 0);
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
    public void setFinancialType(com.cibeg.www.esb.common.v2_0.enums.FinancialTypeEnumType.Enum financialType)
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
    public void xsetFinancialType(com.cibeg.www.esb.common.v2_0.enums.FinancialTypeEnumType financialType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.FinancialTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.FinancialTypeEnumType)get_store().find_element_user(FINANCIALTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.FinancialTypeEnumType)get_store().add_element_user(FINANCIALTYPE$0);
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
    public com.cibeg.www.esb.common.v2_0.enums.FinancialSubTypeEnumType.Enum getFinancialSubType()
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
            return (com.cibeg.www.esb.common.v2_0.enums.FinancialSubTypeEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "FinancialSubType" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.FinancialSubTypeEnumType xgetFinancialSubType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.FinancialSubTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.FinancialSubTypeEnumType)get_store().find_element_user(FINANCIALSUBTYPE$2, 0);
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
    public void setFinancialSubType(com.cibeg.www.esb.common.v2_0.enums.FinancialSubTypeEnumType.Enum financialSubType)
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
    public void xsetFinancialSubType(com.cibeg.www.esb.common.v2_0.enums.FinancialSubTypeEnumType financialSubType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.FinancialSubTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.FinancialSubTypeEnumType)get_store().find_element_user(FINANCIALSUBTYPE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.FinancialSubTypeEnumType)get_store().add_element_user(FINANCIALSUBTYPE$2);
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
    public com.cibeg.www.esb.common.v2_0.enums.FreqOpenEnumType xgetFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.FreqOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.FreqOpenEnumType)get_store().find_element_user(FREQ$4, 0);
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
    public void xsetFreq(com.cibeg.www.esb.common.v2_0.enums.FreqOpenEnumType freq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.FreqOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.FreqOpenEnumType)get_store().find_element_user(FREQ$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.FreqOpenEnumType)get_store().add_element_user(FREQ$4);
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
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType getFinancialAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(FINANCIALAMT$6, 0);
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
    public void setFinancialAmt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType financialAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(FINANCIALAMT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(FINANCIALAMT$6);
            }
            target.set(financialAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "FinancialAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType addNewFinancialAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(FINANCIALAMT$6);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetUpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(UPDT$8, 0);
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
    public void xsetUpDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType upDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(UPDT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(UPDT$8);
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
}
