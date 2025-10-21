/*
 * XML Type:  MultAddrType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.party.MultAddrType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.party.impl;
/**
 * An XML MultAddrType(@http://www.cibeg.com/esb/financial/objects/v5.5/party).
 *
 * This is a complex type.
 */
public class MultAddrTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.party.MultAddrType
{
    private static final long serialVersionUID = 1L;
    
    public MultAddrTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ADDRTYPE$0 = 
        new javax.xml.namespace.QName("", "AddrType");
    private static final javax.xml.namespace.QName ADDRPREF$2 = 
        new javax.xml.namespace.QName("", "AddrPref");
    private static final javax.xml.namespace.QName ADDRLANG$4 = 
        new javax.xml.namespace.QName("", "AddrLang");
    private static final javax.xml.namespace.QName DISTRICT$6 = 
        new javax.xml.namespace.QName("", "District");
    private static final javax.xml.namespace.QName CITY$8 = 
        new javax.xml.namespace.QName("", "City");
    private static final javax.xml.namespace.QName STATE$10 = 
        new javax.xml.namespace.QName("", "State");
    private static final javax.xml.namespace.QName STREET$12 = 
        new javax.xml.namespace.QName("", "Street");
    private static final javax.xml.namespace.QName AREA$14 = 
        new javax.xml.namespace.QName("", "Area");
    private static final javax.xml.namespace.QName APARTMENTNUMBER$16 = 
        new javax.xml.namespace.QName("", "ApartmentNumber");
    private static final javax.xml.namespace.QName NEARESTLANDMARK$18 = 
        new javax.xml.namespace.QName("", "NearestLandmark");
    private static final javax.xml.namespace.QName TIMEATADDR$20 = 
        new javax.xml.namespace.QName("", "TimeAtAddr");
    private static final javax.xml.namespace.QName ADDR1$22 = 
        new javax.xml.namespace.QName("", "Addr1");
    private static final javax.xml.namespace.QName ADDR2$24 = 
        new javax.xml.namespace.QName("", "Addr2");
    private static final javax.xml.namespace.QName ADDR3$26 = 
        new javax.xml.namespace.QName("", "Addr3");
    private static final javax.xml.namespace.QName ADDR4$28 = 
        new javax.xml.namespace.QName("", "Addr4");
    private static final javax.xml.namespace.QName ADDR5$30 = 
        new javax.xml.namespace.QName("", "Addr5");
    private static final javax.xml.namespace.QName COUNTRY$32 = 
        new javax.xml.namespace.QName("", "Country");
    private static final javax.xml.namespace.QName POSTALCODE$34 = 
        new javax.xml.namespace.QName("", "PostalCode");
    private static final javax.xml.namespace.QName DISTRICTCODE$36 = 
        new javax.xml.namespace.QName("", "DistrictCode");
    private static final javax.xml.namespace.QName FULLADDR$38 = 
        new javax.xml.namespace.QName("", "FullAddr");
    private static final javax.xml.namespace.QName RESIDENCEDURATION$40 = 
        new javax.xml.namespace.QName("", "ResidenceDuration");
    
    
    /**
     * Gets the "AddrType" element
     */
    public java.lang.String getAddrType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRTYPE$0, 0);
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
    public com.cibeg.www.esb.common.v5_5.enums.AddrTypesEnumType xgetAddrType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.AddrTypesEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.AddrTypesEnumType)get_store().find_element_user(ADDRTYPE$0, 0);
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
            return get_store().count_elements(ADDRTYPE$0) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDRTYPE$0);
            }
            target.setStringValue(addrType);
        }
    }
    
    /**
     * Sets (as xml) the "AddrType" element
     */
    public void xsetAddrType(com.cibeg.www.esb.common.v5_5.enums.AddrTypesEnumType addrType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.AddrTypesEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.AddrTypesEnumType)get_store().find_element_user(ADDRTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.AddrTypesEnumType)get_store().add_element_user(ADDRTYPE$0);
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
            get_store().remove_element(ADDRTYPE$0, 0);
        }
    }
    
    /**
     * Gets the "AddrPref" element
     */
    public java.lang.String getAddrPref()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRPREF$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AddrPref" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.AddrPrefEnumType xgetAddrPref()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.AddrPrefEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.AddrPrefEnumType)get_store().find_element_user(ADDRPREF$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "AddrPref" element
     */
    public boolean isSetAddrPref()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDRPREF$2) != 0;
        }
    }
    
    /**
     * Sets the "AddrPref" element
     */
    public void setAddrPref(java.lang.String addrPref)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRPREF$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDRPREF$2);
            }
            target.setStringValue(addrPref);
        }
    }
    
    /**
     * Sets (as xml) the "AddrPref" element
     */
    public void xsetAddrPref(com.cibeg.www.esb.common.v5_5.enums.AddrPrefEnumType addrPref)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.AddrPrefEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.AddrPrefEnumType)get_store().find_element_user(ADDRPREF$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.AddrPrefEnumType)get_store().add_element_user(ADDRPREF$2);
            }
            target.set(addrPref);
        }
    }
    
    /**
     * Unsets the "AddrPref" element
     */
    public void unsetAddrPref()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDRPREF$2, 0);
        }
    }
    
    /**
     * Gets the "AddrLang" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.InitialAddrLangEnumType.Enum getAddrLang()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRLANG$4, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v5_5.enums.InitialAddrLangEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "AddrLang" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.AddrLangEnumType xgetAddrLang()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.AddrLangEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.AddrLangEnumType)get_store().find_element_user(ADDRLANG$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AddrLang" element
     */
    public void setAddrLang(com.cibeg.www.esb.common.v5_5.enums.InitialAddrLangEnumType.Enum addrLang)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRLANG$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDRLANG$4);
            }
            target.setEnumValue(addrLang);
        }
    }
    
    /**
     * Sets (as xml) the "AddrLang" element
     */
    public void xsetAddrLang(com.cibeg.www.esb.common.v5_5.enums.AddrLangEnumType addrLang)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.AddrLangEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.AddrLangEnumType)get_store().find_element_user(ADDRLANG$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.AddrLangEnumType)get_store().add_element_user(ADDRLANG$4);
            }
            target.set(addrLang);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DISTRICT$6, 0);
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
    public org.apache.xmlbeans.XmlString xgetDistrict()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DISTRICT$6, 0);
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
            return get_store().count_elements(DISTRICT$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DISTRICT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DISTRICT$6);
            }
            target.setStringValue(district);
        }
    }
    
    /**
     * Sets (as xml) the "District" element
     */
    public void xsetDistrict(org.apache.xmlbeans.XmlString district)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DISTRICT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DISTRICT$6);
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
            get_store().remove_element(DISTRICT$6, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.C35Type xgetCity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C35Type)get_store().find_element_user(CITY$8, 0);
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
    public void xsetCity(com.cibeg.www.esb.common.v5_5.simpletypes.C35Type city)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C35Type)get_store().find_element_user(CITY$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C35Type)get_store().add_element_user(CITY$8);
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
     * Gets the "State" element
     */
    public java.lang.String getState()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "State" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC7Type xgetState()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC7Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC7Type)get_store().find_element_user(STATE$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "State" element
     */
    public boolean isSetState()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATE$10) != 0;
        }
    }
    
    /**
     * Sets the "State" element
     */
    public void setState(java.lang.String state)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STATE$10);
            }
            target.setStringValue(state);
        }
    }
    
    /**
     * Sets (as xml) the "State" element
     */
    public void xsetState(com.cibeg.www.esb.common.v5_5.simpletypes.NC7Type state)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC7Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC7Type)get_store().find_element_user(STATE$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC7Type)get_store().add_element_user(STATE$10);
            }
            target.set(state);
        }
    }
    
    /**
     * Unsets the "State" element
     */
    public void unsetState()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATE$10, 0);
        }
    }
    
    /**
     * Gets the "Street" element
     */
    public java.lang.String getStreet()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STREET$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Street" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetStreet()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(STREET$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "Street" element
     */
    public boolean isSetStreet()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STREET$12) != 0;
        }
    }
    
    /**
     * Sets the "Street" element
     */
    public void setStreet(java.lang.String street)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STREET$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STREET$12);
            }
            target.setStringValue(street);
        }
    }
    
    /**
     * Sets (as xml) the "Street" element
     */
    public void xsetStreet(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type street)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(STREET$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(STREET$12);
            }
            target.set(street);
        }
    }
    
    /**
     * Unsets the "Street" element
     */
    public void unsetStreet()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STREET$12, 0);
        }
    }
    
    /**
     * Gets the "Area" element
     */
    public java.lang.String getArea()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AREA$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Area" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetArea()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(AREA$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "Area" element
     */
    public boolean isSetArea()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AREA$14) != 0;
        }
    }
    
    /**
     * Sets the "Area" element
     */
    public void setArea(java.lang.String area)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AREA$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AREA$14);
            }
            target.setStringValue(area);
        }
    }
    
    /**
     * Sets (as xml) the "Area" element
     */
    public void xsetArea(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type area)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(AREA$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(AREA$14);
            }
            target.set(area);
        }
    }
    
    /**
     * Unsets the "Area" element
     */
    public void unsetArea()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AREA$14, 0);
        }
    }
    
    /**
     * Gets the "ApartmentNumber" element
     */
    public java.lang.String getApartmentNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APARTMENTNUMBER$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ApartmentNumber" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C40Type xgetApartmentNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C40Type)get_store().find_element_user(APARTMENTNUMBER$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "ApartmentNumber" element
     */
    public boolean isSetApartmentNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APARTMENTNUMBER$16) != 0;
        }
    }
    
    /**
     * Sets the "ApartmentNumber" element
     */
    public void setApartmentNumber(java.lang.String apartmentNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APARTMENTNUMBER$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APARTMENTNUMBER$16);
            }
            target.setStringValue(apartmentNumber);
        }
    }
    
    /**
     * Sets (as xml) the "ApartmentNumber" element
     */
    public void xsetApartmentNumber(com.cibeg.www.esb.common.v5_5.simpletypes.C40Type apartmentNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C40Type)get_store().find_element_user(APARTMENTNUMBER$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C40Type)get_store().add_element_user(APARTMENTNUMBER$16);
            }
            target.set(apartmentNumber);
        }
    }
    
    /**
     * Unsets the "ApartmentNumber" element
     */
    public void unsetApartmentNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APARTMENTNUMBER$16, 0);
        }
    }
    
    /**
     * Gets the "NearestLandmark" element
     */
    public java.lang.String getNearestLandmark()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEARESTLANDMARK$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "NearestLandmark" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C35Type xgetNearestLandmark()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C35Type)get_store().find_element_user(NEARESTLANDMARK$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "NearestLandmark" element
     */
    public boolean isSetNearestLandmark()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NEARESTLANDMARK$18) != 0;
        }
    }
    
    /**
     * Sets the "NearestLandmark" element
     */
    public void setNearestLandmark(java.lang.String nearestLandmark)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEARESTLANDMARK$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEARESTLANDMARK$18);
            }
            target.setStringValue(nearestLandmark);
        }
    }
    
    /**
     * Sets (as xml) the "NearestLandmark" element
     */
    public void xsetNearestLandmark(com.cibeg.www.esb.common.v5_5.simpletypes.C35Type nearestLandmark)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C35Type)get_store().find_element_user(NEARESTLANDMARK$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C35Type)get_store().add_element_user(NEARESTLANDMARK$18);
            }
            target.set(nearestLandmark);
        }
    }
    
    /**
     * Unsets the "NearestLandmark" element
     */
    public void unsetNearestLandmark()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NEARESTLANDMARK$18, 0);
        }
    }
    
    /**
     * Gets the "TimeAtAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.TimeFrameType getTimeAtAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.TimeFrameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.TimeFrameType)get_store().find_element_user(TIMEATADDR$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TimeAtAddr" element
     */
    public boolean isSetTimeAtAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TIMEATADDR$20) != 0;
        }
    }
    
    /**
     * Sets the "TimeAtAddr" element
     */
    public void setTimeAtAddr(com.cibeg.www.esb.financial.objects.v5_5.commontypes.TimeFrameType timeAtAddr)
    {
        generatedSetterHelperImpl(timeAtAddr, TIMEATADDR$20, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TimeAtAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.TimeFrameType addNewTimeAtAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.TimeFrameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.TimeFrameType)get_store().add_element_user(TIMEATADDR$20);
            return target;
        }
    }
    
    /**
     * Unsets the "TimeAtAddr" element
     */
    public void unsetTimeAtAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TIMEATADDR$20, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR1$22, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type xgetAddr1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type)get_store().find_element_user(ADDR1$22, 0);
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
            return get_store().count_elements(ADDR1$22) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR1$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDR1$22);
            }
            target.setStringValue(addr1);
        }
    }
    
    /**
     * Sets (as xml) the "Addr1" element
     */
    public void xsetAddr1(com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type addr1)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type)get_store().find_element_user(ADDR1$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type)get_store().add_element_user(ADDR1$22);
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
            get_store().remove_element(ADDR1$22, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR2$24, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type xgetAddr2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type)get_store().find_element_user(ADDR2$24, 0);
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
            return get_store().count_elements(ADDR2$24) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR2$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDR2$24);
            }
            target.setStringValue(addr2);
        }
    }
    
    /**
     * Sets (as xml) the "Addr2" element
     */
    public void xsetAddr2(com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type addr2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type)get_store().find_element_user(ADDR2$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type)get_store().add_element_user(ADDR2$24);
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
            get_store().remove_element(ADDR2$24, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR3$26, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type xgetAddr3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type)get_store().find_element_user(ADDR3$26, 0);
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
            return get_store().count_elements(ADDR3$26) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR3$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDR3$26);
            }
            target.setStringValue(addr3);
        }
    }
    
    /**
     * Sets (as xml) the "Addr3" element
     */
    public void xsetAddr3(com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type addr3)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type)get_store().find_element_user(ADDR3$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type)get_store().add_element_user(ADDR3$26);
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
            get_store().remove_element(ADDR3$26, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR4$28, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type xgetAddr4()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type)get_store().find_element_user(ADDR4$28, 0);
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
            return get_store().count_elements(ADDR4$28) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR4$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDR4$28);
            }
            target.setStringValue(addr4);
        }
    }
    
    /**
     * Sets (as xml) the "Addr4" element
     */
    public void xsetAddr4(com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type addr4)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type)get_store().find_element_user(ADDR4$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type)get_store().add_element_user(ADDR4$28);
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
            get_store().remove_element(ADDR4$28, 0);
        }
    }
    
    /**
     * Gets the "Addr5" element
     */
    public java.lang.String getAddr5()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR5$30, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Addr5" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type xgetAddr5()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type)get_store().find_element_user(ADDR5$30, 0);
            return target;
        }
    }
    
    /**
     * True if has "Addr5" element
     */
    public boolean isSetAddr5()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDR5$30) != 0;
        }
    }
    
    /**
     * Sets the "Addr5" element
     */
    public void setAddr5(java.lang.String addr5)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR5$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDR5$30);
            }
            target.setStringValue(addr5);
        }
    }
    
    /**
     * Sets (as xml) the "Addr5" element
     */
    public void xsetAddr5(com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type addr5)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type)get_store().find_element_user(ADDR5$30, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type)get_store().add_element_user(ADDR5$30);
            }
            target.set(addr5);
        }
    }
    
    /**
     * Unsets the "Addr5" element
     */
    public void unsetAddr5()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDR5$30, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRY$32, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC2Type xgetCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC2Type)get_store().find_element_user(COUNTRY$32, 0);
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
            return get_store().count_elements(COUNTRY$32) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRY$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COUNTRY$32);
            }
            target.setStringValue(country);
        }
    }
    
    /**
     * Sets (as xml) the "Country" element
     */
    public void xsetCountry(com.cibeg.www.esb.common.v5_5.simpletypes.NC2Type country)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC2Type)get_store().find_element_user(COUNTRY$32, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC2Type)get_store().add_element_user(COUNTRY$32);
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
            get_store().remove_element(COUNTRY$32, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTALCODE$34, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(POSTALCODE$34, 0);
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
            return get_store().count_elements(POSTALCODE$34) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTALCODE$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POSTALCODE$34);
            }
            target.setStringValue(postalCode);
        }
    }
    
    /**
     * Sets (as xml) the "PostalCode" element
     */
    public void xsetPostalCode(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type postalCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(POSTALCODE$34, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(POSTALCODE$34);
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
            get_store().remove_element(POSTALCODE$34, 0);
        }
    }
    
    /**
     * Gets the "DistrictCode" element
     */
    public java.lang.String getDistrictCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DISTRICTCODE$36, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DistrictCode" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetDistrictCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(DISTRICTCODE$36, 0);
            return target;
        }
    }
    
    /**
     * True if has "DistrictCode" element
     */
    public boolean isSetDistrictCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DISTRICTCODE$36) != 0;
        }
    }
    
    /**
     * Sets the "DistrictCode" element
     */
    public void setDistrictCode(java.lang.String districtCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DISTRICTCODE$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DISTRICTCODE$36);
            }
            target.setStringValue(districtCode);
        }
    }
    
    /**
     * Sets (as xml) the "DistrictCode" element
     */
    public void xsetDistrictCode(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type districtCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(DISTRICTCODE$36, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(DISTRICTCODE$36);
            }
            target.set(districtCode);
        }
    }
    
    /**
     * Unsets the "DistrictCode" element
     */
    public void unsetDistrictCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DISTRICTCODE$36, 0);
        }
    }
    
    /**
     * Gets the "FullAddr" element
     */
    public java.lang.String getFullAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FULLADDR$38, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FullAddr" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type xgetFullAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type)get_store().find_element_user(FULLADDR$38, 0);
            return target;
        }
    }
    
    /**
     * True if has "FullAddr" element
     */
    public boolean isSetFullAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FULLADDR$38) != 0;
        }
    }
    
    /**
     * Sets the "FullAddr" element
     */
    public void setFullAddr(java.lang.String fullAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FULLADDR$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FULLADDR$38);
            }
            target.setStringValue(fullAddr);
        }
    }
    
    /**
     * Sets (as xml) the "FullAddr" element
     */
    public void xsetFullAddr(com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type fullAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type)get_store().find_element_user(FULLADDR$38, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type)get_store().add_element_user(FULLADDR$38);
            }
            target.set(fullAddr);
        }
    }
    
    /**
     * Unsets the "FullAddr" element
     */
    public void unsetFullAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FULLADDR$38, 0);
        }
    }
    
    /**
     * Gets the "ResidenceDuration" element
     */
    public java.lang.String getResidenceDuration()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESIDENCEDURATION$40, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ResidenceDuration" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type xgetResidenceDuration()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type)get_store().find_element_user(RESIDENCEDURATION$40, 0);
            return target;
        }
    }
    
    /**
     * True if has "ResidenceDuration" element
     */
    public boolean isSetResidenceDuration()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RESIDENCEDURATION$40) != 0;
        }
    }
    
    /**
     * Sets the "ResidenceDuration" element
     */
    public void setResidenceDuration(java.lang.String residenceDuration)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESIDENCEDURATION$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RESIDENCEDURATION$40);
            }
            target.setStringValue(residenceDuration);
        }
    }
    
    /**
     * Sets (as xml) the "ResidenceDuration" element
     */
    public void xsetResidenceDuration(com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type residenceDuration)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type)get_store().find_element_user(RESIDENCEDURATION$40, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type)get_store().add_element_user(RESIDENCEDURATION$40);
            }
            target.set(residenceDuration);
        }
    }
    
    /**
     * Unsets the "ResidenceDuration" element
     */
    public void unsetResidenceDuration()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RESIDENCEDURATION$40, 0);
        }
    }
}
