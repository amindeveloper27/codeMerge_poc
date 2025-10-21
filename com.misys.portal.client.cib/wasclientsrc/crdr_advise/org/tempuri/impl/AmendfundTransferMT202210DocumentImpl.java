/*
 * An XML document type.
 * Localname: AmendfundTransferMT202210
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.AmendfundTransferMT202210Document
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one AmendfundTransferMT202210(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class AmendfundTransferMT202210DocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.AmendfundTransferMT202210Document
{
    private static final long serialVersionUID = 1L;
    
    public AmendfundTransferMT202210DocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AMENDFUNDTRANSFERMT202210$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "AmendfundTransferMT202210");
    
    
    /**
     * Gets the "AmendfundTransferMT202210" element
     */
    public org.tempuri.AmendfundTransferMT202210Document.AmendfundTransferMT202210 getAmendfundTransferMT202210()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.AmendfundTransferMT202210Document.AmendfundTransferMT202210 target = null;
            target = (org.tempuri.AmendfundTransferMT202210Document.AmendfundTransferMT202210)get_store().find_element_user(AMENDFUNDTRANSFERMT202210$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AmendfundTransferMT202210" element
     */
    public void setAmendfundTransferMT202210(org.tempuri.AmendfundTransferMT202210Document.AmendfundTransferMT202210 amendfundTransferMT202210)
    {
        generatedSetterHelperImpl(amendfundTransferMT202210, AMENDFUNDTRANSFERMT202210$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AmendfundTransferMT202210" element
     */
    public org.tempuri.AmendfundTransferMT202210Document.AmendfundTransferMT202210 addNewAmendfundTransferMT202210()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.AmendfundTransferMT202210Document.AmendfundTransferMT202210 target = null;
            target = (org.tempuri.AmendfundTransferMT202210Document.AmendfundTransferMT202210)get_store().add_element_user(AMENDFUNDTRANSFERMT202210$0);
            return target;
        }
    }
    /**
     * An XML AmendfundTransferMT202210(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class AmendfundTransferMT202210Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.AmendfundTransferMT202210Document.AmendfundTransferMT202210
    {
        private static final long serialVersionUID = 1L;
        
        public AmendfundTransferMT202210Impl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName SRVCID$0 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "SRVC_ID");
        private static final javax.xml.namespace.QName CHNLCODE$2 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "CHNL_CODE");
        private static final javax.xml.namespace.QName MSGID$4 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "MSG_ID");
        private static final javax.xml.namespace.QName TOKENID$6 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "TOKEN_ID");
        private static final javax.xml.namespace.QName FTID$8 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "FT_ID");
        private static final javax.xml.namespace.QName BOOKDATE$10 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BOOK_DATE");
        private static final javax.xml.namespace.QName VALUEDATE$12 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "VALUE_DATE");
        private static final javax.xml.namespace.QName PROFITCNTR$14 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "PROFIT_CNTR");
        private static final javax.xml.namespace.QName SRCACCID$16 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "SRC_ACC_ID");
        private static final javax.xml.namespace.QName SRCCURR$18 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "SRC_CURR");
        private static final javax.xml.namespace.QName SRCAMT$20 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "SRC_AMT");
        private static final javax.xml.namespace.QName SRCNARR$22 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "SRC_NARR");
        private static final javax.xml.namespace.QName TRGACCID$24 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "TRG_ACC_ID");
        private static final javax.xml.namespace.QName TRGCURR$26 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "TRG_CURR");
        private static final javax.xml.namespace.QName TRGAMT$28 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "TRG_AMT");
        private static final javax.xml.namespace.QName TRGNARR$30 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "TRG_NARR");
        private static final javax.xml.namespace.QName INTERMEDIARYBANKACCT$32 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "INTERMEDIARY_BANK_ACCT");
        private static final javax.xml.namespace.QName INTERMEDIARYINSTITUTION$34 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "INTERMEDIARY_INSTITUTION");
        private static final javax.xml.namespace.QName ACCOUNTWITHBANKACCT$36 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "ACCOUNT_WITH_BANK_ACCT");
        private static final javax.xml.namespace.QName ACCOUNTWITHINSTITUTION$38 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "ACCOUNT_WITH_INSTITUTION");
        private static final javax.xml.namespace.QName BENEFICIARYINSTITUTIONACCOUNT$40 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BENEFICIARY_INSTITUTION_ACCOUNT");
        private static final javax.xml.namespace.QName BENEFICIARYINSTITUTIONNAME$42 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BENEFICIARY_INSTITUTION_NAME");
        private static final javax.xml.namespace.QName SENDERTORECEIVERINFO$44 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "SENDER_TO_RECEIVER_INFO");
        private static final javax.xml.namespace.QName SENDERSCRRESPONDANT$46 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "SENDERS_CRRESPONDANT");
        private static final javax.xml.namespace.QName PEGFLAG$48 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "PEG_FLAG");
        private static final javax.xml.namespace.QName GTSCONTROL$50 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "GTS_CONTROL");
        private static final javax.xml.namespace.QName AUTHFLAG$52 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "AUTH_FLAG");
        private static final javax.xml.namespace.QName ODTYPE$54 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "OD_TYPE");
        
        
        /**
         * Gets the "SRVC_ID" element
         */
        public java.lang.String getSRVCID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRVCID$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "SRVC_ID" element
         */
        public org.apache.xmlbeans.XmlString xgetSRVCID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRVCID$0, 0);
                return target;
            }
        }
        
        /**
         * True if has "SRVC_ID" element
         */
        public boolean isSetSRVCID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SRVCID$0) != 0;
            }
        }
        
        /**
         * Sets the "SRVC_ID" element
         */
        public void setSRVCID(java.lang.String srvcid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRVCID$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SRVCID$0);
                }
                target.setStringValue(srvcid);
            }
        }
        
        /**
         * Sets (as xml) the "SRVC_ID" element
         */
        public void xsetSRVCID(org.apache.xmlbeans.XmlString srvcid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRVCID$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SRVCID$0);
                }
                target.set(srvcid);
            }
        }
        
        /**
         * Unsets the "SRVC_ID" element
         */
        public void unsetSRVCID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SRVCID$0, 0);
            }
        }
        
        /**
         * Gets the "CHNL_CODE" element
         */
        public java.lang.String getCHNLCODE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHNLCODE$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "CHNL_CODE" element
         */
        public org.apache.xmlbeans.XmlString xgetCHNLCODE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHNLCODE$2, 0);
                return target;
            }
        }
        
        /**
         * True if has "CHNL_CODE" element
         */
        public boolean isSetCHNLCODE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(CHNLCODE$2) != 0;
            }
        }
        
        /**
         * Sets the "CHNL_CODE" element
         */
        public void setCHNLCODE(java.lang.String chnlcode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHNLCODE$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHNLCODE$2);
                }
                target.setStringValue(chnlcode);
            }
        }
        
        /**
         * Sets (as xml) the "CHNL_CODE" element
         */
        public void xsetCHNLCODE(org.apache.xmlbeans.XmlString chnlcode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHNLCODE$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CHNLCODE$2);
                }
                target.set(chnlcode);
            }
        }
        
        /**
         * Unsets the "CHNL_CODE" element
         */
        public void unsetCHNLCODE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(CHNLCODE$2, 0);
            }
        }
        
        /**
         * Gets the "MSG_ID" element
         */
        public java.lang.String getMSGID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MSGID$4, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "MSG_ID" element
         */
        public org.apache.xmlbeans.XmlString xgetMSGID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MSGID$4, 0);
                return target;
            }
        }
        
        /**
         * True if has "MSG_ID" element
         */
        public boolean isSetMSGID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(MSGID$4) != 0;
            }
        }
        
        /**
         * Sets the "MSG_ID" element
         */
        public void setMSGID(java.lang.String msgid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MSGID$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MSGID$4);
                }
                target.setStringValue(msgid);
            }
        }
        
        /**
         * Sets (as xml) the "MSG_ID" element
         */
        public void xsetMSGID(org.apache.xmlbeans.XmlString msgid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MSGID$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MSGID$4);
                }
                target.set(msgid);
            }
        }
        
        /**
         * Unsets the "MSG_ID" element
         */
        public void unsetMSGID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(MSGID$4, 0);
            }
        }
        
        /**
         * Gets the "TOKEN_ID" element
         */
        public java.lang.String getTOKENID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOKENID$6, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "TOKEN_ID" element
         */
        public org.apache.xmlbeans.XmlString xgetTOKENID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TOKENID$6, 0);
                return target;
            }
        }
        
        /**
         * True if has "TOKEN_ID" element
         */
        public boolean isSetTOKENID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(TOKENID$6) != 0;
            }
        }
        
        /**
         * Sets the "TOKEN_ID" element
         */
        public void setTOKENID(java.lang.String tokenid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOKENID$6, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOKENID$6);
                }
                target.setStringValue(tokenid);
            }
        }
        
        /**
         * Sets (as xml) the "TOKEN_ID" element
         */
        public void xsetTOKENID(org.apache.xmlbeans.XmlString tokenid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TOKENID$6, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TOKENID$6);
                }
                target.set(tokenid);
            }
        }
        
        /**
         * Unsets the "TOKEN_ID" element
         */
        public void unsetTOKENID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(TOKENID$6, 0);
            }
        }
        
        /**
         * Gets the "FT_ID" element
         */
        public java.lang.String getFTID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FTID$8, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FT_ID" element
         */
        public org.apache.xmlbeans.XmlString xgetFTID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FTID$8, 0);
                return target;
            }
        }
        
        /**
         * True if has "FT_ID" element
         */
        public boolean isSetFTID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(FTID$8) != 0;
            }
        }
        
        /**
         * Sets the "FT_ID" element
         */
        public void setFTID(java.lang.String ftid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FTID$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FTID$8);
                }
                target.setStringValue(ftid);
            }
        }
        
        /**
         * Sets (as xml) the "FT_ID" element
         */
        public void xsetFTID(org.apache.xmlbeans.XmlString ftid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FTID$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FTID$8);
                }
                target.set(ftid);
            }
        }
        
        /**
         * Unsets the "FT_ID" element
         */
        public void unsetFTID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(FTID$8, 0);
            }
        }
        
        /**
         * Gets the "BOOK_DATE" element
         */
        public java.lang.String getBOOKDATE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BOOKDATE$10, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BOOK_DATE" element
         */
        public org.apache.xmlbeans.XmlString xgetBOOKDATE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BOOKDATE$10, 0);
                return target;
            }
        }
        
        /**
         * True if has "BOOK_DATE" element
         */
        public boolean isSetBOOKDATE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BOOKDATE$10) != 0;
            }
        }
        
        /**
         * Sets the "BOOK_DATE" element
         */
        public void setBOOKDATE(java.lang.String bookdate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BOOKDATE$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BOOKDATE$10);
                }
                target.setStringValue(bookdate);
            }
        }
        
        /**
         * Sets (as xml) the "BOOK_DATE" element
         */
        public void xsetBOOKDATE(org.apache.xmlbeans.XmlString bookdate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BOOKDATE$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BOOKDATE$10);
                }
                target.set(bookdate);
            }
        }
        
        /**
         * Unsets the "BOOK_DATE" element
         */
        public void unsetBOOKDATE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BOOKDATE$10, 0);
            }
        }
        
        /**
         * Gets the "VALUE_DATE" element
         */
        public java.lang.String getVALUEDATE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$12, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "VALUE_DATE" element
         */
        public org.apache.xmlbeans.XmlString xgetVALUEDATE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(VALUEDATE$12, 0);
                return target;
            }
        }
        
        /**
         * True if has "VALUE_DATE" element
         */
        public boolean isSetVALUEDATE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(VALUEDATE$12) != 0;
            }
        }
        
        /**
         * Sets the "VALUE_DATE" element
         */
        public void setVALUEDATE(java.lang.String valuedate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$12, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VALUEDATE$12);
                }
                target.setStringValue(valuedate);
            }
        }
        
        /**
         * Sets (as xml) the "VALUE_DATE" element
         */
        public void xsetVALUEDATE(org.apache.xmlbeans.XmlString valuedate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(VALUEDATE$12, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(VALUEDATE$12);
                }
                target.set(valuedate);
            }
        }
        
        /**
         * Unsets the "VALUE_DATE" element
         */
        public void unsetVALUEDATE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(VALUEDATE$12, 0);
            }
        }
        
        /**
         * Gets the "PROFIT_CNTR" element
         */
        public java.lang.String getPROFITCNTR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROFITCNTR$14, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "PROFIT_CNTR" element
         */
        public org.apache.xmlbeans.XmlString xgetPROFITCNTR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROFITCNTR$14, 0);
                return target;
            }
        }
        
        /**
         * True if has "PROFIT_CNTR" element
         */
        public boolean isSetPROFITCNTR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(PROFITCNTR$14) != 0;
            }
        }
        
        /**
         * Sets the "PROFIT_CNTR" element
         */
        public void setPROFITCNTR(java.lang.String profitcntr)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROFITCNTR$14, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROFITCNTR$14);
                }
                target.setStringValue(profitcntr);
            }
        }
        
        /**
         * Sets (as xml) the "PROFIT_CNTR" element
         */
        public void xsetPROFITCNTR(org.apache.xmlbeans.XmlString profitcntr)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROFITCNTR$14, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PROFITCNTR$14);
                }
                target.set(profitcntr);
            }
        }
        
        /**
         * Unsets the "PROFIT_CNTR" element
         */
        public void unsetPROFITCNTR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(PROFITCNTR$14, 0);
            }
        }
        
        /**
         * Gets the "SRC_ACC_ID" element
         */
        public java.lang.String getSRCACCID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCACCID$16, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "SRC_ACC_ID" element
         */
        public org.apache.xmlbeans.XmlString xgetSRCACCID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCACCID$16, 0);
                return target;
            }
        }
        
        /**
         * True if has "SRC_ACC_ID" element
         */
        public boolean isSetSRCACCID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SRCACCID$16) != 0;
            }
        }
        
        /**
         * Sets the "SRC_ACC_ID" element
         */
        public void setSRCACCID(java.lang.String srcaccid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCACCID$16, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SRCACCID$16);
                }
                target.setStringValue(srcaccid);
            }
        }
        
        /**
         * Sets (as xml) the "SRC_ACC_ID" element
         */
        public void xsetSRCACCID(org.apache.xmlbeans.XmlString srcaccid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCACCID$16, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SRCACCID$16);
                }
                target.set(srcaccid);
            }
        }
        
        /**
         * Unsets the "SRC_ACC_ID" element
         */
        public void unsetSRCACCID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SRCACCID$16, 0);
            }
        }
        
        /**
         * Gets the "SRC_CURR" element
         */
        public java.lang.String getSRCCURR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCCURR$18, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "SRC_CURR" element
         */
        public org.apache.xmlbeans.XmlString xgetSRCCURR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCCURR$18, 0);
                return target;
            }
        }
        
        /**
         * True if has "SRC_CURR" element
         */
        public boolean isSetSRCCURR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SRCCURR$18) != 0;
            }
        }
        
        /**
         * Sets the "SRC_CURR" element
         */
        public void setSRCCURR(java.lang.String srccurr)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCCURR$18, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SRCCURR$18);
                }
                target.setStringValue(srccurr);
            }
        }
        
        /**
         * Sets (as xml) the "SRC_CURR" element
         */
        public void xsetSRCCURR(org.apache.xmlbeans.XmlString srccurr)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCCURR$18, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SRCCURR$18);
                }
                target.set(srccurr);
            }
        }
        
        /**
         * Unsets the "SRC_CURR" element
         */
        public void unsetSRCCURR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SRCCURR$18, 0);
            }
        }
        
        /**
         * Gets the "SRC_AMT" element
         */
        public java.lang.String getSRCAMT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCAMT$20, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "SRC_AMT" element
         */
        public org.apache.xmlbeans.XmlString xgetSRCAMT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCAMT$20, 0);
                return target;
            }
        }
        
        /**
         * True if has "SRC_AMT" element
         */
        public boolean isSetSRCAMT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SRCAMT$20) != 0;
            }
        }
        
        /**
         * Sets the "SRC_AMT" element
         */
        public void setSRCAMT(java.lang.String srcamt)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCAMT$20, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SRCAMT$20);
                }
                target.setStringValue(srcamt);
            }
        }
        
        /**
         * Sets (as xml) the "SRC_AMT" element
         */
        public void xsetSRCAMT(org.apache.xmlbeans.XmlString srcamt)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCAMT$20, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SRCAMT$20);
                }
                target.set(srcamt);
            }
        }
        
        /**
         * Unsets the "SRC_AMT" element
         */
        public void unsetSRCAMT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SRCAMT$20, 0);
            }
        }
        
        /**
         * Gets the "SRC_NARR" element
         */
        public java.lang.String getSRCNARR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCNARR$22, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "SRC_NARR" element
         */
        public org.apache.xmlbeans.XmlString xgetSRCNARR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCNARR$22, 0);
                return target;
            }
        }
        
        /**
         * True if has "SRC_NARR" element
         */
        public boolean isSetSRCNARR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SRCNARR$22) != 0;
            }
        }
        
        /**
         * Sets the "SRC_NARR" element
         */
        public void setSRCNARR(java.lang.String srcnarr)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCNARR$22, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SRCNARR$22);
                }
                target.setStringValue(srcnarr);
            }
        }
        
        /**
         * Sets (as xml) the "SRC_NARR" element
         */
        public void xsetSRCNARR(org.apache.xmlbeans.XmlString srcnarr)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCNARR$22, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SRCNARR$22);
                }
                target.set(srcnarr);
            }
        }
        
        /**
         * Unsets the "SRC_NARR" element
         */
        public void unsetSRCNARR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SRCNARR$22, 0);
            }
        }
        
        /**
         * Gets the "TRG_ACC_ID" element
         */
        public java.lang.String getTRGACCID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRGACCID$24, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "TRG_ACC_ID" element
         */
        public org.apache.xmlbeans.XmlString xgetTRGACCID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRGACCID$24, 0);
                return target;
            }
        }
        
        /**
         * True if has "TRG_ACC_ID" element
         */
        public boolean isSetTRGACCID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(TRGACCID$24) != 0;
            }
        }
        
        /**
         * Sets the "TRG_ACC_ID" element
         */
        public void setTRGACCID(java.lang.String trgaccid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRGACCID$24, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRGACCID$24);
                }
                target.setStringValue(trgaccid);
            }
        }
        
        /**
         * Sets (as xml) the "TRG_ACC_ID" element
         */
        public void xsetTRGACCID(org.apache.xmlbeans.XmlString trgaccid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRGACCID$24, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TRGACCID$24);
                }
                target.set(trgaccid);
            }
        }
        
        /**
         * Unsets the "TRG_ACC_ID" element
         */
        public void unsetTRGACCID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(TRGACCID$24, 0);
            }
        }
        
        /**
         * Gets the "TRG_CURR" element
         */
        public java.lang.String getTRGCURR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRGCURR$26, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "TRG_CURR" element
         */
        public org.apache.xmlbeans.XmlString xgetTRGCURR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRGCURR$26, 0);
                return target;
            }
        }
        
        /**
         * True if has "TRG_CURR" element
         */
        public boolean isSetTRGCURR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(TRGCURR$26) != 0;
            }
        }
        
        /**
         * Sets the "TRG_CURR" element
         */
        public void setTRGCURR(java.lang.String trgcurr)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRGCURR$26, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRGCURR$26);
                }
                target.setStringValue(trgcurr);
            }
        }
        
        /**
         * Sets (as xml) the "TRG_CURR" element
         */
        public void xsetTRGCURR(org.apache.xmlbeans.XmlString trgcurr)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRGCURR$26, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TRGCURR$26);
                }
                target.set(trgcurr);
            }
        }
        
        /**
         * Unsets the "TRG_CURR" element
         */
        public void unsetTRGCURR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(TRGCURR$26, 0);
            }
        }
        
        /**
         * Gets the "TRG_AMT" element
         */
        public java.lang.String getTRGAMT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRGAMT$28, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "TRG_AMT" element
         */
        public org.apache.xmlbeans.XmlString xgetTRGAMT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRGAMT$28, 0);
                return target;
            }
        }
        
        /**
         * True if has "TRG_AMT" element
         */
        public boolean isSetTRGAMT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(TRGAMT$28) != 0;
            }
        }
        
        /**
         * Sets the "TRG_AMT" element
         */
        public void setTRGAMT(java.lang.String trgamt)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRGAMT$28, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRGAMT$28);
                }
                target.setStringValue(trgamt);
            }
        }
        
        /**
         * Sets (as xml) the "TRG_AMT" element
         */
        public void xsetTRGAMT(org.apache.xmlbeans.XmlString trgamt)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRGAMT$28, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TRGAMT$28);
                }
                target.set(trgamt);
            }
        }
        
        /**
         * Unsets the "TRG_AMT" element
         */
        public void unsetTRGAMT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(TRGAMT$28, 0);
            }
        }
        
        /**
         * Gets the "TRG_NARR" element
         */
        public java.lang.String getTRGNARR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRGNARR$30, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "TRG_NARR" element
         */
        public org.apache.xmlbeans.XmlString xgetTRGNARR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRGNARR$30, 0);
                return target;
            }
        }
        
        /**
         * True if has "TRG_NARR" element
         */
        public boolean isSetTRGNARR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(TRGNARR$30) != 0;
            }
        }
        
        /**
         * Sets the "TRG_NARR" element
         */
        public void setTRGNARR(java.lang.String trgnarr)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRGNARR$30, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRGNARR$30);
                }
                target.setStringValue(trgnarr);
            }
        }
        
        /**
         * Sets (as xml) the "TRG_NARR" element
         */
        public void xsetTRGNARR(org.apache.xmlbeans.XmlString trgnarr)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRGNARR$30, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TRGNARR$30);
                }
                target.set(trgnarr);
            }
        }
        
        /**
         * Unsets the "TRG_NARR" element
         */
        public void unsetTRGNARR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(TRGNARR$30, 0);
            }
        }
        
        /**
         * Gets the "INTERMEDIARY_BANK_ACCT" element
         */
        public java.lang.String getINTERMEDIARYBANKACCT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERMEDIARYBANKACCT$32, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "INTERMEDIARY_BANK_ACCT" element
         */
        public org.apache.xmlbeans.XmlString xgetINTERMEDIARYBANKACCT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INTERMEDIARYBANKACCT$32, 0);
                return target;
            }
        }
        
        /**
         * True if has "INTERMEDIARY_BANK_ACCT" element
         */
        public boolean isSetINTERMEDIARYBANKACCT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(INTERMEDIARYBANKACCT$32) != 0;
            }
        }
        
        /**
         * Sets the "INTERMEDIARY_BANK_ACCT" element
         */
        public void setINTERMEDIARYBANKACCT(java.lang.String intermediarybankacct)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERMEDIARYBANKACCT$32, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTERMEDIARYBANKACCT$32);
                }
                target.setStringValue(intermediarybankacct);
            }
        }
        
        /**
         * Sets (as xml) the "INTERMEDIARY_BANK_ACCT" element
         */
        public void xsetINTERMEDIARYBANKACCT(org.apache.xmlbeans.XmlString intermediarybankacct)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INTERMEDIARYBANKACCT$32, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(INTERMEDIARYBANKACCT$32);
                }
                target.set(intermediarybankacct);
            }
        }
        
        /**
         * Unsets the "INTERMEDIARY_BANK_ACCT" element
         */
        public void unsetINTERMEDIARYBANKACCT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(INTERMEDIARYBANKACCT$32, 0);
            }
        }
        
        /**
         * Gets the "INTERMEDIARY_INSTITUTION" element
         */
        public java.lang.String getINTERMEDIARYINSTITUTION()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERMEDIARYINSTITUTION$34, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "INTERMEDIARY_INSTITUTION" element
         */
        public org.apache.xmlbeans.XmlString xgetINTERMEDIARYINSTITUTION()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INTERMEDIARYINSTITUTION$34, 0);
                return target;
            }
        }
        
        /**
         * True if has "INTERMEDIARY_INSTITUTION" element
         */
        public boolean isSetINTERMEDIARYINSTITUTION()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(INTERMEDIARYINSTITUTION$34) != 0;
            }
        }
        
        /**
         * Sets the "INTERMEDIARY_INSTITUTION" element
         */
        public void setINTERMEDIARYINSTITUTION(java.lang.String intermediaryinstitution)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERMEDIARYINSTITUTION$34, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTERMEDIARYINSTITUTION$34);
                }
                target.setStringValue(intermediaryinstitution);
            }
        }
        
        /**
         * Sets (as xml) the "INTERMEDIARY_INSTITUTION" element
         */
        public void xsetINTERMEDIARYINSTITUTION(org.apache.xmlbeans.XmlString intermediaryinstitution)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INTERMEDIARYINSTITUTION$34, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(INTERMEDIARYINSTITUTION$34);
                }
                target.set(intermediaryinstitution);
            }
        }
        
        /**
         * Unsets the "INTERMEDIARY_INSTITUTION" element
         */
        public void unsetINTERMEDIARYINSTITUTION()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(INTERMEDIARYINSTITUTION$34, 0);
            }
        }
        
        /**
         * Gets the "ACCOUNT_WITH_BANK_ACCT" element
         */
        public java.lang.String getACCOUNTWITHBANKACCT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTWITHBANKACCT$36, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "ACCOUNT_WITH_BANK_ACCT" element
         */
        public org.apache.xmlbeans.XmlString xgetACCOUNTWITHBANKACCT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTWITHBANKACCT$36, 0);
                return target;
            }
        }
        
        /**
         * True if has "ACCOUNT_WITH_BANK_ACCT" element
         */
        public boolean isSetACCOUNTWITHBANKACCT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(ACCOUNTWITHBANKACCT$36) != 0;
            }
        }
        
        /**
         * Sets the "ACCOUNT_WITH_BANK_ACCT" element
         */
        public void setACCOUNTWITHBANKACCT(java.lang.String accountwithbankacct)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTWITHBANKACCT$36, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNTWITHBANKACCT$36);
                }
                target.setStringValue(accountwithbankacct);
            }
        }
        
        /**
         * Sets (as xml) the "ACCOUNT_WITH_BANK_ACCT" element
         */
        public void xsetACCOUNTWITHBANKACCT(org.apache.xmlbeans.XmlString accountwithbankacct)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTWITHBANKACCT$36, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCOUNTWITHBANKACCT$36);
                }
                target.set(accountwithbankacct);
            }
        }
        
        /**
         * Unsets the "ACCOUNT_WITH_BANK_ACCT" element
         */
        public void unsetACCOUNTWITHBANKACCT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(ACCOUNTWITHBANKACCT$36, 0);
            }
        }
        
        /**
         * Gets the "ACCOUNT_WITH_INSTITUTION" element
         */
        public java.lang.String getACCOUNTWITHINSTITUTION()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTWITHINSTITUTION$38, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "ACCOUNT_WITH_INSTITUTION" element
         */
        public org.apache.xmlbeans.XmlString xgetACCOUNTWITHINSTITUTION()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTWITHINSTITUTION$38, 0);
                return target;
            }
        }
        
        /**
         * True if has "ACCOUNT_WITH_INSTITUTION" element
         */
        public boolean isSetACCOUNTWITHINSTITUTION()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(ACCOUNTWITHINSTITUTION$38) != 0;
            }
        }
        
        /**
         * Sets the "ACCOUNT_WITH_INSTITUTION" element
         */
        public void setACCOUNTWITHINSTITUTION(java.lang.String accountwithinstitution)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTWITHINSTITUTION$38, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNTWITHINSTITUTION$38);
                }
                target.setStringValue(accountwithinstitution);
            }
        }
        
        /**
         * Sets (as xml) the "ACCOUNT_WITH_INSTITUTION" element
         */
        public void xsetACCOUNTWITHINSTITUTION(org.apache.xmlbeans.XmlString accountwithinstitution)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTWITHINSTITUTION$38, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCOUNTWITHINSTITUTION$38);
                }
                target.set(accountwithinstitution);
            }
        }
        
        /**
         * Unsets the "ACCOUNT_WITH_INSTITUTION" element
         */
        public void unsetACCOUNTWITHINSTITUTION()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(ACCOUNTWITHINSTITUTION$38, 0);
            }
        }
        
        /**
         * Gets the "BENEFICIARY_INSTITUTION_ACCOUNT" element
         */
        public java.lang.String getBENEFICIARYINSTITUTIONACCOUNT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFICIARYINSTITUTIONACCOUNT$40, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BENEFICIARY_INSTITUTION_ACCOUNT" element
         */
        public org.apache.xmlbeans.XmlString xgetBENEFICIARYINSTITUTIONACCOUNT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENEFICIARYINSTITUTIONACCOUNT$40, 0);
                return target;
            }
        }
        
        /**
         * True if has "BENEFICIARY_INSTITUTION_ACCOUNT" element
         */
        public boolean isSetBENEFICIARYINSTITUTIONACCOUNT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BENEFICIARYINSTITUTIONACCOUNT$40) != 0;
            }
        }
        
        /**
         * Sets the "BENEFICIARY_INSTITUTION_ACCOUNT" element
         */
        public void setBENEFICIARYINSTITUTIONACCOUNT(java.lang.String beneficiaryinstitutionaccount)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFICIARYINSTITUTIONACCOUNT$40, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENEFICIARYINSTITUTIONACCOUNT$40);
                }
                target.setStringValue(beneficiaryinstitutionaccount);
            }
        }
        
        /**
         * Sets (as xml) the "BENEFICIARY_INSTITUTION_ACCOUNT" element
         */
        public void xsetBENEFICIARYINSTITUTIONACCOUNT(org.apache.xmlbeans.XmlString beneficiaryinstitutionaccount)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENEFICIARYINSTITUTIONACCOUNT$40, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BENEFICIARYINSTITUTIONACCOUNT$40);
                }
                target.set(beneficiaryinstitutionaccount);
            }
        }
        
        /**
         * Unsets the "BENEFICIARY_INSTITUTION_ACCOUNT" element
         */
        public void unsetBENEFICIARYINSTITUTIONACCOUNT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BENEFICIARYINSTITUTIONACCOUNT$40, 0);
            }
        }
        
        /**
         * Gets the "BENEFICIARY_INSTITUTION_NAME" element
         */
        public java.lang.String getBENEFICIARYINSTITUTIONNAME()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFICIARYINSTITUTIONNAME$42, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BENEFICIARY_INSTITUTION_NAME" element
         */
        public org.apache.xmlbeans.XmlString xgetBENEFICIARYINSTITUTIONNAME()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENEFICIARYINSTITUTIONNAME$42, 0);
                return target;
            }
        }
        
        /**
         * True if has "BENEFICIARY_INSTITUTION_NAME" element
         */
        public boolean isSetBENEFICIARYINSTITUTIONNAME()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BENEFICIARYINSTITUTIONNAME$42) != 0;
            }
        }
        
        /**
         * Sets the "BENEFICIARY_INSTITUTION_NAME" element
         */
        public void setBENEFICIARYINSTITUTIONNAME(java.lang.String beneficiaryinstitutionname)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFICIARYINSTITUTIONNAME$42, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENEFICIARYINSTITUTIONNAME$42);
                }
                target.setStringValue(beneficiaryinstitutionname);
            }
        }
        
        /**
         * Sets (as xml) the "BENEFICIARY_INSTITUTION_NAME" element
         */
        public void xsetBENEFICIARYINSTITUTIONNAME(org.apache.xmlbeans.XmlString beneficiaryinstitutionname)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENEFICIARYINSTITUTIONNAME$42, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BENEFICIARYINSTITUTIONNAME$42);
                }
                target.set(beneficiaryinstitutionname);
            }
        }
        
        /**
         * Unsets the "BENEFICIARY_INSTITUTION_NAME" element
         */
        public void unsetBENEFICIARYINSTITUTIONNAME()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BENEFICIARYINSTITUTIONNAME$42, 0);
            }
        }
        
        /**
         * Gets the "SENDER_TO_RECEIVER_INFO" element
         */
        public java.lang.String getSENDERTORECEIVERINFO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDERTORECEIVERINFO$44, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "SENDER_TO_RECEIVER_INFO" element
         */
        public org.apache.xmlbeans.XmlString xgetSENDERTORECEIVERINFO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SENDERTORECEIVERINFO$44, 0);
                return target;
            }
        }
        
        /**
         * True if has "SENDER_TO_RECEIVER_INFO" element
         */
        public boolean isSetSENDERTORECEIVERINFO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SENDERTORECEIVERINFO$44) != 0;
            }
        }
        
        /**
         * Sets the "SENDER_TO_RECEIVER_INFO" element
         */
        public void setSENDERTORECEIVERINFO(java.lang.String sendertoreceiverinfo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDERTORECEIVERINFO$44, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDERTORECEIVERINFO$44);
                }
                target.setStringValue(sendertoreceiverinfo);
            }
        }
        
        /**
         * Sets (as xml) the "SENDER_TO_RECEIVER_INFO" element
         */
        public void xsetSENDERTORECEIVERINFO(org.apache.xmlbeans.XmlString sendertoreceiverinfo)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SENDERTORECEIVERINFO$44, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SENDERTORECEIVERINFO$44);
                }
                target.set(sendertoreceiverinfo);
            }
        }
        
        /**
         * Unsets the "SENDER_TO_RECEIVER_INFO" element
         */
        public void unsetSENDERTORECEIVERINFO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SENDERTORECEIVERINFO$44, 0);
            }
        }
        
        /**
         * Gets the "SENDERS_CRRESPONDANT" element
         */
        public java.lang.String getSENDERSCRRESPONDANT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDERSCRRESPONDANT$46, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "SENDERS_CRRESPONDANT" element
         */
        public org.apache.xmlbeans.XmlString xgetSENDERSCRRESPONDANT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SENDERSCRRESPONDANT$46, 0);
                return target;
            }
        }
        
        /**
         * True if has "SENDERS_CRRESPONDANT" element
         */
        public boolean isSetSENDERSCRRESPONDANT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SENDERSCRRESPONDANT$46) != 0;
            }
        }
        
        /**
         * Sets the "SENDERS_CRRESPONDANT" element
         */
        public void setSENDERSCRRESPONDANT(java.lang.String senderscrrespondant)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDERSCRRESPONDANT$46, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDERSCRRESPONDANT$46);
                }
                target.setStringValue(senderscrrespondant);
            }
        }
        
        /**
         * Sets (as xml) the "SENDERS_CRRESPONDANT" element
         */
        public void xsetSENDERSCRRESPONDANT(org.apache.xmlbeans.XmlString senderscrrespondant)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SENDERSCRRESPONDANT$46, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SENDERSCRRESPONDANT$46);
                }
                target.set(senderscrrespondant);
            }
        }
        
        /**
         * Unsets the "SENDERS_CRRESPONDANT" element
         */
        public void unsetSENDERSCRRESPONDANT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SENDERSCRRESPONDANT$46, 0);
            }
        }
        
        /**
         * Gets the "PEG_FLAG" element
         */
        public java.lang.String getPEGFLAG()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PEGFLAG$48, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "PEG_FLAG" element
         */
        public org.apache.xmlbeans.XmlString xgetPEGFLAG()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PEGFLAG$48, 0);
                return target;
            }
        }
        
        /**
         * True if has "PEG_FLAG" element
         */
        public boolean isSetPEGFLAG()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(PEGFLAG$48) != 0;
            }
        }
        
        /**
         * Sets the "PEG_FLAG" element
         */
        public void setPEGFLAG(java.lang.String pegflag)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PEGFLAG$48, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PEGFLAG$48);
                }
                target.setStringValue(pegflag);
            }
        }
        
        /**
         * Sets (as xml) the "PEG_FLAG" element
         */
        public void xsetPEGFLAG(org.apache.xmlbeans.XmlString pegflag)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PEGFLAG$48, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PEGFLAG$48);
                }
                target.set(pegflag);
            }
        }
        
        /**
         * Unsets the "PEG_FLAG" element
         */
        public void unsetPEGFLAG()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(PEGFLAG$48, 0);
            }
        }
        
        /**
         * Gets the "GTS_CONTROL" element
         */
        public java.lang.String getGTSCONTROL()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GTSCONTROL$50, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "GTS_CONTROL" element
         */
        public org.apache.xmlbeans.XmlString xgetGTSCONTROL()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GTSCONTROL$50, 0);
                return target;
            }
        }
        
        /**
         * True if has "GTS_CONTROL" element
         */
        public boolean isSetGTSCONTROL()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(GTSCONTROL$50) != 0;
            }
        }
        
        /**
         * Sets the "GTS_CONTROL" element
         */
        public void setGTSCONTROL(java.lang.String gtscontrol)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GTSCONTROL$50, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GTSCONTROL$50);
                }
                target.setStringValue(gtscontrol);
            }
        }
        
        /**
         * Sets (as xml) the "GTS_CONTROL" element
         */
        public void xsetGTSCONTROL(org.apache.xmlbeans.XmlString gtscontrol)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GTSCONTROL$50, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(GTSCONTROL$50);
                }
                target.set(gtscontrol);
            }
        }
        
        /**
         * Unsets the "GTS_CONTROL" element
         */
        public void unsetGTSCONTROL()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(GTSCONTROL$50, 0);
            }
        }
        
        /**
         * Gets the "AUTH_FLAG" element
         */
        public java.lang.String getAUTHFLAG()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHFLAG$52, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "AUTH_FLAG" element
         */
        public org.apache.xmlbeans.XmlString xgetAUTHFLAG()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AUTHFLAG$52, 0);
                return target;
            }
        }
        
        /**
         * True if has "AUTH_FLAG" element
         */
        public boolean isSetAUTHFLAG()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(AUTHFLAG$52) != 0;
            }
        }
        
        /**
         * Sets the "AUTH_FLAG" element
         */
        public void setAUTHFLAG(java.lang.String authflag)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHFLAG$52, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AUTHFLAG$52);
                }
                target.setStringValue(authflag);
            }
        }
        
        /**
         * Sets (as xml) the "AUTH_FLAG" element
         */
        public void xsetAUTHFLAG(org.apache.xmlbeans.XmlString authflag)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AUTHFLAG$52, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(AUTHFLAG$52);
                }
                target.set(authflag);
            }
        }
        
        /**
         * Unsets the "AUTH_FLAG" element
         */
        public void unsetAUTHFLAG()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(AUTHFLAG$52, 0);
            }
        }
        
        /**
         * Gets the "OD_TYPE" element
         */
        public java.lang.String getODTYPE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ODTYPE$54, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "OD_TYPE" element
         */
        public org.apache.xmlbeans.XmlString xgetODTYPE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ODTYPE$54, 0);
                return target;
            }
        }
        
        /**
         * True if has "OD_TYPE" element
         */
        public boolean isSetODTYPE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(ODTYPE$54) != 0;
            }
        }
        
        /**
         * Sets the "OD_TYPE" element
         */
        public void setODTYPE(java.lang.String odtype)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ODTYPE$54, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ODTYPE$54);
                }
                target.setStringValue(odtype);
            }
        }
        
        /**
         * Sets (as xml) the "OD_TYPE" element
         */
        public void xsetODTYPE(org.apache.xmlbeans.XmlString odtype)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ODTYPE$54, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ODTYPE$54);
                }
                target.set(odtype);
            }
        }
        
        /**
         * Unsets the "OD_TYPE" element
         */
        public void unsetODTYPE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(ODTYPE$54, 0);
            }
        }
    }
}
