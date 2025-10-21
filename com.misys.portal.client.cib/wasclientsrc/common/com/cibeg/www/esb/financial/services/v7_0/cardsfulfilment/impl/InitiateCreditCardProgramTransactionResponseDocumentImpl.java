/*
 * An XML document type.
 * Localname: InitiateCreditCardProgramTransactionResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCreditCardProgramTransactionResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.impl;
/**
 * A document containing one InitiateCreditCardProgramTransactionResponse(@http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment) element.
 *
 * This is a complex type.
 */
public class InitiateCreditCardProgramTransactionResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCreditCardProgramTransactionResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public InitiateCreditCardProgramTransactionResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INITIATECREDITCARDPROGRAMTRANSACTIONRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment", "InitiateCreditCardProgramTransactionResponse");
    
    
    /**
     * Gets the "InitiateCreditCardProgramTransactionResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType getInitiateCreditCardProgramTransactionResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType)get_store().find_element_user(INITIATECREDITCARDPROGRAMTRANSACTIONRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "InitiateCreditCardProgramTransactionResponse" element
     */
    public void setInitiateCreditCardProgramTransactionResponse(com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType initiateCreditCardProgramTransactionResponse)
    {
        generatedSetterHelperImpl(initiateCreditCardProgramTransactionResponse, INITIATECREDITCARDPROGRAMTRANSACTIONRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "InitiateCreditCardProgramTransactionResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType addNewInitiateCreditCardProgramTransactionResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionResponseType)get_store().add_element_user(INITIATECREDITCARDPROGRAMTRANSACTIONRESPONSE$0);
            return target;
        }
    }
}
