/*
 * XML Type:  OperatingCountry
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.OperatingCountry
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML OperatingCountry(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class OperatingCountryImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.OperatingCountry
{
    private static final long serialVersionUID = 1L;
    
    public OperatingCountryImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName COUNTRYNAME$0 = 
        new javax.xml.namespace.QName("", "CountryName");
    
    
    /**
     * Gets the "CountryName" element
     */
    public java.lang.String getCountryName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRYNAME$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CountryName" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type xgetCountryName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(COUNTRYNAME$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "CountryName" element
     */
    public boolean isSetCountryName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COUNTRYNAME$0) != 0;
        }
    }
    
    /**
     * Sets the "CountryName" element
     */
    public void setCountryName(java.lang.String countryName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRYNAME$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COUNTRYNAME$0);
            }
            target.setStringValue(countryName);
        }
    }
    
    /**
     * Sets (as xml) the "CountryName" element
     */
    public void xsetCountryName(com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type countryName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(COUNTRYNAME$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().add_element_user(COUNTRYNAME$0);
            }
            target.set(countryName);
        }
    }
    
    /**
     * Unsets the "CountryName" element
     */
    public void unsetCountryName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COUNTRYNAME$0, 0);
        }
    }
}
