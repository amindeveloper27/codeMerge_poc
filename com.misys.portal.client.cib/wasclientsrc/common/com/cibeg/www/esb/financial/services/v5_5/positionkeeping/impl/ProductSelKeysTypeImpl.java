/*
 * XML Type:  ProductSelKeysType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * An XML ProductSelKeysType(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping).
 *
 * This is a complex type.
 */
public class ProductSelKeysTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType
{
    private static final long serialVersionUID = 1L;
    
    public ProductSelKeysTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PRODUCTPARTYIDENT$0 = 
        new javax.xml.namespace.QName("", "ProductPartyIdent");
    private static final javax.xml.namespace.QName PRODUCTIDENT$2 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/commontypes", "ProductIdent");
    private static final javax.xml.namespace.QName PRODUCTTYPE$4 = 
        new javax.xml.namespace.QName("", "ProductType");
    private static final javax.xml.namespace.QName FROMDT$6 = 
        new javax.xml.namespace.QName("", "FromDt");
    private static final javax.xml.namespace.QName TODT$8 = 
        new javax.xml.namespace.QName("", "ToDt");
    
    
    /**
     * Gets the "ProductPartyIdent" element
     */
    public java.lang.String getProductPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTPARTYIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProductPartyIdent" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetProductPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(PRODUCTPARTYIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ProductPartyIdent" element
     */
    public void setProductPartyIdent(java.lang.String productPartyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTPARTYIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRODUCTPARTYIDENT$0);
            }
            target.setStringValue(productPartyIdent);
        }
    }
    
    /**
     * Sets (as xml) the "ProductPartyIdent" element
     */
    public void xsetProductPartyIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type productPartyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(PRODUCTPARTYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(PRODUCTPARTYIDENT$0);
            }
            target.set(productPartyIdent);
        }
    }
    
    /**
     * Gets the "ProductIdent" element
     */
    public java.lang.String getProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTIDENT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProductIdent" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(PRODUCTIDENT$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ProductIdent" element
     */
    public void setProductIdent(java.lang.String productIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTIDENT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRODUCTIDENT$2);
            }
            target.setStringValue(productIdent);
        }
    }
    
    /**
     * Sets (as xml) the "ProductIdent" element
     */
    public void xsetProductIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type productIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(PRODUCTIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(PRODUCTIDENT$2);
            }
            target.set(productIdent);
        }
    }
    
    /**
     * Gets the "ProductType" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.ProductTypesEnumType.Enum getProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTTYPE$4, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v5_5.enums.ProductTypesEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProductType" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.ProductTypesEnumType xgetProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.ProductTypesEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.ProductTypesEnumType)get_store().find_element_user(PRODUCTTYPE$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ProductType" element
     */
    public void setProductType(com.cibeg.www.esb.common.v5_5.enums.ProductTypesEnumType.Enum productType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRODUCTTYPE$4);
            }
            target.setEnumValue(productType);
        }
    }
    
    /**
     * Sets (as xml) the "ProductType" element
     */
    public void xsetProductType(com.cibeg.www.esb.common.v5_5.enums.ProductTypesEnumType productType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.ProductTypesEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.ProductTypesEnumType)get_store().find_element_user(PRODUCTTYPE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.ProductTypesEnumType)get_store().add_element_user(PRODUCTTYPE$4);
            }
            target.set(productType);
        }
    }
    
    /**
     * Gets the "FromDt" element
     */
    public java.util.Calendar getFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FROMDT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "FromDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(FROMDT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "FromDt" element
     */
    public boolean isSetFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FROMDT$6) != 0;
        }
    }
    
    /**
     * Sets the "FromDt" element
     */
    public void setFromDt(java.util.Calendar fromDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FROMDT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FROMDT$6);
            }
            target.setCalendarValue(fromDt);
        }
    }
    
    /**
     * Sets (as xml) the "FromDt" element
     */
    public void xsetFromDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType fromDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(FROMDT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(FROMDT$6);
            }
            target.set(fromDt);
        }
    }
    
    /**
     * Unsets the "FromDt" element
     */
    public void unsetFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FROMDT$6, 0);
        }
    }
    
    /**
     * Gets the "ToDt" element
     */
    public java.util.Calendar getToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TODT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ToDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(TODT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "ToDt" element
     */
    public boolean isSetToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TODT$8) != 0;
        }
    }
    
    /**
     * Sets the "ToDt" element
     */
    public void setToDt(java.util.Calendar toDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TODT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TODT$8);
            }
            target.setCalendarValue(toDt);
        }
    }
    
    /**
     * Sets (as xml) the "ToDt" element
     */
    public void xsetToDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType toDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(TODT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(TODT$8);
            }
            target.set(toDt);
        }
    }
    
    /**
     * Unsets the "ToDt" element
     */
    public void unsetToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TODT$8, 0);
        }
    }
}
