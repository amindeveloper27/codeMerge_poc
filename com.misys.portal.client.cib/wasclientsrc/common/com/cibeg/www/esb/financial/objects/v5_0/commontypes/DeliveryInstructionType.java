/*
 * XML Type:  DeliveryInstructionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.commontypes;


/**
 * An XML DeliveryInstructionType(@http://www.cibeg.com/esb/financial/objects/v5.0/commontypes).
 *
 * This is a complex type.
 */
public interface DeliveryInstructionType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DeliveryInstructionType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s5EA23382FB7455A704FEE7A54B3FCE66").resolveHandle("deliveryinstructiontype8f0etype");
    
    /**
     * Gets the "DeliveryMethod" element
     */
    com.cibeg.www.esb.common.v5_0.enums.DeliveryMethodEnumType.Enum getDeliveryMethod();
    
    /**
     * Gets (as xml) the "DeliveryMethod" element
     */
    com.cibeg.www.esb.common.v5_0.enums.DeliveryMethodEnumType xgetDeliveryMethod();
    
    /**
     * True if has "DeliveryMethod" element
     */
    boolean isSetDeliveryMethod();
    
    /**
     * Sets the "DeliveryMethod" element
     */
    void setDeliveryMethod(com.cibeg.www.esb.common.v5_0.enums.DeliveryMethodEnumType.Enum deliveryMethod);
    
    /**
     * Sets (as xml) the "DeliveryMethod" element
     */
    void xsetDeliveryMethod(com.cibeg.www.esb.common.v5_0.enums.DeliveryMethodEnumType deliveryMethod);
    
    /**
     * Unsets the "DeliveryMethod" element
     */
    void unsetDeliveryMethod();
    
    /**
     * Gets the "DeliveryMedia" element
     */
    java.lang.String getDeliveryMedia();
    
    /**
     * Gets (as xml) the "DeliveryMedia" element
     */
    com.cibeg.www.esb.common.v5_0.enums.DeliveryMediaOpenEnumType xgetDeliveryMedia();
    
    /**
     * True if has "DeliveryMedia" element
     */
    boolean isSetDeliveryMedia();
    
    /**
     * Sets the "DeliveryMedia" element
     */
    void setDeliveryMedia(java.lang.String deliveryMedia);
    
    /**
     * Sets (as xml) the "DeliveryMedia" element
     */
    void xsetDeliveryMedia(com.cibeg.www.esb.common.v5_0.enums.DeliveryMediaOpenEnumType deliveryMedia);
    
    /**
     * Unsets the "DeliveryMedia" element
     */
    void unsetDeliveryMedia();
    
    /**
     * Gets the "DeliveryDestination" element
     */
    java.lang.String getDeliveryDestination();
    
    /**
     * Gets (as xml) the "DeliveryDestination" element
     */
    com.cibeg.www.esb.common.v5_0.enums.DeliveryDestinationOpenEnumType xgetDeliveryDestination();
    
    /**
     * True if has "DeliveryDestination" element
     */
    boolean isSetDeliveryDestination();
    
    /**
     * Sets the "DeliveryDestination" element
     */
    void setDeliveryDestination(java.lang.String deliveryDestination);
    
    /**
     * Sets (as xml) the "DeliveryDestination" element
     */
    void xsetDeliveryDestination(com.cibeg.www.esb.common.v5_0.enums.DeliveryDestinationOpenEnumType deliveryDestination);
    
    /**
     * Unsets the "DeliveryDestination" element
     */
    void unsetDeliveryDestination();
    
    /**
     * Gets array of all "Contact" elements
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.ContactType[] getContactArray();
    
    /**
     * Gets ith "Contact" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.ContactType getContactArray(int i);
    
    /**
     * Returns number of "Contact" element
     */
    int sizeOfContactArray();
    
    /**
     * Sets array of all "Contact" element
     */
    void setContactArray(com.cibeg.www.esb.financial.objects.v5_0.commontypes.ContactType[] contactArray);
    
    /**
     * Sets ith "Contact" element
     */
    void setContactArray(int i, com.cibeg.www.esb.financial.objects.v5_0.commontypes.ContactType contact);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Contact" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.ContactType insertNewContact(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Contact" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.ContactType addNewContact();
    
    /**
     * Removes the ith "Contact" element
     */
    void removeContact(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.DeliveryInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
