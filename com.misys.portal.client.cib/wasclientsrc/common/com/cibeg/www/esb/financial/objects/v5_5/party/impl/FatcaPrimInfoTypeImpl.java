/*
 * XML Type:  FatcaPrimInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPrimInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.party.impl;
/**
 * An XML FatcaPrimInfoType(@http://www.cibeg.com/esb/financial/objects/v5.5/party).
 *
 * This is a complex type.
 */
public class FatcaPrimInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPrimInfoType
{
    private static final long serialVersionUID = 1L;
    
    public FatcaPrimInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NAMESUFFIX$0 = 
        new javax.xml.namespace.QName("", "NameSuffix");
    private static final javax.xml.namespace.QName TAXRESIDENCECOUNTRY$2 = 
        new javax.xml.namespace.QName("", "TaxResidenceCountry");
    private static final javax.xml.namespace.QName TAXIDENT$4 = 
        new javax.xml.namespace.QName("", "TaxIdent");
    private static final javax.xml.namespace.QName TAXIDENTISSUEDT$6 = 
        new javax.xml.namespace.QName("", "TaxIdentIssueDt");
    private static final javax.xml.namespace.QName LEGALIDENTITY$8 = 
        new javax.xml.namespace.QName("", "LegalIdentity");
    private static final javax.xml.namespace.QName USATAXIDCERT$10 = 
        new javax.xml.namespace.QName("", "USATaxIdCert");
    private static final javax.xml.namespace.QName WAVIESIGNDIND$12 = 
        new javax.xml.namespace.QName("", "WavieSigndInd");
    private static final javax.xml.namespace.QName SOCIALSECURITYINFO$14 = 
        new javax.xml.namespace.QName("", "SocialSecurityInfo");
    private static final javax.xml.namespace.QName TAXIDENTIEXPDT$16 = 
        new javax.xml.namespace.QName("", "TaxIdentIExpDt");
    private static final javax.xml.namespace.QName TAXFRMEFFDT$18 = 
        new javax.xml.namespace.QName("", "TaxFrmEffDt");
    private static final javax.xml.namespace.QName TAXFRMEXPDT$20 = 
        new javax.xml.namespace.QName("", "TaxFrmExpDt");
    
    
    /**
     * Gets the "NameSuffix" element
     */
    public java.lang.String getNameSuffix()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAMESUFFIX$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "NameSuffix" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetNameSuffix()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(NAMESUFFIX$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "NameSuffix" element
     */
    public boolean isSetNameSuffix()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NAMESUFFIX$0) != 0;
        }
    }
    
    /**
     * Sets the "NameSuffix" element
     */
    public void setNameSuffix(java.lang.String nameSuffix)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAMESUFFIX$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAMESUFFIX$0);
            }
            target.setStringValue(nameSuffix);
        }
    }
    
    /**
     * Sets (as xml) the "NameSuffix" element
     */
    public void xsetNameSuffix(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type nameSuffix)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(NAMESUFFIX$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(NAMESUFFIX$0);
            }
            target.set(nameSuffix);
        }
    }
    
    /**
     * Unsets the "NameSuffix" element
     */
    public void unsetNameSuffix()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NAMESUFFIX$0, 0);
        }
    }
    
    /**
     * Gets the "TaxResidenceCountry" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.ResidenceCountryType getTaxResidenceCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.ResidenceCountryType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.ResidenceCountryType)get_store().find_element_user(TAXRESIDENCECOUNTRY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TaxResidenceCountry" element
     */
    public boolean isSetTaxResidenceCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TAXRESIDENCECOUNTRY$2) != 0;
        }
    }
    
    /**
     * Sets the "TaxResidenceCountry" element
     */
    public void setTaxResidenceCountry(com.cibeg.www.esb.financial.objects.v5_5.party.ResidenceCountryType taxResidenceCountry)
    {
        generatedSetterHelperImpl(taxResidenceCountry, TAXRESIDENCECOUNTRY$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TaxResidenceCountry" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.ResidenceCountryType addNewTaxResidenceCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.ResidenceCountryType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.ResidenceCountryType)get_store().add_element_user(TAXRESIDENCECOUNTRY$2);
            return target;
        }
    }
    
    /**
     * Unsets the "TaxResidenceCountry" element
     */
    public void unsetTaxResidenceCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TAXRESIDENCECOUNTRY$2, 0);
        }
    }
    
    /**
     * Gets the "TaxIdent" element
     */
    public java.lang.String getTaxIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAXIDENT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TaxIdent" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetTaxIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(TAXIDENT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "TaxIdent" element
     */
    public boolean isSetTaxIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TAXIDENT$4) != 0;
        }
    }
    
    /**
     * Sets the "TaxIdent" element
     */
    public void setTaxIdent(java.lang.String taxIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAXIDENT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAXIDENT$4);
            }
            target.setStringValue(taxIdent);
        }
    }
    
    /**
     * Sets (as xml) the "TaxIdent" element
     */
    public void xsetTaxIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type taxIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(TAXIDENT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(TAXIDENT$4);
            }
            target.set(taxIdent);
        }
    }
    
    /**
     * Unsets the "TaxIdent" element
     */
    public void unsetTaxIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TAXIDENT$4, 0);
        }
    }
    
    /**
     * Gets the "TaxIdentIssueDt" element
     */
    public java.util.Calendar getTaxIdentIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAXIDENTISSUEDT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "TaxIdentIssueDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetTaxIdentIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(TAXIDENTISSUEDT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "TaxIdentIssueDt" element
     */
    public boolean isSetTaxIdentIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TAXIDENTISSUEDT$6) != 0;
        }
    }
    
    /**
     * Sets the "TaxIdentIssueDt" element
     */
    public void setTaxIdentIssueDt(java.util.Calendar taxIdentIssueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAXIDENTISSUEDT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAXIDENTISSUEDT$6);
            }
            target.setCalendarValue(taxIdentIssueDt);
        }
    }
    
    /**
     * Sets (as xml) the "TaxIdentIssueDt" element
     */
    public void xsetTaxIdentIssueDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType taxIdentIssueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(TAXIDENTISSUEDT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(TAXIDENTISSUEDT$6);
            }
            target.set(taxIdentIssueDt);
        }
    }
    
    /**
     * Unsets the "TaxIdentIssueDt" element
     */
    public void unsetTaxIdentIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TAXIDENTISSUEDT$6, 0);
        }
    }
    
    /**
     * Gets array of all "LegalIdentity" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType[] getLegalIdentityArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(LEGALIDENTITY$8, targetList);
            com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType[] result = new com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "LegalIdentity" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType getLegalIdentityArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType)get_store().find_element_user(LEGALIDENTITY$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "LegalIdentity" element
     */
    public int sizeOfLegalIdentityArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALIDENTITY$8);
        }
    }
    
    /**
     * Sets array of all "LegalIdentity" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setLegalIdentityArray(com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType[] legalIdentityArray)
    {
        check_orphaned();
        arraySetterHelper(legalIdentityArray, LEGALIDENTITY$8);
    }
    
    /**
     * Sets ith "LegalIdentity" element
     */
    public void setLegalIdentityArray(int i, com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType legalIdentity)
    {
        generatedSetterHelperImpl(legalIdentity, LEGALIDENTITY$8, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "LegalIdentity" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType insertNewLegalIdentity(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType)get_store().insert_element_user(LEGALIDENTITY$8, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "LegalIdentity" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType addNewLegalIdentity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType)get_store().add_element_user(LEGALIDENTITY$8);
            return target;
        }
    }
    
    /**
     * Removes the ith "LegalIdentity" element
     */
    public void removeLegalIdentity(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALIDENTITY$8, i);
        }
    }
    
    /**
     * Gets the "USATaxIdCert" element
     */
    public java.lang.String getUSATaxIdCert()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(USATAXIDCERT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "USATaxIdCert" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type xgetUSATaxIdCert()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().find_element_user(USATAXIDCERT$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "USATaxIdCert" element
     */
    public boolean isSetUSATaxIdCert()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(USATAXIDCERT$10) != 0;
        }
    }
    
    /**
     * Sets the "USATaxIdCert" element
     */
    public void setUSATaxIdCert(java.lang.String usaTaxIdCert)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(USATAXIDCERT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(USATAXIDCERT$10);
            }
            target.setStringValue(usaTaxIdCert);
        }
    }
    
    /**
     * Sets (as xml) the "USATaxIdCert" element
     */
    public void xsetUSATaxIdCert(com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type usaTaxIdCert)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().find_element_user(USATAXIDCERT$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().add_element_user(USATAXIDCERT$10);
            }
            target.set(usaTaxIdCert);
        }
    }
    
    /**
     * Unsets the "USATaxIdCert" element
     */
    public void unsetUSATaxIdCert()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(USATAXIDCERT$10, 0);
        }
    }
    
    /**
     * Gets the "WavieSigndInd" element
     */
    public boolean getWavieSigndInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WAVIESIGNDIND$12, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "WavieSigndInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetWavieSigndInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(WAVIESIGNDIND$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "WavieSigndInd" element
     */
    public boolean isSetWavieSigndInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(WAVIESIGNDIND$12) != 0;
        }
    }
    
    /**
     * Sets the "WavieSigndInd" element
     */
    public void setWavieSigndInd(boolean wavieSigndInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WAVIESIGNDIND$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(WAVIESIGNDIND$12);
            }
            target.setBooleanValue(wavieSigndInd);
        }
    }
    
    /**
     * Sets (as xml) the "WavieSigndInd" element
     */
    public void xsetWavieSigndInd(org.apache.xmlbeans.XmlBoolean wavieSigndInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(WAVIESIGNDIND$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(WAVIESIGNDIND$12);
            }
            target.set(wavieSigndInd);
        }
    }
    
    /**
     * Unsets the "WavieSigndInd" element
     */
    public void unsetWavieSigndInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(WAVIESIGNDIND$12, 0);
        }
    }
    
    /**
     * Gets the "SocialSecurityInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.SocialSecurityInfoType getSocialSecurityInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.SocialSecurityInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.SocialSecurityInfoType)get_store().find_element_user(SOCIALSECURITYINFO$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SocialSecurityInfo" element
     */
    public boolean isSetSocialSecurityInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SOCIALSECURITYINFO$14) != 0;
        }
    }
    
    /**
     * Sets the "SocialSecurityInfo" element
     */
    public void setSocialSecurityInfo(com.cibeg.www.esb.financial.objects.v5_5.party.SocialSecurityInfoType socialSecurityInfo)
    {
        generatedSetterHelperImpl(socialSecurityInfo, SOCIALSECURITYINFO$14, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "SocialSecurityInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.SocialSecurityInfoType addNewSocialSecurityInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.SocialSecurityInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.SocialSecurityInfoType)get_store().add_element_user(SOCIALSECURITYINFO$14);
            return target;
        }
    }
    
    /**
     * Unsets the "SocialSecurityInfo" element
     */
    public void unsetSocialSecurityInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SOCIALSECURITYINFO$14, 0);
        }
    }
    
    /**
     * Gets the "TaxIdentIExpDt" element
     */
    public java.util.Calendar getTaxIdentIExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAXIDENTIEXPDT$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "TaxIdentIExpDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetTaxIdentIExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(TAXIDENTIEXPDT$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "TaxIdentIExpDt" element
     */
    public boolean isSetTaxIdentIExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TAXIDENTIEXPDT$16) != 0;
        }
    }
    
    /**
     * Sets the "TaxIdentIExpDt" element
     */
    public void setTaxIdentIExpDt(java.util.Calendar taxIdentIExpDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAXIDENTIEXPDT$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAXIDENTIEXPDT$16);
            }
            target.setCalendarValue(taxIdentIExpDt);
        }
    }
    
    /**
     * Sets (as xml) the "TaxIdentIExpDt" element
     */
    public void xsetTaxIdentIExpDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType taxIdentIExpDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(TAXIDENTIEXPDT$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(TAXIDENTIEXPDT$16);
            }
            target.set(taxIdentIExpDt);
        }
    }
    
    /**
     * Unsets the "TaxIdentIExpDt" element
     */
    public void unsetTaxIdentIExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TAXIDENTIEXPDT$16, 0);
        }
    }
    
    /**
     * Gets the "TaxFrmEffDt" element
     */
    public java.util.Calendar getTaxFrmEffDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAXFRMEFFDT$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "TaxFrmEffDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetTaxFrmEffDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(TAXFRMEFFDT$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "TaxFrmEffDt" element
     */
    public boolean isSetTaxFrmEffDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TAXFRMEFFDT$18) != 0;
        }
    }
    
    /**
     * Sets the "TaxFrmEffDt" element
     */
    public void setTaxFrmEffDt(java.util.Calendar taxFrmEffDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAXFRMEFFDT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAXFRMEFFDT$18);
            }
            target.setCalendarValue(taxFrmEffDt);
        }
    }
    
    /**
     * Sets (as xml) the "TaxFrmEffDt" element
     */
    public void xsetTaxFrmEffDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType taxFrmEffDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(TAXFRMEFFDT$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(TAXFRMEFFDT$18);
            }
            target.set(taxFrmEffDt);
        }
    }
    
    /**
     * Unsets the "TaxFrmEffDt" element
     */
    public void unsetTaxFrmEffDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TAXFRMEFFDT$18, 0);
        }
    }
    
    /**
     * Gets the "TaxFrmExpDt" element
     */
    public java.util.Calendar getTaxFrmExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAXFRMEXPDT$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "TaxFrmExpDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetTaxFrmExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(TAXFRMEXPDT$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "TaxFrmExpDt" element
     */
    public boolean isSetTaxFrmExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TAXFRMEXPDT$20) != 0;
        }
    }
    
    /**
     * Sets the "TaxFrmExpDt" element
     */
    public void setTaxFrmExpDt(java.util.Calendar taxFrmExpDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAXFRMEXPDT$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAXFRMEXPDT$20);
            }
            target.setCalendarValue(taxFrmExpDt);
        }
    }
    
    /**
     * Sets (as xml) the "TaxFrmExpDt" element
     */
    public void xsetTaxFrmExpDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType taxFrmExpDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(TAXFRMEXPDT$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(TAXFRMEXPDT$20);
            }
            target.set(taxFrmExpDt);
        }
    }
    
    /**
     * Unsets the "TaxFrmExpDt" element
     */
    public void unsetTaxFrmExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TAXFRMEXPDT$20, 0);
        }
    }
}
