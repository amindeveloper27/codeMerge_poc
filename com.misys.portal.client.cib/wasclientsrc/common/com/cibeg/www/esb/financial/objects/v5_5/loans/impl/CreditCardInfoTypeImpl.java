/*
 * XML Type:  CreditCardInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/loans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.loans.CreditCardInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.loans.impl;
/**
 * An XML CreditCardInfoType(@http://www.cibeg.com/esb/financial/objects/v5.5/loans).
 *
 * This is a complex type.
 */
public class CreditCardInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.loans.CreditCardInfoType
{
    private static final long serialVersionUID = 1L;
    
    public CreditCardInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FIRSTNAMEEN$0 = 
        new javax.xml.namespace.QName("", "FirstNameEn");
    private static final javax.xml.namespace.QName MIDDLENAMEEN$2 = 
        new javax.xml.namespace.QName("", "MiddleNameEn");
    private static final javax.xml.namespace.QName LASTNAMEEN$4 = 
        new javax.xml.namespace.QName("", "LastNameEn");
    private static final javax.xml.namespace.QName CARDIDENT$6 = 
        new javax.xml.namespace.QName("", "CardIdent");
    private static final javax.xml.namespace.QName CARDHOLDERNAME$8 = 
        new javax.xml.namespace.QName("", "CardHolderName");
    private static final javax.xml.namespace.QName POSTALCODE$10 = 
        new javax.xml.namespace.QName("", "PostalCode");
    private static final javax.xml.namespace.QName ADDREN$12 = 
        new javax.xml.namespace.QName("", "AddrEn");
    private static final javax.xml.namespace.QName DISTRICTEN$14 = 
        new javax.xml.namespace.QName("", "DistrictEn");
    private static final javax.xml.namespace.QName CITYEN$16 = 
        new javax.xml.namespace.QName("", "CityEn");
    private static final javax.xml.namespace.QName COLLATERALAMT$18 = 
        new javax.xml.namespace.QName("", "CollateralAmt");
    private static final javax.xml.namespace.QName PMTMETHOD$20 = 
        new javax.xml.namespace.QName("", "PmtMethod");
    private static final javax.xml.namespace.QName MIDASACCTNUM$22 = 
        new javax.xml.namespace.QName("", "MidasAcctNum");
    private static final javax.xml.namespace.QName LEGALDOCUMENT$24 = 
        new javax.xml.namespace.QName("", "LegalDocument");
    private static final javax.xml.namespace.QName RESIDENCE$26 = 
        new javax.xml.namespace.QName("", "Residence");
    private static final javax.xml.namespace.QName CATEGORYCODE$28 = 
        new javax.xml.namespace.QName("", "CategoryCode");
    private static final javax.xml.namespace.QName PARTYTYPE$30 = 
        new javax.xml.namespace.QName("", "PartyType");
    private static final javax.xml.namespace.QName RESIDENCETYPE$32 = 
        new javax.xml.namespace.QName("", "ResidenceType");
    private static final javax.xml.namespace.QName SEMANUMBER$34 = 
        new javax.xml.namespace.QName("", "SemaNumber");
    private static final javax.xml.namespace.QName CREDITACCNUM$36 = 
        new javax.xml.namespace.QName("", "CreditAccNum");
    
    
    /**
     * Gets the "FirstNameEn" element
     */
    public java.lang.String getFirstNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIRSTNAMEEN$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FirstNameEn" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetFirstNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(FIRSTNAMEEN$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "FirstNameEn" element
     */
    public boolean isSetFirstNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FIRSTNAMEEN$0) != 0;
        }
    }
    
    /**
     * Sets the "FirstNameEn" element
     */
    public void setFirstNameEn(java.lang.String firstNameEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIRSTNAMEEN$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FIRSTNAMEEN$0);
            }
            target.setStringValue(firstNameEn);
        }
    }
    
    /**
     * Sets (as xml) the "FirstNameEn" element
     */
    public void xsetFirstNameEn(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type firstNameEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(FIRSTNAMEEN$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(FIRSTNAMEEN$0);
            }
            target.set(firstNameEn);
        }
    }
    
    /**
     * Unsets the "FirstNameEn" element
     */
    public void unsetFirstNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FIRSTNAMEEN$0, 0);
        }
    }
    
    /**
     * Gets the "MiddleNameEn" element
     */
    public java.lang.String getMiddleNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIDDLENAMEEN$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MiddleNameEn" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetMiddleNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(MIDDLENAMEEN$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "MiddleNameEn" element
     */
    public boolean isSetMiddleNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MIDDLENAMEEN$2) != 0;
        }
    }
    
    /**
     * Sets the "MiddleNameEn" element
     */
    public void setMiddleNameEn(java.lang.String middleNameEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIDDLENAMEEN$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIDDLENAMEEN$2);
            }
            target.setStringValue(middleNameEn);
        }
    }
    
    /**
     * Sets (as xml) the "MiddleNameEn" element
     */
    public void xsetMiddleNameEn(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type middleNameEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(MIDDLENAMEEN$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(MIDDLENAMEEN$2);
            }
            target.set(middleNameEn);
        }
    }
    
    /**
     * Unsets the "MiddleNameEn" element
     */
    public void unsetMiddleNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MIDDLENAMEEN$2, 0);
        }
    }
    
    /**
     * Gets the "LastNameEn" element
     */
    public java.lang.String getLastNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTNAMEEN$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LastNameEn" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetLastNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(LASTNAMEEN$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "LastNameEn" element
     */
    public boolean isSetLastNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LASTNAMEEN$4) != 0;
        }
    }
    
    /**
     * Sets the "LastNameEn" element
     */
    public void setLastNameEn(java.lang.String lastNameEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTNAMEEN$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LASTNAMEEN$4);
            }
            target.setStringValue(lastNameEn);
        }
    }
    
    /**
     * Sets (as xml) the "LastNameEn" element
     */
    public void xsetLastNameEn(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type lastNameEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(LASTNAMEEN$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(LASTNAMEEN$4);
            }
            target.set(lastNameEn);
        }
    }
    
    /**
     * Unsets the "LastNameEn" element
     */
    public void unsetLastNameEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LASTNAMEEN$4, 0);
        }
    }
    
    /**
     * Gets the "CardIdent" element
     */
    public java.lang.String getCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDIDENT$6, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(CARDIDENT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardIdent" element
     */
    public boolean isSetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDIDENT$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDIDENT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDIDENT$6);
            }
            target.setStringValue(cardIdent);
        }
    }
    
    /**
     * Sets (as xml) the "CardIdent" element
     */
    public void xsetCardIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type cardIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(CARDIDENT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(CARDIDENT$6);
            }
            target.set(cardIdent);
        }
    }
    
    /**
     * Unsets the "CardIdent" element
     */
    public void unsetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDIDENT$6, 0);
        }
    }
    
    /**
     * Gets the "CardHolderName" element
     */
    public java.lang.String getCardHolderName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDHOLDERNAME$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardHolderName" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetCardHolderName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(CARDHOLDERNAME$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardHolderName" element
     */
    public boolean isSetCardHolderName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDHOLDERNAME$8) != 0;
        }
    }
    
    /**
     * Sets the "CardHolderName" element
     */
    public void setCardHolderName(java.lang.String cardHolderName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDHOLDERNAME$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDHOLDERNAME$8);
            }
            target.setStringValue(cardHolderName);
        }
    }
    
    /**
     * Sets (as xml) the "CardHolderName" element
     */
    public void xsetCardHolderName(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type cardHolderName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(CARDHOLDERNAME$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(CARDHOLDERNAME$8);
            }
            target.set(cardHolderName);
        }
    }
    
    /**
     * Unsets the "CardHolderName" element
     */
    public void unsetCardHolderName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDHOLDERNAME$8, 0);
        }
    }
    
    /**
     * Gets the "PostalCode" element
     */
    public java.lang.String getPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTALCODE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PostalCode" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(POSTALCODE$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "PostalCode" element
     */
    public boolean isSetPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POSTALCODE$10) != 0;
        }
    }
    
    /**
     * Sets the "PostalCode" element
     */
    public void setPostalCode(java.lang.String postalCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTALCODE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POSTALCODE$10);
            }
            target.setStringValue(postalCode);
        }
    }
    
    /**
     * Sets (as xml) the "PostalCode" element
     */
    public void xsetPostalCode(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type postalCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(POSTALCODE$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(POSTALCODE$10);
            }
            target.set(postalCode);
        }
    }
    
    /**
     * Unsets the "PostalCode" element
     */
    public void unsetPostalCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POSTALCODE$10, 0);
        }
    }
    
    /**
     * Gets the "AddrEn" element
     */
    public java.lang.String getAddrEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDREN$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AddrEn" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetAddrEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(ADDREN$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "AddrEn" element
     */
    public boolean isSetAddrEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDREN$12) != 0;
        }
    }
    
    /**
     * Sets the "AddrEn" element
     */
    public void setAddrEn(java.lang.String addrEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDREN$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDREN$12);
            }
            target.setStringValue(addrEn);
        }
    }
    
    /**
     * Sets (as xml) the "AddrEn" element
     */
    public void xsetAddrEn(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type addrEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(ADDREN$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(ADDREN$12);
            }
            target.set(addrEn);
        }
    }
    
    /**
     * Unsets the "AddrEn" element
     */
    public void unsetAddrEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDREN$12, 0);
        }
    }
    
    /**
     * Gets the "DistrictEn" element
     */
    public java.lang.String getDistrictEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DISTRICTEN$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DistrictEn" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetDistrictEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(DISTRICTEN$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "DistrictEn" element
     */
    public boolean isSetDistrictEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DISTRICTEN$14) != 0;
        }
    }
    
    /**
     * Sets the "DistrictEn" element
     */
    public void setDistrictEn(java.lang.String districtEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DISTRICTEN$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DISTRICTEN$14);
            }
            target.setStringValue(districtEn);
        }
    }
    
    /**
     * Sets (as xml) the "DistrictEn" element
     */
    public void xsetDistrictEn(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type districtEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(DISTRICTEN$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(DISTRICTEN$14);
            }
            target.set(districtEn);
        }
    }
    
    /**
     * Unsets the "DistrictEn" element
     */
    public void unsetDistrictEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DISTRICTEN$14, 0);
        }
    }
    
    /**
     * Gets the "CityEn" element
     */
    public java.lang.String getCityEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CITYEN$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CityEn" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetCityEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(CITYEN$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "CityEn" element
     */
    public boolean isSetCityEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CITYEN$16) != 0;
        }
    }
    
    /**
     * Sets the "CityEn" element
     */
    public void setCityEn(java.lang.String cityEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CITYEN$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CITYEN$16);
            }
            target.setStringValue(cityEn);
        }
    }
    
    /**
     * Sets (as xml) the "CityEn" element
     */
    public void xsetCityEn(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type cityEn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(CITYEN$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(CITYEN$16);
            }
            target.set(cityEn);
        }
    }
    
    /**
     * Unsets the "CityEn" element
     */
    public void unsetCityEn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CITYEN$16, 0);
        }
    }
    
    /**
     * Gets the "CollateralAmt" element
     */
    public java.math.BigDecimal getCollateralAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COLLATERALAMT$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "CollateralAmt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.ND202Type xgetCollateralAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND202Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND202Type)get_store().find_element_user(COLLATERALAMT$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "CollateralAmt" element
     */
    public boolean isSetCollateralAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COLLATERALAMT$18) != 0;
        }
    }
    
    /**
     * Sets the "CollateralAmt" element
     */
    public void setCollateralAmt(java.math.BigDecimal collateralAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COLLATERALAMT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COLLATERALAMT$18);
            }
            target.setBigDecimalValue(collateralAmt);
        }
    }
    
    /**
     * Sets (as xml) the "CollateralAmt" element
     */
    public void xsetCollateralAmt(com.cibeg.www.esb.common.v5_5.simpletypes.ND202Type collateralAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND202Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND202Type)get_store().find_element_user(COLLATERALAMT$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND202Type)get_store().add_element_user(COLLATERALAMT$18);
            }
            target.set(collateralAmt);
        }
    }
    
    /**
     * Unsets the "CollateralAmt" element
     */
    public void unsetCollateralAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COLLATERALAMT$18, 0);
        }
    }
    
    /**
     * Gets the "PmtMethod" element
     */
    public java.lang.String getPmtMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMTMETHOD$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PmtMethod" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.CreditCardPmtMethodEnumType xgetPmtMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.CreditCardPmtMethodEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.CreditCardPmtMethodEnumType)get_store().find_element_user(PMTMETHOD$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "PmtMethod" element
     */
    public boolean isSetPmtMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PMTMETHOD$20) != 0;
        }
    }
    
    /**
     * Sets the "PmtMethod" element
     */
    public void setPmtMethod(java.lang.String pmtMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMTMETHOD$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PMTMETHOD$20);
            }
            target.setStringValue(pmtMethod);
        }
    }
    
    /**
     * Sets (as xml) the "PmtMethod" element
     */
    public void xsetPmtMethod(com.cibeg.www.esb.common.v5_5.enums.CreditCardPmtMethodEnumType pmtMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.CreditCardPmtMethodEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.CreditCardPmtMethodEnumType)get_store().find_element_user(PMTMETHOD$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.CreditCardPmtMethodEnumType)get_store().add_element_user(PMTMETHOD$20);
            }
            target.set(pmtMethod);
        }
    }
    
    /**
     * Unsets the "PmtMethod" element
     */
    public void unsetPmtMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PMTMETHOD$20, 0);
        }
    }
    
    /**
     * Gets the "MidasAcctNum" element
     */
    public java.lang.String getMidasAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIDASACCTNUM$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MidasAcctNum" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetMidasAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(MIDASACCTNUM$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "MidasAcctNum" element
     */
    public boolean isSetMidasAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MIDASACCTNUM$22) != 0;
        }
    }
    
    /**
     * Sets the "MidasAcctNum" element
     */
    public void setMidasAcctNum(java.lang.String midasAcctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIDASACCTNUM$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIDASACCTNUM$22);
            }
            target.setStringValue(midasAcctNum);
        }
    }
    
    /**
     * Sets (as xml) the "MidasAcctNum" element
     */
    public void xsetMidasAcctNum(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type midasAcctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(MIDASACCTNUM$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(MIDASACCTNUM$22);
            }
            target.set(midasAcctNum);
        }
    }
    
    /**
     * Unsets the "MidasAcctNum" element
     */
    public void unsetMidasAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MIDASACCTNUM$22, 0);
        }
    }
    
    /**
     * Gets the "LegalDocument" element
     */
    public java.lang.String getLegalDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALDOCUMENT$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalDocument" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetLegalDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().find_element_user(LEGALDOCUMENT$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "LegalDocument" element
     */
    public boolean isSetLegalDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALDOCUMENT$24) != 0;
        }
    }
    
    /**
     * Sets the "LegalDocument" element
     */
    public void setLegalDocument(java.lang.String legalDocument)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALDOCUMENT$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALDOCUMENT$24);
            }
            target.setStringValue(legalDocument);
        }
    }
    
    /**
     * Sets (as xml) the "LegalDocument" element
     */
    public void xsetLegalDocument(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type legalDocument)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().find_element_user(LEGALDOCUMENT$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().add_element_user(LEGALDOCUMENT$24);
            }
            target.set(legalDocument);
        }
    }
    
    /**
     * Unsets the "LegalDocument" element
     */
    public void unsetLegalDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALDOCUMENT$24, 0);
        }
    }
    
    /**
     * Gets the "Residence" element
     */
    public java.lang.String getResidence()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESIDENCE$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Residence" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type xgetResidence()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type)get_store().find_element_user(RESIDENCE$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "Residence" element
     */
    public boolean isSetResidence()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RESIDENCE$26) != 0;
        }
    }
    
    /**
     * Sets the "Residence" element
     */
    public void setResidence(java.lang.String residence)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESIDENCE$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RESIDENCE$26);
            }
            target.setStringValue(residence);
        }
    }
    
    /**
     * Sets (as xml) the "Residence" element
     */
    public void xsetResidence(com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type residence)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type)get_store().find_element_user(RESIDENCE$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type)get_store().add_element_user(RESIDENCE$26);
            }
            target.set(residence);
        }
    }
    
    /**
     * Unsets the "Residence" element
     */
    public void unsetResidence()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RESIDENCE$26, 0);
        }
    }
    
    /**
     * Gets the "CategoryCode" element
     */
    public java.lang.String getCategoryCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CATEGORYCODE$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CategoryCode" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.CategoryCodeEnumType xgetCategoryCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.CategoryCodeEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.CategoryCodeEnumType)get_store().find_element_user(CATEGORYCODE$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "CategoryCode" element
     */
    public boolean isSetCategoryCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CATEGORYCODE$28) != 0;
        }
    }
    
    /**
     * Sets the "CategoryCode" element
     */
    public void setCategoryCode(java.lang.String categoryCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CATEGORYCODE$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CATEGORYCODE$28);
            }
            target.setStringValue(categoryCode);
        }
    }
    
    /**
     * Sets (as xml) the "CategoryCode" element
     */
    public void xsetCategoryCode(com.cibeg.www.esb.common.v5_5.enums.CategoryCodeEnumType categoryCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.CategoryCodeEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.CategoryCodeEnumType)get_store().find_element_user(CATEGORYCODE$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.CategoryCodeEnumType)get_store().add_element_user(CATEGORYCODE$28);
            }
            target.set(categoryCode);
        }
    }
    
    /**
     * Unsets the "CategoryCode" element
     */
    public void unsetCategoryCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CATEGORYCODE$28, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYTYPE$30, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type xgetPartyType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type)get_store().find_element_user(PARTYTYPE$30, 0);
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
            return get_store().count_elements(PARTYTYPE$30) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYTYPE$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYTYPE$30);
            }
            target.setStringValue(partyType);
        }
    }
    
    /**
     * Sets (as xml) the "PartyType" element
     */
    public void xsetPartyType(com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type partyType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type)get_store().find_element_user(PARTYTYPE$30, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type)get_store().add_element_user(PARTYTYPE$30);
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
            get_store().remove_element(PARTYTYPE$30, 0);
        }
    }
    
    /**
     * Gets the "ResidenceType" element
     */
    public java.lang.String getResidenceType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESIDENCETYPE$32, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ResidenceType" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetResidenceType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(RESIDENCETYPE$32, 0);
            return target;
        }
    }
    
    /**
     * True if has "ResidenceType" element
     */
    public boolean isSetResidenceType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RESIDENCETYPE$32) != 0;
        }
    }
    
    /**
     * Sets the "ResidenceType" element
     */
    public void setResidenceType(java.lang.String residenceType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESIDENCETYPE$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RESIDENCETYPE$32);
            }
            target.setStringValue(residenceType);
        }
    }
    
    /**
     * Sets (as xml) the "ResidenceType" element
     */
    public void xsetResidenceType(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type residenceType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(RESIDENCETYPE$32, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(RESIDENCETYPE$32);
            }
            target.set(residenceType);
        }
    }
    
    /**
     * Unsets the "ResidenceType" element
     */
    public void unsetResidenceType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RESIDENCETYPE$32, 0);
        }
    }
    
    /**
     * Gets the "SemaNumber" element
     */
    public java.lang.String getSemaNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SEMANUMBER$34, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SemaNumber" element
     */
    public org.apache.xmlbeans.XmlString xgetSemaNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SEMANUMBER$34, 0);
            return target;
        }
    }
    
    /**
     * True if has "SemaNumber" element
     */
    public boolean isSetSemaNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SEMANUMBER$34) != 0;
        }
    }
    
    /**
     * Sets the "SemaNumber" element
     */
    public void setSemaNumber(java.lang.String semaNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SEMANUMBER$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SEMANUMBER$34);
            }
            target.setStringValue(semaNumber);
        }
    }
    
    /**
     * Sets (as xml) the "SemaNumber" element
     */
    public void xsetSemaNumber(org.apache.xmlbeans.XmlString semaNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SEMANUMBER$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SEMANUMBER$34);
            }
            target.set(semaNumber);
        }
    }
    
    /**
     * Unsets the "SemaNumber" element
     */
    public void unsetSemaNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SEMANUMBER$34, 0);
        }
    }
    
    /**
     * Gets the "CreditAccNum" element
     */
    public java.lang.String getCreditAccNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITACCNUM$36, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CreditAccNum" element
     */
    public org.apache.xmlbeans.XmlString xgetCreditAccNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CREDITACCNUM$36, 0);
            return target;
        }
    }
    
    /**
     * True if has "CreditAccNum" element
     */
    public boolean isSetCreditAccNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITACCNUM$36) != 0;
        }
    }
    
    /**
     * Sets the "CreditAccNum" element
     */
    public void setCreditAccNum(java.lang.String creditAccNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITACCNUM$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CREDITACCNUM$36);
            }
            target.setStringValue(creditAccNum);
        }
    }
    
    /**
     * Sets (as xml) the "CreditAccNum" element
     */
    public void xsetCreditAccNum(org.apache.xmlbeans.XmlString creditAccNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CREDITACCNUM$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CREDITACCNUM$36);
            }
            target.set(creditAccNum);
        }
    }
    
    /**
     * Unsets the "CreditAccNum" element
     */
    public void unsetCreditAccNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITACCNUM$36, 0);
        }
    }
}
