/*
 * XML Type:  PartyDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/paymentObject
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.paymentobject.PartyDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.paymentobject.impl;
/**
 * An XML PartyDataType(@http://www.cibeg.com/esb/financial/objects/v6.0/paymentObject).
 *
 * This is a complex type.
 */
public class PartyDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.paymentobject.PartyDataType
{
    private static final long serialVersionUID = 1L;
    
    public PartyDataTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ISSUEDIDENT$0 = 
        new javax.xml.namespace.QName("", "IssuedIdent");
    
    
    /**
     * Gets the "IssuedIdent" element
     */
    public java.lang.String getIssuedIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUEDIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IssuedIdent" element
     */
    public org.apache.xmlbeans.XmlString xgetIssuedIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ISSUEDIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "IssuedIdent" element
     */
    public void setIssuedIdent(java.lang.String issuedIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUEDIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSUEDIDENT$0);
            }
            target.setStringValue(issuedIdent);
        }
    }
    
    /**
     * Sets (as xml) the "IssuedIdent" element
     */
    public void xsetIssuedIdent(org.apache.xmlbeans.XmlString issuedIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ISSUEDIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ISSUEDIDENT$0);
            }
            target.set(issuedIdent);
        }
    }
}
