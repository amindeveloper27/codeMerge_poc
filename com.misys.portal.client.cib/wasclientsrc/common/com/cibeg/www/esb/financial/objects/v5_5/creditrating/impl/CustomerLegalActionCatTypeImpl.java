/*
 * XML Type:  CustomerLegalActionCatType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerLegalActionCatType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.creditrating.impl;
/**
 * An XML CustomerLegalActionCatType(@http://www.cibeg.com/esb/financial/objects/v5.5/creditrating).
 *
 * This is a complex type.
 */
public class CustomerLegalActionCatTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerLegalActionCatType
{
    private static final long serialVersionUID = 1L;
    
    public CustomerLegalActionCatTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CATEGORY$0 = 
        new javax.xml.namespace.QName("", "Category");
    private static final javax.xml.namespace.QName BANKNAME$2 = 
        new javax.xml.namespace.QName("", "BankName");
    private static final javax.xml.namespace.QName BANKNAMEVALUE$4 = 
        new javax.xml.namespace.QName("", "BankNameValue");
    private static final javax.xml.namespace.QName REPOTEDDT$6 = 
        new javax.xml.namespace.QName("", "RepotedDt");
    private static final javax.xml.namespace.QName LEGALSTATDT$8 = 
        new javax.xml.namespace.QName("", "LegalStatDt");
    private static final javax.xml.namespace.QName MAINACTIONCODE$10 = 
        new javax.xml.namespace.QName("", "MainActionCode");
    private static final javax.xml.namespace.QName MAINACTIONVALUE$12 = 
        new javax.xml.namespace.QName("", "MainActionValue");
    private static final javax.xml.namespace.QName SUBACTIONCODE$14 = 
        new javax.xml.namespace.QName("", "SubActionCode");
    private static final javax.xml.namespace.QName SUBACTIONVALUE$16 = 
        new javax.xml.namespace.QName("", "SubActionValue");
    private static final javax.xml.namespace.QName SANCTIONDT$18 = 
        new javax.xml.namespace.QName("", "SanctionDt");
    private static final javax.xml.namespace.QName BALANCE$20 = 
        new javax.xml.namespace.QName("", "Balance");
    
    
    /**
     * Gets the "Category" element
     */
    public java.lang.String getCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CATEGORY$0, 0);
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
    public org.apache.xmlbeans.XmlString xgetCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CATEGORY$0, 0);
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
            return get_store().count_elements(CATEGORY$0) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CATEGORY$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CATEGORY$0);
            }
            target.setStringValue(category);
        }
    }
    
    /**
     * Sets (as xml) the "Category" element
     */
    public void xsetCategory(org.apache.xmlbeans.XmlString category)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CATEGORY$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CATEGORY$0);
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
            get_store().remove_element(CATEGORY$0, 0);
        }
    }
    
    /**
     * Gets the "BankName" element
     */
    public java.lang.String getBankName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKNAME$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BankName" element
     */
    public org.apache.xmlbeans.XmlString xgetBankName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BANKNAME$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "BankName" element
     */
    public boolean isSetBankName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BANKNAME$2) != 0;
        }
    }
    
    /**
     * Sets the "BankName" element
     */
    public void setBankName(java.lang.String bankName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKNAME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BANKNAME$2);
            }
            target.setStringValue(bankName);
        }
    }
    
    /**
     * Sets (as xml) the "BankName" element
     */
    public void xsetBankName(org.apache.xmlbeans.XmlString bankName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BANKNAME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BANKNAME$2);
            }
            target.set(bankName);
        }
    }
    
    /**
     * Unsets the "BankName" element
     */
    public void unsetBankName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BANKNAME$2, 0);
        }
    }
    
    /**
     * Gets the "BankNameValue" element
     */
    public java.lang.String getBankNameValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKNAMEVALUE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BankNameValue" element
     */
    public org.apache.xmlbeans.XmlString xgetBankNameValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BANKNAMEVALUE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "BankNameValue" element
     */
    public boolean isSetBankNameValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BANKNAMEVALUE$4) != 0;
        }
    }
    
    /**
     * Sets the "BankNameValue" element
     */
    public void setBankNameValue(java.lang.String bankNameValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKNAMEVALUE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BANKNAMEVALUE$4);
            }
            target.setStringValue(bankNameValue);
        }
    }
    
    /**
     * Sets (as xml) the "BankNameValue" element
     */
    public void xsetBankNameValue(org.apache.xmlbeans.XmlString bankNameValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BANKNAMEVALUE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BANKNAMEVALUE$4);
            }
            target.set(bankNameValue);
        }
    }
    
    /**
     * Unsets the "BankNameValue" element
     */
    public void unsetBankNameValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BANKNAMEVALUE$4, 0);
        }
    }
    
    /**
     * Gets the "RepotedDt" element
     */
    public java.lang.String getRepotedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPOTEDDT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RepotedDt" element
     */
    public org.apache.xmlbeans.XmlString xgetRepotedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REPOTEDDT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "RepotedDt" element
     */
    public boolean isSetRepotedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REPOTEDDT$6) != 0;
        }
    }
    
    /**
     * Sets the "RepotedDt" element
     */
    public void setRepotedDt(java.lang.String repotedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPOTEDDT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REPOTEDDT$6);
            }
            target.setStringValue(repotedDt);
        }
    }
    
    /**
     * Sets (as xml) the "RepotedDt" element
     */
    public void xsetRepotedDt(org.apache.xmlbeans.XmlString repotedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REPOTEDDT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REPOTEDDT$6);
            }
            target.set(repotedDt);
        }
    }
    
    /**
     * Unsets the "RepotedDt" element
     */
    public void unsetRepotedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REPOTEDDT$6, 0);
        }
    }
    
    /**
     * Gets the "LegalStatDt" element
     */
    public java.lang.String getLegalStatDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALSTATDT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalStatDt" element
     */
    public org.apache.xmlbeans.XmlString xgetLegalStatDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LEGALSTATDT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "LegalStatDt" element
     */
    public boolean isSetLegalStatDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALSTATDT$8) != 0;
        }
    }
    
    /**
     * Sets the "LegalStatDt" element
     */
    public void setLegalStatDt(java.lang.String legalStatDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALSTATDT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALSTATDT$8);
            }
            target.setStringValue(legalStatDt);
        }
    }
    
    /**
     * Sets (as xml) the "LegalStatDt" element
     */
    public void xsetLegalStatDt(org.apache.xmlbeans.XmlString legalStatDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LEGALSTATDT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LEGALSTATDT$8);
            }
            target.set(legalStatDt);
        }
    }
    
    /**
     * Unsets the "LegalStatDt" element
     */
    public void unsetLegalStatDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALSTATDT$8, 0);
        }
    }
    
    /**
     * Gets the "MainActionCode" element
     */
    public java.lang.String getMainActionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAINACTIONCODE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MainActionCode" element
     */
    public org.apache.xmlbeans.XmlString xgetMainActionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MAINACTIONCODE$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "MainActionCode" element
     */
    public boolean isSetMainActionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MAINACTIONCODE$10) != 0;
        }
    }
    
    /**
     * Sets the "MainActionCode" element
     */
    public void setMainActionCode(java.lang.String mainActionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAINACTIONCODE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MAINACTIONCODE$10);
            }
            target.setStringValue(mainActionCode);
        }
    }
    
    /**
     * Sets (as xml) the "MainActionCode" element
     */
    public void xsetMainActionCode(org.apache.xmlbeans.XmlString mainActionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MAINACTIONCODE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MAINACTIONCODE$10);
            }
            target.set(mainActionCode);
        }
    }
    
    /**
     * Unsets the "MainActionCode" element
     */
    public void unsetMainActionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MAINACTIONCODE$10, 0);
        }
    }
    
    /**
     * Gets the "MainActionValue" element
     */
    public java.lang.String getMainActionValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAINACTIONVALUE$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MainActionValue" element
     */
    public org.apache.xmlbeans.XmlString xgetMainActionValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MAINACTIONVALUE$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "MainActionValue" element
     */
    public boolean isSetMainActionValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MAINACTIONVALUE$12) != 0;
        }
    }
    
    /**
     * Sets the "MainActionValue" element
     */
    public void setMainActionValue(java.lang.String mainActionValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAINACTIONVALUE$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MAINACTIONVALUE$12);
            }
            target.setStringValue(mainActionValue);
        }
    }
    
    /**
     * Sets (as xml) the "MainActionValue" element
     */
    public void xsetMainActionValue(org.apache.xmlbeans.XmlString mainActionValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MAINACTIONVALUE$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MAINACTIONVALUE$12);
            }
            target.set(mainActionValue);
        }
    }
    
    /**
     * Unsets the "MainActionValue" element
     */
    public void unsetMainActionValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MAINACTIONVALUE$12, 0);
        }
    }
    
    /**
     * Gets the "SubActionCode" element
     */
    public java.lang.String getSubActionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACTIONCODE$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SubActionCode" element
     */
    public org.apache.xmlbeans.XmlString xgetSubActionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SUBACTIONCODE$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "SubActionCode" element
     */
    public boolean isSetSubActionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SUBACTIONCODE$14) != 0;
        }
    }
    
    /**
     * Sets the "SubActionCode" element
     */
    public void setSubActionCode(java.lang.String subActionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACTIONCODE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUBACTIONCODE$14);
            }
            target.setStringValue(subActionCode);
        }
    }
    
    /**
     * Sets (as xml) the "SubActionCode" element
     */
    public void xsetSubActionCode(org.apache.xmlbeans.XmlString subActionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SUBACTIONCODE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SUBACTIONCODE$14);
            }
            target.set(subActionCode);
        }
    }
    
    /**
     * Unsets the "SubActionCode" element
     */
    public void unsetSubActionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SUBACTIONCODE$14, 0);
        }
    }
    
    /**
     * Gets the "SubActionValue" element
     */
    public java.lang.String getSubActionValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACTIONVALUE$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SubActionValue" element
     */
    public org.apache.xmlbeans.XmlString xgetSubActionValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SUBACTIONVALUE$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "SubActionValue" element
     */
    public boolean isSetSubActionValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SUBACTIONVALUE$16) != 0;
        }
    }
    
    /**
     * Sets the "SubActionValue" element
     */
    public void setSubActionValue(java.lang.String subActionValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACTIONVALUE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUBACTIONVALUE$16);
            }
            target.setStringValue(subActionValue);
        }
    }
    
    /**
     * Sets (as xml) the "SubActionValue" element
     */
    public void xsetSubActionValue(org.apache.xmlbeans.XmlString subActionValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SUBACTIONVALUE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SUBACTIONVALUE$16);
            }
            target.set(subActionValue);
        }
    }
    
    /**
     * Unsets the "SubActionValue" element
     */
    public void unsetSubActionValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SUBACTIONVALUE$16, 0);
        }
    }
    
    /**
     * Gets the "SanctionDt" element
     */
    public java.lang.String getSanctionDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SANCTIONDT$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SanctionDt" element
     */
    public org.apache.xmlbeans.XmlString xgetSanctionDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SANCTIONDT$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "SanctionDt" element
     */
    public boolean isSetSanctionDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SANCTIONDT$18) != 0;
        }
    }
    
    /**
     * Sets the "SanctionDt" element
     */
    public void setSanctionDt(java.lang.String sanctionDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SANCTIONDT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SANCTIONDT$18);
            }
            target.setStringValue(sanctionDt);
        }
    }
    
    /**
     * Sets (as xml) the "SanctionDt" element
     */
    public void xsetSanctionDt(org.apache.xmlbeans.XmlString sanctionDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SANCTIONDT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SANCTIONDT$18);
            }
            target.set(sanctionDt);
        }
    }
    
    /**
     * Unsets the "SanctionDt" element
     */
    public void unsetSanctionDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SANCTIONDT$18, 0);
        }
    }
    
    /**
     * Gets the "Balance" element
     */
    public java.lang.String getBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BALANCE$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Balance" element
     */
    public org.apache.xmlbeans.XmlString xgetBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BALANCE$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "Balance" element
     */
    public boolean isSetBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BALANCE$20) != 0;
        }
    }
    
    /**
     * Sets the "Balance" element
     */
    public void setBalance(java.lang.String balance)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BALANCE$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BALANCE$20);
            }
            target.setStringValue(balance);
        }
    }
    
    /**
     * Sets (as xml) the "Balance" element
     */
    public void xsetBalance(org.apache.xmlbeans.XmlString balance)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BALANCE$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BALANCE$20);
            }
            target.set(balance);
        }
    }
    
    /**
     * Unsets the "Balance" element
     */
    public void unsetBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BALANCE$20, 0);
        }
    }
}
