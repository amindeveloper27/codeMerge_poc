/*
 * An XML document type.
 * Localname: ReleaseholdObj
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.ReleaseholdObjDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one ReleaseholdObj(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class ReleaseholdObjDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.ReleaseholdObjDocument
{
    private static final long serialVersionUID = 1L;
    
    public ReleaseholdObjDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RELEASEHOLDOBJ$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "ReleaseholdObj");
    
    
    /**
     * Gets the "ReleaseholdObj" element
     */
    public org.tempuri.ReleaseholdObj getReleaseholdObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.ReleaseholdObj target = null;
            target = (org.tempuri.ReleaseholdObj)get_store().find_element_user(RELEASEHOLDOBJ$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Tests for nil "ReleaseholdObj" element
     */
    public boolean isNilReleaseholdObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.ReleaseholdObj target = null;
            target = (org.tempuri.ReleaseholdObj)get_store().find_element_user(RELEASEHOLDOBJ$0, 0);
            if (target == null) return false;
            return target.isNil();
        }
    }
    
    /**
     * Sets the "ReleaseholdObj" element
     */
    public void setReleaseholdObj(org.tempuri.ReleaseholdObj releaseholdObj)
    {
        generatedSetterHelperImpl(releaseholdObj, RELEASEHOLDOBJ$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ReleaseholdObj" element
     */
    public org.tempuri.ReleaseholdObj addNewReleaseholdObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.ReleaseholdObj target = null;
            target = (org.tempuri.ReleaseholdObj)get_store().add_element_user(RELEASEHOLDOBJ$0);
            return target;
        }
    }
    
    /**
     * Nils the "ReleaseholdObj" element
     */
    public void setNilReleaseholdObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.ReleaseholdObj target = null;
            target = (org.tempuri.ReleaseholdObj)get_store().find_element_user(RELEASEHOLDOBJ$0, 0);
            if (target == null)
            {
                target = (org.tempuri.ReleaseholdObj)get_store().add_element_user(RELEASEHOLDOBJ$0);
            }
            target.setNil();
        }
    }
}
