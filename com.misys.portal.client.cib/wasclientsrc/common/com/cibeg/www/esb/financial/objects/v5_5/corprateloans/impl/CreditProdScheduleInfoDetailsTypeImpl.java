/*
 * XML Type:  CreditProdScheduleInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/corprateloans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdScheduleInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.corprateloans.impl;
/**
 * An XML CreditProdScheduleInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v5.5/corprateloans).
 *
 * This is a complex type.
 */
public class CreditProdScheduleInfoDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdScheduleInfoDetailsType
{
    private static final long serialVersionUID = 1L;
    
    public CreditProdScheduleInfoDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYIDENT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/commontypes", "PartyIdent");
    private static final javax.xml.namespace.QName PRODUCTIDENT$2 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/commontypes", "ProductIdent");
    private static final javax.xml.namespace.QName MATURITYDT$4 = 
        new javax.xml.namespace.QName("", "MaturityDt");
    private static final javax.xml.namespace.QName DUEDT$6 = 
        new javax.xml.namespace.QName("", "DueDt");
    private static final javax.xml.namespace.QName INTEREST$8 = 
        new javax.xml.namespace.QName("", "Interest");
    private static final javax.xml.namespace.QName LOANTYPE$10 = 
        new javax.xml.namespace.QName("", "LoanType");
    private static final javax.xml.namespace.QName LOANSTATUS$12 = 
        new javax.xml.namespace.QName("", "LoanStatus");
    private static final javax.xml.namespace.QName OVERDUESTATUS$14 = 
        new javax.xml.namespace.QName("", "OverDueStatus");
    private static final javax.xml.namespace.QName CREDITPRODBAL$16 = 
        new javax.xml.namespace.QName("", "CreditProdBal");
    private static final javax.xml.namespace.QName JOINTHOLDERIDENT$18 = 
        new javax.xml.namespace.QName("", "JointHolderIdent");
    private static final javax.xml.namespace.QName INSTALMENT$20 = 
        new javax.xml.namespace.QName("", "Instalment");
    
    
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
     * True if has "ProductIdent" element
     */
    public boolean isSetProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRODUCTIDENT$2) != 0;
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
     * Unsets the "ProductIdent" element
     */
    public void unsetProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRODUCTIDENT$2, 0);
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
     * True if has "MaturityDt" element
     */
    public boolean isSetMaturityDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MATURITYDT$4) != 0;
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
     * Unsets the "MaturityDt" element
     */
    public void unsetMaturityDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MATURITYDT$4, 0);
        }
    }
    
    /**
     * Gets the "DueDt" element
     */
    public java.util.Calendar getDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUEDT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "DueDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(DUEDT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "DueDt" element
     */
    public boolean isSetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DUEDT$6) != 0;
        }
    }
    
    /**
     * Sets the "DueDt" element
     */
    public void setDueDt(java.util.Calendar dueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUEDT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DUEDT$6);
            }
            target.setCalendarValue(dueDt);
        }
    }
    
    /**
     * Sets (as xml) the "DueDt" element
     */
    public void xsetDueDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType dueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(DUEDT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(DUEDT$6);
            }
            target.set(dueDt);
        }
    }
    
    /**
     * Unsets the "DueDt" element
     */
    public void unsetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DUEDT$6, 0);
        }
    }
    
    /**
     * Gets the "Interest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType getInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType)get_store().find_element_user(INTEREST$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Interest" element
     */
    public boolean isSetInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTEREST$8) != 0;
        }
    }
    
    /**
     * Sets the "Interest" element
     */
    public void setInterest(com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType interest)
    {
        generatedSetterHelperImpl(interest, INTEREST$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Interest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType addNewInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType)get_store().add_element_user(INTEREST$8);
            return target;
        }
    }
    
    /**
     * Unsets the "Interest" element
     */
    public void unsetInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTEREST$8, 0);
        }
    }
    
    /**
     * Gets the "LoanType" element
     */
    public java.lang.String getLoanType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANTYPE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LoanType" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type xgetLoanType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().find_element_user(LOANTYPE$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "LoanType" element
     */
    public boolean isSetLoanType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANTYPE$10) != 0;
        }
    }
    
    /**
     * Sets the "LoanType" element
     */
    public void setLoanType(java.lang.String loanType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANTYPE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANTYPE$10);
            }
            target.setStringValue(loanType);
        }
    }
    
    /**
     * Sets (as xml) the "LoanType" element
     */
    public void xsetLoanType(com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type loanType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().find_element_user(LOANTYPE$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().add_element_user(LOANTYPE$10);
            }
            target.set(loanType);
        }
    }
    
    /**
     * Unsets the "LoanType" element
     */
    public void unsetLoanType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANTYPE$10, 0);
        }
    }
    
    /**
     * Gets the "LoanStatus" element
     */
    public java.lang.String getLoanStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANSTATUS$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LoanStatus" element
     */
    public org.apache.xmlbeans.XmlString xgetLoanStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LOANSTATUS$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "LoanStatus" element
     */
    public boolean isSetLoanStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANSTATUS$12) != 0;
        }
    }
    
    /**
     * Sets the "LoanStatus" element
     */
    public void setLoanStatus(java.lang.String loanStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANSTATUS$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANSTATUS$12);
            }
            target.setStringValue(loanStatus);
        }
    }
    
    /**
     * Sets (as xml) the "LoanStatus" element
     */
    public void xsetLoanStatus(org.apache.xmlbeans.XmlString loanStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LOANSTATUS$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LOANSTATUS$12);
            }
            target.set(loanStatus);
        }
    }
    
    /**
     * Unsets the "LoanStatus" element
     */
    public void unsetLoanStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANSTATUS$12, 0);
        }
    }
    
    /**
     * Gets the "OverDueStatus" element
     */
    public java.lang.String getOverDueStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVERDUESTATUS$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OverDueStatus" element
     */
    public org.apache.xmlbeans.XmlString xgetOverDueStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OVERDUESTATUS$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "OverDueStatus" element
     */
    public boolean isSetOverDueStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVERDUESTATUS$14) != 0;
        }
    }
    
    /**
     * Sets the "OverDueStatus" element
     */
    public void setOverDueStatus(java.lang.String overDueStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVERDUESTATUS$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OVERDUESTATUS$14);
            }
            target.setStringValue(overDueStatus);
        }
    }
    
    /**
     * Sets (as xml) the "OverDueStatus" element
     */
    public void xsetOverDueStatus(org.apache.xmlbeans.XmlString overDueStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OVERDUESTATUS$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OVERDUESTATUS$14);
            }
            target.set(overDueStatus);
        }
    }
    
    /**
     * Unsets the "OverDueStatus" element
     */
    public void unsetOverDueStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVERDUESTATUS$14, 0);
        }
    }
    
    /**
     * Gets array of all "CreditProdBal" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType[] getCreditProdBalArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CREDITPRODBAL$16, targetList);
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType[] result = new com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CreditProdBal" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType getCreditProdBalArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType)get_store().find_element_user(CREDITPRODBAL$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CreditProdBal" element
     */
    public int sizeOfCreditProdBalArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITPRODBAL$16);
        }
    }
    
    /**
     * Sets array of all "CreditProdBal" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setCreditProdBalArray(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType[] creditProdBalArray)
    {
        check_orphaned();
        arraySetterHelper(creditProdBalArray, CREDITPRODBAL$16);
    }
    
    /**
     * Sets ith "CreditProdBal" element
     */
    public void setCreditProdBalArray(int i, com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType creditProdBal)
    {
        generatedSetterHelperImpl(creditProdBal, CREDITPRODBAL$16, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CreditProdBal" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType insertNewCreditProdBal(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType)get_store().insert_element_user(CREDITPRODBAL$16, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CreditProdBal" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType addNewCreditProdBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType)get_store().add_element_user(CREDITPRODBAL$16);
            return target;
        }
    }
    
    /**
     * Removes the ith "CreditProdBal" element
     */
    public void removeCreditProdBal(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITPRODBAL$16, i);
        }
    }
    
    /**
     * Gets the "JointHolderIdent" element
     */
    public java.lang.String getJointHolderIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(JOINTHOLDERIDENT$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "JointHolderIdent" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetJointHolderIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(JOINTHOLDERIDENT$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "JointHolderIdent" element
     */
    public boolean isSetJointHolderIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(JOINTHOLDERIDENT$18) != 0;
        }
    }
    
    /**
     * Sets the "JointHolderIdent" element
     */
    public void setJointHolderIdent(java.lang.String jointHolderIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(JOINTHOLDERIDENT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(JOINTHOLDERIDENT$18);
            }
            target.setStringValue(jointHolderIdent);
        }
    }
    
    /**
     * Sets (as xml) the "JointHolderIdent" element
     */
    public void xsetJointHolderIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type jointHolderIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(JOINTHOLDERIDENT$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(JOINTHOLDERIDENT$18);
            }
            target.set(jointHolderIdent);
        }
    }
    
    /**
     * Unsets the "JointHolderIdent" element
     */
    public void unsetJointHolderIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(JOINTHOLDERIDENT$18, 0);
        }
    }
    
    /**
     * Gets array of all "Instalment" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.InstalmentType[] getInstalmentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INSTALMENT$20, targetList);
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.InstalmentType[] result = new com.cibeg.www.esb.financial.objects.v5_5.commontypes.InstalmentType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Instalment" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.InstalmentType getInstalmentArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.InstalmentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.InstalmentType)get_store().find_element_user(INSTALMENT$20, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Instalment" element
     */
    public int sizeOfInstalmentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSTALMENT$20);
        }
    }
    
    /**
     * Sets array of all "Instalment" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setInstalmentArray(com.cibeg.www.esb.financial.objects.v5_5.commontypes.InstalmentType[] instalmentArray)
    {
        check_orphaned();
        arraySetterHelper(instalmentArray, INSTALMENT$20);
    }
    
    /**
     * Sets ith "Instalment" element
     */
    public void setInstalmentArray(int i, com.cibeg.www.esb.financial.objects.v5_5.commontypes.InstalmentType instalment)
    {
        generatedSetterHelperImpl(instalment, INSTALMENT$20, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Instalment" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.InstalmentType insertNewInstalment(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.InstalmentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.InstalmentType)get_store().insert_element_user(INSTALMENT$20, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Instalment" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.InstalmentType addNewInstalment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.InstalmentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.InstalmentType)get_store().add_element_user(INSTALMENT$20);
            return target;
        }
    }
    
    /**
     * Removes the ith "Instalment" element
     */
    public void removeInstalment(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSTALMENT$20, i);
        }
    }
}
