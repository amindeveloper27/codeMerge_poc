/*
 * XML Type:  RetrieveLegalNegativePartyResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.RetrieveLegalNegativePartyResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML RetrieveLegalNegativePartyResponseType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class RetrieveLegalNegativePartyResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.RetrieveLegalNegativePartyResponseType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveLegalNegativePartyResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETURNREC$0 = 
        new javax.xml.namespace.QName("", "ReturnRec");
    private static final javax.xml.namespace.QName PARTYNAME$2 = 
        new javax.xml.namespace.QName("", "PartyName");
    private static final javax.xml.namespace.QName DESC$4 = 
        new javax.xml.namespace.QName("", "Desc");
    
    
    /**
     * Gets the "ReturnRec" element
     */
    public java.lang.String getReturnRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETURNREC$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReturnRec" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type xgetReturnRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type)get_store().find_element_user(RETURNREC$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ReturnRec" element
     */
    public void setReturnRec(java.lang.String returnRec)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETURNREC$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RETURNREC$0);
            }
            target.setStringValue(returnRec);
        }
    }
    
    /**
     * Sets (as xml) the "ReturnRec" element
     */
    public void xsetReturnRec(com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type returnRec)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type)get_store().find_element_user(RETURNREC$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type)get_store().add_element_user(RETURNREC$0);
            }
            target.set(returnRec);
        }
    }
    
    /**
     * Gets the "PartyName" element
     */
    public java.lang.String getPartyName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYNAME$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyName" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type xgetPartyName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(PARTYNAME$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PartyName" element
     */
    public void setPartyName(java.lang.String partyName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYNAME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYNAME$2);
            }
            target.setStringValue(partyName);
        }
    }
    
    /**
     * Sets (as xml) the "PartyName" element
     */
    public void xsetPartyName(com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type partyName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(PARTYNAME$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().add_element_user(PARTYNAME$2);
            }
            target.set(partyName);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$4, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type xgetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().find_element_user(DESC$4, 0);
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
            return get_store().count_elements(DESC$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DESC$4);
            }
            target.setStringValue(desc);
        }
    }
    
    /**
     * Sets (as xml) the "Desc" element
     */
    public void xsetDesc(com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type desc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().find_element_user(DESC$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC255Type)get_store().add_element_user(DESC$4);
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
            get_store().remove_element(DESC$4, 0);
        }
    }
}
