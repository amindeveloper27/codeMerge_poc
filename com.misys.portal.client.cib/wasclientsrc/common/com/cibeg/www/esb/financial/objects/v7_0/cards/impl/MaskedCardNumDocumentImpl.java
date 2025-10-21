/*
 * An XML document type.
 * Localname: MaskedCardNum
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.MaskedCardNumDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * A document containing one MaskedCardNum(@http://www.cibeg.com/esb/financial/objects/v7.0/cards) element.
 *
 * This is a complex type.
 */
public class MaskedCardNumDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.MaskedCardNumDocument
{
    private static final long serialVersionUID = 1L;
    
    public MaskedCardNumDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName MASKEDCARDNUM$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v7.0/cards", "MaskedCardNum");
    
    
    /**
     * Gets the "MaskedCardNum" element
     */
    public java.lang.String getMaskedCardNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MASKEDCARDNUM$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MaskedCardNum" element
     */
    public org.apache.xmlbeans.XmlString xgetMaskedCardNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MASKEDCARDNUM$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "MaskedCardNum" element
     */
    public void setMaskedCardNum(java.lang.String maskedCardNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MASKEDCARDNUM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MASKEDCARDNUM$0);
            }
            target.setStringValue(maskedCardNum);
        }
    }
    
    /**
     * Sets (as xml) the "MaskedCardNum" element
     */
    public void xsetMaskedCardNum(org.apache.xmlbeans.XmlString maskedCardNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MASKEDCARDNUM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MASKEDCARDNUM$0);
            }
            target.set(maskedCardNum);
        }
    }
}
