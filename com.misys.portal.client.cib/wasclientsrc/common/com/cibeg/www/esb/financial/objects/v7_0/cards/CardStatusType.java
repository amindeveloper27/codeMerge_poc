/*
 * XML Type:  CardStatusType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards;


/**
 * An XML CardStatusType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public interface CardStatusType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CardStatusType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("cardstatustype8e1ftype");
    
    /**
     * Gets the "CardStatusCode" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusCode.Enum getCardStatusCode();
    
    /**
     * Gets (as xml) the "CardStatusCode" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusCode xgetCardStatusCode();
    
    /**
     * True if has "CardStatusCode" element
     */
    boolean isSetCardStatusCode();
    
    /**
     * Sets the "CardStatusCode" element
     */
    void setCardStatusCode(com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusCode.Enum cardStatusCode);
    
    /**
     * Sets (as xml) the "CardStatusCode" element
     */
    void xsetCardStatusCode(com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusCode cardStatusCode);
    
    /**
     * Unsets the "CardStatusCode" element
     */
    void unsetCardStatusCode();
    
    /**
     * Gets the "StatusDesc" element
     */
    java.lang.String getStatusDesc();
    
    /**
     * Gets (as xml) the "StatusDesc" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.C255Type xgetStatusDesc();
    
    /**
     * True if has "StatusDesc" element
     */
    boolean isSetStatusDesc();
    
    /**
     * Sets the "StatusDesc" element
     */
    void setStatusDesc(java.lang.String statusDesc);
    
    /**
     * Sets (as xml) the "StatusDesc" element
     */
    void xsetStatusDesc(com.cibeg.www.esb.common.v7_0.simpletypes.C255Type statusDesc);
    
    /**
     * Unsets the "StatusDesc" element
     */
    void unsetStatusDesc();
    
    /**
     * Gets the "EffDt" element
     */
    java.util.Calendar getEffDt();
    
    /**
     * Gets (as xml) the "EffDt" element
     */
    org.apache.xmlbeans.XmlDateTime xgetEffDt();
    
    /**
     * True if has "EffDt" element
     */
    boolean isSetEffDt();
    
    /**
     * Sets the "EffDt" element
     */
    void setEffDt(java.util.Calendar effDt);
    
    /**
     * Sets (as xml) the "EffDt" element
     */
    void xsetEffDt(org.apache.xmlbeans.XmlDateTime effDt);
    
    /**
     * Unsets the "EffDt" element
     */
    void unsetEffDt();
    
    /**
     * Gets the "ApprovalIdent" element
     */
    java.lang.String getApprovalIdent();
    
    /**
     * Gets (as xml) the "ApprovalIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetApprovalIdent();
    
    /**
     * True if has "ApprovalIdent" element
     */
    boolean isSetApprovalIdent();
    
    /**
     * Sets the "ApprovalIdent" element
     */
    void setApprovalIdent(java.lang.String approvalIdent);
    
    /**
     * Sets (as xml) the "ApprovalIdent" element
     */
    void xsetApprovalIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type approvalIdent);
    
    /**
     * Unsets the "ApprovalIdent" element
     */
    void unsetApprovalIdent();
    
    /**
     * Gets the "StatusModBy" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.StatusModBy.Enum getStatusModBy();
    
    /**
     * Gets (as xml) the "StatusModBy" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.StatusModBy xgetStatusModBy();
    
    /**
     * True if has "StatusModBy" element
     */
    boolean isSetStatusModBy();
    
    /**
     * Sets the "StatusModBy" element
     */
    void setStatusModBy(com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.StatusModBy.Enum statusModBy);
    
    /**
     * Sets (as xml) the "StatusModBy" element
     */
    void xsetStatusModBy(com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.StatusModBy statusModBy);
    
    /**
     * Unsets the "StatusModBy" element
     */
    void unsetStatusModBy();
    
    /**
     * Gets the "CardStatusAction" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusAction.Enum getCardStatusAction();
    
    /**
     * Gets (as xml) the "CardStatusAction" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusAction xgetCardStatusAction();
    
    /**
     * True if has "CardStatusAction" element
     */
    boolean isSetCardStatusAction();
    
    /**
     * Sets the "CardStatusAction" element
     */
    void setCardStatusAction(com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusAction.Enum cardStatusAction);
    
    /**
     * Sets (as xml) the "CardStatusAction" element
     */
    void xsetCardStatusAction(com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusAction cardStatusAction);
    
    /**
     * Unsets the "CardStatusAction" element
     */
    void unsetCardStatusAction();
    
    /**
     * Gets the "StatusReason" element
     */
    java.lang.String getStatusReason();
    
    /**
     * Gets (as xml) the "StatusReason" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.C80Type xgetStatusReason();
    
    /**
     * True if has "StatusReason" element
     */
    boolean isSetStatusReason();
    
    /**
     * Sets the "StatusReason" element
     */
    void setStatusReason(java.lang.String statusReason);
    
    /**
     * Sets (as xml) the "StatusReason" element
     */
    void xsetStatusReason(com.cibeg.www.esb.common.v7_0.simpletypes.C80Type statusReason);
    
    /**
     * Unsets the "StatusReason" element
     */
    void unsetStatusReason();
    
    /**
     * An XML CardStatusCode(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType$CardStatusCode.
     */
    public interface CardStatusCode extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CardStatusCode.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("cardstatuscode94e4elemtype");
        
        org.apache.xmlbeans.StringEnumAbstractBase enumValue();
        void set(org.apache.xmlbeans.StringEnumAbstractBase e);
        
        static final Enum VALID = Enum.forString("Valid");
        static final Enum DELETED = Enum.forString("Deleted");
        
        static final int INT_VALID = Enum.INT_VALID;
        static final int INT_DELETED = Enum.INT_DELETED;
        
        /**
         * Enumeration value class for com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType$CardStatusCode.
         * These enum values can be used as follows:
         * <pre>
         * enum.toString(); // returns the string value of the enum
         * enum.intValue(); // returns an int value, useful for switches
         * // e.g., case Enum.INT_VALID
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
            
            static final int INT_VALID = 1;
            static final int INT_DELETED = 2;
            
            public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
                new org.apache.xmlbeans.StringEnumAbstractBase.Table
            (
                new Enum[]
                {
                    new Enum("Valid", INT_VALID),
                    new Enum("Deleted", INT_DELETED),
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
            public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusCode newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusCode) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusCode newInstance() {
              return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusCode newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML StatusModBy(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType$StatusModBy.
     */
    public interface StatusModBy extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(StatusModBy.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("statusmodbyc63celemtype");
        
        org.apache.xmlbeans.StringEnumAbstractBase enumValue();
        void set(org.apache.xmlbeans.StringEnumAbstractBase e);
        
        static final Enum BPP = Enum.forString("BPP");
        static final Enum BPPSR = Enum.forString("BPPSR");
        static final Enum BSP = Enum.forString("BSP");
        static final Enum BSPSR = Enum.forString("BSPSR");
        static final Enum CPP = Enum.forString("CPP");
        static final Enum CPPSR = Enum.forString("CPPSR");
        static final Enum CSP = Enum.forString("CSP");
        static final Enum CSPSR = Enum.forString("CSPSR");
        static final Enum CUSTOMER = Enum.forString("Customer");
        static final Enum FI = Enum.forString("FI");
        static final Enum PSP = Enum.forString("PSP");
        
        static final int INT_BPP = Enum.INT_BPP;
        static final int INT_BPPSR = Enum.INT_BPPSR;
        static final int INT_BSP = Enum.INT_BSP;
        static final int INT_BSPSR = Enum.INT_BSPSR;
        static final int INT_CPP = Enum.INT_CPP;
        static final int INT_CPPSR = Enum.INT_CPPSR;
        static final int INT_CSP = Enum.INT_CSP;
        static final int INT_CSPSR = Enum.INT_CSPSR;
        static final int INT_CUSTOMER = Enum.INT_CUSTOMER;
        static final int INT_FI = Enum.INT_FI;
        static final int INT_PSP = Enum.INT_PSP;
        
        /**
         * Enumeration value class for com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType$StatusModBy.
         * These enum values can be used as follows:
         * <pre>
         * enum.toString(); // returns the string value of the enum
         * enum.intValue(); // returns an int value, useful for switches
         * // e.g., case Enum.INT_BPP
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
            
            static final int INT_BPP = 1;
            static final int INT_BPPSR = 2;
            static final int INT_BSP = 3;
            static final int INT_BSPSR = 4;
            static final int INT_CPP = 5;
            static final int INT_CPPSR = 6;
            static final int INT_CSP = 7;
            static final int INT_CSPSR = 8;
            static final int INT_CUSTOMER = 9;
            static final int INT_FI = 10;
            static final int INT_PSP = 11;
            
            public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
                new org.apache.xmlbeans.StringEnumAbstractBase.Table
            (
                new Enum[]
                {
                    new Enum("BPP", INT_BPP),
                    new Enum("BPPSR", INT_BPPSR),
                    new Enum("BSP", INT_BSP),
                    new Enum("BSPSR", INT_BSPSR),
                    new Enum("CPP", INT_CPP),
                    new Enum("CPPSR", INT_CPPSR),
                    new Enum("CSP", INT_CSP),
                    new Enum("CSPSR", INT_CSPSR),
                    new Enum("Customer", INT_CUSTOMER),
                    new Enum("FI", INT_FI),
                    new Enum("PSP", INT_PSP),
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
            public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.StatusModBy newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.StatusModBy) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.StatusModBy newInstance() {
              return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.StatusModBy) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.StatusModBy newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.StatusModBy) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML CardStatusAction(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType$CardStatusAction.
     */
    public interface CardStatusAction extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CardStatusAction.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("cardstatusaction3afbelemtype");
        
        org.apache.xmlbeans.StringEnumAbstractBase enumValue();
        void set(org.apache.xmlbeans.StringEnumAbstractBase e);
        
        static final Enum NORMAL = Enum.forString("Normal");
        static final Enum REFERRAL = Enum.forString("Referral");
        static final Enum DECLINE = Enum.forString("Decline");
        static final Enum CAPTURE = Enum.forString("Capture");
        
        static final int INT_NORMAL = Enum.INT_NORMAL;
        static final int INT_REFERRAL = Enum.INT_REFERRAL;
        static final int INT_DECLINE = Enum.INT_DECLINE;
        static final int INT_CAPTURE = Enum.INT_CAPTURE;
        
        /**
         * Enumeration value class for com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType$CardStatusAction.
         * These enum values can be used as follows:
         * <pre>
         * enum.toString(); // returns the string value of the enum
         * enum.intValue(); // returns an int value, useful for switches
         * // e.g., case Enum.INT_NORMAL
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
            
            static final int INT_NORMAL = 1;
            static final int INT_REFERRAL = 2;
            static final int INT_DECLINE = 3;
            static final int INT_CAPTURE = 4;
            
            public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
                new org.apache.xmlbeans.StringEnumAbstractBase.Table
            (
                new Enum[]
                {
                    new Enum("Normal", INT_NORMAL),
                    new Enum("Referral", INT_REFERRAL),
                    new Enum("Decline", INT_DECLINE),
                    new Enum("Capture", INT_CAPTURE),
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
            public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusAction newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusAction) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusAction newInstance() {
              return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusAction) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusAction newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusAction) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
