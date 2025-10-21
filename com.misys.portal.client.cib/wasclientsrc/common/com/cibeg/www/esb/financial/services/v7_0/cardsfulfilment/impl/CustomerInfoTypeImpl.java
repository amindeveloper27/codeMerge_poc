/*
 * XML Type:  CustomerInfoType
 * Namespace: http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.impl;
/**
 * An XML CustomerInfoType(@http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment).
 *
 * This is a complex type.
 */
public class CustomerInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType
{
    private static final long serialVersionUID = 1L;
    
    public CustomerInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TITLE$0 = 
        new javax.xml.namespace.QName("", "Title");
    private static final javax.xml.namespace.QName CUSTOMERNAME$2 = 
        new javax.xml.namespace.QName("", "CustomerName");
    private static final javax.xml.namespace.QName LASTNAME$4 = 
        new javax.xml.namespace.QName("", "LastName");
    private static final javax.xml.namespace.QName NATIONALITY$6 = 
        new javax.xml.namespace.QName("", "Nationality");
    private static final javax.xml.namespace.QName FIRSTADDRESS$8 = 
        new javax.xml.namespace.QName("", "FirstAddress");
    private static final javax.xml.namespace.QName CITY$10 = 
        new javax.xml.namespace.QName("", "City");
    private static final javax.xml.namespace.QName SECONDADDRESS$12 = 
        new javax.xml.namespace.QName("", "SecondAddress");
    private static final javax.xml.namespace.QName DATEOFBIRTH$14 = 
        new javax.xml.namespace.QName("", "DateOfBirth");
    private static final javax.xml.namespace.QName PLACEOFBIRTH$16 = 
        new javax.xml.namespace.QName("", "PlaceOfBirth");
    private static final javax.xml.namespace.QName GENDER$18 = 
        new javax.xml.namespace.QName("", "Gender");
    private static final javax.xml.namespace.QName MOBILENUMBER$20 = 
        new javax.xml.namespace.QName("", "MobileNumber");
    private static final javax.xml.namespace.QName PHONENUMBER$22 = 
        new javax.xml.namespace.QName("", "PhoneNumber");
    private static final javax.xml.namespace.QName OCCUPATION$24 = 
        new javax.xml.namespace.QName("", "Occupation");
    private static final javax.xml.namespace.QName EMAIL$26 = 
        new javax.xml.namespace.QName("", "Email");
    private static final javax.xml.namespace.QName CURRENTJOB$28 = 
        new javax.xml.namespace.QName("", "CurrentJob");
    
    
    /**
     * Gets the "Title" element
     */
    public java.lang.String getTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TITLE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Title" element
     */
    public org.apache.xmlbeans.XmlString xgetTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TITLE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Title" element
     */
    public boolean isSetTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TITLE$0) != 0;
        }
    }
    
    /**
     * Sets the "Title" element
     */
    public void setTitle(java.lang.String title)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TITLE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TITLE$0);
            }
            target.setStringValue(title);
        }
    }
    
    /**
     * Sets (as xml) the "Title" element
     */
    public void xsetTitle(org.apache.xmlbeans.XmlString title)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TITLE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TITLE$0);
            }
            target.set(title);
        }
    }
    
    /**
     * Unsets the "Title" element
     */
    public void unsetTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TITLE$0, 0);
        }
    }
    
    /**
     * Gets the "CustomerName" element
     */
    public java.lang.String getCustomerName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CUSTOMERNAME$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CustomerName" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetCustomerName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(CUSTOMERNAME$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "CustomerName" element
     */
    public boolean isSetCustomerName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CUSTOMERNAME$2) != 0;
        }
    }
    
    /**
     * Sets the "CustomerName" element
     */
    public void setCustomerName(java.lang.String customerName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CUSTOMERNAME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CUSTOMERNAME$2);
            }
            target.setStringValue(customerName);
        }
    }
    
    /**
     * Sets (as xml) the "CustomerName" element
     */
    public void xsetCustomerName(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type customerName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(CUSTOMERNAME$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(CUSTOMERNAME$2);
            }
            target.set(customerName);
        }
    }
    
    /**
     * Unsets the "CustomerName" element
     */
    public void unsetCustomerName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CUSTOMERNAME$2, 0);
        }
    }
    
    /**
     * Gets the "LastName" element
     */
    public java.lang.String getLastName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTNAME$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LastName" element
     */
    public org.apache.xmlbeans.XmlString xgetLastName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LASTNAME$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "LastName" element
     */
    public boolean isSetLastName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LASTNAME$4) != 0;
        }
    }
    
    /**
     * Sets the "LastName" element
     */
    public void setLastName(java.lang.String lastName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTNAME$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LASTNAME$4);
            }
            target.setStringValue(lastName);
        }
    }
    
    /**
     * Sets (as xml) the "LastName" element
     */
    public void xsetLastName(org.apache.xmlbeans.XmlString lastName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LASTNAME$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LASTNAME$4);
            }
            target.set(lastName);
        }
    }
    
    /**
     * Unsets the "LastName" element
     */
    public void unsetLastName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LASTNAME$4, 0);
        }
    }
    
    /**
     * Gets the "Nationality" element
     */
    public java.lang.String getNationality()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NATIONALITY$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Nationality" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetNationality()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(NATIONALITY$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "Nationality" element
     */
    public boolean isSetNationality()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NATIONALITY$6) != 0;
        }
    }
    
    /**
     * Sets the "Nationality" element
     */
    public void setNationality(java.lang.String nationality)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NATIONALITY$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NATIONALITY$6);
            }
            target.setStringValue(nationality);
        }
    }
    
    /**
     * Sets (as xml) the "Nationality" element
     */
    public void xsetNationality(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type nationality)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(NATIONALITY$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(NATIONALITY$6);
            }
            target.set(nationality);
        }
    }
    
    /**
     * Unsets the "Nationality" element
     */
    public void unsetNationality()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NATIONALITY$6, 0);
        }
    }
    
    /**
     * Gets the "FirstAddress" element
     */
    public java.lang.String getFirstAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIRSTADDRESS$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FirstAddress" element
     */
    public org.apache.xmlbeans.XmlString xgetFirstAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FIRSTADDRESS$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "FirstAddress" element
     */
    public boolean isSetFirstAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FIRSTADDRESS$8) != 0;
        }
    }
    
    /**
     * Sets the "FirstAddress" element
     */
    public void setFirstAddress(java.lang.String firstAddress)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIRSTADDRESS$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FIRSTADDRESS$8);
            }
            target.setStringValue(firstAddress);
        }
    }
    
    /**
     * Sets (as xml) the "FirstAddress" element
     */
    public void xsetFirstAddress(org.apache.xmlbeans.XmlString firstAddress)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FIRSTADDRESS$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FIRSTADDRESS$8);
            }
            target.set(firstAddress);
        }
    }
    
    /**
     * Unsets the "FirstAddress" element
     */
    public void unsetFirstAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FIRSTADDRESS$8, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CITY$10, 0);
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetCity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(CITY$10, 0);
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
            return get_store().count_elements(CITY$10) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CITY$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CITY$10);
            }
            target.setStringValue(city);
        }
    }
    
    /**
     * Sets (as xml) the "City" element
     */
    public void xsetCity(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type city)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(CITY$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(CITY$10);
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
            get_store().remove_element(CITY$10, 0);
        }
    }
    
    /**
     * Gets the "SecondAddress" element
     */
    public java.lang.String getSecondAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECONDADDRESS$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SecondAddress" element
     */
    public org.apache.xmlbeans.XmlString xgetSecondAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SECONDADDRESS$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "SecondAddress" element
     */
    public boolean isSetSecondAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SECONDADDRESS$12) != 0;
        }
    }
    
    /**
     * Sets the "SecondAddress" element
     */
    public void setSecondAddress(java.lang.String secondAddress)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECONDADDRESS$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECONDADDRESS$12);
            }
            target.setStringValue(secondAddress);
        }
    }
    
    /**
     * Sets (as xml) the "SecondAddress" element
     */
    public void xsetSecondAddress(org.apache.xmlbeans.XmlString secondAddress)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SECONDADDRESS$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SECONDADDRESS$12);
            }
            target.set(secondAddress);
        }
    }
    
    /**
     * Unsets the "SecondAddress" element
     */
    public void unsetSecondAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SECONDADDRESS$12, 0);
        }
    }
    
    /**
     * Gets the "DateOfBirth" element
     */
    public java.util.Calendar getDateOfBirth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DATEOFBIRTH$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "DateOfBirth" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetDateOfBirth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(DATEOFBIRTH$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "DateOfBirth" element
     */
    public boolean isSetDateOfBirth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DATEOFBIRTH$14) != 0;
        }
    }
    
    /**
     * Sets the "DateOfBirth" element
     */
    public void setDateOfBirth(java.util.Calendar dateOfBirth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DATEOFBIRTH$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DATEOFBIRTH$14);
            }
            target.setCalendarValue(dateOfBirth);
        }
    }
    
    /**
     * Sets (as xml) the "DateOfBirth" element
     */
    public void xsetDateOfBirth(com.cibeg.www.esb.common.v7_0.simpletypes.DateType dateOfBirth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(DATEOFBIRTH$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(DATEOFBIRTH$14);
            }
            target.set(dateOfBirth);
        }
    }
    
    /**
     * Unsets the "DateOfBirth" element
     */
    public void unsetDateOfBirth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DATEOFBIRTH$14, 0);
        }
    }
    
    /**
     * Gets the "PlaceOfBirth" element
     */
    public java.lang.String getPlaceOfBirth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLACEOFBIRTH$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PlaceOfBirth" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetPlaceOfBirth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(PLACEOFBIRTH$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "PlaceOfBirth" element
     */
    public boolean isSetPlaceOfBirth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PLACEOFBIRTH$16) != 0;
        }
    }
    
    /**
     * Sets the "PlaceOfBirth" element
     */
    public void setPlaceOfBirth(java.lang.String placeOfBirth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLACEOFBIRTH$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLACEOFBIRTH$16);
            }
            target.setStringValue(placeOfBirth);
        }
    }
    
    /**
     * Sets (as xml) the "PlaceOfBirth" element
     */
    public void xsetPlaceOfBirth(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type placeOfBirth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(PLACEOFBIRTH$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(PLACEOFBIRTH$16);
            }
            target.set(placeOfBirth);
        }
    }
    
    /**
     * Unsets the "PlaceOfBirth" element
     */
    public void unsetPlaceOfBirth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PLACEOFBIRTH$16, 0);
        }
    }
    
    /**
     * Gets the "Gender" element
     */
    public java.lang.String getGender()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GENDER$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Gender" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetGender()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(GENDER$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "Gender" element
     */
    public boolean isSetGender()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GENDER$18) != 0;
        }
    }
    
    /**
     * Sets the "Gender" element
     */
    public void setGender(java.lang.String gender)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GENDER$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GENDER$18);
            }
            target.setStringValue(gender);
        }
    }
    
    /**
     * Sets (as xml) the "Gender" element
     */
    public void xsetGender(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type gender)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(GENDER$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(GENDER$18);
            }
            target.set(gender);
        }
    }
    
    /**
     * Unsets the "Gender" element
     */
    public void unsetGender()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GENDER$18, 0);
        }
    }
    
    /**
     * Gets the "MobileNumber" element
     */
    public java.lang.String getMobileNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MOBILENUMBER$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MobileNumber" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetMobileNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(MOBILENUMBER$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "MobileNumber" element
     */
    public boolean isSetMobileNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MOBILENUMBER$20) != 0;
        }
    }
    
    /**
     * Sets the "MobileNumber" element
     */
    public void setMobileNumber(java.lang.String mobileNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MOBILENUMBER$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MOBILENUMBER$20);
            }
            target.setStringValue(mobileNumber);
        }
    }
    
    /**
     * Sets (as xml) the "MobileNumber" element
     */
    public void xsetMobileNumber(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type mobileNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(MOBILENUMBER$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().add_element_user(MOBILENUMBER$20);
            }
            target.set(mobileNumber);
        }
    }
    
    /**
     * Unsets the "MobileNumber" element
     */
    public void unsetMobileNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MOBILENUMBER$20, 0);
        }
    }
    
    /**
     * Gets the "PhoneNumber" element
     */
    public java.lang.String getPhoneNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PHONENUMBER$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PhoneNumber" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetPhoneNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(PHONENUMBER$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "PhoneNumber" element
     */
    public boolean isSetPhoneNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PHONENUMBER$22) != 0;
        }
    }
    
    /**
     * Sets the "PhoneNumber" element
     */
    public void setPhoneNumber(java.lang.String phoneNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PHONENUMBER$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PHONENUMBER$22);
            }
            target.setStringValue(phoneNumber);
        }
    }
    
    /**
     * Sets (as xml) the "PhoneNumber" element
     */
    public void xsetPhoneNumber(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type phoneNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(PHONENUMBER$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().add_element_user(PHONENUMBER$22);
            }
            target.set(phoneNumber);
        }
    }
    
    /**
     * Unsets the "PhoneNumber" element
     */
    public void unsetPhoneNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PHONENUMBER$22, 0);
        }
    }
    
    /**
     * Gets the "Occupation" element
     */
    public java.lang.String getOccupation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OCCUPATION$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Occupation" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetOccupation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(OCCUPATION$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "Occupation" element
     */
    public boolean isSetOccupation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OCCUPATION$24) != 0;
        }
    }
    
    /**
     * Sets the "Occupation" element
     */
    public void setOccupation(java.lang.String occupation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OCCUPATION$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OCCUPATION$24);
            }
            target.setStringValue(occupation);
        }
    }
    
    /**
     * Sets (as xml) the "Occupation" element
     */
    public void xsetOccupation(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type occupation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(OCCUPATION$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(OCCUPATION$24);
            }
            target.set(occupation);
        }
    }
    
    /**
     * Unsets the "Occupation" element
     */
    public void unsetOccupation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OCCUPATION$24, 0);
        }
    }
    
    /**
     * Gets the "Email" element
     */
    public java.lang.String getEmail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAIL$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Email" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetEmail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(EMAIL$26, 0);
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
            return get_store().count_elements(EMAIL$26) != 0;
        }
    }
    
    /**
     * Sets the "Email" element
     */
    public void setEmail(java.lang.String email)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAIL$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMAIL$26);
            }
            target.setStringValue(email);
        }
    }
    
    /**
     * Sets (as xml) the "Email" element
     */
    public void xsetEmail(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type email)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(EMAIL$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(EMAIL$26);
            }
            target.set(email);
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
            get_store().remove_element(EMAIL$26, 0);
        }
    }
    
    /**
     * Gets the "CurrentJob" element
     */
    public java.lang.String getCurrentJob()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENTJOB$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CurrentJob" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetCurrentJob()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(CURRENTJOB$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "CurrentJob" element
     */
    public boolean isSetCurrentJob()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURRENTJOB$28) != 0;
        }
    }
    
    /**
     * Sets the "CurrentJob" element
     */
    public void setCurrentJob(java.lang.String currentJob)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENTJOB$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURRENTJOB$28);
            }
            target.setStringValue(currentJob);
        }
    }
    
    /**
     * Sets (as xml) the "CurrentJob" element
     */
    public void xsetCurrentJob(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type currentJob)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(CURRENTJOB$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(CURRENTJOB$28);
            }
            target.set(currentJob);
        }
    }
    
    /**
     * Unsets the "CurrentJob" element
     */
    public void unsetCurrentJob()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURRENTJOB$28, 0);
        }
    }
}
