/*
 * XML Type:  TranferInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.payments.impl;
/**
 * An XML TranferInfoType(@http://www.cibeg.com/esb/financial/objects/v2.0/payments).
 *
 * This is a complex type.
 */
public class TranferInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType
{
    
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
    private static final javax.xml.namespace.QName PMTDETAILS$14 = 
        new javax.xml.namespace.QName("", "PmtDetails");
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
    
    
    /**
     * Gets the "ToAcctRef" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.account.AccountRefType getToAcctRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.account.AccountRefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.account.AccountRefType)get_store().find_element_user(TOACCTREF$0, 0);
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
    public void setToAcctRef(com.cibeg.www.esb.financial.objects.v2_0.account.AccountRefType toAcctRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.account.AccountRefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.account.AccountRefType)get_store().find_element_user(TOACCTREF$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.account.AccountRefType)get_store().add_element_user(TOACCTREF$0);
            }
            target.set(toAcctRef);
        }
    }
    
    /**
     * Appends and returns a new empty "ToAcctRef" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.account.AccountRefType addNewToAcctRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.account.AccountRefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.account.AccountRefType)get_store().add_element_user(TOACCTREF$0);
            return target;
        }
    }
    
    /**
     * Gets the "FromAcctRef" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.account.AccountRefType getFromAcctRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.account.AccountRefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.account.AccountRefType)get_store().find_element_user(FROMACCTREF$2, 0);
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
    public void setFromAcctRef(com.cibeg.www.esb.financial.objects.v2_0.account.AccountRefType fromAcctRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.account.AccountRefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.account.AccountRefType)get_store().find_element_user(FROMACCTREF$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.account.AccountRefType)get_store().add_element_user(FROMACCTREF$2);
            }
            target.set(fromAcctRef);
        }
    }
    
    /**
     * Appends and returns a new empty "FromAcctRef" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.account.AccountRefType addNewFromAcctRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.account.AccountRefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.account.AccountRefType)get_store().add_element_user(FROMACCTREF$2);
            return target;
        }
    }
    
    /**
     * Gets the "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType getCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(CURAMT$4, 0);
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
    public void setCurAmt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType curAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(CURAMT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(CURAMT$4);
            }
            target.set(curAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType addNewCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(CURAMT$4);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetPostedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(POSTEDDT$8, 0);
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
    public void xsetPostedDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType postedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(POSTEDDT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(POSTEDDT$8);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(DUEDT$10, 0);
            return target;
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
    public void xsetDueDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType dueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(DUEDT$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(DUEDT$10);
            }
            target.set(dueDt);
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
    public org.apache.xmlbeans.XmlString xgetBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCH$12, 0);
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
    public void xsetBranch(org.apache.xmlbeans.XmlString branch)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCH$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BRANCH$12);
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
     * Gets the "PmtDetails" element
     */
    public java.lang.String getPmtDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMTDETAILS$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PmtDetails" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C255Type xgetPmtDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C255Type)get_store().find_element_user(PMTDETAILS$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "PmtDetails" element
     */
    public boolean isSetPmtDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PMTDETAILS$14) != 0;
        }
    }
    
    /**
     * Sets the "PmtDetails" element
     */
    public void setPmtDetails(java.lang.String pmtDetails)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMTDETAILS$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PMTDETAILS$14);
            }
            target.setStringValue(pmtDetails);
        }
    }
    
    /**
     * Sets (as xml) the "PmtDetails" element
     */
    public void xsetPmtDetails(com.cibeg.www.esb.common.v2_0.simpletypes.C255Type pmtDetails)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C255Type)get_store().find_element_user(PMTDETAILS$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C255Type)get_store().add_element_user(PMTDETAILS$14);
            }
            target.set(pmtDetails);
        }
    }
    
    /**
     * Unsets the "PmtDetails" element
     */
    public void unsetPmtDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PMTDETAILS$14, 0);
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
    public org.apache.xmlbeans.XmlString xgetProfitCenter()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROFITCENTER$16, 0);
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
    public void xsetProfitCenter(org.apache.xmlbeans.XmlString profitCenter)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROFITCENTER$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PROFITCENTER$16);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.C40Type xgetCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C40Type)get_store().find_element_user(CATEGORY$18, 0);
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
    public void xsetCategory(com.cibeg.www.esb.common.v2_0.simpletypes.C40Type category)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C40Type)get_store().find_element_user(CATEGORY$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C40Type)get_store().add_element_user(CATEGORY$18);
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
    public com.cibeg.www.esb.financial.objects.v2_0.payments.UTILType getUTIL()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.UTILType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.UTILType)get_store().find_element_user(UTIL$20, 0);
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
    public void setUTIL(com.cibeg.www.esb.financial.objects.v2_0.payments.UTILType util)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.UTILType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.UTILType)get_store().find_element_user(UTIL$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.payments.UTILType)get_store().add_element_user(UTIL$20);
            }
            target.set(util);
        }
    }
    
    /**
     * Appends and returns a new empty "UTIL" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.UTILType addNewUTIL()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.UTILType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.UTILType)get_store().add_element_user(UTIL$20);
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
    public com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType getCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType)get_store().find_element_user(CHARGE$24, 0);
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
    public void setCharge(com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType charge)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType)get_store().find_element_user(CHARGE$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType)get_store().add_element_user(CHARGE$24);
            }
            target.set(charge);
        }
    }
    
    /**
     * Appends and returns a new empty "Charge" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType addNewCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType)get_store().add_element_user(CHARGE$24);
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
    public com.cibeg.www.esb.financial.objects.v2_0.payments.ControlsType getControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.ControlsType)get_store().find_element_user(CONTROLS$26, 0);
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
    public void setControls(com.cibeg.www.esb.financial.objects.v2_0.payments.ControlsType controls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.ControlsType)get_store().find_element_user(CONTROLS$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.payments.ControlsType)get_store().add_element_user(CONTROLS$26);
            }
            target.set(controls);
        }
    }
    
    /**
     * Appends and returns a new empty "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.ControlsType addNewControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.ControlsType)get_store().add_element_user(CONTROLS$26);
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
}
