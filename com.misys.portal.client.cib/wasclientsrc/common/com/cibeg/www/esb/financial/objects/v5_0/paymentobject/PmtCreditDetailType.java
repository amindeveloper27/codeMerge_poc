/*
 * XML Type:  PmtCreditDetailType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/paymentObject
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.paymentobject;


/**
 * An XML PmtCreditDetailType(@http://www.cibeg.com/esb/financial/objects/v5.0/paymentObject).
 *
 * This is a complex type.
 */
public interface PmtCreditDetailType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PmtCreditDetailType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s5EA23382FB7455A704FEE7A54B3FCE66").resolveHandle("pmtcreditdetailtypec4actype");
    
    /**
     * Gets the "PmtRefIdent" element
     */
    java.lang.String getPmtRefIdent();
    
    /**
     * Gets (as xml) the "PmtRefIdent" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetPmtRefIdent();
    
    /**
     * Sets the "PmtRefIdent" element
     */
    void setPmtRefIdent(java.lang.String pmtRefIdent);
    
    /**
     * Sets (as xml) the "PmtRefIdent" element
     */
    void xsetPmtRefIdent(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type pmtRefIdent);
    
    /**
     * Gets the "ToAccountKeys" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.paymentobject.AccountKeysType getToAccountKeys();
    
    /**
     * Sets the "ToAccountKeys" element
     */
    void setToAccountKeys(com.cibeg.www.esb.financial.objects.v5_0.paymentobject.AccountKeysType toAccountKeys);
    
    /**
     * Appends and returns a new empty "ToAccountKeys" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.paymentobject.AccountKeysType addNewToAccountKeys();
    
    /**
     * Gets the "DebtorCurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getDebtorCurAmt();
    
    /**
     * True if has "DebtorCurAmt" element
     */
    boolean isSetDebtorCurAmt();
    
    /**
     * Sets the "DebtorCurAmt" element
     */
    void setDebtorCurAmt(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType debtorCurAmt);
    
    /**
     * Appends and returns a new empty "DebtorCurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewDebtorCurAmt();
    
    /**
     * Unsets the "DebtorCurAmt" element
     */
    void unsetDebtorCurAmt();
    
    /**
     * Gets the "CreditorCurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getCreditorCurAmt();
    
    /**
     * True if has "CreditorCurAmt" element
     */
    boolean isSetCreditorCurAmt();
    
    /**
     * Sets the "CreditorCurAmt" element
     */
    void setCreditorCurAmt(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType creditorCurAmt);
    
    /**
     * Appends and returns a new empty "CreditorCurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewCreditorCurAmt();
    
    /**
     * Unsets the "CreditorCurAmt" element
     */
    void unsetCreditorCurAmt();
    
    /**
     * Gets the "DebtorData" element
     */
    org.apache.xmlbeans.XmlObject getDebtorData();
    
    /**
     * Sets the "DebtorData" element
     */
    void setDebtorData(org.apache.xmlbeans.XmlObject debtorData);
    
    /**
     * Appends and returns a new empty "DebtorData" element
     */
    org.apache.xmlbeans.XmlObject addNewDebtorData();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.paymentobject.PmtCreditDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
