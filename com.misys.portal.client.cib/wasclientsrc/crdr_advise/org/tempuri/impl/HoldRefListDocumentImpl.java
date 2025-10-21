/*
 * An XML document type.
 * Localname: holdRefList
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.HoldRefListDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one holdRefList(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class HoldRefListDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.HoldRefListDocument
{
    private static final long serialVersionUID = 1L;
    
    public HoldRefListDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName HOLDREFLIST$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "holdRefList");
    
    
    /**
     * Gets the "holdRefList" element
     */
    public org.tempuri.HoldRefList getHoldRefList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldRefList target = null;
            target = (org.tempuri.HoldRefList)get_store().find_element_user(HOLDREFLIST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Tests for nil "holdRefList" element
     */
    public boolean isNilHoldRefList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldRefList target = null;
            target = (org.tempuri.HoldRefList)get_store().find_element_user(HOLDREFLIST$0, 0);
            if (target == null) return false;
            return target.isNil();
        }
    }
    
    /**
     * Sets the "holdRefList" element
     */
    public void setHoldRefList(org.tempuri.HoldRefList holdRefList)
    {
        generatedSetterHelperImpl(holdRefList, HOLDREFLIST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "holdRefList" element
     */
    public org.tempuri.HoldRefList addNewHoldRefList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldRefList target = null;
            target = (org.tempuri.HoldRefList)get_store().add_element_user(HOLDREFLIST$0);
            return target;
        }
    }
    
    /**
     * Nils the "holdRefList" element
     */
    public void setNilHoldRefList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldRefList target = null;
            target = (org.tempuri.HoldRefList)get_store().find_element_user(HOLDREFLIST$0, 0);
            if (target == null)
            {
                target = (org.tempuri.HoldRefList)get_store().add_element_user(HOLDREFLIST$0);
            }
            target.setNil();
        }
    }
}
