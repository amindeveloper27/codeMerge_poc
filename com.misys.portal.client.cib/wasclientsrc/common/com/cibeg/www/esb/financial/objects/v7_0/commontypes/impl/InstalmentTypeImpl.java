/*
 * XML Type:  InstalmentType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.commontypes.InstalmentType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.commontypes.impl;
/**
 * An XML InstalmentType(@http://www.cibeg.com/esb/financial/objects/v7.0/commontypes).
 *
 * This is a complex type.
 */
public class InstalmentTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.commontypes.InstalmentType
{
    private static final long serialVersionUID = 1L;
    
    public InstalmentTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NUMBEROFINSTALMENT$0 = 
        new javax.xml.namespace.QName("", "NumberOfInstalment");
    private static final javax.xml.namespace.QName FREQ$2 = 
        new javax.xml.namespace.QName("", "Freq");
    private static final javax.xml.namespace.QName STARTDT$4 = 
        new javax.xml.namespace.QName("", "StartDt");
    private static final javax.xml.namespace.QName ENDDT$6 = 
        new javax.xml.namespace.QName("", "EndDt");
    private static final javax.xml.namespace.QName CALCULATEINSTALMENTIND$8 = 
        new javax.xml.namespace.QName("", "CalculateInstalmentInd");
    private static final javax.xml.namespace.QName DUEDT$10 = 
        new javax.xml.namespace.QName("", "DueDt");
    private static final javax.xml.namespace.QName OVERDUEAMT$12 = 
        new javax.xml.namespace.QName("", "OverDueAmt");
    private static final javax.xml.namespace.QName TOTALPMTAMT$14 = 
        new javax.xml.namespace.QName("", "TotalPmtAmt");
    private static final javax.xml.namespace.QName PRINCIPALAMT$16 = 
        new javax.xml.namespace.QName("", "PrincipalAmt");
    private static final javax.xml.namespace.QName INTERESTAMT$18 = 
        new javax.xml.namespace.QName("", "InterestAmt");
    private static final javax.xml.namespace.QName FEESAMT$20 = 
        new javax.xml.namespace.QName("", "FeesAmt");
    private static final javax.xml.namespace.QName CREDITPRODBAL$22 = 
        new javax.xml.namespace.QName("", "CreditProdBal");
    private static final javax.xml.namespace.QName INTEREST$24 = 
        new javax.xml.namespace.QName("", "Interest");
    private static final javax.xml.namespace.QName CHARGE$26 = 
        new javax.xml.namespace.QName("", "Charge");
    private static final javax.xml.namespace.QName COMMISSION$28 = 
        new javax.xml.namespace.QName("", "Commission");
    
    
    /**
     * Gets the "NumberOfInstalment" element
     */
    public java.math.BigInteger getNumberOfInstalment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMBEROFINSTALMENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    /**
     * Gets (as xml) the "NumberOfInstalment" element
     */
    public org.apache.xmlbeans.XmlInteger xgetNumberOfInstalment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInteger target = null;
            target = (org.apache.xmlbeans.XmlInteger)get_store().find_element_user(NUMBEROFINSTALMENT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "NumberOfInstalment" element
     */
    public boolean isSetNumberOfInstalment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NUMBEROFINSTALMENT$0) != 0;
        }
    }
    
    /**
     * Sets the "NumberOfInstalment" element
     */
    public void setNumberOfInstalment(java.math.BigInteger numberOfInstalment)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMBEROFINSTALMENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NUMBEROFINSTALMENT$0);
            }
            target.setBigIntegerValue(numberOfInstalment);
        }
    }
    
    /**
     * Sets (as xml) the "NumberOfInstalment" element
     */
    public void xsetNumberOfInstalment(org.apache.xmlbeans.XmlInteger numberOfInstalment)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInteger target = null;
            target = (org.apache.xmlbeans.XmlInteger)get_store().find_element_user(NUMBEROFINSTALMENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlInteger)get_store().add_element_user(NUMBEROFINSTALMENT$0);
            }
            target.set(numberOfInstalment);
        }
    }
    
    /**
     * Unsets the "NumberOfInstalment" element
     */
    public void unsetNumberOfInstalment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NUMBEROFINSTALMENT$0, 0);
        }
    }
    
    /**
     * Gets the "Freq" element
     */
    public java.lang.String getFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FREQ$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Freq" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.FreqOpenEnumType xgetFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.FreqOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.FreqOpenEnumType)get_store().find_element_user(FREQ$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Freq" element
     */
    public boolean isSetFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FREQ$2) != 0;
        }
    }
    
    /**
     * Sets the "Freq" element
     */
    public void setFreq(java.lang.String freq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FREQ$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FREQ$2);
            }
            target.setStringValue(freq);
        }
    }
    
    /**
     * Sets (as xml) the "Freq" element
     */
    public void xsetFreq(com.cibeg.www.esb.common.v7_0.enums.FreqOpenEnumType freq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.FreqOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.FreqOpenEnumType)get_store().find_element_user(FREQ$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.FreqOpenEnumType)get_store().add_element_user(FREQ$2);
            }
            target.set(freq);
        }
    }
    
    /**
     * Unsets the "Freq" element
     */
    public void unsetFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FREQ$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STARTDT$4, 0);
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetStartDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(STARTDT$4, 0);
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
            return get_store().count_elements(STARTDT$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STARTDT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STARTDT$4);
            }
            target.setCalendarValue(startDt);
        }
    }
    
    /**
     * Sets (as xml) the "StartDt" element
     */
    public void xsetStartDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType startDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(STARTDT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(STARTDT$4);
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
            get_store().remove_element(STARTDT$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENDDT$6, 0);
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetEndDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(ENDDT$6, 0);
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
            return get_store().count_elements(ENDDT$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENDDT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ENDDT$6);
            }
            target.setCalendarValue(endDt);
        }
    }
    
    /**
     * Sets (as xml) the "EndDt" element
     */
    public void xsetEndDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType endDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(ENDDT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(ENDDT$6);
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
            get_store().remove_element(ENDDT$6, 0);
        }
    }
    
    /**
     * Gets the "CalculateInstalmentInd" element
     */
    public boolean getCalculateInstalmentInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CALCULATEINSTALMENTIND$8, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "CalculateInstalmentInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetCalculateInstalmentInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CALCULATEINSTALMENTIND$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "CalculateInstalmentInd" element
     */
    public boolean isSetCalculateInstalmentInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CALCULATEINSTALMENTIND$8) != 0;
        }
    }
    
    /**
     * Sets the "CalculateInstalmentInd" element
     */
    public void setCalculateInstalmentInd(boolean calculateInstalmentInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CALCULATEINSTALMENTIND$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CALCULATEINSTALMENTIND$8);
            }
            target.setBooleanValue(calculateInstalmentInd);
        }
    }
    
    /**
     * Sets (as xml) the "CalculateInstalmentInd" element
     */
    public void xsetCalculateInstalmentInd(org.apache.xmlbeans.XmlBoolean calculateInstalmentInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CALCULATEINSTALMENTIND$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(CALCULATEINSTALMENTIND$8);
            }
            target.set(calculateInstalmentInd);
        }
    }
    
    /**
     * Unsets the "CalculateInstalmentInd" element
     */
    public void unsetCalculateInstalmentInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CALCULATEINSTALMENTIND$8, 0);
        }
    }
    
    /**
     * Gets the "DueDt" element
     */
    public java.util.Calendar getDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUEDT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "DueDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(DUEDT$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "DueDt" element
     */
    public boolean isSetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DUEDT$10) != 0;
        }
    }
    
    /**
     * Sets the "DueDt" element
     */
    public void setDueDt(java.util.Calendar dueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUEDT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DUEDT$10);
            }
            target.setCalendarValue(dueDt);
        }
    }
    
    /**
     * Sets (as xml) the "DueDt" element
     */
    public void xsetDueDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType dueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(DUEDT$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(DUEDT$10);
            }
            target.set(dueDt);
        }
    }
    
    /**
     * Unsets the "DueDt" element
     */
    public void unsetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DUEDT$10, 0);
        }
    }
    
    /**
     * Gets the "OverDueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getOverDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(OVERDUEAMT$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OverDueAmt" element
     */
    public boolean isSetOverDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVERDUEAMT$12) != 0;
        }
    }
    
    /**
     * Sets the "OverDueAmt" element
     */
    public void setOverDueAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType overDueAmt)
    {
        generatedSetterHelperImpl(overDueAmt, OVERDUEAMT$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "OverDueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewOverDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(OVERDUEAMT$12);
            return target;
        }
    }
    
    /**
     * Unsets the "OverDueAmt" element
     */
    public void unsetOverDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVERDUEAMT$12, 0);
        }
    }
    
    /**
     * Gets the "TotalPmtAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getTotalPmtAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(TOTALPMTAMT$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TotalPmtAmt" element
     */
    public boolean isSetTotalPmtAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOTALPMTAMT$14) != 0;
        }
    }
    
    /**
     * Sets the "TotalPmtAmt" element
     */
    public void setTotalPmtAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType totalPmtAmt)
    {
        generatedSetterHelperImpl(totalPmtAmt, TOTALPMTAMT$14, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TotalPmtAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewTotalPmtAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(TOTALPMTAMT$14);
            return target;
        }
    }
    
    /**
     * Unsets the "TotalPmtAmt" element
     */
    public void unsetTotalPmtAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOTALPMTAMT$14, 0);
        }
    }
    
    /**
     * Gets the "PrincipalAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getPrincipalAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(PRINCIPALAMT$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PrincipalAmt" element
     */
    public boolean isSetPrincipalAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRINCIPALAMT$16) != 0;
        }
    }
    
    /**
     * Sets the "PrincipalAmt" element
     */
    public void setPrincipalAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType principalAmt)
    {
        generatedSetterHelperImpl(principalAmt, PRINCIPALAMT$16, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PrincipalAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewPrincipalAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(PRINCIPALAMT$16);
            return target;
        }
    }
    
    /**
     * Unsets the "PrincipalAmt" element
     */
    public void unsetPrincipalAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRINCIPALAMT$16, 0);
        }
    }
    
    /**
     * Gets the "InterestAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getInterestAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(INTERESTAMT$18, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "InterestAmt" element
     */
    public boolean isSetInterestAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTERESTAMT$18) != 0;
        }
    }
    
    /**
     * Sets the "InterestAmt" element
     */
    public void setInterestAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType interestAmt)
    {
        generatedSetterHelperImpl(interestAmt, INTERESTAMT$18, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "InterestAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewInterestAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(INTERESTAMT$18);
            return target;
        }
    }
    
    /**
     * Unsets the "InterestAmt" element
     */
    public void unsetInterestAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTERESTAMT$18, 0);
        }
    }
    
    /**
     * Gets the "FeesAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getFeesAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(FEESAMT$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "FeesAmt" element
     */
    public boolean isSetFeesAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FEESAMT$20) != 0;
        }
    }
    
    /**
     * Sets the "FeesAmt" element
     */
    public void setFeesAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType feesAmt)
    {
        generatedSetterHelperImpl(feesAmt, FEESAMT$20, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "FeesAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewFeesAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(FEESAMT$20);
            return target;
        }
    }
    
    /**
     * Unsets the "FeesAmt" element
     */
    public void unsetFeesAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FEESAMT$20, 0);
        }
    }
    
    /**
     * Gets array of all "CreditProdBal" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CreditProdBalType[] getCreditProdBalArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CREDITPRODBAL$22, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CreditProdBalType[] result = new com.cibeg.www.esb.financial.objects.v7_0.commontypes.CreditProdBalType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CreditProdBal" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CreditProdBalType getCreditProdBalArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CreditProdBalType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CreditProdBalType)get_store().find_element_user(CREDITPRODBAL$22, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CreditProdBal" element
     */
    public int sizeOfCreditProdBalArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITPRODBAL$22);
        }
    }
    
    /**
     * Sets array of all "CreditProdBal" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setCreditProdBalArray(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CreditProdBalType[] creditProdBalArray)
    {
        check_orphaned();
        arraySetterHelper(creditProdBalArray, CREDITPRODBAL$22);
    }
    
    /**
     * Sets ith "CreditProdBal" element
     */
    public void setCreditProdBalArray(int i, com.cibeg.www.esb.financial.objects.v7_0.commontypes.CreditProdBalType creditProdBal)
    {
        generatedSetterHelperImpl(creditProdBal, CREDITPRODBAL$22, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CreditProdBal" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CreditProdBalType insertNewCreditProdBal(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CreditProdBalType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CreditProdBalType)get_store().insert_element_user(CREDITPRODBAL$22, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CreditProdBal" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CreditProdBalType addNewCreditProdBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CreditProdBalType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CreditProdBalType)get_store().add_element_user(CREDITPRODBAL$22);
            return target;
        }
    }
    
    /**
     * Removes the ith "CreditProdBal" element
     */
    public void removeCreditProdBal(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITPRODBAL$22, i);
        }
    }
    
    /**
     * Gets the "Interest" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType getInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType)get_store().find_element_user(INTEREST$24, 0);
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
            return get_store().count_elements(INTEREST$24) != 0;
        }
    }
    
    /**
     * Sets the "Interest" element
     */
    public void setInterest(com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType interest)
    {
        generatedSetterHelperImpl(interest, INTEREST$24, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Interest" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType addNewInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType)get_store().add_element_user(INTEREST$24);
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
            get_store().remove_element(INTEREST$24, 0);
        }
    }
    
    /**
     * Gets the "Charge" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType getCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType)get_store().find_element_user(CHARGE$26, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Charge" element
     */
    public boolean isSetCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGE$26) != 0;
        }
    }
    
    /**
     * Sets the "Charge" element
     */
    public void setCharge(com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType charge)
    {
        generatedSetterHelperImpl(charge, CHARGE$26, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Charge" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType addNewCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType)get_store().add_element_user(CHARGE$26);
            return target;
        }
    }
    
    /**
     * Unsets the "Charge" element
     */
    public void unsetCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGE$26, 0);
        }
    }
    
    /**
     * Gets the "Commission" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CommissionType getCommission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CommissionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CommissionType)get_store().find_element_user(COMMISSION$28, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Commission" element
     */
    public boolean isSetCommission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMISSION$28) != 0;
        }
    }
    
    /**
     * Sets the "Commission" element
     */
    public void setCommission(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CommissionType commission)
    {
        generatedSetterHelperImpl(commission, COMMISSION$28, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Commission" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CommissionType addNewCommission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CommissionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CommissionType)get_store().add_element_user(COMMISSION$28);
            return target;
        }
    }
    
    /**
     * Unsets the "Commission" element
     */
    public void unsetCommission()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMISSION$28, 0);
        }
    }
}
