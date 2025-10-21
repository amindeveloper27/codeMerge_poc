/*
 * XML Type:  CreditCardAppInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/loans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.loans.CreditCardAppInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.loans.impl;
/**
 * An XML CreditCardAppInfoType(@http://www.cibeg.com/esb/financial/objects/v5.5/loans).
 *
 * This is a complex type.
 */
public class CreditCardAppInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.loans.CreditCardAppInfoType
{
    private static final long serialVersionUID = 1L;
    
    public CreditCardAppInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDTYPE$0 = 
        new javax.xml.namespace.QName("", "CardType");
    private static final javax.xml.namespace.QName LOANAMT$2 = 
        new javax.xml.namespace.QName("", "LoanAmt");
    private static final javax.xml.namespace.QName CREDITCARDINFO$4 = 
        new javax.xml.namespace.QName("", "CreditCardInfo");
    private static final javax.xml.namespace.QName CARDFEES$6 = 
        new javax.xml.namespace.QName("", "CardFees");
    
    
    /**
     * Gets the "CardType" element
     */
    public java.lang.String getCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDTYPE$0, 0);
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
    public com.cibeg.www.esb.common.v5_5.enums.LOCardTypesEnum xgetCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.LOCardTypesEnum target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.LOCardTypesEnum)get_store().find_element_user(CARDTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardType" element
     */
    public boolean isSetCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDTYPE$0) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDTYPE$0);
            }
            target.setStringValue(cardType);
        }
    }
    
    /**
     * Sets (as xml) the "CardType" element
     */
    public void xsetCardType(com.cibeg.www.esb.common.v5_5.enums.LOCardTypesEnum cardType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.LOCardTypesEnum target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.LOCardTypesEnum)get_store().find_element_user(CARDTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.LOCardTypesEnum)get_store().add_element_user(CARDTYPE$0);
            }
            target.set(cardType);
        }
    }
    
    /**
     * Unsets the "CardType" element
     */
    public void unsetCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDTYPE$0, 0);
        }
    }
    
    /**
     * Gets the "LoanAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getLoanAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(LOANAMT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LoanAmt" element
     */
    public boolean isSetLoanAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANAMT$2) != 0;
        }
    }
    
    /**
     * Sets the "LoanAmt" element
     */
    public void setLoanAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType loanAmt)
    {
        generatedSetterHelperImpl(loanAmt, LOANAMT$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LoanAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewLoanAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(LOANAMT$2);
            return target;
        }
    }
    
    /**
     * Unsets the "LoanAmt" element
     */
    public void unsetLoanAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANAMT$2, 0);
        }
    }
    
    /**
     * Gets the "CreditCardInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.loans.CreditCardInfoType getCreditCardInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.loans.CreditCardInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.loans.CreditCardInfoType)get_store().find_element_user(CREDITCARDINFO$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CreditCardInfo" element
     */
    public void setCreditCardInfo(com.cibeg.www.esb.financial.objects.v5_5.loans.CreditCardInfoType creditCardInfo)
    {
        generatedSetterHelperImpl(creditCardInfo, CREDITCARDINFO$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CreditCardInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.loans.CreditCardInfoType addNewCreditCardInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.loans.CreditCardInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.loans.CreditCardInfoType)get_store().add_element_user(CREDITCARDINFO$4);
            return target;
        }
    }
    
    /**
     * Gets the "CardFees" element
     */
    public java.lang.String getCardFees()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDFEES$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardFees" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type xgetCardFees()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type)get_store().find_element_user(CARDFEES$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardFees" element
     */
    public boolean isSetCardFees()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDFEES$6) != 0;
        }
    }
    
    /**
     * Sets the "CardFees" element
     */
    public void setCardFees(java.lang.String cardFees)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDFEES$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDFEES$6);
            }
            target.setStringValue(cardFees);
        }
    }
    
    /**
     * Sets (as xml) the "CardFees" element
     */
    public void xsetCardFees(com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type cardFees)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type)get_store().find_element_user(CARDFEES$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type)get_store().add_element_user(CARDFEES$6);
            }
            target.set(cardFees);
        }
    }
    
    /**
     * Unsets the "CardFees" element
     */
    public void unsetCardFees()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDFEES$6, 0);
        }
    }
}
