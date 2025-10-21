/*
 * XML Type:  RetrieveCustomerCreditRatingMeasurementResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.creditrating.impl;
/**
 * An XML RetrieveCustomerCreditRatingMeasurementResponseType(@http://www.cibeg.com/esb/financial/objects/v7.0/creditrating).
 *
 * This is a complex type.
 */
public class RetrieveCustomerCreditRatingMeasurementResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.creditrating.RetrieveCustomerCreditRatingMeasurementResponseType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveCustomerCreditRatingMeasurementResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName REQTICKETID$0 = 
        new javax.xml.namespace.QName("", "ReqTicketId");
    private static final javax.xml.namespace.QName REPORDERDT$2 = 
        new javax.xml.namespace.QName("", "RepOrderDt");
    private static final javax.xml.namespace.QName MATCHEDRECORDS$4 = 
        new javax.xml.namespace.QName("", "MatchedRecords");
    private static final javax.xml.namespace.QName SEARCHDETAILS$6 = 
        new javax.xml.namespace.QName("", "SearchDetails");
    private static final javax.xml.namespace.QName CUSTOMERDETAILS$8 = 
        new javax.xml.namespace.QName("", "CustomerDetails");
    private static final javax.xml.namespace.QName INQDETAILS$10 = 
        new javax.xml.namespace.QName("", "InqDetails");
    private static final javax.xml.namespace.QName CUSTOMERCREDITSUMMARY$12 = 
        new javax.xml.namespace.QName("", "CustomerCreditSummary");
    private static final javax.xml.namespace.QName CUSTOMERCREDITFACILITYLIST$14 = 
        new javax.xml.namespace.QName("", "CustomerCreditFacilityList");
    private static final javax.xml.namespace.QName CUSTOMERCLOSEDACCOUNTSLIST$16 = 
        new javax.xml.namespace.QName("", "CustomerClosedAccountsList");
    private static final javax.xml.namespace.QName CUSTOMERFACILITYSUMMARYLIST$18 = 
        new javax.xml.namespace.QName("", "CustomerFacilitySummaryList");
    private static final javax.xml.namespace.QName CUSTOMERNEGATIVELIST$20 = 
        new javax.xml.namespace.QName("", "CustomerNegativeList");
    private static final javax.xml.namespace.QName CUSTOMERLEGALACTIONLIST$22 = 
        new javax.xml.namespace.QName("", "CustomerLegalActionList");
    
    
    /**
     * Gets the "ReqTicketId" element
     */
    public java.lang.String getReqTicketId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REQTICKETID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReqTicketId" element
     */
    public org.apache.xmlbeans.XmlString xgetReqTicketId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REQTICKETID$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "ReqTicketId" element
     */
    public boolean isSetReqTicketId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REQTICKETID$0) != 0;
        }
    }
    
    /**
     * Sets the "ReqTicketId" element
     */
    public void setReqTicketId(java.lang.String reqTicketId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REQTICKETID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REQTICKETID$0);
            }
            target.setStringValue(reqTicketId);
        }
    }
    
    /**
     * Sets (as xml) the "ReqTicketId" element
     */
    public void xsetReqTicketId(org.apache.xmlbeans.XmlString reqTicketId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REQTICKETID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REQTICKETID$0);
            }
            target.set(reqTicketId);
        }
    }
    
    /**
     * Unsets the "ReqTicketId" element
     */
    public void unsetReqTicketId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REQTICKETID$0, 0);
        }
    }
    
    /**
     * Gets the "RepOrderDt" element
     */
    public java.lang.String getRepOrderDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPORDERDT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RepOrderDt" element
     */
    public org.apache.xmlbeans.XmlString xgetRepOrderDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REPORDERDT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "RepOrderDt" element
     */
    public boolean isSetRepOrderDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REPORDERDT$2) != 0;
        }
    }
    
    /**
     * Sets the "RepOrderDt" element
     */
    public void setRepOrderDt(java.lang.String repOrderDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPORDERDT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REPORDERDT$2);
            }
            target.setStringValue(repOrderDt);
        }
    }
    
    /**
     * Sets (as xml) the "RepOrderDt" element
     */
    public void xsetRepOrderDt(org.apache.xmlbeans.XmlString repOrderDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REPORDERDT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REPORDERDT$2);
            }
            target.set(repOrderDt);
        }
    }
    
    /**
     * Unsets the "RepOrderDt" element
     */
    public void unsetRepOrderDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REPORDERDT$2, 0);
        }
    }
    
    /**
     * Gets the "MatchedRecords" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.MatchedRecordsType getMatchedRecords()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.MatchedRecordsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.MatchedRecordsType)get_store().find_element_user(MATCHEDRECORDS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MatchedRecords" element
     */
    public boolean isSetMatchedRecords()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MATCHEDRECORDS$4) != 0;
        }
    }
    
    /**
     * Sets the "MatchedRecords" element
     */
    public void setMatchedRecords(com.cibeg.www.esb.financial.objects.v7_0.creditrating.MatchedRecordsType matchedRecords)
    {
        generatedSetterHelperImpl(matchedRecords, MATCHEDRECORDS$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "MatchedRecords" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.MatchedRecordsType addNewMatchedRecords()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.MatchedRecordsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.MatchedRecordsType)get_store().add_element_user(MATCHEDRECORDS$4);
            return target;
        }
    }
    
    /**
     * Unsets the "MatchedRecords" element
     */
    public void unsetMatchedRecords()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MATCHEDRECORDS$4, 0);
        }
    }
    
    /**
     * Gets the "SearchDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.SearchDetailsType getSearchDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.SearchDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.SearchDetailsType)get_store().find_element_user(SEARCHDETAILS$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SearchDetails" element
     */
    public boolean isSetSearchDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SEARCHDETAILS$6) != 0;
        }
    }
    
    /**
     * Sets the "SearchDetails" element
     */
    public void setSearchDetails(com.cibeg.www.esb.financial.objects.v7_0.creditrating.SearchDetailsType searchDetails)
    {
        generatedSetterHelperImpl(searchDetails, SEARCHDETAILS$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "SearchDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.SearchDetailsType addNewSearchDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.SearchDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.SearchDetailsType)get_store().add_element_user(SEARCHDETAILS$6);
            return target;
        }
    }
    
    /**
     * Unsets the "SearchDetails" element
     */
    public void unsetSearchDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SEARCHDETAILS$6, 0);
        }
    }
    
    /**
     * Gets the "CustomerDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerDetailsType getCustomerDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerDetailsType)get_store().find_element_user(CUSTOMERDETAILS$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CustomerDetails" element
     */
    public boolean isSetCustomerDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CUSTOMERDETAILS$8) != 0;
        }
    }
    
    /**
     * Sets the "CustomerDetails" element
     */
    public void setCustomerDetails(com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerDetailsType customerDetails)
    {
        generatedSetterHelperImpl(customerDetails, CUSTOMERDETAILS$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CustomerDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerDetailsType addNewCustomerDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerDetailsType)get_store().add_element_user(CUSTOMERDETAILS$8);
            return target;
        }
    }
    
    /**
     * Unsets the "CustomerDetails" element
     */
    public void unsetCustomerDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CUSTOMERDETAILS$8, 0);
        }
    }
    
    /**
     * Gets the "InqDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.InqDetailsListType getInqDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.InqDetailsListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.InqDetailsListType)get_store().find_element_user(INQDETAILS$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "InqDetails" element
     */
    public boolean isSetInqDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INQDETAILS$10) != 0;
        }
    }
    
    /**
     * Sets the "InqDetails" element
     */
    public void setInqDetails(com.cibeg.www.esb.financial.objects.v7_0.creditrating.InqDetailsListType inqDetails)
    {
        generatedSetterHelperImpl(inqDetails, INQDETAILS$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "InqDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.InqDetailsListType addNewInqDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.InqDetailsListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.InqDetailsListType)get_store().add_element_user(INQDETAILS$10);
            return target;
        }
    }
    
    /**
     * Unsets the "InqDetails" element
     */
    public void unsetInqDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INQDETAILS$10, 0);
        }
    }
    
    /**
     * Gets the "CustomerCreditSummary" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditSummaryType getCustomerCreditSummary()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditSummaryType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditSummaryType)get_store().find_element_user(CUSTOMERCREDITSUMMARY$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CustomerCreditSummary" element
     */
    public boolean isSetCustomerCreditSummary()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CUSTOMERCREDITSUMMARY$12) != 0;
        }
    }
    
    /**
     * Sets the "CustomerCreditSummary" element
     */
    public void setCustomerCreditSummary(com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditSummaryType customerCreditSummary)
    {
        generatedSetterHelperImpl(customerCreditSummary, CUSTOMERCREDITSUMMARY$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CustomerCreditSummary" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditSummaryType addNewCustomerCreditSummary()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditSummaryType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditSummaryType)get_store().add_element_user(CUSTOMERCREDITSUMMARY$12);
            return target;
        }
    }
    
    /**
     * Unsets the "CustomerCreditSummary" element
     */
    public void unsetCustomerCreditSummary()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CUSTOMERCREDITSUMMARY$12, 0);
        }
    }
    
    /**
     * Gets the "CustomerCreditFacilityList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CreditDetailsListType getCustomerCreditFacilityList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CreditDetailsListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CreditDetailsListType)get_store().find_element_user(CUSTOMERCREDITFACILITYLIST$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CustomerCreditFacilityList" element
     */
    public boolean isSetCustomerCreditFacilityList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CUSTOMERCREDITFACILITYLIST$14) != 0;
        }
    }
    
    /**
     * Sets the "CustomerCreditFacilityList" element
     */
    public void setCustomerCreditFacilityList(com.cibeg.www.esb.financial.objects.v7_0.creditrating.CreditDetailsListType customerCreditFacilityList)
    {
        generatedSetterHelperImpl(customerCreditFacilityList, CUSTOMERCREDITFACILITYLIST$14, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CustomerCreditFacilityList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CreditDetailsListType addNewCustomerCreditFacilityList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CreditDetailsListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CreditDetailsListType)get_store().add_element_user(CUSTOMERCREDITFACILITYLIST$14);
            return target;
        }
    }
    
    /**
     * Unsets the "CustomerCreditFacilityList" element
     */
    public void unsetCustomerCreditFacilityList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CUSTOMERCREDITFACILITYLIST$14, 0);
        }
    }
    
    /**
     * Gets the "CustomerClosedAccountsList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerClosedAccountsListType getCustomerClosedAccountsList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerClosedAccountsListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerClosedAccountsListType)get_store().find_element_user(CUSTOMERCLOSEDACCOUNTSLIST$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CustomerClosedAccountsList" element
     */
    public boolean isSetCustomerClosedAccountsList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CUSTOMERCLOSEDACCOUNTSLIST$16) != 0;
        }
    }
    
    /**
     * Sets the "CustomerClosedAccountsList" element
     */
    public void setCustomerClosedAccountsList(com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerClosedAccountsListType customerClosedAccountsList)
    {
        generatedSetterHelperImpl(customerClosedAccountsList, CUSTOMERCLOSEDACCOUNTSLIST$16, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CustomerClosedAccountsList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerClosedAccountsListType addNewCustomerClosedAccountsList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerClosedAccountsListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerClosedAccountsListType)get_store().add_element_user(CUSTOMERCLOSEDACCOUNTSLIST$16);
            return target;
        }
    }
    
    /**
     * Unsets the "CustomerClosedAccountsList" element
     */
    public void unsetCustomerClosedAccountsList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CUSTOMERCLOSEDACCOUNTSLIST$16, 0);
        }
    }
    
    /**
     * Gets the "CustomerFacilitySummaryList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerFacilitySummaryList getCustomerFacilitySummaryList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerFacilitySummaryList target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerFacilitySummaryList)get_store().find_element_user(CUSTOMERFACILITYSUMMARYLIST$18, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CustomerFacilitySummaryList" element
     */
    public boolean isSetCustomerFacilitySummaryList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CUSTOMERFACILITYSUMMARYLIST$18) != 0;
        }
    }
    
    /**
     * Sets the "CustomerFacilitySummaryList" element
     */
    public void setCustomerFacilitySummaryList(com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerFacilitySummaryList customerFacilitySummaryList)
    {
        generatedSetterHelperImpl(customerFacilitySummaryList, CUSTOMERFACILITYSUMMARYLIST$18, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CustomerFacilitySummaryList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerFacilitySummaryList addNewCustomerFacilitySummaryList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerFacilitySummaryList target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerFacilitySummaryList)get_store().add_element_user(CUSTOMERFACILITYSUMMARYLIST$18);
            return target;
        }
    }
    
    /**
     * Unsets the "CustomerFacilitySummaryList" element
     */
    public void unsetCustomerFacilitySummaryList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CUSTOMERFACILITYSUMMARYLIST$18, 0);
        }
    }
    
    /**
     * Gets the "CustomerNegativeList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerNegativeListType getCustomerNegativeList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerNegativeListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerNegativeListType)get_store().find_element_user(CUSTOMERNEGATIVELIST$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CustomerNegativeList" element
     */
    public boolean isSetCustomerNegativeList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CUSTOMERNEGATIVELIST$20) != 0;
        }
    }
    
    /**
     * Sets the "CustomerNegativeList" element
     */
    public void setCustomerNegativeList(com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerNegativeListType customerNegativeList)
    {
        generatedSetterHelperImpl(customerNegativeList, CUSTOMERNEGATIVELIST$20, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CustomerNegativeList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerNegativeListType addNewCustomerNegativeList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerNegativeListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerNegativeListType)get_store().add_element_user(CUSTOMERNEGATIVELIST$20);
            return target;
        }
    }
    
    /**
     * Unsets the "CustomerNegativeList" element
     */
    public void unsetCustomerNegativeList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CUSTOMERNEGATIVELIST$20, 0);
        }
    }
    
    /**
     * Gets the "CustomerLegalActionList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionListType getCustomerLegalActionList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionListType)get_store().find_element_user(CUSTOMERLEGALACTIONLIST$22, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CustomerLegalActionList" element
     */
    public boolean isSetCustomerLegalActionList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CUSTOMERLEGALACTIONLIST$22) != 0;
        }
    }
    
    /**
     * Sets the "CustomerLegalActionList" element
     */
    public void setCustomerLegalActionList(com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionListType customerLegalActionList)
    {
        generatedSetterHelperImpl(customerLegalActionList, CUSTOMERLEGALACTIONLIST$22, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CustomerLegalActionList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionListType addNewCustomerLegalActionList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionListType)get_store().add_element_user(CUSTOMERLEGALACTIONLIST$22);
            return target;
        }
    }
    
    /**
     * Unsets the "CustomerLegalActionList" element
     */
    public void unsetCustomerLegalActionList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CUSTOMERLEGALACTIONLIST$22, 0);
        }
    }
}
