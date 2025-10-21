/*
 * An XML document type.
 * Localname: releaseHold
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.ReleaseHoldDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one releaseHold(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class ReleaseHoldDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.ReleaseHoldDocument
{
    private static final long serialVersionUID = 1L;
    
    public ReleaseHoldDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RELEASEHOLD$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "releaseHold");
    
    
    /**
     * Gets the "releaseHold" element
     */
    public org.tempuri.ReleaseHoldDocument.ReleaseHold getReleaseHold()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.ReleaseHoldDocument.ReleaseHold target = null;
            target = (org.tempuri.ReleaseHoldDocument.ReleaseHold)get_store().find_element_user(RELEASEHOLD$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "releaseHold" element
     */
    public void setReleaseHold(org.tempuri.ReleaseHoldDocument.ReleaseHold releaseHold)
    {
        generatedSetterHelperImpl(releaseHold, RELEASEHOLD$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "releaseHold" element
     */
    public org.tempuri.ReleaseHoldDocument.ReleaseHold addNewReleaseHold()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.ReleaseHoldDocument.ReleaseHold target = null;
            target = (org.tempuri.ReleaseHoldDocument.ReleaseHold)get_store().add_element_user(RELEASEHOLD$0);
            return target;
        }
    }
    /**
     * An XML releaseHold(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class ReleaseHoldImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.ReleaseHoldDocument.ReleaseHold
    {
        private static final long serialVersionUID = 1L;
        
        public ReleaseHoldImpl(org.apache.xmlbeans.SchemaType sType)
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
        private static final javax.xml.namespace.QName HOLDREF$8 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "holdRef");
        private static final javax.xml.namespace.QName ACCOUNT$10 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "account");
        private static final javax.xml.namespace.QName SVID$12 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "svid");
        
        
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
         * Gets the "holdRef" element
         */
        public java.lang.String getHoldRef()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOLDREF$8, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "holdRef" element
         */
        public org.apache.xmlbeans.XmlString xgetHoldRef()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(HOLDREF$8, 0);
                return target;
            }
        }
        
        /**
         * True if has "holdRef" element
         */
        public boolean isSetHoldRef()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(HOLDREF$8) != 0;
            }
        }
        
        /**
         * Sets the "holdRef" element
         */
        public void setHoldRef(java.lang.String holdRef)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOLDREF$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HOLDREF$8);
                }
                target.setStringValue(holdRef);
            }
        }
        
        /**
         * Sets (as xml) the "holdRef" element
         */
        public void xsetHoldRef(org.apache.xmlbeans.XmlString holdRef)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(HOLDREF$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(HOLDREF$8);
                }
                target.set(holdRef);
            }
        }
        
        /**
         * Unsets the "holdRef" element
         */
        public void unsetHoldRef()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(HOLDREF$8, 0);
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNT$10, 0);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNT$10, 0);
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
                return get_store().count_elements(ACCOUNT$10) != 0;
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
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNT$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNT$10);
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
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNT$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCOUNT$10);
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
                get_store().remove_element(ACCOUNT$10, 0);
            }
        }
        
        /**
         * Gets the "svid" element
         */
        public java.lang.String getSvid()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SVID$12, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "svid" element
         */
        public org.apache.xmlbeans.XmlString xgetSvid()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SVID$12, 0);
                return target;
            }
        }
        
        /**
         * True if has "svid" element
         */
        public boolean isSetSvid()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SVID$12) != 0;
            }
        }
        
        /**
         * Sets the "svid" element
         */
        public void setSvid(java.lang.String svid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SVID$12, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SVID$12);
                }
                target.setStringValue(svid);
            }
        }
        
        /**
         * Sets (as xml) the "svid" element
         */
        public void xsetSvid(org.apache.xmlbeans.XmlString svid)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SVID$12, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SVID$12);
                }
                target.set(svid);
            }
        }
        
        /**
         * Unsets the "svid" element
         */
        public void unsetSvid()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SVID$12, 0);
            }
        }
    }
}
