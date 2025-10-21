/*
 * XML Type:  ReqRecurTransferInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.payments.impl;
/**
 * An XML ReqRecurTransferInfoType(@http://www.cibeg.com/esb/financial/objects/v2.0/payments).
 *
 * This is a complex type.
 */
public class ReqRecurTransferInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType
{
    
    public ReqRecurTransferInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DEBITACCT$0 = 
        new javax.xml.namespace.QName("", "DebitAcct");
    private static final javax.xml.namespace.QName CREDITACCT$2 = 
        new javax.xml.namespace.QName("", "CreditAcct");
    private static final javax.xml.namespace.QName PARTYIDENT$4 = 
        new javax.xml.namespace.QName("", "PartyIdent");
    private static final javax.xml.namespace.QName TRANSFERID$6 = 
        new javax.xml.namespace.QName("", "TransferId");
    private static final javax.xml.namespace.QName TRNTYPE$8 = 
        new javax.xml.namespace.QName("", "TrnType");
    
    
    /**
     * Gets the "DebitAcct" element
     */
    public java.lang.String getDebitAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEBITACCT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DebitAcct" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType xgetDebitAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType)get_store().find_element_user(DEBITACCT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "DebitAcct" element
     */
    public boolean isSetDebitAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DEBITACCT$0) != 0;
        }
    }
    
    /**
     * Sets the "DebitAcct" element
     */
    public void setDebitAcct(java.lang.String debitAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEBITACCT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DEBITACCT$0);
            }
            target.setStringValue(debitAcct);
        }
    }
    
    /**
     * Sets (as xml) the "DebitAcct" element
     */
    public void xsetDebitAcct(com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType debitAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType)get_store().find_element_user(DEBITACCT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType)get_store().add_element_user(DEBITACCT$0);
            }
            target.set(debitAcct);
        }
    }
    
    /**
     * Unsets the "DebitAcct" element
     */
    public void unsetDebitAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DEBITACCT$0, 0);
        }
    }
    
    /**
     * Gets the "CreditAcct" element
     */
    public java.lang.String getCreditAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITACCT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CreditAcct" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType xgetCreditAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType)get_store().find_element_user(CREDITACCT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "CreditAcct" element
     */
    public boolean isSetCreditAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITACCT$2) != 0;
        }
    }
    
    /**
     * Sets the "CreditAcct" element
     */
    public void setCreditAcct(java.lang.String creditAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITACCT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CREDITACCT$2);
            }
            target.setStringValue(creditAcct);
        }
    }
    
    /**
     * Sets (as xml) the "CreditAcct" element
     */
    public void xsetCreditAcct(com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType creditAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType)get_store().find_element_user(CREDITACCT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType)get_store().add_element_user(CREDITACCT$2);
            }
            target.set(creditAcct);
        }
    }
    
    /**
     * Unsets the "CreditAcct" element
     */
    public void unsetCreditAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITACCT$2, 0);
        }
    }
    
    /**
     * Gets the "PartyIdent" element
     */
    public java.lang.String getPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.PartyIdentType xgetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.PartyIdentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PartyIdentType)get_store().find_element_user(PARTYIDENT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyIdent" element
     */
    public boolean isSetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYIDENT$4) != 0;
        }
    }
    
    /**
     * Sets the "PartyIdent" element
     */
    public void setPartyIdent(java.lang.String partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYIDENT$4);
            }
            target.setStringValue(partyIdent);
        }
    }
    
    /**
     * Sets (as xml) the "PartyIdent" element
     */
    public void xsetPartyIdent(com.cibeg.www.esb.financial.objects.v2_0.commontypes.PartyIdentType partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.PartyIdentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PartyIdentType)get_store().find_element_user(PARTYIDENT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.PartyIdentType)get_store().add_element_user(PARTYIDENT$4);
            }
            target.set(partyIdent);
        }
    }
    
    /**
     * Unsets the "PartyIdent" element
     */
    public void unsetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYIDENT$4, 0);
        }
    }
    
    /**
     * Gets the "TransferId" element
     */
    public java.lang.String getTransferId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERID$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TransferId" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C36Type xgetTransferId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C36Type)get_store().find_element_user(TRANSFERID$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "TransferId" element
     */
    public boolean isSetTransferId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRANSFERID$6) != 0;
        }
    }
    
    /**
     * Sets the "TransferId" element
     */
    public void setTransferId(java.lang.String transferId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERID$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRANSFERID$6);
            }
            target.setStringValue(transferId);
        }
    }
    
    /**
     * Sets (as xml) the "TransferId" element
     */
    public void xsetTransferId(com.cibeg.www.esb.common.v2_0.simpletypes.C36Type transferId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C36Type)get_store().find_element_user(TRANSFERID$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C36Type)get_store().add_element_user(TRANSFERID$6);
            }
            target.set(transferId);
        }
    }
    
    /**
     * Unsets the "TransferId" element
     */
    public void unsetTransferId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRANSFERID$6, 0);
        }
    }
    
    /**
     * Gets the "TrnType" element
     */
    public java.lang.String getTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTYPE$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnType" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType xgetTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrnType" element
     */
    public boolean isSetTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNTYPE$8) != 0;
        }
    }
    
    /**
     * Sets the "TrnType" element
     */
    public void setTrnType(java.lang.String trnType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTYPE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNTYPE$8);
            }
            target.setStringValue(trnType);
        }
    }
    
    /**
     * Sets (as xml) the "TrnType" element
     */
    public void xsetTrnType(com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType trnType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType)get_store().add_element_user(TRNTYPE$8);
            }
            target.set(trnType);
        }
    }
    
    /**
     * Unsets the "TrnType" element
     */
    public void unsetTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNTYPE$8, 0);
        }
    }
}
