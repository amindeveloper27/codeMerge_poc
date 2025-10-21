/*
 * XML Type:  OwnerInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.loans.OwnerInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.loans.impl;
/**
 * An XML OwnerInfoType(@http://www.cibeg.com/esb/financial/objects/v7.0/loans).
 *
 * This is a complex type.
 */
public class OwnerInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.loans.OwnerInfoType
{
    private static final long serialVersionUID = 1L;
    
    public OwnerInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FULLNAME$0 = 
        new javax.xml.namespace.QName("", "FullName");
    private static final javax.xml.namespace.QName RELATIONSTATUS$2 = 
        new javax.xml.namespace.QName("", "RelationStatus");
    
    
    /**
     * Gets the "FullName" element
     */
    public java.lang.String getFullName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FULLNAME$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FullName" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type xgetFullName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type)get_store().find_element_user(FULLNAME$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "FullName" element
     */
    public boolean isSetFullName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FULLNAME$0) != 0;
        }
    }
    
    /**
     * Sets the "FullName" element
     */
    public void setFullName(java.lang.String fullName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FULLNAME$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FULLNAME$0);
            }
            target.setStringValue(fullName);
        }
    }
    
    /**
     * Sets (as xml) the "FullName" element
     */
    public void xsetFullName(com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type fullName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type)get_store().find_element_user(FULLNAME$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type)get_store().add_element_user(FULLNAME$0);
            }
            target.set(fullName);
        }
    }
    
    /**
     * Unsets the "FullName" element
     */
    public void unsetFullName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FULLNAME$0, 0);
        }
    }
    
    /**
     * Gets the "RelationStatus" element
     */
    public java.lang.String getRelationStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATIONSTATUS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RelationStatus" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type xgetRelationStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().find_element_user(RELATIONSTATUS$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "RelationStatus" element
     */
    public boolean isSetRelationStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RELATIONSTATUS$2) != 0;
        }
    }
    
    /**
     * Sets the "RelationStatus" element
     */
    public void setRelationStatus(java.lang.String relationStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATIONSTATUS$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATIONSTATUS$2);
            }
            target.setStringValue(relationStatus);
        }
    }
    
    /**
     * Sets (as xml) the "RelationStatus" element
     */
    public void xsetRelationStatus(com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type relationStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().find_element_user(RELATIONSTATUS$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().add_element_user(RELATIONSTATUS$2);
            }
            target.set(relationStatus);
        }
    }
    
    /**
     * Unsets the "RelationStatus" element
     */
    public void unsetRelationStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RELATIONSTATUS$2, 0);
        }
    }
}
