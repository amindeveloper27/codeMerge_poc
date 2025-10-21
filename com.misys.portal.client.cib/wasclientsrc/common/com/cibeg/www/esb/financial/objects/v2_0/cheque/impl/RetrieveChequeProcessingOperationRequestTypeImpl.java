/*
 * XML Type:  RetrieveChequeProcessingOperationRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/cheque
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.cheque.RetrieveChequeProcessingOperationRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.cheque.impl;
/**
 * An XML RetrieveChequeProcessingOperationRequestType(@http://www.cibeg.com/esb/financial/objects/v2.0/cheque).
 *
 * This is a complex type.
 */
public class RetrieveChequeProcessingOperationRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.cheque.RetrieveChequeProcessingOperationRequestType
{
    
    public RetrieveChequeProcessingOperationRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYIDENT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v2.0/commontypes", "PartyIdent");
    private static final javax.xml.namespace.QName ACCTNUM$2 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v2.0/commontypes", "AcctNum");
    private static final javax.xml.namespace.QName CHKSTATUS$4 = 
        new javax.xml.namespace.QName("", "ChkStatus");
    
    
    /**
     * Gets the "PartyIdent" element
     */
    public java.lang.String getPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$0, 0);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$0, 0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYIDENT$0);
            }
            target.setStringValue(partyIdent);
        }
    }
    
    /**
     * Sets (as xml) the "PartyIdent" element
     */
    public void xsetPartyIdent(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().add_element_user(PARTYIDENT$0);
            }
            target.set(partyIdent);
        }
    }
    
    /**
     * Gets the "AcctNum" element
     */
    public java.lang.String getAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctNum" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C12Type xgetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C12Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C12Type)get_store().find_element_user(ACCTNUM$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AcctNum" element
     */
    public void setAcctNum(java.lang.String acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTNUM$2);
            }
            target.setStringValue(acctNum);
        }
    }
    
    /**
     * Sets (as xml) the "AcctNum" element
     */
    public void xsetAcctNum(com.cibeg.www.esb.common.v2_0.simpletypes.C12Type acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C12Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C12Type)get_store().find_element_user(ACCTNUM$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C12Type)get_store().add_element_user(ACCTNUM$2);
            }
            target.set(acctNum);
        }
    }
    
    /**
     * Gets the "ChkStatus" element
     */
    public java.lang.String getChkStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKSTATUS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChkStatus" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.ChequeTypeOpenEnumType xgetChkStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.ChequeTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.ChequeTypeOpenEnumType)get_store().find_element_user(CHKSTATUS$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChkStatus" element
     */
    public boolean isSetChkStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHKSTATUS$4) != 0;
        }
    }
    
    /**
     * Sets the "ChkStatus" element
     */
    public void setChkStatus(java.lang.String chkStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKSTATUS$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHKSTATUS$4);
            }
            target.setStringValue(chkStatus);
        }
    }
    
    /**
     * Sets (as xml) the "ChkStatus" element
     */
    public void xsetChkStatus(com.cibeg.www.esb.common.v2_0.enums.ChequeTypeOpenEnumType chkStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.ChequeTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.ChequeTypeOpenEnumType)get_store().find_element_user(CHKSTATUS$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.ChequeTypeOpenEnumType)get_store().add_element_user(CHKSTATUS$4);
            }
            target.set(chkStatus);
        }
    }
    
    /**
     * Unsets the "ChkStatus" element
     */
    public void unsetChkStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHKSTATUS$4, 0);
        }
    }
}
