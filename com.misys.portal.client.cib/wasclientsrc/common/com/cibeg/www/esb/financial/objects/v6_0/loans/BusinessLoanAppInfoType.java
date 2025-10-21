/*
 * XML Type:  BusinessLoanAppInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.loans;


/**
 * An XML BusinessLoanAppInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/loans).
 *
 * This is a complex type.
 */
public interface BusinessLoanAppInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(BusinessLoanAppInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("businessloanappinfotype9d69type");
    
    /**
     * Gets the "CompanyInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType getCompanyInfo();
    
    /**
     * True if has "CompanyInfo" element
     */
    boolean isSetCompanyInfo();
    
    /**
     * Sets the "CompanyInfo" element
     */
    void setCompanyInfo(com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType companyInfo);
    
    /**
     * Appends and returns a new empty "CompanyInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType addNewCompanyInfo();
    
    /**
     * Unsets the "CompanyInfo" element
     */
    void unsetCompanyInfo();
    
    /**
     * Gets the "LoanAdditionalInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CorprateLoanInfoType getLoanAdditionalInfo();
    
    /**
     * True if has "LoanAdditionalInfo" element
     */
    boolean isSetLoanAdditionalInfo();
    
    /**
     * Sets the "LoanAdditionalInfo" element
     */
    void setLoanAdditionalInfo(com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CorprateLoanInfoType loanAdditionalInfo);
    
    /**
     * Appends and returns a new empty "LoanAdditionalInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CorprateLoanInfoType addNewLoanAdditionalInfo();
    
    /**
     * Unsets the "LoanAdditionalInfo" element
     */
    void unsetLoanAdditionalInfo();
    
    /**
     * Gets the "CompanySuppliers" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanySuppliers getCompanySuppliers();
    
    /**
     * True if has "CompanySuppliers" element
     */
    boolean isSetCompanySuppliers();
    
    /**
     * Sets the "CompanySuppliers" element
     */
    void setCompanySuppliers(com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanySuppliers companySuppliers);
    
    /**
     * Appends and returns a new empty "CompanySuppliers" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanySuppliers addNewCompanySuppliers();
    
    /**
     * Unsets the "CompanySuppliers" element
     */
    void unsetCompanySuppliers();
    
    /**
     * Gets the "CompanyBuyers" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanyBuyers getCompanyBuyers();
    
    /**
     * True if has "CompanyBuyers" element
     */
    boolean isSetCompanyBuyers();
    
    /**
     * Sets the "CompanyBuyers" element
     */
    void setCompanyBuyers(com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanyBuyers companyBuyers);
    
    /**
     * Appends and returns a new empty "CompanyBuyers" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanyBuyers addNewCompanyBuyers();
    
    /**
     * Unsets the "CompanyBuyers" element
     */
    void unsetCompanyBuyers();
    
    /**
     * Gets the "SisterCompanies" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.SisterCompanies getSisterCompanies();
    
    /**
     * True if has "SisterCompanies" element
     */
    boolean isSetSisterCompanies();
    
    /**
     * Sets the "SisterCompanies" element
     */
    void setSisterCompanies(com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.SisterCompanies sisterCompanies);
    
    /**
     * Appends and returns a new empty "SisterCompanies" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.SisterCompanies addNewSisterCompanies();
    
    /**
     * Unsets the "SisterCompanies" element
     */
    void unsetSisterCompanies();
    
    /**
     * An XML CompanySuppliers(@).
     *
     * This is a complex type.
     */
    public interface CompanySuppliers extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CompanySuppliers.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("companysuppliersa03felemtype");
        
        /**
         * Gets array of all "Supplier" elements
         */
        com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType[] getSupplierArray();
        
        /**
         * Gets ith "Supplier" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType getSupplierArray(int i);
        
        /**
         * Returns number of "Supplier" element
         */
        int sizeOfSupplierArray();
        
        /**
         * Sets array of all "Supplier" element
         */
        void setSupplierArray(com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType[] supplierArray);
        
        /**
         * Sets ith "Supplier" element
         */
        void setSupplierArray(int i, com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType supplier);
        
        /**
         * Inserts and returns a new empty value (as xml) as the ith "Supplier" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType insertNewSupplier(int i);
        
        /**
         * Appends and returns a new empty value (as xml) as the last "Supplier" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType addNewSupplier();
        
        /**
         * Removes the ith "Supplier" element
         */
        void removeSupplier(int i);
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanySuppliers newInstance() {
              return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanySuppliers) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanySuppliers newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanySuppliers) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML CompanyBuyers(@).
     *
     * This is a complex type.
     */
    public interface CompanyBuyers extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CompanyBuyers.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("companybuyers51c2elemtype");
        
        /**
         * Gets array of all "Buyer" elements
         */
        com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType[] getBuyerArray();
        
        /**
         * Gets ith "Buyer" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType getBuyerArray(int i);
        
        /**
         * Returns number of "Buyer" element
         */
        int sizeOfBuyerArray();
        
        /**
         * Sets array of all "Buyer" element
         */
        void setBuyerArray(com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType[] buyerArray);
        
        /**
         * Sets ith "Buyer" element
         */
        void setBuyerArray(int i, com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType buyer);
        
        /**
         * Inserts and returns a new empty value (as xml) as the ith "Buyer" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType insertNewBuyer(int i);
        
        /**
         * Appends and returns a new empty value (as xml) as the last "Buyer" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType addNewBuyer();
        
        /**
         * Removes the ith "Buyer" element
         */
        void removeBuyer(int i);
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanyBuyers newInstance() {
              return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanyBuyers) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanyBuyers newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.CompanyBuyers) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML SisterCompanies(@).
     *
     * This is a complex type.
     */
    public interface SisterCompanies extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SisterCompanies.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("sistercompaniesbbdcelemtype");
        
        /**
         * Gets array of all "SisterCompany" elements
         */
        com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType[] getSisterCompanyArray();
        
        /**
         * Gets ith "SisterCompany" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType getSisterCompanyArray(int i);
        
        /**
         * Returns number of "SisterCompany" element
         */
        int sizeOfSisterCompanyArray();
        
        /**
         * Sets array of all "SisterCompany" element
         */
        void setSisterCompanyArray(com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType[] sisterCompanyArray);
        
        /**
         * Sets ith "SisterCompany" element
         */
        void setSisterCompanyArray(int i, com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType sisterCompany);
        
        /**
         * Inserts and returns a new empty value (as xml) as the ith "SisterCompany" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType insertNewSisterCompany(int i);
        
        /**
         * Appends and returns a new empty value (as xml) as the last "SisterCompany" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType addNewSisterCompany();
        
        /**
         * Removes the ith "SisterCompany" element
         */
        void removeSisterCompany(int i);
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.SisterCompanies newInstance() {
              return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.SisterCompanies) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.SisterCompanies newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType.SisterCompanies) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.BusinessLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
