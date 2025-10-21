/*
 * XML Type:  EvaluatePartyAuthenticationAssessmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.impl;
/**
 * An XML EvaluatePartyAuthenticationAssessmentRequestType(@http://www.cibeg.com/esb/financial/objects/v2.0/partyauthentication).
 *
 * This is a complex type.
 */
public class EvaluatePartyAuthenticationAssessmentRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType
{
    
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
    
    
    /**
     * Gets the "SecTokenLogin" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.SecTokenLoginTyp getSecTokenLogin()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.SecTokenLoginTyp target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.SecTokenLoginTyp)get_store().find_element_user(SECTOKENLOGIN$0, 0);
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
    public void setSecTokenLogin(com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.SecTokenLoginTyp secTokenLogin)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.SecTokenLoginTyp target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.SecTokenLoginTyp)get_store().find_element_user(SECTOKENLOGIN$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.SecTokenLoginTyp)get_store().add_element_user(SECTOKENLOGIN$0);
            }
            target.set(secTokenLogin);
        }
    }
    
    /**
     * Appends and returns a new empty "SecTokenLogin" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.SecTokenLoginTyp addNewSecTokenLogin()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.SecTokenLoginTyp target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.SecTokenLoginTyp)get_store().add_element_user(SECTOKENLOGIN$0);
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
}
