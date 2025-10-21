/*
 * XML Type:  FacilityType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.account.FacilityType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.account.impl;
/**
 * An XML FacilityType(@http://www.cibeg.com/esb/financial/objects/v7.0/Account).
 *
 * This is a complex type.
 */
public class FacilityTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.account.FacilityType
{
    private static final long serialVersionUID = 1L;
    
    public FacilityTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FACILITYIDENT$0 = 
        new javax.xml.namespace.QName("", "FacilityIdent");
    private static final javax.xml.namespace.QName LINKTOLIMIT$2 = 
        new javax.xml.namespace.QName("", "linkToLimit");
    private static final javax.xml.namespace.QName SINGLELIMIT$4 = 
        new javax.xml.namespace.QName("", "SingleLimit");
    
    
    /**
     * Gets the "FacilityIdent" element
     */
    public java.lang.String getFacilityIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FACILITYIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FacilityIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetFacilityIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(FACILITYIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "FacilityIdent" element
     */
    public boolean isSetFacilityIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FACILITYIDENT$0) != 0;
        }
    }
    
    /**
     * Sets the "FacilityIdent" element
     */
    public void setFacilityIdent(java.lang.String facilityIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FACILITYIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FACILITYIDENT$0);
            }
            target.setStringValue(facilityIdent);
        }
    }
    
    /**
     * Sets (as xml) the "FacilityIdent" element
     */
    public void xsetFacilityIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type facilityIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(FACILITYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(FACILITYIDENT$0);
            }
            target.set(facilityIdent);
        }
    }
    
    /**
     * Unsets the "FacilityIdent" element
     */
    public void unsetFacilityIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FACILITYIDENT$0, 0);
        }
    }
    
    /**
     * Gets the "linkToLimit" element
     */
    public java.lang.String getLinkToLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LINKTOLIMIT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "linkToLimit" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type xgetLinkToLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type)get_store().find_element_user(LINKTOLIMIT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "linkToLimit" element
     */
    public boolean isSetLinkToLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LINKTOLIMIT$2) != 0;
        }
    }
    
    /**
     * Sets the "linkToLimit" element
     */
    public void setLinkToLimit(java.lang.String linkToLimit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LINKTOLIMIT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LINKTOLIMIT$2);
            }
            target.setStringValue(linkToLimit);
        }
    }
    
    /**
     * Sets (as xml) the "linkToLimit" element
     */
    public void xsetLinkToLimit(com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type linkToLimit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type)get_store().find_element_user(LINKTOLIMIT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type)get_store().add_element_user(LINKTOLIMIT$2);
            }
            target.set(linkToLimit);
        }
    }
    
    /**
     * Unsets the "linkToLimit" element
     */
    public void unsetLinkToLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LINKTOLIMIT$2, 0);
        }
    }
    
    /**
     * Gets the "SingleLimit" element
     */
    public java.lang.String getSingleLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SINGLELIMIT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SingleLimit" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type xgetSingleLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type)get_store().find_element_user(SINGLELIMIT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "SingleLimit" element
     */
    public boolean isSetSingleLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SINGLELIMIT$4) != 0;
        }
    }
    
    /**
     * Sets the "SingleLimit" element
     */
    public void setSingleLimit(java.lang.String singleLimit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SINGLELIMIT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SINGLELIMIT$4);
            }
            target.setStringValue(singleLimit);
        }
    }
    
    /**
     * Sets (as xml) the "SingleLimit" element
     */
    public void xsetSingleLimit(com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type singleLimit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type)get_store().find_element_user(SINGLELIMIT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type)get_store().add_element_user(SINGLELIMIT$4);
            }
            target.set(singleLimit);
        }
    }
    
    /**
     * Unsets the "SingleLimit" element
     */
    public void unsetSingleLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SINGLELIMIT$4, 0);
        }
    }
}
