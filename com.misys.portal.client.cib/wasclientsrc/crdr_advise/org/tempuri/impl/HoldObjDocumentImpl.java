/*
 * An XML document type.
 * Localname: holdObj
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.HoldObjDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one holdObj(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class HoldObjDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.HoldObjDocument
{
    private static final long serialVersionUID = 1L;
    
    public HoldObjDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName HOLDOBJ$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "holdObj");
    
    
    /**
     * Gets the "holdObj" element
     */
    public org.tempuri.HoldObj getHoldObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldObj target = null;
            target = (org.tempuri.HoldObj)get_store().find_element_user(HOLDOBJ$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Tests for nil "holdObj" element
     */
    public boolean isNilHoldObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldObj target = null;
            target = (org.tempuri.HoldObj)get_store().find_element_user(HOLDOBJ$0, 0);
            if (target == null) return false;
            return target.isNil();
        }
    }
    
    /**
     * Sets the "holdObj" element
     */
    public void setHoldObj(org.tempuri.HoldObj holdObj)
    {
        generatedSetterHelperImpl(holdObj, HOLDOBJ$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "holdObj" element
     */
    public org.tempuri.HoldObj addNewHoldObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldObj target = null;
            target = (org.tempuri.HoldObj)get_store().add_element_user(HOLDOBJ$0);
            return target;
        }
    }
    
    /**
     * Nils the "holdObj" element
     */
    public void setNilHoldObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldObj target = null;
            target = (org.tempuri.HoldObj)get_store().find_element_user(HOLDOBJ$0, 0);
            if (target == null)
            {
                target = (org.tempuri.HoldObj)get_store().add_element_user(HOLDOBJ$0);
            }
            target.setNil();
        }
    }
}
