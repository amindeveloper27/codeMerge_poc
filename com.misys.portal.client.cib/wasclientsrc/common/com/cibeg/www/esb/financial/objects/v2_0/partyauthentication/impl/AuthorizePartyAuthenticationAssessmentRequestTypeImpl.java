/*
 * XML Type:  AuthorizePartyAuthenticationAssessmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.impl;
/**
 * An XML AuthorizePartyAuthenticationAssessmentRequestType(@http://www.cibeg.com/esb/financial/objects/v2.0/partyauthentication).
 *
 * This is a complex type.
 */
public class AuthorizePartyAuthenticationAssessmentRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType
{
    
    public AuthorizePartyAuthenticationAssessmentRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PRIMARYPARTYID$0 = 
        new javax.xml.namespace.QName("", "PrimaryPartyID");
    private static final javax.xml.namespace.QName DOMAIN$2 = 
        new javax.xml.namespace.QName("", "DOMAIN");
    private static final javax.xml.namespace.QName OU$4 = 
        new javax.xml.namespace.QName("", "OU");
    private static final javax.xml.namespace.QName CHANNELPARTYID$6 = 
        new javax.xml.namespace.QName("", "ChannelPartyID");
    private static final javax.xml.namespace.QName SUBJECTPASSCODE$8 = 
        new javax.xml.namespace.QName("", "SubjectPassCode");
    private static final javax.xml.namespace.QName PERSONALDATA$10 = 
        new javax.xml.namespace.QName("", "PersonalData");
    
    
    /**
     * Gets the "PrimaryPartyID" element
     */
    public java.lang.String getPrimaryPartyID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRIMARYPARTYID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PrimaryPartyID" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.PrimaryPartyID xgetPrimaryPartyID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.PrimaryPartyID target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.PrimaryPartyID)get_store().find_element_user(PRIMARYPARTYID$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PrimaryPartyID" element
     */
    public void setPrimaryPartyID(java.lang.String primaryPartyID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRIMARYPARTYID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRIMARYPARTYID$0);
            }
            target.setStringValue(primaryPartyID);
        }
    }
    
    /**
     * Sets (as xml) the "PrimaryPartyID" element
     */
    public void xsetPrimaryPartyID(com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.PrimaryPartyID primaryPartyID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.PrimaryPartyID target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.PrimaryPartyID)get_store().find_element_user(PRIMARYPARTYID$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.PrimaryPartyID)get_store().add_element_user(PRIMARYPARTYID$0);
            }
            target.set(primaryPartyID);
        }
    }
    
    /**
     * Gets the "DOMAIN" element
     */
    public java.lang.String getDOMAIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DOMAIN$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DOMAIN" element
     */
    public org.apache.xmlbeans.XmlString xgetDOMAIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DOMAIN$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "DOMAIN" element
     */
    public void setDOMAIN(java.lang.String domain)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DOMAIN$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DOMAIN$2);
            }
            target.setStringValue(domain);
        }
    }
    
    /**
     * Sets (as xml) the "DOMAIN" element
     */
    public void xsetDOMAIN(org.apache.xmlbeans.XmlString domain)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DOMAIN$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DOMAIN$2);
            }
            target.set(domain);
        }
    }
    
    /**
     * Gets the "OU" element
     */
    public java.lang.String getOU()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OU$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OU" element
     */
    public org.apache.xmlbeans.XmlString xgetOU()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OU$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "OU" element
     */
    public boolean isSetOU()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OU$4) != 0;
        }
    }
    
    /**
     * Sets the "OU" element
     */
    public void setOU(java.lang.String ou)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OU$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OU$4);
            }
            target.setStringValue(ou);
        }
    }
    
    /**
     * Sets (as xml) the "OU" element
     */
    public void xsetOU(org.apache.xmlbeans.XmlString ou)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OU$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OU$4);
            }
            target.set(ou);
        }
    }
    
    /**
     * Unsets the "OU" element
     */
    public void unsetOU()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OU$4, 0);
        }
    }
    
    /**
     * Gets the "ChannelPartyID" element
     */
    public java.lang.String getChannelPartyID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHANNELPARTYID$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChannelPartyID" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.ChannelPartyID xgetChannelPartyID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.ChannelPartyID target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.ChannelPartyID)get_store().find_element_user(CHANNELPARTYID$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ChannelPartyID" element
     */
    public void setChannelPartyID(java.lang.String channelPartyID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHANNELPARTYID$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHANNELPARTYID$6);
            }
            target.setStringValue(channelPartyID);
        }
    }
    
    /**
     * Sets (as xml) the "ChannelPartyID" element
     */
    public void xsetChannelPartyID(com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.ChannelPartyID channelPartyID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.ChannelPartyID target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.ChannelPartyID)get_store().find_element_user(CHANNELPARTYID$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.ChannelPartyID)get_store().add_element_user(CHANNELPARTYID$6);
            }
            target.set(channelPartyID);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBJECTPASSCODE$8, 0);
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
    public com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.SubjectPassCode xgetSubjectPassCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.SubjectPassCode target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.SubjectPassCode)get_store().find_element_user(SUBJECTPASSCODE$8, 0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBJECTPASSCODE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUBJECTPASSCODE$8);
            }
            target.setStringValue(subjectPassCode);
        }
    }
    
    /**
     * Sets (as xml) the "SubjectPassCode" element
     */
    public void xsetSubjectPassCode(com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.SubjectPassCode subjectPassCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.SubjectPassCode target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.SubjectPassCode)get_store().find_element_user(SUBJECTPASSCODE$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.SubjectPassCode)get_store().add_element_user(SUBJECTPASSCODE$8);
            }
            target.set(subjectPassCode);
        }
    }
    
    /**
     * Gets the "PersonalData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.PersonDataTyp getPersonalData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.PersonDataTyp target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.PersonDataTyp)get_store().find_element_user(PERSONALDATA$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "PersonalData" element
     */
    public void setPersonalData(com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.PersonDataTyp personalData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.PersonDataTyp target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.PersonDataTyp)get_store().find_element_user(PERSONALDATA$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.PersonDataTyp)get_store().add_element_user(PERSONALDATA$10);
            }
            target.set(personalData);
        }
    }
    
    /**
     * Appends and returns a new empty "PersonalData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.PersonDataTyp addNewPersonalData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.PersonDataTyp target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.PersonDataTyp)get_store().add_element_user(PERSONALDATA$10);
            return target;
        }
    }
    /**
     * An XML PrimaryPartyID(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType$PrimaryPartyID.
     */
    public static class PrimaryPartyIDImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.PrimaryPartyID
    {
        
        public PrimaryPartyIDImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected PrimaryPartyIDImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML ChannelPartyID(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType$ChannelPartyID.
     */
    public static class ChannelPartyIDImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.ChannelPartyID
    {
        
        public ChannelPartyIDImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected ChannelPartyIDImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML SubjectPassCode(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType$SubjectPassCode.
     */
    public static class SubjectPassCodeImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.SubjectPassCode
    {
        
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
