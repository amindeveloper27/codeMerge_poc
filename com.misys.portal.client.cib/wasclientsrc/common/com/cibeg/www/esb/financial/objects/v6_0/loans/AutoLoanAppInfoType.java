/*
 * XML Type:  AutoLoanAppInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.loans;


/**
 * An XML AutoLoanAppInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/loans).
 *
 * This is a complex type.
 */
public interface AutoLoanAppInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AutoLoanAppInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("autoloanappinfotype785atype");
    
    /**
     * Gets the "LoanAmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getLoanAmt();
    
    /**
     * True if has "LoanAmt" element
     */
    boolean isSetLoanAmt();
    
    /**
     * Sets the "LoanAmt" element
     */
    void setLoanAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType loanAmt);
    
    /**
     * Appends and returns a new empty "LoanAmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewLoanAmt();
    
    /**
     * Unsets the "LoanAmt" element
     */
    void unsetLoanAmt();
    
    /**
     * Gets the "LoanType" element
     */
    java.lang.String getLoanType();
    
    /**
     * Gets (as xml) the "LoanType" element
     */
    com.cibeg.www.esb.common.v6_0.enums.LoanTypeEnumType xgetLoanType();
    
    /**
     * True if has "LoanType" element
     */
    boolean isSetLoanType();
    
    /**
     * Sets the "LoanType" element
     */
    void setLoanType(java.lang.String loanType);
    
    /**
     * Sets (as xml) the "LoanType" element
     */
    void xsetLoanType(com.cibeg.www.esb.common.v6_0.enums.LoanTypeEnumType loanType);
    
    /**
     * Unsets the "LoanType" element
     */
    void unsetLoanType();
    
    /**
     * Gets the "AnnuityType" element
     */
    com.cibeg.www.esb.common.v6_0.enums.LoanApplicationAnnuityType.Enum getAnnuityType();
    
    /**
     * Gets (as xml) the "AnnuityType" element
     */
    com.cibeg.www.esb.common.v6_0.enums.LoanApplicationAnnuityType xgetAnnuityType();
    
    /**
     * True if has "AnnuityType" element
     */
    boolean isSetAnnuityType();
    
    /**
     * Sets the "AnnuityType" element
     */
    void setAnnuityType(com.cibeg.www.esb.common.v6_0.enums.LoanApplicationAnnuityType.Enum annuityType);
    
    /**
     * Sets (as xml) the "AnnuityType" element
     */
    void xsetAnnuityType(com.cibeg.www.esb.common.v6_0.enums.LoanApplicationAnnuityType annuityType);
    
    /**
     * Unsets the "AnnuityType" element
     */
    void unsetAnnuityType();
    
    /**
     * Gets the "Interest" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType getInterest();
    
    /**
     * True if has "Interest" element
     */
    boolean isSetInterest();
    
    /**
     * Sets the "Interest" element
     */
    void setInterest(com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType interest);
    
    /**
     * Appends and returns a new empty "Interest" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType addNewInterest();
    
    /**
     * Unsets the "Interest" element
     */
    void unsetInterest();
    
    /**
     * Gets array of all "Charges" elements
     */
    com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType[] getChargesArray();
    
    /**
     * Gets ith "Charges" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType getChargesArray(int i);
    
    /**
     * Returns number of "Charges" element
     */
    int sizeOfChargesArray();
    
    /**
     * Sets array of all "Charges" element
     */
    void setChargesArray(com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType[] chargesArray);
    
    /**
     * Sets ith "Charges" element
     */
    void setChargesArray(int i, com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType charges);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Charges" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType insertNewCharges(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Charges" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType addNewCharges();
    
    /**
     * Removes the ith "Charges" element
     */
    void removeCharges(int i);
    
    /**
     * Gets the "Instalment" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.InstalmentType getInstalment();
    
    /**
     * True if has "Instalment" element
     */
    boolean isSetInstalment();
    
    /**
     * Sets the "Instalment" element
     */
    void setInstalment(com.cibeg.www.esb.financial.objects.v6_0.commontypes.InstalmentType instalment);
    
    /**
     * Appends and returns a new empty "Instalment" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.InstalmentType addNewInstalment();
    
    /**
     * Unsets the "Instalment" element
     */
    void unsetInstalment();
    
    /**
     * Gets the "VehicleInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.VehicleType getVehicleInfo();
    
    /**
     * True if has "VehicleInfo" element
     */
    boolean isSetVehicleInfo();
    
    /**
     * Sets the "VehicleInfo" element
     */
    void setVehicleInfo(com.cibeg.www.esb.financial.objects.v6_0.loans.VehicleType vehicleInfo);
    
    /**
     * Appends and returns a new empty "VehicleInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.VehicleType addNewVehicleInfo();
    
    /**
     * Unsets the "VehicleInfo" element
     */
    void unsetVehicleInfo();
    
    /**
     * Gets the "GuarantorInd" element
     */
    boolean getGuarantorInd();
    
    /**
     * Gets (as xml) the "GuarantorInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetGuarantorInd();
    
    /**
     * True if has "GuarantorInd" element
     */
    boolean isSetGuarantorInd();
    
    /**
     * Sets the "GuarantorInd" element
     */
    void setGuarantorInd(boolean guarantorInd);
    
    /**
     * Sets (as xml) the "GuarantorInd" element
     */
    void xsetGuarantorInd(org.apache.xmlbeans.XmlBoolean guarantorInd);
    
    /**
     * Unsets the "GuarantorInd" element
     */
    void unsetGuarantorInd();
    
    /**
     * Gets the "Term" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.TermType getTerm();
    
    /**
     * True if has "Term" element
     */
    boolean isSetTerm();
    
    /**
     * Sets the "Term" element
     */
    void setTerm(com.cibeg.www.esb.financial.objects.v6_0.commontypes.TermType term);
    
    /**
     * Appends and returns a new empty "Term" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.TermType addNewTerm();
    
    /**
     * Unsets the "Term" element
     */
    void unsetTerm();
    
    /**
     * Gets the "RepayFreq" element
     */
    java.lang.String getRepayFreq();
    
    /**
     * Gets (as xml) the "RepayFreq" element
     */
    com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType xgetRepayFreq();
    
    /**
     * True if has "RepayFreq" element
     */
    boolean isSetRepayFreq();
    
    /**
     * Sets the "RepayFreq" element
     */
    void setRepayFreq(java.lang.String repayFreq);
    
    /**
     * Sets (as xml) the "RepayFreq" element
     */
    void xsetRepayFreq(com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType repayFreq);
    
    /**
     * Unsets the "RepayFreq" element
     */
    void unsetRepayFreq();
    
    /**
     * Gets the "StartDt" element
     */
    java.util.Calendar getStartDt();
    
    /**
     * Gets (as xml) the "StartDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetStartDt();
    
    /**
     * True if has "StartDt" element
     */
    boolean isSetStartDt();
    
    /**
     * Sets the "StartDt" element
     */
    void setStartDt(java.util.Calendar startDt);
    
    /**
     * Sets (as xml) the "StartDt" element
     */
    void xsetStartDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType startDt);
    
    /**
     * Unsets the "StartDt" element
     */
    void unsetStartDt();
    
    /**
     * Gets the "EndDt" element
     */
    java.util.Calendar getEndDt();
    
    /**
     * Gets (as xml) the "EndDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetEndDt();
    
    /**
     * True if has "EndDt" element
     */
    boolean isSetEndDt();
    
    /**
     * Sets the "EndDt" element
     */
    void setEndDt(java.util.Calendar endDt);
    
    /**
     * Sets (as xml) the "EndDt" element
     */
    void xsetEndDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType endDt);
    
    /**
     * Unsets the "EndDt" element
     */
    void unsetEndDt();
    
    /**
     * Gets the "CalcInd" element
     */
    boolean getCalcInd();
    
    /**
     * Gets (as xml) the "CalcInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetCalcInd();
    
    /**
     * True if has "CalcInd" element
     */
    boolean isSetCalcInd();
    
    /**
     * Sets the "CalcInd" element
     */
    void setCalcInd(boolean calcInd);
    
    /**
     * Sets (as xml) the "CalcInd" element
     */
    void xsetCalcInd(org.apache.xmlbeans.XmlBoolean calcInd);
    
    /**
     * Unsets the "CalcInd" element
     */
    void unsetCalcInd();
    
    /**
     * Gets the "Segment" element
     */
    java.lang.String getSegment();
    
    /**
     * Gets (as xml) the "Segment" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetSegment();
    
    /**
     * True if has "Segment" element
     */
    boolean isSetSegment();
    
    /**
     * Sets the "Segment" element
     */
    void setSegment(java.lang.String segment);
    
    /**
     * Sets (as xml) the "Segment" element
     */
    void xsetSegment(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type segment);
    
    /**
     * Unsets the "Segment" element
     */
    void unsetSegment();
    
    /**
     * Gets array of all "SuppEntity" elements
     */
    java.lang.String[] getSuppEntityArray();
    
    /**
     * Gets ith "SuppEntity" element
     */
    java.lang.String getSuppEntityArray(int i);
    
    /**
     * Gets (as xml) array of all "SuppEntity" elements
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type[] xgetSuppEntityArray();
    
    /**
     * Gets (as xml) ith "SuppEntity" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetSuppEntityArray(int i);
    
    /**
     * Returns number of "SuppEntity" element
     */
    int sizeOfSuppEntityArray();
    
    /**
     * Sets array of all "SuppEntity" element
     */
    void setSuppEntityArray(java.lang.String[] suppEntityArray);
    
    /**
     * Sets ith "SuppEntity" element
     */
    void setSuppEntityArray(int i, java.lang.String suppEntity);
    
    /**
     * Sets (as xml) array of all "SuppEntity" element
     */
    void xsetSuppEntityArray(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type[] suppEntityArray);
    
    /**
     * Sets (as xml) ith "SuppEntity" element
     */
    void xsetSuppEntityArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type suppEntity);
    
    /**
     * Inserts the value as the ith "SuppEntity" element
     */
    void insertSuppEntity(int i, java.lang.String suppEntity);
    
    /**
     * Appends the value as the last "SuppEntity" element
     */
    void addSuppEntity(java.lang.String suppEntity);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SuppEntity" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type insertNewSuppEntity(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SuppEntity" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type addNewSuppEntity();
    
    /**
     * Removes the ith "SuppEntity" element
     */
    void removeSuppEntity(int i);
    
    /**
     * Gets array of all "EntityRef" elements
     */
    java.lang.String[] getEntityRefArray();
    
    /**
     * Gets ith "EntityRef" element
     */
    java.lang.String getEntityRefArray(int i);
    
    /**
     * Gets (as xml) array of all "EntityRef" elements
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type[] xgetEntityRefArray();
    
    /**
     * Gets (as xml) ith "EntityRef" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetEntityRefArray(int i);
    
    /**
     * Returns number of "EntityRef" element
     */
    int sizeOfEntityRefArray();
    
    /**
     * Sets array of all "EntityRef" element
     */
    void setEntityRefArray(java.lang.String[] entityRefArray);
    
    /**
     * Sets ith "EntityRef" element
     */
    void setEntityRefArray(int i, java.lang.String entityRef);
    
    /**
     * Sets (as xml) array of all "EntityRef" element
     */
    void xsetEntityRefArray(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type[] entityRefArray);
    
    /**
     * Sets (as xml) ith "EntityRef" element
     */
    void xsetEntityRefArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type entityRef);
    
    /**
     * Inserts the value as the ith "EntityRef" element
     */
    void insertEntityRef(int i, java.lang.String entityRef);
    
    /**
     * Appends the value as the last "EntityRef" element
     */
    void addEntityRef(java.lang.String entityRef);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "EntityRef" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type insertNewEntityRef(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "EntityRef" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type addNewEntityRef();
    
    /**
     * Removes the ith "EntityRef" element
     */
    void removeEntityRef(int i);
    
    /**
     * Gets array of all "CMRelation" elements
     */
    java.lang.String[] getCMRelationArray();
    
    /**
     * Gets ith "CMRelation" element
     */
    java.lang.String getCMRelationArray(int i);
    
    /**
     * Gets (as xml) array of all "CMRelation" elements
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type[] xgetCMRelationArray();
    
    /**
     * Gets (as xml) ith "CMRelation" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetCMRelationArray(int i);
    
    /**
     * Returns number of "CMRelation" element
     */
    int sizeOfCMRelationArray();
    
    /**
     * Sets array of all "CMRelation" element
     */
    void setCMRelationArray(java.lang.String[] cmRelationArray);
    
    /**
     * Sets ith "CMRelation" element
     */
    void setCMRelationArray(int i, java.lang.String cmRelation);
    
    /**
     * Sets (as xml) array of all "CMRelation" element
     */
    void xsetCMRelationArray(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type[] cmRelationArray);
    
    /**
     * Sets (as xml) ith "CMRelation" element
     */
    void xsetCMRelationArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type cmRelation);
    
    /**
     * Inserts the value as the ith "CMRelation" element
     */
    void insertCMRelation(int i, java.lang.String cmRelation);
    
    /**
     * Appends the value as the last "CMRelation" element
     */
    void addCMRelation(java.lang.String cmRelation);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CMRelation" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type insertNewCMRelation(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CMRelation" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type addNewCMRelation();
    
    /**
     * Removes the ith "CMRelation" element
     */
    void removeCMRelation(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.AutoLoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
