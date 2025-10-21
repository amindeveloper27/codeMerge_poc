/*
 * XML Type:  HeldAmtRecType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping;


/**
 * An XML HeldAmtRecType(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping).
 *
 * This is a complex type.
 */
public interface HeldAmtRecType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(HeldAmtRecType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s15E6BE27B049C7007FE064DB9C6C5B5E").resolveHandle("heldamtrectype0734type");
    
    /**
     * Gets the "AcctNum" element
     */
    java.lang.String getAcctNum();
    
    /**
     * Gets (as xml) the "AcctNum" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetAcctNum();
    
    /**
     * True if has "AcctNum" element
     */
    boolean isSetAcctNum();
    
    /**
     * Sets the "AcctNum" element
     */
    void setAcctNum(java.lang.String acctNum);
    
    /**
     * Sets (as xml) the "AcctNum" element
     */
    void xsetAcctNum(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type acctNum);
    
    /**
     * Unsets the "AcctNum" element
     */
    void unsetAcctNum();
    
    /**
     * Gets the "EffDt" element
     */
    java.util.Calendar getEffDt();
    
    /**
     * Gets (as xml) the "EffDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetEffDt();
    
    /**
     * Sets the "EffDt" element
     */
    void setEffDt(java.util.Calendar effDt);
    
    /**
     * Sets (as xml) the "EffDt" element
     */
    void xsetEffDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType effDt);
    
    /**
     * Gets the "ExpDt" element
     */
    java.util.Calendar getExpDt();
    
    /**
     * Gets (as xml) the "ExpDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetExpDt();
    
    /**
     * True if has "ExpDt" element
     */
    boolean isSetExpDt();
    
    /**
     * Sets the "ExpDt" element
     */
    void setExpDt(java.util.Calendar expDt);
    
    /**
     * Sets (as xml) the "ExpDt" element
     */
    void xsetExpDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType expDt);
    
    /**
     * Unsets the "ExpDt" element
     */
    void unsetExpDt();
    
    /**
     * Gets the "CurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getCurAmt();
    
    /**
     * Sets the "CurAmt" element
     */
    void setCurAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType curAmt);
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewCurAmt();
    
    /**
     * Gets the "Memo" element
     */
    java.lang.String getMemo();
    
    /**
     * Gets (as xml) the "Memo" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type xgetMemo();
    
    /**
     * True if has "Memo" element
     */
    boolean isSetMemo();
    
    /**
     * Sets the "Memo" element
     */
    void setMemo(java.lang.String memo);
    
    /**
     * Sets (as xml) the "Memo" element
     */
    void xsetMemo(com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type memo);
    
    /**
     * Unsets the "Memo" element
     */
    void unsetMemo();
    
    /**
     * Gets the "NumOfUpdates" element
     */
    long getNumOfUpdates();
    
    /**
     * Gets (as xml) the "NumOfUpdates" element
     */
    org.apache.xmlbeans.XmlLong xgetNumOfUpdates();
    
    /**
     * True if has "NumOfUpdates" element
     */
    boolean isSetNumOfUpdates();
    
    /**
     * Sets the "NumOfUpdates" element
     */
    void setNumOfUpdates(long numOfUpdates);
    
    /**
     * Sets (as xml) the "NumOfUpdates" element
     */
    void xsetNumOfUpdates(org.apache.xmlbeans.XmlLong numOfUpdates);
    
    /**
     * Unsets the "NumOfUpdates" element
     */
    void unsetNumOfUpdates();
    
    /**
     * Gets the "PointOfServiceData" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.PointOfServiceDataType getPointOfServiceData();
    
    /**
     * True if has "PointOfServiceData" element
     */
    boolean isSetPointOfServiceData();
    
    /**
     * Sets the "PointOfServiceData" element
     */
    void setPointOfServiceData(com.cibeg.www.esb.financial.objects.v5_5.commontypes.PointOfServiceDataType pointOfServiceData);
    
    /**
     * Appends and returns a new empty "PointOfServiceData" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.PointOfServiceDataType addNewPointOfServiceData();
    
    /**
     * Unsets the "PointOfServiceData" element
     */
    void unsetPointOfServiceData();
    
    /**
     * Gets the "BranchId" element
     */
    java.lang.String getBranchId();
    
    /**
     * Gets (as xml) the "BranchId" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.BranchIdType xgetBranchId();
    
    /**
     * True if has "BranchId" element
     */
    boolean isSetBranchId();
    
    /**
     * Sets the "BranchId" element
     */
    void setBranchId(java.lang.String branchId);
    
    /**
     * Sets (as xml) the "BranchId" element
     */
    void xsetBranchId(com.cibeg.www.esb.financial.objects.v5_5.commontypes.BranchIdType branchId);
    
    /**
     * Unsets the "BranchId" element
     */
    void unsetBranchId();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType newInstance() {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
