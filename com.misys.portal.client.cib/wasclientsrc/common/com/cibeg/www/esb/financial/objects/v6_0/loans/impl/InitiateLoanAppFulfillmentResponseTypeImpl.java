/*
 * XML Type:  InitiateLoanAppFulfillmentResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.loans.impl;
/**
 * An XML InitiateLoanAppFulfillmentResponseType(@http://www.cibeg.com/esb/financial/objects/v6.0/loans).
 *
 * This is a complex type.
 */
public class InitiateLoanAppFulfillmentResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType
{
    private static final long serialVersionUID = 1L;
    
    public InitiateLoanAppFulfillmentResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LOANORIGIDENT$0 = 
        new javax.xml.namespace.QName("", "LoanOrigIdent");
    private static final javax.xml.namespace.QName LOANAPPREF$2 = 
        new javax.xml.namespace.QName("", "LoanAppRef");
    private static final javax.xml.namespace.QName CREDITASSESIDENT$4 = 
        new javax.xml.namespace.QName("", "CreditAssesIdent");
    private static final javax.xml.namespace.QName DECISION$6 = 
        new javax.xml.namespace.QName("", "Decision");
    private static final javax.xml.namespace.QName STATUSREC$8 = 
        new javax.xml.namespace.QName("", "StatusRec");
    private static final javax.xml.namespace.QName OVERRIDEEXCEPTION$10 = 
        new javax.xml.namespace.QName("", "OverrideException");
    private static final javax.xml.namespace.QName OFSRETURN$12 = 
        new javax.xml.namespace.QName("", "OFSReturn");
    
    
    /**
     * Gets the "LoanOrigIdent" element
     */
    public java.lang.String getLoanOrigIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANORIGIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LoanOrigIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetLoanOrigIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(LOANORIGIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "LoanOrigIdent" element
     */
    public boolean isSetLoanOrigIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANORIGIDENT$0) != 0;
        }
    }
    
    /**
     * Sets the "LoanOrigIdent" element
     */
    public void setLoanOrigIdent(java.lang.String loanOrigIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANORIGIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANORIGIDENT$0);
            }
            target.setStringValue(loanOrigIdent);
        }
    }
    
    /**
     * Sets (as xml) the "LoanOrigIdent" element
     */
    public void xsetLoanOrigIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type loanOrigIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(LOANORIGIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(LOANORIGIDENT$0);
            }
            target.set(loanOrigIdent);
        }
    }
    
    /**
     * Unsets the "LoanOrigIdent" element
     */
    public void unsetLoanOrigIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANORIGIDENT$0, 0);
        }
    }
    
    /**
     * Gets the "LoanAppRef" element
     */
    public java.lang.String getLoanAppRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANAPPREF$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LoanAppRef" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetLoanAppRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(LOANAPPREF$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "LoanAppRef" element
     */
    public boolean isSetLoanAppRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANAPPREF$2) != 0;
        }
    }
    
    /**
     * Sets the "LoanAppRef" element
     */
    public void setLoanAppRef(java.lang.String loanAppRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANAPPREF$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANAPPREF$2);
            }
            target.setStringValue(loanAppRef);
        }
    }
    
    /**
     * Sets (as xml) the "LoanAppRef" element
     */
    public void xsetLoanAppRef(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type loanAppRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(LOANAPPREF$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(LOANAPPREF$2);
            }
            target.set(loanAppRef);
        }
    }
    
    /**
     * Unsets the "LoanAppRef" element
     */
    public void unsetLoanAppRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANAPPREF$2, 0);
        }
    }
    
    /**
     * Gets the "CreditAssesIdent" element
     */
    public java.lang.String getCreditAssesIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITASSESIDENT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CreditAssesIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetCreditAssesIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(CREDITASSESIDENT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "CreditAssesIdent" element
     */
    public boolean isSetCreditAssesIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITASSESIDENT$4) != 0;
        }
    }
    
    /**
     * Sets the "CreditAssesIdent" element
     */
    public void setCreditAssesIdent(java.lang.String creditAssesIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITASSESIDENT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CREDITASSESIDENT$4);
            }
            target.setStringValue(creditAssesIdent);
        }
    }
    
    /**
     * Sets (as xml) the "CreditAssesIdent" element
     */
    public void xsetCreditAssesIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type creditAssesIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(CREDITASSESIDENT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(CREDITASSESIDENT$4);
            }
            target.set(creditAssesIdent);
        }
    }
    
    /**
     * Unsets the "CreditAssesIdent" element
     */
    public void unsetCreditAssesIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITASSESIDENT$4, 0);
        }
    }
    
    /**
     * Gets the "Decision" element
     */
    public java.lang.String getDecision()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DECISION$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Decision" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C255Type xgetDecision()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().find_element_user(DECISION$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "Decision" element
     */
    public boolean isSetDecision()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DECISION$6) != 0;
        }
    }
    
    /**
     * Sets the "Decision" element
     */
    public void setDecision(java.lang.String decision)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DECISION$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DECISION$6);
            }
            target.setStringValue(decision);
        }
    }
    
    /**
     * Sets (as xml) the "Decision" element
     */
    public void xsetDecision(com.cibeg.www.esb.common.v6_0.simpletypes.C255Type decision)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().find_element_user(DECISION$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().add_element_user(DECISION$6);
            }
            target.set(decision);
        }
    }
    
    /**
     * Unsets the "Decision" element
     */
    public void unsetDecision()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DECISION$6, 0);
        }
    }
    
    /**
     * Gets the "StatusRec" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType getStatusRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType)get_store().find_element_user(STATUSREC$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "StatusRec" element
     */
    public boolean isSetStatusRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATUSREC$8) != 0;
        }
    }
    
    /**
     * Sets the "StatusRec" element
     */
    public void setStatusRec(com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType statusRec)
    {
        generatedSetterHelperImpl(statusRec, STATUSREC$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "StatusRec" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType addNewStatusRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType)get_store().add_element_user(STATUSREC$8);
            return target;
        }
    }
    
    /**
     * Unsets the "StatusRec" element
     */
    public void unsetStatusRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATUSREC$8, 0);
        }
    }
    
    /**
     * Gets array of all "OverrideException" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType[] getOverrideExceptionArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(OVERRIDEEXCEPTION$10, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType[] result = new com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "OverrideException" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType getOverrideExceptionArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType)get_store().find_element_user(OVERRIDEEXCEPTION$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "OverrideException" element
     */
    public int sizeOfOverrideExceptionArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVERRIDEEXCEPTION$10);
        }
    }
    
    /**
     * Sets array of all "OverrideException" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setOverrideExceptionArray(com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType[] overrideExceptionArray)
    {
        check_orphaned();
        arraySetterHelper(overrideExceptionArray, OVERRIDEEXCEPTION$10);
    }
    
    /**
     * Sets ith "OverrideException" element
     */
    public void setOverrideExceptionArray(int i, com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType overrideException)
    {
        generatedSetterHelperImpl(overrideException, OVERRIDEEXCEPTION$10, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "OverrideException" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType insertNewOverrideException(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType)get_store().insert_element_user(OVERRIDEEXCEPTION$10, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "OverrideException" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType addNewOverrideException()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType)get_store().add_element_user(OVERRIDEEXCEPTION$10);
            return target;
        }
    }
    
    /**
     * Removes the ith "OverrideException" element
     */
    public void removeOverrideException(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVERRIDEEXCEPTION$10, i);
        }
    }
    
    /**
     * Gets the "OFSReturn" element
     */
    public java.lang.String getOFSReturn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OFSRETURN$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OFSReturn" element
     */
    public org.apache.xmlbeans.XmlString xgetOFSReturn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OFSRETURN$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "OFSReturn" element
     */
    public boolean isSetOFSReturn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OFSRETURN$12) != 0;
        }
    }
    
    /**
     * Sets the "OFSReturn" element
     */
    public void setOFSReturn(java.lang.String ofsReturn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OFSRETURN$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OFSRETURN$12);
            }
            target.setStringValue(ofsReturn);
        }
    }
    
    /**
     * Sets (as xml) the "OFSReturn" element
     */
    public void xsetOFSReturn(org.apache.xmlbeans.XmlString ofsReturn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OFSRETURN$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OFSRETURN$12);
            }
            target.set(ofsReturn);
        }
    }
    
    /**
     * Unsets the "OFSReturn" element
     */
    public void unsetOFSReturn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OFSRETURN$12, 0);
        }
    }
}
