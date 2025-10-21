/*
 * XML Type:  MonthHistType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.creditrating.MonthHistType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.creditrating.impl;
/**
 * An XML MonthHistType(@http://www.cibeg.com/esb/financial/objects/v7.0/creditrating).
 *
 * This is a complex type.
 */
public class MonthHistTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.creditrating.MonthHistType
{
    private static final long serialVersionUID = 1L;
    
    public MonthHistTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName OVERDUE$0 = 
        new javax.xml.namespace.QName("", "Overdue");
    private static final javax.xml.namespace.QName MAXDAYSNUM$2 = 
        new javax.xml.namespace.QName("", "MaxDaysNum");
    private static final javax.xml.namespace.QName ASSETCODE$4 = 
        new javax.xml.namespace.QName("", "AssetCode");
    private static final javax.xml.namespace.QName ASSETVALUE$6 = 
        new javax.xml.namespace.QName("", "AssetValue");
    
    
    /**
     * Gets the "Overdue" element
     */
    public java.lang.String getOverdue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVERDUE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Overdue" element
     */
    public org.apache.xmlbeans.XmlString xgetOverdue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OVERDUE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Overdue" element
     */
    public boolean isSetOverdue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVERDUE$0) != 0;
        }
    }
    
    /**
     * Sets the "Overdue" element
     */
    public void setOverdue(java.lang.String overdue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVERDUE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OVERDUE$0);
            }
            target.setStringValue(overdue);
        }
    }
    
    /**
     * Sets (as xml) the "Overdue" element
     */
    public void xsetOverdue(org.apache.xmlbeans.XmlString overdue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OVERDUE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OVERDUE$0);
            }
            target.set(overdue);
        }
    }
    
    /**
     * Unsets the "Overdue" element
     */
    public void unsetOverdue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVERDUE$0, 0);
        }
    }
    
    /**
     * Gets the "MaxDaysNum" element
     */
    public java.lang.String getMaxDaysNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAXDAYSNUM$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MaxDaysNum" element
     */
    public org.apache.xmlbeans.XmlString xgetMaxDaysNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MAXDAYSNUM$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "MaxDaysNum" element
     */
    public boolean isSetMaxDaysNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MAXDAYSNUM$2) != 0;
        }
    }
    
    /**
     * Sets the "MaxDaysNum" element
     */
    public void setMaxDaysNum(java.lang.String maxDaysNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAXDAYSNUM$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MAXDAYSNUM$2);
            }
            target.setStringValue(maxDaysNum);
        }
    }
    
    /**
     * Sets (as xml) the "MaxDaysNum" element
     */
    public void xsetMaxDaysNum(org.apache.xmlbeans.XmlString maxDaysNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MAXDAYSNUM$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MAXDAYSNUM$2);
            }
            target.set(maxDaysNum);
        }
    }
    
    /**
     * Unsets the "MaxDaysNum" element
     */
    public void unsetMaxDaysNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MAXDAYSNUM$2, 0);
        }
    }
    
    /**
     * Gets the "AssetCode" element
     */
    public java.lang.String getAssetCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ASSETCODE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AssetCode" element
     */
    public org.apache.xmlbeans.XmlString xgetAssetCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ASSETCODE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "AssetCode" element
     */
    public boolean isSetAssetCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ASSETCODE$4) != 0;
        }
    }
    
    /**
     * Sets the "AssetCode" element
     */
    public void setAssetCode(java.lang.String assetCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ASSETCODE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ASSETCODE$4);
            }
            target.setStringValue(assetCode);
        }
    }
    
    /**
     * Sets (as xml) the "AssetCode" element
     */
    public void xsetAssetCode(org.apache.xmlbeans.XmlString assetCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ASSETCODE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ASSETCODE$4);
            }
            target.set(assetCode);
        }
    }
    
    /**
     * Unsets the "AssetCode" element
     */
    public void unsetAssetCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ASSETCODE$4, 0);
        }
    }
    
    /**
     * Gets the "AssetValue" element
     */
    public java.lang.String getAssetValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ASSETVALUE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AssetValue" element
     */
    public org.apache.xmlbeans.XmlString xgetAssetValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ASSETVALUE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "AssetValue" element
     */
    public boolean isSetAssetValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ASSETVALUE$6) != 0;
        }
    }
    
    /**
     * Sets the "AssetValue" element
     */
    public void setAssetValue(java.lang.String assetValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ASSETVALUE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ASSETVALUE$6);
            }
            target.setStringValue(assetValue);
        }
    }
    
    /**
     * Sets (as xml) the "AssetValue" element
     */
    public void xsetAssetValue(org.apache.xmlbeans.XmlString assetValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ASSETVALUE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ASSETVALUE$6);
            }
            target.set(assetValue);
        }
    }
    
    /**
     * Unsets the "AssetValue" element
     */
    public void unsetAssetValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ASSETVALUE$6, 0);
        }
    }
}
