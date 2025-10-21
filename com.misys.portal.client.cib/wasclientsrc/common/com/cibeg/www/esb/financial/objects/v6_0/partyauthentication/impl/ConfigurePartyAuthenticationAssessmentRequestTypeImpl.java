/*
 * XML Type:  ConfigurePartyAuthenticationAssessmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.impl;
/**
 * An XML ConfigurePartyAuthenticationAssessmentRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/partyauthentication).
 *
 * This is a complex type.
 */
public class ConfigurePartyAuthenticationAssessmentRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType
{
    private static final long serialVersionUID = 1L;
    
    public ConfigurePartyAuthenticationAssessmentRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYID$0 = 
        new javax.xml.namespace.QName("", "PartyID");
    private static final javax.xml.namespace.QName SERIALNUMBER$2 = 
        new javax.xml.namespace.QName("", "SerialNumber");
    private static final javax.xml.namespace.QName TOKENTYPE$4 = 
        new javax.xml.namespace.QName("", "TokenType");
    private static final javax.xml.namespace.QName PERSONDATA$6 = 
        new javax.xml.namespace.QName("", "PersonData");
    private static final javax.xml.namespace.QName SUBJECTPSWD$8 = 
        new javax.xml.namespace.QName("", "SubjectPswd");
    private static final javax.xml.namespace.QName SUBJECTPASSCODE$10 = 
        new javax.xml.namespace.QName("", "SubjectPassCode");
    private static final javax.xml.namespace.QName PARTYCHANNELDATA$12 = 
        new javax.xml.namespace.QName("", "PartyChannelData");
    
    
    /**
     * Gets the "PartyID" element
     */
    public java.lang.String getPartyID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyID" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.PartyID xgetPartyID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.PartyID target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.PartyID)get_store().find_element_user(PARTYID$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyID" element
     */
    public boolean isSetPartyID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYID$0) != 0;
        }
    }
    
    /**
     * Sets the "PartyID" element
     */
    public void setPartyID(java.lang.String partyID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYID$0);
            }
            target.setStringValue(partyID);
        }
    }
    
    /**
     * Sets (as xml) the "PartyID" element
     */
    public void xsetPartyID(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.PartyID partyID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.PartyID target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.PartyID)get_store().find_element_user(PARTYID$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.PartyID)get_store().add_element_user(PARTYID$0);
            }
            target.set(partyID);
        }
    }
    
    /**
     * Unsets the "PartyID" element
     */
    public void unsetPartyID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYID$0, 0);
        }
    }
    
    /**
     * Gets the "SerialNumber" element
     */
    public java.lang.String getSerialNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SERIALNUMBER$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SerialNumber" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SerialNumber xgetSerialNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SerialNumber target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SerialNumber)get_store().find_element_user(SERIALNUMBER$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "SerialNumber" element
     */
    public boolean isSetSerialNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SERIALNUMBER$2) != 0;
        }
    }
    
    /**
     * Sets the "SerialNumber" element
     */
    public void setSerialNumber(java.lang.String serialNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SERIALNUMBER$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SERIALNUMBER$2);
            }
            target.setStringValue(serialNumber);
        }
    }
    
    /**
     * Sets (as xml) the "SerialNumber" element
     */
    public void xsetSerialNumber(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SerialNumber serialNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SerialNumber target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SerialNumber)get_store().find_element_user(SERIALNUMBER$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SerialNumber)get_store().add_element_user(SERIALNUMBER$2);
            }
            target.set(serialNumber);
        }
    }
    
    /**
     * Unsets the "SerialNumber" element
     */
    public void unsetSerialNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SERIALNUMBER$2, 0);
        }
    }
    
    /**
     * Gets the "TokenType" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.OTPTypeType.Enum getTokenType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOKENTYPE$4, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.OTPTypeType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "TokenType" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.OTPTypeType xgetTokenType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.OTPTypeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.OTPTypeType)get_store().find_element_user(TOKENTYPE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "TokenType" element
     */
    public boolean isSetTokenType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOKENTYPE$4) != 0;
        }
    }
    
    /**
     * Sets the "TokenType" element
     */
    public void setTokenType(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.OTPTypeType.Enum tokenType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOKENTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOKENTYPE$4);
            }
            target.setEnumValue(tokenType);
        }
    }
    
    /**
     * Sets (as xml) the "TokenType" element
     */
    public void xsetTokenType(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.OTPTypeType tokenType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.OTPTypeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.OTPTypeType)get_store().find_element_user(TOKENTYPE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.OTPTypeType)get_store().add_element_user(TOKENTYPE$4);
            }
            target.set(tokenType);
        }
    }
    
    /**
     * Unsets the "TokenType" element
     */
    public void unsetTokenType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOKENTYPE$4, 0);
        }
    }
    
    /**
     * Gets the "PersonData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PersonDataTyp getPersonData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PersonDataTyp target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PersonDataTyp)get_store().find_element_user(PERSONDATA$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PersonData" element
     */
    public boolean isSetPersonData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PERSONDATA$6) != 0;
        }
    }
    
    /**
     * Sets the "PersonData" element
     */
    public void setPersonData(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PersonDataTyp personData)
    {
        generatedSetterHelperImpl(personData, PERSONDATA$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PersonData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PersonDataTyp addNewPersonData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PersonDataTyp target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PersonDataTyp)get_store().add_element_user(PERSONDATA$6);
            return target;
        }
    }
    
    /**
     * Unsets the "PersonData" element
     */
    public void unsetPersonData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PERSONDATA$6, 0);
        }
    }
    
    /**
     * Gets the "SubjectPswd" element
     */
    public java.lang.String getSubjectPswd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBJECTPSWD$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SubjectPswd" element
     */
    public org.apache.xmlbeans.XmlString xgetSubjectPswd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SUBJECTPSWD$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "SubjectPswd" element
     */
    public boolean isSetSubjectPswd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SUBJECTPSWD$8) != 0;
        }
    }
    
    /**
     * Sets the "SubjectPswd" element
     */
    public void setSubjectPswd(java.lang.String subjectPswd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBJECTPSWD$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUBJECTPSWD$8);
            }
            target.setStringValue(subjectPswd);
        }
    }
    
    /**
     * Sets (as xml) the "SubjectPswd" element
     */
    public void xsetSubjectPswd(org.apache.xmlbeans.XmlString subjectPswd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SUBJECTPSWD$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SUBJECTPSWD$8);
            }
            target.set(subjectPswd);
        }
    }
    
    /**
     * Unsets the "SubjectPswd" element
     */
    public void unsetSubjectPswd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SUBJECTPSWD$8, 0);
        }
    }
    
    /**
     * Gets the "SubjectPassCode" element
     */
    public java.lang.String getSubjectPassCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBJECTPASSCODE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SubjectPassCode" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SubjectPassCode xgetSubjectPassCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SubjectPassCode target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SubjectPassCode)get_store().find_element_user(SUBJECTPASSCODE$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "SubjectPassCode" element
     */
    public boolean isSetSubjectPassCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SUBJECTPASSCODE$10) != 0;
        }
    }
    
    /**
     * Sets the "SubjectPassCode" element
     */
    public void setSubjectPassCode(java.lang.String subjectPassCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBJECTPASSCODE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUBJECTPASSCODE$10);
            }
            target.setStringValue(subjectPassCode);
        }
    }
    
    /**
     * Sets (as xml) the "SubjectPassCode" element
     */
    public void xsetSubjectPassCode(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SubjectPassCode subjectPassCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SubjectPassCode target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SubjectPassCode)get_store().find_element_user(SUBJECTPASSCODE$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SubjectPassCode)get_store().add_element_user(SUBJECTPASSCODE$10);
            }
            target.set(subjectPassCode);
        }
    }
    
    /**
     * Unsets the "SubjectPassCode" element
     */
    public void unsetSubjectPassCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SUBJECTPASSCODE$10, 0);
        }
    }
    
    /**
     * Gets the "PartyChannelData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PartyChannelDataType getPartyChannelData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PartyChannelDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PartyChannelDataType)get_store().find_element_user(PARTYCHANNELDATA$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PartyChannelData" element
     */
    public boolean isSetPartyChannelData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYCHANNELDATA$12) != 0;
        }
    }
    
    /**
     * Sets the "PartyChannelData" element
     */
    public void setPartyChannelData(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PartyChannelDataType partyChannelData)
    {
        generatedSetterHelperImpl(partyChannelData, PARTYCHANNELDATA$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PartyChannelData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PartyChannelDataType addNewPartyChannelData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PartyChannelDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PartyChannelDataType)get_store().add_element_user(PARTYCHANNELDATA$12);
            return target;
        }
    }
    
    /**
     * Unsets the "PartyChannelData" element
     */
    public void unsetPartyChannelData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYCHANNELDATA$12, 0);
        }
    }
    /**
     * An XML PartyID(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType$PartyID.
     */
    public static class PartyIDImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.PartyID
    {
        private static final long serialVersionUID = 1L;
        
        public PartyIDImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected PartyIDImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML SerialNumber(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType$SerialNumber.
     */
    public static class SerialNumberImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SerialNumber
    {
        private static final long serialVersionUID = 1L;
        
        public SerialNumberImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected SerialNumberImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML SubjectPassCode(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType$SubjectPassCode.
     */
    public static class SubjectPassCodeImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SubjectPassCode
    {
        private static final long serialVersionUID = 1L;
        
        public SubjectPassCodeImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected SubjectPassCodeImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
