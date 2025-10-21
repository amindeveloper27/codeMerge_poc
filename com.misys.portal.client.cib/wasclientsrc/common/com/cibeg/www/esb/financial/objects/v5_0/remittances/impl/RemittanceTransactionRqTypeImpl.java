/*
 * XML Type:  RemittanceTransactionRqType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/remittances
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceTransactionRqType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.remittances.impl;
/**
 * An XML RemittanceTransactionRqType(@http://www.cibeg.com/esb/financial/objects/v5.0/remittances).
 *
 * This is a complex type.
 */
public class RemittanceTransactionRqTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceTransactionRqType
{
    private static final long serialVersionUID = 1L;
    
    public RemittanceTransactionRqTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName REMITINFO$0 = 
        new javax.xml.namespace.QName("", "RemitInfo");
    
    
    /**
     * Gets the "RemitInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.remittances.RemitInfoType getRemitInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.remittances.RemitInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.remittances.RemitInfoType)get_store().find_element_user(REMITINFO$0, 0);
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
    public void setRemitInfo(com.cibeg.www.esb.financial.objects.v5_0.remittances.RemitInfoType remitInfo)
    {
        generatedSetterHelperImpl(remitInfo, REMITINFO$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RemitInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.remittances.RemitInfoType addNewRemitInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.remittances.RemitInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.remittances.RemitInfoType)get_store().add_element_user(REMITINFO$0);
            return target;
        }
    }
}
