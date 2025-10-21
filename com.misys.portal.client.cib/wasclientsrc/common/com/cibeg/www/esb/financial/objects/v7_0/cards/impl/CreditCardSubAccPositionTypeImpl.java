/*
 * XML Type:  CreditCardSubAccPositionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardSubAccPositionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML CreditCardSubAccPositionType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class CreditCardSubAccPositionTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardSubAccPositionType
{
    private static final long serialVersionUID = 1L;
    
    public CreditCardSubAccPositionTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDACCTIDENT$0 = 
        new javax.xml.namespace.QName("", "CardAcctIdent");
    private static final javax.xml.namespace.QName CARDSUBACCTIDENT$2 = 
        new javax.xml.namespace.QName("", "CardSubAcctIdent");
    private static final javax.xml.namespace.QName CARDACCTPRIORITY$4 = 
        new javax.xml.namespace.QName("", "CardAcctPriority");
    private static final javax.xml.namespace.QName SUBACCTBAL$6 = 
        new javax.xml.namespace.QName("", "SubAcctBal");
    private static final javax.xml.namespace.QName SUBACCTTYPE$8 = 
        new javax.xml.namespace.QName("", "SubAcctType");
    private static final javax.xml.namespace.QName DEBITCREDIT$10 = 
        new javax.xml.namespace.QName("", "DebitCredit");
    
    
    /**
     * Gets the "CardAcctIdent" element
     */
    public java.lang.String getCardAcctIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDACCTIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardAcctIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetCardAcctIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CARDACCTIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardAcctIdent" element
     */
    public boolean isSetCardAcctIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDACCTIDENT$0) != 0;
        }
    }
    
    /**
     * Sets the "CardAcctIdent" element
     */
    public void setCardAcctIdent(java.lang.String cardAcctIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDACCTIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDACCTIDENT$0);
            }
            target.setStringValue(cardAcctIdent);
        }
    }
    
    /**
     * Sets (as xml) the "CardAcctIdent" element
     */
    public void xsetCardAcctIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type cardAcctIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CARDACCTIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(CARDACCTIDENT$0);
            }
            target.set(cardAcctIdent);
        }
    }
    
    /**
     * Unsets the "CardAcctIdent" element
     */
    public void unsetCardAcctIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDACCTIDENT$0, 0);
        }
    }
    
    /**
     * Gets the "CardSubAcctIdent" element
     */
    public java.lang.String getCardSubAcctIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSUBACCTIDENT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardSubAcctIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetCardSubAcctIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CARDSUBACCTIDENT$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CardSubAcctIdent" element
     */
    public void setCardSubAcctIdent(java.lang.String cardSubAcctIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSUBACCTIDENT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDSUBACCTIDENT$2);
            }
            target.setStringValue(cardSubAcctIdent);
        }
    }
    
    /**
     * Sets (as xml) the "CardSubAcctIdent" element
     */
    public void xsetCardSubAcctIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type cardSubAcctIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CARDSUBACCTIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(CARDSUBACCTIDENT$2);
            }
            target.set(cardSubAcctIdent);
        }
    }
    
    /**
     * Gets the "CardAcctPriority" element
     */
    public long getCardAcctPriority()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDACCTPRIORITY$4, 0);
            if (target == null)
            {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardAcctPriority" element
     */
    public org.apache.xmlbeans.XmlLong xgetCardAcctPriority()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(CARDACCTPRIORITY$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardAcctPriority" element
     */
    public boolean isSetCardAcctPriority()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDACCTPRIORITY$4) != 0;
        }
    }
    
    /**
     * Sets the "CardAcctPriority" element
     */
    public void setCardAcctPriority(long cardAcctPriority)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDACCTPRIORITY$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDACCTPRIORITY$4);
            }
            target.setLongValue(cardAcctPriority);
        }
    }
    
    /**
     * Sets (as xml) the "CardAcctPriority" element
     */
    public void xsetCardAcctPriority(org.apache.xmlbeans.XmlLong cardAcctPriority)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(CARDACCTPRIORITY$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(CARDACCTPRIORITY$4);
            }
            target.set(cardAcctPriority);
        }
    }
    
    /**
     * Unsets the "CardAcctPriority" element
     */
    public void unsetCardAcctPriority()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDACCTPRIORITY$4, 0);
        }
    }
    
    /**
     * Gets the "SubAcctBal" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType getSubAcctBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType)get_store().find_element_user(SUBACCTBAL$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SubAcctBal" element
     */
    public boolean isSetSubAcctBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SUBACCTBAL$6) != 0;
        }
    }
    
    /**
     * Sets the "SubAcctBal" element
     */
    public void setSubAcctBal(com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType subAcctBal)
    {
        generatedSetterHelperImpl(subAcctBal, SUBACCTBAL$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "SubAcctBal" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType addNewSubAcctBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType)get_store().add_element_user(SUBACCTBAL$6);
            return target;
        }
    }
    
    /**
     * Unsets the "SubAcctBal" element
     */
    public void unsetSubAcctBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SUBACCTBAL$6, 0);
        }
    }
    
    /**
     * Gets the "SubAcctType" element
     */
    public java.lang.String getSubAcctType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACCTTYPE$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SubAcctType" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.SubAcctTypeEnumType xgetSubAcctType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.SubAcctTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.SubAcctTypeEnumType)get_store().find_element_user(SUBACCTTYPE$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "SubAcctType" element
     */
    public boolean isSetSubAcctType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SUBACCTTYPE$8) != 0;
        }
    }
    
    /**
     * Sets the "SubAcctType" element
     */
    public void setSubAcctType(java.lang.String subAcctType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUBACCTTYPE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUBACCTTYPE$8);
            }
            target.setStringValue(subAcctType);
        }
    }
    
    /**
     * Sets (as xml) the "SubAcctType" element
     */
    public void xsetSubAcctType(com.cibeg.www.esb.common.v7_0.enums.SubAcctTypeEnumType subAcctType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.SubAcctTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.SubAcctTypeEnumType)get_store().find_element_user(SUBACCTTYPE$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.SubAcctTypeEnumType)get_store().add_element_user(SUBACCTTYPE$8);
            }
            target.set(subAcctType);
        }
    }
    
    /**
     * Unsets the "SubAcctType" element
     */
    public void unsetSubAcctType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SUBACCTTYPE$8, 0);
        }
    }
    
    /**
     * Gets the "DebitCredit" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.DebitCreditEnumType.Enum getDebitCredit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEBITCREDIT$10, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v7_0.enums.DebitCreditEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "DebitCredit" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.DebitCreditEnumType xgetDebitCredit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.DebitCreditEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.DebitCreditEnumType)get_store().find_element_user(DEBITCREDIT$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "DebitCredit" element
     */
    public boolean isSetDebitCredit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DEBITCREDIT$10) != 0;
        }
    }
    
    /**
     * Sets the "DebitCredit" element
     */
    public void setDebitCredit(com.cibeg.www.esb.common.v7_0.enums.DebitCreditEnumType.Enum debitCredit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEBITCREDIT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DEBITCREDIT$10);
            }
            target.setEnumValue(debitCredit);
        }
    }
    
    /**
     * Sets (as xml) the "DebitCredit" element
     */
    public void xsetDebitCredit(com.cibeg.www.esb.common.v7_0.enums.DebitCreditEnumType debitCredit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.DebitCreditEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.DebitCreditEnumType)get_store().find_element_user(DEBITCREDIT$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.DebitCreditEnumType)get_store().add_element_user(DEBITCREDIT$10);
            }
            target.set(debitCredit);
        }
    }
    
    /**
     * Unsets the "DebitCredit" element
     */
    public void unsetDebitCredit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DEBITCREDIT$10, 0);
        }
    }
}
