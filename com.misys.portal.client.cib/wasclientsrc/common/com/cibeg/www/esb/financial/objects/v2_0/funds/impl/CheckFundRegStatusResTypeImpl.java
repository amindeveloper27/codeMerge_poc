/*
 * XML Type:  CheckFundRegStatusResType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/Funds
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.funds.CheckFundRegStatusResType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.funds.impl;
/**
 * An XML CheckFundRegStatusResType(@http://www.cibeg.com/esb/financial/objects/v2.0/Funds).
 *
 * This is a complex type.
 */
public class CheckFundRegStatusResTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.funds.CheckFundRegStatusResType
{
    
    public CheckFundRegStatusResTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYIDENT$0 = 
        new javax.xml.namespace.QName("", "PartyIdent");
    private static final javax.xml.namespace.QName STATUSREC$2 = 
        new javax.xml.namespace.QName("", "StatusRec");
    
    
    /**
     * Gets the "PartyIdent" element
     */
    public java.lang.String getPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.PartyIdentType xgetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.PartyIdentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PartyIdentType)get_store().find_element_user(PARTYIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PartyIdent" element
     */
    public void setPartyIdent(java.lang.String partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYIDENT$0);
            }
            target.setStringValue(partyIdent);
        }
    }
    
    /**
     * Sets (as xml) the "PartyIdent" element
     */
    public void xsetPartyIdent(com.cibeg.www.esb.financial.objects.v2_0.commontypes.PartyIdentType partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.PartyIdentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PartyIdentType)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PartyIdentType)get_store().add_element_user(PARTYIDENT$0);
            }
            target.set(partyIdent);
        }
    }
    
    /**
     * Gets the "StatusRec" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType getStatusRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType)get_store().find_element_user(STATUSREC$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "StatusRec" element
     */
    public boolean isSetStatusRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATUSREC$2) != 0;
        }
    }
    
    /**
     * Sets the "StatusRec" element
     */
    public void setStatusRec(com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType statusRec)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType)get_store().find_element_user(STATUSREC$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType)get_store().add_element_user(STATUSREC$2);
            }
            target.set(statusRec);
        }
    }
    
    /**
     * Appends and returns a new empty "StatusRec" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType addNewStatusRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType)get_store().add_element_user(STATUSREC$2);
            return target;
        }
    }
    
    /**
     * Unsets the "StatusRec" element
     */
    public void unsetStatusRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATUSREC$2, 0);
        }
    }
}
