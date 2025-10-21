/*
 * XML Type:  CountrycodeType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.commontypes.CountrycodeType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.commontypes.impl;
/**
 * An XML CountrycodeType(@http://www.cibeg.com/esb/financial/objects/v5.5/commontypes).
 *
 * This is a complex type.
 */
public class CountrycodeTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.commontypes.CountrycodeType
{
    private static final long serialVersionUID = 1L;
    
    public CountrycodeTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName COUNTRYCODEVALUE$0 = 
        new javax.xml.namespace.QName("", "CountrycodeValue");
    private static final javax.xml.namespace.QName COUNTRYCODESOURCE$2 = 
        new javax.xml.namespace.QName("", "Countrycodesource");
    
    
    /**
     * Gets the "CountrycodeValue" element
     */
    public java.lang.String getCountrycodeValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRYCODEVALUE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CountrycodeValue" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.CountrycodeValueOpenEnumType xgetCountrycodeValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.CountrycodeValueOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.CountrycodeValueOpenEnumType)get_store().find_element_user(COUNTRYCODEVALUE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CountrycodeValue" element
     */
    public void setCountrycodeValue(java.lang.String countrycodeValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRYCODEVALUE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COUNTRYCODEVALUE$0);
            }
            target.setStringValue(countrycodeValue);
        }
    }
    
    /**
     * Sets (as xml) the "CountrycodeValue" element
     */
    public void xsetCountrycodeValue(com.cibeg.www.esb.common.v5_5.enums.CountrycodeValueOpenEnumType countrycodeValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.CountrycodeValueOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.CountrycodeValueOpenEnumType)get_store().find_element_user(COUNTRYCODEVALUE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.CountrycodeValueOpenEnumType)get_store().add_element_user(COUNTRYCODEVALUE$0);
            }
            target.set(countrycodeValue);
        }
    }
    
    /**
     * Gets the "Countrycodesource" element
     */
    public java.lang.String getCountrycodesource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRYCODESOURCE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Countrycodesource" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.CountrycodesourceOpenEnumType xgetCountrycodesource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.CountrycodesourceOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.CountrycodesourceOpenEnumType)get_store().find_element_user(COUNTRYCODESOURCE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Countrycodesource" element
     */
    public boolean isSetCountrycodesource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COUNTRYCODESOURCE$2) != 0;
        }
    }
    
    /**
     * Sets the "Countrycodesource" element
     */
    public void setCountrycodesource(java.lang.String countrycodesource)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRYCODESOURCE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COUNTRYCODESOURCE$2);
            }
            target.setStringValue(countrycodesource);
        }
    }
    
    /**
     * Sets (as xml) the "Countrycodesource" element
     */
    public void xsetCountrycodesource(com.cibeg.www.esb.common.v5_5.enums.CountrycodesourceOpenEnumType countrycodesource)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.CountrycodesourceOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.CountrycodesourceOpenEnumType)get_store().find_element_user(COUNTRYCODESOURCE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.CountrycodesourceOpenEnumType)get_store().add_element_user(COUNTRYCODESOURCE$2);
            }
            target.set(countrycodesource);
        }
    }
    
    /**
     * Unsets the "Countrycodesource" element
     */
    public void unsetCountrycodesource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COUNTRYCODESOURCE$2, 0);
        }
    }
}
