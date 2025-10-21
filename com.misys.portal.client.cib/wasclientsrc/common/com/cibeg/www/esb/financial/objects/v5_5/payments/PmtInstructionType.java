/*
 * XML Type:  PmtInstructionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.payments;


/**
 * An XML PmtInstructionType(@http://www.cibeg.com/esb/financial/objects/v5.5/payments).
 *
 * This is a complex type.
 */
public interface PmtInstructionType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PmtInstructionType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("pmtinstructiontyped399type");
    
    /**
     * Gets the "PmtMethod" element
     */
    java.lang.String getPmtMethod();
    
    /**
     * Gets (as xml) the "PmtMethod" element
     */
    com.cibeg.www.esb.common.v5_5.enums.PmtMethodEnumOpenType xgetPmtMethod();
    
    /**
     * True if has "PmtMethod" element
     */
    boolean isSetPmtMethod();
    
    /**
     * Sets the "PmtMethod" element
     */
    void setPmtMethod(java.lang.String pmtMethod);
    
    /**
     * Sets (as xml) the "PmtMethod" element
     */
    void xsetPmtMethod(com.cibeg.www.esb.common.v5_5.enums.PmtMethodEnumOpenType pmtMethod);
    
    /**
     * Unsets the "PmtMethod" element
     */
    void unsetPmtMethod();
    
    /**
     * Gets the "IntermediaryBank" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.remittances.IntermediaryBankType getIntermediaryBank();
    
    /**
     * True if has "IntermediaryBank" element
     */
    boolean isSetIntermediaryBank();
    
    /**
     * Sets the "IntermediaryBank" element
     */
    void setIntermediaryBank(com.cibeg.www.esb.financial.objects.v5_5.remittances.IntermediaryBankType intermediaryBank);
    
    /**
     * Appends and returns a new empty "IntermediaryBank" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.remittances.IntermediaryBankType addNewIntermediaryBank();
    
    /**
     * Unsets the "IntermediaryBank" element
     */
    void unsetIntermediaryBank();
    
    /**
     * Gets array of all "IntermediaryBankCode" elements
     */
    java.lang.String[] getIntermediaryBankCodeArray();
    
    /**
     * Gets ith "IntermediaryBankCode" element
     */
    java.lang.String getIntermediaryBankCodeArray(int i);
    
    /**
     * Gets (as xml) array of all "IntermediaryBankCode" elements
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type[] xgetIntermediaryBankCodeArray();
    
    /**
     * Gets (as xml) ith "IntermediaryBankCode" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type xgetIntermediaryBankCodeArray(int i);
    
    /**
     * Returns number of "IntermediaryBankCode" element
     */
    int sizeOfIntermediaryBankCodeArray();
    
    /**
     * Sets array of all "IntermediaryBankCode" element
     */
    void setIntermediaryBankCodeArray(java.lang.String[] intermediaryBankCodeArray);
    
    /**
     * Sets ith "IntermediaryBankCode" element
     */
    void setIntermediaryBankCodeArray(int i, java.lang.String intermediaryBankCode);
    
    /**
     * Sets (as xml) array of all "IntermediaryBankCode" element
     */
    void xsetIntermediaryBankCodeArray(com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type[] intermediaryBankCodeArray);
    
    /**
     * Sets (as xml) ith "IntermediaryBankCode" element
     */
    void xsetIntermediaryBankCodeArray(int i, com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type intermediaryBankCode);
    
    /**
     * Inserts the value as the ith "IntermediaryBankCode" element
     */
    void insertIntermediaryBankCode(int i, java.lang.String intermediaryBankCode);
    
    /**
     * Appends the value as the last "IntermediaryBankCode" element
     */
    void addIntermediaryBankCode(java.lang.String intermediaryBankCode);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "IntermediaryBankCode" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type insertNewIntermediaryBankCode(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "IntermediaryBankCode" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type addNewIntermediaryBankCode();
    
    /**
     * Removes the ith "IntermediaryBankCode" element
     */
    void removeIntermediaryBankCode(int i);
    
    /**
     * Gets the "OrderingBankType" element
     */
    com.cibeg.www.esb.common.v5_5.enums.FIIdentTypeEnumType.Enum getOrderingBankType();
    
    /**
     * Gets (as xml) the "OrderingBankType" element
     */
    com.cibeg.www.esb.common.v5_5.enums.FIIdentTypeEnumType xgetOrderingBankType();
    
    /**
     * True if has "OrderingBankType" element
     */
    boolean isSetOrderingBankType();
    
    /**
     * Sets the "OrderingBankType" element
     */
    void setOrderingBankType(com.cibeg.www.esb.common.v5_5.enums.FIIdentTypeEnumType.Enum orderingBankType);
    
    /**
     * Sets (as xml) the "OrderingBankType" element
     */
    void xsetOrderingBankType(com.cibeg.www.esb.common.v5_5.enums.FIIdentTypeEnumType orderingBankType);
    
    /**
     * Unsets the "OrderingBankType" element
     */
    void unsetOrderingBankType();
    
    /**
     * Gets array of all "OrderingCustomerBank" elements
     */
    java.lang.String[] getOrderingCustomerBankArray();
    
    /**
     * Gets ith "OrderingCustomerBank" element
     */
    java.lang.String getOrderingCustomerBankArray(int i);
    
    /**
     * Gets (as xml) array of all "OrderingCustomerBank" elements
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type[] xgetOrderingCustomerBankArray();
    
    /**
     * Gets (as xml) ith "OrderingCustomerBank" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetOrderingCustomerBankArray(int i);
    
    /**
     * Returns number of "OrderingCustomerBank" element
     */
    int sizeOfOrderingCustomerBankArray();
    
    /**
     * Sets array of all "OrderingCustomerBank" element
     */
    void setOrderingCustomerBankArray(java.lang.String[] orderingCustomerBankArray);
    
    /**
     * Sets ith "OrderingCustomerBank" element
     */
    void setOrderingCustomerBankArray(int i, java.lang.String orderingCustomerBank);
    
    /**
     * Sets (as xml) array of all "OrderingCustomerBank" element
     */
    void xsetOrderingCustomerBankArray(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type[] orderingCustomerBankArray);
    
    /**
     * Sets (as xml) ith "OrderingCustomerBank" element
     */
    void xsetOrderingCustomerBankArray(int i, com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type orderingCustomerBank);
    
    /**
     * Inserts the value as the ith "OrderingCustomerBank" element
     */
    void insertOrderingCustomerBank(int i, java.lang.String orderingCustomerBank);
    
    /**
     * Appends the value as the last "OrderingCustomerBank" element
     */
    void addOrderingCustomerBank(java.lang.String orderingCustomerBank);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "OrderingCustomerBank" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type insertNewOrderingCustomerBank(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "OrderingCustomerBank" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type addNewOrderingCustomerBank();
    
    /**
     * Removes the ith "OrderingCustomerBank" element
     */
    void removeOrderingCustomerBank(int i);
    
    /**
     * Gets array of all "OrderingCustomerAcctNum" elements
     */
    java.lang.String[] getOrderingCustomerAcctNumArray();
    
    /**
     * Gets ith "OrderingCustomerAcctNum" element
     */
    java.lang.String getOrderingCustomerAcctNumArray(int i);
    
    /**
     * Gets (as xml) array of all "OrderingCustomerAcctNum" elements
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType[] xgetOrderingCustomerAcctNumArray();
    
    /**
     * Gets (as xml) ith "OrderingCustomerAcctNum" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType xgetOrderingCustomerAcctNumArray(int i);
    
    /**
     * Returns number of "OrderingCustomerAcctNum" element
     */
    int sizeOfOrderingCustomerAcctNumArray();
    
    /**
     * Sets array of all "OrderingCustomerAcctNum" element
     */
    void setOrderingCustomerAcctNumArray(java.lang.String[] orderingCustomerAcctNumArray);
    
    /**
     * Sets ith "OrderingCustomerAcctNum" element
     */
    void setOrderingCustomerAcctNumArray(int i, java.lang.String orderingCustomerAcctNum);
    
    /**
     * Sets (as xml) array of all "OrderingCustomerAcctNum" element
     */
    void xsetOrderingCustomerAcctNumArray(com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType[] orderingCustomerAcctNumArray);
    
    /**
     * Sets (as xml) ith "OrderingCustomerAcctNum" element
     */
    void xsetOrderingCustomerAcctNumArray(int i, com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType orderingCustomerAcctNum);
    
    /**
     * Inserts the value as the ith "OrderingCustomerAcctNum" element
     */
    void insertOrderingCustomerAcctNum(int i, java.lang.String orderingCustomerAcctNum);
    
    /**
     * Appends the value as the last "OrderingCustomerAcctNum" element
     */
    void addOrderingCustomerAcctNum(java.lang.String orderingCustomerAcctNum);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "OrderingCustomerAcctNum" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType insertNewOrderingCustomerAcctNum(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "OrderingCustomerAcctNum" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType addNewOrderingCustomerAcctNum();
    
    /**
     * Removes the ith "OrderingCustomerAcctNum" element
     */
    void removeOrderingCustomerAcctNum(int i);
    
    /**
     * Gets the "BeneficiaryBank" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.payments.BeneficiaryBankType getBeneficiaryBank();
    
    /**
     * True if has "BeneficiaryBank" element
     */
    boolean isSetBeneficiaryBank();
    
    /**
     * Sets the "BeneficiaryBank" element
     */
    void setBeneficiaryBank(com.cibeg.www.esb.financial.objects.v5_5.payments.BeneficiaryBankType beneficiaryBank);
    
    /**
     * Appends and returns a new empty "BeneficiaryBank" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.payments.BeneficiaryBankType addNewBeneficiaryBank();
    
    /**
     * Unsets the "BeneficiaryBank" element
     */
    void unsetBeneficiaryBank();
    
    /**
     * Gets the "BeneficiaryBankAcctNum" element
     */
    java.lang.String getBeneficiaryBankAcctNum();
    
    /**
     * Gets (as xml) the "BeneficiaryBankAcctNum" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType xgetBeneficiaryBankAcctNum();
    
    /**
     * True if has "BeneficiaryBankAcctNum" element
     */
    boolean isSetBeneficiaryBankAcctNum();
    
    /**
     * Sets the "BeneficiaryBankAcctNum" element
     */
    void setBeneficiaryBankAcctNum(java.lang.String beneficiaryBankAcctNum);
    
    /**
     * Sets (as xml) the "BeneficiaryBankAcctNum" element
     */
    void xsetBeneficiaryBankAcctNum(com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType beneficiaryBankAcctNum);
    
    /**
     * Unsets the "BeneficiaryBankAcctNum" element
     */
    void unsetBeneficiaryBankAcctNum();
    
    /**
     * Gets the "ReceiverBank" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.payments.ReceiverBankType getReceiverBank();
    
    /**
     * True if has "ReceiverBank" element
     */
    boolean isSetReceiverBank();
    
    /**
     * Sets the "ReceiverBank" element
     */
    void setReceiverBank(com.cibeg.www.esb.financial.objects.v5_5.payments.ReceiverBankType receiverBank);
    
    /**
     * Appends and returns a new empty "ReceiverBank" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.payments.ReceiverBankType addNewReceiverBank();
    
    /**
     * Unsets the "ReceiverBank" element
     */
    void unsetReceiverBank();
    
    /**
     * Gets the "ReceiverCorrespondentBankAcct" element
     */
    java.lang.String getReceiverCorrespondentBankAcct();
    
    /**
     * Gets (as xml) the "ReceiverCorrespondentBankAcct" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType xgetReceiverCorrespondentBankAcct();
    
    /**
     * True if has "ReceiverCorrespondentBankAcct" element
     */
    boolean isSetReceiverCorrespondentBankAcct();
    
    /**
     * Sets the "ReceiverCorrespondentBankAcct" element
     */
    void setReceiverCorrespondentBankAcct(java.lang.String receiverCorrespondentBankAcct);
    
    /**
     * Sets (as xml) the "ReceiverCorrespondentBankAcct" element
     */
    void xsetReceiverCorrespondentBankAcct(com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType receiverCorrespondentBankAcct);
    
    /**
     * Unsets the "ReceiverCorrespondentBankAcct" element
     */
    void unsetReceiverCorrespondentBankAcct();
    
    /**
     * Gets the "SenderCorrespondent" element
     */
    java.lang.String getSenderCorrespondent();
    
    /**
     * Gets (as xml) the "SenderCorrespondent" element
     */
    org.apache.xmlbeans.XmlString xgetSenderCorrespondent();
    
    /**
     * True if has "SenderCorrespondent" element
     */
    boolean isSetSenderCorrespondent();
    
    /**
     * Sets the "SenderCorrespondent" element
     */
    void setSenderCorrespondent(java.lang.String senderCorrespondent);
    
    /**
     * Sets (as xml) the "SenderCorrespondent" element
     */
    void xsetSenderCorrespondent(org.apache.xmlbeans.XmlString senderCorrespondent);
    
    /**
     * Unsets the "SenderCorrespondent" element
     */
    void unsetSenderCorrespondent();
    
    /**
     * Gets array of all "PmtDetails" elements
     */
    java.lang.String[] getPmtDetailsArray();
    
    /**
     * Gets ith "PmtDetails" element
     */
    java.lang.String getPmtDetailsArray(int i);
    
    /**
     * Gets (as xml) array of all "PmtDetails" elements
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type[] xgetPmtDetailsArray();
    
    /**
     * Gets (as xml) ith "PmtDetails" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type xgetPmtDetailsArray(int i);
    
    /**
     * Returns number of "PmtDetails" element
     */
    int sizeOfPmtDetailsArray();
    
    /**
     * Sets array of all "PmtDetails" element
     */
    void setPmtDetailsArray(java.lang.String[] pmtDetailsArray);
    
    /**
     * Sets ith "PmtDetails" element
     */
    void setPmtDetailsArray(int i, java.lang.String pmtDetails);
    
    /**
     * Sets (as xml) array of all "PmtDetails" element
     */
    void xsetPmtDetailsArray(com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type[] pmtDetailsArray);
    
    /**
     * Sets (as xml) ith "PmtDetails" element
     */
    void xsetPmtDetailsArray(int i, com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type pmtDetails);
    
    /**
     * Inserts the value as the ith "PmtDetails" element
     */
    void insertPmtDetails(int i, java.lang.String pmtDetails);
    
    /**
     * Appends the value as the last "PmtDetails" element
     */
    void addPmtDetails(java.lang.String pmtDetails);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PmtDetails" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type insertNewPmtDetails(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PmtDetails" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type addNewPmtDetails();
    
    /**
     * Removes the ith "PmtDetails" element
     */
    void removePmtDetails(int i);
    
    /**
     * Gets array of all "BankToBankOutInstruction" elements
     */
    java.lang.String[] getBankToBankOutInstructionArray();
    
    /**
     * Gets ith "BankToBankOutInstruction" element
     */
    java.lang.String getBankToBankOutInstructionArray(int i);
    
    /**
     * Gets (as xml) array of all "BankToBankOutInstruction" elements
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type[] xgetBankToBankOutInstructionArray();
    
    /**
     * Gets (as xml) ith "BankToBankOutInstruction" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type xgetBankToBankOutInstructionArray(int i);
    
    /**
     * Returns number of "BankToBankOutInstruction" element
     */
    int sizeOfBankToBankOutInstructionArray();
    
    /**
     * Sets array of all "BankToBankOutInstruction" element
     */
    void setBankToBankOutInstructionArray(java.lang.String[] bankToBankOutInstructionArray);
    
    /**
     * Sets ith "BankToBankOutInstruction" element
     */
    void setBankToBankOutInstructionArray(int i, java.lang.String bankToBankOutInstruction);
    
    /**
     * Sets (as xml) array of all "BankToBankOutInstruction" element
     */
    void xsetBankToBankOutInstructionArray(com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type[] bankToBankOutInstructionArray);
    
    /**
     * Sets (as xml) ith "BankToBankOutInstruction" element
     */
    void xsetBankToBankOutInstructionArray(int i, com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type bankToBankOutInstruction);
    
    /**
     * Inserts the value as the ith "BankToBankOutInstruction" element
     */
    void insertBankToBankOutInstruction(int i, java.lang.String bankToBankOutInstruction);
    
    /**
     * Appends the value as the last "BankToBankOutInstruction" element
     */
    void addBankToBankOutInstruction(java.lang.String bankToBankOutInstruction);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "BankToBankOutInstruction" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type insertNewBankToBankOutInstruction(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "BankToBankOutInstruction" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type addNewBankToBankOutInstruction();
    
    /**
     * Removes the ith "BankToBankOutInstruction" element
     */
    void removeBankToBankOutInstruction(int i);
    
    /**
     * Gets the "CreditAcctNum" element
     */
    java.lang.String getCreditAcctNum();
    
    /**
     * Gets (as xml) the "CreditAcctNum" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type xgetCreditAcctNum();
    
    /**
     * True if has "CreditAcctNum" element
     */
    boolean isSetCreditAcctNum();
    
    /**
     * Sets the "CreditAcctNum" element
     */
    void setCreditAcctNum(java.lang.String creditAcctNum);
    
    /**
     * Sets (as xml) the "CreditAcctNum" element
     */
    void xsetCreditAcctNum(com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type creditAcctNum);
    
    /**
     * Unsets the "CreditAcctNum" element
     */
    void unsetCreditAcctNum();
    
    /**
     * Gets the "CustomerSpread" element
     */
    java.lang.String getCustomerSpread();
    
    /**
     * Gets (as xml) the "CustomerSpread" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type xgetCustomerSpread();
    
    /**
     * True if has "CustomerSpread" element
     */
    boolean isSetCustomerSpread();
    
    /**
     * Sets the "CustomerSpread" element
     */
    void setCustomerSpread(java.lang.String customerSpread);
    
    /**
     * Sets (as xml) the "CustomerSpread" element
     */
    void xsetCustomerSpread(com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type customerSpread);
    
    /**
     * Unsets the "CustomerSpread" element
     */
    void unsetCustomerSpread();
    
    /**
     * Gets the "FreeMarketCode" element
     */
    java.lang.String getFreeMarketCode();
    
    /**
     * Gets (as xml) the "FreeMarketCode" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetFreeMarketCode();
    
    /**
     * True if has "FreeMarketCode" element
     */
    boolean isSetFreeMarketCode();
    
    /**
     * Sets the "FreeMarketCode" element
     */
    void setFreeMarketCode(java.lang.String freeMarketCode);
    
    /**
     * Sets (as xml) the "FreeMarketCode" element
     */
    void xsetFreeMarketCode(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type freeMarketCode);
    
    /**
     * Unsets the "FreeMarketCode" element
     */
    void unsetFreeMarketCode();
    
    /**
     * Gets the "BorrowerCustomer" element
     */
    java.lang.String getBorrowerCustomer();
    
    /**
     * Gets (as xml) the "BorrowerCustomer" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetBorrowerCustomer();
    
    /**
     * True if has "BorrowerCustomer" element
     */
    boolean isSetBorrowerCustomer();
    
    /**
     * Sets the "BorrowerCustomer" element
     */
    void setBorrowerCustomer(java.lang.String borrowerCustomer);
    
    /**
     * Sets (as xml) the "BorrowerCustomer" element
     */
    void xsetBorrowerCustomer(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type borrowerCustomer);
    
    /**
     * Unsets the "BorrowerCustomer" element
     */
    void unsetBorrowerCustomer();
    
    /**
     * Gets the "FinCopy" element
     */
    com.cibeg.www.esb.common.v5_5.enums.FinCopyClosedEnumType.Enum getFinCopy();
    
    /**
     * Gets (as xml) the "FinCopy" element
     */
    com.cibeg.www.esb.common.v5_5.enums.FinCopyClosedEnumType xgetFinCopy();
    
    /**
     * True if has "FinCopy" element
     */
    boolean isSetFinCopy();
    
    /**
     * Sets the "FinCopy" element
     */
    void setFinCopy(com.cibeg.www.esb.common.v5_5.enums.FinCopyClosedEnumType.Enum finCopy);
    
    /**
     * Sets (as xml) the "FinCopy" element
     */
    void xsetFinCopy(com.cibeg.www.esb.common.v5_5.enums.FinCopyClosedEnumType finCopy);
    
    /**
     * Unsets the "FinCopy" element
     */
    void unsetFinCopy();
    
    /**
     * Gets the "Remarks" element
     */
    java.lang.String getRemarks();
    
    /**
     * Gets (as xml) the "Remarks" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type xgetRemarks();
    
    /**
     * True if has "Remarks" element
     */
    boolean isSetRemarks();
    
    /**
     * Sets the "Remarks" element
     */
    void setRemarks(java.lang.String remarks);
    
    /**
     * Sets (as xml) the "Remarks" element
     */
    void xsetRemarks(com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type remarks);
    
    /**
     * Unsets the "Remarks" element
     */
    void unsetRemarks();
    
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
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
