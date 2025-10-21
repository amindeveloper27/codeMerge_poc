/*
 * XML Type:  EmployerInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.EmployerInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML EmployerInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class EmployerInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.EmployerInfoType
{
    private static final long serialVersionUID = 1L;
    
    public EmployerInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EMPLOYMENTSTATUS$0 = 
        new javax.xml.namespace.QName("", "EmploymentStatus");
    private static final javax.xml.namespace.QName JOBTITLE$2 = 
        new javax.xml.namespace.QName("", "Jobtitle");
    private static final javax.xml.namespace.QName EMPLOYERNAME$4 = 
        new javax.xml.namespace.QName("", "EmployerName");
    private static final javax.xml.namespace.QName EMPLOYERCODE$6 = 
        new javax.xml.namespace.QName("", "EmployerCode");
    private static final javax.xml.namespace.QName EMPLOYERADDR$8 = 
        new javax.xml.namespace.QName("", "EmployerAddr");
    private static final javax.xml.namespace.QName BUSINESSNATURE$10 = 
        new javax.xml.namespace.QName("", "BusinessNature");
    private static final javax.xml.namespace.QName SALARY$12 = 
        new javax.xml.namespace.QName("", "Salary");
    private static final javax.xml.namespace.QName SALARYFREQ$14 = 
        new javax.xml.namespace.QName("", "SalaryFreq");
    private static final javax.xml.namespace.QName ANNUALBONNUS$16 = 
        new javax.xml.namespace.QName("", "AnnualBonnus");
    private static final javax.xml.namespace.QName TIMEFRAME$18 = 
        new javax.xml.namespace.QName("", "TimeFrame");
    
    
    /**
     * Gets the "EmploymentStatus" element
     */
    public java.lang.String getEmploymentStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYMENTSTATUS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "EmploymentStatus" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetEmploymentStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(EMPLOYMENTSTATUS$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "EmploymentStatus" element
     */
    public boolean isSetEmploymentStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMPLOYMENTSTATUS$0) != 0;
        }
    }
    
    /**
     * Sets the "EmploymentStatus" element
     */
    public void setEmploymentStatus(java.lang.String employmentStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYMENTSTATUS$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMPLOYMENTSTATUS$0);
            }
            target.setStringValue(employmentStatus);
        }
    }
    
    /**
     * Sets (as xml) the "EmploymentStatus" element
     */
    public void xsetEmploymentStatus(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type employmentStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(EMPLOYMENTSTATUS$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().add_element_user(EMPLOYMENTSTATUS$0);
            }
            target.set(employmentStatus);
        }
    }
    
    /**
     * Unsets the "EmploymentStatus" element
     */
    public void unsetEmploymentStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMPLOYMENTSTATUS$0, 0);
        }
    }
    
    /**
     * Gets the "Jobtitle" element
     */
    public java.lang.String getJobtitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(JOBTITLE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Jobtitle" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type xgetJobtitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(JOBTITLE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Jobtitle" element
     */
    public boolean isSetJobtitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(JOBTITLE$2) != 0;
        }
    }
    
    /**
     * Sets the "Jobtitle" element
     */
    public void setJobtitle(java.lang.String jobtitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(JOBTITLE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(JOBTITLE$2);
            }
            target.setStringValue(jobtitle);
        }
    }
    
    /**
     * Sets (as xml) the "Jobtitle" element
     */
    public void xsetJobtitle(com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type jobtitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().find_element_user(JOBTITLE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type)get_store().add_element_user(JOBTITLE$2);
            }
            target.set(jobtitle);
        }
    }
    
    /**
     * Unsets the "Jobtitle" element
     */
    public void unsetJobtitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(JOBTITLE$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYERNAME$4, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.C70Type xgetEmployerName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C70Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C70Type)get_store().find_element_user(EMPLOYERNAME$4, 0);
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
            return get_store().count_elements(EMPLOYERNAME$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYERNAME$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMPLOYERNAME$4);
            }
            target.setStringValue(employerName);
        }
    }
    
    /**
     * Sets (as xml) the "EmployerName" element
     */
    public void xsetEmployerName(com.cibeg.www.esb.common.v6_0.simpletypes.C70Type employerName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C70Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C70Type)get_store().find_element_user(EMPLOYERNAME$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C70Type)get_store().add_element_user(EMPLOYERNAME$4);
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
            get_store().remove_element(EMPLOYERNAME$4, 0);
        }
    }
    
    /**
     * Gets the "EmployerCode" element
     */
    public java.lang.String getEmployerCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYERCODE$6, 0);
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
    public org.apache.xmlbeans.XmlString xgetEmployerCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(EMPLOYERCODE$6, 0);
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
            return get_store().count_elements(EMPLOYERCODE$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYERCODE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMPLOYERCODE$6);
            }
            target.setStringValue(employerCode);
        }
    }
    
    /**
     * Sets (as xml) the "EmployerCode" element
     */
    public void xsetEmployerCode(org.apache.xmlbeans.XmlString employerCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(EMPLOYERCODE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(EMPLOYERCODE$6);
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
            get_store().remove_element(EMPLOYERCODE$6, 0);
        }
    }
    
    /**
     * Gets array of all "EmployerAddr" elements
     */
    public java.lang.String[] getEmployerAddrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(EMPLOYERADDR$8, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "EmployerAddr" element
     */
    public java.lang.String getEmployerAddrArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYERADDR$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "EmployerAddr" elements
     */
    public org.apache.xmlbeans.XmlString[] xgetEmployerAddrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(EMPLOYERADDR$8, targetList);
            org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "EmployerAddr" element
     */
    public org.apache.xmlbeans.XmlString xgetEmployerAddrArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(EMPLOYERADDR$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "EmployerAddr" element
     */
    public int sizeOfEmployerAddrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMPLOYERADDR$8);
        }
    }
    
    /**
     * Sets array of all "EmployerAddr" element
     */
    public void setEmployerAddrArray(java.lang.String[] employerAddrArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(employerAddrArray, EMPLOYERADDR$8);
        }
    }
    
    /**
     * Sets ith "EmployerAddr" element
     */
    public void setEmployerAddrArray(int i, java.lang.String employerAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMPLOYERADDR$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(employerAddr);
        }
    }
    
    /**
     * Sets (as xml) array of all "EmployerAddr" element
     */
    public void xsetEmployerAddrArray(org.apache.xmlbeans.XmlString[]employerAddrArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(employerAddrArray, EMPLOYERADDR$8);
        }
    }
    
    /**
     * Sets (as xml) ith "EmployerAddr" element
     */
    public void xsetEmployerAddrArray(int i, org.apache.xmlbeans.XmlString employerAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(EMPLOYERADDR$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(employerAddr);
        }
    }
    
    /**
     * Inserts the value as the ith "EmployerAddr" element
     */
    public void insertEmployerAddr(int i, java.lang.String employerAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(EMPLOYERADDR$8, i);
            target.setStringValue(employerAddr);
        }
    }
    
    /**
     * Appends the value as the last "EmployerAddr" element
     */
    public void addEmployerAddr(java.lang.String employerAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMPLOYERADDR$8);
            target.setStringValue(employerAddr);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "EmployerAddr" element
     */
    public org.apache.xmlbeans.XmlString insertNewEmployerAddr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(EMPLOYERADDR$8, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "EmployerAddr" element
     */
    public org.apache.xmlbeans.XmlString addNewEmployerAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(EMPLOYERADDR$8);
            return target;
        }
    }
    
    /**
     * Removes the ith "EmployerAddr" element
     */
    public void removeEmployerAddr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMPLOYERADDR$8, i);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetBusinessNature()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(BUSINESSNATURE$10, 0);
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
    public void xsetBusinessNature(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type businessNature)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(BUSINESSNATURE$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().add_element_user(BUSINESSNATURE$10);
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
     * Gets the "Salary" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.DecimalAmtType getSalary()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.DecimalAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.DecimalAmtType)get_store().find_element_user(SALARY$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Salary" element
     */
    public boolean isSetSalary()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SALARY$12) != 0;
        }
    }
    
    /**
     * Sets the "Salary" element
     */
    public void setSalary(com.cibeg.www.esb.financial.objects.v6_0.party.DecimalAmtType salary)
    {
        generatedSetterHelperImpl(salary, SALARY$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Salary" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.DecimalAmtType addNewSalary()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.DecimalAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.DecimalAmtType)get_store().add_element_user(SALARY$12);
            return target;
        }
    }
    
    /**
     * Unsets the "Salary" element
     */
    public void unsetSalary()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SALARY$12, 0);
        }
    }
    
    /**
     * Gets the "SalaryFreq" element
     */
    public java.lang.String getSalaryFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SALARYFREQ$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SalaryFreq" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetSalaryFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(SALARYFREQ$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "SalaryFreq" element
     */
    public boolean isSetSalaryFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SALARYFREQ$14) != 0;
        }
    }
    
    /**
     * Sets the "SalaryFreq" element
     */
    public void setSalaryFreq(java.lang.String salaryFreq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SALARYFREQ$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SALARYFREQ$14);
            }
            target.setStringValue(salaryFreq);
        }
    }
    
    /**
     * Sets (as xml) the "SalaryFreq" element
     */
    public void xsetSalaryFreq(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type salaryFreq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(SALARYFREQ$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(SALARYFREQ$14);
            }
            target.set(salaryFreq);
        }
    }
    
    /**
     * Unsets the "SalaryFreq" element
     */
    public void unsetSalaryFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SALARYFREQ$14, 0);
        }
    }
    
    /**
     * Gets the "AnnualBonnus" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.DecimalAmtType getAnnualBonnus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.DecimalAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.DecimalAmtType)get_store().find_element_user(ANNUALBONNUS$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AnnualBonnus" element
     */
    public boolean isSetAnnualBonnus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ANNUALBONNUS$16) != 0;
        }
    }
    
    /**
     * Sets the "AnnualBonnus" element
     */
    public void setAnnualBonnus(com.cibeg.www.esb.financial.objects.v6_0.party.DecimalAmtType annualBonnus)
    {
        generatedSetterHelperImpl(annualBonnus, ANNUALBONNUS$16, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AnnualBonnus" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.DecimalAmtType addNewAnnualBonnus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.DecimalAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.DecimalAmtType)get_store().add_element_user(ANNUALBONNUS$16);
            return target;
        }
    }
    
    /**
     * Unsets the "AnnualBonnus" element
     */
    public void unsetAnnualBonnus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ANNUALBONNUS$16, 0);
        }
    }
    
    /**
     * Gets the "TimeFrame" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.TimeFrameType getTimeFrame()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.TimeFrameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TimeFrameType)get_store().find_element_user(TIMEFRAME$18, 0);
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
            return get_store().count_elements(TIMEFRAME$18) != 0;
        }
    }
    
    /**
     * Sets the "TimeFrame" element
     */
    public void setTimeFrame(com.cibeg.www.esb.financial.objects.v6_0.commontypes.TimeFrameType timeFrame)
    {
        generatedSetterHelperImpl(timeFrame, TIMEFRAME$18, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TimeFrame" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.TimeFrameType addNewTimeFrame()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.TimeFrameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TimeFrameType)get_store().add_element_user(TIMEFRAME$18);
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
            get_store().remove_element(TIMEFRAME$18, 0);
        }
    }
}
