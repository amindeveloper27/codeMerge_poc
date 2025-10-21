/*
 * XML Type:  CompanyInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.loans.impl;
/**
 * An XML CompanyInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/loans).
 *
 * This is a complex type.
 */
public class CompanyInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType
{
    private static final long serialVersionUID = 1L;
    
    public CompanyInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NAME$0 = 
        new javax.xml.namespace.QName("", "Name");
    private static final javax.xml.namespace.QName COMPANYADDRESS$2 = 
        new javax.xml.namespace.QName("", "CompanyAddress");
    private static final javax.xml.namespace.QName LEGALIDENT$4 = 
        new javax.xml.namespace.QName("", "LegalIdent");
    private static final javax.xml.namespace.QName REGISTRATIONOFFICE$6 = 
        new javax.xml.namespace.QName("", "RegistrationOffice");
    private static final javax.xml.namespace.QName INDUSTRY$8 = 
        new javax.xml.namespace.QName("", "Industry");
    private static final javax.xml.namespace.QName EMPLOYEEINFO$10 = 
        new javax.xml.namespace.QName("", "EmployeeInfo");
    private static final javax.xml.namespace.QName SHAREHOLDERSINFO$12 = 
        new javax.xml.namespace.QName("", "ShareHoldersInfo");
    private static final javax.xml.namespace.QName ACTIVITYDESCRIPTION$14 = 
        new javax.xml.namespace.QName("", "ActivityDescription");
    private static final javax.xml.namespace.QName BUSINESSSTARTDATE$16 = 
        new javax.xml.namespace.QName("", "BusinessStartDate");
    private static final javax.xml.namespace.QName SIZEINFO$18 = 
        new javax.xml.namespace.QName("", "SizeInfo");
    private static final javax.xml.namespace.QName HASSISTERCOMPANIES$20 = 
        new javax.xml.namespace.QName("", "hasSisterCompanies");
    private static final javax.xml.namespace.QName RELATIONSHIP$22 = 
        new javax.xml.namespace.QName("", "Relationship");
    
    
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
     * Gets the "CompanyAddress" element
     */
    public java.lang.String getCompanyAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPANYADDRESS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CompanyAddress" element
     */
    public org.apache.xmlbeans.XmlString xgetCompanyAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMPANYADDRESS$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "CompanyAddress" element
     */
    public boolean isSetCompanyAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMPANYADDRESS$2) != 0;
        }
    }
    
    /**
     * Sets the "CompanyAddress" element
     */
    public void setCompanyAddress(java.lang.String companyAddress)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPANYADDRESS$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMPANYADDRESS$2);
            }
            target.setStringValue(companyAddress);
        }
    }
    
    /**
     * Sets (as xml) the "CompanyAddress" element
     */
    public void xsetCompanyAddress(org.apache.xmlbeans.XmlString companyAddress)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMPANYADDRESS$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COMPANYADDRESS$2);
            }
            target.set(companyAddress);
        }
    }
    
    /**
     * Unsets the "CompanyAddress" element
     */
    public void unsetCompanyAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMPANYADDRESS$2, 0);
        }
    }
    
    /**
     * Gets array of all "LegalIdent" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType[] getLegalIdentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(LEGALIDENT$4, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType[] result = new com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "LegalIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType getLegalIdentArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType)get_store().find_element_user(LEGALIDENT$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "LegalIdent" element
     */
    public int sizeOfLegalIdentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALIDENT$4);
        }
    }
    
    /**
     * Sets array of all "LegalIdent" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setLegalIdentArray(com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType[] legalIdentArray)
    {
        check_orphaned();
        arraySetterHelper(legalIdentArray, LEGALIDENT$4);
    }
    
    /**
     * Sets ith "LegalIdent" element
     */
    public void setLegalIdentArray(int i, com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType legalIdent)
    {
        generatedSetterHelperImpl(legalIdent, LEGALIDENT$4, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "LegalIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType insertNewLegalIdent(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType)get_store().insert_element_user(LEGALIDENT$4, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "LegalIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType addNewLegalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType)get_store().add_element_user(LEGALIDENT$4);
            return target;
        }
    }
    
    /**
     * Removes the ith "LegalIdent" element
     */
    public void removeLegalIdent(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALIDENT$4, i);
        }
    }
    
    /**
     * Gets the "RegistrationOffice" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType getRegistrationOffice()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType)get_store().find_element_user(REGISTRATIONOFFICE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RegistrationOffice" element
     */
    public boolean isSetRegistrationOffice()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REGISTRATIONOFFICE$6) != 0;
        }
    }
    
    /**
     * Sets the "RegistrationOffice" element
     */
    public void setRegistrationOffice(com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType registrationOffice)
    {
        generatedSetterHelperImpl(registrationOffice, REGISTRATIONOFFICE$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RegistrationOffice" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType addNewRegistrationOffice()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType)get_store().add_element_user(REGISTRATIONOFFICE$6);
            return target;
        }
    }
    
    /**
     * Unsets the "RegistrationOffice" element
     */
    public void unsetRegistrationOffice()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REGISTRATIONOFFICE$6, 0);
        }
    }
    
    /**
     * Gets array of all "Industry" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType[] getIndustryArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INDUSTRY$8, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType[] result = new com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Industry" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType getIndustryArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType)get_store().find_element_user(INDUSTRY$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Industry" element
     */
    public int sizeOfIndustryArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INDUSTRY$8);
        }
    }
    
    /**
     * Sets array of all "Industry" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setIndustryArray(com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType[] industryArray)
    {
        check_orphaned();
        arraySetterHelper(industryArray, INDUSTRY$8);
    }
    
    /**
     * Sets ith "Industry" element
     */
    public void setIndustryArray(int i, com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType industry)
    {
        generatedSetterHelperImpl(industry, INDUSTRY$8, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Industry" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType insertNewIndustry(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType)get_store().insert_element_user(INDUSTRY$8, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Industry" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType addNewIndustry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType)get_store().add_element_user(INDUSTRY$8);
            return target;
        }
    }
    
    /**
     * Removes the ith "Industry" element
     */
    public void removeIndustry(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INDUSTRY$8, i);
        }
    }
    
    /**
     * Gets the "EmployeeInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.EmployeeInfo getEmployeeInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.EmployeeInfo target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.EmployeeInfo)get_store().find_element_user(EMPLOYEEINFO$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "EmployeeInfo" element
     */
    public boolean isSetEmployeeInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMPLOYEEINFO$10) != 0;
        }
    }
    
    /**
     * Sets the "EmployeeInfo" element
     */
    public void setEmployeeInfo(com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.EmployeeInfo employeeInfo)
    {
        generatedSetterHelperImpl(employeeInfo, EMPLOYEEINFO$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "EmployeeInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.EmployeeInfo addNewEmployeeInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.EmployeeInfo target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.EmployeeInfo)get_store().add_element_user(EMPLOYEEINFO$10);
            return target;
        }
    }
    
    /**
     * Unsets the "EmployeeInfo" element
     */
    public void unsetEmployeeInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMPLOYEEINFO$10, 0);
        }
    }
    
    /**
     * Gets the "ShareHoldersInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo getShareHoldersInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo)get_store().find_element_user(SHAREHOLDERSINFO$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ShareHoldersInfo" element
     */
    public boolean isSetShareHoldersInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SHAREHOLDERSINFO$12) != 0;
        }
    }
    
    /**
     * Sets the "ShareHoldersInfo" element
     */
    public void setShareHoldersInfo(com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo shareHoldersInfo)
    {
        generatedSetterHelperImpl(shareHoldersInfo, SHAREHOLDERSINFO$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ShareHoldersInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo addNewShareHoldersInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo)get_store().add_element_user(SHAREHOLDERSINFO$12);
            return target;
        }
    }
    
    /**
     * Unsets the "ShareHoldersInfo" element
     */
    public void unsetShareHoldersInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SHAREHOLDERSINFO$12, 0);
        }
    }
    
    /**
     * Gets the "ActivityDescription" element
     */
    public java.lang.String getActivityDescription()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVITYDESCRIPTION$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActivityDescription" element
     */
    public org.apache.xmlbeans.XmlString xgetActivityDescription()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACTIVITYDESCRIPTION$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "ActivityDescription" element
     */
    public boolean isSetActivityDescription()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTIVITYDESCRIPTION$14) != 0;
        }
    }
    
    /**
     * Sets the "ActivityDescription" element
     */
    public void setActivityDescription(java.lang.String activityDescription)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVITYDESCRIPTION$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVITYDESCRIPTION$14);
            }
            target.setStringValue(activityDescription);
        }
    }
    
    /**
     * Sets (as xml) the "ActivityDescription" element
     */
    public void xsetActivityDescription(org.apache.xmlbeans.XmlString activityDescription)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACTIVITYDESCRIPTION$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACTIVITYDESCRIPTION$14);
            }
            target.set(activityDescription);
        }
    }
    
    /**
     * Unsets the "ActivityDescription" element
     */
    public void unsetActivityDescription()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTIVITYDESCRIPTION$14, 0);
        }
    }
    
    /**
     * Gets the "BusinessStartDate" element
     */
    public java.util.Calendar getBusinessStartDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUSINESSSTARTDATE$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "BusinessStartDate" element
     */
    public org.apache.xmlbeans.XmlDate xgetBusinessStartDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDate target = null;
            target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(BUSINESSSTARTDATE$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "BusinessStartDate" element
     */
    public boolean isSetBusinessStartDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BUSINESSSTARTDATE$16) != 0;
        }
    }
    
    /**
     * Sets the "BusinessStartDate" element
     */
    public void setBusinessStartDate(java.util.Calendar businessStartDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUSINESSSTARTDATE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BUSINESSSTARTDATE$16);
            }
            target.setCalendarValue(businessStartDate);
        }
    }
    
    /**
     * Sets (as xml) the "BusinessStartDate" element
     */
    public void xsetBusinessStartDate(org.apache.xmlbeans.XmlDate businessStartDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDate target = null;
            target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(BUSINESSSTARTDATE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDate)get_store().add_element_user(BUSINESSSTARTDATE$16);
            }
            target.set(businessStartDate);
        }
    }
    
    /**
     * Unsets the "BusinessStartDate" element
     */
    public void unsetBusinessStartDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BUSINESSSTARTDATE$16, 0);
        }
    }
    
    /**
     * Gets the "SizeInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.SizeInfo getSizeInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.SizeInfo target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.SizeInfo)get_store().find_element_user(SIZEINFO$18, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SizeInfo" element
     */
    public boolean isSetSizeInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SIZEINFO$18) != 0;
        }
    }
    
    /**
     * Sets the "SizeInfo" element
     */
    public void setSizeInfo(com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.SizeInfo sizeInfo)
    {
        generatedSetterHelperImpl(sizeInfo, SIZEINFO$18, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "SizeInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.SizeInfo addNewSizeInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.SizeInfo target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.SizeInfo)get_store().add_element_user(SIZEINFO$18);
            return target;
        }
    }
    
    /**
     * Unsets the "SizeInfo" element
     */
    public void unsetSizeInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SIZEINFO$18, 0);
        }
    }
    
    /**
     * Gets the "hasSisterCompanies" element
     */
    public boolean getHasSisterCompanies()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HASSISTERCOMPANIES$20, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "hasSisterCompanies" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetHasSisterCompanies()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(HASSISTERCOMPANIES$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "hasSisterCompanies" element
     */
    public boolean isSetHasSisterCompanies()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HASSISTERCOMPANIES$20) != 0;
        }
    }
    
    /**
     * Sets the "hasSisterCompanies" element
     */
    public void setHasSisterCompanies(boolean hasSisterCompanies)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HASSISTERCOMPANIES$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HASSISTERCOMPANIES$20);
            }
            target.setBooleanValue(hasSisterCompanies);
        }
    }
    
    /**
     * Sets (as xml) the "hasSisterCompanies" element
     */
    public void xsetHasSisterCompanies(org.apache.xmlbeans.XmlBoolean hasSisterCompanies)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(HASSISTERCOMPANIES$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(HASSISTERCOMPANIES$20);
            }
            target.set(hasSisterCompanies);
        }
    }
    
    /**
     * Unsets the "hasSisterCompanies" element
     */
    public void unsetHasSisterCompanies()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HASSISTERCOMPANIES$20, 0);
        }
    }
    
    /**
     * Gets the "Relationship" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType getRelationship()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType)get_store().find_element_user(RELATIONSHIP$22, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Relationship" element
     */
    public boolean isSetRelationship()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RELATIONSHIP$22) != 0;
        }
    }
    
    /**
     * Sets the "Relationship" element
     */
    public void setRelationship(com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType relationship)
    {
        generatedSetterHelperImpl(relationship, RELATIONSHIP$22, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Relationship" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType addNewRelationship()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType)get_store().add_element_user(RELATIONSHIP$22);
            return target;
        }
    }
    
    /**
     * Unsets the "Relationship" element
     */
    public void unsetRelationship()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RELATIONSHIP$22, 0);
        }
    }
    /**
     * An XML EmployeeInfo(@).
     *
     * This is a complex type.
     */
    public static class EmployeeInfoImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.EmployeeInfo
    {
        private static final long serialVersionUID = 1L;
        
        public EmployeeInfoImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName NUMBEROFWOMENINMANAGERIALPOSITIONS$0 = 
            new javax.xml.namespace.QName("", "NumberOfWomenInManagerialPositions");
        private static final javax.xml.namespace.QName NUMBEROFEMPLOYEES$2 = 
            new javax.xml.namespace.QName("", "NumberOfEmployees");
        
        
        /**
         * Gets the "NumberOfWomenInManagerialPositions" element
         */
        public int getNumberOfWomenInManagerialPositions()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMBEROFWOMENINMANAGERIALPOSITIONS$0, 0);
                if (target == null)
                {
                    return 0;
                }
                return target.getIntValue();
            }
        }
        
        /**
         * Gets (as xml) the "NumberOfWomenInManagerialPositions" element
         */
        public org.apache.xmlbeans.XmlInt xgetNumberOfWomenInManagerialPositions()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlInt target = null;
                target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(NUMBEROFWOMENINMANAGERIALPOSITIONS$0, 0);
                return target;
            }
        }
        
        /**
         * True if has "NumberOfWomenInManagerialPositions" element
         */
        public boolean isSetNumberOfWomenInManagerialPositions()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(NUMBEROFWOMENINMANAGERIALPOSITIONS$0) != 0;
            }
        }
        
        /**
         * Sets the "NumberOfWomenInManagerialPositions" element
         */
        public void setNumberOfWomenInManagerialPositions(int numberOfWomenInManagerialPositions)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMBEROFWOMENINMANAGERIALPOSITIONS$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NUMBEROFWOMENINMANAGERIALPOSITIONS$0);
                }
                target.setIntValue(numberOfWomenInManagerialPositions);
            }
        }
        
        /**
         * Sets (as xml) the "NumberOfWomenInManagerialPositions" element
         */
        public void xsetNumberOfWomenInManagerialPositions(org.apache.xmlbeans.XmlInt numberOfWomenInManagerialPositions)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlInt target = null;
                target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(NUMBEROFWOMENINMANAGERIALPOSITIONS$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlInt)get_store().add_element_user(NUMBEROFWOMENINMANAGERIALPOSITIONS$0);
                }
                target.set(numberOfWomenInManagerialPositions);
            }
        }
        
        /**
         * Unsets the "NumberOfWomenInManagerialPositions" element
         */
        public void unsetNumberOfWomenInManagerialPositions()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(NUMBEROFWOMENINMANAGERIALPOSITIONS$0, 0);
            }
        }
        
        /**
         * Gets the "NumberOfEmployees" element
         */
        public int getNumberOfEmployees()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMBEROFEMPLOYEES$2, 0);
                if (target == null)
                {
                    return 0;
                }
                return target.getIntValue();
            }
        }
        
        /**
         * Gets (as xml) the "NumberOfEmployees" element
         */
        public org.apache.xmlbeans.XmlInt xgetNumberOfEmployees()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlInt target = null;
                target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(NUMBEROFEMPLOYEES$2, 0);
                return target;
            }
        }
        
        /**
         * True if has "NumberOfEmployees" element
         */
        public boolean isSetNumberOfEmployees()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(NUMBEROFEMPLOYEES$2) != 0;
            }
        }
        
        /**
         * Sets the "NumberOfEmployees" element
         */
        public void setNumberOfEmployees(int numberOfEmployees)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMBEROFEMPLOYEES$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NUMBEROFEMPLOYEES$2);
                }
                target.setIntValue(numberOfEmployees);
            }
        }
        
        /**
         * Sets (as xml) the "NumberOfEmployees" element
         */
        public void xsetNumberOfEmployees(org.apache.xmlbeans.XmlInt numberOfEmployees)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlInt target = null;
                target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(NUMBEROFEMPLOYEES$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlInt)get_store().add_element_user(NUMBEROFEMPLOYEES$2);
                }
                target.set(numberOfEmployees);
            }
        }
        
        /**
         * Unsets the "NumberOfEmployees" element
         */
        public void unsetNumberOfEmployees()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(NUMBEROFEMPLOYEES$2, 0);
            }
        }
    }
    /**
     * An XML ShareHoldersInfo(@).
     *
     * This is a complex type.
     */
    public static class ShareHoldersInfoImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo
    {
        private static final long serialVersionUID = 1L;
        
        public ShareHoldersInfoImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName SHAREOFWOMENINEQUITY$0 = 
            new javax.xml.namespace.QName("", "ShareOfWomenInEquity");
        private static final javax.xml.namespace.QName SHAREHOLDER$2 = 
            new javax.xml.namespace.QName("", "ShareHolder");
        
        
        /**
         * Gets the "ShareOfWomenInEquity" element
         */
        public int getShareOfWomenInEquity()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHAREOFWOMENINEQUITY$0, 0);
                if (target == null)
                {
                    return 0;
                }
                return target.getIntValue();
            }
        }
        
        /**
         * Gets (as xml) the "ShareOfWomenInEquity" element
         */
        public org.apache.xmlbeans.XmlInt xgetShareOfWomenInEquity()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlInt target = null;
                target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(SHAREOFWOMENINEQUITY$0, 0);
                return target;
            }
        }
        
        /**
         * True if has "ShareOfWomenInEquity" element
         */
        public boolean isSetShareOfWomenInEquity()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SHAREOFWOMENINEQUITY$0) != 0;
            }
        }
        
        /**
         * Sets the "ShareOfWomenInEquity" element
         */
        public void setShareOfWomenInEquity(int shareOfWomenInEquity)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHAREOFWOMENINEQUITY$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SHAREOFWOMENINEQUITY$0);
                }
                target.setIntValue(shareOfWomenInEquity);
            }
        }
        
        /**
         * Sets (as xml) the "ShareOfWomenInEquity" element
         */
        public void xsetShareOfWomenInEquity(org.apache.xmlbeans.XmlInt shareOfWomenInEquity)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlInt target = null;
                target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(SHAREOFWOMENINEQUITY$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlInt)get_store().add_element_user(SHAREOFWOMENINEQUITY$0);
                }
                target.set(shareOfWomenInEquity);
            }
        }
        
        /**
         * Unsets the "ShareOfWomenInEquity" element
         */
        public void unsetShareOfWomenInEquity()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SHAREOFWOMENINEQUITY$0, 0);
            }
        }
        
        /**
         * Gets array of all "ShareHolder" elements
         */
        public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder[] getShareHolderArray()
        {
            synchronized (monitor())
            {
                check_orphaned();
                java.util.List targetList = new java.util.ArrayList();
                get_store().find_all_element_users(SHAREHOLDER$2, targetList);
                com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder[] result = new com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder[targetList.size()];
                targetList.toArray(result);
                return result;
            }
        }
        
        /**
         * Gets ith "ShareHolder" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder getShareHolderArray(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder)get_store().find_element_user(SHAREHOLDER$2, i);
                if (target == null)
                {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        /**
         * Returns number of "ShareHolder" element
         */
        public int sizeOfShareHolderArray()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SHAREHOLDER$2);
            }
        }
        
        /**
         * Sets array of all "ShareHolder" element  WARNING: This method is not atomicaly synchronized.
         */
        public void setShareHolderArray(com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder[] shareHolderArray)
        {
            check_orphaned();
            arraySetterHelper(shareHolderArray, SHAREHOLDER$2);
        }
        
        /**
         * Sets ith "ShareHolder" element
         */
        public void setShareHolderArray(int i, com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder shareHolder)
        {
            generatedSetterHelperImpl(shareHolder, SHAREHOLDER$2, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
        }
        
        /**
         * Inserts and returns a new empty value (as xml) as the ith "ShareHolder" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder insertNewShareHolder(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder)get_store().insert_element_user(SHAREHOLDER$2, i);
                return target;
            }
        }
        
        /**
         * Appends and returns a new empty value (as xml) as the last "ShareHolder" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder addNewShareHolder()
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder)get_store().add_element_user(SHAREHOLDER$2);
                return target;
            }
        }
        
        /**
         * Removes the ith "ShareHolder" element
         */
        public void removeShareHolder(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SHAREHOLDER$2, i);
            }
        }
        /**
         * An XML ShareHolder(@).
         *
         * This is a complex type.
         */
        public static class ShareHolderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder
        {
            private static final long serialVersionUID = 1L;
            
            public ShareHolderImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName PERSONINFO$0 = 
                new javax.xml.namespace.QName("", "PersonInfo");
            private static final javax.xml.namespace.QName PERSONID$2 = 
                new javax.xml.namespace.QName("", "PersonID");
            
            
            /**
             * Gets the "PersonInfo" element
             */
            public com.cibeg.www.esb.financial.objects.v6_0.party.PersonDataType getPersonInfo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    com.cibeg.www.esb.financial.objects.v6_0.party.PersonDataType target = null;
                    target = (com.cibeg.www.esb.financial.objects.v6_0.party.PersonDataType)get_store().find_element_user(PERSONINFO$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "PersonInfo" element
             */
            public boolean isSetPersonInfo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(PERSONINFO$0) != 0;
                }
            }
            
            /**
             * Sets the "PersonInfo" element
             */
            public void setPersonInfo(com.cibeg.www.esb.financial.objects.v6_0.party.PersonDataType personInfo)
            {
                generatedSetterHelperImpl(personInfo, PERSONINFO$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
            }
            
            /**
             * Appends and returns a new empty "PersonInfo" element
             */
            public com.cibeg.www.esb.financial.objects.v6_0.party.PersonDataType addNewPersonInfo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    com.cibeg.www.esb.financial.objects.v6_0.party.PersonDataType target = null;
                    target = (com.cibeg.www.esb.financial.objects.v6_0.party.PersonDataType)get_store().add_element_user(PERSONINFO$0);
                    return target;
                }
            }
            
            /**
             * Unsets the "PersonInfo" element
             */
            public void unsetPersonInfo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(PERSONINFO$0, 0);
                }
            }
            
            /**
             * Gets the "PersonID" element
             */
            public com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType getPersonID()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType target = null;
                    target = (com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType)get_store().find_element_user(PERSONID$2, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "PersonID" element
             */
            public boolean isSetPersonID()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(PERSONID$2) != 0;
                }
            }
            
            /**
             * Sets the "PersonID" element
             */
            public void setPersonID(com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType personID)
            {
                generatedSetterHelperImpl(personID, PERSONID$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
            }
            
            /**
             * Appends and returns a new empty "PersonID" element
             */
            public com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType addNewPersonID()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType target = null;
                    target = (com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType)get_store().add_element_user(PERSONID$2);
                    return target;
                }
            }
            
            /**
             * Unsets the "PersonID" element
             */
            public void unsetPersonID()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(PERSONID$2, 0);
                }
            }
        }
    }
    /**
     * An XML SizeInfo(@).
     *
     * This is a complex type.
     */
    public static class SizeInfoImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.SizeInfo
    {
        private static final long serialVersionUID = 1L;
        
        public SizeInfoImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName TOTALASSETSVALUE$0 = 
            new javax.xml.namespace.QName("", "TotalAssetsValue");
        private static final javax.xml.namespace.QName SALESVOLUMEAMOUNT$2 = 
            new javax.xml.namespace.QName("", "SalesVolumeAmount");
        private static final javax.xml.namespace.QName LASTEVALUATIONDATE$4 = 
            new javax.xml.namespace.QName("", "LastEvaluationDate");
        
        
        /**
         * Gets the "TotalAssetsValue" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getTotalAssetsValue()
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(TOTALASSETSVALUE$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "TotalAssetsValue" element
         */
        public boolean isSetTotalAssetsValue()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(TOTALASSETSVALUE$0) != 0;
            }
        }
        
        /**
         * Sets the "TotalAssetsValue" element
         */
        public void setTotalAssetsValue(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType totalAssetsValue)
        {
            generatedSetterHelperImpl(totalAssetsValue, TOTALASSETSVALUE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
        }
        
        /**
         * Appends and returns a new empty "TotalAssetsValue" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewTotalAssetsValue()
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(TOTALASSETSVALUE$0);
                return target;
            }
        }
        
        /**
         * Unsets the "TotalAssetsValue" element
         */
        public void unsetTotalAssetsValue()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(TOTALASSETSVALUE$0, 0);
            }
        }
        
        /**
         * Gets the "SalesVolumeAmount" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getSalesVolumeAmount()
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(SALESVOLUMEAMOUNT$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "SalesVolumeAmount" element
         */
        public boolean isSetSalesVolumeAmount()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SALESVOLUMEAMOUNT$2) != 0;
            }
        }
        
        /**
         * Sets the "SalesVolumeAmount" element
         */
        public void setSalesVolumeAmount(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType salesVolumeAmount)
        {
            generatedSetterHelperImpl(salesVolumeAmount, SALESVOLUMEAMOUNT$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
        }
        
        /**
         * Appends and returns a new empty "SalesVolumeAmount" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewSalesVolumeAmount()
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(SALESVOLUMEAMOUNT$2);
                return target;
            }
        }
        
        /**
         * Unsets the "SalesVolumeAmount" element
         */
        public void unsetSalesVolumeAmount()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SALESVOLUMEAMOUNT$2, 0);
            }
        }
        
        /**
         * Gets the "LastEvaluationDate" element
         */
        public java.util.Calendar getLastEvaluationDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTEVALUATIONDATE$4, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getCalendarValue();
            }
        }
        
        /**
         * Gets (as xml) the "LastEvaluationDate" element
         */
        public org.apache.xmlbeans.XmlDate xgetLastEvaluationDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDate target = null;
                target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(LASTEVALUATIONDATE$4, 0);
                return target;
            }
        }
        
        /**
         * True if has "LastEvaluationDate" element
         */
        public boolean isSetLastEvaluationDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(LASTEVALUATIONDATE$4) != 0;
            }
        }
        
        /**
         * Sets the "LastEvaluationDate" element
         */
        public void setLastEvaluationDate(java.util.Calendar lastEvaluationDate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTEVALUATIONDATE$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LASTEVALUATIONDATE$4);
                }
                target.setCalendarValue(lastEvaluationDate);
            }
        }
        
        /**
         * Sets (as xml) the "LastEvaluationDate" element
         */
        public void xsetLastEvaluationDate(org.apache.xmlbeans.XmlDate lastEvaluationDate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDate target = null;
                target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(LASTEVALUATIONDATE$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlDate)get_store().add_element_user(LASTEVALUATIONDATE$4);
                }
                target.set(lastEvaluationDate);
            }
        }
        
        /**
         * Unsets the "LastEvaluationDate" element
         */
        public void unsetLastEvaluationDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(LASTEVALUATIONDATE$4, 0);
            }
        }
    }
}
