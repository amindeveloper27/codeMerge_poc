/*
 * XML Type:  PersonDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.party;


/**
 * An XML PersonDataType(@http://www.cibeg.com/esb/financial/objects/v5.0/party).
 *
 * This is a complex type.
 */
public interface PersonDataType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PersonDataType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s5EA23382FB7455A704FEE7A54B3FCE66").resolveHandle("persondatatype3eddtype");
    
    /**
     * Gets the "FirstNameEn" element
     */
    java.lang.String getFirstNameEn();
    
    /**
     * Gets (as xml) the "FirstNameEn" element
     */
    org.apache.xmlbeans.XmlString xgetFirstNameEn();
    
    /**
     * True if has "FirstNameEn" element
     */
    boolean isSetFirstNameEn();
    
    /**
     * Sets the "FirstNameEn" element
     */
    void setFirstNameEn(java.lang.String firstNameEn);
    
    /**
     * Sets (as xml) the "FirstNameEn" element
     */
    void xsetFirstNameEn(org.apache.xmlbeans.XmlString firstNameEn);
    
    /**
     * Unsets the "FirstNameEn" element
     */
    void unsetFirstNameEn();
    
    /**
     * Gets the "LastNameEn" element
     */
    java.lang.String getLastNameEn();
    
    /**
     * Gets (as xml) the "LastNameEn" element
     */
    org.apache.xmlbeans.XmlString xgetLastNameEn();
    
    /**
     * True if has "LastNameEn" element
     */
    boolean isSetLastNameEn();
    
    /**
     * Sets the "LastNameEn" element
     */
    void setLastNameEn(java.lang.String lastNameEn);
    
    /**
     * Sets (as xml) the "LastNameEn" element
     */
    void xsetLastNameEn(org.apache.xmlbeans.XmlString lastNameEn);
    
    /**
     * Unsets the "LastNameEn" element
     */
    void unsetLastNameEn();
    
    /**
     * Gets the "FullNameEn" element
     */
    java.lang.String getFullNameEn();
    
    /**
     * Gets (as xml) the "FullNameEn" element
     */
    org.apache.xmlbeans.XmlString xgetFullNameEn();
    
    /**
     * True if has "FullNameEn" element
     */
    boolean isSetFullNameEn();
    
    /**
     * Sets the "FullNameEn" element
     */
    void setFullNameEn(java.lang.String fullNameEn);
    
    /**
     * Sets (as xml) the "FullNameEn" element
     */
    void xsetFullNameEn(org.apache.xmlbeans.XmlString fullNameEn);
    
    /**
     * Unsets the "FullNameEn" element
     */
    void unsetFullNameEn();
    
    /**
     * Gets the "ShortName" element
     */
    java.lang.String getShortName();
    
    /**
     * Gets (as xml) the "ShortName" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetShortName();
    
    /**
     * True if has "ShortName" element
     */
    boolean isSetShortName();
    
    /**
     * Sets the "ShortName" element
     */
    void setShortName(java.lang.String shortName);
    
    /**
     * Sets (as xml) the "ShortName" element
     */
    void xsetShortName(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type shortName);
    
    /**
     * Unsets the "ShortName" element
     */
    void unsetShortName();
    
    /**
     * Gets the "NamePrefix" element
     */
    java.lang.String getNamePrefix();
    
    /**
     * Gets (as xml) the "NamePrefix" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC8Type xgetNamePrefix();
    
    /**
     * True if has "NamePrefix" element
     */
    boolean isSetNamePrefix();
    
    /**
     * Sets the "NamePrefix" element
     */
    void setNamePrefix(java.lang.String namePrefix);
    
    /**
     * Sets (as xml) the "NamePrefix" element
     */
    void xsetNamePrefix(com.cibeg.www.esb.common.v5_0.simpletypes.NC8Type namePrefix);
    
    /**
     * Unsets the "NamePrefix" element
     */
    void unsetNamePrefix();
    
    /**
     * Gets array of all "MultName" elements
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType[] getMultNameArray();
    
    /**
     * Gets ith "MultName" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType getMultNameArray(int i);
    
    /**
     * Returns number of "MultName" element
     */
    int sizeOfMultNameArray();
    
    /**
     * Sets array of all "MultName" element
     */
    void setMultNameArray(com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType[] multNameArray);
    
    /**
     * Sets ith "MultName" element
     */
    void setMultNameArray(int i, com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType multName);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "MultName" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType insertNewMultName(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "MultName" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType addNewMultName();
    
    /**
     * Removes the ith "MultName" element
     */
    void removeMultName(int i);
    
    /**
     * Gets array of all "MultAddr" elements
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType[] getMultAddrArray();
    
    /**
     * Gets ith "MultAddr" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType getMultAddrArray(int i);
    
    /**
     * Returns number of "MultAddr" element
     */
    int sizeOfMultAddrArray();
    
    /**
     * Sets array of all "MultAddr" element
     */
    void setMultAddrArray(com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType[] multAddrArray);
    
    /**
     * Sets ith "MultAddr" element
     */
    void setMultAddrArray(int i, com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType multAddr);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "MultAddr" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType insertNewMultAddr(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "MultAddr" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType addNewMultAddr();
    
    /**
     * Removes the ith "MultAddr" element
     */
    void removeMultAddr(int i);
    
    /**
     * Gets the "NameAr" element
     */
    java.lang.String getNameAr();
    
    /**
     * Gets (as xml) the "NameAr" element
     */
    org.apache.xmlbeans.XmlString xgetNameAr();
    
    /**
     * True if has "NameAr" element
     */
    boolean isSetNameAr();
    
    /**
     * Sets the "NameAr" element
     */
    void setNameAr(java.lang.String nameAr);
    
    /**
     * Sets (as xml) the "NameAr" element
     */
    void xsetNameAr(org.apache.xmlbeans.XmlString nameAr);
    
    /**
     * Unsets the "NameAr" element
     */
    void unsetNameAr();
    
    /**
     * Gets the "AddressAr" element
     */
    java.lang.String getAddressAr();
    
    /**
     * Gets (as xml) the "AddressAr" element
     */
    org.apache.xmlbeans.XmlString xgetAddressAr();
    
    /**
     * True if has "AddressAr" element
     */
    boolean isSetAddressAr();
    
    /**
     * Sets the "AddressAr" element
     */
    void setAddressAr(java.lang.String addressAr);
    
    /**
     * Sets (as xml) the "AddressAr" element
     */
    void xsetAddressAr(org.apache.xmlbeans.XmlString addressAr);
    
    /**
     * Unsets the "AddressAr" element
     */
    void unsetAddressAr();
    
    /**
     * Gets the "BirthDt" element
     */
    java.util.Calendar getBirthDt();
    
    /**
     * Gets (as xml) the "BirthDt" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.DateType xgetBirthDt();
    
    /**
     * True if has "BirthDt" element
     */
    boolean isSetBirthDt();
    
    /**
     * Sets the "BirthDt" element
     */
    void setBirthDt(java.util.Calendar birthDt);
    
    /**
     * Sets (as xml) the "BirthDt" element
     */
    void xsetBirthDt(com.cibeg.www.esb.common.v5_0.simpletypes.DateType birthDt);
    
    /**
     * Unsets the "BirthDt" element
     */
    void unsetBirthDt();
    
    /**
     * Gets the "BirthPlace" element
     */
    java.lang.String getBirthPlace();
    
    /**
     * Gets (as xml) the "BirthPlace" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC96Type xgetBirthPlace();
    
    /**
     * True if has "BirthPlace" element
     */
    boolean isSetBirthPlace();
    
    /**
     * Sets the "BirthPlace" element
     */
    void setBirthPlace(java.lang.String birthPlace);
    
    /**
     * Sets (as xml) the "BirthPlace" element
     */
    void xsetBirthPlace(com.cibeg.www.esb.common.v5_0.simpletypes.NC96Type birthPlace);
    
    /**
     * Unsets the "BirthPlace" element
     */
    void unsetBirthPlace();
    
    /**
     * Gets the "Gender" element
     */
    java.lang.String getGender();
    
    /**
     * Gets (as xml) the "Gender" element
     */
    org.apache.xmlbeans.XmlString xgetGender();
    
    /**
     * True if has "Gender" element
     */
    boolean isSetGender();
    
    /**
     * Sets the "Gender" element
     */
    void setGender(java.lang.String gender);
    
    /**
     * Sets (as xml) the "Gender" element
     */
    void xsetGender(org.apache.xmlbeans.XmlString gender);
    
    /**
     * Unsets the "Gender" element
     */
    void unsetGender();
    
    /**
     * Gets the "MaritalStat" element
     */
    java.lang.String getMaritalStat();
    
    /**
     * Gets (as xml) the "MaritalStat" element
     */
    com.cibeg.www.esb.common.v5_0.enums.MaritalStatEnumType xgetMaritalStat();
    
    /**
     * True if has "MaritalStat" element
     */
    boolean isSetMaritalStat();
    
    /**
     * Sets the "MaritalStat" element
     */
    void setMaritalStat(java.lang.String maritalStat);
    
    /**
     * Sets (as xml) the "MaritalStat" element
     */
    void xsetMaritalStat(com.cibeg.www.esb.common.v5_0.enums.MaritalStatEnumType maritalStat);
    
    /**
     * Unsets the "MaritalStat" element
     */
    void unsetMaritalStat();
    
    /**
     * Gets the "Occupation" element
     */
    java.lang.String getOccupation();
    
    /**
     * Gets (as xml) the "Occupation" element
     */
    org.apache.xmlbeans.XmlString xgetOccupation();
    
    /**
     * True if has "Occupation" element
     */
    boolean isSetOccupation();
    
    /**
     * Sets the "Occupation" element
     */
    void setOccupation(java.lang.String occupation);
    
    /**
     * Sets (as xml) the "Occupation" element
     */
    void xsetOccupation(org.apache.xmlbeans.XmlString occupation);
    
    /**
     * Unsets the "Occupation" element
     */
    void unsetOccupation();
    
    /**
     * Gets the "Nationality" element
     */
    java.lang.String getNationality();
    
    /**
     * Gets (as xml) the "Nationality" element
     */
    org.apache.xmlbeans.XmlString xgetNationality();
    
    /**
     * True if has "Nationality" element
     */
    boolean isSetNationality();
    
    /**
     * Sets the "Nationality" element
     */
    void setNationality(java.lang.String nationality);
    
    /**
     * Sets (as xml) the "Nationality" element
     */
    void xsetNationality(org.apache.xmlbeans.XmlString nationality);
    
    /**
     * Unsets the "Nationality" element
     */
    void unsetNationality();
    
    /**
     * Gets the "OtherNationality" element
     */
    java.lang.String getOtherNationality();
    
    /**
     * Gets (as xml) the "OtherNationality" element
     */
    org.apache.xmlbeans.XmlString xgetOtherNationality();
    
    /**
     * True if has "OtherNationality" element
     */
    boolean isSetOtherNationality();
    
    /**
     * Sets the "OtherNationality" element
     */
    void setOtherNationality(java.lang.String otherNationality);
    
    /**
     * Sets (as xml) the "OtherNationality" element
     */
    void xsetOtherNationality(org.apache.xmlbeans.XmlString otherNationality);
    
    /**
     * Unsets the "OtherNationality" element
     */
    void unsetOtherNationality();
    
    /**
     * Gets the "HomeAddr" element
     */
    java.lang.String getHomeAddr();
    
    /**
     * Gets (as xml) the "HomeAddr" element
     */
    org.apache.xmlbeans.XmlString xgetHomeAddr();
    
    /**
     * True if has "HomeAddr" element
     */
    boolean isSetHomeAddr();
    
    /**
     * Sets the "HomeAddr" element
     */
    void setHomeAddr(java.lang.String homeAddr);
    
    /**
     * Sets (as xml) the "HomeAddr" element
     */
    void xsetHomeAddr(org.apache.xmlbeans.XmlString homeAddr);
    
    /**
     * Unsets the "HomeAddr" element
     */
    void unsetHomeAddr();
    
    /**
     * Gets the "WorkAddr" element
     */
    java.lang.String getWorkAddr();
    
    /**
     * Gets (as xml) the "WorkAddr" element
     */
    org.apache.xmlbeans.XmlString xgetWorkAddr();
    
    /**
     * True if has "WorkAddr" element
     */
    boolean isSetWorkAddr();
    
    /**
     * Sets the "WorkAddr" element
     */
    void setWorkAddr(java.lang.String workAddr);
    
    /**
     * Sets (as xml) the "WorkAddr" element
     */
    void xsetWorkAddr(org.apache.xmlbeans.XmlString workAddr);
    
    /**
     * Unsets the "WorkAddr" element
     */
    void unsetWorkAddr();
    
    /**
     * Gets the "PostalCode" element
     */
    java.lang.String getPostalCode();
    
    /**
     * Gets (as xml) the "PostalCode" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type xgetPostalCode();
    
    /**
     * True if has "PostalCode" element
     */
    boolean isSetPostalCode();
    
    /**
     * Sets the "PostalCode" element
     */
    void setPostalCode(java.lang.String postalCode);
    
    /**
     * Sets (as xml) the "PostalCode" element
     */
    void xsetPostalCode(com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type postalCode);
    
    /**
     * Unsets the "PostalCode" element
     */
    void unsetPostalCode();
    
    /**
     * Gets array of all "EmailAddrList" elements
     */
    java.lang.String[] getEmailAddrListArray();
    
    /**
     * Gets ith "EmailAddrList" element
     */
    java.lang.String getEmailAddrListArray(int i);
    
    /**
     * Gets (as xml) array of all "EmailAddrList" elements
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.EmailType[] xgetEmailAddrListArray();
    
    /**
     * Gets (as xml) ith "EmailAddrList" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.EmailType xgetEmailAddrListArray(int i);
    
    /**
     * Returns number of "EmailAddrList" element
     */
    int sizeOfEmailAddrListArray();
    
    /**
     * Sets array of all "EmailAddrList" element
     */
    void setEmailAddrListArray(java.lang.String[] emailAddrListArray);
    
    /**
     * Sets ith "EmailAddrList" element
     */
    void setEmailAddrListArray(int i, java.lang.String emailAddrList);
    
    /**
     * Sets (as xml) array of all "EmailAddrList" element
     */
    void xsetEmailAddrListArray(com.cibeg.www.esb.common.v5_0.simpletypes.EmailType[] emailAddrListArray);
    
    /**
     * Sets (as xml) ith "EmailAddrList" element
     */
    void xsetEmailAddrListArray(int i, com.cibeg.www.esb.common.v5_0.simpletypes.EmailType emailAddrList);
    
    /**
     * Inserts the value as the ith "EmailAddrList" element
     */
    void insertEmailAddrList(int i, java.lang.String emailAddrList);
    
    /**
     * Appends the value as the last "EmailAddrList" element
     */
    void addEmailAddrList(java.lang.String emailAddrList);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "EmailAddrList" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.EmailType insertNewEmailAddrList(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "EmailAddrList" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.EmailType addNewEmailAddrList();
    
    /**
     * Removes the ith "EmailAddrList" element
     */
    void removeEmailAddrList(int i);
    
    /**
     * Gets the "ResidenceCountry" element
     */
    java.lang.String getResidenceCountry();
    
    /**
     * Gets (as xml) the "ResidenceCountry" element
     */
    org.apache.xmlbeans.XmlString xgetResidenceCountry();
    
    /**
     * True if has "ResidenceCountry" element
     */
    boolean isSetResidenceCountry();
    
    /**
     * Sets the "ResidenceCountry" element
     */
    void setResidenceCountry(java.lang.String residenceCountry);
    
    /**
     * Sets (as xml) the "ResidenceCountry" element
     */
    void xsetResidenceCountry(org.apache.xmlbeans.XmlString residenceCountry);
    
    /**
     * Unsets the "ResidenceCountry" element
     */
    void unsetResidenceCountry();
    
    /**
     * Gets array of all "PhoneList" elements
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.PhoneListType[] getPhoneListArray();
    
    /**
     * Gets ith "PhoneList" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.PhoneListType getPhoneListArray(int i);
    
    /**
     * Returns number of "PhoneList" element
     */
    int sizeOfPhoneListArray();
    
    /**
     * Sets array of all "PhoneList" element
     */
    void setPhoneListArray(com.cibeg.www.esb.financial.objects.v5_0.party.PhoneListType[] phoneListArray);
    
    /**
     * Sets ith "PhoneList" element
     */
    void setPhoneListArray(int i, com.cibeg.www.esb.financial.objects.v5_0.party.PhoneListType phoneList);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PhoneList" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.PhoneListType insertNewPhoneList(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PhoneList" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.PhoneListType addNewPhoneList();
    
    /**
     * Removes the ith "PhoneList" element
     */
    void removePhoneList(int i);
    
    /**
     * Gets the "EducationLevel" element
     */
    java.lang.String getEducationLevel();
    
    /**
     * Gets (as xml) the "EducationLevel" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C80Type xgetEducationLevel();
    
    /**
     * True if has "EducationLevel" element
     */
    boolean isSetEducationLevel();
    
    /**
     * Sets the "EducationLevel" element
     */
    void setEducationLevel(java.lang.String educationLevel);
    
    /**
     * Sets (as xml) the "EducationLevel" element
     */
    void xsetEducationLevel(com.cibeg.www.esb.common.v5_0.simpletypes.C80Type educationLevel);
    
    /**
     * Unsets the "EducationLevel" element
     */
    void unsetEducationLevel();
    
    /**
     * Gets the "Employment" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType getEmployment();
    
    /**
     * True if has "Employment" element
     */
    boolean isSetEmployment();
    
    /**
     * Sets the "Employment" element
     */
    void setEmployment(com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType employment);
    
    /**
     * Appends and returns a new empty "Employment" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType addNewEmployment();
    
    /**
     * Unsets the "Employment" element
     */
    void unsetEmployment();
    
    /**
     * Gets the "RetailGroup" element
     */
    java.lang.String getRetailGroup();
    
    /**
     * Gets (as xml) the "RetailGroup" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType.RetailGroup xgetRetailGroup();
    
    /**
     * True if has "RetailGroup" element
     */
    boolean isSetRetailGroup();
    
    /**
     * Sets the "RetailGroup" element
     */
    void setRetailGroup(java.lang.String retailGroup);
    
    /**
     * Sets (as xml) the "RetailGroup" element
     */
    void xsetRetailGroup(com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType.RetailGroup retailGroup);
    
    /**
     * Unsets the "RetailGroup" element
     */
    void unsetRetailGroup();
    
    /**
     * An XML RetailGroup(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType$RetailGroup.
     */
    public interface RetailGroup extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RetailGroup.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s5EA23382FB7455A704FEE7A54B3FCE66").resolveHandle("retailgroup4c45elemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType.RetailGroup newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType.RetailGroup) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType.RetailGroup newInstance() {
              return (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType.RetailGroup) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType.RetailGroup newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType.RetailGroup) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
