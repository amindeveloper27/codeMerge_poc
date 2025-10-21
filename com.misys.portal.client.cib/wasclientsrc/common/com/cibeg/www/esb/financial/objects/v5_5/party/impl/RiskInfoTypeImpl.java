/*
 * XML Type:  RiskInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.party.RiskInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.party.impl;
/**
 * An XML RiskInfoType(@http://www.cibeg.com/esb/financial/objects/v5.5/party).
 *
 * This is a complex type.
 */
public class RiskInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.party.RiskInfoType
{
    private static final long serialVersionUID = 1L;
    
    public RiskInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ASSETTYPE$0 = 
        new javax.xml.namespace.QName("", "AssetType");
    private static final javax.xml.namespace.QName LEVEL$2 = 
        new javax.xml.namespace.QName("", "Level");
    private static final javax.xml.namespace.QName TOLERANCE$4 = 
        new javax.xml.namespace.QName("", "Tolerance");
    private static final javax.xml.namespace.QName FROMDT$6 = 
        new javax.xml.namespace.QName("", "FromDt");
    
    
    /**
     * Gets the "AssetType" element
     */
    public java.lang.String getAssetType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ASSETTYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AssetType" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC7Type xgetAssetType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC7Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC7Type)get_store().find_element_user(ASSETTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "AssetType" element
     */
    public boolean isSetAssetType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ASSETTYPE$0) != 0;
        }
    }
    
    /**
     * Sets the "AssetType" element
     */
    public void setAssetType(java.lang.String assetType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ASSETTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ASSETTYPE$0);
            }
            target.setStringValue(assetType);
        }
    }
    
    /**
     * Sets (as xml) the "AssetType" element
     */
    public void xsetAssetType(com.cibeg.www.esb.common.v5_5.simpletypes.NC7Type assetType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC7Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC7Type)get_store().find_element_user(ASSETTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC7Type)get_store().add_element_user(ASSETTYPE$0);
            }
            target.set(assetType);
        }
    }
    
    /**
     * Unsets the "AssetType" element
     */
    public void unsetAssetType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ASSETTYPE$0, 0);
        }
    }
    
    /**
     * Gets the "Level" element
     */
    public java.lang.String getLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEVEL$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Level" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().find_element_user(LEVEL$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Level" element
     */
    public boolean isSetLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEVEL$2) != 0;
        }
    }
    
    /**
     * Sets the "Level" element
     */
    public void setLevel(java.lang.String level)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEVEL$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEVEL$2);
            }
            target.setStringValue(level);
        }
    }
    
    /**
     * Sets (as xml) the "Level" element
     */
    public void xsetLevel(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type level)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().find_element_user(LEVEL$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().add_element_user(LEVEL$2);
            }
            target.set(level);
        }
    }
    
    /**
     * Unsets the "Level" element
     */
    public void unsetLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEVEL$2, 0);
        }
    }
    
    /**
     * Gets the "Tolerance" element
     */
    public java.lang.String getTolerance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOLERANCE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Tolerance" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC2Type xgetTolerance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC2Type)get_store().find_element_user(TOLERANCE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "Tolerance" element
     */
    public boolean isSetTolerance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOLERANCE$4) != 0;
        }
    }
    
    /**
     * Sets the "Tolerance" element
     */
    public void setTolerance(java.lang.String tolerance)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOLERANCE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOLERANCE$4);
            }
            target.setStringValue(tolerance);
        }
    }
    
    /**
     * Sets (as xml) the "Tolerance" element
     */
    public void xsetTolerance(com.cibeg.www.esb.common.v5_5.simpletypes.NC2Type tolerance)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC2Type)get_store().find_element_user(TOLERANCE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC2Type)get_store().add_element_user(TOLERANCE$4);
            }
            target.set(tolerance);
        }
    }
    
    /**
     * Unsets the "Tolerance" element
     */
    public void unsetTolerance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOLERANCE$4, 0);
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
}
