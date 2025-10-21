/*
 * XML Type:  CrdPymntAuthntctRvrsRs
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRs
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cards.impl;
/**
 * An XML CrdPymntAuthntctRvrsRs(@http://www.cibeg.com/esb/financial/objects/v6.0/cards).
 *
 * This is a complex type.
 */
public class CrdPymntAuthntctRvrsRsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRs
{
    private static final long serialVersionUID = 1L;
    
    public CrdPymntAuthntctRvrsRsImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName REFERENCETRANSACTIONID$0 = 
        new javax.xml.namespace.QName("", "ReferenceTransactionId");
    private static final javax.xml.namespace.QName CHANNELCODE$2 = 
        new javax.xml.namespace.QName("", "ChannelCode");
    private static final javax.xml.namespace.QName BANKCONFIRMATIONID$4 = 
        new javax.xml.namespace.QName("", "BankConfirmationId");
    private static final javax.xml.namespace.QName HOSTMODEFLAG$6 = 
        new javax.xml.namespace.QName("", "HostModeFlag");
    private static final javax.xml.namespace.QName REQUESTIDENTIFIER$8 = 
        new javax.xml.namespace.QName("", "RequestIdentifier");
    private static final javax.xml.namespace.QName RETURNCODE$10 = 
        new javax.xml.namespace.QName("", "ReturnCode");
    private static final javax.xml.namespace.QName AUTHENTICATIONID$12 = 
        new javax.xml.namespace.QName("", "AuthenticationID");
    private static final javax.xml.namespace.QName CARDACCEPTORTERMINALID$14 = 
        new javax.xml.namespace.QName("", "CardAcceptorTerminalId");
    private static final javax.xml.namespace.QName CARDACCEPTORIDENTIFICATIONCODE$16 = 
        new javax.xml.namespace.QName("", "CardAcceptorIdentificationCode");
    private static final javax.xml.namespace.QName PERSONALIDENTIFICATIONNUMBERDATA$18 = 
        new javax.xml.namespace.QName("", "PersonalIdentificationNumberData");
    private static final javax.xml.namespace.QName PARENTFUNCTIONID$20 = 
        new javax.xml.namespace.QName("", "ParentFunctionId");
    
    
    /**
     * Gets the "ReferenceTransactionId" element
     */
    public java.lang.String getReferenceTransactionId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFERENCETRANSACTIONID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReferenceTransactionId" element
     */
    public org.apache.xmlbeans.XmlString xgetReferenceTransactionId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REFERENCETRANSACTIONID$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ReferenceTransactionId" element
     */
    public void setReferenceTransactionId(java.lang.String referenceTransactionId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFERENCETRANSACTIONID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REFERENCETRANSACTIONID$0);
            }
            target.setStringValue(referenceTransactionId);
        }
    }
    
    /**
     * Sets (as xml) the "ReferenceTransactionId" element
     */
    public void xsetReferenceTransactionId(org.apache.xmlbeans.XmlString referenceTransactionId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REFERENCETRANSACTIONID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REFERENCETRANSACTIONID$0);
            }
            target.set(referenceTransactionId);
        }
    }
    
    /**
     * Gets the "ChannelCode" element
     */
    public java.lang.String getChannelCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHANNELCODE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChannelCode" element
     */
    public org.apache.xmlbeans.XmlString xgetChannelCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHANNELCODE$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ChannelCode" element
     */
    public void setChannelCode(java.lang.String channelCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHANNELCODE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHANNELCODE$2);
            }
            target.setStringValue(channelCode);
        }
    }
    
    /**
     * Sets (as xml) the "ChannelCode" element
     */
    public void xsetChannelCode(org.apache.xmlbeans.XmlString channelCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHANNELCODE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CHANNELCODE$2);
            }
            target.set(channelCode);
        }
    }
    
    /**
     * Gets the "BankConfirmationId" element
     */
    public java.lang.String getBankConfirmationId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKCONFIRMATIONID$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BankConfirmationId" element
     */
    public org.apache.xmlbeans.XmlString xgetBankConfirmationId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BANKCONFIRMATIONID$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "BankConfirmationId" element
     */
    public boolean isSetBankConfirmationId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BANKCONFIRMATIONID$4) != 0;
        }
    }
    
    /**
     * Sets the "BankConfirmationId" element
     */
    public void setBankConfirmationId(java.lang.String bankConfirmationId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKCONFIRMATIONID$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BANKCONFIRMATIONID$4);
            }
            target.setStringValue(bankConfirmationId);
        }
    }
    
    /**
     * Sets (as xml) the "BankConfirmationId" element
     */
    public void xsetBankConfirmationId(org.apache.xmlbeans.XmlString bankConfirmationId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BANKCONFIRMATIONID$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BANKCONFIRMATIONID$4);
            }
            target.set(bankConfirmationId);
        }
    }
    
    /**
     * Unsets the "BankConfirmationId" element
     */
    public void unsetBankConfirmationId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BANKCONFIRMATIONID$4, 0);
        }
    }
    
    /**
     * Gets the "HostModeFlag" element
     */
    public java.lang.String getHostModeFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOSTMODEFLAG$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "HostModeFlag" element
     */
    public org.apache.xmlbeans.XmlString xgetHostModeFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(HOSTMODEFLAG$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "HostModeFlag" element
     */
    public boolean isSetHostModeFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HOSTMODEFLAG$6) != 0;
        }
    }
    
    /**
     * Sets the "HostModeFlag" element
     */
    public void setHostModeFlag(java.lang.String hostModeFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOSTMODEFLAG$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HOSTMODEFLAG$6);
            }
            target.setStringValue(hostModeFlag);
        }
    }
    
    /**
     * Sets (as xml) the "HostModeFlag" element
     */
    public void xsetHostModeFlag(org.apache.xmlbeans.XmlString hostModeFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(HOSTMODEFLAG$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(HOSTMODEFLAG$6);
            }
            target.set(hostModeFlag);
        }
    }
    
    /**
     * Unsets the "HostModeFlag" element
     */
    public void unsetHostModeFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HOSTMODEFLAG$6, 0);
        }
    }
    
    /**
     * Gets the "RequestIdentifier" element
     */
    public java.lang.String getRequestIdentifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REQUESTIDENTIFIER$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RequestIdentifier" element
     */
    public org.apache.xmlbeans.XmlString xgetRequestIdentifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REQUESTIDENTIFIER$8, 0);
            return target;
        }
    }
    
    /**
     * Sets the "RequestIdentifier" element
     */
    public void setRequestIdentifier(java.lang.String requestIdentifier)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REQUESTIDENTIFIER$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REQUESTIDENTIFIER$8);
            }
            target.setStringValue(requestIdentifier);
        }
    }
    
    /**
     * Sets (as xml) the "RequestIdentifier" element
     */
    public void xsetRequestIdentifier(org.apache.xmlbeans.XmlString requestIdentifier)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REQUESTIDENTIFIER$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REQUESTIDENTIFIER$8);
            }
            target.set(requestIdentifier);
        }
    }
    
    /**
     * Gets the "ReturnCode" element
     */
    public java.lang.String getReturnCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETURNCODE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReturnCode" element
     */
    public org.apache.xmlbeans.XmlString xgetReturnCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RETURNCODE$10, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ReturnCode" element
     */
    public void setReturnCode(java.lang.String returnCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETURNCODE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RETURNCODE$10);
            }
            target.setStringValue(returnCode);
        }
    }
    
    /**
     * Sets (as xml) the "ReturnCode" element
     */
    public void xsetReturnCode(org.apache.xmlbeans.XmlString returnCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RETURNCODE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RETURNCODE$10);
            }
            target.set(returnCode);
        }
    }
    
    /**
     * Gets the "AuthenticationID" element
     */
    public java.lang.String getAuthenticationID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHENTICATIONID$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AuthenticationID" element
     */
    public org.apache.xmlbeans.XmlString xgetAuthenticationID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AUTHENTICATIONID$12, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AuthenticationID" element
     */
    public void setAuthenticationID(java.lang.String authenticationID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHENTICATIONID$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AUTHENTICATIONID$12);
            }
            target.setStringValue(authenticationID);
        }
    }
    
    /**
     * Sets (as xml) the "AuthenticationID" element
     */
    public void xsetAuthenticationID(org.apache.xmlbeans.XmlString authenticationID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(AUTHENTICATIONID$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(AUTHENTICATIONID$12);
            }
            target.set(authenticationID);
        }
    }
    
    /**
     * Gets the "CardAcceptorTerminalId" element
     */
    public java.lang.String getCardAcceptorTerminalId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDACCEPTORTERMINALID$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardAcceptorTerminalId" element
     */
    public org.apache.xmlbeans.XmlString xgetCardAcceptorTerminalId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDACCEPTORTERMINALID$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardAcceptorTerminalId" element
     */
    public boolean isSetCardAcceptorTerminalId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDACCEPTORTERMINALID$14) != 0;
        }
    }
    
    /**
     * Sets the "CardAcceptorTerminalId" element
     */
    public void setCardAcceptorTerminalId(java.lang.String cardAcceptorTerminalId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDACCEPTORTERMINALID$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDACCEPTORTERMINALID$14);
            }
            target.setStringValue(cardAcceptorTerminalId);
        }
    }
    
    /**
     * Sets (as xml) the "CardAcceptorTerminalId" element
     */
    public void xsetCardAcceptorTerminalId(org.apache.xmlbeans.XmlString cardAcceptorTerminalId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDACCEPTORTERMINALID$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CARDACCEPTORTERMINALID$14);
            }
            target.set(cardAcceptorTerminalId);
        }
    }
    
    /**
     * Unsets the "CardAcceptorTerminalId" element
     */
    public void unsetCardAcceptorTerminalId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDACCEPTORTERMINALID$14, 0);
        }
    }
    
    /**
     * Gets the "CardAcceptorIdentificationCode" element
     */
    public java.lang.String getCardAcceptorIdentificationCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDACCEPTORIDENTIFICATIONCODE$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardAcceptorIdentificationCode" element
     */
    public org.apache.xmlbeans.XmlString xgetCardAcceptorIdentificationCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDACCEPTORIDENTIFICATIONCODE$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardAcceptorIdentificationCode" element
     */
    public boolean isSetCardAcceptorIdentificationCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDACCEPTORIDENTIFICATIONCODE$16) != 0;
        }
    }
    
    /**
     * Sets the "CardAcceptorIdentificationCode" element
     */
    public void setCardAcceptorIdentificationCode(java.lang.String cardAcceptorIdentificationCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDACCEPTORIDENTIFICATIONCODE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDACCEPTORIDENTIFICATIONCODE$16);
            }
            target.setStringValue(cardAcceptorIdentificationCode);
        }
    }
    
    /**
     * Sets (as xml) the "CardAcceptorIdentificationCode" element
     */
    public void xsetCardAcceptorIdentificationCode(org.apache.xmlbeans.XmlString cardAcceptorIdentificationCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDACCEPTORIDENTIFICATIONCODE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CARDACCEPTORIDENTIFICATIONCODE$16);
            }
            target.set(cardAcceptorIdentificationCode);
        }
    }
    
    /**
     * Unsets the "CardAcceptorIdentificationCode" element
     */
    public void unsetCardAcceptorIdentificationCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDACCEPTORIDENTIFICATIONCODE$16, 0);
        }
    }
    
    /**
     * Gets the "PersonalIdentificationNumberData" element
     */
    public java.lang.String getPersonalIdentificationNumberData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PERSONALIDENTIFICATIONNUMBERDATA$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PersonalIdentificationNumberData" element
     */
    public org.apache.xmlbeans.XmlString xgetPersonalIdentificationNumberData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PERSONALIDENTIFICATIONNUMBERDATA$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "PersonalIdentificationNumberData" element
     */
    public boolean isSetPersonalIdentificationNumberData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PERSONALIDENTIFICATIONNUMBERDATA$18) != 0;
        }
    }
    
    /**
     * Sets the "PersonalIdentificationNumberData" element
     */
    public void setPersonalIdentificationNumberData(java.lang.String personalIdentificationNumberData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PERSONALIDENTIFICATIONNUMBERDATA$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PERSONALIDENTIFICATIONNUMBERDATA$18);
            }
            target.setStringValue(personalIdentificationNumberData);
        }
    }
    
    /**
     * Sets (as xml) the "PersonalIdentificationNumberData" element
     */
    public void xsetPersonalIdentificationNumberData(org.apache.xmlbeans.XmlString personalIdentificationNumberData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PERSONALIDENTIFICATIONNUMBERDATA$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PERSONALIDENTIFICATIONNUMBERDATA$18);
            }
            target.set(personalIdentificationNumberData);
        }
    }
    
    /**
     * Unsets the "PersonalIdentificationNumberData" element
     */
    public void unsetPersonalIdentificationNumberData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PERSONALIDENTIFICATIONNUMBERDATA$18, 0);
        }
    }
    
    /**
     * Gets the "ParentFunctionId" element
     */
    public java.lang.String getParentFunctionId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARENTFUNCTIONID$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ParentFunctionId" element
     */
    public org.apache.xmlbeans.XmlString xgetParentFunctionId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARENTFUNCTIONID$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "ParentFunctionId" element
     */
    public boolean isSetParentFunctionId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARENTFUNCTIONID$20) != 0;
        }
    }
    
    /**
     * Sets the "ParentFunctionId" element
     */
    public void setParentFunctionId(java.lang.String parentFunctionId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARENTFUNCTIONID$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARENTFUNCTIONID$20);
            }
            target.setStringValue(parentFunctionId);
        }
    }
    
    /**
     * Sets (as xml) the "ParentFunctionId" element
     */
    public void xsetParentFunctionId(org.apache.xmlbeans.XmlString parentFunctionId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARENTFUNCTIONID$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PARENTFUNCTIONID$20);
            }
            target.set(parentFunctionId);
        }
    }
    
    /**
     * Unsets the "ParentFunctionId" element
     */
    public void unsetParentFunctionId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARENTFUNCTIONID$20, 0);
        }
    }
}
