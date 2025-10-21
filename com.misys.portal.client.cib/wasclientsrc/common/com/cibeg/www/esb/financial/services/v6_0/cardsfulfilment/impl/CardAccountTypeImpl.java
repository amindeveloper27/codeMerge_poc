/*
 * XML Type:  CardAccountType
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.impl;
/**
 * An XML CardAccountType(@http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment).
 *
 * This is a complex type.
 */
public class CardAccountTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType
{
    private static final long serialVersionUID = 1L;
    
    public CardAccountTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LOADAMOUNT$0 = 
        new javax.xml.namespace.QName("", "LoadAmount");
    private static final javax.xml.namespace.QName BILLINGAMOUNT$2 = 
        new javax.xml.namespace.QName("", "BillingAmount");
    private static final javax.xml.namespace.QName COMMISSION$4 = 
        new javax.xml.namespace.QName("", "Commission");
    private static final javax.xml.namespace.QName FOREXRATE$6 = 
        new javax.xml.namespace.QName("", "ForexRate");
    private static final javax.xml.namespace.QName AVAILABLEBALANCE$8 = 
        new javax.xml.namespace.QName("", "AvailableBalance");
    private static final javax.xml.namespace.QName BLOCKEDAMOUNT$10 = 
        new javax.xml.namespace.QName("", "BlockedAmount");
    
    
    /**
     * Gets the "LoadAmount" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType getLoadAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType)get_store().find_element_user(LOADAMOUNT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LoadAmount" element
     */
    public boolean isSetLoadAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOADAMOUNT$0) != 0;
        }
    }
    
    /**
     * Sets the "LoadAmount" element
     */
    public void setLoadAmount(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType loadAmount)
    {
        generatedSetterHelperImpl(loadAmount, LOADAMOUNT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LoadAmount" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType addNewLoadAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType)get_store().add_element_user(LOADAMOUNT$0);
            return target;
        }
    }
    
    /**
     * Unsets the "LoadAmount" element
     */
    public void unsetLoadAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOADAMOUNT$0, 0);
        }
    }
    
    /**
     * Gets the "BillingAmount" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType getBillingAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType)get_store().find_element_user(BILLINGAMOUNT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "BillingAmount" element
     */
    public boolean isSetBillingAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BILLINGAMOUNT$2) != 0;
        }
    }
    
    /**
     * Sets the "BillingAmount" element
     */
    public void setBillingAmount(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType billingAmount)
    {
        generatedSetterHelperImpl(billingAmount, BILLINGAMOUNT$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "BillingAmount" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType addNewBillingAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType)get_store().add_element_user(BILLINGAMOUNT$2);
            return target;
        }
    }
    
    /**
     * Unsets the "BillingAmount" element
     */
    public void unsetBillingAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BILLINGAMOUNT$2, 0);
        }
    }
    
    /**
     * Gets the "Commission" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType getCommission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType)get_store().find_element_user(COMMISSION$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Commission" element
     */
    public boolean isSetCommission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMISSION$4) != 0;
        }
    }
    
    /**
     * Sets the "Commission" element
     */
    public void setCommission(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType commission)
    {
        generatedSetterHelperImpl(commission, COMMISSION$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Commission" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType addNewCommission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType)get_store().add_element_user(COMMISSION$4);
            return target;
        }
    }
    
    /**
     * Unsets the "Commission" element
     */
    public void unsetCommission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMISSION$4, 0);
        }
    }
    
    /**
     * Gets the "ForexRate" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType getForexRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType)get_store().find_element_user(FOREXRATE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ForexRate" element
     */
    public boolean isSetForexRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FOREXRATE$6) != 0;
        }
    }
    
    /**
     * Sets the "ForexRate" element
     */
    public void setForexRate(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType forexRate)
    {
        generatedSetterHelperImpl(forexRate, FOREXRATE$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ForexRate" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType addNewForexRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType)get_store().add_element_user(FOREXRATE$6);
            return target;
        }
    }
    
    /**
     * Unsets the "ForexRate" element
     */
    public void unsetForexRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FOREXRATE$6, 0);
        }
    }
    
    /**
     * Gets the "AvailableBalance" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType getAvailableBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType)get_store().find_element_user(AVAILABLEBALANCE$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AvailableBalance" element
     */
    public boolean isSetAvailableBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AVAILABLEBALANCE$8) != 0;
        }
    }
    
    /**
     * Sets the "AvailableBalance" element
     */
    public void setAvailableBalance(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType availableBalance)
    {
        generatedSetterHelperImpl(availableBalance, AVAILABLEBALANCE$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AvailableBalance" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType addNewAvailableBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType)get_store().add_element_user(AVAILABLEBALANCE$8);
            return target;
        }
    }
    
    /**
     * Unsets the "AvailableBalance" element
     */
    public void unsetAvailableBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AVAILABLEBALANCE$8, 0);
        }
    }
    
    /**
     * Gets the "BlockedAmount" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType getBlockedAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType)get_store().find_element_user(BLOCKEDAMOUNT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "BlockedAmount" element
     */
    public boolean isSetBlockedAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BLOCKEDAMOUNT$10) != 0;
        }
    }
    
    /**
     * Sets the "BlockedAmount" element
     */
    public void setBlockedAmount(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType blockedAmount)
    {
        generatedSetterHelperImpl(blockedAmount, BLOCKEDAMOUNT$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "BlockedAmount" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType addNewBlockedAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType)get_store().add_element_user(BLOCKEDAMOUNT$10);
            return target;
        }
    }
    
    /**
     * Unsets the "BlockedAmount" element
     */
    public void unsetBlockedAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BLOCKEDAMOUNT$10, 0);
        }
    }
}
