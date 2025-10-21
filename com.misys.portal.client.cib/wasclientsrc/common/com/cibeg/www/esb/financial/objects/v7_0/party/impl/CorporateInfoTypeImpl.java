/*
 * XML Type:  CorporateInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.CorporateInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party.impl;
/**
 * An XML CorporateInfoType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public class CorporateInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.CorporateInfoType
{
    private static final long serialVersionUID = 1L;
    
    public CorporateInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NUMBEROFEMPLOYEES$0 = 
        new javax.xml.namespace.QName("", "NumberOfEmployees");
    private static final javax.xml.namespace.QName ACTIVITYSTARTDATE$2 = 
        new javax.xml.namespace.QName("", "ActivityStartDate");
    private static final javax.xml.namespace.QName ACTIVITYCODE$4 = 
        new javax.xml.namespace.QName("", "ActivityCode");
    private static final javax.xml.namespace.QName INDUSTRIAL$6 = 
        new javax.xml.namespace.QName("", "Industrial");
    private static final javax.xml.namespace.QName WOMENCOUNT$8 = 
        new javax.xml.namespace.QName("", "WomenCount");
    private static final javax.xml.namespace.QName WOMENCODE$10 = 
        new javax.xml.namespace.QName("", "WomenCode");
    private static final javax.xml.namespace.QName SMECOMPANYCODE$12 = 
        new javax.xml.namespace.QName("", "SMECompanyCode");
    private static final javax.xml.namespace.QName WEBSITE$14 = 
        new javax.xml.namespace.QName("", "Website");
    
    
    /**
     * Gets the "NumberOfEmployees" element
     */
    public java.lang.String getNumberOfEmployees()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMBEROFEMPLOYEES$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "NumberOfEmployees" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetNumberOfEmployees()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(NUMBEROFEMPLOYEES$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "NumberOfEmployees" element
     */
    public boolean isSetNumberOfEmployees()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NUMBEROFEMPLOYEES$0) != 0;
        }
    }
    
    /**
     * Sets the "NumberOfEmployees" element
     */
    public void setNumberOfEmployees(java.lang.String numberOfEmployees)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMBEROFEMPLOYEES$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NUMBEROFEMPLOYEES$0);
            }
            target.setStringValue(numberOfEmployees);
        }
    }
    
    /**
     * Sets (as xml) the "NumberOfEmployees" element
     */
    public void xsetNumberOfEmployees(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type numberOfEmployees)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(NUMBEROFEMPLOYEES$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().add_element_user(NUMBEROFEMPLOYEES$0);
            }
            target.set(numberOfEmployees);
        }
    }
    
    /**
     * Unsets the "NumberOfEmployees" element
     */
    public void unsetNumberOfEmployees()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NUMBEROFEMPLOYEES$0, 0);
        }
    }
    
    /**
     * Gets the "ActivityStartDate" element
     */
    public java.util.Calendar getActivityStartDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVITYSTARTDATE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActivityStartDate" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetActivityStartDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(ACTIVITYSTARTDATE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "ActivityStartDate" element
     */
    public boolean isSetActivityStartDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTIVITYSTARTDATE$2) != 0;
        }
    }
    
    /**
     * Sets the "ActivityStartDate" element
     */
    public void setActivityStartDate(java.util.Calendar activityStartDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVITYSTARTDATE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVITYSTARTDATE$2);
            }
            target.setCalendarValue(activityStartDate);
        }
    }
    
    /**
     * Sets (as xml) the "ActivityStartDate" element
     */
    public void xsetActivityStartDate(com.cibeg.www.esb.common.v7_0.simpletypes.DateType activityStartDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(ACTIVITYSTARTDATE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(ACTIVITYSTARTDATE$2);
            }
            target.set(activityStartDate);
        }
    }
    
    /**
     * Unsets the "ActivityStartDate" element
     */
    public void unsetActivityStartDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTIVITYSTARTDATE$2, 0);
        }
    }
    
    /**
     * Gets the "ActivityCode" element
     */
    public java.lang.String getActivityCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVITYCODE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActivityCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetActivityCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(ACTIVITYCODE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "ActivityCode" element
     */
    public boolean isSetActivityCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTIVITYCODE$4) != 0;
        }
    }
    
    /**
     * Sets the "ActivityCode" element
     */
    public void setActivityCode(java.lang.String activityCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVITYCODE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVITYCODE$4);
            }
            target.setStringValue(activityCode);
        }
    }
    
    /**
     * Sets (as xml) the "ActivityCode" element
     */
    public void xsetActivityCode(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type activityCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(ACTIVITYCODE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().add_element_user(ACTIVITYCODE$4);
            }
            target.set(activityCode);
        }
    }
    
    /**
     * Unsets the "ActivityCode" element
     */
    public void unsetActivityCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTIVITYCODE$4, 0);
        }
    }
    
    /**
     * Gets the "Industrial" element
     */
    public java.lang.String getIndustrial()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INDUSTRIAL$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Industrial" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetIndustrial()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(INDUSTRIAL$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "Industrial" element
     */
    public boolean isSetIndustrial()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INDUSTRIAL$6) != 0;
        }
    }
    
    /**
     * Sets the "Industrial" element
     */
    public void setIndustrial(java.lang.String industrial)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INDUSTRIAL$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INDUSTRIAL$6);
            }
            target.setStringValue(industrial);
        }
    }
    
    /**
     * Sets (as xml) the "Industrial" element
     */
    public void xsetIndustrial(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type industrial)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(INDUSTRIAL$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().add_element_user(INDUSTRIAL$6);
            }
            target.set(industrial);
        }
    }
    
    /**
     * Unsets the "Industrial" element
     */
    public void unsetIndustrial()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INDUSTRIAL$6, 0);
        }
    }
    
    /**
     * Gets the "WomenCount" element
     */
    public java.lang.String getWomenCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WOMENCOUNT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "WomenCount" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetWomenCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(WOMENCOUNT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "WomenCount" element
     */
    public boolean isSetWomenCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(WOMENCOUNT$8) != 0;
        }
    }
    
    /**
     * Sets the "WomenCount" element
     */
    public void setWomenCount(java.lang.String womenCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WOMENCOUNT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(WOMENCOUNT$8);
            }
            target.setStringValue(womenCount);
        }
    }
    
    /**
     * Sets (as xml) the "WomenCount" element
     */
    public void xsetWomenCount(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type womenCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(WOMENCOUNT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().add_element_user(WOMENCOUNT$8);
            }
            target.set(womenCount);
        }
    }
    
    /**
     * Unsets the "WomenCount" element
     */
    public void unsetWomenCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(WOMENCOUNT$8, 0);
        }
    }
    
    /**
     * Gets the "WomenCode" element
     */
    public java.lang.String getWomenCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WOMENCODE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "WomenCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetWomenCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(WOMENCODE$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "WomenCode" element
     */
    public boolean isSetWomenCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(WOMENCODE$10) != 0;
        }
    }
    
    /**
     * Sets the "WomenCode" element
     */
    public void setWomenCode(java.lang.String womenCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WOMENCODE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(WOMENCODE$10);
            }
            target.setStringValue(womenCode);
        }
    }
    
    /**
     * Sets (as xml) the "WomenCode" element
     */
    public void xsetWomenCode(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type womenCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(WOMENCODE$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().add_element_user(WOMENCODE$10);
            }
            target.set(womenCode);
        }
    }
    
    /**
     * Unsets the "WomenCode" element
     */
    public void unsetWomenCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(WOMENCODE$10, 0);
        }
    }
    
    /**
     * Gets the "SMECompanyCode" element
     */
    public java.lang.String getSMECompanyCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SMECOMPANYCODE$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SMECompanyCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetSMECompanyCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(SMECOMPANYCODE$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "SMECompanyCode" element
     */
    public boolean isSetSMECompanyCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SMECOMPANYCODE$12) != 0;
        }
    }
    
    /**
     * Sets the "SMECompanyCode" element
     */
    public void setSMECompanyCode(java.lang.String smeCompanyCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SMECOMPANYCODE$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SMECOMPANYCODE$12);
            }
            target.setStringValue(smeCompanyCode);
        }
    }
    
    /**
     * Sets (as xml) the "SMECompanyCode" element
     */
    public void xsetSMECompanyCode(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type smeCompanyCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(SMECOMPANYCODE$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(SMECOMPANYCODE$12);
            }
            target.set(smeCompanyCode);
        }
    }
    
    /**
     * Unsets the "SMECompanyCode" element
     */
    public void unsetSMECompanyCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SMECOMPANYCODE$12, 0);
        }
    }
    
    /**
     * Gets the "Website" element
     */
    public java.lang.String getWebsite()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WEBSITE$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Website" element
     */
    public org.apache.xmlbeans.XmlString xgetWebsite()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(WEBSITE$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "Website" element
     */
    public boolean isSetWebsite()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(WEBSITE$14) != 0;
        }
    }
    
    /**
     * Sets the "Website" element
     */
    public void setWebsite(java.lang.String website)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WEBSITE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(WEBSITE$14);
            }
            target.setStringValue(website);
        }
    }
    
    /**
     * Sets (as xml) the "Website" element
     */
    public void xsetWebsite(org.apache.xmlbeans.XmlString website)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(WEBSITE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(WEBSITE$14);
            }
            target.set(website);
        }
    }
    
    /**
     * Unsets the "Website" element
     */
    public void unsetWebsite()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(WEBSITE$14, 0);
        }
    }
}
