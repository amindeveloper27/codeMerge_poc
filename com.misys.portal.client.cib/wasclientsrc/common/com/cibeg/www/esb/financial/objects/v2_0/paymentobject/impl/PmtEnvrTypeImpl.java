/*
 * XML Type:  PmtEnvrType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/paymentObject
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtEnvrType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.paymentobject.impl;
/**
 * An XML PmtEnvrType(@http://www.cibeg.com/esb/financial/objects/v2.0/paymentObject).
 *
 * This is a complex type.
 */
public class PmtEnvrTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtEnvrType
{
    
    public PmtEnvrTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CREATEREFIDENT$0 = 
        new javax.xml.namespace.QName("", "CreateRefIdent");
    private static final javax.xml.namespace.QName PARTYKEYS$2 = 
        new javax.xml.namespace.QName("", "PartyKeys");
    
    
    /**
     * Gets the "CreateRefIdent" element
     */
    public java.lang.String getCreateRefIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREATEREFIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CreateRefIdent" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetCreateRefIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(CREATEREFIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CreateRefIdent" element
     */
    public void setCreateRefIdent(java.lang.String createRefIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREATEREFIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CREATEREFIDENT$0);
            }
            target.setStringValue(createRefIdent);
        }
    }
    
    /**
     * Sets (as xml) the "CreateRefIdent" element
     */
    public void xsetCreateRefIdent(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type createRefIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(CREATEREFIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().add_element_user(CREATEREFIDENT$0);
            }
            target.set(createRefIdent);
        }
    }
    
    /**
     * Gets the "PartyKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PartyKeysType getPartyKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PartyKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PartyKeysType)get_store().find_element_user(PARTYKEYS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "PartyKeys" element
     */
    public void setPartyKeys(com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PartyKeysType partyKeys)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PartyKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PartyKeysType)get_store().find_element_user(PARTYKEYS$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PartyKeysType)get_store().add_element_user(PARTYKEYS$2);
            }
            target.set(partyKeys);
        }
    }
    
    /**
     * Appends and returns a new empty "PartyKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PartyKeysType addNewPartyKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PartyKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PartyKeysType)get_store().add_element_user(PARTYKEYS$2);
            return target;
        }
    }
}
