/*
 * XML Type:  RequestPartyMeasurementRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party;


/**
 * An XML RequestPartyMeasurementRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public interface RequestPartyMeasurementRequestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RequestPartyMeasurementRequestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("requestpartymeasurementrequesttype1029type");
    
    /**
     * Gets the "PartyIdent" element
     */
    java.lang.String getPartyIdent();
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    org.apache.xmlbeans.XmlString xgetPartyIdent();
    
    /**
     * True if has "PartyIdent" element
     */
    boolean isSetPartyIdent();
    
    /**
     * Sets the "PartyIdent" element
     */
    void setPartyIdent(java.lang.String partyIdent);
    
    /**
     * Sets (as xml) the "PartyIdent" element
     */
    void xsetPartyIdent(org.apache.xmlbeans.XmlString partyIdent);
    
    /**
     * Unsets the "PartyIdent" element
     */
    void unsetPartyIdent();
    
    /**
     * Gets the "PartySema" element
     */
    java.lang.String getPartySema();
    
    /**
     * Gets (as xml) the "PartySema" element
     */
    org.apache.xmlbeans.XmlString xgetPartySema();
    
    /**
     * True if has "PartySema" element
     */
    boolean isSetPartySema();
    
    /**
     * Sets the "PartySema" element
     */
    void setPartySema(java.lang.String partySema);
    
    /**
     * Sets (as xml) the "PartySema" element
     */
    void xsetPartySema(org.apache.xmlbeans.XmlString partySema);
    
    /**
     * Unsets the "PartySema" element
     */
    void unsetPartySema();
    
    /**
     * Gets the "LegalIdentifier" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType getLegalIdentifier();
    
    /**
     * True if has "LegalIdentifier" element
     */
    boolean isSetLegalIdentifier();
    
    /**
     * Sets the "LegalIdentifier" element
     */
    void setLegalIdentifier(com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType legalIdentifier);
    
    /**
     * Appends and returns a new empty "LegalIdentifier" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType addNewLegalIdentifier();
    
    /**
     * Unsets the "LegalIdentifier" element
     */
    void unsetLegalIdentifier();
    
    /**
     * Gets the "PartyInfoDetails" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails getPartyInfoDetails();
    
    /**
     * True if has "PartyInfoDetails" element
     */
    boolean isSetPartyInfoDetails();
    
    /**
     * Sets the "PartyInfoDetails" element
     */
    void setPartyInfoDetails(com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails partyInfoDetails);
    
    /**
     * Appends and returns a new empty "PartyInfoDetails" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails addNewPartyInfoDetails();
    
    /**
     * Unsets the "PartyInfoDetails" element
     */
    void unsetPartyInfoDetails();
    
    /**
     * Gets the "PartyWorkDetails" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyWorkDetails getPartyWorkDetails();
    
    /**
     * True if has "PartyWorkDetails" element
     */
    boolean isSetPartyWorkDetails();
    
    /**
     * Sets the "PartyWorkDetails" element
     */
    void setPartyWorkDetails(com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyWorkDetails partyWorkDetails);
    
    /**
     * Appends and returns a new empty "PartyWorkDetails" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyWorkDetails addNewPartyWorkDetails();
    
    /**
     * Unsets the "PartyWorkDetails" element
     */
    void unsetPartyWorkDetails();
    
    /**
     * Gets the "PartyAssets" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets getPartyAssets();
    
    /**
     * True if has "PartyAssets" element
     */
    boolean isSetPartyAssets();
    
    /**
     * Sets the "PartyAssets" element
     */
    void setPartyAssets(com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets partyAssets);
    
    /**
     * Appends and returns a new empty "PartyAssets" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets addNewPartyAssets();
    
    /**
     * Unsets the "PartyAssets" element
     */
    void unsetPartyAssets();
    
    /**
     * Gets the "PartyRiskData" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyRiskData getPartyRiskData();
    
    /**
     * True if has "PartyRiskData" element
     */
    boolean isSetPartyRiskData();
    
    /**
     * Sets the "PartyRiskData" element
     */
    void setPartyRiskData(com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyRiskData partyRiskData);
    
    /**
     * Appends and returns a new empty "PartyRiskData" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyRiskData addNewPartyRiskData();
    
    /**
     * Unsets the "PartyRiskData" element
     */
    void unsetPartyRiskData();
    
    /**
     * Gets the "RefNo" element
     */
    java.lang.String getRefNo();
    
    /**
     * Gets (as xml) the "RefNo" element
     */
    org.apache.xmlbeans.XmlString xgetRefNo();
    
    /**
     * True if has "RefNo" element
     */
    boolean isSetRefNo();
    
    /**
     * Sets the "RefNo" element
     */
    void setRefNo(java.lang.String refNo);
    
    /**
     * Sets (as xml) the "RefNo" element
     */
    void xsetRefNo(org.apache.xmlbeans.XmlString refNo);
    
    /**
     * Unsets the "RefNo" element
     */
    void unsetRefNo();
    
    /**
     * Gets the "NewToBank" element
     */
    boolean getNewToBank();
    
    /**
     * Gets (as xml) the "NewToBank" element
     */
    org.apache.xmlbeans.XmlBoolean xgetNewToBank();
    
    /**
     * True if has "NewToBank" element
     */
    boolean isSetNewToBank();
    
    /**
     * Sets the "NewToBank" element
     */
    void setNewToBank(boolean newToBank);
    
    /**
     * Sets (as xml) the "NewToBank" element
     */
    void xsetNewToBank(org.apache.xmlbeans.XmlBoolean newToBank);
    
    /**
     * Unsets the "NewToBank" element
     */
    void unsetNewToBank();
    
    /**
     * An XML PartyInfoDetails(@).
     *
     * This is a complex type.
     */
    public interface PartyInfoDetails extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PartyInfoDetails.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("partyinfodetailsea4felemtype");
        
        /**
         * Gets the "OpenDt" element
         */
        java.util.Calendar getOpenDt();
        
        /**
         * Gets (as xml) the "OpenDt" element
         */
        org.apache.xmlbeans.XmlDate xgetOpenDt();
        
        /**
         * True if has "OpenDt" element
         */
        boolean isSetOpenDt();
        
        /**
         * Sets the "OpenDt" element
         */
        void setOpenDt(java.util.Calendar openDt);
        
        /**
         * Sets (as xml) the "OpenDt" element
         */
        void xsetOpenDt(org.apache.xmlbeans.XmlDate openDt);
        
        /**
         * Unsets the "OpenDt" element
         */
        void unsetOpenDt();
        
        /**
         * Gets the "Phone" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType getPhone();
        
        /**
         * True if has "Phone" element
         */
        boolean isSetPhone();
        
        /**
         * Sets the "Phone" element
         */
        void setPhone(com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType phone);
        
        /**
         * Appends and returns a new empty "Phone" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType addNewPhone();
        
        /**
         * Unsets the "Phone" element
         */
        void unsetPhone();
        
        /**
         * Gets the "Residence" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails.Residence getResidence();
        
        /**
         * True if has "Residence" element
         */
        boolean isSetResidence();
        
        /**
         * Sets the "Residence" element
         */
        void setResidence(com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails.Residence residence);
        
        /**
         * Appends and returns a new empty "Residence" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails.Residence addNewResidence();
        
        /**
         * Unsets the "Residence" element
         */
        void unsetResidence();
        
        /**
         * Gets array of all "Nationality" elements
         */
        java.lang.String[] getNationalityArray();
        
        /**
         * Gets ith "Nationality" element
         */
        java.lang.String getNationalityArray(int i);
        
        /**
         * Gets (as xml) array of all "Nationality" elements
         */
        org.apache.xmlbeans.XmlString[] xgetNationalityArray();
        
        /**
         * Gets (as xml) ith "Nationality" element
         */
        org.apache.xmlbeans.XmlString xgetNationalityArray(int i);
        
        /**
         * Returns number of "Nationality" element
         */
        int sizeOfNationalityArray();
        
        /**
         * Sets array of all "Nationality" element
         */
        void setNationalityArray(java.lang.String[] nationalityArray);
        
        /**
         * Sets ith "Nationality" element
         */
        void setNationalityArray(int i, java.lang.String nationality);
        
        /**
         * Sets (as xml) array of all "Nationality" element
         */
        void xsetNationalityArray(org.apache.xmlbeans.XmlString[] nationalityArray);
        
        /**
         * Sets (as xml) ith "Nationality" element
         */
        void xsetNationalityArray(int i, org.apache.xmlbeans.XmlString nationality);
        
        /**
         * Inserts the value as the ith "Nationality" element
         */
        void insertNationality(int i, java.lang.String nationality);
        
        /**
         * Appends the value as the last "Nationality" element
         */
        void addNationality(java.lang.String nationality);
        
        /**
         * Inserts and returns a new empty value (as xml) as the ith "Nationality" element
         */
        org.apache.xmlbeans.XmlString insertNewNationality(int i);
        
        /**
         * Appends and returns a new empty value (as xml) as the last "Nationality" element
         */
        org.apache.xmlbeans.XmlString addNewNationality();
        
        /**
         * Removes the ith "Nationality" element
         */
        void removeNationality(int i);
        
        /**
         * Gets the "LastKYCUpdate" element
         */
        java.util.Calendar getLastKYCUpdate();
        
        /**
         * Gets (as xml) the "LastKYCUpdate" element
         */
        org.apache.xmlbeans.XmlDate xgetLastKYCUpdate();
        
        /**
         * True if has "LastKYCUpdate" element
         */
        boolean isSetLastKYCUpdate();
        
        /**
         * Sets the "LastKYCUpdate" element
         */
        void setLastKYCUpdate(java.util.Calendar lastKYCUpdate);
        
        /**
         * Sets (as xml) the "LastKYCUpdate" element
         */
        void xsetLastKYCUpdate(org.apache.xmlbeans.XmlDate lastKYCUpdate);
        
        /**
         * Unsets the "LastKYCUpdate" element
         */
        void unsetLastKYCUpdate();
        
        /**
         * Gets the "adverseMedia" element
         */
        java.lang.String getAdverseMedia();
        
        /**
         * Gets (as xml) the "adverseMedia" element
         */
        org.apache.xmlbeans.XmlString xgetAdverseMedia();
        
        /**
         * True if has "adverseMedia" element
         */
        boolean isSetAdverseMedia();
        
        /**
         * Sets the "adverseMedia" element
         */
        void setAdverseMedia(java.lang.String adverseMedia);
        
        /**
         * Sets (as xml) the "adverseMedia" element
         */
        void xsetAdverseMedia(org.apache.xmlbeans.XmlString adverseMedia);
        
        /**
         * Unsets the "adverseMedia" element
         */
        void unsetAdverseMedia();
        
        /**
         * Gets the "Sector" element
         */
        java.lang.String getSector();
        
        /**
         * Gets (as xml) the "Sector" element
         */
        org.apache.xmlbeans.XmlString xgetSector();
        
        /**
         * True if has "Sector" element
         */
        boolean isSetSector();
        
        /**
         * Sets the "Sector" element
         */
        void setSector(java.lang.String sector);
        
        /**
         * Sets (as xml) the "Sector" element
         */
        void xsetSector(org.apache.xmlbeans.XmlString sector);
        
        /**
         * Unsets the "Sector" element
         */
        void unsetSector();
        
        /**
         * Gets the "Industry" element
         */
        java.lang.String getIndustry();
        
        /**
         * Gets (as xml) the "Industry" element
         */
        org.apache.xmlbeans.XmlString xgetIndustry();
        
        /**
         * True if has "Industry" element
         */
        boolean isSetIndustry();
        
        /**
         * Sets the "Industry" element
         */
        void setIndustry(java.lang.String industry);
        
        /**
         * Sets (as xml) the "Industry" element
         */
        void xsetIndustry(org.apache.xmlbeans.XmlString industry);
        
        /**
         * Unsets the "Industry" element
         */
        void unsetIndustry();
        
        /**
         * Gets array of all "RelatedParty" elements
         */
        com.cibeg.www.esb.financial.objects.v6_0.party.RelatedPartyType[] getRelatedPartyArray();
        
        /**
         * Gets ith "RelatedParty" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.party.RelatedPartyType getRelatedPartyArray(int i);
        
        /**
         * Returns number of "RelatedParty" element
         */
        int sizeOfRelatedPartyArray();
        
        /**
         * Sets array of all "RelatedParty" element
         */
        void setRelatedPartyArray(com.cibeg.www.esb.financial.objects.v6_0.party.RelatedPartyType[] relatedPartyArray);
        
        /**
         * Sets ith "RelatedParty" element
         */
        void setRelatedPartyArray(int i, com.cibeg.www.esb.financial.objects.v6_0.party.RelatedPartyType relatedParty);
        
        /**
         * Inserts and returns a new empty value (as xml) as the ith "RelatedParty" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.party.RelatedPartyType insertNewRelatedParty(int i);
        
        /**
         * Appends and returns a new empty value (as xml) as the last "RelatedParty" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.party.RelatedPartyType addNewRelatedParty();
        
        /**
         * Removes the ith "RelatedParty" element
         */
        void removeRelatedParty(int i);
        
        /**
         * Gets the "ComplexOwner" element
         */
        java.lang.String getComplexOwner();
        
        /**
         * Gets (as xml) the "ComplexOwner" element
         */
        org.apache.xmlbeans.XmlString xgetComplexOwner();
        
        /**
         * True if has "ComplexOwner" element
         */
        boolean isSetComplexOwner();
        
        /**
         * Sets the "ComplexOwner" element
         */
        void setComplexOwner(java.lang.String complexOwner);
        
        /**
         * Sets (as xml) the "ComplexOwner" element
         */
        void xsetComplexOwner(org.apache.xmlbeans.XmlString complexOwner);
        
        /**
         * Unsets the "ComplexOwner" element
         */
        void unsetComplexOwner();
        
        /**
         * Gets the "PublicFigure" element
         */
        boolean getPublicFigure();
        
        /**
         * Gets (as xml) the "PublicFigure" element
         */
        org.apache.xmlbeans.XmlBoolean xgetPublicFigure();
        
        /**
         * True if has "PublicFigure" element
         */
        boolean isSetPublicFigure();
        
        /**
         * Sets the "PublicFigure" element
         */
        void setPublicFigure(boolean publicFigure);
        
        /**
         * Sets (as xml) the "PublicFigure" element
         */
        void xsetPublicFigure(org.apache.xmlbeans.XmlBoolean publicFigure);
        
        /**
         * Unsets the "PublicFigure" element
         */
        void unsetPublicFigure();
        
        /**
         * Gets the "FifthActivityCode" element
         */
        java.lang.String getFifthActivityCode();
        
        /**
         * Gets (as xml) the "FifthActivityCode" element
         */
        org.apache.xmlbeans.XmlString xgetFifthActivityCode();
        
        /**
         * True if has "FifthActivityCode" element
         */
        boolean isSetFifthActivityCode();
        
        /**
         * Sets the "FifthActivityCode" element
         */
        void setFifthActivityCode(java.lang.String fifthActivityCode);
        
        /**
         * Sets (as xml) the "FifthActivityCode" element
         */
        void xsetFifthActivityCode(org.apache.xmlbeans.XmlString fifthActivityCode);
        
        /**
         * Unsets the "FifthActivityCode" element
         */
        void unsetFifthActivityCode();
        
        /**
         * Gets the "AnotherCountryResidence" element
         */
        boolean getAnotherCountryResidence();
        
        /**
         * Gets (as xml) the "AnotherCountryResidence" element
         */
        org.apache.xmlbeans.XmlBoolean xgetAnotherCountryResidence();
        
        /**
         * True if has "AnotherCountryResidence" element
         */
        boolean isSetAnotherCountryResidence();
        
        /**
         * Sets the "AnotherCountryResidence" element
         */
        void setAnotherCountryResidence(boolean anotherCountryResidence);
        
        /**
         * Sets (as xml) the "AnotherCountryResidence" element
         */
        void xsetAnotherCountryResidence(org.apache.xmlbeans.XmlBoolean anotherCountryResidence);
        
        /**
         * Unsets the "AnotherCountryResidence" element
         */
        void unsetAnotherCountryResidence();
        
        /**
         * An XML Residence(@).
         *
         * This is a complex type.
         */
        public interface Residence extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Residence.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("residence8831elemtype");
            
            /**
             * Gets the "ResidenceCountry" element
             */
            java.lang.String getResidenceCountry();
            
            /**
             * Gets (as xml) the "ResidenceCountry" element
             */
            org.apache.xmlbeans.XmlString xgetResidenceCountry();
            
            /**
             * Sets the "ResidenceCountry" element
             */
            void setResidenceCountry(java.lang.String residenceCountry);
            
            /**
             * Sets (as xml) the "ResidenceCountry" element
             */
            void xsetResidenceCountry(org.apache.xmlbeans.XmlString residenceCountry);
            
            /**
             * Gets the "City" element
             */
            java.lang.String getCity();
            
            /**
             * Gets (as xml) the "City" element
             */
            org.apache.xmlbeans.XmlString xgetCity();
            
            /**
             * Sets the "City" element
             */
            void setCity(java.lang.String city);
            
            /**
             * Sets (as xml) the "City" element
             */
            void xsetCity(org.apache.xmlbeans.XmlString city);
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails.Residence newInstance() {
                  return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails.Residence) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails.Residence newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails.Residence) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails newInstance() {
              return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML PartyWorkDetails(@).
     *
     * This is a complex type.
     */
    public interface PartyWorkDetails extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PartyWorkDetails.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("partyworkdetails5bf2elemtype");
        
        /**
         * Gets the "Profession" element
         */
        java.lang.String getProfession();
        
        /**
         * Gets (as xml) the "Profession" element
         */
        org.apache.xmlbeans.XmlString xgetProfession();
        
        /**
         * True if has "Profession" element
         */
        boolean isSetProfession();
        
        /**
         * Sets the "Profession" element
         */
        void setProfession(java.lang.String profession);
        
        /**
         * Sets (as xml) the "Profession" element
         */
        void xsetProfession(org.apache.xmlbeans.XmlString profession);
        
        /**
         * Unsets the "Profession" element
         */
        void unsetProfession();
        
        /**
         * Gets the "Status" element
         */
        java.lang.String getStatus();
        
        /**
         * Gets (as xml) the "Status" element
         */
        org.apache.xmlbeans.XmlString xgetStatus();
        
        /**
         * True if has "Status" element
         */
        boolean isSetStatus();
        
        /**
         * Sets the "Status" element
         */
        void setStatus(java.lang.String status);
        
        /**
         * Sets (as xml) the "Status" element
         */
        void xsetStatus(org.apache.xmlbeans.XmlString status);
        
        /**
         * Unsets the "Status" element
         */
        void unsetStatus();
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyWorkDetails newInstance() {
              return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyWorkDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyWorkDetails newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyWorkDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML PartyAssets(@).
     *
     * This is a complex type.
     */
    public interface PartyAssets extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PartyAssets.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("partyassets72a4elemtype");
        
        /**
         * Gets the "TotalAUM" element
         */
        java.lang.String getTotalAUM();
        
        /**
         * Gets (as xml) the "TotalAUM" element
         */
        org.apache.xmlbeans.XmlString xgetTotalAUM();
        
        /**
         * True if has "TotalAUM" element
         */
        boolean isSetTotalAUM();
        
        /**
         * Sets the "TotalAUM" element
         */
        void setTotalAUM(java.lang.String totalAUM);
        
        /**
         * Sets (as xml) the "TotalAUM" element
         */
        void xsetTotalAUM(org.apache.xmlbeans.XmlString totalAUM);
        
        /**
         * Unsets the "TotalAUM" element
         */
        void unsetTotalAUM();
        
        /**
         * Gets the "ProductList" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets.ProductList getProductList();
        
        /**
         * True if has "ProductList" element
         */
        boolean isSetProductList();
        
        /**
         * Sets the "ProductList" element
         */
        void setProductList(com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets.ProductList productList);
        
        /**
         * Appends and returns a new empty "ProductList" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets.ProductList addNewProductList();
        
        /**
         * Unsets the "ProductList" element
         */
        void unsetProductList();
        
        /**
         * An XML ProductList(@).
         *
         * This is a complex type.
         */
        public interface ProductList extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProductList.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("productlistce3belemtype");
            
            /**
             * Gets array of all "Product" elements
             */
            java.lang.String[] getProductArray();
            
            /**
             * Gets ith "Product" element
             */
            java.lang.String getProductArray(int i);
            
            /**
             * Gets (as xml) array of all "Product" elements
             */
            org.apache.xmlbeans.XmlString[] xgetProductArray();
            
            /**
             * Gets (as xml) ith "Product" element
             */
            org.apache.xmlbeans.XmlString xgetProductArray(int i);
            
            /**
             * Returns number of "Product" element
             */
            int sizeOfProductArray();
            
            /**
             * Sets array of all "Product" element
             */
            void setProductArray(java.lang.String[] productArray);
            
            /**
             * Sets ith "Product" element
             */
            void setProductArray(int i, java.lang.String product);
            
            /**
             * Sets (as xml) array of all "Product" element
             */
            void xsetProductArray(org.apache.xmlbeans.XmlString[] productArray);
            
            /**
             * Sets (as xml) ith "Product" element
             */
            void xsetProductArray(int i, org.apache.xmlbeans.XmlString product);
            
            /**
             * Inserts the value as the ith "Product" element
             */
            void insertProduct(int i, java.lang.String product);
            
            /**
             * Appends the value as the last "Product" element
             */
            void addProduct(java.lang.String product);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "Product" element
             */
            org.apache.xmlbeans.XmlString insertNewProduct(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "Product" element
             */
            org.apache.xmlbeans.XmlString addNewProduct();
            
            /**
             * Removes the ith "Product" element
             */
            void removeProduct(int i);
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets.ProductList newInstance() {
                  return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets.ProductList) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets.ProductList newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets.ProductList) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets newInstance() {
              return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML PartyRiskData(@).
     *
     * This is a complex type.
     */
    public interface PartyRiskData extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PartyRiskData.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("partyriskdata28ceelemtype");
        
        /**
         * Gets the "BlackListed" element
         */
        boolean getBlackListed();
        
        /**
         * Gets (as xml) the "BlackListed" element
         */
        org.apache.xmlbeans.XmlBoolean xgetBlackListed();
        
        /**
         * True if has "BlackListed" element
         */
        boolean isSetBlackListed();
        
        /**
         * Sets the "BlackListed" element
         */
        void setBlackListed(boolean blackListed);
        
        /**
         * Sets (as xml) the "BlackListed" element
         */
        void xsetBlackListed(org.apache.xmlbeans.XmlBoolean blackListed);
        
        /**
         * Unsets the "BlackListed" element
         */
        void unsetBlackListed();
        
        /**
         * Gets the "EnforcmentHit" element
         */
        java.lang.String getEnforcmentHit();
        
        /**
         * Gets (as xml) the "EnforcmentHit" element
         */
        org.apache.xmlbeans.XmlString xgetEnforcmentHit();
        
        /**
         * True if has "EnforcmentHit" element
         */
        boolean isSetEnforcmentHit();
        
        /**
         * Sets the "EnforcmentHit" element
         */
        void setEnforcmentHit(java.lang.String enforcmentHit);
        
        /**
         * Sets (as xml) the "EnforcmentHit" element
         */
        void xsetEnforcmentHit(org.apache.xmlbeans.XmlString enforcmentHit);
        
        /**
         * Unsets the "EnforcmentHit" element
         */
        void unsetEnforcmentHit();
        
        /**
         * Gets the "NumSuspeciousAct" element
         */
        java.lang.String getNumSuspeciousAct();
        
        /**
         * Gets (as xml) the "NumSuspeciousAct" element
         */
        org.apache.xmlbeans.XmlString xgetNumSuspeciousAct();
        
        /**
         * True if has "NumSuspeciousAct" element
         */
        boolean isSetNumSuspeciousAct();
        
        /**
         * Sets the "NumSuspeciousAct" element
         */
        void setNumSuspeciousAct(java.lang.String numSuspeciousAct);
        
        /**
         * Sets (as xml) the "NumSuspeciousAct" element
         */
        void xsetNumSuspeciousAct(org.apache.xmlbeans.XmlString numSuspeciousAct);
        
        /**
         * Unsets the "NumSuspeciousAct" element
         */
        void unsetNumSuspeciousAct();
        
        /**
         * Gets the "RiskRating" element
         */
        java.lang.String getRiskRating();
        
        /**
         * Gets (as xml) the "RiskRating" element
         */
        org.apache.xmlbeans.XmlString xgetRiskRating();
        
        /**
         * True if has "RiskRating" element
         */
        boolean isSetRiskRating();
        
        /**
         * Sets the "RiskRating" element
         */
        void setRiskRating(java.lang.String riskRating);
        
        /**
         * Sets (as xml) the "RiskRating" element
         */
        void xsetRiskRating(org.apache.xmlbeans.XmlString riskRating);
        
        /**
         * Unsets the "RiskRating" element
         */
        void unsetRiskRating();
        
        /**
         * Gets the "PEP" element
         */
        java.lang.String getPEP();
        
        /**
         * Gets (as xml) the "PEP" element
         */
        org.apache.xmlbeans.XmlString xgetPEP();
        
        /**
         * True if has "PEP" element
         */
        boolean isSetPEP();
        
        /**
         * Sets the "PEP" element
         */
        void setPEP(java.lang.String pep);
        
        /**
         * Sets (as xml) the "PEP" element
         */
        void xsetPEP(org.apache.xmlbeans.XmlString pep);
        
        /**
         * Unsets the "PEP" element
         */
        void unsetPEP();
        
        /**
         * Gets the "Sanctioned" element
         */
        boolean getSanctioned();
        
        /**
         * Gets (as xml) the "Sanctioned" element
         */
        org.apache.xmlbeans.XmlBoolean xgetSanctioned();
        
        /**
         * True if has "Sanctioned" element
         */
        boolean isSetSanctioned();
        
        /**
         * Sets the "Sanctioned" element
         */
        void setSanctioned(boolean sanctioned);
        
        /**
         * Sets (as xml) the "Sanctioned" element
         */
        void xsetSanctioned(org.apache.xmlbeans.XmlBoolean sanctioned);
        
        /**
         * Unsets the "Sanctioned" element
         */
        void unsetSanctioned();
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyRiskData newInstance() {
              return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyRiskData) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyRiskData newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyRiskData) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
