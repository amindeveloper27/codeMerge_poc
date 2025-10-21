/*
 * XML Type:  OverrideExceptionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.commontypes.OverrideExceptionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.commontypes.impl;
/**
 * An XML OverrideExceptionType(@http://www.cibeg.com/esb/financial/objects/v5.0/commontypes).
 *
 * This is a complex type.
 */
public class OverrideExceptionTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.commontypes.OverrideExceptionType
{
    private static final long serialVersionUID = 1L;
    
    public OverrideExceptionTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName OVRDEXCEPTIONCODE$0 = 
        new javax.xml.namespace.QName("", "OvrdExceptionCode");
    private static final javax.xml.namespace.QName OVRDEXCEPTIONTYPE$2 = 
        new javax.xml.namespace.QName("", "OvrdExceptionType");
    private static final javax.xml.namespace.QName OVRDEXCEPTIONSECURITYLEVEL$4 = 
        new javax.xml.namespace.QName("", "OvrdExceptionSecurityLevel");
    private static final javax.xml.namespace.QName OVRDEXCEPTIONSTATIND$6 = 
        new javax.xml.namespace.QName("", "OvrdExceptionStatInd");
    private static final javax.xml.namespace.QName OVRDEXCEPTIONDESC$8 = 
        new javax.xml.namespace.QName("", "OvrdExceptionDesc");
    
    
    /**
     * Gets the "OvrdExceptionCode" element
     */
    public java.lang.String getOvrdExceptionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVRDEXCEPTIONCODE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OvrdExceptionCode" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type xgetOvrdExceptionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type)get_store().find_element_user(OVRDEXCEPTIONCODE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "OvrdExceptionCode" element
     */
    public boolean isSetOvrdExceptionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVRDEXCEPTIONCODE$0) != 0;
        }
    }
    
    /**
     * Sets the "OvrdExceptionCode" element
     */
    public void setOvrdExceptionCode(java.lang.String ovrdExceptionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVRDEXCEPTIONCODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OVRDEXCEPTIONCODE$0);
            }
            target.setStringValue(ovrdExceptionCode);
        }
    }
    
    /**
     * Sets (as xml) the "OvrdExceptionCode" element
     */
    public void xsetOvrdExceptionCode(com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type ovrdExceptionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type)get_store().find_element_user(OVRDEXCEPTIONCODE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type)get_store().add_element_user(OVRDEXCEPTIONCODE$0);
            }
            target.set(ovrdExceptionCode);
        }
    }
    
    /**
     * Unsets the "OvrdExceptionCode" element
     */
    public void unsetOvrdExceptionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVRDEXCEPTIONCODE$0, 0);
        }
    }
    
    /**
     * Gets the "OvrdExceptionType" element
     */
    public java.lang.String getOvrdExceptionType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVRDEXCEPTIONTYPE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OvrdExceptionType" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.OvrdExceptionTypeEnum xgetOvrdExceptionType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.OvrdExceptionTypeEnum target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.OvrdExceptionTypeEnum)get_store().find_element_user(OVRDEXCEPTIONTYPE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "OvrdExceptionType" element
     */
    public boolean isSetOvrdExceptionType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVRDEXCEPTIONTYPE$2) != 0;
        }
    }
    
    /**
     * Sets the "OvrdExceptionType" element
     */
    public void setOvrdExceptionType(java.lang.String ovrdExceptionType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVRDEXCEPTIONTYPE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OVRDEXCEPTIONTYPE$2);
            }
            target.setStringValue(ovrdExceptionType);
        }
    }
    
    /**
     * Sets (as xml) the "OvrdExceptionType" element
     */
    public void xsetOvrdExceptionType(com.cibeg.www.esb.common.v5_0.enums.OvrdExceptionTypeEnum ovrdExceptionType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.OvrdExceptionTypeEnum target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.OvrdExceptionTypeEnum)get_store().find_element_user(OVRDEXCEPTIONTYPE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.OvrdExceptionTypeEnum)get_store().add_element_user(OVRDEXCEPTIONTYPE$2);
            }
            target.set(ovrdExceptionType);
        }
    }
    
    /**
     * Unsets the "OvrdExceptionType" element
     */
    public void unsetOvrdExceptionType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVRDEXCEPTIONTYPE$2, 0);
        }
    }
    
    /**
     * Gets the "OvrdExceptionSecurityLevel" element
     */
    public java.lang.String getOvrdExceptionSecurityLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVRDEXCEPTIONSECURITYLEVEL$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OvrdExceptionSecurityLevel" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type xgetOvrdExceptionSecurityLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type)get_store().find_element_user(OVRDEXCEPTIONSECURITYLEVEL$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "OvrdExceptionSecurityLevel" element
     */
    public boolean isSetOvrdExceptionSecurityLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVRDEXCEPTIONSECURITYLEVEL$4) != 0;
        }
    }
    
    /**
     * Sets the "OvrdExceptionSecurityLevel" element
     */
    public void setOvrdExceptionSecurityLevel(java.lang.String ovrdExceptionSecurityLevel)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVRDEXCEPTIONSECURITYLEVEL$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OVRDEXCEPTIONSECURITYLEVEL$4);
            }
            target.setStringValue(ovrdExceptionSecurityLevel);
        }
    }
    
    /**
     * Sets (as xml) the "OvrdExceptionSecurityLevel" element
     */
    public void xsetOvrdExceptionSecurityLevel(com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type ovrdExceptionSecurityLevel)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type)get_store().find_element_user(OVRDEXCEPTIONSECURITYLEVEL$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type)get_store().add_element_user(OVRDEXCEPTIONSECURITYLEVEL$4);
            }
            target.set(ovrdExceptionSecurityLevel);
        }
    }
    
    /**
     * Unsets the "OvrdExceptionSecurityLevel" element
     */
    public void unsetOvrdExceptionSecurityLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVRDEXCEPTIONSECURITYLEVEL$4, 0);
        }
    }
    
    /**
     * Gets the "OvrdExceptionStatInd" element
     */
    public boolean getOvrdExceptionStatInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVRDEXCEPTIONSTATIND$6, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "OvrdExceptionStatInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetOvrdExceptionStatInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(OVRDEXCEPTIONSTATIND$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "OvrdExceptionStatInd" element
     */
    public boolean isSetOvrdExceptionStatInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVRDEXCEPTIONSTATIND$6) != 0;
        }
    }
    
    /**
     * Sets the "OvrdExceptionStatInd" element
     */
    public void setOvrdExceptionStatInd(boolean ovrdExceptionStatInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVRDEXCEPTIONSTATIND$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OVRDEXCEPTIONSTATIND$6);
            }
            target.setBooleanValue(ovrdExceptionStatInd);
        }
    }
    
    /**
     * Sets (as xml) the "OvrdExceptionStatInd" element
     */
    public void xsetOvrdExceptionStatInd(org.apache.xmlbeans.XmlBoolean ovrdExceptionStatInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(OVRDEXCEPTIONSTATIND$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(OVRDEXCEPTIONSTATIND$6);
            }
            target.set(ovrdExceptionStatInd);
        }
    }
    
    /**
     * Unsets the "OvrdExceptionStatInd" element
     */
    public void unsetOvrdExceptionStatInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVRDEXCEPTIONSTATIND$6, 0);
        }
    }
    
    /**
     * Gets the "OvrdExceptionDesc" element
     */
    public java.lang.String getOvrdExceptionDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVRDEXCEPTIONDESC$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OvrdExceptionDesc" element
     */
    public org.apache.xmlbeans.XmlString xgetOvrdExceptionDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OVRDEXCEPTIONDESC$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "OvrdExceptionDesc" element
     */
    public boolean isSetOvrdExceptionDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVRDEXCEPTIONDESC$8) != 0;
        }
    }
    
    /**
     * Sets the "OvrdExceptionDesc" element
     */
    public void setOvrdExceptionDesc(java.lang.String ovrdExceptionDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVRDEXCEPTIONDESC$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OVRDEXCEPTIONDESC$8);
            }
            target.setStringValue(ovrdExceptionDesc);
        }
    }
    
    /**
     * Sets (as xml) the "OvrdExceptionDesc" element
     */
    public void xsetOvrdExceptionDesc(org.apache.xmlbeans.XmlString ovrdExceptionDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OVRDEXCEPTIONDESC$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OVRDEXCEPTIONDESC$8);
            }
            target.set(ovrdExceptionDesc);
        }
    }
    
    /**
     * Unsets the "OvrdExceptionDesc" element
     */
    public void unsetOvrdExceptionDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVRDEXCEPTIONDESC$8, 0);
        }
    }
}
