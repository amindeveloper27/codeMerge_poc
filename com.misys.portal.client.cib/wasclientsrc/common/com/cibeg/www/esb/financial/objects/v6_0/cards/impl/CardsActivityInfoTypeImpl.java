/*
 * XML Type:  cardsActivityInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cards.CardsActivityInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cards.impl;
/**
 * An XML cardsActivityInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/cards).
 *
 * This is a complex type.
 */
public class CardsActivityInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cards.CardsActivityInfoType
{
    private static final long serialVersionUID = 1L;
    
    public CardsActivityInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDACTIVITYINFO$0 = 
        new javax.xml.namespace.QName("", "CardActivityInfo");
    
    
    /**
     * Gets array of all "CardActivityInfo" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType[] getCardActivityInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CARDACTIVITYINFO$0, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType[] result = new com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CardActivityInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType getCardActivityInfoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType)get_store().find_element_user(CARDACTIVITYINFO$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CardActivityInfo" element
     */
    public int sizeOfCardActivityInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDACTIVITYINFO$0);
        }
    }
    
    /**
     * Sets array of all "CardActivityInfo" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setCardActivityInfoArray(com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType[] cardActivityInfoArray)
    {
        check_orphaned();
        arraySetterHelper(cardActivityInfoArray, CARDACTIVITYINFO$0);
    }
    
    /**
     * Sets ith "CardActivityInfo" element
     */
    public void setCardActivityInfoArray(int i, com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType cardActivityInfo)
    {
        generatedSetterHelperImpl(cardActivityInfo, CARDACTIVITYINFO$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CardActivityInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType insertNewCardActivityInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType)get_store().insert_element_user(CARDACTIVITYINFO$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CardActivityInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType addNewCardActivityInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardActivityInfoType)get_store().add_element_user(CARDACTIVITYINFO$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "CardActivityInfo" element
     */
    public void removeCardActivityInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDACTIVITYINFO$0, i);
        }
    }
}
