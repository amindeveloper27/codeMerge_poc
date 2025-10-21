/*
 * XML Type:  CrdPymntAuthntctRq
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.CrdPymntAuthntctRq
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML CrdPymntAuthntctRq(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class CrdPymntAuthntctRqImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.CrdPymntAuthntctRq
{
    private static final long serialVersionUID = 1L;
    
    public CrdPymntAuthntctRqImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDIDENT$0 = 
        new javax.xml.namespace.QName("", "CardIdent");
    private static final javax.xml.namespace.QName FEESAMOUNT$2 = 
        new javax.xml.namespace.QName("", "FeesAmount");
    private static final javax.xml.namespace.QName TRANSACTIONAMOUNT$4 = 
        new javax.xml.namespace.QName("", "TransactionAmount");
    private static final javax.xml.namespace.QName SYSTEMTRACEAUDITNO$6 = 
        new javax.xml.namespace.QName("", "SystemTraceAuditNo");
    private static final javax.xml.namespace.QName CARDACCEPTORTERMINALID$8 = 
        new javax.xml.namespace.QName("", "CardAcceptorTerminalId");
    private static final javax.xml.namespace.QName CARDACCEPTORIDENTIFICATIONCODE$10 = 
        new javax.xml.namespace.QName("", "CardAcceptorIdentificationCode");
    private static final javax.xml.namespace.QName PERSONALIDENTIFICATIONNUMBERDATA$12 = 
        new javax.xml.namespace.QName("", "PersonalIdentificationNumberData");
    
    
    /**
     * Gets the "CardIdent" element
     */
    public java.lang.String getCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDIDENT$0, 0);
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
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CARDIDENT$0, 0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDIDENT$0);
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
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CARDIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(CARDIDENT$0);
            }
            target.set(cardIdent);
        }
    }
    
    /**
     * Gets the "FeesAmount" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getFeesAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(FEESAMOUNT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "FeesAmount" element
     */
    public void setFeesAmount(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType feesAmount)
    {
        generatedSetterHelperImpl(feesAmount, FEESAMOUNT$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "FeesAmount" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewFeesAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(FEESAMOUNT$2);
            return target;
        }
    }
    
    /**
     * Gets the "TransactionAmount" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getTransactionAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(TRANSACTIONAMOUNT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "TransactionAmount" element
     */
    public void setTransactionAmount(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType transactionAmount)
    {
        generatedSetterHelperImpl(transactionAmount, TRANSACTIONAMOUNT$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TransactionAmount" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewTransactionAmount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(TRANSACTIONAMOUNT$4);
            return target;
        }
    }
    
    /**
     * Gets the "SystemTraceAuditNo" element
     */
    public java.lang.String getSystemTraceAuditNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SYSTEMTRACEAUDITNO$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SystemTraceAuditNo" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type xgetSystemTraceAuditNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().find_element_user(SYSTEMTRACEAUDITNO$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SystemTraceAuditNo" element
     */
    public void setSystemTraceAuditNo(java.lang.String systemTraceAuditNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SYSTEMTRACEAUDITNO$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SYSTEMTRACEAUDITNO$6);
            }
            target.setStringValue(systemTraceAuditNo);
        }
    }
    
    /**
     * Sets (as xml) the "SystemTraceAuditNo" element
     */
    public void xsetSystemTraceAuditNo(com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type systemTraceAuditNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().find_element_user(SYSTEMTRACEAUDITNO$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().add_element_user(SYSTEMTRACEAUDITNO$6);
            }
            target.set(systemTraceAuditNo);
        }
    }
    
    /**
     * Gets the "CardAcceptorTerminalId" element
     */
    public java.lang.String getCardAcceptorTerminalId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDACCEPTORTERMINALID$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardAcceptorTerminalId" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type xgetCardAcceptorTerminalId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type)get_store().find_element_user(CARDACCEPTORTERMINALID$8, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CardAcceptorTerminalId" element
     */
    public void setCardAcceptorTerminalId(java.lang.String cardAcceptorTerminalId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDACCEPTORTERMINALID$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDACCEPTORTERMINALID$8);
            }
            target.setStringValue(cardAcceptorTerminalId);
        }
    }
    
    /**
     * Sets (as xml) the "CardAcceptorTerminalId" element
     */
    public void xsetCardAcceptorTerminalId(com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type cardAcceptorTerminalId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type)get_store().find_element_user(CARDACCEPTORTERMINALID$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type)get_store().add_element_user(CARDACCEPTORTERMINALID$8);
            }
            target.set(cardAcceptorTerminalId);
        }
    }
    
    /**
     * Gets the "CardAcceptorIdentificationCode" element
     */
    public java.lang.String getCardAcceptorIdentificationCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDACCEPTORIDENTIFICATIONCODE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardAcceptorIdentificationCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type xgetCardAcceptorIdentificationCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().find_element_user(CARDACCEPTORIDENTIFICATIONCODE$10, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CardAcceptorIdentificationCode" element
     */
    public void setCardAcceptorIdentificationCode(java.lang.String cardAcceptorIdentificationCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDACCEPTORIDENTIFICATIONCODE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDACCEPTORIDENTIFICATIONCODE$10);
            }
            target.setStringValue(cardAcceptorIdentificationCode);
        }
    }
    
    /**
     * Sets (as xml) the "CardAcceptorIdentificationCode" element
     */
    public void xsetCardAcceptorIdentificationCode(com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type cardAcceptorIdentificationCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().find_element_user(CARDACCEPTORIDENTIFICATIONCODE$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().add_element_user(CARDACCEPTORIDENTIFICATIONCODE$10);
            }
            target.set(cardAcceptorIdentificationCode);
        }
    }
    
    /**
     * Gets the "PersonalIdentificationNumberData" element
     */
    public java.lang.String getPersonalIdentificationNumberData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PERSONALIDENTIFICATIONNUMBERDATA$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PersonalIdentificationNumberData" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type xgetPersonalIdentificationNumberData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type)get_store().find_element_user(PERSONALIDENTIFICATIONNUMBERDATA$12, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PersonalIdentificationNumberData" element
     */
    public void setPersonalIdentificationNumberData(java.lang.String personalIdentificationNumberData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PERSONALIDENTIFICATIONNUMBERDATA$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PERSONALIDENTIFICATIONNUMBERDATA$12);
            }
            target.setStringValue(personalIdentificationNumberData);
        }
    }
    
    /**
     * Sets (as xml) the "PersonalIdentificationNumberData" element
     */
    public void xsetPersonalIdentificationNumberData(com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type personalIdentificationNumberData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type)get_store().find_element_user(PERSONALIDENTIFICATIONNUMBERDATA$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type)get_store().add_element_user(PERSONALIDENTIFICATIONNUMBERDATA$12);
            }
            target.set(personalIdentificationNumberData);
        }
    }
}
