/*
 * XML Type:  BusinessDaysType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/corprateloans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.corprateloans.impl;
/**
 * An XML BusinessDaysType(@http://www.cibeg.com/esb/financial/objects/v5.5/corprateloans).
 *
 * This is a complex type.
 */
public class BusinessDaysTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType
{
    private static final long serialVersionUID = 1L;
    
    public BusinessDaysTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName COUNTRYCODE$0 = 
        new javax.xml.namespace.QName("", "CountryCode");
    
    
    /**
     * Gets array of all "CountryCode" elements
     */
    public java.lang.String[] getCountryCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(COUNTRYCODE$0, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "CountryCode" element
     */
    public java.lang.String getCountryCodeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRYCODE$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "CountryCode" elements
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type[] xgetCountryCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(COUNTRYCODE$0, targetList);
            com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type[] result = new com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "CountryCode" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type xgetCountryCodeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type)get_store().find_element_user(COUNTRYCODE$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CountryCode" element
     */
    public int sizeOfCountryCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COUNTRYCODE$0);
        }
    }
    
    /**
     * Sets array of all "CountryCode" element
     */
    public void setCountryCodeArray(java.lang.String[] countryCodeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(countryCodeArray, COUNTRYCODE$0);
        }
    }
    
    /**
     * Sets ith "CountryCode" element
     */
    public void setCountryCodeArray(int i, java.lang.String countryCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRYCODE$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(countryCode);
        }
    }
    
    /**
     * Sets (as xml) array of all "CountryCode" element
     */
    public void xsetCountryCodeArray(com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type[]countryCodeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(countryCodeArray, COUNTRYCODE$0);
        }
    }
    
    /**
     * Sets (as xml) ith "CountryCode" element
     */
    public void xsetCountryCodeArray(int i, com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type countryCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type)get_store().find_element_user(COUNTRYCODE$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(countryCode);
        }
    }
    
    /**
     * Inserts the value as the ith "CountryCode" element
     */
    public void insertCountryCode(int i, java.lang.String countryCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(COUNTRYCODE$0, i);
            target.setStringValue(countryCode);
        }
    }
    
    /**
     * Appends the value as the last "CountryCode" element
     */
    public void addCountryCode(java.lang.String countryCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COUNTRYCODE$0);
            target.setStringValue(countryCode);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CountryCode" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type insertNewCountryCode(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type)get_store().insert_element_user(COUNTRYCODE$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CountryCode" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type addNewCountryCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type)get_store().add_element_user(COUNTRYCODE$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "CountryCode" element
     */
    public void removeCountryCode(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COUNTRYCODE$0, i);
        }
    }
}
