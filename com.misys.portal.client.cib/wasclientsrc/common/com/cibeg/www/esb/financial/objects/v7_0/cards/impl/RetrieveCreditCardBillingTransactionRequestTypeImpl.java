/*
 * XML Type:  RetrieveCreditCardBillingTransactionRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML RetrieveCreditCardBillingTransactionRequestType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class RetrieveCreditCardBillingTransactionRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveCreditCardBillingTransactionRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDPARTYIDENT$0 = 
        new javax.xml.namespace.QName("", "CardPartyIdent");
    private static final javax.xml.namespace.QName CARDIDENT$2 = 
        new javax.xml.namespace.QName("", "CardIdent");
    private static final javax.xml.namespace.QName CARDGROUPACCTIDENT$4 = 
        new javax.xml.namespace.QName("", "CardGroupAcctIdent");
    private static final javax.xml.namespace.QName CARDSUBACCTIDENT$6 = 
        new javax.xml.namespace.QName("", "CardSubAcctIdent");
    private static final javax.xml.namespace.QName REPORTTYPE$8 = 
        new javax.xml.namespace.QName("", "ReportType");
    
    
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC11Type xgetCardPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC11Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC11Type)get_store().find_element_user(CARDPARTYIDENT$0, 0);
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
    public void xsetCardPartyIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC11Type cardPartyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC11Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC11Type)get_store().find_element_user(CARDPARTYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC11Type)get_store().add_element_user(CARDPARTYIDENT$0);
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
     * Gets the "CardGroupAcctIdent" element
     */
    public java.lang.String getCardGroupAcctIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDGROUPACCTIDENT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardGroupAcctIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetCardGroupAcctIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CARDGROUPACCTIDENT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardGroupAcctIdent" element
     */
    public boolean isSetCardGroupAcctIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDGROUPACCTIDENT$4) != 0;
        }
    }
    
    /**
     * Sets the "CardGroupAcctIdent" element
     */
    public void setCardGroupAcctIdent(java.lang.String cardGroupAcctIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDGROUPACCTIDENT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDGROUPACCTIDENT$4);
            }
            target.setStringValue(cardGroupAcctIdent);
        }
    }
    
    /**
     * Sets (as xml) the "CardGroupAcctIdent" element
     */
    public void xsetCardGroupAcctIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type cardGroupAcctIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CARDGROUPACCTIDENT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(CARDGROUPACCTIDENT$4);
            }
            target.set(cardGroupAcctIdent);
        }
    }
    
    /**
     * Unsets the "CardGroupAcctIdent" element
     */
    public void unsetCardGroupAcctIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDGROUPACCTIDENT$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSUBACCTIDENT$6, 0);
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
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CARDSUBACCTIDENT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardSubAcctIdent" element
     */
    public boolean isSetCardSubAcctIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDSUBACCTIDENT$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSUBACCTIDENT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDSUBACCTIDENT$6);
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
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CARDSUBACCTIDENT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(CARDSUBACCTIDENT$6);
            }
            target.set(cardSubAcctIdent);
        }
    }
    
    /**
     * Unsets the "CardSubAcctIdent" element
     */
    public void unsetCardSubAcctIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDSUBACCTIDENT$6, 0);
        }
    }
    
    /**
     * Gets the "ReportType" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.CreditCardBillingReportTypeEnumType.Enum getReportType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPORTTYPE$8, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v7_0.enums.CreditCardBillingReportTypeEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReportType" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.CreditCardBillingReportTypeEnumType xgetReportType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.CreditCardBillingReportTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.CreditCardBillingReportTypeEnumType)get_store().find_element_user(REPORTTYPE$8, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ReportType" element
     */
    public void setReportType(com.cibeg.www.esb.common.v7_0.enums.CreditCardBillingReportTypeEnumType.Enum reportType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPORTTYPE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REPORTTYPE$8);
            }
            target.setEnumValue(reportType);
        }
    }
    
    /**
     * Sets (as xml) the "ReportType" element
     */
    public void xsetReportType(com.cibeg.www.esb.common.v7_0.enums.CreditCardBillingReportTypeEnumType reportType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.CreditCardBillingReportTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.CreditCardBillingReportTypeEnumType)get_store().find_element_user(REPORTTYPE$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.CreditCardBillingReportTypeEnumType)get_store().add_element_user(REPORTTYPE$8);
            }
            target.set(reportType);
        }
    }
}
