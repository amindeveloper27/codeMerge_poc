/*
 * XML Type:  IssueCardInfo
 * Namespace: http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment;


/**
 * An XML IssueCardInfo(@http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment).
 *
 * This is a complex type.
 */
public interface IssueCardInfo extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(IssueCardInfo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("issuecardinfo16dctype");
    
    /**
     * Gets the "AcctNum" element
     */
    java.lang.String getAcctNum();
    
    /**
     * Gets (as xml) the "AcctNum" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType xgetAcctNum();
    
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
    void xsetAcctNum(com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType acctNum);
    
    /**
     * Unsets the "AcctNum" element
     */
    void unsetAcctNum();
    
    /**
     * Gets array of all "RelatedAcct" elements
     */
    java.lang.String[] getRelatedAcctArray();
    
    /**
     * Gets ith "RelatedAcct" element
     */
    java.lang.String getRelatedAcctArray(int i);
    
    /**
     * Gets (as xml) array of all "RelatedAcct" elements
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType[] xgetRelatedAcctArray();
    
    /**
     * Gets (as xml) ith "RelatedAcct" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType xgetRelatedAcctArray(int i);
    
    /**
     * Returns number of "RelatedAcct" element
     */
    int sizeOfRelatedAcctArray();
    
    /**
     * Sets array of all "RelatedAcct" element
     */
    void setRelatedAcctArray(java.lang.String[] relatedAcctArray);
    
    /**
     * Sets ith "RelatedAcct" element
     */
    void setRelatedAcctArray(int i, java.lang.String relatedAcct);
    
    /**
     * Sets (as xml) array of all "RelatedAcct" element
     */
    void xsetRelatedAcctArray(com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType[] relatedAcctArray);
    
    /**
     * Sets (as xml) ith "RelatedAcct" element
     */
    void xsetRelatedAcctArray(int i, com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType relatedAcct);
    
    /**
     * Inserts the value as the ith "RelatedAcct" element
     */
    void insertRelatedAcct(int i, java.lang.String relatedAcct);
    
    /**
     * Appends the value as the last "RelatedAcct" element
     */
    void addRelatedAcct(java.lang.String relatedAcct);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "RelatedAcct" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType insertNewRelatedAcct(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "RelatedAcct" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType addNewRelatedAcct();
    
    /**
     * Removes the ith "RelatedAcct" element
     */
    void removeRelatedAcct(int i);
    
    /**
     * Gets the "EmbossName" element
     */
    java.lang.String getEmbossName();
    
    /**
     * Gets (as xml) the "EmbossName" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type xgetEmbossName();
    
    /**
     * True if has "EmbossName" element
     */
    boolean isSetEmbossName();
    
    /**
     * Sets the "EmbossName" element
     */
    void setEmbossName(java.lang.String embossName);
    
    /**
     * Sets (as xml) the "EmbossName" element
     */
    void xsetEmbossName(com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type embossName);
    
    /**
     * Unsets the "EmbossName" element
     */
    void unsetEmbossName();
    
    /**
     * Gets the "EmbossName2" element
     */
    java.lang.String getEmbossName2();
    
    /**
     * Gets (as xml) the "EmbossName2" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type xgetEmbossName2();
    
    /**
     * True if has "EmbossName2" element
     */
    boolean isSetEmbossName2();
    
    /**
     * Sets the "EmbossName2" element
     */
    void setEmbossName2(java.lang.String embossName2);
    
    /**
     * Sets (as xml) the "EmbossName2" element
     */
    void xsetEmbossName2(com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type embossName2);
    
    /**
     * Unsets the "EmbossName2" element
     */
    void unsetEmbossName2();
    
    /**
     * Gets the "OwnerParty" element
     */
    java.lang.String getOwnerParty();
    
    /**
     * Gets (as xml) the "OwnerParty" element
     */
    com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType xgetOwnerParty();
    
    /**
     * True if has "OwnerParty" element
     */
    boolean isSetOwnerParty();
    
    /**
     * Sets the "OwnerParty" element
     */
    void setOwnerParty(java.lang.String ownerParty);
    
    /**
     * Sets (as xml) the "OwnerParty" element
     */
    void xsetOwnerParty(com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType ownerParty);
    
    /**
     * Unsets the "OwnerParty" element
     */
    void unsetOwnerParty();
    
    /**
     * Gets the "CardType" element
     */
    java.lang.String getCardType();
    
    /**
     * Gets (as xml) the "CardType" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type xgetCardType();
    
    /**
     * Sets the "CardType" element
     */
    void setCardType(java.lang.String cardType);
    
    /**
     * Sets (as xml) the "CardType" element
     */
    void xsetCardType(com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type cardType);
    
    /**
     * Gets the "FeeCalcInd" element
     */
    java.lang.String getFeeCalcInd();
    
    /**
     * Gets (as xml) the "FeeCalcInd" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type xgetFeeCalcInd();
    
    /**
     * True if has "FeeCalcInd" element
     */
    boolean isSetFeeCalcInd();
    
    /**
     * Sets the "FeeCalcInd" element
     */
    void setFeeCalcInd(java.lang.String feeCalcInd);
    
    /**
     * Sets (as xml) the "FeeCalcInd" element
     */
    void xsetFeeCalcInd(com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type feeCalcInd);
    
    /**
     * Unsets the "FeeCalcInd" element
     */
    void unsetFeeCalcInd();
    
    /**
     * Gets the "FeeCusCompInd" element
     */
    java.lang.String getFeeCusCompInd();
    
    /**
     * Gets (as xml) the "FeeCusCompInd" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type xgetFeeCusCompInd();
    
    /**
     * True if has "FeeCusCompInd" element
     */
    boolean isSetFeeCusCompInd();
    
    /**
     * Sets the "FeeCusCompInd" element
     */
    void setFeeCusCompInd(java.lang.String feeCusCompInd);
    
    /**
     * Sets (as xml) the "FeeCusCompInd" element
     */
    void xsetFeeCusCompInd(com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type feeCusCompInd);
    
    /**
     * Unsets the "FeeCusCompInd" element
     */
    void unsetFeeCusCompInd();
    
    /**
     * Gets the "DebitAcct" element
     */
    java.lang.String getDebitAcct();
    
    /**
     * Gets (as xml) the "DebitAcct" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType xgetDebitAcct();
    
    /**
     * True if has "DebitAcct" element
     */
    boolean isSetDebitAcct();
    
    /**
     * Sets the "DebitAcct" element
     */
    void setDebitAcct(java.lang.String debitAcct);
    
    /**
     * Sets (as xml) the "DebitAcct" element
     */
    void xsetDebitAcct(com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType debitAcct);
    
    /**
     * Unsets the "DebitAcct" element
     */
    void unsetDebitAcct();
    
    /**
     * Gets the "CardIdent" element
     */
    java.lang.String getCardIdent();
    
    /**
     * Gets (as xml) the "CardIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetCardIdent();
    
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
    void xsetCardIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type cardIdent);
    
    /**
     * Unsets the "CardIdent" element
     */
    void unsetCardIdent();
    
    /**
     * Gets the "BranchId" element
     */
    java.lang.String getBranchId();
    
    /**
     * Gets (as xml) the "BranchId" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type xgetBranchId();
    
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
    void xsetBranchId(com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type branchId);
    
    /**
     * Unsets the "BranchId" element
     */
    void unsetBranchId();
    
    /**
     * Gets the "IDType" element
     */
    java.lang.String getIDType();
    
    /**
     * Gets (as xml) the "IDType" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.N1Type xgetIDType();
    
    /**
     * True if has "IDType" element
     */
    boolean isSetIDType();
    
    /**
     * Sets the "IDType" element
     */
    void setIDType(java.lang.String idType);
    
    /**
     * Sets (as xml) the "IDType" element
     */
    void xsetIDType(com.cibeg.www.esb.common.v7_0.simpletypes.N1Type idType);
    
    /**
     * Unsets the "IDType" element
     */
    void unsetIDType();
    
    /**
     * Gets the "IDNumber" element
     */
    java.lang.String getIDNumber();
    
    /**
     * Gets (as xml) the "IDNumber" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetIDNumber();
    
    /**
     * True if has "IDNumber" element
     */
    boolean isSetIDNumber();
    
    /**
     * Sets the "IDNumber" element
     */
    void setIDNumber(java.lang.String idNumber);
    
    /**
     * Sets (as xml) the "IDNumber" element
     */
    void xsetIDNumber(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type idNumber);
    
    /**
     * Unsets the "IDNumber" element
     */
    void unsetIDNumber();
    
    /**
     * Gets the "IDIssuancePlace" element
     */
    java.lang.String getIDIssuancePlace();
    
    /**
     * Gets (as xml) the "IDIssuancePlace" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetIDIssuancePlace();
    
    /**
     * True if has "IDIssuancePlace" element
     */
    boolean isSetIDIssuancePlace();
    
    /**
     * Sets the "IDIssuancePlace" element
     */
    void setIDIssuancePlace(java.lang.String idIssuancePlace);
    
    /**
     * Sets (as xml) the "IDIssuancePlace" element
     */
    void xsetIDIssuancePlace(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type idIssuancePlace);
    
    /**
     * Unsets the "IDIssuancePlace" element
     */
    void unsetIDIssuancePlace();
    
    /**
     * Gets the "IDIssuanceDate" element
     */
    java.util.Calendar getIDIssuanceDate();
    
    /**
     * Gets (as xml) the "IDIssuanceDate" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetIDIssuanceDate();
    
    /**
     * True if has "IDIssuanceDate" element
     */
    boolean isSetIDIssuanceDate();
    
    /**
     * Sets the "IDIssuanceDate" element
     */
    void setIDIssuanceDate(java.util.Calendar idIssuanceDate);
    
    /**
     * Sets (as xml) the "IDIssuanceDate" element
     */
    void xsetIDIssuanceDate(com.cibeg.www.esb.common.v7_0.simpletypes.DateType idIssuanceDate);
    
    /**
     * Unsets the "IDIssuanceDate" element
     */
    void unsetIDIssuanceDate();
    
    /**
     * Gets the "IDExpiryDate" element
     */
    java.util.Calendar getIDExpiryDate();
    
    /**
     * Gets (as xml) the "IDExpiryDate" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetIDExpiryDate();
    
    /**
     * True if has "IDExpiryDate" element
     */
    boolean isSetIDExpiryDate();
    
    /**
     * Sets the "IDExpiryDate" element
     */
    void setIDExpiryDate(java.util.Calendar idExpiryDate);
    
    /**
     * Sets (as xml) the "IDExpiryDate" element
     */
    void xsetIDExpiryDate(com.cibeg.www.esb.common.v7_0.simpletypes.DateType idExpiryDate);
    
    /**
     * Unsets the "IDExpiryDate" element
     */
    void unsetIDExpiryDate();
    
    /**
     * Gets the "CustomerInfo" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType getCustomerInfo();
    
    /**
     * True if has "CustomerInfo" element
     */
    boolean isSetCustomerInfo();
    
    /**
     * Sets the "CustomerInfo" element
     */
    void setCustomerInfo(com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType customerInfo);
    
    /**
     * Appends and returns a new empty "CustomerInfo" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType addNewCustomerInfo();
    
    /**
     * Unsets the "CustomerInfo" element
     */
    void unsetCustomerInfo();
    
    /**
     * Gets the "PurposeOfIssuance" element
     */
    java.lang.String getPurposeOfIssuance();
    
    /**
     * Gets (as xml) the "PurposeOfIssuance" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetPurposeOfIssuance();
    
    /**
     * True if has "PurposeOfIssuance" element
     */
    boolean isSetPurposeOfIssuance();
    
    /**
     * Sets the "PurposeOfIssuance" element
     */
    void setPurposeOfIssuance(java.lang.String purposeOfIssuance);
    
    /**
     * Sets (as xml) the "PurposeOfIssuance" element
     */
    void xsetPurposeOfIssuance(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type purposeOfIssuance);
    
    /**
     * Unsets the "PurposeOfIssuance" element
     */
    void unsetPurposeOfIssuance();
    
    /**
     * Gets the "RiskCategory" element
     */
    java.lang.String getRiskCategory();
    
    /**
     * Gets (as xml) the "RiskCategory" element
     */
    org.apache.xmlbeans.XmlString xgetRiskCategory();
    
    /**
     * True if has "RiskCategory" element
     */
    boolean isSetRiskCategory();
    
    /**
     * Sets the "RiskCategory" element
     */
    void setRiskCategory(java.lang.String riskCategory);
    
    /**
     * Sets (as xml) the "RiskCategory" element
     */
    void xsetRiskCategory(org.apache.xmlbeans.XmlString riskCategory);
    
    /**
     * Unsets the "RiskCategory" element
     */
    void unsetRiskCategory();
    
    /**
     * Gets the "BranchNo" element
     */
    java.lang.String getBranchNo();
    
    /**
     * Gets (as xml) the "BranchNo" element
     */
    org.apache.xmlbeans.XmlString xgetBranchNo();
    
    /**
     * True if has "BranchNo" element
     */
    boolean isSetBranchNo();
    
    /**
     * Sets the "BranchNo" element
     */
    void setBranchNo(java.lang.String branchNo);
    
    /**
     * Sets (as xml) the "BranchNo" element
     */
    void xsetBranchNo(org.apache.xmlbeans.XmlString branchNo);
    
    /**
     * Unsets the "BranchNo" element
     */
    void unsetBranchNo();
    
    /**
     * Gets the "Controls" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType getControls();
    
    /**
     * True if has "Controls" element
     */
    boolean isSetControls();
    
    /**
     * Sets the "Controls" element
     */
    void setControls(com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType controls);
    
    /**
     * Appends and returns a new empty "Controls" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType addNewControls();
    
    /**
     * Unsets the "Controls" element
     */
    void unsetControls();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo newInstance() {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
