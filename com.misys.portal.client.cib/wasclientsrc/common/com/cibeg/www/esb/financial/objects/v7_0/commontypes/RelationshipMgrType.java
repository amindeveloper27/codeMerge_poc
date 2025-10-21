/*
 * XML Type:  RelationshipMgrType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.commontypes;


/**
 * An XML RelationshipMgrType(@http://www.cibeg.com/esb/financial/objects/v7.0/commontypes).
 *
 * This is a complex type.
 */
public interface RelationshipMgrType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RelationshipMgrType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("relationshipmgrtype6bd6type");
    
    /**
     * Gets the "RelationshipMgrIdent" element
     */
    java.lang.String getRelationshipMgrIdent();
    
    /**
     * Gets (as xml) the "RelationshipMgrIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetRelationshipMgrIdent();
    
    /**
     * True if has "RelationshipMgrIdent" element
     */
    boolean isSetRelationshipMgrIdent();
    
    /**
     * Sets the "RelationshipMgrIdent" element
     */
    void setRelationshipMgrIdent(java.lang.String relationshipMgrIdent);
    
    /**
     * Sets (as xml) the "RelationshipMgrIdent" element
     */
    void xsetRelationshipMgrIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type relationshipMgrIdent);
    
    /**
     * Unsets the "RelationshipMgrIdent" element
     */
    void unsetRelationshipMgrIdent();
    
    /**
     * Gets the "Desc" element
     */
    java.lang.String getDesc();
    
    /**
     * Gets (as xml) the "Desc" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.Desc xgetDesc();
    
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
    void xsetDesc(com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.Desc desc);
    
    /**
     * Unsets the "Desc" element
     */
    void unsetDesc();
    
    /**
     * Gets the "RelationshipRole" element
     */
    java.lang.String getRelationshipRole();
    
    /**
     * Gets (as xml) the "RelationshipRole" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.RelationshipRole xgetRelationshipRole();
    
    /**
     * True if has "RelationshipRole" element
     */
    boolean isSetRelationshipRole();
    
    /**
     * Sets the "RelationshipRole" element
     */
    void setRelationshipRole(java.lang.String relationshipRole);
    
    /**
     * Sets (as xml) the "RelationshipRole" element
     */
    void xsetRelationshipRole(com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.RelationshipRole relationshipRole);
    
    /**
     * Unsets the "RelationshipRole" element
     */
    void unsetRelationshipRole();
    
    /**
     * Gets the "DepCode" element
     */
    java.lang.String getDepCode();
    
    /**
     * Gets (as xml) the "DepCode" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.DepCode xgetDepCode();
    
    /**
     * True if has "DepCode" element
     */
    boolean isSetDepCode();
    
    /**
     * Sets the "DepCode" element
     */
    void setDepCode(java.lang.String depCode);
    
    /**
     * Sets (as xml) the "DepCode" element
     */
    void xsetDepCode(com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.DepCode depCode);
    
    /**
     * Unsets the "DepCode" element
     */
    void unsetDepCode();
    
    /**
     * An XML Desc(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType$Desc.
     */
    public interface Desc extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Desc.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("desc07d3elemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.Desc newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.Desc) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.Desc newInstance() {
              return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.Desc) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.Desc newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.Desc) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML RelationshipRole(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType$RelationshipRole.
     */
    public interface RelationshipRole extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RelationshipRole.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("relationshiprolebed0elemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.RelationshipRole newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.RelationshipRole) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.RelationshipRole newInstance() {
              return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.RelationshipRole) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.RelationshipRole newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.RelationshipRole) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML DepCode(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType$DepCode.
     */
    public interface DepCode extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DepCode.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("depcode08ceelemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.DepCode newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.DepCode) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.DepCode newInstance() {
              return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.DepCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.DepCode newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType.DepCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
