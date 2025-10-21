/*
 * XML Type:  LegalIdentType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.creditrating.LegalIdentType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.creditrating.impl;
/**
 * An XML LegalIdentType(@http://www.cibeg.com/esb/financial/objects/v6.0/creditrating).
 *
 * This is a complex type.
 */
public class LegalIdentTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.creditrating.LegalIdentType
{
    private static final long serialVersionUID = 1L;
    
    public LegalIdentTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LEGALIDENTTYPE$0 = 
        new javax.xml.namespace.QName("", "LegalIdentType");
    private static final javax.xml.namespace.QName LEGALIDENTVALUE$2 = 
        new javax.xml.namespace.QName("", "LegalIdentValue");
    
    
    /**
     * Gets the "LegalIdentType" element
     */
    public java.lang.String getLegalIdentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTTYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalIdentType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.LegalSelKeysEnumType xgetLegalIdentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.LegalSelKeysEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.LegalSelKeysEnumType)get_store().find_element_user(LEGALIDENTTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "LegalIdentType" element
     */
    public void setLegalIdentType(java.lang.String legalIdentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALIDENTTYPE$0);
            }
            target.setStringValue(legalIdentType);
        }
    }
    
    /**
     * Sets (as xml) the "LegalIdentType" element
     */
    public void xsetLegalIdentType(com.cibeg.www.esb.common.v6_0.enums.LegalSelKeysEnumType legalIdentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.LegalSelKeysEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.LegalSelKeysEnumType)get_store().find_element_user(LEGALIDENTTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.LegalSelKeysEnumType)get_store().add_element_user(LEGALIDENTTYPE$0);
            }
            target.set(legalIdentType);
        }
    }
    
    /**
     * Gets the "LegalIdentValue" element
     */
    public java.lang.String getLegalIdentValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTVALUE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalIdentValue" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type xgetLegalIdentValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type)get_store().find_element_user(LEGALIDENTVALUE$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "LegalIdentValue" element
     */
    public void setLegalIdentValue(java.lang.String legalIdentValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTVALUE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALIDENTVALUE$2);
            }
            target.setStringValue(legalIdentValue);
        }
    }
    
    /**
     * Sets (as xml) the "LegalIdentValue" element
     */
    public void xsetLegalIdentValue(com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type legalIdentValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type)get_store().find_element_user(LEGALIDENTVALUE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type)get_store().add_element_user(LEGALIDENTVALUE$2);
            }
            target.set(legalIdentValue);
        }
    }
}
