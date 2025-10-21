/*
 * XML Type:  LoanProductPositionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/corprateloans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.corprateloans.LoanProductPositionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.corprateloans.impl;
/**
 * An XML LoanProductPositionType(@http://www.cibeg.com/esb/financial/objects/v6.0/corprateloans).
 *
 * This is a complex type.
 */
public class LoanProductPositionTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.corprateloans.LoanProductPositionType
{
    private static final long serialVersionUID = 1L;
    
    public LoanProductPositionTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LOANPRODUCTTYPE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/corprateloans", "LoanProductType");
    private static final javax.xml.namespace.QName PRODUCTIDENT$2 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/commontypes", "ProductIdent");
    private static final javax.xml.namespace.QName MATURITYDT$4 = 
        new javax.xml.namespace.QName("", "MaturityDt");
    private static final javax.xml.namespace.QName LOANAMT$6 = 
        new javax.xml.namespace.QName("", "LoanAmt");
    private static final javax.xml.namespace.QName NEXTPMT$8 = 
        new javax.xml.namespace.QName("", "NextPmt");
    
    
    /**
     * Gets the "LoanProductType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.LoanProductTypes.Enum getLoanProductType()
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
            return (com.cibeg.www.esb.common.v6_0.enums.LoanProductTypes.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "LoanProductType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.LoanProductTypes xgetLoanProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.LoanProductTypes target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.LoanProductTypes)get_store().find_element_user(LOANPRODUCTTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "LoanProductType" element
     */
    public void setLoanProductType(com.cibeg.www.esb.common.v6_0.enums.LoanProductTypes.Enum loanProductType)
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
    public void xsetLoanProductType(com.cibeg.www.esb.common.v6_0.enums.LoanProductTypes loanProductType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.LoanProductTypes target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.LoanProductTypes)get_store().find_element_user(LOANPRODUCTTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.LoanProductTypes)get_store().add_element_user(LOANPRODUCTTYPE$0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PRODUCTIDENT$2, 0);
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
    public void xsetProductIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type productIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PRODUCTIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(PRODUCTIDENT$2);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetMaturityDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(MATURITYDT$4, 0);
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
    public void xsetMaturityDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType maturityDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(MATURITYDT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(MATURITYDT$4);
            }
            target.set(maturityDt);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(LOANAMT$6, 0);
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
    public void setLoanAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType loanAmt)
    {
        generatedSetterHelperImpl(loanAmt, LOANAMT$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(LOANAMT$6);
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
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getNextPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(NEXTPMT$8, 0);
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
    public void setNextPmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType nextPmt)
    {
        generatedSetterHelperImpl(nextPmt, NEXTPMT$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "NextPmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewNextPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(NEXTPMT$8);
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
}
