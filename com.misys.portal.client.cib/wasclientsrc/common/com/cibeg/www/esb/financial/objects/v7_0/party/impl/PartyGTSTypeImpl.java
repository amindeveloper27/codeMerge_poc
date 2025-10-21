/*
 * XML Type:  PartyGTSType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.PartyGTSType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party.impl;
/**
 * An XML PartyGTSType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public class PartyGTSTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.PartyGTSType
{
    private static final long serialVersionUID = 1L;
    
    public PartyGTSTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYGTSID$0 = 
        new javax.xml.namespace.QName("", "PartyGTSId");
    private static final javax.xml.namespace.QName PARTYGTSDESC$2 = 
        new javax.xml.namespace.QName("", "PartyGTSDesc");
    
    
    /**
     * Gets the "PartyGTSId" element
     */
    public java.lang.String getPartyGTSId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYGTSID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyGTSId" element
     */
    public org.apache.xmlbeans.XmlString xgetPartyGTSId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYGTSID$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyGTSId" element
     */
    public boolean isSetPartyGTSId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYGTSID$0) != 0;
        }
    }
    
    /**
     * Sets the "PartyGTSId" element
     */
    public void setPartyGTSId(java.lang.String partyGTSId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYGTSID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYGTSID$0);
            }
            target.setStringValue(partyGTSId);
        }
    }
    
    /**
     * Sets (as xml) the "PartyGTSId" element
     */
    public void xsetPartyGTSId(org.apache.xmlbeans.XmlString partyGTSId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYGTSID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PARTYGTSID$0);
            }
            target.set(partyGTSId);
        }
    }
    
    /**
     * Unsets the "PartyGTSId" element
     */
    public void unsetPartyGTSId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYGTSID$0, 0);
        }
    }
    
    /**
     * Gets the "PartyGTSDesc" element
     */
    public java.lang.String getPartyGTSDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYGTSDESC$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyGTSDesc" element
     */
    public org.apache.xmlbeans.XmlString xgetPartyGTSDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYGTSDESC$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyGTSDesc" element
     */
    public boolean isSetPartyGTSDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYGTSDESC$2) != 0;
        }
    }
    
    /**
     * Sets the "PartyGTSDesc" element
     */
    public void setPartyGTSDesc(java.lang.String partyGTSDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYGTSDESC$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYGTSDESC$2);
            }
            target.setStringValue(partyGTSDesc);
        }
    }
    
    /**
     * Sets (as xml) the "PartyGTSDesc" element
     */
    public void xsetPartyGTSDesc(org.apache.xmlbeans.XmlString partyGTSDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYGTSDESC$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PARTYGTSDESC$2);
            }
            target.set(partyGTSDesc);
        }
    }
    
    /**
     * Unsets the "PartyGTSDesc" element
     */
    public void unsetPartyGTSDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYGTSDESC$2, 0);
        }
    }
}
