/*
 * XML Type:  adviseDetailsObj
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.AdviseDetailsObj
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * An XML adviseDetailsObj(@http://tempuri.org/).
 *
 * This is a complex type.
 */
public class AdviseDetailsObjImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.AdviseDetailsObj
{
    private static final long serialVersionUID = 1L;
    
    public AdviseDetailsObjImpl(org.apache.xmlbeans.SchemaType sType)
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
    private static final javax.xml.namespace.QName RETURNCODE$8 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "RETURN_CODE");
    private static final javax.xml.namespace.QName ADVICEDETAILS$10 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "ADVICE_DETAILS");
    
    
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
     * Gets the "RETURN_CODE" element
     */
    public java.lang.String getRETURNCODE()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETURNCODE$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RETURN_CODE" element
     */
    public org.apache.xmlbeans.XmlString xgetRETURNCODE()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RETURNCODE$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "RETURN_CODE" element
     */
    public boolean isSetRETURNCODE()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RETURNCODE$8) != 0;
        }
    }
    
    /**
     * Sets the "RETURN_CODE" element
     */
    public void setRETURNCODE(java.lang.String returncode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETURNCODE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RETURNCODE$8);
            }
            target.setStringValue(returncode);
        }
    }
    
    /**
     * Sets (as xml) the "RETURN_CODE" element
     */
    public void xsetRETURNCODE(org.apache.xmlbeans.XmlString returncode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RETURNCODE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RETURNCODE$8);
            }
            target.set(returncode);
        }
    }
    
    /**
     * Unsets the "RETURN_CODE" element
     */
    public void unsetRETURNCODE()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RETURNCODE$8, 0);
        }
    }
    
    /**
     * Gets the "ADVICE_DETAILS" element
     */
    public java.lang.String getADVICEDETAILS()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADVICEDETAILS$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ADVICE_DETAILS" element
     */
    public org.apache.xmlbeans.XmlString xgetADVICEDETAILS()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ADVICEDETAILS$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "ADVICE_DETAILS" element
     */
    public boolean isSetADVICEDETAILS()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADVICEDETAILS$10) != 0;
        }
    }
    
    /**
     * Sets the "ADVICE_DETAILS" element
     */
    public void setADVICEDETAILS(java.lang.String advicedetails)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADVICEDETAILS$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADVICEDETAILS$10);
            }
            target.setStringValue(advicedetails);
        }
    }
    
    /**
     * Sets (as xml) the "ADVICE_DETAILS" element
     */
    public void xsetADVICEDETAILS(org.apache.xmlbeans.XmlString advicedetails)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ADVICEDETAILS$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ADVICEDETAILS$10);
            }
            target.set(advicedetails);
        }
    }
    
    /**
     * Unsets the "ADVICE_DETAILS" element
     */
    public void unsetADVICEDETAILS()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADVICEDETAILS$10, 0);
        }
    }
}
