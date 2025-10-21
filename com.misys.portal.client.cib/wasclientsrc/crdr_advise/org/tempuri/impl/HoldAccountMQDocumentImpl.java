/*
 * An XML document type.
 * Localname: holdAccountMQ
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.HoldAccountMQDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one holdAccountMQ(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class HoldAccountMQDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.HoldAccountMQDocument
{
    private static final long serialVersionUID = 1L;
    
    public HoldAccountMQDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName HOLDACCOUNTMQ$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "holdAccountMQ");
    
    
    /**
     * Gets the "holdAccountMQ" element
     */
    public org.tempuri.HoldAccountMQDocument.HoldAccountMQ getHoldAccountMQ()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldAccountMQDocument.HoldAccountMQ target = null;
            target = (org.tempuri.HoldAccountMQDocument.HoldAccountMQ)get_store().find_element_user(HOLDACCOUNTMQ$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "holdAccountMQ" element
     */
    public void setHoldAccountMQ(org.tempuri.HoldAccountMQDocument.HoldAccountMQ holdAccountMQ)
    {
        generatedSetterHelperImpl(holdAccountMQ, HOLDACCOUNTMQ$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "holdAccountMQ" element
     */
    public org.tempuri.HoldAccountMQDocument.HoldAccountMQ addNewHoldAccountMQ()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldAccountMQDocument.HoldAccountMQ target = null;
            target = (org.tempuri.HoldAccountMQDocument.HoldAccountMQ)get_store().add_element_user(HOLDACCOUNTMQ$0);
            return target;
        }
    }
    /**
     * An XML holdAccountMQ(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class HoldAccountMQImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.HoldAccountMQDocument.HoldAccountMQ
    {
        private static final long serialVersionUID = 1L;
        
        public HoldAccountMQImpl(org.apache.xmlbeans.SchemaType sType)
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
        private static final javax.xml.namespace.QName ACCOUNT$8 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "account");
        private static final javax.xml.namespace.QName DESCRIPTION$10 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "Description");
        private static final javax.xml.namespace.QName EXPIRYDATE$12 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "expiryDate");
        private static final javax.xml.namespace.QName AMOUNT$14 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "amount");
        private static final javax.xml.namespace.QName GTSCONTROL$16 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "GTS_CONTROL");
        private static final javax.xml.namespace.QName BRANCHCODE$18 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "branchCode");
        
        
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
         * Gets the "account" element
         */
        public java.lang.String getAccount()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNT$8, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "account" element
         */
        public org.apache.xmlbeans.XmlString xgetAccount()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNT$8, 0);
                return target;
            }
        }
        
        /**
         * True if has "account" element
         */
        public boolean isSetAccount()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(ACCOUNT$8) != 0;
            }
        }
        
        /**
         * Sets the "account" element
         */
        public void setAccount(java.lang.String account)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNT$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNT$8);
                }
                target.setStringValue(account);
            }
        }
        
        /**
         * Sets (as xml) the "account" element
         */
        public void xsetAccount(org.apache.xmlbeans.XmlString account)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNT$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCOUNT$8);
                }
                target.set(account);
            }
        }
        
        /**
         * Unsets the "account" element
         */
        public void unsetAccount()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(ACCOUNT$8, 0);
            }
        }
        
        /**
         * Gets the "Description" element
         */
        public java.lang.String getDescription()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESCRIPTION$10, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "Description" element
         */
        public org.apache.xmlbeans.XmlString xgetDescription()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DESCRIPTION$10, 0);
                return target;
            }
        }
        
        /**
         * True if has "Description" element
         */
        public boolean isSetDescription()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(DESCRIPTION$10) != 0;
            }
        }
        
        /**
         * Sets the "Description" element
         */
        public void setDescription(java.lang.String description)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESCRIPTION$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DESCRIPTION$10);
                }
                target.setStringValue(description);
            }
        }
        
        /**
         * Sets (as xml) the "Description" element
         */
        public void xsetDescription(org.apache.xmlbeans.XmlString description)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DESCRIPTION$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DESCRIPTION$10);
                }
                target.set(description);
            }
        }
        
        /**
         * Unsets the "Description" element
         */
        public void unsetDescription()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(DESCRIPTION$10, 0);
            }
        }
        
        /**
         * Gets the "expiryDate" element
         */
        public java.lang.String getExpiryDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPIRYDATE$12, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "expiryDate" element
         */
        public org.apache.xmlbeans.XmlString xgetExpiryDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(EXPIRYDATE$12, 0);
                return target;
            }
        }
        
        /**
         * True if has "expiryDate" element
         */
        public boolean isSetExpiryDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(EXPIRYDATE$12) != 0;
            }
        }
        
        /**
         * Sets the "expiryDate" element
         */
        public void setExpiryDate(java.lang.String expiryDate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPIRYDATE$12, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPIRYDATE$12);
                }
                target.setStringValue(expiryDate);
            }
        }
        
        /**
         * Sets (as xml) the "expiryDate" element
         */
        public void xsetExpiryDate(org.apache.xmlbeans.XmlString expiryDate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(EXPIRYDATE$12, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(EXPIRYDATE$12);
                }
                target.set(expiryDate);
            }
        }
        
        /**
         * Unsets the "expiryDate" element
         */
        public void unsetExpiryDate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(EXPIRYDATE$12, 0);
            }
        }
        
        /**
         * Gets the "amount" element
         */
        public java.lang.String getAmount()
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
         * Gets (as xml) the "amount" element
         */
        public org.apache.xmlbeans.XmlString xgetAmount()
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
         * True if has "amount" element
         */
        public boolean isSetAmount()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(AMOUNT$14) != 0;
            }
        }
        
        /**
         * Sets the "amount" element
         */
        public void setAmount(java.lang.String amount)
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
         * Sets (as xml) the "amount" element
         */
        public void xsetAmount(org.apache.xmlbeans.XmlString amount)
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
         * Unsets the "amount" element
         */
        public void unsetAmount()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(AMOUNT$14, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GTSCONTROL$16, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GTSCONTROL$16, 0);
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
                return get_store().count_elements(GTSCONTROL$16) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GTSCONTROL$16, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GTSCONTROL$16);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GTSCONTROL$16, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(GTSCONTROL$16);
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
                get_store().remove_element(GTSCONTROL$16, 0);
            }
        }
        
        /**
         * Gets the "branchCode" element
         */
        public java.lang.String getBranchCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHCODE$18, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "branchCode" element
         */
        public org.apache.xmlbeans.XmlString xgetBranchCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHCODE$18, 0);
                return target;
            }
        }
        
        /**
         * True if has "branchCode" element
         */
        public boolean isSetBranchCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BRANCHCODE$18) != 0;
            }
        }
        
        /**
         * Sets the "branchCode" element
         */
        public void setBranchCode(java.lang.String branchCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHCODE$18, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHCODE$18);
                }
                target.setStringValue(branchCode);
            }
        }
        
        /**
         * Sets (as xml) the "branchCode" element
         */
        public void xsetBranchCode(org.apache.xmlbeans.XmlString branchCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHCODE$18, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BRANCHCODE$18);
                }
                target.set(branchCode);
            }
        }
        
        /**
         * Unsets the "branchCode" element
         */
        public void unsetBranchCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BRANCHCODE$18, 0);
            }
        }
    }
}
