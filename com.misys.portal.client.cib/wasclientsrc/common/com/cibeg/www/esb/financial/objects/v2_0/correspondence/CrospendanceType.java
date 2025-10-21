/*
 * XML Type:  CrospendanceType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/correspondence
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.correspondence;


/**
 * An XML CrospendanceType(@http://www.cibeg.com/esb/financial/objects/v2.0/correspondence).
 *
 * This is a complex type.
 */
public interface CrospendanceType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CrospendanceType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sFF1D9D76E198CC59CA8D18BC232952AA").resolveHandle("crospendancetype4978type");
    
    /**
     * Gets the "PartyName" element
     */
    java.lang.String getPartyName();
    
    /**
     * Gets (as xml) the "PartyName" element
     */
    org.apache.xmlbeans.XmlString xgetPartyName();
    
    /**
     * Sets the "PartyName" element
     */
    void setPartyName(java.lang.String partyName);
    
    /**
     * Sets (as xml) the "PartyName" element
     */
    void xsetPartyName(org.apache.xmlbeans.XmlString partyName);
    
    /**
     * Gets the "CorrespondenceIdent" element
     */
    java.lang.String getCorrespondenceIdent();
    
    /**
     * Gets (as xml) the "CorrespondenceIdent" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetCorrespondenceIdent();
    
    /**
     * True if has "CorrespondenceIdent" element
     */
    boolean isSetCorrespondenceIdent();
    
    /**
     * Sets the "CorrespondenceIdent" element
     */
    void setCorrespondenceIdent(java.lang.String correspondenceIdent);
    
    /**
     * Sets (as xml) the "CorrespondenceIdent" element
     */
    void xsetCorrespondenceIdent(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type correspondenceIdent);
    
    /**
     * Unsets the "CorrespondenceIdent" element
     */
    void unsetCorrespondenceIdent();
    
    /**
     * Gets the "Desc" element
     */
    java.lang.String getDesc();
    
    /**
     * Gets (as xml) the "Desc" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.NC100Type xgetDesc();
    
    /**
     * True if has "Desc" element
     */
    boolean isSetDesc();
    
    /**
     * Sets the "Desc" element
     */
    void setDesc(java.lang.String desc);
    
    /**
     * Sets (as xml) the "Desc" element
     */
    void xsetDesc(com.cibeg.www.esb.common.v2_0.simpletypes.NC100Type desc);
    
    /**
     * Unsets the "Desc" element
     */
    void unsetDesc();
    
    /**
     * Gets the "Version" element
     */
    java.lang.String getVersion();
    
    /**
     * Gets (as xml) the "Version" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.NC15Type xgetVersion();
    
    /**
     * True if has "Version" element
     */
    boolean isSetVersion();
    
    /**
     * Sets the "Version" element
     */
    void setVersion(java.lang.String version);
    
    /**
     * Sets (as xml) the "Version" element
     */
    void xsetVersion(com.cibeg.www.esb.common.v2_0.simpletypes.NC15Type version);
    
    /**
     * Unsets the "Version" element
     */
    void unsetVersion();
    
    /**
     * Gets the "Subject" element
     */
    java.lang.String getSubject();
    
    /**
     * Gets (as xml) the "Subject" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.NC100Type xgetSubject();
    
    /**
     * True if has "Subject" element
     */
    boolean isSetSubject();
    
    /**
     * Sets the "Subject" element
     */
    void setSubject(java.lang.String subject);
    
    /**
     * Sets (as xml) the "Subject" element
     */
    void xsetSubject(com.cibeg.www.esb.common.v2_0.simpletypes.NC100Type subject);
    
    /**
     * Unsets the "Subject" element
     */
    void unsetSubject();
    
    /**
     * Gets the "MessageBody" element
     */
    java.lang.String getMessageBody();
    
    /**
     * Gets (as xml) the "MessageBody" element
     */
    org.apache.xmlbeans.XmlString xgetMessageBody();
    
    /**
     * Sets the "MessageBody" element
     */
    void setMessageBody(java.lang.String messageBody);
    
    /**
     * Sets (as xml) the "MessageBody" element
     */
    void xsetMessageBody(org.apache.xmlbeans.XmlString messageBody);
    
    /**
     * Gets the "CorrespondenceType" element
     */
    java.lang.String getCorrespondenceType();
    
    /**
     * Gets (as xml) the "CorrespondenceType" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetCorrespondenceType();
    
    /**
     * True if has "CorrespondenceType" element
     */
    boolean isSetCorrespondenceType();
    
    /**
     * Sets the "CorrespondenceType" element
     */
    void setCorrespondenceType(java.lang.String correspondenceType);
    
    /**
     * Sets (as xml) the "CorrespondenceType" element
     */
    void xsetCorrespondenceType(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type correspondenceType);
    
    /**
     * Unsets the "CorrespondenceType" element
     */
    void unsetCorrespondenceType();
    
    /**
     * Gets the "DeliveryMethod" element
     */
    com.cibeg.www.esb.common.v2_0.enums.DeliveryMethodEnumType.Enum getDeliveryMethod();
    
    /**
     * Gets (as xml) the "DeliveryMethod" element
     */
    com.cibeg.www.esb.common.v2_0.enums.DeliveryMethodEnumType xgetDeliveryMethod();
    
    /**
     * Sets the "DeliveryMethod" element
     */
    void setDeliveryMethod(com.cibeg.www.esb.common.v2_0.enums.DeliveryMethodEnumType.Enum deliveryMethod);
    
    /**
     * Sets (as xml) the "DeliveryMethod" element
     */
    void xsetDeliveryMethod(com.cibeg.www.esb.common.v2_0.enums.DeliveryMethodEnumType deliveryMethod);
    
    /**
     * Gets the "DeliveryData" element
     */
    java.lang.String getDeliveryData();
    
    /**
     * Gets (as xml) the "DeliveryData" element
     */
    org.apache.xmlbeans.XmlString xgetDeliveryData();
    
    /**
     * Sets the "DeliveryData" element
     */
    void setDeliveryData(java.lang.String deliveryData);
    
    /**
     * Sets (as xml) the "DeliveryData" element
     */
    void xsetDeliveryData(org.apache.xmlbeans.XmlString deliveryData);
    
    /**
     * Gets the "DeliveryDtTm" element
     */
    java.util.Calendar getDeliveryDtTm();
    
    /**
     * Gets (as xml) the "DeliveryDtTm" element
     */
    org.apache.xmlbeans.XmlDateTime xgetDeliveryDtTm();
    
    /**
     * True if has "DeliveryDtTm" element
     */
    boolean isSetDeliveryDtTm();
    
    /**
     * Sets the "DeliveryDtTm" element
     */
    void setDeliveryDtTm(java.util.Calendar deliveryDtTm);
    
    /**
     * Sets (as xml) the "DeliveryDtTm" element
     */
    void xsetDeliveryDtTm(org.apache.xmlbeans.XmlDateTime deliveryDtTm);
    
    /**
     * Unsets the "DeliveryDtTm" element
     */
    void unsetDeliveryDtTm();
    
    /**
     * Gets the "CampaignIdent" element
     */
    java.lang.String getCampaignIdent();
    
    /**
     * Gets (as xml) the "CampaignIdent" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetCampaignIdent();
    
    /**
     * True if has "CampaignIdent" element
     */
    boolean isSetCampaignIdent();
    
    /**
     * Sets the "CampaignIdent" element
     */
    void setCampaignIdent(java.lang.String campaignIdent);
    
    /**
     * Sets (as xml) the "CampaignIdent" element
     */
    void xsetCampaignIdent(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type campaignIdent);
    
    /**
     * Unsets the "CampaignIdent" element
     */
    void unsetCampaignIdent();
    
    /**
     * Gets the "FormImgLoc" element
     */
    java.lang.String getFormImgLoc();
    
    /**
     * Gets (as xml) the "FormImgLoc" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type xgetFormImgLoc();
    
    /**
     * True if has "FormImgLoc" element
     */
    boolean isSetFormImgLoc();
    
    /**
     * Sets the "FormImgLoc" element
     */
    void setFormImgLoc(java.lang.String formImgLoc);
    
    /**
     * Sets (as xml) the "FormImgLoc" element
     */
    void xsetFormImgLoc(com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type formImgLoc);
    
    /**
     * Unsets the "FormImgLoc" element
     */
    void unsetFormImgLoc();
    
    /**
     * Gets the "BatchNum" element
     */
    java.lang.String getBatchNum();
    
    /**
     * Gets (as xml) the "BatchNum" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetBatchNum();
    
    /**
     * True if has "BatchNum" element
     */
    boolean isSetBatchNum();
    
    /**
     * Sets the "BatchNum" element
     */
    void setBatchNum(java.lang.String batchNum);
    
    /**
     * Sets (as xml) the "BatchNum" element
     */
    void xsetBatchNum(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type batchNum);
    
    /**
     * Unsets the "BatchNum" element
     */
    void unsetBatchNum();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.correspondence.CrospendanceType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
