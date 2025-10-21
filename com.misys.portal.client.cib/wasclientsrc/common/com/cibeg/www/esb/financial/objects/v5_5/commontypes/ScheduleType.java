/*
 * XML Type:  ScheduleType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.commontypes;


/**
 * An XML ScheduleType(@http://www.cibeg.com/esb/financial/objects/v5.5/commontypes).
 *
 * This is a complex type.
 */
public interface ScheduleType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ScheduleType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("scheduletype9ce2type");
    
    /**
     * Gets the "Type" element
     */
    java.lang.String getType();
    
    /**
     * Gets (as xml) the "Type" element
     */
    com.cibeg.www.esb.common.v5_5.enums.ScheduleTypeOpenEnum xgetType();
    
    /**
     * True if has "Type" element
     */
    boolean isSetType();
    
    /**
     * Sets the "Type" element
     */
    void setType(java.lang.String type);
    
    /**
     * Sets (as xml) the "Type" element
     */
    void xsetType(com.cibeg.www.esb.common.v5_5.enums.ScheduleTypeOpenEnum type);
    
    /**
     * Unsets the "Type" element
     */
    void unsetType();
    
    /**
     * Gets the "Date" element
     */
    java.util.Calendar getDate();
    
    /**
     * Gets (as xml) the "Date" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetDate();
    
    /**
     * True if has "Date" element
     */
    boolean isSetDate();
    
    /**
     * Sets the "Date" element
     */
    void setDate(java.util.Calendar date);
    
    /**
     * Sets (as xml) the "Date" element
     */
    void xsetDate(com.cibeg.www.esb.common.v5_5.simpletypes.DateType date);
    
    /**
     * Unsets the "Date" element
     */
    void unsetDate();
    
    /**
     * Gets the "CurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getCurAmt();
    
    /**
     * True if has "CurAmt" element
     */
    boolean isSetCurAmt();
    
    /**
     * Sets the "CurAmt" element
     */
    void setCurAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType curAmt);
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewCurAmt();
    
    /**
     * Unsets the "CurAmt" element
     */
    void unsetCurAmt();
    
    /**
     * Gets the "DiaryAction" element
     */
    java.lang.String getDiaryAction();
    
    /**
     * Gets (as xml) the "DiaryAction" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetDiaryAction();
    
    /**
     * True if has "DiaryAction" element
     */
    boolean isSetDiaryAction();
    
    /**
     * Sets the "DiaryAction" element
     */
    void setDiaryAction(java.lang.String diaryAction);
    
    /**
     * Sets (as xml) the "DiaryAction" element
     */
    void xsetDiaryAction(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type diaryAction);
    
    /**
     * Unsets the "DiaryAction" element
     */
    void unsetDiaryAction();
    
    /**
     * Gets the "Rate" element
     */
    java.math.BigDecimal getRate();
    
    /**
     * Gets (as xml) the "Rate" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type xgetRate();
    
    /**
     * True if has "Rate" element
     */
    boolean isSetRate();
    
    /**
     * Sets the "Rate" element
     */
    void setRate(java.math.BigDecimal rate);
    
    /**
     * Sets (as xml) the "Rate" element
     */
    void xsetRate(com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type rate);
    
    /**
     * Unsets the "Rate" element
     */
    void unsetRate();
    
    /**
     * Gets the "Num" element
     */
    java.lang.String getNum();
    
    /**
     * Gets (as xml) the "Num" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type xgetNum();
    
    /**
     * True if has "Num" element
     */
    boolean isSetNum();
    
    /**
     * Sets the "Num" element
     */
    void setNum(java.lang.String num);
    
    /**
     * Sets (as xml) the "Num" element
     */
    void xsetNum(com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type num);
    
    /**
     * Unsets the "Num" element
     */
    void unsetNum();
    
    /**
     * Gets the "Freq" element
     */
    java.lang.String getFreq();
    
    /**
     * Gets (as xml) the "Freq" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.FreqType xgetFreq();
    
    /**
     * True if has "Freq" element
     */
    boolean isSetFreq();
    
    /**
     * Sets the "Freq" element
     */
    void setFreq(java.lang.String freq);
    
    /**
     * Sets (as xml) the "Freq" element
     */
    void xsetFreq(com.cibeg.www.esb.financial.objects.v5_5.commontypes.FreqType freq);
    
    /**
     * Unsets the "Freq" element
     */
    void unsetFreq();
    
    /**
     * Gets the "CapitalizedIntInd" element
     */
    boolean getCapitalizedIntInd();
    
    /**
     * Gets (as xml) the "CapitalizedIntInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetCapitalizedIntInd();
    
    /**
     * True if has "CapitalizedIntInd" element
     */
    boolean isSetCapitalizedIntInd();
    
    /**
     * Sets the "CapitalizedIntInd" element
     */
    void setCapitalizedIntInd(boolean capitalizedIntInd);
    
    /**
     * Sets (as xml) the "CapitalizedIntInd" element
     */
    void xsetCapitalizedIntInd(org.apache.xmlbeans.XmlBoolean capitalizedIntInd);
    
    /**
     * Unsets the "CapitalizedIntInd" element
     */
    void unsetCapitalizedIntInd();
    
    /**
     * Gets the "Charge" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType getCharge();
    
    /**
     * True if has "Charge" element
     */
    boolean isSetCharge();
    
    /**
     * Sets the "Charge" element
     */
    void setCharge(com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType charge);
    
    /**
     * Appends and returns a new empty "Charge" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType addNewCharge();
    
    /**
     * Unsets the "Charge" element
     */
    void unsetCharge();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
