/*
 * XML Type:  PhoneNumType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.commontypes.PhoneNumType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.commontypes.impl;
/**
 * An XML PhoneNumType(@http://www.cibeg.com/esb/financial/objects/v5.5/commontypes).
 *
 * This is a complex type.
 */
public class PhoneNumTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.commontypes.PhoneNumType
{
    private static final long serialVersionUID = 1L;
    
    public PhoneNumTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PHONETYPE$0 = 
        new javax.xml.namespace.QName("", "PhoneType");
    private static final javax.xml.namespace.QName PHONE$2 = 
        new javax.xml.namespace.QName("", "Phone");
    
    
    /**
     * Gets the "PhoneType" element
     */
    public java.lang.String getPhoneType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PHONETYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PhoneType" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.PhoneTypesEnumType xgetPhoneType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.PhoneTypesEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.PhoneTypesEnumType)get_store().find_element_user(PHONETYPE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "PhoneType" element
     */
    public boolean isSetPhoneType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PHONETYPE$0) != 0;
        }
    }
    
    /**
     * Sets the "PhoneType" element
     */
    public void setPhoneType(java.lang.String phoneType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PHONETYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PHONETYPE$0);
            }
            target.setStringValue(phoneType);
        }
    }
    
    /**
     * Sets (as xml) the "PhoneType" element
     */
    public void xsetPhoneType(com.cibeg.www.esb.common.v5_5.enums.PhoneTypesEnumType phoneType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.PhoneTypesEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.PhoneTypesEnumType)get_store().find_element_user(PHONETYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.PhoneTypesEnumType)get_store().add_element_user(PHONETYPE$0);
            }
            target.set(phoneType);
        }
    }
    
    /**
     * Unsets the "PhoneType" element
     */
    public void unsetPhoneType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PHONETYPE$0, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PHONE$2, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type xgetPhone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type)get_store().find_element_user(PHONE$2, 0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PHONE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PHONE$2);
            }
            target.setStringValue(phone);
        }
    }
    
    /**
     * Sets (as xml) the "Phone" element
     */
    public void xsetPhone(com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type phone)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type)get_store().find_element_user(PHONE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type)get_store().add_element_user(PHONE$2);
            }
            target.set(phone);
        }
    }
}
