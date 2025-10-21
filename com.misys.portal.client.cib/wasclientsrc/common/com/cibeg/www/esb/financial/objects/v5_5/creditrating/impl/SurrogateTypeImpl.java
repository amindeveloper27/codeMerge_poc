/*
 * XML Type:  SurrogateType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.creditrating.impl;
/**
 * An XML SurrogateType(@http://www.cibeg.com/esb/financial/objects/v5.5/creditrating).
 *
 * This is a complex type.
 */
public class SurrogateTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.creditrating.SurrogateType
{
    private static final long serialVersionUID = 1L;
    
    public SurrogateTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName GENDER$0 = 
        new javax.xml.namespace.QName("", "Gender");
    private static final javax.xml.namespace.QName BIRTHDT$2 = 
        new javax.xml.namespace.QName("", "BirthDt");
    private static final javax.xml.namespace.QName SURGENDERIDENT$4 = 
        new javax.xml.namespace.QName("", "SurGenderIdent");
    private static final javax.xml.namespace.QName SURGENDERVALUE$6 = 
        new javax.xml.namespace.QName("", "SurGenderValue");
    private static final javax.xml.namespace.QName SURBIRTHDTIDENT$8 = 
        new javax.xml.namespace.QName("", "SurBirthDtIdent");
    private static final javax.xml.namespace.QName SURBIRTHDTVALUE$10 = 
        new javax.xml.namespace.QName("", "SurBirthDtValue");
    
    
    /**
     * Gets the "Gender" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.GenderEnumType.Enum getGender()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GENDER$0, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v5_5.enums.GenderEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "Gender" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.GenderEnumType xgetGender()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.GenderEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.GenderEnumType)get_store().find_element_user(GENDER$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Gender" element
     */
    public void setGender(com.cibeg.www.esb.common.v5_5.enums.GenderEnumType.Enum gender)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GENDER$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GENDER$0);
            }
            target.setEnumValue(gender);
        }
    }
    
    /**
     * Sets (as xml) the "Gender" element
     */
    public void xsetGender(com.cibeg.www.esb.common.v5_5.enums.GenderEnumType gender)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.GenderEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.GenderEnumType)get_store().find_element_user(GENDER$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.GenderEnumType)get_store().add_element_user(GENDER$0);
            }
            target.set(gender);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(BIRTHDT$2, 0);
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
    public void xsetBirthDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType birthDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(BIRTHDT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(BIRTHDT$2);
            }
            target.set(birthDt);
        }
    }
    
    /**
     * Gets the "SurGenderIdent" element
     */
    public java.lang.String getSurGenderIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SURGENDERIDENT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SurGenderIdent" element
     */
    public org.apache.xmlbeans.XmlString xgetSurGenderIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SURGENDERIDENT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "SurGenderIdent" element
     */
    public boolean isSetSurGenderIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SURGENDERIDENT$4) != 0;
        }
    }
    
    /**
     * Sets the "SurGenderIdent" element
     */
    public void setSurGenderIdent(java.lang.String surGenderIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SURGENDERIDENT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SURGENDERIDENT$4);
            }
            target.setStringValue(surGenderIdent);
        }
    }
    
    /**
     * Sets (as xml) the "SurGenderIdent" element
     */
    public void xsetSurGenderIdent(org.apache.xmlbeans.XmlString surGenderIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SURGENDERIDENT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SURGENDERIDENT$4);
            }
            target.set(surGenderIdent);
        }
    }
    
    /**
     * Unsets the "SurGenderIdent" element
     */
    public void unsetSurGenderIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SURGENDERIDENT$4, 0);
        }
    }
    
    /**
     * Gets the "SurGenderValue" element
     */
    public java.lang.String getSurGenderValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SURGENDERVALUE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SurGenderValue" element
     */
    public org.apache.xmlbeans.XmlString xgetSurGenderValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SURGENDERVALUE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "SurGenderValue" element
     */
    public boolean isSetSurGenderValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SURGENDERVALUE$6) != 0;
        }
    }
    
    /**
     * Sets the "SurGenderValue" element
     */
    public void setSurGenderValue(java.lang.String surGenderValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SURGENDERVALUE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SURGENDERVALUE$6);
            }
            target.setStringValue(surGenderValue);
        }
    }
    
    /**
     * Sets (as xml) the "SurGenderValue" element
     */
    public void xsetSurGenderValue(org.apache.xmlbeans.XmlString surGenderValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SURGENDERVALUE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SURGENDERVALUE$6);
            }
            target.set(surGenderValue);
        }
    }
    
    /**
     * Unsets the "SurGenderValue" element
     */
    public void unsetSurGenderValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SURGENDERVALUE$6, 0);
        }
    }
    
    /**
     * Gets the "SurBirthDtIdent" element
     */
    public java.lang.String getSurBirthDtIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SURBIRTHDTIDENT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SurBirthDtIdent" element
     */
    public org.apache.xmlbeans.XmlString xgetSurBirthDtIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SURBIRTHDTIDENT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "SurBirthDtIdent" element
     */
    public boolean isSetSurBirthDtIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SURBIRTHDTIDENT$8) != 0;
        }
    }
    
    /**
     * Sets the "SurBirthDtIdent" element
     */
    public void setSurBirthDtIdent(java.lang.String surBirthDtIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SURBIRTHDTIDENT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SURBIRTHDTIDENT$8);
            }
            target.setStringValue(surBirthDtIdent);
        }
    }
    
    /**
     * Sets (as xml) the "SurBirthDtIdent" element
     */
    public void xsetSurBirthDtIdent(org.apache.xmlbeans.XmlString surBirthDtIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SURBIRTHDTIDENT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SURBIRTHDTIDENT$8);
            }
            target.set(surBirthDtIdent);
        }
    }
    
    /**
     * Unsets the "SurBirthDtIdent" element
     */
    public void unsetSurBirthDtIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SURBIRTHDTIDENT$8, 0);
        }
    }
    
    /**
     * Gets the "SurBirthDtValue" element
     */
    public java.lang.String getSurBirthDtValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SURBIRTHDTVALUE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SurBirthDtValue" element
     */
    public org.apache.xmlbeans.XmlString xgetSurBirthDtValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SURBIRTHDTVALUE$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "SurBirthDtValue" element
     */
    public boolean isSetSurBirthDtValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SURBIRTHDTVALUE$10) != 0;
        }
    }
    
    /**
     * Sets the "SurBirthDtValue" element
     */
    public void setSurBirthDtValue(java.lang.String surBirthDtValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SURBIRTHDTVALUE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SURBIRTHDTVALUE$10);
            }
            target.setStringValue(surBirthDtValue);
        }
    }
    
    /**
     * Sets (as xml) the "SurBirthDtValue" element
     */
    public void xsetSurBirthDtValue(org.apache.xmlbeans.XmlString surBirthDtValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SURBIRTHDTVALUE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SURBIRTHDTVALUE$10);
            }
            target.set(surBirthDtValue);
        }
    }
    
    /**
     * Unsets the "SurBirthDtValue" element
     */
    public void unsetSurBirthDtValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SURBIRTHDTVALUE$10, 0);
        }
    }
}
