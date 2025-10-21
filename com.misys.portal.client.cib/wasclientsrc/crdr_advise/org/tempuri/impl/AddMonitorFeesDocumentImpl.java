/*
 * An XML document type.
 * Localname: AddMonitorFees
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.AddMonitorFeesDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one AddMonitorFees(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class AddMonitorFeesDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.AddMonitorFeesDocument
{
    private static final long serialVersionUID = 1L;
    
    public AddMonitorFeesDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ADDMONITORFEES$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "AddMonitorFees");
    
    
    /**
     * Gets the "AddMonitorFees" element
     */
    public org.tempuri.AddMonitorFeesDocument.AddMonitorFees getAddMonitorFees()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.AddMonitorFeesDocument.AddMonitorFees target = null;
            target = (org.tempuri.AddMonitorFeesDocument.AddMonitorFees)get_store().find_element_user(ADDMONITORFEES$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AddMonitorFees" element
     */
    public void setAddMonitorFees(org.tempuri.AddMonitorFeesDocument.AddMonitorFees addMonitorFees)
    {
        generatedSetterHelperImpl(addMonitorFees, ADDMONITORFEES$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AddMonitorFees" element
     */
    public org.tempuri.AddMonitorFeesDocument.AddMonitorFees addNewAddMonitorFees()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.AddMonitorFeesDocument.AddMonitorFees target = null;
            target = (org.tempuri.AddMonitorFeesDocument.AddMonitorFees)get_store().add_element_user(ADDMONITORFEES$0);
            return target;
        }
    }
    /**
     * An XML AddMonitorFees(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class AddMonitorFeesImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.AddMonitorFeesDocument.AddMonitorFees
    {
        private static final long serialVersionUID = 1L;
        
        public AddMonitorFeesImpl(org.apache.xmlbeans.SchemaType sType)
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
        private static final javax.xml.namespace.QName CUSTOMERID$8 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "CUSTOMER_ID");
        private static final javax.xml.namespace.QName ACCOUNTID$10 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "ACCOUNT_ID");
        private static final javax.xml.namespace.QName FEESID$12 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "FEES_ID");
        private static final javax.xml.namespace.QName FEESAMT$14 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "FEES_AMT");
        private static final javax.xml.namespace.QName FEESCCY$16 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "FEES_CCY");
        private static final javax.xml.namespace.QName VALUEDATE$18 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "VALUE_DATE");
        private static final javax.xml.namespace.QName FUNCTIONID$20 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "FUNCTION_ID");
        private static final javax.xml.namespace.QName REPLACEFLAG$22 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "REPLACE_FLAG");
        private static final javax.xml.namespace.QName CREDITACCOUNTNUMBER$24 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "CREDIT_ACCOUNT_NUMBER");
        
        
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
         * Gets the "CUSTOMER_ID" element
         */
        public java.lang.String getCUSTOMERID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CUSTOMERID$8, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "CUSTOMER_ID" element
         */
        public org.apache.xmlbeans.XmlString xgetCUSTOMERID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CUSTOMERID$8, 0);
                return target;
            }
        }
        
        /**
         * True if has "CUSTOMER_ID" element
         */
        public boolean isSetCUSTOMERID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(CUSTOMERID$8) != 0;
            }
        }
        
        /**
         * Sets the "CUSTOMER_ID" element
         */
        public void setCUSTOMERID(java.lang.String customerid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CUSTOMERID$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CUSTOMERID$8);
                }
                target.setStringValue(customerid);
            }
        }
        
        /**
         * Sets (as xml) the "CUSTOMER_ID" element
         */
        public void xsetCUSTOMERID(org.apache.xmlbeans.XmlString customerid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CUSTOMERID$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CUSTOMERID$8);
                }
                target.set(customerid);
            }
        }
        
        /**
         * Unsets the "CUSTOMER_ID" element
         */
        public void unsetCUSTOMERID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(CUSTOMERID$8, 0);
            }
        }
        
        /**
         * Gets the "ACCOUNT_ID" element
         */
        public java.lang.String getACCOUNTID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTID$10, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "ACCOUNT_ID" element
         */
        public org.apache.xmlbeans.XmlString xgetACCOUNTID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTID$10, 0);
                return target;
            }
        }
        
        /**
         * True if has "ACCOUNT_ID" element
         */
        public boolean isSetACCOUNTID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(ACCOUNTID$10) != 0;
            }
        }
        
        /**
         * Sets the "ACCOUNT_ID" element
         */
        public void setACCOUNTID(java.lang.String accountid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTID$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNTID$10);
                }
                target.setStringValue(accountid);
            }
        }
        
        /**
         * Sets (as xml) the "ACCOUNT_ID" element
         */
        public void xsetACCOUNTID(org.apache.xmlbeans.XmlString accountid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTID$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCOUNTID$10);
                }
                target.set(accountid);
            }
        }
        
        /**
         * Unsets the "ACCOUNT_ID" element
         */
        public void unsetACCOUNTID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(ACCOUNTID$10, 0);
            }
        }
        
        /**
         * Gets the "FEES_ID" element
         */
        public java.lang.String getFEESID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FEESID$12, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FEES_ID" element
         */
        public org.apache.xmlbeans.XmlString xgetFEESID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FEESID$12, 0);
                return target;
            }
        }
        
        /**
         * True if has "FEES_ID" element
         */
        public boolean isSetFEESID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(FEESID$12) != 0;
            }
        }
        
        /**
         * Sets the "FEES_ID" element
         */
        public void setFEESID(java.lang.String feesid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FEESID$12, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FEESID$12);
                }
                target.setStringValue(feesid);
            }
        }
        
        /**
         * Sets (as xml) the "FEES_ID" element
         */
        public void xsetFEESID(org.apache.xmlbeans.XmlString feesid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FEESID$12, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FEESID$12);
                }
                target.set(feesid);
            }
        }
        
        /**
         * Unsets the "FEES_ID" element
         */
        public void unsetFEESID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(FEESID$12, 0);
            }
        }
        
        /**
         * Gets the "FEES_AMT" element
         */
        public java.lang.String getFEESAMT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FEESAMT$14, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FEES_AMT" element
         */
        public org.apache.xmlbeans.XmlString xgetFEESAMT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FEESAMT$14, 0);
                return target;
            }
        }
        
        /**
         * True if has "FEES_AMT" element
         */
        public boolean isSetFEESAMT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(FEESAMT$14) != 0;
            }
        }
        
        /**
         * Sets the "FEES_AMT" element
         */
        public void setFEESAMT(java.lang.String feesamt)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FEESAMT$14, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FEESAMT$14);
                }
                target.setStringValue(feesamt);
            }
        }
        
        /**
         * Sets (as xml) the "FEES_AMT" element
         */
        public void xsetFEESAMT(org.apache.xmlbeans.XmlString feesamt)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FEESAMT$14, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FEESAMT$14);
                }
                target.set(feesamt);
            }
        }
        
        /**
         * Unsets the "FEES_AMT" element
         */
        public void unsetFEESAMT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(FEESAMT$14, 0);
            }
        }
        
        /**
         * Gets the "FEES_CCY" element
         */
        public java.lang.String getFEESCCY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FEESCCY$16, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FEES_CCY" element
         */
        public org.apache.xmlbeans.XmlString xgetFEESCCY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FEESCCY$16, 0);
                return target;
            }
        }
        
        /**
         * True if has "FEES_CCY" element
         */
        public boolean isSetFEESCCY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(FEESCCY$16) != 0;
            }
        }
        
        /**
         * Sets the "FEES_CCY" element
         */
        public void setFEESCCY(java.lang.String feesccy)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FEESCCY$16, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FEESCCY$16);
                }
                target.setStringValue(feesccy);
            }
        }
        
        /**
         * Sets (as xml) the "FEES_CCY" element
         */
        public void xsetFEESCCY(org.apache.xmlbeans.XmlString feesccy)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FEESCCY$16, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FEESCCY$16);
                }
                target.set(feesccy);
            }
        }
        
        /**
         * Unsets the "FEES_CCY" element
         */
        public void unsetFEESCCY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(FEESCCY$16, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$18, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(VALUEDATE$18, 0);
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
                return get_store().count_elements(VALUEDATE$18) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDATE$18, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VALUEDATE$18);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(VALUEDATE$18, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(VALUEDATE$18);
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
                get_store().remove_element(VALUEDATE$18, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNCTIONID$20, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FUNCTIONID$20, 0);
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
                return get_store().count_elements(FUNCTIONID$20) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNCTIONID$20, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FUNCTIONID$20);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FUNCTIONID$20, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FUNCTIONID$20);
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
                get_store().remove_element(FUNCTIONID$20, 0);
            }
        }
        
        /**
         * Gets the "REPLACE_FLAG" element
         */
        public java.lang.String getREPLACEFLAG()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPLACEFLAG$22, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "REPLACE_FLAG" element
         */
        public org.apache.xmlbeans.XmlString xgetREPLACEFLAG()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REPLACEFLAG$22, 0);
                return target;
            }
        }
        
        /**
         * True if has "REPLACE_FLAG" element
         */
        public boolean isSetREPLACEFLAG()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(REPLACEFLAG$22) != 0;
            }
        }
        
        /**
         * Sets the "REPLACE_FLAG" element
         */
        public void setREPLACEFLAG(java.lang.String replaceflag)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPLACEFLAG$22, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REPLACEFLAG$22);
                }
                target.setStringValue(replaceflag);
            }
        }
        
        /**
         * Sets (as xml) the "REPLACE_FLAG" element
         */
        public void xsetREPLACEFLAG(org.apache.xmlbeans.XmlString replaceflag)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REPLACEFLAG$22, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REPLACEFLAG$22);
                }
                target.set(replaceflag);
            }
        }
        
        /**
         * Unsets the "REPLACE_FLAG" element
         */
        public void unsetREPLACEFLAG()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(REPLACEFLAG$22, 0);
            }
        }
        
        /**
         * Gets the "CREDIT_ACCOUNT_NUMBER" element
         */
        public java.lang.String getCREDITACCOUNTNUMBER()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITACCOUNTNUMBER$24, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "CREDIT_ACCOUNT_NUMBER" element
         */
        public org.apache.xmlbeans.XmlString xgetCREDITACCOUNTNUMBER()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CREDITACCOUNTNUMBER$24, 0);
                return target;
            }
        }
        
        /**
         * True if has "CREDIT_ACCOUNT_NUMBER" element
         */
        public boolean isSetCREDITACCOUNTNUMBER()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(CREDITACCOUNTNUMBER$24) != 0;
            }
        }
        
        /**
         * Sets the "CREDIT_ACCOUNT_NUMBER" element
         */
        public void setCREDITACCOUNTNUMBER(java.lang.String creditaccountnumber)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITACCOUNTNUMBER$24, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CREDITACCOUNTNUMBER$24);
                }
                target.setStringValue(creditaccountnumber);
            }
        }
        
        /**
         * Sets (as xml) the "CREDIT_ACCOUNT_NUMBER" element
         */
        public void xsetCREDITACCOUNTNUMBER(org.apache.xmlbeans.XmlString creditaccountnumber)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CREDITACCOUNTNUMBER$24, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CREDITACCOUNTNUMBER$24);
                }
                target.set(creditaccountnumber);
            }
        }
        
        /**
         * Unsets the "CREDIT_ACCOUNT_NUMBER" element
         */
        public void unsetCREDITACCOUNTNUMBER()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(CREDITACCOUNTNUMBER$24, 0);
            }
        }
    }
}
