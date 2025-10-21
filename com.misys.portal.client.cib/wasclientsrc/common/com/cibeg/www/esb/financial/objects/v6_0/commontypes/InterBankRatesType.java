/*
 * XML Type:  InterBankRatesType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.commontypes;


/**
 * An XML InterBankRatesType(@http://www.cibeg.com/esb/financial/objects/v6.0/commontypes).
 *
 * This is a complex type.
 */
public interface InterBankRatesType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InterBankRatesType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("interbankratestype7a82type");
    
    /**
     * Gets the "RateType" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType.RateType.Enum getRateType();
    
    /**
     * Gets (as xml) the "RateType" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType.RateType xgetRateType();
    
    /**
     * True if has "RateType" element
     */
    boolean isSetRateType();
    
    /**
     * Sets the "RateType" element
     */
    void setRateType(com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType.RateType.Enum rateType);
    
    /**
     * Sets (as xml) the "RateType" element
     */
    void xsetRateType(com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType.RateType rateType);
    
    /**
     * Unsets the "RateType" element
     */
    void unsetRateType();
    
    /**
     * Gets the "FloorRate" element
     */
    int getFloorRate();
    
    /**
     * Gets (as xml) the "FloorRate" element
     */
    org.apache.xmlbeans.XmlInt xgetFloorRate();
    
    /**
     * True if has "FloorRate" element
     */
    boolean isSetFloorRate();
    
    /**
     * Sets the "FloorRate" element
     */
    void setFloorRate(int floorRate);
    
    /**
     * Sets (as xml) the "FloorRate" element
     */
    void xsetFloorRate(org.apache.xmlbeans.XmlInt floorRate);
    
    /**
     * Unsets the "FloorRate" element
     */
    void unsetFloorRate();
    
    /**
     * Gets the "Convention" element
     */
    java.lang.String getConvention();
    
    /**
     * Gets (as xml) the "Convention" element
     */
    org.apache.xmlbeans.XmlString xgetConvention();
    
    /**
     * True if has "Convention" element
     */
    boolean isSetConvention();
    
    /**
     * Sets the "Convention" element
     */
    void setConvention(java.lang.String convention);
    
    /**
     * Sets (as xml) the "Convention" element
     */
    void xsetConvention(org.apache.xmlbeans.XmlString convention);
    
    /**
     * Unsets the "Convention" element
     */
    void unsetConvention();
    
    /**
     * Gets the "LookbackType" element
     */
    java.lang.String getLookbackType();
    
    /**
     * Gets (as xml) the "LookbackType" element
     */
    org.apache.xmlbeans.XmlString xgetLookbackType();
    
    /**
     * True if has "LookbackType" element
     */
    boolean isSetLookbackType();
    
    /**
     * Sets the "LookbackType" element
     */
    void setLookbackType(java.lang.String lookbackType);
    
    /**
     * Sets (as xml) the "LookbackType" element
     */
    void xsetLookbackType(org.apache.xmlbeans.XmlString lookbackType);
    
    /**
     * Unsets the "LookbackType" element
     */
    void unsetLookbackType();
    
    /**
     * Gets the "LookbackDays" element
     */
    int getLookbackDays();
    
    /**
     * Gets (as xml) the "LookbackDays" element
     */
    org.apache.xmlbeans.XmlInt xgetLookbackDays();
    
    /**
     * True if has "LookbackDays" element
     */
    boolean isSetLookbackDays();
    
    /**
     * Sets the "LookbackDays" element
     */
    void setLookbackDays(int lookbackDays);
    
    /**
     * Sets (as xml) the "LookbackDays" element
     */
    void xsetLookbackDays(org.apache.xmlbeans.XmlInt lookbackDays);
    
    /**
     * Unsets the "LookbackDays" element
     */
    void unsetLookbackDays();
    
    /**
     * Gets the "CalculateMethod" element
     */
    java.lang.String getCalculateMethod();
    
    /**
     * Gets (as xml) the "CalculateMethod" element
     */
    org.apache.xmlbeans.XmlString xgetCalculateMethod();
    
    /**
     * True if has "CalculateMethod" element
     */
    boolean isSetCalculateMethod();
    
    /**
     * Sets the "CalculateMethod" element
     */
    void setCalculateMethod(java.lang.String calculateMethod);
    
    /**
     * Sets (as xml) the "CalculateMethod" element
     */
    void xsetCalculateMethod(org.apache.xmlbeans.XmlString calculateMethod);
    
    /**
     * Unsets the "CalculateMethod" element
     */
    void unsetCalculateMethod();
    
    /**
     * Gets the "SpreadTreatment" element
     */
    java.lang.String getSpreadTreatment();
    
    /**
     * Gets (as xml) the "SpreadTreatment" element
     */
    org.apache.xmlbeans.XmlString xgetSpreadTreatment();
    
    /**
     * True if has "SpreadTreatment" element
     */
    boolean isSetSpreadTreatment();
    
    /**
     * Sets the "SpreadTreatment" element
     */
    void setSpreadTreatment(java.lang.String spreadTreatment);
    
    /**
     * Sets (as xml) the "SpreadTreatment" element
     */
    void xsetSpreadTreatment(org.apache.xmlbeans.XmlString spreadTreatment);
    
    /**
     * Unsets the "SpreadTreatment" element
     */
    void unsetSpreadTreatment();
    
    /**
     * Gets the "MigrationDate" element
     */
    java.util.Calendar getMigrationDate();
    
    /**
     * Gets (as xml) the "MigrationDate" element
     */
    org.apache.xmlbeans.XmlDate xgetMigrationDate();
    
    /**
     * True if has "MigrationDate" element
     */
    boolean isSetMigrationDate();
    
    /**
     * Sets the "MigrationDate" element
     */
    void setMigrationDate(java.util.Calendar migrationDate);
    
    /**
     * Sets (as xml) the "MigrationDate" element
     */
    void xsetMigrationDate(org.apache.xmlbeans.XmlDate migrationDate);
    
    /**
     * Unsets the "MigrationDate" element
     */
    void unsetMigrationDate();
    
    /**
     * Gets the "AdjacentSpread" element
     */
    int getAdjacentSpread();
    
    /**
     * Gets (as xml) the "AdjacentSpread" element
     */
    org.apache.xmlbeans.XmlInt xgetAdjacentSpread();
    
    /**
     * True if has "AdjacentSpread" element
     */
    boolean isSetAdjacentSpread();
    
    /**
     * Sets the "AdjacentSpread" element
     */
    void setAdjacentSpread(int adjacentSpread);
    
    /**
     * Sets (as xml) the "AdjacentSpread" element
     */
    void xsetAdjacentSpread(org.apache.xmlbeans.XmlInt adjacentSpread);
    
    /**
     * Unsets the "AdjacentSpread" element
     */
    void unsetAdjacentSpread();
    
    /**
     * Gets the "IntKey" element
     */
    int getIntKey();
    
    /**
     * Gets (as xml) the "IntKey" element
     */
    org.apache.xmlbeans.XmlInt xgetIntKey();
    
    /**
     * True if has "IntKey" element
     */
    boolean isSetIntKey();
    
    /**
     * Sets the "IntKey" element
     */
    void setIntKey(int intKey);
    
    /**
     * Sets (as xml) the "IntKey" element
     */
    void xsetIntKey(org.apache.xmlbeans.XmlInt intKey);
    
    /**
     * Unsets the "IntKey" element
     */
    void unsetIntKey();
    
    /**
     * Gets the "IntKeyDate" element
     */
    java.util.Calendar getIntKeyDate();
    
    /**
     * Gets (as xml) the "IntKeyDate" element
     */
    org.apache.xmlbeans.XmlDate xgetIntKeyDate();
    
    /**
     * True if has "IntKeyDate" element
     */
    boolean isSetIntKeyDate();
    
    /**
     * Sets the "IntKeyDate" element
     */
    void setIntKeyDate(java.util.Calendar intKeyDate);
    
    /**
     * Sets (as xml) the "IntKeyDate" element
     */
    void xsetIntKeyDate(org.apache.xmlbeans.XmlDate intKeyDate);
    
    /**
     * Unsets the "IntKeyDate" element
     */
    void unsetIntKeyDate();
    
    /**
     * Gets the "FloorType" element
     */
    java.lang.String getFloorType();
    
    /**
     * Gets (as xml) the "FloorType" element
     */
    org.apache.xmlbeans.XmlString xgetFloorType();
    
    /**
     * True if has "FloorType" element
     */
    boolean isSetFloorType();
    
    /**
     * Sets the "FloorType" element
     */
    void setFloorType(java.lang.String floorType);
    
    /**
     * Sets (as xml) the "FloorType" element
     */
    void xsetFloorType(org.apache.xmlbeans.XmlString floorType);
    
    /**
     * Unsets the "FloorType" element
     */
    void unsetFloorType();
    
    /**
     * Gets the "LatestLookbackDays" element
     */
    int getLatestLookbackDays();
    
    /**
     * Gets (as xml) the "LatestLookbackDays" element
     */
    org.apache.xmlbeans.XmlInt xgetLatestLookbackDays();
    
    /**
     * True if has "LatestLookbackDays" element
     */
    boolean isSetLatestLookbackDays();
    
    /**
     * Sets the "LatestLookbackDays" element
     */
    void setLatestLookbackDays(int latestLookbackDays);
    
    /**
     * Sets (as xml) the "LatestLookbackDays" element
     */
    void xsetLatestLookbackDays(org.apache.xmlbeans.XmlInt latestLookbackDays);
    
    /**
     * Unsets the "LatestLookbackDays" element
     */
    void unsetLatestLookbackDays();
    
    /**
     * Gets the "piRate" element
     */
    boolean getPiRate();
    
    /**
     * Gets (as xml) the "piRate" element
     */
    org.apache.xmlbeans.XmlBoolean xgetPiRate();
    
    /**
     * True if has "piRate" element
     */
    boolean isSetPiRate();
    
    /**
     * Sets the "piRate" element
     */
    void setPiRate(boolean piRate);
    
    /**
     * Sets (as xml) the "piRate" element
     */
    void xsetPiRate(org.apache.xmlbeans.XmlBoolean piRate);
    
    /**
     * Unsets the "piRate" element
     */
    void unsetPiRate();
    
    /**
     * Gets the "Decimal" element
     */
    java.math.BigDecimal getDecimal();
    
    /**
     * Gets (as xml) the "Decimal" element
     */
    org.apache.xmlbeans.XmlDecimal xgetDecimal();
    
    /**
     * True if has "Decimal" element
     */
    boolean isSetDecimal();
    
    /**
     * Sets the "Decimal" element
     */
    void setDecimal(java.math.BigDecimal decimal);
    
    /**
     * Sets (as xml) the "Decimal" element
     */
    void xsetDecimal(org.apache.xmlbeans.XmlDecimal decimal);
    
    /**
     * Unsets the "Decimal" element
     */
    void unsetDecimal();
    
    /**
     * Gets the "NegativeRate" element
     */
    java.lang.String getNegativeRate();
    
    /**
     * Gets (as xml) the "NegativeRate" element
     */
    org.apache.xmlbeans.XmlString xgetNegativeRate();
    
    /**
     * True if has "NegativeRate" element
     */
    boolean isSetNegativeRate();
    
    /**
     * Sets the "NegativeRate" element
     */
    void setNegativeRate(java.lang.String negativeRate);
    
    /**
     * Sets (as xml) the "NegativeRate" element
     */
    void xsetNegativeRate(org.apache.xmlbeans.XmlString negativeRate);
    
    /**
     * Unsets the "NegativeRate" element
     */
    void unsetNegativeRate();
    
    /**
     * An XML RateType(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType$RateType.
     */
    public interface RateType extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RateType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("ratetype4c5celemtype");
        
        org.apache.xmlbeans.StringEnumAbstractBase enumValue();
        void set(org.apache.xmlbeans.StringEnumAbstractBase e);
        
        static final Enum LIBOR = Enum.forString("Libor");
        
        static final int INT_LIBOR = Enum.INT_LIBOR;
        
        /**
         * Enumeration value class for com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType$RateType.
         * These enum values can be used as follows:
         * <pre>
         * enum.toString(); // returns the string value of the enum
         * enum.intValue(); // returns an int value, useful for switches
         * // e.g., case Enum.INT_LIBOR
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
            
            static final int INT_LIBOR = 1;
            
            public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
                new org.apache.xmlbeans.StringEnumAbstractBase.Table
            (
                new Enum[]
                {
                    new Enum("Libor", INT_LIBOR),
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
            public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType.RateType newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType.RateType) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType.RateType newInstance() {
              return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType.RateType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType.RateType newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType.RateType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
