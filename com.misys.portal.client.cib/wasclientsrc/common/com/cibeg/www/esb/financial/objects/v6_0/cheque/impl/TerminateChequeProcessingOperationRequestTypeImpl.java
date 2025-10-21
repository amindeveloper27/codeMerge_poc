/*
 * XML Type:  TerminateChequeProcessingOperationRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cheque
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cheque.impl;
/**
 * An XML TerminateChequeProcessingOperationRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/cheque).
 *
 * This is a complex type.
 */
public class TerminateChequeProcessingOperationRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType
{
    private static final long serialVersionUID = 1L;
    
    public TerminateChequeProcessingOperationRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTKEYS$0 = 
        new javax.xml.namespace.QName("", "AcctKeys");
    private static final javax.xml.namespace.QName PARTYIDENT$2 = 
        new javax.xml.namespace.QName("", "PartyIdent");
    private static final javax.xml.namespace.QName CHKCURR$4 = 
        new javax.xml.namespace.QName("", "ChkCurr");
    private static final javax.xml.namespace.QName STOPCHKINFO$6 = 
        new javax.xml.namespace.QName("", "StopChkInfo");
    private static final javax.xml.namespace.QName SENDNOTICEIND$8 = 
        new javax.xml.namespace.QName("", "SendNoticeInd");
    private static final javax.xml.namespace.QName EXPIRYDT$10 = 
        new javax.xml.namespace.QName("", "ExpiryDt");
    private static final javax.xml.namespace.QName MODCHKINFO$12 = 
        new javax.xml.namespace.QName("", "ModChkInfo");
    private static final javax.xml.namespace.QName DRAWEEACCTNUM$14 = 
        new javax.xml.namespace.QName("", "DraweeAcctNum");
    private static final javax.xml.namespace.QName DRAWEEBANK$16 = 
        new javax.xml.namespace.QName("", "DraweeBank");
    private static final javax.xml.namespace.QName DELIVERYREF$18 = 
        new javax.xml.namespace.QName("", "DeliveryRef");
    private static final javax.xml.namespace.QName MSGTYPE$20 = 
        new javax.xml.namespace.QName("", "Msgtype");
    private static final javax.xml.namespace.QName SWIFTMSG$22 = 
        new javax.xml.namespace.QName("", "SwiftMsg");
    private static final javax.xml.namespace.QName PROCESSERROR$24 = 
        new javax.xml.namespace.QName("", "ProcessError");
    private static final javax.xml.namespace.QName SORTCODE$26 = 
        new javax.xml.namespace.QName("", "SortCode");
    private static final javax.xml.namespace.QName MANDATEREF$28 = 
        new javax.xml.namespace.QName("", "MandateRef");
    private static final javax.xml.namespace.QName STOPTYPE$30 = 
        new javax.xml.namespace.QName("", "StopType");
    private static final javax.xml.namespace.QName CONTROLS$32 = 
        new javax.xml.namespace.QName("", "Controls");
    private static final javax.xml.namespace.QName ACTION$34 = 
        new javax.xml.namespace.QName("", "Action");
    private static final javax.xml.namespace.QName ISSUEDT$36 = 
        new javax.xml.namespace.QName("", "IssueDt");
    private static final javax.xml.namespace.QName MEMO$38 = 
        new javax.xml.namespace.QName("", "Memo");
    private static final javax.xml.namespace.QName ANSWERS$40 = 
        new javax.xml.namespace.QName("", "Answers");
    
    
    /**
     * Gets the "AcctKeys" element
     */
    public java.lang.String getAcctKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTKEYS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctKeys" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C12Type xgetAcctKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C12Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C12Type)get_store().find_element_user(ACCTKEYS$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AcctKeys" element
     */
    public void setAcctKeys(java.lang.String acctKeys)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTKEYS$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTKEYS$0);
            }
            target.setStringValue(acctKeys);
        }
    }
    
    /**
     * Sets (as xml) the "AcctKeys" element
     */
    public void xsetAcctKeys(com.cibeg.www.esb.common.v6_0.simpletypes.C12Type acctKeys)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C12Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C12Type)get_store().find_element_user(ACCTKEYS$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C12Type)get_store().add_element_user(ACCTKEYS$0);
            }
            target.set(acctKeys);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$2, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$2, 0);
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
            return get_store().count_elements(PARTYIDENT$2) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYIDENT$2);
            }
            target.setStringValue(partyIdent);
        }
    }
    
    /**
     * Sets (as xml) the "PartyIdent" element
     */
    public void xsetPartyIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(PARTYIDENT$2);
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
            get_store().remove_element(PARTYIDENT$2, 0);
        }
    }
    
    /**
     * Gets the "ChkCurr" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType getChkCurr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType)get_store().find_element_user(CHKCURR$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ChkCurr" element
     */
    public boolean isSetChkCurr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHKCURR$4) != 0;
        }
    }
    
    /**
     * Sets the "ChkCurr" element
     */
    public void setChkCurr(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType chkCurr)
    {
        generatedSetterHelperImpl(chkCurr, CHKCURR$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ChkCurr" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType addNewChkCurr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType)get_store().add_element_user(CHKCURR$4);
            return target;
        }
    }
    
    /**
     * Unsets the "ChkCurr" element
     */
    public void unsetChkCurr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHKCURR$4, 0);
        }
    }
    
    /**
     * Gets array of all "StopChkInfo" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType[] getStopChkInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(STOPCHKINFO$6, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType[] result = new com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "StopChkInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType getStopChkInfoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType)get_store().find_element_user(STOPCHKINFO$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "StopChkInfo" element
     */
    public int sizeOfStopChkInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STOPCHKINFO$6);
        }
    }
    
    /**
     * Sets array of all "StopChkInfo" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setStopChkInfoArray(com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType[] stopChkInfoArray)
    {
        check_orphaned();
        arraySetterHelper(stopChkInfoArray, STOPCHKINFO$6);
    }
    
    /**
     * Sets ith "StopChkInfo" element
     */
    public void setStopChkInfoArray(int i, com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType stopChkInfo)
    {
        generatedSetterHelperImpl(stopChkInfo, STOPCHKINFO$6, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "StopChkInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType insertNewStopChkInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType)get_store().insert_element_user(STOPCHKINFO$6, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "StopChkInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType addNewStopChkInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType)get_store().add_element_user(STOPCHKINFO$6);
            return target;
        }
    }
    
    /**
     * Removes the ith "StopChkInfo" element
     */
    public void removeStopChkInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STOPCHKINFO$6, i);
        }
    }
    
    /**
     * Gets the "SendNoticeInd" element
     */
    public boolean getSendNoticeInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDNOTICEIND$8, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "SendNoticeInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetSendNoticeInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SENDNOTICEIND$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "SendNoticeInd" element
     */
    public boolean isSetSendNoticeInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SENDNOTICEIND$8) != 0;
        }
    }
    
    /**
     * Sets the "SendNoticeInd" element
     */
    public void setSendNoticeInd(boolean sendNoticeInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDNOTICEIND$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDNOTICEIND$8);
            }
            target.setBooleanValue(sendNoticeInd);
        }
    }
    
    /**
     * Sets (as xml) the "SendNoticeInd" element
     */
    public void xsetSendNoticeInd(org.apache.xmlbeans.XmlBoolean sendNoticeInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SENDNOTICEIND$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(SENDNOTICEIND$8);
            }
            target.set(sendNoticeInd);
        }
    }
    
    /**
     * Unsets the "SendNoticeInd" element
     */
    public void unsetSendNoticeInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SENDNOTICEIND$8, 0);
        }
    }
    
    /**
     * Gets the "ExpiryDt" element
     */
    public java.util.Calendar getExpiryDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPIRYDT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ExpiryDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetExpiryDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(EXPIRYDT$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "ExpiryDt" element
     */
    public boolean isSetExpiryDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EXPIRYDT$10) != 0;
        }
    }
    
    /**
     * Sets the "ExpiryDt" element
     */
    public void setExpiryDt(java.util.Calendar expiryDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPIRYDT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPIRYDT$10);
            }
            target.setCalendarValue(expiryDt);
        }
    }
    
    /**
     * Sets (as xml) the "ExpiryDt" element
     */
    public void xsetExpiryDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType expiryDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(EXPIRYDT$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(EXPIRYDT$10);
            }
            target.set(expiryDt);
        }
    }
    
    /**
     * Unsets the "ExpiryDt" element
     */
    public void unsetExpiryDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EXPIRYDT$10, 0);
        }
    }
    
    /**
     * Gets array of all "ModChkInfo" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.ModChkInfoType[] getModChkInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(MODCHKINFO$12, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.cheque.ModChkInfoType[] result = new com.cibeg.www.esb.financial.objects.v6_0.cheque.ModChkInfoType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "ModChkInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.ModChkInfoType getModChkInfoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.ModChkInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.ModChkInfoType)get_store().find_element_user(MODCHKINFO$12, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "ModChkInfo" element
     */
    public int sizeOfModChkInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MODCHKINFO$12);
        }
    }
    
    /**
     * Sets array of all "ModChkInfo" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setModChkInfoArray(com.cibeg.www.esb.financial.objects.v6_0.cheque.ModChkInfoType[] modChkInfoArray)
    {
        check_orphaned();
        arraySetterHelper(modChkInfoArray, MODCHKINFO$12);
    }
    
    /**
     * Sets ith "ModChkInfo" element
     */
    public void setModChkInfoArray(int i, com.cibeg.www.esb.financial.objects.v6_0.cheque.ModChkInfoType modChkInfo)
    {
        generatedSetterHelperImpl(modChkInfo, MODCHKINFO$12, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ModChkInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.ModChkInfoType insertNewModChkInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.ModChkInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.ModChkInfoType)get_store().insert_element_user(MODCHKINFO$12, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ModChkInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.ModChkInfoType addNewModChkInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.ModChkInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.ModChkInfoType)get_store().add_element_user(MODCHKINFO$12);
            return target;
        }
    }
    
    /**
     * Removes the ith "ModChkInfo" element
     */
    public void removeModChkInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MODCHKINFO$12, i);
        }
    }
    
    /**
     * Gets the "DraweeAcctNum" element
     */
    public java.lang.String getDraweeAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRAWEEACCTNUM$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DraweeAcctNum" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetDraweeAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(DRAWEEACCTNUM$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "DraweeAcctNum" element
     */
    public boolean isSetDraweeAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DRAWEEACCTNUM$14) != 0;
        }
    }
    
    /**
     * Sets the "DraweeAcctNum" element
     */
    public void setDraweeAcctNum(java.lang.String draweeAcctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRAWEEACCTNUM$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DRAWEEACCTNUM$14);
            }
            target.setStringValue(draweeAcctNum);
        }
    }
    
    /**
     * Sets (as xml) the "DraweeAcctNum" element
     */
    public void xsetDraweeAcctNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type draweeAcctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(DRAWEEACCTNUM$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().add_element_user(DRAWEEACCTNUM$14);
            }
            target.set(draweeAcctNum);
        }
    }
    
    /**
     * Unsets the "DraweeAcctNum" element
     */
    public void unsetDraweeAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DRAWEEACCTNUM$14, 0);
        }
    }
    
    /**
     * Gets array of all "DraweeBank" elements
     */
    public java.lang.String[] getDraweeBankArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(DRAWEEBANK$16, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "DraweeBank" element
     */
    public java.lang.String getDraweeBankArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRAWEEBANK$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "DraweeBank" elements
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type[] xgetDraweeBankArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(DRAWEEBANK$16, targetList);
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type[] result = new com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "DraweeBank" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetDraweeBankArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(DRAWEEBANK$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "DraweeBank" element
     */
    public int sizeOfDraweeBankArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DRAWEEBANK$16);
        }
    }
    
    /**
     * Sets array of all "DraweeBank" element
     */
    public void setDraweeBankArray(java.lang.String[] draweeBankArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(draweeBankArray, DRAWEEBANK$16);
        }
    }
    
    /**
     * Sets ith "DraweeBank" element
     */
    public void setDraweeBankArray(int i, java.lang.String draweeBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DRAWEEBANK$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(draweeBank);
        }
    }
    
    /**
     * Sets (as xml) array of all "DraweeBank" element
     */
    public void xsetDraweeBankArray(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type[]draweeBankArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(draweeBankArray, DRAWEEBANK$16);
        }
    }
    
    /**
     * Sets (as xml) ith "DraweeBank" element
     */
    public void xsetDraweeBankArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type draweeBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(DRAWEEBANK$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(draweeBank);
        }
    }
    
    /**
     * Inserts the value as the ith "DraweeBank" element
     */
    public void insertDraweeBank(int i, java.lang.String draweeBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(DRAWEEBANK$16, i);
            target.setStringValue(draweeBank);
        }
    }
    
    /**
     * Appends the value as the last "DraweeBank" element
     */
    public void addDraweeBank(java.lang.String draweeBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DRAWEEBANK$16);
            target.setStringValue(draweeBank);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "DraweeBank" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type insertNewDraweeBank(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().insert_element_user(DRAWEEBANK$16, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "DraweeBank" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type addNewDraweeBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(DRAWEEBANK$16);
            return target;
        }
    }
    
    /**
     * Removes the ith "DraweeBank" element
     */
    public void removeDraweeBank(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DRAWEEBANK$16, i);
        }
    }
    
    /**
     * Gets the "DeliveryRef" element
     */
    public java.lang.String getDeliveryRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYREF$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DeliveryRef" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC42Type xgetDeliveryRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC42Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC42Type)get_store().find_element_user(DELIVERYREF$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "DeliveryRef" element
     */
    public boolean isSetDeliveryRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DELIVERYREF$18) != 0;
        }
    }
    
    /**
     * Sets the "DeliveryRef" element
     */
    public void setDeliveryRef(java.lang.String deliveryRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYREF$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DELIVERYREF$18);
            }
            target.setStringValue(deliveryRef);
        }
    }
    
    /**
     * Sets (as xml) the "DeliveryRef" element
     */
    public void xsetDeliveryRef(com.cibeg.www.esb.common.v6_0.simpletypes.NC42Type deliveryRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC42Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC42Type)get_store().find_element_user(DELIVERYREF$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC42Type)get_store().add_element_user(DELIVERYREF$18);
            }
            target.set(deliveryRef);
        }
    }
    
    /**
     * Unsets the "DeliveryRef" element
     */
    public void unsetDeliveryRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DELIVERYREF$18, 0);
        }
    }
    
    /**
     * Gets the "Msgtype" element
     */
    public java.lang.String getMsgtype()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MSGTYPE$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Msgtype" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type xgetMsgtype()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type)get_store().find_element_user(MSGTYPE$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "Msgtype" element
     */
    public boolean isSetMsgtype()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MSGTYPE$20) != 0;
        }
    }
    
    /**
     * Sets the "Msgtype" element
     */
    public void setMsgtype(java.lang.String msgtype)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MSGTYPE$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MSGTYPE$20);
            }
            target.setStringValue(msgtype);
        }
    }
    
    /**
     * Sets (as xml) the "Msgtype" element
     */
    public void xsetMsgtype(com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type msgtype)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type)get_store().find_element_user(MSGTYPE$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type)get_store().add_element_user(MSGTYPE$20);
            }
            target.set(msgtype);
        }
    }
    
    /**
     * Unsets the "Msgtype" element
     */
    public void unsetMsgtype()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MSGTYPE$20, 0);
        }
    }
    
    /**
     * Gets array of all "SwiftMsg" elements
     */
    public java.lang.String[] getSwiftMsgArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SWIFTMSG$22, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "SwiftMsg" element
     */
    public java.lang.String getSwiftMsgArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SWIFTMSG$22, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "SwiftMsg" elements
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[] xgetSwiftMsgArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SWIFTMSG$22, targetList);
            com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[] result = new com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "SwiftMsg" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type xgetSwiftMsgArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type)get_store().find_element_user(SWIFTMSG$22, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "SwiftMsg" element
     */
    public int sizeOfSwiftMsgArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SWIFTMSG$22);
        }
    }
    
    /**
     * Sets array of all "SwiftMsg" element
     */
    public void setSwiftMsgArray(java.lang.String[] swiftMsgArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(swiftMsgArray, SWIFTMSG$22);
        }
    }
    
    /**
     * Sets ith "SwiftMsg" element
     */
    public void setSwiftMsgArray(int i, java.lang.String swiftMsg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SWIFTMSG$22, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(swiftMsg);
        }
    }
    
    /**
     * Sets (as xml) array of all "SwiftMsg" element
     */
    public void xsetSwiftMsgArray(com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[]swiftMsgArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(swiftMsgArray, SWIFTMSG$22);
        }
    }
    
    /**
     * Sets (as xml) ith "SwiftMsg" element
     */
    public void xsetSwiftMsgArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type swiftMsg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type)get_store().find_element_user(SWIFTMSG$22, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(swiftMsg);
        }
    }
    
    /**
     * Inserts the value as the ith "SwiftMsg" element
     */
    public void insertSwiftMsg(int i, java.lang.String swiftMsg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(SWIFTMSG$22, i);
            target.setStringValue(swiftMsg);
        }
    }
    
    /**
     * Appends the value as the last "SwiftMsg" element
     */
    public void addSwiftMsg(java.lang.String swiftMsg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SWIFTMSG$22);
            target.setStringValue(swiftMsg);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SwiftMsg" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type insertNewSwiftMsg(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type)get_store().insert_element_user(SWIFTMSG$22, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SwiftMsg" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type addNewSwiftMsg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type)get_store().add_element_user(SWIFTMSG$22);
            return target;
        }
    }
    
    /**
     * Removes the ith "SwiftMsg" element
     */
    public void removeSwiftMsg(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SWIFTMSG$22, i);
        }
    }
    
    /**
     * Gets array of all "ProcessError" elements
     */
    public java.lang.String[] getProcessErrorArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PROCESSERROR$24, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "ProcessError" element
     */
    public java.lang.String getProcessErrorArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSERROR$24, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "ProcessError" elements
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[] xgetProcessErrorArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PROCESSERROR$24, targetList);
            com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[] result = new com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "ProcessError" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type xgetProcessErrorArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type)get_store().find_element_user(PROCESSERROR$24, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "ProcessError" element
     */
    public int sizeOfProcessErrorArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PROCESSERROR$24);
        }
    }
    
    /**
     * Sets array of all "ProcessError" element
     */
    public void setProcessErrorArray(java.lang.String[] processErrorArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(processErrorArray, PROCESSERROR$24);
        }
    }
    
    /**
     * Sets ith "ProcessError" element
     */
    public void setProcessErrorArray(int i, java.lang.String processError)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSERROR$24, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(processError);
        }
    }
    
    /**
     * Sets (as xml) array of all "ProcessError" element
     */
    public void xsetProcessErrorArray(com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[]processErrorArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(processErrorArray, PROCESSERROR$24);
        }
    }
    
    /**
     * Sets (as xml) ith "ProcessError" element
     */
    public void xsetProcessErrorArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type processError)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type)get_store().find_element_user(PROCESSERROR$24, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(processError);
        }
    }
    
    /**
     * Inserts the value as the ith "ProcessError" element
     */
    public void insertProcessError(int i, java.lang.String processError)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(PROCESSERROR$24, i);
            target.setStringValue(processError);
        }
    }
    
    /**
     * Appends the value as the last "ProcessError" element
     */
    public void addProcessError(java.lang.String processError)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROCESSERROR$24);
            target.setStringValue(processError);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ProcessError" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type insertNewProcessError(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type)get_store().insert_element_user(PROCESSERROR$24, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ProcessError" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type addNewProcessError()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type)get_store().add_element_user(PROCESSERROR$24);
            return target;
        }
    }
    
    /**
     * Removes the ith "ProcessError" element
     */
    public void removeProcessError(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PROCESSERROR$24, i);
        }
    }
    
    /**
     * Gets the "SortCode" element
     */
    public java.lang.String getSortCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SORTCODE$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SortCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetSortCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(SORTCODE$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "SortCode" element
     */
    public boolean isSetSortCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SORTCODE$26) != 0;
        }
    }
    
    /**
     * Sets the "SortCode" element
     */
    public void setSortCode(java.lang.String sortCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SORTCODE$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SORTCODE$26);
            }
            target.setStringValue(sortCode);
        }
    }
    
    /**
     * Sets (as xml) the "SortCode" element
     */
    public void xsetSortCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type sortCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(SORTCODE$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(SORTCODE$26);
            }
            target.set(sortCode);
        }
    }
    
    /**
     * Unsets the "SortCode" element
     */
    public void unsetSortCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SORTCODE$26, 0);
        }
    }
    
    /**
     * Gets the "MandateRef" element
     */
    public java.lang.String getMandateRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MANDATEREF$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MandateRef" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetMandateRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(MANDATEREF$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "MandateRef" element
     */
    public boolean isSetMandateRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MANDATEREF$28) != 0;
        }
    }
    
    /**
     * Sets the "MandateRef" element
     */
    public void setMandateRef(java.lang.String mandateRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MANDATEREF$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MANDATEREF$28);
            }
            target.setStringValue(mandateRef);
        }
    }
    
    /**
     * Sets (as xml) the "MandateRef" element
     */
    public void xsetMandateRef(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type mandateRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(MANDATEREF$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().add_element_user(MANDATEREF$28);
            }
            target.set(mandateRef);
        }
    }
    
    /**
     * Unsets the "MandateRef" element
     */
    public void unsetMandateRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MANDATEREF$28, 0);
        }
    }
    
    /**
     * Gets the "StopType" element
     */
    public java.lang.String getStopType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPTYPE$30, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StopType" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type xgetStopType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type)get_store().find_element_user(STOPTYPE$30, 0);
            return target;
        }
    }
    
    /**
     * True if has "StopType" element
     */
    public boolean isSetStopType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STOPTYPE$30) != 0;
        }
    }
    
    /**
     * Sets the "StopType" element
     */
    public void setStopType(java.lang.String stopType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPTYPE$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STOPTYPE$30);
            }
            target.setStringValue(stopType);
        }
    }
    
    /**
     * Sets (as xml) the "StopType" element
     */
    public void xsetStopType(com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type stopType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type)get_store().find_element_user(STOPTYPE$30, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type)get_store().add_element_user(STOPTYPE$30);
            }
            target.set(stopType);
        }
    }
    
    /**
     * Unsets the "StopType" element
     */
    public void unsetStopType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STOPTYPE$30, 0);
        }
    }
    
    /**
     * Gets the "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType getControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType)get_store().find_element_user(CONTROLS$32, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Controls" element
     */
    public void setControls(com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType controls)
    {
        generatedSetterHelperImpl(controls, CONTROLS$32, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType addNewControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType)get_store().add_element_user(CONTROLS$32);
            return target;
        }
    }
    
    /**
     * Gets the "Action" element
     */
    public java.lang.String getAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTION$34, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Action" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.FunctionActionTypeTypeOpenEnumType xgetAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.FunctionActionTypeTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.FunctionActionTypeTypeOpenEnumType)get_store().find_element_user(ACTION$34, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Action" element
     */
    public void setAction(java.lang.String action)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTION$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTION$34);
            }
            target.setStringValue(action);
        }
    }
    
    /**
     * Sets (as xml) the "Action" element
     */
    public void xsetAction(com.cibeg.www.esb.common.v6_0.enums.FunctionActionTypeTypeOpenEnumType action)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.FunctionActionTypeTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.FunctionActionTypeTypeOpenEnumType)get_store().find_element_user(ACTION$34, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.FunctionActionTypeTypeOpenEnumType)get_store().add_element_user(ACTION$34);
            }
            target.set(action);
        }
    }
    
    /**
     * Gets the "IssueDt" element
     */
    public java.util.Calendar getIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUEDT$36, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "IssueDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(ISSUEDT$36, 0);
            return target;
        }
    }
    
    /**
     * True if has "IssueDt" element
     */
    public boolean isSetIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISSUEDT$36) != 0;
        }
    }
    
    /**
     * Sets the "IssueDt" element
     */
    public void setIssueDt(java.util.Calendar issueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUEDT$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSUEDT$36);
            }
            target.setCalendarValue(issueDt);
        }
    }
    
    /**
     * Sets (as xml) the "IssueDt" element
     */
    public void xsetIssueDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType issueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(ISSUEDT$36, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(ISSUEDT$36);
            }
            target.set(issueDt);
        }
    }
    
    /**
     * Unsets the "IssueDt" element
     */
    public void unsetIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISSUEDT$36, 0);
        }
    }
    
    /**
     * Gets the "Memo" element
     */
    public java.lang.String getMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$38, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Memo" element
     */
    public org.apache.xmlbeans.XmlString xgetMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MEMO$38, 0);
            return target;
        }
    }
    
    /**
     * True if has "Memo" element
     */
    public boolean isSetMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MEMO$38) != 0;
        }
    }
    
    /**
     * Sets the "Memo" element
     */
    public void setMemo(java.lang.String memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMO$38);
            }
            target.setStringValue(memo);
        }
    }
    
    /**
     * Sets (as xml) the "Memo" element
     */
    public void xsetMemo(org.apache.xmlbeans.XmlString memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MEMO$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MEMO$38);
            }
            target.set(memo);
        }
    }
    
    /**
     * Unsets the "Memo" element
     */
    public void unsetMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MEMO$38, 0);
        }
    }
    
    /**
     * Gets the "Answers" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.AnswersType getAnswers()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.AnswersType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.AnswersType)get_store().find_element_user(ANSWERS$40, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Answers" element
     */
    public void setAnswers(com.cibeg.www.esb.financial.objects.v6_0.cheque.AnswersType answers)
    {
        generatedSetterHelperImpl(answers, ANSWERS$40, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Answers" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.AnswersType addNewAnswers()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.AnswersType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.AnswersType)get_store().add_element_user(ANSWERS$40);
            return target;
        }
    }
}
