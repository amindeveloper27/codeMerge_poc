/*
 * An XML document type.
 * Localname: getHoldRefDetails
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.GetHoldRefDetailsDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one getHoldRefDetails(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class GetHoldRefDetailsDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.GetHoldRefDetailsDocument
{
    private static final long serialVersionUID = 1L;
    
    public GetHoldRefDetailsDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName GETHOLDREFDETAILS$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "getHoldRefDetails");
    
    
    /**
     * Gets the "getHoldRefDetails" element
     */
    public org.tempuri.GetHoldRefDetailsDocument.GetHoldRefDetails getGetHoldRefDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.GetHoldRefDetailsDocument.GetHoldRefDetails target = null;
            target = (org.tempuri.GetHoldRefDetailsDocument.GetHoldRefDetails)get_store().find_element_user(GETHOLDREFDETAILS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "getHoldRefDetails" element
     */
    public void setGetHoldRefDetails(org.tempuri.GetHoldRefDetailsDocument.GetHoldRefDetails getHoldRefDetails)
    {
        generatedSetterHelperImpl(getHoldRefDetails, GETHOLDREFDETAILS$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "getHoldRefDetails" element
     */
    public org.tempuri.GetHoldRefDetailsDocument.GetHoldRefDetails addNewGetHoldRefDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.GetHoldRefDetailsDocument.GetHoldRefDetails target = null;
            target = (org.tempuri.GetHoldRefDetailsDocument.GetHoldRefDetails)get_store().add_element_user(GETHOLDREFDETAILS$0);
            return target;
        }
    }
    /**
     * An XML getHoldRefDetails(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class GetHoldRefDetailsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.GetHoldRefDetailsDocument.GetHoldRefDetails
    {
        private static final long serialVersionUID = 1L;
        
        public GetHoldRefDetailsImpl(org.apache.xmlbeans.SchemaType sType)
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
    }
}
