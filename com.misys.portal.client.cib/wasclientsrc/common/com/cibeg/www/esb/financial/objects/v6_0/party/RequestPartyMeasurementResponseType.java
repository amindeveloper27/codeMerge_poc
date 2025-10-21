/*
 * XML Type:  RequestPartyMeasurementResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party;


/**
 * An XML RequestPartyMeasurementResponseType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public interface RequestPartyMeasurementResponseType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RequestPartyMeasurementResponseType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("requestpartymeasurementresponsetyped713type");
    
    /**
     * Gets the "PartyRiskInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo getPartyRiskInfo();
    
    /**
     * True if has "PartyRiskInfo" element
     */
    boolean isSetPartyRiskInfo();
    
    /**
     * Sets the "PartyRiskInfo" element
     */
    void setPartyRiskInfo(com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo partyRiskInfo);
    
    /**
     * Appends and returns a new empty "PartyRiskInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo addNewPartyRiskInfo();
    
    /**
     * Unsets the "PartyRiskInfo" element
     */
    void unsetPartyRiskInfo();
    
    /**
     * An XML PartyRiskInfo(@).
     *
     * This is a complex type.
     */
    public interface PartyRiskInfo extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PartyRiskInfo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("partyriskinfo3a12elemtype");
        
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
         * Gets the "NextKYCDate" element
         */
        java.util.Calendar getNextKYCDate();
        
        /**
         * Gets (as xml) the "NextKYCDate" element
         */
        org.apache.xmlbeans.XmlDate xgetNextKYCDate();
        
        /**
         * True if has "NextKYCDate" element
         */
        boolean isSetNextKYCDate();
        
        /**
         * Sets the "NextKYCDate" element
         */
        void setNextKYCDate(java.util.Calendar nextKYCDate);
        
        /**
         * Sets (as xml) the "NextKYCDate" element
         */
        void xsetNextKYCDate(org.apache.xmlbeans.XmlDate nextKYCDate);
        
        /**
         * Unsets the "NextKYCDate" element
         */
        void unsetNextKYCDate();
        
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
         * Gets the "RiskScore" element
         */
        java.lang.String getRiskScore();
        
        /**
         * Gets (as xml) the "RiskScore" element
         */
        org.apache.xmlbeans.XmlString xgetRiskScore();
        
        /**
         * True if has "RiskScore" element
         */
        boolean isSetRiskScore();
        
        /**
         * Sets the "RiskScore" element
         */
        void setRiskScore(java.lang.String riskScore);
        
        /**
         * Sets (as xml) the "RiskScore" element
         */
        void xsetRiskScore(org.apache.xmlbeans.XmlString riskScore);
        
        /**
         * Unsets the "RiskScore" element
         */
        void unsetRiskScore();
        
        /**
         * Gets array of all "RiskFactor" elements
         */
        com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor[] getRiskFactorArray();
        
        /**
         * Gets ith "RiskFactor" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor getRiskFactorArray(int i);
        
        /**
         * Returns number of "RiskFactor" element
         */
        int sizeOfRiskFactorArray();
        
        /**
         * Sets array of all "RiskFactor" element
         */
        void setRiskFactorArray(com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor[] riskFactorArray);
        
        /**
         * Sets ith "RiskFactor" element
         */
        void setRiskFactorArray(int i, com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor riskFactor);
        
        /**
         * Inserts and returns a new empty value (as xml) as the ith "RiskFactor" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor insertNewRiskFactor(int i);
        
        /**
         * Appends and returns a new empty value (as xml) as the last "RiskFactor" element
         */
        com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor addNewRiskFactor();
        
        /**
         * Removes the ith "RiskFactor" element
         */
        void removeRiskFactor(int i);
        
        /**
         * An XML RiskFactor(@).
         *
         * This is a complex type.
         */
        public interface RiskFactor extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RiskFactor.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("riskfactora8bcelemtype");
            
            /**
             * Gets the "FactorCode" element
             */
            java.lang.String getFactorCode();
            
            /**
             * Gets (as xml) the "FactorCode" element
             */
            org.apache.xmlbeans.XmlString xgetFactorCode();
            
            /**
             * True if has "FactorCode" element
             */
            boolean isSetFactorCode();
            
            /**
             * Sets the "FactorCode" element
             */
            void setFactorCode(java.lang.String factorCode);
            
            /**
             * Sets (as xml) the "FactorCode" element
             */
            void xsetFactorCode(org.apache.xmlbeans.XmlString factorCode);
            
            /**
             * Unsets the "FactorCode" element
             */
            void unsetFactorCode();
            
            /**
             * Gets the "Score" element
             */
            java.lang.String getScore();
            
            /**
             * Gets (as xml) the "Score" element
             */
            org.apache.xmlbeans.XmlString xgetScore();
            
            /**
             * True if has "Score" element
             */
            boolean isSetScore();
            
            /**
             * Sets the "Score" element
             */
            void setScore(java.lang.String score);
            
            /**
             * Sets (as xml) the "Score" element
             */
            void xsetScore(org.apache.xmlbeans.XmlString score);
            
            /**
             * Unsets the "Score" element
             */
            void unsetScore();
            
            /**
             * Gets the "Rating" element
             */
            java.lang.String getRating();
            
            /**
             * Gets (as xml) the "Rating" element
             */
            org.apache.xmlbeans.XmlString xgetRating();
            
            /**
             * True if has "Rating" element
             */
            boolean isSetRating();
            
            /**
             * Sets the "Rating" element
             */
            void setRating(java.lang.String rating);
            
            /**
             * Sets (as xml) the "Rating" element
             */
            void xsetRating(org.apache.xmlbeans.XmlString rating);
            
            /**
             * Unsets the "Rating" element
             */
            void unsetRating();
            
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
             * Gets the "FactorScale" element
             */
            java.lang.String getFactorScale();
            
            /**
             * Gets (as xml) the "FactorScale" element
             */
            org.apache.xmlbeans.XmlString xgetFactorScale();
            
            /**
             * True if has "FactorScale" element
             */
            boolean isSetFactorScale();
            
            /**
             * Sets the "FactorScale" element
             */
            void setFactorScale(java.lang.String factorScale);
            
            /**
             * Sets (as xml) the "FactorScale" element
             */
            void xsetFactorScale(org.apache.xmlbeans.XmlString factorScale);
            
            /**
             * Unsets the "FactorScale" element
             */
            void unsetFactorScale();
            
            /**
             * Gets the "FactorWeight" element
             */
            java.lang.String getFactorWeight();
            
            /**
             * Gets (as xml) the "FactorWeight" element
             */
            org.apache.xmlbeans.XmlString xgetFactorWeight();
            
            /**
             * True if has "FactorWeight" element
             */
            boolean isSetFactorWeight();
            
            /**
             * Sets the "FactorWeight" element
             */
            void setFactorWeight(java.lang.String factorWeight);
            
            /**
             * Sets (as xml) the "FactorWeight" element
             */
            void xsetFactorWeight(org.apache.xmlbeans.XmlString factorWeight);
            
            /**
             * Unsets the "FactorWeight" element
             */
            void unsetFactorWeight();
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor newInstance() {
                  return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo.RiskFactor) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo newInstance() {
              return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType.PartyRiskInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
