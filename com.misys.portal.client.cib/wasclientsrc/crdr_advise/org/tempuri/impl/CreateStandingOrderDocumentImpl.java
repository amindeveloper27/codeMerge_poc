/*
 * An XML document type.
 * Localname: createStandingOrder
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.CreateStandingOrderDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one createStandingOrder(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class CreateStandingOrderDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.CreateStandingOrderDocument
{
    private static final long serialVersionUID = 1L;
    
    public CreateStandingOrderDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CREATESTANDINGORDER$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "createStandingOrder");
    
    
    /**
     * Gets the "createStandingOrder" element
     */
    public org.tempuri.CreateStandingOrderDocument.CreateStandingOrder getCreateStandingOrder()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.CreateStandingOrderDocument.CreateStandingOrder target = null;
            target = (org.tempuri.CreateStandingOrderDocument.CreateStandingOrder)get_store().find_element_user(CREATESTANDINGORDER$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "createStandingOrder" element
     */
    public void setCreateStandingOrder(org.tempuri.CreateStandingOrderDocument.CreateStandingOrder createStandingOrder)
    {
        generatedSetterHelperImpl(createStandingOrder, CREATESTANDINGORDER$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "createStandingOrder" element
     */
    public org.tempuri.CreateStandingOrderDocument.CreateStandingOrder addNewCreateStandingOrder()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.CreateStandingOrderDocument.CreateStandingOrder target = null;
            target = (org.tempuri.CreateStandingOrderDocument.CreateStandingOrder)get_store().add_element_user(CREATESTANDINGORDER$0);
            return target;
        }
    }
    /**
     * An XML createStandingOrder(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class CreateStandingOrderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.CreateStandingOrderDocument.CreateStandingOrder
    {
        private static final long serialVersionUID = 1L;
        
        public CreateStandingOrderImpl(org.apache.xmlbeans.SchemaType sType)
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
        private static final javax.xml.namespace.QName STANDINGORDERID$8 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "STANDINGORDER_ID");
        private static final javax.xml.namespace.QName ACCOUNTNO$10 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "ACCOUNT_NO");
        private static final javax.xml.namespace.QName CURRENCY$12 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "CURRENCY");
        private static final javax.xml.namespace.QName AMOUNT$14 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "AMOUNT");
        private static final javax.xml.namespace.QName FREQUENCY$16 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "FREQUENCY");
        private static final javax.xml.namespace.QName ENDDATE$18 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "END_DATE");
        private static final javax.xml.namespace.QName BENEFACCTNO$20 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BENEF_ACCT_NO");
        private static final javax.xml.namespace.QName PAYMENTDETAILS$22 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "PAYMENT_DETAILS");
        private static final javax.xml.namespace.QName COMMISSIONCODE$24 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "COMMISSION_CODE");
        private static final javax.xml.namespace.QName COMMISSIONTYPE$26 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "COMMISSION_TYPE");
        private static final javax.xml.namespace.QName COMMISSIONAMT$28 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "COMMISSION_AMT");
        private static final javax.xml.namespace.QName STONARRATIVE$30 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "STO_NARRATIVE");
        private static final javax.xml.namespace.QName STOBRANCH$32 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "STO_BRANCH");
        private static final javax.xml.namespace.QName FREEMARKETCODE$34 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "FREE_MARKET_CODE");
        private static final javax.xml.namespace.QName DEBITTHEIRREFERENCE$36 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "DEBIT_THEIR_REFERENCE");
        private static final javax.xml.namespace.QName CHARGEACCOUNTNO$38 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "CHARGE_ACCOUNT_NO");
        private static final javax.xml.namespace.QName ORDERINGCUSTOMER$40 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "ORDERING_CUSTOMER");
        private static final javax.xml.namespace.QName ACCOUNTWITHINSITUTION$42 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "ACCOUNT_WITH_INSITUTION");
        private static final javax.xml.namespace.QName BENEFICIARYACCOUNTNO$44 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BENEFICIARY_ACCOUNT_NO");
        private static final javax.xml.namespace.QName BENEFICIARYCUSTOMER$46 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "BENEFICIARY_CUSTOMER");
        private static final javax.xml.namespace.QName DETAILSOFCHARGES$48 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "DETAILS_OF_CHARGES");
        private static final javax.xml.namespace.QName GTSCONTROL$50 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "GTS_CONTROL");
        private static final javax.xml.namespace.QName AUTHFLAG$52 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "AUTH_FLAG");
        private static final javax.xml.namespace.QName FUNCTIONID$54 = 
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
         * Gets the "STANDINGORDER_ID" element
         */
        public java.lang.String getSTANDINGORDERID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STANDINGORDERID$8, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "STANDINGORDER_ID" element
         */
        public org.apache.xmlbeans.XmlString xgetSTANDINGORDERID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STANDINGORDERID$8, 0);
                return target;
            }
        }
        
        /**
         * True if has "STANDINGORDER_ID" element
         */
        public boolean isSetSTANDINGORDERID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(STANDINGORDERID$8) != 0;
            }
        }
        
        /**
         * Sets the "STANDINGORDER_ID" element
         */
        public void setSTANDINGORDERID(java.lang.String standingorderid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STANDINGORDERID$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STANDINGORDERID$8);
                }
                target.setStringValue(standingorderid);
            }
        }
        
        /**
         * Sets (as xml) the "STANDINGORDER_ID" element
         */
        public void xsetSTANDINGORDERID(org.apache.xmlbeans.XmlString standingorderid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STANDINGORDERID$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(STANDINGORDERID$8);
                }
                target.set(standingorderid);
            }
        }
        
        /**
         * Unsets the "STANDINGORDER_ID" element
         */
        public void unsetSTANDINGORDERID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(STANDINGORDERID$8, 0);
            }
        }
        
        /**
         * Gets the "ACCOUNT_NO" element
         */
        public java.lang.String getACCOUNTNO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTNO$10, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "ACCOUNT_NO" element
         */
        public org.apache.xmlbeans.XmlString xgetACCOUNTNO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTNO$10, 0);
                return target;
            }
        }
        
        /**
         * True if has "ACCOUNT_NO" element
         */
        public boolean isSetACCOUNTNO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(ACCOUNTNO$10) != 0;
            }
        }
        
        /**
         * Sets the "ACCOUNT_NO" element
         */
        public void setACCOUNTNO(java.lang.String accountno)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTNO$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNTNO$10);
                }
                target.setStringValue(accountno);
            }
        }
        
        /**
         * Sets (as xml) the "ACCOUNT_NO" element
         */
        public void xsetACCOUNTNO(org.apache.xmlbeans.XmlString accountno)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTNO$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCOUNTNO$10);
                }
                target.set(accountno);
            }
        }
        
        /**
         * Unsets the "ACCOUNT_NO" element
         */
        public void unsetACCOUNTNO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(ACCOUNTNO$10, 0);
            }
        }
        
        /**
         * Gets the "CURRENCY" element
         */
        public java.lang.String getCURRENCY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCY$12, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "CURRENCY" element
         */
        public org.apache.xmlbeans.XmlString xgetCURRENCY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CURRENCY$12, 0);
                return target;
            }
        }
        
        /**
         * True if has "CURRENCY" element
         */
        public boolean isSetCURRENCY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(CURRENCY$12) != 0;
            }
        }
        
        /**
         * Sets the "CURRENCY" element
         */
        public void setCURRENCY(java.lang.String currency)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENCY$12, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURRENCY$12);
                }
                target.setStringValue(currency);
            }
        }
        
        /**
         * Sets (as xml) the "CURRENCY" element
         */
        public void xsetCURRENCY(org.apache.xmlbeans.XmlString currency)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CURRENCY$12, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CURRENCY$12);
                }
                target.set(currency);
            }
        }
        
        /**
         * Unsets the "CURRENCY" element
         */
        public void unsetCURRENCY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(CURRENCY$12, 0);
            }
        }
        
        /**
         * Gets the "AMOUNT" element
         */
        public java.lang.String getAMOUNT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$14, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "AMOUNT" element
         */
        public org.apache.xmlbeans.XmlString xgetAMOUNT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AMOUNT$14, 0);
                return target;
            }
        }
        
        /**
         * True if has "AMOUNT" element
         */
        public boolean isSetAMOUNT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(AMOUNT$14) != 0;
            }
        }
        
        /**
         * Sets the "AMOUNT" element
         */
        public void setAMOUNT(java.lang.String amount)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$14, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$14);
                }
                target.setStringValue(amount);
            }
        }
        
        /**
         * Sets (as xml) the "AMOUNT" element
         */
        public void xsetAMOUNT(org.apache.xmlbeans.XmlString amount)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AMOUNT$14, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(AMOUNT$14);
                }
                target.set(amount);
            }
        }
        
        /**
         * Unsets the "AMOUNT" element
         */
        public void unsetAMOUNT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(AMOUNT$14, 0);
            }
        }
        
        /**
         * Gets the "FREQUENCY" element
         */
        public java.lang.String getFREQUENCY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FREQUENCY$16, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FREQUENCY" element
         */
        public org.apache.xmlbeans.XmlString xgetFREQUENCY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FREQUENCY$16, 0);
                return target;
            }
        }
        
        /**
         * True if has "FREQUENCY" element
         */
        public boolean isSetFREQUENCY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(FREQUENCY$16) != 0;
            }
        }
        
        /**
         * Sets the "FREQUENCY" element
         */
        public void setFREQUENCY(java.lang.String frequency)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FREQUENCY$16, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FREQUENCY$16);
                }
                target.setStringValue(frequency);
            }
        }
        
        /**
         * Sets (as xml) the "FREQUENCY" element
         */
        public void xsetFREQUENCY(org.apache.xmlbeans.XmlString frequency)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FREQUENCY$16, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FREQUENCY$16);
                }
                target.set(frequency);
            }
        }
        
        /**
         * Unsets the "FREQUENCY" element
         */
        public void unsetFREQUENCY()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(FREQUENCY$16, 0);
            }
        }
        
        /**
         * Gets the "END_DATE" element
         */
        public java.lang.String getENDDATE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENDDATE$18, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "END_DATE" element
         */
        public org.apache.xmlbeans.XmlString xgetENDDATE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ENDDATE$18, 0);
                return target;
            }
        }
        
        /**
         * True if has "END_DATE" element
         */
        public boolean isSetENDDATE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(ENDDATE$18) != 0;
            }
        }
        
        /**
         * Sets the "END_DATE" element
         */
        public void setENDDATE(java.lang.String enddate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENDDATE$18, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ENDDATE$18);
                }
                target.setStringValue(enddate);
            }
        }
        
        /**
         * Sets (as xml) the "END_DATE" element
         */
        public void xsetENDDATE(org.apache.xmlbeans.XmlString enddate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ENDDATE$18, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ENDDATE$18);
                }
                target.set(enddate);
            }
        }
        
        /**
         * Unsets the "END_DATE" element
         */
        public void unsetENDDATE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(ENDDATE$18, 0);
            }
        }
        
        /**
         * Gets the "BENEF_ACCT_NO" element
         */
        public java.lang.String getBENEFACCTNO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFACCTNO$20, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BENEF_ACCT_NO" element
         */
        public org.apache.xmlbeans.XmlString xgetBENEFACCTNO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENEFACCTNO$20, 0);
                return target;
            }
        }
        
        /**
         * True if has "BENEF_ACCT_NO" element
         */
        public boolean isSetBENEFACCTNO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BENEFACCTNO$20) != 0;
            }
        }
        
        /**
         * Sets the "BENEF_ACCT_NO" element
         */
        public void setBENEFACCTNO(java.lang.String benefacctno)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFACCTNO$20, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENEFACCTNO$20);
                }
                target.setStringValue(benefacctno);
            }
        }
        
        /**
         * Sets (as xml) the "BENEF_ACCT_NO" element
         */
        public void xsetBENEFACCTNO(org.apache.xmlbeans.XmlString benefacctno)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENEFACCTNO$20, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BENEFACCTNO$20);
                }
                target.set(benefacctno);
            }
        }
        
        /**
         * Unsets the "BENEF_ACCT_NO" element
         */
        public void unsetBENEFACCTNO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BENEFACCTNO$20, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PAYMENTDETAILS$22, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PAYMENTDETAILS$22, 0);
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
                return get_store().count_elements(PAYMENTDETAILS$22) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PAYMENTDETAILS$22, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PAYMENTDETAILS$22);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PAYMENTDETAILS$22, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PAYMENTDETAILS$22);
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
                get_store().remove_element(PAYMENTDETAILS$22, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONCODE$24, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONCODE$24, 0);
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
                return get_store().count_elements(COMMISSIONCODE$24) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONCODE$24, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONCODE$24);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONCODE$24, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COMMISSIONCODE$24);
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
                get_store().remove_element(COMMISSIONCODE$24, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONTYPE$26, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONTYPE$26, 0);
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
                return get_store().count_elements(COMMISSIONTYPE$26) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONTYPE$26, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONTYPE$26);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONTYPE$26, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COMMISSIONTYPE$26);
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
                get_store().remove_element(COMMISSIONTYPE$26, 0);
            }
        }
        
        /**
         * Gets the "COMMISSION_AMT" element
         */
        public java.lang.String getCOMMISSIONAMT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONAMT$28, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "COMMISSION_AMT" element
         */
        public org.apache.xmlbeans.XmlString xgetCOMMISSIONAMT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONAMT$28, 0);
                return target;
            }
        }
        
        /**
         * True if has "COMMISSION_AMT" element
         */
        public boolean isSetCOMMISSIONAMT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(COMMISSIONAMT$28) != 0;
            }
        }
        
        /**
         * Sets the "COMMISSION_AMT" element
         */
        public void setCOMMISSIONAMT(java.lang.String commissionamt)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONAMT$28, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONAMT$28);
                }
                target.setStringValue(commissionamt);
            }
        }
        
        /**
         * Sets (as xml) the "COMMISSION_AMT" element
         */
        public void xsetCOMMISSIONAMT(org.apache.xmlbeans.XmlString commissionamt)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONAMT$28, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COMMISSIONAMT$28);
                }
                target.set(commissionamt);
            }
        }
        
        /**
         * Unsets the "COMMISSION_AMT" element
         */
        public void unsetCOMMISSIONAMT()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(COMMISSIONAMT$28, 0);
            }
        }
        
        /**
         * Gets the "STO_NARRATIVE" element
         */
        public java.lang.String getSTONARRATIVE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STONARRATIVE$30, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "STO_NARRATIVE" element
         */
        public org.apache.xmlbeans.XmlString xgetSTONARRATIVE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STONARRATIVE$30, 0);
                return target;
            }
        }
        
        /**
         * True if has "STO_NARRATIVE" element
         */
        public boolean isSetSTONARRATIVE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(STONARRATIVE$30) != 0;
            }
        }
        
        /**
         * Sets the "STO_NARRATIVE" element
         */
        public void setSTONARRATIVE(java.lang.String stonarrative)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STONARRATIVE$30, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STONARRATIVE$30);
                }
                target.setStringValue(stonarrative);
            }
        }
        
        /**
         * Sets (as xml) the "STO_NARRATIVE" element
         */
        public void xsetSTONARRATIVE(org.apache.xmlbeans.XmlString stonarrative)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STONARRATIVE$30, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(STONARRATIVE$30);
                }
                target.set(stonarrative);
            }
        }
        
        /**
         * Unsets the "STO_NARRATIVE" element
         */
        public void unsetSTONARRATIVE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(STONARRATIVE$30, 0);
            }
        }
        
        /**
         * Gets the "STO_BRANCH" element
         */
        public java.lang.String getSTOBRANCH()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOBRANCH$32, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "STO_BRANCH" element
         */
        public org.apache.xmlbeans.XmlString xgetSTOBRANCH()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STOBRANCH$32, 0);
                return target;
            }
        }
        
        /**
         * True if has "STO_BRANCH" element
         */
        public boolean isSetSTOBRANCH()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(STOBRANCH$32) != 0;
            }
        }
        
        /**
         * Sets the "STO_BRANCH" element
         */
        public void setSTOBRANCH(java.lang.String stobranch)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOBRANCH$32, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STOBRANCH$32);
                }
                target.setStringValue(stobranch);
            }
        }
        
        /**
         * Sets (as xml) the "STO_BRANCH" element
         */
        public void xsetSTOBRANCH(org.apache.xmlbeans.XmlString stobranch)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STOBRANCH$32, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(STOBRANCH$32);
                }
                target.set(stobranch);
            }
        }
        
        /**
         * Unsets the "STO_BRANCH" element
         */
        public void unsetSTOBRANCH()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(STOBRANCH$32, 0);
            }
        }
        
        /**
         * Gets the "FREE_MARKET_CODE" element
         */
        public java.lang.String getFREEMARKETCODE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FREEMARKETCODE$34, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FREE_MARKET_CODE" element
         */
        public org.apache.xmlbeans.XmlString xgetFREEMARKETCODE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FREEMARKETCODE$34, 0);
                return target;
            }
        }
        
        /**
         * True if has "FREE_MARKET_CODE" element
         */
        public boolean isSetFREEMARKETCODE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(FREEMARKETCODE$34) != 0;
            }
        }
        
        /**
         * Sets the "FREE_MARKET_CODE" element
         */
        public void setFREEMARKETCODE(java.lang.String freemarketcode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FREEMARKETCODE$34, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FREEMARKETCODE$34);
                }
                target.setStringValue(freemarketcode);
            }
        }
        
        /**
         * Sets (as xml) the "FREE_MARKET_CODE" element
         */
        public void xsetFREEMARKETCODE(org.apache.xmlbeans.XmlString freemarketcode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FREEMARKETCODE$34, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FREEMARKETCODE$34);
                }
                target.set(freemarketcode);
            }
        }
        
        /**
         * Unsets the "FREE_MARKET_CODE" element
         */
        public void unsetFREEMARKETCODE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(FREEMARKETCODE$34, 0);
            }
        }
        
        /**
         * Gets the "DEBIT_THEIR_REFERENCE" element
         */
        public java.lang.String getDEBITTHEIRREFERENCE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEBITTHEIRREFERENCE$36, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "DEBIT_THEIR_REFERENCE" element
         */
        public org.apache.xmlbeans.XmlString xgetDEBITTHEIRREFERENCE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DEBITTHEIRREFERENCE$36, 0);
                return target;
            }
        }
        
        /**
         * True if has "DEBIT_THEIR_REFERENCE" element
         */
        public boolean isSetDEBITTHEIRREFERENCE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(DEBITTHEIRREFERENCE$36) != 0;
            }
        }
        
        /**
         * Sets the "DEBIT_THEIR_REFERENCE" element
         */
        public void setDEBITTHEIRREFERENCE(java.lang.String debittheirreference)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEBITTHEIRREFERENCE$36, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DEBITTHEIRREFERENCE$36);
                }
                target.setStringValue(debittheirreference);
            }
        }
        
        /**
         * Sets (as xml) the "DEBIT_THEIR_REFERENCE" element
         */
        public void xsetDEBITTHEIRREFERENCE(org.apache.xmlbeans.XmlString debittheirreference)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DEBITTHEIRREFERENCE$36, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DEBITTHEIRREFERENCE$36);
                }
                target.set(debittheirreference);
            }
        }
        
        /**
         * Unsets the "DEBIT_THEIR_REFERENCE" element
         */
        public void unsetDEBITTHEIRREFERENCE()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(DEBITTHEIRREFERENCE$36, 0);
            }
        }
        
        /**
         * Gets the "CHARGE_ACCOUNT_NO" element
         */
        public java.lang.String getCHARGEACCOUNTNO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEACCOUNTNO$38, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "CHARGE_ACCOUNT_NO" element
         */
        public org.apache.xmlbeans.XmlString xgetCHARGEACCOUNTNO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHARGEACCOUNTNO$38, 0);
                return target;
            }
        }
        
        /**
         * True if has "CHARGE_ACCOUNT_NO" element
         */
        public boolean isSetCHARGEACCOUNTNO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(CHARGEACCOUNTNO$38) != 0;
            }
        }
        
        /**
         * Sets the "CHARGE_ACCOUNT_NO" element
         */
        public void setCHARGEACCOUNTNO(java.lang.String chargeaccountno)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEACCOUNTNO$38, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGEACCOUNTNO$38);
                }
                target.setStringValue(chargeaccountno);
            }
        }
        
        /**
         * Sets (as xml) the "CHARGE_ACCOUNT_NO" element
         */
        public void xsetCHARGEACCOUNTNO(org.apache.xmlbeans.XmlString chargeaccountno)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHARGEACCOUNTNO$38, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CHARGEACCOUNTNO$38);
                }
                target.set(chargeaccountno);
            }
        }
        
        /**
         * Unsets the "CHARGE_ACCOUNT_NO" element
         */
        public void unsetCHARGEACCOUNTNO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(CHARGEACCOUNTNO$38, 0);
            }
        }
        
        /**
         * Gets the "ORDERING_CUSTOMER" element
         */
        public java.lang.String getORDERINGCUSTOMER()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERINGCUSTOMER$40, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "ORDERING_CUSTOMER" element
         */
        public org.apache.xmlbeans.XmlString xgetORDERINGCUSTOMER()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ORDERINGCUSTOMER$40, 0);
                return target;
            }
        }
        
        /**
         * True if has "ORDERING_CUSTOMER" element
         */
        public boolean isSetORDERINGCUSTOMER()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(ORDERINGCUSTOMER$40) != 0;
            }
        }
        
        /**
         * Sets the "ORDERING_CUSTOMER" element
         */
        public void setORDERINGCUSTOMER(java.lang.String orderingcustomer)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERINGCUSTOMER$40, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERINGCUSTOMER$40);
                }
                target.setStringValue(orderingcustomer);
            }
        }
        
        /**
         * Sets (as xml) the "ORDERING_CUSTOMER" element
         */
        public void xsetORDERINGCUSTOMER(org.apache.xmlbeans.XmlString orderingcustomer)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ORDERINGCUSTOMER$40, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ORDERINGCUSTOMER$40);
                }
                target.set(orderingcustomer);
            }
        }
        
        /**
         * Unsets the "ORDERING_CUSTOMER" element
         */
        public void unsetORDERINGCUSTOMER()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(ORDERINGCUSTOMER$40, 0);
            }
        }
        
        /**
         * Gets the "ACCOUNT_WITH_INSITUTION" element
         */
        public java.lang.String getACCOUNTWITHINSITUTION()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTWITHINSITUTION$42, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "ACCOUNT_WITH_INSITUTION" element
         */
        public org.apache.xmlbeans.XmlString xgetACCOUNTWITHINSITUTION()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTWITHINSITUTION$42, 0);
                return target;
            }
        }
        
        /**
         * True if has "ACCOUNT_WITH_INSITUTION" element
         */
        public boolean isSetACCOUNTWITHINSITUTION()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(ACCOUNTWITHINSITUTION$42) != 0;
            }
        }
        
        /**
         * Sets the "ACCOUNT_WITH_INSITUTION" element
         */
        public void setACCOUNTWITHINSITUTION(java.lang.String accountwithinsitution)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTWITHINSITUTION$42, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNTWITHINSITUTION$42);
                }
                target.setStringValue(accountwithinsitution);
            }
        }
        
        /**
         * Sets (as xml) the "ACCOUNT_WITH_INSITUTION" element
         */
        public void xsetACCOUNTWITHINSITUTION(org.apache.xmlbeans.XmlString accountwithinsitution)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTWITHINSITUTION$42, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCOUNTWITHINSITUTION$42);
                }
                target.set(accountwithinsitution);
            }
        }
        
        /**
         * Unsets the "ACCOUNT_WITH_INSITUTION" element
         */
        public void unsetACCOUNTWITHINSITUTION()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(ACCOUNTWITHINSITUTION$42, 0);
            }
        }
        
        /**
         * Gets the "BENEFICIARY_ACCOUNT_NO" element
         */
        public java.lang.String getBENEFICIARYACCOUNTNO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFICIARYACCOUNTNO$44, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BENEFICIARY_ACCOUNT_NO" element
         */
        public org.apache.xmlbeans.XmlString xgetBENEFICIARYACCOUNTNO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENEFICIARYACCOUNTNO$44, 0);
                return target;
            }
        }
        
        /**
         * True if has "BENEFICIARY_ACCOUNT_NO" element
         */
        public boolean isSetBENEFICIARYACCOUNTNO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BENEFICIARYACCOUNTNO$44) != 0;
            }
        }
        
        /**
         * Sets the "BENEFICIARY_ACCOUNT_NO" element
         */
        public void setBENEFICIARYACCOUNTNO(java.lang.String beneficiaryaccountno)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFICIARYACCOUNTNO$44, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENEFICIARYACCOUNTNO$44);
                }
                target.setStringValue(beneficiaryaccountno);
            }
        }
        
        /**
         * Sets (as xml) the "BENEFICIARY_ACCOUNT_NO" element
         */
        public void xsetBENEFICIARYACCOUNTNO(org.apache.xmlbeans.XmlString beneficiaryaccountno)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENEFICIARYACCOUNTNO$44, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BENEFICIARYACCOUNTNO$44);
                }
                target.set(beneficiaryaccountno);
            }
        }
        
        /**
         * Unsets the "BENEFICIARY_ACCOUNT_NO" element
         */
        public void unsetBENEFICIARYACCOUNTNO()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BENEFICIARYACCOUNTNO$44, 0);
            }
        }
        
        /**
         * Gets the "BENEFICIARY_CUSTOMER" element
         */
        public java.lang.String getBENEFICIARYCUSTOMER()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFICIARYCUSTOMER$46, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "BENEFICIARY_CUSTOMER" element
         */
        public org.apache.xmlbeans.XmlString xgetBENEFICIARYCUSTOMER()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENEFICIARYCUSTOMER$46, 0);
                return target;
            }
        }
        
        /**
         * True if has "BENEFICIARY_CUSTOMER" element
         */
        public boolean isSetBENEFICIARYCUSTOMER()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BENEFICIARYCUSTOMER$46) != 0;
            }
        }
        
        /**
         * Sets the "BENEFICIARY_CUSTOMER" element
         */
        public void setBENEFICIARYCUSTOMER(java.lang.String beneficiarycustomer)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFICIARYCUSTOMER$46, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENEFICIARYCUSTOMER$46);
                }
                target.setStringValue(beneficiarycustomer);
            }
        }
        
        /**
         * Sets (as xml) the "BENEFICIARY_CUSTOMER" element
         */
        public void xsetBENEFICIARYCUSTOMER(org.apache.xmlbeans.XmlString beneficiarycustomer)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENEFICIARYCUSTOMER$46, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BENEFICIARYCUSTOMER$46);
                }
                target.set(beneficiarycustomer);
            }
        }
        
        /**
         * Unsets the "BENEFICIARY_CUSTOMER" element
         */
        public void unsetBENEFICIARYCUSTOMER()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BENEFICIARYCUSTOMER$46, 0);
            }
        }
        
        /**
         * Gets the "DETAILS_OF_CHARGES" element
         */
        public java.lang.String getDETAILSOFCHARGES()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DETAILSOFCHARGES$48, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "DETAILS_OF_CHARGES" element
         */
        public org.apache.xmlbeans.XmlString xgetDETAILSOFCHARGES()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DETAILSOFCHARGES$48, 0);
                return target;
            }
        }
        
        /**
         * True if has "DETAILS_OF_CHARGES" element
         */
        public boolean isSetDETAILSOFCHARGES()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(DETAILSOFCHARGES$48) != 0;
            }
        }
        
        /**
         * Sets the "DETAILS_OF_CHARGES" element
         */
        public void setDETAILSOFCHARGES(java.lang.String detailsofcharges)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DETAILSOFCHARGES$48, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DETAILSOFCHARGES$48);
                }
                target.setStringValue(detailsofcharges);
            }
        }
        
        /**
         * Sets (as xml) the "DETAILS_OF_CHARGES" element
         */
        public void xsetDETAILSOFCHARGES(org.apache.xmlbeans.XmlString detailsofcharges)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DETAILSOFCHARGES$48, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DETAILSOFCHARGES$48);
                }
                target.set(detailsofcharges);
            }
        }
        
        /**
         * Unsets the "DETAILS_OF_CHARGES" element
         */
        public void unsetDETAILSOFCHARGES()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(DETAILSOFCHARGES$48, 0);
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
         * Gets the "FUNCTION_ID" element
         */
        public java.lang.String getFUNCTIONID()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNCTIONID$54, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FUNCTIONID$54, 0);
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
                return get_store().count_elements(FUNCTIONID$54) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNCTIONID$54, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FUNCTIONID$54);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FUNCTIONID$54, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FUNCTIONID$54);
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
                get_store().remove_element(FUNCTIONID$54, 0);
            }
        }
    }
}
