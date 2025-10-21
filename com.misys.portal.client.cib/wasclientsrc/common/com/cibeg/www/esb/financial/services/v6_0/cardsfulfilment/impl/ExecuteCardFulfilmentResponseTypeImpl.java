/*
 * XML Type:  ExecuteCardFulfilmentResponseType
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.impl;
/**
 * An XML ExecuteCardFulfilmentResponseType(@http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment).
 *
 * This is a complex type.
 */
public class ExecuteCardFulfilmentResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentResponseType
{
    private static final long serialVersionUID = 1L;
    
    public ExecuteCardFulfilmentResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACTION$0 = 
        new javax.xml.namespace.QName("", "Action");
    private static final javax.xml.namespace.QName EXTERNALREFCODE$2 = 
        new javax.xml.namespace.QName("", "ExternalRefCode");
    private static final javax.xml.namespace.QName SOURCEACCOUNT$4 = 
        new javax.xml.namespace.QName("", "SourceAccount");
    private static final javax.xml.namespace.QName DESTINATIONACCOUNT$6 = 
        new javax.xml.namespace.QName("", "DestinationAccount");
    private static final javax.xml.namespace.QName EXTERNALACCOUNT$8 = 
        new javax.xml.namespace.QName("", "ExternalAccount");
    private static final javax.xml.namespace.QName CARDACCOUNT$10 = 
        new javax.xml.namespace.QName("", "CardAccount");
    
    
    /**
     * Gets the "Action" element
     */
    public java.lang.String getAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTION$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Action" element
     */
    public org.apache.xmlbeans.XmlString xgetAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACTION$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Action" element
     */
    public boolean isSetAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTION$0) != 0;
        }
    }
    
    /**
     * Sets the "Action" element
     */
    public void setAction(java.lang.String action)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTION$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTION$0);
            }
            target.setStringValue(action);
        }
    }
    
    /**
     * Sets (as xml) the "Action" element
     */
    public void xsetAction(org.apache.xmlbeans.XmlString action)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACTION$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACTION$0);
            }
            target.set(action);
        }
    }
    
    /**
     * Unsets the "Action" element
     */
    public void unsetAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTION$0, 0);
        }
    }
    
    /**
     * Gets the "ExternalRefCode" element
     */
    public java.lang.String getExternalRefCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXTERNALREFCODE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ExternalRefCode" element
     */
    public org.apache.xmlbeans.XmlString xgetExternalRefCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(EXTERNALREFCODE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "ExternalRefCode" element
     */
    public boolean isSetExternalRefCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EXTERNALREFCODE$2) != 0;
        }
    }
    
    /**
     * Sets the "ExternalRefCode" element
     */
    public void setExternalRefCode(java.lang.String externalRefCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXTERNALREFCODE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXTERNALREFCODE$2);
            }
            target.setStringValue(externalRefCode);
        }
    }
    
    /**
     * Sets (as xml) the "ExternalRefCode" element
     */
    public void xsetExternalRefCode(org.apache.xmlbeans.XmlString externalRefCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(EXTERNALREFCODE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(EXTERNALREFCODE$2);
            }
            target.set(externalRefCode);
        }
    }
    
    /**
     * Unsets the "ExternalRefCode" element
     */
    public void unsetExternalRefCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EXTERNALREFCODE$2, 0);
        }
    }
    
    /**
     * Gets the "SourceAccount" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType getSourceAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType)get_store().find_element_user(SOURCEACCOUNT$4, 0);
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
            return get_store().count_elements(SOURCEACCOUNT$4) != 0;
        }
    }
    
    /**
     * Sets the "SourceAccount" element
     */
    public void setSourceAccount(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType sourceAccount)
    {
        generatedSetterHelperImpl(sourceAccount, SOURCEACCOUNT$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType)get_store().add_element_user(SOURCEACCOUNT$4);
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
            get_store().remove_element(SOURCEACCOUNT$4, 0);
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
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType)get_store().find_element_user(DESTINATIONACCOUNT$6, 0);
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
            return get_store().count_elements(DESTINATIONACCOUNT$6) != 0;
        }
    }
    
    /**
     * Sets the "DestinationAccount" element
     */
    public void setDestinationAccount(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType destinationAccount)
    {
        generatedSetterHelperImpl(destinationAccount, DESTINATIONACCOUNT$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType)get_store().add_element_user(DESTINATIONACCOUNT$6);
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
            get_store().remove_element(DESTINATIONACCOUNT$6, 0);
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
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType)get_store().find_element_user(EXTERNALACCOUNT$8, 0);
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
            return get_store().count_elements(EXTERNALACCOUNT$8) != 0;
        }
    }
    
    /**
     * Sets the "ExternalAccount" element
     */
    public void setExternalAccount(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType externalAccount)
    {
        generatedSetterHelperImpl(externalAccount, EXTERNALACCOUNT$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType)get_store().add_element_user(EXTERNALACCOUNT$8);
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
            get_store().remove_element(EXTERNALACCOUNT$8, 0);
        }
    }
    
    /**
     * Gets the "CardAccount" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType getCardAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType)get_store().find_element_user(CARDACCOUNT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CardAccount" element
     */
    public boolean isSetCardAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDACCOUNT$10) != 0;
        }
    }
    
    /**
     * Sets the "CardAccount" element
     */
    public void setCardAccount(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType cardAccount)
    {
        generatedSetterHelperImpl(cardAccount, CARDACCOUNT$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CardAccount" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType addNewCardAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType)get_store().add_element_user(CARDACCOUNT$10);
            return target;
        }
    }
    
    /**
     * Unsets the "CardAccount" element
     */
    public void unsetCardAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDACCOUNT$10, 0);
        }
    }
}
