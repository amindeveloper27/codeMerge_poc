/*
 * XML Type:  PostAddrType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.commontypes.PostAddrType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.commontypes.impl;
/**
 * An XML PostAddrType(@http://www.cibeg.com/esb/financial/objects/v5.0/commontypes).
 *
 * This is a complex type.
 */
public class PostAddrTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.commontypes.PostAddrType
{
    private static final long serialVersionUID = 1L;
    
    public PostAddrTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ADDRESSIDENT$0 = 
        new javax.xml.namespace.QName("", "AddressIdent");
    private static final javax.xml.namespace.QName ADDR1$2 = 
        new javax.xml.namespace.QName("", "Addr1");
    private static final javax.xml.namespace.QName ADDR2$4 = 
        new javax.xml.namespace.QName("", "Addr2");
    private static final javax.xml.namespace.QName ADDR3$6 = 
        new javax.xml.namespace.QName("", "Addr3");
    private static final javax.xml.namespace.QName ADDR4$8 = 
        new javax.xml.namespace.QName("", "Addr4");
    private static final javax.xml.namespace.QName CITY$10 = 
        new javax.xml.namespace.QName("", "City");
    private static final javax.xml.namespace.QName STATEPROV$12 = 
        new javax.xml.namespace.QName("", "StateProv");
    private static final javax.xml.namespace.QName POSTALCODE$14 = 
        new javax.xml.namespace.QName("", "PostalCode");
    private static final javax.xml.namespace.QName COUNTRYCODE$16 = 
        new javax.xml.namespace.QName("", "CountryCode");
    private static final javax.xml.namespace.QName ADDRTYPE$18 = 
        new javax.xml.namespace.QName("", "AddrType");
    private static final javax.xml.namespace.QName TIMEFRAME$20 = 
        new javax.xml.namespace.QName("", "TimeFrame");
    private static final javax.xml.namespace.QName UPDT$22 = 
        new javax.xml.namespace.QName("", "UpDt");
    private static final javax.xml.namespace.QName CENSUSTRACT$24 = 
        new javax.xml.namespace.QName("", "CensusTract");
    private static final javax.xml.namespace.QName CENSUSBLOCK$26 = 
        new javax.xml.namespace.QName("", "CensusBlock");
    
    
    /**
     * Gets the "AddressIdent" element
     */
    public java.lang.String getAddressIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESSIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AddressIdent" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetAddressIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(ADDRESSIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "AddressIdent" element
     */
    public boolean isSetAddressIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDRESSIDENT$0) != 0;
        }
    }
    
    /**
     * Sets the "AddressIdent" element
     */
    public void setAddressIdent(java.lang.String addressIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESSIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDRESSIDENT$0);
            }
            target.setStringValue(addressIdent);
        }
    }
    
    /**
     * Sets (as xml) the "AddressIdent" element
     */
    public void xsetAddressIdent(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type addressIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(ADDRESSIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().add_element_user(ADDRESSIDENT$0);
            }
            target.set(addressIdent);
        }
    }
    
    /**
     * Unsets the "AddressIdent" element
     */
    public void unsetAddressIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDRESSIDENT$0, 0);
        }
    }
    
    /**
     * Gets the "Addr1" element
     */
    public java.lang.String getAddr1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR1$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Addr1" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C64Type xgetAddr1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C64Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C64Type)get_store().find_element_user(ADDR1$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Addr1" element
     */
    public boolean isSetAddr1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDR1$2) != 0;
        }
    }
    
    /**
     * Sets the "Addr1" element
     */
    public void setAddr1(java.lang.String addr1)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR1$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDR1$2);
            }
            target.setStringValue(addr1);
        }
    }
    
    /**
     * Sets (as xml) the "Addr1" element
     */
    public void xsetAddr1(com.cibeg.www.esb.common.v5_0.simpletypes.C64Type addr1)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C64Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C64Type)get_store().find_element_user(ADDR1$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C64Type)get_store().add_element_user(ADDR1$2);
            }
            target.set(addr1);
        }
    }
    
    /**
     * Unsets the "Addr1" element
     */
    public void unsetAddr1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDR1$2, 0);
        }
    }
    
    /**
     * Gets the "Addr2" element
     */
    public java.lang.String getAddr2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR2$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Addr2" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C64Type xgetAddr2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C64Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C64Type)get_store().find_element_user(ADDR2$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "Addr2" element
     */
    public boolean isSetAddr2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDR2$4) != 0;
        }
    }
    
    /**
     * Sets the "Addr2" element
     */
    public void setAddr2(java.lang.String addr2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR2$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDR2$4);
            }
            target.setStringValue(addr2);
        }
    }
    
    /**
     * Sets (as xml) the "Addr2" element
     */
    public void xsetAddr2(com.cibeg.www.esb.common.v5_0.simpletypes.C64Type addr2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C64Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C64Type)get_store().find_element_user(ADDR2$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C64Type)get_store().add_element_user(ADDR2$4);
            }
            target.set(addr2);
        }
    }
    
    /**
     * Unsets the "Addr2" element
     */
    public void unsetAddr2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDR2$4, 0);
        }
    }
    
    /**
     * Gets the "Addr3" element
     */
    public java.lang.String getAddr3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR3$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Addr3" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C64Type xgetAddr3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C64Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C64Type)get_store().find_element_user(ADDR3$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "Addr3" element
     */
    public boolean isSetAddr3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDR3$6) != 0;
        }
    }
    
    /**
     * Sets the "Addr3" element
     */
    public void setAddr3(java.lang.String addr3)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR3$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDR3$6);
            }
            target.setStringValue(addr3);
        }
    }
    
    /**
     * Sets (as xml) the "Addr3" element
     */
    public void xsetAddr3(com.cibeg.www.esb.common.v5_0.simpletypes.C64Type addr3)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C64Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C64Type)get_store().find_element_user(ADDR3$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C64Type)get_store().add_element_user(ADDR3$6);
            }
            target.set(addr3);
        }
    }
    
    /**
     * Unsets the "Addr3" element
     */
    public void unsetAddr3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDR3$6, 0);
        }
    }
    
    /**
     * Gets the "Addr4" element
     */
    public java.lang.String getAddr4()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR4$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Addr4" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C64Type xgetAddr4()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C64Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C64Type)get_store().find_element_user(ADDR4$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "Addr4" element
     */
    public boolean isSetAddr4()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDR4$8) != 0;
        }
    }
    
    /**
     * Sets the "Addr4" element
     */
    public void setAddr4(java.lang.String addr4)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR4$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDR4$8);
            }
            target.setStringValue(addr4);
        }
    }
    
    /**
     * Sets (as xml) the "Addr4" element
     */
    public void xsetAddr4(com.cibeg.www.esb.common.v5_0.simpletypes.C64Type addr4)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C64Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C64Type)get_store().find_element_user(ADDR4$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C64Type)get_store().add_element_user(ADDR4$8);
            }
            target.set(addr4);
        }
    }
    
    /**
     * Unsets the "Addr4" element
     */
    public void unsetAddr4()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDR4$8, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.C32Type xgetCity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C32Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C32Type)get_store().find_element_user(CITY$10, 0);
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
    public void xsetCity(com.cibeg.www.esb.common.v5_0.simpletypes.C32Type city)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C32Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C32Type)get_store().find_element_user(CITY$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C32Type)get_store().add_element_user(CITY$10);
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
     * Gets the "StateProv" element
     */
    public java.lang.String getStateProv()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATEPROV$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StateProv" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C32Type xgetStateProv()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C32Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C32Type)get_store().find_element_user(STATEPROV$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "StateProv" element
     */
    public boolean isSetStateProv()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATEPROV$12) != 0;
        }
    }
    
    /**
     * Sets the "StateProv" element
     */
    public void setStateProv(java.lang.String stateProv)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATEPROV$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STATEPROV$12);
            }
            target.setStringValue(stateProv);
        }
    }
    
    /**
     * Sets (as xml) the "StateProv" element
     */
    public void xsetStateProv(com.cibeg.www.esb.common.v5_0.simpletypes.C32Type stateProv)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C32Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C32Type)get_store().find_element_user(STATEPROV$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C32Type)get_store().add_element_user(STATEPROV$12);
            }
            target.set(stateProv);
        }
    }
    
    /**
     * Unsets the "StateProv" element
     */
    public void unsetStateProv()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATEPROV$12, 0);
        }
    }
    
    /**
     * Gets the "PostalCode" element
     */
    public java.lang.String getPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTALCODE$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PostalCode" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C11Type xgetPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C11Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C11Type)get_store().find_element_user(POSTALCODE$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "PostalCode" element
     */
    public boolean isSetPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POSTALCODE$14) != 0;
        }
    }
    
    /**
     * Sets the "PostalCode" element
     */
    public void setPostalCode(java.lang.String postalCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTALCODE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POSTALCODE$14);
            }
            target.setStringValue(postalCode);
        }
    }
    
    /**
     * Sets (as xml) the "PostalCode" element
     */
    public void xsetPostalCode(com.cibeg.www.esb.common.v5_0.simpletypes.C11Type postalCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C11Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C11Type)get_store().find_element_user(POSTALCODE$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C11Type)get_store().add_element_user(POSTALCODE$14);
            }
            target.set(postalCode);
        }
    }
    
    /**
     * Unsets the "PostalCode" element
     */
    public void unsetPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POSTALCODE$14, 0);
        }
    }
    
    /**
     * Gets the "CountryCode" element
     */
    public java.lang.String getCountryCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRYCODE$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CountryCode" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.CountryCodeType xgetCountryCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.CountryCodeType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.CountryCodeType)get_store().find_element_user(COUNTRYCODE$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "CountryCode" element
     */
    public boolean isSetCountryCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COUNTRYCODE$16) != 0;
        }
    }
    
    /**
     * Sets the "CountryCode" element
     */
    public void setCountryCode(java.lang.String countryCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRYCODE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COUNTRYCODE$16);
            }
            target.setStringValue(countryCode);
        }
    }
    
    /**
     * Sets (as xml) the "CountryCode" element
     */
    public void xsetCountryCode(com.cibeg.www.esb.common.v5_0.simpletypes.CountryCodeType countryCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.CountryCodeType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.CountryCodeType)get_store().find_element_user(COUNTRYCODE$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.CountryCodeType)get_store().add_element_user(COUNTRYCODE$16);
            }
            target.set(countryCode);
        }
    }
    
    /**
     * Unsets the "CountryCode" element
     */
    public void unsetCountryCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COUNTRYCODE$16, 0);
        }
    }
    
    /**
     * Gets the "AddrType" element
     */
    public java.lang.String getAddrType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRTYPE$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AddrType" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.AddrTypesEnumType xgetAddrType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AddrTypesEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AddrTypesEnumType)get_store().find_element_user(ADDRTYPE$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "AddrType" element
     */
    public boolean isSetAddrType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDRTYPE$18) != 0;
        }
    }
    
    /**
     * Sets the "AddrType" element
     */
    public void setAddrType(java.lang.String addrType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRTYPE$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDRTYPE$18);
            }
            target.setStringValue(addrType);
        }
    }
    
    /**
     * Sets (as xml) the "AddrType" element
     */
    public void xsetAddrType(com.cibeg.www.esb.common.v5_0.enums.AddrTypesEnumType addrType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AddrTypesEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AddrTypesEnumType)get_store().find_element_user(ADDRTYPE$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.AddrTypesEnumType)get_store().add_element_user(ADDRTYPE$18);
            }
            target.set(addrType);
        }
    }
    
    /**
     * Unsets the "AddrType" element
     */
    public void unsetAddrType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDRTYPE$18, 0);
        }
    }
    
    /**
     * Gets the "TimeFrame" element
     */
    public java.util.Calendar getTimeFrame()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TIMEFRAME$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "TimeFrame" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType xgetTimeFrame()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType)get_store().find_element_user(TIMEFRAME$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "TimeFrame" element
     */
    public boolean isSetTimeFrame()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TIMEFRAME$20) != 0;
        }
    }
    
    /**
     * Sets the "TimeFrame" element
     */
    public void setTimeFrame(java.util.Calendar timeFrame)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TIMEFRAME$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TIMEFRAME$20);
            }
            target.setCalendarValue(timeFrame);
        }
    }
    
    /**
     * Sets (as xml) the "TimeFrame" element
     */
    public void xsetTimeFrame(com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType timeFrame)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType)get_store().find_element_user(TIMEFRAME$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType)get_store().add_element_user(TIMEFRAME$20);
            }
            target.set(timeFrame);
        }
    }
    
    /**
     * Unsets the "TimeFrame" element
     */
    public void unsetTimeFrame()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TIMEFRAME$20, 0);
        }
    }
    
    /**
     * Gets the "UpDt" element
     */
    public java.util.Calendar getUpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UPDT$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "UpDt" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType xgetUpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType)get_store().find_element_user(UPDT$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "UpDt" element
     */
    public boolean isSetUpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(UPDT$22) != 0;
        }
    }
    
    /**
     * Sets the "UpDt" element
     */
    public void setUpDt(java.util.Calendar upDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UPDT$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(UPDT$22);
            }
            target.setCalendarValue(upDt);
        }
    }
    
    /**
     * Sets (as xml) the "UpDt" element
     */
    public void xsetUpDt(com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType upDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType)get_store().find_element_user(UPDT$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType)get_store().add_element_user(UPDT$22);
            }
            target.set(upDt);
        }
    }
    
    /**
     * Unsets the "UpDt" element
     */
    public void unsetUpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(UPDT$22, 0);
        }
    }
    
    /**
     * Gets the "CensusTract" element
     */
    public java.lang.String getCensusTract()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CENSUSTRACT$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CensusTract" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C20Type xgetCensusTract()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C20Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C20Type)get_store().find_element_user(CENSUSTRACT$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "CensusTract" element
     */
    public boolean isSetCensusTract()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CENSUSTRACT$24) != 0;
        }
    }
    
    /**
     * Sets the "CensusTract" element
     */
    public void setCensusTract(java.lang.String censusTract)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CENSUSTRACT$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CENSUSTRACT$24);
            }
            target.setStringValue(censusTract);
        }
    }
    
    /**
     * Sets (as xml) the "CensusTract" element
     */
    public void xsetCensusTract(com.cibeg.www.esb.common.v5_0.simpletypes.C20Type censusTract)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C20Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C20Type)get_store().find_element_user(CENSUSTRACT$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C20Type)get_store().add_element_user(CENSUSTRACT$24);
            }
            target.set(censusTract);
        }
    }
    
    /**
     * Unsets the "CensusTract" element
     */
    public void unsetCensusTract()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CENSUSTRACT$24, 0);
        }
    }
    
    /**
     * Gets the "CensusBlock" element
     */
    public java.lang.String getCensusBlock()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CENSUSBLOCK$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CensusBlock" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C20Type xgetCensusBlock()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C20Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C20Type)get_store().find_element_user(CENSUSBLOCK$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "CensusBlock" element
     */
    public boolean isSetCensusBlock()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CENSUSBLOCK$26) != 0;
        }
    }
    
    /**
     * Sets the "CensusBlock" element
     */
    public void setCensusBlock(java.lang.String censusBlock)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CENSUSBLOCK$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CENSUSBLOCK$26);
            }
            target.setStringValue(censusBlock);
        }
    }
    
    /**
     * Sets (as xml) the "CensusBlock" element
     */
    public void xsetCensusBlock(com.cibeg.www.esb.common.v5_0.simpletypes.C20Type censusBlock)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C20Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C20Type)get_store().find_element_user(CENSUSBLOCK$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C20Type)get_store().add_element_user(CENSUSBLOCK$26);
            }
            target.set(censusBlock);
        }
    }
    
    /**
     * Unsets the "CensusBlock" element
     */
    public void unsetCensusBlock()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CENSUSBLOCK$26, 0);
        }
    }
}
