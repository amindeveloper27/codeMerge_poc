/*
 * An XML document type.
 * Localname: RetrieveCreditCardProgramTransactionRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.RetrieveCreditCardProgramTransactionRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.impl;
/**
 * A document containing one RetrieveCreditCardProgramTransactionRequest(@http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment) element.
 *
 * This is a complex type.
 */
public class RetrieveCreditCardProgramTransactionRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.RetrieveCreditCardProgramTransactionRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveCreditCardProgramTransactionRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVECREDITCARDPROGRAMTRANSACTIONREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment", "RetrieveCreditCardProgramTransactionRequest");
    
    
    /**
     * Gets the "RetrieveCreditCardProgramTransactionRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardProgramTransactionRequestType getRetrieveCreditCardProgramTransactionRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardProgramTransactionRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardProgramTransactionRequestType)get_store().find_element_user(RETRIEVECREDITCARDPROGRAMTRANSACTIONREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveCreditCardProgramTransactionRequest" element
     */
    public void setRetrieveCreditCardProgramTransactionRequest(com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardProgramTransactionRequestType retrieveCreditCardProgramTransactionRequest)
    {
        generatedSetterHelperImpl(retrieveCreditCardProgramTransactionRequest, RETRIEVECREDITCARDPROGRAMTRANSACTIONREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveCreditCardProgramTransactionRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardProgramTransactionRequestType addNewRetrieveCreditCardProgramTransactionRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardProgramTransactionRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardProgramTransactionRequestType)get_store().add_element_user(RETRIEVECREDITCARDPROGRAMTRANSACTIONREQUEST$0);
            return target;
        }
    }
}
