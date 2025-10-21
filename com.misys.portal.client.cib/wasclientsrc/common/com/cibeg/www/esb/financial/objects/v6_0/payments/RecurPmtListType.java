/*
 * XML Type:  RecurPmtListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.payments;


/**
 * An XML RecurPmtListType(@http://www.cibeg.com/esb/financial/objects/v6.0/payments).
 *
 * This is a complex type.
 */
public interface RecurPmtListType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RecurPmtListType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("recurpmtlisttype854ctype");
    
    /**
     * Gets the "PartyIdent" element
     */
    java.lang.String getPartyIdent();
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.PartyIdentType xgetPartyIdent();
    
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
    void xsetPartyIdent(com.cibeg.www.esb.financial.objects.v6_0.commontypes.PartyIdentType partyIdent);
    
    /**
     * Unsets the "PartyIdent" element
     */
    void unsetPartyIdent();
    
    /**
     * Gets the "BeneficiaryName" element
     */
    java.lang.String getBeneficiaryName();
    
    /**
     * Gets (as xml) the "BeneficiaryName" element
     */
    org.apache.xmlbeans.XmlString xgetBeneficiaryName();
    
    /**
     * True if has "BeneficiaryName" element
     */
    boolean isSetBeneficiaryName();
    
    /**
     * Sets the "BeneficiaryName" element
     */
    void setBeneficiaryName(java.lang.String beneficiaryName);
    
    /**
     * Sets (as xml) the "BeneficiaryName" element
     */
    void xsetBeneficiaryName(org.apache.xmlbeans.XmlString beneficiaryName);
    
    /**
     * Unsets the "BeneficiaryName" element
     */
    void unsetBeneficiaryName();
    
    /**
     * Gets the "RecurPmtId" element
     */
    java.lang.String getRecurPmtId();
    
    /**
     * Gets (as xml) the "RecurPmtId" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetRecurPmtId();
    
    /**
     * Sets the "RecurPmtId" element
     */
    void setRecurPmtId(java.lang.String recurPmtId);
    
    /**
     * Sets (as xml) the "RecurPmtId" element
     */
    void xsetRecurPmtId(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type recurPmtId);
    
    /**
     * Gets the "RecurPmtType" element
     */
    java.lang.String getRecurPmtType();
    
    /**
     * Gets (as xml) the "RecurPmtType" element
     */
    org.apache.xmlbeans.XmlString xgetRecurPmtType();
    
    /**
     * True if has "RecurPmtType" element
     */
    boolean isSetRecurPmtType();
    
    /**
     * Sets the "RecurPmtType" element
     */
    void setRecurPmtType(java.lang.String recurPmtType);
    
    /**
     * Sets (as xml) the "RecurPmtType" element
     */
    void xsetRecurPmtType(org.apache.xmlbeans.XmlString recurPmtType);
    
    /**
     * Unsets the "RecurPmtType" element
     */
    void unsetRecurPmtType();
    
    /**
     * Gets the "RecurPmtInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.payments.TranferInfoType getRecurPmtInfo();
    
    /**
     * Sets the "RecurPmtInfo" element
     */
    void setRecurPmtInfo(com.cibeg.www.esb.financial.objects.v6_0.payments.TranferInfoType recurPmtInfo);
    
    /**
     * Appends and returns a new empty "RecurPmtInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.payments.TranferInfoType addNewRecurPmtInfo();
    
    /**
     * Gets the "FIData" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType getFIData();
    
    /**
     * True if has "FIData" element
     */
    boolean isSetFIData();
    
    /**
     * Sets the "FIData" element
     */
    void setFIData(com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType fiData);
    
    /**
     * Appends and returns a new empty "FIData" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType addNewFIData();
    
    /**
     * Unsets the "FIData" element
     */
    void unsetFIData();
    
    /**
     * Gets the "RecurModel" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.payments.RecurModelType getRecurModel();
    
    /**
     * Sets the "RecurModel" element
     */
    void setRecurModel(com.cibeg.www.esb.financial.objects.v6_0.payments.RecurModelType recurModel);
    
    /**
     * Appends and returns a new empty "RecurModel" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.payments.RecurModelType addNewRecurModel();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurPmtListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
