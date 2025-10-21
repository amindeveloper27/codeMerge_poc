/*
 * XML Type:  RetrievePartyRegistrationRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party;


/**
 * An XML RetrievePartyRegistrationRequestType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public interface RetrievePartyRegistrationRequestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RetrievePartyRegistrationRequestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("retrievepartyregistrationrequesttype806ctype");
    
    /**
     * Gets the "LegalSelKeys" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.LegalSelKeyTypes getLegalSelKeys();
    
    /**
     * True if has "LegalSelKeys" element
     */
    boolean isSetLegalSelKeys();
    
    /**
     * Sets the "LegalSelKeys" element
     */
    void setLegalSelKeys(com.cibeg.www.esb.financial.objects.v7_0.commontypes.LegalSelKeyTypes legalSelKeys);
    
    /**
     * Appends and returns a new empty "LegalSelKeys" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.LegalSelKeyTypes addNewLegalSelKeys();
    
    /**
     * Unsets the "LegalSelKeys" element
     */
    void unsetLegalSelKeys();
    
    /**
     * Gets the "AcctSelKeys" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.AcctSelKeysType getAcctSelKeys();
    
    /**
     * True if has "AcctSelKeys" element
     */
    boolean isSetAcctSelKeys();
    
    /**
     * Sets the "AcctSelKeys" element
     */
    void setAcctSelKeys(com.cibeg.www.esb.financial.objects.v7_0.party.AcctSelKeysType acctSelKeys);
    
    /**
     * Appends and returns a new empty "AcctSelKeys" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.AcctSelKeysType addNewAcctSelKeys();
    
    /**
     * Unsets the "AcctSelKeys" element
     */
    void unsetAcctSelKeys();
    
    /**
     * Gets the "PersonalSelKeys" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PersonalSelKeysType getPersonalSelKeys();
    
    /**
     * True if has "PersonalSelKeys" element
     */
    boolean isSetPersonalSelKeys();
    
    /**
     * Sets the "PersonalSelKeys" element
     */
    void setPersonalSelKeys(com.cibeg.www.esb.financial.objects.v7_0.party.PersonalSelKeysType personalSelKeys);
    
    /**
     * Appends and returns a new empty "PersonalSelKeys" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PersonalSelKeysType addNewPersonalSelKeys();
    
    /**
     * Unsets the "PersonalSelKeys" element
     */
    void unsetPersonalSelKeys();
    
    /**
     * Gets the "ContactSelKeys" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.ContactSelKeysType getContactSelKeys();
    
    /**
     * True if has "ContactSelKeys" element
     */
    boolean isSetContactSelKeys();
    
    /**
     * Sets the "ContactSelKeys" element
     */
    void setContactSelKeys(com.cibeg.www.esb.financial.objects.v7_0.party.ContactSelKeysType contactSelKeys);
    
    /**
     * Appends and returns a new empty "ContactSelKeys" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.ContactSelKeysType addNewContactSelKeys();
    
    /**
     * Unsets the "ContactSelKeys" element
     */
    void unsetContactSelKeys();
    
    /**
     * Gets the "PartyIdent" element
     */
    java.lang.String getPartyIdent();
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetPartyIdent();
    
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
    void xsetPartyIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type partyIdent);
    
    /**
     * Unsets the "PartyIdent" element
     */
    void unsetPartyIdent();
    
    /**
     * Gets the "PartyAction" element
     */
    java.lang.String getPartyAction();
    
    /**
     * Gets (as xml) the "PartyAction" element
     */
    com.cibeg.www.esb.common.v7_0.enums.PartyActionEnumType xgetPartyAction();
    
    /**
     * True if has "PartyAction" element
     */
    boolean isSetPartyAction();
    
    /**
     * Sets the "PartyAction" element
     */
    void setPartyAction(java.lang.String partyAction);
    
    /**
     * Sets (as xml) the "PartyAction" element
     */
    void xsetPartyAction(com.cibeg.www.esb.common.v7_0.enums.PartyActionEnumType partyAction);
    
    /**
     * Unsets the "PartyAction" element
     */
    void unsetPartyAction();
    
    /**
     * Gets the "Action" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType.Action.Enum getAction();
    
    /**
     * Gets (as xml) the "Action" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType.Action xgetAction();
    
    /**
     * True if has "Action" element
     */
    boolean isSetAction();
    
    /**
     * Sets the "Action" element
     */
    void setAction(com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType.Action.Enum action);
    
    /**
     * Sets (as xml) the "Action" element
     */
    void xsetAction(com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType.Action action);
    
    /**
     * Unsets the "Action" element
     */
    void unsetAction();
    
    /**
     * An XML Action(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType$Action.
     */
    public interface Action extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Action.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("action64caelemtype");
        
        org.apache.xmlbeans.StringEnumAbstractBase enumValue();
        void set(org.apache.xmlbeans.StringEnumAbstractBase e);
        
        static final Enum INDV = Enum.forString("INDV");
        static final Enum CORP = Enum.forString("CORP");
        
        static final int INT_INDV = Enum.INT_INDV;
        static final int INT_CORP = Enum.INT_CORP;
        
        /**
         * Enumeration value class for com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType$Action.
         * These enum values can be used as follows:
         * <pre>
         * enum.toString(); // returns the string value of the enum
         * enum.intValue(); // returns an int value, useful for switches
         * // e.g., case Enum.INT_INDV
         * Enum.forString(s); // returns the enum value for a string
         * Enum.forInt(i); // returns the enum value for an int
         * </pre>
         * Enumeration objects are immutable singleton objects that
         * can be compared using == object equality. They have no
         * public constructor. See the constants defined within this
         * class for all the valid values.
         */
        static final class Enum extends org.apache.xmlbeans.StringEnumAbstractBase
        {
            /**
             * Returns the enum value for a string, or null if none.
             */
            public static Enum forString(java.lang.String s)
                { return (Enum)table.forString(s); }
            /**
             * Returns the enum value corresponding to an int, or null if none.
             */
            public static Enum forInt(int i)
                { return (Enum)table.forInt(i); }
            
            private Enum(java.lang.String s, int i)
                { super(s, i); }
            
            static final int INT_INDV = 1;
            static final int INT_CORP = 2;
            
            public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
                new org.apache.xmlbeans.StringEnumAbstractBase.Table
            (
                new Enum[]
                {
                    new Enum("INDV", INT_INDV),
                    new Enum("CORP", INT_CORP),
                }
            );
            private static final long serialVersionUID = 1L;
            private java.lang.Object readResolve() { return forInt(intValue()); } 
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType.Action newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType.Action) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType.Action newInstance() {
              return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType.Action) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType.Action newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType.Action) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
