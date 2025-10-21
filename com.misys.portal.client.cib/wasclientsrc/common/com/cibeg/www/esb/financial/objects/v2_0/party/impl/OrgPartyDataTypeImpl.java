/*
 * XML Type:  OrgPartyDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.party.impl;
/**
 * An XML OrgPartyDataType(@http://www.cibeg.com/esb/financial/objects/v2.0/party).
 *
 * This is a complex type.
 */
public class OrgPartyDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType
{
    
    public OrgPartyDataTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ORGREGNO$0 = 
        new javax.xml.namespace.QName("", "OrgRegNo");
    private static final javax.xml.namespace.QName ORGREGISSUEDT$2 = 
        new javax.xml.namespace.QName("", "OrgRegIssueDt");
    private static final javax.xml.namespace.QName ORGREGEXPDT$4 = 
        new javax.xml.namespace.QName("", "OrgRegExpDt");
    
    
    /**
     * Gets the "OrgRegNo" element
     */
    public java.lang.String getOrgRegNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORGREGNO$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OrgRegNo" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C20Type xgetOrgRegNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C20Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C20Type)get_store().find_element_user(ORGREGNO$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "OrgRegNo" element
     */
    public boolean isSetOrgRegNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORGREGNO$0) != 0;
        }
    }
    
    /**
     * Sets the "OrgRegNo" element
     */
    public void setOrgRegNo(java.lang.String orgRegNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORGREGNO$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORGREGNO$0);
            }
            target.setStringValue(orgRegNo);
        }
    }
    
    /**
     * Sets (as xml) the "OrgRegNo" element
     */
    public void xsetOrgRegNo(com.cibeg.www.esb.common.v2_0.simpletypes.C20Type orgRegNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C20Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C20Type)get_store().find_element_user(ORGREGNO$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C20Type)get_store().add_element_user(ORGREGNO$0);
            }
            target.set(orgRegNo);
        }
    }
    
    /**
     * Unsets the "OrgRegNo" element
     */
    public void unsetOrgRegNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORGREGNO$0, 0);
        }
    }
    
    /**
     * Gets the "OrgRegIssueDt" element
     */
    public java.lang.String getOrgRegIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORGREGISSUEDT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OrgRegIssueDt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType xgetOrgRegIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType)get_store().find_element_user(ORGREGISSUEDT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "OrgRegIssueDt" element
     */
    public boolean isSetOrgRegIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORGREGISSUEDT$2) != 0;
        }
    }
    
    /**
     * Sets the "OrgRegIssueDt" element
     */
    public void setOrgRegIssueDt(java.lang.String orgRegIssueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORGREGISSUEDT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORGREGISSUEDT$2);
            }
            target.setStringValue(orgRegIssueDt);
        }
    }
    
    /**
     * Sets (as xml) the "OrgRegIssueDt" element
     */
    public void xsetOrgRegIssueDt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType orgRegIssueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType)get_store().find_element_user(ORGREGISSUEDT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType)get_store().add_element_user(ORGREGISSUEDT$2);
            }
            target.set(orgRegIssueDt);
        }
    }
    
    /**
     * Unsets the "OrgRegIssueDt" element
     */
    public void unsetOrgRegIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORGREGISSUEDT$2, 0);
        }
    }
    
    /**
     * Gets the "OrgRegExpDt" element
     */
    public java.lang.String getOrgRegExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORGREGEXPDT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OrgRegExpDt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType xgetOrgRegExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType)get_store().find_element_user(ORGREGEXPDT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "OrgRegExpDt" element
     */
    public boolean isSetOrgRegExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORGREGEXPDT$4) != 0;
        }
    }
    
    /**
     * Sets the "OrgRegExpDt" element
     */
    public void setOrgRegExpDt(java.lang.String orgRegExpDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORGREGEXPDT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORGREGEXPDT$4);
            }
            target.setStringValue(orgRegExpDt);
        }
    }
    
    /**
     * Sets (as xml) the "OrgRegExpDt" element
     */
    public void xsetOrgRegExpDt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType orgRegExpDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType)get_store().find_element_user(ORGREGEXPDT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType)get_store().add_element_user(ORGREGEXPDT$4);
            }
            target.set(orgRegExpDt);
        }
    }
    
    /**
     * Unsets the "OrgRegExpDt" element
     */
    public void unsetOrgRegExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORGREGEXPDT$4, 0);
        }
    }
}
