/*
 * XML Type:  StockHolderType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.party.StockHolderType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.party.impl;
/**
 * An XML StockHolderType(@http://www.cibeg.com/esb/financial/objects/v5.5/party).
 *
 * This is a complex type.
 */
public class StockHolderTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.party.StockHolderType
{
    private static final long serialVersionUID = 1L;
    
    public StockHolderTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SHNAME$0 = 
        new javax.xml.namespace.QName("", "SHName");
    private static final javax.xml.namespace.QName SHOWNERSHIP$2 = 
        new javax.xml.namespace.QName("", "SHOwnerShip");
    private static final javax.xml.namespace.QName SHLEGALIDENT$4 = 
        new javax.xml.namespace.QName("", "SHLegalIdent");
    private static final javax.xml.namespace.QName SHTAXIDENT$6 = 
        new javax.xml.namespace.QName("", "SHTaxIdent");
    private static final javax.xml.namespace.QName SHSSN$8 = 
        new javax.xml.namespace.QName("", "SHSSN");
    private static final javax.xml.namespace.QName SHWAVIESIGNDIND$10 = 
        new javax.xml.namespace.QName("", "SHWavieSigndInd");
    private static final javax.xml.namespace.QName SHSTREET$12 = 
        new javax.xml.namespace.QName("", "SHStreet");
    private static final javax.xml.namespace.QName SHSTATE$14 = 
        new javax.xml.namespace.QName("", "SHState");
    private static final javax.xml.namespace.QName SHPOSTALCODE$16 = 
        new javax.xml.namespace.QName("", "SHPostalCode");
    private static final javax.xml.namespace.QName SHCOUNTRY$18 = 
        new javax.xml.namespace.QName("", "SHCountry");
    
    
    /**
     * Gets the "SHName" element
     */
    public java.lang.String getSHName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHNAME$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SHName" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C35Type xgetSHName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C35Type)get_store().find_element_user(SHNAME$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "SHName" element
     */
    public boolean isSetSHName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SHNAME$0) != 0;
        }
    }
    
    /**
     * Sets the "SHName" element
     */
    public void setSHName(java.lang.String shName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHNAME$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SHNAME$0);
            }
            target.setStringValue(shName);
        }
    }
    
    /**
     * Sets (as xml) the "SHName" element
     */
    public void xsetSHName(com.cibeg.www.esb.common.v5_5.simpletypes.C35Type shName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C35Type)get_store().find_element_user(SHNAME$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C35Type)get_store().add_element_user(SHNAME$0);
            }
            target.set(shName);
        }
    }
    
    /**
     * Unsets the "SHName" element
     */
    public void unsetSHName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SHNAME$0, 0);
        }
    }
    
    /**
     * Gets the "SHOwnerShip" element
     */
    public java.lang.String getSHOwnerShip()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHOWNERSHIP$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SHOwnerShip" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC5Type xgetSHOwnerShip()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC5Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC5Type)get_store().find_element_user(SHOWNERSHIP$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "SHOwnerShip" element
     */
    public boolean isSetSHOwnerShip()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SHOWNERSHIP$2) != 0;
        }
    }
    
    /**
     * Sets the "SHOwnerShip" element
     */
    public void setSHOwnerShip(java.lang.String shOwnerShip)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHOWNERSHIP$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SHOWNERSHIP$2);
            }
            target.setStringValue(shOwnerShip);
        }
    }
    
    /**
     * Sets (as xml) the "SHOwnerShip" element
     */
    public void xsetSHOwnerShip(com.cibeg.www.esb.common.v5_5.simpletypes.NC5Type shOwnerShip)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC5Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC5Type)get_store().find_element_user(SHOWNERSHIP$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC5Type)get_store().add_element_user(SHOWNERSHIP$2);
            }
            target.set(shOwnerShip);
        }
    }
    
    /**
     * Unsets the "SHOwnerShip" element
     */
    public void unsetSHOwnerShip()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SHOWNERSHIP$2, 0);
        }
    }
    
    /**
     * Gets the "SHLegalIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType getSHLegalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType)get_store().find_element_user(SHLEGALIDENT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SHLegalIdent" element
     */
    public boolean isSetSHLegalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SHLEGALIDENT$4) != 0;
        }
    }
    
    /**
     * Sets the "SHLegalIdent" element
     */
    public void setSHLegalIdent(com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType shLegalIdent)
    {
        generatedSetterHelperImpl(shLegalIdent, SHLEGALIDENT$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "SHLegalIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType addNewSHLegalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType)get_store().add_element_user(SHLEGALIDENT$4);
            return target;
        }
    }
    
    /**
     * Unsets the "SHLegalIdent" element
     */
    public void unsetSHLegalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SHLEGALIDENT$4, 0);
        }
    }
    
    /**
     * Gets the "SHTaxIdent" element
     */
    public java.lang.String getSHTaxIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHTAXIDENT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SHTaxIdent" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type xgetSHTaxIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type)get_store().find_element_user(SHTAXIDENT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "SHTaxIdent" element
     */
    public boolean isSetSHTaxIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SHTAXIDENT$6) != 0;
        }
    }
    
    /**
     * Sets the "SHTaxIdent" element
     */
    public void setSHTaxIdent(java.lang.String shTaxIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHTAXIDENT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SHTAXIDENT$6);
            }
            target.setStringValue(shTaxIdent);
        }
    }
    
    /**
     * Sets (as xml) the "SHTaxIdent" element
     */
    public void xsetSHTaxIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type shTaxIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type)get_store().find_element_user(SHTAXIDENT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type)get_store().add_element_user(SHTAXIDENT$6);
            }
            target.set(shTaxIdent);
        }
    }
    
    /**
     * Unsets the "SHTaxIdent" element
     */
    public void unsetSHTaxIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SHTAXIDENT$6, 0);
        }
    }
    
    /**
     * Gets the "SHSSN" element
     */
    public java.lang.String getSHSSN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHSSN$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SHSSN" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetSHSSN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(SHSSN$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "SHSSN" element
     */
    public boolean isSetSHSSN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SHSSN$8) != 0;
        }
    }
    
    /**
     * Sets the "SHSSN" element
     */
    public void setSHSSN(java.lang.String shssn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHSSN$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SHSSN$8);
            }
            target.setStringValue(shssn);
        }
    }
    
    /**
     * Sets (as xml) the "SHSSN" element
     */
    public void xsetSHSSN(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type shssn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(SHSSN$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(SHSSN$8);
            }
            target.set(shssn);
        }
    }
    
    /**
     * Unsets the "SHSSN" element
     */
    public void unsetSHSSN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SHSSN$8, 0);
        }
    }
    
    /**
     * Gets the "SHWavieSigndInd" element
     */
    public boolean getSHWavieSigndInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHWAVIESIGNDIND$10, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "SHWavieSigndInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetSHWavieSigndInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SHWAVIESIGNDIND$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "SHWavieSigndInd" element
     */
    public boolean isSetSHWavieSigndInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SHWAVIESIGNDIND$10) != 0;
        }
    }
    
    /**
     * Sets the "SHWavieSigndInd" element
     */
    public void setSHWavieSigndInd(boolean shWavieSigndInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHWAVIESIGNDIND$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SHWAVIESIGNDIND$10);
            }
            target.setBooleanValue(shWavieSigndInd);
        }
    }
    
    /**
     * Sets (as xml) the "SHWavieSigndInd" element
     */
    public void xsetSHWavieSigndInd(org.apache.xmlbeans.XmlBoolean shWavieSigndInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SHWAVIESIGNDIND$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(SHWAVIESIGNDIND$10);
            }
            target.set(shWavieSigndInd);
        }
    }
    
    /**
     * Unsets the "SHWavieSigndInd" element
     */
    public void unsetSHWavieSigndInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SHWAVIESIGNDIND$10, 0);
        }
    }
    
    /**
     * Gets the "SHStreet" element
     */
    public java.lang.String getSHStreet()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHSTREET$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SHStreet" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type xgetSHStreet()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type)get_store().find_element_user(SHSTREET$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "SHStreet" element
     */
    public boolean isSetSHStreet()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SHSTREET$12) != 0;
        }
    }
    
    /**
     * Sets the "SHStreet" element
     */
    public void setSHStreet(java.lang.String shStreet)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHSTREET$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SHSTREET$12);
            }
            target.setStringValue(shStreet);
        }
    }
    
    /**
     * Sets (as xml) the "SHStreet" element
     */
    public void xsetSHStreet(com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type shStreet)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type)get_store().find_element_user(SHSTREET$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type)get_store().add_element_user(SHSTREET$12);
            }
            target.set(shStreet);
        }
    }
    
    /**
     * Unsets the "SHStreet" element
     */
    public void unsetSHStreet()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SHSTREET$12, 0);
        }
    }
    
    /**
     * Gets the "SHState" element
     */
    public java.lang.String getSHState()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHSTATE$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SHState" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type xgetSHState()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type)get_store().find_element_user(SHSTATE$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "SHState" element
     */
    public boolean isSetSHState()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SHSTATE$14) != 0;
        }
    }
    
    /**
     * Sets the "SHState" element
     */
    public void setSHState(java.lang.String shState)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHSTATE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SHSTATE$14);
            }
            target.setStringValue(shState);
        }
    }
    
    /**
     * Sets (as xml) the "SHState" element
     */
    public void xsetSHState(com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type shState)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type)get_store().find_element_user(SHSTATE$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type)get_store().add_element_user(SHSTATE$14);
            }
            target.set(shState);
        }
    }
    
    /**
     * Unsets the "SHState" element
     */
    public void unsetSHState()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SHSTATE$14, 0);
        }
    }
    
    /**
     * Gets the "SHPostalCode" element
     */
    public java.lang.String getSHPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHPOSTALCODE$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SHPostalCode" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C11Type xgetSHPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C11Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C11Type)get_store().find_element_user(SHPOSTALCODE$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "SHPostalCode" element
     */
    public boolean isSetSHPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SHPOSTALCODE$16) != 0;
        }
    }
    
    /**
     * Sets the "SHPostalCode" element
     */
    public void setSHPostalCode(java.lang.String shPostalCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHPOSTALCODE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SHPOSTALCODE$16);
            }
            target.setStringValue(shPostalCode);
        }
    }
    
    /**
     * Sets (as xml) the "SHPostalCode" element
     */
    public void xsetSHPostalCode(com.cibeg.www.esb.common.v5_5.simpletypes.C11Type shPostalCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C11Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C11Type)get_store().find_element_user(SHPOSTALCODE$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C11Type)get_store().add_element_user(SHPOSTALCODE$16);
            }
            target.set(shPostalCode);
        }
    }
    
    /**
     * Unsets the "SHPostalCode" element
     */
    public void unsetSHPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SHPOSTALCODE$16, 0);
        }
    }
    
    /**
     * Gets the "SHCountry" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.ResidenceCountryType getSHCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.ResidenceCountryType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.ResidenceCountryType)get_store().find_element_user(SHCOUNTRY$18, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SHCountry" element
     */
    public boolean isSetSHCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SHCOUNTRY$18) != 0;
        }
    }
    
    /**
     * Sets the "SHCountry" element
     */
    public void setSHCountry(com.cibeg.www.esb.financial.objects.v5_5.party.ResidenceCountryType shCountry)
    {
        generatedSetterHelperImpl(shCountry, SHCOUNTRY$18, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "SHCountry" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.ResidenceCountryType addNewSHCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.ResidenceCountryType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.ResidenceCountryType)get_store().add_element_user(SHCOUNTRY$18);
            return target;
        }
    }
    
    /**
     * Unsets the "SHCountry" element
     */
    public void unsetSHCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SHCOUNTRY$18, 0);
        }
    }
}
