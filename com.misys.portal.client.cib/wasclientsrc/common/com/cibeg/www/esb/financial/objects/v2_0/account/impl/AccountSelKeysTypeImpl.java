/*
 * XML Type:  AccountSelKeysType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.account.AccountSelKeysType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.account.impl;
/**
 * An XML AccountSelKeysType(@http://www.cibeg.com/esb/financial/objects/v2.0/Account).
 *
 * This is a complex type.
 */
public class AccountSelKeysTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.account.AccountSelKeysType
{
    
    public AccountSelKeysTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYIDENT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v2.0/commontypes", "PartyIdent");
    private static final javax.xml.namespace.QName ACCTNUM$2 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v2.0/commontypes", "AcctNum");
    private static final javax.xml.namespace.QName ACCTTYPE$4 = 
        new javax.xml.namespace.QName("", "AcctType");
    
    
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
     * Gets the "AcctType" element
     */
    public java.lang.String getAcctType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTYPE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctType" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.AccountTypeOpenEnumType xgetAcctType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.AccountTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.AccountTypeOpenEnumType)get_store().find_element_user(ACCTTYPE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctType" element
     */
    public boolean isSetAcctType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTTYPE$4) != 0;
        }
    }
    
    /**
     * Sets the "AcctType" element
     */
    public void setAcctType(java.lang.String acctType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTTYPE$4);
            }
            target.setStringValue(acctType);
        }
    }
    
    /**
     * Sets (as xml) the "AcctType" element
     */
    public void xsetAcctType(com.cibeg.www.esb.common.v2_0.enums.AccountTypeOpenEnumType acctType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.AccountTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.AccountTypeOpenEnumType)get_store().find_element_user(ACCTTYPE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.AccountTypeOpenEnumType)get_store().add_element_user(ACCTTYPE$4);
            }
            target.set(acctType);
        }
    }
    
    /**
     * Unsets the "AcctType" element
     */
    public void unsetAcctType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTTYPE$4, 0);
        }
    }
}
