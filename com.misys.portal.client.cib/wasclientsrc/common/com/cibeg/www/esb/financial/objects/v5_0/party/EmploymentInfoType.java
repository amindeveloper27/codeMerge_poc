/*
 * XML Type:  EmploymentInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.party;


/**
 * An XML EmploymentInfoType(@http://www.cibeg.com/esb/financial/objects/v5.0/party).
 *
 * This is a complex type.
 */
public interface EmploymentInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(EmploymentInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s5EA23382FB7455A704FEE7A54B3FCE66").resolveHandle("employmentinfotype84b8type");
    
    /**
     * Gets the "EmployerCode" element
     */
    java.lang.String getEmployerCode();
    
    /**
     * Gets (as xml) the "EmployerCode" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC8Type xgetEmployerCode();
    
    /**
     * True if has "EmployerCode" element
     */
    boolean isSetEmployerCode();
    
    /**
     * Sets the "EmployerCode" element
     */
    void setEmployerCode(java.lang.String employerCode);
    
    /**
     * Sets (as xml) the "EmployerCode" element
     */
    void xsetEmployerCode(com.cibeg.www.esb.common.v5_0.simpletypes.NC8Type employerCode);
    
    /**
     * Unsets the "EmployerCode" element
     */
    void unsetEmployerCode();
    
    /**
     * Gets the "OccupationCode" element
     */
    java.lang.String getOccupationCode();
    
    /**
     * Gets (as xml) the "OccupationCode" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC4Type xgetOccupationCode();
    
    /**
     * True if has "OccupationCode" element
     */
    boolean isSetOccupationCode();
    
    /**
     * Sets the "OccupationCode" element
     */
    void setOccupationCode(java.lang.String occupationCode);
    
    /**
     * Sets (as xml) the "OccupationCode" element
     */
    void xsetOccupationCode(com.cibeg.www.esb.common.v5_0.simpletypes.NC4Type occupationCode);
    
    /**
     * Unsets the "OccupationCode" element
     */
    void unsetOccupationCode();
    
    /**
     * Gets the "EmploymentType" element
     */
    java.lang.String getEmploymentType();
    
    /**
     * Gets (as xml) the "EmploymentType" element
     */
    com.cibeg.www.esb.common.v5_0.enums.EmploymentEnumType xgetEmploymentType();
    
    /**
     * True if has "EmploymentType" element
     */
    boolean isSetEmploymentType();
    
    /**
     * Sets the "EmploymentType" element
     */
    void setEmploymentType(java.lang.String employmentType);
    
    /**
     * Sets (as xml) the "EmploymentType" element
     */
    void xsetEmploymentType(com.cibeg.www.esb.common.v5_0.enums.EmploymentEnumType employmentType);
    
    /**
     * Unsets the "EmploymentType" element
     */
    void unsetEmploymentType();
    
    /**
     * Gets the "EmployerName" element
     */
    java.lang.String getEmployerName();
    
    /**
     * Gets (as xml) the "EmployerName" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C70Type xgetEmployerName();
    
    /**
     * True if has "EmployerName" element
     */
    boolean isSetEmployerName();
    
    /**
     * Sets the "EmployerName" element
     */
    void setEmployerName(java.lang.String employerName);
    
    /**
     * Sets (as xml) the "EmployerName" element
     */
    void xsetEmployerName(com.cibeg.www.esb.common.v5_0.simpletypes.C70Type employerName);
    
    /**
     * Unsets the "EmployerName" element
     */
    void unsetEmployerName();
    
    /**
     * Gets the "CompanyTier" element
     */
    java.lang.String getCompanyTier();
    
    /**
     * Gets (as xml) the "CompanyTier" element
     */
    com.cibeg.www.esb.common.v5_0.enums.CompanyTierEnumType xgetCompanyTier();
    
    /**
     * True if has "CompanyTier" element
     */
    boolean isSetCompanyTier();
    
    /**
     * Sets the "CompanyTier" element
     */
    void setCompanyTier(java.lang.String companyTier);
    
    /**
     * Sets (as xml) the "CompanyTier" element
     */
    void xsetCompanyTier(com.cibeg.www.esb.common.v5_0.enums.CompanyTierEnumType companyTier);
    
    /**
     * Unsets the "CompanyTier" element
     */
    void unsetCompanyTier();
    
    /**
     * Gets the "BusinessNature" element
     */
    java.lang.String getBusinessNature();
    
    /**
     * Gets (as xml) the "BusinessNature" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC4Type xgetBusinessNature();
    
    /**
     * True if has "BusinessNature" element
     */
    boolean isSetBusinessNature();
    
    /**
     * Sets the "BusinessNature" element
     */
    void setBusinessNature(java.lang.String businessNature);
    
    /**
     * Sets (as xml) the "BusinessNature" element
     */
    void xsetBusinessNature(com.cibeg.www.esb.common.v5_0.simpletypes.NC4Type businessNature);
    
    /**
     * Unsets the "BusinessNature" element
     */
    void unsetBusinessNature();
    
    /**
     * Gets the "NetMonthlyIncome" element
     */
    java.math.BigDecimal getNetMonthlyIncome();
    
    /**
     * Gets (as xml) the "NetMonthlyIncome" element
     */
    org.apache.xmlbeans.XmlDecimal xgetNetMonthlyIncome();
    
    /**
     * True if has "NetMonthlyIncome" element
     */
    boolean isSetNetMonthlyIncome();
    
    /**
     * Sets the "NetMonthlyIncome" element
     */
    void setNetMonthlyIncome(java.math.BigDecimal netMonthlyIncome);
    
    /**
     * Sets (as xml) the "NetMonthlyIncome" element
     */
    void xsetNetMonthlyIncome(org.apache.xmlbeans.XmlDecimal netMonthlyIncome);
    
    /**
     * Unsets the "NetMonthlyIncome" element
     */
    void unsetNetMonthlyIncome();
    
    /**
     * Gets the "IncomeSource" element
     */
    java.lang.String getIncomeSource();
    
    /**
     * Gets (as xml) the "IncomeSource" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC25Type xgetIncomeSource();
    
    /**
     * True if has "IncomeSource" element
     */
    boolean isSetIncomeSource();
    
    /**
     * Sets the "IncomeSource" element
     */
    void setIncomeSource(java.lang.String incomeSource);
    
    /**
     * Sets (as xml) the "IncomeSource" element
     */
    void xsetIncomeSource(com.cibeg.www.esb.common.v5_0.simpletypes.NC25Type incomeSource);
    
    /**
     * Unsets the "IncomeSource" element
     */
    void unsetIncomeSource();
    
    /**
     * Gets the "AddIncome" element
     */
    java.math.BigDecimal getAddIncome();
    
    /**
     * Gets (as xml) the "AddIncome" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.ND122Type xgetAddIncome();
    
    /**
     * True if has "AddIncome" element
     */
    boolean isSetAddIncome();
    
    /**
     * Sets the "AddIncome" element
     */
    void setAddIncome(java.math.BigDecimal addIncome);
    
    /**
     * Sets (as xml) the "AddIncome" element
     */
    void xsetAddIncome(com.cibeg.www.esb.common.v5_0.simpletypes.ND122Type addIncome);
    
    /**
     * Unsets the "AddIncome" element
     */
    void unsetAddIncome();
    
    /**
     * Gets the "AddIncomeSource" element
     */
    java.lang.String getAddIncomeSource();
    
    /**
     * Gets (as xml) the "AddIncomeSource" element
     */
    com.cibeg.www.esb.common.v5_0.enums.AddIncomeSourceType xgetAddIncomeSource();
    
    /**
     * True if has "AddIncomeSource" element
     */
    boolean isSetAddIncomeSource();
    
    /**
     * Sets the "AddIncomeSource" element
     */
    void setAddIncomeSource(java.lang.String addIncomeSource);
    
    /**
     * Sets (as xml) the "AddIncomeSource" element
     */
    void xsetAddIncomeSource(com.cibeg.www.esb.common.v5_0.enums.AddIncomeSourceType addIncomeSource);
    
    /**
     * Unsets the "AddIncomeSource" element
     */
    void unsetAddIncomeSource();
    
    /**
     * Gets the "BusinessDuration" element
     */
    java.lang.String getBusinessDuration();
    
    /**
     * Gets (as xml) the "BusinessDuration" element
     */
    org.apache.xmlbeans.XmlString xgetBusinessDuration();
    
    /**
     * True if has "BusinessDuration" element
     */
    boolean isSetBusinessDuration();
    
    /**
     * Sets the "BusinessDuration" element
     */
    void setBusinessDuration(java.lang.String businessDuration);
    
    /**
     * Sets (as xml) the "BusinessDuration" element
     */
    void xsetBusinessDuration(org.apache.xmlbeans.XmlString businessDuration);
    
    /**
     * Unsets the "BusinessDuration" element
     */
    void unsetBusinessDuration();
    
    /**
     * Gets the "TimeFrame" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.TimeFrameType getTimeFrame();
    
    /**
     * True if has "TimeFrame" element
     */
    boolean isSetTimeFrame();
    
    /**
     * Sets the "TimeFrame" element
     */
    void setTimeFrame(com.cibeg.www.esb.financial.objects.v5_0.commontypes.TimeFrameType timeFrame);
    
    /**
     * Appends and returns a new empty "TimeFrame" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.TimeFrameType addNewTimeFrame();
    
    /**
     * Unsets the "TimeFrame" element
     */
    void unsetTimeFrame();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
