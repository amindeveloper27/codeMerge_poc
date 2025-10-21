/*
 * XML Type:  AcctStmtDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * An XML AcctStmtDetailsType(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping).
 *
 * This is a complex type.
 */
public class AcctStmtDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType
{
    private static final long serialVersionUID = 1L;
    
    public AcctStmtDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRNID$0 = 
        new javax.xml.namespace.QName("", "TrnId");
    private static final javax.xml.namespace.QName ACCTNUM$2 = 
        new javax.xml.namespace.QName("", "AcctNum");
    private static final javax.xml.namespace.QName PARTYIDENT$4 = 
        new javax.xml.namespace.QName("", "PartyIdent");
    private static final javax.xml.namespace.QName TRNCURAMT$6 = 
        new javax.xml.namespace.QName("", "TrnCurAmt");
    private static final javax.xml.namespace.QName EXPOSUREDT$8 = 
        new javax.xml.namespace.QName("", "ExposureDt");
    private static final javax.xml.namespace.QName VALUEDT$10 = 
        new javax.xml.namespace.QName("", "ValueDt");
    private static final javax.xml.namespace.QName BOOKINGDT$12 = 
        new javax.xml.namespace.QName("", "BookingDt");
    private static final javax.xml.namespace.QName PROCESSDT$14 = 
        new javax.xml.namespace.QName("", "ProcessDt");
    private static final javax.xml.namespace.QName STATEMENTNO$16 = 
        new javax.xml.namespace.QName("", "StatementNo");
    private static final javax.xml.namespace.QName TRNCODE$18 = 
        new javax.xml.namespace.QName("", "TrnCode");
    private static final javax.xml.namespace.QName BRANCH$20 = 
        new javax.xml.namespace.QName("", "Branch");
    private static final javax.xml.namespace.QName DEPARTMENT$22 = 
        new javax.xml.namespace.QName("", "Department");
    private static final javax.xml.namespace.QName OFFICER$24 = 
        new javax.xml.namespace.QName("", "Officer");
    private static final javax.xml.namespace.QName CATEGORY$26 = 
        new javax.xml.namespace.QName("", "Category");
    private static final javax.xml.namespace.QName POSITIONTYPE$28 = 
        new javax.xml.namespace.QName("", "PositionType");
    private static final javax.xml.namespace.QName OURREFERENCE$30 = 
        new javax.xml.namespace.QName("", "OurReference");
    private static final javax.xml.namespace.QName CCYMARKET$32 = 
        new javax.xml.namespace.QName("", "CCYMarket");
    private static final javax.xml.namespace.QName ORGCCYMARKET$34 = 
        new javax.xml.namespace.QName("", "OrgCCYMarket");
    private static final javax.xml.namespace.QName SYSTEMID$36 = 
        new javax.xml.namespace.QName("", "SystemId");
    private static final javax.xml.namespace.QName OVERRIDE$38 = 
        new javax.xml.namespace.QName("", "Override");
    private static final javax.xml.namespace.QName CRFTYPE$40 = 
        new javax.xml.namespace.QName("", "CRFType");
    private static final javax.xml.namespace.QName CONSOLKEY$42 = 
        new javax.xml.namespace.QName("", "ConsolKey");
    private static final javax.xml.namespace.QName TDGLDETAILS$44 = 
        new javax.xml.namespace.QName("", "TDGLDetails");
    private static final javax.xml.namespace.QName POSTINGTYPE$46 = 
        new javax.xml.namespace.QName("", "PostingType");
    private static final javax.xml.namespace.QName NETPARAM$48 = 
        new javax.xml.namespace.QName("", "NetParam");
    private static final javax.xml.namespace.QName NARRATIVE$50 = 
        new javax.xml.namespace.QName("", "Narrative");
    
    
    /**
     * Gets the "TrnId" element
     */
    public java.lang.String getTrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnId" element
     */
    public org.apache.xmlbeans.XmlString xgetTrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRNID$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrnId" element
     */
    public boolean isSetTrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNID$0) != 0;
        }
    }
    
    /**
     * Sets the "TrnId" element
     */
    public void setTrnId(java.lang.String trnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNID$0);
            }
            target.setStringValue(trnId);
        }
    }
    
    /**
     * Sets (as xml) the "TrnId" element
     */
    public void xsetTrnId(org.apache.xmlbeans.XmlString trnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRNID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TRNID$0);
            }
            target.set(trnId);
        }
    }
    
    /**
     * Unsets the "TrnId" element
     */
    public void unsetTrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNID$0, 0);
        }
    }
    
    /**
     * Gets the "AcctNum" element
     */
    public java.lang.String getAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctNum" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctNum" element
     */
    public boolean isSetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTNUM$2) != 0;
        }
    }
    
    /**
     * Sets the "AcctNum" element
     */
    public void setAcctNum(java.lang.String acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTNUM$2);
            }
            target.setStringValue(acctNum);
        }
    }
    
    /**
     * Sets (as xml) the "AcctNum" element
     */
    public void xsetAcctNum(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(ACCTNUM$2);
            }
            target.set(acctNum);
        }
    }
    
    /**
     * Unsets the "AcctNum" element
     */
    public void unsetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTNUM$2, 0);
        }
    }
    
    /**
     * Gets the "PartyIdent" element
     */
    public java.lang.String getPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$4, 0);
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
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$4, 0);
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
            return get_store().count_elements(PARTYIDENT$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYIDENT$4);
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
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(PARTYIDENT$4);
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
            get_store().remove_element(PARTYIDENT$4, 0);
        }
    }
    
    /**
     * Gets array of all "TrnCurAmt" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType[] getTrnCurAmtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(TRNCURAMT$6, targetList);
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType[] result = new com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "TrnCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getTrnCurAmtArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(TRNCURAMT$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "TrnCurAmt" element
     */
    public int sizeOfTrnCurAmtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNCURAMT$6);
        }
    }
    
    /**
     * Sets array of all "TrnCurAmt" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setTrnCurAmtArray(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType[] trnCurAmtArray)
    {
        check_orphaned();
        arraySetterHelper(trnCurAmtArray, TRNCURAMT$6);
    }
    
    /**
     * Sets ith "TrnCurAmt" element
     */
    public void setTrnCurAmtArray(int i, com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType trnCurAmt)
    {
        generatedSetterHelperImpl(trnCurAmt, TRNCURAMT$6, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "TrnCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType insertNewTrnCurAmt(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().insert_element_user(TRNCURAMT$6, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "TrnCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewTrnCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(TRNCURAMT$6);
            return target;
        }
    }
    
    /**
     * Removes the ith "TrnCurAmt" element
     */
    public void removeTrnCurAmt(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNCURAMT$6, i);
        }
    }
    
    /**
     * Gets the "ExposureDt" element
     */
    public java.util.Calendar getExposureDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPOSUREDT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ExposureDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetExposureDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(EXPOSUREDT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "ExposureDt" element
     */
    public boolean isSetExposureDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EXPOSUREDT$8) != 0;
        }
    }
    
    /**
     * Sets the "ExposureDt" element
     */
    public void setExposureDt(java.util.Calendar exposureDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPOSUREDT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPOSUREDT$8);
            }
            target.setCalendarValue(exposureDt);
        }
    }
    
    /**
     * Sets (as xml) the "ExposureDt" element
     */
    public void xsetExposureDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType exposureDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(EXPOSUREDT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(EXPOSUREDT$8);
            }
            target.set(exposureDt);
        }
    }
    
    /**
     * Unsets the "ExposureDt" element
     */
    public void unsetExposureDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EXPOSUREDT$8, 0);
        }
    }
    
    /**
     * Gets the "ValueDt" element
     */
    public java.util.Calendar getValueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ValueDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetValueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(VALUEDT$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "ValueDt" element
     */
    public boolean isSetValueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(VALUEDT$10) != 0;
        }
    }
    
    /**
     * Sets the "ValueDt" element
     */
    public void setValueDt(java.util.Calendar valueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VALUEDT$10);
            }
            target.setCalendarValue(valueDt);
        }
    }
    
    /**
     * Sets (as xml) the "ValueDt" element
     */
    public void xsetValueDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType valueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(VALUEDT$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(VALUEDT$10);
            }
            target.set(valueDt);
        }
    }
    
    /**
     * Unsets the "ValueDt" element
     */
    public void unsetValueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(VALUEDT$10, 0);
        }
    }
    
    /**
     * Gets the "BookingDt" element
     */
    public java.util.Calendar getBookingDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BOOKINGDT$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "BookingDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetBookingDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(BOOKINGDT$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "BookingDt" element
     */
    public boolean isSetBookingDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BOOKINGDT$12) != 0;
        }
    }
    
    /**
     * Sets the "BookingDt" element
     */
    public void setBookingDt(java.util.Calendar bookingDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BOOKINGDT$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BOOKINGDT$12);
            }
            target.setCalendarValue(bookingDt);
        }
    }
    
    /**
     * Sets (as xml) the "BookingDt" element
     */
    public void xsetBookingDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType bookingDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(BOOKINGDT$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(BOOKINGDT$12);
            }
            target.set(bookingDt);
        }
    }
    
    /**
     * Unsets the "BookingDt" element
     */
    public void unsetBookingDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BOOKINGDT$12, 0);
        }
    }
    
    /**
     * Gets the "ProcessDt" element
     */
    public java.util.Calendar getProcessDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSDT$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProcessDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetProcessDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(PROCESSDT$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "ProcessDt" element
     */
    public boolean isSetProcessDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PROCESSDT$14) != 0;
        }
    }
    
    /**
     * Sets the "ProcessDt" element
     */
    public void setProcessDt(java.util.Calendar processDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSDT$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROCESSDT$14);
            }
            target.setCalendarValue(processDt);
        }
    }
    
    /**
     * Sets (as xml) the "ProcessDt" element
     */
    public void xsetProcessDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType processDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(PROCESSDT$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(PROCESSDT$14);
            }
            target.set(processDt);
        }
    }
    
    /**
     * Unsets the "ProcessDt" element
     */
    public void unsetProcessDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PROCESSDT$14, 0);
        }
    }
    
    /**
     * Gets array of all "StatementNo" elements
     */
    public java.lang.String[] getStatementNoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(STATEMENTNO$16, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "StatementNo" element
     */
    public java.lang.String getStatementNoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATEMENTNO$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "StatementNo" elements
     */
    public org.apache.xmlbeans.XmlString[] xgetStatementNoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(STATEMENTNO$16, targetList);
            org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "StatementNo" element
     */
    public org.apache.xmlbeans.XmlString xgetStatementNoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STATEMENTNO$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "StatementNo" element
     */
    public int sizeOfStatementNoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATEMENTNO$16);
        }
    }
    
    /**
     * Sets array of all "StatementNo" element
     */
    public void setStatementNoArray(java.lang.String[] statementNoArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(statementNoArray, STATEMENTNO$16);
        }
    }
    
    /**
     * Sets ith "StatementNo" element
     */
    public void setStatementNoArray(int i, java.lang.String statementNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATEMENTNO$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(statementNo);
        }
    }
    
    /**
     * Sets (as xml) array of all "StatementNo" element
     */
    public void xsetStatementNoArray(org.apache.xmlbeans.XmlString[]statementNoArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(statementNoArray, STATEMENTNO$16);
        }
    }
    
    /**
     * Sets (as xml) ith "StatementNo" element
     */
    public void xsetStatementNoArray(int i, org.apache.xmlbeans.XmlString statementNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STATEMENTNO$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(statementNo);
        }
    }
    
    /**
     * Inserts the value as the ith "StatementNo" element
     */
    public void insertStatementNo(int i, java.lang.String statementNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(STATEMENTNO$16, i);
            target.setStringValue(statementNo);
        }
    }
    
    /**
     * Appends the value as the last "StatementNo" element
     */
    public void addStatementNo(java.lang.String statementNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STATEMENTNO$16);
            target.setStringValue(statementNo);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "StatementNo" element
     */
    public org.apache.xmlbeans.XmlString insertNewStatementNo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(STATEMENTNO$16, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "StatementNo" element
     */
    public org.apache.xmlbeans.XmlString addNewStatementNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(STATEMENTNO$16);
            return target;
        }
    }
    
    /**
     * Removes the ith "StatementNo" element
     */
    public void removeStatementNo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATEMENTNO$16, i);
        }
    }
    
    /**
     * Gets the "TrnCode" element
     */
    public java.lang.String getTrnCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNCODE$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnCode" element
     */
    public org.apache.xmlbeans.XmlString xgetTrnCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRNCODE$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrnCode" element
     */
    public boolean isSetTrnCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNCODE$18) != 0;
        }
    }
    
    /**
     * Sets the "TrnCode" element
     */
    public void setTrnCode(java.lang.String trnCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNCODE$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNCODE$18);
            }
            target.setStringValue(trnCode);
        }
    }
    
    /**
     * Sets (as xml) the "TrnCode" element
     */
    public void xsetTrnCode(org.apache.xmlbeans.XmlString trnCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRNCODE$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TRNCODE$18);
            }
            target.set(trnCode);
        }
    }
    
    /**
     * Unsets the "TrnCode" element
     */
    public void unsetTrnCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNCODE$18, 0);
        }
    }
    
    /**
     * Gets the "Branch" element
     */
    public java.lang.String getBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCH$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Branch" element
     */
    public org.apache.xmlbeans.XmlString xgetBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCH$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "Branch" element
     */
    public boolean isSetBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRANCH$20) != 0;
        }
    }
    
    /**
     * Sets the "Branch" element
     */
    public void setBranch(java.lang.String branch)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCH$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCH$20);
            }
            target.setStringValue(branch);
        }
    }
    
    /**
     * Sets (as xml) the "Branch" element
     */
    public void xsetBranch(org.apache.xmlbeans.XmlString branch)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCH$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BRANCH$20);
            }
            target.set(branch);
        }
    }
    
    /**
     * Unsets the "Branch" element
     */
    public void unsetBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRANCH$20, 0);
        }
    }
    
    /**
     * Gets the "Department" element
     */
    public java.lang.String getDepartment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEPARTMENT$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Department" element
     */
    public org.apache.xmlbeans.XmlString xgetDepartment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DEPARTMENT$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "Department" element
     */
    public boolean isSetDepartment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DEPARTMENT$22) != 0;
        }
    }
    
    /**
     * Sets the "Department" element
     */
    public void setDepartment(java.lang.String department)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEPARTMENT$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DEPARTMENT$22);
            }
            target.setStringValue(department);
        }
    }
    
    /**
     * Sets (as xml) the "Department" element
     */
    public void xsetDepartment(org.apache.xmlbeans.XmlString department)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DEPARTMENT$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DEPARTMENT$22);
            }
            target.set(department);
        }
    }
    
    /**
     * Unsets the "Department" element
     */
    public void unsetDepartment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DEPARTMENT$22, 0);
        }
    }
    
    /**
     * Gets the "Officer" element
     */
    public java.lang.String getOfficer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OFFICER$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Officer" element
     */
    public org.apache.xmlbeans.XmlString xgetOfficer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OFFICER$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "Officer" element
     */
    public boolean isSetOfficer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OFFICER$24) != 0;
        }
    }
    
    /**
     * Sets the "Officer" element
     */
    public void setOfficer(java.lang.String officer)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OFFICER$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OFFICER$24);
            }
            target.setStringValue(officer);
        }
    }
    
    /**
     * Sets (as xml) the "Officer" element
     */
    public void xsetOfficer(org.apache.xmlbeans.XmlString officer)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OFFICER$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OFFICER$24);
            }
            target.set(officer);
        }
    }
    
    /**
     * Unsets the "Officer" element
     */
    public void unsetOfficer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OFFICER$24, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CATEGORY$26, 0);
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
    public org.apache.xmlbeans.XmlString xgetCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CATEGORY$26, 0);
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
            return get_store().count_elements(CATEGORY$26) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CATEGORY$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CATEGORY$26);
            }
            target.setStringValue(category);
        }
    }
    
    /**
     * Sets (as xml) the "Category" element
     */
    public void xsetCategory(org.apache.xmlbeans.XmlString category)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CATEGORY$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CATEGORY$26);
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
            get_store().remove_element(CATEGORY$26, 0);
        }
    }
    
    /**
     * Gets the "PositionType" element
     */
    public java.lang.String getPositionType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSITIONTYPE$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PositionType" element
     */
    public org.apache.xmlbeans.XmlString xgetPositionType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(POSITIONTYPE$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "PositionType" element
     */
    public boolean isSetPositionType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POSITIONTYPE$28) != 0;
        }
    }
    
    /**
     * Sets the "PositionType" element
     */
    public void setPositionType(java.lang.String positionType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSITIONTYPE$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POSITIONTYPE$28);
            }
            target.setStringValue(positionType);
        }
    }
    
    /**
     * Sets (as xml) the "PositionType" element
     */
    public void xsetPositionType(org.apache.xmlbeans.XmlString positionType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(POSITIONTYPE$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(POSITIONTYPE$28);
            }
            target.set(positionType);
        }
    }
    
    /**
     * Unsets the "PositionType" element
     */
    public void unsetPositionType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POSITIONTYPE$28, 0);
        }
    }
    
    /**
     * Gets the "OurReference" element
     */
    public java.lang.String getOurReference()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OURREFERENCE$30, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OurReference" element
     */
    public org.apache.xmlbeans.XmlString xgetOurReference()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OURREFERENCE$30, 0);
            return target;
        }
    }
    
    /**
     * True if has "OurReference" element
     */
    public boolean isSetOurReference()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OURREFERENCE$30) != 0;
        }
    }
    
    /**
     * Sets the "OurReference" element
     */
    public void setOurReference(java.lang.String ourReference)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OURREFERENCE$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OURREFERENCE$30);
            }
            target.setStringValue(ourReference);
        }
    }
    
    /**
     * Sets (as xml) the "OurReference" element
     */
    public void xsetOurReference(org.apache.xmlbeans.XmlString ourReference)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OURREFERENCE$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OURREFERENCE$30);
            }
            target.set(ourReference);
        }
    }
    
    /**
     * Unsets the "OurReference" element
     */
    public void unsetOurReference()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OURREFERENCE$30, 0);
        }
    }
    
    /**
     * Gets the "CCYMarket" element
     */
    public java.lang.String getCCYMarket()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CCYMARKET$32, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CCYMarket" element
     */
    public org.apache.xmlbeans.XmlString xgetCCYMarket()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CCYMARKET$32, 0);
            return target;
        }
    }
    
    /**
     * True if has "CCYMarket" element
     */
    public boolean isSetCCYMarket()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CCYMARKET$32) != 0;
        }
    }
    
    /**
     * Sets the "CCYMarket" element
     */
    public void setCCYMarket(java.lang.String ccyMarket)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CCYMARKET$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CCYMARKET$32);
            }
            target.setStringValue(ccyMarket);
        }
    }
    
    /**
     * Sets (as xml) the "CCYMarket" element
     */
    public void xsetCCYMarket(org.apache.xmlbeans.XmlString ccyMarket)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CCYMARKET$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CCYMARKET$32);
            }
            target.set(ccyMarket);
        }
    }
    
    /**
     * Unsets the "CCYMarket" element
     */
    public void unsetCCYMarket()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CCYMARKET$32, 0);
        }
    }
    
    /**
     * Gets the "OrgCCYMarket" element
     */
    public java.lang.String getOrgCCYMarket()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORGCCYMARKET$34, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OrgCCYMarket" element
     */
    public org.apache.xmlbeans.XmlString xgetOrgCCYMarket()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ORGCCYMARKET$34, 0);
            return target;
        }
    }
    
    /**
     * True if has "OrgCCYMarket" element
     */
    public boolean isSetOrgCCYMarket()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORGCCYMARKET$34) != 0;
        }
    }
    
    /**
     * Sets the "OrgCCYMarket" element
     */
    public void setOrgCCYMarket(java.lang.String orgCCYMarket)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORGCCYMARKET$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORGCCYMARKET$34);
            }
            target.setStringValue(orgCCYMarket);
        }
    }
    
    /**
     * Sets (as xml) the "OrgCCYMarket" element
     */
    public void xsetOrgCCYMarket(org.apache.xmlbeans.XmlString orgCCYMarket)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ORGCCYMARKET$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ORGCCYMARKET$34);
            }
            target.set(orgCCYMarket);
        }
    }
    
    /**
     * Unsets the "OrgCCYMarket" element
     */
    public void unsetOrgCCYMarket()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORGCCYMARKET$34, 0);
        }
    }
    
    /**
     * Gets the "SystemId" element
     */
    public java.lang.String getSystemId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SYSTEMID$36, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SystemId" element
     */
    public org.apache.xmlbeans.XmlString xgetSystemId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SYSTEMID$36, 0);
            return target;
        }
    }
    
    /**
     * True if has "SystemId" element
     */
    public boolean isSetSystemId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SYSTEMID$36) != 0;
        }
    }
    
    /**
     * Sets the "SystemId" element
     */
    public void setSystemId(java.lang.String systemId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SYSTEMID$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SYSTEMID$36);
            }
            target.setStringValue(systemId);
        }
    }
    
    /**
     * Sets (as xml) the "SystemId" element
     */
    public void xsetSystemId(org.apache.xmlbeans.XmlString systemId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SYSTEMID$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SYSTEMID$36);
            }
            target.set(systemId);
        }
    }
    
    /**
     * Unsets the "SystemId" element
     */
    public void unsetSystemId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SYSTEMID$36, 0);
        }
    }
    
    /**
     * Gets array of all "Override" elements
     */
    public java.lang.String[] getOverrideArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(OVERRIDE$38, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "Override" element
     */
    public java.lang.String getOverrideArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVERRIDE$38, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "Override" elements
     */
    public org.apache.xmlbeans.XmlString[] xgetOverrideArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(OVERRIDE$38, targetList);
            org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "Override" element
     */
    public org.apache.xmlbeans.XmlString xgetOverrideArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OVERRIDE$38, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Override" element
     */
    public int sizeOfOverrideArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVERRIDE$38);
        }
    }
    
    /**
     * Sets array of all "Override" element
     */
    public void setOverrideArray(java.lang.String[] overrideArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(overrideArray, OVERRIDE$38);
        }
    }
    
    /**
     * Sets ith "Override" element
     */
    public void setOverrideArray(int i, java.lang.String override)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVERRIDE$38, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(override);
        }
    }
    
    /**
     * Sets (as xml) array of all "Override" element
     */
    public void xsetOverrideArray(org.apache.xmlbeans.XmlString[]overrideArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(overrideArray, OVERRIDE$38);
        }
    }
    
    /**
     * Sets (as xml) ith "Override" element
     */
    public void xsetOverrideArray(int i, org.apache.xmlbeans.XmlString override)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OVERRIDE$38, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(override);
        }
    }
    
    /**
     * Inserts the value as the ith "Override" element
     */
    public void insertOverride(int i, java.lang.String override)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(OVERRIDE$38, i);
            target.setStringValue(override);
        }
    }
    
    /**
     * Appends the value as the last "Override" element
     */
    public void addOverride(java.lang.String override)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OVERRIDE$38);
            target.setStringValue(override);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Override" element
     */
    public org.apache.xmlbeans.XmlString insertNewOverride(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(OVERRIDE$38, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Override" element
     */
    public org.apache.xmlbeans.XmlString addNewOverride()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OVERRIDE$38);
            return target;
        }
    }
    
    /**
     * Removes the ith "Override" element
     */
    public void removeOverride(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVERRIDE$38, i);
        }
    }
    
    /**
     * Gets the "CRFType" element
     */
    public java.lang.String getCRFType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CRFTYPE$40, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CRFType" element
     */
    public org.apache.xmlbeans.XmlString xgetCRFType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CRFTYPE$40, 0);
            return target;
        }
    }
    
    /**
     * True if has "CRFType" element
     */
    public boolean isSetCRFType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CRFTYPE$40) != 0;
        }
    }
    
    /**
     * Sets the "CRFType" element
     */
    public void setCRFType(java.lang.String crfType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CRFTYPE$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CRFTYPE$40);
            }
            target.setStringValue(crfType);
        }
    }
    
    /**
     * Sets (as xml) the "CRFType" element
     */
    public void xsetCRFType(org.apache.xmlbeans.XmlString crfType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CRFTYPE$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CRFTYPE$40);
            }
            target.set(crfType);
        }
    }
    
    /**
     * Unsets the "CRFType" element
     */
    public void unsetCRFType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CRFTYPE$40, 0);
        }
    }
    
    /**
     * Gets the "ConsolKey" element
     */
    public java.lang.String getConsolKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONSOLKEY$42, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ConsolKey" element
     */
    public org.apache.xmlbeans.XmlString xgetConsolKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CONSOLKEY$42, 0);
            return target;
        }
    }
    
    /**
     * True if has "ConsolKey" element
     */
    public boolean isSetConsolKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONSOLKEY$42) != 0;
        }
    }
    
    /**
     * Sets the "ConsolKey" element
     */
    public void setConsolKey(java.lang.String consolKey)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONSOLKEY$42, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONSOLKEY$42);
            }
            target.setStringValue(consolKey);
        }
    }
    
    /**
     * Sets (as xml) the "ConsolKey" element
     */
    public void xsetConsolKey(org.apache.xmlbeans.XmlString consolKey)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CONSOLKEY$42, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CONSOLKEY$42);
            }
            target.set(consolKey);
        }
    }
    
    /**
     * Unsets the "ConsolKey" element
     */
    public void unsetConsolKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONSOLKEY$42, 0);
        }
    }
    
    /**
     * Gets array of all "TDGLDetails" elements
     */
    public java.lang.String[] getTDGLDetailsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(TDGLDETAILS$44, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "TDGLDetails" element
     */
    public java.lang.String getTDGLDetailsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TDGLDETAILS$44, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "TDGLDetails" elements
     */
    public org.apache.xmlbeans.XmlString[] xgetTDGLDetailsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(TDGLDETAILS$44, targetList);
            org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "TDGLDetails" element
     */
    public org.apache.xmlbeans.XmlString xgetTDGLDetailsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TDGLDETAILS$44, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "TDGLDetails" element
     */
    public int sizeOfTDGLDetailsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TDGLDETAILS$44);
        }
    }
    
    /**
     * Sets array of all "TDGLDetails" element
     */
    public void setTDGLDetailsArray(java.lang.String[] tdglDetailsArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(tdglDetailsArray, TDGLDETAILS$44);
        }
    }
    
    /**
     * Sets ith "TDGLDetails" element
     */
    public void setTDGLDetailsArray(int i, java.lang.String tdglDetails)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TDGLDETAILS$44, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(tdglDetails);
        }
    }
    
    /**
     * Sets (as xml) array of all "TDGLDetails" element
     */
    public void xsetTDGLDetailsArray(org.apache.xmlbeans.XmlString[]tdglDetailsArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(tdglDetailsArray, TDGLDETAILS$44);
        }
    }
    
    /**
     * Sets (as xml) ith "TDGLDetails" element
     */
    public void xsetTDGLDetailsArray(int i, org.apache.xmlbeans.XmlString tdglDetails)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TDGLDETAILS$44, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(tdglDetails);
        }
    }
    
    /**
     * Inserts the value as the ith "TDGLDetails" element
     */
    public void insertTDGLDetails(int i, java.lang.String tdglDetails)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(TDGLDETAILS$44, i);
            target.setStringValue(tdglDetails);
        }
    }
    
    /**
     * Appends the value as the last "TDGLDetails" element
     */
    public void addTDGLDetails(java.lang.String tdglDetails)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TDGLDETAILS$44);
            target.setStringValue(tdglDetails);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "TDGLDetails" element
     */
    public org.apache.xmlbeans.XmlString insertNewTDGLDetails(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(TDGLDETAILS$44, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "TDGLDetails" element
     */
    public org.apache.xmlbeans.XmlString addNewTDGLDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TDGLDETAILS$44);
            return target;
        }
    }
    
    /**
     * Removes the ith "TDGLDetails" element
     */
    public void removeTDGLDetails(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TDGLDETAILS$44, i);
        }
    }
    
    /**
     * Gets the "PostingType" element
     */
    public java.lang.String getPostingType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTINGTYPE$46, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PostingType" element
     */
    public org.apache.xmlbeans.XmlString xgetPostingType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(POSTINGTYPE$46, 0);
            return target;
        }
    }
    
    /**
     * True if has "PostingType" element
     */
    public boolean isSetPostingType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POSTINGTYPE$46) != 0;
        }
    }
    
    /**
     * Sets the "PostingType" element
     */
    public void setPostingType(java.lang.String postingType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTINGTYPE$46, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POSTINGTYPE$46);
            }
            target.setStringValue(postingType);
        }
    }
    
    /**
     * Sets (as xml) the "PostingType" element
     */
    public void xsetPostingType(org.apache.xmlbeans.XmlString postingType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(POSTINGTYPE$46, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(POSTINGTYPE$46);
            }
            target.set(postingType);
        }
    }
    
    /**
     * Unsets the "PostingType" element
     */
    public void unsetPostingType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POSTINGTYPE$46, 0);
        }
    }
    
    /**
     * Gets the "NetParam" element
     */
    public java.lang.String getNetParam()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NETPARAM$48, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "NetParam" element
     */
    public org.apache.xmlbeans.XmlString xgetNetParam()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NETPARAM$48, 0);
            return target;
        }
    }
    
    /**
     * True if has "NetParam" element
     */
    public boolean isSetNetParam()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NETPARAM$48) != 0;
        }
    }
    
    /**
     * Sets the "NetParam" element
     */
    public void setNetParam(java.lang.String netParam)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NETPARAM$48, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NETPARAM$48);
            }
            target.setStringValue(netParam);
        }
    }
    
    /**
     * Sets (as xml) the "NetParam" element
     */
    public void xsetNetParam(org.apache.xmlbeans.XmlString netParam)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NETPARAM$48, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(NETPARAM$48);
            }
            target.set(netParam);
        }
    }
    
    /**
     * Unsets the "NetParam" element
     */
    public void unsetNetParam()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NETPARAM$48, 0);
        }
    }
    
    /**
     * Gets array of all "Narrative" elements
     */
    public java.lang.String[] getNarrativeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(NARRATIVE$50, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "Narrative" element
     */
    public java.lang.String getNarrativeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NARRATIVE$50, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "Narrative" elements
     */
    public org.apache.xmlbeans.XmlString[] xgetNarrativeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(NARRATIVE$50, targetList);
            org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "Narrative" element
     */
    public org.apache.xmlbeans.XmlString xgetNarrativeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NARRATIVE$50, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Narrative" element
     */
    public int sizeOfNarrativeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NARRATIVE$50);
        }
    }
    
    /**
     * Sets array of all "Narrative" element
     */
    public void setNarrativeArray(java.lang.String[] narrativeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(narrativeArray, NARRATIVE$50);
        }
    }
    
    /**
     * Sets ith "Narrative" element
     */
    public void setNarrativeArray(int i, java.lang.String narrative)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NARRATIVE$50, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(narrative);
        }
    }
    
    /**
     * Sets (as xml) array of all "Narrative" element
     */
    public void xsetNarrativeArray(org.apache.xmlbeans.XmlString[]narrativeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(narrativeArray, NARRATIVE$50);
        }
    }
    
    /**
     * Sets (as xml) ith "Narrative" element
     */
    public void xsetNarrativeArray(int i, org.apache.xmlbeans.XmlString narrative)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NARRATIVE$50, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(narrative);
        }
    }
    
    /**
     * Inserts the value as the ith "Narrative" element
     */
    public void insertNarrative(int i, java.lang.String narrative)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(NARRATIVE$50, i);
            target.setStringValue(narrative);
        }
    }
    
    /**
     * Appends the value as the last "Narrative" element
     */
    public void addNarrative(java.lang.String narrative)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NARRATIVE$50);
            target.setStringValue(narrative);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Narrative" element
     */
    public org.apache.xmlbeans.XmlString insertNewNarrative(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(NARRATIVE$50, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Narrative" element
     */
    public org.apache.xmlbeans.XmlString addNewNarrative()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(NARRATIVE$50);
            return target;
        }
    }
    
    /**
     * Removes the ith "Narrative" element
     */
    public void removeNarrative(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NARRATIVE$50, i);
        }
    }
}
