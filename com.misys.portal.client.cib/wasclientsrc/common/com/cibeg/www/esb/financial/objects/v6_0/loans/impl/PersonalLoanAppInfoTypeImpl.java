/*
 * XML Type:  PersonalLoanAppInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.loans.PersonalLoanAppInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.loans.impl;
/**
 * An XML PersonalLoanAppInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/loans).
 *
 * This is a complex type.
 */
public class PersonalLoanAppInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.loans.PersonalLoanAppInfoType
{
    private static final long serialVersionUID = 1L;
    
    public PersonalLoanAppInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PURPOSEIDENT$0 = 
        new javax.xml.namespace.QName("", "PurposeIdent");
    private static final javax.xml.namespace.QName LOANAMT$2 = 
        new javax.xml.namespace.QName("", "LoanAmt");
    private static final javax.xml.namespace.QName LOANTYPE$4 = 
        new javax.xml.namespace.QName("", "LoanType");
    private static final javax.xml.namespace.QName ANNUITYTYPE$6 = 
        new javax.xml.namespace.QName("", "AnnuityType");
    private static final javax.xml.namespace.QName INTEREST$8 = 
        new javax.xml.namespace.QName("", "Interest");
    private static final javax.xml.namespace.QName CHARGES$10 = 
        new javax.xml.namespace.QName("", "Charges");
    private static final javax.xml.namespace.QName INSTALMENT$12 = 
        new javax.xml.namespace.QName("", "Instalment");
    private static final javax.xml.namespace.QName LOANPURPOSE$14 = 
        new javax.xml.namespace.QName("", "LoanPurpose");
    private static final javax.xml.namespace.QName TERM$16 = 
        new javax.xml.namespace.QName("", "Term");
    private static final javax.xml.namespace.QName REPAYFREQ$18 = 
        new javax.xml.namespace.QName("", "RepayFreq");
    private static final javax.xml.namespace.QName STARTDT$20 = 
        new javax.xml.namespace.QName("", "StartDt");
    private static final javax.xml.namespace.QName ENDDT$22 = 
        new javax.xml.namespace.QName("", "EndDt");
    private static final javax.xml.namespace.QName CALCIND$24 = 
        new javax.xml.namespace.QName("", "CalcInd");
    private static final javax.xml.namespace.QName SEGMENT$26 = 
        new javax.xml.namespace.QName("", "Segment");
    private static final javax.xml.namespace.QName COMPNAME$28 = 
        new javax.xml.namespace.QName("", "CompName");
    
    
    /**
     * Gets the "PurposeIdent" element
     */
    public java.lang.String getPurposeIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PURPOSEIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PurposeIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type xgetPurposeIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(PURPOSEIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "PurposeIdent" element
     */
    public boolean isSetPurposeIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PURPOSEIDENT$0) != 0;
        }
    }
    
    /**
     * Sets the "PurposeIdent" element
     */
    public void setPurposeIdent(java.lang.String purposeIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PURPOSEIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PURPOSEIDENT$0);
            }
            target.setStringValue(purposeIdent);
        }
    }
    
    /**
     * Sets (as xml) the "PurposeIdent" element
     */
    public void xsetPurposeIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type purposeIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(PURPOSEIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().add_element_user(PURPOSEIDENT$0);
            }
            target.set(purposeIdent);
        }
    }
    
    /**
     * Unsets the "PurposeIdent" element
     */
    public void unsetPurposeIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PURPOSEIDENT$0, 0);
        }
    }
    
    /**
     * Gets the "LoanAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getLoanAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(LOANAMT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LoanAmt" element
     */
    public boolean isSetLoanAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANAMT$2) != 0;
        }
    }
    
    /**
     * Sets the "LoanAmt" element
     */
    public void setLoanAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType loanAmt)
    {
        generatedSetterHelperImpl(loanAmt, LOANAMT$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LoanAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewLoanAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(LOANAMT$2);
            return target;
        }
    }
    
    /**
     * Unsets the "LoanAmt" element
     */
    public void unsetLoanAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANAMT$2, 0);
        }
    }
    
    /**
     * Gets the "LoanType" element
     */
    public java.lang.String getLoanType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANTYPE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LoanType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.LoanTypeEnumType xgetLoanType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.LoanTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.LoanTypeEnumType)get_store().find_element_user(LOANTYPE$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "LoanType" element
     */
    public void setLoanType(java.lang.String loanType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANTYPE$4);
            }
            target.setStringValue(loanType);
        }
    }
    
    /**
     * Sets (as xml) the "LoanType" element
     */
    public void xsetLoanType(com.cibeg.www.esb.common.v6_0.enums.LoanTypeEnumType loanType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.LoanTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.LoanTypeEnumType)get_store().find_element_user(LOANTYPE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.LoanTypeEnumType)get_store().add_element_user(LOANTYPE$4);
            }
            target.set(loanType);
        }
    }
    
    /**
     * Gets the "AnnuityType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.LoanApplicationAnnuityType.Enum getAnnuityType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ANNUITYTYPE$6, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v6_0.enums.LoanApplicationAnnuityType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "AnnuityType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.LoanApplicationAnnuityType xgetAnnuityType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.LoanApplicationAnnuityType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.LoanApplicationAnnuityType)get_store().find_element_user(ANNUITYTYPE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "AnnuityType" element
     */
    public boolean isSetAnnuityType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ANNUITYTYPE$6) != 0;
        }
    }
    
    /**
     * Sets the "AnnuityType" element
     */
    public void setAnnuityType(com.cibeg.www.esb.common.v6_0.enums.LoanApplicationAnnuityType.Enum annuityType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ANNUITYTYPE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ANNUITYTYPE$6);
            }
            target.setEnumValue(annuityType);
        }
    }
    
    /**
     * Sets (as xml) the "AnnuityType" element
     */
    public void xsetAnnuityType(com.cibeg.www.esb.common.v6_0.enums.LoanApplicationAnnuityType annuityType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.LoanApplicationAnnuityType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.LoanApplicationAnnuityType)get_store().find_element_user(ANNUITYTYPE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.LoanApplicationAnnuityType)get_store().add_element_user(ANNUITYTYPE$6);
            }
            target.set(annuityType);
        }
    }
    
    /**
     * Unsets the "AnnuityType" element
     */
    public void unsetAnnuityType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ANNUITYTYPE$6, 0);
        }
    }
    
    /**
     * Gets the "Interest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType getInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType)get_store().find_element_user(INTEREST$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Interest" element
     */
    public boolean isSetInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTEREST$8) != 0;
        }
    }
    
    /**
     * Sets the "Interest" element
     */
    public void setInterest(com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType interest)
    {
        generatedSetterHelperImpl(interest, INTEREST$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Interest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType addNewInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AccountInterestType)get_store().add_element_user(INTEREST$8);
            return target;
        }
    }
    
    /**
     * Unsets the "Interest" element
     */
    public void unsetInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTEREST$8, 0);
        }
    }
    
    /**
     * Gets array of all "Charges" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType[] getChargesArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CHARGES$10, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType[] result = new com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Charges" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType getChargesArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType)get_store().find_element_user(CHARGES$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Charges" element
     */
    public int sizeOfChargesArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGES$10);
        }
    }
    
    /**
     * Sets array of all "Charges" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setChargesArray(com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType[] chargesArray)
    {
        check_orphaned();
        arraySetterHelper(chargesArray, CHARGES$10);
    }
    
    /**
     * Sets ith "Charges" element
     */
    public void setChargesArray(int i, com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType charges)
    {
        generatedSetterHelperImpl(charges, CHARGES$10, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Charges" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType insertNewCharges(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType)get_store().insert_element_user(CHARGES$10, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Charges" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType addNewCharges()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType)get_store().add_element_user(CHARGES$10);
            return target;
        }
    }
    
    /**
     * Removes the ith "Charges" element
     */
    public void removeCharges(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGES$10, i);
        }
    }
    
    /**
     * Gets the "Instalment" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.InstalmentType getInstalment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.InstalmentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InstalmentType)get_store().find_element_user(INSTALMENT$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Instalment" element
     */
    public boolean isSetInstalment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSTALMENT$12) != 0;
        }
    }
    
    /**
     * Sets the "Instalment" element
     */
    public void setInstalment(com.cibeg.www.esb.financial.objects.v6_0.commontypes.InstalmentType instalment)
    {
        generatedSetterHelperImpl(instalment, INSTALMENT$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Instalment" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.InstalmentType addNewInstalment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.InstalmentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InstalmentType)get_store().add_element_user(INSTALMENT$12);
            return target;
        }
    }
    
    /**
     * Unsets the "Instalment" element
     */
    public void unsetInstalment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSTALMENT$12, 0);
        }
    }
    
    /**
     * Gets the "LoanPurpose" element
     */
    public java.lang.String getLoanPurpose()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANPURPOSE$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LoanPurpose" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type xgetLoanPurpose()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(LOANPURPOSE$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "LoanPurpose" element
     */
    public boolean isSetLoanPurpose()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANPURPOSE$14) != 0;
        }
    }
    
    /**
     * Sets the "LoanPurpose" element
     */
    public void setLoanPurpose(java.lang.String loanPurpose)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANPURPOSE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANPURPOSE$14);
            }
            target.setStringValue(loanPurpose);
        }
    }
    
    /**
     * Sets (as xml) the "LoanPurpose" element
     */
    public void xsetLoanPurpose(com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type loanPurpose)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(LOANPURPOSE$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().add_element_user(LOANPURPOSE$14);
            }
            target.set(loanPurpose);
        }
    }
    
    /**
     * Unsets the "LoanPurpose" element
     */
    public void unsetLoanPurpose()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANPURPOSE$14, 0);
        }
    }
    
    /**
     * Gets the "Term" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.TermType getTerm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.TermType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TermType)get_store().find_element_user(TERM$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Term" element
     */
    public boolean isSetTerm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TERM$16) != 0;
        }
    }
    
    /**
     * Sets the "Term" element
     */
    public void setTerm(com.cibeg.www.esb.financial.objects.v6_0.commontypes.TermType term)
    {
        generatedSetterHelperImpl(term, TERM$16, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Term" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.TermType addNewTerm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.TermType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TermType)get_store().add_element_user(TERM$16);
            return target;
        }
    }
    
    /**
     * Unsets the "Term" element
     */
    public void unsetTerm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TERM$16, 0);
        }
    }
    
    /**
     * Gets the "RepayFreq" element
     */
    public java.lang.String getRepayFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPAYFREQ$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RepayFreq" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType xgetRepayFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType)get_store().find_element_user(REPAYFREQ$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "RepayFreq" element
     */
    public boolean isSetRepayFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REPAYFREQ$18) != 0;
        }
    }
    
    /**
     * Sets the "RepayFreq" element
     */
    public void setRepayFreq(java.lang.String repayFreq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPAYFREQ$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REPAYFREQ$18);
            }
            target.setStringValue(repayFreq);
        }
    }
    
    /**
     * Sets (as xml) the "RepayFreq" element
     */
    public void xsetRepayFreq(com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType repayFreq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType)get_store().find_element_user(REPAYFREQ$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.FreqOpenEnumType)get_store().add_element_user(REPAYFREQ$18);
            }
            target.set(repayFreq);
        }
    }
    
    /**
     * Unsets the "RepayFreq" element
     */
    public void unsetRepayFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REPAYFREQ$18, 0);
        }
    }
    
    /**
     * Gets the "StartDt" element
     */
    public java.util.Calendar getStartDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STARTDT$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "StartDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetStartDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(STARTDT$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "StartDt" element
     */
    public boolean isSetStartDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STARTDT$20) != 0;
        }
    }
    
    /**
     * Sets the "StartDt" element
     */
    public void setStartDt(java.util.Calendar startDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STARTDT$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STARTDT$20);
            }
            target.setCalendarValue(startDt);
        }
    }
    
    /**
     * Sets (as xml) the "StartDt" element
     */
    public void xsetStartDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType startDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(STARTDT$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(STARTDT$20);
            }
            target.set(startDt);
        }
    }
    
    /**
     * Unsets the "StartDt" element
     */
    public void unsetStartDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STARTDT$20, 0);
        }
    }
    
    /**
     * Gets the "EndDt" element
     */
    public java.util.Calendar getEndDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENDDT$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "EndDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetEndDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(ENDDT$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "EndDt" element
     */
    public boolean isSetEndDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ENDDT$22) != 0;
        }
    }
    
    /**
     * Sets the "EndDt" element
     */
    public void setEndDt(java.util.Calendar endDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENDDT$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ENDDT$22);
            }
            target.setCalendarValue(endDt);
        }
    }
    
    /**
     * Sets (as xml) the "EndDt" element
     */
    public void xsetEndDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType endDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(ENDDT$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(ENDDT$22);
            }
            target.set(endDt);
        }
    }
    
    /**
     * Unsets the "EndDt" element
     */
    public void unsetEndDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ENDDT$22, 0);
        }
    }
    
    /**
     * Gets the "CalcInd" element
     */
    public boolean getCalcInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CALCIND$24, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "CalcInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetCalcInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CALCIND$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "CalcInd" element
     */
    public boolean isSetCalcInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CALCIND$24) != 0;
        }
    }
    
    /**
     * Sets the "CalcInd" element
     */
    public void setCalcInd(boolean calcInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CALCIND$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CALCIND$24);
            }
            target.setBooleanValue(calcInd);
        }
    }
    
    /**
     * Sets (as xml) the "CalcInd" element
     */
    public void xsetCalcInd(org.apache.xmlbeans.XmlBoolean calcInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CALCIND$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(CALCIND$24);
            }
            target.set(calcInd);
        }
    }
    
    /**
     * Unsets the "CalcInd" element
     */
    public void unsetCalcInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CALCIND$24, 0);
        }
    }
    
    /**
     * Gets the "Segment" element
     */
    public java.lang.String getSegment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SEGMENT$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Segment" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetSegment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(SEGMENT$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "Segment" element
     */
    public boolean isSetSegment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SEGMENT$26) != 0;
        }
    }
    
    /**
     * Sets the "Segment" element
     */
    public void setSegment(java.lang.String segment)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SEGMENT$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SEGMENT$26);
            }
            target.setStringValue(segment);
        }
    }
    
    /**
     * Sets (as xml) the "Segment" element
     */
    public void xsetSegment(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type segment)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(SEGMENT$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().add_element_user(SEGMENT$26);
            }
            target.set(segment);
        }
    }
    
    /**
     * Unsets the "Segment" element
     */
    public void unsetSegment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SEGMENT$26, 0);
        }
    }
    
    /**
     * Gets the "CompName" element
     */
    public java.lang.String getCompName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPNAME$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CompName" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetCompName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(COMPNAME$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "CompName" element
     */
    public boolean isSetCompName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMPNAME$28) != 0;
        }
    }
    
    /**
     * Sets the "CompName" element
     */
    public void setCompName(java.lang.String compName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPNAME$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMPNAME$28);
            }
            target.setStringValue(compName);
        }
    }
    
    /**
     * Sets (as xml) the "CompName" element
     */
    public void xsetCompName(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type compName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(COMPNAME$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().add_element_user(COMPNAME$28);
            }
            target.set(compName);
        }
    }
    
    /**
     * Unsets the "CompName" element
     */
    public void unsetCompName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMPNAME$28, 0);
        }
    }
}
