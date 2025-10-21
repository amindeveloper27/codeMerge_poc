/*
 * XML Type:  NextReviewInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML NextReviewInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class NextReviewInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType
{
    private static final long serialVersionUID = 1L;
    
    public NextReviewInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NEXTREVIEWTYPE$0 = 
        new javax.xml.namespace.QName("", "NextReviewType");
    private static final javax.xml.namespace.QName NEXTREVIEWDATE$2 = 
        new javax.xml.namespace.QName("", "NextReviewDate");
    
    
    /**
     * Gets the "NextReviewType" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType.NextReviewType.Enum getNextReviewType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEXTREVIEWTYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType.NextReviewType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "NextReviewType" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType.NextReviewType xgetNextReviewType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType.NextReviewType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType.NextReviewType)get_store().find_element_user(NEXTREVIEWTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "NextReviewType" element
     */
    public boolean isSetNextReviewType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NEXTREVIEWTYPE$0) != 0;
        }
    }
    
    /**
     * Sets the "NextReviewType" element
     */
    public void setNextReviewType(com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType.NextReviewType.Enum nextReviewType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEXTREVIEWTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEXTREVIEWTYPE$0);
            }
            target.setEnumValue(nextReviewType);
        }
    }
    
    /**
     * Sets (as xml) the "NextReviewType" element
     */
    public void xsetNextReviewType(com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType.NextReviewType nextReviewType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType.NextReviewType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType.NextReviewType)get_store().find_element_user(NEXTREVIEWTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType.NextReviewType)get_store().add_element_user(NEXTREVIEWTYPE$0);
            }
            target.set(nextReviewType);
        }
    }
    
    /**
     * Unsets the "NextReviewType" element
     */
    public void unsetNextReviewType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NEXTREVIEWTYPE$0, 0);
        }
    }
    
    /**
     * Gets the "NextReviewDate" element
     */
    public java.util.Calendar getNextReviewDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEXTREVIEWDATE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "NextReviewDate" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetNextReviewDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(NEXTREVIEWDATE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "NextReviewDate" element
     */
    public boolean isSetNextReviewDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NEXTREVIEWDATE$2) != 0;
        }
    }
    
    /**
     * Sets the "NextReviewDate" element
     */
    public void setNextReviewDate(java.util.Calendar nextReviewDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEXTREVIEWDATE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEXTREVIEWDATE$2);
            }
            target.setCalendarValue(nextReviewDate);
        }
    }
    
    /**
     * Sets (as xml) the "NextReviewDate" element
     */
    public void xsetNextReviewDate(com.cibeg.www.esb.common.v6_0.simpletypes.DateType nextReviewDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(NEXTREVIEWDATE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(NEXTREVIEWDATE$2);
            }
            target.set(nextReviewDate);
        }
    }
    
    /**
     * Unsets the "NextReviewDate" element
     */
    public void unsetNextReviewDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NEXTREVIEWDATE$2, 0);
        }
    }
    /**
     * An XML NextReviewType(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType$NextReviewType.
     */
    public static class NextReviewTypeImpl extends org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx implements com.cibeg.www.esb.financial.objects.v6_0.party.NextReviewInfoType.NextReviewType
    {
        private static final long serialVersionUID = 1L;
        
        public NextReviewTypeImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected NextReviewTypeImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
