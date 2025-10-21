/*
 * XML Type:  CardAdminRqType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.CardAdminRqType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML CardAdminRqType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class CardAdminRqTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.CardAdminRqType
{
    private static final long serialVersionUID = 1L;
    
    public CardAdminRqTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDSELKEY$0 = 
        new javax.xml.namespace.QName("", "CardselKey");
    private static final javax.xml.namespace.QName EXPDT$2 = 
        new javax.xml.namespace.QName("", "ExpDt");
    private static final javax.xml.namespace.QName PIN$4 = 
        new javax.xml.namespace.QName("", "PIN");
    private static final javax.xml.namespace.QName ACTIONTYPE$6 = 
        new javax.xml.namespace.QName("", "ActionType");
    private static final javax.xml.namespace.QName CORRESPONDENCEINFO$8 = 
        new javax.xml.namespace.QName("", "CorrespondenceInfo");
    
    
    /**
     * Gets the "CardselKey" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType getCardselKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType)get_store().find_element_user(CARDSELKEY$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CardselKey" element
     */
    public void setCardselKey(com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType cardselKey)
    {
        generatedSetterHelperImpl(cardselKey, CARDSELKEY$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CardselKey" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType addNewCardselKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType)get_store().add_element_user(CARDSELKEY$0);
            return target;
        }
    }
    
    /**
     * Gets the "ExpDt" element
     */
    public java.lang.String getExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPDT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ExpDt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType xgetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType)get_store().find_element_user(EXPDT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "ExpDt" element
     */
    public boolean isSetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EXPDT$2) != 0;
        }
    }
    
    /**
     * Sets the "ExpDt" element
     */
    public void setExpDt(java.lang.String expDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPDT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPDT$2);
            }
            target.setStringValue(expDt);
        }
    }
    
    /**
     * Sets (as xml) the "ExpDt" element
     */
    public void xsetExpDt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType expDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType)get_store().find_element_user(EXPDT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType)get_store().add_element_user(EXPDT$2);
            }
            target.set(expDt);
        }
    }
    
    /**
     * Unsets the "ExpDt" element
     */
    public void unsetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EXPDT$2, 0);
        }
    }
    
    /**
     * Gets the "PIN" element
     */
    public java.lang.String getPIN()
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
     * Gets (as xml) the "PIN" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetPIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(PIN$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "PIN" element
     */
    public boolean isSetPIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PIN$4) != 0;
        }
    }
    
    /**
     * Sets the "PIN" element
     */
    public void setPIN(java.lang.String pin)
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
     * Sets (as xml) the "PIN" element
     */
    public void xsetPIN(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type pin)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(PIN$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(PIN$4);
            }
            target.set(pin);
        }
    }
    
    /**
     * Unsets the "PIN" element
     */
    public void unsetPIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PIN$4, 0);
        }
    }
    
    /**
     * Gets the "ActionType" element
     */
    public java.lang.String getActionType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIONTYPE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActionType" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.CardAdminstrationActionTypeEnumType xgetActionType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.CardAdminstrationActionTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.CardAdminstrationActionTypeEnumType)get_store().find_element_user(ACTIONTYPE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ActionType" element
     */
    public boolean isSetActionType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTIONTYPE$6) != 0;
        }
    }
    
    /**
     * Sets the "ActionType" element
     */
    public void setActionType(java.lang.String actionType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIONTYPE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIONTYPE$6);
            }
            target.setStringValue(actionType);
        }
    }
    
    /**
     * Sets (as xml) the "ActionType" element
     */
    public void xsetActionType(com.cibeg.www.esb.common.v7_0.enums.CardAdminstrationActionTypeEnumType actionType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.CardAdminstrationActionTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.CardAdminstrationActionTypeEnumType)get_store().find_element_user(ACTIONTYPE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.CardAdminstrationActionTypeEnumType)get_store().add_element_user(ACTIONTYPE$6);
            }
            target.set(actionType);
        }
    }
    
    /**
     * Unsets the "ActionType" element
     */
    public void unsetActionType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTIONTYPE$6, 0);
        }
    }
    
    /**
     * Gets the "CorrespondenceInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.correspondence.CrospendanceType getCorrespondenceInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.correspondence.CrospendanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.correspondence.CrospendanceType)get_store().find_element_user(CORRESPONDENCEINFO$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CorrespondenceInfo" element
     */
    public boolean isSetCorrespondenceInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CORRESPONDENCEINFO$8) != 0;
        }
    }
    
    /**
     * Sets the "CorrespondenceInfo" element
     */
    public void setCorrespondenceInfo(com.cibeg.www.esb.financial.objects.v7_0.correspondence.CrospendanceType correspondenceInfo)
    {
        generatedSetterHelperImpl(correspondenceInfo, CORRESPONDENCEINFO$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CorrespondenceInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.correspondence.CrospendanceType addNewCorrespondenceInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.correspondence.CrospendanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.correspondence.CrospendanceType)get_store().add_element_user(CORRESPONDENCEINFO$8);
            return target;
        }
    }
    
    /**
     * Unsets the "CorrespondenceInfo" element
     */
    public void unsetCorrespondenceInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CORRESPONDENCEINFO$8, 0);
        }
    }
}
