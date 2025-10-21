/*
 * XML Type:  CRInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.CRInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML CRInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class CRInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.CRInfoType
{
    private static final long serialVersionUID = 1L;
    
    public CRInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PROFILE$0 = 
        new javax.xml.namespace.QName("", "Profile");
    private static final javax.xml.namespace.QName PROFILETYPE$2 = 
        new javax.xml.namespace.QName("", "ProfileType");
    
    
    /**
     * Gets the "Profile" element
     */
    public java.lang.String getProfile()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROFILE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Profile" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetProfile()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(PROFILE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Profile" element
     */
    public boolean isSetProfile()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PROFILE$0) != 0;
        }
    }
    
    /**
     * Sets the "Profile" element
     */
    public void setProfile(java.lang.String profile)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROFILE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROFILE$0);
            }
            target.setStringValue(profile);
        }
    }
    
    /**
     * Sets (as xml) the "Profile" element
     */
    public void xsetProfile(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type profile)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(PROFILE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().add_element_user(PROFILE$0);
            }
            target.set(profile);
        }
    }
    
    /**
     * Unsets the "Profile" element
     */
    public void unsetProfile()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PROFILE$0, 0);
        }
    }
    
    /**
     * Gets the "ProfileType" element
     */
    public java.lang.String getProfileType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROFILETYPE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProfileType" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetProfileType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(PROFILETYPE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "ProfileType" element
     */
    public boolean isSetProfileType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PROFILETYPE$2) != 0;
        }
    }
    
    /**
     * Sets the "ProfileType" element
     */
    public void setProfileType(java.lang.String profileType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROFILETYPE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROFILETYPE$2);
            }
            target.setStringValue(profileType);
        }
    }
    
    /**
     * Sets (as xml) the "ProfileType" element
     */
    public void xsetProfileType(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type profileType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(PROFILETYPE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().add_element_user(PROFILETYPE$2);
            }
            target.set(profileType);
        }
    }
    
    /**
     * Unsets the "ProfileType" element
     */
    public void unsetProfileType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PROFILETYPE$2, 0);
        }
    }
}
