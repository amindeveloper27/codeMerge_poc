/*
 * XML Type:  CreditProdSelKeysType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/corprateloans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdSelKeysType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.corprateloans.impl;
/**
 * An XML CreditProdSelKeysType(@http://www.cibeg.com/esb/financial/objects/v5.5/corprateloans).
 *
 * This is a complex type.
 */
public class CreditProdSelKeysTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdSelKeysType
{
    private static final long serialVersionUID = 1L;
    
    public CreditProdSelKeysTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYIDENT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/commontypes", "PartyIdent");
    private static final javax.xml.namespace.QName PRODUCTIDENT$2 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/commontypes", "ProductIdent");
    private static final javax.xml.namespace.QName LOANPRODUCTTYPE$4 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/corprateloans", "LoanProductType");
    private static final javax.xml.namespace.QName REPORTTYPE$6 = 
        new javax.xml.namespace.QName("", "ReportType");
    
    
    /**
     * Gets the "PartyIdent" element
     */
    public java.lang.String getPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyIdent" element
     */
    public boolean isSetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYIDENT$0) != 0;
        }
    }
    
    /**
     * Sets the "PartyIdent" element
     */
    public void setPartyIdent(java.lang.String partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYIDENT$0);
            }
            target.setStringValue(partyIdent);
        }
    }
    
    /**
     * Sets (as xml) the "PartyIdent" element
     */
    public void xsetPartyIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(PARTYIDENT$0);
            }
            target.set(partyIdent);
        }
    }
    
    /**
     * Unsets the "PartyIdent" element
     */
    public void unsetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYIDENT$0, 0);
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
     * Gets the "LoanProductType" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes.Enum getLoanProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANPRODUCTTYPE$4, 0);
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
            target = (com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes)get_store().find_element_user(LOANPRODUCTTYPE$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANPRODUCTTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANPRODUCTTYPE$4);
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
            target = (com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes)get_store().find_element_user(LOANPRODUCTTYPE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes)get_store().add_element_user(LOANPRODUCTTYPE$4);
            }
            target.set(loanProductType);
        }
    }
    
    /**
     * Gets the "ReportType" element
     */
    public java.lang.String getReportType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPORTTYPE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReportType" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.ReportTypeOpenEnumType xgetReportType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.ReportTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.ReportTypeOpenEnumType)get_store().find_element_user(REPORTTYPE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ReportType" element
     */
    public boolean isSetReportType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REPORTTYPE$6) != 0;
        }
    }
    
    /**
     * Sets the "ReportType" element
     */
    public void setReportType(java.lang.String reportType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPORTTYPE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REPORTTYPE$6);
            }
            target.setStringValue(reportType);
        }
    }
    
    /**
     * Sets (as xml) the "ReportType" element
     */
    public void xsetReportType(com.cibeg.www.esb.common.v5_5.enums.ReportTypeOpenEnumType reportType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.ReportTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.ReportTypeOpenEnumType)get_store().find_element_user(REPORTTYPE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.ReportTypeOpenEnumType)get_store().add_element_user(REPORTTYPE$6);
            }
            target.set(reportType);
        }
    }
    
    /**
     * Unsets the "ReportType" element
     */
    public void unsetReportType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REPORTTYPE$6, 0);
        }
    }
}
