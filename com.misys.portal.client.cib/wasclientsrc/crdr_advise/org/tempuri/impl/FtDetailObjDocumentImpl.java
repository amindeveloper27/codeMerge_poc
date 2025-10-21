/*
 * An XML document type.
 * Localname: ftDetailObj
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.FtDetailObjDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one ftDetailObj(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class FtDetailObjDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.FtDetailObjDocument
{
    private static final long serialVersionUID = 1L;
    
    public FtDetailObjDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FTDETAILOBJ$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "ftDetailObj");
    
    
    /**
     * Gets the "ftDetailObj" element
     */
    public org.tempuri.FtDetailObj getFtDetailObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.FtDetailObj target = null;
            target = (org.tempuri.FtDetailObj)get_store().find_element_user(FTDETAILOBJ$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Tests for nil "ftDetailObj" element
     */
    public boolean isNilFtDetailObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.FtDetailObj target = null;
            target = (org.tempuri.FtDetailObj)get_store().find_element_user(FTDETAILOBJ$0, 0);
            if (target == null) return false;
            return target.isNil();
        }
    }
    
    /**
     * Sets the "ftDetailObj" element
     */
    public void setFtDetailObj(org.tempuri.FtDetailObj ftDetailObj)
    {
        generatedSetterHelperImpl(ftDetailObj, FTDETAILOBJ$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ftDetailObj" element
     */
    public org.tempuri.FtDetailObj addNewFtDetailObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.FtDetailObj target = null;
            target = (org.tempuri.FtDetailObj)get_store().add_element_user(FTDETAILOBJ$0);
            return target;
        }
    }
    
    /**
     * Nils the "ftDetailObj" element
     */
    public void setNilFtDetailObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.FtDetailObj target = null;
            target = (org.tempuri.FtDetailObj)get_store().find_element_user(FTDETAILOBJ$0, 0);
            if (target == null)
            {
                target = (org.tempuri.FtDetailObj)get_store().add_element_user(FTDETAILOBJ$0);
            }
            target.setNil();
        }
    }
}
