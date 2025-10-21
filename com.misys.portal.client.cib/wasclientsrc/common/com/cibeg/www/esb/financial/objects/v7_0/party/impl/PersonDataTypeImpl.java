/*
 * XML Type:  PersonDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party.impl;
/**
 * An XML PersonDataType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public class PersonDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType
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
    private static final javax.xml.namespace.QName FULLNAMEEN2$6 = 
        new javax.xml.namespace.QName("", "FullNameEn2");
    private static final javax.xml.namespace.QName SHORTNAME$8 = 
        new javax.xml.namespace.QName("", "ShortName");
    private static final javax.xml.namespace.QName NAMEPREFIX$10 = 
        new javax.xml.namespace.QName("", "NamePrefix");
    private static final javax.xml.namespace.QName MULTNAME$12 = 
        new javax.xml.namespace.QName("", "MultName");
    private static final javax.xml.namespace.QName MULTADDR$14 = 
        new javax.xml.namespace.QName("", "MultAddr");
    private static final javax.xml.namespace.QName NAMEAR$16 = 
        new javax.xml.namespace.QName("", "NameAr");
    private static final javax.xml.namespace.QName ADDRESSAR$18 = 
        new javax.xml.namespace.QName("", "AddressAr");
    private static final javax.xml.namespace.QName BIRTHDT$20 = 
        new javax.xml.namespace.QName("", "BirthDt");
    private static final javax.xml.namespace.QName BIRTHPLACE$22 = 
        new javax.xml.namespace.QName("", "BirthPlace");
    private static final javax.xml.namespace.QName GENDER$24 = 
        new javax.xml.namespace.QName("", "Gender");
    private static final javax.xml.namespace.QName MARITALSTAT$26 = 
        new javax.xml.namespace.QName("", "MaritalStat");
    private static final javax.xml.namespace.QName OCCUPATION$28 = 
        new javax.xml.namespace.QName("", "Occupation");
    private static final javax.xml.namespace.QName NATIONALITY$30 = 
        new javax.xml.namespace.QName("", "Nationality");
    private static final javax.xml.namespace.QName OTHERNATIONALITY$32 = 
        new javax.xml.namespace.QName("", "OtherNationality");
    private static final javax.xml.namespace.QName DOMICILE$34 = 
        new javax.xml.namespace.QName("", "Domicile");
    private static final javax.xml.namespace.QName HOMEADDR$36 = 
        new javax.xml.namespace.QName("", "HomeAddr");
    private static final javax.xml.namespace.QName HOMEDISTRICT$38 = 
        new javax.xml.namespace.QName("", "HomeDistrict");
    private static final javax.xml.namespace.QName WORKADDR$40 = 
        new javax.xml.namespace.QName("", "WorkAddr");
    private static final javax.xml.namespace.QName POSTALCODE$42 = 
        new javax.xml.namespace.QName("", "PostalCode");
    private static final javax.xml.namespace.QName EMAILADDRLIST$44 = 
        new javax.xml.namespace.QName("", "EmailAddrList");
    private static final javax.xml.namespace.QName RESIDENCECOUNTRY$46 = 
        new javax.xml.namespace.QName("", "ResidenceCountry");
    private static final javax.xml.namespace.QName PHONELIST$48 = 
        new javax.xml.namespace.QName("", "PhoneList");
    private static final javax.xml.namespace.QName EDUCATIONLEVEL$50 = 
        new javax.xml.namespace.QName("", "EducationLevel");
    private static final javax.xml.namespace.QName SPOKENLANGUAGE$52 = 
        new javax.xml.namespace.QName("", "SpokenLanguage");
    private static final javax.xml.namespace.QName EMPLOYMENT$54 = 
        new javax.xml.namespace.QName("", "Employment");
    private static final javax.xml.namespace.QName RETAILGROUP$56 = 
        new javax.xml.namespace.QName("", "RetailGroup");
    private static final javax.xml.namespace.QName PREVIOUSPARTYNAMEINFO$58 = 
        new javax.xml.namespace.QName("", "PreviousPartyNameInfo");
    private static final javax.xml.namespace.QName USTELEPHONE$60 = 
        new javax.xml.namespace.QName("", "USTelephone");
    private static final javax.xml.namespace.QName HOMECOUNTRY$62 = 
        new javax.xml.namespace.QName("", "HomeCountry");
    private static final javax.xml.namespace.QName BIRTHCOUNTRY$64 = 
        new javax.xml.namespace.QName("", "BirthCountry");
    private static final javax.xml.namespace.QName ISSUANCECOUNTRY$66 = 
        new javax.xml.namespace.QName("", "IssuanceCountry");
    private static final javax.xml.namespace.QName PUBLICFIGURE$68 = 
        new javax.xml.namespace.QName("", "PublicFigure");
    private static final javax.xml.namespace.QName FIFTHACTIVITYCODE$70 = 
        new javax.xml.namespace.QName("", "FifthActivityCode");
    private static final javax.xml.namespace.QName ANOTHERCOUNTRYRESIDENCE$72 = 
        new javax.xml.namespace.QName("", "AnotherCountryResidence");
    private static final javax.xml.namespace.QName SEGMENTLINE$74 = 
        new javax.xml.namespace.QName("", "SegmentLine");
    
    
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
     * Gets array of all "FullNameEn" elements
     */
    public java.lang.String[] getFullNameEnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(FULLNAMEEN$4, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "FullNameEn" element
     */
    public java.lang.String getFullNameEnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FULLNAMEEN$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "FullNameEn" elements
     */
    public org.apache.xmlbeans.XmlString[] xgetFullNameEnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(FULLNAMEEN$4, targetList);
            org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "FullNameEn" element
     */
    public org.apache.xmlbeans.XmlString xgetFullNameEnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FULLNAMEEN$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "FullNameEn" element
     */
    public int sizeOfFullNameEnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FULLNAMEEN$4);
        }
    }
    
    /**
     * Sets array of all "FullNameEn" element
     */
    public void setFullNameEnArray(java.lang.String[] fullNameEnArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(fullNameEnArray, FULLNAMEEN$4);
        }
    }
    
    /**
     * Sets ith "FullNameEn" element
     */
    public void setFullNameEnArray(int i, java.lang.String fullNameEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FULLNAMEEN$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(fullNameEn);
        }
    }
    
    /**
     * Sets (as xml) array of all "FullNameEn" element
     */
    public void xsetFullNameEnArray(org.apache.xmlbeans.XmlString[]fullNameEnArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(fullNameEnArray, FULLNAMEEN$4);
        }
    }
    
    /**
     * Sets (as xml) ith "FullNameEn" element
     */
    public void xsetFullNameEnArray(int i, org.apache.xmlbeans.XmlString fullNameEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FULLNAMEEN$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(fullNameEn);
        }
    }
    
    /**
     * Inserts the value as the ith "FullNameEn" element
     */
    public void insertFullNameEn(int i, java.lang.String fullNameEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(FULLNAMEEN$4, i);
            target.setStringValue(fullNameEn);
        }
    }
    
    /**
     * Appends the value as the last "FullNameEn" element
     */
    public void addFullNameEn(java.lang.String fullNameEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FULLNAMEEN$4);
            target.setStringValue(fullNameEn);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "FullNameEn" element
     */
    public org.apache.xmlbeans.XmlString insertNewFullNameEn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(FULLNAMEEN$4, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "FullNameEn" element
     */
    public org.apache.xmlbeans.XmlString addNewFullNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FULLNAMEEN$4);
            return target;
        }
    }
    
    /**
     * Removes the ith "FullNameEn" element
     */
    public void removeFullNameEn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FULLNAMEEN$4, i);
        }
    }
    
    /**
     * Gets array of all "FullNameEn2" elements
     */
    public java.lang.String[] getFullNameEn2Array()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(FULLNAMEEN2$6, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "FullNameEn2" element
     */
    public java.lang.String getFullNameEn2Array(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FULLNAMEEN2$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "FullNameEn2" elements
     */
    public org.apache.xmlbeans.XmlString[] xgetFullNameEn2Array()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(FULLNAMEEN2$6, targetList);
            org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "FullNameEn2" element
     */
    public org.apache.xmlbeans.XmlString xgetFullNameEn2Array(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FULLNAMEEN2$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "FullNameEn2" element
     */
    public int sizeOfFullNameEn2Array()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FULLNAMEEN2$6);
        }
    }
    
    /**
     * Sets array of all "FullNameEn2" element
     */
    public void setFullNameEn2Array(java.lang.String[] fullNameEn2Array)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(fullNameEn2Array, FULLNAMEEN2$6);
        }
    }
    
    /**
     * Sets ith "FullNameEn2" element
     */
    public void setFullNameEn2Array(int i, java.lang.String fullNameEn2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FULLNAMEEN2$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(fullNameEn2);
        }
    }
    
    /**
     * Sets (as xml) array of all "FullNameEn2" element
     */
    public void xsetFullNameEn2Array(org.apache.xmlbeans.XmlString[]fullNameEn2Array)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(fullNameEn2Array, FULLNAMEEN2$6);
        }
    }
    
    /**
     * Sets (as xml) ith "FullNameEn2" element
     */
    public void xsetFullNameEn2Array(int i, org.apache.xmlbeans.XmlString fullNameEn2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FULLNAMEEN2$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(fullNameEn2);
        }
    }
    
    /**
     * Inserts the value as the ith "FullNameEn2" element
     */
    public void insertFullNameEn2(int i, java.lang.String fullNameEn2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(FULLNAMEEN2$6, i);
            target.setStringValue(fullNameEn2);
        }
    }
    
    /**
     * Appends the value as the last "FullNameEn2" element
     */
    public void addFullNameEn2(java.lang.String fullNameEn2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FULLNAMEEN2$6);
            target.setStringValue(fullNameEn2);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "FullNameEn2" element
     */
    public org.apache.xmlbeans.XmlString insertNewFullNameEn2(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(FULLNAMEEN2$6, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "FullNameEn2" element
     */
    public org.apache.xmlbeans.XmlString addNewFullNameEn2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FULLNAMEEN2$6);
            return target;
        }
    }
    
    /**
     * Removes the ith "FullNameEn2" element
     */
    public void removeFullNameEn2(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FULLNAMEEN2$6, i);
        }
    }
    
    /**
     * Gets array of all "ShortName" elements
     */
    public java.lang.String[] getShortNameArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SHORTNAME$8, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "ShortName" element
     */
    public java.lang.String getShortNameArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHORTNAME$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "ShortName" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.C35Type[] xgetShortNameArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SHORTNAME$8, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.C35Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.C35Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "ShortName" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.C35Type xgetShortNameArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C35Type)get_store().find_element_user(SHORTNAME$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "ShortName" element
     */
    public int sizeOfShortNameArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SHORTNAME$8);
        }
    }
    
    /**
     * Sets array of all "ShortName" element
     */
    public void setShortNameArray(java.lang.String[] shortNameArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(shortNameArray, SHORTNAME$8);
        }
    }
    
    /**
     * Sets ith "ShortName" element
     */
    public void setShortNameArray(int i, java.lang.String shortName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHORTNAME$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(shortName);
        }
    }
    
    /**
     * Sets (as xml) array of all "ShortName" element
     */
    public void xsetShortNameArray(com.cibeg.www.esb.common.v7_0.simpletypes.C35Type[]shortNameArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(shortNameArray, SHORTNAME$8);
        }
    }
    
    /**
     * Sets (as xml) ith "ShortName" element
     */
    public void xsetShortNameArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.C35Type shortName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C35Type)get_store().find_element_user(SHORTNAME$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(shortName);
        }
    }
    
    /**
     * Inserts the value as the ith "ShortName" element
     */
    public void insertShortName(int i, java.lang.String shortName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(SHORTNAME$8, i);
            target.setStringValue(shortName);
        }
    }
    
    /**
     * Appends the value as the last "ShortName" element
     */
    public void addShortName(java.lang.String shortName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SHORTNAME$8);
            target.setStringValue(shortName);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ShortName" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.C35Type insertNewShortName(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C35Type)get_store().insert_element_user(SHORTNAME$8, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ShortName" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.C35Type addNewShortName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C35Type)get_store().add_element_user(SHORTNAME$8);
            return target;
        }
    }
    
    /**
     * Removes the ith "ShortName" element
     */
    public void removeShortName(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SHORTNAME$8, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAMEPREFIX$10, 0);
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type xgetNamePrefix()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type)get_store().find_element_user(NAMEPREFIX$10, 0);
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
            return get_store().count_elements(NAMEPREFIX$10) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAMEPREFIX$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAMEPREFIX$10);
            }
            target.setStringValue(namePrefix);
        }
    }
    
    /**
     * Sets (as xml) the "NamePrefix" element
     */
    public void xsetNamePrefix(com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type namePrefix)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type)get_store().find_element_user(NAMEPREFIX$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type)get_store().add_element_user(NAMEPREFIX$10);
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
            get_store().remove_element(NAMEPREFIX$10, 0);
        }
    }
    
    /**
     * Gets array of all "MultName" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.MultNameType[] getMultNameArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(MULTNAME$12, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.party.MultNameType[] result = new com.cibeg.www.esb.financial.objects.v7_0.party.MultNameType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "MultName" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.MultNameType getMultNameArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.MultNameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.MultNameType)get_store().find_element_user(MULTNAME$12, i);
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
            return get_store().count_elements(MULTNAME$12);
        }
    }
    
    /**
     * Sets array of all "MultName" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setMultNameArray(com.cibeg.www.esb.financial.objects.v7_0.party.MultNameType[] multNameArray)
    {
        check_orphaned();
        arraySetterHelper(multNameArray, MULTNAME$12);
    }
    
    /**
     * Sets ith "MultName" element
     */
    public void setMultNameArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.MultNameType multName)
    {
        generatedSetterHelperImpl(multName, MULTNAME$12, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "MultName" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.MultNameType insertNewMultName(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.MultNameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.MultNameType)get_store().insert_element_user(MULTNAME$12, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "MultName" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.MultNameType addNewMultName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.MultNameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.MultNameType)get_store().add_element_user(MULTNAME$12);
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
            get_store().remove_element(MULTNAME$12, i);
        }
    }
    
    /**
     * Gets array of all "MultAddr" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.MultAddrType[] getMultAddrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(MULTADDR$14, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.party.MultAddrType[] result = new com.cibeg.www.esb.financial.objects.v7_0.party.MultAddrType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "MultAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.MultAddrType getMultAddrArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.MultAddrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.MultAddrType)get_store().find_element_user(MULTADDR$14, i);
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
            return get_store().count_elements(MULTADDR$14);
        }
    }
    
    /**
     * Sets array of all "MultAddr" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setMultAddrArray(com.cibeg.www.esb.financial.objects.v7_0.party.MultAddrType[] multAddrArray)
    {
        check_orphaned();
        arraySetterHelper(multAddrArray, MULTADDR$14);
    }
    
    /**
     * Sets ith "MultAddr" element
     */
    public void setMultAddrArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.MultAddrType multAddr)
    {
        generatedSetterHelperImpl(multAddr, MULTADDR$14, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "MultAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.MultAddrType insertNewMultAddr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.MultAddrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.MultAddrType)get_store().insert_element_user(MULTADDR$14, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "MultAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.MultAddrType addNewMultAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.MultAddrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.MultAddrType)get_store().add_element_user(MULTADDR$14);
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
            get_store().remove_element(MULTADDR$14, i);
        }
    }
    
    /**
     * Gets array of all "NameAr" elements
     */
    public java.lang.String[] getNameArArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(NAMEAR$16, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "NameAr" element
     */
    public java.lang.String getNameArArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAMEAR$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "NameAr" elements
     */
    public org.apache.xmlbeans.XmlString[] xgetNameArArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(NAMEAR$16, targetList);
            org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "NameAr" element
     */
    public org.apache.xmlbeans.XmlString xgetNameArArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NAMEAR$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "NameAr" element
     */
    public int sizeOfNameArArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NAMEAR$16);
        }
    }
    
    /**
     * Sets array of all "NameAr" element
     */
    public void setNameArArray(java.lang.String[] nameArArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(nameArArray, NAMEAR$16);
        }
    }
    
    /**
     * Sets ith "NameAr" element
     */
    public void setNameArArray(int i, java.lang.String nameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAMEAR$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(nameAr);
        }
    }
    
    /**
     * Sets (as xml) array of all "NameAr" element
     */
    public void xsetNameArArray(org.apache.xmlbeans.XmlString[]nameArArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(nameArArray, NAMEAR$16);
        }
    }
    
    /**
     * Sets (as xml) ith "NameAr" element
     */
    public void xsetNameArArray(int i, org.apache.xmlbeans.XmlString nameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NAMEAR$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(nameAr);
        }
    }
    
    /**
     * Inserts the value as the ith "NameAr" element
     */
    public void insertNameAr(int i, java.lang.String nameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(NAMEAR$16, i);
            target.setStringValue(nameAr);
        }
    }
    
    /**
     * Appends the value as the last "NameAr" element
     */
    public void addNameAr(java.lang.String nameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAMEAR$16);
            target.setStringValue(nameAr);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "NameAr" element
     */
    public org.apache.xmlbeans.XmlString insertNewNameAr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(NAMEAR$16, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "NameAr" element
     */
    public org.apache.xmlbeans.XmlString addNewNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(NAMEAR$16);
            return target;
        }
    }
    
    /**
     * Removes the ith "NameAr" element
     */
    public void removeNameAr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NAMEAR$16, i);
        }
    }
    
    /**
     * Gets array of all "AddressAr" elements
     */
    public java.lang.String[] getAddressArArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ADDRESSAR$18, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "AddressAr" element
     */
    public java.lang.String getAddressArArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESSAR$18, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "AddressAr" elements
     */
    public org.apache.xmlbeans.XmlString[] xgetAddressArArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ADDRESSAR$18, targetList);
            org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "AddressAr" element
     */
    public org.apache.xmlbeans.XmlString xgetAddressArArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ADDRESSAR$18, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "AddressAr" element
     */
    public int sizeOfAddressArArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDRESSAR$18);
        }
    }
    
    /**
     * Sets array of all "AddressAr" element
     */
    public void setAddressArArray(java.lang.String[] addressArArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(addressArArray, ADDRESSAR$18);
        }
    }
    
    /**
     * Sets ith "AddressAr" element
     */
    public void setAddressArArray(int i, java.lang.String addressAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESSAR$18, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(addressAr);
        }
    }
    
    /**
     * Sets (as xml) array of all "AddressAr" element
     */
    public void xsetAddressArArray(org.apache.xmlbeans.XmlString[]addressArArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(addressArArray, ADDRESSAR$18);
        }
    }
    
    /**
     * Sets (as xml) ith "AddressAr" element
     */
    public void xsetAddressArArray(int i, org.apache.xmlbeans.XmlString addressAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ADDRESSAR$18, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(addressAr);
        }
    }
    
    /**
     * Inserts the value as the ith "AddressAr" element
     */
    public void insertAddressAr(int i, java.lang.String addressAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(ADDRESSAR$18, i);
            target.setStringValue(addressAr);
        }
    }
    
    /**
     * Appends the value as the last "AddressAr" element
     */
    public void addAddressAr(java.lang.String addressAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDRESSAR$18);
            target.setStringValue(addressAr);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AddressAr" element
     */
    public org.apache.xmlbeans.XmlString insertNewAddressAr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(ADDRESSAR$18, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AddressAr" element
     */
    public org.apache.xmlbeans.XmlString addNewAddressAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ADDRESSAR$18);
            return target;
        }
    }
    
    /**
     * Removes the ith "AddressAr" element
     */
    public void removeAddressAr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDRESSAR$18, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHDT$20, 0);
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(BIRTHDT$20, 0);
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
            return get_store().count_elements(BIRTHDT$20) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHDT$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BIRTHDT$20);
            }
            target.setCalendarValue(birthDt);
        }
    }
    
    /**
     * Sets (as xml) the "BirthDt" element
     */
    public void xsetBirthDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType birthDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(BIRTHDT$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(BIRTHDT$20);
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
            get_store().remove_element(BIRTHDT$20, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHPLACE$22, 0);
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC96Type xgetBirthPlace()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC96Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC96Type)get_store().find_element_user(BIRTHPLACE$22, 0);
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
            return get_store().count_elements(BIRTHPLACE$22) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHPLACE$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BIRTHPLACE$22);
            }
            target.setStringValue(birthPlace);
        }
    }
    
    /**
     * Sets (as xml) the "BirthPlace" element
     */
    public void xsetBirthPlace(com.cibeg.www.esb.common.v7_0.simpletypes.NC96Type birthPlace)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC96Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC96Type)get_store().find_element_user(BIRTHPLACE$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC96Type)get_store().add_element_user(BIRTHPLACE$22);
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
            get_store().remove_element(BIRTHPLACE$22, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GENDER$24, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GENDER$24, 0);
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
            return get_store().count_elements(GENDER$24) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GENDER$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GENDER$24);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GENDER$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(GENDER$24);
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
            get_store().remove_element(GENDER$24, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MARITALSTAT$26, 0);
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
    public com.cibeg.www.esb.common.v7_0.enums.MaritalStatEnumType xgetMaritalStat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.MaritalStatEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.MaritalStatEnumType)get_store().find_element_user(MARITALSTAT$26, 0);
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
            return get_store().count_elements(MARITALSTAT$26) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MARITALSTAT$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MARITALSTAT$26);
            }
            target.setStringValue(maritalStat);
        }
    }
    
    /**
     * Sets (as xml) the "MaritalStat" element
     */
    public void xsetMaritalStat(com.cibeg.www.esb.common.v7_0.enums.MaritalStatEnumType maritalStat)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.MaritalStatEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.MaritalStatEnumType)get_store().find_element_user(MARITALSTAT$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.MaritalStatEnumType)get_store().add_element_user(MARITALSTAT$26);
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
            get_store().remove_element(MARITALSTAT$26, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OCCUPATION$28, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OCCUPATION$28, 0);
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
            return get_store().count_elements(OCCUPATION$28) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OCCUPATION$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OCCUPATION$28);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OCCUPATION$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OCCUPATION$28);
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
            get_store().remove_element(OCCUPATION$28, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NATIONALITY$30, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NATIONALITY$30, 0);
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
            return get_store().count_elements(NATIONALITY$30) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NATIONALITY$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NATIONALITY$30);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NATIONALITY$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(NATIONALITY$30);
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
            get_store().remove_element(NATIONALITY$30, 0);
        }
    }
    
    /**
     * Gets array of all "OtherNationality" elements
     */
    public java.lang.String[] getOtherNationalityArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(OTHERNATIONALITY$32, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "OtherNationality" element
     */
    public java.lang.String getOtherNationalityArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHERNATIONALITY$32, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "OtherNationality" elements
     */
    public org.apache.xmlbeans.XmlString[] xgetOtherNationalityArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(OTHERNATIONALITY$32, targetList);
            org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "OtherNationality" element
     */
    public org.apache.xmlbeans.XmlString xgetOtherNationalityArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OTHERNATIONALITY$32, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "OtherNationality" element
     */
    public int sizeOfOtherNationalityArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTHERNATIONALITY$32);
        }
    }
    
    /**
     * Sets array of all "OtherNationality" element
     */
    public void setOtherNationalityArray(java.lang.String[] otherNationalityArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(otherNationalityArray, OTHERNATIONALITY$32);
        }
    }
    
    /**
     * Sets ith "OtherNationality" element
     */
    public void setOtherNationalityArray(int i, java.lang.String otherNationality)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHERNATIONALITY$32, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(otherNationality);
        }
    }
    
    /**
     * Sets (as xml) array of all "OtherNationality" element
     */
    public void xsetOtherNationalityArray(org.apache.xmlbeans.XmlString[]otherNationalityArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(otherNationalityArray, OTHERNATIONALITY$32);
        }
    }
    
    /**
     * Sets (as xml) ith "OtherNationality" element
     */
    public void xsetOtherNationalityArray(int i, org.apache.xmlbeans.XmlString otherNationality)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OTHERNATIONALITY$32, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(otherNationality);
        }
    }
    
    /**
     * Inserts the value as the ith "OtherNationality" element
     */
    public void insertOtherNationality(int i, java.lang.String otherNationality)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(OTHERNATIONALITY$32, i);
            target.setStringValue(otherNationality);
        }
    }
    
    /**
     * Appends the value as the last "OtherNationality" element
     */
    public void addOtherNationality(java.lang.String otherNationality)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OTHERNATIONALITY$32);
            target.setStringValue(otherNationality);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "OtherNationality" element
     */
    public org.apache.xmlbeans.XmlString insertNewOtherNationality(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(OTHERNATIONALITY$32, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "OtherNationality" element
     */
    public org.apache.xmlbeans.XmlString addNewOtherNationality()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OTHERNATIONALITY$32);
            return target;
        }
    }
    
    /**
     * Removes the ith "OtherNationality" element
     */
    public void removeOtherNationality(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTHERNATIONALITY$32, i);
        }
    }
    
    /**
     * Gets the "Domicile" element
     */
    public java.lang.String getDomicile()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DOMICILE$34, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Domicile" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type xgetDomicile()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type)get_store().find_element_user(DOMICILE$34, 0);
            return target;
        }
    }
    
    /**
     * True if has "Domicile" element
     */
    public boolean isSetDomicile()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DOMICILE$34) != 0;
        }
    }
    
    /**
     * Sets the "Domicile" element
     */
    public void setDomicile(java.lang.String domicile)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DOMICILE$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DOMICILE$34);
            }
            target.setStringValue(domicile);
        }
    }
    
    /**
     * Sets (as xml) the "Domicile" element
     */
    public void xsetDomicile(com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type domicile)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type)get_store().find_element_user(DOMICILE$34, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type)get_store().add_element_user(DOMICILE$34);
            }
            target.set(domicile);
        }
    }
    
    /**
     * Unsets the "Domicile" element
     */
    public void unsetDomicile()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DOMICILE$34, 0);
        }
    }
    
    /**
     * Gets array of all "HomeAddr" elements
     */
    public java.lang.String[] getHomeAddrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(HOMEADDR$36, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "HomeAddr" element
     */
    public java.lang.String getHomeAddrArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOMEADDR$36, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "HomeAddr" elements
     */
    public org.apache.xmlbeans.XmlString[] xgetHomeAddrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(HOMEADDR$36, targetList);
            org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "HomeAddr" element
     */
    public org.apache.xmlbeans.XmlString xgetHomeAddrArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(HOMEADDR$36, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "HomeAddr" element
     */
    public int sizeOfHomeAddrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HOMEADDR$36);
        }
    }
    
    /**
     * Sets array of all "HomeAddr" element
     */
    public void setHomeAddrArray(java.lang.String[] homeAddrArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(homeAddrArray, HOMEADDR$36);
        }
    }
    
    /**
     * Sets ith "HomeAddr" element
     */
    public void setHomeAddrArray(int i, java.lang.String homeAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOMEADDR$36, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(homeAddr);
        }
    }
    
    /**
     * Sets (as xml) array of all "HomeAddr" element
     */
    public void xsetHomeAddrArray(org.apache.xmlbeans.XmlString[]homeAddrArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(homeAddrArray, HOMEADDR$36);
        }
    }
    
    /**
     * Sets (as xml) ith "HomeAddr" element
     */
    public void xsetHomeAddrArray(int i, org.apache.xmlbeans.XmlString homeAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(HOMEADDR$36, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(homeAddr);
        }
    }
    
    /**
     * Inserts the value as the ith "HomeAddr" element
     */
    public void insertHomeAddr(int i, java.lang.String homeAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(HOMEADDR$36, i);
            target.setStringValue(homeAddr);
        }
    }
    
    /**
     * Appends the value as the last "HomeAddr" element
     */
    public void addHomeAddr(java.lang.String homeAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HOMEADDR$36);
            target.setStringValue(homeAddr);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "HomeAddr" element
     */
    public org.apache.xmlbeans.XmlString insertNewHomeAddr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(HOMEADDR$36, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "HomeAddr" element
     */
    public org.apache.xmlbeans.XmlString addNewHomeAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(HOMEADDR$36);
            return target;
        }
    }
    
    /**
     * Removes the ith "HomeAddr" element
     */
    public void removeHomeAddr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HOMEADDR$36, i);
        }
    }
    
    /**
     * Gets the "HomeDistrict" element
     */
    public java.lang.String getHomeDistrict()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOMEDISTRICT$38, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "HomeDistrict" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type xgetHomeDistrict()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(HOMEDISTRICT$38, 0);
            return target;
        }
    }
    
    /**
     * True if has "HomeDistrict" element
     */
    public boolean isSetHomeDistrict()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HOMEDISTRICT$38) != 0;
        }
    }
    
    /**
     * Sets the "HomeDistrict" element
     */
    public void setHomeDistrict(java.lang.String homeDistrict)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOMEDISTRICT$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HOMEDISTRICT$38);
            }
            target.setStringValue(homeDistrict);
        }
    }
    
    /**
     * Sets (as xml) the "HomeDistrict" element
     */
    public void xsetHomeDistrict(com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type homeDistrict)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(HOMEDISTRICT$38, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().add_element_user(HOMEDISTRICT$38);
            }
            target.set(homeDistrict);
        }
    }
    
    /**
     * Unsets the "HomeDistrict" element
     */
    public void unsetHomeDistrict()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HOMEDISTRICT$38, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WORKADDR$40, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(WORKADDR$40, 0);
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
            return get_store().count_elements(WORKADDR$40) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WORKADDR$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(WORKADDR$40);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(WORKADDR$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(WORKADDR$40);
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
            get_store().remove_element(WORKADDR$40, 0);
        }
    }
    
    /**
     * Gets array of all "PostalCode" elements
     */
    public java.lang.String[] getPostalCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(POSTALCODE$42, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "PostalCode" element
     */
    public java.lang.String getPostalCodeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTALCODE$42, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "PostalCode" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] xgetPostalCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(POSTALCODE$42, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "PostalCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetPostalCodeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(POSTALCODE$42, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PostalCode" element
     */
    public int sizeOfPostalCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POSTALCODE$42);
        }
    }
    
    /**
     * Sets array of all "PostalCode" element
     */
    public void setPostalCodeArray(java.lang.String[] postalCodeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(postalCodeArray, POSTALCODE$42);
        }
    }
    
    /**
     * Sets ith "PostalCode" element
     */
    public void setPostalCodeArray(int i, java.lang.String postalCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTALCODE$42, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(postalCode);
        }
    }
    
    /**
     * Sets (as xml) array of all "PostalCode" element
     */
    public void xsetPostalCodeArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[]postalCodeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(postalCodeArray, POSTALCODE$42);
        }
    }
    
    /**
     * Sets (as xml) ith "PostalCode" element
     */
    public void xsetPostalCodeArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type postalCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(POSTALCODE$42, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(postalCode);
        }
    }
    
    /**
     * Inserts the value as the ith "PostalCode" element
     */
    public void insertPostalCode(int i, java.lang.String postalCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(POSTALCODE$42, i);
            target.setStringValue(postalCode);
        }
    }
    
    /**
     * Appends the value as the last "PostalCode" element
     */
    public void addPostalCode(java.lang.String postalCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POSTALCODE$42);
            target.setStringValue(postalCode);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PostalCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type insertNewPostalCode(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().insert_element_user(POSTALCODE$42, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PostalCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type addNewPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(POSTALCODE$42);
            return target;
        }
    }
    
    /**
     * Removes the ith "PostalCode" element
     */
    public void removePostalCode(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POSTALCODE$42, i);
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
            get_store().find_all_element_users(EMAILADDRLIST$44, targetList);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAILADDRLIST$44, i);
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.EmailType[] xgetEmailAddrListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(EMAILADDRLIST$44, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.EmailType[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.EmailType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "EmailAddrList" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.EmailType xgetEmailAddrListArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.EmailType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.EmailType)get_store().find_element_user(EMAILADDRLIST$44, i);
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
            return get_store().count_elements(EMAILADDRLIST$44);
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
            arraySetterHelper(emailAddrListArray, EMAILADDRLIST$44);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAILADDRLIST$44, i);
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
    public void xsetEmailAddrListArray(com.cibeg.www.esb.common.v7_0.simpletypes.EmailType[]emailAddrListArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(emailAddrListArray, EMAILADDRLIST$44);
        }
    }
    
    /**
     * Sets (as xml) ith "EmailAddrList" element
     */
    public void xsetEmailAddrListArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.EmailType emailAddrList)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.EmailType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.EmailType)get_store().find_element_user(EMAILADDRLIST$44, i);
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
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(EMAILADDRLIST$44, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMAILADDRLIST$44);
            target.setStringValue(emailAddrList);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "EmailAddrList" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.EmailType insertNewEmailAddrList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.EmailType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.EmailType)get_store().insert_element_user(EMAILADDRLIST$44, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "EmailAddrList" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.EmailType addNewEmailAddrList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.EmailType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.EmailType)get_store().add_element_user(EMAILADDRLIST$44);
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
            get_store().remove_element(EMAILADDRLIST$44, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESIDENCECOUNTRY$46, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RESIDENCECOUNTRY$46, 0);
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
            return get_store().count_elements(RESIDENCECOUNTRY$46) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESIDENCECOUNTRY$46, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RESIDENCECOUNTRY$46);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RESIDENCECOUNTRY$46, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RESIDENCECOUNTRY$46);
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
            get_store().remove_element(RESIDENCECOUNTRY$46, 0);
        }
    }
    
    /**
     * Gets array of all "PhoneList" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType[] getPhoneListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PHONELIST$48, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType[] result = new com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "PhoneList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType getPhoneListArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType)get_store().find_element_user(PHONELIST$48, i);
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
            return get_store().count_elements(PHONELIST$48);
        }
    }
    
    /**
     * Sets array of all "PhoneList" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setPhoneListArray(com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType[] phoneListArray)
    {
        check_orphaned();
        arraySetterHelper(phoneListArray, PHONELIST$48);
    }
    
    /**
     * Sets ith "PhoneList" element
     */
    public void setPhoneListArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType phoneList)
    {
        generatedSetterHelperImpl(phoneList, PHONELIST$48, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PhoneList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType insertNewPhoneList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType)get_store().insert_element_user(PHONELIST$48, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PhoneList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType addNewPhoneList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType)get_store().add_element_user(PHONELIST$48);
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
            get_store().remove_element(PHONELIST$48, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EDUCATIONLEVEL$50, 0);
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
    public com.cibeg.www.esb.common.v7_0.enums.EducationLevelEnumType xgetEducationLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.EducationLevelEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.EducationLevelEnumType)get_store().find_element_user(EDUCATIONLEVEL$50, 0);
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
            return get_store().count_elements(EDUCATIONLEVEL$50) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EDUCATIONLEVEL$50, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EDUCATIONLEVEL$50);
            }
            target.setStringValue(educationLevel);
        }
    }
    
    /**
     * Sets (as xml) the "EducationLevel" element
     */
    public void xsetEducationLevel(com.cibeg.www.esb.common.v7_0.enums.EducationLevelEnumType educationLevel)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.EducationLevelEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.EducationLevelEnumType)get_store().find_element_user(EDUCATIONLEVEL$50, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.EducationLevelEnumType)get_store().add_element_user(EDUCATIONLEVEL$50);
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
            get_store().remove_element(EDUCATIONLEVEL$50, 0);
        }
    }
    
    /**
     * Gets array of all "SpokenLanguage" elements
     */
    public java.lang.String[] getSpokenLanguageArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SPOKENLANGUAGE$52, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "SpokenLanguage" element
     */
    public java.lang.String getSpokenLanguageArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SPOKENLANGUAGE$52, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "SpokenLanguage" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type[] xgetSpokenLanguageArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SPOKENLANGUAGE$52, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "SpokenLanguage" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type xgetSpokenLanguageArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().find_element_user(SPOKENLANGUAGE$52, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "SpokenLanguage" element
     */
    public int sizeOfSpokenLanguageArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SPOKENLANGUAGE$52);
        }
    }
    
    /**
     * Sets array of all "SpokenLanguage" element
     */
    public void setSpokenLanguageArray(java.lang.String[] spokenLanguageArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(spokenLanguageArray, SPOKENLANGUAGE$52);
        }
    }
    
    /**
     * Sets ith "SpokenLanguage" element
     */
    public void setSpokenLanguageArray(int i, java.lang.String spokenLanguage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SPOKENLANGUAGE$52, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(spokenLanguage);
        }
    }
    
    /**
     * Sets (as xml) array of all "SpokenLanguage" element
     */
    public void xsetSpokenLanguageArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type[]spokenLanguageArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(spokenLanguageArray, SPOKENLANGUAGE$52);
        }
    }
    
    /**
     * Sets (as xml) ith "SpokenLanguage" element
     */
    public void xsetSpokenLanguageArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type spokenLanguage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().find_element_user(SPOKENLANGUAGE$52, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(spokenLanguage);
        }
    }
    
    /**
     * Inserts the value as the ith "SpokenLanguage" element
     */
    public void insertSpokenLanguage(int i, java.lang.String spokenLanguage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(SPOKENLANGUAGE$52, i);
            target.setStringValue(spokenLanguage);
        }
    }
    
    /**
     * Appends the value as the last "SpokenLanguage" element
     */
    public void addSpokenLanguage(java.lang.String spokenLanguage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SPOKENLANGUAGE$52);
            target.setStringValue(spokenLanguage);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SpokenLanguage" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type insertNewSpokenLanguage(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().insert_element_user(SPOKENLANGUAGE$52, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SpokenLanguage" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type addNewSpokenLanguage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().add_element_user(SPOKENLANGUAGE$52);
            return target;
        }
    }
    
    /**
     * Removes the ith "SpokenLanguage" element
     */
    public void removeSpokenLanguage(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SPOKENLANGUAGE$52, i);
        }
    }
    
    /**
     * Gets the "Employment" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.EmploymentInfoType getEmployment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.EmploymentInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.EmploymentInfoType)get_store().find_element_user(EMPLOYMENT$54, 0);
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
            return get_store().count_elements(EMPLOYMENT$54) != 0;
        }
    }
    
    /**
     * Sets the "Employment" element
     */
    public void setEmployment(com.cibeg.www.esb.financial.objects.v7_0.party.EmploymentInfoType employment)
    {
        generatedSetterHelperImpl(employment, EMPLOYMENT$54, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Employment" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.EmploymentInfoType addNewEmployment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.EmploymentInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.EmploymentInfoType)get_store().add_element_user(EMPLOYMENT$54);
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
            get_store().remove_element(EMPLOYMENT$54, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETAILGROUP$56, 0);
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
    public com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType.RetailGroup xgetRetailGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType.RetailGroup target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType.RetailGroup)get_store().find_element_user(RETAILGROUP$56, 0);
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
            return get_store().count_elements(RETAILGROUP$56) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETAILGROUP$56, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RETAILGROUP$56);
            }
            target.setStringValue(retailGroup);
        }
    }
    
    /**
     * Sets (as xml) the "RetailGroup" element
     */
    public void xsetRetailGroup(com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType.RetailGroup retailGroup)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType.RetailGroup target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType.RetailGroup)get_store().find_element_user(RETAILGROUP$56, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType.RetailGroup)get_store().add_element_user(RETAILGROUP$56);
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
            get_store().remove_element(RETAILGROUP$56, 0);
        }
    }
    
    /**
     * Gets array of all "PreviousPartyNameInfo" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PreviousPartyNameInfoType[] getPreviousPartyNameInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PREVIOUSPARTYNAMEINFO$58, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.party.PreviousPartyNameInfoType[] result = new com.cibeg.www.esb.financial.objects.v7_0.party.PreviousPartyNameInfoType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "PreviousPartyNameInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PreviousPartyNameInfoType getPreviousPartyNameInfoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PreviousPartyNameInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PreviousPartyNameInfoType)get_store().find_element_user(PREVIOUSPARTYNAMEINFO$58, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PreviousPartyNameInfo" element
     */
    public int sizeOfPreviousPartyNameInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PREVIOUSPARTYNAMEINFO$58);
        }
    }
    
    /**
     * Sets array of all "PreviousPartyNameInfo" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setPreviousPartyNameInfoArray(com.cibeg.www.esb.financial.objects.v7_0.party.PreviousPartyNameInfoType[] previousPartyNameInfoArray)
    {
        check_orphaned();
        arraySetterHelper(previousPartyNameInfoArray, PREVIOUSPARTYNAMEINFO$58);
    }
    
    /**
     * Sets ith "PreviousPartyNameInfo" element
     */
    public void setPreviousPartyNameInfoArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.PreviousPartyNameInfoType previousPartyNameInfo)
    {
        generatedSetterHelperImpl(previousPartyNameInfo, PREVIOUSPARTYNAMEINFO$58, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PreviousPartyNameInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PreviousPartyNameInfoType insertNewPreviousPartyNameInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PreviousPartyNameInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PreviousPartyNameInfoType)get_store().insert_element_user(PREVIOUSPARTYNAMEINFO$58, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PreviousPartyNameInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PreviousPartyNameInfoType addNewPreviousPartyNameInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PreviousPartyNameInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PreviousPartyNameInfoType)get_store().add_element_user(PREVIOUSPARTYNAMEINFO$58);
            return target;
        }
    }
    
    /**
     * Removes the ith "PreviousPartyNameInfo" element
     */
    public void removePreviousPartyNameInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PREVIOUSPARTYNAMEINFO$58, i);
        }
    }
    
    /**
     * Gets the "USTelephone" element
     */
    public boolean getUSTelephone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(USTELEPHONE$60, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "USTelephone" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetUSTelephone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(USTELEPHONE$60, 0);
            return target;
        }
    }
    
    /**
     * True if has "USTelephone" element
     */
    public boolean isSetUSTelephone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(USTELEPHONE$60) != 0;
        }
    }
    
    /**
     * Sets the "USTelephone" element
     */
    public void setUSTelephone(boolean usTelephone)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(USTELEPHONE$60, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(USTELEPHONE$60);
            }
            target.setBooleanValue(usTelephone);
        }
    }
    
    /**
     * Sets (as xml) the "USTelephone" element
     */
    public void xsetUSTelephone(org.apache.xmlbeans.XmlBoolean usTelephone)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(USTELEPHONE$60, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(USTELEPHONE$60);
            }
            target.set(usTelephone);
        }
    }
    
    /**
     * Unsets the "USTelephone" element
     */
    public void unsetUSTelephone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(USTELEPHONE$60, 0);
        }
    }
    
    /**
     * Gets the "HomeCountry" element
     */
    public java.lang.String getHomeCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOMECOUNTRY$62, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "HomeCountry" element
     */
    public org.apache.xmlbeans.XmlString xgetHomeCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(HOMECOUNTRY$62, 0);
            return target;
        }
    }
    
    /**
     * True if has "HomeCountry" element
     */
    public boolean isSetHomeCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HOMECOUNTRY$62) != 0;
        }
    }
    
    /**
     * Sets the "HomeCountry" element
     */
    public void setHomeCountry(java.lang.String homeCountry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOMECOUNTRY$62, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HOMECOUNTRY$62);
            }
            target.setStringValue(homeCountry);
        }
    }
    
    /**
     * Sets (as xml) the "HomeCountry" element
     */
    public void xsetHomeCountry(org.apache.xmlbeans.XmlString homeCountry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(HOMECOUNTRY$62, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(HOMECOUNTRY$62);
            }
            target.set(homeCountry);
        }
    }
    
    /**
     * Unsets the "HomeCountry" element
     */
    public void unsetHomeCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HOMECOUNTRY$62, 0);
        }
    }
    
    /**
     * Gets the "BirthCountry" element
     */
    public java.lang.String getBirthCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHCOUNTRY$64, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BirthCountry" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type xgetBirthCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(BIRTHCOUNTRY$64, 0);
            return target;
        }
    }
    
    /**
     * True if has "BirthCountry" element
     */
    public boolean isSetBirthCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BIRTHCOUNTRY$64) != 0;
        }
    }
    
    /**
     * Sets the "BirthCountry" element
     */
    public void setBirthCountry(java.lang.String birthCountry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHCOUNTRY$64, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BIRTHCOUNTRY$64);
            }
            target.setStringValue(birthCountry);
        }
    }
    
    /**
     * Sets (as xml) the "BirthCountry" element
     */
    public void xsetBirthCountry(com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type birthCountry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(BIRTHCOUNTRY$64, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().add_element_user(BIRTHCOUNTRY$64);
            }
            target.set(birthCountry);
        }
    }
    
    /**
     * Unsets the "BirthCountry" element
     */
    public void unsetBirthCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BIRTHCOUNTRY$64, 0);
        }
    }
    
    /**
     * Gets the "IssuanceCountry" element
     */
    public java.lang.String getIssuanceCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUANCECOUNTRY$66, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IssuanceCountry" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type xgetIssuanceCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(ISSUANCECOUNTRY$66, 0);
            return target;
        }
    }
    
    /**
     * True if has "IssuanceCountry" element
     */
    public boolean isSetIssuanceCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISSUANCECOUNTRY$66) != 0;
        }
    }
    
    /**
     * Sets the "IssuanceCountry" element
     */
    public void setIssuanceCountry(java.lang.String issuanceCountry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUANCECOUNTRY$66, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSUANCECOUNTRY$66);
            }
            target.setStringValue(issuanceCountry);
        }
    }
    
    /**
     * Sets (as xml) the "IssuanceCountry" element
     */
    public void xsetIssuanceCountry(com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type issuanceCountry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(ISSUANCECOUNTRY$66, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().add_element_user(ISSUANCECOUNTRY$66);
            }
            target.set(issuanceCountry);
        }
    }
    
    /**
     * Unsets the "IssuanceCountry" element
     */
    public void unsetIssuanceCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISSUANCECOUNTRY$66, 0);
        }
    }
    
    /**
     * Gets the "PublicFigure" element
     */
    public boolean getPublicFigure()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PUBLICFIGURE$68, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "PublicFigure" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetPublicFigure()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(PUBLICFIGURE$68, 0);
            return target;
        }
    }
    
    /**
     * True if has "PublicFigure" element
     */
    public boolean isSetPublicFigure()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PUBLICFIGURE$68) != 0;
        }
    }
    
    /**
     * Sets the "PublicFigure" element
     */
    public void setPublicFigure(boolean publicFigure)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PUBLICFIGURE$68, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PUBLICFIGURE$68);
            }
            target.setBooleanValue(publicFigure);
        }
    }
    
    /**
     * Sets (as xml) the "PublicFigure" element
     */
    public void xsetPublicFigure(org.apache.xmlbeans.XmlBoolean publicFigure)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(PUBLICFIGURE$68, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(PUBLICFIGURE$68);
            }
            target.set(publicFigure);
        }
    }
    
    /**
     * Unsets the "PublicFigure" element
     */
    public void unsetPublicFigure()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PUBLICFIGURE$68, 0);
        }
    }
    
    /**
     * Gets the "FifthActivityCode" element
     */
    public java.lang.String getFifthActivityCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIFTHACTIVITYCODE$70, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FifthActivityCode" element
     */
    public org.apache.xmlbeans.XmlString xgetFifthActivityCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FIFTHACTIVITYCODE$70, 0);
            return target;
        }
    }
    
    /**
     * True if has "FifthActivityCode" element
     */
    public boolean isSetFifthActivityCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FIFTHACTIVITYCODE$70) != 0;
        }
    }
    
    /**
     * Sets the "FifthActivityCode" element
     */
    public void setFifthActivityCode(java.lang.String fifthActivityCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIFTHACTIVITYCODE$70, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FIFTHACTIVITYCODE$70);
            }
            target.setStringValue(fifthActivityCode);
        }
    }
    
    /**
     * Sets (as xml) the "FifthActivityCode" element
     */
    public void xsetFifthActivityCode(org.apache.xmlbeans.XmlString fifthActivityCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FIFTHACTIVITYCODE$70, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FIFTHACTIVITYCODE$70);
            }
            target.set(fifthActivityCode);
        }
    }
    
    /**
     * Unsets the "FifthActivityCode" element
     */
    public void unsetFifthActivityCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FIFTHACTIVITYCODE$70, 0);
        }
    }
    
    /**
     * Gets the "AnotherCountryResidence" element
     */
    public boolean getAnotherCountryResidence()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ANOTHERCOUNTRYRESIDENCE$72, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "AnotherCountryResidence" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetAnotherCountryResidence()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ANOTHERCOUNTRYRESIDENCE$72, 0);
            return target;
        }
    }
    
    /**
     * True if has "AnotherCountryResidence" element
     */
    public boolean isSetAnotherCountryResidence()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ANOTHERCOUNTRYRESIDENCE$72) != 0;
        }
    }
    
    /**
     * Sets the "AnotherCountryResidence" element
     */
    public void setAnotherCountryResidence(boolean anotherCountryResidence)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ANOTHERCOUNTRYRESIDENCE$72, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ANOTHERCOUNTRYRESIDENCE$72);
            }
            target.setBooleanValue(anotherCountryResidence);
        }
    }
    
    /**
     * Sets (as xml) the "AnotherCountryResidence" element
     */
    public void xsetAnotherCountryResidence(org.apache.xmlbeans.XmlBoolean anotherCountryResidence)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ANOTHERCOUNTRYRESIDENCE$72, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(ANOTHERCOUNTRYRESIDENCE$72);
            }
            target.set(anotherCountryResidence);
        }
    }
    
    /**
     * Unsets the "AnotherCountryResidence" element
     */
    public void unsetAnotherCountryResidence()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ANOTHERCOUNTRYRESIDENCE$72, 0);
        }
    }
    
    /**
     * Gets the "SegmentLine" element
     */
    public java.lang.String getSegmentLine()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SEGMENTLINE$74, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SegmentLine" element
     */
    public org.apache.xmlbeans.XmlString xgetSegmentLine()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SEGMENTLINE$74, 0);
            return target;
        }
    }
    
    /**
     * True if has "SegmentLine" element
     */
    public boolean isSetSegmentLine()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SEGMENTLINE$74) != 0;
        }
    }
    
    /**
     * Sets the "SegmentLine" element
     */
    public void setSegmentLine(java.lang.String segmentLine)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SEGMENTLINE$74, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SEGMENTLINE$74);
            }
            target.setStringValue(segmentLine);
        }
    }
    
    /**
     * Sets (as xml) the "SegmentLine" element
     */
    public void xsetSegmentLine(org.apache.xmlbeans.XmlString segmentLine)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SEGMENTLINE$74, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SEGMENTLINE$74);
            }
            target.set(segmentLine);
        }
    }
    
    /**
     * Unsets the "SegmentLine" element
     */
    public void unsetSegmentLine()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SEGMENTLINE$74, 0);
        }
    }
    /**
     * An XML RetailGroup(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType$RetailGroup.
     */
    public static class RetailGroupImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType.RetailGroup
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
