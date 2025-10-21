/*
 * XML Type:  CardAccountDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.impl;
/**
 * An XML CardAccountDetailsType(@http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment).
 *
 * This is a complex type.
 */
public class CardAccountDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountDetailsType
{
    private static final long serialVersionUID = 1L;
    
    public CardAccountDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SOURCEACCOUNT$0 = 
        new javax.xml.namespace.QName("", "SourceAccount");
    private static final javax.xml.namespace.QName DESTINATIONACCOUNT$2 = 
        new javax.xml.namespace.QName("", "DestinationAccount");
    private static final javax.xml.namespace.QName CARDINFO$4 = 
        new javax.xml.namespace.QName("", "CardInfo");
    private static final javax.xml.namespace.QName EXTERNALACCOUNT$6 = 
        new javax.xml.namespace.QName("", "ExternalAccount");
    
    
    /**
     * Gets the "SourceAccount" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType getSourceAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType)get_store().find_element_user(SOURCEACCOUNT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SourceAccount" element
     */
    public boolean isSetSourceAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SOURCEACCOUNT$0) != 0;
        }
    }
    
    /**
     * Sets the "SourceAccount" element
     */
    public void setSourceAccount(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType sourceAccount)
    {
        generatedSetterHelperImpl(sourceAccount, SOURCEACCOUNT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "SourceAccount" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType addNewSourceAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType)get_store().add_element_user(SOURCEACCOUNT$0);
            return target;
        }
    }
    
    /**
     * Unsets the "SourceAccount" element
     */
    public void unsetSourceAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SOURCEACCOUNT$0, 0);
        }
    }
    
    /**
     * Gets the "DestinationAccount" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType getDestinationAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType)get_store().find_element_user(DESTINATIONACCOUNT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "DestinationAccount" element
     */
    public boolean isSetDestinationAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DESTINATIONACCOUNT$2) != 0;
        }
    }
    
    /**
     * Sets the "DestinationAccount" element
     */
    public void setDestinationAccount(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType destinationAccount)
    {
        generatedSetterHelperImpl(destinationAccount, DESTINATIONACCOUNT$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "DestinationAccount" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType addNewDestinationAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType)get_store().add_element_user(DESTINATIONACCOUNT$2);
            return target;
        }
    }
    
    /**
     * Unsets the "DestinationAccount" element
     */
    public void unsetDestinationAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DESTINATIONACCOUNT$2, 0);
        }
    }
    
    /**
     * Gets the "CardInfo" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.LoadCardInfoType getCardInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.LoadCardInfoType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.LoadCardInfoType)get_store().find_element_user(CARDINFO$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CardInfo" element
     */
    public boolean isSetCardInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDINFO$4) != 0;
        }
    }
    
    /**
     * Sets the "CardInfo" element
     */
    public void setCardInfo(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.LoadCardInfoType cardInfo)
    {
        generatedSetterHelperImpl(cardInfo, CARDINFO$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CardInfo" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.LoadCardInfoType addNewCardInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.LoadCardInfoType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.LoadCardInfoType)get_store().add_element_user(CARDINFO$4);
            return target;
        }
    }
    
    /**
     * Unsets the "CardInfo" element
     */
    public void unsetCardInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDINFO$4, 0);
        }
    }
    
    /**
     * Gets the "ExternalAccount" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType getExternalAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType)get_store().find_element_user(EXTERNALACCOUNT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ExternalAccount" element
     */
    public boolean isSetExternalAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EXTERNALACCOUNT$6) != 0;
        }
    }
    
    /**
     * Sets the "ExternalAccount" element
     */
    public void setExternalAccount(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType externalAccount)
    {
        generatedSetterHelperImpl(externalAccount, EXTERNALACCOUNT$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ExternalAccount" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType addNewExternalAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType)get_store().add_element_user(EXTERNALACCOUNT$6);
            return target;
        }
    }
    
    /**
     * Unsets the "ExternalAccount" element
     */
    public void unsetExternalAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EXTERNALACCOUNT$6, 0);
        }
    }
}
