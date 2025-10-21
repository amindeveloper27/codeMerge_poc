/*
 * XML Type:  CompanyInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.loans;


/**
 * An XML CompanyInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/loans).
 *
 * This is a complex type.
 */
public interface CompanyInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CompanyInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("companyinfotypeecb5type");
    
    /**
     * Gets the "Name" element
     */
    java.lang.String getName();
    
    /**
     * Gets (as xml) the "Name" element
     */
    org.apache.xmlbeans.XmlString xgetName();
    
    /**
     * True if has "Name" element
     */
    boolean isSetName();
    
    /**
     * Sets the "Name" element
     */
    void setName(java.lang.String name);
    
    /**
     * Sets (as xml) the "Name" element
     */
    void xsetName(org.apache.xmlbeans.XmlString name);
    
    /**
     * Unsets the "Name" element
     */
    void unsetName();
    
    /**
     * Gets the "CompanyAddress" element
     */
    java.lang.String getCompanyAddress();
    
    /**
     * Gets (as xml) the "CompanyAddress" element
     */
    org.apache.xmlbeans.XmlString xgetCompanyAddress();
    
    /**
     * True if has "CompanyAddress" element
     */
    boolean isSetCompanyAddress();
    
    /**
     * Sets the "CompanyAddress" element
     */
    void setCompanyAddress(java.lang.String companyAddress);
    
    /**
     * Sets (as xml) the "CompanyAddress" element
     */
    void xsetCompanyAddress(org.apache.xmlbeans.XmlString companyAddress);
    
    /**
     * Unsets the "CompanyAddress" element
     */
    void unsetCompanyAddress();
    
    /**
     * Gets array of all "LegalIdent" elements
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType[] getLegalIdentArray();
    
    /**
     * Gets ith "LegalIdent" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType getLegalIdentArray(int i);
    
    /**
     * Returns number of "LegalIdent" element
     */
    int sizeOfLegalIdentArray();
    
    /**
     * Sets array of all "LegalIdent" element
     */
    void setLegalIdentArray(com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType[] legalIdentArray);
    
    /**
     * Sets ith "LegalIdent" element
     */
    void setLegalIdentArray(int i, com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType legalIdent);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "LegalIdent" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType insertNewLegalIdent(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "LegalIdent" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType addNewLegalIdent();
    
    /**
     * Removes the ith "LegalIdent" element
     */
    void removeLegalIdent(int i);
    
    /**
     * Gets the "RegistrationOffice" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType getRegistrationOffice();
    
    /**
     * True if has "RegistrationOffice" element
     */
    boolean isSetRegistrationOffice();
    
    /**
     * Sets the "RegistrationOffice" element
     */
    void setRegistrationOffice(com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType registrationOffice);
    
    /**
     * Appends and returns a new empty "RegistrationOffice" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType addNewRegistrationOffice();
    
    /**
     * Unsets the "RegistrationOffice" element
     */
    void unsetRegistrationOffice();
    
    /**
     * Gets array of all "Industry" elements
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType[] getIndustryArray();
    
    /**
     * Gets ith "Industry" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType getIndustryArray(int i);
    
    /**
     * Returns number of "Industry" element
     */
    int sizeOfIndustryArray();
    
    /**
     * Sets array of all "Industry" element
     */
    void setIndustryArray(com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType[] industryArray);
    
    /**
     * Sets ith "Industry" element
     */
    void setIndustryArray(int i, com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType industry);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Industry" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType insertNewIndustry(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Industry" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType addNewIndustry();
    
    /**
     * Removes the ith "Industry" element
     */
    void removeIndustry(int i);
    
    /**
     * Gets the "EmployeeInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.EmployeeInfo getEmployeeInfo();
    
    /**
     * True if has "EmployeeInfo" element
     */
    boolean isSetEmployeeInfo();
    
    /**
     * Sets the "EmployeeInfo" element
     */
    void setEmployeeInfo(com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.EmployeeInfo employeeInfo);
    
    /**
     * Appends and returns a new empty "EmployeeInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.EmployeeInfo addNewEmployeeInfo();
    
    /**
     * Unsets the "EmployeeInfo" element
     */
    void unsetEmployeeInfo();
    
    /**
     * Gets the "ShareHoldersInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo getShareHoldersInfo();
    
    /**
     * True if has "ShareHoldersInfo" element
     */
    boolean isSetShareHoldersInfo();
    
    /**
     * Sets the "ShareHoldersInfo" element
     */
    void setShareHoldersInfo(com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo shareHoldersInfo);
    
    /**
     * Appends and returns a new empty "ShareHoldersInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo addNewShareHoldersInfo();
    
    /**
     * Unsets the "ShareHoldersInfo" element
     */
    void unsetShareHoldersInfo();
    
    /**
     * Gets the "ActivityDescription" element
     */
    java.lang.String getActivityDescription();
    
    /**
     * Gets (as xml) the "ActivityDescription" element
     */
    org.apache.xmlbeans.XmlString xgetActivityDescription();
    
    /**
     * True if has "ActivityDescription" element
     */
    boolean isSetActivityDescription();
    
    /**
     * Sets the "ActivityDescription" element
     */
    void setActivityDescription(java.lang.String activityDescription);
    
    /**
     * Sets (as xml) the "ActivityDescription" element
     */
    void xsetActivityDescription(org.apache.xmlbeans.XmlString activityDescription);
    
    /**
     * Unsets the "ActivityDescription" element
     */
    void unsetActivityDescription();
    
    /**
     * Gets the "BusinessStartDate" element
     */
    java.util.Calendar getBusinessStartDate();
    
    /**
     * Gets (as xml) the "BusinessStartDate" element
     */
    org.apache.xmlbeans.XmlDate xgetBusinessStartDate();
    
    /**
     * True if has "BusinessStartDate" element
     */
    boolean isSetBusinessStartDate();
    
    /**
     * Sets the "BusinessStartDate" element
     */
    void setBusinessStartDate(java.util.Calendar businessStartDate);
    
    /**
     * Sets (as xml) the "BusinessStartDate" element
     */
    void xsetBusinessStartDate(org.apache.xmlbeans.XmlDate businessStartDate);
    
    /**
     * Unsets the "BusinessStartDate" element
     */
    void unsetBusinessStartDate();
    
    /**
     * Gets the "SizeInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.SizeInfo getSizeInfo();
    
    /**
     * True if has "SizeInfo" element
     */
    boolean isSetSizeInfo();
    
    /**
     * Sets the "SizeInfo" element
     */
    void setSizeInfo(com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.SizeInfo sizeInfo);
    
    /**
     * Appends and returns a new empty "SizeInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.SizeInfo addNewSizeInfo();
    
    /**
     * Unsets the "SizeInfo" element
     */
    void unsetSizeInfo();
    
    /**
     * Gets the "hasSisterCompanies" element
     */
    boolean getHasSisterCompanies();
    
    /**
     * Gets (as xml) the "hasSisterCompanies" element
     */
    org.apache.xmlbeans.XmlBoolean xgetHasSisterCompanies();
    
    /**
     * True if has "hasSisterCompanies" element
     */
    boolean isSetHasSisterCompanies();
    
    /**
     * Sets the "hasSisterCompanies" element
     */
    void setHasSisterCompanies(boolean hasSisterCompanies);
    
    /**
     * Sets (as xml) the "hasSisterCompanies" element
     */
    void xsetHasSisterCompanies(org.apache.xmlbeans.XmlBoolean hasSisterCompanies);
    
    /**
     * Unsets the "hasSisterCompanies" element
     */
    void unsetHasSisterCompanies();
    
    /**
     * Gets the "Relationship" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType getRelationship();
    
    /**
     * True if has "Relationship" element
     */
    boolean isSetRelationship();
    
    /**
     * Sets the "Relationship" element
     */
    void setRelationship(com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType relationship);
    
    /**
     * Appends and returns a new empty "Relationship" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.CodeNameType addNewRelationship();
    
    /**
     * Unsets the "Relationship" element
     */
    void unsetRelationship();
    
    /**
     * An XML EmployeeInfo(@).
     *
     * This is a complex type.
     */
    public interface EmployeeInfo extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(EmployeeInfo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("employeeinfo8fddelemtype");
        
        /**
         * Gets the "NumberOfWomenInManagerialPositions" element
         */
        int getNumberOfWomenInManagerialPositions();
        
        /**
         * Gets (as xml) the "NumberOfWomenInManagerialPositions" element
         */
        org.apache.xmlbeans.XmlInt xgetNumberOfWomenInManagerialPositions();
        
        /**
         * True if has "NumberOfWomenInManagerialPositions" element
         */
        boolean isSetNumberOfWomenInManagerialPositions();
        
        /**
         * Sets the "NumberOfWomenInManagerialPositions" element
         */
        void setNumberOfWomenInManagerialPositions(int numberOfWomenInManagerialPositions);
        
        /**
         * Sets (as xml) the "NumberOfWomenInManagerialPositions" element
         */
        void xsetNumberOfWomenInManagerialPositions(org.apache.xmlbeans.XmlInt numberOfWomenInManagerialPositions);
        
        /**
         * Unsets the "NumberOfWomenInManagerialPositions" element
         */
        void unsetNumberOfWomenInManagerialPositions();
        
        /**
         * Gets the "NumberOfEmployees" element
         */
        int getNumberOfEmployees();
        
        /**
         * Gets (as xml) the "NumberOfEmployees" element
         */
        org.apache.xmlbeans.XmlInt xgetNumberOfEmployees();
        
        /**
         * True if has "NumberOfEmployees" element
         */
        boolean isSetNumberOfEmployees();
        
        /**
         * Sets the "NumberOfEmployees" element
         */
        void setNumberOfEmployees(int numberOfEmployees);
        
        /**
         * Sets (as xml) the "NumberOfEmployees" element
         */
        void xsetNumberOfEmployees(org.apache.xmlbeans.XmlInt numberOfEmployees);
        
        /**
         * Unsets the "NumberOfEmployees" element
         */
        void unsetNumberOfEmployees();
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.EmployeeInfo newInstance() {
              return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.EmployeeInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.EmployeeInfo newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.EmployeeInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML ShareHoldersInfo(@).
     *
     * This is a complex type.
     */
    public interface ShareHoldersInfo extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ShareHoldersInfo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("shareholdersinfo6597elemtype");
        
        /**
         * Gets the "ShareOfWomenInEquity" element
         */
        int getShareOfWomenInEquity();
        
        /**
         * Gets (as xml) the "ShareOfWomenInEquity" element
         */
        org.apache.xmlbeans.XmlInt xgetShareOfWomenInEquity();
        
        /**
         * True if has "ShareOfWomenInEquity" element
         */
        boolean isSetShareOfWomenInEquity();
        
        /**
         * Sets the "ShareOfWomenInEquity" element
         */
        void setShareOfWomenInEquity(int shareOfWomenInEquity);
        
        /**
         * Sets (as xml) the "ShareOfWomenInEquity" element
         */
        void xsetShareOfWomenInEquity(org.apache.xmlbeans.XmlInt shareOfWomenInEquity);
        
        /**
         * Unsets the "ShareOfWomenInEquity" element
         */
        void unsetShareOfWomenInEquity();
        
        /**
         * Gets array of all "ShareHolder" elements
         */
        com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder[] getShareHolderArray();
        
        /**
         * Gets ith "ShareHolder" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder getShareHolderArray(int i);
        
        /**
         * Returns number of "ShareHolder" element
         */
        int sizeOfShareHolderArray();
        
        /**
         * Sets array of all "ShareHolder" element
         */
        void setShareHolderArray(com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder[] shareHolderArray);
        
        /**
         * Sets ith "ShareHolder" element
         */
        void setShareHolderArray(int i, com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder shareHolder);
        
        /**
         * Inserts and returns a new empty value (as xml) as the ith "ShareHolder" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder insertNewShareHolder(int i);
        
        /**
         * Appends and returns a new empty value (as xml) as the last "ShareHolder" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder addNewShareHolder();
        
        /**
         * Removes the ith "ShareHolder" element
         */
        void removeShareHolder(int i);
        
        /**
         * An XML ShareHolder(@).
         *
         * This is a complex type.
         */
        public interface ShareHolder extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ShareHolder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("shareholder7a70elemtype");
            
            /**
             * Gets the "PersonInfo" element
             */
            com.cibeg.www.esb.financial.objects.v6_0.party.PersonDataType getPersonInfo();
            
            /**
             * True if has "PersonInfo" element
             */
            boolean isSetPersonInfo();
            
            /**
             * Sets the "PersonInfo" element
             */
            void setPersonInfo(com.cibeg.www.esb.financial.objects.v6_0.party.PersonDataType personInfo);
            
            /**
             * Appends and returns a new empty "PersonInfo" element
             */
            com.cibeg.www.esb.financial.objects.v6_0.party.PersonDataType addNewPersonInfo();
            
            /**
             * Unsets the "PersonInfo" element
             */
            void unsetPersonInfo();
            
            /**
             * Gets the "PersonID" element
             */
            com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType getPersonID();
            
            /**
             * True if has "PersonID" element
             */
            boolean isSetPersonID();
            
            /**
             * Sets the "PersonID" element
             */
            void setPersonID(com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType personID);
            
            /**
             * Appends and returns a new empty "PersonID" element
             */
            com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType addNewPersonID();
            
            /**
             * Unsets the "PersonID" element
             */
            void unsetPersonID();
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder newInstance() {
                  return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo.ShareHolder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo newInstance() {
              return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.ShareHoldersInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML SizeInfo(@).
     *
     * This is a complex type.
     */
    public interface SizeInfo extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SizeInfo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("sizeinfoa0b0elemtype");
        
        /**
         * Gets the "TotalAssetsValue" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getTotalAssetsValue();
        
        /**
         * True if has "TotalAssetsValue" element
         */
        boolean isSetTotalAssetsValue();
        
        /**
         * Sets the "TotalAssetsValue" element
         */
        void setTotalAssetsValue(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType totalAssetsValue);
        
        /**
         * Appends and returns a new empty "TotalAssetsValue" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewTotalAssetsValue();
        
        /**
         * Unsets the "TotalAssetsValue" element
         */
        void unsetTotalAssetsValue();
        
        /**
         * Gets the "SalesVolumeAmount" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getSalesVolumeAmount();
        
        /**
         * True if has "SalesVolumeAmount" element
         */
        boolean isSetSalesVolumeAmount();
        
        /**
         * Sets the "SalesVolumeAmount" element
         */
        void setSalesVolumeAmount(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType salesVolumeAmount);
        
        /**
         * Appends and returns a new empty "SalesVolumeAmount" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewSalesVolumeAmount();
        
        /**
         * Unsets the "SalesVolumeAmount" element
         */
        void unsetSalesVolumeAmount();
        
        /**
         * Gets the "LastEvaluationDate" element
         */
        java.util.Calendar getLastEvaluationDate();
        
        /**
         * Gets (as xml) the "LastEvaluationDate" element
         */
        org.apache.xmlbeans.XmlDate xgetLastEvaluationDate();
        
        /**
         * True if has "LastEvaluationDate" element
         */
        boolean isSetLastEvaluationDate();
        
        /**
         * Sets the "LastEvaluationDate" element
         */
        void setLastEvaluationDate(java.util.Calendar lastEvaluationDate);
        
        /**
         * Sets (as xml) the "LastEvaluationDate" element
         */
        void xsetLastEvaluationDate(org.apache.xmlbeans.XmlDate lastEvaluationDate);
        
        /**
         * Unsets the "LastEvaluationDate" element
         */
        void unsetLastEvaluationDate();
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.SizeInfo newInstance() {
              return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.SizeInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.SizeInfo newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType.SizeInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.CompanyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
