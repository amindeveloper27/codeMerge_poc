/*
 * XML Type:  SecTokenLoginTyp
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.impl;
/**
 * An XML SecTokenLoginTyp(@http://www.cibeg.com/esb/financial/objects/v6.0/partyauthentication).
 *
 * This is a complex type.
 */
public class SecTokenLoginTypImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp
{
    private static final long serialVersionUID = 1L;
    
    public SecTokenLoginTypImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYID$0 = 
        new javax.xml.namespace.QName("", "PartyID");
    private static final javax.xml.namespace.QName SUBJECTPSWD$2 = 
        new javax.xml.namespace.QName("", "SubjectPswd");
    private static final javax.xml.namespace.QName SUBJECTPASSCODE$4 = 
        new javax.xml.namespace.QName("", "SubjectPassCode");
    
    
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
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.PartyID xgetPartyID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.PartyID target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.PartyID)get_store().find_element_user(PARTYID$0, 0);
            return target;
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
    public void xsetPartyID(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.PartyID partyID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.PartyID target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.PartyID)get_store().find_element_user(PARTYID$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.PartyID)get_store().add_element_user(PARTYID$0);
            }
            target.set(partyID);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBJECTPSWD$2, 0);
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
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPswd xgetSubjectPswd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPswd target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPswd)get_store().find_element_user(SUBJECTPSWD$2, 0);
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
            return get_store().count_elements(SUBJECTPSWD$2) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBJECTPSWD$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUBJECTPSWD$2);
            }
            target.setStringValue(subjectPswd);
        }
    }
    
    /**
     * Sets (as xml) the "SubjectPswd" element
     */
    public void xsetSubjectPswd(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPswd subjectPswd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPswd target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPswd)get_store().find_element_user(SUBJECTPSWD$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPswd)get_store().add_element_user(SUBJECTPSWD$2);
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
            get_store().remove_element(SUBJECTPSWD$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBJECTPASSCODE$4, 0);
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
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPassCode xgetSubjectPassCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPassCode target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPassCode)get_store().find_element_user(SUBJECTPASSCODE$4, 0);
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
            return get_store().count_elements(SUBJECTPASSCODE$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBJECTPASSCODE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUBJECTPASSCODE$4);
            }
            target.setStringValue(subjectPassCode);
        }
    }
    
    /**
     * Sets (as xml) the "SubjectPassCode" element
     */
    public void xsetSubjectPassCode(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPassCode subjectPassCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPassCode target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPassCode)get_store().find_element_user(SUBJECTPASSCODE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPassCode)get_store().add_element_user(SUBJECTPASSCODE$4);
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
            get_store().remove_element(SUBJECTPASSCODE$4, 0);
        }
    }
    /**
     * An XML PartyID(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp$PartyID.
     */
    public static class PartyIDImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.PartyID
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
     * An XML SubjectPswd(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp$SubjectPswd.
     */
    public static class SubjectPswdImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPswd
    {
        private static final long serialVersionUID = 1L;
        
        public SubjectPswdImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected SubjectPswdImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML SubjectPassCode(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp$SubjectPassCode.
     */
    public static class SubjectPassCodeImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPassCode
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
