/*
 * XML Type:  CardCredntials
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment;


/**
 * An XML CardCredntials(@http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment).
 *
 * This is a complex type.
 */
public interface CardCredntials extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CardCredntials.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("cardcredntials109dtype");
    
    /**
     * Gets the "CardSelKey" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType getCardSelKey();
    
    /**
     * Sets the "CardSelKey" element
     */
    void setCardSelKey(com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType cardSelKey);
    
    /**
     * Appends and returns a new empty "CardSelKey" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType addNewCardSelKey();
    
    /**
     * Gets the "SendSMSFlag" element
     */
    boolean getSendSMSFlag();
    
    /**
     * Gets (as xml) the "SendSMSFlag" element
     */
    org.apache.xmlbeans.XmlBoolean xgetSendSMSFlag();
    
    /**
     * Sets the "SendSMSFlag" element
     */
    void setSendSMSFlag(boolean sendSMSFlag);
    
    /**
     * Sets (as xml) the "SendSMSFlag" element
     */
    void xsetSendSMSFlag(org.apache.xmlbeans.XmlBoolean sendSMSFlag);
    
    /**
     * Gets the "Pin" element
     */
    java.lang.String getPin();
    
    /**
     * Gets (as xml) the "Pin" element
     */
    org.apache.xmlbeans.XmlString xgetPin();
    
    /**
     * Sets the "Pin" element
     */
    void setPin(java.lang.String pin);
    
    /**
     * Sets (as xml) the "Pin" element
     */
    void xsetPin(org.apache.xmlbeans.XmlString pin);
    
    /**
     * Gets the "Action" element
     */
    com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials.Action.Enum getAction();
    
    /**
     * Gets (as xml) the "Action" element
     */
    com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials.Action xgetAction();
    
    /**
     * Sets the "Action" element
     */
    void setAction(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials.Action.Enum action);
    
    /**
     * Sets (as xml) the "Action" element
     */
    void xsetAction(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials.Action action);
    
    /**
     * An XML Action(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials$Action.
     */
    public interface Action extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Action.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("action3affelemtype");
        
        org.apache.xmlbeans.StringEnumAbstractBase enumValue();
        void set(org.apache.xmlbeans.StringEnumAbstractBase e);
        
        static final Enum PIN_SETUP = Enum.forString("PINSetup");
        static final Enum CARD_VERIFICATION = Enum.forString("CardVerification");
        static final Enum PIN_RESET = Enum.forString("PINReset");
        
        static final int INT_PIN_SETUP = Enum.INT_PIN_SETUP;
        static final int INT_CARD_VERIFICATION = Enum.INT_CARD_VERIFICATION;
        static final int INT_PIN_RESET = Enum.INT_PIN_RESET;
        
        /**
         * Enumeration value class for com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials$Action.
         * These enum values can be used as follows:
         * <pre>
         * enum.toString(); // returns the string value of the enum
         * enum.intValue(); // returns an int value, useful for switches
         * // e.g., case Enum.INT_PIN_SETUP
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
            
            static final int INT_PIN_SETUP = 1;
            static final int INT_CARD_VERIFICATION = 2;
            static final int INT_PIN_RESET = 3;
            
            public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
                new org.apache.xmlbeans.StringEnumAbstractBase.Table
            (
                new Enum[]
                {
                    new Enum("PINSetup", INT_PIN_SETUP),
                    new Enum("CardVerification", INT_CARD_VERIFICATION),
                    new Enum("PINReset", INT_PIN_RESET),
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
            public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials.Action newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials.Action) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials.Action newInstance() {
              return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials.Action) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials.Action newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials.Action) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials newInstance() {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
