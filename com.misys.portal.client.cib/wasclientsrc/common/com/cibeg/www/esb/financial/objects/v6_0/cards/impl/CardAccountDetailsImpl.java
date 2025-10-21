/*
 * XML Type:  CardAccountDetails
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cards.CardAccountDetails
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cards.impl;
/**
 * An XML CardAccountDetails(@http://www.cibeg.com/esb/financial/objects/v6.0/cards).
 *
 * This is a complex type.
 */
public class CardAccountDetailsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cards.CardAccountDetails
{
    private static final long serialVersionUID = 1L;
    
    public CardAccountDetailsImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCOUNTNUMBER$0 = 
        new javax.xml.namespace.QName("", "AccountNumber");
    private static final javax.xml.namespace.QName ACCOUNTTITLE$2 = 
        new javax.xml.namespace.QName("", "AccountTitle");
    private static final javax.xml.namespace.QName ISDEFAULT$4 = 
        new javax.xml.namespace.QName("", "IsDefault");
    private static final javax.xml.namespace.QName CURRENCY$6 = 
        new javax.xml.namespace.QName("", "Currency");
    private static final javax.xml.namespace.QName ACCOUNTTYPE$8 = 
        new javax.xml.namespace.QName("", "AccountType");
    
    
    /**
     * Gets the "AccountNumber" element
     */
    public java.lang.String getAccountNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTNUMBER$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AccountNumber" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType xgetAccountNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().find_element_user(ACCOUNTNUMBER$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AccountNumber" element
     */
    public void setAccountNumber(java.lang.String accountNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTNUMBER$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNTNUMBER$0);
            }
            target.setStringValue(accountNumber);
        }
    }
    
    /**
     * Sets (as xml) the "AccountNumber" element
     */
    public void xsetAccountNumber(com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType accountNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().find_element_user(ACCOUNTNUMBER$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().add_element_user(ACCOUNTNUMBER$0);
            }
            target.set(accountNumber);
        }
    }
    
    /**
     * Gets the "AccountTitle" element
     */
    public java.lang.String getAccountTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTTITLE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AccountTitle" element
     */
    public org.apache.xmlbeans.XmlString xgetAccountTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTTITLE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "AccountTitle" element
     */
    public boolean isSetAccountTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCOUNTTITLE$2) != 0;
        }
    }
    
    /**
     * Sets the "AccountTitle" element
     */
    public void setAccountTitle(java.lang.String accountTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTTITLE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNTTITLE$2);
            }
            target.setStringValue(accountTitle);
        }
    }
    
    /**
     * Sets (as xml) the "AccountTitle" element
     */
    public void xsetAccountTitle(org.apache.xmlbeans.XmlString accountTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTTITLE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCOUNTTITLE$2);
            }
            target.set(accountTitle);
        }
    }
    
    /**
     * Unsets the "AccountTitle" element
     */
    public void unsetAccountTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCOUNTTITLE$2, 0);
        }
    }
    
    /**
     * Gets the "IsDefault" element
     */
    public boolean getIsDefault()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISDEFAULT$4, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "IsDefault" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetIsDefault()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ISDEFAULT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "IsDefault" element
     */
    public boolean isSetIsDefault()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISDEFAULT$4) != 0;
        }
    }
    
    /**
     * Sets the "IsDefault" element
     */
    public void setIsDefault(boolean isDefault)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISDEFAULT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISDEFAULT$4);
            }
            target.setBooleanValue(isDefault);
        }
    }
    
    /**
     * Sets (as xml) the "IsDefault" element
     */
    public void xsetIsDefault(org.apache.xmlbeans.XmlBoolean isDefault)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ISDEFAULT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(ISDEFAULT$4);
            }
            target.set(isDefault);
        }
    }
    
    /**
     * Unsets the "IsDefault" element
     */
    public void unsetIsDefault()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISDEFAULT$4, 0);
        }
    }
    
    /**
     * Gets the "Currency" element
     */
    public java.lang.String getCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCY$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Currency" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType xgetCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType)get_store().find_element_user(CURRENCY$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "Currency" element
     */
    public boolean isSetCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURRENCY$6) != 0;
        }
    }
    
    /**
     * Sets the "Currency" element
     */
    public void setCurrency(java.lang.String currency)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCY$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURRENCY$6);
            }
            target.setStringValue(currency);
        }
    }
    
    /**
     * Sets (as xml) the "Currency" element
     */
    public void xsetCurrency(com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType currency)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType)get_store().find_element_user(CURRENCY$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType)get_store().add_element_user(CURRENCY$6);
            }
            target.set(currency);
        }
    }
    
    /**
     * Unsets the "Currency" element
     */
    public void unsetCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURRENCY$6, 0);
        }
    }
    
    /**
     * Gets the "AccountType" element
     */
    public java.lang.String getAccountType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTTYPE$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AccountType" element
     */
    public org.apache.xmlbeans.XmlString xgetAccountType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTTYPE$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "AccountType" element
     */
    public boolean isSetAccountType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCOUNTTYPE$8) != 0;
        }
    }
    
    /**
     * Sets the "AccountType" element
     */
    public void setAccountType(java.lang.String accountType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTTYPE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNTTYPE$8);
            }
            target.setStringValue(accountType);
        }
    }
    
    /**
     * Sets (as xml) the "AccountType" element
     */
    public void xsetAccountType(org.apache.xmlbeans.XmlString accountType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTTYPE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCOUNTTYPE$8);
            }
            target.set(accountType);
        }
    }
    
    /**
     * Unsets the "AccountType" element
     */
    public void unsetAccountType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCOUNTTYPE$8, 0);
        }
    }
}
