/*
 * XML Type:  MutualFundTransactionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/transactions
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.transactions.impl;
/**
 * An XML MutualFundTransactionType(@http://www.cibeg.com/esb/financial/objects/v2.0/transactions).
 *
 * This is a complex type.
 */
public class MutualFundTransactionTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType
{
    
    public MutualFundTransactionTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName STLMTACCT$0 = 
        new javax.xml.namespace.QName("", "StlmtAcct");
    private static final javax.xml.namespace.QName TRNREF$2 = 
        new javax.xml.namespace.QName("", "TrnRef");
    private static final javax.xml.namespace.QName TRNDT$4 = 
        new javax.xml.namespace.QName("", "TrnDt");
    private static final javax.xml.namespace.QName TRNTM$6 = 
        new javax.xml.namespace.QName("", "TrnTm");
    private static final javax.xml.namespace.QName TRNTYPE$8 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v2.0/commontypes", "TrnType");
    private static final javax.xml.namespace.QName TRNBAL$10 = 
        new javax.xml.namespace.QName("", "TrnBal");
    private static final javax.xml.namespace.QName BRANCHID$12 = 
        new javax.xml.namespace.QName("", "BranchId");
    private static final javax.xml.namespace.QName FUNDUNITS$14 = 
        new javax.xml.namespace.QName("", "FundUnits");
    private static final javax.xml.namespace.QName NAV$16 = 
        new javax.xml.namespace.QName("", "Nav");
    private static final javax.xml.namespace.QName HOLDIDENT$18 = 
        new javax.xml.namespace.QName("", "HoldIdent");
    private static final javax.xml.namespace.QName TRANSFERID$20 = 
        new javax.xml.namespace.QName("", "TransferId");
    
    
    /**
     * Gets the "StlmtAcct" element
     */
    public java.lang.String getStlmtAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STLMTACCT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StlmtAcct" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C12Type xgetStlmtAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C12Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C12Type)get_store().find_element_user(STLMTACCT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "StlmtAcct" element
     */
    public void setStlmtAcct(java.lang.String stlmtAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STLMTACCT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STLMTACCT$0);
            }
            target.setStringValue(stlmtAcct);
        }
    }
    
    /**
     * Sets (as xml) the "StlmtAcct" element
     */
    public void xsetStlmtAcct(com.cibeg.www.esb.common.v2_0.simpletypes.C12Type stlmtAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C12Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C12Type)get_store().find_element_user(STLMTACCT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C12Type)get_store().add_element_user(STLMTACCT$0);
            }
            target.set(stlmtAcct);
        }
    }
    
    /**
     * Gets the "TrnRef" element
     */
    public java.lang.String getTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNREF$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnRef" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C25Type xgetTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C25Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C25Type)get_store().find_element_user(TRNREF$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrnRef" element
     */
    public boolean isSetTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNREF$2) != 0;
        }
    }
    
    /**
     * Sets the "TrnRef" element
     */
    public void setTrnRef(java.lang.String trnRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNREF$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNREF$2);
            }
            target.setStringValue(trnRef);
        }
    }
    
    /**
     * Sets (as xml) the "TrnRef" element
     */
    public void xsetTrnRef(com.cibeg.www.esb.common.v2_0.simpletypes.C25Type trnRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C25Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C25Type)get_store().find_element_user(TRNREF$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C25Type)get_store().add_element_user(TRNREF$2);
            }
            target.set(trnRef);
        }
    }
    
    /**
     * Unsets the "TrnRef" element
     */
    public void unsetTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNREF$2, 0);
        }
    }
    
    /**
     * Gets the "TrnDt" element
     */
    public java.util.Calendar getTrnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNDT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnDt" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetTrnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(TRNDT$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "TrnDt" element
     */
    public void setTrnDt(java.util.Calendar trnDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNDT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNDT$4);
            }
            target.setCalendarValue(trnDt);
        }
    }
    
    /**
     * Sets (as xml) the "TrnDt" element
     */
    public void xsetTrnDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType trnDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(TRNDT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(TRNDT$4);
            }
            target.set(trnDt);
        }
    }
    
    /**
     * Gets the "TrnTm" element
     */
    public java.util.Calendar getTrnTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTM$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnTm" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.TimeType xgetTrnTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.TimeType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.TimeType)get_store().find_element_user(TRNTM$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrnTm" element
     */
    public boolean isSetTrnTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNTM$6) != 0;
        }
    }
    
    /**
     * Sets the "TrnTm" element
     */
    public void setTrnTm(java.util.Calendar trnTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTM$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNTM$6);
            }
            target.setCalendarValue(trnTm);
        }
    }
    
    /**
     * Sets (as xml) the "TrnTm" element
     */
    public void xsetTrnTm(com.cibeg.www.esb.common.v2_0.simpletypes.TimeType trnTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.TimeType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.TimeType)get_store().find_element_user(TRNTM$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.TimeType)get_store().add_element_user(TRNTM$6);
            }
            target.set(trnTm);
        }
    }
    
    /**
     * Unsets the "TrnTm" element
     */
    public void unsetTrnTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNTM$6, 0);
        }
    }
    
    /**
     * Gets the "TrnType" element
     */
    public java.lang.String getTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTYPE$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnType" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType xgetTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrnType" element
     */
    public boolean isSetTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNTYPE$8) != 0;
        }
    }
    
    /**
     * Sets the "TrnType" element
     */
    public void setTrnType(java.lang.String trnType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTYPE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNTYPE$8);
            }
            target.setStringValue(trnType);
        }
    }
    
    /**
     * Sets (as xml) the "TrnType" element
     */
    public void xsetTrnType(com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType trnType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType)get_store().add_element_user(TRNTYPE$8);
            }
            target.set(trnType);
        }
    }
    
    /**
     * Unsets the "TrnType" element
     */
    public void unsetTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNTYPE$8, 0);
        }
    }
    
    /**
     * Gets the "TrnBal" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType getTrnBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType)get_store().find_element_user(TRNBAL$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TrnBal" element
     */
    public boolean isSetTrnBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNBAL$10) != 0;
        }
    }
    
    /**
     * Sets the "TrnBal" element
     */
    public void setTrnBal(com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType trnBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType)get_store().find_element_user(TRNBAL$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType)get_store().add_element_user(TRNBAL$10);
            }
            target.set(trnBal);
        }
    }
    
    /**
     * Appends and returns a new empty "TrnBal" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType addNewTrnBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType)get_store().add_element_user(TRNBAL$10);
            return target;
        }
    }
    
    /**
     * Unsets the "TrnBal" element
     */
    public void unsetTrnBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNBAL$10, 0);
        }
    }
    
    /**
     * Gets the "BranchId" element
     */
    public java.lang.String getBranchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHID$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BranchId" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.BranchIdType xgetBranchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.BranchIdType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.BranchIdType)get_store().find_element_user(BRANCHID$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "BranchId" element
     */
    public boolean isSetBranchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRANCHID$12) != 0;
        }
    }
    
    /**
     * Sets the "BranchId" element
     */
    public void setBranchId(java.lang.String branchId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHID$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHID$12);
            }
            target.setStringValue(branchId);
        }
    }
    
    /**
     * Sets (as xml) the "BranchId" element
     */
    public void xsetBranchId(com.cibeg.www.esb.financial.objects.v2_0.commontypes.BranchIdType branchId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.BranchIdType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.BranchIdType)get_store().find_element_user(BRANCHID$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.BranchIdType)get_store().add_element_user(BRANCHID$12);
            }
            target.set(branchId);
        }
    }
    
    /**
     * Unsets the "BranchId" element
     */
    public void unsetBranchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRANCHID$12, 0);
        }
    }
    
    /**
     * Gets the "FundUnits" element
     */
    public java.lang.String getFundUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNDUNITS$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FundUnits" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.N9Type xgetFundUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.N9Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.N9Type)get_store().find_element_user(FUNDUNITS$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "FundUnits" element
     */
    public boolean isSetFundUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FUNDUNITS$14) != 0;
        }
    }
    
    /**
     * Sets the "FundUnits" element
     */
    public void setFundUnits(java.lang.String fundUnits)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNDUNITS$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FUNDUNITS$14);
            }
            target.setStringValue(fundUnits);
        }
    }
    
    /**
     * Sets (as xml) the "FundUnits" element
     */
    public void xsetFundUnits(com.cibeg.www.esb.common.v2_0.simpletypes.N9Type fundUnits)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.N9Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.N9Type)get_store().find_element_user(FUNDUNITS$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.N9Type)get_store().add_element_user(FUNDUNITS$14);
            }
            target.set(fundUnits);
        }
    }
    
    /**
     * Unsets the "FundUnits" element
     */
    public void unsetFundUnits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FUNDUNITS$14, 0);
        }
    }
    
    /**
     * Gets the "Nav" element
     */
    public java.math.BigDecimal getNav()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAV$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "Nav" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type xgetNav()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type)get_store().find_element_user(NAV$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "Nav" element
     */
    public boolean isSetNav()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NAV$16) != 0;
        }
    }
    
    /**
     * Sets the "Nav" element
     */
    public void setNav(java.math.BigDecimal nav)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAV$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAV$16);
            }
            target.setBigDecimalValue(nav);
        }
    }
    
    /**
     * Sets (as xml) the "Nav" element
     */
    public void xsetNav(com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type nav)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type)get_store().find_element_user(NAV$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type)get_store().add_element_user(NAV$16);
            }
            target.set(nav);
        }
    }
    
    /**
     * Unsets the "Nav" element
     */
    public void unsetNav()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NAV$16, 0);
        }
    }
    
    /**
     * Gets the "HoldIdent" element
     */
    public java.lang.String getHoldIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOLDIDENT$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "HoldIdent" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetHoldIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(HOLDIDENT$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "HoldIdent" element
     */
    public boolean isSetHoldIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HOLDIDENT$18) != 0;
        }
    }
    
    /**
     * Sets the "HoldIdent" element
     */
    public void setHoldIdent(java.lang.String holdIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOLDIDENT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HOLDIDENT$18);
            }
            target.setStringValue(holdIdent);
        }
    }
    
    /**
     * Sets (as xml) the "HoldIdent" element
     */
    public void xsetHoldIdent(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type holdIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(HOLDIDENT$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().add_element_user(HOLDIDENT$18);
            }
            target.set(holdIdent);
        }
    }
    
    /**
     * Unsets the "HoldIdent" element
     */
    public void unsetHoldIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HOLDIDENT$18, 0);
        }
    }
    
    /**
     * Gets the "TransferId" element
     */
    public java.lang.String getTransferId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERID$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TransferId" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetTransferId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(TRANSFERID$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "TransferId" element
     */
    public boolean isSetTransferId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRANSFERID$20) != 0;
        }
    }
    
    /**
     * Sets the "TransferId" element
     */
    public void setTransferId(java.lang.String transferId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERID$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRANSFERID$20);
            }
            target.setStringValue(transferId);
        }
    }
    
    /**
     * Sets (as xml) the "TransferId" element
     */
    public void xsetTransferId(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type transferId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(TRANSFERID$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().add_element_user(TRANSFERID$20);
            }
            target.set(transferId);
        }
    }
    
    /**
     * Unsets the "TransferId" element
     */
    public void unsetTransferId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRANSFERID$20, 0);
        }
    }
}
