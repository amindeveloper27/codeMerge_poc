/*
 * An XML document type.
 * Localname: updateFtObj
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.UpdateFtObjDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one updateFtObj(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class UpdateFtObjDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.UpdateFtObjDocument
{
    private static final long serialVersionUID = 1L;
    
    public UpdateFtObjDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName UPDATEFTOBJ$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "updateFtObj");
    
    
    /**
     * Gets the "updateFtObj" element
     */
    public org.tempuri.UpdateFtObj getUpdateFtObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.UpdateFtObj target = null;
            target = (org.tempuri.UpdateFtObj)get_store().find_element_user(UPDATEFTOBJ$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Tests for nil "updateFtObj" element
     */
    public boolean isNilUpdateFtObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.UpdateFtObj target = null;
            target = (org.tempuri.UpdateFtObj)get_store().find_element_user(UPDATEFTOBJ$0, 0);
            if (target == null) return false;
            return target.isNil();
        }
    }
    
    /**
     * Sets the "updateFtObj" element
     */
    public void setUpdateFtObj(org.tempuri.UpdateFtObj updateFtObj)
    {
        generatedSetterHelperImpl(updateFtObj, UPDATEFTOBJ$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "updateFtObj" element
     */
    public org.tempuri.UpdateFtObj addNewUpdateFtObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.UpdateFtObj target = null;
            target = (org.tempuri.UpdateFtObj)get_store().add_element_user(UPDATEFTOBJ$0);
            return target;
        }
    }
    
    /**
     * Nils the "updateFtObj" element
     */
    public void setNilUpdateFtObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.UpdateFtObj target = null;
            target = (org.tempuri.UpdateFtObj)get_store().find_element_user(UPDATEFTOBJ$0, 0);
            if (target == null)
            {
                target = (org.tempuri.UpdateFtObj)get_store().add_element_user(UPDATEFTOBJ$0);
            }
            target.setNil();
        }
    }
}
