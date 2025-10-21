/*
 * XML Type:  CreditorDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.payments.CreditorDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.payments.impl;
/**
 * An XML CreditorDataType(@http://www.cibeg.com/esb/financial/objects/v2.0/payments).
 *
 * This is a complex type.
 */
public class CreditorDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.payments.CreditorDataType
{
    
    public CreditorDataTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName COUNTRYCODE$0 = 
        new javax.xml.namespace.QName("", "CountryCode");
    private static final javax.xml.namespace.QName FIDATA$2 = 
        new javax.xml.namespace.QName("", "FIData");
    private static final javax.xml.namespace.QName CREDITORNAME$4 = 
        new javax.xml.namespace.QName("", "CreditorName");
    private static final javax.xml.namespace.QName ACCTINFO$6 = 
        new javax.xml.namespace.QName("", "AcctInfo");
    
    
    /**
     * Gets the "CountryCode" element
     */
    public java.lang.String getCountryCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRYCODE$0, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COUNTRYCODE$0, 0);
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
            return get_store().count_elements(COUNTRYCODE$0) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRYCODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COUNTRYCODE$0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COUNTRYCODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COUNTRYCODE$0);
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
            get_store().remove_element(COUNTRYCODE$0, 0);
        }
    }
    
    /**
     * Gets the "FIData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType getFIData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType)get_store().find_element_user(FIDATA$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "FIData" element
     */
    public boolean isSetFIData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FIDATA$2) != 0;
        }
    }
    
    /**
     * Sets the "FIData" element
     */
    public void setFIData(com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType fiData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType)get_store().find_element_user(FIDATA$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType)get_store().add_element_user(FIDATA$2);
            }
            target.set(fiData);
        }
    }
    
    /**
     * Appends and returns a new empty "FIData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType addNewFIData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType)get_store().add_element_user(FIDATA$2);
            return target;
        }
    }
    
    /**
     * Unsets the "FIData" element
     */
    public void unsetFIData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FIDATA$2, 0);
        }
    }
    
    /**
     * Gets the "CreditorName" element
     */
    public java.lang.String getCreditorName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITORNAME$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CreditorName" element
     */
    public org.apache.xmlbeans.XmlString xgetCreditorName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CREDITORNAME$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "CreditorName" element
     */
    public boolean isSetCreditorName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITORNAME$4) != 0;
        }
    }
    
    /**
     * Sets the "CreditorName" element
     */
    public void setCreditorName(java.lang.String creditorName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITORNAME$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CREDITORNAME$4);
            }
            target.setStringValue(creditorName);
        }
    }
    
    /**
     * Sets (as xml) the "CreditorName" element
     */
    public void xsetCreditorName(org.apache.xmlbeans.XmlString creditorName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CREDITORNAME$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CREDITORNAME$4);
            }
            target.set(creditorName);
        }
    }
    
    /**
     * Unsets the "CreditorName" element
     */
    public void unsetCreditorName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITORNAME$4, 0);
        }
    }
    
    /**
     * Gets the "AcctInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType getAcctInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType)get_store().find_element_user(ACCTINFO$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AcctInfo" element
     */
    public boolean isSetAcctInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTINFO$6) != 0;
        }
    }
    
    /**
     * Sets the "AcctInfo" element
     */
    public void setAcctInfo(com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType acctInfo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType)get_store().find_element_user(ACCTINFO$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType)get_store().add_element_user(ACCTINFO$6);
            }
            target.set(acctInfo);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType addNewAcctInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.PmtAcctInfoType)get_store().add_element_user(ACCTINFO$6);
            return target;
        }
    }
    
    /**
     * Unsets the "AcctInfo" element
     */
    public void unsetAcctInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTINFO$6, 0);
        }
    }
}
