/*
 * XML Type:  RetrieveCustomerCreditRatingMeasurementResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.creditrating;


/**
 * An XML RetrieveCustomerCreditRatingMeasurementResponseType(@http://www.cibeg.com/esb/financial/objects/v7.0/creditrating).
 *
 * This is a complex type.
 */
public interface RetrieveCustomerCreditRatingMeasurementResponseType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RetrieveCustomerCreditRatingMeasurementResponseType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("retrievecustomercreditratingmeasurementresponsetype5821type");
    
    /**
     * Gets the "ReqTicketId" element
     */
    java.lang.String getReqTicketId();
    
    /**
     * Gets (as xml) the "ReqTicketId" element
     */
    org.apache.xmlbeans.XmlString xgetReqTicketId();
    
    /**
     * True if has "ReqTicketId" element
     */
    boolean isSetReqTicketId();
    
    /**
     * Sets the "ReqTicketId" element
     */
    void setReqTicketId(java.lang.String reqTicketId);
    
    /**
     * Sets (as xml) the "ReqTicketId" element
     */
    void xsetReqTicketId(org.apache.xmlbeans.XmlString reqTicketId);
    
    /**
     * Unsets the "ReqTicketId" element
     */
    void unsetReqTicketId();
    
    /**
     * Gets the "RepOrderDt" element
     */
    java.lang.String getRepOrderDt();
    
    /**
     * Gets (as xml) the "RepOrderDt" element
     */
    org.apache.xmlbeans.XmlString xgetRepOrderDt();
    
    /**
     * True if has "RepOrderDt" element
     */
    boolean isSetRepOrderDt();
    
    /**
     * Sets the "RepOrderDt" element
     */
    void setRepOrderDt(java.lang.String repOrderDt);
    
    /**
     * Sets (as xml) the "RepOrderDt" element
     */
    void xsetRepOrderDt(org.apache.xmlbeans.XmlString repOrderDt);
    
    /**
     * Unsets the "RepOrderDt" element
     */
    void unsetRepOrderDt();
    
    /**
     * Gets the "MatchedRecords" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.creditrating.MatchedRecordsType getMatchedRecords();
    
    /**
     * True if has "MatchedRecords" element
     */
    boolean isSetMatchedRecords();
    
    /**
     * Sets the "MatchedRecords" element
     */
    void setMatchedRecords(com.cibeg.www.esb.financial.objects.v7_0.creditrating.MatchedRecordsType matchedRecords);
    
    /**
     * Appends and returns a new empty "MatchedRecords" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.creditrating.MatchedRecordsType addNewMatchedRecords();
    
    /**
     * Unsets the "MatchedRecords" element
     */
    void unsetMatchedRecords();
    
    /**
     * Gets the "SearchDetails" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.creditrating.SearchDetailsType getSearchDetails();
    
    /**
     * True if has "SearchDetails" element
     */
    boolean isSetSearchDetails();
    
    /**
     * Sets the "SearchDetails" element
     */
    void setSearchDetails(com.cibeg.www.esb.financial.objects.v7_0.creditrating.SearchDetailsType searchDetails);
    
    /**
     * Appends and returns a new empty "SearchDetails" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.creditrating.SearchDetailsType addNewSearchDetails();
    
    /**
     * Unsets the "SearchDetails" element
     */
    void unsetSearchDetails();
    
    /**
     * Gets the "CustomerDetails" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerDetailsType getCustomerDetails();
    
    /**
     * True if has "CustomerDetails" element
     */
    boolean isSetCustomerDetails();
    
    /**
     * Sets the "CustomerDetails" element
     */
    void setCustomerDetails(com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerDetailsType customerDetails);
    
    /**
     * Appends and returns a new empty "CustomerDetails" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerDetailsType addNewCustomerDetails();
    
    /**
     * Unsets the "CustomerDetails" element
     */
    void unsetCustomerDetails();
    
    /**
     * Gets the "InqDetails" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.creditrating.InqDetailsListType getInqDetails();
    
    /**
     * True if has "InqDetails" element
     */
    boolean isSetInqDetails();
    
    /**
     * Sets the "InqDetails" element
     */
    void setInqDetails(com.cibeg.www.esb.financial.objects.v7_0.creditrating.InqDetailsListType inqDetails);
    
    /**
     * Appends and returns a new empty "InqDetails" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.creditrating.InqDetailsListType addNewInqDetails();
    
    /**
     * Unsets the "InqDetails" element
     */
    void unsetInqDetails();
    
    /**
     * Gets the "CustomerCreditSummary" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditSummaryType getCustomerCreditSummary();
    
    /**
     * True if has "CustomerCreditSummary" element
     */
    boolean isSetCustomerCreditSummary();
    
    /**
     * Sets the "CustomerCreditSummary" element
     */
    void setCustomerCreditSummary(com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditSummaryType customerCreditSummary);
    
    /**
     * Appends and returns a new empty "CustomerCreditSummary" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditSummaryType addNewCustomerCreditSummary();
    
    /**
     * Unsets the "CustomerCreditSummary" element
     */
    void unsetCustomerCreditSummary();
    
    /**
     * Gets the "CustomerCreditFacilityList" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.creditrating.CreditDetailsListType getCustomerCreditFacilityList();
    
    /**
     * True if has "CustomerCreditFacilityList" element
     */
    boolean isSetCustomerCreditFacilityList();
    
    /**
     * Sets the "CustomerCreditFacilityList" element
     */
    void setCustomerCreditFacilityList(com.cibeg.www.esb.financial.objects.v7_0.creditrating.CreditDetailsListType customerCreditFacilityList);
    
    /**
     * Appends and returns a new empty "CustomerCreditFacilityList" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.creditrating.CreditDetailsListType addNewCustomerCreditFacilityList();
    
    /**
     * Unsets the "CustomerCreditFacilityList" element
     */
    void unsetCustomerCreditFacilityList();
    
    /**
     * Gets the "CustomerClosedAccountsList" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerClosedAccountsListType getCustomerClosedAccountsList();
    
    /**
     * True if has "CustomerClosedAccountsList" element
     */
    boolean isSetCustomerClosedAccountsList();
    
    /**
     * Sets the "CustomerClosedAccountsList" element
     */
    void setCustomerClosedAccountsList(com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerClosedAccountsListType customerClosedAccountsList);
    
    /**
     * Appends and returns a new empty "CustomerClosedAccountsList" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerClosedAccountsListType addNewCustomerClosedAccountsList();
    
    /**
     * Unsets the "CustomerClosedAccountsList" element
     */
    void unsetCustomerClosedAccountsList();
    
    /**
     * Gets the "CustomerFacilitySummaryList" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerFacilitySummaryList getCustomerFacilitySummaryList();
    
    /**
     * True if has "CustomerFacilitySummaryList" element
     */
    boolean isSetCustomerFacilitySummaryList();
    
    /**
     * Sets the "CustomerFacilitySummaryList" element
     */
    void setCustomerFacilitySummaryList(com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerFacilitySummaryList customerFacilitySummaryList);
    
    /**
     * Appends and returns a new empty "CustomerFacilitySummaryList" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerFacilitySummaryList addNewCustomerFacilitySummaryList();
    
    /**
     * Unsets the "CustomerFacilitySummaryList" element
     */
    void unsetCustomerFacilitySummaryList();
    
    /**
     * Gets the "CustomerNegativeList" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerNegativeListType getCustomerNegativeList();
    
    /**
     * True if has "CustomerNegativeList" element
     */
    boolean isSetCustomerNegativeList();
    
    /**
     * Sets the "CustomerNegativeList" element
     */
    void setCustomerNegativeList(com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerNegativeListType customerNegativeList);
    
    /**
     * Appends and returns a new empty "CustomerNegativeList" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerNegativeListType addNewCustomerNegativeList();
    
    /**
     * Unsets the "CustomerNegativeList" element
     */
    void unsetCustomerNegativeList();
    
    /**
     * Gets the "CustomerLegalActionList" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionListType getCustomerLegalActionList();
    
    /**
     * True if has "CustomerLegalActionList" element
     */
    boolean isSetCustomerLegalActionList();
    
    /**
     * Sets the "CustomerLegalActionList" element
     */
    void setCustomerLegalActionList(com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionListType customerLegalActionList);
    
    /**
     * Appends and returns a new empty "CustomerLegalActionList" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionListType addNewCustomerLegalActionList();
    
    /**
     * Unsets the "CustomerLegalActionList" element
     */
    void unsetCustomerLegalActionList();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
