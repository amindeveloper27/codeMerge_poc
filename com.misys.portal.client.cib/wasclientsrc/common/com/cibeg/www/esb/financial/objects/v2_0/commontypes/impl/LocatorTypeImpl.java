/*
 * XML Type:  LocatorType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.commontypes.LocatorType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.commontypes.impl;
/**
 * An XML LocatorType(@http://www.cibeg.com/esb/financial/objects/v2.0/commontypes).
 *
 * This is a complex type.
 */
public class LocatorTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.commontypes.LocatorType
{
    
    public LocatorTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EMAIL$0 = 
        new javax.xml.namespace.QName("", "Email");
    private static final javax.xml.namespace.QName PHONENUM$2 = 
        new javax.xml.namespace.QName("", "PhoneNum");
    private static final javax.xml.namespace.QName POSTADDR$4 = 
        new javax.xml.namespace.QName("", "postAddr");
    
    
    /**
     * Gets the "Email" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.EmailType getEmail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.EmailType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.EmailType)get_store().find_element_user(EMAIL$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Email" element
     */
    public boolean isSetEmail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMAIL$0) != 0;
        }
    }
    
    /**
     * Sets the "Email" element
     */
    public void setEmail(com.cibeg.www.esb.financial.objects.v2_0.commontypes.EmailType email)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.EmailType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.EmailType)get_store().find_element_user(EMAIL$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.EmailType)get_store().add_element_user(EMAIL$0);
            }
            target.set(email);
        }
    }
    
    /**
     * Appends and returns a new empty "Email" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.EmailType addNewEmail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.EmailType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.EmailType)get_store().add_element_user(EMAIL$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Email" element
     */
    public void unsetEmail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMAIL$0, 0);
        }
    }
    
    /**
     * Gets the "PhoneNum" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.PhoneNumType getPhoneNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.PhoneNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PhoneNumType)get_store().find_element_user(PHONENUM$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PhoneNum" element
     */
    public boolean isSetPhoneNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PHONENUM$2) != 0;
        }
    }
    
    /**
     * Sets the "PhoneNum" element
     */
    public void setPhoneNum(com.cibeg.www.esb.financial.objects.v2_0.commontypes.PhoneNumType phoneNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.PhoneNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PhoneNumType)get_store().find_element_user(PHONENUM$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PhoneNumType)get_store().add_element_user(PHONENUM$2);
            }
            target.set(phoneNum);
        }
    }
    
    /**
     * Appends and returns a new empty "PhoneNum" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.PhoneNumType addNewPhoneNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.PhoneNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PhoneNumType)get_store().add_element_user(PHONENUM$2);
            return target;
        }
    }
    
    /**
     * Unsets the "PhoneNum" element
     */
    public void unsetPhoneNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PHONENUM$2, 0);
        }
    }
    
    /**
     * Gets the "postAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType getPostAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType)get_store().find_element_user(POSTADDR$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "postAddr" element
     */
    public boolean isSetPostAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POSTADDR$4) != 0;
        }
    }
    
    /**
     * Sets the "postAddr" element
     */
    public void setPostAddr(com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType postAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType)get_store().find_element_user(POSTADDR$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType)get_store().add_element_user(POSTADDR$4);
            }
            target.set(postAddr);
        }
    }
    
    /**
     * Appends and returns a new empty "postAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType addNewPostAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType)get_store().add_element_user(POSTADDR$4);
            return target;
        }
    }
    
    /**
     * Unsets the "postAddr" element
     */
    public void unsetPostAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POSTADDR$4, 0);
        }
    }
}
