/*
 * XML Type:  AMLInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.AMLInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party.impl;
/**
 * An XML AMLInfoType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public class AMLInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.AMLInfoType
{
    private static final long serialVersionUID = 1L;
    
    public AMLInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AMLCHECK$0 = 
        new javax.xml.namespace.QName("", "AMLCheck");
    private static final javax.xml.namespace.QName AMLRESULT$2 = 
        new javax.xml.namespace.QName("", "AmlResult");
    private static final javax.xml.namespace.QName AMLRESULTDT$4 = 
        new javax.xml.namespace.QName("", "AMLResultDt");
    private static final javax.xml.namespace.QName BANKDEPT$6 = 
        new javax.xml.namespace.QName("", "BankDept");
    private static final javax.xml.namespace.QName ORGINATBRANCH$8 = 
        new javax.xml.namespace.QName("", "OrginatBranch");
    
    
    /**
     * Gets the "AMLCheck" element
     */
    public java.lang.String getAMLCheck()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMLCHECK$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AMLCheck" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type xgetAMLCheck()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type)get_store().find_element_user(AMLCHECK$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "AMLCheck" element
     */
    public boolean isSetAMLCheck()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AMLCHECK$0) != 0;
        }
    }
    
    /**
     * Sets the "AMLCheck" element
     */
    public void setAMLCheck(java.lang.String amlCheck)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMLCHECK$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMLCHECK$0);
            }
            target.setStringValue(amlCheck);
        }
    }
    
    /**
     * Sets (as xml) the "AMLCheck" element
     */
    public void xsetAMLCheck(com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type amlCheck)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type)get_store().find_element_user(AMLCHECK$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type)get_store().add_element_user(AMLCHECK$0);
            }
            target.set(amlCheck);
        }
    }
    
    /**
     * Unsets the "AMLCheck" element
     */
    public void unsetAMLCheck()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AMLCHECK$0, 0);
        }
    }
    
    /**
     * Gets the "AmlResult" element
     */
    public java.lang.String getAmlResult()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMLRESULT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AmlResult" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type xgetAmlResult()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().find_element_user(AMLRESULT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "AmlResult" element
     */
    public boolean isSetAmlResult()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AMLRESULT$2) != 0;
        }
    }
    
    /**
     * Sets the "AmlResult" element
     */
    public void setAmlResult(java.lang.String amlResult)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMLRESULT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMLRESULT$2);
            }
            target.setStringValue(amlResult);
        }
    }
    
    /**
     * Sets (as xml) the "AmlResult" element
     */
    public void xsetAmlResult(com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type amlResult)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().find_element_user(AMLRESULT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().add_element_user(AMLRESULT$2);
            }
            target.set(amlResult);
        }
    }
    
    /**
     * Unsets the "AmlResult" element
     */
    public void unsetAmlResult()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AMLRESULT$2, 0);
        }
    }
    
    /**
     * Gets the "AMLResultDt" element
     */
    public java.util.Calendar getAMLResultDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMLRESULTDT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "AMLResultDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetAMLResultDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(AMLRESULTDT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "AMLResultDt" element
     */
    public boolean isSetAMLResultDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AMLRESULTDT$4) != 0;
        }
    }
    
    /**
     * Sets the "AMLResultDt" element
     */
    public void setAMLResultDt(java.util.Calendar amlResultDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMLRESULTDT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMLRESULTDT$4);
            }
            target.setCalendarValue(amlResultDt);
        }
    }
    
    /**
     * Sets (as xml) the "AMLResultDt" element
     */
    public void xsetAMLResultDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType amlResultDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(AMLRESULTDT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(AMLRESULTDT$4);
            }
            target.set(amlResultDt);
        }
    }
    
    /**
     * Unsets the "AMLResultDt" element
     */
    public void unsetAMLResultDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AMLRESULTDT$4, 0);
        }
    }
    
    /**
     * Gets the "BankDept" element
     */
    public java.lang.String getBankDept()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKDEPT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BankDept" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetBankDept()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(BANKDEPT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "BankDept" element
     */
    public boolean isSetBankDept()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BANKDEPT$6) != 0;
        }
    }
    
    /**
     * Sets the "BankDept" element
     */
    public void setBankDept(java.lang.String bankDept)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKDEPT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BANKDEPT$6);
            }
            target.setStringValue(bankDept);
        }
    }
    
    /**
     * Sets (as xml) the "BankDept" element
     */
    public void xsetBankDept(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type bankDept)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(BANKDEPT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().add_element_user(BANKDEPT$6);
            }
            target.set(bankDept);
        }
    }
    
    /**
     * Unsets the "BankDept" element
     */
    public void unsetBankDept()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BANKDEPT$6, 0);
        }
    }
    
    /**
     * Gets the "OrginatBranch" element
     */
    public java.lang.String getOrginatBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORGINATBRANCH$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OrginatBranch" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetOrginatBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(ORGINATBRANCH$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "OrginatBranch" element
     */
    public boolean isSetOrginatBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORGINATBRANCH$8) != 0;
        }
    }
    
    /**
     * Sets the "OrginatBranch" element
     */
    public void setOrginatBranch(java.lang.String orginatBranch)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORGINATBRANCH$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORGINATBRANCH$8);
            }
            target.setStringValue(orginatBranch);
        }
    }
    
    /**
     * Sets (as xml) the "OrginatBranch" element
     */
    public void xsetOrginatBranch(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type orginatBranch)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(ORGINATBRANCH$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().add_element_user(ORGINATBRANCH$8);
            }
            target.set(orginatBranch);
        }
    }
    
    /**
     * Unsets the "OrginatBranch" element
     */
    public void unsetOrginatBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORGINATBRANCH$8, 0);
        }
    }
}
