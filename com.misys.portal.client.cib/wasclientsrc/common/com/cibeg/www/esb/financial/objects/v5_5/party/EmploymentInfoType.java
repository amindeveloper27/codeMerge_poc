/*
 * XML Type:  EmploymentInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.party;


/**
 * An XML EmploymentInfoType(@http://www.cibeg.com/esb/financial/objects/v5.5/party).
 *
 * This is a complex type.
 */
public interface EmploymentInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(EmploymentInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("employmentinfotypeacfdtype");
    
    /**
     * Gets the "OccupationCode" element
     */
    java.lang.String getOccupationCode();
    
    /**
     * Gets (as xml) the "OccupationCode" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type xgetOccupationCode();
    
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
    void xsetOccupationCode(com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type occupationCode);
    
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
    com.cibeg.www.esb.common.v5_5.enums.EmploymentEnumType xgetEmploymentType();
    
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
    void xsetEmploymentType(com.cibeg.www.esb.common.v5_5.enums.EmploymentEnumType employmentType);
    
    /**
     * Unsets the "EmploymentType" element
     */
    void unsetEmploymentType();
    
    /**
     * Gets array of all "EmployerInfo" elements
     */
    com.cibeg.www.esb.financial.objects.v5_5.party.EmployerInfoType[] getEmployerInfoArray();
    
    /**
     * Gets ith "EmployerInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.party.EmployerInfoType getEmployerInfoArray(int i);
    
    /**
     * Returns number of "EmployerInfo" element
     */
    int sizeOfEmployerInfoArray();
    
    /**
     * Sets array of all "EmployerInfo" element
     */
    void setEmployerInfoArray(com.cibeg.www.esb.financial.objects.v5_5.party.EmployerInfoType[] employerInfoArray);
    
    /**
     * Sets ith "EmployerInfo" element
     */
    void setEmployerInfoArray(int i, com.cibeg.www.esb.financial.objects.v5_5.party.EmployerInfoType employerInfo);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "EmployerInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.party.EmployerInfoType insertNewEmployerInfo(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "EmployerInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.party.EmployerInfoType addNewEmployerInfo();
    
    /**
     * Removes the ith "EmployerInfo" element
     */
    void removeEmployerInfo(int i);
    
    /**
     * Gets array of all "EmployName" elements
     */
    java.lang.String[] getEmployNameArray();
    
    /**
     * Gets ith "EmployName" element
     */
    java.lang.String getEmployNameArray(int i);
    
    /**
     * Gets (as xml) array of all "EmployName" elements
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type[] xgetEmployNameArray();
    
    /**
     * Gets (as xml) ith "EmployName" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type xgetEmployNameArray(int i);
    
    /**
     * Returns number of "EmployName" element
     */
    int sizeOfEmployNameArray();
    
    /**
     * Sets array of all "EmployName" element
     */
    void setEmployNameArray(java.lang.String[] employNameArray);
    
    /**
     * Sets ith "EmployName" element
     */
    void setEmployNameArray(int i, java.lang.String employName);
    
    /**
     * Sets (as xml) array of all "EmployName" element
     */
    void xsetEmployNameArray(com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type[] employNameArray);
    
    /**
     * Sets (as xml) ith "EmployName" element
     */
    void xsetEmployNameArray(int i, com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type employName);
    
    /**
     * Inserts the value as the ith "EmployName" element
     */
    void insertEmployName(int i, java.lang.String employName);
    
    /**
     * Appends the value as the last "EmployName" element
     */
    void addEmployName(java.lang.String employName);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "EmployName" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type insertNewEmployName(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "EmployName" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type addNewEmployName();
    
    /**
     * Removes the ith "EmployName" element
     */
    void removeEmployName(int i);
    
    /**
     * Gets the "DBAName" element
     */
    java.lang.String getDBAName();
    
    /**
     * Gets (as xml) the "DBAName" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetDBAName();
    
    /**
     * True if has "DBAName" element
     */
    boolean isSetDBAName();
    
    /**
     * Sets the "DBAName" element
     */
    void setDBAName(java.lang.String dbaName);
    
    /**
     * Sets (as xml) the "DBAName" element
     */
    void xsetDBAName(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type dbaName);
    
    /**
     * Unsets the "DBAName" element
     */
    void unsetDBAName();
    
    /**
     * Gets the "CompanyTier" element
     */
    java.lang.String getCompanyTier();
    
    /**
     * Gets (as xml) the "CompanyTier" element
     */
    com.cibeg.www.esb.common.v5_5.enums.CompanyTierEnumType xgetCompanyTier();
    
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
    void xsetCompanyTier(com.cibeg.www.esb.common.v5_5.enums.CompanyTierEnumType companyTier);
    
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
    com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type xgetBusinessNature();
    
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
    void xsetBusinessNature(com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type businessNature);
    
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
     * Gets the "NetMonthlyOutcome" element
     */
    java.math.BigDecimal getNetMonthlyOutcome();
    
    /**
     * Gets (as xml) the "NetMonthlyOutcome" element
     */
    org.apache.xmlbeans.XmlDecimal xgetNetMonthlyOutcome();
    
    /**
     * True if has "NetMonthlyOutcome" element
     */
    boolean isSetNetMonthlyOutcome();
    
    /**
     * Sets the "NetMonthlyOutcome" element
     */
    void setNetMonthlyOutcome(java.math.BigDecimal netMonthlyOutcome);
    
    /**
     * Sets (as xml) the "NetMonthlyOutcome" element
     */
    void xsetNetMonthlyOutcome(org.apache.xmlbeans.XmlDecimal netMonthlyOutcome);
    
    /**
     * Unsets the "NetMonthlyOutcome" element
     */
    void unsetNetMonthlyOutcome();
    
    /**
     * Gets the "ForeignNetMonthlyIncome" element
     */
    java.math.BigDecimal getForeignNetMonthlyIncome();
    
    /**
     * Gets (as xml) the "ForeignNetMonthlyIncome" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.ND122Type xgetForeignNetMonthlyIncome();
    
    /**
     * True if has "ForeignNetMonthlyIncome" element
     */
    boolean isSetForeignNetMonthlyIncome();
    
    /**
     * Sets the "ForeignNetMonthlyIncome" element
     */
    void setForeignNetMonthlyIncome(java.math.BigDecimal foreignNetMonthlyIncome);
    
    /**
     * Sets (as xml) the "ForeignNetMonthlyIncome" element
     */
    void xsetForeignNetMonthlyIncome(com.cibeg.www.esb.common.v5_5.simpletypes.ND122Type foreignNetMonthlyIncome);
    
    /**
     * Unsets the "ForeignNetMonthlyIncome" element
     */
    void unsetForeignNetMonthlyIncome();
    
    /**
     * Gets the "IncomeCurrency" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType getIncomeCurrency();
    
    /**
     * True if has "IncomeCurrency" element
     */
    boolean isSetIncomeCurrency();
    
    /**
     * Sets the "IncomeCurrency" element
     */
    void setIncomeCurrency(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType incomeCurrency);
    
    /**
     * Appends and returns a new empty "IncomeCurrency" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType addNewIncomeCurrency();
    
    /**
     * Unsets the "IncomeCurrency" element
     */
    void unsetIncomeCurrency();
    
    /**
     * Gets the "IncomeSource" element
     */
    java.lang.String getIncomeSource();
    
    /**
     * Gets (as xml) the "IncomeSource" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type xgetIncomeSource();
    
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
    void xsetIncomeSource(com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type incomeSource);
    
    /**
     * Unsets the "IncomeSource" element
     */
    void unsetIncomeSource();
    
    /**
     * Gets the "IncomeRange" element
     */
    java.lang.String getIncomeRange();
    
    /**
     * Gets (as xml) the "IncomeRange" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetIncomeRange();
    
    /**
     * True if has "IncomeRange" element
     */
    boolean isSetIncomeRange();
    
    /**
     * Sets the "IncomeRange" element
     */
    void setIncomeRange(java.lang.String incomeRange);
    
    /**
     * Sets (as xml) the "IncomeRange" element
     */
    void xsetIncomeRange(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type incomeRange);
    
    /**
     * Unsets the "IncomeRange" element
     */
    void unsetIncomeRange();
    
    /**
     * Gets the "AddIncome" element
     */
    java.math.BigDecimal getAddIncome();
    
    /**
     * Gets (as xml) the "AddIncome" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.ND122Type xgetAddIncome();
    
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
    void xsetAddIncome(com.cibeg.www.esb.common.v5_5.simpletypes.ND122Type addIncome);
    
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
    com.cibeg.www.esb.common.v5_5.enums.AddIncomeSourceType xgetAddIncomeSource();
    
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
    void xsetAddIncomeSource(com.cibeg.www.esb.common.v5_5.enums.AddIncomeSourceType addIncomeSource);
    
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
     * Gets the "BusinessSector" element
     */
    java.lang.String getBusinessSector();
    
    /**
     * Gets (as xml) the "BusinessSector" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetBusinessSector();
    
    /**
     * True if has "BusinessSector" element
     */
    boolean isSetBusinessSector();
    
    /**
     * Sets the "BusinessSector" element
     */
    void setBusinessSector(java.lang.String businessSector);
    
    /**
     * Sets (as xml) the "BusinessSector" element
     */
    void xsetBusinessSector(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type businessSector);
    
    /**
     * Unsets the "BusinessSector" element
     */
    void unsetBusinessSector();
    
    /**
     * Gets the "Proffession" element
     */
    java.lang.String getProffession();
    
    /**
     * Gets (as xml) the "Proffession" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type xgetProffession();
    
    /**
     * True if has "Proffession" element
     */
    boolean isSetProffession();
    
    /**
     * Sets the "Proffession" element
     */
    void setProffession(java.lang.String proffession);
    
    /**
     * Sets (as xml) the "Proffession" element
     */
    void xsetProffession(com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type proffession);
    
    /**
     * Unsets the "Proffession" element
     */
    void unsetProffession();
    
    /**
     * Gets the "WorkExperience" element
     */
    java.lang.String getWorkExperience();
    
    /**
     * Gets (as xml) the "WorkExperience" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type xgetWorkExperience();
    
    /**
     * True if has "WorkExperience" element
     */
    boolean isSetWorkExperience();
    
    /**
     * Sets the "WorkExperience" element
     */
    void setWorkExperience(java.lang.String workExperience);
    
    /**
     * Sets (as xml) the "WorkExperience" element
     */
    void xsetWorkExperience(com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type workExperience);
    
    /**
     * Unsets the "WorkExperience" element
     */
    void unsetWorkExperience();
    
    /**
     * Gets array of all "AddressAr" elements
     */
    java.lang.String[] getAddressArArray();
    
    /**
     * Gets ith "AddressAr" element
     */
    java.lang.String getAddressArArray(int i);
    
    /**
     * Gets (as xml) array of all "AddressAr" elements
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type[] xgetAddressArArray();
    
    /**
     * Gets (as xml) ith "AddressAr" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type xgetAddressArArray(int i);
    
    /**
     * Returns number of "AddressAr" element
     */
    int sizeOfAddressArArray();
    
    /**
     * Sets array of all "AddressAr" element
     */
    void setAddressArArray(java.lang.String[] addressArArray);
    
    /**
     * Sets ith "AddressAr" element
     */
    void setAddressArArray(int i, java.lang.String addressAr);
    
    /**
     * Sets (as xml) array of all "AddressAr" element
     */
    void xsetAddressArArray(com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type[] addressArArray);
    
    /**
     * Sets (as xml) ith "AddressAr" element
     */
    void xsetAddressArArray(int i, com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type addressAr);
    
    /**
     * Inserts the value as the ith "AddressAr" element
     */
    void insertAddressAr(int i, java.lang.String addressAr);
    
    /**
     * Appends the value as the last "AddressAr" element
     */
    void addAddressAr(java.lang.String addressAr);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AddressAr" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type insertNewAddressAr(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AddressAr" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type addNewAddressAr();
    
    /**
     * Removes the ith "AddressAr" element
     */
    void removeAddressAr(int i);
    
    /**
     * Gets the "ProfessionIndustry" element
     */
    java.lang.String getProfessionIndustry();
    
    /**
     * Gets (as xml) the "ProfessionIndustry" element
     */
    org.apache.xmlbeans.XmlString xgetProfessionIndustry();
    
    /**
     * True if has "ProfessionIndustry" element
     */
    boolean isSetProfessionIndustry();
    
    /**
     * Sets the "ProfessionIndustry" element
     */
    void setProfessionIndustry(java.lang.String professionIndustry);
    
    /**
     * Sets (as xml) the "ProfessionIndustry" element
     */
    void xsetProfessionIndustry(org.apache.xmlbeans.XmlString professionIndustry);
    
    /**
     * Unsets the "ProfessionIndustry" element
     */
    void unsetProfessionIndustry();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
