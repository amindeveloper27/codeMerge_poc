/*
 * XML Type:  CorporateFinancialsInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party;


/**
 * An XML CorporateFinancialsInfoType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public interface CorporateFinancialsInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CorporateFinancialsInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("corporatefinancialsinfotype91ebtype");
    
    /**
     * Gets the "TotalAssets" element
     */
    java.lang.String getTotalAssets();
    
    /**
     * Gets (as xml) the "TotalAssets" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetTotalAssets();
    
    /**
     * True if has "TotalAssets" element
     */
    boolean isSetTotalAssets();
    
    /**
     * Sets the "TotalAssets" element
     */
    void setTotalAssets(java.lang.String totalAssets);
    
    /**
     * Sets (as xml) the "TotalAssets" element
     */
    void xsetTotalAssets(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type totalAssets);
    
    /**
     * Unsets the "TotalAssets" element
     */
    void unsetTotalAssets();
    
    /**
     * Gets the "SalesVolume" element
     */
    java.lang.String getSalesVolume();
    
    /**
     * Gets (as xml) the "SalesVolume" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetSalesVolume();
    
    /**
     * True if has "SalesVolume" element
     */
    boolean isSetSalesVolume();
    
    /**
     * Sets the "SalesVolume" element
     */
    void setSalesVolume(java.lang.String salesVolume);
    
    /**
     * Sets (as xml) the "SalesVolume" element
     */
    void xsetSalesVolume(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type salesVolume);
    
    /**
     * Unsets the "SalesVolume" element
     */
    void unsetSalesVolume();
    
    /**
     * Gets the "BalanceSheetDate" element
     */
    java.util.Calendar getBalanceSheetDate();
    
    /**
     * Gets (as xml) the "BalanceSheetDate" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetBalanceSheetDate();
    
    /**
     * True if has "BalanceSheetDate" element
     */
    boolean isSetBalanceSheetDate();
    
    /**
     * Sets the "BalanceSheetDate" element
     */
    void setBalanceSheetDate(java.util.Calendar balanceSheetDate);
    
    /**
     * Sets (as xml) the "BalanceSheetDate" element
     */
    void xsetBalanceSheetDate(com.cibeg.www.esb.common.v7_0.simpletypes.DateType balanceSheetDate);
    
    /**
     * Unsets the "BalanceSheetDate" element
     */
    void unsetBalanceSheetDate();
    
    /**
     * Gets the "PaidCapital" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getPaidCapital();
    
    /**
     * True if has "PaidCapital" element
     */
    boolean isSetPaidCapital();
    
    /**
     * Sets the "PaidCapital" element
     */
    void setPaidCapital(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType paidCapital);
    
    /**
     * Appends and returns a new empty "PaidCapital" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewPaidCapital();
    
    /**
     * Unsets the "PaidCapital" element
     */
    void unsetPaidCapital();
    
    /**
     * Gets the "TotalPaidCapital" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType getTotalPaidCapital();
    
    /**
     * True if has "TotalPaidCapital" element
     */
    boolean isSetTotalPaidCapital();
    
    /**
     * Sets the "TotalPaidCapital" element
     */
    void setTotalPaidCapital(com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType totalPaidCapital);
    
    /**
     * Appends and returns a new empty "TotalPaidCapital" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType addNewTotalPaidCapital();
    
    /**
     * Unsets the "TotalPaidCapital" element
     */
    void unsetTotalPaidCapital();
    
    /**
     * Gets the "TotalFacilities" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType getTotalFacilities();
    
    /**
     * True if has "TotalFacilities" element
     */
    boolean isSetTotalFacilities();
    
    /**
     * Sets the "TotalFacilities" element
     */
    void setTotalFacilities(com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType totalFacilities);
    
    /**
     * Appends and returns a new empty "TotalFacilities" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType addNewTotalFacilities();
    
    /**
     * Unsets the "TotalFacilities" element
     */
    void unsetTotalFacilities();
    
    /**
     * Gets the "TotalCachCollateral" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType getTotalCachCollateral();
    
    /**
     * True if has "TotalCachCollateral" element
     */
    boolean isSetTotalCachCollateral();
    
    /**
     * Sets the "TotalCachCollateral" element
     */
    void setTotalCachCollateral(com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType totalCachCollateral);
    
    /**
     * Appends and returns a new empty "TotalCachCollateral" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType addNewTotalCachCollateral();
    
    /**
     * Unsets the "TotalCachCollateral" element
     */
    void unsetTotalCachCollateral();
    
    /**
     * Gets the "AnnualSales" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getAnnualSales();
    
    /**
     * True if has "AnnualSales" element
     */
    boolean isSetAnnualSales();
    
    /**
     * Sets the "AnnualSales" element
     */
    void setAnnualSales(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType annualSales);
    
    /**
     * Appends and returns a new empty "AnnualSales" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewAnnualSales();
    
    /**
     * Unsets the "AnnualSales" element
     */
    void unsetAnnualSales();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateFinancialsInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
