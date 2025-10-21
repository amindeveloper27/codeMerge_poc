/*
 * XML Type:  InqDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.creditrating.InqDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.creditrating.impl;
/**
 * An XML InqDetailsType(@http://www.cibeg.com/esb/financial/objects/v6.0/creditrating).
 *
 * This is a complex type.
 */
public class InqDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.creditrating.InqDetailsType
{
    private static final long serialVersionUID = 1L;
    
    public InqDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CATEGORYDESC$0 = 
        new javax.xml.namespace.QName("", "CategoryDesc");
    private static final javax.xml.namespace.QName REASON$2 = 
        new javax.xml.namespace.QName("", "Reason");
    private static final javax.xml.namespace.QName NUMOFINQ$4 = 
        new javax.xml.namespace.QName("", "NumOfInq");
    private static final javax.xml.namespace.QName REQUESTDT$6 = 
        new javax.xml.namespace.QName("", "RequestDt");
    
    
    /**
     * Gets the "CategoryDesc" element
     */
    public java.lang.String getCategoryDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CATEGORYDESC$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CategoryDesc" element
     */
    public org.apache.xmlbeans.XmlString xgetCategoryDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CATEGORYDESC$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "CategoryDesc" element
     */
    public boolean isSetCategoryDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CATEGORYDESC$0) != 0;
        }
    }
    
    /**
     * Sets the "CategoryDesc" element
     */
    public void setCategoryDesc(java.lang.String categoryDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CATEGORYDESC$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CATEGORYDESC$0);
            }
            target.setStringValue(categoryDesc);
        }
    }
    
    /**
     * Sets (as xml) the "CategoryDesc" element
     */
    public void xsetCategoryDesc(org.apache.xmlbeans.XmlString categoryDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CATEGORYDESC$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CATEGORYDESC$0);
            }
            target.set(categoryDesc);
        }
    }
    
    /**
     * Unsets the "CategoryDesc" element
     */
    public void unsetCategoryDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CATEGORYDESC$0, 0);
        }
    }
    
    /**
     * Gets the "Reason" element
     */
    public java.lang.String getReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REASON$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Reason" element
     */
    public org.apache.xmlbeans.XmlString xgetReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REASON$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Reason" element
     */
    public boolean isSetReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REASON$2) != 0;
        }
    }
    
    /**
     * Sets the "Reason" element
     */
    public void setReason(java.lang.String reason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REASON$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REASON$2);
            }
            target.setStringValue(reason);
        }
    }
    
    /**
     * Sets (as xml) the "Reason" element
     */
    public void xsetReason(org.apache.xmlbeans.XmlString reason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REASON$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REASON$2);
            }
            target.set(reason);
        }
    }
    
    /**
     * Unsets the "Reason" element
     */
    public void unsetReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REASON$2, 0);
        }
    }
    
    /**
     * Gets the "NumOfInq" element
     */
    public java.lang.String getNumOfInq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMOFINQ$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "NumOfInq" element
     */
    public org.apache.xmlbeans.XmlString xgetNumOfInq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NUMOFINQ$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "NumOfInq" element
     */
    public boolean isSetNumOfInq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NUMOFINQ$4) != 0;
        }
    }
    
    /**
     * Sets the "NumOfInq" element
     */
    public void setNumOfInq(java.lang.String numOfInq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMOFINQ$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NUMOFINQ$4);
            }
            target.setStringValue(numOfInq);
        }
    }
    
    /**
     * Sets (as xml) the "NumOfInq" element
     */
    public void xsetNumOfInq(org.apache.xmlbeans.XmlString numOfInq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NUMOFINQ$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(NUMOFINQ$4);
            }
            target.set(numOfInq);
        }
    }
    
    /**
     * Unsets the "NumOfInq" element
     */
    public void unsetNumOfInq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NUMOFINQ$4, 0);
        }
    }
    
    /**
     * Gets the "RequestDt" element
     */
    public java.lang.String getRequestDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REQUESTDT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RequestDt" element
     */
    public org.apache.xmlbeans.XmlString xgetRequestDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REQUESTDT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "RequestDt" element
     */
    public boolean isSetRequestDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REQUESTDT$6) != 0;
        }
    }
    
    /**
     * Sets the "RequestDt" element
     */
    public void setRequestDt(java.lang.String requestDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REQUESTDT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REQUESTDT$6);
            }
            target.setStringValue(requestDt);
        }
    }
    
    /**
     * Sets (as xml) the "RequestDt" element
     */
    public void xsetRequestDt(org.apache.xmlbeans.XmlString requestDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REQUESTDT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REQUESTDT$6);
            }
            target.set(requestDt);
        }
    }
    
    /**
     * Unsets the "RequestDt" element
     */
    public void unsetRequestDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REQUESTDT$6, 0);
        }
    }
}
