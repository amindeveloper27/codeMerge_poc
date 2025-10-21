/*
 * XML Type:  RetrieveCreditCardProgramTransactionRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardProgramTransactionRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML RetrieveCreditCardProgramTransactionRequestType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class RetrieveCreditCardProgramTransactionRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardProgramTransactionRequestType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveCreditCardProgramTransactionRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDSELKEYS$0 = 
        new javax.xml.namespace.QName("", "CardSelKeys");
    private static final javax.xml.namespace.QName CARDIDENTIFIER$2 = 
        new javax.xml.namespace.QName("", "CardIdentifier");
    
    
    /**
     * Gets the "CardSelKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType getCardSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType)get_store().find_element_user(CARDSELKEYS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CardSelKeys" element
     */
    public void setCardSelKeys(com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType cardSelKeys)
    {
        generatedSetterHelperImpl(cardSelKeys, CARDSELKEYS$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CardSelKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType addNewCardSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType)get_store().add_element_user(CARDSELKEYS$0);
            return target;
        }
    }
    
    /**
     * Gets the "CardIdentifier" element
     */
    public java.lang.String getCardIdentifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDIDENTIFIER$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardIdentifier" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type xgetCardIdentifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(CARDIDENTIFIER$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CardIdentifier" element
     */
    public void setCardIdentifier(java.lang.String cardIdentifier)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDIDENTIFIER$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDIDENTIFIER$2);
            }
            target.setStringValue(cardIdentifier);
        }
    }
    
    /**
     * Sets (as xml) the "CardIdentifier" element
     */
    public void xsetCardIdentifier(com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type cardIdentifier)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(CARDIDENTIFIER$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().add_element_user(CARDIDENTIFIER$2);
            }
            target.set(cardIdentifier);
        }
    }
}
