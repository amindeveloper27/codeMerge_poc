/*
 * XML Type:  LoanProductPositionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/loans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.loans.LoanProductPositionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.loans.impl;
/**
 * An XML LoanProductPositionType(@http://www.cibeg.com/esb/financial/objects/v5.5/loans).
 *
 * This is a complex type.
 */
public class LoanProductPositionTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.loans.LoanProductPositionType
{
    private static final long serialVersionUID = 1L;
    
    public LoanProductPositionTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LOANPRODUCTTYPE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/loans", "LoanProductType");
    private static final javax.xml.namespace.QName PRODUCTIDENT$2 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/commontypes", "ProductIdent");
    private static final javax.xml.namespace.QName MATURITYDT$4 = 
        new javax.xml.namespace.QName("", "MaturityDt");
    private static final javax.xml.namespace.QName LOANAMT$6 = 
        new javax.xml.namespace.QName("", "LoanAmt");
    private static final javax.xml.namespace.QName NEXTPMT$8 = 
        new javax.xml.namespace.QName("", "NextPmt");
    private static final javax.xml.namespace.QName OUTSTANDINGAMT$10 = 
        new javax.xml.namespace.QName("", "OutstandingAmt");
    private static final javax.xml.namespace.QName OVERDUEAMT$12 = 
        new javax.xml.namespace.QName("", "OverDueAmt");
    private static final javax.xml.namespace.QName PASTDUEIDENT$14 = 
        new javax.xml.namespace.QName("", "PastDueIdent");
    
    
    /**
     * Gets the "LoanProductType" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes.Enum getLoanProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANPRODUCTTYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "LoanProductType" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes xgetLoanProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes)get_store().find_element_user(LOANPRODUCTTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "LoanProductType" element
     */
    public void setLoanProductType(com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes.Enum loanProductType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANPRODUCTTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANPRODUCTTYPE$0);
            }
            target.setEnumValue(loanProductType);
        }
    }
    
    /**
     * Sets (as xml) the "LoanProductType" element
     */
    public void xsetLoanProductType(com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes loanProductType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes)get_store().find_element_user(LOANPRODUCTTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes)get_store().add_element_user(LOANPRODUCTTYPE$0);
            }
            target.set(loanProductType);
        }
    }
    
    /**
     * Gets the "ProductIdent" element
     */
    public java.lang.String getProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTIDENT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProductIdent" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(PRODUCTIDENT$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ProductIdent" element
     */
    public void setProductIdent(java.lang.String productIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTIDENT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRODUCTIDENT$2);
            }
            target.setStringValue(productIdent);
        }
    }
    
    /**
     * Sets (as xml) the "ProductIdent" element
     */
    public void xsetProductIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type productIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(PRODUCTIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(PRODUCTIDENT$2);
            }
            target.set(productIdent);
        }
    }
    
    /**
     * Gets the "MaturityDt" element
     */
    public java.util.Calendar getMaturityDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATURITYDT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "MaturityDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetMaturityDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(MATURITYDT$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "MaturityDt" element
     */
    public void setMaturityDt(java.util.Calendar maturityDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MATURITYDT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MATURITYDT$4);
            }
            target.setCalendarValue(maturityDt);
        }
    }
    
    /**
     * Sets (as xml) the "MaturityDt" element
     */
    public void xsetMaturityDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType maturityDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(MATURITYDT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(MATURITYDT$4);
            }
            target.set(maturityDt);
        }
    }
    
    /**
     * Gets the "LoanAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getLoanAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(LOANAMT$6, 0);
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
            return get_store().count_elements(LOANAMT$6) != 0;
        }
    }
    
    /**
     * Sets the "LoanAmt" element
     */
    public void setLoanAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType loanAmt)
    {
        generatedSetterHelperImpl(loanAmt, LOANAMT$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(LOANAMT$6);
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
            get_store().remove_element(LOANAMT$6, 0);
        }
    }
    
    /**
     * Gets the "NextPmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getNextPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(NEXTPMT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "NextPmt" element
     */
    public boolean isSetNextPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NEXTPMT$8) != 0;
        }
    }
    
    /**
     * Sets the "NextPmt" element
     */
    public void setNextPmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType nextPmt)
    {
        generatedSetterHelperImpl(nextPmt, NEXTPMT$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "NextPmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewNextPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(NEXTPMT$8);
            return target;
        }
    }
    
    /**
     * Unsets the "NextPmt" element
     */
    public void unsetNextPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NEXTPMT$8, 0);
        }
    }
    
    /**
     * Gets the "OutstandingAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getOutstandingAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(OUTSTANDINGAMT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OutstandingAmt" element
     */
    public boolean isSetOutstandingAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OUTSTANDINGAMT$10) != 0;
        }
    }
    
    /**
     * Sets the "OutstandingAmt" element
     */
    public void setOutstandingAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType outstandingAmt)
    {
        generatedSetterHelperImpl(outstandingAmt, OUTSTANDINGAMT$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "OutstandingAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewOutstandingAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(OUTSTANDINGAMT$10);
            return target;
        }
    }
    
    /**
     * Unsets the "OutstandingAmt" element
     */
    public void unsetOutstandingAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OUTSTANDINGAMT$10, 0);
        }
    }
    
    /**
     * Gets the "OverDueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getOverDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(OVERDUEAMT$12, 0);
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
    public void setOverDueAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType overDueAmt)
    {
        generatedSetterHelperImpl(overDueAmt, OVERDUEAMT$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "OverDueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewOverDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(OVERDUEAMT$12);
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
     * Gets the "PastDueIdent" element
     */
    public java.lang.String getPastDueIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PASTDUEIDENT$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PastDueIdent" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetPastDueIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(PASTDUEIDENT$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "PastDueIdent" element
     */
    public boolean isSetPastDueIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PASTDUEIDENT$14) != 0;
        }
    }
    
    /**
     * Sets the "PastDueIdent" element
     */
    public void setPastDueIdent(java.lang.String pastDueIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PASTDUEIDENT$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PASTDUEIDENT$14);
            }
            target.setStringValue(pastDueIdent);
        }
    }
    
    /**
     * Sets (as xml) the "PastDueIdent" element
     */
    public void xsetPastDueIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type pastDueIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(PASTDUEIDENT$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(PASTDUEIDENT$14);
            }
            target.set(pastDueIdent);
        }
    }
    
    /**
     * Unsets the "PastDueIdent" element
     */
    public void unsetPastDueIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PASTDUEIDENT$14, 0);
        }
    }
}
