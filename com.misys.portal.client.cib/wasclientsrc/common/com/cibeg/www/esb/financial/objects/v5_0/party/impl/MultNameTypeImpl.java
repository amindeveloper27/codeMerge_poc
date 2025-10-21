/*
 * XML Type:  MultNameType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.party.impl;
/**
 * An XML MultNameType(@http://www.cibeg.com/esb/financial/objects/v5.0/party).
 *
 * This is a complex type.
 */
public class MultNameTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType
{
    private static final long serialVersionUID = 1L;
    
    public MultNameTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NAMELANG$0 = 
        new javax.xml.namespace.QName("", "NameLang");
    private static final javax.xml.namespace.QName NAME1$2 = 
        new javax.xml.namespace.QName("", "Name1");
    private static final javax.xml.namespace.QName NAME2$4 = 
        new javax.xml.namespace.QName("", "Name2");
    private static final javax.xml.namespace.QName NAME3$6 = 
        new javax.xml.namespace.QName("", "Name3");
    private static final javax.xml.namespace.QName NAME4$8 = 
        new javax.xml.namespace.QName("", "Name4");
    
    
    /**
     * Gets the "NameLang" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.InitialAddrLangEnumType.Enum getNameLang()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAMELANG$0, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v5_0.enums.InitialAddrLangEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "NameLang" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.AddrLangEnumType xgetNameLang()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AddrLangEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AddrLangEnumType)get_store().find_element_user(NAMELANG$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "NameLang" element
     */
    public boolean isSetNameLang()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NAMELANG$0) != 0;
        }
    }
    
    /**
     * Sets the "NameLang" element
     */
    public void setNameLang(com.cibeg.www.esb.common.v5_0.enums.InitialAddrLangEnumType.Enum nameLang)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAMELANG$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAMELANG$0);
            }
            target.setEnumValue(nameLang);
        }
    }
    
    /**
     * Sets (as xml) the "NameLang" element
     */
    public void xsetNameLang(com.cibeg.www.esb.common.v5_0.enums.AddrLangEnumType nameLang)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AddrLangEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AddrLangEnumType)get_store().find_element_user(NAMELANG$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.AddrLangEnumType)get_store().add_element_user(NAMELANG$0);
            }
            target.set(nameLang);
        }
    }
    
    /**
     * Unsets the "NameLang" element
     */
    public void unsetNameLang()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NAMELANG$0, 0);
        }
    }
    
    /**
     * Gets the "Name1" element
     */
    public java.lang.String getName1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAME1$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Name1" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetName1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(NAME1$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Name1" element
     */
    public boolean isSetName1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NAME1$2) != 0;
        }
    }
    
    /**
     * Sets the "Name1" element
     */
    public void setName1(java.lang.String name1)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAME1$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAME1$2);
            }
            target.setStringValue(name1);
        }
    }
    
    /**
     * Sets (as xml) the "Name1" element
     */
    public void xsetName1(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type name1)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(NAME1$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().add_element_user(NAME1$2);
            }
            target.set(name1);
        }
    }
    
    /**
     * Unsets the "Name1" element
     */
    public void unsetName1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NAME1$2, 0);
        }
    }
    
    /**
     * Gets the "Name2" element
     */
    public java.lang.String getName2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAME2$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Name2" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetName2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(NAME2$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "Name2" element
     */
    public boolean isSetName2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NAME2$4) != 0;
        }
    }
    
    /**
     * Sets the "Name2" element
     */
    public void setName2(java.lang.String name2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAME2$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAME2$4);
            }
            target.setStringValue(name2);
        }
    }
    
    /**
     * Sets (as xml) the "Name2" element
     */
    public void xsetName2(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type name2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(NAME2$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().add_element_user(NAME2$4);
            }
            target.set(name2);
        }
    }
    
    /**
     * Unsets the "Name2" element
     */
    public void unsetName2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NAME2$4, 0);
        }
    }
    
    /**
     * Gets the "Name3" element
     */
    public java.lang.String getName3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAME3$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Name3" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetName3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(NAME3$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "Name3" element
     */
    public boolean isSetName3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NAME3$6) != 0;
        }
    }
    
    /**
     * Sets the "Name3" element
     */
    public void setName3(java.lang.String name3)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAME3$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAME3$6);
            }
            target.setStringValue(name3);
        }
    }
    
    /**
     * Sets (as xml) the "Name3" element
     */
    public void xsetName3(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type name3)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(NAME3$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().add_element_user(NAME3$6);
            }
            target.set(name3);
        }
    }
    
    /**
     * Unsets the "Name3" element
     */
    public void unsetName3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NAME3$6, 0);
        }
    }
    
    /**
     * Gets the "Name4" element
     */
    public java.lang.String getName4()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAME4$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Name4" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetName4()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(NAME4$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "Name4" element
     */
    public boolean isSetName4()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NAME4$8) != 0;
        }
    }
    
    /**
     * Sets the "Name4" element
     */
    public void setName4(java.lang.String name4)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAME4$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAME4$8);
            }
            target.setStringValue(name4);
        }
    }
    
    /**
     * Sets (as xml) the "Name4" element
     */
    public void xsetName4(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type name4)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(NAME4$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().add_element_user(NAME4$8);
            }
            target.set(name4);
        }
    }
    
    /**
     * Unsets the "Name4" element
     */
    public void unsetName4()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NAME4$8, 0);
        }
    }
}
