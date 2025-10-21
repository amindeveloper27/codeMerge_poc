/*
 * XML Type:  EvaluatePartyAuthenticationAssessmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.impl;
/**
 * An XML EvaluatePartyAuthenticationAssessmentRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/partyauthentication).
 *
 * This is a complex type.
 */
public class EvaluatePartyAuthenticationAssessmentRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType
{
    private static final long serialVersionUID = 1L;
    
    public EvaluatePartyAuthenticationAssessmentRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SECTOKENLOGIN$0 = 
        new javax.xml.namespace.QName("", "SecTokenLogin");
    private static final javax.xml.namespace.QName DOMAIN$2 = 
        new javax.xml.namespace.QName("", "Domain");
    private static final javax.xml.namespace.QName OU$4 = 
        new javax.xml.namespace.QName("", "OU");
    private static final javax.xml.namespace.QName TOKENTYPE$6 = 
        new javax.xml.namespace.QName("", "TokenType");
    private static final javax.xml.namespace.QName PERSONDATA$8 = 
        new javax.xml.namespace.QName("", "PersonData");
    
    
    /**
     * Gets the "SecTokenLogin" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp getSecTokenLogin()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp)get_store().find_element_user(SECTOKENLOGIN$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SecTokenLogin" element
     */
    public void setSecTokenLogin(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp secTokenLogin)
    {
        generatedSetterHelperImpl(secTokenLogin, SECTOKENLOGIN$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "SecTokenLogin" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp addNewSecTokenLogin()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp)get_store().add_element_user(SECTOKENLOGIN$0);
            return target;
        }
    }
    
    /**
     * Gets the "Domain" element
     */
    public java.lang.String getDomain()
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
     * Gets (as xml) the "Domain" element
     */
    public org.apache.xmlbeans.XmlString xgetDomain()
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
     * Sets the "Domain" element
     */
    public void setDomain(java.lang.String domain)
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
     * Sets (as xml) the "Domain" element
     */
    public void xsetDomain(org.apache.xmlbeans.XmlString domain)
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
     * Gets the "TokenType" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.OTPTypeType.Enum getTokenType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOKENTYPE$6, 0);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.OTPTypeType)get_store().find_element_user(TOKENTYPE$6, 0);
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
            return get_store().count_elements(TOKENTYPE$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOKENTYPE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOKENTYPE$6);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.OTPTypeType)get_store().find_element_user(TOKENTYPE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.OTPTypeType)get_store().add_element_user(TOKENTYPE$6);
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
            get_store().remove_element(TOKENTYPE$6, 0);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PersonDataTyp)get_store().find_element_user(PERSONDATA$8, 0);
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
            return get_store().count_elements(PERSONDATA$8) != 0;
        }
    }
    
    /**
     * Sets the "PersonData" element
     */
    public void setPersonData(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PersonDataTyp personData)
    {
        generatedSetterHelperImpl(personData, PERSONDATA$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PersonDataTyp)get_store().add_element_user(PERSONDATA$8);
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
            get_store().remove_element(PERSONDATA$8, 0);
        }
    }
}
