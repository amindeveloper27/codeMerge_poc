/*
 * XML Type:  CollateralInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.loans.CollateralInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.loans.impl;
/**
 * An XML CollateralInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/loans).
 *
 * This is a complex type.
 */
public class CollateralInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.loans.CollateralInfoType
{
    private static final long serialVersionUID = 1L;
    
    public CollateralInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName COLLATERALADDR$0 = 
        new javax.xml.namespace.QName("", "CollateralAddr");
    private static final javax.xml.namespace.QName COLLATERALTYPE$2 = 
        new javax.xml.namespace.QName("", "CollateralType");
    private static final javax.xml.namespace.QName COLLATERALUNITTYPE$4 = 
        new javax.xml.namespace.QName("", "CollateralUnitType");
    private static final javax.xml.namespace.QName CONSTRUCTIONSTATUS$6 = 
        new javax.xml.namespace.QName("", "ConstructionStatus");
    private static final javax.xml.namespace.QName UTILITIESSTATUS$8 = 
        new javax.xml.namespace.QName("", "UtilitiesStatus");
    private static final javax.xml.namespace.QName OWNERINFO$10 = 
        new javax.xml.namespace.QName("", "OwnerInfo");
    private static final javax.xml.namespace.QName DEVCODE$12 = 
        new javax.xml.namespace.QName("", "DevCode");
    private static final javax.xml.namespace.QName COMPCODE$14 = 
        new javax.xml.namespace.QName("", "CompCode");
    private static final javax.xml.namespace.QName PROPERTYAPPRAISALINFO$16 = 
        new javax.xml.namespace.QName("", "PropertyAppraisalInfo");
    
    
    /**
     * Gets the "CollateralAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.MultAddrType getCollateralAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.MultAddrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.MultAddrType)get_store().find_element_user(COLLATERALADDR$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CollateralAddr" element
     */
    public boolean isSetCollateralAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COLLATERALADDR$0) != 0;
        }
    }
    
    /**
     * Sets the "CollateralAddr" element
     */
    public void setCollateralAddr(com.cibeg.www.esb.financial.objects.v6_0.party.MultAddrType collateralAddr)
    {
        generatedSetterHelperImpl(collateralAddr, COLLATERALADDR$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CollateralAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.MultAddrType addNewCollateralAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.MultAddrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.MultAddrType)get_store().add_element_user(COLLATERALADDR$0);
            return target;
        }
    }
    
    /**
     * Unsets the "CollateralAddr" element
     */
    public void unsetCollateralAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COLLATERALADDR$0, 0);
        }
    }
    
    /**
     * Gets the "CollateralType" element
     */
    public java.lang.String getCollateralType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COLLATERALTYPE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CollateralType" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type xgetCollateralType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type)get_store().find_element_user(COLLATERALTYPE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "CollateralType" element
     */
    public boolean isSetCollateralType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COLLATERALTYPE$2) != 0;
        }
    }
    
    /**
     * Sets the "CollateralType" element
     */
    public void setCollateralType(java.lang.String collateralType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COLLATERALTYPE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COLLATERALTYPE$2);
            }
            target.setStringValue(collateralType);
        }
    }
    
    /**
     * Sets (as xml) the "CollateralType" element
     */
    public void xsetCollateralType(com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type collateralType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type)get_store().find_element_user(COLLATERALTYPE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type)get_store().add_element_user(COLLATERALTYPE$2);
            }
            target.set(collateralType);
        }
    }
    
    /**
     * Unsets the "CollateralType" element
     */
    public void unsetCollateralType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COLLATERALTYPE$2, 0);
        }
    }
    
    /**
     * Gets the "CollateralUnitType" element
     */
    public java.lang.String getCollateralUnitType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COLLATERALUNITTYPE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CollateralUnitType" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type xgetCollateralUnitType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(COLLATERALUNITTYPE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "CollateralUnitType" element
     */
    public boolean isSetCollateralUnitType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COLLATERALUNITTYPE$4) != 0;
        }
    }
    
    /**
     * Sets the "CollateralUnitType" element
     */
    public void setCollateralUnitType(java.lang.String collateralUnitType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COLLATERALUNITTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COLLATERALUNITTYPE$4);
            }
            target.setStringValue(collateralUnitType);
        }
    }
    
    /**
     * Sets (as xml) the "CollateralUnitType" element
     */
    public void xsetCollateralUnitType(com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type collateralUnitType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(COLLATERALUNITTYPE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().add_element_user(COLLATERALUNITTYPE$4);
            }
            target.set(collateralUnitType);
        }
    }
    
    /**
     * Unsets the "CollateralUnitType" element
     */
    public void unsetCollateralUnitType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COLLATERALUNITTYPE$4, 0);
        }
    }
    
    /**
     * Gets the "ConstructionStatus" element
     */
    public java.lang.String getConstructionStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONSTRUCTIONSTATUS$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ConstructionStatus" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetConstructionStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(CONSTRUCTIONSTATUS$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ConstructionStatus" element
     */
    public boolean isSetConstructionStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONSTRUCTIONSTATUS$6) != 0;
        }
    }
    
    /**
     * Sets the "ConstructionStatus" element
     */
    public void setConstructionStatus(java.lang.String constructionStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONSTRUCTIONSTATUS$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONSTRUCTIONSTATUS$6);
            }
            target.setStringValue(constructionStatus);
        }
    }
    
    /**
     * Sets (as xml) the "ConstructionStatus" element
     */
    public void xsetConstructionStatus(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type constructionStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(CONSTRUCTIONSTATUS$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(CONSTRUCTIONSTATUS$6);
            }
            target.set(constructionStatus);
        }
    }
    
    /**
     * Unsets the "ConstructionStatus" element
     */
    public void unsetConstructionStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONSTRUCTIONSTATUS$6, 0);
        }
    }
    
    /**
     * Gets the "UtilitiesStatus" element
     */
    public java.lang.String getUtilitiesStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UTILITIESSTATUS$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "UtilitiesStatus" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type xgetUtilitiesStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(UTILITIESSTATUS$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "UtilitiesStatus" element
     */
    public boolean isSetUtilitiesStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(UTILITIESSTATUS$8) != 0;
        }
    }
    
    /**
     * Sets the "UtilitiesStatus" element
     */
    public void setUtilitiesStatus(java.lang.String utilitiesStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UTILITIESSTATUS$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(UTILITIESSTATUS$8);
            }
            target.setStringValue(utilitiesStatus);
        }
    }
    
    /**
     * Sets (as xml) the "UtilitiesStatus" element
     */
    public void xsetUtilitiesStatus(com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type utilitiesStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(UTILITIESSTATUS$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().add_element_user(UTILITIESSTATUS$8);
            }
            target.set(utilitiesStatus);
        }
    }
    
    /**
     * Unsets the "UtilitiesStatus" element
     */
    public void unsetUtilitiesStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(UTILITIESSTATUS$8, 0);
        }
    }
    
    /**
     * Gets the "OwnerInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.OwnerInfoType getOwnerInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.OwnerInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.OwnerInfoType)get_store().find_element_user(OWNERINFO$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OwnerInfo" element
     */
    public boolean isSetOwnerInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OWNERINFO$10) != 0;
        }
    }
    
    /**
     * Sets the "OwnerInfo" element
     */
    public void setOwnerInfo(com.cibeg.www.esb.financial.objects.v6_0.loans.OwnerInfoType ownerInfo)
    {
        generatedSetterHelperImpl(ownerInfo, OWNERINFO$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "OwnerInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.OwnerInfoType addNewOwnerInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.OwnerInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.OwnerInfoType)get_store().add_element_user(OWNERINFO$10);
            return target;
        }
    }
    
    /**
     * Unsets the "OwnerInfo" element
     */
    public void unsetOwnerInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OWNERINFO$10, 0);
        }
    }
    
    /**
     * Gets the "DevCode" element
     */
    public java.lang.String getDevCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEVCODE$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DevCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type xgetDevCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type)get_store().find_element_user(DEVCODE$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "DevCode" element
     */
    public boolean isSetDevCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DEVCODE$12) != 0;
        }
    }
    
    /**
     * Sets the "DevCode" element
     */
    public void setDevCode(java.lang.String devCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEVCODE$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DEVCODE$12);
            }
            target.setStringValue(devCode);
        }
    }
    
    /**
     * Sets (as xml) the "DevCode" element
     */
    public void xsetDevCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type devCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type)get_store().find_element_user(DEVCODE$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type)get_store().add_element_user(DEVCODE$12);
            }
            target.set(devCode);
        }
    }
    
    /**
     * Unsets the "DevCode" element
     */
    public void unsetDevCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DEVCODE$12, 0);
        }
    }
    
    /**
     * Gets the "CompCode" element
     */
    public java.lang.String getCompCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPCODE$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CompCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type xgetCompCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type)get_store().find_element_user(COMPCODE$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "CompCode" element
     */
    public boolean isSetCompCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMPCODE$14) != 0;
        }
    }
    
    /**
     * Sets the "CompCode" element
     */
    public void setCompCode(java.lang.String compCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPCODE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMPCODE$14);
            }
            target.setStringValue(compCode);
        }
    }
    
    /**
     * Sets (as xml) the "CompCode" element
     */
    public void xsetCompCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type compCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type)get_store().find_element_user(COMPCODE$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type)get_store().add_element_user(COMPCODE$14);
            }
            target.set(compCode);
        }
    }
    
    /**
     * Unsets the "CompCode" element
     */
    public void unsetCompCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMPCODE$14, 0);
        }
    }
    
    /**
     * Gets the "PropertyAppraisalInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyAppraisalInfoType getPropertyAppraisalInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyAppraisalInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyAppraisalInfoType)get_store().find_element_user(PROPERTYAPPRAISALINFO$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PropertyAppraisalInfo" element
     */
    public boolean isSetPropertyAppraisalInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PROPERTYAPPRAISALINFO$16) != 0;
        }
    }
    
    /**
     * Sets the "PropertyAppraisalInfo" element
     */
    public void setPropertyAppraisalInfo(com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyAppraisalInfoType propertyAppraisalInfo)
    {
        generatedSetterHelperImpl(propertyAppraisalInfo, PROPERTYAPPRAISALINFO$16, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PropertyAppraisalInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyAppraisalInfoType addNewPropertyAppraisalInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyAppraisalInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyAppraisalInfoType)get_store().add_element_user(PROPERTYAPPRAISALINFO$16);
            return target;
        }
    }
    
    /**
     * Unsets the "PropertyAppraisalInfo" element
     */
    public void unsetPropertyAppraisalInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PROPERTYAPPRAISALINFO$16, 0);
        }
    }
}
