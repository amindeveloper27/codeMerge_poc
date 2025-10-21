/*
 * XML Type:  SignatoryType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.SignatoryType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party.impl;
/**
 * An XML SignatoryType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public class SignatoryTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.SignatoryType
{
    private static final long serialVersionUID = 1L;
    
    public SignatoryTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SIGNATORYPOSITION$0 = 
        new javax.xml.namespace.QName("", "SignatoryPosition");
    private static final javax.xml.namespace.QName FULLNAME$2 = 
        new javax.xml.namespace.QName("", "FullName");
    private static final javax.xml.namespace.QName CUSTIND$4 = 
        new javax.xml.namespace.QName("", "CustInd");
    private static final javax.xml.namespace.QName NATIONALITY$6 = 
        new javax.xml.namespace.QName("", "Nationality");
    private static final javax.xml.namespace.QName LEGALIDENTITY$8 = 
        new javax.xml.namespace.QName("", "LegalIdentity");
    private static final javax.xml.namespace.QName ATTORNEYTYPE$10 = 
        new javax.xml.namespace.QName("", "AttorneyType");
    private static final javax.xml.namespace.QName RELATION$12 = 
        new javax.xml.namespace.QName("", "Relation");
    private static final javax.xml.namespace.QName PHONE$14 = 
        new javax.xml.namespace.QName("", "Phone");
    private static final javax.xml.namespace.QName PHONECODE$16 = 
        new javax.xml.namespace.QName("", "PhoneCode");
    private static final javax.xml.namespace.QName ADDRESS$18 = 
        new javax.xml.namespace.QName("", "Address");
    private static final javax.xml.namespace.QName PERSONECOUNTRY$20 = 
        new javax.xml.namespace.QName("", "PersoneCountry");
    
    
    /**
     * Gets the "SignatoryPosition" element
     */
    public int getSignatoryPosition()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SIGNATORYPOSITION$0, 0);
            if (target == null)
            {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    /**
     * Gets (as xml) the "SignatoryPosition" element
     */
    public org.apache.xmlbeans.XmlInt xgetSignatoryPosition()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInt target = null;
            target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(SIGNATORYPOSITION$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "SignatoryPosition" element
     */
    public boolean isSetSignatoryPosition()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SIGNATORYPOSITION$0) != 0;
        }
    }
    
    /**
     * Sets the "SignatoryPosition" element
     */
    public void setSignatoryPosition(int signatoryPosition)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SIGNATORYPOSITION$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SIGNATORYPOSITION$0);
            }
            target.setIntValue(signatoryPosition);
        }
    }
    
    /**
     * Sets (as xml) the "SignatoryPosition" element
     */
    public void xsetSignatoryPosition(org.apache.xmlbeans.XmlInt signatoryPosition)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInt target = null;
            target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(SIGNATORYPOSITION$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlInt)get_store().add_element_user(SIGNATORYPOSITION$0);
            }
            target.set(signatoryPosition);
        }
    }
    
    /**
     * Unsets the "SignatoryPosition" element
     */
    public void unsetSignatoryPosition()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SIGNATORYPOSITION$0, 0);
        }
    }
    
    /**
     * Gets the "FullName" element
     */
    public java.lang.String getFullName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FULLNAME$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FullName" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC60Type xgetFullName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC60Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC60Type)get_store().find_element_user(FULLNAME$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "FullName" element
     */
    public boolean isSetFullName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FULLNAME$2) != 0;
        }
    }
    
    /**
     * Sets the "FullName" element
     */
    public void setFullName(java.lang.String fullName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FULLNAME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FULLNAME$2);
            }
            target.setStringValue(fullName);
        }
    }
    
    /**
     * Sets (as xml) the "FullName" element
     */
    public void xsetFullName(com.cibeg.www.esb.common.v7_0.simpletypes.NC60Type fullName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC60Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC60Type)get_store().find_element_user(FULLNAME$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC60Type)get_store().add_element_user(FULLNAME$2);
            }
            target.set(fullName);
        }
    }
    
    /**
     * Unsets the "FullName" element
     */
    public void unsetFullName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FULLNAME$2, 0);
        }
    }
    
    /**
     * Gets the "CustInd" element
     */
    public boolean getCustInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CUSTIND$4, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "CustInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetCustInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CUSTIND$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "CustInd" element
     */
    public boolean isSetCustInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CUSTIND$4) != 0;
        }
    }
    
    /**
     * Sets the "CustInd" element
     */
    public void setCustInd(boolean custInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CUSTIND$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CUSTIND$4);
            }
            target.setBooleanValue(custInd);
        }
    }
    
    /**
     * Sets (as xml) the "CustInd" element
     */
    public void xsetCustInd(org.apache.xmlbeans.XmlBoolean custInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CUSTIND$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(CUSTIND$4);
            }
            target.set(custInd);
        }
    }
    
    /**
     * Unsets the "CustInd" element
     */
    public void unsetCustInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CUSTIND$4, 0);
        }
    }
    
    /**
     * Gets the "Nationality" element
     */
    public java.lang.String getNationality()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NATIONALITY$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Nationality" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type xgetNationality()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type)get_store().find_element_user(NATIONALITY$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "Nationality" element
     */
    public boolean isSetNationality()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NATIONALITY$6) != 0;
        }
    }
    
    /**
     * Sets the "Nationality" element
     */
    public void setNationality(java.lang.String nationality)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NATIONALITY$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NATIONALITY$6);
            }
            target.setStringValue(nationality);
        }
    }
    
    /**
     * Sets (as xml) the "Nationality" element
     */
    public void xsetNationality(com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type nationality)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type)get_store().find_element_user(NATIONALITY$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type)get_store().add_element_user(NATIONALITY$6);
            }
            target.set(nationality);
        }
    }
    
    /**
     * Unsets the "Nationality" element
     */
    public void unsetNationality()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NATIONALITY$6, 0);
        }
    }
    
    /**
     * Gets the "LegalIdentity" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType getLegalIdentity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType)get_store().find_element_user(LEGALIDENTITY$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LegalIdentity" element
     */
    public boolean isSetLegalIdentity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALIDENTITY$8) != 0;
        }
    }
    
    /**
     * Sets the "LegalIdentity" element
     */
    public void setLegalIdentity(com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType legalIdentity)
    {
        generatedSetterHelperImpl(legalIdentity, LEGALIDENTITY$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LegalIdentity" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType addNewLegalIdentity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType)get_store().add_element_user(LEGALIDENTITY$8);
            return target;
        }
    }
    
    /**
     * Unsets the "LegalIdentity" element
     */
    public void unsetLegalIdentity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALIDENTITY$8, 0);
        }
    }
    
    /**
     * Gets the "AttorneyType" element
     */
    public java.lang.String getAttorneyType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ATTORNEYTYPE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AttorneyType" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetAttorneyType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(ATTORNEYTYPE$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "AttorneyType" element
     */
    public boolean isSetAttorneyType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ATTORNEYTYPE$10) != 0;
        }
    }
    
    /**
     * Sets the "AttorneyType" element
     */
    public void setAttorneyType(java.lang.String attorneyType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ATTORNEYTYPE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ATTORNEYTYPE$10);
            }
            target.setStringValue(attorneyType);
        }
    }
    
    /**
     * Sets (as xml) the "AttorneyType" element
     */
    public void xsetAttorneyType(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type attorneyType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(ATTORNEYTYPE$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(ATTORNEYTYPE$10);
            }
            target.set(attorneyType);
        }
    }
    
    /**
     * Unsets the "AttorneyType" element
     */
    public void unsetAttorneyType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ATTORNEYTYPE$10, 0);
        }
    }
    
    /**
     * Gets the "Relation" element
     */
    public java.lang.String getRelation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATION$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Relation" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type xgetRelation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(RELATION$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "Relation" element
     */
    public boolean isSetRelation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RELATION$12) != 0;
        }
    }
    
    /**
     * Sets the "Relation" element
     */
    public void setRelation(java.lang.String relation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATION$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATION$12);
            }
            target.setStringValue(relation);
        }
    }
    
    /**
     * Sets (as xml) the "Relation" element
     */
    public void xsetRelation(com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type relation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(RELATION$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().add_element_user(RELATION$12);
            }
            target.set(relation);
        }
    }
    
    /**
     * Unsets the "Relation" element
     */
    public void unsetRelation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RELATION$12, 0);
        }
    }
    
    /**
     * Gets the "Phone" element
     */
    public java.lang.String getPhone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PHONE$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Phone" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type xgetPhone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type)get_store().find_element_user(PHONE$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "Phone" element
     */
    public boolean isSetPhone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PHONE$14) != 0;
        }
    }
    
    /**
     * Sets the "Phone" element
     */
    public void setPhone(java.lang.String phone)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PHONE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PHONE$14);
            }
            target.setStringValue(phone);
        }
    }
    
    /**
     * Sets (as xml) the "Phone" element
     */
    public void xsetPhone(com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type phone)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type)get_store().find_element_user(PHONE$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type)get_store().add_element_user(PHONE$14);
            }
            target.set(phone);
        }
    }
    
    /**
     * Unsets the "Phone" element
     */
    public void unsetPhone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PHONE$14, 0);
        }
    }
    
    /**
     * Gets the "PhoneCode" element
     */
    public java.lang.String getPhoneCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PHONECODE$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PhoneCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type xgetPhoneCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type)get_store().find_element_user(PHONECODE$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "PhoneCode" element
     */
    public boolean isSetPhoneCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PHONECODE$16) != 0;
        }
    }
    
    /**
     * Sets the "PhoneCode" element
     */
    public void setPhoneCode(java.lang.String phoneCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PHONECODE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PHONECODE$16);
            }
            target.setStringValue(phoneCode);
        }
    }
    
    /**
     * Sets (as xml) the "PhoneCode" element
     */
    public void xsetPhoneCode(com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type phoneCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type)get_store().find_element_user(PHONECODE$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type)get_store().add_element_user(PHONECODE$16);
            }
            target.set(phoneCode);
        }
    }
    
    /**
     * Unsets the "PhoneCode" element
     */
    public void unsetPhoneCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PHONECODE$16, 0);
        }
    }
    
    /**
     * Gets the "Address" element
     */
    public java.lang.String getAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESS$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Address" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(ADDRESS$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "Address" element
     */
    public boolean isSetAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDRESS$18) != 0;
        }
    }
    
    /**
     * Sets the "Address" element
     */
    public void setAddress(java.lang.String address)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESS$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDRESS$18);
            }
            target.setStringValue(address);
        }
    }
    
    /**
     * Sets (as xml) the "Address" element
     */
    public void xsetAddress(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type address)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(ADDRESS$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(ADDRESS$18);
            }
            target.set(address);
        }
    }
    
    /**
     * Unsets the "Address" element
     */
    public void unsetAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDRESS$18, 0);
        }
    }
    
    /**
     * Gets the "PersoneCountry" element
     */
    public java.lang.String getPersoneCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PERSONECOUNTRY$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PersoneCountry" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type xgetPersoneCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(PERSONECOUNTRY$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "PersoneCountry" element
     */
    public boolean isSetPersoneCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PERSONECOUNTRY$20) != 0;
        }
    }
    
    /**
     * Sets the "PersoneCountry" element
     */
    public void setPersoneCountry(java.lang.String personeCountry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PERSONECOUNTRY$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PERSONECOUNTRY$20);
            }
            target.setStringValue(personeCountry);
        }
    }
    
    /**
     * Sets (as xml) the "PersoneCountry" element
     */
    public void xsetPersoneCountry(com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type personeCountry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(PERSONECOUNTRY$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().add_element_user(PERSONECOUNTRY$20);
            }
            target.set(personeCountry);
        }
    }
    
    /**
     * Unsets the "PersoneCountry" element
     */
    public void unsetPersoneCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PERSONECOUNTRY$20, 0);
        }
    }
}
