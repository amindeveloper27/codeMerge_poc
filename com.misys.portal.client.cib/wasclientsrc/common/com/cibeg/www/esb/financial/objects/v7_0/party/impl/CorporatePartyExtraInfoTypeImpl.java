/*
 * XML Type:  CorporatePartyExtraInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.CorporatePartyExtraInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party.impl;
/**
 * An XML CorporatePartyExtraInfoType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public class CorporatePartyExtraInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.CorporatePartyExtraInfoType
{
    private static final long serialVersionUID = 1L;
    
    public CorporatePartyExtraInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LEGALSTATUS$0 = 
        new javax.xml.namespace.QName("", "LegalStatus");
    private static final javax.xml.namespace.QName COMMERCIALREGEXPIRYDATE$2 = 
        new javax.xml.namespace.QName("", "CommercialRegExpiryDate");
    private static final javax.xml.namespace.QName COMREGLASTEXT$4 = 
        new javax.xml.namespace.QName("", "ComRegLastExt");
    private static final javax.xml.namespace.QName COMMREGOFFICE$6 = 
        new javax.xml.namespace.QName("", "commRegOffice");
    private static final javax.xml.namespace.QName ISSUENCEPLACE$8 = 
        new javax.xml.namespace.QName("", "IssuencePlace");
    private static final javax.xml.namespace.QName COMPANYTYPE$10 = 
        new javax.xml.namespace.QName("", "CompanyType");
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
    private static final javax.xml.namespace.QName EMPLOYEESNUM$24 = 
        new javax.xml.namespace.QName("", "EmployeesNum");
    private static final javax.xml.namespace.QName PERMITNUM$26 = 
        new javax.xml.namespace.QName("", "PermitNum");
    private static final javax.xml.namespace.QName FOURTHACTIVITY$28 = 
        new javax.xml.namespace.QName("", "FourthActivity");
    private static final javax.xml.namespace.QName CORPORATEFINANCIALS$30 = 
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type xgetLegalStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().find_element_user(LEGALSTATUS$0, 0);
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
    public void xsetLegalStatus(com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type legalStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().find_element_user(LEGALSTATUS$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().add_element_user(LEGALSTATUS$0);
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
     * Gets the "CommercialRegExpiryDate" element
     */
    public java.util.Calendar getCommercialRegExpiryDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMERCIALREGEXPIRYDATE$2, 0);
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetCommercialRegExpiryDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(COMMERCIALREGEXPIRYDATE$2, 0);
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
            return get_store().count_elements(COMMERCIALREGEXPIRYDATE$2) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMERCIALREGEXPIRYDATE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMERCIALREGEXPIRYDATE$2);
            }
            target.setCalendarValue(commercialRegExpiryDate);
        }
    }
    
    /**
     * Sets (as xml) the "CommercialRegExpiryDate" element
     */
    public void xsetCommercialRegExpiryDate(com.cibeg.www.esb.common.v7_0.simpletypes.DateType commercialRegExpiryDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(COMMERCIALREGEXPIRYDATE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(COMMERCIALREGEXPIRYDATE$2);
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
            get_store().remove_element(COMMERCIALREGEXPIRYDATE$2, 0);
        }
    }
    
    /**
     * Gets the "ComRegLastExt" element
     */
    public java.util.Calendar getComRegLastExt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMREGLASTEXT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ComRegLastExt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetComRegLastExt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(COMREGLASTEXT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "ComRegLastExt" element
     */
    public boolean isSetComRegLastExt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMREGLASTEXT$4) != 0;
        }
    }
    
    /**
     * Sets the "ComRegLastExt" element
     */
    public void setComRegLastExt(java.util.Calendar comRegLastExt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMREGLASTEXT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMREGLASTEXT$4);
            }
            target.setCalendarValue(comRegLastExt);
        }
    }
    
    /**
     * Sets (as xml) the "ComRegLastExt" element
     */
    public void xsetComRegLastExt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType comRegLastExt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(COMREGLASTEXT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(COMREGLASTEXT$4);
            }
            target.set(comRegLastExt);
        }
    }
    
    /**
     * Unsets the "ComRegLastExt" element
     */
    public void unsetComRegLastExt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMREGLASTEXT$4, 0);
        }
    }
    
    /**
     * Gets the "commRegOffice" element
     */
    public java.lang.String getCommRegOffice()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMREGOFFICE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "commRegOffice" element
     */
    public org.apache.xmlbeans.XmlString xgetCommRegOffice()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMREGOFFICE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "commRegOffice" element
     */
    public boolean isSetCommRegOffice()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMREGOFFICE$6) != 0;
        }
    }
    
    /**
     * Sets the "commRegOffice" element
     */
    public void setCommRegOffice(java.lang.String commRegOffice)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMREGOFFICE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMREGOFFICE$6);
            }
            target.setStringValue(commRegOffice);
        }
    }
    
    /**
     * Sets (as xml) the "commRegOffice" element
     */
    public void xsetCommRegOffice(org.apache.xmlbeans.XmlString commRegOffice)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMREGOFFICE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COMMREGOFFICE$6);
            }
            target.set(commRegOffice);
        }
    }
    
    /**
     * Unsets the "commRegOffice" element
     */
    public void unsetCommRegOffice()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMREGOFFICE$6, 0);
        }
    }
    
    /**
     * Gets the "IssuencePlace" element
     */
    public java.lang.String getIssuencePlace()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUENCEPLACE$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IssuencePlace" element
     */
    public org.apache.xmlbeans.XmlString xgetIssuencePlace()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ISSUENCEPLACE$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "IssuencePlace" element
     */
    public boolean isSetIssuencePlace()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISSUENCEPLACE$8) != 0;
        }
    }
    
    /**
     * Sets the "IssuencePlace" element
     */
    public void setIssuencePlace(java.lang.String issuencePlace)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUENCEPLACE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSUENCEPLACE$8);
            }
            target.setStringValue(issuencePlace);
        }
    }
    
    /**
     * Sets (as xml) the "IssuencePlace" element
     */
    public void xsetIssuencePlace(org.apache.xmlbeans.XmlString issuencePlace)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ISSUENCEPLACE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ISSUENCEPLACE$8);
            }
            target.set(issuencePlace);
        }
    }
    
    /**
     * Unsets the "IssuencePlace" element
     */
    public void unsetIssuencePlace()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISSUENCEPLACE$8, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPANYTYPE$10, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMPANYTYPE$10, 0);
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
            return get_store().count_elements(COMPANYTYPE$10) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPANYTYPE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMPANYTYPE$10);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMPANYTYPE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COMPANYTYPE$10);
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
            get_store().remove_element(COMPANYTYPE$10, 0);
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
    public org.apache.xmlbeans.XmlString xgetInstitutNation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INSTITUTNATION$14, 0);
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
    public void xsetInstitutNation(org.apache.xmlbeans.XmlString institutNation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INSTITUTNATION$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(INSTITUTNATION$14);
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
    public org.apache.xmlbeans.XmlString xgetGovernateCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GOVERNATECODE$16, 0);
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
    public void xsetGovernateCode(org.apache.xmlbeans.XmlString governateCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GOVERNATECODE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(GOVERNATECODE$16);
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
    public org.apache.xmlbeans.XmlString xgetCBESecCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CBESECCODE$18, 0);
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
    public void xsetCBESecCode(org.apache.xmlbeans.XmlString cbeSecCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CBESECCODE$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CBESECCODE$18);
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
    public org.apache.xmlbeans.XmlString xgetWomenContribution()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(WOMENCONTRIBUTION$20, 0);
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
    public void xsetWomenContribution(org.apache.xmlbeans.XmlString womenContribution)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(WOMENCONTRIBUTION$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(WOMENCONTRIBUTION$20);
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
    public com.cibeg.www.esb.financial.objects.v7_0.party.OperatingCountry[] getCountryOperatorsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(COUNTRYOPERATORS$22, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.party.OperatingCountry[] result = new com.cibeg.www.esb.financial.objects.v7_0.party.OperatingCountry[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CountryOperators" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.OperatingCountry getCountryOperatorsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.OperatingCountry target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.OperatingCountry)get_store().find_element_user(COUNTRYOPERATORS$22, i);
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
    public void setCountryOperatorsArray(com.cibeg.www.esb.financial.objects.v7_0.party.OperatingCountry[] countryOperatorsArray)
    {
        check_orphaned();
        arraySetterHelper(countryOperatorsArray, COUNTRYOPERATORS$22);
    }
    
    /**
     * Sets ith "CountryOperators" element
     */
    public void setCountryOperatorsArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.OperatingCountry countryOperators)
    {
        generatedSetterHelperImpl(countryOperators, COUNTRYOPERATORS$22, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CountryOperators" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.OperatingCountry insertNewCountryOperators(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.OperatingCountry target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.OperatingCountry)get_store().insert_element_user(COUNTRYOPERATORS$22, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CountryOperators" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.OperatingCountry addNewCountryOperators()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.OperatingCountry target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.OperatingCountry)get_store().add_element_user(COUNTRYOPERATORS$22);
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
     * Gets the "EmployeesNum" element
     */
    public java.lang.String getEmployeesNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYEESNUM$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "EmployeesNum" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetEmployeesNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(EMPLOYEESNUM$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "EmployeesNum" element
     */
    public boolean isSetEmployeesNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMPLOYEESNUM$24) != 0;
        }
    }
    
    /**
     * Sets the "EmployeesNum" element
     */
    public void setEmployeesNum(java.lang.String employeesNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYEESNUM$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMPLOYEESNUM$24);
            }
            target.setStringValue(employeesNum);
        }
    }
    
    /**
     * Sets (as xml) the "EmployeesNum" element
     */
    public void xsetEmployeesNum(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type employeesNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(EMPLOYEESNUM$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(EMPLOYEESNUM$24);
            }
            target.set(employeesNum);
        }
    }
    
    /**
     * Unsets the "EmployeesNum" element
     */
    public void unsetEmployeesNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMPLOYEESNUM$24, 0);
        }
    }
    
    /**
     * Gets the "PermitNum" element
     */
    public java.lang.String getPermitNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PERMITNUM$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PermitNum" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type xgetPermitNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type)get_store().find_element_user(PERMITNUM$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "PermitNum" element
     */
    public boolean isSetPermitNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PERMITNUM$26) != 0;
        }
    }
    
    /**
     * Sets the "PermitNum" element
     */
    public void setPermitNum(java.lang.String permitNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PERMITNUM$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PERMITNUM$26);
            }
            target.setStringValue(permitNum);
        }
    }
    
    /**
     * Sets (as xml) the "PermitNum" element
     */
    public void xsetPermitNum(com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type permitNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type)get_store().find_element_user(PERMITNUM$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type)get_store().add_element_user(PERMITNUM$26);
            }
            target.set(permitNum);
        }
    }
    
    /**
     * Unsets the "PermitNum" element
     */
    public void unsetPermitNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PERMITNUM$26, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FOURTHACTIVITY$28, 0);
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
    public org.apache.xmlbeans.XmlString xgetFourthActivity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FOURTHACTIVITY$28, 0);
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
            return get_store().count_elements(FOURTHACTIVITY$28) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FOURTHACTIVITY$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FOURTHACTIVITY$28);
            }
            target.setStringValue(fourthActivity);
        }
    }
    
    /**
     * Sets (as xml) the "FourthActivity" element
     */
    public void xsetFourthActivity(org.apache.xmlbeans.XmlString fourthActivity)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FOURTHACTIVITY$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FOURTHACTIVITY$28);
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
            get_store().remove_element(FOURTHACTIVITY$28, 0);
        }
    }
    
    /**
     * Gets the "CorporateFinancials" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType getCorporateFinancials()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType)get_store().find_element_user(CORPORATEFINANCIALS$30, 0);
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
            return get_store().count_elements(CORPORATEFINANCIALS$30) != 0;
        }
    }
    
    /**
     * Sets the "CorporateFinancials" element
     */
    public void setCorporateFinancials(com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType corporateFinancials)
    {
        generatedSetterHelperImpl(corporateFinancials, CORPORATEFINANCIALS$30, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CorporateFinancials" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType addNewCorporateFinancials()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType)get_store().add_element_user(CORPORATEFINANCIALS$30);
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
            get_store().remove_element(CORPORATEFINANCIALS$30, 0);
        }
    }
}
