/*
 * XML Type:  MultNameType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML MultNameType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class MultNameTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType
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
    
    
    /**
     * Gets the "NameLang" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.InitialAddrLangEnumType.Enum getNameLang()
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
            return (com.cibeg.www.esb.common.v6_0.enums.InitialAddrLangEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "NameLang" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.AddrLangEnumType xgetNameLang()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.AddrLangEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.AddrLangEnumType)get_store().find_element_user(NAMELANG$0, 0);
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
    public void setNameLang(com.cibeg.www.esb.common.v6_0.enums.InitialAddrLangEnumType.Enum nameLang)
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
    public void xsetNameLang(com.cibeg.www.esb.common.v6_0.enums.AddrLangEnumType nameLang)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.AddrLangEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.AddrLangEnumType)get_store().find_element_user(NAMELANG$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.AddrLangEnumType)get_store().add_element_user(NAMELANG$0);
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
     * Gets array of all "Name1" elements
     */
    public java.lang.String[] getName1Array()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(NAME1$2, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "Name1" element
     */
    public java.lang.String getName1Array(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAME1$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "Name1" elements
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[] xgetName1Array()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(NAME1$2, targetList);
            com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[] result = new com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "Name1" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type xgetName1Array(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type)get_store().find_element_user(NAME1$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Name1" element
     */
    public int sizeOfName1Array()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NAME1$2);
        }
    }
    
    /**
     * Sets array of all "Name1" element
     */
    public void setName1Array(java.lang.String[] name1Array)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(name1Array, NAME1$2);
        }
    }
    
    /**
     * Sets ith "Name1" element
     */
    public void setName1Array(int i, java.lang.String name1)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAME1$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(name1);
        }
    }
    
    /**
     * Sets (as xml) array of all "Name1" element
     */
    public void xsetName1Array(com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[]name1Array)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(name1Array, NAME1$2);
        }
    }
    
    /**
     * Sets (as xml) ith "Name1" element
     */
    public void xsetName1Array(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type name1)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type)get_store().find_element_user(NAME1$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(name1);
        }
    }
    
    /**
     * Inserts the value as the ith "Name1" element
     */
    public void insertName1(int i, java.lang.String name1)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(NAME1$2, i);
            target.setStringValue(name1);
        }
    }
    
    /**
     * Appends the value as the last "Name1" element
     */
    public void addName1(java.lang.String name1)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAME1$2);
            target.setStringValue(name1);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Name1" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type insertNewName1(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type)get_store().insert_element_user(NAME1$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Name1" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type addNewName1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type)get_store().add_element_user(NAME1$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "Name1" element
     */
    public void removeName1(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NAME1$2, i);
        }
    }
    
    /**
     * Gets array of all "Name2" elements
     */
    public java.lang.String[] getName2Array()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(NAME2$4, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "Name2" element
     */
    public java.lang.String getName2Array(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAME2$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "Name2" elements
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[] xgetName2Array()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(NAME2$4, targetList);
            com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[] result = new com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "Name2" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type xgetName2Array(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type)get_store().find_element_user(NAME2$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Name2" element
     */
    public int sizeOfName2Array()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NAME2$4);
        }
    }
    
    /**
     * Sets array of all "Name2" element
     */
    public void setName2Array(java.lang.String[] name2Array)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(name2Array, NAME2$4);
        }
    }
    
    /**
     * Sets ith "Name2" element
     */
    public void setName2Array(int i, java.lang.String name2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAME2$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(name2);
        }
    }
    
    /**
     * Sets (as xml) array of all "Name2" element
     */
    public void xsetName2Array(com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[]name2Array)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(name2Array, NAME2$4);
        }
    }
    
    /**
     * Sets (as xml) ith "Name2" element
     */
    public void xsetName2Array(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type name2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type)get_store().find_element_user(NAME2$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(name2);
        }
    }
    
    /**
     * Inserts the value as the ith "Name2" element
     */
    public void insertName2(int i, java.lang.String name2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(NAME2$4, i);
            target.setStringValue(name2);
        }
    }
    
    /**
     * Appends the value as the last "Name2" element
     */
    public void addName2(java.lang.String name2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAME2$4);
            target.setStringValue(name2);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Name2" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type insertNewName2(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type)get_store().insert_element_user(NAME2$4, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Name2" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type addNewName2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type)get_store().add_element_user(NAME2$4);
            return target;
        }
    }
    
    /**
     * Removes the ith "Name2" element
     */
    public void removeName2(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NAME2$4, i);
        }
    }
}
