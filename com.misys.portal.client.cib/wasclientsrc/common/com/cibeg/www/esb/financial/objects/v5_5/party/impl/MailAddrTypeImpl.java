/*
 * XML Type:  MailAddrType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.party.impl;
/**
 * An XML MailAddrType(@http://www.cibeg.com/esb/financial/objects/v5.5/party).
 *
 * This is a complex type.
 */
public class MailAddrTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType
{
    private static final long serialVersionUID = 1L;
    
    public MailAddrTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ADDRESS$0 = 
        new javax.xml.namespace.QName("", "Address");
    private static final javax.xml.namespace.QName DISTRICT$2 = 
        new javax.xml.namespace.QName("", "District");
    private static final javax.xml.namespace.QName COUNTRY$4 = 
        new javax.xml.namespace.QName("", "Country");
    private static final javax.xml.namespace.QName ZIP$6 = 
        new javax.xml.namespace.QName("", "ZIP");
    private static final javax.xml.namespace.QName CITY$8 = 
        new javax.xml.namespace.QName("", "City");
    private static final javax.xml.namespace.QName EMAIL$10 = 
        new javax.xml.namespace.QName("", "Email");
    private static final javax.xml.namespace.QName PHONE$12 = 
        new javax.xml.namespace.QName("", "Phone");
    private static final javax.xml.namespace.QName FAX$14 = 
        new javax.xml.namespace.QName("", "Fax");
    private static final javax.xml.namespace.QName MEMO$16 = 
        new javax.xml.namespace.QName("", "Memo");
    
    
    /**
     * Gets array of all "Address" elements
     */
    public java.lang.String[] getAddressArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ADDRESS$0, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "Address" element
     */
    public java.lang.String getAddressArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESS$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "Address" elements
     */
    public org.apache.xmlbeans.XmlString[] xgetAddressArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ADDRESS$0, targetList);
            org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "Address" element
     */
    public org.apache.xmlbeans.XmlString xgetAddressArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ADDRESS$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Address" element
     */
    public int sizeOfAddressArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDRESS$0);
        }
    }
    
    /**
     * Sets array of all "Address" element
     */
    public void setAddressArray(java.lang.String[] addressArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(addressArray, ADDRESS$0);
        }
    }
    
    /**
     * Sets ith "Address" element
     */
    public void setAddressArray(int i, java.lang.String address)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESS$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(address);
        }
    }
    
    /**
     * Sets (as xml) array of all "Address" element
     */
    public void xsetAddressArray(org.apache.xmlbeans.XmlString[]addressArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(addressArray, ADDRESS$0);
        }
    }
    
    /**
     * Sets (as xml) ith "Address" element
     */
    public void xsetAddressArray(int i, org.apache.xmlbeans.XmlString address)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ADDRESS$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(address);
        }
    }
    
    /**
     * Inserts the value as the ith "Address" element
     */
    public void insertAddress(int i, java.lang.String address)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(ADDRESS$0, i);
            target.setStringValue(address);
        }
    }
    
    /**
     * Appends the value as the last "Address" element
     */
    public void addAddress(java.lang.String address)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDRESS$0);
            target.setStringValue(address);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Address" element
     */
    public org.apache.xmlbeans.XmlString insertNewAddress(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(ADDRESS$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Address" element
     */
    public org.apache.xmlbeans.XmlString addNewAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ADDRESS$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "Address" element
     */
    public void removeAddress(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDRESS$0, i);
        }
    }
    
    /**
     * Gets the "District" element
     */
    public java.lang.String getDistrict()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DISTRICT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "District" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type xgetDistrict()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type)get_store().find_element_user(DISTRICT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "District" element
     */
    public boolean isSetDistrict()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DISTRICT$2) != 0;
        }
    }
    
    /**
     * Sets the "District" element
     */
    public void setDistrict(java.lang.String district)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DISTRICT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DISTRICT$2);
            }
            target.setStringValue(district);
        }
    }
    
    /**
     * Sets (as xml) the "District" element
     */
    public void xsetDistrict(com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type district)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type)get_store().find_element_user(DISTRICT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type)get_store().add_element_user(DISTRICT$2);
            }
            target.set(district);
        }
    }
    
    /**
     * Unsets the "District" element
     */
    public void unsetDistrict()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DISTRICT$2, 0);
        }
    }
    
    /**
     * Gets the "Country" element
     */
    public java.lang.String getCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRY$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Country" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type xgetCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type)get_store().find_element_user(COUNTRY$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "Country" element
     */
    public boolean isSetCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COUNTRY$4) != 0;
        }
    }
    
    /**
     * Sets the "Country" element
     */
    public void setCountry(java.lang.String country)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRY$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COUNTRY$4);
            }
            target.setStringValue(country);
        }
    }
    
    /**
     * Sets (as xml) the "Country" element
     */
    public void xsetCountry(com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type country)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type)get_store().find_element_user(COUNTRY$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type)get_store().add_element_user(COUNTRY$4);
            }
            target.set(country);
        }
    }
    
    /**
     * Unsets the "Country" element
     */
    public void unsetCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COUNTRY$4, 0);
        }
    }
    
    /**
     * Gets the "ZIP" element
     */
    public java.lang.String getZIP()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ZIP$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ZIP" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC30Type xgetZIP()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC30Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC30Type)get_store().find_element_user(ZIP$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ZIP" element
     */
    public boolean isSetZIP()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ZIP$6) != 0;
        }
    }
    
    /**
     * Sets the "ZIP" element
     */
    public void setZIP(java.lang.String zip)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ZIP$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ZIP$6);
            }
            target.setStringValue(zip);
        }
    }
    
    /**
     * Sets (as xml) the "ZIP" element
     */
    public void xsetZIP(com.cibeg.www.esb.common.v5_5.simpletypes.NC30Type zip)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC30Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC30Type)get_store().find_element_user(ZIP$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC30Type)get_store().add_element_user(ZIP$6);
            }
            target.set(zip);
        }
    }
    
    /**
     * Unsets the "ZIP" element
     */
    public void unsetZIP()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ZIP$6, 0);
        }
    }
    
    /**
     * Gets the "City" element
     */
    public java.lang.String getCity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CITY$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "City" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC60Type xgetCity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC60Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC60Type)get_store().find_element_user(CITY$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "City" element
     */
    public boolean isSetCity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CITY$8) != 0;
        }
    }
    
    /**
     * Sets the "City" element
     */
    public void setCity(java.lang.String city)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CITY$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CITY$8);
            }
            target.setStringValue(city);
        }
    }
    
    /**
     * Sets (as xml) the "City" element
     */
    public void xsetCity(com.cibeg.www.esb.common.v5_5.simpletypes.NC60Type city)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC60Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC60Type)get_store().find_element_user(CITY$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC60Type)get_store().add_element_user(CITY$8);
            }
            target.set(city);
        }
    }
    
    /**
     * Unsets the "City" element
     */
    public void unsetCity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CITY$8, 0);
        }
    }
    
    /**
     * Gets array of all "Email" elements
     */
    public java.lang.String[] getEmailArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(EMAIL$10, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "Email" element
     */
    public java.lang.String getEmailArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAIL$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "Email" elements
     */
    public org.apache.xmlbeans.XmlString[] xgetEmailArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(EMAIL$10, targetList);
            org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "Email" element
     */
    public org.apache.xmlbeans.XmlString xgetEmailArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(EMAIL$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Email" element
     */
    public int sizeOfEmailArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMAIL$10);
        }
    }
    
    /**
     * Sets array of all "Email" element
     */
    public void setEmailArray(java.lang.String[] emailArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(emailArray, EMAIL$10);
        }
    }
    
    /**
     * Sets ith "Email" element
     */
    public void setEmailArray(int i, java.lang.String email)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAIL$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(email);
        }
    }
    
    /**
     * Sets (as xml) array of all "Email" element
     */
    public void xsetEmailArray(org.apache.xmlbeans.XmlString[]emailArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(emailArray, EMAIL$10);
        }
    }
    
    /**
     * Sets (as xml) ith "Email" element
     */
    public void xsetEmailArray(int i, org.apache.xmlbeans.XmlString email)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(EMAIL$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(email);
        }
    }
    
    /**
     * Inserts the value as the ith "Email" element
     */
    public void insertEmail(int i, java.lang.String email)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(EMAIL$10, i);
            target.setStringValue(email);
        }
    }
    
    /**
     * Appends the value as the last "Email" element
     */
    public void addEmail(java.lang.String email)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMAIL$10);
            target.setStringValue(email);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Email" element
     */
    public org.apache.xmlbeans.XmlString insertNewEmail(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(EMAIL$10, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Email" element
     */
    public org.apache.xmlbeans.XmlString addNewEmail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(EMAIL$10);
            return target;
        }
    }
    
    /**
     * Removes the ith "Email" element
     */
    public void removeEmail(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMAIL$10, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PHONE$12, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetPhone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(PHONE$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "Phone" element
     */
    public boolean isSetPhone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PHONE$12) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PHONE$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PHONE$12);
            }
            target.setStringValue(phone);
        }
    }
    
    /**
     * Sets (as xml) the "Phone" element
     */
    public void xsetPhone(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type phone)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(PHONE$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(PHONE$12);
            }
            target.set(phone);
        }
    }
    
    /**
     * Unsets the "Phone" element
     */
    public void unsetPhone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PHONE$12, 0);
        }
    }
    
    /**
     * Gets the "Fax" element
     */
    public java.lang.String getFax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FAX$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Fax" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetFax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().find_element_user(FAX$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "Fax" element
     */
    public boolean isSetFax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FAX$14) != 0;
        }
    }
    
    /**
     * Sets the "Fax" element
     */
    public void setFax(java.lang.String fax)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FAX$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FAX$14);
            }
            target.setStringValue(fax);
        }
    }
    
    /**
     * Sets (as xml) the "Fax" element
     */
    public void xsetFax(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type fax)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().find_element_user(FAX$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().add_element_user(FAX$14);
            }
            target.set(fax);
        }
    }
    
    /**
     * Unsets the "Fax" element
     */
    public void unsetFax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FAX$14, 0);
        }
    }
    
    /**
     * Gets array of all "Memo" elements
     */
    public java.lang.String[] getMemoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(MEMO$16, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "Memo" element
     */
    public java.lang.String getMemoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "Memo" elements
     */
    public org.apache.xmlbeans.XmlString[] xgetMemoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(MEMO$16, targetList);
            org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "Memo" element
     */
    public org.apache.xmlbeans.XmlString xgetMemoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MEMO$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Memo" element
     */
    public int sizeOfMemoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MEMO$16);
        }
    }
    
    /**
     * Sets array of all "Memo" element
     */
    public void setMemoArray(java.lang.String[] memoArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(memoArray, MEMO$16);
        }
    }
    
    /**
     * Sets ith "Memo" element
     */
    public void setMemoArray(int i, java.lang.String memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(memo);
        }
    }
    
    /**
     * Sets (as xml) array of all "Memo" element
     */
    public void xsetMemoArray(org.apache.xmlbeans.XmlString[]memoArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(memoArray, MEMO$16);
        }
    }
    
    /**
     * Sets (as xml) ith "Memo" element
     */
    public void xsetMemoArray(int i, org.apache.xmlbeans.XmlString memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MEMO$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(memo);
        }
    }
    
    /**
     * Inserts the value as the ith "Memo" element
     */
    public void insertMemo(int i, java.lang.String memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(MEMO$16, i);
            target.setStringValue(memo);
        }
    }
    
    /**
     * Appends the value as the last "Memo" element
     */
    public void addMemo(java.lang.String memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMO$16);
            target.setStringValue(memo);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Memo" element
     */
    public org.apache.xmlbeans.XmlString insertNewMemo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(MEMO$16, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Memo" element
     */
    public org.apache.xmlbeans.XmlString addNewMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MEMO$16);
            return target;
        }
    }
    
    /**
     * Removes the ith "Memo" element
     */
    public void removeMemo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MEMO$16, i);
        }
    }
}
