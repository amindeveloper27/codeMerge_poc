/*
 * XML Type:  PartySignatureResultType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.party.PartySignatureResultType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.party.impl;
/**
 * An XML PartySignatureResultType(@http://www.cibeg.com/esb/financial/objects/v2.0/party).
 *
 * This is a complex type.
 */
public class PartySignatureResultTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.party.PartySignatureResultType
{
    
    public PartySignatureResultTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYSIGNATURE$0 = 
        new javax.xml.namespace.QName("", "PartySignature");
    
    
    /**
     * Gets the "PartySignature" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.PartySignatureListType getPartySignature()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PartySignatureListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PartySignatureListType)get_store().find_element_user(PARTYSIGNATURE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "PartySignature" element
     */
    public void setPartySignature(com.cibeg.www.esb.financial.objects.v2_0.party.PartySignatureListType partySignature)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PartySignatureListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PartySignatureListType)get_store().find_element_user(PARTYSIGNATURE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.party.PartySignatureListType)get_store().add_element_user(PARTYSIGNATURE$0);
            }
            target.set(partySignature);
        }
    }
    
    /**
     * Appends and returns a new empty "PartySignature" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.PartySignatureListType addNewPartySignature()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PartySignatureListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PartySignatureListType)get_store().add_element_user(PARTYSIGNATURE$0);
            return target;
        }
    }
}
