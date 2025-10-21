/*
 * XML Type:  RecurModelType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.payments.RecurModelType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.payments.impl;
/**
 * An XML RecurModelType(@http://www.cibeg.com/esb/financial/objects/v2.0/payments).
 *
 * This is a complex type.
 */
public class RecurModelTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.payments.RecurModelType
{
    
    public RecurModelTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RECURRULE$0 = 
        new javax.xml.namespace.QName("", "RecurRule");
    
    
    /**
     * Gets the "RecurRule" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType getRecurRule()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType)get_store().find_element_user(RECURRULE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RecurRule" element
     */
    public void setRecurRule(com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType recurRule)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType)get_store().find_element_user(RECURRULE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType)get_store().add_element_user(RECURRULE$0);
            }
            target.set(recurRule);
        }
    }
    
    /**
     * Appends and returns a new empty "RecurRule" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType addNewRecurRule()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType)get_store().add_element_user(RECURRULE$0);
            return target;
        }
    }
}
