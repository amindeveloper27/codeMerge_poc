/*
 * An XML document type.
 * Localname: NotifyCurrentAccountFulfilment
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.NotifyCurrentAccountFulfilmentDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * A document containing one NotifyCurrentAccountFulfilment(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment) element.
 *
 * This is a complex type.
 */
public class NotifyCurrentAccountFulfilmentDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.NotifyCurrentAccountFulfilmentDocument
{
    private static final long serialVersionUID = 1L;
    
    public NotifyCurrentAccountFulfilmentDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NOTIFYCURRENTACCOUNTFULFILMENT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment", "NotifyCurrentAccountFulfilment");
    
    
    /**
     * Gets the "NotifyCurrentAccountFulfilment" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType getNotifyCurrentAccountFulfilment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType)get_store().find_element_user(NOTIFYCURRENTACCOUNTFULFILMENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "NotifyCurrentAccountFulfilment" element
     */
    public void setNotifyCurrentAccountFulfilment(com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType notifyCurrentAccountFulfilment)
    {
        generatedSetterHelperImpl(notifyCurrentAccountFulfilment, NOTIFYCURRENTACCOUNTFULFILMENT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "NotifyCurrentAccountFulfilment" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType addNewNotifyCurrentAccountFulfilment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType)get_store().add_element_user(NOTIFYCURRENTACCOUNTFULFILMENT$0);
            return target;
        }
    }
}
