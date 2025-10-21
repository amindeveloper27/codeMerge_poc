/*
 * XML Type:  AddressType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.creditrating.AddressType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.creditrating.impl;
/**
 * An XML AddressType(@http://www.cibeg.com/esb/financial/objects/v7.0/creditrating).
 *
 * This is a complex type.
 */
public class AddressTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.creditrating.AddressType
{
    private static final long serialVersionUID = 1L;
    
    public AddressTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ADDRTYPE$0 = 
        new javax.xml.namespace.QName("", "AddrType");
    private static final javax.xml.namespace.QName BUILDINGNAME$2 = 
        new javax.xml.namespace.QName("", "BuildingName");
    private static final javax.xml.namespace.QName BUILDINGNUM$4 = 
        new javax.xml.namespace.QName("", "BuildingNum");
    private static final javax.xml.namespace.QName STREET$6 = 
        new javax.xml.namespace.QName("", "Street");
    private static final javax.xml.namespace.QName DISTRICT$8 = 
        new javax.xml.namespace.QName("", "District");
    private static final javax.xml.namespace.QName POSTALBOXNUM$10 = 
        new javax.xml.namespace.QName("", "PostalBoxNum");
    private static final javax.xml.namespace.QName STATEPROV$12 = 
        new javax.xml.namespace.QName("", "StateProv");
    private static final javax.xml.namespace.QName POSTALCODE$14 = 
        new javax.xml.namespace.QName("", "PostalCode");
    private static final javax.xml.namespace.QName COUNTRY$16 = 
        new javax.xml.namespace.QName("", "Country");
    
    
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type xgetAddrType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(ADDRTYPE$0, 0);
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
    public void xsetAddrType(com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type addrType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(ADDRTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().add_element_user(ADDRTYPE$0);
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
     * Gets the "BuildingName" element
     */
    public java.lang.String getBuildingName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUILDINGNAME$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BuildingName" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC180Type xgetBuildingName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC180Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC180Type)get_store().find_element_user(BUILDINGNAME$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "BuildingName" element
     */
    public boolean isSetBuildingName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BUILDINGNAME$2) != 0;
        }
    }
    
    /**
     * Sets the "BuildingName" element
     */
    public void setBuildingName(java.lang.String buildingName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUILDINGNAME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BUILDINGNAME$2);
            }
            target.setStringValue(buildingName);
        }
    }
    
    /**
     * Sets (as xml) the "BuildingName" element
     */
    public void xsetBuildingName(com.cibeg.www.esb.common.v7_0.simpletypes.NC180Type buildingName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC180Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC180Type)get_store().find_element_user(BUILDINGNAME$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC180Type)get_store().add_element_user(BUILDINGNAME$2);
            }
            target.set(buildingName);
        }
    }
    
    /**
     * Unsets the "BuildingName" element
     */
    public void unsetBuildingName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BUILDINGNAME$2, 0);
        }
    }
    
    /**
     * Gets the "BuildingNum" element
     */
    public java.lang.String getBuildingNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUILDINGNUM$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BuildingNum" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type xgetBuildingNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type)get_store().find_element_user(BUILDINGNUM$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "BuildingNum" element
     */
    public boolean isSetBuildingNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BUILDINGNUM$4) != 0;
        }
    }
    
    /**
     * Sets the "BuildingNum" element
     */
    public void setBuildingNum(java.lang.String buildingNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUILDINGNUM$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BUILDINGNUM$4);
            }
            target.setStringValue(buildingNum);
        }
    }
    
    /**
     * Sets (as xml) the "BuildingNum" element
     */
    public void xsetBuildingNum(com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type buildingNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type)get_store().find_element_user(BUILDINGNUM$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type)get_store().add_element_user(BUILDINGNUM$4);
            }
            target.set(buildingNum);
        }
    }
    
    /**
     * Unsets the "BuildingNum" element
     */
    public void unsetBuildingNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BUILDINGNUM$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STREET$6, 0);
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type xgetStreet()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type)get_store().find_element_user(STREET$6, 0);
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
            return get_store().count_elements(STREET$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STREET$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STREET$6);
            }
            target.setStringValue(street);
        }
    }
    
    /**
     * Sets (as xml) the "Street" element
     */
    public void xsetStreet(com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type street)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type)get_store().find_element_user(STREET$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type)get_store().add_element_user(STREET$6);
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
            get_store().remove_element(STREET$6, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DISTRICT$8, 0);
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type xgetDistrict()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type)get_store().find_element_user(DISTRICT$8, 0);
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
            return get_store().count_elements(DISTRICT$8) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DISTRICT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DISTRICT$8);
            }
            target.setStringValue(district);
        }
    }
    
    /**
     * Sets (as xml) the "District" element
     */
    public void xsetDistrict(com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type district)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type)get_store().find_element_user(DISTRICT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type)get_store().add_element_user(DISTRICT$8);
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
            get_store().remove_element(DISTRICT$8, 0);
        }
    }
    
    /**
     * Gets the "PostalBoxNum" element
     */
    public java.lang.String getPostalBoxNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTALBOXNUM$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PostalBoxNum" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type xgetPostalBoxNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().find_element_user(POSTALBOXNUM$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "PostalBoxNum" element
     */
    public boolean isSetPostalBoxNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POSTALBOXNUM$10) != 0;
        }
    }
    
    /**
     * Sets the "PostalBoxNum" element
     */
    public void setPostalBoxNum(java.lang.String postalBoxNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTALBOXNUM$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POSTALBOXNUM$10);
            }
            target.setStringValue(postalBoxNum);
        }
    }
    
    /**
     * Sets (as xml) the "PostalBoxNum" element
     */
    public void xsetPostalBoxNum(com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type postalBoxNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().find_element_user(POSTALBOXNUM$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().add_element_user(POSTALBOXNUM$10);
            }
            target.set(postalBoxNum);
        }
    }
    
    /**
     * Unsets the "PostalBoxNum" element
     */
    public void unsetPostalBoxNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POSTALBOXNUM$10, 0);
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type xgetStateProv()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(STATEPROV$12, 0);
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
    public void xsetStateProv(com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type stateProv)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(STATEPROV$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().add_element_user(STATEPROV$12);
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type xgetPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(POSTALCODE$14, 0);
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
    public void xsetPostalCode(com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type postalCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(POSTALCODE$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().add_element_user(POSTALCODE$14);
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
     * Gets the "Country" element
     */
    public java.lang.String getCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRY$16, 0);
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type xgetCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type)get_store().find_element_user(COUNTRY$16, 0);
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
            return get_store().count_elements(COUNTRY$16) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COUNTRY$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COUNTRY$16);
            }
            target.setStringValue(country);
        }
    }
    
    /**
     * Sets (as xml) the "Country" element
     */
    public void xsetCountry(com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type country)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type)get_store().find_element_user(COUNTRY$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type)get_store().add_element_user(COUNTRY$16);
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
            get_store().remove_element(COUNTRY$16, 0);
        }
    }
}
