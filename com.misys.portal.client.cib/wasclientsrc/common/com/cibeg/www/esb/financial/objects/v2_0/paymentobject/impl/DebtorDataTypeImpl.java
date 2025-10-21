/*
 * XML Type:  DebtorDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/paymentObject
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.paymentobject.DebtorDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.paymentobject.impl;
/**
 * An XML DebtorDataType(@http://www.cibeg.com/esb/financial/objects/v2.0/paymentObject).
 *
 * This is a complex type.
 */
public class DebtorDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.paymentobject.DebtorDataType
{
    
    public DebtorDataTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYDATA$0 = 
        new javax.xml.namespace.QName("", "PartyData");
    
    
    /**
     * Gets the "PartyData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PartyDataType getPartyData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PartyDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PartyDataType)get_store().find_element_user(PARTYDATA$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "PartyData" element
     */
    public void setPartyData(com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PartyDataType partyData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PartyDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PartyDataType)get_store().find_element_user(PARTYDATA$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PartyDataType)get_store().add_element_user(PARTYDATA$0);
            }
            target.set(partyData);
        }
    }
    
    /**
     * Appends and returns a new empty "PartyData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PartyDataType addNewPartyData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PartyDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PartyDataType)get_store().add_element_user(PARTYDATA$0);
            return target;
        }
    }
}
