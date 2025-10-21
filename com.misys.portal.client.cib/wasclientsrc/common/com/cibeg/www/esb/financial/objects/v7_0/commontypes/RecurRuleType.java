/*
 * XML Type:  RecurRuleType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.commontypes;


/**
 * An XML RecurRuleType(@http://www.cibeg.com/esb/financial/objects/v7.0/commontypes).
 *
 * This is a complex type.
 */
public interface RecurRuleType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RecurRuleType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("recurruletype141ftype");
    
    /**
     * Gets the "RecurType" element
     */
    com.cibeg.www.esb.common.v7_0.enums.RecurTypeEnum.Enum getRecurType();
    
    /**
     * Gets (as xml) the "RecurType" element
     */
    com.cibeg.www.esb.common.v7_0.enums.RecurTypeEnum xgetRecurType();
    
    /**
     * True if has "RecurType" element
     */
    boolean isSetRecurType();
    
    /**
     * Sets the "RecurType" element
     */
    void setRecurType(com.cibeg.www.esb.common.v7_0.enums.RecurTypeEnum.Enum recurType);
    
    /**
     * Sets (as xml) the "RecurType" element
     */
    void xsetRecurType(com.cibeg.www.esb.common.v7_0.enums.RecurTypeEnum recurType);
    
    /**
     * Unsets the "RecurType" element
     */
    void unsetRecurType();
    
    /**
     * Gets the "RecurInterval" element
     */
    long getRecurInterval();
    
    /**
     * Gets (as xml) the "RecurInterval" element
     */
    org.apache.xmlbeans.XmlLong xgetRecurInterval();
    
    /**
     * True if has "RecurInterval" element
     */
    boolean isSetRecurInterval();
    
    /**
     * Sets the "RecurInterval" element
     */
    void setRecurInterval(long recurInterval);
    
    /**
     * Sets (as xml) the "RecurInterval" element
     */
    void xsetRecurInterval(org.apache.xmlbeans.XmlLong recurInterval);
    
    /**
     * Unsets the "RecurInterval" element
     */
    void unsetRecurInterval();
    
    /**
     * Gets the "RecurInstance" element
     */
    long getRecurInstance();
    
    /**
     * Gets (as xml) the "RecurInstance" element
     */
    org.apache.xmlbeans.XmlLong xgetRecurInstance();
    
    /**
     * True if has "RecurInstance" element
     */
    boolean isSetRecurInstance();
    
    /**
     * Sets the "RecurInstance" element
     */
    void setRecurInstance(long recurInstance);
    
    /**
     * Sets (as xml) the "RecurInstance" element
     */
    void xsetRecurInstance(org.apache.xmlbeans.XmlLong recurInstance);
    
    /**
     * Unsets the "RecurInstance" element
     */
    void unsetRecurInstance();
    
    /**
     * Gets the "DayOfWeek" element
     */
    com.cibeg.www.esb.common.v7_0.enums.DayOfWeekEnum.Enum getDayOfWeek();
    
    /**
     * Gets (as xml) the "DayOfWeek" element
     */
    com.cibeg.www.esb.common.v7_0.enums.DayOfWeekEnum xgetDayOfWeek();
    
    /**
     * True if has "DayOfWeek" element
     */
    boolean isSetDayOfWeek();
    
    /**
     * Sets the "DayOfWeek" element
     */
    void setDayOfWeek(com.cibeg.www.esb.common.v7_0.enums.DayOfWeekEnum.Enum dayOfWeek);
    
    /**
     * Sets (as xml) the "DayOfWeek" element
     */
    void xsetDayOfWeek(com.cibeg.www.esb.common.v7_0.enums.DayOfWeekEnum dayOfWeek);
    
    /**
     * Unsets the "DayOfWeek" element
     */
    void unsetDayOfWeek();
    
    /**
     * Gets the "DayOfMonth" element
     */
    com.cibeg.www.esb.common.v7_0.enums.DayOfMonthEnum.Enum getDayOfMonth();
    
    /**
     * Gets (as xml) the "DayOfMonth" element
     */
    com.cibeg.www.esb.common.v7_0.enums.DayOfMonthEnum xgetDayOfMonth();
    
    /**
     * True if has "DayOfMonth" element
     */
    boolean isSetDayOfMonth();
    
    /**
     * Sets the "DayOfMonth" element
     */
    void setDayOfMonth(com.cibeg.www.esb.common.v7_0.enums.DayOfMonthEnum.Enum dayOfMonth);
    
    /**
     * Sets (as xml) the "DayOfMonth" element
     */
    void xsetDayOfMonth(com.cibeg.www.esb.common.v7_0.enums.DayOfMonthEnum dayOfMonth);
    
    /**
     * Unsets the "DayOfMonth" element
     */
    void unsetDayOfMonth();
    
    /**
     * Gets the "Month" element
     */
    long getMonth();
    
    /**
     * Gets (as xml) the "Month" element
     */
    org.apache.xmlbeans.XmlLong xgetMonth();
    
    /**
     * True if has "Month" element
     */
    boolean isSetMonth();
    
    /**
     * Sets the "Month" element
     */
    void setMonth(long month);
    
    /**
     * Sets (as xml) the "Month" element
     */
    void xsetMonth(org.apache.xmlbeans.XmlLong month);
    
    /**
     * Unsets the "Month" element
     */
    void unsetMonth();
    
    /**
     * Gets the "TimeOfDay" element
     */
    java.util.Calendar getTimeOfDay();
    
    /**
     * Gets (as xml) the "TimeOfDay" element
     */
    org.apache.xmlbeans.XmlTime xgetTimeOfDay();
    
    /**
     * True if has "TimeOfDay" element
     */
    boolean isSetTimeOfDay();
    
    /**
     * Sets the "TimeOfDay" element
     */
    void setTimeOfDay(java.util.Calendar timeOfDay);
    
    /**
     * Sets (as xml) the "TimeOfDay" element
     */
    void xsetTimeOfDay(org.apache.xmlbeans.XmlTime timeOfDay);
    
    /**
     * Unsets the "TimeOfDay" element
     */
    void unsetTimeOfDay();
    
    /**
     * Gets the "RecurStartDate" element
     */
    java.util.Calendar getRecurStartDate();
    
    /**
     * Gets (as xml) the "RecurStartDate" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetRecurStartDate();
    
    /**
     * True if has "RecurStartDate" element
     */
    boolean isSetRecurStartDate();
    
    /**
     * Sets the "RecurStartDate" element
     */
    void setRecurStartDate(java.util.Calendar recurStartDate);
    
    /**
     * Sets (as xml) the "RecurStartDate" element
     */
    void xsetRecurStartDate(com.cibeg.www.esb.common.v7_0.simpletypes.DateType recurStartDate);
    
    /**
     * Unsets the "RecurStartDate" element
     */
    void unsetRecurStartDate();
    
    /**
     * Gets the "Occurrences" element
     */
    long getOccurrences();
    
    /**
     * Gets (as xml) the "Occurrences" element
     */
    org.apache.xmlbeans.XmlLong xgetOccurrences();
    
    /**
     * True if has "Occurrences" element
     */
    boolean isSetOccurrences();
    
    /**
     * Sets the "Occurrences" element
     */
    void setOccurrences(long occurrences);
    
    /**
     * Sets (as xml) the "Occurrences" element
     */
    void xsetOccurrences(org.apache.xmlbeans.XmlLong occurrences);
    
    /**
     * Unsets the "Occurrences" element
     */
    void unsetOccurrences();
    
    /**
     * Gets the "RecurEndDate" element
     */
    java.util.Calendar getRecurEndDate();
    
    /**
     * Gets (as xml) the "RecurEndDate" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetRecurEndDate();
    
    /**
     * True if has "RecurEndDate" element
     */
    boolean isSetRecurEndDate();
    
    /**
     * Sets the "RecurEndDate" element
     */
    void setRecurEndDate(java.util.Calendar recurEndDate);
    
    /**
     * Sets (as xml) the "RecurEndDate" element
     */
    void xsetRecurEndDate(com.cibeg.www.esb.common.v7_0.simpletypes.DateType recurEndDate);
    
    /**
     * Unsets the "RecurEndDate" element
     */
    void unsetRecurEndDate();
    
    /**
     * Gets the "AdjDays" element
     */
    long getAdjDays();
    
    /**
     * Gets (as xml) the "AdjDays" element
     */
    org.apache.xmlbeans.XmlLong xgetAdjDays();
    
    /**
     * True if has "AdjDays" element
     */
    boolean isSetAdjDays();
    
    /**
     * Sets the "AdjDays" element
     */
    void setAdjDays(long adjDays);
    
    /**
     * Sets (as xml) the "AdjDays" element
     */
    void xsetAdjDays(org.apache.xmlbeans.XmlLong adjDays);
    
    /**
     * Unsets the "AdjDays" element
     */
    void unsetAdjDays();
    
    /**
     * Gets the "AdjDaysBasis" element
     */
    java.lang.String getAdjDaysBasis();
    
    /**
     * Gets (as xml) the "AdjDaysBasis" element
     */
    com.cibeg.www.esb.common.v7_0.enums.AdjDaysBasisOepnEnum xgetAdjDaysBasis();
    
    /**
     * True if has "AdjDaysBasis" element
     */
    boolean isSetAdjDaysBasis();
    
    /**
     * Sets the "AdjDaysBasis" element
     */
    void setAdjDaysBasis(java.lang.String adjDaysBasis);
    
    /**
     * Sets (as xml) the "AdjDaysBasis" element
     */
    void xsetAdjDaysBasis(com.cibeg.www.esb.common.v7_0.enums.AdjDaysBasisOepnEnum adjDaysBasis);
    
    /**
     * Unsets the "AdjDaysBasis" element
     */
    void unsetAdjDaysBasis();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
