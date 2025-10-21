/*
 * XML Type:  TranferInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.payments.impl;
/**
 * An XML TranferInfoType(@http://www.cibeg.com/esb/financial/objects/v7.0/payments).
 *
 * This is a complex type.
 */
public class TranferInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType
{
    private static final long serialVersionUID = 1L;
    
    public TranferInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TOACCTREF$0 = 
        new javax.xml.namespace.QName("", "ToAcctRef");
    private static final javax.xml.namespace.QName FROMACCTREF$2 = 
        new javax.xml.namespace.QName("", "FromAcctRef");
    private static final javax.xml.namespace.QName CURAMT$4 = 
        new javax.xml.namespace.QName("", "CurAmt");
    private static final javax.xml.namespace.QName AMTTYPE$6 = 
        new javax.xml.namespace.QName("", "AmtType");
    private static final javax.xml.namespace.QName POSTEDDT$8 = 
        new javax.xml.namespace.QName("", "PostedDt");
    private static final javax.xml.namespace.QName DUEDT$10 = 
        new javax.xml.namespace.QName("", "DueDt");
    private static final javax.xml.namespace.QName BRANCH$12 = 
        new javax.xml.namespace.QName("", "Branch");
    private static final javax.xml.namespace.QName PMTINSTRUCTION$14 = 
        new javax.xml.namespace.QName("", "PmtInstruction");
    private static final javax.xml.namespace.QName PROFITCENTER$16 = 
        new javax.xml.namespace.QName("", "ProfitCenter");
    private static final javax.xml.namespace.QName CATEGORY$18 = 
        new javax.xml.namespace.QName("", "Category");
    private static final javax.xml.namespace.QName UTIL$20 = 
        new javax.xml.namespace.QName("", "UTIL");
    private static final javax.xml.namespace.QName BILLREF$22 = 
        new javax.xml.namespace.QName("", "BillRef");
    private static final javax.xml.namespace.QName CHARGE$24 = 
        new javax.xml.namespace.QName("", "Charge");
    private static final javax.xml.namespace.QName CONTROLS$26 = 
        new javax.xml.namespace.QName("", "Controls");
    private static final javax.xml.namespace.QName CUSTOMERRATE$28 = 
        new javax.xml.namespace.QName("", "CustomerRate");
    private static final javax.xml.namespace.QName CBEDETAILS$30 = 
        new javax.xml.namespace.QName("", "CBEDetails");
    
    
    /**
     * Gets the "ToAcctRef" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType getToAcctRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType)get_store().find_element_user(TOACCTREF$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ToAcctRef" element
     */
    public void setToAcctRef(com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType toAcctRef)
    {
        generatedSetterHelperImpl(toAcctRef, TOACCTREF$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ToAcctRef" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType addNewToAcctRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType)get_store().add_element_user(TOACCTREF$0);
            return target;
        }
    }
    
