/*
 * An XML document type.
 * Localname: InitiateCreditCardProgramTransactionRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCreditCardProgramTransactionRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.impl;
/**
 * A document containing one InitiateCreditCardProgramTransactionRequest(@http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment) element.
 *
 * This is a complex type.
 */
public class InitiateCreditCardProgramTransactionRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCreditCardProgramTransactionRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public InitiateCreditCardProgramTransactionRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INITIATECREDITCARDPROGRAMTRANSACTIONREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment", "InitiateCreditCardProgramTransactionRequest");
    
    
    /**
     * Gets the "InitiateCreditCardProgramTransactionRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType getInitiateCreditCardProgramTransactionRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType)get_store().find_element_user(INITIATECREDITCARDPROGRAMTRANSACTIONREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "InitiateCreditCardProgramTransactionRequest" element
     */
    public void setInitiateCreditCardProgramTransactionRequest(com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType initiateCreditCardProgramTransactionRequest)
    {
        generatedSetterHelperImpl(initiateCreditCardProgramTransactionRequest, INITIATECREDITCARDPROGRAMTRANSACTIONREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "InitiateCreditCardProgramTransactionRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType addNewInitiateCreditCardProgramTransactionRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType)get_store().add_element_user(INITIATECREDITCARDPROGRAMTRANSACTIONREQUEST$0);
            return target;
        }
    }
}
