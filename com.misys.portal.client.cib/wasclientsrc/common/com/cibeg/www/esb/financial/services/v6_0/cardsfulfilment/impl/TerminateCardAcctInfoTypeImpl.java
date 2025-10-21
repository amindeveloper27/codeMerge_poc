/*
 * XML Type:  TerminateCardAcctInfoType
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAcctInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.impl;
/**
 * An XML TerminateCardAcctInfoType(@http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment).
 *
 * This is a complex type.
 */
public class TerminateCardAcctInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAcctInfoType
{
    private static final long serialVersionUID = 1L;
    
    public TerminateCardAcctInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDINFO$0 = 
        new javax.xml.namespace.QName("", "CardInfo");
    private static final javax.xml.namespace.QName AGREEMENTSTATUSCODE$2 = 
        new javax.xml.namespace.QName("", "AgreementStatusCode");
    
    
    /**
     * Gets the "CardInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.CardInfoType getCardInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.CardInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.CardInfoType)get_store().find_element_user(CARDINFO$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CardInfo" element
     */
    public void setCardInfo(com.cibeg.www.esb.financial.objects.v6_0.payments.CardInfoType cardInfo)
    {
        generatedSetterHelperImpl(cardInfo, CARDINFO$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CardInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.CardInfoType addNewCardInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.CardInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.CardInfoType)get_store().add_element_user(CARDINFO$0);
            return target;
        }
    }
    
    /**
     * Gets the "AgreementStatusCode" element
     */
    public java.lang.String getAgreementStatusCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AGREEMENTSTATUSCODE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AgreementStatusCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type xgetAgreementStatusCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(AGREEMENTSTATUSCODE$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AgreementStatusCode" element
     */
    public void setAgreementStatusCode(java.lang.String agreementStatusCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AGREEMENTSTATUSCODE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AGREEMENTSTATUSCODE$2);
            }
            target.setStringValue(agreementStatusCode);
        }
    }
    
    /**
     * Sets (as xml) the "AgreementStatusCode" element
     */
    public void xsetAgreementStatusCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type agreementStatusCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(AGREEMENTSTATUSCODE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().add_element_user(AGREEMENTSTATUSCODE$2);
            }
            target.set(agreementStatusCode);
        }
    }
}
