/*
 * XML Type:  RemittanceTransactionRqType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/remittances
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceTransactionRqType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.remittances.impl;
/**
 * An XML RemittanceTransactionRqType(@http://www.cibeg.com/esb/financial/objects/v2.0/remittances).
 *
 * This is a complex type.
 */
public class RemittanceTransactionRqTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceTransactionRqType
{
    
    public RemittanceTransactionRqTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName REMITINFO$0 = 
        new javax.xml.namespace.QName("", "RemitInfo");
    
    
    /**
     * Gets the "RemitInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType getRemitInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType)get_store().find_element_user(REMITINFO$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RemitInfo" element
     */
    public void setRemitInfo(com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType remitInfo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType)get_store().find_element_user(REMITINFO$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType)get_store().add_element_user(REMITINFO$0);
            }
            target.set(remitInfo);
        }
    }
    
    /**
     * Appends and returns a new empty "RemitInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType addNewRemitInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType)get_store().add_element_user(REMITINFO$0);
            return target;
        }
    }
}
