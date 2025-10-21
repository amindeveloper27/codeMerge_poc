/*
 * XML Type:  RetrieveLegalNegativePartyRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.RetrieveLegalNegativePartyRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party.impl;
/**
 * An XML RetrieveLegalNegativePartyRequestType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public class RetrieveLegalNegativePartyRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.RetrieveLegalNegativePartyRequestType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveLegalNegativePartyRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FULLNAMEAR$0 = 
        new javax.xml.namespace.QName("", "FullNameAr");
    private static final javax.xml.namespace.QName FIRSTNAMEAR$2 = 
        new javax.xml.namespace.QName("", "FirstNameAr");
    private static final javax.xml.namespace.QName MIDDLENAMEAR$4 = 
        new javax.xml.namespace.QName("", "MiddleNameAr");
    private static final javax.xml.namespace.QName LASTNAMEAR$6 = 
        new javax.xml.namespace.QName("", "LastNameAr");
    private static final javax.xml.namespace.QName LEGALIDENTITY$8 = 
        new javax.xml.namespace.QName("", "LegalIdentity");
    private static final javax.xml.namespace.QName BIRTHDT$10 = 
        new javax.xml.namespace.QName("", "BirthDt");
    private static final javax.xml.namespace.QName GENDER$12 = 
        new javax.xml.namespace.QName("", "Gender");
    private static final javax.xml.namespace.QName PRINTID$14 = 
        new javax.xml.namespace.QName("", "PrintID");
    private static final javax.xml.namespace.QName MATCHSCORE$16 = 
        new javax.xml.namespace.QName("", "MatchScore");
    private static final javax.xml.namespace.QName LEGALNOTES$18 = 
        new javax.xml.namespace.QName("", "LegalNotes");
    
    
    /**
     * Gets the "FullNameAr" element
     */
    public java.lang.String getFullNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FULLNAMEAR$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FullNameAr" element
     */
    public org.apache.xmlbeans.XmlString xgetFullNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FULLNAMEAR$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "FullNameAr" element
     */
    public boolean isSetFullNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FULLNAMEAR$0) != 0;
        }
    }
    
    /**
     * Sets the "FullNameAr" element
     */
    public void setFullNameAr(java.lang.String fullNameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FULLNAMEAR$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FULLNAMEAR$0);
            }
            target.setStringValue(fullNameAr);
        }
    }
    
    /**
     * Sets (as xml) the "FullNameAr" element
     */
    public void xsetFullNameAr(org.apache.xmlbeans.XmlString fullNameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FULLNAMEAR$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FULLNAMEAR$0);
            }
            target.set(fullNameAr);
        }
    }
    
    /**
     * Unsets the "FullNameAr" element
     */
    public void unsetFullNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FULLNAMEAR$0, 0);
        }
    }
    
    /**
     * Gets the "FirstNameAr" element
     */
    public java.lang.String getFirstNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIRSTNAMEAR$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FirstNameAr" element
     */
    public org.apache.xmlbeans.XmlString xgetFirstNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FIRSTNAMEAR$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "FirstNameAr" element
     */
    public boolean isSetFirstNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FIRSTNAMEAR$2) != 0;
        }
    }
    
    /**
     * Sets the "FirstNameAr" element
     */
    public void setFirstNameAr(java.lang.String firstNameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIRSTNAMEAR$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FIRSTNAMEAR$2);
            }
            target.setStringValue(firstNameAr);
        }
    }
    
    /**
     * Sets (as xml) the "FirstNameAr" element
     */
    public void xsetFirstNameAr(org.apache.xmlbeans.XmlString firstNameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FIRSTNAMEAR$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FIRSTNAMEAR$2);
            }
            target.set(firstNameAr);
        }
    }
    
    /**
     * Unsets the "FirstNameAr" element
     */
    public void unsetFirstNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FIRSTNAMEAR$2, 0);
        }
    }
    
    /**
     * Gets the "MiddleNameAr" element
     */
    public java.lang.String getMiddleNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIDDLENAMEAR$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MiddleNameAr" element
     */
    public org.apache.xmlbeans.XmlString xgetMiddleNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MIDDLENAMEAR$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "MiddleNameAr" element
     */
    public boolean isSetMiddleNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MIDDLENAMEAR$4) != 0;
        }
    }
    
    /**
     * Sets the "MiddleNameAr" element
     */
    public void setMiddleNameAr(java.lang.String middleNameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIDDLENAMEAR$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIDDLENAMEAR$4);
            }
            target.setStringValue(middleNameAr);
        }
    }
    
    /**
     * Sets (as xml) the "MiddleNameAr" element
     */
    public void xsetMiddleNameAr(org.apache.xmlbeans.XmlString middleNameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MIDDLENAMEAR$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MIDDLENAMEAR$4);
            }
            target.set(middleNameAr);
        }
    }
    
    /**
     * Unsets the "MiddleNameAr" element
     */
    public void unsetMiddleNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MIDDLENAMEAR$4, 0);
        }
    }
    
    /**
     * Gets the "LastNameAr" element
     */
    public java.lang.String getLastNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTNAMEAR$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LastNameAr" element
     */
    public org.apache.xmlbeans.XmlString xgetLastNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LASTNAMEAR$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "LastNameAr" element
     */
    public boolean isSetLastNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LASTNAMEAR$6) != 0;
        }
    }
    
    /**
     * Sets the "LastNameAr" element
     */
    public void setLastNameAr(java.lang.String lastNameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTNAMEAR$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LASTNAMEAR$6);
            }
            target.setStringValue(lastNameAr);
        }
    }
    
    /**
     * Sets (as xml) the "LastNameAr" element
     */
    public void xsetLastNameAr(org.apache.xmlbeans.XmlString lastNameAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LASTNAMEAR$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LASTNAMEAR$6);
            }
            target.set(lastNameAr);
        }
    }
    
    /**
     * Unsets the "LastNameAr" element
     */
    public void unsetLastNameAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LASTNAMEAR$6, 0);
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
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType)get_store().find_element_user(LEGALIDENTITY$8, 0);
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
            return get_store().count_elements(LEGALIDENTITY$8) != 0;
        }
    }
    
    /**
     * Sets the "LegalIdentity" element
     */
    public void setLegalIdentity(com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType legalIdentity)
    {
        generatedSetterHelperImpl(legalIdentity, LEGALIDENTITY$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType)get_store().add_element_user(LEGALIDENTITY$8);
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
            get_store().remove_element(LEGALIDENTITY$8, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHDT$10, 0);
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
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(BIRTHDT$10, 0);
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
            return get_store().count_elements(BIRTHDT$10) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHDT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BIRTHDT$10);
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
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(BIRTHDT$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(BIRTHDT$10);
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
            get_store().remove_element(BIRTHDT$10, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GENDER$12, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GENDER$12, 0);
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
            return get_store().count_elements(GENDER$12) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GENDER$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GENDER$12);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GENDER$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(GENDER$12);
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
            get_store().remove_element(GENDER$12, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRINTID$14, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PRINTID$14, 0);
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
            return get_store().count_elements(PRINTID$14) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRINTID$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRINTID$14);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PRINTID$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PRINTID$14);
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
            get_store().remove_element(PRINTID$14, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATCHSCORE$16, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MATCHSCORE$16, 0);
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
            return get_store().count_elements(MATCHSCORE$16) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATCHSCORE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MATCHSCORE$16);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MATCHSCORE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MATCHSCORE$16);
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
            get_store().remove_element(MATCHSCORE$16, 0);
        }
    }
    
    /**
     * Gets the "LegalNotes" element
     */
    public java.lang.String getLegalNotes()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALNOTES$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LegalNotes" element
     */
    public org.apache.xmlbeans.XmlString xgetLegalNotes()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LEGALNOTES$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "LegalNotes" element
     */
    public boolean isSetLegalNotes()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALNOTES$18) != 0;
        }
    }
    
    /**
     * Sets the "LegalNotes" element
     */
    public void setLegalNotes(java.lang.String legalNotes)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LEGALNOTES$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LEGALNOTES$18);
            }
            target.setStringValue(legalNotes);
        }
    }
    
    /**
     * Sets (as xml) the "LegalNotes" element
     */
    public void xsetLegalNotes(org.apache.xmlbeans.XmlString legalNotes)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LEGALNOTES$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LEGALNOTES$18);
            }
            target.set(legalNotes);
        }
    }
    
    /**
     * Unsets the "LegalNotes" element
     */
    public void unsetLegalNotes()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALNOTES$18, 0);
        }
    }
}
