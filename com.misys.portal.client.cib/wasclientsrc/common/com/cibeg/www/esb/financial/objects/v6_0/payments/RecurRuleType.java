/*
 * XML Type:  RecurRuleType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.payments;


/**
 * An XML RecurRuleType(@http://www.cibeg.com/esb/financial/objects/v6.0/payments).
 *
 * This is a complex type.
 */
public interface RecurRuleType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RecurRuleType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("recurruletype64bdtype");
    
    /**
     * Gets the "RecurType" element
     */
    java.lang.String getRecurType();
    
    /**
     * Gets (as xml) the "RecurType" element
     */
    com.cibeg.www.esb.common.v6_0.enums.RecurTypeOpenEnum xgetRecurType();
    
    /**
     * True if has "RecurType" element
     */
    boolean isSetRecurType();
    
    /**
     * Sets the "RecurType" element
     */
    void setRecurType(java.lang.String recurType);
    
    /**
     * Sets (as xml) the "RecurType" element
     */
    void xsetRecurType(com.cibeg.www.esb.common.v6_0.enums.RecurTypeOpenEnum recurType);
    
    /**
     * Unsets the "RecurType" element
     */
    void unsetRecurType();
    
    /**
     * Gets the "RecureInterval" element
     */
    long getRecureInterval();
    
    /**
     * Gets (as xml) the "RecureInterval" element
     */
    org.apache.xmlbeans.XmlLong xgetRecureInterval();
    
    /**
     * True if has "RecureInterval" element
     */
    boolean isSetRecureInterval();
    
    /**
     * Sets the "RecureInterval" element
     */
    void setRecureInterval(long recureInterval);
    
    /**
     * Sets (as xml) the "RecureInterval" element
     */
    void xsetRecureInterval(org.apache.xmlbeans.XmlLong recureInterval);
    
    /**
     * Unsets the "RecureInterval" element
     */
    void unsetRecureInterval();
    
    /**
     * Gets the "DayOfWeek" element
     */
    java.lang.String getDayOfWeek();
    
    /**
     * Gets (as xml) the "DayOfWeek" element
     */
    org.apache.xmlbeans.XmlString xgetDayOfWeek();
    
    /**
     * True if has "DayOfWeek" element
     */
    boolean isSetDayOfWeek();
    
    /**
     * Sets the "DayOfWeek" element
     */
    void setDayOfWeek(java.lang.String dayOfWeek);
    
    /**
     * Sets (as xml) the "DayOfWeek" element
     */
    void xsetDayOfWeek(org.apache.xmlbeans.XmlString dayOfWeek);
    
    /**
     * Unsets the "DayOfWeek" element
     */
    void unsetDayOfWeek();
    
    /**
     * Gets the "DayOfMonth" element
     */
    java.lang.String getDayOfMonth();
    
    /**
     * Gets (as xml) the "DayOfMonth" element
     */
    org.apache.xmlbeans.XmlString xgetDayOfMonth();
    
    /**
     * True if has "DayOfMonth" element
     */
    boolean isSetDayOfMonth();
    
    /**
     * Sets the "DayOfMonth" element
     */
    void setDayOfMonth(java.lang.String dayOfMonth);
    
    /**
     * Sets (as xml) the "DayOfMonth" element
     */
    void xsetDayOfMonth(org.apache.xmlbeans.XmlString dayOfMonth);
    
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
    com.cibeg.www.esb.common.v6_0.simpletypes.TimeType xgetTimeOfDay();
    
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
    void xsetTimeOfDay(com.cibeg.www.esb.common.v6_0.simpletypes.TimeType timeOfDay);
    
    /**
     * Unsets the "TimeOfDay" element
     */
    void unsetTimeOfDay();
    
    /**
     * Gets the "RecurStartDt" element
     */
    java.util.Calendar getRecurStartDt();
    
    /**
     * Gets (as xml) the "RecurStartDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetRecurStartDt();
    
    /**
     * True if has "RecurStartDt" element
     */
    boolean isSetRecurStartDt();
    
    /**
     * Sets the "RecurStartDt" element
     */
    void setRecurStartDt(java.util.Calendar recurStartDt);
    
    /**
     * Sets (as xml) the "RecurStartDt" element
     */
    void xsetRecurStartDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType recurStartDt);
    
    /**
     * Unsets the "RecurStartDt" element
     */
    void unsetRecurStartDt();
    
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
     * Gets the "RecurEndDt" element
     */
    java.util.Calendar getRecurEndDt();
    
    /**
     * Gets (as xml) the "RecurEndDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetRecurEndDt();
    
    /**
     * Sets the "RecurEndDt" element
     */
    void setRecurEndDt(java.util.Calendar recurEndDt);
    
    /**
     * Sets (as xml) the "RecurEndDt" element
     */
    void xsetRecurEndDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType recurEndDt);
    
    /**
     * Gets the "PreviousOccurenceDt" element
     */
    java.util.Calendar getPreviousOccurenceDt();
    
    /**
     * Gets (as xml) the "PreviousOccurenceDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetPreviousOccurenceDt();
    
    /**
     * True if has "PreviousOccurenceDt" element
     */
    boolean isSetPreviousOccurenceDt();
    
    /**
     * Sets the "PreviousOccurenceDt" element
     */
    void setPreviousOccurenceDt(java.util.Calendar previousOccurenceDt);
    
    /**
     * Sets (as xml) the "PreviousOccurenceDt" element
     */
    void xsetPreviousOccurenceDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType previousOccurenceDt);
    
    /**
     * Unsets the "PreviousOccurenceDt" element
     */
    void unsetPreviousOccurenceDt();
    
    /**
     * Gets the "NextOccurenceDt" element
     */
    java.util.Calendar getNextOccurenceDt();
    
    /**
     * Gets (as xml) the "NextOccurenceDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetNextOccurenceDt();
    
    /**
     * True if has "NextOccurenceDt" element
     */
    boolean isSetNextOccurenceDt();
    
    /**
     * Sets the "NextOccurenceDt" element
     */
    void setNextOccurenceDt(java.util.Calendar nextOccurenceDt);
    
    /**
     * Sets (as xml) the "NextOccurenceDt" element
     */
    void xsetNextOccurenceDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType nextOccurenceDt);
    
    /**
     * Unsets the "NextOccurenceDt" element
     */
    void unsetNextOccurenceDt();
    
    /**
     * Gets the "Frequency" element
     */
    java.lang.String getFrequency();
    
    /**
     * Gets (as xml) the "Frequency" element
     */
    org.apache.xmlbeans.XmlString xgetFrequency();
    
    /**
     * True if has "Frequency" element
     */
    boolean isSetFrequency();
    
    /**
     * Sets the "Frequency" element
     */
    void setFrequency(java.lang.String frequency);
    
    /**
     * Sets (as xml) the "Frequency" element
     */
    void xsetFrequency(org.apache.xmlbeans.XmlString frequency);
    
    /**
     * Unsets the "Frequency" element
     */
    void unsetFrequency();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
