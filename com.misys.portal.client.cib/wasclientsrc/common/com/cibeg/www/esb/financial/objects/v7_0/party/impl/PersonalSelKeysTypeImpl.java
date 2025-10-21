/*
 * XML Type:  PersonalSelKeysType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.PersonalSelKeysType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party.impl;
/**
 * An XML PersonalSelKeysType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public class PersonalSelKeysTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.PersonalSelKeysType
{
    private static final long serialVersionUID = 1L;
    
    public PersonalSelKeysTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FIRSTNAMEEN$0 = 
        new javax.xml.namespace.QName("", "FirstNameEn");
    private static final javax.xml.namespace.QName BIRTHDT$2 = 
        new javax.xml.namespace.QName("", "BirthDt");
    
    
    /**
     * Gets the "FirstNameEn" element
     */
    public java.lang.String getFirstNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIRSTNAMEEN$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FirstNameEn" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.C35Type xgetFirstNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C35Type)get_store().find_element_user(FIRSTNAMEEN$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "FirstNameEn" element
     */
    public void setFirstNameEn(java.lang.String firstNameEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIRSTNAMEEN$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FIRSTNAMEEN$0);
            }
            target.setStringValue(firstNameEn);
        }
    }
    
    /**
     * Sets (as xml) the "FirstNameEn" element
     */
    public void xsetFirstNameEn(com.cibeg.www.esb.common.v7_0.simpletypes.C35Type firstNameEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C35Type)get_store().find_element_user(FIRSTNAMEEN$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.C35Type)get_store().add_element_user(FIRSTNAMEEN$0);
            }
            target.set(firstNameEn);
        }
    }
    
    /**
     * Gets the "BirthDt" element
     */
    public java.util.Calendar getBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHDT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "BirthDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(BIRTHDT$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "BirthDt" element
     */
    public void setBirthDt(java.util.Calendar birthDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHDT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BIRTHDT$2);
            }
            target.setCalendarValue(birthDt);
        }
    }
    
    /**
     * Sets (as xml) the "BirthDt" element
     */
    public void xsetBirthDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType birthDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(BIRTHDT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(BIRTHDT$2);
            }
            target.set(birthDt);
        }
    }
}
