/*
 * An XML document type.
 * Localname: StandingOrderOBJ
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.StandingOrderOBJDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one StandingOrderOBJ(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class StandingOrderOBJDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.StandingOrderOBJDocument
{
    private static final long serialVersionUID = 1L;
    
    public StandingOrderOBJDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName STANDINGORDEROBJ$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "StandingOrderOBJ");
    
    
    /**
     * Gets the "StandingOrderOBJ" element
     */
    public org.tempuri.StandingOrderOBJ getStandingOrderOBJ()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.StandingOrderOBJ target = null;
            target = (org.tempuri.StandingOrderOBJ)get_store().find_element_user(STANDINGORDEROBJ$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Tests for nil "StandingOrderOBJ" element
     */
    public boolean isNilStandingOrderOBJ()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.StandingOrderOBJ target = null;
            target = (org.tempuri.StandingOrderOBJ)get_store().find_element_user(STANDINGORDEROBJ$0, 0);
            if (target == null) return false;
            return target.isNil();
        }
    }
    
    /**
     * Sets the "StandingOrderOBJ" element
     */
    public void setStandingOrderOBJ(org.tempuri.StandingOrderOBJ standingOrderOBJ)
    {
        generatedSetterHelperImpl(standingOrderOBJ, STANDINGORDEROBJ$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "StandingOrderOBJ" element
     */
    public org.tempuri.StandingOrderOBJ addNewStandingOrderOBJ()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.StandingOrderOBJ target = null;
            target = (org.tempuri.StandingOrderOBJ)get_store().add_element_user(STANDINGORDEROBJ$0);
            return target;
        }
    }
    
    /**
     * Nils the "StandingOrderOBJ" element
     */
    public void setNilStandingOrderOBJ()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.StandingOrderOBJ target = null;
            target = (org.tempuri.StandingOrderOBJ)get_store().find_element_user(STANDINGORDEROBJ$0, 0);
            if (target == null)
            {
                target = (org.tempuri.StandingOrderOBJ)get_store().add_element_user(STANDINGORDEROBJ$0);
            }
            target.setNil();
        }
    }
}
