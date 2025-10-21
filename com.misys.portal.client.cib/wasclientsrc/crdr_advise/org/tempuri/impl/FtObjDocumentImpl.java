/*
 * An XML document type.
 * Localname: ftObj
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.FtObjDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one ftObj(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class FtObjDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.FtObjDocument
{
    private static final long serialVersionUID = 1L;
    
    public FtObjDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FTOBJ$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "ftObj");
    
    
    /**
     * Gets the "ftObj" element
     */
    public org.tempuri.FtObj getFtObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.FtObj target = null;
            target = (org.tempuri.FtObj)get_store().find_element_user(FTOBJ$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Tests for nil "ftObj" element
     */
    public boolean isNilFtObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.FtObj target = null;
            target = (org.tempuri.FtObj)get_store().find_element_user(FTOBJ$0, 0);
            if (target == null) return false;
            return target.isNil();
        }
    }
    
    /**
     * Sets the "ftObj" element
     */
    public void setFtObj(org.tempuri.FtObj ftObj)
    {
        generatedSetterHelperImpl(ftObj, FTOBJ$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ftObj" element
     */
    public org.tempuri.FtObj addNewFtObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.FtObj target = null;
            target = (org.tempuri.FtObj)get_store().add_element_user(FTOBJ$0);
            return target;
        }
    }
    
    /**
     * Nils the "ftObj" element
     */
    public void setNilFtObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.FtObj target = null;
            target = (org.tempuri.FtObj)get_store().find_element_user(FTOBJ$0, 0);
            if (target == null)
            {
                target = (org.tempuri.FtObj)get_store().add_element_user(FTOBJ$0);
            }
            target.setNil();
        }
    }
}
