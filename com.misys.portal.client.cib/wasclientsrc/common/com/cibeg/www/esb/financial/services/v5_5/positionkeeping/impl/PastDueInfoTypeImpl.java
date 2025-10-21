/*
 * XML Type:  PastDueInfoType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * An XML PastDueInfoType(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping).
 *
 * This is a complex type.
 */
public class PastDueInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType
{
    private static final long serialVersionUID = 1L;
    
    public PastDueInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYIDENT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/commontypes", "PartyIdent");
    private static final javax.xml.namespace.QName PASTDUEIDENT$2 = 
        new javax.xml.namespace.QName("", "PastDueIdent");
    private static final javax.xml.namespace.QName CURRENCY$4 = 
        new javax.xml.namespace.QName("", "Currency");
    private static final javax.xml.namespace.QName CATEGORY$6 = 
        new javax.xml.namespace.QName("", "Category");
    private static final javax.xml.namespace.QName STATUS$8 = 
        new javax.xml.namespace.QName("", "Status");
    private static final javax.xml.namespace.QName TOTALOVERDUELIST$10 = 
        new javax.xml.namespace.QName("", "TotalOverDueList");
    private static final javax.xml.namespace.QName PAYMENT$12 = 
        new javax.xml.namespace.QName("", "Payment");
    private static final javax.xml.namespace.QName PENALTYRATE$14 = 
        new javax.xml.namespace.QName("", "PenaltyRate");
    private static final javax.xml.namespace.QName REPAYACCT$16 = 
        new javax.xml.namespace.QName("", "RepayAcct");
    private static final javax.xml.namespace.QName LIMITAMT$18 = 
        new javax.xml.namespace.QName("", "LimitAmt");
    private static final javax.xml.namespace.QName FINDUEDT$20 = 
        new javax.xml.namespace.QName("", "FinDueDt");
    private static final javax.xml.namespace.QName REPAYAMT$22 = 
        new javax.xml.namespace.QName("", "RepayAmt");
    private static final javax.xml.namespace.QName OVERDUEAMT$24 = 
        new javax.xml.namespace.QName("", "OverDueAmt");
    private static final javax.xml.namespace.QName OVERDUETAX$26 = 
        new javax.xml.namespace.QName("", "OverDueTax");
    private static final javax.xml.namespace.QName STARTDT$28 = 
        new javax.xml.namespace.QName("", "StartDt");
    private static final javax.xml.namespace.QName ORGLIMITREF$30 = 
        new javax.xml.namespace.QName("", "OrgLimitRef");
    private static final javax.xml.namespace.QName LIMITREF$32 = 
        new javax.xml.namespace.QName("", "LimitRef");
    private static final javax.xml.namespace.QName LOANSUBTYPE$34 = 
        new javax.xml.namespace.QName("", "LoanSubtype");
    
    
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
     * Gets the "PastDueIdent" element
     */
    public java.lang.String getPastDueIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PASTDUEIDENT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PastDueIdent" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetPastDueIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(PASTDUEIDENT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "PastDueIdent" element
     */
    public boolean isSetPastDueIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PASTDUEIDENT$2) != 0;
        }
    }
    
    /**
     * Sets the "PastDueIdent" element
     */
    public void setPastDueIdent(java.lang.String pastDueIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PASTDUEIDENT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PASTDUEIDENT$2);
            }
            target.setStringValue(pastDueIdent);
        }
    }
    
    /**
     * Sets (as xml) the "PastDueIdent" element
     */
    public void xsetPastDueIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type pastDueIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(PASTDUEIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(PASTDUEIDENT$2);
            }
            target.set(pastDueIdent);
        }
    }
    
    /**
     * Unsets the "PastDueIdent" element
     */
    public void unsetPastDueIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PASTDUEIDENT$2, 0);
        }
    }
    
    /**
     * Gets the "Currency" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType getCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType)get_store().find_element_user(CURRENCY$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Currency" element
     */
    public boolean isSetCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURRENCY$4) != 0;
        }
    }
    
    /**
     * Sets the "Currency" element
     */
    public void setCurrency(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType currency)
    {
        generatedSetterHelperImpl(currency, CURRENCY$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Currency" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType addNewCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType)get_store().add_element_user(CURRENCY$4);
            return target;
        }
    }
    
    /**
     * Unsets the "Currency" element
     */
    public void unsetCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURRENCY$4, 0);
        }
    }
    
    /**
     * Gets the "Category" element
     */
    public java.lang.String getCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CATEGORY$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Category" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC5Type xgetCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC5Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC5Type)get_store().find_element_user(CATEGORY$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "Category" element
     */
    public boolean isSetCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CATEGORY$6) != 0;
        }
    }
    
    /**
     * Sets the "Category" element
     */
    public void setCategory(java.lang.String category)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CATEGORY$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CATEGORY$6);
            }
            target.setStringValue(category);
        }
    }
    
    /**
     * Sets (as xml) the "Category" element
     */
    public void xsetCategory(com.cibeg.www.esb.common.v5_5.simpletypes.NC5Type category)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC5Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC5Type)get_store().find_element_user(CATEGORY$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC5Type)get_store().add_element_user(CATEGORY$6);
            }
            target.set(category);
        }
    }
    
    /**
     * Unsets the "Category" element
     */
    public void unsetCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CATEGORY$6, 0);
        }
    }
    
    /**
     * Gets the "Status" element
     */
    public java.lang.String getStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUS$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Status" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type xgetStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().find_element_user(STATUS$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "Status" element
     */
    public boolean isSetStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATUS$8) != 0;
        }
    }
    
    /**
     * Sets the "Status" element
     */
    public void setStatus(java.lang.String status)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUS$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STATUS$8);
            }
            target.setStringValue(status);
        }
    }
    
    /**
     * Sets (as xml) the "Status" element
     */
    public void xsetStatus(com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type status)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().find_element_user(STATUS$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type)get_store().add_element_user(STATUS$8);
            }
            target.set(status);
        }
    }
    
    /**
     * Unsets the "Status" element
     */
    public void unsetStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATUS$8, 0);
        }
    }
    
    /**
     * Gets array of all "TotalOverDueList" elements
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.OverDuePaymentType[] getTotalOverDueListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(TOTALOVERDUELIST$10, targetList);
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.OverDuePaymentType[] result = new com.cibeg.www.esb.financial.services.v5_5.positionkeeping.OverDuePaymentType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "TotalOverDueList" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.OverDuePaymentType getTotalOverDueListArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.OverDuePaymentType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.OverDuePaymentType)get_store().find_element_user(TOTALOVERDUELIST$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "TotalOverDueList" element
     */
    public int sizeOfTotalOverDueListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOTALOVERDUELIST$10);
        }
    }
    
    /**
     * Sets array of all "TotalOverDueList" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setTotalOverDueListArray(com.cibeg.www.esb.financial.services.v5_5.positionkeeping.OverDuePaymentType[] totalOverDueListArray)
    {
        check_orphaned();
        arraySetterHelper(totalOverDueListArray, TOTALOVERDUELIST$10);
    }
    
    /**
     * Sets ith "TotalOverDueList" element
     */
    public void setTotalOverDueListArray(int i, com.cibeg.www.esb.financial.services.v5_5.positionkeeping.OverDuePaymentType totalOverDueList)
    {
        generatedSetterHelperImpl(totalOverDueList, TOTALOVERDUELIST$10, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "TotalOverDueList" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.OverDuePaymentType insertNewTotalOverDueList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.OverDuePaymentType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.OverDuePaymentType)get_store().insert_element_user(TOTALOVERDUELIST$10, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "TotalOverDueList" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.OverDuePaymentType addNewTotalOverDueList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.OverDuePaymentType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.OverDuePaymentType)get_store().add_element_user(TOTALOVERDUELIST$10);
            return target;
        }
    }
    
    /**
     * Removes the ith "TotalOverDueList" element
     */
    public void removeTotalOverDueList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOTALOVERDUELIST$10, i);
        }
    }
    
    /**
     * Gets array of all "Payment" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType[] getPaymentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PAYMENT$12, targetList);
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType[] result = new com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Payment" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType getPaymentArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType)get_store().find_element_user(PAYMENT$12, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Payment" element
     */
    public int sizeOfPaymentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PAYMENT$12);
        }
    }
    
    /**
     * Sets array of all "Payment" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setPaymentArray(com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType[] paymentArray)
    {
        check_orphaned();
        arraySetterHelper(paymentArray, PAYMENT$12);
    }
    
    /**
     * Sets ith "Payment" element
     */
    public void setPaymentArray(int i, com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType payment)
    {
        generatedSetterHelperImpl(payment, PAYMENT$12, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Payment" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType insertNewPayment(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType)get_store().insert_element_user(PAYMENT$12, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Payment" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType addNewPayment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType)get_store().add_element_user(PAYMENT$12);
            return target;
        }
    }
    
    /**
     * Removes the ith "Payment" element
     */
    public void removePayment(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PAYMENT$12, i);
        }
    }
    
    /**
     * Gets the "PenaltyRate" element
     */
    public java.math.BigDecimal getPenaltyRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PENALTYRATE$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "PenaltyRate" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.ND186Type xgetPenaltyRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND186Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND186Type)get_store().find_element_user(PENALTYRATE$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "PenaltyRate" element
     */
    public boolean isSetPenaltyRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PENALTYRATE$14) != 0;
        }
    }
    
    /**
     * Sets the "PenaltyRate" element
     */
    public void setPenaltyRate(java.math.BigDecimal penaltyRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PENALTYRATE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PENALTYRATE$14);
            }
            target.setBigDecimalValue(penaltyRate);
        }
    }
    
    /**
     * Sets (as xml) the "PenaltyRate" element
     */
    public void xsetPenaltyRate(com.cibeg.www.esb.common.v5_5.simpletypes.ND186Type penaltyRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND186Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND186Type)get_store().find_element_user(PENALTYRATE$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND186Type)get_store().add_element_user(PENALTYRATE$14);
            }
            target.set(penaltyRate);
        }
    }
    
    /**
     * Unsets the "PenaltyRate" element
     */
    public void unsetPenaltyRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PENALTYRATE$14, 0);
        }
    }
    
    /**
     * Gets the "RepayAcct" element
     */
    public java.lang.String getRepayAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPAYACCT$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RepayAcct" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType xgetRepayAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType)get_store().find_element_user(REPAYACCT$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "RepayAcct" element
     */
    public boolean isSetRepayAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REPAYACCT$16) != 0;
        }
    }
    
    /**
     * Sets the "RepayAcct" element
     */
    public void setRepayAcct(java.lang.String repayAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPAYACCT$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REPAYACCT$16);
            }
            target.setStringValue(repayAcct);
        }
    }
    
    /**
     * Sets (as xml) the "RepayAcct" element
     */
    public void xsetRepayAcct(com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType repayAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType)get_store().find_element_user(REPAYACCT$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType)get_store().add_element_user(REPAYACCT$16);
            }
            target.set(repayAcct);
        }
    }
    
    /**
     * Unsets the "RepayAcct" element
     */
    public void unsetRepayAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REPAYACCT$16, 0);
        }
    }
    
    /**
     * Gets the "LimitAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getLimitAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(LIMITAMT$18, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LimitAmt" element
     */
    public boolean isSetLimitAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LIMITAMT$18) != 0;
        }
    }
    
    /**
     * Sets the "LimitAmt" element
     */
    public void setLimitAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType limitAmt)
    {
        generatedSetterHelperImpl(limitAmt, LIMITAMT$18, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LimitAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewLimitAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(LIMITAMT$18);
            return target;
        }
    }
    
    /**
     * Unsets the "LimitAmt" element
     */
    public void unsetLimitAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LIMITAMT$18, 0);
        }
    }
    
    /**
     * Gets the "FinDueDt" element
     */
    public java.util.Calendar getFinDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FINDUEDT$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "FinDueDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetFinDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(FINDUEDT$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "FinDueDt" element
     */
    public boolean isSetFinDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FINDUEDT$20) != 0;
        }
    }
    
    /**
     * Sets the "FinDueDt" element
     */
    public void setFinDueDt(java.util.Calendar finDueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FINDUEDT$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FINDUEDT$20);
            }
            target.setCalendarValue(finDueDt);
        }
    }
    
    /**
     * Sets (as xml) the "FinDueDt" element
     */
    public void xsetFinDueDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType finDueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(FINDUEDT$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(FINDUEDT$20);
            }
            target.set(finDueDt);
        }
    }
    
    /**
     * Unsets the "FinDueDt" element
     */
    public void unsetFinDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FINDUEDT$20, 0);
        }
    }
    
    /**
     * Gets the "RepayAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getRepayAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(REPAYAMT$22, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RepayAmt" element
     */
    public boolean isSetRepayAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REPAYAMT$22) != 0;
        }
    }
    
    /**
     * Sets the "RepayAmt" element
     */
    public void setRepayAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType repayAmt)
    {
        generatedSetterHelperImpl(repayAmt, REPAYAMT$22, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RepayAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewRepayAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(REPAYAMT$22);
            return target;
        }
    }
    
    /**
     * Unsets the "RepayAmt" element
     */
    public void unsetRepayAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REPAYAMT$22, 0);
        }
    }
    
    /**
     * Gets the "OverDueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getOverDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(OVERDUEAMT$24, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OverDueAmt" element
     */
    public boolean isSetOverDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVERDUEAMT$24) != 0;
        }
    }
    
    /**
     * Sets the "OverDueAmt" element
     */
    public void setOverDueAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType overDueAmt)
    {
        generatedSetterHelperImpl(overDueAmt, OVERDUEAMT$24, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "OverDueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewOverDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(OVERDUEAMT$24);
            return target;
        }
    }
    
    /**
     * Unsets the "OverDueAmt" element
     */
    public void unsetOverDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVERDUEAMT$24, 0);
        }
    }
    
    /**
     * Gets the "OverDueTax" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getOverDueTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(OVERDUETAX$26, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OverDueTax" element
     */
    public boolean isSetOverDueTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVERDUETAX$26) != 0;
        }
    }
    
    /**
     * Sets the "OverDueTax" element
     */
    public void setOverDueTax(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType overDueTax)
    {
        generatedSetterHelperImpl(overDueTax, OVERDUETAX$26, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "OverDueTax" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewOverDueTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(OVERDUETAX$26);
            return target;
        }
    }
    
    /**
     * Unsets the "OverDueTax" element
     */
    public void unsetOverDueTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVERDUETAX$26, 0);
        }
    }
    
    /**
     * Gets the "StartDt" element
     */
    public java.util.Calendar getStartDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STARTDT$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "StartDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetStartDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(STARTDT$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "StartDt" element
     */
    public boolean isSetStartDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STARTDT$28) != 0;
        }
    }
    
    /**
     * Sets the "StartDt" element
     */
    public void setStartDt(java.util.Calendar startDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STARTDT$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STARTDT$28);
            }
            target.setCalendarValue(startDt);
        }
    }
    
    /**
     * Sets (as xml) the "StartDt" element
     */
    public void xsetStartDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType startDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(STARTDT$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(STARTDT$28);
            }
            target.set(startDt);
        }
    }
    
    /**
     * Unsets the "StartDt" element
     */
    public void unsetStartDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STARTDT$28, 0);
        }
    }
    
    /**
     * Gets the "OrgLimitRef" element
     */
    public java.lang.String getOrgLimitRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORGLIMITREF$30, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OrgLimitRef" element
     */
    public org.apache.xmlbeans.XmlString xgetOrgLimitRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ORGLIMITREF$30, 0);
            return target;
        }
    }
    
    /**
     * True if has "OrgLimitRef" element
     */
    public boolean isSetOrgLimitRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORGLIMITREF$30) != 0;
        }
    }
    
    /**
     * Sets the "OrgLimitRef" element
     */
    public void setOrgLimitRef(java.lang.String orgLimitRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORGLIMITREF$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORGLIMITREF$30);
            }
            target.setStringValue(orgLimitRef);
        }
    }
    
    /**
     * Sets (as xml) the "OrgLimitRef" element
     */
    public void xsetOrgLimitRef(org.apache.xmlbeans.XmlString orgLimitRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ORGLIMITREF$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ORGLIMITREF$30);
            }
            target.set(orgLimitRef);
        }
    }
    
    /**
     * Unsets the "OrgLimitRef" element
     */
    public void unsetOrgLimitRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORGLIMITREF$30, 0);
        }
    }
    
    /**
     * Gets the "LimitRef" element
     */
    public java.lang.String getLimitRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIMITREF$32, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LimitRef" element
     */
    public org.apache.xmlbeans.XmlString xgetLimitRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LIMITREF$32, 0);
            return target;
        }
    }
    
    /**
     * True if has "LimitRef" element
     */
    public boolean isSetLimitRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LIMITREF$32) != 0;
        }
    }
    
    /**
     * Sets the "LimitRef" element
     */
    public void setLimitRef(java.lang.String limitRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LIMITREF$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LIMITREF$32);
            }
            target.setStringValue(limitRef);
        }
    }
    
    /**
     * Sets (as xml) the "LimitRef" element
     */
    public void xsetLimitRef(org.apache.xmlbeans.XmlString limitRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LIMITREF$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LIMITREF$32);
            }
            target.set(limitRef);
        }
    }
    
    /**
     * Unsets the "LimitRef" element
     */
    public void unsetLimitRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LIMITREF$32, 0);
        }
    }
    
    /**
     * Gets the "LoanSubtype" element
     */
    public java.lang.String getLoanSubtype()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANSUBTYPE$34, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LoanSubtype" element
     */
    public org.apache.xmlbeans.XmlString xgetLoanSubtype()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LOANSUBTYPE$34, 0);
            return target;
        }
    }
    
    /**
     * True if has "LoanSubtype" element
     */
    public boolean isSetLoanSubtype()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANSUBTYPE$34) != 0;
        }
    }
    
    /**
     * Sets the "LoanSubtype" element
     */
    public void setLoanSubtype(java.lang.String loanSubtype)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANSUBTYPE$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANSUBTYPE$34);
            }
            target.setStringValue(loanSubtype);
        }
    }
    
    /**
     * Sets (as xml) the "LoanSubtype" element
     */
    public void xsetLoanSubtype(org.apache.xmlbeans.XmlString loanSubtype)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LOANSUBTYPE$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LOANSUBTYPE$34);
            }
            target.set(loanSubtype);
        }
    }
    
    /**
     * Unsets the "LoanSubtype" element
     */
    public void unsetLoanSubtype()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANSUBTYPE$34, 0);
        }
    }
}
