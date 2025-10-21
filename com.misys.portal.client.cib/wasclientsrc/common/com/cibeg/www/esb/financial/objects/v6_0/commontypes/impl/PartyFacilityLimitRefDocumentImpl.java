/*
 * An XML document type.
 * Localname: PartyFacilityLimitRef
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.commontypes.PartyFacilityLimitRefDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.commontypes.impl;
/**
 * A document containing one PartyFacilityLimitRef(@http://www.cibeg.com/esb/financial/objects/v6.0/commontypes) element.
 *
 * This is a complex type.
 */
public class PartyFacilityLimitRefDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.commontypes.PartyFacilityLimitRefDocument
{
    private static final long serialVersionUID = 1L;
    
    public PartyFacilityLimitRefDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYFACILITYLIMITREF$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/commontypes", "PartyFacilityLimitRef");
    
    
    /**
     * Gets the "PartyFacilityLimitRef" element
     */
    public java.lang.String getPartyFacilityLimitRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYFACILITYLIMITREF$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyFacilityLimitRef" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C8Type xgetPartyFacilityLimitRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C8Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C8Type)get_store().find_element_user(PARTYFACILITYLIMITREF$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PartyFacilityLimitRef" element
     */
    public void setPartyFacilityLimitRef(java.lang.String partyFacilityLimitRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYFACILITYLIMITREF$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYFACILITYLIMITREF$0);
            }
            target.setStringValue(partyFacilityLimitRef);
        }
    }
    
    /**
     * Sets (as xml) the "PartyFacilityLimitRef" element
     */
    public void xsetPartyFacilityLimitRef(com.cibeg.www.esb.common.v6_0.simpletypes.C8Type partyFacilityLimitRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C8Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C8Type)get_store().find_element_user(PARTYFACILITYLIMITREF$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C8Type)get_store().add_element_user(PARTYFACILITYLIMITREF$0);
            }
            target.set(partyFacilityLimitRef);
        }
    }
}
