/*
 * XML Type:  KYCDocInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party;


/**
 * An XML KYCDocInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public interface KYCDocInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(KYCDocInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("kycdocinfotypea650type");
    
    /**
     * Gets the "ContactDt" element
     */
    java.util.Calendar getContactDt();
    
    /**
     * Gets (as xml) the "ContactDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetContactDt();
    
    /**
     * True if has "ContactDt" element
     */
    boolean isSetContactDt();
    
    /**
     * Sets the "ContactDt" element
     */
    void setContactDt(java.util.Calendar contactDt);
    
    /**
     * Sets (as xml) the "ContactDt" element
     */
    void xsetContactDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType contactDt);
    
    /**
     * Unsets the "ContactDt" element
     */
    void unsetContactDt();
    
    /**
     * Gets the "Introducer" element
     */
    java.lang.String getIntroducer();
    
    /**
     * Gets (as xml) the "Introducer" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetIntroducer();
    
    /**
     * True if has "Introducer" element
     */
    boolean isSetIntroducer();
    
    /**
     * Sets the "Introducer" element
     */
    void setIntroducer(java.lang.String introducer);
    
    /**
     * Sets (as xml) the "Introducer" element
     */
    void xsetIntroducer(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type introducer);
    
    /**
     * Unsets the "Introducer" element
     */
    void unsetIntroducer();
    
    /**
     * Gets the "KycRelationship" element
     */
    java.lang.String getKycRelationship();
    
    /**
     * Gets (as xml) the "KycRelationship" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetKycRelationship();
    
    /**
     * True if has "KycRelationship" element
     */
    boolean isSetKycRelationship();
    
    /**
     * Sets the "KycRelationship" element
     */
    void setKycRelationship(java.lang.String kycRelationship);
    
    /**
     * Sets (as xml) the "KycRelationship" element
     */
    void xsetKycRelationship(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type kycRelationship);
    
    /**
     * Unsets the "KycRelationship" element
     */
    void unsetKycRelationship();
    
    /**
     * Gets the "KycCommpleteFlag" element
     */
    java.lang.String getKycCommpleteFlag();
    
    /**
     * Gets (as xml) the "KycCommpleteFlag" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type xgetKycCommpleteFlag();
    
    /**
     * True if has "KycCommpleteFlag" element
     */
    boolean isSetKycCommpleteFlag();
    
    /**
     * Sets the "KycCommpleteFlag" element
     */
    void setKycCommpleteFlag(java.lang.String kycCommpleteFlag);
    
    /**
     * Sets (as xml) the "KycCommpleteFlag" element
     */
    void xsetKycCommpleteFlag(com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type kycCommpleteFlag);
    
    /**
     * Unsets the "KycCommpleteFlag" element
     */
    void unsetKycCommpleteFlag();
    
    /**
     * Gets the "KycReviewDt" element
     */
    java.util.Calendar getKycReviewDt();
    
    /**
     * Gets (as xml) the "KycReviewDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetKycReviewDt();
    
    /**
     * True if has "KycReviewDt" element
     */
    boolean isSetKycReviewDt();
    
    /**
     * Sets the "KycReviewDt" element
     */
    void setKycReviewDt(java.util.Calendar kycReviewDt);
    
    /**
     * Sets (as xml) the "KycReviewDt" element
     */
    void xsetKycReviewDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType kycReviewDt);
    
    /**
     * Unsets the "KycReviewDt" element
     */
    void unsetKycReviewDt();
    
    /**
     * Gets array of all "KycNextReviewInfo" elements
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType[] getKycNextReviewInfoArray();
    
    /**
     * Gets ith "KycNextReviewInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType getKycNextReviewInfoArray(int i);
    
    /**
     * Returns number of "KycNextReviewInfo" element
     */
    int sizeOfKycNextReviewInfoArray();
    
    /**
     * Sets array of all "KycNextReviewInfo" element
     */
    void setKycNextReviewInfoArray(com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType[] kycNextReviewInfoArray);
    
    /**
     * Sets ith "KycNextReviewInfo" element
     */
    void setKycNextReviewInfoArray(int i, com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType kycNextReviewInfo);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "KycNextReviewInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType insertNewKycNextReviewInfo(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "KycNextReviewInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType addNewKycNextReviewInfo();
    
    /**
     * Removes the ith "KycNextReviewInfo" element
     */
    void removeKycNextReviewInfo(int i);
    
    /**
     * Gets the "SuitReviewDt" element
     */
    java.util.Calendar getSuitReviewDt();
    
    /**
     * Gets (as xml) the "SuitReviewDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetSuitReviewDt();
    
    /**
     * True if has "SuitReviewDt" element
     */
    boolean isSetSuitReviewDt();
    
    /**
     * Sets the "SuitReviewDt" element
     */
    void setSuitReviewDt(java.util.Calendar suitReviewDt);
    
    /**
     * Sets (as xml) the "SuitReviewDt" element
     */
    void xsetSuitReviewDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType suitReviewDt);
    
    /**
     * Unsets the "SuitReviewDt" element
     */
    void unsetSuitReviewDt();
    
    /**
     * Gets array of all "SuitNextReviewInfo" elements
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType[] getSuitNextReviewInfoArray();
    
    /**
     * Gets ith "SuitNextReviewInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType getSuitNextReviewInfoArray(int i);
    
    /**
     * Returns number of "SuitNextReviewInfo" element
     */
    int sizeOfSuitNextReviewInfoArray();
    
    /**
     * Sets array of all "SuitNextReviewInfo" element
     */
    void setSuitNextReviewInfoArray(com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType[] suitNextReviewInfoArray);
    
    /**
     * Sets ith "SuitNextReviewInfo" element
     */
    void setSuitNextReviewInfoArray(int i, com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType suitNextReviewInfo);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SuitNextReviewInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType insertNewSuitNextReviewInfo(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SuitNextReviewInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType addNewSuitNextReviewInfo();
    
    /**
     * Removes the ith "SuitNextReviewInfo" element
     */
    void removeSuitNextReviewInfo(int i);
    
    /**
     * Gets array of all "RiskInfo" elements
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.RiskInfoType[] getRiskInfoArray();
    
    /**
     * Gets ith "RiskInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.RiskInfoType getRiskInfoArray(int i);
    
    /**
     * Returns number of "RiskInfo" element
     */
    int sizeOfRiskInfoArray();
    
    /**
     * Sets array of all "RiskInfo" element
     */
    void setRiskInfoArray(com.cibeg.www.esb.financial.objects.v6_0.party.RiskInfoType[] riskInfoArray);
    
    /**
     * Sets ith "RiskInfo" element
     */
    void setRiskInfoArray(int i, com.cibeg.www.esb.financial.objects.v6_0.party.RiskInfoType riskInfo);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "RiskInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.RiskInfoType insertNewRiskInfo(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "RiskInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.RiskInfoType addNewRiskInfo();
    
    /**
     * Removes the ith "RiskInfo" element
     */
    void removeRiskInfo(int i);
    
    /**
     * Gets the "AMLInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.AMLInfoType getAMLInfo();
    
    /**
     * True if has "AMLInfo" element
     */
    boolean isSetAMLInfo();
    
    /**
     * Sets the "AMLInfo" element
     */
    void setAMLInfo(com.cibeg.www.esb.financial.objects.v6_0.party.AMLInfoType amlInfo);
    
    /**
     * Appends and returns a new empty "AMLInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.AMLInfoType addNewAMLInfo();
    
    /**
     * Unsets the "AMLInfo" element
     */
    void unsetAMLInfo();
    
    /**
     * Gets the "CompanyLetterInd" element
     */
    boolean getCompanyLetterInd();
    
    /**
     * Gets (as xml) the "CompanyLetterInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetCompanyLetterInd();
    
    /**
     * True if has "CompanyLetterInd" element
     */
    boolean isSetCompanyLetterInd();
    
    /**
     * Sets the "CompanyLetterInd" element
     */
    void setCompanyLetterInd(boolean companyLetterInd);
    
    /**
     * Sets (as xml) the "CompanyLetterInd" element
     */
    void xsetCompanyLetterInd(org.apache.xmlbeans.XmlBoolean companyLetterInd);
    
    /**
     * Unsets the "CompanyLetterInd" element
     */
    void unsetCompanyLetterInd();
    
    /**
     * Gets the "SpecialNatureAcctInd" element
     */
    boolean getSpecialNatureAcctInd();
    
    /**
     * Gets (as xml) the "SpecialNatureAcctInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetSpecialNatureAcctInd();
    
    /**
     * True if has "SpecialNatureAcctInd" element
     */
    boolean isSetSpecialNatureAcctInd();
    
    /**
     * Sets the "SpecialNatureAcctInd" element
     */
    void setSpecialNatureAcctInd(boolean specialNatureAcctInd);
    
    /**
     * Sets (as xml) the "SpecialNatureAcctInd" element
     */
    void xsetSpecialNatureAcctInd(org.apache.xmlbeans.XmlBoolean specialNatureAcctInd);
    
    /**
     * Unsets the "SpecialNatureAcctInd" element
     */
    void unsetSpecialNatureAcctInd();
    
    /**
     * Gets the "ComplianceApprInd" element
     */
    boolean getComplianceApprInd();
    
    /**
     * Gets (as xml) the "ComplianceApprInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetComplianceApprInd();
    
    /**
     * True if has "ComplianceApprInd" element
     */
    boolean isSetComplianceApprInd();
    
    /**
     * Sets the "ComplianceApprInd" element
     */
    void setComplianceApprInd(boolean complianceApprInd);
    
    /**
     * Sets (as xml) the "ComplianceApprInd" element
     */
    void xsetComplianceApprInd(org.apache.xmlbeans.XmlBoolean complianceApprInd);
    
    /**
     * Unsets the "ComplianceApprInd" element
     */
    void unsetComplianceApprInd();
    
    /**
     * Gets the "NagativeChkInd" element
     */
    boolean getNagativeChkInd();
    
    /**
     * Gets (as xml) the "NagativeChkInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetNagativeChkInd();
    
    /**
     * True if has "NagativeChkInd" element
     */
    boolean isSetNagativeChkInd();
    
    /**
     * Sets the "NagativeChkInd" element
     */
    void setNagativeChkInd(boolean nagativeChkInd);
    
    /**
     * Sets (as xml) the "NagativeChkInd" element
     */
    void xsetNagativeChkInd(org.apache.xmlbeans.XmlBoolean nagativeChkInd);
    
    /**
     * Unsets the "NagativeChkInd" element
     */
    void unsetNagativeChkInd();
    
    /**
     * Gets the "CalcRiskClass" element
     */
    java.lang.String getCalcRiskClass();
    
    /**
     * Gets (as xml) the "CalcRiskClass" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type xgetCalcRiskClass();
    
    /**
     * True if has "CalcRiskClass" element
     */
    boolean isSetCalcRiskClass();
    
    /**
     * Sets the "CalcRiskClass" element
     */
    void setCalcRiskClass(java.lang.String calcRiskClass);
    
    /**
     * Sets (as xml) the "CalcRiskClass" element
     */
    void xsetCalcRiskClass(com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type calcRiskClass);
    
    /**
     * Unsets the "CalcRiskClass" element
     */
    void unsetCalcRiskClass();
    
    /**
     * Gets the "ManualRiskClass" element
     */
    java.lang.String getManualRiskClass();
    
    /**
     * Gets (as xml) the "ManualRiskClass" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type xgetManualRiskClass();
    
    /**
     * True if has "ManualRiskClass" element
     */
    boolean isSetManualRiskClass();
    
    /**
     * Sets the "ManualRiskClass" element
     */
    void setManualRiskClass(java.lang.String manualRiskClass);
    
    /**
     * Sets (as xml) the "ManualRiskClass" element
     */
    void xsetManualRiskClass(com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type manualRiskClass);
    
    /**
     * Unsets the "ManualRiskClass" element
     */
    void unsetManualRiskClass();
    
    /**
     * Gets the "OverrideReason" element
     */
    java.lang.String getOverrideReason();
    
    /**
     * Gets (as xml) the "OverrideReason" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetOverrideReason();
    
    /**
     * True if has "OverrideReason" element
     */
    boolean isSetOverrideReason();
    
    /**
     * Sets the "OverrideReason" element
     */
    void setOverrideReason(java.lang.String overrideReason);
    
    /**
     * Sets (as xml) the "OverrideReason" element
     */
    void xsetOverrideReason(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type overrideReason);
    
    /**
     * Unsets the "OverrideReason" element
     */
    void unsetOverrideReason();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.KYCDocInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
