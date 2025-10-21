/*
 * XML Type:  PersonDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.party.PersonDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.party.impl;
/**
 * An XML PersonDataType(@http://www.cibeg.com/esb/financial/objects/v2.0/party).
 *
 * This is a complex type.
 */
public class PersonDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.party.PersonDataType
{
    
    public PersonDataTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FIRSTNAMEEN$0 = 
        new javax.xml.namespace.QName("", "FirstNameEn");
    private static final javax.xml.namespace.QName LASTNAMEEN$2 = 
        new javax.xml.namespace.QName("", "LastNameEn");
    private static final javax.xml.namespace.QName FULLNAMEEN$4 = 
        new javax.xml.namespace.QName("", "FullNameEn");
    private static final javax.xml.namespace.QName NAMEAR$6 = 
        new javax.xml.namespace.QName("", "NameAr");
    private static final javax.xml.namespace.QName ADDRESSAR$8 = 
        new javax.xml.namespace.QName("", "AddressAr");
    private static final javax.xml.namespace.QName BIRTHDT$10 = 
        new javax.xml.namespace.QName("", "BirthDt");
    private static final javax.xml.namespace.QName GENDER$12 = 
        new javax.xml.namespace.QName("", "Gender");
    private static final javax.xml.namespace.QName OCCUPATION$14 = 
        new javax.xml.namespace.QName("", "Occupation");
    private static final javax.xml.namespace.QName NATIONALITY$16 = 
        new javax.xml.namespace.QName("", "Nationality");
    private static final javax.xml.namespace.QName HOMEADDR$18 = 
        new javax.xml.namespace.QName("", "HomeAddr");
    private static final javax.xml.namespace.QName WORKADDR$20 = 
        new javax.xml.namespace.QName("", "WorkAddr");
    private static final javax.xml.namespace.QName POSTALCODE$22 = 
        new javax.xml.namespace.QName("", "PostalCode");
    private static final javax.xml.namespace.QName EMAILADDRLIST$24 = 
        new javax.xml.namespace.QName("", "EmailAddrList");
    private static final javax.xml.namespace.QName RESIDENCECOUNTRY$26 = 
        new javax.xml.namespace.QName("", "ResidenceCountry");
    private static final javax.xml.namespace.QName PHONELIST$28 = 
        new javax.xml.namespace.QName("", "PhoneList");
    
    
    /**
     * Gets the "FirstNameEn" element
     */
    public java.lang.String getFirstNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIRSTNAMEEN$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FirstNameEn" element
     */
    public org.apache.xmlbeans.XmlString xgetFirstNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FIRSTNAMEEN$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "FirstNameEn" element
     */
    public boolean isSetFirstNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FIRSTNAMEEN$0) != 0;
        }
    }
    
    /**
     * Sets the "FirstNameEn" element
     */
    public void setFirstNameEn(java.lang.String firstNameEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIRSTNAMEEN$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FIRSTNAMEEN$0);
            }
            target.setStringValue(firstNameEn);
        }
    }
    
    /**
     * Sets (as xml) the "FirstNameEn" element
     */
    public void xsetFirstNameEn(org.apache.xmlbeans.XmlString firstNameEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FIRSTNAMEEN$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FIRSTNAMEEN$0);
            }
            target.set(firstNameEn);
        }
    }
    
    /**
     * Unsets the "FirstNameEn" element
     */
    public void unsetFirstNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FIRSTNAMEEN$0, 0);
        }
    }
    
    /**
     * Gets the "LastNameEn" element
     */
    public java.lang.String getLastNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTNAMEEN$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LastNameEn" element
     */
    public org.apache.xmlbeans.XmlString xgetLastNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LASTNAMEEN$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "LastNameEn" element
     */
    public boolean isSetLastNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LASTNAMEEN$2) != 0;
        }
    }
    
    /**
     * Sets the "LastNameEn" element
     */
    public void setLastNameEn(java.lang.String lastNameEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTNAMEEN$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LASTNAMEEN$2);
            }
            target.setStringValue(lastNameEn);
        }
    }
    
    /**
     * Sets (as xml) the "LastNameEn" element
     */
    public void xsetLastNameEn(org.apache.xmlbeans.XmlString lastNameEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LASTNAMEEN$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LASTNAMEEN$2);
            }
            target.set(lastNameEn);
        }
    }
    
    /**
     * Unsets the "LastNameEn" element
     */
    public void unsetLastNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LASTNAMEEN$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FULLNAMEEN$4, 0);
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
    public org.apache.xmlbeans.XmlString xgetFullNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FULLNAMEEN$4, 0);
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
            return get_store().count_elements(FULLNAMEEN$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FULLNAMEEN$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FULLNAMEEN$4);
            }
            target.setStringValue(fullNameEn);
        }
    }
    
    /**
     * Sets (as xml) the "FullNameEn" element
     */
    public void xsetFullNameEn(org.apache.xmlbeans.XmlString fullNameEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FULLNAMEEN$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FULLNAMEEN$4);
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
            get_store().remove_element(FULLNAMEEN$4, 0);
        }
    }
    
    /**
     * Gets the "NameAr" element
     */
    public java.lang.String getNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAMEAR$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "NameAr" element
     */
    public org.apache.xmlbeans.XmlString xgetNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NAMEAR$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "NameAr" element
     */
    public boolean isSetNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NAMEAR$6) != 0;
        }
    }
    
    /**
     * Sets the "NameAr" element
     */
    public void setNameAr(java.lang.String nameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAMEAR$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAMEAR$6);
            }
            target.setStringValue(nameAr);
        }
    }
    
    /**
     * Sets (as xml) the "NameAr" element
     */
    public void xsetNameAr(org.apache.xmlbeans.XmlString nameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NAMEAR$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(NAMEAR$6);
            }
            target.set(nameAr);
        }
    }
    
    /**
     * Unsets the "NameAr" element
     */
    public void unsetNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NAMEAR$6, 0);
        }
    }
    
    /**
     * Gets the "AddressAr" element
     */
    public java.lang.String getAddressAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESSAR$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AddressAr" element
     */
    public org.apache.xmlbeans.XmlString xgetAddressAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ADDRESSAR$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "AddressAr" element
     */
    public boolean isSetAddressAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDRESSAR$8) != 0;
        }
    }
    
    /**
     * Sets the "AddressAr" element
     */
    public void setAddressAr(java.lang.String addressAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESSAR$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDRESSAR$8);
            }
            target.setStringValue(addressAr);
        }
    }
    
    /**
     * Sets (as xml) the "AddressAr" element
     */
    public void xsetAddressAr(org.apache.xmlbeans.XmlString addressAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ADDRESSAR$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ADDRESSAR$8);
            }
            target.set(addressAr);
        }
    }
    
    /**
     * Unsets the "AddressAr" element
     */
    public void unsetAddressAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDRESSAR$8, 0);
        }
    }
    
    /**
     * Gets the "BirthDt" element
     */
    public java.util.Calendar getBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHDT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "BirthDt" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(BIRTHDT$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "BirthDt" element
     */
    public boolean isSetBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BIRTHDT$10) != 0;
        }
    }
    
    /**
     * Sets the "BirthDt" element
     */
    public void setBirthDt(java.util.Calendar birthDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHDT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BIRTHDT$10);
            }
            target.setCalendarValue(birthDt);
        }
    }
    
    /**
     * Sets (as xml) the "BirthDt" element
     */
    public void xsetBirthDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType birthDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(BIRTHDT$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(BIRTHDT$10);
            }
            target.set(birthDt);
        }
    }
    
    /**
     * Unsets the "BirthDt" element
     */
    public void unsetBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BIRTHDT$10, 0);
        }
    }
    
    /**
     * Gets the "Gender" element
     */
    public java.lang.String getGender()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GENDER$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Gender" element
     */
    public org.apache.xmlbeans.XmlString xgetGender()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GENDER$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "Gender" element
     */
    public boolean isSetGender()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GENDER$12) != 0;
        }
    }
    
    /**
     * Sets the "Gender" element
     */
    public void setGender(java.lang.String gender)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GENDER$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GENDER$12);
            }
            target.setStringValue(gender);
        }
    }
    
    /**
     * Sets (as xml) the "Gender" element
     */
    public void xsetGender(org.apache.xmlbeans.XmlString gender)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GENDER$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(GENDER$12);
            }
            target.set(gender);
        }
    }
    
    /**
     * Unsets the "Gender" element
     */
    public void unsetGender()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GENDER$12, 0);
        }
    }
    
    /**
     * Gets the "Occupation" element
     */
    public java.lang.String getOccupation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OCCUPATION$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Occupation" element
     */
    public org.apache.xmlbeans.XmlString xgetOccupation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OCCUPATION$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "Occupation" element
     */
    public boolean isSetOccupation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OCCUPATION$14) != 0;
        }
    }
    
    /**
     * Sets the "Occupation" element
     */
    public void setOccupation(java.lang.String occupation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OCCUPATION$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OCCUPATION$14);
            }
            target.setStringValue(occupation);
        }
    }
    
    /**
     * Sets (as xml) the "Occupation" element
     */
    public void xsetOccupation(org.apache.xmlbeans.XmlString occupation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OCCUPATION$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OCCUPATION$14);
            }
            target.set(occupation);
        }
    }
    
    /**
     * Unsets the "Occupation" element
     */
    public void unsetOccupation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OCCUPATION$14, 0);
        }
    }
    
    /**
     * Gets the "Nationality" element
     */
    public java.lang.String getNationality()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NATIONALITY$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Nationality" element
     */
    public org.apache.xmlbeans.XmlString xgetNationality()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NATIONALITY$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "Nationality" element
     */
    public boolean isSetNationality()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NATIONALITY$16) != 0;
        }
    }
    
    /**
     * Sets the "Nationality" element
     */
    public void setNationality(java.lang.String nationality)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NATIONALITY$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NATIONALITY$16);
            }
            target.setStringValue(nationality);
        }
    }
    
    /**
     * Sets (as xml) the "Nationality" element
     */
    public void xsetNationality(org.apache.xmlbeans.XmlString nationality)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NATIONALITY$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(NATIONALITY$16);
            }
            target.set(nationality);
        }
    }
    
    /**
     * Unsets the "Nationality" element
     */
    public void unsetNationality()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NATIONALITY$16, 0);
        }
    }
    
    /**
     * Gets the "HomeAddr" element
     */
    public java.lang.String getHomeAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOMEADDR$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "HomeAddr" element
     */
    public org.apache.xmlbeans.XmlString xgetHomeAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(HOMEADDR$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "HomeAddr" element
     */
    public boolean isSetHomeAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HOMEADDR$18) != 0;
        }
    }
    
    /**
     * Sets the "HomeAddr" element
     */
    public void setHomeAddr(java.lang.String homeAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOMEADDR$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HOMEADDR$18);
            }
            target.setStringValue(homeAddr);
        }
    }
    
    /**
     * Sets (as xml) the "HomeAddr" element
     */
    public void xsetHomeAddr(org.apache.xmlbeans.XmlString homeAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(HOMEADDR$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(HOMEADDR$18);
            }
            target.set(homeAddr);
        }
    }
    
    /**
     * Unsets the "HomeAddr" element
     */
    public void unsetHomeAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HOMEADDR$18, 0);
        }
    }
    
    /**
     * Gets the "WorkAddr" element
     */
    public java.lang.String getWorkAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WORKADDR$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "WorkAddr" element
     */
    public org.apache.xmlbeans.XmlString xgetWorkAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(WORKADDR$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "WorkAddr" element
     */
    public boolean isSetWorkAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(WORKADDR$20) != 0;
        }
    }
    
    /**
     * Sets the "WorkAddr" element
     */
    public void setWorkAddr(java.lang.String workAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WORKADDR$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(WORKADDR$20);
            }
            target.setStringValue(workAddr);
        }
    }
    
    /**
     * Sets (as xml) the "WorkAddr" element
     */
    public void xsetWorkAddr(org.apache.xmlbeans.XmlString workAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(WORKADDR$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(WORKADDR$20);
            }
            target.set(workAddr);
        }
    }
    
    /**
     * Unsets the "WorkAddr" element
     */
    public void unsetWorkAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(WORKADDR$20, 0);
        }
    }
    
    /**
     * Gets the "PostalCode" element
     */
    public java.lang.String getPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTALCODE$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PostalCode" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C11Type xgetPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C11Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C11Type)get_store().find_element_user(POSTALCODE$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "PostalCode" element
     */
    public boolean isSetPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POSTALCODE$22) != 0;
        }
    }
    
    /**
     * Sets the "PostalCode" element
     */
    public void setPostalCode(java.lang.String postalCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTALCODE$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POSTALCODE$22);
            }
            target.setStringValue(postalCode);
        }
    }
    
    /**
     * Sets (as xml) the "PostalCode" element
     */
    public void xsetPostalCode(com.cibeg.www.esb.common.v2_0.simpletypes.C11Type postalCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C11Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C11Type)get_store().find_element_user(POSTALCODE$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C11Type)get_store().add_element_user(POSTALCODE$22);
            }
            target.set(postalCode);
        }
    }
    
    /**
     * Unsets the "PostalCode" element
     */
    public void unsetPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POSTALCODE$22, 0);
        }
    }
    
    /**
     * Gets array of all "EmailAddrList" elements
     */
    public java.lang.String[] getEmailAddrListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(EMAILADDRLIST$24, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "EmailAddrList" element
     */
    public java.lang.String getEmailAddrListArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAILADDRLIST$24, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "EmailAddrList" elements
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.EmailType[] xgetEmailAddrListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(EMAILADDRLIST$24, targetList);
            com.cibeg.www.esb.common.v2_0.simpletypes.EmailType[] result = new com.cibeg.www.esb.common.v2_0.simpletypes.EmailType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "EmailAddrList" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.EmailType xgetEmailAddrListArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.EmailType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.EmailType)get_store().find_element_user(EMAILADDRLIST$24, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return (com.cibeg.www.esb.common.v2_0.simpletypes.EmailType)target;
        }
    }
    
    /**
     * Returns number of "EmailAddrList" element
     */
    public int sizeOfEmailAddrListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMAILADDRLIST$24);
        }
    }
    
    /**
     * Sets array of all "EmailAddrList" element
     */
    public void setEmailAddrListArray(java.lang.String[] emailAddrListArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(emailAddrListArray, EMAILADDRLIST$24);
        }
    }
    
    /**
     * Sets ith "EmailAddrList" element
     */
    public void setEmailAddrListArray(int i, java.lang.String emailAddrList)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAILADDRLIST$24, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(emailAddrList);
        }
    }
    
    /**
     * Sets (as xml) array of all "EmailAddrList" element
     */
    public void xsetEmailAddrListArray(com.cibeg.www.esb.common.v2_0.simpletypes.EmailType[]emailAddrListArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(emailAddrListArray, EMAILADDRLIST$24);
        }
    }
    
    /**
     * Sets (as xml) ith "EmailAddrList" element
     */
    public void xsetEmailAddrListArray(int i, com.cibeg.www.esb.common.v2_0.simpletypes.EmailType emailAddrList)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.EmailType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.EmailType)get_store().find_element_user(EMAILADDRLIST$24, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(emailAddrList);
        }
    }
    
    /**
     * Inserts the value as the ith "EmailAddrList" element
     */
    public void insertEmailAddrList(int i, java.lang.String emailAddrList)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(EMAILADDRLIST$24, i);
            target.setStringValue(emailAddrList);
        }
    }
    
    /**
     * Appends the value as the last "EmailAddrList" element
     */
    public void addEmailAddrList(java.lang.String emailAddrList)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMAILADDRLIST$24);
            target.setStringValue(emailAddrList);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "EmailAddrList" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.EmailType insertNewEmailAddrList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.EmailType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.EmailType)get_store().insert_element_user(EMAILADDRLIST$24, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "EmailAddrList" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.EmailType addNewEmailAddrList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.EmailType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.EmailType)get_store().add_element_user(EMAILADDRLIST$24);
            return target;
        }
    }
    
    /**
     * Removes the ith "EmailAddrList" element
     */
    public void removeEmailAddrList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMAILADDRLIST$24, i);
        }
    }
    
    /**
     * Gets the "ResidenceCountry" element
     */
    public java.lang.String getResidenceCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESIDENCECOUNTRY$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ResidenceCountry" element
     */
    public org.apache.xmlbeans.XmlString xgetResidenceCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RESIDENCECOUNTRY$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "ResidenceCountry" element
     */
    public boolean isSetResidenceCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RESIDENCECOUNTRY$26) != 0;
        }
    }
    
    /**
     * Sets the "ResidenceCountry" element
     */
    public void setResidenceCountry(java.lang.String residenceCountry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESIDENCECOUNTRY$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RESIDENCECOUNTRY$26);
            }
            target.setStringValue(residenceCountry);
        }
    }
    
    /**
     * Sets (as xml) the "ResidenceCountry" element
     */
    public void xsetResidenceCountry(org.apache.xmlbeans.XmlString residenceCountry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RESIDENCECOUNTRY$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RESIDENCECOUNTRY$26);
            }
            target.set(residenceCountry);
        }
    }
    
    /**
     * Unsets the "ResidenceCountry" element
     */
    public void unsetResidenceCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RESIDENCECOUNTRY$26, 0);
        }
    }
    
    /**
     * Gets array of all "PhoneList" elements
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType[] getPhoneListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PHONELIST$28, targetList);
            com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType[] result = new com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "PhoneList" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType getPhoneListArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType)get_store().find_element_user(PHONELIST$28, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PhoneList" element
     */
    public int sizeOfPhoneListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PHONELIST$28);
        }
    }
    
    /**
     * Sets array of all "PhoneList" element
     */
    public void setPhoneListArray(com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType[] phoneListArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(phoneListArray, PHONELIST$28);
        }
    }
    
    /**
     * Sets ith "PhoneList" element
     */
    public void setPhoneListArray(int i, com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType phoneList)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType)get_store().find_element_user(PHONELIST$28, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(phoneList);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PhoneList" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType insertNewPhoneList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType)get_store().insert_element_user(PHONELIST$28, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PhoneList" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType addNewPhoneList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType)get_store().add_element_user(PHONELIST$28);
            return target;
        }
    }
    
    /**
     * Removes the ith "PhoneList" element
     */
    public void removePhoneList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PHONELIST$28, i);
        }
    }
}
