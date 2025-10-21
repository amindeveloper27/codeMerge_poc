/*
 * An XML document type.
 * Localname: RetrieveCreditCardProgramTransactionResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCreditCardProgramTransactionResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.impl;
/**
 * A document containing one RetrieveCreditCardProgramTransactionResponse(@http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment) element.
 *
 * This is a complex type.
 */
public class RetrieveCreditCardProgramTransactionResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCreditCardProgramTransactionResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveCreditCardProgramTransactionResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVECREDITCARDPROGRAMTRANSACTIONRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment", "RetrieveCreditCardProgramTransactionResponse");
    
    
    /**
     * Gets the "RetrieveCreditCardProgramTransactionResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardProgramTransactionResponseType getRetrieveCreditCardProgramTransactionResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardProgramTransactionResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardProgramTransactionResponseType)get_store().find_element_user(RETRIEVECREDITCARDPROGRAMTRANSACTIONRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveCreditCardProgramTransactionResponse" element
     */
    public void setRetrieveCreditCardProgramTransactionResponse(com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardProgramTransactionResponseType retrieveCreditCardProgramTransactionResponse)
    {
        generatedSetterHelperImpl(retrieveCreditCardProgramTransactionResponse, RETRIEVECREDITCARDPROGRAMTRANSACTIONRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveCreditCardProgramTransactionResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardProgramTransactionResponseType addNewRetrieveCreditCardProgramTransactionResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardProgramTransactionResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardProgramTransactionResponseType)get_store().add_element_user(RETRIEVECREDITCARDPROGRAMTRANSACTIONRESPONSE$0);
            return target;
        }
    }
}
