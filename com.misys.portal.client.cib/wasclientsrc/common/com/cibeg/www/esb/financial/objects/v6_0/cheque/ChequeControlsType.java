/*
 * XML Type:  ChequeControlsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cheque
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cheque;


/**
 * An XML ChequeControlsType(@http://www.cibeg.com/esb/financial/objects/v6.0/cheque).
 *
 * This is a complex type.
 */
public interface ChequeControlsType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ChequeControlsType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE310AE07A2EC5AF4821E2391BCDFECB1").resolveHandle("chequecontrolstype4451type");
    
    /**
     * Gets the "AUTH_FLAG" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType.AUTHFLAG.Enum getAUTHFLAG();
    
    /**
     * Gets (as xml) the "AUTH_FLAG" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType.AUTHFLAG xgetAUTHFLAG();
    
    /**
     * True if has "AUTH_FLAG" element
     */
    boolean isSetAUTHFLAG();
    
    /**
     * Sets the "AUTH_FLAG" element
     */
    void setAUTHFLAG(com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType.AUTHFLAG.Enum authflag);
    
    /**
     * Sets (as xml) the "AUTH_FLAG" element
     */
    void xsetAUTHFLAG(com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType.AUTHFLAG authflag);
    
    /**
     * Unsets the "AUTH_FLAG" element
     */
    void unsetAUTHFLAG();
    
    /**
     * Gets the "GTS_CONTROL" element
     */
    boolean getGTSCONTROL();
    
    /**
     * Gets (as xml) the "GTS_CONTROL" element
     */
    org.apache.xmlbeans.XmlBoolean xgetGTSCONTROL();
    
    /**
     * True if has "GTS_CONTROL" element
     */
    boolean isSetGTSCONTROL();
    
    /**
     * Sets the "GTS_CONTROL" element
     */
    void setGTSCONTROL(boolean gtscontrol);
    
    /**
     * Sets (as xml) the "GTS_CONTROL" element
     */
    void xsetGTSCONTROL(org.apache.xmlbeans.XmlBoolean gtscontrol);
    
    /**
     * Unsets the "GTS_CONTROL" element
     */
    void unsetGTSCONTROL();
    
    /**
     * Gets the "FUNCTIONID" element
     */
    boolean getFUNCTIONID();
    
    /**
     * Gets (as xml) the "FUNCTIONID" element
     */
    org.apache.xmlbeans.XmlBoolean xgetFUNCTIONID();
    
    /**
     * True if has "FUNCTIONID" element
     */
    boolean isSetFUNCTIONID();
    
    /**
     * Sets the "FUNCTIONID" element
     */
    void setFUNCTIONID(boolean functionid);
    
    /**
     * Sets (as xml) the "FUNCTIONID" element
     */
    void xsetFUNCTIONID(org.apache.xmlbeans.XmlBoolean functionid);
    
    /**
     * Unsets the "FUNCTIONID" element
     */
    void unsetFUNCTIONID();
    
    /**
     * An XML AUTH_FLAG(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType$AUTHFLAG.
     */
    public interface AUTHFLAG extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AUTHFLAG.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE310AE07A2EC5AF4821E2391BCDFECB1").resolveHandle("authflag07f0elemtype");
        
        org.apache.xmlbeans.StringEnumAbstractBase enumValue();
        void set(org.apache.xmlbeans.StringEnumAbstractBase e);
        
        static final Enum X_0 = Enum.forString("0");
        static final Enum X_1 = Enum.forString("1");
        static final Enum X_2 = Enum.forString("2");
        
        static final int INT_X_0 = Enum.INT_X_0;
        static final int INT_X_1 = Enum.INT_X_1;
        static final int INT_X_2 = Enum.INT_X_2;
        
        /**
         * Enumeration value class for com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType$AUTHFLAG.
         * These enum values can be used as follows:
         * <pre>
         * enum.toString(); // returns the string value of the enum
         * enum.intValue(); // returns an int value, useful for switches
         * // e.g., case Enum.INT_X_0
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
            
            static final int INT_X_0 = 1;
            static final int INT_X_1 = 2;
            static final int INT_X_2 = 3;
            
            public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
                new org.apache.xmlbeans.StringEnumAbstractBase.Table
            (
                new Enum[]
                {
                    new Enum("0", INT_X_0),
                    new Enum("1", INT_X_1),
                    new Enum("2", INT_X_2),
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
            public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType.AUTHFLAG newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType.AUTHFLAG) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType.AUTHFLAG newInstance() {
              return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType.AUTHFLAG) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType.AUTHFLAG newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType.AUTHFLAG) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeControlsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
