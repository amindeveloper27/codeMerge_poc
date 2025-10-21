/*
 * XML Type:  GIINType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.GIINType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party.impl;
/**
 * An XML GIINType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public class GIINTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.GIINType
{
    private static final long serialVersionUID = 1L;
    
    public GIINTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName GIINIDENT$0 = 
        new javax.xml.namespace.QName("", "GIINIdent");
    private static final javax.xml.namespace.QName GIINSTATUS$2 = 
        new javax.xml.namespace.QName("", "GIINStatus");
    private static final javax.xml.namespace.QName GINSTATUSDT$4 = 
        new javax.xml.namespace.QName("", "GINStatusDt");
    
    
    /**
     * Gets the "GIINIdent" element
     */
    public java.lang.String getGIINIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GIINIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "GIINIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetGIINIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(GIINIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "GIINIdent" element
     */
    public boolean isSetGIINIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GIINIDENT$0) != 0;
        }
    }
    
    /**
     * Sets the "GIINIdent" element
     */
    public void setGIINIdent(java.lang.String giinIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GIINIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GIINIDENT$0);
            }
            target.setStringValue(giinIdent);
        }
    }
    
    /**
     * Sets (as xml) the "GIINIdent" element
     */
    public void xsetGIINIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type giinIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(GIINIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().add_element_user(GIINIDENT$0);
            }
            target.set(giinIdent);
        }
    }
    
    /**
     * Unsets the "GIINIdent" element
     */
    public void unsetGIINIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GIINIDENT$0, 0);
        }
    }
    
    /**
     * Gets the "GIINStatus" element
     */
    public java.lang.String getGIINStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GIINSTATUS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "GIINStatus" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type xgetGIINStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().find_element_user(GIINSTATUS$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "GIINStatus" element
     */
    public boolean isSetGIINStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GIINSTATUS$2) != 0;
        }
    }
    
    /**
     * Sets the "GIINStatus" element
     */
    public void setGIINStatus(java.lang.String giinStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GIINSTATUS$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GIINSTATUS$2);
            }
            target.setStringValue(giinStatus);
        }
    }
    
    /**
     * Sets (as xml) the "GIINStatus" element
     */
    public void xsetGIINStatus(com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type giinStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().find_element_user(GIINSTATUS$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().add_element_user(GIINSTATUS$2);
            }
            target.set(giinStatus);
        }
    }
    
    /**
     * Unsets the "GIINStatus" element
     */
    public void unsetGIINStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GIINSTATUS$2, 0);
        }
    }
    
    /**
     * Gets the "GINStatusDt" element
     */
    public java.util.Calendar getGINStatusDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GINSTATUSDT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "GINStatusDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetGINStatusDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(GINSTATUSDT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "GINStatusDt" element
     */
    public boolean isSetGINStatusDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GINSTATUSDT$4) != 0;
        }
    }
    
    /**
     * Sets the "GINStatusDt" element
     */
    public void setGINStatusDt(java.util.Calendar ginStatusDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GINSTATUSDT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GINSTATUSDT$4);
            }
            target.setCalendarValue(ginStatusDt);
        }
    }
    
    /**
     * Sets (as xml) the "GINStatusDt" element
     */
    public void xsetGINStatusDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType ginStatusDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(GINSTATUSDT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(GINSTATUSDT$4);
            }
            target.set(ginStatusDt);
        }
    }
    
    /**
     * Unsets the "GINStatusDt" element
     */
    public void unsetGINStatusDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GINSTATUSDT$4, 0);
        }
    }
}
