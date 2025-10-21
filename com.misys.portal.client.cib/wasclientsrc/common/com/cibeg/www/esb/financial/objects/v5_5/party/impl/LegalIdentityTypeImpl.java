/*
 * XML Type:  LegalIdentityType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.party.impl;
/**
 * An XML LegalIdentityType(@http://www.cibeg.com/esb/financial/objects/v5.5/party).
 *
 * This is a complex type.
 */
public class LegalIdentityTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType
{
    private static final long serialVersionUID = 1L;
    
    public LegalIdentityTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LEGALIDENTTYPE$0 = 
        new javax.xml.namespace.QName("", "LegalIdentType");
    private static final javax.xml.namespace.QName LEGALIDENTVALUE$2 = 
        new javax.xml.namespace.QName("", "LegalIdentValue");
    private static final javax.xml.namespace.QName LEGALIDENTISSUEDT$4 = 
        new javax.xml.namespace.QName("", "LegalIdentIssueDt");
    private static final javax.xml.namespace.QName LEGALIDENTEXPDT$6 = 
        new javax.xml.namespace.QName("", "LegalIdentExpDt");
    private static final javax.xml.namespace.QName NAMEONCARD$8 = 
        new javax.xml.namespace.QName("", "NameOnCard");
    private static final javax.xml.namespace.QName LEGALIDENTISSUEAUTHORITY$10 = 
        new javax.xml.namespace.QName("", "LegalIdentIssueAuthority");
    private static final javax.xml.namespace.QName REFUGEEIDFLAG$12 = 
        new javax.xml.namespace.QName("", "RefugeeIDFlag");
    
    
    /**
     * Gets the "LegalIdentType" element
     */
    public java.lang.String getLegalIdentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTTYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalIdentType" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.LegalSelKeysEnumType xgetLegalIdentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.LegalSelKeysEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.LegalSelKeysEnumType)get_store().find_element_user(LEGALIDENTTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "LegalIdentType" element
     */
    public void setLegalIdentType(java.lang.String legalIdentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALIDENTTYPE$0);
            }
            target.setStringValue(legalIdentType);
        }
    }
    
    /**
     * Sets (as xml) the "LegalIdentType" element
     */
    public void xsetLegalIdentType(com.cibeg.www.esb.common.v5_5.enums.LegalSelKeysEnumType legalIdentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.LegalSelKeysEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.LegalSelKeysEnumType)get_store().find_element_user(LEGALIDENTTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.LegalSelKeysEnumType)get_store().add_element_user(LEGALIDENTTYPE$0);
            }
            target.set(legalIdentType);
        }
    }
    
    /**
     * Gets the "LegalIdentValue" element
     */
    public java.lang.String getLegalIdentValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTVALUE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalIdentValue" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C35Type xgetLegalIdentValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C35Type)get_store().find_element_user(LEGALIDENTVALUE$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "LegalIdentValue" element
     */
    public void setLegalIdentValue(java.lang.String legalIdentValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTVALUE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALIDENTVALUE$2);
            }
            target.setStringValue(legalIdentValue);
        }
    }
    
    /**
     * Sets (as xml) the "LegalIdentValue" element
     */
    public void xsetLegalIdentValue(com.cibeg.www.esb.common.v5_5.simpletypes.C35Type legalIdentValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C35Type)get_store().find_element_user(LEGALIDENTVALUE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C35Type)get_store().add_element_user(LEGALIDENTVALUE$2);
            }
            target.set(legalIdentValue);
        }
    }
    
    /**
     * Gets the "LegalIdentIssueDt" element
     */
    public java.util.Calendar getLegalIdentIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTISSUEDT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalIdentIssueDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetLegalIdentIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(LEGALIDENTISSUEDT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "LegalIdentIssueDt" element
     */
    public boolean isSetLegalIdentIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALIDENTISSUEDT$4) != 0;
        }
    }
    
    /**
     * Sets the "LegalIdentIssueDt" element
     */
    public void setLegalIdentIssueDt(java.util.Calendar legalIdentIssueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTISSUEDT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALIDENTISSUEDT$4);
            }
            target.setCalendarValue(legalIdentIssueDt);
        }
    }
    
    /**
     * Sets (as xml) the "LegalIdentIssueDt" element
     */
    public void xsetLegalIdentIssueDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType legalIdentIssueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(LEGALIDENTISSUEDT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(LEGALIDENTISSUEDT$4);
            }
            target.set(legalIdentIssueDt);
        }
    }
    
    /**
     * Unsets the "LegalIdentIssueDt" element
     */
    public void unsetLegalIdentIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALIDENTISSUEDT$4, 0);
        }
    }
    
    /**
     * Gets the "LegalIdentExpDt" element
     */
    public java.util.Calendar getLegalIdentExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTEXPDT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalIdentExpDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetLegalIdentExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(LEGALIDENTEXPDT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "LegalIdentExpDt" element
     */
    public boolean isSetLegalIdentExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALIDENTEXPDT$6) != 0;
        }
    }
    
    /**
     * Sets the "LegalIdentExpDt" element
     */
    public void setLegalIdentExpDt(java.util.Calendar legalIdentExpDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTEXPDT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALIDENTEXPDT$6);
            }
            target.setCalendarValue(legalIdentExpDt);
        }
    }
    
    /**
     * Sets (as xml) the "LegalIdentExpDt" element
     */
    public void xsetLegalIdentExpDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType legalIdentExpDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(LEGALIDENTEXPDT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(LEGALIDENTEXPDT$6);
            }
            target.set(legalIdentExpDt);
        }
    }
    
    /**
     * Unsets the "LegalIdentExpDt" element
     */
    public void unsetLegalIdentExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALIDENTEXPDT$6, 0);
        }
    }
    
    /**
     * Gets the "NameOnCard" element
     */
    public java.lang.String getNameOnCard()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAMEONCARD$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "NameOnCard" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC100Type xgetNameOnCard()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC100Type)get_store().find_element_user(NAMEONCARD$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "NameOnCard" element
     */
    public boolean isSetNameOnCard()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NAMEONCARD$8) != 0;
        }
    }
    
    /**
     * Sets the "NameOnCard" element
     */
    public void setNameOnCard(java.lang.String nameOnCard)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAMEONCARD$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAMEONCARD$8);
            }
            target.setStringValue(nameOnCard);
        }
    }
    
    /**
     * Sets (as xml) the "NameOnCard" element
     */
    public void xsetNameOnCard(com.cibeg.www.esb.common.v5_5.simpletypes.NC100Type nameOnCard)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC100Type)get_store().find_element_user(NAMEONCARD$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC100Type)get_store().add_element_user(NAMEONCARD$8);
            }
            target.set(nameOnCard);
        }
    }
    
    /**
     * Unsets the "NameOnCard" element
     */
    public void unsetNameOnCard()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NAMEONCARD$8, 0);
        }
    }
    
    /**
     * Gets the "LegalIdentIssueAuthority" element
     */
    public java.lang.String getLegalIdentIssueAuthority()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTISSUEAUTHORITY$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalIdentIssueAuthority" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetLegalIdentIssueAuthority()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(LEGALIDENTISSUEAUTHORITY$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "LegalIdentIssueAuthority" element
     */
    public boolean isSetLegalIdentIssueAuthority()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALIDENTISSUEAUTHORITY$10) != 0;
        }
    }
    
    /**
     * Sets the "LegalIdentIssueAuthority" element
     */
    public void setLegalIdentIssueAuthority(java.lang.String legalIdentIssueAuthority)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALIDENTISSUEAUTHORITY$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALIDENTISSUEAUTHORITY$10);
            }
            target.setStringValue(legalIdentIssueAuthority);
        }
    }
    
    /**
     * Sets (as xml) the "LegalIdentIssueAuthority" element
     */
    public void xsetLegalIdentIssueAuthority(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type legalIdentIssueAuthority)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(LEGALIDENTISSUEAUTHORITY$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(LEGALIDENTISSUEAUTHORITY$10);
            }
            target.set(legalIdentIssueAuthority);
        }
    }
    
    /**
     * Unsets the "LegalIdentIssueAuthority" element
     */
    public void unsetLegalIdentIssueAuthority()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALIDENTISSUEAUTHORITY$10, 0);
        }
    }
    
    /**
     * Gets the "RefugeeIDFlag" element
     */
    public java.lang.String getRefugeeIDFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFUGEEIDFLAG$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RefugeeIDFlag" element
     */
    public org.apache.xmlbeans.XmlString xgetRefugeeIDFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REFUGEEIDFLAG$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "RefugeeIDFlag" element
     */
    public boolean isSetRefugeeIDFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REFUGEEIDFLAG$12) != 0;
        }
    }
    
    /**
     * Sets the "RefugeeIDFlag" element
     */
    public void setRefugeeIDFlag(java.lang.String refugeeIDFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFUGEEIDFLAG$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REFUGEEIDFLAG$12);
            }
            target.setStringValue(refugeeIDFlag);
        }
    }
    
    /**
     * Sets (as xml) the "RefugeeIDFlag" element
     */
    public void xsetRefugeeIDFlag(org.apache.xmlbeans.XmlString refugeeIDFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REFUGEEIDFLAG$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REFUGEEIDFLAG$12);
            }
            target.set(refugeeIDFlag);
        }
    }
    
    /**
     * Unsets the "RefugeeIDFlag" element
     */
    public void unsetRefugeeIDFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REFUGEEIDFLAG$12, 0);
        }
    }
}
