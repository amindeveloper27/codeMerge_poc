/*
 * XML Type:  RelationExtraInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party.impl;
/**
 * An XML RelationExtraInfoType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public class RelationExtraInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType
{
    private static final long serialVersionUID = 1L;
    
    public RelationExtraInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DELIVERYOPTION$0 = 
        new javax.xml.namespace.QName("", "DeliveryOption");
    private static final javax.xml.namespace.QName PARTYROLE$2 = 
        new javax.xml.namespace.QName("", "PartyRole");
    private static final javax.xml.namespace.QName PARTYROLEINFO$4 = 
        new javax.xml.namespace.QName("", "PartyRoleInfo");
    private static final javax.xml.namespace.QName PARTYROLEREMARKS$6 = 
        new javax.xml.namespace.QName("", "PartyRoleRemarks");
    
    
    /**
     * Gets the "DeliveryOption" element
     */
    public java.lang.String getDeliveryOption()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYOPTION$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DeliveryOption" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type xgetDeliveryOption()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type)get_store().find_element_user(DELIVERYOPTION$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "DeliveryOption" element
     */
    public boolean isSetDeliveryOption()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DELIVERYOPTION$0) != 0;
        }
    }
    
    /**
     * Sets the "DeliveryOption" element
     */
    public void setDeliveryOption(java.lang.String deliveryOption)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYOPTION$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DELIVERYOPTION$0);
            }
            target.setStringValue(deliveryOption);
        }
    }
    
    /**
     * Sets (as xml) the "DeliveryOption" element
     */
    public void xsetDeliveryOption(com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type deliveryOption)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type)get_store().find_element_user(DELIVERYOPTION$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type)get_store().add_element_user(DELIVERYOPTION$0);
            }
            target.set(deliveryOption);
        }
    }
    
    /**
     * Unsets the "DeliveryOption" element
     */
    public void unsetDeliveryOption()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DELIVERYOPTION$0, 0);
        }
    }
    
    /**
     * Gets the "PartyRole" element
     */
    public java.lang.String getPartyRole()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYROLE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyRole" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetPartyRole()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(PARTYROLE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyRole" element
     */
    public boolean isSetPartyRole()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYROLE$2) != 0;
        }
    }
    
    /**
     * Sets the "PartyRole" element
     */
    public void setPartyRole(java.lang.String partyRole)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYROLE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYROLE$2);
            }
            target.setStringValue(partyRole);
        }
    }
    
    /**
     * Sets (as xml) the "PartyRole" element
     */
    public void xsetPartyRole(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type partyRole)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(PARTYROLE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().add_element_user(PARTYROLE$2);
            }
            target.set(partyRole);
        }
    }
    
    /**
     * Unsets the "PartyRole" element
     */
    public void unsetPartyRole()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYROLE$2, 0);
        }
    }
    
    /**
     * Gets the "PartyRoleInfo" element
     */
    public java.lang.String getPartyRoleInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYROLEINFO$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyRoleInfo" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetPartyRoleInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(PARTYROLEINFO$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyRoleInfo" element
     */
    public boolean isSetPartyRoleInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYROLEINFO$4) != 0;
        }
    }
    
    /**
     * Sets the "PartyRoleInfo" element
     */
    public void setPartyRoleInfo(java.lang.String partyRoleInfo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYROLEINFO$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYROLEINFO$4);
            }
            target.setStringValue(partyRoleInfo);
        }
    }
    
    /**
     * Sets (as xml) the "PartyRoleInfo" element
     */
    public void xsetPartyRoleInfo(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type partyRoleInfo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(PARTYROLEINFO$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(PARTYROLEINFO$4);
            }
            target.set(partyRoleInfo);
        }
    }
    
    /**
     * Unsets the "PartyRoleInfo" element
     */
    public void unsetPartyRoleInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYROLEINFO$4, 0);
        }
    }
    
    /**
     * Gets the "PartyRoleRemarks" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.loans.PartyRemarksType getPartyRoleRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.loans.PartyRemarksType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.loans.PartyRemarksType)get_store().find_element_user(PARTYROLEREMARKS$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PartyRoleRemarks" element
     */
    public boolean isSetPartyRoleRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYROLEREMARKS$6) != 0;
        }
    }
    
    /**
     * Sets the "PartyRoleRemarks" element
     */
    public void setPartyRoleRemarks(com.cibeg.www.esb.financial.objects.v7_0.loans.PartyRemarksType partyRoleRemarks)
    {
        generatedSetterHelperImpl(partyRoleRemarks, PARTYROLEREMARKS$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PartyRoleRemarks" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.loans.PartyRemarksType addNewPartyRoleRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.loans.PartyRemarksType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.loans.PartyRemarksType)get_store().add_element_user(PARTYROLEREMARKS$6);
            return target;
        }
    }
    
    /**
     * Unsets the "PartyRoleRemarks" element
     */
    public void unsetPartyRoleRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYROLEREMARKS$6, 0);
        }
    }
}
