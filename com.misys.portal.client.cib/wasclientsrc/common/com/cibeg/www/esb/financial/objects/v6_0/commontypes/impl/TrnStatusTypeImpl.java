/*
 * XML Type:  TrnStatusType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.commontypes.TrnStatusType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.commontypes.impl;
/**
 * An XML TrnStatusType(@http://www.cibeg.com/esb/financial/objects/v6.0/commontypes).
 *
 * This is a complex type.
 */
public class TrnStatusTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.commontypes.TrnStatusType
{
    private static final long serialVersionUID = 1L;
    
    public TrnStatusTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName STATUSDESC$0 = 
        new javax.xml.namespace.QName("", "StatusDesc");
    private static final javax.xml.namespace.QName STATUSCODE$2 = 
        new javax.xml.namespace.QName("", "StatusCode");
    private static final javax.xml.namespace.QName REJECTIONREASON$4 = 
        new javax.xml.namespace.QName("", "RejectionReason");
    
    
    /**
     * Gets the "StatusDesc" element
     */
    public java.lang.String getStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSDESC$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StatusDesc" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C255Type xgetStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().find_element_user(STATUSDESC$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "StatusDesc" element
     */
    public boolean isSetStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATUSDESC$0) != 0;
        }
    }
    
    /**
     * Sets the "StatusDesc" element
     */
    public void setStatusDesc(java.lang.String statusDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSDESC$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STATUSDESC$0);
            }
            target.setStringValue(statusDesc);
        }
    }
    
    /**
     * Sets (as xml) the "StatusDesc" element
     */
    public void xsetStatusDesc(com.cibeg.www.esb.common.v6_0.simpletypes.C255Type statusDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().find_element_user(STATUSDESC$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().add_element_user(STATUSDESC$0);
            }
            target.set(statusDesc);
        }
    }
    
    /**
     * Unsets the "StatusDesc" element
     */
    public void unsetStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATUSDESC$0, 0);
        }
    }
    
    /**
     * Gets the "StatusCode" element
     */
    public java.lang.String getStatusCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSCODE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StatusCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC45Type xgetStatusCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC45Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC45Type)get_store().find_element_user(STATUSCODE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "StatusCode" element
     */
    public boolean isSetStatusCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATUSCODE$2) != 0;
        }
    }
    
    /**
     * Sets the "StatusCode" element
     */
    public void setStatusCode(java.lang.String statusCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSCODE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STATUSCODE$2);
            }
            target.setStringValue(statusCode);
        }
    }
    
    /**
     * Sets (as xml) the "StatusCode" element
     */
    public void xsetStatusCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC45Type statusCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC45Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC45Type)get_store().find_element_user(STATUSCODE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC45Type)get_store().add_element_user(STATUSCODE$2);
            }
            target.set(statusCode);
        }
    }
    
    /**
     * Unsets the "StatusCode" element
     */
    public void unsetStatusCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATUSCODE$2, 0);
        }
    }
    
    /**
     * Gets the "RejectionReason" element
     */
    public java.lang.String getRejectionReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REJECTIONREASON$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RejectionReason" element
     */
    public org.apache.xmlbeans.XmlString xgetRejectionReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REJECTIONREASON$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "RejectionReason" element
     */
    public boolean isSetRejectionReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REJECTIONREASON$4) != 0;
        }
    }
    
    /**
     * Sets the "RejectionReason" element
     */
    public void setRejectionReason(java.lang.String rejectionReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REJECTIONREASON$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REJECTIONREASON$4);
            }
            target.setStringValue(rejectionReason);
        }
    }
    
    /**
     * Sets (as xml) the "RejectionReason" element
     */
    public void xsetRejectionReason(org.apache.xmlbeans.XmlString rejectionReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REJECTIONREASON$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REJECTIONREASON$4);
            }
            target.set(rejectionReason);
        }
    }
    
    /**
     * Unsets the "RejectionReason" element
     */
    public void unsetRejectionReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REJECTIONREASON$4, 0);
        }
    }
}
