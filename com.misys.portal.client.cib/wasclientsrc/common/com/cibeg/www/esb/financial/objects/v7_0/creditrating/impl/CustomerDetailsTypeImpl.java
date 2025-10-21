/*
 * XML Type:  CustomerDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.creditrating.impl;
/**
 * An XML CustomerDetailsType(@http://www.cibeg.com/esb/financial/objects/v7.0/creditrating).
 *
 * This is a complex type.
 */
public class CustomerDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerDetailsType
{
    private static final long serialVersionUID = 1L;
    
    public CustomerDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NAME$0 = 
        new javax.xml.namespace.QName("", "Name");
    private static final javax.xml.namespace.QName NAMEAR$2 = 
        new javax.xml.namespace.QName("", "NameAr");
    private static final javax.xml.namespace.QName ADDRESSAR$4 = 
        new javax.xml.namespace.QName("", "AddressAr");
    private static final javax.xml.namespace.QName BIRTHDT$6 = 
        new javax.xml.namespace.QName("", "BirthDt");
    private static final javax.xml.namespace.QName GENDER$8 = 
        new javax.xml.namespace.QName("", "Gender");
    private static final javax.xml.namespace.QName GENDERVALUE$10 = 
        new javax.xml.namespace.QName("", "GenderValue");
    private static final javax.xml.namespace.QName CITIZENSHIP$12 = 
        new javax.xml.namespace.QName("", "Citizenship");
    private static final javax.xml.namespace.QName CITIZENSHIPVALUE$14 = 
        new javax.xml.namespace.QName("", "CitizenshipValue");
    private static final javax.xml.namespace.QName MARITALSTATUS$16 = 
        new javax.xml.namespace.QName("", "MaritalStatus");
    private static final javax.xml.namespace.QName MARITALSTATUSVALUE$18 = 
        new javax.xml.namespace.QName("", "MaritalStatusValue");
    private static final javax.xml.namespace.QName PHONENUMBER$20 = 
        new javax.xml.namespace.QName("", "PhoneNumber");
    private static final javax.xml.namespace.QName MOBILENUMBER$22 = 
        new javax.xml.namespace.QName("", "MobileNumber");
    private static final javax.xml.namespace.QName EMAIL$24 = 
        new javax.xml.namespace.QName("", "Email");
    private static final javax.xml.namespace.QName LEGALFORM$26 = 
        new javax.xml.namespace.QName("", "LegalForm");
    private static final javax.xml.namespace.QName LEGALFORMVALUE$28 = 
        new javax.xml.namespace.QName("", "LegalFormValue");
    private static final javax.xml.namespace.QName ADD1$30 = 
        new javax.xml.namespace.QName("", "Add1");
    private static final javax.xml.namespace.QName ADD2$32 = 
        new javax.xml.namespace.QName("", "Add2");
    private static final javax.xml.namespace.QName IDENTDETAILSLIST$34 = 
        new javax.xml.namespace.QName("", "IdentDetailsList");
    
    
    /**
     * Gets the "Name" element
     */
    public java.lang.String getName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAME$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Name" element
     */
    public org.apache.xmlbeans.XmlString xgetName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NAME$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Name" element
     */
    public boolean isSetName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NAME$0) != 0;
        }
    }
    
    /**
     * Sets the "Name" element
     */
    public void setName(java.lang.String name)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAME$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAME$0);
            }
            target.setStringValue(name);
        }
    }
    
    /**
     * Sets (as xml) the "Name" element
     */
    public void xsetName(org.apache.xmlbeans.XmlString name)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NAME$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(NAME$0);
            }
            target.set(name);
        }
    }
    
    /**
     * Unsets the "Name" element
     */
    public void unsetName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NAME$0, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAMEAR$2, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NAMEAR$2, 0);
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
            return get_store().count_elements(NAMEAR$2) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAMEAR$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAMEAR$2);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NAMEAR$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(NAMEAR$2);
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
            get_store().remove_element(NAMEAR$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESSAR$4, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ADDRESSAR$4, 0);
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
            return get_store().count_elements(ADDRESSAR$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESSAR$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDRESSAR$4);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ADDRESSAR$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ADDRESSAR$4);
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
            get_store().remove_element(ADDRESSAR$4, 0);
        }
    }
    
    /**
     * Gets the "BirthDt" element
     */
    public java.lang.String getBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHDT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BirthDt" element
     */
    public org.apache.xmlbeans.XmlString xgetBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BIRTHDT$6, 0);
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
            return get_store().count_elements(BIRTHDT$6) != 0;
        }
    }
    
    /**
     * Sets the "BirthDt" element
     */
    public void setBirthDt(java.lang.String birthDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHDT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BIRTHDT$6);
            }
            target.setStringValue(birthDt);
        }
    }
    
    /**
     * Sets (as xml) the "BirthDt" element
     */
    public void xsetBirthDt(org.apache.xmlbeans.XmlString birthDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BIRTHDT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BIRTHDT$6);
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
            get_store().remove_element(BIRTHDT$6, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GENDER$8, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GENDER$8, 0);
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
            return get_store().count_elements(GENDER$8) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GENDER$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GENDER$8);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GENDER$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(GENDER$8);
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
            get_store().remove_element(GENDER$8, 0);
        }
    }
    
    /**
     * Gets the "GenderValue" element
     */
    public java.lang.String getGenderValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GENDERVALUE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "GenderValue" element
     */
    public org.apache.xmlbeans.XmlString xgetGenderValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GENDERVALUE$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "GenderValue" element
     */
    public boolean isSetGenderValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GENDERVALUE$10) != 0;
        }
    }
    
    /**
     * Sets the "GenderValue" element
     */
    public void setGenderValue(java.lang.String genderValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GENDERVALUE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GENDERVALUE$10);
            }
            target.setStringValue(genderValue);
        }
    }
    
    /**
     * Sets (as xml) the "GenderValue" element
     */
    public void xsetGenderValue(org.apache.xmlbeans.XmlString genderValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GENDERVALUE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(GENDERVALUE$10);
            }
            target.set(genderValue);
        }
    }
    
    /**
     * Unsets the "GenderValue" element
     */
    public void unsetGenderValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GENDERVALUE$10, 0);
        }
    }
    
    /**
     * Gets the "Citizenship" element
     */
    public java.lang.String getCitizenship()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CITIZENSHIP$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Citizenship" element
     */
    public org.apache.xmlbeans.XmlString xgetCitizenship()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CITIZENSHIP$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "Citizenship" element
     */
    public boolean isSetCitizenship()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CITIZENSHIP$12) != 0;
        }
    }
    
    /**
     * Sets the "Citizenship" element
     */
    public void setCitizenship(java.lang.String citizenship)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CITIZENSHIP$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CITIZENSHIP$12);
            }
            target.setStringValue(citizenship);
        }
    }
    
    /**
     * Sets (as xml) the "Citizenship" element
     */
    public void xsetCitizenship(org.apache.xmlbeans.XmlString citizenship)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CITIZENSHIP$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CITIZENSHIP$12);
            }
            target.set(citizenship);
        }
    }
    
    /**
     * Unsets the "Citizenship" element
     */
    public void unsetCitizenship()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CITIZENSHIP$12, 0);
        }
    }
    
    /**
     * Gets the "CitizenshipValue" element
     */
    public java.lang.String getCitizenshipValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CITIZENSHIPVALUE$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CitizenshipValue" element
     */
    public org.apache.xmlbeans.XmlString xgetCitizenshipValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CITIZENSHIPVALUE$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "CitizenshipValue" element
     */
    public boolean isSetCitizenshipValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CITIZENSHIPVALUE$14) != 0;
        }
    }
    
    /**
     * Sets the "CitizenshipValue" element
     */
    public void setCitizenshipValue(java.lang.String citizenshipValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CITIZENSHIPVALUE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CITIZENSHIPVALUE$14);
            }
            target.setStringValue(citizenshipValue);
        }
    }
    
    /**
     * Sets (as xml) the "CitizenshipValue" element
     */
    public void xsetCitizenshipValue(org.apache.xmlbeans.XmlString citizenshipValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CITIZENSHIPVALUE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CITIZENSHIPVALUE$14);
            }
            target.set(citizenshipValue);
        }
    }
    
    /**
     * Unsets the "CitizenshipValue" element
     */
    public void unsetCitizenshipValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CITIZENSHIPVALUE$14, 0);
        }
    }
    
    /**
     * Gets the "MaritalStatus" element
     */
    public java.lang.String getMaritalStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MARITALSTATUS$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MaritalStatus" element
     */
    public org.apache.xmlbeans.XmlString xgetMaritalStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MARITALSTATUS$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "MaritalStatus" element
     */
    public boolean isSetMaritalStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MARITALSTATUS$16) != 0;
        }
    }
    
    /**
     * Sets the "MaritalStatus" element
     */
    public void setMaritalStatus(java.lang.String maritalStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MARITALSTATUS$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MARITALSTATUS$16);
            }
            target.setStringValue(maritalStatus);
        }
    }
    
    /**
     * Sets (as xml) the "MaritalStatus" element
     */
    public void xsetMaritalStatus(org.apache.xmlbeans.XmlString maritalStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MARITALSTATUS$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MARITALSTATUS$16);
            }
            target.set(maritalStatus);
        }
    }
    
    /**
     * Unsets the "MaritalStatus" element
     */
    public void unsetMaritalStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MARITALSTATUS$16, 0);
        }
    }
    
    /**
     * Gets the "MaritalStatusValue" element
     */
    public java.lang.String getMaritalStatusValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MARITALSTATUSVALUE$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MaritalStatusValue" element
     */
    public org.apache.xmlbeans.XmlString xgetMaritalStatusValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MARITALSTATUSVALUE$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "MaritalStatusValue" element
     */
    public boolean isSetMaritalStatusValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MARITALSTATUSVALUE$18) != 0;
        }
    }
    
    /**
     * Sets the "MaritalStatusValue" element
     */
    public void setMaritalStatusValue(java.lang.String maritalStatusValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MARITALSTATUSVALUE$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MARITALSTATUSVALUE$18);
            }
            target.setStringValue(maritalStatusValue);
        }
    }
    
    /**
     * Sets (as xml) the "MaritalStatusValue" element
     */
    public void xsetMaritalStatusValue(org.apache.xmlbeans.XmlString maritalStatusValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MARITALSTATUSVALUE$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MARITALSTATUSVALUE$18);
            }
            target.set(maritalStatusValue);
        }
    }
    
    /**
     * Unsets the "MaritalStatusValue" element
     */
    public void unsetMaritalStatusValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MARITALSTATUSVALUE$18, 0);
        }
    }
    
    /**
     * Gets the "PhoneNumber" element
     */
    public java.lang.String getPhoneNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PHONENUMBER$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PhoneNumber" element
     */
    public org.apache.xmlbeans.XmlString xgetPhoneNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PHONENUMBER$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "PhoneNumber" element
     */
    public boolean isSetPhoneNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PHONENUMBER$20) != 0;
        }
    }
    
    /**
     * Sets the "PhoneNumber" element
     */
    public void setPhoneNumber(java.lang.String phoneNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PHONENUMBER$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PHONENUMBER$20);
            }
            target.setStringValue(phoneNumber);
        }
    }
    
    /**
     * Sets (as xml) the "PhoneNumber" element
     */
    public void xsetPhoneNumber(org.apache.xmlbeans.XmlString phoneNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PHONENUMBER$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PHONENUMBER$20);
            }
            target.set(phoneNumber);
        }
    }
    
    /**
     * Unsets the "PhoneNumber" element
     */
    public void unsetPhoneNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PHONENUMBER$20, 0);
        }
    }
    
    /**
     * Gets the "MobileNumber" element
     */
    public java.lang.String getMobileNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MOBILENUMBER$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MobileNumber" element
     */
    public org.apache.xmlbeans.XmlString xgetMobileNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MOBILENUMBER$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "MobileNumber" element
     */
    public boolean isSetMobileNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MOBILENUMBER$22) != 0;
        }
    }
    
    /**
     * Sets the "MobileNumber" element
     */
    public void setMobileNumber(java.lang.String mobileNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MOBILENUMBER$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MOBILENUMBER$22);
            }
            target.setStringValue(mobileNumber);
        }
    }
    
    /**
     * Sets (as xml) the "MobileNumber" element
     */
    public void xsetMobileNumber(org.apache.xmlbeans.XmlString mobileNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MOBILENUMBER$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MOBILENUMBER$22);
            }
            target.set(mobileNumber);
        }
    }
    
    /**
     * Unsets the "MobileNumber" element
     */
    public void unsetMobileNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MOBILENUMBER$22, 0);
        }
    }
    
    /**
     * Gets the "Email" element
     */
    public java.lang.String getEmail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAIL$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Email" element
     */
    public org.apache.xmlbeans.XmlString xgetEmail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(EMAIL$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "Email" element
     */
    public boolean isSetEmail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMAIL$24) != 0;
        }
    }
    
    /**
     * Sets the "Email" element
     */
    public void setEmail(java.lang.String email)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAIL$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMAIL$24);
            }
            target.setStringValue(email);
        }
    }
    
    /**
     * Sets (as xml) the "Email" element
     */
    public void xsetEmail(org.apache.xmlbeans.XmlString email)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(EMAIL$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(EMAIL$24);
            }
            target.set(email);
        }
    }
    
    /**
     * Unsets the "Email" element
     */
    public void unsetEmail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMAIL$24, 0);
        }
    }
    
    /**
     * Gets the "LegalForm" element
     */
    public java.lang.String getLegalForm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALFORM$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalForm" element
     */
    public org.apache.xmlbeans.XmlString xgetLegalForm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LEGALFORM$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "LegalForm" element
     */
    public boolean isSetLegalForm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALFORM$26) != 0;
        }
    }
    
    /**
     * Sets the "LegalForm" element
     */
    public void setLegalForm(java.lang.String legalForm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALFORM$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALFORM$26);
            }
            target.setStringValue(legalForm);
        }
    }
    
    /**
     * Sets (as xml) the "LegalForm" element
     */
    public void xsetLegalForm(org.apache.xmlbeans.XmlString legalForm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LEGALFORM$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LEGALFORM$26);
            }
            target.set(legalForm);
        }
    }
    
    /**
     * Unsets the "LegalForm" element
     */
    public void unsetLegalForm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALFORM$26, 0);
        }
    }
    
    /**
     * Gets the "LegalFormValue" element
     */
    public java.lang.String getLegalFormValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALFORMVALUE$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalFormValue" element
     */
    public org.apache.xmlbeans.XmlString xgetLegalFormValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LEGALFORMVALUE$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "LegalFormValue" element
     */
    public boolean isSetLegalFormValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALFORMVALUE$28) != 0;
        }
    }
    
    /**
     * Sets the "LegalFormValue" element
     */
    public void setLegalFormValue(java.lang.String legalFormValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALFORMVALUE$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALFORMVALUE$28);
            }
            target.setStringValue(legalFormValue);
        }
    }
    
    /**
     * Sets (as xml) the "LegalFormValue" element
     */
    public void xsetLegalFormValue(org.apache.xmlbeans.XmlString legalFormValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LEGALFORMVALUE$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LEGALFORMVALUE$28);
            }
            target.set(legalFormValue);
        }
    }
    
    /**
     * Unsets the "LegalFormValue" element
     */
    public void unsetLegalFormValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALFORMVALUE$28, 0);
        }
    }
    
    /**
     * Gets the "Add1" element
     */
    public java.lang.String getAdd1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADD1$30, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Add1" element
     */
    public org.apache.xmlbeans.XmlString xgetAdd1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ADD1$30, 0);
            return target;
        }
    }
    
    /**
     * True if has "Add1" element
     */
    public boolean isSetAdd1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADD1$30) != 0;
        }
    }
    
    /**
     * Sets the "Add1" element
     */
    public void setAdd1(java.lang.String add1)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADD1$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADD1$30);
            }
            target.setStringValue(add1);
        }
    }
    
    /**
     * Sets (as xml) the "Add1" element
     */
    public void xsetAdd1(org.apache.xmlbeans.XmlString add1)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ADD1$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ADD1$30);
            }
            target.set(add1);
        }
    }
    
    /**
     * Unsets the "Add1" element
     */
    public void unsetAdd1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADD1$30, 0);
        }
    }
    
    /**
     * Gets the "Add2" element
     */
    public java.lang.String getAdd2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADD2$32, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Add2" element
     */
    public org.apache.xmlbeans.XmlString xgetAdd2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ADD2$32, 0);
            return target;
        }
    }
    
    /**
     * True if has "Add2" element
     */
    public boolean isSetAdd2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADD2$32) != 0;
        }
    }
    
    /**
     * Sets the "Add2" element
     */
    public void setAdd2(java.lang.String add2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADD2$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADD2$32);
            }
            target.setStringValue(add2);
        }
    }
    
    /**
     * Sets (as xml) the "Add2" element
     */
    public void xsetAdd2(org.apache.xmlbeans.XmlString add2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ADD2$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ADD2$32);
            }
            target.set(add2);
        }
    }
    
    /**
     * Unsets the "Add2" element
     */
    public void unsetAdd2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADD2$32, 0);
        }
    }
    
    /**
     * Gets the "IdentDetailsList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.IdentDetailsListType getIdentDetailsList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.IdentDetailsListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.IdentDetailsListType)get_store().find_element_user(IDENTDETAILSLIST$34, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "IdentDetailsList" element
     */
    public boolean isSetIdentDetailsList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(IDENTDETAILSLIST$34) != 0;
        }
    }
    
    /**
     * Sets the "IdentDetailsList" element
     */
    public void setIdentDetailsList(com.cibeg.www.esb.financial.objects.v7_0.creditrating.IdentDetailsListType identDetailsList)
    {
        generatedSetterHelperImpl(identDetailsList, IDENTDETAILSLIST$34, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "IdentDetailsList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.IdentDetailsListType addNewIdentDetailsList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.IdentDetailsListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.IdentDetailsListType)get_store().add_element_user(IDENTDETAILSLIST$34);
            return target;
        }
    }
    
    /**
     * Unsets the "IdentDetailsList" element
     */
    public void unsetIdentDetailsList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(IDENTDETAILSLIST$34, 0);
        }
    }
}
