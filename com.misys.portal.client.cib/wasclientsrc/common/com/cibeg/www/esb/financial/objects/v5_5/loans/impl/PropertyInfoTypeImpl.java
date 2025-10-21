/*
 * XML Type:  PropertyInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/loans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.loans.impl;
/**
 * An XML PropertyInfoType(@http://www.cibeg.com/esb/financial/objects/v5.5/loans).
 *
 * This is a complex type.
 */
public class PropertyInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyInfoType
{
    private static final long serialVersionUID = 1L;
    
    public PropertyInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PROPERTYADDR$0 = 
        new javax.xml.namespace.QName("", "PropertyAddr");
    private static final javax.xml.namespace.QName SELLINGINFO$2 = 
        new javax.xml.namespace.QName("", "SellingInfo");
    private static final javax.xml.namespace.QName PROPERTYTYPE$4 = 
        new javax.xml.namespace.QName("", "PropertyType");
    private static final javax.xml.namespace.QName PROPERTYUNITTYPE$6 = 
        new javax.xml.namespace.QName("", "PropertyUnitType");
    private static final javax.xml.namespace.QName CONSTRUCTIONSTATUS$8 = 
        new javax.xml.namespace.QName("", "ConstructionStatus");
    private static final javax.xml.namespace.QName UTILITIESSTATUS$10 = 
        new javax.xml.namespace.QName("", "UtilitiesStatus");
    private static final javax.xml.namespace.QName SELLERINFO$12 = 
        new javax.xml.namespace.QName("", "SellerInfo");
    private static final javax.xml.namespace.QName PROPERTYAPPRAISALINFO$14 = 
        new javax.xml.namespace.QName("", "PropertyAppraisalInfo");
    
    
    /**
     * Gets the "PropertyAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.MultAddrType getPropertyAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.MultAddrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.MultAddrType)get_store().find_element_user(PROPERTYADDR$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PropertyAddr" element
     */
    public boolean isSetPropertyAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PROPERTYADDR$0) != 0;
        }
    }
    
    /**
     * Sets the "PropertyAddr" element
     */
    public void setPropertyAddr(com.cibeg.www.esb.financial.objects.v5_5.party.MultAddrType propertyAddr)
    {
        generatedSetterHelperImpl(propertyAddr, PROPERTYADDR$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PropertyAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.MultAddrType addNewPropertyAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.MultAddrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.MultAddrType)get_store().add_element_user(PROPERTYADDR$0);
            return target;
        }
    }
    
    /**
     * Unsets the "PropertyAddr" element
     */
    public void unsetPropertyAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PROPERTYADDR$0, 0);
        }
    }
    
    /**
     * Gets the "SellingInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.loans.SellingInfoType getSellingInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.loans.SellingInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.loans.SellingInfoType)get_store().find_element_user(SELLINGINFO$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SellingInfo" element
     */
    public boolean isSetSellingInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SELLINGINFO$2) != 0;
        }
    }
    
    /**
     * Sets the "SellingInfo" element
     */
    public void setSellingInfo(com.cibeg.www.esb.financial.objects.v5_5.loans.SellingInfoType sellingInfo)
    {
        generatedSetterHelperImpl(sellingInfo, SELLINGINFO$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "SellingInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.loans.SellingInfoType addNewSellingInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.loans.SellingInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.loans.SellingInfoType)get_store().add_element_user(SELLINGINFO$2);
            return target;
        }
    }
    
    /**
     * Unsets the "SellingInfo" element
     */
    public void unsetSellingInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SELLINGINFO$2, 0);
        }
    }
    
    /**
     * Gets the "PropertyType" element
     */
    public java.lang.String getPropertyType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROPERTYTYPE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PropertyType" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type xgetPropertyType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type)get_store().find_element_user(PROPERTYTYPE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "PropertyType" element
     */
    public boolean isSetPropertyType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PROPERTYTYPE$4) != 0;
        }
    }
    
    /**
     * Sets the "PropertyType" element
     */
    public void setPropertyType(java.lang.String propertyType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROPERTYTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROPERTYTYPE$4);
            }
            target.setStringValue(propertyType);
        }
    }
    
    /**
     * Sets (as xml) the "PropertyType" element
     */
    public void xsetPropertyType(com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type propertyType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type)get_store().find_element_user(PROPERTYTYPE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type)get_store().add_element_user(PROPERTYTYPE$4);
            }
            target.set(propertyType);
        }
    }
    
    /**
     * Unsets the "PropertyType" element
     */
    public void unsetPropertyType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PROPERTYTYPE$4, 0);
        }
    }
    
    /**
     * Gets the "PropertyUnitType" element
     */
    public java.lang.String getPropertyUnitType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROPERTYUNITTYPE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PropertyUnitType" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type xgetPropertyUnitType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().find_element_user(PROPERTYUNITTYPE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "PropertyUnitType" element
     */
    public boolean isSetPropertyUnitType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PROPERTYUNITTYPE$6) != 0;
        }
    }
    
    /**
     * Sets the "PropertyUnitType" element
     */
    public void setPropertyUnitType(java.lang.String propertyUnitType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROPERTYUNITTYPE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROPERTYUNITTYPE$6);
            }
            target.setStringValue(propertyUnitType);
        }
    }
    
    /**
     * Sets (as xml) the "PropertyUnitType" element
     */
    public void xsetPropertyUnitType(com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type propertyUnitType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().find_element_user(PROPERTYUNITTYPE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().add_element_user(PROPERTYUNITTYPE$6);
            }
            target.set(propertyUnitType);
        }
    }
    
    /**
     * Unsets the "PropertyUnitType" element
     */
    public void unsetPropertyUnitType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PROPERTYUNITTYPE$6, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONSTRUCTIONSTATUS$8, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetConstructionStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().find_element_user(CONSTRUCTIONSTATUS$8, 0);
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
            return get_store().count_elements(CONSTRUCTIONSTATUS$8) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONSTRUCTIONSTATUS$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONSTRUCTIONSTATUS$8);
            }
            target.setStringValue(constructionStatus);
        }
    }
    
    /**
     * Sets (as xml) the "ConstructionStatus" element
     */
    public void xsetConstructionStatus(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type constructionStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().find_element_user(CONSTRUCTIONSTATUS$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().add_element_user(CONSTRUCTIONSTATUS$8);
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
            get_store().remove_element(CONSTRUCTIONSTATUS$8, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UTILITIESSTATUS$10, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type xgetUtilitiesStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().find_element_user(UTILITIESSTATUS$10, 0);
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
            return get_store().count_elements(UTILITIESSTATUS$10) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UTILITIESSTATUS$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(UTILITIESSTATUS$10);
            }
            target.setStringValue(utilitiesStatus);
        }
    }
    
    /**
     * Sets (as xml) the "UtilitiesStatus" element
     */
    public void xsetUtilitiesStatus(com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type utilitiesStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().find_element_user(UTILITIESSTATUS$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().add_element_user(UTILITIESSTATUS$10);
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
            get_store().remove_element(UTILITIESSTATUS$10, 0);
        }
    }
    
    /**
     * Gets the "SellerInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.loans.SellerInfoType getSellerInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.loans.SellerInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.loans.SellerInfoType)get_store().find_element_user(SELLERINFO$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SellerInfo" element
     */
    public boolean isSetSellerInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SELLERINFO$12) != 0;
        }
    }
    
    /**
     * Sets the "SellerInfo" element
     */
    public void setSellerInfo(com.cibeg.www.esb.financial.objects.v5_5.loans.SellerInfoType sellerInfo)
    {
        generatedSetterHelperImpl(sellerInfo, SELLERINFO$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "SellerInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.loans.SellerInfoType addNewSellerInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.loans.SellerInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.loans.SellerInfoType)get_store().add_element_user(SELLERINFO$12);
            return target;
        }
    }
    
    /**
     * Unsets the "SellerInfo" element
     */
    public void unsetSellerInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SELLERINFO$12, 0);
        }
    }
    
    /**
     * Gets the "PropertyAppraisalInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType getPropertyAppraisalInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType)get_store().find_element_user(PROPERTYAPPRAISALINFO$14, 0);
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
            return get_store().count_elements(PROPERTYAPPRAISALINFO$14) != 0;
        }
    }
    
    /**
     * Sets the "PropertyAppraisalInfo" element
     */
    public void setPropertyAppraisalInfo(com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType propertyAppraisalInfo)
    {
        generatedSetterHelperImpl(propertyAppraisalInfo, PROPERTYAPPRAISALINFO$14, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PropertyAppraisalInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType addNewPropertyAppraisalInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.loans.PropertyAppraisalInfoType)get_store().add_element_user(PROPERTYAPPRAISALINFO$14);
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
            get_store().remove_element(PROPERTYAPPRAISALINFO$14, 0);
        }
    }
}
