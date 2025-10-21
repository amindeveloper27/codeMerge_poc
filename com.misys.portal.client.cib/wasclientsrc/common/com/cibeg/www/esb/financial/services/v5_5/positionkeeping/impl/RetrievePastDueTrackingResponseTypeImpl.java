/*
 * XML Type:  RetrievePastDueTrackingResponseType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * An XML RetrievePastDueTrackingResponseType(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping).
 *
 * This is a complex type.
 */
public class RetrievePastDueTrackingResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingResponseType
{
    private static final long serialVersionUID = 1L;
    
    public RetrievePastDueTrackingResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PASTDUELIST$0 = 
        new javax.xml.namespace.QName("", "PastDuelist");
    
    
    /**
     * Gets the "PastDuelist" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDuelist getPastDuelist()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDuelist target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDuelist)get_store().find_element_user(PASTDUELIST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "PastDuelist" element
     */
    public void setPastDuelist(com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDuelist pastDuelist)
    {
        generatedSetterHelperImpl(pastDuelist, PASTDUELIST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PastDuelist" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDuelist addNewPastDuelist()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDuelist target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDuelist)get_store().add_element_user(PASTDUELIST$0);
            return target;
        }
    }
}
