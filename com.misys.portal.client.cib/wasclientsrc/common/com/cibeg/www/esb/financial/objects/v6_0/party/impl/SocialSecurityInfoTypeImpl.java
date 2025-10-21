/*
 * XML Type:  SocialSecurityInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.SocialSecurityInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML SocialSecurityInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class SocialSecurityInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.SocialSecurityInfoType
{
    private static final long serialVersionUID = 1L;
    
    public SocialSecurityInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SSNUM$0 = 
        new javax.xml.namespace.QName("", "SSNum");
    private static final javax.xml.namespace.QName SSNAME$2 = 
        new javax.xml.namespace.QName("", "SSName");
    
    
    /**
     * Gets the "SSNum" element
     */
    public java.lang.String getSSNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SSNUM$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SSNum" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetSSNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(SSNUM$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "SSNum" element
     */
    public boolean isSetSSNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SSNUM$0) != 0;
        }
    }
    
    /**
     * Sets the "SSNum" element
     */
    public void setSSNum(java.lang.String ssNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SSNUM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SSNUM$0);
            }
            target.setStringValue(ssNum);
        }
    }
    
    /**
     * Sets (as xml) the "SSNum" element
     */
    public void xsetSSNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type ssNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(SSNUM$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().add_element_user(SSNUM$0);
            }
            target.set(ssNum);
        }
    }
    
    /**
     * Unsets the "SSNum" element
     */
    public void unsetSSNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SSNUM$0, 0);
        }
    }
    
    /**
     * Gets the "SSName" element
     */
    public java.lang.String getSSName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SSNAME$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SSName" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetSSName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(SSNAME$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "SSName" element
     */
    public boolean isSetSSName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SSNAME$2) != 0;
        }
    }
    
    /**
     * Sets the "SSName" element
     */
    public void setSSName(java.lang.String ssName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SSNAME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SSNAME$2);
            }
            target.setStringValue(ssName);
        }
    }
    
    /**
     * Sets (as xml) the "SSName" element
     */
    public void xsetSSName(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type ssName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(SSNAME$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().add_element_user(SSNAME$2);
            }
            target.set(ssName);
        }
    }
    
    /**
     * Unsets the "SSName" element
     */
    public void unsetSSName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SSNAME$2, 0);
        }
    }
}
