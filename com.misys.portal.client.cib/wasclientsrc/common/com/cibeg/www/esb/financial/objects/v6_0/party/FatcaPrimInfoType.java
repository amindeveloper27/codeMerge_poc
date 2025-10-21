/*
 * XML Type:  FatcaPrimInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party;


/**
 * An XML FatcaPrimInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public interface FatcaPrimInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FatcaPrimInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("fatcapriminfotype6058type");
    
    /**
     * Gets the "NameSuffix" element
     */
    java.lang.String getNameSuffix();
    
    /**
     * Gets (as xml) the "NameSuffix" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetNameSuffix();
    
    /**
     * True if has "NameSuffix" element
     */
    boolean isSetNameSuffix();
    
    /**
     * Sets the "NameSuffix" element
     */
    void setNameSuffix(java.lang.String nameSuffix);
    
    /**
     * Sets (as xml) the "NameSuffix" element
     */
    void xsetNameSuffix(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type nameSuffix);
    
    /**
     * Unsets the "NameSuffix" element
     */
    void unsetNameSuffix();
    
    /**
     * Gets the "TaxResidenceCountry" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType getTaxResidenceCountry();
    
    /**
     * True if has "TaxResidenceCountry" element
     */
    boolean isSetTaxResidenceCountry();
    
    /**
     * Sets the "TaxResidenceCountry" element
     */
    void setTaxResidenceCountry(com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType taxResidenceCountry);
    
    /**
     * Appends and returns a new empty "TaxResidenceCountry" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType addNewTaxResidenceCountry();
    
    /**
     * Unsets the "TaxResidenceCountry" element
     */
    void unsetTaxResidenceCountry();
    
    /**
     * Gets the "TaxIdent" element
     */
    java.lang.String getTaxIdent();
    
    /**
     * Gets (as xml) the "TaxIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetTaxIdent();
    
    /**
     * True if has "TaxIdent" element
     */
    boolean isSetTaxIdent();
    
    /**
     * Sets the "TaxIdent" element
     */
    void setTaxIdent(java.lang.String taxIdent);
    
    /**
     * Sets (as xml) the "TaxIdent" element
     */
    void xsetTaxIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type taxIdent);
    
    /**
     * Unsets the "TaxIdent" element
     */
    void unsetTaxIdent();
    
    /**
     * Gets the "TaxIdentIssueDt" element
     */
    java.util.Calendar getTaxIdentIssueDt();
    
    /**
     * Gets (as xml) the "TaxIdentIssueDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetTaxIdentIssueDt();
    
    /**
     * True if has "TaxIdentIssueDt" element
     */
    boolean isSetTaxIdentIssueDt();
    
    /**
     * Sets the "TaxIdentIssueDt" element
     */
    void setTaxIdentIssueDt(java.util.Calendar taxIdentIssueDt);
    
    /**
     * Sets (as xml) the "TaxIdentIssueDt" element
     */
    void xsetTaxIdentIssueDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType taxIdentIssueDt);
    
    /**
     * Unsets the "TaxIdentIssueDt" element
     */
    void unsetTaxIdentIssueDt();
    
    /**
     * Gets array of all "LegalIdentity" elements
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType[] getLegalIdentityArray();
    
    /**
     * Gets ith "LegalIdentity" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType getLegalIdentityArray(int i);
    
    /**
     * Returns number of "LegalIdentity" element
     */
    int sizeOfLegalIdentityArray();
    
    /**
     * Sets array of all "LegalIdentity" element
     */
    void setLegalIdentityArray(com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType[] legalIdentityArray);
    
    /**
     * Sets ith "LegalIdentity" element
     */
    void setLegalIdentityArray(int i, com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType legalIdentity);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "LegalIdentity" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType insertNewLegalIdentity(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "LegalIdentity" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType addNewLegalIdentity();
    
    /**
     * Removes the ith "LegalIdentity" element
     */
    void removeLegalIdentity(int i);
    
    /**
     * Gets the "USATaxIdCert" element
     */
    java.lang.String getUSATaxIdCert();
    
    /**
     * Gets (as xml) the "USATaxIdCert" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type xgetUSATaxIdCert();
    
    /**
     * True if has "USATaxIdCert" element
     */
    boolean isSetUSATaxIdCert();
    
    /**
     * Sets the "USATaxIdCert" element
     */
    void setUSATaxIdCert(java.lang.String usaTaxIdCert);
    
    /**
     * Sets (as xml) the "USATaxIdCert" element
     */
    void xsetUSATaxIdCert(com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type usaTaxIdCert);
    
    /**
     * Unsets the "USATaxIdCert" element
     */
    void unsetUSATaxIdCert();
    
    /**
     * Gets the "WavieSigndInd" element
     */
    boolean getWavieSigndInd();
    
    /**
     * Gets (as xml) the "WavieSigndInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetWavieSigndInd();
    
    /**
     * True if has "WavieSigndInd" element
     */
    boolean isSetWavieSigndInd();
    
    /**
     * Sets the "WavieSigndInd" element
     */
    void setWavieSigndInd(boolean wavieSigndInd);
    
    /**
     * Sets (as xml) the "WavieSigndInd" element
     */
    void xsetWavieSigndInd(org.apache.xmlbeans.XmlBoolean wavieSigndInd);
    
    /**
     * Unsets the "WavieSigndInd" element
     */
    void unsetWavieSigndInd();
    
    /**
     * Gets the "SocialSecurityInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.SocialSecurityInfoType getSocialSecurityInfo();
    
    /**
     * True if has "SocialSecurityInfo" element
     */
    boolean isSetSocialSecurityInfo();
    
    /**
     * Sets the "SocialSecurityInfo" element
     */
    void setSocialSecurityInfo(com.cibeg.www.esb.financial.objects.v6_0.party.SocialSecurityInfoType socialSecurityInfo);
    
    /**
     * Appends and returns a new empty "SocialSecurityInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.SocialSecurityInfoType addNewSocialSecurityInfo();
    
    /**
     * Unsets the "SocialSecurityInfo" element
     */
    void unsetSocialSecurityInfo();
    
    /**
     * Gets the "TaxIdentIExpDt" element
     */
    java.util.Calendar getTaxIdentIExpDt();
    
    /**
     * Gets (as xml) the "TaxIdentIExpDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetTaxIdentIExpDt();
    
    /**
     * True if has "TaxIdentIExpDt" element
     */
    boolean isSetTaxIdentIExpDt();
    
    /**
     * Sets the "TaxIdentIExpDt" element
     */
    void setTaxIdentIExpDt(java.util.Calendar taxIdentIExpDt);
    
    /**
     * Sets (as xml) the "TaxIdentIExpDt" element
     */
    void xsetTaxIdentIExpDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType taxIdentIExpDt);
    
    /**
     * Unsets the "TaxIdentIExpDt" element
     */
    void unsetTaxIdentIExpDt();
    
    /**
     * Gets the "TaxFrmEffDt" element
     */
    java.util.Calendar getTaxFrmEffDt();
    
    /**
     * Gets (as xml) the "TaxFrmEffDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetTaxFrmEffDt();
    
    /**
     * True if has "TaxFrmEffDt" element
     */
    boolean isSetTaxFrmEffDt();
    
    /**
     * Sets the "TaxFrmEffDt" element
     */
    void setTaxFrmEffDt(java.util.Calendar taxFrmEffDt);
    
    /**
     * Sets (as xml) the "TaxFrmEffDt" element
     */
    void xsetTaxFrmEffDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType taxFrmEffDt);
    
    /**
     * Unsets the "TaxFrmEffDt" element
     */
    void unsetTaxFrmEffDt();
    
    /**
     * Gets the "TaxFrmExpDt" element
     */
    java.util.Calendar getTaxFrmExpDt();
    
    /**
     * Gets (as xml) the "TaxFrmExpDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetTaxFrmExpDt();
    
    /**
     * True if has "TaxFrmExpDt" element
     */
    boolean isSetTaxFrmExpDt();
    
    /**
     * Sets the "TaxFrmExpDt" element
     */
    void setTaxFrmExpDt(java.util.Calendar taxFrmExpDt);
    
    /**
     * Sets (as xml) the "TaxFrmExpDt" element
     */
    void xsetTaxFrmExpDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType taxFrmExpDt);
    
    /**
     * Unsets the "TaxFrmExpDt" element
     */
    void unsetTaxFrmExpDt();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.FatcaPrimInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
