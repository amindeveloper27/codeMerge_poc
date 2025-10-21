/*
 * XML Type:  LoanAthType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.commontypes.impl;
/**
 * An XML LoanAthType(@http://www.cibeg.com/esb/financial/objects/v6.0/commontypes).
 *
 * This is a complex type.
 */
public class LoanAthTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType
{
    private static final long serialVersionUID = 1L;
    
    public LoanAthTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYKEYS$0 = 
        new javax.xml.namespace.QName("", "PartyKeys");
    private static final javax.xml.namespace.QName ATHSTATUS$2 = 
        new javax.xml.namespace.QName("", "AthStatus");
    
    
    /**
     * Gets the "PartyKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.PartyKeysType getPartyKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.PartyKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PartyKeysType)get_store().find_element_user(PARTYKEYS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PartyKeys" element
     */
    public boolean isSetPartyKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYKEYS$0) != 0;
        }
    }
    
    /**
     * Sets the "PartyKeys" element
     */
    public void setPartyKeys(com.cibeg.www.esb.financial.objects.v6_0.commontypes.PartyKeysType partyKeys)
    {
        generatedSetterHelperImpl(partyKeys, PARTYKEYS$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PartyKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.PartyKeysType addNewPartyKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.PartyKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PartyKeysType)get_store().add_element_user(PARTYKEYS$0);
            return target;
        }
    }
    
    /**
     * Unsets the "PartyKeys" element
     */
    public void unsetPartyKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYKEYS$0, 0);
        }
    }
    
    /**
     * Gets the "AthStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType getAthStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType)get_store().find_element_user(ATHSTATUS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AthStatus" element
     */
    public boolean isSetAthStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ATHSTATUS$2) != 0;
        }
    }
    
    /**
     * Sets the "AthStatus" element
     */
    public void setAthStatus(com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType athStatus)
    {
        generatedSetterHelperImpl(athStatus, ATHSTATUS$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AthStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType addNewAthStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType)get_store().add_element_user(ATHSTATUS$2);
            return target;
        }
    }
    
    /**
     * Unsets the "AthStatus" element
     */
    public void unsetAthStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ATHSTATUS$2, 0);
        }
    }
}
