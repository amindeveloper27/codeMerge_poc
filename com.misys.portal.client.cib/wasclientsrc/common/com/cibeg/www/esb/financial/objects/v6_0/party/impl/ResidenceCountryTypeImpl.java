/*
 * XML Type:  ResidenceCountryType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML ResidenceCountryType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class ResidenceCountryTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType
{
    private static final long serialVersionUID = 1L;
    
    public ResidenceCountryTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName COUNTRYCODESOURCE$0 = 
        new javax.xml.namespace.QName("", "CountryCodeSource");
    private static final javax.xml.namespace.QName COUNTRYCODEVALUE$2 = 
        new javax.xml.namespace.QName("", "CountryCodeValue");
    
    
    /**
     * Gets the "CountryCodeSource" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType.CountryCodeSource.Enum getCountryCodeSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRYCODESOURCE$0, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType.CountryCodeSource.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CountryCodeSource" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType.CountryCodeSource xgetCountryCodeSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType.CountryCodeSource target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType.CountryCodeSource)get_store().find_element_user(COUNTRYCODESOURCE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "CountryCodeSource" element
     */
    public boolean isSetCountryCodeSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COUNTRYCODESOURCE$0) != 0;
        }
    }
    
    /**
     * Sets the "CountryCodeSource" element
     */
    public void setCountryCodeSource(com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType.CountryCodeSource.Enum countryCodeSource)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRYCODESOURCE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COUNTRYCODESOURCE$0);
            }
            target.setEnumValue(countryCodeSource);
        }
    }
    
    /**
     * Sets (as xml) the "CountryCodeSource" element
     */
    public void xsetCountryCodeSource(com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType.CountryCodeSource countryCodeSource)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType.CountryCodeSource target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType.CountryCodeSource)get_store().find_element_user(COUNTRYCODESOURCE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType.CountryCodeSource)get_store().add_element_user(COUNTRYCODESOURCE$0);
            }
            target.set(countryCodeSource);
        }
    }
    
    /**
     * Unsets the "CountryCodeSource" element
     */
    public void unsetCountryCodeSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COUNTRYCODESOURCE$0, 0);
        }
    }
    
    /**
     * Gets the "CountryCodeValue" element
     */
    public java.lang.String getCountryCodeValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRYCODEVALUE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CountryCodeValue" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C2Type xgetCountryCodeValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C2Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C2Type)get_store().find_element_user(COUNTRYCODEVALUE$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CountryCodeValue" element
     */
    public void setCountryCodeValue(java.lang.String countryCodeValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRYCODEVALUE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COUNTRYCODEVALUE$2);
            }
            target.setStringValue(countryCodeValue);
        }
    }
    
    /**
     * Sets (as xml) the "CountryCodeValue" element
     */
    public void xsetCountryCodeValue(com.cibeg.www.esb.common.v6_0.simpletypes.C2Type countryCodeValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C2Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C2Type)get_store().find_element_user(COUNTRYCODEVALUE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C2Type)get_store().add_element_user(COUNTRYCODEVALUE$2);
            }
            target.set(countryCodeValue);
        }
    }
    /**
     * An XML CountryCodeSource(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType$CountryCodeSource.
     */
    public static class CountryCodeSourceImpl extends org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx implements com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType.CountryCodeSource
    {
        private static final long serialVersionUID = 1L;
        
        public CountryCodeSourceImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected CountryCodeSourceImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
