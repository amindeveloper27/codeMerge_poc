/*
 * XML Type:  TopupInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/loans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.loans.TopupInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.loans.impl;
/**
 * An XML TopupInfoType(@http://www.cibeg.com/esb/financial/objects/v5.5/loans).
 *
 * This is a complex type.
 */
public class TopupInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.loans.TopupInfoType
{
    private static final long serialVersionUID = 1L;
    
    public TopupInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LOANIDENT$0 = 
        new javax.xml.namespace.QName("", "LoanIdent");
    private static final javax.xml.namespace.QName CALCULATEFLAG$2 = 
        new javax.xml.namespace.QName("", "CalculateFlag");
    
    
    /**
     * Gets array of all "LoanIdent" elements
     */
    public java.lang.String[] getLoanIdentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(LOANIDENT$0, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "LoanIdent" element
     */
    public java.lang.String getLoanIdentArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANIDENT$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "LoanIdent" elements
     */
    public org.apache.xmlbeans.XmlString[] xgetLoanIdentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(LOANIDENT$0, targetList);
            org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "LoanIdent" element
     */
    public org.apache.xmlbeans.XmlString xgetLoanIdentArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LOANIDENT$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "LoanIdent" element
     */
    public int sizeOfLoanIdentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANIDENT$0);
        }
    }
    
    /**
     * Sets array of all "LoanIdent" element
     */
    public void setLoanIdentArray(java.lang.String[] loanIdentArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(loanIdentArray, LOANIDENT$0);
        }
    }
    
    /**
     * Sets ith "LoanIdent" element
     */
    public void setLoanIdentArray(int i, java.lang.String loanIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANIDENT$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(loanIdent);
        }
    }
    
    /**
     * Sets (as xml) array of all "LoanIdent" element
     */
    public void xsetLoanIdentArray(org.apache.xmlbeans.XmlString[]loanIdentArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(loanIdentArray, LOANIDENT$0);
        }
    }
    
    /**
     * Sets (as xml) ith "LoanIdent" element
     */
    public void xsetLoanIdentArray(int i, org.apache.xmlbeans.XmlString loanIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LOANIDENT$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(loanIdent);
        }
    }
    
    /**
     * Inserts the value as the ith "LoanIdent" element
     */
    public void insertLoanIdent(int i, java.lang.String loanIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(LOANIDENT$0, i);
            target.setStringValue(loanIdent);
        }
    }
    
    /**
     * Appends the value as the last "LoanIdent" element
     */
    public void addLoanIdent(java.lang.String loanIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANIDENT$0);
            target.setStringValue(loanIdent);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "LoanIdent" element
     */
    public org.apache.xmlbeans.XmlString insertNewLoanIdent(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(LOANIDENT$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "LoanIdent" element
     */
    public org.apache.xmlbeans.XmlString addNewLoanIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LOANIDENT$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "LoanIdent" element
     */
    public void removeLoanIdent(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANIDENT$0, i);
        }
    }
    
    /**
     * Gets the "CalculateFlag" element
     */
    public java.lang.String getCalculateFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CALCULATEFLAG$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CalculateFlag" element
     */
    public org.apache.xmlbeans.XmlString xgetCalculateFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CALCULATEFLAG$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CalculateFlag" element
     */
    public void setCalculateFlag(java.lang.String calculateFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CALCULATEFLAG$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CALCULATEFLAG$2);
            }
            target.setStringValue(calculateFlag);
        }
    }
    
    /**
     * Sets (as xml) the "CalculateFlag" element
     */
    public void xsetCalculateFlag(org.apache.xmlbeans.XmlString calculateFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CALCULATEFLAG$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CALCULATEFLAG$2);
            }
            target.set(calculateFlag);
        }
    }
}
