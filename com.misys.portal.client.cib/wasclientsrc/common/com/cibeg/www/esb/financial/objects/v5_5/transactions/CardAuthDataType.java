/*
 * XML Type:  CardAuthDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/transactions
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.transactions;


/**
 * An XML CardAuthDataType(@http://www.cibeg.com/esb/financial/objects/v5.5/transactions).
 *
 * This is a complex type.
 */
public interface CardAuthDataType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CardAuthDataType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("cardauthdatatype1036type");
    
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
     * Gets the "CardIdent" element
     */
    java.lang.String getCardIdent();
    
    /**
     * Gets (as xml) the "CardIdent" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetCardIdent();
    
    /**
     * True if has "CardIdent" element
     */
    boolean isSetCardIdent();
    
    /**
     * Sets the "CardIdent" element
     */
    void setCardIdent(java.lang.String cardIdent);
    
    /**
     * Sets (as xml) the "CardIdent" element
     */
    void xsetCardIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type cardIdent);
    
    /**
     * Unsets the "CardIdent" element
     */
    void unsetCardIdent();
    
    /**
     * Gets the "TrnDtTm" element
     */
    java.util.Calendar getTrnDtTm();
    
    /**
     * Gets (as xml) the "TrnDtTm" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateTimeType xgetTrnDtTm();
    
    /**
     * Sets the "TrnDtTm" element
     */
    void setTrnDtTm(java.util.Calendar trnDtTm);
    
    /**
     * Sets (as xml) the "TrnDtTm" element
     */
    void xsetTrnDtTm(com.cibeg.www.esb.common.v5_5.simpletypes.DateTimeType trnDtTm);
    
    /**
     * Gets the "TrnName" element
     */
    java.lang.String getTrnName();
    
    /**
     * Gets (as xml) the "TrnName" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC13Type xgetTrnName();
    
    /**
     * True if has "TrnName" element
     */
    boolean isSetTrnName();
    
    /**
     * Sets the "TrnName" element
     */
    void setTrnName(java.lang.String trnName);
    
    /**
     * Sets (as xml) the "TrnName" element
     */
    void xsetTrnName(com.cibeg.www.esb.common.v5_5.simpletypes.NC13Type trnName);
    
    /**
     * Unsets the "TrnName" element
     */
    void unsetTrnName();
    
    /**
     * Gets the "TrcNum" element
     */
    java.lang.String getTrcNum();
    
    /**
     * Gets (as xml) the "TrcNum" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetTrcNum();
    
    /**
     * True if has "TrcNum" element
     */
    boolean isSetTrcNum();
    
    /**
     * Sets the "TrcNum" element
     */
    void setTrcNum(java.lang.String trcNum);
    
    /**
     * Sets (as xml) the "TrcNum" element
     */
    void xsetTrcNum(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type trcNum);
    
    /**
     * Unsets the "TrcNum" element
     */
    void unsetTrcNum();
    
    /**
     * Gets the "PostedDt" element
     */
    java.util.Calendar getPostedDt();
    
    /**
     * Gets (as xml) the "PostedDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetPostedDt();
    
    /**
     * True if has "PostedDt" element
     */
    boolean isSetPostedDt();
    
    /**
     * Sets the "PostedDt" element
     */
    void setPostedDt(java.util.Calendar postedDt);
    
    /**
     * Sets (as xml) the "PostedDt" element
     */
    void xsetPostedDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType postedDt);
    
    /**
     * Unsets the "PostedDt" element
     */
    void unsetPostedDt();
    
    /**
     * Gets the "TrnType" element
     */
    java.lang.String getTrnType();
    
    /**
     * Gets (as xml) the "TrnType" element
     */
    com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType xgetTrnType();
    
    /**
     * True if has "TrnType" element
     */
    boolean isSetTrnType();
    
    /**
     * Sets the "TrnType" element
     */
    void setTrnType(java.lang.String trnType);
    
    /**
     * Sets (as xml) the "TrnType" element
     */
    void xsetTrnType(com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType trnType);
    
    /**
     * Unsets the "TrnType" element
     */
    void unsetTrnType();
    
    /**
     * Gets the "SystemAuditTraceNum" element
     */
    java.lang.String getSystemAuditTraceNum();
    
    /**
     * Gets (as xml) the "SystemAuditTraceNum" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetSystemAuditTraceNum();
    
    /**
     * True if has "SystemAuditTraceNum" element
     */
    boolean isSetSystemAuditTraceNum();
    
    /**
     * Sets the "SystemAuditTraceNum" element
     */
    void setSystemAuditTraceNum(java.lang.String systemAuditTraceNum);
    
    /**
     * Sets (as xml) the "SystemAuditTraceNum" element
     */
    void xsetSystemAuditTraceNum(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type systemAuditTraceNum);
    
    /**
     * Unsets the "SystemAuditTraceNum" element
     */
    void unsetSystemAuditTraceNum();
    
    /**
     * Gets the "NetworkTrnData" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.transactions.NetworkTrnDataType getNetworkTrnData();
    
    /**
     * True if has "NetworkTrnData" element
     */
    boolean isSetNetworkTrnData();
    
    /**
     * Sets the "NetworkTrnData" element
     */
    void setNetworkTrnData(com.cibeg.www.esb.financial.objects.v5_5.transactions.NetworkTrnDataType networkTrnData);
    
    /**
     * Appends and returns a new empty "NetworkTrnData" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.transactions.NetworkTrnDataType addNewNetworkTrnData();
    
    /**
     * Unsets the "NetworkTrnData" element
     */
    void unsetNetworkTrnData();
    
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
     * Gets the "EquivCurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.EquivCurAmtype getEquivCurAmt();
    
    /**
     * True if has "EquivCurAmt" element
     */
    boolean isSetEquivCurAmt();
    
    /**
     * Sets the "EquivCurAmt" element
     */
    void setEquivCurAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.EquivCurAmtype equivCurAmt);
    
    /**
     * Appends and returns a new empty "EquivCurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.EquivCurAmtype addNewEquivCurAmt();
    
    /**
     * Unsets the "EquivCurAmt" element
     */
    void unsetEquivCurAmt();
    
    /**
     * Gets the "SupplCardId" element
     */
    java.lang.String getSupplCardId();
    
    /**
     * Gets (as xml) the "SupplCardId" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetSupplCardId();
    
    /**
     * True if has "SupplCardId" element
     */
    boolean isSetSupplCardId();
    
    /**
     * Sets the "SupplCardId" element
     */
    void setSupplCardId(java.lang.String supplCardId);
    
    /**
     * Sets (as xml) the "SupplCardId" element
     */
    void xsetSupplCardId(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type supplCardId);
    
    /**
     * Unsets the "SupplCardId" element
     */
    void unsetSupplCardId();
    
    /**
     * Gets the "CardIndicator" element
     */
    java.lang.String getCardIndicator();
    
    /**
     * Gets (as xml) the "CardIndicator" element
     */
    org.apache.xmlbeans.XmlString xgetCardIndicator();
    
    /**
     * True if has "CardIndicator" element
     */
    boolean isSetCardIndicator();
    
    /**
     * Sets the "CardIndicator" element
     */
    void setCardIndicator(java.lang.String cardIndicator);
    
    /**
     * Sets (as xml) the "CardIndicator" element
     */
    void xsetCardIndicator(org.apache.xmlbeans.XmlString cardIndicator);
    
    /**
     * Unsets the "CardIndicator" element
     */
    void unsetCardIndicator();
    
    /**
     * Gets the "TrnDepositType" element
     */
    java.lang.String getTrnDepositType();
    
    /**
     * Gets (as xml) the "TrnDepositType" element
     */
    com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType xgetTrnDepositType();
    
    /**
     * True if has "TrnDepositType" element
     */
    boolean isSetTrnDepositType();
    
    /**
     * Sets the "TrnDepositType" element
     */
    void setTrnDepositType(java.lang.String trnDepositType);
    
    /**
     * Sets (as xml) the "TrnDepositType" element
     */
    void xsetTrnDepositType(com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType trnDepositType);
    
    /**
     * Unsets the "TrnDepositType" element
     */
    void unsetTrnDepositType();
    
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
     * Gets the "AuthorizationData" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.transactions.TrnAuthRec getAuthorizationData();
    
    /**
     * True if has "AuthorizationData" element
     */
    boolean isSetAuthorizationData();
    
    /**
     * Sets the "AuthorizationData" element
     */
    void setAuthorizationData(com.cibeg.www.esb.financial.objects.v5_5.transactions.TrnAuthRec authorizationData);
    
    /**
     * Appends and returns a new empty "AuthorizationData" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.transactions.TrnAuthRec addNewAuthorizationData();
    
    /**
     * Unsets the "AuthorizationData" element
     */
    void unsetAuthorizationData();
    
    /**
     * Gets the "CancelDt" element
     */
    java.util.Calendar getCancelDt();
    
    /**
     * Gets (as xml) the "CancelDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetCancelDt();
    
    /**
     * True if has "CancelDt" element
     */
    boolean isSetCancelDt();
    
    /**
     * Sets the "CancelDt" element
     */
    void setCancelDt(java.util.Calendar cancelDt);
    
    /**
     * Sets (as xml) the "CancelDt" element
     */
    void xsetCancelDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType cancelDt);
    
    /**
     * Unsets the "CancelDt" element
     */
    void unsetCancelDt();
    
    /**
     * Gets the "PINEntered" element
     */
    java.lang.String getPINEntered();
    
    /**
     * Gets (as xml) the "PINEntered" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC1Type xgetPINEntered();
    
    /**
     * True if has "PINEntered" element
     */
    boolean isSetPINEntered();
    
    /**
     * Sets the "PINEntered" element
     */
    void setPINEntered(java.lang.String pinEntered);
    
    /**
     * Sets (as xml) the "PINEntered" element
     */
    void xsetPINEntered(com.cibeg.www.esb.common.v5_5.simpletypes.NC1Type pinEntered);
    
    /**
     * Unsets the "PINEntered" element
     */
    void unsetPINEntered();
    
    /**
     * Gets the "Country" element
     */
    java.lang.String getCountry();
    
    /**
     * Gets (as xml) the "Country" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type xgetCountry();
    
    /**
     * True if has "Country" element
     */
    boolean isSetCountry();
    
    /**
     * Sets the "Country" element
     */
    void setCountry(java.lang.String country);
    
    /**
     * Sets (as xml) the "Country" element
     */
    void xsetCountry(com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type country);
    
    /**
     * Unsets the "Country" element
     */
    void unsetCountry();
    
    /**
     * Gets the "CamId" element
     */
    java.lang.String getCamId();
    
    /**
     * Gets (as xml) the "CamId" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type xgetCamId();
    
    /**
     * True if has "CamId" element
     */
    boolean isSetCamId();
    
    /**
     * Sets the "CamId" element
     */
    void setCamId(java.lang.String camId);
    
    /**
     * Sets (as xml) the "CamId" element
     */
    void xsetCamId(com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type camId);
    
    /**
     * Unsets the "CamId" element
     */
    void unsetCamId();
    
    /**
     * Gets the "CardLastFourDigits" element
     */
    java.lang.String getCardLastFourDigits();
    
    /**
     * Gets (as xml) the "CardLastFourDigits" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type xgetCardLastFourDigits();
    
    /**
     * True if has "CardLastFourDigits" element
     */
    boolean isSetCardLastFourDigits();
    
    /**
     * Sets the "CardLastFourDigits" element
     */
    void setCardLastFourDigits(java.lang.String cardLastFourDigits);
    
    /**
     * Sets (as xml) the "CardLastFourDigits" element
     */
    void xsetCardLastFourDigits(com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type cardLastFourDigits);
    
    /**
     * Unsets the "CardLastFourDigits" element
     */
    void unsetCardLastFourDigits();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.transactions.CardAuthDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
