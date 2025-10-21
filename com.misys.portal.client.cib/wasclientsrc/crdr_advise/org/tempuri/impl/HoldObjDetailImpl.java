/*
 * XML Type:  holdObjDetail
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.HoldObjDetail
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * An XML holdObjDetail(@http://tempuri.org/).
 *
 * This is a complex type.
 */
public class HoldObjDetailImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.HoldObjDetail
{
    private static final long serialVersionUID = 1L;
    
    public HoldObjDetailImpl(org.apache.xmlbeans.SchemaType sType)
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
    private static final javax.xml.namespace.QName ACCOUNTNUMBER$10 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "ACCOUNT_NUMBER");
    private static final javax.xml.namespace.QName DESCRIPTION$12 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "DESCRIPTION");
    private static final javax.xml.namespace.QName FROMDATE$14 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "FROM_DATE");
    private static final javax.xml.namespace.QName TODATE$16 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "TO_DATE");
    private static final javax.xml.namespace.QName LOCKEDAMOUNT$18 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "LOCKED_AMOUNT");
    private static final javax.xml.namespace.QName INPUTTER$20 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "INPUTTER");
    private static final javax.xml.namespace.QName DATETIME$22 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "DATE_TIME");
    private static final javax.xml.namespace.QName AUTHORISER$24 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "AUTHORISER");
    private static final javax.xml.namespace.QName COCODE$26 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "CO_CODE");
    
    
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
     * Gets the "ACCOUNT_NUMBER" element
     */
    public java.lang.String getACCOUNTNUMBER()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTNUMBER$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ACCOUNT_NUMBER" element
     */
    public org.apache.xmlbeans.XmlString xgetACCOUNTNUMBER()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTNUMBER$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "ACCOUNT_NUMBER" element
     */
    public boolean isSetACCOUNTNUMBER()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCOUNTNUMBER$10) != 0;
        }
    }
    
    /**
     * Sets the "ACCOUNT_NUMBER" element
     */
    public void setACCOUNTNUMBER(java.lang.String accountnumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTNUMBER$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNTNUMBER$10);
            }
            target.setStringValue(accountnumber);
        }
    }
    
    /**
     * Sets (as xml) the "ACCOUNT_NUMBER" element
     */
    public void xsetACCOUNTNUMBER(org.apache.xmlbeans.XmlString accountnumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTNUMBER$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCOUNTNUMBER$10);
            }
            target.set(accountnumber);
        }
    }
    
    /**
     * Unsets the "ACCOUNT_NUMBER" element
     */
    public void unsetACCOUNTNUMBER()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCOUNTNUMBER$10, 0);
        }
    }
    
    /**
     * Gets the "DESCRIPTION" element
     */
    public java.lang.String getDESCRIPTION()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESCRIPTION$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DESCRIPTION" element
     */
    public org.apache.xmlbeans.XmlString xgetDESCRIPTION()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DESCRIPTION$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "DESCRIPTION" element
     */
    public boolean isSetDESCRIPTION()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DESCRIPTION$12) != 0;
        }
    }
    
    /**
     * Sets the "DESCRIPTION" element
     */
    public void setDESCRIPTION(java.lang.String description)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESCRIPTION$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DESCRIPTION$12);
            }
            target.setStringValue(description);
        }
    }
    
    /**
     * Sets (as xml) the "DESCRIPTION" element
     */
    public void xsetDESCRIPTION(org.apache.xmlbeans.XmlString description)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DESCRIPTION$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DESCRIPTION$12);
            }
            target.set(description);
        }
    }
    
    /**
     * Unsets the "DESCRIPTION" element
     */
    public void unsetDESCRIPTION()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DESCRIPTION$12, 0);
        }
    }
    
    /**
     * Gets the "FROM_DATE" element
     */
    public java.lang.String getFROMDATE()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FROMDATE$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FROM_DATE" element
     */
    public org.apache.xmlbeans.XmlString xgetFROMDATE()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FROMDATE$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "FROM_DATE" element
     */
    public boolean isSetFROMDATE()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FROMDATE$14) != 0;
        }
    }
    
    /**
     * Sets the "FROM_DATE" element
     */
    public void setFROMDATE(java.lang.String fromdate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FROMDATE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FROMDATE$14);
            }
            target.setStringValue(fromdate);
        }
    }
    
    /**
     * Sets (as xml) the "FROM_DATE" element
     */
    public void xsetFROMDATE(org.apache.xmlbeans.XmlString fromdate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FROMDATE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FROMDATE$14);
            }
            target.set(fromdate);
        }
    }
    
    /**
     * Unsets the "FROM_DATE" element
     */
    public void unsetFROMDATE()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FROMDATE$14, 0);
        }
    }
    
    /**
     * Gets the "TO_DATE" element
     */
    public java.lang.String getTODATE()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TODATE$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TO_DATE" element
     */
    public org.apache.xmlbeans.XmlString xgetTODATE()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TODATE$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "TO_DATE" element
     */
    public boolean isSetTODATE()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TODATE$16) != 0;
        }
    }
    
    /**
     * Sets the "TO_DATE" element
     */
    public void setTODATE(java.lang.String todate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TODATE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TODATE$16);
            }
            target.setStringValue(todate);
        }
    }
    
    /**
     * Sets (as xml) the "TO_DATE" element
     */
    public void xsetTODATE(org.apache.xmlbeans.XmlString todate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TODATE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TODATE$16);
            }
            target.set(todate);
        }
    }
    
    /**
     * Unsets the "TO_DATE" element
     */
    public void unsetTODATE()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TODATE$16, 0);
        }
    }
    
    /**
     * Gets the "LOCKED_AMOUNT" element
     */
    public java.lang.String getLOCKEDAMOUNT()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOCKEDAMOUNT$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LOCKED_AMOUNT" element
     */
    public org.apache.xmlbeans.XmlString xgetLOCKEDAMOUNT()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LOCKEDAMOUNT$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "LOCKED_AMOUNT" element
     */
    public boolean isSetLOCKEDAMOUNT()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOCKEDAMOUNT$18) != 0;
        }
    }
    
    /**
     * Sets the "LOCKED_AMOUNT" element
     */
    public void setLOCKEDAMOUNT(java.lang.String lockedamount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOCKEDAMOUNT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOCKEDAMOUNT$18);
            }
            target.setStringValue(lockedamount);
        }
    }
    
    /**
     * Sets (as xml) the "LOCKED_AMOUNT" element
     */
    public void xsetLOCKEDAMOUNT(org.apache.xmlbeans.XmlString lockedamount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LOCKEDAMOUNT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LOCKEDAMOUNT$18);
            }
            target.set(lockedamount);
        }
    }
    
    /**
     * Unsets the "LOCKED_AMOUNT" element
     */
    public void unsetLOCKEDAMOUNT()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOCKEDAMOUNT$18, 0);
        }
    }
    
    /**
     * Gets the "INPUTTER" element
     */
    public java.lang.String getINPUTTER()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INPUTTER$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "INPUTTER" element
     */
    public org.apache.xmlbeans.XmlString xgetINPUTTER()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INPUTTER$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "INPUTTER" element
     */
    public boolean isSetINPUTTER()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INPUTTER$20) != 0;
        }
    }
    
    /**
     * Sets the "INPUTTER" element
     */
    public void setINPUTTER(java.lang.String inputter)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INPUTTER$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INPUTTER$20);
            }
            target.setStringValue(inputter);
        }
    }
    
    /**
     * Sets (as xml) the "INPUTTER" element
     */
    public void xsetINPUTTER(org.apache.xmlbeans.XmlString inputter)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INPUTTER$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(INPUTTER$20);
            }
            target.set(inputter);
        }
    }
    
    /**
     * Unsets the "INPUTTER" element
     */
    public void unsetINPUTTER()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INPUTTER$20, 0);
        }
    }
    
    /**
     * Gets the "DATE_TIME" element
     */
    public java.lang.String getDATETIME()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DATETIME$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DATE_TIME" element
     */
    public org.apache.xmlbeans.XmlString xgetDATETIME()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DATETIME$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "DATE_TIME" element
     */
    public boolean isSetDATETIME()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DATETIME$22) != 0;
        }
    }
    
    /**
     * Sets the "DATE_TIME" element
     */
    public void setDATETIME(java.lang.String datetime)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DATETIME$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DATETIME$22);
            }
            target.setStringValue(datetime);
        }
    }
    
    /**
     * Sets (as xml) the "DATE_TIME" element
     */
    public void xsetDATETIME(org.apache.xmlbeans.XmlString datetime)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DATETIME$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DATETIME$22);
            }
            target.set(datetime);
        }
    }
    
    /**
     * Unsets the "DATE_TIME" element
     */
    public void unsetDATETIME()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DATETIME$22, 0);
        }
    }
    
    /**
     * Gets the "AUTHORISER" element
     */
    public java.lang.String getAUTHORISER()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHORISER$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AUTHORISER" element
     */
    public org.apache.xmlbeans.XmlString xgetAUTHORISER()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AUTHORISER$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "AUTHORISER" element
     */
    public boolean isSetAUTHORISER()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AUTHORISER$24) != 0;
        }
    }
    
    /**
     * Sets the "AUTHORISER" element
     */
    public void setAUTHORISER(java.lang.String authoriser)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHORISER$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AUTHORISER$24);
            }
            target.setStringValue(authoriser);
        }
    }
    
    /**
     * Sets (as xml) the "AUTHORISER" element
     */
    public void xsetAUTHORISER(org.apache.xmlbeans.XmlString authoriser)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AUTHORISER$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(AUTHORISER$24);
            }
            target.set(authoriser);
        }
    }
    
    /**
     * Unsets the "AUTHORISER" element
     */
    public void unsetAUTHORISER()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AUTHORISER$24, 0);
        }
    }
    
    /**
     * Gets the "CO_CODE" element
     */
    public java.lang.String getCOCODE()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COCODE$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CO_CODE" element
     */
    public org.apache.xmlbeans.XmlString xgetCOCODE()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COCODE$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "CO_CODE" element
     */
    public boolean isSetCOCODE()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COCODE$26) != 0;
        }
    }
    
    /**
     * Sets the "CO_CODE" element
     */
    public void setCOCODE(java.lang.String cocode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COCODE$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COCODE$26);
            }
            target.setStringValue(cocode);
        }
    }
    
    /**
     * Sets (as xml) the "CO_CODE" element
     */
    public void xsetCOCODE(org.apache.xmlbeans.XmlString cocode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COCODE$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COCODE$26);
            }
            target.set(cocode);
        }
    }
    
    /**
     * Unsets the "CO_CODE" element
     */
    public void unsetCOCODE()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COCODE$26, 0);
        }
    }
}
