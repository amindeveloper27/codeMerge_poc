/*
 * XML Type:  PhoneListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML PhoneListType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class PhoneListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType
{
    private static final long serialVersionUID = 1L;
    
    public PhoneListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName COUNTRYCODE$0 = 
        new javax.xml.namespace.QName("", "CountryCode");
    private static final javax.xml.namespace.QName CITYCODE$2 = 
        new javax.xml.namespace.QName("", "CityCode");
    private static final javax.xml.namespace.QName EXTNUM$4 = 
        new javax.xml.namespace.QName("", "ExtNum");
    private static final javax.xml.namespace.QName FULLNAMEEN$6 = 
        new javax.xml.namespace.QName("", "FullNameEn");
    private static final javax.xml.namespace.QName CONTACTVALUE$8 = 
        new javax.xml.namespace.QName("", "ContactValue");
    private static final javax.xml.namespace.QName CONTACTTYPE$10 = 
        new javax.xml.namespace.QName("", "ContactType");
    private static final javax.xml.namespace.QName ISPRIMARY$12 = 
        new javax.xml.namespace.QName("", "IsPrimary");
    
    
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.CountryCodeType xgetCountryCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.CountryCodeType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.CountryCodeType)get_store().find_element_user(COUNTRYCODE$0, 0);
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
    public void xsetCountryCode(com.cibeg.www.esb.common.v6_0.simpletypes.CountryCodeType countryCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.CountryCodeType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.CountryCodeType)get_store().find_element_user(COUNTRYCODE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.CountryCodeType)get_store().add_element_user(COUNTRYCODE$0);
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
     * Gets the "CityCode" element
     */
    public java.lang.String getCityCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CITYCODE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CityCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.CityCodeType xgetCityCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.CityCodeType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.CityCodeType)get_store().find_element_user(CITYCODE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "CityCode" element
     */
    public boolean isSetCityCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CITYCODE$2) != 0;
        }
    }
    
    /**
     * Sets the "CityCode" element
     */
    public void setCityCode(java.lang.String cityCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CITYCODE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CITYCODE$2);
            }
            target.setStringValue(cityCode);
        }
    }
    
    /**
     * Sets (as xml) the "CityCode" element
     */
    public void xsetCityCode(com.cibeg.www.esb.common.v6_0.simpletypes.CityCodeType cityCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.CityCodeType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.CityCodeType)get_store().find_element_user(CITYCODE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.CityCodeType)get_store().add_element_user(CITYCODE$2);
            }
            target.set(cityCode);
        }
    }
    
    /**
     * Unsets the "CityCode" element
     */
    public void unsetCityCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CITYCODE$2, 0);
        }
    }
    
    /**
     * Gets the "ExtNum" element
     */
    public java.lang.String getExtNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXTNUM$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ExtNum" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.ExtNumType xgetExtNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ExtNumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ExtNumType)get_store().find_element_user(EXTNUM$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "ExtNum" element
     */
    public boolean isSetExtNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EXTNUM$4) != 0;
        }
    }
    
    /**
     * Sets the "ExtNum" element
     */
    public void setExtNum(java.lang.String extNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXTNUM$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXTNUM$4);
            }
            target.setStringValue(extNum);
        }
    }
    
    /**
     * Sets (as xml) the "ExtNum" element
     */
    public void xsetExtNum(com.cibeg.www.esb.common.v6_0.simpletypes.ExtNumType extNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ExtNumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ExtNumType)get_store().find_element_user(EXTNUM$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.ExtNumType)get_store().add_element_user(EXTNUM$4);
            }
            target.set(extNum);
        }
    }
    
    /**
     * Unsets the "ExtNum" element
     */
    public void unsetExtNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EXTNUM$4, 0);
        }
    }
    
    /**
     * Gets the "FullNameEn" element
     */
    public java.lang.String getFullNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FULLNAMEEN$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FullNameEn" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.FullNameEnType xgetFullNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.FullNameEnType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.FullNameEnType)get_store().find_element_user(FULLNAMEEN$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "FullNameEn" element
     */
    public boolean isSetFullNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FULLNAMEEN$6) != 0;
        }
    }
    
    /**
     * Sets the "FullNameEn" element
     */
    public void setFullNameEn(java.lang.String fullNameEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FULLNAMEEN$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FULLNAMEEN$6);
            }
            target.setStringValue(fullNameEn);
        }
    }
    
    /**
     * Sets (as xml) the "FullNameEn" element
     */
    public void xsetFullNameEn(com.cibeg.www.esb.common.v6_0.simpletypes.FullNameEnType fullNameEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.FullNameEnType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.FullNameEnType)get_store().find_element_user(FULLNAMEEN$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.FullNameEnType)get_store().add_element_user(FULLNAMEEN$6);
            }
            target.set(fullNameEn);
        }
    }
    
    /**
     * Unsets the "FullNameEn" element
     */
    public void unsetFullNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FULLNAMEEN$6, 0);
        }
    }
    
    /**
     * Gets the "ContactValue" element
     */
    public java.lang.String getContactValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTACTVALUE$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ContactValue" element
     */
    public org.apache.xmlbeans.XmlString xgetContactValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CONTACTVALUE$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "ContactValue" element
     */
    public boolean isSetContactValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONTACTVALUE$8) != 0;
        }
    }
    
    /**
     * Sets the "ContactValue" element
     */
    public void setContactValue(java.lang.String contactValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTACTVALUE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONTACTVALUE$8);
            }
            target.setStringValue(contactValue);
        }
    }
    
    /**
     * Sets (as xml) the "ContactValue" element
     */
    public void xsetContactValue(org.apache.xmlbeans.XmlString contactValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CONTACTVALUE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CONTACTVALUE$8);
            }
            target.set(contactValue);
        }
    }
    
    /**
     * Unsets the "ContactValue" element
     */
    public void unsetContactValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONTACTVALUE$8, 0);
        }
    }
    
    /**
     * Gets the "ContactType" element
     */
    public java.lang.String getContactType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTACTTYPE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ContactType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.ContactTypeOpenEnumType xgetContactType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.ContactTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.ContactTypeOpenEnumType)get_store().find_element_user(CONTACTTYPE$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "ContactType" element
     */
    public boolean isSetContactType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONTACTTYPE$10) != 0;
        }
    }
    
    /**
     * Sets the "ContactType" element
     */
    public void setContactType(java.lang.String contactType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTACTTYPE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONTACTTYPE$10);
            }
            target.setStringValue(contactType);
        }
    }
    
    /**
     * Sets (as xml) the "ContactType" element
     */
    public void xsetContactType(com.cibeg.www.esb.common.v6_0.enums.ContactTypeOpenEnumType contactType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.ContactTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.ContactTypeOpenEnumType)get_store().find_element_user(CONTACTTYPE$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.ContactTypeOpenEnumType)get_store().add_element_user(CONTACTTYPE$10);
            }
            target.set(contactType);
        }
    }
    
    /**
     * Unsets the "ContactType" element
     */
    public void unsetContactType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONTACTTYPE$10, 0);
        }
    }
    
    /**
     * Gets the "IsPrimary" element
     */
    public boolean getIsPrimary()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISPRIMARY$12, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "IsPrimary" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetIsPrimary()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ISPRIMARY$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "IsPrimary" element
     */
    public boolean isSetIsPrimary()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISPRIMARY$12) != 0;
        }
    }
    
    /**
     * Sets the "IsPrimary" element
     */
    public void setIsPrimary(boolean isPrimary)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISPRIMARY$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISPRIMARY$12);
            }
            target.setBooleanValue(isPrimary);
        }
    }
    
    /**
     * Sets (as xml) the "IsPrimary" element
     */
    public void xsetIsPrimary(org.apache.xmlbeans.XmlBoolean isPrimary)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ISPRIMARY$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(ISPRIMARY$12);
            }
            target.set(isPrimary);
        }
    }
    
    /**
     * Unsets the "IsPrimary" element
     */
    public void unsetIsPrimary()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISPRIMARY$12, 0);
        }
    }
}
