/*
 * XML Type:  PersonDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.party.impl;
/**
 * An XML PersonDataType(@http://www.cibeg.com/esb/financial/objects/v5.0/party).
 *
 * This is a complex type.
 */
public class PersonDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType
{
    private static final long serialVersionUID = 1L;
    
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
    private static final javax.xml.namespace.QName SHORTNAME$6 = 
        new javax.xml.namespace.QName("", "ShortName");
    private static final javax.xml.namespace.QName NAMEPREFIX$8 = 
        new javax.xml.namespace.QName("", "NamePrefix");
    private static final javax.xml.namespace.QName MULTNAME$10 = 
        new javax.xml.namespace.QName("", "MultName");
    private static final javax.xml.namespace.QName MULTADDR$12 = 
        new javax.xml.namespace.QName("", "MultAddr");
    private static final javax.xml.namespace.QName NAMEAR$14 = 
        new javax.xml.namespace.QName("", "NameAr");
    private static final javax.xml.namespace.QName ADDRESSAR$16 = 
        new javax.xml.namespace.QName("", "AddressAr");
    private static final javax.xml.namespace.QName BIRTHDT$18 = 
        new javax.xml.namespace.QName("", "BirthDt");
    private static final javax.xml.namespace.QName BIRTHPLACE$20 = 
        new javax.xml.namespace.QName("", "BirthPlace");
    private static final javax.xml.namespace.QName GENDER$22 = 
        new javax.xml.namespace.QName("", "Gender");
    private static final javax.xml.namespace.QName MARITALSTAT$24 = 
        new javax.xml.namespace.QName("", "MaritalStat");
    private static final javax.xml.namespace.QName OCCUPATION$26 = 
        new javax.xml.namespace.QName("", "Occupation");
    private static final javax.xml.namespace.QName NATIONALITY$28 = 
        new javax.xml.namespace.QName("", "Nationality");
    private static final javax.xml.namespace.QName OTHERNATIONALITY$30 = 
        new javax.xml.namespace.QName("", "OtherNationality");
    private static final javax.xml.namespace.QName HOMEADDR$32 = 
        new javax.xml.namespace.QName("", "HomeAddr");
    private static final javax.xml.namespace.QName WORKADDR$34 = 
        new javax.xml.namespace.QName("", "WorkAddr");
    private static final javax.xml.namespace.QName POSTALCODE$36 = 
        new javax.xml.namespace.QName("", "PostalCode");
    private static final javax.xml.namespace.QName EMAILADDRLIST$38 = 
        new javax.xml.namespace.QName("", "EmailAddrList");
    private static final javax.xml.namespace.QName RESIDENCECOUNTRY$40 = 
        new javax.xml.namespace.QName("", "ResidenceCountry");
    private static final javax.xml.namespace.QName PHONELIST$42 = 
        new javax.xml.namespace.QName("", "PhoneList");
    private static final javax.xml.namespace.QName EDUCATIONLEVEL$44 = 
        new javax.xml.namespace.QName("", "EducationLevel");
    private static final javax.xml.namespace.QName EMPLOYMENT$46 = 
        new javax.xml.namespace.QName("", "Employment");
    private static final javax.xml.namespace.QName RETAILGROUP$48 = 
        new javax.xml.namespace.QName("", "RetailGroup");
    
    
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
     * Gets the "ShortName" element
     */
    public java.lang.String getShortName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHORTNAME$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ShortName" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetShortName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(SHORTNAME$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ShortName" element
     */
    public boolean isSetShortName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SHORTNAME$6) != 0;
        }
    }
    
    /**
     * Sets the "ShortName" element
     */
    public void setShortName(java.lang.String shortName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHORTNAME$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SHORTNAME$6);
            }
            target.setStringValue(shortName);
        }
    }
    
    /**
     * Sets (as xml) the "ShortName" element
     */
    public void xsetShortName(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type shortName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(SHORTNAME$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().add_element_user(SHORTNAME$6);
            }
            target.set(shortName);
        }
    }
    
    /**
     * Unsets the "ShortName" element
     */
    public void unsetShortName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SHORTNAME$6, 0);
        }
    }
    
    /**
     * Gets the "NamePrefix" element
     */
    public java.lang.String getNamePrefix()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAMEPREFIX$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "NamePrefix" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC8Type xgetNamePrefix()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC8Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC8Type)get_store().find_element_user(NAMEPREFIX$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "NamePrefix" element
     */
    public boolean isSetNamePrefix()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NAMEPREFIX$8) != 0;
        }
    }
    
    /**
     * Sets the "NamePrefix" element
     */
    public void setNamePrefix(java.lang.String namePrefix)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAMEPREFIX$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAMEPREFIX$8);
            }
            target.setStringValue(namePrefix);
        }
    }
    
    /**
     * Sets (as xml) the "NamePrefix" element
     */
    public void xsetNamePrefix(com.cibeg.www.esb.common.v5_0.simpletypes.NC8Type namePrefix)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC8Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC8Type)get_store().find_element_user(NAMEPREFIX$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC8Type)get_store().add_element_user(NAMEPREFIX$8);
            }
            target.set(namePrefix);
        }
    }
    
    /**
     * Unsets the "NamePrefix" element
     */
    public void unsetNamePrefix()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NAMEPREFIX$8, 0);
        }
    }
    
    /**
     * Gets array of all "MultName" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType[] getMultNameArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(MULTNAME$10, targetList);
            com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType[] result = new com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "MultName" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType getMultNameArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType)get_store().find_element_user(MULTNAME$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "MultName" element
     */
    public int sizeOfMultNameArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MULTNAME$10);
        }
    }
    
    /**
     * Sets array of all "MultName" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setMultNameArray(com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType[] multNameArray)
    {
        check_orphaned();
        arraySetterHelper(multNameArray, MULTNAME$10);
    }
    
    /**
     * Sets ith "MultName" element
     */
    public void setMultNameArray(int i, com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType multName)
    {
        generatedSetterHelperImpl(multName, MULTNAME$10, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "MultName" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType insertNewMultName(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType)get_store().insert_element_user(MULTNAME$10, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "MultName" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType addNewMultName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType)get_store().add_element_user(MULTNAME$10);
            return target;
        }
    }
    
    /**
     * Removes the ith "MultName" element
     */
    public void removeMultName(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MULTNAME$10, i);
        }
    }
    
    /**
     * Gets array of all "MultAddr" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType[] getMultAddrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(MULTADDR$12, targetList);
            com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType[] result = new com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "MultAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType getMultAddrArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType)get_store().find_element_user(MULTADDR$12, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "MultAddr" element
     */
    public int sizeOfMultAddrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MULTADDR$12);
        }
    }
    
    /**
     * Sets array of all "MultAddr" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setMultAddrArray(com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType[] multAddrArray)
    {
        check_orphaned();
        arraySetterHelper(multAddrArray, MULTADDR$12);
    }
    
    /**
     * Sets ith "MultAddr" element
     */
    public void setMultAddrArray(int i, com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType multAddr)
    {
        generatedSetterHelperImpl(multAddr, MULTADDR$12, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "MultAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType insertNewMultAddr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType)get_store().insert_element_user(MULTADDR$12, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "MultAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType addNewMultAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType)get_store().add_element_user(MULTADDR$12);
            return target;
        }
    }
    
    /**
     * Removes the ith "MultAddr" element
     */
    public void removeMultAddr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MULTADDR$12, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAMEAR$14, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NAMEAR$14, 0);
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
            return get_store().count_elements(NAMEAR$14) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAMEAR$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAMEAR$14);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NAMEAR$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(NAMEAR$14);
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
            get_store().remove_element(NAMEAR$14, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESSAR$16, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ADDRESSAR$16, 0);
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
            return get_store().count_elements(ADDRESSAR$16) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESSAR$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDRESSAR$16);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ADDRESSAR$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ADDRESSAR$16);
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
            get_store().remove_element(ADDRESSAR$16, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHDT$18, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.DateType xgetBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateType)get_store().find_element_user(BIRTHDT$18, 0);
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
            return get_store().count_elements(BIRTHDT$18) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHDT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BIRTHDT$18);
            }
            target.setCalendarValue(birthDt);
        }
    }
    
    /**
     * Sets (as xml) the "BirthDt" element
     */
    public void xsetBirthDt(com.cibeg.www.esb.common.v5_0.simpletypes.DateType birthDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateType)get_store().find_element_user(BIRTHDT$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateType)get_store().add_element_user(BIRTHDT$18);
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
            get_store().remove_element(BIRTHDT$18, 0);
        }
    }
    
    /**
     * Gets the "BirthPlace" element
     */
    public java.lang.String getBirthPlace()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHPLACE$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BirthPlace" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC96Type xgetBirthPlace()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC96Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC96Type)get_store().find_element_user(BIRTHPLACE$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "BirthPlace" element
     */
    public boolean isSetBirthPlace()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BIRTHPLACE$20) != 0;
        }
    }
    
    /**
     * Sets the "BirthPlace" element
     */
    public void setBirthPlace(java.lang.String birthPlace)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHPLACE$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BIRTHPLACE$20);
            }
            target.setStringValue(birthPlace);
        }
    }
    
    /**
     * Sets (as xml) the "BirthPlace" element
     */
    public void xsetBirthPlace(com.cibeg.www.esb.common.v5_0.simpletypes.NC96Type birthPlace)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC96Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC96Type)get_store().find_element_user(BIRTHPLACE$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC96Type)get_store().add_element_user(BIRTHPLACE$20);
            }
            target.set(birthPlace);
        }
    }
    
    /**
     * Unsets the "BirthPlace" element
     */
    public void unsetBirthPlace()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BIRTHPLACE$20, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GENDER$22, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GENDER$22, 0);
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
            return get_store().count_elements(GENDER$22) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GENDER$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GENDER$22);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GENDER$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(GENDER$22);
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
            get_store().remove_element(GENDER$22, 0);
        }
    }
    
    /**
     * Gets the "MaritalStat" element
     */
    public java.lang.String getMaritalStat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MARITALSTAT$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MaritalStat" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.MaritalStatEnumType xgetMaritalStat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.MaritalStatEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.MaritalStatEnumType)get_store().find_element_user(MARITALSTAT$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "MaritalStat" element
     */
    public boolean isSetMaritalStat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MARITALSTAT$24) != 0;
        }
    }
    
    /**
     * Sets the "MaritalStat" element
     */
    public void setMaritalStat(java.lang.String maritalStat)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MARITALSTAT$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MARITALSTAT$24);
            }
            target.setStringValue(maritalStat);
        }
    }
    
    /**
     * Sets (as xml) the "MaritalStat" element
     */
    public void xsetMaritalStat(com.cibeg.www.esb.common.v5_0.enums.MaritalStatEnumType maritalStat)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.MaritalStatEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.MaritalStatEnumType)get_store().find_element_user(MARITALSTAT$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.MaritalStatEnumType)get_store().add_element_user(MARITALSTAT$24);
            }
            target.set(maritalStat);
        }
    }
    
    /**
     * Unsets the "MaritalStat" element
     */
    public void unsetMaritalStat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MARITALSTAT$24, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OCCUPATION$26, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OCCUPATION$26, 0);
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
            return get_store().count_elements(OCCUPATION$26) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OCCUPATION$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OCCUPATION$26);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OCCUPATION$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OCCUPATION$26);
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
            get_store().remove_element(OCCUPATION$26, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NATIONALITY$28, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NATIONALITY$28, 0);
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
            return get_store().count_elements(NATIONALITY$28) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NATIONALITY$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NATIONALITY$28);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NATIONALITY$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(NATIONALITY$28);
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
            get_store().remove_element(NATIONALITY$28, 0);
        }
    }
    
    /**
     * Gets the "OtherNationality" element
     */
    public java.lang.String getOtherNationality()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHERNATIONALITY$30, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OtherNationality" element
     */
    public org.apache.xmlbeans.XmlString xgetOtherNationality()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OTHERNATIONALITY$30, 0);
            return target;
        }
    }
    
    /**
     * True if has "OtherNationality" element
     */
    public boolean isSetOtherNationality()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTHERNATIONALITY$30) != 0;
        }
    }
    
    /**
     * Sets the "OtherNationality" element
     */
    public void setOtherNationality(java.lang.String otherNationality)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHERNATIONALITY$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OTHERNATIONALITY$30);
            }
            target.setStringValue(otherNationality);
        }
    }
    
    /**
     * Sets (as xml) the "OtherNationality" element
     */
    public void xsetOtherNationality(org.apache.xmlbeans.XmlString otherNationality)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OTHERNATIONALITY$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OTHERNATIONALITY$30);
            }
            target.set(otherNationality);
        }
    }
    
    /**
     * Unsets the "OtherNationality" element
     */
    public void unsetOtherNationality()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTHERNATIONALITY$30, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOMEADDR$32, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(HOMEADDR$32, 0);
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
            return get_store().count_elements(HOMEADDR$32) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOMEADDR$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HOMEADDR$32);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(HOMEADDR$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(HOMEADDR$32);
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
            get_store().remove_element(HOMEADDR$32, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WORKADDR$34, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(WORKADDR$34, 0);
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
            return get_store().count_elements(WORKADDR$34) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WORKADDR$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(WORKADDR$34);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(WORKADDR$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(WORKADDR$34);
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
            get_store().remove_element(WORKADDR$34, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTALCODE$36, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type xgetPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type)get_store().find_element_user(POSTALCODE$36, 0);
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
            return get_store().count_elements(POSTALCODE$36) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTALCODE$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POSTALCODE$36);
            }
            target.setStringValue(postalCode);
        }
    }
    
    /**
     * Sets (as xml) the "PostalCode" element
     */
    public void xsetPostalCode(com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type postalCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type)get_store().find_element_user(POSTALCODE$36, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type)get_store().add_element_user(POSTALCODE$36);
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
            get_store().remove_element(POSTALCODE$36, 0);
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
            get_store().find_all_element_users(EMAILADDRLIST$38, targetList);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAILADDRLIST$38, i);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.EmailType[] xgetEmailAddrListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(EMAILADDRLIST$38, targetList);
            com.cibeg.www.esb.common.v5_0.simpletypes.EmailType[] result = new com.cibeg.www.esb.common.v5_0.simpletypes.EmailType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "EmailAddrList" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.EmailType xgetEmailAddrListArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.EmailType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.EmailType)get_store().find_element_user(EMAILADDRLIST$38, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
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
            return get_store().count_elements(EMAILADDRLIST$38);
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
            arraySetterHelper(emailAddrListArray, EMAILADDRLIST$38);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAILADDRLIST$38, i);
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
    public void xsetEmailAddrListArray(com.cibeg.www.esb.common.v5_0.simpletypes.EmailType[]emailAddrListArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(emailAddrListArray, EMAILADDRLIST$38);
        }
    }
    
    /**
     * Sets (as xml) ith "EmailAddrList" element
     */
    public void xsetEmailAddrListArray(int i, com.cibeg.www.esb.common.v5_0.simpletypes.EmailType emailAddrList)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.EmailType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.EmailType)get_store().find_element_user(EMAILADDRLIST$38, i);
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
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(EMAILADDRLIST$38, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMAILADDRLIST$38);
            target.setStringValue(emailAddrList);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "EmailAddrList" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.EmailType insertNewEmailAddrList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.EmailType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.EmailType)get_store().insert_element_user(EMAILADDRLIST$38, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "EmailAddrList" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.EmailType addNewEmailAddrList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.EmailType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.EmailType)get_store().add_element_user(EMAILADDRLIST$38);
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
            get_store().remove_element(EMAILADDRLIST$38, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESIDENCECOUNTRY$40, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RESIDENCECOUNTRY$40, 0);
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
            return get_store().count_elements(RESIDENCECOUNTRY$40) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESIDENCECOUNTRY$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RESIDENCECOUNTRY$40);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RESIDENCECOUNTRY$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RESIDENCECOUNTRY$40);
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
            get_store().remove_element(RESIDENCECOUNTRY$40, 0);
        }
    }
    
    /**
     * Gets array of all "PhoneList" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_0.party.PhoneListType[] getPhoneListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PHONELIST$42, targetList);
            com.cibeg.www.esb.financial.objects.v5_0.party.PhoneListType[] result = new com.cibeg.www.esb.financial.objects.v5_0.party.PhoneListType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "PhoneList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.party.PhoneListType getPhoneListArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.party.PhoneListType)get_store().find_element_user(PHONELIST$42, i);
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
            return get_store().count_elements(PHONELIST$42);
        }
    }
    
    /**
     * Sets array of all "PhoneList" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setPhoneListArray(com.cibeg.www.esb.financial.objects.v5_0.party.PhoneListType[] phoneListArray)
    {
        check_orphaned();
        arraySetterHelper(phoneListArray, PHONELIST$42);
    }
    
    /**
     * Sets ith "PhoneList" element
     */
    public void setPhoneListArray(int i, com.cibeg.www.esb.financial.objects.v5_0.party.PhoneListType phoneList)
    {
        generatedSetterHelperImpl(phoneList, PHONELIST$42, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PhoneList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.party.PhoneListType insertNewPhoneList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.party.PhoneListType)get_store().insert_element_user(PHONELIST$42, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PhoneList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.party.PhoneListType addNewPhoneList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.party.PhoneListType)get_store().add_element_user(PHONELIST$42);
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
            get_store().remove_element(PHONELIST$42, i);
        }
    }
    
    /**
     * Gets the "EducationLevel" element
     */
    public java.lang.String getEducationLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EDUCATIONLEVEL$44, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "EducationLevel" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C80Type xgetEducationLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C80Type)get_store().find_element_user(EDUCATIONLEVEL$44, 0);
            return target;
        }
    }
    
    /**
     * True if has "EducationLevel" element
     */
    public boolean isSetEducationLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EDUCATIONLEVEL$44) != 0;
        }
    }
    
    /**
     * Sets the "EducationLevel" element
     */
    public void setEducationLevel(java.lang.String educationLevel)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EDUCATIONLEVEL$44, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EDUCATIONLEVEL$44);
            }
            target.setStringValue(educationLevel);
        }
    }
    
    /**
     * Sets (as xml) the "EducationLevel" element
     */
    public void xsetEducationLevel(com.cibeg.www.esb.common.v5_0.simpletypes.C80Type educationLevel)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C80Type)get_store().find_element_user(EDUCATIONLEVEL$44, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C80Type)get_store().add_element_user(EDUCATIONLEVEL$44);
            }
            target.set(educationLevel);
        }
    }
    
    /**
     * Unsets the "EducationLevel" element
     */
    public void unsetEducationLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EDUCATIONLEVEL$44, 0);
        }
    }
    
    /**
     * Gets the "Employment" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType getEmployment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType)get_store().find_element_user(EMPLOYMENT$46, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Employment" element
     */
    public boolean isSetEmployment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMPLOYMENT$46) != 0;
        }
    }
    
    /**
     * Sets the "Employment" element
     */
    public void setEmployment(com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType employment)
    {
        generatedSetterHelperImpl(employment, EMPLOYMENT$46, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Employment" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType addNewEmployment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType)get_store().add_element_user(EMPLOYMENT$46);
            return target;
        }
    }
    
    /**
     * Unsets the "Employment" element
     */
    public void unsetEmployment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMPLOYMENT$46, 0);
        }
    }
    
    /**
     * Gets the "RetailGroup" element
     */
    public java.lang.String getRetailGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETAILGROUP$48, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RetailGroup" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType.RetailGroup xgetRetailGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType.RetailGroup target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType.RetailGroup)get_store().find_element_user(RETAILGROUP$48, 0);
            return target;
        }
    }
    
    /**
     * True if has "RetailGroup" element
     */
    public boolean isSetRetailGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RETAILGROUP$48) != 0;
        }
    }
    
    /**
     * Sets the "RetailGroup" element
     */
    public void setRetailGroup(java.lang.String retailGroup)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETAILGROUP$48, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RETAILGROUP$48);
            }
            target.setStringValue(retailGroup);
        }
    }
    
    /**
     * Sets (as xml) the "RetailGroup" element
     */
    public void xsetRetailGroup(com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType.RetailGroup retailGroup)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType.RetailGroup target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType.RetailGroup)get_store().find_element_user(RETAILGROUP$48, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType.RetailGroup)get_store().add_element_user(RETAILGROUP$48);
            }
            target.set(retailGroup);
        }
    }
    
    /**
     * Unsets the "RetailGroup" element
     */
    public void unsetRetailGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RETAILGROUP$48, 0);
        }
    }
    /**
     * An XML RetailGroup(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType$RetailGroup.
     */
    public static class RetailGroupImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType.RetailGroup
    {
        private static final long serialVersionUID = 1L;
        
        public RetailGroupImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected RetailGroupImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
