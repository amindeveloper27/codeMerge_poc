/*
 * An XML document type.
 * Localname: otAmendfundTransfer
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.OtAmendfundTransferDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one otAmendfundTransfer(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class OtAmendfundTransferDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.OtAmendfundTransferDocument
{
    private static final long serialVersionUID = 1L;
    
    public OtAmendfundTransferDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName OTAMENDFUNDTRANSFER$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "otAmendfundTransfer");
    
    
    /**
     * Gets the "otAmendfundTransfer" element
     */
    public org.tempuri.OtAmendfundTransferDocument.OtAmendfundTransfer getOtAmendfundTransfer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.OtAmendfundTransferDocument.OtAmendfundTransfer target = null;
            target = (org.tempuri.OtAmendfundTransferDocument.OtAmendfundTransfer)get_store().find_element_user(OTAMENDFUNDTRANSFER$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "otAmendfundTransfer" element
     */
    public void setOtAmendfundTransfer(org.tempuri.OtAmendfundTransferDocument.OtAmendfundTransfer otAmendfundTransfer)
    {
        generatedSetterHelperImpl(otAmendfundTransfer, OTAMENDFUNDTRANSFER$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "otAmendfundTransfer" element
     */
    public org.tempuri.OtAmendfundTransferDocument.OtAmendfundTransfer addNewOtAmendfundTransfer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.OtAmendfundTransferDocument.OtAmendfundTransfer target = null;
            target = (org.tempuri.OtAmendfundTransferDocument.OtAmendfundTransfer)get_store().add_element_user(OTAMENDFUNDTRANSFER$0);
            return target;
        }
    }
    /**
     * An XML otAmendfundTransfer(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class OtAmendfundTransferImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.OtAmendfundTransferDocument.OtAmendfundTransfer
    {
        private static final long serialVersionUID = 1L;
        
        public OtAmendfundTransferImpl(org.apache.xmlbeans.SchemaType sType)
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
        private static final javax.xml.namespace.QName TXNTYPE$10 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "TXN_TYPE");
        private static final javax.xml.namespace.QName BOOKDATE$12 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BOOK_DATE");
        private static final javax.xml.namespace.QName VALUEDATE$14 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "VALUE_DATE");
        private static final javax.xml.namespace.QName BRANCH$16 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BRANCH");
        private static final javax.xml.namespace.QName PROFITCNTR$18 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "PROFIT_CNTR");
        private static final javax.xml.namespace.QName SRCACCID$20 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "SRC_ACC_ID");
        private static final javax.xml.namespace.QName SRCCURR$22 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "SRC_CURR");
        private static final javax.xml.namespace.QName SRCAMT$24 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "SRC_AMT");
        private static final javax.xml.namespace.QName SRCNARR$26 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "SRC_NARR");
        private static final javax.xml.namespace.QName BENNAME$28 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BEN_NAME");
        private static final javax.xml.namespace.QName BENACC$30 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BEN_ACC");
        private static final javax.xml.namespace.QName BENADDR1$32 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BEN_ADDR_1");
        private static final javax.xml.namespace.QName BENADDR2$34 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BEN_ADDR_2");
        private static final javax.xml.namespace.QName BENADDR3$36 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BEN_ADDR_3");
        private static final javax.xml.namespace.QName BENADDRCITY$38 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BEN_ADDR_CITY");
        private static final javax.xml.namespace.QName BENADDRCNTRY$40 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BEN_ADDR_CNTRY");
        private static final javax.xml.namespace.QName CHARGEIND$42 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "CHARGE_IND");
        private static final javax.xml.namespace.QName BENBKNAME$44 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BEN_BK_NAME");
        private static final javax.xml.namespace.QName BENBICCD$46 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BEN_BIC_CD");
        private static final javax.xml.namespace.QName BENBKSORTCD$48 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BEN_BK_SORT_CD");
        private static final javax.xml.namespace.QName BENBKBRANCH$50 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BEN_BK_BRANCH");
        private static final javax.xml.namespace.QName BENBKBRNCD$52 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BEN_BK_BRN_CD");
        private static final javax.xml.namespace.QName BENNARRATIVE$54 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BEN_NARRATIVE");
        private static final javax.xml.namespace.QName BENOURCHARGES$56 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BEN_OUR_CHARGES");
        private static final javax.xml.namespace.QName COMMISSIONCODE$58 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "COMMISSION_CODE");
        private static final javax.xml.namespace.QName COMMISSIONTYPE$60 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "COMMISSION_TYPE");
        private static final javax.xml.namespace.QName COMMISSIONAMOUNT$62 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "COMMISSION_AMOUNT");
        private static final javax.xml.namespace.QName GTSCONTROL$64 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "GTS_CONTROL");
        private static final javax.xml.namespace.QName AUTHFLAG$66 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "AUTH_FLAG");
        private static final javax.xml.namespace.QName ODTYPE$68 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "OD_TYPE");
        private static final javax.xml.namespace.QName ORDERINGCUST$70 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "ORDERING_CUST");
        private static final javax.xml.namespace.QName ORDERINGBANK$72 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "ORDERING_BANK");
        private static final javax.xml.namespace.QName CREDITACCTNO$74 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "CREDIT_ACCT_NO");
        private static final javax.xml.namespace.QName CUSTOMERSPREAD$76 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "CUSTOMER_SPREAD");
        private static final javax.xml.namespace.QName CUSTOMERRATE$78 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "CUSTOMER_RATE");
        private static final javax.xml.namespace.QName FREEMARKTCODE$80 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "FREE_MARKT_CODE");
        private static final javax.xml.namespace.QName FTNARRATIVE$82 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "FT_NARRATIVE");
        private static final javax.xml.namespace.QName INTERMEDBANKACCT$84 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "INTERMED_BANK_ACCT");
        private static final javax.xml.namespace.QName INTERMEDBANK$86 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "INTERMED_BANK");
        private static final javax.xml.namespace.QName ACCTWITHBANKACC$88 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "ACCT_WITH_BANK_ACC");
        private static final javax.xml.namespace.QName ACCTWITHBANK$90 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "ACCT_WITH_BANK");
        private static final javax.xml.namespace.QName PAYMENTDETAILS$92 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "PAYMENT_DETAILS");
        private static final javax.xml.namespace.QName BKTOBKOUT$94 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BK_TO_BK_OUT");
        
        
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
         * Gets the "TXN_TYPE" element
         */
        public java.lang.String getTXNTYPE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TXNTYPE$10, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "TXN_TYPE" element
         */
        public org.apache.xmlbeans.XmlString xgetTXNTYPE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TXNTYPE$10, 0);
                return target;
            }
        }
        
        /**
         * True if has "TXN_TYPE" element
         */
        public boolean isSetTXNTYPE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(TXNTYPE$10) != 0;
            }
        }
        
        /**
         * Sets the "TXN_TYPE" element
         */
        public void setTXNTYPE(java.lang.String txntype)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TXNTYPE$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TXNTYPE$10);
                }
                target.setStringValue(txntype);
            }
        }
        
        /**
         * Sets (as xml) the "TXN_TYPE" element
         */
        public void xsetTXNTYPE(org.apache.xmlbeans.XmlString txntype)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TXNTYPE$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TXNTYPE$10);
                }
                target.set(txntype);
            }
        }
        
        /**
         * Unsets the "TXN_TYPE" element
         */
        public void unsetTXNTYPE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(TXNTYPE$10, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BOOKDATE$12, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BOOKDATE$12, 0);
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
                return get_store().count_elements(BOOKDATE$12) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BOOKDATE$12, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BOOKDATE$12);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BOOKDATE$12, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BOOKDATE$12);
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
                get_store().remove_element(BOOKDATE$12, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$14, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(VALUEDATE$14, 0);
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
                return get_store().count_elements(VALUEDATE$14) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$14, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VALUEDATE$14);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(VALUEDATE$14, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(VALUEDATE$14);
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
                get_store().remove_element(VALUEDATE$14, 0);
            }
        }
        
        /**
         * Gets the "BRANCH" element
         */
        public java.lang.String getBRANCH()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCH$16, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BRANCH" element
         */
        public org.apache.xmlbeans.XmlString xgetBRANCH()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCH$16, 0);
                return target;
            }
        }
        
        /**
         * True if has "BRANCH" element
         */
        public boolean isSetBRANCH()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BRANCH$16) != 0;
            }
        }
        
        /**
         * Sets the "BRANCH" element
         */
        public void setBRANCH(java.lang.String branch)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCH$16, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCH$16);
                }
                target.setStringValue(branch);
            }
        }
        
        /**
         * Sets (as xml) the "BRANCH" element
         */
        public void xsetBRANCH(org.apache.xmlbeans.XmlString branch)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCH$16, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BRANCH$16);
                }
                target.set(branch);
            }
        }
        
        /**
         * Unsets the "BRANCH" element
         */
        public void unsetBRANCH()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BRANCH$16, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROFITCNTR$18, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROFITCNTR$18, 0);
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
                return get_store().count_elements(PROFITCNTR$18) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROFITCNTR$18, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROFITCNTR$18);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROFITCNTR$18, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PROFITCNTR$18);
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
                get_store().remove_element(PROFITCNTR$18, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCACCID$20, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCACCID$20, 0);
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
                return get_store().count_elements(SRCACCID$20) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCACCID$20, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SRCACCID$20);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCACCID$20, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SRCACCID$20);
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
                get_store().remove_element(SRCACCID$20, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCCURR$22, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCCURR$22, 0);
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
                return get_store().count_elements(SRCCURR$22) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCCURR$22, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SRCCURR$22);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCCURR$22, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SRCCURR$22);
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
                get_store().remove_element(SRCCURR$22, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCAMT$24, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCAMT$24, 0);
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
                return get_store().count_elements(SRCAMT$24) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCAMT$24, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SRCAMT$24);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCAMT$24, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SRCAMT$24);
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
                get_store().remove_element(SRCAMT$24, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCNARR$26, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCNARR$26, 0);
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
                return get_store().count_elements(SRCNARR$26) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCNARR$26, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SRCNARR$26);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCNARR$26, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SRCNARR$26);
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
                get_store().remove_element(SRCNARR$26, 0);
            }
        }
        
        /**
         * Gets the "BEN_NAME" element
         */
        public java.lang.String getBENNAME()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENNAME$28, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BEN_NAME" element
         */
        public org.apache.xmlbeans.XmlString xgetBENNAME()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENNAME$28, 0);
                return target;
            }
        }
        
        /**
         * True if has "BEN_NAME" element
         */
        public boolean isSetBENNAME()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BENNAME$28) != 0;
            }
        }
        
        /**
         * Sets the "BEN_NAME" element
         */
        public void setBENNAME(java.lang.String benname)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENNAME$28, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENNAME$28);
                }
                target.setStringValue(benname);
            }
        }
        
        /**
         * Sets (as xml) the "BEN_NAME" element
         */
        public void xsetBENNAME(org.apache.xmlbeans.XmlString benname)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENNAME$28, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BENNAME$28);
                }
                target.set(benname);
            }
        }
        
        /**
         * Unsets the "BEN_NAME" element
         */
        public void unsetBENNAME()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BENNAME$28, 0);
            }
        }
        
        /**
         * Gets the "BEN_ACC" element
         */
        public java.lang.String getBENACC()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENACC$30, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BEN_ACC" element
         */
        public org.apache.xmlbeans.XmlString xgetBENACC()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENACC$30, 0);
                return target;
            }
        }
        
        /**
         * True if has "BEN_ACC" element
         */
        public boolean isSetBENACC()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BENACC$30) != 0;
            }
        }
        
        /**
         * Sets the "BEN_ACC" element
         */
        public void setBENACC(java.lang.String benacc)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENACC$30, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENACC$30);
                }
                target.setStringValue(benacc);
            }
        }
        
        /**
         * Sets (as xml) the "BEN_ACC" element
         */
        public void xsetBENACC(org.apache.xmlbeans.XmlString benacc)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENACC$30, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BENACC$30);
                }
                target.set(benacc);
            }
        }
        
        /**
         * Unsets the "BEN_ACC" element
         */
        public void unsetBENACC()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BENACC$30, 0);
            }
        }
        
        /**
         * Gets the "BEN_ADDR_1" element
         */
        public java.lang.String getBENADDR1()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENADDR1$32, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BEN_ADDR_1" element
         */
        public org.apache.xmlbeans.XmlString xgetBENADDR1()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENADDR1$32, 0);
                return target;
            }
        }
        
        /**
         * True if has "BEN_ADDR_1" element
         */
        public boolean isSetBENADDR1()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BENADDR1$32) != 0;
            }
        }
        
        /**
         * Sets the "BEN_ADDR_1" element
         */
        public void setBENADDR1(java.lang.String benaddr1)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENADDR1$32, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENADDR1$32);
                }
                target.setStringValue(benaddr1);
            }
        }
        
        /**
         * Sets (as xml) the "BEN_ADDR_1" element
         */
        public void xsetBENADDR1(org.apache.xmlbeans.XmlString benaddr1)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENADDR1$32, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BENADDR1$32);
                }
                target.set(benaddr1);
            }
        }
        
        /**
         * Unsets the "BEN_ADDR_1" element
         */
        public void unsetBENADDR1()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BENADDR1$32, 0);
            }
        }
        
        /**
         * Gets the "BEN_ADDR_2" element
         */
        public java.lang.String getBENADDR2()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENADDR2$34, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BEN_ADDR_2" element
         */
        public org.apache.xmlbeans.XmlString xgetBENADDR2()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENADDR2$34, 0);
                return target;
            }
        }
        
        /**
         * True if has "BEN_ADDR_2" element
         */
        public boolean isSetBENADDR2()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BENADDR2$34) != 0;
            }
        }
        
        /**
         * Sets the "BEN_ADDR_2" element
         */
        public void setBENADDR2(java.lang.String benaddr2)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENADDR2$34, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENADDR2$34);
                }
                target.setStringValue(benaddr2);
            }
        }
        
        /**
         * Sets (as xml) the "BEN_ADDR_2" element
         */
        public void xsetBENADDR2(org.apache.xmlbeans.XmlString benaddr2)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENADDR2$34, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BENADDR2$34);
                }
                target.set(benaddr2);
            }
        }
        
        /**
         * Unsets the "BEN_ADDR_2" element
         */
        public void unsetBENADDR2()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BENADDR2$34, 0);
            }
        }
        
        /**
         * Gets the "BEN_ADDR_3" element
         */
        public java.lang.String getBENADDR3()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENADDR3$36, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BEN_ADDR_3" element
         */
        public org.apache.xmlbeans.XmlString xgetBENADDR3()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENADDR3$36, 0);
                return target;
            }
        }
        
        /**
         * True if has "BEN_ADDR_3" element
         */
        public boolean isSetBENADDR3()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BENADDR3$36) != 0;
            }
        }
        
        /**
         * Sets the "BEN_ADDR_3" element
         */
        public void setBENADDR3(java.lang.String benaddr3)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENADDR3$36, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENADDR3$36);
                }
                target.setStringValue(benaddr3);
            }
        }
        
        /**
         * Sets (as xml) the "BEN_ADDR_3" element
         */
        public void xsetBENADDR3(org.apache.xmlbeans.XmlString benaddr3)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENADDR3$36, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BENADDR3$36);
                }
                target.set(benaddr3);
            }
        }
        
        /**
         * Unsets the "BEN_ADDR_3" element
         */
        public void unsetBENADDR3()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BENADDR3$36, 0);
            }
        }
        
        /**
         * Gets the "BEN_ADDR_CITY" element
         */
        public java.lang.String getBENADDRCITY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENADDRCITY$38, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BEN_ADDR_CITY" element
         */
        public org.apache.xmlbeans.XmlString xgetBENADDRCITY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENADDRCITY$38, 0);
                return target;
            }
        }
        
        /**
         * True if has "BEN_ADDR_CITY" element
         */
        public boolean isSetBENADDRCITY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BENADDRCITY$38) != 0;
            }
        }
        
        /**
         * Sets the "BEN_ADDR_CITY" element
         */
        public void setBENADDRCITY(java.lang.String benaddrcity)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENADDRCITY$38, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENADDRCITY$38);
                }
                target.setStringValue(benaddrcity);
            }
        }
        
        /**
         * Sets (as xml) the "BEN_ADDR_CITY" element
         */
        public void xsetBENADDRCITY(org.apache.xmlbeans.XmlString benaddrcity)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENADDRCITY$38, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BENADDRCITY$38);
                }
                target.set(benaddrcity);
            }
        }
        
        /**
         * Unsets the "BEN_ADDR_CITY" element
         */
        public void unsetBENADDRCITY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BENADDRCITY$38, 0);
            }
        }
        
        /**
         * Gets the "BEN_ADDR_CNTRY" element
         */
        public java.lang.String getBENADDRCNTRY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENADDRCNTRY$40, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BEN_ADDR_CNTRY" element
         */
        public org.apache.xmlbeans.XmlString xgetBENADDRCNTRY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENADDRCNTRY$40, 0);
                return target;
            }
        }
        
        /**
         * True if has "BEN_ADDR_CNTRY" element
         */
        public boolean isSetBENADDRCNTRY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BENADDRCNTRY$40) != 0;
            }
        }
        
        /**
         * Sets the "BEN_ADDR_CNTRY" element
         */
        public void setBENADDRCNTRY(java.lang.String benaddrcntry)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENADDRCNTRY$40, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENADDRCNTRY$40);
                }
                target.setStringValue(benaddrcntry);
            }
        }
        
        /**
         * Sets (as xml) the "BEN_ADDR_CNTRY" element
         */
        public void xsetBENADDRCNTRY(org.apache.xmlbeans.XmlString benaddrcntry)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENADDRCNTRY$40, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BENADDRCNTRY$40);
                }
                target.set(benaddrcntry);
            }
        }
        
        /**
         * Unsets the "BEN_ADDR_CNTRY" element
         */
        public void unsetBENADDRCNTRY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BENADDRCNTRY$40, 0);
            }
        }
        
        /**
         * Gets the "CHARGE_IND" element
         */
        public java.lang.String getCHARGEIND()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEIND$42, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "CHARGE_IND" element
         */
        public org.apache.xmlbeans.XmlString xgetCHARGEIND()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHARGEIND$42, 0);
                return target;
            }
        }
        
        /**
         * True if has "CHARGE_IND" element
         */
        public boolean isSetCHARGEIND()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(CHARGEIND$42) != 0;
            }
        }
        
        /**
         * Sets the "CHARGE_IND" element
         */
        public void setCHARGEIND(java.lang.String chargeind)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEIND$42, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGEIND$42);
                }
                target.setStringValue(chargeind);
            }
        }
        
        /**
         * Sets (as xml) the "CHARGE_IND" element
         */
        public void xsetCHARGEIND(org.apache.xmlbeans.XmlString chargeind)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHARGEIND$42, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CHARGEIND$42);
                }
                target.set(chargeind);
            }
        }
        
        /**
         * Unsets the "CHARGE_IND" element
         */
        public void unsetCHARGEIND()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(CHARGEIND$42, 0);
            }
        }
        
        /**
         * Gets the "BEN_BK_NAME" element
         */
        public java.lang.String getBENBKNAME()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENBKNAME$44, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BEN_BK_NAME" element
         */
        public org.apache.xmlbeans.XmlString xgetBENBKNAME()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENBKNAME$44, 0);
                return target;
            }
        }
        
        /**
         * True if has "BEN_BK_NAME" element
         */
        public boolean isSetBENBKNAME()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BENBKNAME$44) != 0;
            }
        }
        
        /**
         * Sets the "BEN_BK_NAME" element
         */
        public void setBENBKNAME(java.lang.String benbkname)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENBKNAME$44, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENBKNAME$44);
                }
                target.setStringValue(benbkname);
            }
        }
        
        /**
         * Sets (as xml) the "BEN_BK_NAME" element
         */
        public void xsetBENBKNAME(org.apache.xmlbeans.XmlString benbkname)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENBKNAME$44, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BENBKNAME$44);
                }
                target.set(benbkname);
            }
        }
        
        /**
         * Unsets the "BEN_BK_NAME" element
         */
        public void unsetBENBKNAME()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BENBKNAME$44, 0);
            }
        }
        
        /**
         * Gets the "BEN_BIC_CD" element
         */
        public java.lang.String getBENBICCD()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENBICCD$46, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BEN_BIC_CD" element
         */
        public org.apache.xmlbeans.XmlString xgetBENBICCD()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENBICCD$46, 0);
                return target;
            }
        }
        
        /**
         * True if has "BEN_BIC_CD" element
         */
        public boolean isSetBENBICCD()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BENBICCD$46) != 0;
            }
        }
        
        /**
         * Sets the "BEN_BIC_CD" element
         */
        public void setBENBICCD(java.lang.String benbiccd)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENBICCD$46, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENBICCD$46);
                }
                target.setStringValue(benbiccd);
            }
        }
        
        /**
         * Sets (as xml) the "BEN_BIC_CD" element
         */
        public void xsetBENBICCD(org.apache.xmlbeans.XmlString benbiccd)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENBICCD$46, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BENBICCD$46);
                }
                target.set(benbiccd);
            }
        }
        
        /**
         * Unsets the "BEN_BIC_CD" element
         */
        public void unsetBENBICCD()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BENBICCD$46, 0);
            }
        }
        
        /**
         * Gets the "BEN_BK_SORT_CD" element
         */
        public java.lang.String getBENBKSORTCD()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENBKSORTCD$48, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BEN_BK_SORT_CD" element
         */
        public org.apache.xmlbeans.XmlString xgetBENBKSORTCD()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENBKSORTCD$48, 0);
                return target;
            }
        }
        
        /**
         * True if has "BEN_BK_SORT_CD" element
         */
        public boolean isSetBENBKSORTCD()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BENBKSORTCD$48) != 0;
            }
        }
        
        /**
         * Sets the "BEN_BK_SORT_CD" element
         */
        public void setBENBKSORTCD(java.lang.String benbksortcd)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENBKSORTCD$48, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENBKSORTCD$48);
                }
                target.setStringValue(benbksortcd);
            }
        }
        
        /**
         * Sets (as xml) the "BEN_BK_SORT_CD" element
         */
        public void xsetBENBKSORTCD(org.apache.xmlbeans.XmlString benbksortcd)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENBKSORTCD$48, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BENBKSORTCD$48);
                }
                target.set(benbksortcd);
            }
        }
        
        /**
         * Unsets the "BEN_BK_SORT_CD" element
         */
        public void unsetBENBKSORTCD()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BENBKSORTCD$48, 0);
            }
        }
        
        /**
         * Gets the "BEN_BK_BRANCH" element
         */
        public java.lang.String getBENBKBRANCH()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENBKBRANCH$50, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BEN_BK_BRANCH" element
         */
        public org.apache.xmlbeans.XmlString xgetBENBKBRANCH()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENBKBRANCH$50, 0);
                return target;
            }
        }
        
        /**
         * True if has "BEN_BK_BRANCH" element
         */
        public boolean isSetBENBKBRANCH()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BENBKBRANCH$50) != 0;
            }
        }
        
        /**
         * Sets the "BEN_BK_BRANCH" element
         */
        public void setBENBKBRANCH(java.lang.String benbkbranch)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENBKBRANCH$50, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENBKBRANCH$50);
                }
                target.setStringValue(benbkbranch);
            }
        }
        
        /**
         * Sets (as xml) the "BEN_BK_BRANCH" element
         */
        public void xsetBENBKBRANCH(org.apache.xmlbeans.XmlString benbkbranch)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENBKBRANCH$50, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BENBKBRANCH$50);
                }
                target.set(benbkbranch);
            }
        }
        
        /**
         * Unsets the "BEN_BK_BRANCH" element
         */
        public void unsetBENBKBRANCH()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BENBKBRANCH$50, 0);
            }
        }
        
        /**
         * Gets the "BEN_BK_BRN_CD" element
         */
        public java.lang.String getBENBKBRNCD()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENBKBRNCD$52, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BEN_BK_BRN_CD" element
         */
        public org.apache.xmlbeans.XmlString xgetBENBKBRNCD()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENBKBRNCD$52, 0);
                return target;
            }
        }
        
        /**
         * True if has "BEN_BK_BRN_CD" element
         */
        public boolean isSetBENBKBRNCD()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BENBKBRNCD$52) != 0;
            }
        }
        
        /**
         * Sets the "BEN_BK_BRN_CD" element
         */
        public void setBENBKBRNCD(java.lang.String benbkbrncd)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENBKBRNCD$52, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENBKBRNCD$52);
                }
                target.setStringValue(benbkbrncd);
            }
        }
        
        /**
         * Sets (as xml) the "BEN_BK_BRN_CD" element
         */
        public void xsetBENBKBRNCD(org.apache.xmlbeans.XmlString benbkbrncd)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENBKBRNCD$52, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BENBKBRNCD$52);
                }
                target.set(benbkbrncd);
            }
        }
        
        /**
         * Unsets the "BEN_BK_BRN_CD" element
         */
        public void unsetBENBKBRNCD()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BENBKBRNCD$52, 0);
            }
        }
        
        /**
         * Gets the "BEN_NARRATIVE" element
         */
        public java.lang.String getBENNARRATIVE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENNARRATIVE$54, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BEN_NARRATIVE" element
         */
        public org.apache.xmlbeans.XmlString xgetBENNARRATIVE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENNARRATIVE$54, 0);
                return target;
            }
        }
        
        /**
         * True if has "BEN_NARRATIVE" element
         */
        public boolean isSetBENNARRATIVE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BENNARRATIVE$54) != 0;
            }
        }
        
        /**
         * Sets the "BEN_NARRATIVE" element
         */
        public void setBENNARRATIVE(java.lang.String bennarrative)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENNARRATIVE$54, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENNARRATIVE$54);
                }
                target.setStringValue(bennarrative);
            }
        }
        
        /**
         * Sets (as xml) the "BEN_NARRATIVE" element
         */
        public void xsetBENNARRATIVE(org.apache.xmlbeans.XmlString bennarrative)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENNARRATIVE$54, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BENNARRATIVE$54);
                }
                target.set(bennarrative);
            }
        }
        
        /**
         * Unsets the "BEN_NARRATIVE" element
         */
        public void unsetBENNARRATIVE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BENNARRATIVE$54, 0);
            }
        }
        
        /**
         * Gets the "BEN_OUR_CHARGES" element
         */
        public java.lang.String getBENOURCHARGES()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENOURCHARGES$56, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BEN_OUR_CHARGES" element
         */
        public org.apache.xmlbeans.XmlString xgetBENOURCHARGES()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENOURCHARGES$56, 0);
                return target;
            }
        }
        
        /**
         * True if has "BEN_OUR_CHARGES" element
         */
        public boolean isSetBENOURCHARGES()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BENOURCHARGES$56) != 0;
            }
        }
        
        /**
         * Sets the "BEN_OUR_CHARGES" element
         */
        public void setBENOURCHARGES(java.lang.String benourcharges)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENOURCHARGES$56, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENOURCHARGES$56);
                }
                target.setStringValue(benourcharges);
            }
        }
        
        /**
         * Sets (as xml) the "BEN_OUR_CHARGES" element
         */
        public void xsetBENOURCHARGES(org.apache.xmlbeans.XmlString benourcharges)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENOURCHARGES$56, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BENOURCHARGES$56);
                }
                target.set(benourcharges);
            }
        }
        
        /**
         * Unsets the "BEN_OUR_CHARGES" element
         */
        public void unsetBENOURCHARGES()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BENOURCHARGES$56, 0);
            }
        }
        
        /**
         * Gets the "COMMISSION_CODE" element
         */
        public java.lang.String getCOMMISSIONCODE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONCODE$58, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "COMMISSION_CODE" element
         */
        public org.apache.xmlbeans.XmlString xgetCOMMISSIONCODE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONCODE$58, 0);
                return target;
            }
        }
        
        /**
         * True if has "COMMISSION_CODE" element
         */
        public boolean isSetCOMMISSIONCODE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(COMMISSIONCODE$58) != 0;
            }
        }
        
        /**
         * Sets the "COMMISSION_CODE" element
         */
        public void setCOMMISSIONCODE(java.lang.String commissioncode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONCODE$58, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONCODE$58);
                }
                target.setStringValue(commissioncode);
            }
        }
        
        /**
         * Sets (as xml) the "COMMISSION_CODE" element
         */
        public void xsetCOMMISSIONCODE(org.apache.xmlbeans.XmlString commissioncode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONCODE$58, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COMMISSIONCODE$58);
                }
                target.set(commissioncode);
            }
        }
        
        /**
         * Unsets the "COMMISSION_CODE" element
         */
        public void unsetCOMMISSIONCODE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(COMMISSIONCODE$58, 0);
            }
        }
        
        /**
         * Gets the "COMMISSION_TYPE" element
         */
        public java.lang.String getCOMMISSIONTYPE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONTYPE$60, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "COMMISSION_TYPE" element
         */
        public org.apache.xmlbeans.XmlString xgetCOMMISSIONTYPE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONTYPE$60, 0);
                return target;
            }
        }
        
        /**
         * True if has "COMMISSION_TYPE" element
         */
        public boolean isSetCOMMISSIONTYPE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(COMMISSIONTYPE$60) != 0;
            }
        }
        
        /**
         * Sets the "COMMISSION_TYPE" element
         */
        public void setCOMMISSIONTYPE(java.lang.String commissiontype)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONTYPE$60, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONTYPE$60);
                }
                target.setStringValue(commissiontype);
            }
        }
        
        /**
         * Sets (as xml) the "COMMISSION_TYPE" element
         */
        public void xsetCOMMISSIONTYPE(org.apache.xmlbeans.XmlString commissiontype)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONTYPE$60, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COMMISSIONTYPE$60);
                }
                target.set(commissiontype);
            }
        }
        
        /**
         * Unsets the "COMMISSION_TYPE" element
         */
        public void unsetCOMMISSIONTYPE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(COMMISSIONTYPE$60, 0);
            }
        }
        
        /**
         * Gets the "COMMISSION_AMOUNT" element
         */
        public java.lang.String getCOMMISSIONAMOUNT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONAMOUNT$62, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "COMMISSION_AMOUNT" element
         */
        public org.apache.xmlbeans.XmlString xgetCOMMISSIONAMOUNT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONAMOUNT$62, 0);
                return target;
            }
        }
        
        /**
         * True if has "COMMISSION_AMOUNT" element
         */
        public boolean isSetCOMMISSIONAMOUNT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(COMMISSIONAMOUNT$62) != 0;
            }
        }
        
        /**
         * Sets the "COMMISSION_AMOUNT" element
         */
        public void setCOMMISSIONAMOUNT(java.lang.String commissionamount)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONAMOUNT$62, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONAMOUNT$62);
                }
                target.setStringValue(commissionamount);
            }
        }
        
        /**
         * Sets (as xml) the "COMMISSION_AMOUNT" element
         */
        public void xsetCOMMISSIONAMOUNT(org.apache.xmlbeans.XmlString commissionamount)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONAMOUNT$62, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COMMISSIONAMOUNT$62);
                }
                target.set(commissionamount);
            }
        }
        
        /**
         * Unsets the "COMMISSION_AMOUNT" element
         */
        public void unsetCOMMISSIONAMOUNT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(COMMISSIONAMOUNT$62, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GTSCONTROL$64, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GTSCONTROL$64, 0);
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
                return get_store().count_elements(GTSCONTROL$64) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GTSCONTROL$64, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GTSCONTROL$64);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GTSCONTROL$64, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(GTSCONTROL$64);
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
                get_store().remove_element(GTSCONTROL$64, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHFLAG$66, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AUTHFLAG$66, 0);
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
                return get_store().count_elements(AUTHFLAG$66) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHFLAG$66, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AUTHFLAG$66);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AUTHFLAG$66, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(AUTHFLAG$66);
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
                get_store().remove_element(AUTHFLAG$66, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ODTYPE$68, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ODTYPE$68, 0);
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
                return get_store().count_elements(ODTYPE$68) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ODTYPE$68, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ODTYPE$68);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ODTYPE$68, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ODTYPE$68);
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
                get_store().remove_element(ODTYPE$68, 0);
            }
        }
        
        /**
         * Gets the "ORDERING_CUST" element
         */
        public java.lang.String getORDERINGCUST()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERINGCUST$70, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "ORDERING_CUST" element
         */
        public org.apache.xmlbeans.XmlString xgetORDERINGCUST()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ORDERINGCUST$70, 0);
                return target;
            }
        }
        
        /**
         * True if has "ORDERING_CUST" element
         */
        public boolean isSetORDERINGCUST()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(ORDERINGCUST$70) != 0;
            }
        }
        
        /**
         * Sets the "ORDERING_CUST" element
         */
        public void setORDERINGCUST(java.lang.String orderingcust)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERINGCUST$70, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERINGCUST$70);
                }
                target.setStringValue(orderingcust);
            }
        }
        
        /**
         * Sets (as xml) the "ORDERING_CUST" element
         */
        public void xsetORDERINGCUST(org.apache.xmlbeans.XmlString orderingcust)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ORDERINGCUST$70, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ORDERINGCUST$70);
                }
                target.set(orderingcust);
            }
        }
        
        /**
         * Unsets the "ORDERING_CUST" element
         */
        public void unsetORDERINGCUST()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(ORDERINGCUST$70, 0);
            }
        }
        
        /**
         * Gets the "ORDERING_BANK" element
         */
        public java.lang.String getORDERINGBANK()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERINGBANK$72, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "ORDERING_BANK" element
         */
        public org.apache.xmlbeans.XmlString xgetORDERINGBANK()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ORDERINGBANK$72, 0);
                return target;
            }
        }
        
        /**
         * True if has "ORDERING_BANK" element
         */
        public boolean isSetORDERINGBANK()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(ORDERINGBANK$72) != 0;
            }
        }
        
        /**
         * Sets the "ORDERING_BANK" element
         */
        public void setORDERINGBANK(java.lang.String orderingbank)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERINGBANK$72, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERINGBANK$72);
                }
                target.setStringValue(orderingbank);
            }
        }
        
        /**
         * Sets (as xml) the "ORDERING_BANK" element
         */
        public void xsetORDERINGBANK(org.apache.xmlbeans.XmlString orderingbank)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ORDERINGBANK$72, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ORDERINGBANK$72);
                }
                target.set(orderingbank);
            }
        }
        
        /**
         * Unsets the "ORDERING_BANK" element
         */
        public void unsetORDERINGBANK()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(ORDERINGBANK$72, 0);
            }
        }
        
        /**
         * Gets the "CREDIT_ACCT_NO" element
         */
        public java.lang.String getCREDITACCTNO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITACCTNO$74, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "CREDIT_ACCT_NO" element
         */
        public org.apache.xmlbeans.XmlString xgetCREDITACCTNO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CREDITACCTNO$74, 0);
                return target;
            }
        }
        
        /**
         * True if has "CREDIT_ACCT_NO" element
         */
        public boolean isSetCREDITACCTNO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(CREDITACCTNO$74) != 0;
            }
        }
        
        /**
         * Sets the "CREDIT_ACCT_NO" element
         */
        public void setCREDITACCTNO(java.lang.String creditacctno)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITACCTNO$74, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CREDITACCTNO$74);
                }
                target.setStringValue(creditacctno);
            }
        }
        
        /**
         * Sets (as xml) the "CREDIT_ACCT_NO" element
         */
        public void xsetCREDITACCTNO(org.apache.xmlbeans.XmlString creditacctno)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CREDITACCTNO$74, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CREDITACCTNO$74);
                }
                target.set(creditacctno);
            }
        }
        
        /**
         * Unsets the "CREDIT_ACCT_NO" element
         */
        public void unsetCREDITACCTNO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(CREDITACCTNO$74, 0);
            }
        }
        
        /**
         * Gets the "CUSTOMER_SPREAD" element
         */
        public java.lang.String getCUSTOMERSPREAD()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CUSTOMERSPREAD$76, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "CUSTOMER_SPREAD" element
         */
        public org.apache.xmlbeans.XmlString xgetCUSTOMERSPREAD()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CUSTOMERSPREAD$76, 0);
                return target;
            }
        }
        
        /**
         * True if has "CUSTOMER_SPREAD" element
         */
        public boolean isSetCUSTOMERSPREAD()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(CUSTOMERSPREAD$76) != 0;
            }
        }
        
        /**
         * Sets the "CUSTOMER_SPREAD" element
         */
        public void setCUSTOMERSPREAD(java.lang.String customerspread)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CUSTOMERSPREAD$76, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CUSTOMERSPREAD$76);
                }
                target.setStringValue(customerspread);
            }
        }
        
        /**
         * Sets (as xml) the "CUSTOMER_SPREAD" element
         */
        public void xsetCUSTOMERSPREAD(org.apache.xmlbeans.XmlString customerspread)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CUSTOMERSPREAD$76, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CUSTOMERSPREAD$76);
                }
                target.set(customerspread);
            }
        }
        
        /**
         * Unsets the "CUSTOMER_SPREAD" element
         */
        public void unsetCUSTOMERSPREAD()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(CUSTOMERSPREAD$76, 0);
            }
        }
        
        /**
         * Gets the "CUSTOMER_RATE" element
         */
        public java.lang.String getCUSTOMERRATE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CUSTOMERRATE$78, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "CUSTOMER_RATE" element
         */
        public org.apache.xmlbeans.XmlString xgetCUSTOMERRATE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CUSTOMERRATE$78, 0);
                return target;
            }
        }
        
        /**
         * True if has "CUSTOMER_RATE" element
         */
        public boolean isSetCUSTOMERRATE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(CUSTOMERRATE$78) != 0;
            }
        }
        
        /**
         * Sets the "CUSTOMER_RATE" element
         */
        public void setCUSTOMERRATE(java.lang.String customerrate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CUSTOMERRATE$78, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CUSTOMERRATE$78);
                }
                target.setStringValue(customerrate);
            }
        }
        
        /**
         * Sets (as xml) the "CUSTOMER_RATE" element
         */
        public void xsetCUSTOMERRATE(org.apache.xmlbeans.XmlString customerrate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CUSTOMERRATE$78, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CUSTOMERRATE$78);
                }
                target.set(customerrate);
            }
        }
        
        /**
         * Unsets the "CUSTOMER_RATE" element
         */
        public void unsetCUSTOMERRATE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(CUSTOMERRATE$78, 0);
            }
        }
        
        /**
         * Gets the "FREE_MARKT_CODE" element
         */
        public java.lang.String getFREEMARKTCODE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FREEMARKTCODE$80, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FREE_MARKT_CODE" element
         */
        public org.apache.xmlbeans.XmlString xgetFREEMARKTCODE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FREEMARKTCODE$80, 0);
                return target;
            }
        }
        
        /**
         * True if has "FREE_MARKT_CODE" element
         */
        public boolean isSetFREEMARKTCODE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(FREEMARKTCODE$80) != 0;
            }
        }
        
        /**
         * Sets the "FREE_MARKT_CODE" element
         */
        public void setFREEMARKTCODE(java.lang.String freemarktcode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FREEMARKTCODE$80, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FREEMARKTCODE$80);
                }
                target.setStringValue(freemarktcode);
            }
        }
        
        /**
         * Sets (as xml) the "FREE_MARKT_CODE" element
         */
        public void xsetFREEMARKTCODE(org.apache.xmlbeans.XmlString freemarktcode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FREEMARKTCODE$80, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FREEMARKTCODE$80);
                }
                target.set(freemarktcode);
            }
        }
        
        /**
         * Unsets the "FREE_MARKT_CODE" element
         */
        public void unsetFREEMARKTCODE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(FREEMARKTCODE$80, 0);
            }
        }
        
        /**
         * Gets the "FT_NARRATIVE" element
         */
        public java.lang.String getFTNARRATIVE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FTNARRATIVE$82, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FT_NARRATIVE" element
         */
        public org.apache.xmlbeans.XmlString xgetFTNARRATIVE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FTNARRATIVE$82, 0);
                return target;
            }
        }
        
        /**
         * True if has "FT_NARRATIVE" element
         */
        public boolean isSetFTNARRATIVE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(FTNARRATIVE$82) != 0;
            }
        }
        
        /**
         * Sets the "FT_NARRATIVE" element
         */
        public void setFTNARRATIVE(java.lang.String ftnarrative)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FTNARRATIVE$82, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FTNARRATIVE$82);
                }
                target.setStringValue(ftnarrative);
            }
        }
        
        /**
         * Sets (as xml) the "FT_NARRATIVE" element
         */
        public void xsetFTNARRATIVE(org.apache.xmlbeans.XmlString ftnarrative)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FTNARRATIVE$82, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FTNARRATIVE$82);
                }
                target.set(ftnarrative);
            }
        }
        
        /**
         * Unsets the "FT_NARRATIVE" element
         */
        public void unsetFTNARRATIVE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(FTNARRATIVE$82, 0);
            }
        }
        
        /**
         * Gets the "INTERMED_BANK_ACCT" element
         */
        public java.lang.String getINTERMEDBANKACCT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERMEDBANKACCT$84, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "INTERMED_BANK_ACCT" element
         */
        public org.apache.xmlbeans.XmlString xgetINTERMEDBANKACCT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INTERMEDBANKACCT$84, 0);
                return target;
            }
        }
        
        /**
         * True if has "INTERMED_BANK_ACCT" element
         */
        public boolean isSetINTERMEDBANKACCT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(INTERMEDBANKACCT$84) != 0;
            }
        }
        
        /**
         * Sets the "INTERMED_BANK_ACCT" element
         */
        public void setINTERMEDBANKACCT(java.lang.String intermedbankacct)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERMEDBANKACCT$84, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTERMEDBANKACCT$84);
                }
                target.setStringValue(intermedbankacct);
            }
        }
        
        /**
         * Sets (as xml) the "INTERMED_BANK_ACCT" element
         */
        public void xsetINTERMEDBANKACCT(org.apache.xmlbeans.XmlString intermedbankacct)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INTERMEDBANKACCT$84, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(INTERMEDBANKACCT$84);
                }
                target.set(intermedbankacct);
            }
        }
        
        /**
         * Unsets the "INTERMED_BANK_ACCT" element
         */
        public void unsetINTERMEDBANKACCT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(INTERMEDBANKACCT$84, 0);
            }
        }
        
        /**
         * Gets the "INTERMED_BANK" element
         */
        public java.lang.String getINTERMEDBANK()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERMEDBANK$86, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "INTERMED_BANK" element
         */
        public org.apache.xmlbeans.XmlString xgetINTERMEDBANK()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INTERMEDBANK$86, 0);
                return target;
            }
        }
        
        /**
         * True if has "INTERMED_BANK" element
         */
        public boolean isSetINTERMEDBANK()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(INTERMEDBANK$86) != 0;
            }
        }
        
        /**
         * Sets the "INTERMED_BANK" element
         */
        public void setINTERMEDBANK(java.lang.String intermedbank)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERMEDBANK$86, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTERMEDBANK$86);
                }
                target.setStringValue(intermedbank);
            }
        }
        
        /**
         * Sets (as xml) the "INTERMED_BANK" element
         */
        public void xsetINTERMEDBANK(org.apache.xmlbeans.XmlString intermedbank)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INTERMEDBANK$86, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(INTERMEDBANK$86);
                }
                target.set(intermedbank);
            }
        }
        
        /**
         * Unsets the "INTERMED_BANK" element
         */
        public void unsetINTERMEDBANK()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(INTERMEDBANK$86, 0);
            }
        }
        
        /**
         * Gets the "ACCT_WITH_BANK_ACC" element
         */
        public java.lang.String getACCTWITHBANKACC()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTWITHBANKACC$88, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "ACCT_WITH_BANK_ACC" element
         */
        public org.apache.xmlbeans.XmlString xgetACCTWITHBANKACC()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCTWITHBANKACC$88, 0);
                return target;
            }
        }
        
        /**
         * True if has "ACCT_WITH_BANK_ACC" element
         */
        public boolean isSetACCTWITHBANKACC()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(ACCTWITHBANKACC$88) != 0;
            }
        }
        
        /**
         * Sets the "ACCT_WITH_BANK_ACC" element
         */
        public void setACCTWITHBANKACC(java.lang.String acctwithbankacc)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTWITHBANKACC$88, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTWITHBANKACC$88);
                }
                target.setStringValue(acctwithbankacc);
            }
        }
        
        /**
         * Sets (as xml) the "ACCT_WITH_BANK_ACC" element
         */
        public void xsetACCTWITHBANKACC(org.apache.xmlbeans.XmlString acctwithbankacc)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCTWITHBANKACC$88, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCTWITHBANKACC$88);
                }
                target.set(acctwithbankacc);
            }
        }
        
        /**
         * Unsets the "ACCT_WITH_BANK_ACC" element
         */
        public void unsetACCTWITHBANKACC()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(ACCTWITHBANKACC$88, 0);
            }
        }
        
        /**
         * Gets the "ACCT_WITH_BANK" element
         */
        public java.lang.String getACCTWITHBANK()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTWITHBANK$90, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "ACCT_WITH_BANK" element
         */
        public org.apache.xmlbeans.XmlString xgetACCTWITHBANK()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCTWITHBANK$90, 0);
                return target;
            }
        }
        
        /**
         * True if has "ACCT_WITH_BANK" element
         */
        public boolean isSetACCTWITHBANK()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(ACCTWITHBANK$90) != 0;
            }
        }
        
        /**
         * Sets the "ACCT_WITH_BANK" element
         */
        public void setACCTWITHBANK(java.lang.String acctwithbank)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTWITHBANK$90, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTWITHBANK$90);
                }
                target.setStringValue(acctwithbank);
            }
        }
        
        /**
         * Sets (as xml) the "ACCT_WITH_BANK" element
         */
        public void xsetACCTWITHBANK(org.apache.xmlbeans.XmlString acctwithbank)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCTWITHBANK$90, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCTWITHBANK$90);
                }
                target.set(acctwithbank);
            }
        }
        
        /**
         * Unsets the "ACCT_WITH_BANK" element
         */
        public void unsetACCTWITHBANK()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(ACCTWITHBANK$90, 0);
            }
        }
        
        /**
         * Gets the "PAYMENT_DETAILS" element
         */
        public java.lang.String getPAYMENTDETAILS()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PAYMENTDETAILS$92, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "PAYMENT_DETAILS" element
         */
        public org.apache.xmlbeans.XmlString xgetPAYMENTDETAILS()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PAYMENTDETAILS$92, 0);
                return target;
            }
        }
        
        /**
         * True if has "PAYMENT_DETAILS" element
         */
        public boolean isSetPAYMENTDETAILS()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(PAYMENTDETAILS$92) != 0;
            }
        }
        
        /**
         * Sets the "PAYMENT_DETAILS" element
         */
        public void setPAYMENTDETAILS(java.lang.String paymentdetails)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PAYMENTDETAILS$92, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PAYMENTDETAILS$92);
                }
                target.setStringValue(paymentdetails);
            }
        }
        
        /**
         * Sets (as xml) the "PAYMENT_DETAILS" element
         */
        public void xsetPAYMENTDETAILS(org.apache.xmlbeans.XmlString paymentdetails)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PAYMENTDETAILS$92, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PAYMENTDETAILS$92);
                }
                target.set(paymentdetails);
            }
        }
        
        /**
         * Unsets the "PAYMENT_DETAILS" element
         */
        public void unsetPAYMENTDETAILS()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(PAYMENTDETAILS$92, 0);
            }
        }
        
        /**
         * Gets the "BK_TO_BK_OUT" element
         */
        public java.lang.String getBKTOBKOUT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BKTOBKOUT$94, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BK_TO_BK_OUT" element
         */
        public org.apache.xmlbeans.XmlString xgetBKTOBKOUT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BKTOBKOUT$94, 0);
                return target;
            }
        }
        
        /**
         * True if has "BK_TO_BK_OUT" element
         */
        public boolean isSetBKTOBKOUT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BKTOBKOUT$94) != 0;
            }
        }
        
        /**
         * Sets the "BK_TO_BK_OUT" element
         */
        public void setBKTOBKOUT(java.lang.String bktobkout)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BKTOBKOUT$94, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BKTOBKOUT$94);
                }
                target.setStringValue(bktobkout);
            }
        }
        
        /**
         * Sets (as xml) the "BK_TO_BK_OUT" element
         */
        public void xsetBKTOBKOUT(org.apache.xmlbeans.XmlString bktobkout)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BKTOBKOUT$94, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BKTOBKOUT$94);
                }
                target.set(bktobkout);
            }
        }
        
        /**
         * Unsets the "BK_TO_BK_OUT" element
         */
        public void unsetBKTOBKOUT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BKTOBKOUT$94, 0);
            }
        }
    }
}
