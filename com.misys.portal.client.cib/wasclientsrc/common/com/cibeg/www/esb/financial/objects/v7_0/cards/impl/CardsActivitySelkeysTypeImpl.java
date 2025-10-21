/*
 * XML Type:  cardsActivitySelkeysType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.CardsActivitySelkeysType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML cardsActivitySelkeysType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class CardsActivitySelkeysTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.CardsActivitySelkeysType
{
    private static final long serialVersionUID = 1L;
    
    public CardsActivitySelkeysTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDINFO$0 = 
        new javax.xml.namespace.QName("", "CardInfo");
    private static final javax.xml.namespace.QName RECCTRLIN$2 = 
        new javax.xml.namespace.QName("", "RecCtrlIn");
    
    
    /**
     * Gets the "CardInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardActivitySelKeysInfoType getCardInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardActivitySelKeysInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardActivitySelKeysInfoType)get_store().find_element_user(CARDINFO$0, 0);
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
    public void setCardInfo(com.cibeg.www.esb.financial.objects.v7_0.cards.CardActivitySelKeysInfoType cardInfo)
    {
        generatedSetterHelperImpl(cardInfo, CARDINFO$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CardInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardActivitySelKeysInfoType addNewCardInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardActivitySelKeysInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardActivitySelKeysInfoType)get_store().add_element_user(CARDINFO$0);
            return target;
        }
    }
    
    /**
     * Gets the "RecCtrlIn" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecCtrlInType getRecCtrlIn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecCtrlInType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecCtrlInType)get_store().find_element_user(RECCTRLIN$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RecCtrlIn" element
     */
    public void setRecCtrlIn(com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecCtrlInType recCtrlIn)
    {
        generatedSetterHelperImpl(recCtrlIn, RECCTRLIN$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RecCtrlIn" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecCtrlInType addNewRecCtrlIn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecCtrlInType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecCtrlInType)get_store().add_element_user(RECCTRLIN$2);
            return target;
        }
    }
}
