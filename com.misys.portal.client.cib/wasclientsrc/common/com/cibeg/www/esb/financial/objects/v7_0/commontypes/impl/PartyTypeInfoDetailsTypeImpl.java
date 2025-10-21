/*
 * XML Type:  PartyTypeInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.commontypes.PartyTypeInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.commontypes.impl;
/**
 * An XML PartyTypeInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v7.0/commontypes).
 *
 * This is a complex type.
 */
public class PartyTypeInfoDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.commontypes.PartyTypeInfoDetailsType
{
    private static final long serialVersionUID = 1L;
    
    public PartyTypeInfoDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYTYPECODE$0 = 
        new javax.xml.namespace.QName("", "PartyTypeCode");
    private static final javax.xml.namespace.QName PARTYQUALIFIER$2 = 
        new javax.xml.namespace.QName("", "PartyQualifier");
    private static final javax.xml.namespace.QName LIMITCHECKIND$4 = 
        new javax.xml.namespace.QName("", "LimitCheckInd");
    private static final javax.xml.namespace.QName DESC$6 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v7.0/commontypes", "Desc");
    
    
    /**
     * Gets the "PartyTypeCode" element
     */
    public java.lang.String getPartyTypeCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYTYPECODE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyTypeCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC13Type xgetPartyTypeCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC13Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC13Type)get_store().find_element_user(PARTYTYPECODE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PartyTypeCode" element
     */
    public void setPartyTypeCode(java.lang.String partyTypeCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYTYPECODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYTYPECODE$0);
            }
            target.setStringValue(partyTypeCode);
        }
    }
    
    /**
     * Sets (as xml) the "PartyTypeCode" element
     */
    public void xsetPartyTypeCode(com.cibeg.www.esb.common.v7_0.simpletypes.NC13Type partyTypeCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC13Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC13Type)get_store().find_element_user(PARTYTYPECODE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC13Type)get_store().add_element_user(PARTYTYPECODE$0);
            }
            target.set(partyTypeCode);
        }
    }
    
    /**
     * Gets the "PartyQualifier" element
     */
    public java.lang.String getPartyQualifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYQUALIFIER$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyQualifier" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC13Type xgetPartyQualifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC13Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC13Type)get_store().find_element_user(PARTYQUALIFIER$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyQualifier" element
     */
    public boolean isSetPartyQualifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYQUALIFIER$2) != 0;
        }
    }
    
    /**
     * Sets the "PartyQualifier" element
     */
    public void setPartyQualifier(java.lang.String partyQualifier)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYQUALIFIER$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYQUALIFIER$2);
            }
            target.setStringValue(partyQualifier);
        }
    }
    
    /**
     * Sets (as xml) the "PartyQualifier" element
     */
    public void xsetPartyQualifier(com.cibeg.www.esb.common.v7_0.simpletypes.NC13Type partyQualifier)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC13Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC13Type)get_store().find_element_user(PARTYQUALIFIER$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC13Type)get_store().add_element_user(PARTYQUALIFIER$2);
            }
            target.set(partyQualifier);
        }
    }
    
    /**
     * Unsets the "PartyQualifier" element
     */
    public void unsetPartyQualifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYQUALIFIER$2, 0);
        }
    }
    
    /**
     * Gets the "LimitCheckInd" element
     */
    public boolean getLimitCheckInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIMITCHECKIND$4, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "LimitCheckInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetLimitCheckInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(LIMITCHECKIND$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "LimitCheckInd" element
     */
    public boolean isSetLimitCheckInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LIMITCHECKIND$4) != 0;
        }
    }
    
    /**
     * Sets the "LimitCheckInd" element
     */
    public void setLimitCheckInd(boolean limitCheckInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIMITCHECKIND$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LIMITCHECKIND$4);
            }
            target.setBooleanValue(limitCheckInd);
        }
    }
    
    /**
     * Sets (as xml) the "LimitCheckInd" element
     */
    public void xsetLimitCheckInd(org.apache.xmlbeans.XmlBoolean limitCheckInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(LIMITCHECKIND$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(LIMITCHECKIND$4);
            }
            target.set(limitCheckInd);
        }
    }
    
    /**
     * Unsets the "LimitCheckInd" element
     */
    public void unsetLimitCheckInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LIMITCHECKIND$4, 0);
        }
    }
    
    /**
     * Gets the "Desc" element
     */
    public java.lang.String getDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Desc" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(DESC$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "Desc" element
     */
    public boolean isSetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DESC$6) != 0;
        }
    }
    
    /**
     * Sets the "Desc" element
     */
    public void setDesc(java.lang.String desc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DESC$6);
            }
            target.setStringValue(desc);
        }
    }
    
    /**
     * Sets (as xml) the "Desc" element
     */
    public void xsetDesc(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type desc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(DESC$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().add_element_user(DESC$6);
            }
            target.set(desc);
        }
    }
    
    /**
     * Unsets the "Desc" element
     */
    public void unsetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DESC$6, 0);
        }
    }
}
