/*
 * XML Type:  PersonNameType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.creditrating.PersonNameType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.creditrating.impl;
/**
 * An XML PersonNameType(@http://www.cibeg.com/esb/financial/objects/v7.0/creditrating).
 *
 * This is a complex type.
 */
public class PersonNameTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.creditrating.PersonNameType
{
    private static final long serialVersionUID = 1L;
    
    public PersonNameTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName GIVENNAME$0 = 
        new javax.xml.namespace.QName("", "GivenName");
    private static final javax.xml.namespace.QName MIDDLENAME$2 = 
        new javax.xml.namespace.QName("", "MiddleName");
    private static final javax.xml.namespace.QName FAMILYNAME$4 = 
        new javax.xml.namespace.QName("", "FamilyName");
    
    
    /**
     * Gets the "GivenName" element
     */
    public java.lang.String getGivenName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GIVENNAME$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "GivenName" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type xgetGivenName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type)get_store().find_element_user(GIVENNAME$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "GivenName" element
     */
    public boolean isSetGivenName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GIVENNAME$0) != 0;
        }
    }
    
    /**
     * Sets the "GivenName" element
     */
    public void setGivenName(java.lang.String givenName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GIVENNAME$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GIVENNAME$0);
            }
            target.setStringValue(givenName);
        }
    }
    
    /**
     * Sets (as xml) the "GivenName" element
     */
    public void xsetGivenName(com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type givenName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type)get_store().find_element_user(GIVENNAME$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type)get_store().add_element_user(GIVENNAME$0);
            }
            target.set(givenName);
        }
    }
    
    /**
     * Unsets the "GivenName" element
     */
    public void unsetGivenName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GIVENNAME$0, 0);
        }
    }
    
    /**
     * Gets the "MiddleName" element
     */
    public java.lang.String getMiddleName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIDDLENAME$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MiddleName" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type xgetMiddleName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type)get_store().find_element_user(MIDDLENAME$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "MiddleName" element
     */
    public boolean isSetMiddleName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MIDDLENAME$2) != 0;
        }
    }
    
    /**
     * Sets the "MiddleName" element
     */
    public void setMiddleName(java.lang.String middleName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIDDLENAME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIDDLENAME$2);
            }
            target.setStringValue(middleName);
        }
    }
    
    /**
     * Sets (as xml) the "MiddleName" element
     */
    public void xsetMiddleName(com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type middleName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type)get_store().find_element_user(MIDDLENAME$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type)get_store().add_element_user(MIDDLENAME$2);
            }
            target.set(middleName);
        }
    }
    
    /**
     * Unsets the "MiddleName" element
     */
    public void unsetMiddleName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MIDDLENAME$2, 0);
        }
    }
    
    /**
     * Gets the "FamilyName" element
     */
    public java.lang.String getFamilyName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FAMILYNAME$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FamilyName" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC90Type xgetFamilyName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC90Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC90Type)get_store().find_element_user(FAMILYNAME$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "FamilyName" element
     */
    public void setFamilyName(java.lang.String familyName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FAMILYNAME$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FAMILYNAME$4);
            }
            target.setStringValue(familyName);
        }
    }
    
    /**
     * Sets (as xml) the "FamilyName" element
     */
    public void xsetFamilyName(com.cibeg.www.esb.common.v7_0.simpletypes.NC90Type familyName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC90Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC90Type)get_store().find_element_user(FAMILYNAME$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC90Type)get_store().add_element_user(FAMILYNAME$4);
            }
            target.set(familyName);
        }
    }
}
