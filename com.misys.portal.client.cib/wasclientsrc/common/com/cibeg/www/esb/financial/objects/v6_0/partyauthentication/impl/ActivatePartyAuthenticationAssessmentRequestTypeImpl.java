/*
 * XML Type:  ActivatePartyAuthenticationAssessmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.impl;
/**
 * An XML ActivatePartyAuthenticationAssessmentRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/partyauthentication).
 *
 * This is a complex type.
 */
public class ActivatePartyAuthenticationAssessmentRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType
{
    private static final long serialVersionUID = 1L;
    
    public ActivatePartyAuthenticationAssessmentRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYID$0 = 
        new javax.xml.namespace.QName("", "PartyId");
    private static final javax.xml.namespace.QName DERIVATIONCODE$2 = 
        new javax.xml.namespace.QName("", "DERIVATIONCODE");
    private static final javax.xml.namespace.QName DOMAIN$4 = 
        new javax.xml.namespace.QName("", "Domain");
    private static final javax.xml.namespace.QName OU$6 = 
        new javax.xml.namespace.QName("", "OU");
    
    
    /**
     * Gets the "PartyId" element
     */
    public java.lang.String getPartyId()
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
     * Gets (as xml) the "PartyId" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.PartyId xgetPartyId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.PartyId target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.PartyId)get_store().find_element_user(PARTYID$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PartyId" element
     */
    public void setPartyId(java.lang.String partyId)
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
            target.setStringValue(partyId);
        }
    }
    
    /**
     * Sets (as xml) the "PartyId" element
     */
    public void xsetPartyId(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.PartyId partyId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.PartyId target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.PartyId)get_store().find_element_user(PARTYID$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.PartyId)get_store().add_element_user(PARTYID$0);
            }
            target.set(partyId);
        }
    }
    
    /**
     * Gets the "DERIVATIONCODE" element
     */
    public java.lang.String getDERIVATIONCODE()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DERIVATIONCODE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DERIVATIONCODE" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.DERIVATIONCODE xgetDERIVATIONCODE()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.DERIVATIONCODE target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.DERIVATIONCODE)get_store().find_element_user(DERIVATIONCODE$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "DERIVATIONCODE" element
     */
    public void setDERIVATIONCODE(java.lang.String derivationcode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DERIVATIONCODE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DERIVATIONCODE$2);
            }
            target.setStringValue(derivationcode);
        }
    }
    
    /**
     * Sets (as xml) the "DERIVATIONCODE" element
     */
    public void xsetDERIVATIONCODE(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.DERIVATIONCODE derivationcode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.DERIVATIONCODE target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.DERIVATIONCODE)get_store().find_element_user(DERIVATIONCODE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.DERIVATIONCODE)get_store().add_element_user(DERIVATIONCODE$2);
            }
            target.set(derivationcode);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DOMAIN$4, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DOMAIN$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "Domain" element
     */
    public boolean isSetDomain()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DOMAIN$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DOMAIN$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DOMAIN$4);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DOMAIN$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DOMAIN$4);
            }
            target.set(domain);
        }
    }
    
    /**
     * Unsets the "Domain" element
     */
    public void unsetDomain()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DOMAIN$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OU$6, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OU$6, 0);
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
            return get_store().count_elements(OU$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OU$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OU$6);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OU$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OU$6);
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
            get_store().remove_element(OU$6, 0);
        }
    }
    /**
     * An XML PartyId(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType$PartyId.
     */
    public static class PartyIdImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.PartyId
    {
        private static final long serialVersionUID = 1L;
        
        public PartyIdImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected PartyIdImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML DERIVATIONCODE(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType$DERIVATIONCODE.
     */
    public static class DERIVATIONCODEImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.DERIVATIONCODE
    {
        private static final long serialVersionUID = 1L;
        
        public DERIVATIONCODEImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected DERIVATIONCODEImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
