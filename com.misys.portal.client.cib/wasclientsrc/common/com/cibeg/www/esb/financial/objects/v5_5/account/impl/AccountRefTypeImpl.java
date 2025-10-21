/*
 * XML Type:  AccountRefType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/Account
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.account.AccountRefType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.account.impl;
/**
 * An XML AccountRefType(@http://www.cibeg.com/esb/financial/objects/v5.5/Account).
 *
 * This is a complex type.
 */
public class AccountRefTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.account.AccountRefType
{
    private static final long serialVersionUID = 1L;
    
    public AccountRefTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTNUM$0 = 
        new javax.xml.namespace.QName("", "AcctNum");
    private static final javax.xml.namespace.QName ACCTTITLE$2 = 
        new javax.xml.namespace.QName("", "AcctTitle");
    private static final javax.xml.namespace.QName CUR$4 = 
        new javax.xml.namespace.QName("", "Cur");
    private static final javax.xml.namespace.QName DESC$6 = 
        new javax.xml.namespace.QName("", "Desc");
    
    
    /**
     * Gets the "AcctNum" element
     */
    public java.lang.String getAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctNum" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C40Type xgetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C40Type)get_store().find_element_user(ACCTNUM$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AcctNum" element
     */
    public void setAcctNum(java.lang.String acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTNUM$0);
            }
            target.setStringValue(acctNum);
        }
    }
    
    /**
     * Sets (as xml) the "AcctNum" element
     */
    public void xsetAcctNum(com.cibeg.www.esb.common.v5_5.simpletypes.C40Type acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C40Type)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C40Type)get_store().add_element_user(ACCTNUM$0);
            }
            target.set(acctNum);
        }
    }
    
    /**
     * Gets array of all "AcctTitle" elements
     */
    public java.lang.String[] getAcctTitleArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ACCTTITLE$2, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "AcctTitle" element
     */
    public java.lang.String getAcctTitleArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTITLE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "AcctTitle" elements
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C255Type[] xgetAcctTitleArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ACCTTITLE$2, targetList);
            com.cibeg.www.esb.common.v5_5.simpletypes.C255Type[] result = new com.cibeg.www.esb.common.v5_5.simpletypes.C255Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "AcctTitle" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C255Type xgetAcctTitleArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C255Type)get_store().find_element_user(ACCTTITLE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "AcctTitle" element
     */
    public int sizeOfAcctTitleArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTTITLE$2);
        }
    }
    
    /**
     * Sets array of all "AcctTitle" element
     */
    public void setAcctTitleArray(java.lang.String[] acctTitleArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(acctTitleArray, ACCTTITLE$2);
        }
    }
    
    /**
     * Sets ith "AcctTitle" element
     */
    public void setAcctTitleArray(int i, java.lang.String acctTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTITLE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(acctTitle);
        }
    }
    
    /**
     * Sets (as xml) array of all "AcctTitle" element
     */
    public void xsetAcctTitleArray(com.cibeg.www.esb.common.v5_5.simpletypes.C255Type[]acctTitleArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(acctTitleArray, ACCTTITLE$2);
        }
    }
    
    /**
     * Sets (as xml) ith "AcctTitle" element
     */
    public void xsetAcctTitleArray(int i, com.cibeg.www.esb.common.v5_5.simpletypes.C255Type acctTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C255Type)get_store().find_element_user(ACCTTITLE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(acctTitle);
        }
    }
    
    /**
     * Inserts the value as the ith "AcctTitle" element
     */
    public void insertAcctTitle(int i, java.lang.String acctTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(ACCTTITLE$2, i);
            target.setStringValue(acctTitle);
        }
    }
    
    /**
     * Appends the value as the last "AcctTitle" element
     */
    public void addAcctTitle(java.lang.String acctTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTTITLE$2);
            target.setStringValue(acctTitle);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AcctTitle" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C255Type insertNewAcctTitle(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C255Type)get_store().insert_element_user(ACCTTITLE$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AcctTitle" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C255Type addNewAcctTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C255Type)get_store().add_element_user(ACCTTITLE$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "AcctTitle" element
     */
    public void removeAcctTitle(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTTITLE$2, i);
        }
    }
    
    /**
     * Gets the "Cur" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType getCur()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType)get_store().find_element_user(CUR$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Cur" element
     */
    public void setCur(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType cur)
    {
        generatedSetterHelperImpl(cur, CUR$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Cur" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType addNewCur()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType)get_store().add_element_user(CUR$4);
            return target;
        }
    }
    
    /**
     * Gets the "Desc" element
     */
    public java.lang.String getDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Desc" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC500Type xgetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC500Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC500Type)get_store().find_element_user(DESC$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "Desc" element
     */
    public boolean isSetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DESC$6) != 0;
        }
    }
    
    /**
     * Sets the "Desc" element
     */
    public void setDesc(java.lang.String desc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DESC$6);
            }
            target.setStringValue(desc);
        }
    }
    
    /**
     * Sets (as xml) the "Desc" element
     */
    public void xsetDesc(com.cibeg.www.esb.common.v5_5.simpletypes.NC500Type desc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC500Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC500Type)get_store().find_element_user(DESC$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC500Type)get_store().add_element_user(DESC$6);
            }
            target.set(desc);
        }
    }
    
    /**
     * Unsets the "Desc" element
     */
    public void unsetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DESC$6, 0);
        }
    }
}
