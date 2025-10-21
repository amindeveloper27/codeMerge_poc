/*
 * XML Type:  CardStatusType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML CardStatusType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class CardStatusTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType
{
    private static final long serialVersionUID = 1L;
    
    public CardStatusTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDSTATUSCODE$0 = 
        new javax.xml.namespace.QName("", "CardStatusCode");
    private static final javax.xml.namespace.QName STATUSDESC$2 = 
        new javax.xml.namespace.QName("", "StatusDesc");
    private static final javax.xml.namespace.QName EFFDT$4 = 
        new javax.xml.namespace.QName("", "EffDt");
    private static final javax.xml.namespace.QName APPROVALIDENT$6 = 
        new javax.xml.namespace.QName("", "ApprovalIdent");
    private static final javax.xml.namespace.QName STATUSMODBY$8 = 
        new javax.xml.namespace.QName("", "StatusModBy");
    private static final javax.xml.namespace.QName CARDSTATUSACTION$10 = 
        new javax.xml.namespace.QName("", "CardStatusAction");
    private static final javax.xml.namespace.QName STATUSREASON$12 = 
        new javax.xml.namespace.QName("", "StatusReason");
    
    
    /**
     * Gets the "CardStatusCode" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusCode.Enum getCardStatusCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSTATUSCODE$0, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusCode.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardStatusCode" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusCode xgetCardStatusCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusCode target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusCode)get_store().find_element_user(CARDSTATUSCODE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardStatusCode" element
     */
    public boolean isSetCardStatusCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDSTATUSCODE$0) != 0;
        }
    }
    
    /**
     * Sets the "CardStatusCode" element
     */
    public void setCardStatusCode(com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusCode.Enum cardStatusCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSTATUSCODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDSTATUSCODE$0);
            }
            target.setEnumValue(cardStatusCode);
        }
    }
    
    /**
     * Sets (as xml) the "CardStatusCode" element
     */
    public void xsetCardStatusCode(com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusCode cardStatusCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusCode target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusCode)get_store().find_element_user(CARDSTATUSCODE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusCode)get_store().add_element_user(CARDSTATUSCODE$0);
            }
            target.set(cardStatusCode);
        }
    }
    
    /**
     * Unsets the "CardStatusCode" element
     */
    public void unsetCardStatusCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDSTATUSCODE$0, 0);
        }
    }
    
    /**
     * Gets the "StatusDesc" element
     */
    public java.lang.String getStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSDESC$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StatusDesc" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.C255Type xgetStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C255Type)get_store().find_element_user(STATUSDESC$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "StatusDesc" element
     */
    public boolean isSetStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATUSDESC$2) != 0;
        }
    }
    
    /**
     * Sets the "StatusDesc" element
     */
    public void setStatusDesc(java.lang.String statusDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSDESC$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STATUSDESC$2);
            }
            target.setStringValue(statusDesc);
        }
    }
    
    /**
     * Sets (as xml) the "StatusDesc" element
     */
    public void xsetStatusDesc(com.cibeg.www.esb.common.v7_0.simpletypes.C255Type statusDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C255Type)get_store().find_element_user(STATUSDESC$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.C255Type)get_store().add_element_user(STATUSDESC$2);
            }
            target.set(statusDesc);
        }
    }
    
    /**
     * Unsets the "StatusDesc" element
     */
    public void unsetStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATUSDESC$2, 0);
        }
    }
    
    /**
     * Gets the "EffDt" element
     */
    public java.util.Calendar getEffDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EFFDT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "EffDt" element
     */
    public org.apache.xmlbeans.XmlDateTime xgetEffDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDateTime target = null;
            target = (org.apache.xmlbeans.XmlDateTime)get_store().find_element_user(EFFDT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "EffDt" element
     */
    public boolean isSetEffDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EFFDT$4) != 0;
        }
    }
    
    /**
     * Sets the "EffDt" element
     */
    public void setEffDt(java.util.Calendar effDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EFFDT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EFFDT$4);
            }
            target.setCalendarValue(effDt);
        }
    }
    
    /**
     * Sets (as xml) the "EffDt" element
     */
    public void xsetEffDt(org.apache.xmlbeans.XmlDateTime effDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDateTime target = null;
            target = (org.apache.xmlbeans.XmlDateTime)get_store().find_element_user(EFFDT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDateTime)get_store().add_element_user(EFFDT$4);
            }
            target.set(effDt);
        }
    }
    
    /**
     * Unsets the "EffDt" element
     */
    public void unsetEffDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EFFDT$4, 0);
        }
    }
    
    /**
     * Gets the "ApprovalIdent" element
     */
    public java.lang.String getApprovalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPROVALIDENT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ApprovalIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetApprovalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(APPROVALIDENT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ApprovalIdent" element
     */
    public boolean isSetApprovalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPROVALIDENT$6) != 0;
        }
    }
    
    /**
     * Sets the "ApprovalIdent" element
     */
    public void setApprovalIdent(java.lang.String approvalIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPROVALIDENT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPROVALIDENT$6);
            }
            target.setStringValue(approvalIdent);
        }
    }
    
    /**
     * Sets (as xml) the "ApprovalIdent" element
     */
    public void xsetApprovalIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type approvalIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(APPROVALIDENT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(APPROVALIDENT$6);
            }
            target.set(approvalIdent);
        }
    }
    
    /**
     * Unsets the "ApprovalIdent" element
     */
    public void unsetApprovalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPROVALIDENT$6, 0);
        }
    }
    
    /**
     * Gets the "StatusModBy" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.StatusModBy.Enum getStatusModBy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSMODBY$8, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.StatusModBy.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "StatusModBy" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.StatusModBy xgetStatusModBy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.StatusModBy target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.StatusModBy)get_store().find_element_user(STATUSMODBY$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "StatusModBy" element
     */
    public boolean isSetStatusModBy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATUSMODBY$8) != 0;
        }
    }
    
    /**
     * Sets the "StatusModBy" element
     */
    public void setStatusModBy(com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.StatusModBy.Enum statusModBy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSMODBY$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STATUSMODBY$8);
            }
            target.setEnumValue(statusModBy);
        }
    }
    
    /**
     * Sets (as xml) the "StatusModBy" element
     */
    public void xsetStatusModBy(com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.StatusModBy statusModBy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.StatusModBy target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.StatusModBy)get_store().find_element_user(STATUSMODBY$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.StatusModBy)get_store().add_element_user(STATUSMODBY$8);
            }
            target.set(statusModBy);
        }
    }
    
    /**
     * Unsets the "StatusModBy" element
     */
    public void unsetStatusModBy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATUSMODBY$8, 0);
        }
    }
    
    /**
     * Gets the "CardStatusAction" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusAction.Enum getCardStatusAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSTATUSACTION$10, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusAction.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardStatusAction" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusAction xgetCardStatusAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusAction target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusAction)get_store().find_element_user(CARDSTATUSACTION$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardStatusAction" element
     */
    public boolean isSetCardStatusAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDSTATUSACTION$10) != 0;
        }
    }
    
    /**
     * Sets the "CardStatusAction" element
     */
    public void setCardStatusAction(com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusAction.Enum cardStatusAction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSTATUSACTION$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDSTATUSACTION$10);
            }
            target.setEnumValue(cardStatusAction);
        }
    }
    
    /**
     * Sets (as xml) the "CardStatusAction" element
     */
    public void xsetCardStatusAction(com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusAction cardStatusAction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusAction target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusAction)get_store().find_element_user(CARDSTATUSACTION$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusAction)get_store().add_element_user(CARDSTATUSACTION$10);
            }
            target.set(cardStatusAction);
        }
    }
    
    /**
     * Unsets the "CardStatusAction" element
     */
    public void unsetCardStatusAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDSTATUSACTION$10, 0);
        }
    }
    
    /**
     * Gets the "StatusReason" element
     */
    public java.lang.String getStatusReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSREASON$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StatusReason" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.C80Type xgetStatusReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C80Type)get_store().find_element_user(STATUSREASON$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "StatusReason" element
     */
    public boolean isSetStatusReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATUSREASON$12) != 0;
        }
    }
    
    /**
     * Sets the "StatusReason" element
     */
    public void setStatusReason(java.lang.String statusReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSREASON$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STATUSREASON$12);
            }
            target.setStringValue(statusReason);
        }
    }
    
    /**
     * Sets (as xml) the "StatusReason" element
     */
    public void xsetStatusReason(com.cibeg.www.esb.common.v7_0.simpletypes.C80Type statusReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C80Type)get_store().find_element_user(STATUSREASON$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.C80Type)get_store().add_element_user(STATUSREASON$12);
            }
            target.set(statusReason);
        }
    }
    
    /**
     * Unsets the "StatusReason" element
     */
    public void unsetStatusReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATUSREASON$12, 0);
        }
    }
    /**
     * An XML CardStatusCode(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType$CardStatusCode.
     */
    public static class CardStatusCodeImpl extends org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx implements com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusCode
    {
        private static final long serialVersionUID = 1L;
        
        public CardStatusCodeImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected CardStatusCodeImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML StatusModBy(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType$StatusModBy.
     */
    public static class StatusModByImpl extends org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx implements com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.StatusModBy
    {
        private static final long serialVersionUID = 1L;
        
        public StatusModByImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected StatusModByImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML CardStatusAction(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType$CardStatusAction.
     */
    public static class CardStatusActionImpl extends org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx implements com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusType.CardStatusAction
    {
        private static final long serialVersionUID = 1L;
        
        public CardStatusActionImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected CardStatusActionImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
