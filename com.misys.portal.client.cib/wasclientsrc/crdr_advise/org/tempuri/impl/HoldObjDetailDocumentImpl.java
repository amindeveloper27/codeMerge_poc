/*
 * An XML document type.
 * Localname: holdObjDetail
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.HoldObjDetailDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one holdObjDetail(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class HoldObjDetailDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.HoldObjDetailDocument
{
    private static final long serialVersionUID = 1L;
    
    public HoldObjDetailDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName HOLDOBJDETAIL$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "holdObjDetail");
    
    
    /**
     * Gets the "holdObjDetail" element
     */
    public org.tempuri.HoldObjDetail getHoldObjDetail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldObjDetail target = null;
            target = (org.tempuri.HoldObjDetail)get_store().find_element_user(HOLDOBJDETAIL$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Tests for nil "holdObjDetail" element
     */
    public boolean isNilHoldObjDetail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldObjDetail target = null;
            target = (org.tempuri.HoldObjDetail)get_store().find_element_user(HOLDOBJDETAIL$0, 0);
            if (target == null) return false;
            return target.isNil();
        }
    }
    
    /**
     * Sets the "holdObjDetail" element
     */
    public void setHoldObjDetail(org.tempuri.HoldObjDetail holdObjDetail)
    {
        generatedSetterHelperImpl(holdObjDetail, HOLDOBJDETAIL$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "holdObjDetail" element
     */
    public org.tempuri.HoldObjDetail addNewHoldObjDetail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldObjDetail target = null;
            target = (org.tempuri.HoldObjDetail)get_store().add_element_user(HOLDOBJDETAIL$0);
            return target;
        }
    }
    
    /**
     * Nils the "holdObjDetail" element
     */
    public void setNilHoldObjDetail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldObjDetail target = null;
            target = (org.tempuri.HoldObjDetail)get_store().find_element_user(HOLDOBJDETAIL$0, 0);
            if (target == null)
            {
                target = (org.tempuri.HoldObjDetail)get_store().add_element_user(HOLDOBJDETAIL$0);
            }
            target.setNil();
        }
    }
}
