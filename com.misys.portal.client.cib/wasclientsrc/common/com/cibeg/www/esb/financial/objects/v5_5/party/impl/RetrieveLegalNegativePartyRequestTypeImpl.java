/*
 * XML Type:  RetrieveLegalNegativePartyRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.party.RetrieveLegalNegativePartyRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.party.impl;
/**
 * An XML RetrieveLegalNegativePartyRequestType(@http://www.cibeg.com/esb/financial/objects/v5.5/party).
 *
 * This is a complex type.
 */
public class RetrieveLegalNegativePartyRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.party.RetrieveLegalNegativePartyRequestType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveLegalNegativePartyRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYNAMEAR$0 = 
        new javax.xml.namespace.QName("", "PartyNameAr");
    
    
    /**
     * Gets the "PartyNameAr" element
     */
    public java.lang.String getPartyNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYNAMEAR$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyNameAr" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type xgetPartyNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type)get_store().find_element_user(PARTYNAMEAR$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PartyNameAr" element
     */
    public void setPartyNameAr(java.lang.String partyNameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYNAMEAR$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYNAMEAR$0);
            }
            target.setStringValue(partyNameAr);
        }
    }
    
    /**
     * Sets (as xml) the "PartyNameAr" element
     */
    public void xsetPartyNameAr(com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type partyNameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type)get_store().find_element_user(PARTYNAMEAR$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type)get_store().add_element_user(PARTYNAMEAR$0);
            }
            target.set(partyNameAr);
        }
    }
}
