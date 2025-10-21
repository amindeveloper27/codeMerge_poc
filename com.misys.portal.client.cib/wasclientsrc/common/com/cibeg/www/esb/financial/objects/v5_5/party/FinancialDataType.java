/*
 * XML Type:  FinancialDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.party;


/**
 * An XML FinancialDataType(@http://www.cibeg.com/esb/financial/objects/v5.5/party).
 *
 * This is a complex type.
 */
public interface FinancialDataType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FinancialDataType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("financialdatatypee8a4type");
    
    /**
     * Gets the "FinancialType" element
     */
    com.cibeg.www.esb.common.v5_5.enums.FinancialTypeEnumType.Enum getFinancialType();
    
    /**
     * Gets (as xml) the "FinancialType" element
     */
    com.cibeg.www.esb.common.v5_5.enums.FinancialTypeEnumType xgetFinancialType();
    
    /**
     * True if has "FinancialType" element
     */
    boolean isSetFinancialType();
    
    /**
     * Sets the "FinancialType" element
     */
    void setFinancialType(com.cibeg.www.esb.common.v5_5.enums.FinancialTypeEnumType.Enum financialType);
    
    /**
     * Sets (as xml) the "FinancialType" element
     */
    void xsetFinancialType(com.cibeg.www.esb.common.v5_5.enums.FinancialTypeEnumType financialType);
    
    /**
     * Unsets the "FinancialType" element
     */
    void unsetFinancialType();
    
    /**
     * Gets the "FinancialSubType" element
     */
    com.cibeg.www.esb.common.v5_5.enums.FinancialSubTypeEnumType.Enum getFinancialSubType();
    
    /**
     * Gets (as xml) the "FinancialSubType" element
     */
    com.cibeg.www.esb.common.v5_5.enums.FinancialSubTypeEnumType xgetFinancialSubType();
    
    /**
     * True if has "FinancialSubType" element
     */
    boolean isSetFinancialSubType();
    
    /**
     * Sets the "FinancialSubType" element
     */
    void setFinancialSubType(com.cibeg.www.esb.common.v5_5.enums.FinancialSubTypeEnumType.Enum financialSubType);
    
    /**
     * Sets (as xml) the "FinancialSubType" element
     */
    void xsetFinancialSubType(com.cibeg.www.esb.common.v5_5.enums.FinancialSubTypeEnumType financialSubType);
    
    /**
     * Unsets the "FinancialSubType" element
     */
    void unsetFinancialSubType();
    
    /**
     * Gets the "Freq" element
     */
    java.lang.String getFreq();
    
    /**
     * Gets (as xml) the "Freq" element
     */
    com.cibeg.www.esb.common.v5_5.enums.FreqOpenEnumType xgetFreq();
    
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
    void xsetFreq(com.cibeg.www.esb.common.v5_5.enums.FreqOpenEnumType freq);
    
    /**
     * Unsets the "Freq" element
     */
    void unsetFreq();
    
    /**
     * Gets the "FinancialAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getFinancialAmt();
    
    /**
     * True if has "FinancialAmt" element
     */
    boolean isSetFinancialAmt();
    
    /**
     * Sets the "FinancialAmt" element
     */
    void setFinancialAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType financialAmt);
    
    /**
     * Appends and returns a new empty "FinancialAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewFinancialAmt();
    
    /**
     * Unsets the "FinancialAmt" element
     */
    void unsetFinancialAmt();
    
    /**
     * Gets the "UpDt" element
     */
    java.util.Calendar getUpDt();
    
    /**
     * Gets (as xml) the "UpDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetUpDt();
    
    /**
     * True if has "UpDt" element
     */
    boolean isSetUpDt();
    
    /**
     * Sets the "UpDt" element
     */
    void setUpDt(java.util.Calendar upDt);
    
    /**
     * Sets (as xml) the "UpDt" element
     */
    void xsetUpDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType upDt);
    
    /**
     * Unsets the "UpDt" element
     */
    void unsetUpDt();
    
    /**
     * Gets the "Desc" element
     */
    java.lang.String getDesc();
    
    /**
     * Gets (as xml) the "Desc" element
     */
    org.apache.xmlbeans.XmlString xgetDesc();
    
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
    void xsetDesc(org.apache.xmlbeans.XmlString desc);
    
    /**
     * Unsets the "Desc" element
     */
    void unsetDesc();
    
    /**
     * Gets the "CreditWorth" element
     */
    java.lang.String getCreditWorth();
    
    /**
     * Gets (as xml) the "CreditWorth" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetCreditWorth();
    
    /**
     * True if has "CreditWorth" element
     */
    boolean isSetCreditWorth();
    
    /**
     * Sets the "CreditWorth" element
     */
    void setCreditWorth(java.lang.String creditWorth);
    
    /**
     * Sets (as xml) the "CreditWorth" element
     */
    void xsetCreditWorth(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type creditWorth);
    
    /**
     * Unsets the "CreditWorth" element
     */
    void unsetCreditWorth();
    
    /**
     * Gets the "Pension" element
     */
    java.lang.String getPension();
    
    /**
     * Gets (as xml) the "Pension" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetPension();
    
    /**
     * True if has "Pension" element
     */
    boolean isSetPension();
    
    /**
     * Sets the "Pension" element
     */
    void setPension(java.lang.String pension);
    
    /**
     * Sets (as xml) the "Pension" element
     */
    void xsetPension(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type pension);
    
    /**
     * Unsets the "Pension" element
     */
    void unsetPension();
    
    /**
     * Gets the "AddIncome" element
     */
    java.lang.String getAddIncome();
    
    /**
     * Gets (as xml) the "AddIncome" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetAddIncome();
    
    /**
     * True if has "AddIncome" element
     */
    boolean isSetAddIncome();
    
    /**
     * Sets the "AddIncome" element
     */
    void setAddIncome(java.lang.String addIncome);
    
    /**
     * Sets (as xml) the "AddIncome" element
     */
    void xsetAddIncome(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type addIncome);
    
    /**
     * Unsets the "AddIncome" element
     */
    void unsetAddIncome();
    
    /**
     * Gets the "Dividends" element
     */
    java.lang.String getDividends();
    
    /**
     * Gets (as xml) the "Dividends" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetDividends();
    
    /**
     * True if has "Dividends" element
     */
    boolean isSetDividends();
    
    /**
     * Sets the "Dividends" element
     */
    void setDividends(java.lang.String dividends);
    
    /**
     * Sets (as xml) the "Dividends" element
     */
    void xsetDividends(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type dividends);
    
    /**
     * Unsets the "Dividends" element
     */
    void unsetDividends();
    
    /**
     * Gets the "MonthlyRentIncome" element
     */
    java.lang.String getMonthlyRentIncome();
    
    /**
     * Gets (as xml) the "MonthlyRentIncome" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetMonthlyRentIncome();
    
    /**
     * True if has "MonthlyRentIncome" element
     */
    boolean isSetMonthlyRentIncome();
    
    /**
     * Sets the "MonthlyRentIncome" element
     */
    void setMonthlyRentIncome(java.lang.String monthlyRentIncome);
    
    /**
     * Sets (as xml) the "MonthlyRentIncome" element
     */
    void xsetMonthlyRentIncome(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type monthlyRentIncome);
    
    /**
     * Unsets the "MonthlyRentIncome" element
     */
    void unsetMonthlyRentIncome();
    
    /**
     * Gets the "MonthlyOtherIncome" element
     */
    java.lang.String getMonthlyOtherIncome();
    
    /**
     * Gets (as xml) the "MonthlyOtherIncome" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetMonthlyOtherIncome();
    
    /**
     * True if has "MonthlyOtherIncome" element
     */
    boolean isSetMonthlyOtherIncome();
    
    /**
     * Sets the "MonthlyOtherIncome" element
     */
    void setMonthlyOtherIncome(java.lang.String monthlyOtherIncome);
    
    /**
     * Sets (as xml) the "MonthlyOtherIncome" element
     */
    void xsetMonthlyOtherIncome(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type monthlyOtherIncome);
    
    /**
     * Unsets the "MonthlyOtherIncome" element
     */
    void unsetMonthlyOtherIncome();
    
    /**
     * Gets the "MonthlyRentExpenses" element
     */
    java.lang.String getMonthlyRentExpenses();
    
    /**
     * Gets (as xml) the "MonthlyRentExpenses" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetMonthlyRentExpenses();
    
    /**
     * True if has "MonthlyRentExpenses" element
     */
    boolean isSetMonthlyRentExpenses();
    
    /**
     * Sets the "MonthlyRentExpenses" element
     */
    void setMonthlyRentExpenses(java.lang.String monthlyRentExpenses);
    
    /**
     * Sets (as xml) the "MonthlyRentExpenses" element
     */
    void xsetMonthlyRentExpenses(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type monthlyRentExpenses);
    
    /**
     * Unsets the "MonthlyRentExpenses" element
     */
    void unsetMonthlyRentExpenses();
    
    /**
     * Gets the "HouseExpenses" element
     */
    java.lang.String getHouseExpenses();
    
    /**
     * Gets (as xml) the "HouseExpenses" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetHouseExpenses();
    
    /**
     * True if has "HouseExpenses" element
     */
    boolean isSetHouseExpenses();
    
    /**
     * Sets the "HouseExpenses" element
     */
    void setHouseExpenses(java.lang.String houseExpenses);
    
    /**
     * Sets (as xml) the "HouseExpenses" element
     */
    void xsetHouseExpenses(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type houseExpenses);
    
    /**
     * Unsets the "HouseExpenses" element
     */
    void unsetHouseExpenses();
    
    /**
     * Gets the "Maintanance" element
     */
    java.lang.String getMaintanance();
    
    /**
     * Gets (as xml) the "Maintanance" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetMaintanance();
    
    /**
     * True if has "Maintanance" element
     */
    boolean isSetMaintanance();
    
    /**
     * Sets the "Maintanance" element
     */
    void setMaintanance(java.lang.String maintanance);
    
    /**
     * Sets (as xml) the "Maintanance" element
     */
    void xsetMaintanance(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type maintanance);
    
    /**
     * Unsets the "Maintanance" element
     */
    void unsetMaintanance();
    
    /**
     * Gets the "OtherExpenses" element
     */
    java.lang.String getOtherExpenses();
    
    /**
     * Gets (as xml) the "OtherExpenses" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetOtherExpenses();
    
    /**
     * True if has "OtherExpenses" element
     */
    boolean isSetOtherExpenses();
    
    /**
     * Sets the "OtherExpenses" element
     */
    void setOtherExpenses(java.lang.String otherExpenses);
    
    /**
     * Sets (as xml) the "OtherExpenses" element
     */
    void xsetOtherExpenses(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type otherExpenses);
    
    /**
     * Unsets the "OtherExpenses" element
     */
    void unsetOtherExpenses();
    
    /**
     * Gets the "TotalExpenses" element
     */
    java.lang.String getTotalExpenses();
    
    /**
     * Gets (as xml) the "TotalExpenses" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetTotalExpenses();
    
    /**
     * True if has "TotalExpenses" element
     */
    boolean isSetTotalExpenses();
    
    /**
     * Sets the "TotalExpenses" element
     */
    void setTotalExpenses(java.lang.String totalExpenses);
    
    /**
     * Sets (as xml) the "TotalExpenses" element
     */
    void xsetTotalExpenses(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type totalExpenses);
    
    /**
     * Unsets the "TotalExpenses" element
     */
    void unsetTotalExpenses();
    
    /**
     * Gets the "EstMonthlyDpst" element
     */
    java.lang.String getEstMonthlyDpst();
    
    /**
     * Gets (as xml) the "EstMonthlyDpst" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC11Type xgetEstMonthlyDpst();
    
    /**
     * True if has "EstMonthlyDpst" element
     */
    boolean isSetEstMonthlyDpst();
    
    /**
     * Sets the "EstMonthlyDpst" element
     */
    void setEstMonthlyDpst(java.lang.String estMonthlyDpst);
    
    /**
     * Sets (as xml) the "EstMonthlyDpst" element
     */
    void xsetEstMonthlyDpst(com.cibeg.www.esb.common.v5_5.simpletypes.NC11Type estMonthlyDpst);
    
    /**
     * Unsets the "EstMonthlyDpst" element
     */
    void unsetEstMonthlyDpst();
    
    /**
     * Gets the "EstMonthlyTrans" element
     */
    java.lang.String getEstMonthlyTrans();
    
    /**
     * Gets (as xml) the "EstMonthlyTrans" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetEstMonthlyTrans();
    
    /**
     * True if has "EstMonthlyTrans" element
     */
    boolean isSetEstMonthlyTrans();
    
    /**
     * Sets the "EstMonthlyTrans" element
     */
    void setEstMonthlyTrans(java.lang.String estMonthlyTrans);
    
    /**
     * Sets (as xml) the "EstMonthlyTrans" element
     */
    void xsetEstMonthlyTrans(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type estMonthlyTrans);
    
    /**
     * Unsets the "EstMonthlyTrans" element
     */
    void unsetEstMonthlyTrans();
    
    /**
     * Gets array of all "Income" elements
     */
    com.cibeg.www.esb.financial.objects.v5_5.party.IncomeType[] getIncomeArray();
    
    /**
     * Gets ith "Income" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.party.IncomeType getIncomeArray(int i);
    
    /**
     * Returns number of "Income" element
     */
    int sizeOfIncomeArray();
    
    /**
     * Sets array of all "Income" element
     */
    void setIncomeArray(com.cibeg.www.esb.financial.objects.v5_5.party.IncomeType[] incomeArray);
    
    /**
     * Sets ith "Income" element
     */
    void setIncomeArray(int i, com.cibeg.www.esb.financial.objects.v5_5.party.IncomeType income);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Income" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.party.IncomeType insertNewIncome(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Income" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.party.IncomeType addNewIncome();
    
    /**
     * Removes the ith "Income" element
     */
    void removeIncome(int i);
    
    /**
     * Gets the "TotalIncome" element
     */
    java.lang.String getTotalIncome();
    
    /**
     * Gets (as xml) the "TotalIncome" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type xgetTotalIncome();
    
    /**
     * True if has "TotalIncome" element
     */
    boolean isSetTotalIncome();
    
    /**
     * Sets the "TotalIncome" element
     */
    void setTotalIncome(java.lang.String totalIncome);
    
    /**
     * Sets (as xml) the "TotalIncome" element
     */
    void xsetTotalIncome(com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type totalIncome);
    
    /**
     * Unsets the "TotalIncome" element
     */
    void unsetTotalIncome();
    
    /**
     * Gets the "MonthlyInvestment" element
     */
    java.lang.String getMonthlyInvestment();
    
    /**
     * Gets (as xml) the "MonthlyInvestment" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetMonthlyInvestment();
    
    /**
     * True if has "MonthlyInvestment" element
     */
    boolean isSetMonthlyInvestment();
    
    /**
     * Sets the "MonthlyInvestment" element
     */
    void setMonthlyInvestment(java.lang.String monthlyInvestment);
    
    /**
     * Sets (as xml) the "MonthlyInvestment" element
     */
    void xsetMonthlyInvestment(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type monthlyInvestment);
    
    /**
     * Unsets the "MonthlyInvestment" element
     */
    void unsetMonthlyInvestment();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
