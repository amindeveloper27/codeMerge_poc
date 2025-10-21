/*
 * An XML document type.
 * Localname: adviseDetailsObj
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.AdviseDetailsObjDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one adviseDetailsObj(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class AdviseDetailsObjDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.AdviseDetailsObjDocument
{
    private static final long serialVersionUID = 1L;
    
    public AdviseDetailsObjDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ADVISEDETAILSOBJ$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "adviseDetailsObj");
    
    
    /**
     * Gets the "adviseDetailsObj" element
     */
    public org.tempuri.AdviseDetailsObj getAdviseDetailsObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.AdviseDetailsObj target = null;
            target = (org.tempuri.AdviseDetailsObj)get_store().find_element_user(ADVISEDETAILSOBJ$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Tests for nil "adviseDetailsObj" element
     */
    public boolean isNilAdviseDetailsObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.AdviseDetailsObj target = null;
            target = (org.tempuri.AdviseDetailsObj)get_store().find_element_user(ADVISEDETAILSOBJ$0, 0);
            if (target == null) return false;
            return target.isNil();
        }
    }
    
    /**
     * Sets the "adviseDetailsObj" element
     */
    public void setAdviseDetailsObj(org.tempuri.AdviseDetailsObj adviseDetailsObj)
    {
        generatedSetterHelperImpl(adviseDetailsObj, ADVISEDETAILSOBJ$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "adviseDetailsObj" element
     */
    public org.tempuri.AdviseDetailsObj addNewAdviseDetailsObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.AdviseDetailsObj target = null;
            target = (org.tempuri.AdviseDetailsObj)get_store().add_element_user(ADVISEDETAILSOBJ$0);
            return target;
        }
    }
    
    /**
     * Nils the "adviseDetailsObj" element
     */
    public void setNilAdviseDetailsObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.AdviseDetailsObj target = null;
            target = (org.tempuri.AdviseDetailsObj)get_store().find_element_user(ADVISEDETAILSOBJ$0, 0);
            if (target == null)
            {
                target = (org.tempuri.AdviseDetailsObj)get_store().add_element_user(ADVISEDETAILSOBJ$0);
            }
            target.setNil();
        }
    }
}
