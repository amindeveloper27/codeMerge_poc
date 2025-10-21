/*
 * XML Type:  CardSelKeysType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML CardSelKeysType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class CardSelKeysTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType
{
    private static final long serialVersionUID = 1L;
    
    public CardSelKeysTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDPARTYIDENT$0 = 
        new javax.xml.namespace.QName("", "CardPartyIdent");
    private static final javax.xml.namespace.QName CARDIDENT$2 = 
        new javax.xml.namespace.QName("", "CardIdent");
    private static final javax.xml.namespace.QName CARDREF$4 = 
        new javax.xml.namespace.QName("", "CardRef");
    private static final javax.xml.namespace.QName CARDTYPE$6 = 
        new javax.xml.namespace.QName("", "CardType");
    private static final javax.xml.namespace.QName FROMDT$8 = 
        new javax.xml.namespace.QName("", "FromDt");
    private static final javax.xml.namespace.QName TODT$10 = 
        new javax.xml.namespace.QName("", "ToDt");
    private static final javax.xml.namespace.QName BRANCHNO$12 = 
        new javax.xml.namespace.QName("", "BranchNo");
    private static final javax.xml.namespace.QName INTERNATIONALFLAG$14 = 
        new javax.xml.namespace.QName("", "InternationalFlag");
    
    
    /**
     * Gets the "CardPartyIdent" element
     */
    public java.lang.String getCardPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDPARTYIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardPartyIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType.CardPartyIdent xgetCardPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType.CardPartyIdent target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType.CardPartyIdent)get_store().find_element_user(CARDPARTYIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CardPartyIdent" element
     */
    public void setCardPartyIdent(java.lang.String cardPartyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDPARTYIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDPARTYIDENT$0);
            }
            target.setStringValue(cardPartyIdent);
        }
    }
    
    /**
     * Sets (as xml) the "CardPartyIdent" element
     */
    public void xsetCardPartyIdent(com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType.CardPartyIdent cardPartyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType.CardPartyIdent target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType.CardPartyIdent)get_store().find_element_user(CARDPARTYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType.CardPartyIdent)get_store().add_element_user(CARDPARTYIDENT$0);
            }
            target.set(cardPartyIdent);
        }
    }
    
    /**
     * Gets the "CardIdent" element
     */
    public java.lang.String getCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDIDENT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CARDIDENT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardIdent" element
     */
    public boolean isSetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDIDENT$2) != 0;
        }
    }
    
    /**
     * Sets the "CardIdent" element
     */
    public void setCardIdent(java.lang.String cardIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDIDENT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDIDENT$2);
            }
            target.setStringValue(cardIdent);
        }
    }
    
    /**
     * Sets (as xml) the "CardIdent" element
     */
    public void xsetCardIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type cardIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CARDIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(CARDIDENT$2);
            }
            target.set(cardIdent);
        }
    }
    
    /**
     * Unsets the "CardIdent" element
     */
    public void unsetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDIDENT$2, 0);
        }
    }
    
    /**
     * Gets the "CardRef" element
     */
    public java.lang.String getCardRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDREF$4, 0);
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetCardRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CARDREF$4, 0);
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
            return get_store().count_elements(CARDREF$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDREF$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDREF$4);
            }
            target.setStringValue(cardRef);
        }
    }
    
    /**
     * Sets (as xml) the "CardRef" element
     */
    public void xsetCardRef(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type cardRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CARDREF$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(CARDREF$4);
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
            get_store().remove_element(CARDREF$4, 0);
        }
    }
    
    /**
     * Gets the "CardType" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType.Enum getCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDTYPE$6, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardType" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType xgetCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType)get_store().find_element_user(CARDTYPE$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CardType" element
     */
    public void setCardType(com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType.Enum cardType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDTYPE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDTYPE$6);
            }
            target.setEnumValue(cardType);
        }
    }
    
    /**
     * Sets (as xml) the "CardType" element
     */
    public void xsetCardType(com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType cardType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType)get_store().find_element_user(CARDTYPE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType)get_store().add_element_user(CARDTYPE$6);
            }
            target.set(cardType);
        }
    }
    
    /**
     * Gets the "FromDt" element
     */
    public java.util.Calendar getFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FROMDT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "FromDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(FROMDT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "FromDt" element
     */
    public boolean isSetFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FROMDT$8) != 0;
        }
    }
    
    /**
     * Sets the "FromDt" element
     */
    public void setFromDt(java.util.Calendar fromDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FROMDT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FROMDT$8);
            }
            target.setCalendarValue(fromDt);
        }
    }
    
    /**
     * Sets (as xml) the "FromDt" element
     */
    public void xsetFromDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType fromDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(FROMDT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(FROMDT$8);
            }
            target.set(fromDt);
        }
    }
    
    /**
     * Unsets the "FromDt" element
     */
    public void unsetFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FROMDT$8, 0);
        }
    }
    
    /**
     * Gets the "ToDt" element
     */
    public java.util.Calendar getToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TODT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ToDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(TODT$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "ToDt" element
     */
    public boolean isSetToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TODT$10) != 0;
        }
    }
    
    /**
     * Sets the "ToDt" element
     */
    public void setToDt(java.util.Calendar toDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TODT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TODT$10);
            }
            target.setCalendarValue(toDt);
        }
    }
    
    /**
     * Sets (as xml) the "ToDt" element
     */
    public void xsetToDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType toDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(TODT$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(TODT$10);
            }
            target.set(toDt);
        }
    }
    
    /**
     * Unsets the "ToDt" element
     */
    public void unsetToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TODT$10, 0);
        }
    }
    
    /**
     * Gets the "BranchNo" element
     */
    public java.lang.String getBranchNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHNO$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BranchNo" element
     */
    public org.apache.xmlbeans.XmlString xgetBranchNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHNO$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "BranchNo" element
     */
    public boolean isSetBranchNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRANCHNO$12) != 0;
        }
    }
    
    /**
     * Sets the "BranchNo" element
     */
    public void setBranchNo(java.lang.String branchNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHNO$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHNO$12);
            }
            target.setStringValue(branchNo);
        }
    }
    
    /**
     * Sets (as xml) the "BranchNo" element
     */
    public void xsetBranchNo(org.apache.xmlbeans.XmlString branchNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHNO$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BRANCHNO$12);
            }
            target.set(branchNo);
        }
    }
    
    /**
     * Unsets the "BranchNo" element
     */
    public void unsetBranchNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRANCHNO$12, 0);
        }
    }
    
    /**
     * Gets the "InternationalFlag" element
     */
    public boolean getInternationalFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERNATIONALFLAG$14, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "InternationalFlag" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetInternationalFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(INTERNATIONALFLAG$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "InternationalFlag" element
     */
    public boolean isSetInternationalFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTERNATIONALFLAG$14) != 0;
        }
    }
    
    /**
     * Sets the "InternationalFlag" element
     */
    public void setInternationalFlag(boolean internationalFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERNATIONALFLAG$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTERNATIONALFLAG$14);
            }
            target.setBooleanValue(internationalFlag);
        }
    }
    
    /**
     * Sets (as xml) the "InternationalFlag" element
     */
    public void xsetInternationalFlag(org.apache.xmlbeans.XmlBoolean internationalFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(INTERNATIONALFLAG$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(INTERNATIONALFLAG$14);
            }
            target.set(internationalFlag);
        }
    }
    
    /**
     * Unsets the "InternationalFlag" element
     */
    public void unsetInternationalFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTERNATIONALFLAG$14, 0);
        }
    }
    /**
     * An XML CardPartyIdent(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType$CardPartyIdent.
     */
    public static class CardPartyIdentImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType.CardPartyIdent
    {
        private static final long serialVersionUID = 1L;
        
        public CardPartyIdentImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected CardPartyIdentImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
