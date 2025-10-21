/*
 * XML Type:  PartyInfoLegal
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoLegal
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party.impl;
/**
 * An XML PartyInfoLegal(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public class PartyInfoLegalImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoLegal
{
    private static final long serialVersionUID = 1L;
    
    public PartyInfoLegalImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SERIALNUMBER$0 = 
        new javax.xml.namespace.QName("", "SerialNumber");
    private static final javax.xml.namespace.QName PARTYFULLNAME$2 = 
        new javax.xml.namespace.QName("", "PartyFullName");
    private static final javax.xml.namespace.QName PARTYFULLNAMEAR$4 = 
        new javax.xml.namespace.QName("", "PartyFullNameAr");
    private static final javax.xml.namespace.QName PARTYFIRSTNAMEAR$6 = 
        new javax.xml.namespace.QName("", "PartyFirstNameAr");
    private static final javax.xml.namespace.QName PARTYLASTNAMEAR$8 = 
        new javax.xml.namespace.QName("", "PartyLastNameAr");
    private static final javax.xml.namespace.QName PARTYMOTHERFIRSTNAMEAR$10 = 
        new javax.xml.namespace.QName("", "PartyMotherFirstNameAr");
    private static final javax.xml.namespace.QName PARTYMOTHERLASTNAMEAR$12 = 
        new javax.xml.namespace.QName("", "PartyMotherLastNameAr");
    private static final javax.xml.namespace.QName PARTYADDRESS$14 = 
        new javax.xml.namespace.QName("", "PartyAddress");
    private static final javax.xml.namespace.QName PARTYGOVERNANCE$16 = 
        new javax.xml.namespace.QName("", "PartyGovernance");
    private static final javax.xml.namespace.QName PARTYCITY$18 = 
        new javax.xml.namespace.QName("", "PartyCity");
    private static final javax.xml.namespace.QName LEGALIDENTITY$20 = 
        new javax.xml.namespace.QName("", "LegalIdentity");
    private static final javax.xml.namespace.QName BIRTHDT$22 = 
        new javax.xml.namespace.QName("", "BirthDt");
    private static final javax.xml.namespace.QName GENDER$24 = 
        new javax.xml.namespace.QName("", "Gender");
    private static final javax.xml.namespace.QName PRINTID$26 = 
        new javax.xml.namespace.QName("", "PrintID");
    private static final javax.xml.namespace.QName REASONNOTES$28 = 
        new javax.xml.namespace.QName("", "ReasonNotes");
    private static final javax.xml.namespace.QName MATCHSCORE$30 = 
        new javax.xml.namespace.QName("", "MatchScore");
    
    
    /**
     * Gets the "SerialNumber" element
     */
    public java.lang.String getSerialNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SERIALNUMBER$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SerialNumber" element
     */
    public org.apache.xmlbeans.XmlString xgetSerialNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SERIALNUMBER$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SerialNumber" element
     */
    public void setSerialNumber(java.lang.String serialNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SERIALNUMBER$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SERIALNUMBER$0);
            }
            target.setStringValue(serialNumber);
        }
    }
    
    /**
     * Sets (as xml) the "SerialNumber" element
     */
    public void xsetSerialNumber(org.apache.xmlbeans.XmlString serialNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SERIALNUMBER$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SERIALNUMBER$0);
            }
            target.set(serialNumber);
        }
    }
    
    /**
     * Gets the "PartyFullName" element
     */
    public java.lang.String getPartyFullName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYFULLNAME$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyFullName" element
     */
    public org.apache.xmlbeans.XmlString xgetPartyFullName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYFULLNAME$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyFullName" element
     */
    public boolean isSetPartyFullName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYFULLNAME$2) != 0;
        }
    }
    
    /**
     * Sets the "PartyFullName" element
     */
    public void setPartyFullName(java.lang.String partyFullName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYFULLNAME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYFULLNAME$2);
            }
            target.setStringValue(partyFullName);
        }
    }
    
    /**
     * Sets (as xml) the "PartyFullName" element
     */
    public void xsetPartyFullName(org.apache.xmlbeans.XmlString partyFullName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYFULLNAME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PARTYFULLNAME$2);
            }
            target.set(partyFullName);
        }
    }
    
    /**
     * Unsets the "PartyFullName" element
     */
    public void unsetPartyFullName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYFULLNAME$2, 0);
        }
    }
    
    /**
     * Gets the "PartyFullNameAr" element
     */
    public java.lang.String getPartyFullNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYFULLNAMEAR$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyFullNameAr" element
     */
    public org.apache.xmlbeans.XmlString xgetPartyFullNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYFULLNAMEAR$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyFullNameAr" element
     */
    public boolean isSetPartyFullNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYFULLNAMEAR$4) != 0;
        }
    }
    
    /**
     * Sets the "PartyFullNameAr" element
     */
    public void setPartyFullNameAr(java.lang.String partyFullNameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYFULLNAMEAR$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYFULLNAMEAR$4);
            }
            target.setStringValue(partyFullNameAr);
        }
    }
    
    /**
     * Sets (as xml) the "PartyFullNameAr" element
     */
    public void xsetPartyFullNameAr(org.apache.xmlbeans.XmlString partyFullNameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYFULLNAMEAR$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PARTYFULLNAMEAR$4);
            }
            target.set(partyFullNameAr);
        }
    }
    
    /**
     * Unsets the "PartyFullNameAr" element
     */
    public void unsetPartyFullNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYFULLNAMEAR$4, 0);
        }
    }
    
    /**
     * Gets the "PartyFirstNameAr" element
     */
    public java.lang.String getPartyFirstNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYFIRSTNAMEAR$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyFirstNameAr" element
     */
    public org.apache.xmlbeans.XmlString xgetPartyFirstNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYFIRSTNAMEAR$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyFirstNameAr" element
     */
    public boolean isSetPartyFirstNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYFIRSTNAMEAR$6) != 0;
        }
    }
    
    /**
     * Sets the "PartyFirstNameAr" element
     */
    public void setPartyFirstNameAr(java.lang.String partyFirstNameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYFIRSTNAMEAR$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYFIRSTNAMEAR$6);
            }
            target.setStringValue(partyFirstNameAr);
        }
    }
    
    /**
     * Sets (as xml) the "PartyFirstNameAr" element
     */
    public void xsetPartyFirstNameAr(org.apache.xmlbeans.XmlString partyFirstNameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYFIRSTNAMEAR$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PARTYFIRSTNAMEAR$6);
            }
            target.set(partyFirstNameAr);
        }
    }
    
    /**
     * Unsets the "PartyFirstNameAr" element
     */
    public void unsetPartyFirstNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYFIRSTNAMEAR$6, 0);
        }
    }
    
    /**
     * Gets the "PartyLastNameAr" element
     */
    public java.lang.String getPartyLastNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYLASTNAMEAR$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyLastNameAr" element
     */
    public org.apache.xmlbeans.XmlString xgetPartyLastNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYLASTNAMEAR$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyLastNameAr" element
     */
    public boolean isSetPartyLastNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYLASTNAMEAR$8) != 0;
        }
    }
    
    /**
     * Sets the "PartyLastNameAr" element
     */
    public void setPartyLastNameAr(java.lang.String partyLastNameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYLASTNAMEAR$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYLASTNAMEAR$8);
            }
            target.setStringValue(partyLastNameAr);
        }
    }
    
    /**
     * Sets (as xml) the "PartyLastNameAr" element
     */
    public void xsetPartyLastNameAr(org.apache.xmlbeans.XmlString partyLastNameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYLASTNAMEAR$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PARTYLASTNAMEAR$8);
            }
            target.set(partyLastNameAr);
        }
    }
    
    /**
     * Unsets the "PartyLastNameAr" element
     */
    public void unsetPartyLastNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYLASTNAMEAR$8, 0);
        }
    }
    
    /**
     * Gets the "PartyMotherFirstNameAr" element
     */
    public java.lang.String getPartyMotherFirstNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYMOTHERFIRSTNAMEAR$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyMotherFirstNameAr" element
     */
    public org.apache.xmlbeans.XmlString xgetPartyMotherFirstNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYMOTHERFIRSTNAMEAR$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyMotherFirstNameAr" element
     */
    public boolean isSetPartyMotherFirstNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYMOTHERFIRSTNAMEAR$10) != 0;
        }
    }
    
    /**
     * Sets the "PartyMotherFirstNameAr" element
     */
    public void setPartyMotherFirstNameAr(java.lang.String partyMotherFirstNameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYMOTHERFIRSTNAMEAR$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYMOTHERFIRSTNAMEAR$10);
            }
            target.setStringValue(partyMotherFirstNameAr);
        }
    }
    
    /**
     * Sets (as xml) the "PartyMotherFirstNameAr" element
     */
    public void xsetPartyMotherFirstNameAr(org.apache.xmlbeans.XmlString partyMotherFirstNameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYMOTHERFIRSTNAMEAR$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PARTYMOTHERFIRSTNAMEAR$10);
            }
            target.set(partyMotherFirstNameAr);
        }
    }
    
    /**
     * Unsets the "PartyMotherFirstNameAr" element
     */
    public void unsetPartyMotherFirstNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYMOTHERFIRSTNAMEAR$10, 0);
        }
    }
    
    /**
     * Gets the "PartyMotherLastNameAr" element
     */
    public java.lang.String getPartyMotherLastNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYMOTHERLASTNAMEAR$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyMotherLastNameAr" element
     */
    public org.apache.xmlbeans.XmlString xgetPartyMotherLastNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYMOTHERLASTNAMEAR$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyMotherLastNameAr" element
     */
    public boolean isSetPartyMotherLastNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYMOTHERLASTNAMEAR$12) != 0;
        }
    }
    
    /**
     * Sets the "PartyMotherLastNameAr" element
     */
    public void setPartyMotherLastNameAr(java.lang.String partyMotherLastNameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYMOTHERLASTNAMEAR$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYMOTHERLASTNAMEAR$12);
            }
            target.setStringValue(partyMotherLastNameAr);
        }
    }
    
    /**
     * Sets (as xml) the "PartyMotherLastNameAr" element
     */
    public void xsetPartyMotherLastNameAr(org.apache.xmlbeans.XmlString partyMotherLastNameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYMOTHERLASTNAMEAR$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PARTYMOTHERLASTNAMEAR$12);
            }
            target.set(partyMotherLastNameAr);
        }
    }
    
    /**
     * Unsets the "PartyMotherLastNameAr" element
     */
    public void unsetPartyMotherLastNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYMOTHERLASTNAMEAR$12, 0);
        }
    }
    
    /**
     * Gets the "PartyAddress" element
     */
    public java.lang.String getPartyAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYADDRESS$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyAddress" element
     */
    public org.apache.xmlbeans.XmlString xgetPartyAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYADDRESS$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyAddress" element
     */
    public boolean isSetPartyAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYADDRESS$14) != 0;
        }
    }
    
    /**
     * Sets the "PartyAddress" element
     */
    public void setPartyAddress(java.lang.String partyAddress)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYADDRESS$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYADDRESS$14);
            }
            target.setStringValue(partyAddress);
        }
    }
    
    /**
     * Sets (as xml) the "PartyAddress" element
     */
    public void xsetPartyAddress(org.apache.xmlbeans.XmlString partyAddress)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYADDRESS$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PARTYADDRESS$14);
            }
            target.set(partyAddress);
        }
    }
    
    /**
     * Unsets the "PartyAddress" element
     */
    public void unsetPartyAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYADDRESS$14, 0);
        }
    }
    
    /**
     * Gets the "PartyGovernance" element
     */
    public java.lang.String getPartyGovernance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYGOVERNANCE$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyGovernance" element
     */
    public org.apache.xmlbeans.XmlString xgetPartyGovernance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYGOVERNANCE$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyGovernance" element
     */
    public boolean isSetPartyGovernance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYGOVERNANCE$16) != 0;
        }
    }
    
    /**
     * Sets the "PartyGovernance" element
     */
    public void setPartyGovernance(java.lang.String partyGovernance)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYGOVERNANCE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYGOVERNANCE$16);
            }
            target.setStringValue(partyGovernance);
        }
    }
    
    /**
     * Sets (as xml) the "PartyGovernance" element
     */
    public void xsetPartyGovernance(org.apache.xmlbeans.XmlString partyGovernance)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYGOVERNANCE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PARTYGOVERNANCE$16);
            }
            target.set(partyGovernance);
        }
    }
    
    /**
     * Unsets the "PartyGovernance" element
     */
    public void unsetPartyGovernance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYGOVERNANCE$16, 0);
        }
    }
    
    /**
     * Gets the "PartyCity" element
     */
    public java.lang.String getPartyCity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYCITY$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyCity" element
     */
    public org.apache.xmlbeans.XmlString xgetPartyCity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYCITY$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyCity" element
     */
    public boolean isSetPartyCity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYCITY$18) != 0;
        }
    }
    
    /**
     * Sets the "PartyCity" element
     */
    public void setPartyCity(java.lang.String partyCity)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYCITY$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYCITY$18);
            }
            target.setStringValue(partyCity);
        }
    }
    
    /**
     * Sets (as xml) the "PartyCity" element
     */
    public void xsetPartyCity(org.apache.xmlbeans.XmlString partyCity)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYCITY$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PARTYCITY$18);
            }
            target.set(partyCity);
        }
    }
    
    /**
     * Unsets the "PartyCity" element
     */
    public void unsetPartyCity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYCITY$18, 0);
        }
    }
    
    /**
     * Gets the "LegalIdentity" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType getLegalIdentity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType)get_store().find_element_user(LEGALIDENTITY$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LegalIdentity" element
     */
    public boolean isSetLegalIdentity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALIDENTITY$20) != 0;
        }
    }
    
    /**
     * Sets the "LegalIdentity" element
     */
    public void setLegalIdentity(com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType legalIdentity)
    {
        generatedSetterHelperImpl(legalIdentity, LEGALIDENTITY$20, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LegalIdentity" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType addNewLegalIdentity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType)get_store().add_element_user(LEGALIDENTITY$20);
            return target;
        }
    }
    
    /**
     * Unsets the "LegalIdentity" element
     */
    public void unsetLegalIdentity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALIDENTITY$20, 0);
        }
    }
    
    /**
     * Gets the "BirthDt" element
     */
    public java.util.Calendar getBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHDT$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "BirthDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(BIRTHDT$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "BirthDt" element
     */
    public boolean isSetBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BIRTHDT$22) != 0;
        }
    }
    
    /**
     * Sets the "BirthDt" element
     */
    public void setBirthDt(java.util.Calendar birthDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHDT$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BIRTHDT$22);
            }
            target.setCalendarValue(birthDt);
        }
    }
    
    /**
     * Sets (as xml) the "BirthDt" element
     */
    public void xsetBirthDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType birthDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(BIRTHDT$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(BIRTHDT$22);
            }
            target.set(birthDt);
        }
    }
    
    /**
     * Unsets the "BirthDt" element
     */
    public void unsetBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BIRTHDT$22, 0);
        }
    }
    
    /**
     * Gets the "Gender" element
     */
    public java.lang.String getGender()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GENDER$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Gender" element
     */
    public org.apache.xmlbeans.XmlString xgetGender()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GENDER$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "Gender" element
     */
    public boolean isSetGender()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GENDER$24) != 0;
        }
    }
    
    /**
     * Sets the "Gender" element
     */
    public void setGender(java.lang.String gender)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GENDER$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GENDER$24);
            }
            target.setStringValue(gender);
        }
    }
    
    /**
     * Sets (as xml) the "Gender" element
     */
    public void xsetGender(org.apache.xmlbeans.XmlString gender)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GENDER$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(GENDER$24);
            }
            target.set(gender);
        }
    }
    
    /**
     * Unsets the "Gender" element
     */
    public void unsetGender()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GENDER$24, 0);
        }
    }
    
    /**
     * Gets the "PrintID" element
     */
    public java.lang.String getPrintID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRINTID$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PrintID" element
     */
    public org.apache.xmlbeans.XmlString xgetPrintID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PRINTID$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "PrintID" element
     */
    public boolean isSetPrintID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRINTID$26) != 0;
        }
    }
    
    /**
     * Sets the "PrintID" element
     */
    public void setPrintID(java.lang.String printID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRINTID$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRINTID$26);
            }
            target.setStringValue(printID);
        }
    }
    
    /**
     * Sets (as xml) the "PrintID" element
     */
    public void xsetPrintID(org.apache.xmlbeans.XmlString printID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PRINTID$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PRINTID$26);
            }
            target.set(printID);
        }
    }
    
    /**
     * Unsets the "PrintID" element
     */
    public void unsetPrintID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRINTID$26, 0);
        }
    }
    
    /**
     * Gets the "ReasonNotes" element
     */
    public java.lang.String getReasonNotes()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REASONNOTES$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReasonNotes" element
     */
    public org.apache.xmlbeans.XmlString xgetReasonNotes()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REASONNOTES$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "ReasonNotes" element
     */
    public boolean isSetReasonNotes()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REASONNOTES$28) != 0;
        }
    }
    
    /**
     * Sets the "ReasonNotes" element
     */
    public void setReasonNotes(java.lang.String reasonNotes)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REASONNOTES$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REASONNOTES$28);
            }
            target.setStringValue(reasonNotes);
        }
    }
    
    /**
     * Sets (as xml) the "ReasonNotes" element
     */
    public void xsetReasonNotes(org.apache.xmlbeans.XmlString reasonNotes)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REASONNOTES$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REASONNOTES$28);
            }
            target.set(reasonNotes);
        }
    }
    
    /**
     * Unsets the "ReasonNotes" element
     */
    public void unsetReasonNotes()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REASONNOTES$28, 0);
        }
    }
    
    /**
     * Gets the "MatchScore" element
     */
    public java.lang.String getMatchScore()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATCHSCORE$30, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MatchScore" element
     */
    public org.apache.xmlbeans.XmlString xgetMatchScore()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MATCHSCORE$30, 0);
            return target;
        }
    }
    
    /**
     * True if has "MatchScore" element
     */
    public boolean isSetMatchScore()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MATCHSCORE$30) != 0;
        }
    }
    
    /**
     * Sets the "MatchScore" element
     */
    public void setMatchScore(java.lang.String matchScore)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATCHSCORE$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MATCHSCORE$30);
            }
            target.setStringValue(matchScore);
        }
    }
    
    /**
     * Sets (as xml) the "MatchScore" element
     */
    public void xsetMatchScore(org.apache.xmlbeans.XmlString matchScore)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MATCHSCORE$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MATCHSCORE$30);
            }
            target.set(matchScore);
        }
    }
    
    /**
     * Unsets the "MatchScore" element
     */
    public void unsetMatchScore()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MATCHSCORE$30, 0);
        }
    }
}
