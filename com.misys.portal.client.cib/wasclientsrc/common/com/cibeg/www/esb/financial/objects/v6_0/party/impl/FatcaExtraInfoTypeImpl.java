/*
 * XML Type:  FatcaExtraInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.FatcaExtraInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML FatcaExtraInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class FatcaExtraInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.FatcaExtraInfoType
{
    private static final long serialVersionUID = 1L;
    
    public FatcaExtraInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SIGNATORY$0 = 
        new javax.xml.namespace.QName("", "signatory");
    
    
    /**
     * Gets the "signatory" element
     */
    public boolean getSignatory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SIGNATORY$0, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "signatory" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetSignatory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SIGNATORY$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "signatory" element
     */
    public boolean isSetSignatory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SIGNATORY$0) != 0;
        }
    }
    
    /**
     * Sets the "signatory" element
     */
    public void setSignatory(boolean signatory)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SIGNATORY$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SIGNATORY$0);
            }
            target.setBooleanValue(signatory);
        }
    }
    
    /**
     * Sets (as xml) the "signatory" element
     */
    public void xsetSignatory(org.apache.xmlbeans.XmlBoolean signatory)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SIGNATORY$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(SIGNATORY$0);
            }
            target.set(signatory);
        }
    }
    
    /**
     * Unsets the "signatory" element
     */
    public void unsetSignatory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SIGNATORY$0, 0);
        }
    }
}
