/*
 * XML Type:  FinancialloadType
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.FinancialloadType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.impl;
/**
 * An XML FinancialloadType(@http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment).
 *
 * This is a complex type.
 */
public class FinancialloadTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.FinancialloadType
{
    private static final long serialVersionUID = 1L;
    
    public FinancialloadTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACTION$0 = 
        new javax.xml.namespace.QName("", "Action");
    private static final javax.xml.namespace.QName LOADINFO$2 = 
        new javax.xml.namespace.QName("", "LoadInfo");
    private static final javax.xml.namespace.QName EXTERNALREFCODE$4 = 
        new javax.xml.namespace.QName("", "ExternalRefCode");
    private static final javax.xml.namespace.QName VALUEDATE$6 = 
        new javax.xml.namespace.QName("", "ValueDate");
    private static final javax.xml.namespace.QName CARDACCOUNTDETAILS$8 = 
        new javax.xml.namespace.QName("", "CardAccountDetails");
    private static final javax.xml.namespace.QName DATETIMEDETAILS$10 = 
        new javax.xml.namespace.QName("", "DateTimeDetails");
    
    
    /**
     * Gets the "Action" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ActionType getAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ActionType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ActionType)get_store().find_element_user(ACTION$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Action" element
     */
    public void setAction(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ActionType action)
    {
        generatedSetterHelperImpl(action, ACTION$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Action" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ActionType addNewAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ActionType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ActionType)get_store().add_element_user(ACTION$0);
            return target;
        }
    }
    
    /**
     * Gets the "LoadInfo" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.LoadInfoType getLoadInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.LoadInfoType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.LoadInfoType)get_store().find_element_user(LOADINFO$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "LoadInfo" element
     */
    public void setLoadInfo(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.LoadInfoType loadInfo)
    {
        generatedSetterHelperImpl(loadInfo, LOADINFO$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LoadInfo" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.LoadInfoType addNewLoadInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.LoadInfoType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.LoadInfoType)get_store().add_element_user(LOADINFO$2);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXTERNALREFCODE$4, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(EXTERNALREFCODE$4, 0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXTERNALREFCODE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXTERNALREFCODE$4);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(EXTERNALREFCODE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(EXTERNALREFCODE$4);
            }
            target.set(externalRefCode);
        }
    }
    
    /**
     * Gets the "ValueDate" element
     */
    public java.util.Calendar getValueDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ValueDate" element
     */
    public org.apache.xmlbeans.XmlDate xgetValueDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDate target = null;
            target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(VALUEDATE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ValueDate" element
     */
    public boolean isSetValueDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(VALUEDATE$6) != 0;
        }
    }
    
    /**
     * Sets the "ValueDate" element
     */
    public void setValueDate(java.util.Calendar valueDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VALUEDATE$6);
            }
            target.setCalendarValue(valueDate);
        }
    }
    
    /**
     * Sets (as xml) the "ValueDate" element
     */
    public void xsetValueDate(org.apache.xmlbeans.XmlDate valueDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDate target = null;
            target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(VALUEDATE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDate)get_store().add_element_user(VALUEDATE$6);
            }
            target.set(valueDate);
        }
    }
    
    /**
     * Unsets the "ValueDate" element
     */
    public void unsetValueDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(VALUEDATE$6, 0);
        }
    }
    
    /**
     * Gets the "CardAccountDetails" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountDetailsType getCardAccountDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountDetailsType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountDetailsType)get_store().find_element_user(CARDACCOUNTDETAILS$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CardAccountDetails" element
     */
    public void setCardAccountDetails(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountDetailsType cardAccountDetails)
    {
        generatedSetterHelperImpl(cardAccountDetails, CARDACCOUNTDETAILS$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CardAccountDetails" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountDetailsType addNewCardAccountDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountDetailsType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountDetailsType)get_store().add_element_user(CARDACCOUNTDETAILS$8);
            return target;
        }
    }
    
    /**
     * Gets the "DateTimeDetails" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.DateTimeDetailsType getDateTimeDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.DateTimeDetailsType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.DateTimeDetailsType)get_store().find_element_user(DATETIMEDETAILS$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "DateTimeDetails" element
     */
    public boolean isSetDateTimeDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DATETIMEDETAILS$10) != 0;
        }
    }
    
    /**
     * Sets the "DateTimeDetails" element
     */
    public void setDateTimeDetails(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.DateTimeDetailsType dateTimeDetails)
    {
        generatedSetterHelperImpl(dateTimeDetails, DATETIMEDETAILS$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "DateTimeDetails" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.DateTimeDetailsType addNewDateTimeDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.DateTimeDetailsType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.DateTimeDetailsType)get_store().add_element_user(DATETIMEDETAILS$10);
            return target;
        }
    }
    
    /**
     * Unsets the "DateTimeDetails" element
     */
    public void unsetDateTimeDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DATETIMEDETAILS$10, 0);
        }
    }
}
