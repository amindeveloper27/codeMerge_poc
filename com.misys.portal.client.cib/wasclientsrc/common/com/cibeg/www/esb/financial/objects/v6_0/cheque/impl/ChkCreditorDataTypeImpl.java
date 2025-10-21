/*
 * XML Type:  ChkCreditorDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cheque
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkCreditorDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cheque.impl;
/**
 * An XML ChkCreditorDataType(@http://www.cibeg.com/esb/financial/objects/v6.0/cheque).
 *
 * This is a complex type.
 */
public class ChkCreditorDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkCreditorDataType
{
    private static final long serialVersionUID = 1L;
    
    public ChkCreditorDataTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYIDENT$0 = 
        new javax.xml.namespace.QName("", "PartyIdent");
    private static final javax.xml.namespace.QName PARTYNAME$2 = 
        new javax.xml.namespace.QName("", "PartyName");
    private static final javax.xml.namespace.QName PARTYTYPE$4 = 
        new javax.xml.namespace.QName("", "PartyType");
    private static final javax.xml.namespace.QName ACCTINFO$6 = 
        new javax.xml.namespace.QName("", "AcctInfo");
    
    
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
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.PartyIdentType xgetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.PartyIdentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PartyIdentType)get_store().find_element_user(PARTYIDENT$0, 0);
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
            return get_store().count_elements(PARTYIDENT$0) != 0;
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
    public void xsetPartyIdent(com.cibeg.www.esb.financial.objects.v6_0.commontypes.PartyIdentType partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.PartyIdentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PartyIdentType)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PartyIdentType)get_store().add_element_user(PARTYIDENT$0);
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
            get_store().remove_element(PARTYIDENT$0, 0);
        }
    }
    
    /**
     * Gets the "PartyName" element
     */
    public java.lang.String getPartyName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYNAME$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyName" element
     */
    public org.apache.xmlbeans.XmlString xgetPartyName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYNAME$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyName" element
     */
    public boolean isSetPartyName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYNAME$2) != 0;
        }
    }
    
    /**
     * Sets the "PartyName" element
     */
    public void setPartyName(java.lang.String partyName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYNAME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYNAME$2);
            }
            target.setStringValue(partyName);
        }
    }
    
    /**
     * Sets (as xml) the "PartyName" element
     */
    public void xsetPartyName(org.apache.xmlbeans.XmlString partyName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYNAME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PARTYNAME$2);
            }
            target.set(partyName);
        }
    }
    
    /**
     * Unsets the "PartyName" element
     */
    public void unsetPartyName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYNAME$2, 0);
        }
    }
    
    /**
     * Gets the "PartyType" element
     */
    public java.lang.String getPartyType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYTYPE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyType" element
     */
    public org.apache.xmlbeans.XmlString xgetPartyType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYTYPE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyType" element
     */
    public boolean isSetPartyType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYTYPE$4) != 0;
        }
    }
    
    /**
     * Sets the "PartyType" element
     */
    public void setPartyType(java.lang.String partyType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYTYPE$4);
            }
            target.setStringValue(partyType);
        }
    }
    
    /**
     * Sets (as xml) the "PartyType" element
     */
    public void xsetPartyType(org.apache.xmlbeans.XmlString partyType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PARTYTYPE$4);
            }
            target.set(partyType);
        }
    }
    
    /**
     * Unsets the "PartyType" element
     */
    public void unsetPartyType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYTYPE$4, 0);
        }
    }
    
    /**
     * Gets the "AcctInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.PmtAcctInfoType getAcctInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.PmtAcctInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.PmtAcctInfoType)get_store().find_element_user(ACCTINFO$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AcctInfo" element
     */
    public boolean isSetAcctInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTINFO$6) != 0;
        }
    }
    
    /**
     * Sets the "AcctInfo" element
     */
    public void setAcctInfo(com.cibeg.www.esb.financial.objects.v6_0.payments.PmtAcctInfoType acctInfo)
    {
        generatedSetterHelperImpl(acctInfo, ACCTINFO$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AcctInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.PmtAcctInfoType addNewAcctInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.PmtAcctInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.PmtAcctInfoType)get_store().add_element_user(ACCTINFO$6);
            return target;
        }
    }
    
    /**
     * Unsets the "AcctInfo" element
     */
    public void unsetAcctInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTINFO$6, 0);
        }
    }
}
