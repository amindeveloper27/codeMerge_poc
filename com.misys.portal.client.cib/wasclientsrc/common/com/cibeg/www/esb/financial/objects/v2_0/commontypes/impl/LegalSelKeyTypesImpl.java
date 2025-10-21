/*
 * XML Type:  LegalSelKeyTypes
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.commontypes.LegalSelKeyTypes
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.commontypes.impl;
/**
 * An XML LegalSelKeyTypes(@http://www.cibeg.com/esb/financial/objects/v2.0/commontypes).
 *
 * This is a complex type.
 */
public class LegalSelKeyTypesImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.commontypes.LegalSelKeyTypes
{
    
    public LegalSelKeyTypesImpl(org.apache.xmlbeans.SchemaType sType)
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
    public com.cibeg.www.esb.common.v2_0.enums.LegalSelKeysEnumType.Enum getLegalIdentType()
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
            return (com.cibeg.www.esb.common.v2_0.enums.LegalSelKeysEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalIdentType" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.LegalSelKeysEnumType xgetLegalIdentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.LegalSelKeysEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.LegalSelKeysEnumType)get_store().find_element_user(LEGALIDENTTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "LegalIdentType" element
     */
    public void setLegalIdentType(com.cibeg.www.esb.common.v2_0.enums.LegalSelKeysEnumType.Enum legalIdentType)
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
            target.setEnumValue(legalIdentType);
        }
    }
    
    /**
     * Sets (as xml) the "LegalIdentType" element
     */
    public void xsetLegalIdentType(com.cibeg.www.esb.common.v2_0.enums.LegalSelKeysEnumType legalIdentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.LegalSelKeysEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.LegalSelKeysEnumType)get_store().find_element_user(LEGALIDENTTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.LegalSelKeysEnumType)get_store().add_element_user(LEGALIDENTTYPE$0);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetLegalIdentValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(LEGALIDENTVALUE$2, 0);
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
    public void xsetLegalIdentValue(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type legalIdentValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(LEGALIDENTVALUE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().add_element_user(LEGALIDENTVALUE$2);
            }
            target.set(legalIdentValue);
        }
    }
}
