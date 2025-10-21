/*
 * XML Type:  CardStatusModAddRq
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRq
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cards.impl;
/**
 * An XML CardStatusModAddRq(@http://www.cibeg.com/esb/financial/objects/v6.0/cards).
 *
 * This is a complex type.
 */
public class CardStatusModAddRqImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRq
{
    private static final long serialVersionUID = 1L;
    
    public CardStatusModAddRqImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDSELKEY$0 = 
        new javax.xml.namespace.QName("", "CardSelKey");
    private static final javax.xml.namespace.QName CARDINFO$2 = 
        new javax.xml.namespace.QName("", "CardInfo");
    private static final javax.xml.namespace.QName CONTROLS$4 = 
        new javax.xml.namespace.QName("", "Controls");
    
    
    /**
     * Gets the "CardSelKey" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType getCardSelKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType)get_store().find_element_user(CARDSELKEY$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CardSelKey" element
     */
    public void setCardSelKey(com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType cardSelKey)
    {
        generatedSetterHelperImpl(cardSelKey, CARDSELKEY$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CardSelKey" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType addNewCardSelKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType)get_store().add_element_user(CARDSELKEY$0);
            return target;
        }
    }
    
    /**
     * Gets the "CardInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardInfoType getCardInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardInfoType)get_store().find_element_user(CARDINFO$2, 0);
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
    public void setCardInfo(com.cibeg.www.esb.financial.objects.v6_0.cards.CardInfoType cardInfo)
    {
        generatedSetterHelperImpl(cardInfo, CARDINFO$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CardInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardInfoType addNewCardInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardInfoType)get_store().add_element_user(CARDINFO$2);
            return target;
        }
    }
    
    /**
     * Gets the "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType getControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType)get_store().find_element_user(CONTROLS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Controls" element
     */
    public boolean isSetControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONTROLS$4) != 0;
        }
    }
    
    /**
     * Sets the "Controls" element
     */
    public void setControls(com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType controls)
    {
        generatedSetterHelperImpl(controls, CONTROLS$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType addNewControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType)get_store().add_element_user(CONTROLS$4);
            return target;
        }
    }
    
    /**
     * Unsets the "Controls" element
     */
    public void unsetControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONTROLS$4, 0);
        }
    }
}
