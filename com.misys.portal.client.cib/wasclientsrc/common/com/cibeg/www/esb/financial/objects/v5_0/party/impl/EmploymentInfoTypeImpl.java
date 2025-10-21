/*
 * XML Type:  EmploymentInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.party.impl;
/**
 * An XML EmploymentInfoType(@http://www.cibeg.com/esb/financial/objects/v5.0/party).
 *
 * This is a complex type.
 */
public class EmploymentInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.party.EmploymentInfoType
{
    private static final long serialVersionUID = 1L;
    
    public EmploymentInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EMPLOYERCODE$0 = 
        new javax.xml.namespace.QName("", "EmployerCode");
    private static final javax.xml.namespace.QName OCCUPATIONCODE$2 = 
        new javax.xml.namespace.QName("", "OccupationCode");
    private static final javax.xml.namespace.QName EMPLOYMENTTYPE$4 = 
        new javax.xml.namespace.QName("", "EmploymentType");
    private static final javax.xml.namespace.QName EMPLOYERNAME$6 = 
        new javax.xml.namespace.QName("", "EmployerName");
    private static final javax.xml.namespace.QName COMPANYTIER$8 = 
        new javax.xml.namespace.QName("", "CompanyTier");
    private static final javax.xml.namespace.QName BUSINESSNATURE$10 = 
        new javax.xml.namespace.QName("", "BusinessNature");
    private static final javax.xml.namespace.QName NETMONTHLYINCOME$12 = 
        new javax.xml.namespace.QName("", "NetMonthlyIncome");
    private static final javax.xml.namespace.QName INCOMESOURCE$14 = 
        new javax.xml.namespace.QName("", "IncomeSource");
    private static final javax.xml.namespace.QName ADDINCOME$16 = 
        new javax.xml.namespace.QName("", "AddIncome");
    private static final javax.xml.namespace.QName ADDINCOMESOURCE$18 = 
        new javax.xml.namespace.QName("", "AddIncomeSource");
    private static final javax.xml.namespace.QName BUSINESSDURATION$20 = 
        new javax.xml.namespace.QName("", "BusinessDuration");
    private static final javax.xml.namespace.QName TIMEFRAME$22 = 
        new javax.xml.namespace.QName("", "TimeFrame");
    
    
    /**
     * Gets the "EmployerCode" element
     */
    public java.lang.String getEmployerCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYERCODE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "EmployerCode" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC8Type xgetEmployerCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC8Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC8Type)get_store().find_element_user(EMPLOYERCODE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "EmployerCode" element
     */
    public boolean isSetEmployerCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMPLOYERCODE$0) != 0;
        }
    }
    
    /**
     * Sets the "EmployerCode" element
     */
    public void setEmployerCode(java.lang.String employerCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYERCODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMPLOYERCODE$0);
            }
            target.setStringValue(employerCode);
        }
    }
    
    /**
     * Sets (as xml) the "EmployerCode" element
     */
    public void xsetEmployerCode(com.cibeg.www.esb.common.v5_0.simpletypes.NC8Type employerCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC8Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC8Type)get_store().find_element_user(EMPLOYERCODE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC8Type)get_store().add_element_user(EMPLOYERCODE$0);
            }
            target.set(employerCode);
        }
    }
    
    /**
     * Unsets the "EmployerCode" element
     */
    public void unsetEmployerCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMPLOYERCODE$0, 0);
        }
    }
    
    /**
     * Gets the "OccupationCode" element
     */
    public java.lang.String getOccupationCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OCCUPATIONCODE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OccupationCode" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC4Type xgetOccupationCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC4Type)get_store().find_element_user(OCCUPATIONCODE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "OccupationCode" element
     */
    public boolean isSetOccupationCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OCCUPATIONCODE$2) != 0;
        }
    }
    
    /**
     * Sets the "OccupationCode" element
     */
    public void setOccupationCode(java.lang.String occupationCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OCCUPATIONCODE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OCCUPATIONCODE$2);
            }
            target.setStringValue(occupationCode);
        }
    }
    
    /**
     * Sets (as xml) the "OccupationCode" element
     */
    public void xsetOccupationCode(com.cibeg.www.esb.common.v5_0.simpletypes.NC4Type occupationCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC4Type)get_store().find_element_user(OCCUPATIONCODE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC4Type)get_store().add_element_user(OCCUPATIONCODE$2);
            }
            target.set(occupationCode);
        }
    }
    
    /**
     * Unsets the "OccupationCode" element
     */
    public void unsetOccupationCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OCCUPATIONCODE$2, 0);
        }
    }
    
    /**
     * Gets the "EmploymentType" element
     */
    public java.lang.String getEmploymentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYMENTTYPE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "EmploymentType" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.EmploymentEnumType xgetEmploymentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.EmploymentEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.EmploymentEnumType)get_store().find_element_user(EMPLOYMENTTYPE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "EmploymentType" element
     */
    public boolean isSetEmploymentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMPLOYMENTTYPE$4) != 0;
        }
    }
    
    /**
     * Sets the "EmploymentType" element
     */
    public void setEmploymentType(java.lang.String employmentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYMENTTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMPLOYMENTTYPE$4);
            }
            target.setStringValue(employmentType);
        }
    }
    
    /**
     * Sets (as xml) the "EmploymentType" element
     */
    public void xsetEmploymentType(com.cibeg.www.esb.common.v5_0.enums.EmploymentEnumType employmentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.EmploymentEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.EmploymentEnumType)get_store().find_element_user(EMPLOYMENTTYPE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.EmploymentEnumType)get_store().add_element_user(EMPLOYMENTTYPE$4);
            }
            target.set(employmentType);
        }
    }
    
    /**
     * Unsets the "EmploymentType" element
     */
    public void unsetEmploymentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMPLOYMENTTYPE$4, 0);
        }
    }
    
    /**
     * Gets the "EmployerName" element
     */
    public java.lang.String getEmployerName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYERNAME$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "EmployerName" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C70Type xgetEmployerName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C70Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C70Type)get_store().find_element_user(EMPLOYERNAME$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "EmployerName" element
     */
    public boolean isSetEmployerName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMPLOYERNAME$6) != 0;
        }
    }
    
    /**
     * Sets the "EmployerName" element
     */
    public void setEmployerName(java.lang.String employerName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYERNAME$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMPLOYERNAME$6);
            }
            target.setStringValue(employerName);
        }
    }
    
    /**
     * Sets (as xml) the "EmployerName" element
     */
    public void xsetEmployerName(com.cibeg.www.esb.common.v5_0.simpletypes.C70Type employerName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C70Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C70Type)get_store().find_element_user(EMPLOYERNAME$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C70Type)get_store().add_element_user(EMPLOYERNAME$6);
            }
            target.set(employerName);
        }
    }
    
    /**
     * Unsets the "EmployerName" element
     */
    public void unsetEmployerName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMPLOYERNAME$6, 0);
        }
    }
    
    /**
     * Gets the "CompanyTier" element
     */
    public java.lang.String getCompanyTier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPANYTIER$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CompanyTier" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.CompanyTierEnumType xgetCompanyTier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.CompanyTierEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.CompanyTierEnumType)get_store().find_element_user(COMPANYTIER$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "CompanyTier" element
     */
    public boolean isSetCompanyTier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMPANYTIER$8) != 0;
        }
    }
    
    /**
     * Sets the "CompanyTier" element
     */
    public void setCompanyTier(java.lang.String companyTier)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPANYTIER$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMPANYTIER$8);
            }
            target.setStringValue(companyTier);
        }
    }
    
    /**
     * Sets (as xml) the "CompanyTier" element
     */
    public void xsetCompanyTier(com.cibeg.www.esb.common.v5_0.enums.CompanyTierEnumType companyTier)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.CompanyTierEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.CompanyTierEnumType)get_store().find_element_user(COMPANYTIER$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.CompanyTierEnumType)get_store().add_element_user(COMPANYTIER$8);
            }
            target.set(companyTier);
        }
    }
    
    /**
     * Unsets the "CompanyTier" element
     */
    public void unsetCompanyTier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMPANYTIER$8, 0);
        }
    }
    
    /**
     * Gets the "BusinessNature" element
     */
    public java.lang.String getBusinessNature()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUSINESSNATURE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BusinessNature" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC4Type xgetBusinessNature()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC4Type)get_store().find_element_user(BUSINESSNATURE$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "BusinessNature" element
     */
    public boolean isSetBusinessNature()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BUSINESSNATURE$10) != 0;
        }
    }
    
    /**
     * Sets the "BusinessNature" element
     */
    public void setBusinessNature(java.lang.String businessNature)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUSINESSNATURE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BUSINESSNATURE$10);
            }
            target.setStringValue(businessNature);
        }
    }
    
    /**
     * Sets (as xml) the "BusinessNature" element
     */
    public void xsetBusinessNature(com.cibeg.www.esb.common.v5_0.simpletypes.NC4Type businessNature)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC4Type)get_store().find_element_user(BUSINESSNATURE$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC4Type)get_store().add_element_user(BUSINESSNATURE$10);
            }
            target.set(businessNature);
        }
    }
    
    /**
     * Unsets the "BusinessNature" element
     */
    public void unsetBusinessNature()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BUSINESSNATURE$10, 0);
        }
    }
    
    /**
     * Gets the "NetMonthlyIncome" element
     */
    public java.math.BigDecimal getNetMonthlyIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NETMONTHLYINCOME$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "NetMonthlyIncome" element
     */
    public org.apache.xmlbeans.XmlDecimal xgetNetMonthlyIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(NETMONTHLYINCOME$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "NetMonthlyIncome" element
     */
    public boolean isSetNetMonthlyIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NETMONTHLYINCOME$12) != 0;
        }
    }
    
    /**
     * Sets the "NetMonthlyIncome" element
     */
    public void setNetMonthlyIncome(java.math.BigDecimal netMonthlyIncome)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NETMONTHLYINCOME$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NETMONTHLYINCOME$12);
            }
            target.setBigDecimalValue(netMonthlyIncome);
        }
    }
    
    /**
     * Sets (as xml) the "NetMonthlyIncome" element
     */
    public void xsetNetMonthlyIncome(org.apache.xmlbeans.XmlDecimal netMonthlyIncome)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(NETMONTHLYINCOME$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(NETMONTHLYINCOME$12);
            }
            target.set(netMonthlyIncome);
        }
    }
    
    /**
     * Unsets the "NetMonthlyIncome" element
     */
    public void unsetNetMonthlyIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NETMONTHLYINCOME$12, 0);
        }
    }
    
    /**
     * Gets the "IncomeSource" element
     */
    public java.lang.String getIncomeSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INCOMESOURCE$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IncomeSource" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC25Type xgetIncomeSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC25Type)get_store().find_element_user(INCOMESOURCE$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "IncomeSource" element
     */
    public boolean isSetIncomeSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INCOMESOURCE$14) != 0;
        }
    }
    
    /**
     * Sets the "IncomeSource" element
     */
    public void setIncomeSource(java.lang.String incomeSource)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INCOMESOURCE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INCOMESOURCE$14);
            }
            target.setStringValue(incomeSource);
        }
    }
    
    /**
     * Sets (as xml) the "IncomeSource" element
     */
    public void xsetIncomeSource(com.cibeg.www.esb.common.v5_0.simpletypes.NC25Type incomeSource)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC25Type)get_store().find_element_user(INCOMESOURCE$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC25Type)get_store().add_element_user(INCOMESOURCE$14);
            }
            target.set(incomeSource);
        }
    }
    
    /**
     * Unsets the "IncomeSource" element
     */
    public void unsetIncomeSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INCOMESOURCE$14, 0);
        }
    }
    
    /**
     * Gets the "AddIncome" element
     */
    public java.math.BigDecimal getAddIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDINCOME$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "AddIncome" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.ND122Type xgetAddIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.ND122Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.ND122Type)get_store().find_element_user(ADDINCOME$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "AddIncome" element
     */
    public boolean isSetAddIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDINCOME$16) != 0;
        }
    }
    
    /**
     * Sets the "AddIncome" element
     */
    public void setAddIncome(java.math.BigDecimal addIncome)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDINCOME$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDINCOME$16);
            }
            target.setBigDecimalValue(addIncome);
        }
    }
    
    /**
     * Sets (as xml) the "AddIncome" element
     */
    public void xsetAddIncome(com.cibeg.www.esb.common.v5_0.simpletypes.ND122Type addIncome)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.ND122Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.ND122Type)get_store().find_element_user(ADDINCOME$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.ND122Type)get_store().add_element_user(ADDINCOME$16);
            }
            target.set(addIncome);
        }
    }
    
    /**
     * Unsets the "AddIncome" element
     */
    public void unsetAddIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDINCOME$16, 0);
        }
    }
    
    /**
     * Gets the "AddIncomeSource" element
     */
    public java.lang.String getAddIncomeSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDINCOMESOURCE$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AddIncomeSource" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.AddIncomeSourceType xgetAddIncomeSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AddIncomeSourceType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AddIncomeSourceType)get_store().find_element_user(ADDINCOMESOURCE$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "AddIncomeSource" element
     */
    public boolean isSetAddIncomeSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDINCOMESOURCE$18) != 0;
        }
    }
    
    /**
     * Sets the "AddIncomeSource" element
     */
    public void setAddIncomeSource(java.lang.String addIncomeSource)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDINCOMESOURCE$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDINCOMESOURCE$18);
            }
            target.setStringValue(addIncomeSource);
        }
    }
    
    /**
     * Sets (as xml) the "AddIncomeSource" element
     */
    public void xsetAddIncomeSource(com.cibeg.www.esb.common.v5_0.enums.AddIncomeSourceType addIncomeSource)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AddIncomeSourceType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AddIncomeSourceType)get_store().find_element_user(ADDINCOMESOURCE$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.AddIncomeSourceType)get_store().add_element_user(ADDINCOMESOURCE$18);
            }
            target.set(addIncomeSource);
        }
    }
    
    /**
     * Unsets the "AddIncomeSource" element
     */
    public void unsetAddIncomeSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDINCOMESOURCE$18, 0);
        }
    }
    
    /**
     * Gets the "BusinessDuration" element
     */
    public java.lang.String getBusinessDuration()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUSINESSDURATION$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BusinessDuration" element
     */
    public org.apache.xmlbeans.XmlString xgetBusinessDuration()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BUSINESSDURATION$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "BusinessDuration" element
     */
    public boolean isSetBusinessDuration()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BUSINESSDURATION$20) != 0;
        }
    }
    
    /**
     * Sets the "BusinessDuration" element
     */
    public void setBusinessDuration(java.lang.String businessDuration)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUSINESSDURATION$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BUSINESSDURATION$20);
            }
            target.setStringValue(businessDuration);
        }
    }
    
    /**
     * Sets (as xml) the "BusinessDuration" element
     */
    public void xsetBusinessDuration(org.apache.xmlbeans.XmlString businessDuration)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BUSINESSDURATION$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BUSINESSDURATION$20);
            }
            target.set(businessDuration);
        }
    }
    
    /**
     * Unsets the "BusinessDuration" element
     */
    public void unsetBusinessDuration()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BUSINESSDURATION$20, 0);
        }
    }
    
    /**
     * Gets the "TimeFrame" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.TimeFrameType getTimeFrame()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.TimeFrameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.TimeFrameType)get_store().find_element_user(TIMEFRAME$22, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TimeFrame" element
     */
    public boolean isSetTimeFrame()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TIMEFRAME$22) != 0;
        }
    }
    
    /**
     * Sets the "TimeFrame" element
     */
    public void setTimeFrame(com.cibeg.www.esb.financial.objects.v5_0.commontypes.TimeFrameType timeFrame)
    {
        generatedSetterHelperImpl(timeFrame, TIMEFRAME$22, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TimeFrame" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.TimeFrameType addNewTimeFrame()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.TimeFrameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.TimeFrameType)get_store().add_element_user(TIMEFRAME$22);
            return target;
        }
    }
    
    /**
     * Unsets the "TimeFrame" element
     */
    public void unsetTimeFrame()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TIMEFRAME$22, 0);
        }
    }
}
