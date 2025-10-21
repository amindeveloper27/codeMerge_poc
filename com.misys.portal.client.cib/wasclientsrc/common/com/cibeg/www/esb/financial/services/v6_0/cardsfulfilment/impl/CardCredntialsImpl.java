/*
 * XML Type:  CardCredntials
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.impl;
/**
 * An XML CardCredntials(@http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment).
 *
 * This is a complex type.
 */
public class CardCredntialsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials
{
    private static final long serialVersionUID = 1L;
    
    public CardCredntialsImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDSELKEY$0 = 
        new javax.xml.namespace.QName("", "CardSelKey");
    private static final javax.xml.namespace.QName SENDSMSFLAG$2 = 
        new javax.xml.namespace.QName("", "SendSMSFlag");
    private static final javax.xml.namespace.QName PIN$4 = 
        new javax.xml.namespace.QName("", "Pin");
    private static final javax.xml.namespace.QName ACTION$6 = 
        new javax.xml.namespace.QName("", "Action");
    
    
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
     * Gets the "SendSMSFlag" element
     */
    public boolean getSendSMSFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDSMSFLAG$2, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "SendSMSFlag" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetSendSMSFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SENDSMSFLAG$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SendSMSFlag" element
     */
    public void setSendSMSFlag(boolean sendSMSFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDSMSFLAG$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDSMSFLAG$2);
            }
            target.setBooleanValue(sendSMSFlag);
        }
    }
    
    /**
     * Sets (as xml) the "SendSMSFlag" element
     */
    public void xsetSendSMSFlag(org.apache.xmlbeans.XmlBoolean sendSMSFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SENDSMSFLAG$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(SENDSMSFLAG$2);
            }
            target.set(sendSMSFlag);
        }
    }
    
    /**
     * Gets the "Pin" element
     */
    public java.lang.String getPin()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PIN$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Pin" element
     */
    public org.apache.xmlbeans.XmlString xgetPin()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PIN$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Pin" element
     */
    public void setPin(java.lang.String pin)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PIN$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PIN$4);
            }
            target.setStringValue(pin);
        }
    }
    
    /**
     * Sets (as xml) the "Pin" element
     */
    public void xsetPin(org.apache.xmlbeans.XmlString pin)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PIN$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PIN$4);
            }
            target.set(pin);
        }
    }
    
    /**
     * Gets the "Action" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials.Action.Enum getAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTION$6, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials.Action.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "Action" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials.Action xgetAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials.Action target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials.Action)get_store().find_element_user(ACTION$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Action" element
     */
    public void setAction(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials.Action.Enum action)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTION$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTION$6);
            }
            target.setEnumValue(action);
        }
    }
    
    /**
     * Sets (as xml) the "Action" element
     */
    public void xsetAction(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials.Action action)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials.Action target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials.Action)get_store().find_element_user(ACTION$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials.Action)get_store().add_element_user(ACTION$6);
            }
            target.set(action);
        }
    }
    /**
     * An XML Action(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials$Action.
     */
    public static class ActionImpl extends org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx implements com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials.Action
    {
        private static final long serialVersionUID = 1L;
        
        public ActionImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected ActionImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
