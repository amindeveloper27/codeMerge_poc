/*
 * XML Type:  MultAddrType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.party.impl;
/**
 * An XML MultAddrType(@http://www.cibeg.com/esb/financial/objects/v5.0/party).
 *
 * This is a complex type.
 */
public class MultAddrTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType
{
    private static final long serialVersionUID = 1L;
    
    public MultAddrTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ADDRTYPE$0 = 
        new javax.xml.namespace.QName("", "AddrType");
    private static final javax.xml.namespace.QName ADDRLANG$2 = 
        new javax.xml.namespace.QName("", "AddrLang");
    private static final javax.xml.namespace.QName DISTRICT$4 = 
        new javax.xml.namespace.QName("", "District");
    private static final javax.xml.namespace.QName CITY$6 = 
        new javax.xml.namespace.QName("", "City");
    private static final javax.xml.namespace.QName APARTMENTNUMBER$8 = 
        new javax.xml.namespace.QName("", "ApartmentNumber");
    private static final javax.xml.namespace.QName NEARESTLANDMARK$10 = 
        new javax.xml.namespace.QName("", "NearestLandmark");
    private static final javax.xml.namespace.QName TIMEATADDR$12 = 
        new javax.xml.namespace.QName("", "TimeAtAddr");
    private static final javax.xml.namespace.QName ADDR1$14 = 
        new javax.xml.namespace.QName("", "Addr1");
    private static final javax.xml.namespace.QName ADDR2$16 = 
        new javax.xml.namespace.QName("", "Addr2");
    private static final javax.xml.namespace.QName ADDR3$18 = 
        new javax.xml.namespace.QName("", "Addr3");
    private static final javax.xml.namespace.QName ADDR4$20 = 
        new javax.xml.namespace.QName("", "Addr4");
    private static final javax.xml.namespace.QName ADDR5$22 = 
        new javax.xml.namespace.QName("", "Addr5");
    
    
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
    public com.cibeg.www.esb.common.v5_0.enums.AddrTypesEnumType xgetAddrType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AddrTypesEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AddrTypesEnumType)get_store().find_element_user(ADDRTYPE$0, 0);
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
    public void xsetAddrType(com.cibeg.www.esb.common.v5_0.enums.AddrTypesEnumType addrType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AddrTypesEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AddrTypesEnumType)get_store().find_element_user(ADDRTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.AddrTypesEnumType)get_store().add_element_user(ADDRTYPE$0);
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
     * Gets the "AddrLang" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.InitialAddrLangEnumType.Enum getAddrLang()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRLANG$2, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v5_0.enums.InitialAddrLangEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "AddrLang" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.AddrLangEnumType xgetAddrLang()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AddrLangEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AddrLangEnumType)get_store().find_element_user(ADDRLANG$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "AddrLang" element
     */
    public boolean isSetAddrLang()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDRLANG$2) != 0;
        }
    }
    
    /**
     * Sets the "AddrLang" element
     */
    public void setAddrLang(com.cibeg.www.esb.common.v5_0.enums.InitialAddrLangEnumType.Enum addrLang)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRLANG$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDRLANG$2);
            }
            target.setEnumValue(addrLang);
        }
    }
    
    /**
     * Sets (as xml) the "AddrLang" element
     */
    public void xsetAddrLang(com.cibeg.www.esb.common.v5_0.enums.AddrLangEnumType addrLang)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AddrLangEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AddrLangEnumType)get_store().find_element_user(ADDRLANG$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.AddrLangEnumType)get_store().add_element_user(ADDRLANG$2);
            }
            target.set(addrLang);
        }
    }
    
    /**
     * Unsets the "AddrLang" element
     */
    public void unsetAddrLang()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDRLANG$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DISTRICT$4, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DISTRICT$4, 0);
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
            return get_store().count_elements(DISTRICT$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DISTRICT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DISTRICT$4);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DISTRICT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DISTRICT$4);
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
            get_store().remove_element(DISTRICT$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CITY$6, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetCity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(CITY$6, 0);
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
            return get_store().count_elements(CITY$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CITY$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CITY$6);
            }
            target.setStringValue(city);
        }
    }
    
    /**
     * Sets (as xml) the "City" element
     */
    public void xsetCity(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type city)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(CITY$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().add_element_user(CITY$6);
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
            get_store().remove_element(CITY$6, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APARTMENTNUMBER$8, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.C40Type xgetApartmentNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C40Type)get_store().find_element_user(APARTMENTNUMBER$8, 0);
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
            return get_store().count_elements(APARTMENTNUMBER$8) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APARTMENTNUMBER$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APARTMENTNUMBER$8);
            }
            target.setStringValue(apartmentNumber);
        }
    }
    
    /**
     * Sets (as xml) the "ApartmentNumber" element
     */
    public void xsetApartmentNumber(com.cibeg.www.esb.common.v5_0.simpletypes.C40Type apartmentNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C40Type)get_store().find_element_user(APARTMENTNUMBER$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C40Type)get_store().add_element_user(APARTMENTNUMBER$8);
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
            get_store().remove_element(APARTMENTNUMBER$8, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEARESTLANDMARK$10, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetNearestLandmark()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(NEARESTLANDMARK$10, 0);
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
            return get_store().count_elements(NEARESTLANDMARK$10) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEARESTLANDMARK$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEARESTLANDMARK$10);
            }
            target.setStringValue(nearestLandmark);
        }
    }
    
    /**
     * Sets (as xml) the "NearestLandmark" element
     */
    public void xsetNearestLandmark(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type nearestLandmark)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(NEARESTLANDMARK$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().add_element_user(NEARESTLANDMARK$10);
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
            get_store().remove_element(NEARESTLANDMARK$10, 0);
        }
    }
    
    /**
     * Gets the "TimeAtAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.TimeFrameType getTimeAtAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.TimeFrameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.TimeFrameType)get_store().find_element_user(TIMEATADDR$12, 0);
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
            return get_store().count_elements(TIMEATADDR$12) != 0;
        }
    }
    
    /**
     * Sets the "TimeAtAddr" element
     */
    public void setTimeAtAddr(com.cibeg.www.esb.financial.objects.v5_0.commontypes.TimeFrameType timeAtAddr)
    {
        generatedSetterHelperImpl(timeAtAddr, TIMEATADDR$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TimeAtAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.TimeFrameType addNewTimeAtAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.TimeFrameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.TimeFrameType)get_store().add_element_user(TIMEATADDR$12);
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
            get_store().remove_element(TIMEATADDR$12, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR1$14, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetAddr1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(ADDR1$14, 0);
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
            return get_store().count_elements(ADDR1$14) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR1$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDR1$14);
            }
            target.setStringValue(addr1);
        }
    }
    
    /**
     * Sets (as xml) the "Addr1" element
     */
    public void xsetAddr1(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type addr1)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(ADDR1$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().add_element_user(ADDR1$14);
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
            get_store().remove_element(ADDR1$14, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR2$16, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetAddr2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(ADDR2$16, 0);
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
            return get_store().count_elements(ADDR2$16) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR2$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDR2$16);
            }
            target.setStringValue(addr2);
        }
    }
    
    /**
     * Sets (as xml) the "Addr2" element
     */
    public void xsetAddr2(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type addr2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(ADDR2$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().add_element_user(ADDR2$16);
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
            get_store().remove_element(ADDR2$16, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR3$18, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetAddr3()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(ADDR3$18, 0);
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
            return get_store().count_elements(ADDR3$18) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR3$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDR3$18);
            }
            target.setStringValue(addr3);
        }
    }
    
    /**
     * Sets (as xml) the "Addr3" element
     */
    public void xsetAddr3(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type addr3)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(ADDR3$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().add_element_user(ADDR3$18);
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
            get_store().remove_element(ADDR3$18, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR4$20, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetAddr4()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(ADDR4$20, 0);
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
            return get_store().count_elements(ADDR4$20) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR4$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDR4$20);
            }
            target.setStringValue(addr4);
        }
    }
    
    /**
     * Sets (as xml) the "Addr4" element
     */
    public void xsetAddr4(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type addr4)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(ADDR4$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().add_element_user(ADDR4$20);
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
            get_store().remove_element(ADDR4$20, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR5$22, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetAddr5()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(ADDR5$22, 0);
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
            return get_store().count_elements(ADDR5$22) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDR5$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDR5$22);
            }
            target.setStringValue(addr5);
        }
    }
    
    /**
     * Sets (as xml) the "Addr5" element
     */
    public void xsetAddr5(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type addr5)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().find_element_user(ADDR5$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C35Type)get_store().add_element_user(ADDR5$22);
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
            get_store().remove_element(ADDR5$22, 0);
        }
    }
}
