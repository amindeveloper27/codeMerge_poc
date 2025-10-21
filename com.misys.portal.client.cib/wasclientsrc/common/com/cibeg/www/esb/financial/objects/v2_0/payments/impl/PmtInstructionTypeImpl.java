/*
 * XML Type:  PmtInstructionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.payments.PmtInstructionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.payments.impl;
/**
 * An XML PmtInstructionType(@http://www.cibeg.com/esb/financial/objects/v2.0/payments).
 *
 * This is a complex type.
 */
public class PmtInstructionTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.payments.PmtInstructionType
{
    
    public PmtInstructionTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PMTMETHOD$0 = 
        new javax.xml.namespace.QName("", "PmtMethod");
    private static final javax.xml.namespace.QName COUNTRYCODE$2 = 
        new javax.xml.namespace.QName("", "CountryCode");
    private static final javax.xml.namespace.QName INTERMEDIARYBANK$4 = 
        new javax.xml.namespace.QName("", "IntermediaryBank");
    private static final javax.xml.namespace.QName MEMO$6 = 
        new javax.xml.namespace.QName("", "Memo");
    
    
    /**
     * Gets the "PmtMethod" element
     */
    public java.lang.String getPmtMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMTMETHOD$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PmtMethod" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.PmtMethodEnumOpenType xgetPmtMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.PmtMethodEnumOpenType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.PmtMethodEnumOpenType)get_store().find_element_user(PMTMETHOD$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "PmtMethod" element
     */
    public boolean isSetPmtMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PMTMETHOD$0) != 0;
        }
    }
    
    /**
     * Sets the "PmtMethod" element
     */
    public void setPmtMethod(java.lang.String pmtMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMTMETHOD$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PMTMETHOD$0);
            }
            target.setStringValue(pmtMethod);
        }
    }
    
    /**
     * Sets (as xml) the "PmtMethod" element
     */
    public void xsetPmtMethod(com.cibeg.www.esb.common.v2_0.enums.PmtMethodEnumOpenType pmtMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.PmtMethodEnumOpenType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.PmtMethodEnumOpenType)get_store().find_element_user(PMTMETHOD$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.PmtMethodEnumOpenType)get_store().add_element_user(PMTMETHOD$0);
            }
            target.set(pmtMethod);
        }
    }
    
    /**
     * Unsets the "PmtMethod" element
     */
    public void unsetPmtMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PMTMETHOD$0, 0);
        }
    }
    
    /**
     * Gets the "CountryCode" element
     */
    public java.lang.String getCountryCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRYCODE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CountryCode" element
     */
    public org.apache.xmlbeans.XmlString xgetCountryCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COUNTRYCODE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "CountryCode" element
     */
    public boolean isSetCountryCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COUNTRYCODE$2) != 0;
        }
    }
    
    /**
     * Sets the "CountryCode" element
     */
    public void setCountryCode(java.lang.String countryCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRYCODE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COUNTRYCODE$2);
            }
            target.setStringValue(countryCode);
        }
    }
    
    /**
     * Sets (as xml) the "CountryCode" element
     */
    public void xsetCountryCode(org.apache.xmlbeans.XmlString countryCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COUNTRYCODE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COUNTRYCODE$2);
            }
            target.set(countryCode);
        }
    }
    
    /**
     * Unsets the "CountryCode" element
     */
    public void unsetCountryCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COUNTRYCODE$2, 0);
        }
    }
    
    /**
     * Gets the "IntermediaryBank" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType getIntermediaryBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType)get_store().find_element_user(INTERMEDIARYBANK$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "IntermediaryBank" element
     */
    public boolean isSetIntermediaryBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTERMEDIARYBANK$4) != 0;
        }
    }
    
    /**
     * Sets the "IntermediaryBank" element
     */
    public void setIntermediaryBank(com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType intermediaryBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType)get_store().find_element_user(INTERMEDIARYBANK$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType)get_store().add_element_user(INTERMEDIARYBANK$4);
            }
            target.set(intermediaryBank);
        }
    }
    
    /**
     * Appends and returns a new empty "IntermediaryBank" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType addNewIntermediaryBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType)get_store().add_element_user(INTERMEDIARYBANK$4);
            return target;
        }
    }
    
    /**
     * Unsets the "IntermediaryBank" element
     */
    public void unsetIntermediaryBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTERMEDIARYBANK$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$6, 0);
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
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type)get_store().find_element_user(MEMO$6, 0);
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
            return get_store().count_elements(MEMO$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMO$6);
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
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type)get_store().find_element_user(MEMO$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type)get_store().add_element_user(MEMO$6);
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
            get_store().remove_element(MEMO$6, 0);
        }
    }
}
