/*
 * XML Type:  RetrieveMortgageApplicationRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.loans.RetrieveMortgageApplicationRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.loans.impl;
/**
 * An XML RetrieveMortgageApplicationRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/loans).
 *
 * This is a complex type.
 */
public class RetrieveMortgageApplicationRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.loans.RetrieveMortgageApplicationRequestType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveMortgageApplicationRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName MORTGAGEAPPREF$0 = 
        new javax.xml.namespace.QName("", "MortgageAppRef");
    private static final javax.xml.namespace.QName PARTYLEGALSELKEY$2 = 
        new javax.xml.namespace.QName("", "PartyLegalSelKey");
    private static final javax.xml.namespace.QName PARTYIDENT$4 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/commontypes", "PartyIdent");
    
    
    /**
     * Gets the "MortgageAppRef" element
     */
    public java.lang.String getMortgageAppRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MORTGAGEAPPREF$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MortgageAppRef" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetMortgageAppRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(MORTGAGEAPPREF$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "MortgageAppRef" element
     */
    public boolean isSetMortgageAppRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MORTGAGEAPPREF$0) != 0;
        }
    }
    
    /**
     * Sets the "MortgageAppRef" element
     */
    public void setMortgageAppRef(java.lang.String mortgageAppRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MORTGAGEAPPREF$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MORTGAGEAPPREF$0);
            }
            target.setStringValue(mortgageAppRef);
        }
    }
    
    /**
     * Sets (as xml) the "MortgageAppRef" element
     */
    public void xsetMortgageAppRef(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type mortgageAppRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(MORTGAGEAPPREF$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(MORTGAGEAPPREF$0);
            }
            target.set(mortgageAppRef);
        }
    }
    
    /**
     * Unsets the "MortgageAppRef" element
     */
    public void unsetMortgageAppRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MORTGAGEAPPREF$0, 0);
        }
    }
    
    /**
     * Gets the "PartyLegalSelKey" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes getPartyLegalSelKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes)get_store().find_element_user(PARTYLEGALSELKEY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PartyLegalSelKey" element
     */
    public boolean isSetPartyLegalSelKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYLEGALSELKEY$2) != 0;
        }
    }
    
    /**
     * Sets the "PartyLegalSelKey" element
     */
    public void setPartyLegalSelKey(com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes partyLegalSelKey)
    {
        generatedSetterHelperImpl(partyLegalSelKey, PARTYLEGALSELKEY$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PartyLegalSelKey" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes addNewPartyLegalSelKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes)get_store().add_element_user(PARTYLEGALSELKEY$2);
            return target;
        }
    }
    
    /**
     * Unsets the "PartyLegalSelKey" element
     */
    public void unsetPartyLegalSelKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYLEGALSELKEY$2, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$4, 0);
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
    public void xsetPartyIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(PARTYIDENT$4);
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
}
