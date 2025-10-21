/*
 * XML Type:  RetrievePartyFundsFulfilmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/Funds
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.funds.RetrievePartyFundsFulfilmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.funds.impl;
/**
 * An XML RetrievePartyFundsFulfilmentRequestType(@http://www.cibeg.com/esb/financial/objects/v5.0/Funds).
 *
 * This is a complex type.
 */
public class RetrievePartyFundsFulfilmentRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.funds.RetrievePartyFundsFulfilmentRequestType
{
    private static final long serialVersionUID = 1L;
    
    public RetrievePartyFundsFulfilmentRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYIDENT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.0/commontypes", "PartyIdent");
    private static final javax.xml.namespace.QName FUNDCODE$2 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.0/Funds", "FundCode");
    private static final javax.xml.namespace.QName TRNTYPE$4 = 
        new javax.xml.namespace.QName("", "TrnType");
    
    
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$0, 0);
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
    public void xsetPartyIdent(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().add_element_user(PARTYIDENT$0);
            }
            target.set(partyIdent);
        }
    }
    
    /**
     * Gets the "FundCode" element
     */
    public java.lang.String getFundCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNDCODE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FundCode" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetFundCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(FUNDCODE$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "FundCode" element
     */
    public void setFundCode(java.lang.String fundCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNDCODE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FUNDCODE$2);
            }
            target.setStringValue(fundCode);
        }
    }
    
    /**
     * Sets (as xml) the "FundCode" element
     */
    public void xsetFundCode(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type fundCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(FUNDCODE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().add_element_user(FUNDCODE$2);
            }
            target.set(fundCode);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTYPE$4, 0);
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
    public com.cibeg.www.esb.common.v5_0.enums.TransactionTypeOpenEnumType xgetTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$4, 0);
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
            return get_store().count_elements(TRNTYPE$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNTYPE$4);
            }
            target.setStringValue(trnType);
        }
    }
    
    /**
     * Sets (as xml) the "TrnType" element
     */
    public void xsetTrnType(com.cibeg.www.esb.common.v5_0.enums.TransactionTypeOpenEnumType trnType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.TransactionTypeOpenEnumType)get_store().add_element_user(TRNTYPE$4);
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
            get_store().remove_element(TRNTYPE$4, 0);
        }
    }
}
