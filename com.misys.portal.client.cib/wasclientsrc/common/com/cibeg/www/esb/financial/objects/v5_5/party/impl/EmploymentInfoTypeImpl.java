/*
 * XML Type:  EmploymentInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.party.impl;
/**
 * An XML EmploymentInfoType(@http://www.cibeg.com/esb/financial/objects/v5.5/party).
 *
 * This is a complex type.
 */
public class EmploymentInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.party.EmploymentInfoType
{
    private static final long serialVersionUID = 1L;
    
    public EmploymentInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName OCCUPATIONCODE$0 = 
        new javax.xml.namespace.QName("", "OccupationCode");
    private static final javax.xml.namespace.QName EMPLOYMENTTYPE$2 = 
        new javax.xml.namespace.QName("", "EmploymentType");
    private static final javax.xml.namespace.QName EMPLOYERINFO$4 = 
        new javax.xml.namespace.QName("", "EmployerInfo");
    private static final javax.xml.namespace.QName EMPLOYNAME$6 = 
        new javax.xml.namespace.QName("", "EmployName");
    private static final javax.xml.namespace.QName DBANAME$8 = 
        new javax.xml.namespace.QName("", "DBAName");
    private static final javax.xml.namespace.QName COMPANYTIER$10 = 
        new javax.xml.namespace.QName("", "CompanyTier");
    private static final javax.xml.namespace.QName BUSINESSNATURE$12 = 
        new javax.xml.namespace.QName("", "BusinessNature");
    private static final javax.xml.namespace.QName NETMONTHLYINCOME$14 = 
        new javax.xml.namespace.QName("", "NetMonthlyIncome");
    private static final javax.xml.namespace.QName NETMONTHLYOUTCOME$16 = 
        new javax.xml.namespace.QName("", "NetMonthlyOutcome");
    private static final javax.xml.namespace.QName FOREIGNNETMONTHLYINCOME$18 = 
        new javax.xml.namespace.QName("", "ForeignNetMonthlyIncome");
    private static final javax.xml.namespace.QName INCOMECURRENCY$20 = 
        new javax.xml.namespace.QName("", "IncomeCurrency");
    private static final javax.xml.namespace.QName INCOMESOURCE$22 = 
        new javax.xml.namespace.QName("", "IncomeSource");
    private static final javax.xml.namespace.QName INCOMERANGE$24 = 
        new javax.xml.namespace.QName("", "IncomeRange");
    private static final javax.xml.namespace.QName ADDINCOME$26 = 
        new javax.xml.namespace.QName("", "AddIncome");
    private static final javax.xml.namespace.QName ADDINCOMESOURCE$28 = 
        new javax.xml.namespace.QName("", "AddIncomeSource");
    private static final javax.xml.namespace.QName BUSINESSDURATION$30 = 
        new javax.xml.namespace.QName("", "BusinessDuration");
    private static final javax.xml.namespace.QName BUSINESSSECTOR$32 = 
        new javax.xml.namespace.QName("", "BusinessSector");
    private static final javax.xml.namespace.QName PROFFESSION$34 = 
        new javax.xml.namespace.QName("", "Proffession");
    private static final javax.xml.namespace.QName WORKEXPERIENCE$36 = 
        new javax.xml.namespace.QName("", "WorkExperience");
    private static final javax.xml.namespace.QName ADDRESSAR$38 = 
        new javax.xml.namespace.QName("", "AddressAr");
    private static final javax.xml.namespace.QName PROFESSIONINDUSTRY$40 = 
        new javax.xml.namespace.QName("", "ProfessionIndustry");
    
    
    /**
     * Gets the "OccupationCode" element
     */
    public java.lang.String getOccupationCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OCCUPATIONCODE$0, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type xgetOccupationCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type)get_store().find_element_user(OCCUPATIONCODE$0, 0);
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
            return get_store().count_elements(OCCUPATIONCODE$0) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OCCUPATIONCODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OCCUPATIONCODE$0);
            }
            target.setStringValue(occupationCode);
        }
    }
    
    /**
     * Sets (as xml) the "OccupationCode" element
     */
    public void xsetOccupationCode(com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type occupationCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type)get_store().find_element_user(OCCUPATIONCODE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type)get_store().add_element_user(OCCUPATIONCODE$0);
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
            get_store().remove_element(OCCUPATIONCODE$0, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYMENTTYPE$2, 0);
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
    public com.cibeg.www.esb.common.v5_5.enums.EmploymentEnumType xgetEmploymentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.EmploymentEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.EmploymentEnumType)get_store().find_element_user(EMPLOYMENTTYPE$2, 0);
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
            return get_store().count_elements(EMPLOYMENTTYPE$2) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYMENTTYPE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMPLOYMENTTYPE$2);
            }
            target.setStringValue(employmentType);
        }
    }
    
    /**
     * Sets (as xml) the "EmploymentType" element
     */
    public void xsetEmploymentType(com.cibeg.www.esb.common.v5_5.enums.EmploymentEnumType employmentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.EmploymentEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.EmploymentEnumType)get_store().find_element_user(EMPLOYMENTTYPE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.EmploymentEnumType)get_store().add_element_user(EMPLOYMENTTYPE$2);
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
            get_store().remove_element(EMPLOYMENTTYPE$2, 0);
        }
    }
    
    /**
     * Gets array of all "EmployerInfo" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.EmployerInfoType[] getEmployerInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(EMPLOYERINFO$4, targetList);
            com.cibeg.www.esb.financial.objects.v5_5.party.EmployerInfoType[] result = new com.cibeg.www.esb.financial.objects.v5_5.party.EmployerInfoType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "EmployerInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.EmployerInfoType getEmployerInfoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.EmployerInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.EmployerInfoType)get_store().find_element_user(EMPLOYERINFO$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "EmployerInfo" element
     */
    public int sizeOfEmployerInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMPLOYERINFO$4);
        }
    }
    
    /**
     * Sets array of all "EmployerInfo" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setEmployerInfoArray(com.cibeg.www.esb.financial.objects.v5_5.party.EmployerInfoType[] employerInfoArray)
    {
        check_orphaned();
        arraySetterHelper(employerInfoArray, EMPLOYERINFO$4);
    }
    
    /**
     * Sets ith "EmployerInfo" element
     */
    public void setEmployerInfoArray(int i, com.cibeg.www.esb.financial.objects.v5_5.party.EmployerInfoType employerInfo)
    {
        generatedSetterHelperImpl(employerInfo, EMPLOYERINFO$4, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "EmployerInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.EmployerInfoType insertNewEmployerInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.EmployerInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.EmployerInfoType)get_store().insert_element_user(EMPLOYERINFO$4, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "EmployerInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.EmployerInfoType addNewEmployerInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.EmployerInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.EmployerInfoType)get_store().add_element_user(EMPLOYERINFO$4);
            return target;
        }
    }
    
    /**
     * Removes the ith "EmployerInfo" element
     */
    public void removeEmployerInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMPLOYERINFO$4, i);
        }
    }
    
    /**
     * Gets array of all "EmployName" elements
     */
    public java.lang.String[] getEmployNameArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(EMPLOYNAME$6, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "EmployName" element
     */
    public java.lang.String getEmployNameArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYNAME$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "EmployName" elements
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type[] xgetEmployNameArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(EMPLOYNAME$6, targetList);
            com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type[] result = new com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "EmployName" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type xgetEmployNameArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type)get_store().find_element_user(EMPLOYNAME$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "EmployName" element
     */
    public int sizeOfEmployNameArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMPLOYNAME$6);
        }
    }
    
    /**
     * Sets array of all "EmployName" element
     */
    public void setEmployNameArray(java.lang.String[] employNameArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(employNameArray, EMPLOYNAME$6);
        }
    }
    
    /**
     * Sets ith "EmployName" element
     */
    public void setEmployNameArray(int i, java.lang.String employName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYNAME$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(employName);
        }
    }
    
    /**
     * Sets (as xml) array of all "EmployName" element
     */
    public void xsetEmployNameArray(com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type[]employNameArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(employNameArray, EMPLOYNAME$6);
        }
    }
    
    /**
     * Sets (as xml) ith "EmployName" element
     */
    public void xsetEmployNameArray(int i, com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type employName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type)get_store().find_element_user(EMPLOYNAME$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(employName);
        }
    }
    
    /**
     * Inserts the value as the ith "EmployName" element
     */
    public void insertEmployName(int i, java.lang.String employName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(EMPLOYNAME$6, i);
            target.setStringValue(employName);
        }
    }
    
    /**
     * Appends the value as the last "EmployName" element
     */
    public void addEmployName(java.lang.String employName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMPLOYNAME$6);
            target.setStringValue(employName);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "EmployName" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type insertNewEmployName(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type)get_store().insert_element_user(EMPLOYNAME$6, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "EmployName" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type addNewEmployName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type)get_store().add_element_user(EMPLOYNAME$6);
            return target;
        }
    }
    
    /**
     * Removes the ith "EmployName" element
     */
    public void removeEmployName(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMPLOYNAME$6, i);
        }
    }
    
    /**
     * Gets the "DBAName" element
     */
    public java.lang.String getDBAName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DBANAME$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DBAName" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetDBAName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(DBANAME$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "DBAName" element
     */
    public boolean isSetDBAName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DBANAME$8) != 0;
        }
    }
    
    /**
     * Sets the "DBAName" element
     */
    public void setDBAName(java.lang.String dbaName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DBANAME$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DBANAME$8);
            }
            target.setStringValue(dbaName);
        }
    }
    
    /**
     * Sets (as xml) the "DBAName" element
     */
    public void xsetDBAName(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type dbaName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(DBANAME$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(DBANAME$8);
            }
            target.set(dbaName);
        }
    }
    
    /**
     * Unsets the "DBAName" element
     */
    public void unsetDBAName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DBANAME$8, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPANYTIER$10, 0);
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
    public com.cibeg.www.esb.common.v5_5.enums.CompanyTierEnumType xgetCompanyTier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.CompanyTierEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.CompanyTierEnumType)get_store().find_element_user(COMPANYTIER$10, 0);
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
            return get_store().count_elements(COMPANYTIER$10) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPANYTIER$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMPANYTIER$10);
            }
            target.setStringValue(companyTier);
        }
    }
    
    /**
     * Sets (as xml) the "CompanyTier" element
     */
    public void xsetCompanyTier(com.cibeg.www.esb.common.v5_5.enums.CompanyTierEnumType companyTier)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.CompanyTierEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.CompanyTierEnumType)get_store().find_element_user(COMPANYTIER$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.CompanyTierEnumType)get_store().add_element_user(COMPANYTIER$10);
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
            get_store().remove_element(COMPANYTIER$10, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUSINESSNATURE$12, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type xgetBusinessNature()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type)get_store().find_element_user(BUSINESSNATURE$12, 0);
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
            return get_store().count_elements(BUSINESSNATURE$12) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUSINESSNATURE$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BUSINESSNATURE$12);
            }
            target.setStringValue(businessNature);
        }
    }
    
    /**
     * Sets (as xml) the "BusinessNature" element
     */
    public void xsetBusinessNature(com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type businessNature)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type)get_store().find_element_user(BUSINESSNATURE$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type)get_store().add_element_user(BUSINESSNATURE$12);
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
            get_store().remove_element(BUSINESSNATURE$12, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NETMONTHLYINCOME$14, 0);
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
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(NETMONTHLYINCOME$14, 0);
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
            return get_store().count_elements(NETMONTHLYINCOME$14) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NETMONTHLYINCOME$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NETMONTHLYINCOME$14);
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
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(NETMONTHLYINCOME$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(NETMONTHLYINCOME$14);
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
            get_store().remove_element(NETMONTHLYINCOME$14, 0);
        }
    }
    
    /**
     * Gets the "NetMonthlyOutcome" element
     */
    public java.math.BigDecimal getNetMonthlyOutcome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NETMONTHLYOUTCOME$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "NetMonthlyOutcome" element
     */
    public org.apache.xmlbeans.XmlDecimal xgetNetMonthlyOutcome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(NETMONTHLYOUTCOME$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "NetMonthlyOutcome" element
     */
    public boolean isSetNetMonthlyOutcome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NETMONTHLYOUTCOME$16) != 0;
        }
    }
    
    /**
     * Sets the "NetMonthlyOutcome" element
     */
    public void setNetMonthlyOutcome(java.math.BigDecimal netMonthlyOutcome)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NETMONTHLYOUTCOME$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NETMONTHLYOUTCOME$16);
            }
            target.setBigDecimalValue(netMonthlyOutcome);
        }
    }
    
    /**
     * Sets (as xml) the "NetMonthlyOutcome" element
     */
    public void xsetNetMonthlyOutcome(org.apache.xmlbeans.XmlDecimal netMonthlyOutcome)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(NETMONTHLYOUTCOME$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(NETMONTHLYOUTCOME$16);
            }
            target.set(netMonthlyOutcome);
        }
    }
    
    /**
     * Unsets the "NetMonthlyOutcome" element
     */
    public void unsetNetMonthlyOutcome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NETMONTHLYOUTCOME$16, 0);
        }
    }
    
    /**
     * Gets the "ForeignNetMonthlyIncome" element
     */
    public java.math.BigDecimal getForeignNetMonthlyIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FOREIGNNETMONTHLYINCOME$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "ForeignNetMonthlyIncome" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.ND122Type xgetForeignNetMonthlyIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND122Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND122Type)get_store().find_element_user(FOREIGNNETMONTHLYINCOME$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "ForeignNetMonthlyIncome" element
     */
    public boolean isSetForeignNetMonthlyIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FOREIGNNETMONTHLYINCOME$18) != 0;
        }
    }
    
    /**
     * Sets the "ForeignNetMonthlyIncome" element
     */
    public void setForeignNetMonthlyIncome(java.math.BigDecimal foreignNetMonthlyIncome)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FOREIGNNETMONTHLYINCOME$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FOREIGNNETMONTHLYINCOME$18);
            }
            target.setBigDecimalValue(foreignNetMonthlyIncome);
        }
    }
    
    /**
     * Sets (as xml) the "ForeignNetMonthlyIncome" element
     */
    public void xsetForeignNetMonthlyIncome(com.cibeg.www.esb.common.v5_5.simpletypes.ND122Type foreignNetMonthlyIncome)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND122Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND122Type)get_store().find_element_user(FOREIGNNETMONTHLYINCOME$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND122Type)get_store().add_element_user(FOREIGNNETMONTHLYINCOME$18);
            }
            target.set(foreignNetMonthlyIncome);
        }
    }
    
    /**
     * Unsets the "ForeignNetMonthlyIncome" element
     */
    public void unsetForeignNetMonthlyIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FOREIGNNETMONTHLYINCOME$18, 0);
        }
    }
    
    /**
     * Gets the "IncomeCurrency" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType getIncomeCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType)get_store().find_element_user(INCOMECURRENCY$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "IncomeCurrency" element
     */
    public boolean isSetIncomeCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INCOMECURRENCY$20) != 0;
        }
    }
    
    /**
     * Sets the "IncomeCurrency" element
     */
    public void setIncomeCurrency(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType incomeCurrency)
    {
        generatedSetterHelperImpl(incomeCurrency, INCOMECURRENCY$20, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "IncomeCurrency" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType addNewIncomeCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType)get_store().add_element_user(INCOMECURRENCY$20);
            return target;
        }
    }
    
    /**
     * Unsets the "IncomeCurrency" element
     */
    public void unsetIncomeCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INCOMECURRENCY$20, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INCOMESOURCE$22, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type xgetIncomeSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type)get_store().find_element_user(INCOMESOURCE$22, 0);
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
            return get_store().count_elements(INCOMESOURCE$22) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INCOMESOURCE$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INCOMESOURCE$22);
            }
            target.setStringValue(incomeSource);
        }
    }
    
    /**
     * Sets (as xml) the "IncomeSource" element
     */
    public void xsetIncomeSource(com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type incomeSource)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type)get_store().find_element_user(INCOMESOURCE$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC25Type)get_store().add_element_user(INCOMESOURCE$22);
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
            get_store().remove_element(INCOMESOURCE$22, 0);
        }
    }
    
    /**
     * Gets the "IncomeRange" element
     */
    public java.lang.String getIncomeRange()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INCOMERANGE$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IncomeRange" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetIncomeRange()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().find_element_user(INCOMERANGE$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "IncomeRange" element
     */
    public boolean isSetIncomeRange()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INCOMERANGE$24) != 0;
        }
    }
    
    /**
     * Sets the "IncomeRange" element
     */
    public void setIncomeRange(java.lang.String incomeRange)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INCOMERANGE$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INCOMERANGE$24);
            }
            target.setStringValue(incomeRange);
        }
    }
    
    /**
     * Sets (as xml) the "IncomeRange" element
     */
    public void xsetIncomeRange(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type incomeRange)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().find_element_user(INCOMERANGE$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().add_element_user(INCOMERANGE$24);
            }
            target.set(incomeRange);
        }
    }
    
    /**
     * Unsets the "IncomeRange" element
     */
    public void unsetIncomeRange()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INCOMERANGE$24, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDINCOME$26, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.ND122Type xgetAddIncome()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND122Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND122Type)get_store().find_element_user(ADDINCOME$26, 0);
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
            return get_store().count_elements(ADDINCOME$26) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDINCOME$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDINCOME$26);
            }
            target.setBigDecimalValue(addIncome);
        }
    }
    
    /**
     * Sets (as xml) the "AddIncome" element
     */
    public void xsetAddIncome(com.cibeg.www.esb.common.v5_5.simpletypes.ND122Type addIncome)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND122Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND122Type)get_store().find_element_user(ADDINCOME$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND122Type)get_store().add_element_user(ADDINCOME$26);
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
            get_store().remove_element(ADDINCOME$26, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDINCOMESOURCE$28, 0);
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
    public com.cibeg.www.esb.common.v5_5.enums.AddIncomeSourceType xgetAddIncomeSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.AddIncomeSourceType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.AddIncomeSourceType)get_store().find_element_user(ADDINCOMESOURCE$28, 0);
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
            return get_store().count_elements(ADDINCOMESOURCE$28) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDINCOMESOURCE$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDINCOMESOURCE$28);
            }
            target.setStringValue(addIncomeSource);
        }
    }
    
    /**
     * Sets (as xml) the "AddIncomeSource" element
     */
    public void xsetAddIncomeSource(com.cibeg.www.esb.common.v5_5.enums.AddIncomeSourceType addIncomeSource)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.AddIncomeSourceType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.AddIncomeSourceType)get_store().find_element_user(ADDINCOMESOURCE$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.AddIncomeSourceType)get_store().add_element_user(ADDINCOMESOURCE$28);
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
            get_store().remove_element(ADDINCOMESOURCE$28, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUSINESSDURATION$30, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BUSINESSDURATION$30, 0);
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
            return get_store().count_elements(BUSINESSDURATION$30) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUSINESSDURATION$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BUSINESSDURATION$30);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BUSINESSDURATION$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BUSINESSDURATION$30);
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
            get_store().remove_element(BUSINESSDURATION$30, 0);
        }
    }
    
    /**
     * Gets the "BusinessSector" element
     */
    public java.lang.String getBusinessSector()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUSINESSSECTOR$32, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BusinessSector" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetBusinessSector()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().find_element_user(BUSINESSSECTOR$32, 0);
            return target;
        }
    }
    
    /**
     * True if has "BusinessSector" element
     */
    public boolean isSetBusinessSector()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BUSINESSSECTOR$32) != 0;
        }
    }
    
    /**
     * Sets the "BusinessSector" element
     */
    public void setBusinessSector(java.lang.String businessSector)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BUSINESSSECTOR$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BUSINESSSECTOR$32);
            }
            target.setStringValue(businessSector);
        }
    }
    
    /**
     * Sets (as xml) the "BusinessSector" element
     */
    public void xsetBusinessSector(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type businessSector)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().find_element_user(BUSINESSSECTOR$32, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().add_element_user(BUSINESSSECTOR$32);
            }
            target.set(businessSector);
        }
    }
    
    /**
     * Unsets the "BusinessSector" element
     */
    public void unsetBusinessSector()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BUSINESSSECTOR$32, 0);
        }
    }
    
    /**
     * Gets the "Proffession" element
     */
    public java.lang.String getProffession()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROFFESSION$34, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Proffession" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type xgetProffession()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type)get_store().find_element_user(PROFFESSION$34, 0);
            return target;
        }
    }
    
    /**
     * True if has "Proffession" element
     */
    public boolean isSetProffession()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PROFFESSION$34) != 0;
        }
    }
    
    /**
     * Sets the "Proffession" element
     */
    public void setProffession(java.lang.String proffession)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROFFESSION$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROFFESSION$34);
            }
            target.setStringValue(proffession);
        }
    }
    
    /**
     * Sets (as xml) the "Proffession" element
     */
    public void xsetProffession(com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type proffession)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type)get_store().find_element_user(PROFFESSION$34, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type)get_store().add_element_user(PROFFESSION$34);
            }
            target.set(proffession);
        }
    }
    
    /**
     * Unsets the "Proffession" element
     */
    public void unsetProffession()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PROFFESSION$34, 0);
        }
    }
    
    /**
     * Gets the "WorkExperience" element
     */
    public java.lang.String getWorkExperience()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WORKEXPERIENCE$36, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "WorkExperience" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type xgetWorkExperience()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type)get_store().find_element_user(WORKEXPERIENCE$36, 0);
            return target;
        }
    }
    
    /**
     * True if has "WorkExperience" element
     */
    public boolean isSetWorkExperience()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(WORKEXPERIENCE$36) != 0;
        }
    }
    
    /**
     * Sets the "WorkExperience" element
     */
    public void setWorkExperience(java.lang.String workExperience)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WORKEXPERIENCE$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(WORKEXPERIENCE$36);
            }
            target.setStringValue(workExperience);
        }
    }
    
    /**
     * Sets (as xml) the "WorkExperience" element
     */
    public void xsetWorkExperience(com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type workExperience)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type)get_store().find_element_user(WORKEXPERIENCE$36, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type)get_store().add_element_user(WORKEXPERIENCE$36);
            }
            target.set(workExperience);
        }
    }
    
    /**
     * Unsets the "WorkExperience" element
     */
    public void unsetWorkExperience()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(WORKEXPERIENCE$36, 0);
        }
    }
    
    /**
     * Gets array of all "AddressAr" elements
     */
    public java.lang.String[] getAddressArArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ADDRESSAR$38, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "AddressAr" element
     */
    public java.lang.String getAddressArArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESSAR$38, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "AddressAr" elements
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type[] xgetAddressArArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ADDRESSAR$38, targetList);
            com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type[] result = new com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "AddressAr" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type xgetAddressArArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type)get_store().find_element_user(ADDRESSAR$38, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "AddressAr" element
     */
    public int sizeOfAddressArArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDRESSAR$38);
        }
    }
    
    /**
     * Sets array of all "AddressAr" element
     */
    public void setAddressArArray(java.lang.String[] addressArArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(addressArArray, ADDRESSAR$38);
        }
    }
    
    /**
     * Sets ith "AddressAr" element
     */
    public void setAddressArArray(int i, java.lang.String addressAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDRESSAR$38, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(addressAr);
        }
    }
    
    /**
     * Sets (as xml) array of all "AddressAr" element
     */
    public void xsetAddressArArray(com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type[]addressArArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(addressArArray, ADDRESSAR$38);
        }
    }
    
    /**
     * Sets (as xml) ith "AddressAr" element
     */
    public void xsetAddressArArray(int i, com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type addressAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type)get_store().find_element_user(ADDRESSAR$38, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(addressAr);
        }
    }
    
    /**
     * Inserts the value as the ith "AddressAr" element
     */
    public void insertAddressAr(int i, java.lang.String addressAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(ADDRESSAR$38, i);
            target.setStringValue(addressAr);
        }
    }
    
    /**
     * Appends the value as the last "AddressAr" element
     */
    public void addAddressAr(java.lang.String addressAr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDRESSAR$38);
            target.setStringValue(addressAr);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AddressAr" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type insertNewAddressAr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type)get_store().insert_element_user(ADDRESSAR$38, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AddressAr" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type addNewAddressAr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC65Type)get_store().add_element_user(ADDRESSAR$38);
            return target;
        }
    }
    
    /**
     * Removes the ith "AddressAr" element
     */
    public void removeAddressAr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDRESSAR$38, i);
        }
    }
    
    /**
     * Gets the "ProfessionIndustry" element
     */
    public java.lang.String getProfessionIndustry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROFESSIONINDUSTRY$40, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProfessionIndustry" element
     */
    public org.apache.xmlbeans.XmlString xgetProfessionIndustry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROFESSIONINDUSTRY$40, 0);
            return target;
        }
    }
    
    /**
     * True if has "ProfessionIndustry" element
     */
    public boolean isSetProfessionIndustry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PROFESSIONINDUSTRY$40) != 0;
        }
    }
    
    /**
     * Sets the "ProfessionIndustry" element
     */
    public void setProfessionIndustry(java.lang.String professionIndustry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROFESSIONINDUSTRY$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROFESSIONINDUSTRY$40);
            }
            target.setStringValue(professionIndustry);
        }
    }
    
    /**
     * Sets (as xml) the "ProfessionIndustry" element
     */
    public void xsetProfessionIndustry(org.apache.xmlbeans.XmlString professionIndustry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROFESSIONINDUSTRY$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PROFESSIONINDUSTRY$40);
            }
            target.set(professionIndustry);
        }
    }
    
    /**
     * Unsets the "ProfessionIndustry" element
     */
    public void unsetProfessionIndustry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PROFESSIONINDUSTRY$40, 0);
        }
    }
}
