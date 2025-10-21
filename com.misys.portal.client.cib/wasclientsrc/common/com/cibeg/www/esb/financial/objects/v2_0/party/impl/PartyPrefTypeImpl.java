/*
 * XML Type:  PartyPrefType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.party.PartyPrefType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.party.impl;
/**
 * An XML PartyPrefType(@http://www.cibeg.com/esb/financial/objects/v2.0/party).
 *
 * This is a complex type.
 */
public class PartyPrefTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.party.PartyPrefType
{
    
    public PartyPrefTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LANGUAGE$0 = 
        new javax.xml.namespace.QName("", "Language");
    private static final javax.xml.namespace.QName COMMUNICATIONMETHOD$2 = 
        new javax.xml.namespace.QName("", "CommunicationMethod");
    private static final javax.xml.namespace.QName SOLICITCOMMUNICATIONMETH$4 = 
        new javax.xml.namespace.QName("", "SolicitCommunicationMeth");
    private static final javax.xml.namespace.QName CURRCODE$6 = 
        new javax.xml.namespace.QName("", "CurrCode");
    
    
    /**
     * Gets the "Language" element
     */
    public java.lang.String getLanguage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LANGUAGE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Language" element
     */
    public org.apache.xmlbeans.XmlString xgetLanguage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LANGUAGE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Language" element
     */
    public boolean isSetLanguage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LANGUAGE$0) != 0;
        }
    }
    
    /**
     * Sets the "Language" element
     */
    public void setLanguage(java.lang.String language)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LANGUAGE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LANGUAGE$0);
            }
            target.setStringValue(language);
        }
    }
    
    /**
     * Sets (as xml) the "Language" element
     */
    public void xsetLanguage(org.apache.xmlbeans.XmlString language)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LANGUAGE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LANGUAGE$0);
            }
            target.set(language);
        }
    }
    
    /**
     * Unsets the "Language" element
     */
    public void unsetLanguage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LANGUAGE$0, 0);
        }
    }
    
    /**
     * Gets the "CommunicationMethod" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.CommunicationMethodEnumType.Enum getCommunicationMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMUNICATIONMETHOD$2, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v2_0.enums.CommunicationMethodEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CommunicationMethod" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.CommunicationMethodEnumType xgetCommunicationMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.CommunicationMethodEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.CommunicationMethodEnumType)get_store().find_element_user(COMMUNICATIONMETHOD$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "CommunicationMethod" element
     */
    public boolean isSetCommunicationMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMUNICATIONMETHOD$2) != 0;
        }
    }
    
    /**
     * Sets the "CommunicationMethod" element
     */
    public void setCommunicationMethod(com.cibeg.www.esb.common.v2_0.enums.CommunicationMethodEnumType.Enum communicationMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMUNICATIONMETHOD$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMUNICATIONMETHOD$2);
            }
            target.setEnumValue(communicationMethod);
        }
    }
    
    /**
     * Sets (as xml) the "CommunicationMethod" element
     */
    public void xsetCommunicationMethod(com.cibeg.www.esb.common.v2_0.enums.CommunicationMethodEnumType communicationMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.CommunicationMethodEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.CommunicationMethodEnumType)get_store().find_element_user(COMMUNICATIONMETHOD$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.CommunicationMethodEnumType)get_store().add_element_user(COMMUNICATIONMETHOD$2);
            }
            target.set(communicationMethod);
        }
    }
    
    /**
     * Unsets the "CommunicationMethod" element
     */
    public void unsetCommunicationMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMUNICATIONMETHOD$2, 0);
        }
    }
    
    /**
     * Gets the "SolicitCommunicationMeth" element
     */
    public java.lang.String getSolicitCommunicationMeth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SOLICITCOMMUNICATIONMETH$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SolicitCommunicationMeth" element
     */
    public org.apache.xmlbeans.XmlString xgetSolicitCommunicationMeth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SOLICITCOMMUNICATIONMETH$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "SolicitCommunicationMeth" element
     */
    public boolean isSetSolicitCommunicationMeth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SOLICITCOMMUNICATIONMETH$4) != 0;
        }
    }
    
    /**
     * Sets the "SolicitCommunicationMeth" element
     */
    public void setSolicitCommunicationMeth(java.lang.String solicitCommunicationMeth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SOLICITCOMMUNICATIONMETH$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SOLICITCOMMUNICATIONMETH$4);
            }
            target.setStringValue(solicitCommunicationMeth);
        }
    }
    
    /**
     * Sets (as xml) the "SolicitCommunicationMeth" element
     */
    public void xsetSolicitCommunicationMeth(org.apache.xmlbeans.XmlString solicitCommunicationMeth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SOLICITCOMMUNICATIONMETH$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SOLICITCOMMUNICATIONMETH$4);
            }
            target.set(solicitCommunicationMeth);
        }
    }
    
    /**
     * Unsets the "SolicitCommunicationMeth" element
     */
    public void unsetSolicitCommunicationMeth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SOLICITCOMMUNICATIONMETH$4, 0);
        }
    }
    
    /**
     * Gets the "CurrCode" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType getCurrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType)get_store().find_element_user(CURRCODE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CurrCode" element
     */
    public boolean isSetCurrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURRCODE$6) != 0;
        }
    }
    
    /**
     * Sets the "CurrCode" element
     */
    public void setCurrCode(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType currCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType)get_store().find_element_user(CURRCODE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType)get_store().add_element_user(CURRCODE$6);
            }
            target.set(currCode);
        }
    }
    
    /**
     * Appends and returns a new empty "CurrCode" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType addNewCurrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType)get_store().add_element_user(CURRCODE$6);
            return target;
        }
    }
    
    /**
     * Unsets the "CurrCode" element
     */
    public void unsetCurrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURRCODE$6, 0);
        }
    }
}
