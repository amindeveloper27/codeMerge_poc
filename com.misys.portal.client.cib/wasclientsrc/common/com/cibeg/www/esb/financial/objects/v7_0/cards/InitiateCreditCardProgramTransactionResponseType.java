/*
 * XML Type:  InitiateCreditCardProgramTransactionResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards;


/**
 * An XML InitiateCreditCardProgramTransactionResponseType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public interface InitiateCreditCardProgramTransactionResponseType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitiateCreditCardProgramTransactionResponseType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("initiatecreditcardprogramtransactionresponsetypebfdatype");
    
    /**
     * Gets the "RefID" element
     */
    java.lang.String getRefID();
    
    /**
     * Gets (as xml) the "RefID" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC250Type xgetRefID();
    
    /**
     * True if has "RefID" element
     */
    boolean isSetRefID();
    
    /**
     * Sets the "RefID" element
     */
    void setRefID(java.lang.String refID);
    
    /**
     * Sets (as xml) the "RefID" element
     */
    void xsetRefID(com.cibeg.www.esb.common.v7_0.simpletypes.NC250Type refID);
    
    /**
     * Unsets the "RefID" element
     */
    void unsetRefID();
    
    /**
     * Gets the "ConfirmationID" element
     */
    java.lang.String getConfirmationID();
    
    /**
     * Gets (as xml) the "ConfirmationID" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetConfirmationID();
    
    /**
     * True if has "ConfirmationID" element
     */
    boolean isSetConfirmationID();
    
    /**
     * Sets the "ConfirmationID" element
     */
    void setConfirmationID(java.lang.String confirmationID);
    
    /**
     * Sets (as xml) the "ConfirmationID" element
     */
    void xsetConfirmationID(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type confirmationID);
    
    /**
     * Unsets the "ConfirmationID" element
     */
    void unsetConfirmationID();
    
    /**
     * Gets the "ModeFlag" element
     */
    java.lang.String getModeFlag();
    
    /**
     * Gets (as xml) the "ModeFlag" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetModeFlag();
    
    /**
     * True if has "ModeFlag" element
     */
    boolean isSetModeFlag();
    
    /**
     * Sets the "ModeFlag" element
     */
    void setModeFlag(java.lang.String modeFlag);
    
    /**
     * Sets (as xml) the "ModeFlag" element
     */
    void xsetModeFlag(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type modeFlag);
    
    /**
     * Unsets the "ModeFlag" element
     */
    void unsetModeFlag();
    
    /**
     * Gets the "EppBatchList" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList getEppBatchList();
    
    /**
     * True if has "EppBatchList" element
     */
    boolean isSetEppBatchList();
    
    /**
     * Sets the "EppBatchList" element
     */
    void setEppBatchList(com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList eppBatchList);
    
    /**
     * Appends and returns a new empty "EppBatchList" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.EppBatchList addNewEppBatchList();
    
    /**
     * Unsets the "EppBatchList" element
     */
    void unsetEppBatchList();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