    /**
     * Gets the "FromAcctRef" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType getFromAcctRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType)get_store().find_element_user(FROMACCTREF$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "FromAcctRef" element
     */
    public void setFromAcctRef(com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType fromAcctRef)
    {
        generatedSetterHelperImpl(fromAcctRef, FROMACCTREF$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "FromAcctRef" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType addNewFromAcctRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType)get_store().add_element_user(FROMACCTREF$2);
            return target;
        }
    }
    
    /**
     * Gets the "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(CURAMT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CurAmt" element
     */
    public void setCurAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType curAmt)
    {
        generatedSetterHelperImpl(curAmt, CURAMT$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(CURAMT$4);
            return target;
        }
    }
    
    /**
     * Gets the "AmtType" element
     */
    public java.lang.String getAmtType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMTTYPE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AmtType" element
     */
    public org.apache.xmlbeans.XmlString xgetAmtType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AMTTYPE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "AmtType" element
     */
    public boolean isSetAmtType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AMTTYPE$6) != 0;
        }
    }
    
    /**
     * Sets the "AmtType" element
     */
    public void setAmtType(java.lang.String amtType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMTTYPE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMTTYPE$6);
            }
            target.setStringValue(amtType);
        }
    }
    
    /**
     * Sets (as xml) the "AmtType" element
     */
    public void xsetAmtType(org.apache.xmlbeans.XmlString amtType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AMTTYPE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(AMTTYPE$6);
            }
            target.set(amtType);
        }
    }
    
    /**
     * Unsets the "AmtType" element
     */
    public void unsetAmtType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AMTTYPE$6, 0);
        }
    }
    
    /**
     * Gets the "PostedDt" element
     */
    public java.util.Calendar getPostedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTEDDT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "PostedDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetPostedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(POSTEDDT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "PostedDt" element
     */
    public boolean isSetPostedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POSTEDDT$8) != 0;
        }
    }
    
    /**
     * Sets the "PostedDt" element
     */
    public void setPostedDt(java.util.Calendar postedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTEDDT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POSTEDDT$8);
            }
            target.setCalendarValue(postedDt);
        }
    }
    
    /**
     * Sets (as xml) the "PostedDt" element
     */
    public void xsetPostedDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType postedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(POSTEDDT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(POSTEDDT$8);
            }
            target.set(postedDt);
        }
    }
    
    /**
     * Unsets the "PostedDt" element
     */
    public void unsetPostedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POSTEDDT$8, 0);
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
     * Gets the "Branch" element
     */
    public java.lang.String getBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCH$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Branch" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type xgetBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type)get_store().find_element_user(BRANCH$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "Branch" element
     */
    public boolean isSetBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRANCH$12) != 0;
        }
    }
    
    /**
     * Sets the "Branch" element
     */
    public void setBranch(java.lang.String branch)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCH$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCH$12);
            }
            target.setStringValue(branch);
        }
    }
    
    /**
     * Sets (as xml) the "Branch" element
     */
    public void xsetBranch(com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type branch)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type)get_store().find_element_user(BRANCH$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type)get_store().add_element_user(BRANCH$12);
            }
            target.set(branch);
        }
    }
    
    /**
     * Unsets the "Branch" element
     */
    public void unsetBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRANCH$12, 0);
        }
    }
    
    /**
     * Gets the "PmtInstruction" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.PmtInstructionType getPmtInstruction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.PmtInstructionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.PmtInstructionType)get_store().find_element_user(PMTINSTRUCTION$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PmtInstruction" element
     */
    public boolean isSetPmtInstruction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PMTINSTRUCTION$14) != 0;
        }
    }
    
    /**
     * Sets the "PmtInstruction" element
     */
    public void setPmtInstruction(com.cibeg.www.esb.financial.objects.v7_0.payments.PmtInstructionType pmtInstruction)
    {
        generatedSetterHelperImpl(pmtInstruction, PMTINSTRUCTION$14, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PmtInstruction" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.PmtInstructionType addNewPmtInstruction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.PmtInstructionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.PmtInstructionType)get_store().add_element_user(PMTINSTRUCTION$14);
            return target;
        }
    }
    
    /**
     * Unsets the "PmtInstruction" element
     */
    public void unsetPmtInstruction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PMTINSTRUCTION$14, 0);
        }
    }
    
    /**
     * Gets the "ProfitCenter" element
     */
    public java.lang.String getProfitCenter()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROFITCENTER$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProfitCenter" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type xgetProfitCenter()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type)get_store().find_element_user(PROFITCENTER$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "ProfitCenter" element
     */
    public boolean isSetProfitCenter()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PROFITCENTER$16) != 0;
        }
    }
    
    /**
     * Sets the "ProfitCenter" element
     */
    public void setProfitCenter(java.lang.String profitCenter)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROFITCENTER$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROFITCENTER$16);
            }
            target.setStringValue(profitCenter);
        }
    }
    
    /**
     * Sets (as xml) the "ProfitCenter" element
     */
    public void xsetProfitCenter(com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type profitCenter)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type)get_store().find_element_user(PROFITCENTER$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type)get_store().add_element_user(PROFITCENTER$16);
            }
            target.set(profitCenter);
        }
    }
    
    /**
     * Unsets the "ProfitCenter" element
     */
    public void unsetProfitCenter()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PROFITCENTER$16, 0);
        }
    }
    
    /**
     * Gets the "Category" element
     */
    public java.lang.String getCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CATEGORY$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Category" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.C40Type xgetCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C40Type)get_store().find_element_user(CATEGORY$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "Category" element
     */
    public boolean isSetCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CATEGORY$18) != 0;
        }
    }
    
    /**
     * Sets the "Category" element
     */
    public void setCategory(java.lang.String category)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CATEGORY$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CATEGORY$18);
            }
            target.setStringValue(category);
        }
    }
    
    /**
     * Sets (as xml) the "Category" element
     */
    public void xsetCategory(com.cibeg.www.esb.common.v7_0.simpletypes.C40Type category)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C40Type)get_store().find_element_user(CATEGORY$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.C40Type)get_store().add_element_user(CATEGORY$18);
            }
            target.set(category);
        }
    }
    
    /**
     * Unsets the "Category" element
     */
    public void unsetCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CATEGORY$18, 0);
        }
    }
    
    /**
     * Gets the "UTIL" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.UTILType getUTIL()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.UTILType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.UTILType)get_store().find_element_user(UTIL$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "UTIL" element
     */
    public boolean isSetUTIL()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(UTIL$20) != 0;
        }
    }
    
    /**
     * Sets the "UTIL" element
     */
    public void setUTIL(com.cibeg.www.esb.financial.objects.v7_0.payments.UTILType util)
    {
        generatedSetterHelperImpl(util, UTIL$20, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "UTIL" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.UTILType addNewUTIL()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.UTILType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.UTILType)get_store().add_element_user(UTIL$20);
            return target;
        }
    }
    
    /**
     * Unsets the "UTIL" element
     */
    public void unsetUTIL()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(UTIL$20, 0);
        }
    }
    
    /**
     * Gets the "BillRef" element
     */
    public java.lang.String getBillRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BILLREF$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BillRef" element
     */
    public org.apache.xmlbeans.XmlString xgetBillRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BILLREF$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "BillRef" element
     */
    public boolean isSetBillRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BILLREF$22) != 0;
        }
    }
    
    /**
     * Sets the "BillRef" element
     */
    public void setBillRef(java.lang.String billRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BILLREF$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BILLREF$22);
            }
            target.setStringValue(billRef);
        }
    }
    
    /**
     * Sets (as xml) the "BillRef" element
     */
    public void xsetBillRef(org.apache.xmlbeans.XmlString billRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BILLREF$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BILLREF$22);
            }
            target.set(billRef);
        }
    }
    
    /**
     * Unsets the "BillRef" element
     */
    public void unsetBillRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BILLREF$22, 0);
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
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType)get_store().find_element_user(CHARGE$24, 0);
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
            return get_store().count_elements(CHARGE$24) != 0;
        }
    }
    
    /**
     * Sets the "Charge" element
     */
    public void setCharge(com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType charge)
    {
        generatedSetterHelperImpl(charge, CHARGE$24, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType)get_store().add_element_user(CHARGE$24);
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
            get_store().remove_element(CHARGE$24, 0);
        }
    }
    
    /**
     * Gets the "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType getControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType)get_store().find_element_user(CONTROLS$26, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Controls" element
     */
    public boolean isSetControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONTROLS$26) != 0;
        }
    }
    
    /**
     * Sets the "Controls" element
     */
    public void setControls(com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType controls)
    {
        generatedSetterHelperImpl(controls, CONTROLS$26, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType addNewControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType)get_store().add_element_user(CONTROLS$26);
            return target;
        }
    }
    
    /**
     * Unsets the "Controls" element
     */
    public void unsetControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONTROLS$26, 0);
        }
    }
    
    /**
     * Gets the "CustomerRate" element
     */
    public java.lang.String getCustomerRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CUSTOMERRATE$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CustomerRate" element
     */
    public org.apache.xmlbeans.XmlString xgetCustomerRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CUSTOMERRATE$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "CustomerRate" element
     */
    public boolean isSetCustomerRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CUSTOMERRATE$28) != 0;
        }
    }
    
    /**
     * Sets the "CustomerRate" element
     */
    public void setCustomerRate(java.lang.String customerRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CUSTOMERRATE$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CUSTOMERRATE$28);
            }
            target.setStringValue(customerRate);
        }
    }
    
    /**
     * Sets (as xml) the "CustomerRate" element
     */
    public void xsetCustomerRate(org.apache.xmlbeans.XmlString customerRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CUSTOMERRATE$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CUSTOMERRATE$28);
            }
            target.set(customerRate);
        }
    }
    
    /**
     * Unsets the "CustomerRate" element
     */
    public void unsetCustomerRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CUSTOMERRATE$28, 0);
        }
    }
    
    /**
     * Gets the "CBEDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType.CBEDetails getCBEDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType.CBEDetails target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType.CBEDetails)get_store().find_element_user(CBEDETAILS$30, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CBEDetails" element
     */
    public boolean isSetCBEDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CBEDETAILS$30) != 0;
        }
    }
    
    /**
     * Sets the "CBEDetails" element
     */
    public void setCBEDetails(com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType.CBEDetails cbeDetails)
    {
        generatedSetterHelperImpl(cbeDetails, CBEDETAILS$30, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CBEDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType.CBEDetails addNewCBEDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType.CBEDetails target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType.CBEDetails)get_store().add_element_user(CBEDETAILS$30);
            return target;
        }
    }
    
    /**
     * Unsets the "CBEDetails" element
     */
    public void unsetCBEDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CBEDETAILS$30, 0);
        }
    }
    /**
     * An XML CBEDetails(@).
     *
     * This is a complex type.
     */
    public static class CBEDetailsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType.CBEDetails
    {
        private static final long serialVersionUID = 1L;
        
        public CBEDetailsImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName OLDCODE$0 = 
            new javax.xml.namespace.QName("", "OldCode");
        private static final javax.xml.namespace.QName NEWCODE$2 = 
            new javax.xml.namespace.QName("", "NewCode");
        private static final javax.xml.namespace.QName SELLCODE$4 = 
            new javax.xml.namespace.QName("", "SellCode");
        private static final javax.xml.namespace.QName DESCRIPTION$6 = 
            new javax.xml.namespace.QName("", "Description");
        
        
        /**
         * Gets the "OldCode" element
         */
        public java.lang.String getOldCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OLDCODE$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "OldCode" element
         */
        public org.apache.xmlbeans.XmlString xgetOldCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OLDCODE$0, 0);
                return target;
            }
        }
        
        /**
         * True if has "OldCode" element
         */
        public boolean isSetOldCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(OLDCODE$0) != 0;
            }
        }
        
        /**
         * Sets the "OldCode" element
         */
        public void setOldCode(java.lang.String oldCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OLDCODE$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OLDCODE$0);
                }
                target.setStringValue(oldCode);
            }
        }
        
        /**
         * Sets (as xml) the "OldCode" element
         */
        public void xsetOldCode(org.apache.xmlbeans.XmlString oldCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OLDCODE$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OLDCODE$0);
                }
                target.set(oldCode);
            }
        }
        
        /**
         * Unsets the "OldCode" element
         */
        public void unsetOldCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(OLDCODE$0, 0);
            }
        }
        
        /**
         * Gets the "NewCode" element
         */
        public java.lang.String getNewCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWCODE$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "NewCode" element
         */
        public org.apache.xmlbeans.XmlString xgetNewCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NEWCODE$2, 0);
                return target;
            }
        }
        
        /**
         * True if has "NewCode" element
         */
        public boolean isSetNewCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(NEWCODE$2) != 0;
            }
        }
        
        /**
         * Sets the "NewCode" element
         */
        public void setNewCode(java.lang.String newCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWCODE$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEWCODE$2);
                }
                target.setStringValue(newCode);
            }
        }
        
        /**
         * Sets (as xml) the "NewCode" element
         */
        public void xsetNewCode(org.apache.xmlbeans.XmlString newCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NEWCODE$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(NEWCODE$2);
                }
                target.set(newCode);
            }
        }
        
        /**
         * Unsets the "NewCode" element
         */
        public void unsetNewCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(NEWCODE$2, 0);
            }
        }
        
        /**
         * Gets the "SellCode" element
         */
        public java.lang.String getSellCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SELLCODE$4, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "SellCode" element
         */
        public org.apache.xmlbeans.XmlString xgetSellCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SELLCODE$4, 0);
                return target;
            }
        }
        
        /**
         * True if has "SellCode" element
         */
        public boolean isSetSellCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SELLCODE$4) != 0;
            }
        }
        
        /**
         * Sets the "SellCode" element
         */
        public void setSellCode(java.lang.String sellCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SELLCODE$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SELLCODE$4);
                }
                target.setStringValue(sellCode);
            }
        }
        
        /**
         * Sets (as xml) the "SellCode" element
         */
        public void xsetSellCode(org.apache.xmlbeans.XmlString sellCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SELLCODE$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SELLCODE$4);
                }
                target.set(sellCode);
            }
        }
        
        /**
         * Unsets the "SellCode" element
         */
        public void unsetSellCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SELLCODE$4, 0);
            }
        }
        
        /**
         * Gets the "Description" element
         */
        public java.lang.String getDescription()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESCRIPTION$6, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "Description" element
         */
        public org.apache.xmlbeans.XmlString xgetDescription()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DESCRIPTION$6, 0);
                return target;
            }
        }
        
        /**
         * True if has "Description" element
         */
        public boolean isSetDescription()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(DESCRIPTION$6) != 0;
            }
        }
        
        /**
         * Sets the "Description" element
         */
        public void setDescription(java.lang.String description)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESCRIPTION$6, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DESCRIPTION$6);
                }
                target.setStringValue(description);
            }
        }
        
        /**
         * Sets (as xml) the "Description" element
         */
        public void xsetDescription(org.apache.xmlbeans.XmlString description)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DESCRIPTION$6, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DESCRIPTION$6);
                }
                target.set(description);
            }
        }
        
        /**
         * Unsets the "Description" element
         */
        public void unsetDescription()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(DESCRIPTION$6, 0);
            }
        }
    }
}
