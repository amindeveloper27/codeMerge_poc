/*
 * XML Type:  ExecuteCardFulfilmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.impl;
/**
 * An XML ExecuteCardFulfilmentRequestType(@http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment).
 *
 * This is a complex type.
 */
public class ExecuteCardFulfilmentRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentRequestType
{
    private static final long serialVersionUID = 1L;
    
    public ExecuteCardFulfilmentRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FINANCIALLOAD$0 = 
        new javax.xml.namespace.QName("", "Financialload");
    private static final javax.xml.namespace.QName CARDTYPE$2 = 
        new javax.xml.namespace.QName("", "CardType");
    
    
    /**
     * Gets the "Financialload" element
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType getFinancialload()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType target = null;
            target = (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType)get_store().find_element_user(FINANCIALLOAD$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Financialload" element
     */
    public boolean isSetFinancialload()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FINANCIALLOAD$0) != 0;
        }
    }
    
    /**
     * Sets the "Financialload" element
     */
    public void setFinancialload(com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType financialload)
    {
        generatedSetterHelperImpl(financialload, FINANCIALLOAD$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Financialload" element
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType addNewFinancialload()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType target = null;
            target = (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType)get_store().add_element_user(FINANCIALLOAD$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Financialload" element
     */
    public void unsetFinancialload()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FINANCIALLOAD$0, 0);
        }
    }
    
    /**
     * Gets the "CardType" element
     */
    public java.lang.String getCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDTYPE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardType" element
     */
    public org.apache.xmlbeans.XmlString xgetCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDTYPE$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CardType" element
     */
    public void setCardType(java.lang.String cardType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDTYPE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDTYPE$2);
            }
            target.setStringValue(cardType);
        }
    }
    
    /**
     * Sets (as xml) the "CardType" element
     */
    public void xsetCardType(org.apache.xmlbeans.XmlString cardType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDTYPE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CARDTYPE$2);
            }
            target.set(cardType);
        }
    }
}
