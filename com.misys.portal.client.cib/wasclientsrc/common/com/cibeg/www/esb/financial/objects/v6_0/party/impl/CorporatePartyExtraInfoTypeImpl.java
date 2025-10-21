/*
 * XML Type:  CorporatePartyExtraInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyExtraInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML CorporatePartyExtraInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class CorporatePartyExtraInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyExtraInfoType
{
    private static final long serialVersionUID = 1L;
    
    public CorporatePartyExtraInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LEGALSTATUS$0 = 
        new javax.xml.namespace.QName("", "LegalStatus");
    private static final javax.xml.namespace.QName COMREG$2 = 
        new javax.xml.namespace.QName("", "ComReg");
    private static final javax.xml.namespace.QName COMMERCIALREGEXPIRYDATE$4 = 
        new javax.xml.namespace.QName("", "CommercialRegExpiryDate");
    private static final javax.xml.namespace.QName COMREGISSUEDATE$6 = 
        new javax.xml.namespace.QName("", "ComRegIssueDate");
    private static final javax.xml.namespace.QName COMPANYTYPE$8 = 
        new javax.xml.namespace.QName("", "CompanyType");
    private static final javax.xml.namespace.QName COMPANYCREATIONDATE$10 = 
        new javax.xml.namespace.QName("", "CompanyCreationDate");
    private static final javax.xml.namespace.QName GOVERNINGLAW$12 = 
        new javax.xml.namespace.QName("", "GoverningLaw");
    private static final javax.xml.namespace.QName INSTITUTNATION$14 = 
        new javax.xml.namespace.QName("", "InstitutNation");
    private static final javax.xml.namespace.QName GOVERNATECODE$16 = 
        new javax.xml.namespace.QName("", "GovernateCode");
    private static final javax.xml.namespace.QName CBESECCODE$18 = 
        new javax.xml.namespace.QName("", "CBESecCode");
    private static final javax.xml.namespace.QName WOMENCONTRIBUTION$20 = 
        new javax.xml.namespace.QName("", "WomenContribution");
    private static final javax.xml.namespace.QName COUNTRYOPERATORS$22 = 
        new javax.xml.namespace.QName("", "CountryOperators");
    private static final javax.xml.namespace.QName SALESVOLUME$24 = 
        new javax.xml.namespace.QName("", "SalesVolume");
    private static final javax.xml.namespace.QName REGISTEROFFICE$26 = 
        new javax.xml.namespace.QName("", "RegisterOffice");
    private static final javax.xml.namespace.QName COMPLEXOWNERSHIP$28 = 
        new javax.xml.namespace.QName("", "ComplexOwnership");
    private static final javax.xml.namespace.QName FOURTHACTIVITY$30 = 
        new javax.xml.namespace.QName("", "FourthActivity");
    private static final javax.xml.namespace.QName LASTEXTRACTIONCRDATE$32 = 
        new javax.xml.namespace.QName("", "LastExtractionCRDate");
    private static final javax.xml.namespace.QName ACTIVITYPERMIT$34 = 
        new javax.xml.namespace.QName("", "ActivityPermit");
    private static final javax.xml.namespace.QName EMPLOYEENUM$36 = 
        new javax.xml.namespace.QName("", "EmployeeNum");
    private static final javax.xml.namespace.QName COMMENTS9$38 = 
        new javax.xml.namespace.QName("", "Comments9");
    private static final javax.xml.namespace.QName CORPORATEFINANCIALS$40 = 
        new javax.xml.namespace.QName("", "CorporateFinancials");
    
    
    /**
     * Gets the "LegalStatus" element
     */
    public java.lang.String getLegalStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALSTATUS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalStatus" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetLegalStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(LEGALSTATUS$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "LegalStatus" element
     */
    public boolean isSetLegalStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALSTATUS$0) != 0;
        }
    }
    
    /**
     * Sets the "LegalStatus" element
     */
    public void setLegalStatus(java.lang.String legalStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALSTATUS$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALSTATUS$0);
            }
            target.setStringValue(legalStatus);
        }
    }
    
    /**
     * Sets (as xml) the "LegalStatus" element
     */
    public void xsetLegalStatus(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type legalStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(LEGALSTATUS$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(LEGALSTATUS$0);
            }
            target.set(legalStatus);
        }
    }
    
    /**
     * Unsets the "LegalStatus" element
     */
    public void unsetLegalStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALSTATUS$0, 0);
        }
    }
    
    /**
     * Gets the "ComReg" element
     */
    public java.lang.String getComReg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMREG$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ComReg" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC19Type xgetComReg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC19Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC19Type)get_store().find_element_user(COMREG$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "ComReg" element
     */
    public boolean isSetComReg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMREG$2) != 0;
        }
    }
    
    /**
     * Sets the "ComReg" element
     */
    public void setComReg(java.lang.String comReg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMREG$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMREG$2);
            }
            target.setStringValue(comReg);
        }
    }
    
    /**
     * Sets (as xml) the "ComReg" element
     */
    public void xsetComReg(com.cibeg.www.esb.common.v6_0.simpletypes.NC19Type comReg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC19Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC19Type)get_store().find_element_user(COMREG$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC19Type)get_store().add_element_user(COMREG$2);
            }
            target.set(comReg);
        }
    }
    
    /**
     * Unsets the "ComReg" element
     */
    public void unsetComReg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMREG$2, 0);
        }
    }
    
    /**
     * Gets the "CommercialRegExpiryDate" element
     */
    public java.util.Calendar getCommercialRegExpiryDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMERCIALREGEXPIRYDATE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "CommercialRegExpiryDate" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetCommercialRegExpiryDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(COMMERCIALREGEXPIRYDATE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "CommercialRegExpiryDate" element
     */
    public boolean isSetCommercialRegExpiryDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMERCIALREGEXPIRYDATE$4) != 0;
        }
    }
    
    /**
     * Sets the "CommercialRegExpiryDate" element
     */
    public void setCommercialRegExpiryDate(java.util.Calendar commercialRegExpiryDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMERCIALREGEXPIRYDATE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMERCIALREGEXPIRYDATE$4);
            }
            target.setCalendarValue(commercialRegExpiryDate);
        }
    }
    
    /**
     * Sets (as xml) the "CommercialRegExpiryDate" element
     */
    public void xsetCommercialRegExpiryDate(com.cibeg.www.esb.common.v6_0.simpletypes.DateType commercialRegExpiryDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(COMMERCIALREGEXPIRYDATE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(COMMERCIALREGEXPIRYDATE$4);
            }
            target.set(commercialRegExpiryDate);
        }
    }
    
    /**
     * Unsets the "CommercialRegExpiryDate" element
     */
    public void unsetCommercialRegExpiryDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMERCIALREGEXPIRYDATE$4, 0);
        }
    }
    
    /**
     * Gets the "ComRegIssueDate" element
     */
    public java.util.Calendar getComRegIssueDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMREGISSUEDATE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ComRegIssueDate" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetComRegIssueDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(COMREGISSUEDATE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ComRegIssueDate" element
     */
    public boolean isSetComRegIssueDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMREGISSUEDATE$6) != 0;
        }
    }
    
    /**
     * Sets the "ComRegIssueDate" element
     */
    public void setComRegIssueDate(java.util.Calendar comRegIssueDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMREGISSUEDATE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMREGISSUEDATE$6);
            }
            target.setCalendarValue(comRegIssueDate);
        }
    }
    
    /**
     * Sets (as xml) the "ComRegIssueDate" element
     */
    public void xsetComRegIssueDate(com.cibeg.www.esb.common.v6_0.simpletypes.DateType comRegIssueDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(COMREGISSUEDATE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(COMREGISSUEDATE$6);
            }
            target.set(comRegIssueDate);
        }
    }
    
    /**
     * Unsets the "ComRegIssueDate" element
     */
    public void unsetComRegIssueDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMREGISSUEDATE$6, 0);
        }
    }
    
    /**
     * Gets the "CompanyType" element
     */
    public java.lang.String getCompanyType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPANYTYPE$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CompanyType" element
     */
    public org.apache.xmlbeans.XmlString xgetCompanyType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMPANYTYPE$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "CompanyType" element
     */
    public boolean isSetCompanyType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMPANYTYPE$8) != 0;
        }
    }
    
    /**
     * Sets the "CompanyType" element
     */
    public void setCompanyType(java.lang.String companyType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPANYTYPE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMPANYTYPE$8);
            }
            target.setStringValue(companyType);
        }
    }
    
    /**
     * Sets (as xml) the "CompanyType" element
     */
    public void xsetCompanyType(org.apache.xmlbeans.XmlString companyType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMPANYTYPE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COMPANYTYPE$8);
            }
            target.set(companyType);
        }
    }
    
    /**
     * Unsets the "CompanyType" element
     */
    public void unsetCompanyType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMPANYTYPE$8, 0);
        }
    }
    
    /**
     * Gets the "CompanyCreationDate" element
     */
    public java.util.Calendar getCompanyCreationDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPANYCREATIONDATE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "CompanyCreationDate" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetCompanyCreationDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(COMPANYCREATIONDATE$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "CompanyCreationDate" element
     */
    public boolean isSetCompanyCreationDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMPANYCREATIONDATE$10) != 0;
        }
    }
    
    /**
     * Sets the "CompanyCreationDate" element
     */
    public void setCompanyCreationDate(java.util.Calendar companyCreationDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPANYCREATIONDATE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMPANYCREATIONDATE$10);
            }
            target.setCalendarValue(companyCreationDate);
        }
    }
    
    /**
     * Sets (as xml) the "CompanyCreationDate" element
     */
    public void xsetCompanyCreationDate(com.cibeg.www.esb.common.v6_0.simpletypes.DateType companyCreationDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(COMPANYCREATIONDATE$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(COMPANYCREATIONDATE$10);
            }
            target.set(companyCreationDate);
        }
    }
    
    /**
     * Unsets the "CompanyCreationDate" element
     */
    public void unsetCompanyCreationDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMPANYCREATIONDATE$10, 0);
        }
    }
    
    /**
     * Gets the "GoverningLaw" element
     */
    public java.lang.String getGoverningLaw()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GOVERNINGLAW$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "GoverningLaw" element
     */
    public org.apache.xmlbeans.XmlString xgetGoverningLaw()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GOVERNINGLAW$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "GoverningLaw" element
     */
    public boolean isSetGoverningLaw()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GOVERNINGLAW$12) != 0;
        }
    }
    
    /**
     * Sets the "GoverningLaw" element
     */
    public void setGoverningLaw(java.lang.String governingLaw)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GOVERNINGLAW$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GOVERNINGLAW$12);
            }
            target.setStringValue(governingLaw);
        }
    }
    
    /**
     * Sets (as xml) the "GoverningLaw" element
     */
    public void xsetGoverningLaw(org.apache.xmlbeans.XmlString governingLaw)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GOVERNINGLAW$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(GOVERNINGLAW$12);
            }
            target.set(governingLaw);
        }
    }
    
    /**
     * Unsets the "GoverningLaw" element
     */
    public void unsetGoverningLaw()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GOVERNINGLAW$12, 0);
        }
    }
    
    /**
     * Gets the "InstitutNation" element
     */
    public java.lang.String getInstitutNation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTITUTNATION$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InstitutNation" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type xgetInstitutNation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(INSTITUTNATION$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "InstitutNation" element
     */
    public boolean isSetInstitutNation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSTITUTNATION$14) != 0;
        }
    }
    
    /**
     * Sets the "InstitutNation" element
     */
    public void setInstitutNation(java.lang.String institutNation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTITUTNATION$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTITUTNATION$14);
            }
            target.setStringValue(institutNation);
        }
    }
    
    /**
     * Sets (as xml) the "InstitutNation" element
     */
    public void xsetInstitutNation(com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type institutNation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(INSTITUTNATION$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().add_element_user(INSTITUTNATION$14);
            }
            target.set(institutNation);
        }
    }
    
    /**
     * Unsets the "InstitutNation" element
     */
    public void unsetInstitutNation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSTITUTNATION$14, 0);
        }
    }
    
    /**
     * Gets the "GovernateCode" element
     */
    public java.lang.String getGovernateCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GOVERNATECODE$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "GovernateCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type xgetGovernateCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(GOVERNATECODE$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "GovernateCode" element
     */
    public boolean isSetGovernateCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GOVERNATECODE$16) != 0;
        }
    }
    
    /**
     * Sets the "GovernateCode" element
     */
    public void setGovernateCode(java.lang.String governateCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GOVERNATECODE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GOVERNATECODE$16);
            }
            target.setStringValue(governateCode);
        }
    }
    
    /**
     * Sets (as xml) the "GovernateCode" element
     */
    public void xsetGovernateCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type governateCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(GOVERNATECODE$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().add_element_user(GOVERNATECODE$16);
            }
            target.set(governateCode);
        }
    }
    
    /**
     * Unsets the "GovernateCode" element
     */
    public void unsetGovernateCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GOVERNATECODE$16, 0);
        }
    }
    
    /**
     * Gets the "CBESecCode" element
     */
    public java.lang.String getCBESecCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CBESECCODE$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CBESecCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type xgetCBESecCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(CBESECCODE$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "CBESecCode" element
     */
    public boolean isSetCBESecCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CBESECCODE$18) != 0;
        }
    }
    
    /**
     * Sets the "CBESecCode" element
     */
    public void setCBESecCode(java.lang.String cbeSecCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CBESECCODE$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CBESECCODE$18);
            }
            target.setStringValue(cbeSecCode);
        }
    }
    
    /**
     * Sets (as xml) the "CBESecCode" element
     */
    public void xsetCBESecCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type cbeSecCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(CBESECCODE$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().add_element_user(CBESECCODE$18);
            }
            target.set(cbeSecCode);
        }
    }
    
    /**
     * Unsets the "CBESecCode" element
     */
    public void unsetCBESecCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CBESECCODE$18, 0);
        }
    }
    
    /**
     * Gets the "WomenContribution" element
     */
    public java.lang.String getWomenContribution()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WOMENCONTRIBUTION$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "WomenContribution" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type xgetWomenContribution()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(WOMENCONTRIBUTION$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "WomenContribution" element
     */
    public boolean isSetWomenContribution()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(WOMENCONTRIBUTION$20) != 0;
        }
    }
    
    /**
     * Sets the "WomenContribution" element
     */
    public void setWomenContribution(java.lang.String womenContribution)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WOMENCONTRIBUTION$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(WOMENCONTRIBUTION$20);
            }
            target.setStringValue(womenContribution);
        }
    }
    
    /**
     * Sets (as xml) the "WomenContribution" element
     */
    public void xsetWomenContribution(com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type womenContribution)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(WOMENCONTRIBUTION$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().add_element_user(WOMENCONTRIBUTION$20);
            }
            target.set(womenContribution);
        }
    }
    
    /**
     * Unsets the "WomenContribution" element
     */
    public void unsetWomenContribution()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(WOMENCONTRIBUTION$20, 0);
        }
    }
    
    /**
     * Gets array of all "CountryOperators" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.OperatingCountry[] getCountryOperatorsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(COUNTRYOPERATORS$22, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.party.OperatingCountry[] result = new com.cibeg.www.esb.financial.objects.v6_0.party.OperatingCountry[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CountryOperators" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.OperatingCountry getCountryOperatorsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.OperatingCountry target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.OperatingCountry)get_store().find_element_user(COUNTRYOPERATORS$22, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CountryOperators" element
     */
    public int sizeOfCountryOperatorsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COUNTRYOPERATORS$22);
        }
    }
    
    /**
     * Sets array of all "CountryOperators" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setCountryOperatorsArray(com.cibeg.www.esb.financial.objects.v6_0.party.OperatingCountry[] countryOperatorsArray)
    {
        check_orphaned();
        arraySetterHelper(countryOperatorsArray, COUNTRYOPERATORS$22);
    }
    
    /**
     * Sets ith "CountryOperators" element
     */
    public void setCountryOperatorsArray(int i, com.cibeg.www.esb.financial.objects.v6_0.party.OperatingCountry countryOperators)
    {
        generatedSetterHelperImpl(countryOperators, COUNTRYOPERATORS$22, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CountryOperators" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.OperatingCountry insertNewCountryOperators(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.OperatingCountry target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.OperatingCountry)get_store().insert_element_user(COUNTRYOPERATORS$22, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CountryOperators" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.OperatingCountry addNewCountryOperators()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.OperatingCountry target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.OperatingCountry)get_store().add_element_user(COUNTRYOPERATORS$22);
            return target;
        }
    }
    
    /**
     * Removes the ith "CountryOperators" element
     */
    public void removeCountryOperators(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COUNTRYOPERATORS$22, i);
        }
    }
    
    /**
     * Gets the "SalesVolume" element
     */
    public java.lang.String getSalesVolume()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SALESVOLUME$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SalesVolume" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type xgetSalesVolume()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(SALESVOLUME$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "SalesVolume" element
     */
    public boolean isSetSalesVolume()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SALESVOLUME$24) != 0;
        }
    }
    
    /**
     * Sets the "SalesVolume" element
     */
    public void setSalesVolume(java.lang.String salesVolume)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SALESVOLUME$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SALESVOLUME$24);
            }
            target.setStringValue(salesVolume);
        }
    }
    
    /**
     * Sets (as xml) the "SalesVolume" element
     */
    public void xsetSalesVolume(com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type salesVolume)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(SALESVOLUME$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().add_element_user(SALESVOLUME$24);
            }
            target.set(salesVolume);
        }
    }
    
    /**
     * Unsets the "SalesVolume" element
     */
    public void unsetSalesVolume()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SALESVOLUME$24, 0);
        }
    }
    
    /**
     * Gets the "RegisterOffice" element
     */
    public java.lang.String getRegisterOffice()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTEROFFICE$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RegisterOffice" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC19Type xgetRegisterOffice()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC19Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC19Type)get_store().find_element_user(REGISTEROFFICE$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "RegisterOffice" element
     */
    public boolean isSetRegisterOffice()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REGISTEROFFICE$26) != 0;
        }
    }
    
    /**
     * Sets the "RegisterOffice" element
     */
    public void setRegisterOffice(java.lang.String registerOffice)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTEROFFICE$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REGISTEROFFICE$26);
            }
            target.setStringValue(registerOffice);
        }
    }
    
    /**
     * Sets (as xml) the "RegisterOffice" element
     */
    public void xsetRegisterOffice(com.cibeg.www.esb.common.v6_0.simpletypes.NC19Type registerOffice)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC19Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC19Type)get_store().find_element_user(REGISTEROFFICE$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC19Type)get_store().add_element_user(REGISTEROFFICE$26);
            }
            target.set(registerOffice);
        }
    }
    
    /**
     * Unsets the "RegisterOffice" element
     */
    public void unsetRegisterOffice()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REGISTEROFFICE$26, 0);
        }
    }
    
    /**
     * Gets the "ComplexOwnership" element
     */
    public java.lang.String getComplexOwnership()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPLEXOWNERSHIP$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ComplexOwnership" element
     */
    public org.apache.xmlbeans.XmlString xgetComplexOwnership()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMPLEXOWNERSHIP$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "ComplexOwnership" element
     */
    public boolean isSetComplexOwnership()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMPLEXOWNERSHIP$28) != 0;
        }
    }
    
    /**
     * Sets the "ComplexOwnership" element
     */
    public void setComplexOwnership(java.lang.String complexOwnership)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPLEXOWNERSHIP$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMPLEXOWNERSHIP$28);
            }
            target.setStringValue(complexOwnership);
        }
    }
    
    /**
     * Sets (as xml) the "ComplexOwnership" element
     */
    public void xsetComplexOwnership(org.apache.xmlbeans.XmlString complexOwnership)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMPLEXOWNERSHIP$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COMPLEXOWNERSHIP$28);
            }
            target.set(complexOwnership);
        }
    }
    
    /**
     * Unsets the "ComplexOwnership" element
     */
    public void unsetComplexOwnership()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMPLEXOWNERSHIP$28, 0);
        }
    }
    
    /**
     * Gets the "FourthActivity" element
     */
    public java.lang.String getFourthActivity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FOURTHACTIVITY$30, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FourthActivity" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type xgetFourthActivity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(FOURTHACTIVITY$30, 0);
            return target;
        }
    }
    
    /**
     * True if has "FourthActivity" element
     */
    public boolean isSetFourthActivity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FOURTHACTIVITY$30) != 0;
        }
    }
    
    /**
     * Sets the "FourthActivity" element
     */
    public void setFourthActivity(java.lang.String fourthActivity)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FOURTHACTIVITY$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FOURTHACTIVITY$30);
            }
            target.setStringValue(fourthActivity);
        }
    }
    
    /**
     * Sets (as xml) the "FourthActivity" element
     */
    public void xsetFourthActivity(com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type fourthActivity)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(FOURTHACTIVITY$30, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().add_element_user(FOURTHACTIVITY$30);
            }
            target.set(fourthActivity);
        }
    }
    
    /**
     * Unsets the "FourthActivity" element
     */
    public void unsetFourthActivity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FOURTHACTIVITY$30, 0);
        }
    }
    
    /**
     * Gets the "LastExtractionCRDate" element
     */
    public java.util.Calendar getLastExtractionCRDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTEXTRACTIONCRDATE$32, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "LastExtractionCRDate" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetLastExtractionCRDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(LASTEXTRACTIONCRDATE$32, 0);
            return target;
        }
    }
    
    /**
     * True if has "LastExtractionCRDate" element
     */
    public boolean isSetLastExtractionCRDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LASTEXTRACTIONCRDATE$32) != 0;
        }
    }
    
    /**
     * Sets the "LastExtractionCRDate" element
     */
    public void setLastExtractionCRDate(java.util.Calendar lastExtractionCRDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTEXTRACTIONCRDATE$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LASTEXTRACTIONCRDATE$32);
            }
            target.setCalendarValue(lastExtractionCRDate);
        }
    }
    
    /**
     * Sets (as xml) the "LastExtractionCRDate" element
     */
    public void xsetLastExtractionCRDate(com.cibeg.www.esb.common.v6_0.simpletypes.DateType lastExtractionCRDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(LASTEXTRACTIONCRDATE$32, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(LASTEXTRACTIONCRDATE$32);
            }
            target.set(lastExtractionCRDate);
        }
    }
    
    /**
     * Unsets the "LastExtractionCRDate" element
     */
    public void unsetLastExtractionCRDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LASTEXTRACTIONCRDATE$32, 0);
        }
    }
    
    /**
     * Gets the "ActivityPermit" element
     */
    public java.lang.String getActivityPermit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVITYPERMIT$34, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActivityPermit" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type xgetActivityPermit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(ACTIVITYPERMIT$34, 0);
            return target;
        }
    }
    
    /**
     * True if has "ActivityPermit" element
     */
    public boolean isSetActivityPermit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTIVITYPERMIT$34) != 0;
        }
    }
    
    /**
     * Sets the "ActivityPermit" element
     */
    public void setActivityPermit(java.lang.String activityPermit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVITYPERMIT$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVITYPERMIT$34);
            }
            target.setStringValue(activityPermit);
        }
    }
    
    /**
     * Sets (as xml) the "ActivityPermit" element
     */
    public void xsetActivityPermit(com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type activityPermit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(ACTIVITYPERMIT$34, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().add_element_user(ACTIVITYPERMIT$34);
            }
            target.set(activityPermit);
        }
    }
    
    /**
     * Unsets the "ActivityPermit" element
     */
    public void unsetActivityPermit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTIVITYPERMIT$34, 0);
        }
    }
    
    /**
     * Gets the "EmployeeNum" element
     */
    public java.lang.String getEmployeeNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYEENUM$36, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "EmployeeNum" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetEmployeeNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(EMPLOYEENUM$36, 0);
            return target;
        }
    }
    
    /**
     * True if has "EmployeeNum" element
     */
    public boolean isSetEmployeeNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMPLOYEENUM$36) != 0;
        }
    }
    
    /**
     * Sets the "EmployeeNum" element
     */
    public void setEmployeeNum(java.lang.String employeeNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYEENUM$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMPLOYEENUM$36);
            }
            target.setStringValue(employeeNum);
        }
    }
    
    /**
     * Sets (as xml) the "EmployeeNum" element
     */
    public void xsetEmployeeNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type employeeNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(EMPLOYEENUM$36, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(EMPLOYEENUM$36);
            }
            target.set(employeeNum);
        }
    }
    
    /**
     * Unsets the "EmployeeNum" element
     */
    public void unsetEmployeeNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMPLOYEENUM$36, 0);
        }
    }
    
    /**
     * Gets the "Comments9" element
     */
    public java.lang.String getComments9()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMENTS9$38, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Comments9" element
     */
    public org.apache.xmlbeans.XmlString xgetComments9()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMENTS9$38, 0);
            return target;
        }
    }
    
    /**
     * True if has "Comments9" element
     */
    public boolean isSetComments9()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMENTS9$38) != 0;
        }
    }
    
    /**
     * Sets the "Comments9" element
     */
    public void setComments9(java.lang.String comments9)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMENTS9$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMENTS9$38);
            }
            target.setStringValue(comments9);
        }
    }
    
    /**
     * Sets (as xml) the "Comments9" element
     */
    public void xsetComments9(org.apache.xmlbeans.XmlString comments9)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMENTS9$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COMMENTS9$38);
            }
            target.set(comments9);
        }
    }
    
    /**
     * Unsets the "Comments9" element
     */
    public void unsetComments9()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMENTS9$38, 0);
        }
    }
    
    /**
     * Gets the "CorporateFinancials" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.CorporateFinancialsInfoType getCorporateFinancials()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.CorporateFinancialsInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.CorporateFinancialsInfoType)get_store().find_element_user(CORPORATEFINANCIALS$40, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CorporateFinancials" element
     */
    public boolean isSetCorporateFinancials()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CORPORATEFINANCIALS$40) != 0;
        }
    }
    
    /**
     * Sets the "CorporateFinancials" element
     */
    public void setCorporateFinancials(com.cibeg.www.esb.financial.objects.v6_0.party.CorporateFinancialsInfoType corporateFinancials)
    {
        generatedSetterHelperImpl(corporateFinancials, CORPORATEFINANCIALS$40, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CorporateFinancials" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.CorporateFinancialsInfoType addNewCorporateFinancials()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.CorporateFinancialsInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.CorporateFinancialsInfoType)get_store().add_element_user(CORPORATEFINANCIALS$40);
            return target;
        }
    }
    
    /**
     * Unsets the "CorporateFinancials" element
     */
    public void unsetCorporateFinancials()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CORPORATEFINANCIALS$40, 0);
        }
    }
}
