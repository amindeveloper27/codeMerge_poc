/*
 * An XML document type.
 * Localname: MonitorFeesObj
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.MonitorFeesObjDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one MonitorFeesObj(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class MonitorFeesObjDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.MonitorFeesObjDocument
{
    private static final long serialVersionUID = 1L;
    
    public MonitorFeesObjDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName MONITORFEESOBJ$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "MonitorFeesObj");
    
    
    /**
     * Gets the "MonitorFeesObj" element
     */
    public org.tempuri.MonitorFeesObj getMonitorFeesObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.MonitorFeesObj target = null;
            target = (org.tempuri.MonitorFeesObj)get_store().find_element_user(MONITORFEESOBJ$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Tests for nil "MonitorFeesObj" element
     */
    public boolean isNilMonitorFeesObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.MonitorFeesObj target = null;
            target = (org.tempuri.MonitorFeesObj)get_store().find_element_user(MONITORFEESOBJ$0, 0);
            if (target == null) return false;
            return target.isNil();
        }
    }
    
    /**
     * Sets the "MonitorFeesObj" element
     */
    public void setMonitorFeesObj(org.tempuri.MonitorFeesObj monitorFeesObj)
    {
        generatedSetterHelperImpl(monitorFeesObj, MONITORFEESOBJ$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "MonitorFeesObj" element
     */
    public org.tempuri.MonitorFeesObj addNewMonitorFeesObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.MonitorFeesObj target = null;
            target = (org.tempuri.MonitorFeesObj)get_store().add_element_user(MONITORFEESOBJ$0);
            return target;
        }
    }
    
    /**
     * Nils the "MonitorFeesObj" element
     */
    public void setNilMonitorFeesObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.MonitorFeesObj target = null;
            target = (org.tempuri.MonitorFeesObj)get_store().find_element_user(MONITORFEESOBJ$0, 0);
            if (target == null)
            {
                target = (org.tempuri.MonitorFeesObj)get_store().add_element_user(MONITORFEESOBJ$0);
            }
            target.setNil();
        }
    }
}
