/*
 * XML Type:  IssueCardResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.IssueCardResponse
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.impl;
/**
 * An XML IssueCardResponse(@http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment).
 *
 * This is a complex type.
 */
public class IssueCardResponseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.IssueCardResponse
{
    private static final long serialVersionUID = 1L;
    
    public IssueCardResponseImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDREF$0 = 
        new javax.xml.namespace.QName("", "CardRef");
    private static final javax.xml.namespace.QName STATUSREC$2 = 
        new javax.xml.namespace.QName("", "StatusRec");
    
    
    /**
     * Gets the "CardRef" element
     */
    public java.lang.String getCardRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDREF$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardRef" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetCardRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(CARDREF$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardRef" element
     */
    public boolean isSetCardRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDREF$0) != 0;
        }
    }
    
    /**
     * Sets the "CardRef" element
     */
    public void setCardRef(java.lang.String cardRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDREF$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDREF$0);
            }
            target.setStringValue(cardRef);
        }
    }
    
    /**
     * Sets (as xml) the "CardRef" element
     */
    public void xsetCardRef(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type cardRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(CARDREF$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(CARDREF$0);
            }
            target.set(cardRef);
        }
    }
    
    /**
     * Unsets the "CardRef" element
     */
    public void unsetCardRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDREF$0, 0);
        }
    }
    
    /**
     * Gets the "StatusRec" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType getStatusRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType)get_store().find_element_user(STATUSREC$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "StatusRec" element
     */
    public boolean isSetStatusRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATUSREC$2) != 0;
        }
    }
    
    /**
     * Sets the "StatusRec" element
     */
    public void setStatusRec(com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType statusRec)
    {
        generatedSetterHelperImpl(statusRec, STATUSREC$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "StatusRec" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType addNewStatusRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType)get_store().add_element_user(STATUSREC$2);
            return target;
        }
    }
    
    /**
     * Unsets the "StatusRec" element
     */
    public void unsetStatusRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATUSREC$2, 0);
        }
    }
}
