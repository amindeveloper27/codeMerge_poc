/*
 * An XML document type.
 * Localname: fundTransfer
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.FundTransferDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one fundTransfer(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class FundTransferDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.FundTransferDocument
{
    private static final long serialVersionUID = 1L;
    
    public FundTransferDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FUNDTRANSFER$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "fundTransfer");
    
    
    /**
     * Gets the "fundTransfer" element
     */
    public org.tempuri.FundTransferDocument.FundTransfer getFundTransfer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.FundTransferDocument.FundTransfer target = null;
            target = (org.tempuri.FundTransferDocument.FundTransfer)get_store().find_element_user(FUNDTRANSFER$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "fundTransfer" element
     */
    public void setFundTransfer(org.tempuri.FundTransferDocument.FundTransfer fundTransfer)
    {
        generatedSetterHelperImpl(fundTransfer, FUNDTRANSFER$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "fundTransfer" element
     */
    public org.tempuri.FundTransferDocument.FundTransfer addNewFundTransfer()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.FundTransferDocument.FundTransfer target = null;
            target = (org.tempuri.FundTransferDocument.FundTransfer)get_store().add_element_user(FUNDTRANSFER$0);
            return target;
        }
    }
    /**
     * An XML fundTransfer(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class FundTransferImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.FundTransferDocument.FundTransfer
    {
        private static final long serialVersionUID = 1L;
        
        public FundTransferImpl(org.apache.xmlbeans.SchemaType sType)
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
        private static final javax.xml.namespace.QName TXNTYPE$8 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "TXN_TYPE");
        private static final javax.xml.namespace.QName BOOKDATE$10 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BOOK_DATE");
        private static final javax.xml.namespace.QName VALUEDATE$12 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "VALUE_DATE");
        private static final javax.xml.namespace.QName BRANCH$14 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BRANCH");
        private static final javax.xml.namespace.QName PROFITCNTR$16 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "PROFIT_CNTR");
        private static final javax.xml.namespace.QName SRCACCID$18 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "SRC_ACC_ID");
        private static final javax.xml.namespace.QName SRCCURR$20 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "SRC_CURR");
        private static final javax.xml.namespace.QName SRCAMT$22 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "SRC_AMT");
        private static final javax.xml.namespace.QName SRCNARR$24 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "SRC_NARR");
        private static final javax.xml.namespace.QName TRGACCID$26 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "TRG_ACC_ID");
        private static final javax.xml.namespace.QName TRGCURR$28 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "TRG_CURR");
        private static final javax.xml.namespace.QName TRGAMT$30 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "TRG_AMT");
        private static final javax.xml.namespace.QName TRGNARR$32 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "TRG_NARR");
        private static final javax.xml.namespace.QName UTILCOMPANY$34 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "UTIL_COMPANY");
        private static final javax.xml.namespace.QName UTILACC$36 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "UTIL_ACC");
        private static final javax.xml.namespace.QName BILLREF$38 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BILL_REF");
        private static final javax.xml.namespace.QName CHTYPE$40 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "CH_TYPE");
        private static final javax.xml.namespace.QName CHAMT$42 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "CH_AMT");
        private static final javax.xml.namespace.QName CHFOR$44 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "CH_FOR");
        private static final javax.xml.namespace.QName CHCODE$46 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "CH_CODE");
        private static final javax.xml.namespace.QName CHCOMISSION$48 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "CH_COMISSION");
        private static final javax.xml.namespace.QName GTSCONTROL$50 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "GTS_CONTROL");
        private static final javax.xml.namespace.QName AUTHFLAG$52 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "AUTH_FLAG");
        private static final javax.xml.namespace.QName ODTYPE$54 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "OD_TYPE");
        private static final javax.xml.namespace.QName FUNCTIONID$56 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "FUNCTION_ID");
        
        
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
         * Gets the "TXN_TYPE" element
         */
        public java.lang.String getTXNTYPE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TXNTYPE$8, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TXNTYPE$8, 0);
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
                return get_store().count_elements(TXNTYPE$8) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TXNTYPE$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TXNTYPE$8);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TXNTYPE$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TXNTYPE$8);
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
                get_store().remove_element(TXNTYPE$8, 0);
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
         * Gets the "BRANCH" element
         */
        public java.lang.String getBRANCH()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCH$14, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCH$14, 0);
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
                return get_store().count_elements(BRANCH$14) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCH$14, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCH$14);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCH$14, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BRANCH$14);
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
                get_store().remove_element(BRANCH$14, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROFITCNTR$16, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROFITCNTR$16, 0);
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
                return get_store().count_elements(PROFITCNTR$16) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROFITCNTR$16, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROFITCNTR$16);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROFITCNTR$16, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PROFITCNTR$16);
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
                get_store().remove_element(PROFITCNTR$16, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCACCID$18, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCACCID$18, 0);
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
                return get_store().count_elements(SRCACCID$18) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCACCID$18, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SRCACCID$18);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCACCID$18, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SRCACCID$18);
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
                get_store().remove_element(SRCACCID$18, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCCURR$20, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCCURR$20, 0);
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
                return get_store().count_elements(SRCCURR$20) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCCURR$20, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SRCCURR$20);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCCURR$20, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SRCCURR$20);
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
                get_store().remove_element(SRCCURR$20, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCAMT$22, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCAMT$22, 0);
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
                return get_store().count_elements(SRCAMT$22) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCAMT$22, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SRCAMT$22);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCAMT$22, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SRCAMT$22);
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
                get_store().remove_element(SRCAMT$22, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCNARR$24, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCNARR$24, 0);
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
                return get_store().count_elements(SRCNARR$24) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SRCNARR$24, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SRCNARR$24);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SRCNARR$24, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SRCNARR$24);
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
                get_store().remove_element(SRCNARR$24, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRGACCID$26, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRGACCID$26, 0);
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
                return get_store().count_elements(TRGACCID$26) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRGACCID$26, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRGACCID$26);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRGACCID$26, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TRGACCID$26);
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
                get_store().remove_element(TRGACCID$26, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRGCURR$28, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRGCURR$28, 0);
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
                return get_store().count_elements(TRGCURR$28) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRGCURR$28, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRGCURR$28);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRGCURR$28, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TRGCURR$28);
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
                get_store().remove_element(TRGCURR$28, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRGAMT$30, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRGAMT$30, 0);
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
                return get_store().count_elements(TRGAMT$30) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRGAMT$30, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRGAMT$30);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRGAMT$30, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TRGAMT$30);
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
                get_store().remove_element(TRGAMT$30, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRGNARR$32, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRGNARR$32, 0);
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
                return get_store().count_elements(TRGNARR$32) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRGNARR$32, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRGNARR$32);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TRGNARR$32, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TRGNARR$32);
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
                get_store().remove_element(TRGNARR$32, 0);
            }
        }
        
        /**
         * Gets the "UTIL_COMPANY" element
         */
        public java.lang.String getUTILCOMPANY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UTILCOMPANY$34, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "UTIL_COMPANY" element
         */
        public org.apache.xmlbeans.XmlString xgetUTILCOMPANY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(UTILCOMPANY$34, 0);
                return target;
            }
        }
        
        /**
         * True if has "UTIL_COMPANY" element
         */
        public boolean isSetUTILCOMPANY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(UTILCOMPANY$34) != 0;
            }
        }
        
        /**
         * Sets the "UTIL_COMPANY" element
         */
        public void setUTILCOMPANY(java.lang.String utilcompany)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UTILCOMPANY$34, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(UTILCOMPANY$34);
                }
                target.setStringValue(utilcompany);
            }
        }
        
        /**
         * Sets (as xml) the "UTIL_COMPANY" element
         */
        public void xsetUTILCOMPANY(org.apache.xmlbeans.XmlString utilcompany)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(UTILCOMPANY$34, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(UTILCOMPANY$34);
                }
                target.set(utilcompany);
            }
        }
        
        /**
         * Unsets the "UTIL_COMPANY" element
         */
        public void unsetUTILCOMPANY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(UTILCOMPANY$34, 0);
            }
        }
        
        /**
         * Gets the "UTIL_ACC" element
         */
        public java.lang.String getUTILACC()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UTILACC$36, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "UTIL_ACC" element
         */
        public org.apache.xmlbeans.XmlString xgetUTILACC()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(UTILACC$36, 0);
                return target;
            }
        }
        
        /**
         * True if has "UTIL_ACC" element
         */
        public boolean isSetUTILACC()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(UTILACC$36) != 0;
            }
        }
        
        /**
         * Sets the "UTIL_ACC" element
         */
        public void setUTILACC(java.lang.String utilacc)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UTILACC$36, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(UTILACC$36);
                }
                target.setStringValue(utilacc);
            }
        }
        
        /**
         * Sets (as xml) the "UTIL_ACC" element
         */
        public void xsetUTILACC(org.apache.xmlbeans.XmlString utilacc)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(UTILACC$36, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(UTILACC$36);
                }
                target.set(utilacc);
            }
        }
        
        /**
         * Unsets the "UTIL_ACC" element
         */
        public void unsetUTILACC()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(UTILACC$36, 0);
            }
        }
        
        /**
         * Gets the "BILL_REF" element
         */
        public java.lang.String getBILLREF()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BILLREF$38, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BILL_REF" element
         */
        public org.apache.xmlbeans.XmlString xgetBILLREF()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BILLREF$38, 0);
                return target;
            }
        }
        
        /**
         * True if has "BILL_REF" element
         */
        public boolean isSetBILLREF()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BILLREF$38) != 0;
            }
        }
        
        /**
         * Sets the "BILL_REF" element
         */
        public void setBILLREF(java.lang.String billref)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BILLREF$38, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BILLREF$38);
                }
                target.setStringValue(billref);
            }
        }
        
        /**
         * Sets (as xml) the "BILL_REF" element
         */
        public void xsetBILLREF(org.apache.xmlbeans.XmlString billref)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BILLREF$38, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BILLREF$38);
                }
                target.set(billref);
            }
        }
        
        /**
         * Unsets the "BILL_REF" element
         */
        public void unsetBILLREF()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BILLREF$38, 0);
            }
        }
        
        /**
         * Gets the "CH_TYPE" element
         */
        public java.lang.String getCHTYPE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHTYPE$40, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "CH_TYPE" element
         */
        public org.apache.xmlbeans.XmlString xgetCHTYPE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHTYPE$40, 0);
                return target;
            }
        }
        
        /**
         * True if has "CH_TYPE" element
         */
        public boolean isSetCHTYPE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(CHTYPE$40) != 0;
            }
        }
        
        /**
         * Sets the "CH_TYPE" element
         */
        public void setCHTYPE(java.lang.String chtype)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHTYPE$40, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHTYPE$40);
                }
                target.setStringValue(chtype);
            }
        }
        
        /**
         * Sets (as xml) the "CH_TYPE" element
         */
        public void xsetCHTYPE(org.apache.xmlbeans.XmlString chtype)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHTYPE$40, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CHTYPE$40);
                }
                target.set(chtype);
            }
        }
        
        /**
         * Unsets the "CH_TYPE" element
         */
        public void unsetCHTYPE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(CHTYPE$40, 0);
            }
        }
        
        /**
         * Gets the "CH_AMT" element
         */
        public java.lang.String getCHAMT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHAMT$42, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "CH_AMT" element
         */
        public org.apache.xmlbeans.XmlString xgetCHAMT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHAMT$42, 0);
                return target;
            }
        }
        
        /**
         * True if has "CH_AMT" element
         */
        public boolean isSetCHAMT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(CHAMT$42) != 0;
            }
        }
        
        /**
         * Sets the "CH_AMT" element
         */
        public void setCHAMT(java.lang.String chamt)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHAMT$42, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHAMT$42);
                }
                target.setStringValue(chamt);
            }
        }
        
        /**
         * Sets (as xml) the "CH_AMT" element
         */
        public void xsetCHAMT(org.apache.xmlbeans.XmlString chamt)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHAMT$42, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CHAMT$42);
                }
                target.set(chamt);
            }
        }
        
        /**
         * Unsets the "CH_AMT" element
         */
        public void unsetCHAMT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(CHAMT$42, 0);
            }
        }
        
        /**
         * Gets the "CH_FOR" element
         */
        public java.lang.String getCHFOR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHFOR$44, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "CH_FOR" element
         */
        public org.apache.xmlbeans.XmlString xgetCHFOR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHFOR$44, 0);
                return target;
            }
        }
        
        /**
         * True if has "CH_FOR" element
         */
        public boolean isSetCHFOR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(CHFOR$44) != 0;
            }
        }
        
        /**
         * Sets the "CH_FOR" element
         */
        public void setCHFOR(java.lang.String chfor)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHFOR$44, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHFOR$44);
                }
                target.setStringValue(chfor);
            }
        }
        
        /**
         * Sets (as xml) the "CH_FOR" element
         */
        public void xsetCHFOR(org.apache.xmlbeans.XmlString chfor)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHFOR$44, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CHFOR$44);
                }
                target.set(chfor);
            }
        }
        
        /**
         * Unsets the "CH_FOR" element
         */
        public void unsetCHFOR()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(CHFOR$44, 0);
            }
        }
        
        /**
         * Gets the "CH_CODE" element
         */
        public java.lang.String getCHCODE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHCODE$46, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "CH_CODE" element
         */
        public org.apache.xmlbeans.XmlString xgetCHCODE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHCODE$46, 0);
                return target;
            }
        }
        
        /**
         * True if has "CH_CODE" element
         */
        public boolean isSetCHCODE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(CHCODE$46) != 0;
            }
        }
        
        /**
         * Sets the "CH_CODE" element
         */
        public void setCHCODE(java.lang.String chcode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHCODE$46, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHCODE$46);
                }
                target.setStringValue(chcode);
            }
        }
        
        /**
         * Sets (as xml) the "CH_CODE" element
         */
        public void xsetCHCODE(org.apache.xmlbeans.XmlString chcode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHCODE$46, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CHCODE$46);
                }
                target.set(chcode);
            }
        }
        
        /**
         * Unsets the "CH_CODE" element
         */
        public void unsetCHCODE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(CHCODE$46, 0);
            }
        }
        
        /**
         * Gets the "CH_COMISSION" element
         */
        public java.lang.String getCHCOMISSION()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHCOMISSION$48, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "CH_COMISSION" element
         */
        public org.apache.xmlbeans.XmlString xgetCHCOMISSION()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHCOMISSION$48, 0);
                return target;
            }
        }
        
        /**
         * True if has "CH_COMISSION" element
         */
        public boolean isSetCHCOMISSION()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(CHCOMISSION$48) != 0;
            }
        }
        
        /**
         * Sets the "CH_COMISSION" element
         */
        public void setCHCOMISSION(java.lang.String chcomission)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHCOMISSION$48, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHCOMISSION$48);
                }
                target.setStringValue(chcomission);
            }
        }
        
        /**
         * Sets (as xml) the "CH_COMISSION" element
         */
        public void xsetCHCOMISSION(org.apache.xmlbeans.XmlString chcomission)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHCOMISSION$48, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CHCOMISSION$48);
                }
                target.set(chcomission);
            }
        }
        
        /**
         * Unsets the "CH_COMISSION" element
         */
        public void unsetCHCOMISSION()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(CHCOMISSION$48, 0);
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
        
        /**
         * Gets the "FUNCTION_ID" element
         */
        public java.lang.String getFUNCTIONID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNCTIONID$56, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FUNCTION_ID" element
         */
        public org.apache.xmlbeans.XmlString xgetFUNCTIONID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FUNCTIONID$56, 0);
                return target;
            }
        }
        
        /**
         * True if has "FUNCTION_ID" element
         */
        public boolean isSetFUNCTIONID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(FUNCTIONID$56) != 0;
            }
        }
        
        /**
         * Sets the "FUNCTION_ID" element
         */
        public void setFUNCTIONID(java.lang.String functionid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNCTIONID$56, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FUNCTIONID$56);
                }
                target.setStringValue(functionid);
            }
        }
        
        /**
         * Sets (as xml) the "FUNCTION_ID" element
         */
        public void xsetFUNCTIONID(org.apache.xmlbeans.XmlString functionid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FUNCTIONID$56, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FUNCTIONID$56);
                }
                target.set(functionid);
            }
        }
        
        /**
         * Unsets the "FUNCTION_ID" element
         */
        public void unsetFUNCTIONID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(FUNCTIONID$56, 0);
            }
        }
    }
}
