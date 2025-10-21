/*
 * XML Type:  AutoLoanAppInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/loans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.loans.AutoLoanAppInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.loans.impl;
/**
 * An XML AutoLoanAppInfoType(@http://www.cibeg.com/esb/financial/objects/v5.5/loans).
 *
 * This is a complex type.
 */
public class AutoLoanAppInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.loans.AutoLoanAppInfoType
{
    private static final long serialVersionUID = 1L;
    
    public AutoLoanAppInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LOANAMT$0 = 
        new javax.xml.namespace.QName("", "LoanAmt");
    private static final javax.xml.namespace.QName LOANTYPE$2 = 
        new javax.xml.namespace.QName("", "LoanType");
    private static final javax.xml.namespace.QName ANNUITYTYPE$4 = 
        new javax.xml.namespace.QName("", "AnnuityType");
    private static final javax.xml.namespace.QName INTEREST$6 = 
        new javax.xml.namespace.QName("", "Interest");
    private static final javax.xml.namespace.QName CHARGES$8 = 
        new javax.xml.namespace.QName("", "Charges");
    private static final javax.xml.namespace.QName INSTALMENT$10 = 
        new javax.xml.namespace.QName("", "Instalment");
    private static final javax.xml.namespace.QName VEHICLEINFO$12 = 
        new javax.xml.namespace.QName("", "VehicleInfo");
    private static final javax.xml.namespace.QName GUARANTORIND$14 = 
        new javax.xml.namespace.QName("", "GuarantorInd");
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
    private static final javax.xml.namespace.QName SUPPENTITY$28 = 
        new javax.xml.namespace.QName("", "SuppEntity");
    private static final javax.xml.namespace.QName ENTITYREF$30 = 
        new javax.xml.namespace.QName("", "EntityRef");
    private static final javax.xml.namespace.QName CMRELATION$32 = 
        new javax.xml.namespace.QName("", "CMRelation");
    
    
    /**
     * Gets the "LoanAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getLoanAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(LOANAMT$0, 0);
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
            return get_store().count_elements(LOANAMT$0) != 0;
        }
    }
    
    /**
     * Sets the "LoanAmt" element
     */
    public void setLoanAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType loanAmt)
    {
        generatedSetterHelperImpl(loanAmt, LOANAMT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LoanAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewLoanAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(LOANAMT$0);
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
            get_store().remove_element(LOANAMT$0, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANTYPE$2, 0);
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
    public com.cibeg.www.esb.common.v5_5.enums.LoanTypeEnumType xgetLoanType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.LoanTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.LoanTypeEnumType)get_store().find_element_user(LOANTYPE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "LoanType" element
     */
    public boolean isSetLoanType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANTYPE$2) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANTYPE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANTYPE$2);
            }
            target.setStringValue(loanType);
        }
    }
    
    /**
     * Sets (as xml) the "LoanType" element
     */
    public void xsetLoanType(com.cibeg.www.esb.common.v5_5.enums.LoanTypeEnumType loanType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.LoanTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.LoanTypeEnumType)get_store().find_element_user(LOANTYPE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.LoanTypeEnumType)get_store().add_element_user(LOANTYPE$2);
            }
            target.set(loanType);
        }
    }
    
    /**
     * Unsets the "LoanType" element
     */
    public void unsetLoanType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANTYPE$2, 0);
        }
    }
    
    /**
     * Gets the "AnnuityType" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.LoanApplicationAnnuityType.Enum getAnnuityType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ANNUITYTYPE$4, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v5_5.enums.LoanApplicationAnnuityType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "AnnuityType" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.LoanApplicationAnnuityType xgetAnnuityType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.LoanApplicationAnnuityType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.LoanApplicationAnnuityType)get_store().find_element_user(ANNUITYTYPE$4, 0);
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
            return get_store().count_elements(ANNUITYTYPE$4) != 0;
        }
    }
    
    /**
     * Sets the "AnnuityType" element
     */
    public void setAnnuityType(com.cibeg.www.esb.common.v5_5.enums.LoanApplicationAnnuityType.Enum annuityType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ANNUITYTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ANNUITYTYPE$4);
            }
            target.setEnumValue(annuityType);
        }
    }
    
    /**
     * Sets (as xml) the "AnnuityType" element
     */
    public void xsetAnnuityType(com.cibeg.www.esb.common.v5_5.enums.LoanApplicationAnnuityType annuityType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.LoanApplicationAnnuityType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.LoanApplicationAnnuityType)get_store().find_element_user(ANNUITYTYPE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.LoanApplicationAnnuityType)get_store().add_element_user(ANNUITYTYPE$4);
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
            get_store().remove_element(ANNUITYTYPE$4, 0);
        }
    }
    
    /**
     * Gets the "Interest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType getInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType)get_store().find_element_user(INTEREST$6, 0);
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
            return get_store().count_elements(INTEREST$6) != 0;
        }
    }
    
    /**
     * Sets the "Interest" element
     */
    public void setInterest(com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType interest)
    {
        generatedSetterHelperImpl(interest, INTEREST$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Interest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType addNewInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType)get_store().add_element_user(INTEREST$6);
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
            get_store().remove_element(INTEREST$6, 0);
        }
    }
    
    /**
     * Gets array of all "Charges" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType[] getChargesArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CHARGES$8, targetList);
            com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType[] result = new com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Charges" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType getChargesArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType)get_store().find_element_user(CHARGES$8, i);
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
            return get_store().count_elements(CHARGES$8);
        }
    }
    
    /**
     * Sets array of all "Charges" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setChargesArray(com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType[] chargesArray)
    {
        check_orphaned();
        arraySetterHelper(chargesArray, CHARGES$8);
    }
    
    /**
     * Sets ith "Charges" element
     */
    public void setChargesArray(int i, com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType charges)
    {
        generatedSetterHelperImpl(charges, CHARGES$8, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Charges" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType insertNewCharges(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType)get_store().insert_element_user(CHARGES$8, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Charges" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType addNewCharges()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType)get_store().add_element_user(CHARGES$8);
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
            get_store().remove_element(CHARGES$8, i);
        }
    }
    
    /**
     * Gets the "Instalment" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.InstalmentType getInstalment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.InstalmentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.InstalmentType)get_store().find_element_user(INSTALMENT$10, 0);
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
            return get_store().count_elements(INSTALMENT$10) != 0;
        }
    }
    
    /**
     * Sets the "Instalment" element
     */
    public void setInstalment(com.cibeg.www.esb.financial.objects.v5_5.commontypes.InstalmentType instalment)
    {
        generatedSetterHelperImpl(instalment, INSTALMENT$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Instalment" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.InstalmentType addNewInstalment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.InstalmentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.InstalmentType)get_store().add_element_user(INSTALMENT$10);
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
            get_store().remove_element(INSTALMENT$10, 0);
        }
    }
    
    /**
     * Gets the "VehicleInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.loans.VehicleType getVehicleInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.loans.VehicleType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.loans.VehicleType)get_store().find_element_user(VEHICLEINFO$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "VehicleInfo" element
     */
    public boolean isSetVehicleInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(VEHICLEINFO$12) != 0;
        }
    }
    
    /**
     * Sets the "VehicleInfo" element
     */
    public void setVehicleInfo(com.cibeg.www.esb.financial.objects.v5_5.loans.VehicleType vehicleInfo)
    {
        generatedSetterHelperImpl(vehicleInfo, VEHICLEINFO$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "VehicleInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.loans.VehicleType addNewVehicleInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.loans.VehicleType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.loans.VehicleType)get_store().add_element_user(VEHICLEINFO$12);
            return target;
        }
    }
    
    /**
     * Unsets the "VehicleInfo" element
     */
    public void unsetVehicleInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(VEHICLEINFO$12, 0);
        }
    }
    
    /**
     * Gets the "GuarantorInd" element
     */
    public boolean getGuarantorInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GUARANTORIND$14, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "GuarantorInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetGuarantorInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(GUARANTORIND$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "GuarantorInd" element
     */
    public boolean isSetGuarantorInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GUARANTORIND$14) != 0;
        }
    }
    
    /**
     * Sets the "GuarantorInd" element
     */
    public void setGuarantorInd(boolean guarantorInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GUARANTORIND$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GUARANTORIND$14);
            }
            target.setBooleanValue(guarantorInd);
        }
    }
    
    /**
     * Sets (as xml) the "GuarantorInd" element
     */
    public void xsetGuarantorInd(org.apache.xmlbeans.XmlBoolean guarantorInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(GUARANTORIND$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(GUARANTORIND$14);
            }
            target.set(guarantorInd);
        }
    }
    
    /**
     * Unsets the "GuarantorInd" element
     */
    public void unsetGuarantorInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GUARANTORIND$14, 0);
        }
    }
    
    /**
     * Gets the "Term" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.TermType getTerm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.TermType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.TermType)get_store().find_element_user(TERM$16, 0);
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
    public void setTerm(com.cibeg.www.esb.financial.objects.v5_5.commontypes.TermType term)
    {
        generatedSetterHelperImpl(term, TERM$16, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Term" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.TermType addNewTerm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.TermType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.TermType)get_store().add_element_user(TERM$16);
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
    public com.cibeg.www.esb.common.v5_5.enums.FreqOpenEnumType xgetRepayFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.FreqOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.FreqOpenEnumType)get_store().find_element_user(REPAYFREQ$18, 0);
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
    public void xsetRepayFreq(com.cibeg.www.esb.common.v5_5.enums.FreqOpenEnumType repayFreq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.FreqOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.FreqOpenEnumType)get_store().find_element_user(REPAYFREQ$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.FreqOpenEnumType)get_store().add_element_user(REPAYFREQ$18);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetStartDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(STARTDT$20, 0);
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
    public void xsetStartDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType startDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(STARTDT$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(STARTDT$20);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetEndDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(ENDDT$22, 0);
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
    public void xsetEndDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType endDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(ENDDT$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(ENDDT$22);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetSegment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(SEGMENT$26, 0);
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
    public void xsetSegment(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type segment)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(SEGMENT$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(SEGMENT$26);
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
     * Gets array of all "SuppEntity" elements
     */
    public java.lang.String[] getSuppEntityArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SUPPENTITY$28, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "SuppEntity" element
     */
    public java.lang.String getSuppEntityArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUPPENTITY$28, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "SuppEntity" elements
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type[] xgetSuppEntityArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SUPPENTITY$28, targetList);
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type[] result = new com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "SuppEntity" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetSuppEntityArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(SUPPENTITY$28, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "SuppEntity" element
     */
    public int sizeOfSuppEntityArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SUPPENTITY$28);
        }
    }
    
    /**
     * Sets array of all "SuppEntity" element
     */
    public void setSuppEntityArray(java.lang.String[] suppEntityArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(suppEntityArray, SUPPENTITY$28);
        }
    }
    
    /**
     * Sets ith "SuppEntity" element
     */
    public void setSuppEntityArray(int i, java.lang.String suppEntity)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SUPPENTITY$28, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(suppEntity);
        }
    }
    
    /**
     * Sets (as xml) array of all "SuppEntity" element
     */
    public void xsetSuppEntityArray(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type[]suppEntityArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(suppEntityArray, SUPPENTITY$28);
        }
    }
    
    /**
     * Sets (as xml) ith "SuppEntity" element
     */
    public void xsetSuppEntityArray(int i, com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type suppEntity)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(SUPPENTITY$28, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(suppEntity);
        }
    }
    
    /**
     * Inserts the value as the ith "SuppEntity" element
     */
    public void insertSuppEntity(int i, java.lang.String suppEntity)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(SUPPENTITY$28, i);
            target.setStringValue(suppEntity);
        }
    }
    
    /**
     * Appends the value as the last "SuppEntity" element
     */
    public void addSuppEntity(java.lang.String suppEntity)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SUPPENTITY$28);
            target.setStringValue(suppEntity);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SuppEntity" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type insertNewSuppEntity(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().insert_element_user(SUPPENTITY$28, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SuppEntity" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type addNewSuppEntity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(SUPPENTITY$28);
            return target;
        }
    }
    
    /**
     * Removes the ith "SuppEntity" element
     */
    public void removeSuppEntity(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SUPPENTITY$28, i);
        }
    }
    
    /**
     * Gets array of all "EntityRef" elements
     */
    public java.lang.String[] getEntityRefArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ENTITYREF$30, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "EntityRef" element
     */
    public java.lang.String getEntityRefArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENTITYREF$30, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "EntityRef" elements
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type[] xgetEntityRefArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ENTITYREF$30, targetList);
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type[] result = new com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "EntityRef" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetEntityRefArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(ENTITYREF$30, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "EntityRef" element
     */
    public int sizeOfEntityRefArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ENTITYREF$30);
        }
    }
    
    /**
     * Sets array of all "EntityRef" element
     */
    public void setEntityRefArray(java.lang.String[] entityRefArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(entityRefArray, ENTITYREF$30);
        }
    }
    
    /**
     * Sets ith "EntityRef" element
     */
    public void setEntityRefArray(int i, java.lang.String entityRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENTITYREF$30, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(entityRef);
        }
    }
    
    /**
     * Sets (as xml) array of all "EntityRef" element
     */
    public void xsetEntityRefArray(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type[]entityRefArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(entityRefArray, ENTITYREF$30);
        }
    }
    
    /**
     * Sets (as xml) ith "EntityRef" element
     */
    public void xsetEntityRefArray(int i, com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type entityRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(ENTITYREF$30, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(entityRef);
        }
    }
    
    /**
     * Inserts the value as the ith "EntityRef" element
     */
    public void insertEntityRef(int i, java.lang.String entityRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(ENTITYREF$30, i);
            target.setStringValue(entityRef);
        }
    }
    
    /**
     * Appends the value as the last "EntityRef" element
     */
    public void addEntityRef(java.lang.String entityRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ENTITYREF$30);
            target.setStringValue(entityRef);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "EntityRef" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type insertNewEntityRef(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().insert_element_user(ENTITYREF$30, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "EntityRef" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type addNewEntityRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(ENTITYREF$30);
            return target;
        }
    }
    
    /**
     * Removes the ith "EntityRef" element
     */
    public void removeEntityRef(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ENTITYREF$30, i);
        }
    }
    
    /**
     * Gets array of all "CMRelation" elements
     */
    public java.lang.String[] getCMRelationArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CMRELATION$32, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "CMRelation" element
     */
    public java.lang.String getCMRelationArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CMRELATION$32, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "CMRelation" elements
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type[] xgetCMRelationArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CMRELATION$32, targetList);
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type[] result = new com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "CMRelation" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetCMRelationArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(CMRELATION$32, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CMRelation" element
     */
    public int sizeOfCMRelationArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CMRELATION$32);
        }
    }
    
    /**
     * Sets array of all "CMRelation" element
     */
    public void setCMRelationArray(java.lang.String[] cmRelationArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(cmRelationArray, CMRELATION$32);
        }
    }
    
    /**
     * Sets ith "CMRelation" element
     */
    public void setCMRelationArray(int i, java.lang.String cmRelation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CMRELATION$32, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(cmRelation);
        }
    }
    
    /**
     * Sets (as xml) array of all "CMRelation" element
     */
    public void xsetCMRelationArray(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type[]cmRelationArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(cmRelationArray, CMRELATION$32);
        }
    }
    
    /**
     * Sets (as xml) ith "CMRelation" element
     */
    public void xsetCMRelationArray(int i, com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type cmRelation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(CMRELATION$32, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(cmRelation);
        }
    }
    
    /**
     * Inserts the value as the ith "CMRelation" element
     */
    public void insertCMRelation(int i, java.lang.String cmRelation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(CMRELATION$32, i);
            target.setStringValue(cmRelation);
        }
    }
    
    /**
     * Appends the value as the last "CMRelation" element
     */
    public void addCMRelation(java.lang.String cmRelation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CMRELATION$32);
            target.setStringValue(cmRelation);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CMRelation" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type insertNewCMRelation(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().insert_element_user(CMRELATION$32, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CMRelation" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type addNewCMRelation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(CMRELATION$32);
            return target;
        }
    }
    
    /**
     * Removes the ith "CMRelation" element
     */
    public void removeCMRelation(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CMRELATION$32, i);
        }
    }
}
