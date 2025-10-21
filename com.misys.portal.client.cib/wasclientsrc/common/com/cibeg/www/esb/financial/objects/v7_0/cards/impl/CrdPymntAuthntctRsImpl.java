/*
 * XML Type:  CrdPymntAuthntctRs
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.CrdPymntAuthntctRs
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML CrdPymntAuthntctRs(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class CrdPymntAuthntctRsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.CrdPymntAuthntctRs
{
    private static final long serialVersionUID = 1L;
    
    public CrdPymntAuthntctRsImpl(org.apache.xmlbeans.SchemaType sType)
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
    private static final javax.xml.namespace.QName CARDACCEPTORTERMINALID$12 = 
        new javax.xml.namespace.QName("", "CardAcceptorTerminalId");
    private static final javax.xml.namespace.QName CARDACCEPTORIDENTIFICATIONCODE$14 = 
        new javax.xml.namespace.QName("", "CardAcceptorIdentificationCode");
    private static final javax.xml.namespace.QName PERSONALIDENTIFICATIONNUMBERDATA$16 = 
        new javax.xml.namespace.QName("", "PersonalIdentificationNumberData");
    private static final javax.xml.namespace.QName PARENTFUNCTIONID$18 = 
        new javax.xml.namespace.QName("", "ParentFunctionId");
    private static final javax.xml.namespace.QName AUTHENTICATIONNUMBERLIST$20 = 
        new javax.xml.namespace.QName("", "AuthenticationNumberList");
    
    
    /**
     * Gets array of all "ReferenceTransactionId" elements
     */
    public java.lang.String[] getReferenceTransactionIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(REFERENCETRANSACTIONID$0, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "ReferenceTransactionId" element
     */
    public java.lang.String getReferenceTransactionIdArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFERENCETRANSACTIONID$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "ReferenceTransactionId" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type[] xgetReferenceTransactionIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(REFERENCETRANSACTIONID$0, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "ReferenceTransactionId" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetReferenceTransactionIdArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(REFERENCETRANSACTIONID$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "ReferenceTransactionId" element
     */
    public int sizeOfReferenceTransactionIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REFERENCETRANSACTIONID$0);
        }
    }
    
    /**
     * Sets array of all "ReferenceTransactionId" element
     */
    public void setReferenceTransactionIdArray(java.lang.String[] referenceTransactionIdArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(referenceTransactionIdArray, REFERENCETRANSACTIONID$0);
        }
    }
    
    /**
     * Sets ith "ReferenceTransactionId" element
     */
    public void setReferenceTransactionIdArray(int i, java.lang.String referenceTransactionId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFERENCETRANSACTIONID$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(referenceTransactionId);
        }
    }
    
    /**
     * Sets (as xml) array of all "ReferenceTransactionId" element
     */
    public void xsetReferenceTransactionIdArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type[]referenceTransactionIdArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(referenceTransactionIdArray, REFERENCETRANSACTIONID$0);
        }
    }
    
    /**
     * Sets (as xml) ith "ReferenceTransactionId" element
     */
    public void xsetReferenceTransactionIdArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type referenceTransactionId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(REFERENCETRANSACTIONID$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(referenceTransactionId);
        }
    }
    
    /**
     * Inserts the value as the ith "ReferenceTransactionId" element
     */
    public void insertReferenceTransactionId(int i, java.lang.String referenceTransactionId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(REFERENCETRANSACTIONID$0, i);
            target.setStringValue(referenceTransactionId);
        }
    }
    
    /**
     * Appends the value as the last "ReferenceTransactionId" element
     */
    public void addReferenceTransactionId(java.lang.String referenceTransactionId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REFERENCETRANSACTIONID$0);
            target.setStringValue(referenceTransactionId);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ReferenceTransactionId" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type insertNewReferenceTransactionId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().insert_element_user(REFERENCETRANSACTIONID$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ReferenceTransactionId" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type addNewReferenceTransactionId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().add_element_user(REFERENCETRANSACTIONID$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "ReferenceTransactionId" element
     */
    public void removeReferenceTransactionId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REFERENCETRANSACTIONID$0, i);
        }
    }
    
    /**
     * Gets array of all "ChannelCode" elements
     */
    public java.lang.String[] getChannelCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CHANNELCODE$2, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "ChannelCode" element
     */
    public java.lang.String getChannelCodeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHANNELCODE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "ChannelCode" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type[] xgetChannelCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CHANNELCODE$2, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "ChannelCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type xgetChannelCodeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().find_element_user(CHANNELCODE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "ChannelCode" element
     */
    public int sizeOfChannelCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHANNELCODE$2);
        }
    }
    
    /**
     * Sets array of all "ChannelCode" element
     */
    public void setChannelCodeArray(java.lang.String[] channelCodeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(channelCodeArray, CHANNELCODE$2);
        }
    }
    
    /**
     * Sets ith "ChannelCode" element
     */
    public void setChannelCodeArray(int i, java.lang.String channelCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHANNELCODE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(channelCode);
        }
    }
    
    /**
     * Sets (as xml) array of all "ChannelCode" element
     */
    public void xsetChannelCodeArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type[]channelCodeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(channelCodeArray, CHANNELCODE$2);
        }
    }
    
    /**
     * Sets (as xml) ith "ChannelCode" element
     */
    public void xsetChannelCodeArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type channelCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().find_element_user(CHANNELCODE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(channelCode);
        }
    }
    
    /**
     * Inserts the value as the ith "ChannelCode" element
     */
    public void insertChannelCode(int i, java.lang.String channelCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(CHANNELCODE$2, i);
            target.setStringValue(channelCode);
        }
    }
    
    /**
     * Appends the value as the last "ChannelCode" element
     */
    public void addChannelCode(java.lang.String channelCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHANNELCODE$2);
            target.setStringValue(channelCode);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ChannelCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type insertNewChannelCode(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().insert_element_user(CHANNELCODE$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ChannelCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type addNewChannelCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().add_element_user(CHANNELCODE$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "ChannelCode" element
     */
    public void removeChannelCode(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHANNELCODE$2, i);
        }
    }
    
    /**
     * Gets array of all "BankConfirmationId" elements
     */
    public java.lang.String[] getBankConfirmationIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(BANKCONFIRMATIONID$4, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "BankConfirmationId" element
     */
    public java.lang.String getBankConfirmationIdArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKCONFIRMATIONID$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "BankConfirmationId" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type[] xgetBankConfirmationIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(BANKCONFIRMATIONID$4, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "BankConfirmationId" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetBankConfirmationIdArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(BANKCONFIRMATIONID$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "BankConfirmationId" element
     */
    public int sizeOfBankConfirmationIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BANKCONFIRMATIONID$4);
        }
    }
    
    /**
     * Sets array of all "BankConfirmationId" element
     */
    public void setBankConfirmationIdArray(java.lang.String[] bankConfirmationIdArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(bankConfirmationIdArray, BANKCONFIRMATIONID$4);
        }
    }
    
    /**
     * Sets ith "BankConfirmationId" element
     */
    public void setBankConfirmationIdArray(int i, java.lang.String bankConfirmationId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKCONFIRMATIONID$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(bankConfirmationId);
        }
    }
    
    /**
     * Sets (as xml) array of all "BankConfirmationId" element
     */
    public void xsetBankConfirmationIdArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type[]bankConfirmationIdArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(bankConfirmationIdArray, BANKCONFIRMATIONID$4);
        }
    }
    
    /**
     * Sets (as xml) ith "BankConfirmationId" element
     */
    public void xsetBankConfirmationIdArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type bankConfirmationId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(BANKCONFIRMATIONID$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(bankConfirmationId);
        }
    }
    
    /**
     * Inserts the value as the ith "BankConfirmationId" element
     */
    public void insertBankConfirmationId(int i, java.lang.String bankConfirmationId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(BANKCONFIRMATIONID$4, i);
            target.setStringValue(bankConfirmationId);
        }
    }
    
    /**
     * Appends the value as the last "BankConfirmationId" element
     */
    public void addBankConfirmationId(java.lang.String bankConfirmationId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BANKCONFIRMATIONID$4);
            target.setStringValue(bankConfirmationId);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "BankConfirmationId" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type insertNewBankConfirmationId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().insert_element_user(BANKCONFIRMATIONID$4, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "BankConfirmationId" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type addNewBankConfirmationId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().add_element_user(BANKCONFIRMATIONID$4);
            return target;
        }
    }
    
    /**
     * Removes the ith "BankConfirmationId" element
     */
    public void removeBankConfirmationId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BANKCONFIRMATIONID$4, i);
        }
    }
    
    /**
     * Gets array of all "HostModeFlag" elements
     */
    public java.lang.String[] getHostModeFlagArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(HOSTMODEFLAG$6, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "HostModeFlag" element
     */
    public java.lang.String getHostModeFlagArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOSTMODEFLAG$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "HostModeFlag" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type[] xgetHostModeFlagArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(HOSTMODEFLAG$6, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "HostModeFlag" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type xgetHostModeFlagArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().find_element_user(HOSTMODEFLAG$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "HostModeFlag" element
     */
    public int sizeOfHostModeFlagArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HOSTMODEFLAG$6);
        }
    }
    
    /**
     * Sets array of all "HostModeFlag" element
     */
    public void setHostModeFlagArray(java.lang.String[] hostModeFlagArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(hostModeFlagArray, HOSTMODEFLAG$6);
        }
    }
    
    /**
     * Sets ith "HostModeFlag" element
     */
    public void setHostModeFlagArray(int i, java.lang.String hostModeFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOSTMODEFLAG$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(hostModeFlag);
        }
    }
    
    /**
     * Sets (as xml) array of all "HostModeFlag" element
     */
    public void xsetHostModeFlagArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type[]hostModeFlagArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(hostModeFlagArray, HOSTMODEFLAG$6);
        }
    }
    
    /**
     * Sets (as xml) ith "HostModeFlag" element
     */
    public void xsetHostModeFlagArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type hostModeFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().find_element_user(HOSTMODEFLAG$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(hostModeFlag);
        }
    }
    
    /**
     * Inserts the value as the ith "HostModeFlag" element
     */
    public void insertHostModeFlag(int i, java.lang.String hostModeFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(HOSTMODEFLAG$6, i);
            target.setStringValue(hostModeFlag);
        }
    }
    
    /**
     * Appends the value as the last "HostModeFlag" element
     */
    public void addHostModeFlag(java.lang.String hostModeFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HOSTMODEFLAG$6);
            target.setStringValue(hostModeFlag);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "HostModeFlag" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type insertNewHostModeFlag(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().insert_element_user(HOSTMODEFLAG$6, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "HostModeFlag" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type addNewHostModeFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().add_element_user(HOSTMODEFLAG$6);
            return target;
        }
    }
    
    /**
     * Removes the ith "HostModeFlag" element
     */
    public void removeHostModeFlag(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HOSTMODEFLAG$6, i);
        }
    }
    
    /**
     * Gets array of all "RequestIdentifier" elements
     */
    public java.lang.String[] getRequestIdentifierArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(REQUESTIDENTIFIER$8, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "RequestIdentifier" element
     */
    public java.lang.String getRequestIdentifierArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REQUESTIDENTIFIER$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "RequestIdentifier" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type[] xgetRequestIdentifierArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(REQUESTIDENTIFIER$8, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "RequestIdentifier" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetRequestIdentifierArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(REQUESTIDENTIFIER$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "RequestIdentifier" element
     */
    public int sizeOfRequestIdentifierArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REQUESTIDENTIFIER$8);
        }
    }
    
    /**
     * Sets array of all "RequestIdentifier" element
     */
    public void setRequestIdentifierArray(java.lang.String[] requestIdentifierArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(requestIdentifierArray, REQUESTIDENTIFIER$8);
        }
    }
    
    /**
     * Sets ith "RequestIdentifier" element
     */
    public void setRequestIdentifierArray(int i, java.lang.String requestIdentifier)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REQUESTIDENTIFIER$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(requestIdentifier);
        }
    }
    
    /**
     * Sets (as xml) array of all "RequestIdentifier" element
     */
    public void xsetRequestIdentifierArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type[]requestIdentifierArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(requestIdentifierArray, REQUESTIDENTIFIER$8);
        }
    }
    
    /**
     * Sets (as xml) ith "RequestIdentifier" element
     */
    public void xsetRequestIdentifierArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type requestIdentifier)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(REQUESTIDENTIFIER$8, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(requestIdentifier);
        }
    }
    
    /**
     * Inserts the value as the ith "RequestIdentifier" element
     */
    public void insertRequestIdentifier(int i, java.lang.String requestIdentifier)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(REQUESTIDENTIFIER$8, i);
            target.setStringValue(requestIdentifier);
        }
    }
    
    /**
     * Appends the value as the last "RequestIdentifier" element
     */
    public void addRequestIdentifier(java.lang.String requestIdentifier)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REQUESTIDENTIFIER$8);
            target.setStringValue(requestIdentifier);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "RequestIdentifier" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type insertNewRequestIdentifier(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().insert_element_user(REQUESTIDENTIFIER$8, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "RequestIdentifier" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type addNewRequestIdentifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().add_element_user(REQUESTIDENTIFIER$8);
            return target;
        }
    }
    
    /**
     * Removes the ith "RequestIdentifier" element
     */
    public void removeRequestIdentifier(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REQUESTIDENTIFIER$8, i);
        }
    }
    
    /**
     * Gets array of all "ReturnCode" elements
     */
    public java.lang.String[] getReturnCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(RETURNCODE$10, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "ReturnCode" element
     */
    public java.lang.String getReturnCodeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETURNCODE$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "ReturnCode" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type[] xgetReturnCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(RETURNCODE$10, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "ReturnCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type xgetReturnCodeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type)get_store().find_element_user(RETURNCODE$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "ReturnCode" element
     */
    public int sizeOfReturnCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RETURNCODE$10);
        }
    }
    
    /**
     * Sets array of all "ReturnCode" element
     */
    public void setReturnCodeArray(java.lang.String[] returnCodeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(returnCodeArray, RETURNCODE$10);
        }
    }
    
    /**
     * Sets ith "ReturnCode" element
     */
    public void setReturnCodeArray(int i, java.lang.String returnCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETURNCODE$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(returnCode);
        }
    }
    
    /**
     * Sets (as xml) array of all "ReturnCode" element
     */
    public void xsetReturnCodeArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type[]returnCodeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(returnCodeArray, RETURNCODE$10);
        }
    }
    
    /**
     * Sets (as xml) ith "ReturnCode" element
     */
    public void xsetReturnCodeArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type returnCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type)get_store().find_element_user(RETURNCODE$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(returnCode);
        }
    }
    
    /**
     * Inserts the value as the ith "ReturnCode" element
     */
    public void insertReturnCode(int i, java.lang.String returnCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(RETURNCODE$10, i);
            target.setStringValue(returnCode);
        }
    }
    
    /**
     * Appends the value as the last "ReturnCode" element
     */
    public void addReturnCode(java.lang.String returnCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RETURNCODE$10);
            target.setStringValue(returnCode);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ReturnCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type insertNewReturnCode(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type)get_store().insert_element_user(RETURNCODE$10, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ReturnCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type addNewReturnCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type)get_store().add_element_user(RETURNCODE$10);
            return target;
        }
    }
    
    /**
     * Removes the ith "ReturnCode" element
     */
    public void removeReturnCode(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RETURNCODE$10, i);
        }
    }
    
    /**
     * Gets array of all "CardAcceptorTerminalId" elements
     */
    public java.lang.String[] getCardAcceptorTerminalIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CARDACCEPTORTERMINALID$12, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "CardAcceptorTerminalId" element
     */
    public java.lang.String getCardAcceptorTerminalIdArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDACCEPTORTERMINALID$12, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "CardAcceptorTerminalId" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type[] xgetCardAcceptorTerminalIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CARDACCEPTORTERMINALID$12, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "CardAcceptorTerminalId" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type xgetCardAcceptorTerminalIdArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type)get_store().find_element_user(CARDACCEPTORTERMINALID$12, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CardAcceptorTerminalId" element
     */
    public int sizeOfCardAcceptorTerminalIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDACCEPTORTERMINALID$12);
        }
    }
    
    /**
     * Sets array of all "CardAcceptorTerminalId" element
     */
    public void setCardAcceptorTerminalIdArray(java.lang.String[] cardAcceptorTerminalIdArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(cardAcceptorTerminalIdArray, CARDACCEPTORTERMINALID$12);
        }
    }
    
    /**
     * Sets ith "CardAcceptorTerminalId" element
     */
    public void setCardAcceptorTerminalIdArray(int i, java.lang.String cardAcceptorTerminalId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDACCEPTORTERMINALID$12, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(cardAcceptorTerminalId);
        }
    }
    
    /**
     * Sets (as xml) array of all "CardAcceptorTerminalId" element
     */
    public void xsetCardAcceptorTerminalIdArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type[]cardAcceptorTerminalIdArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(cardAcceptorTerminalIdArray, CARDACCEPTORTERMINALID$12);
        }
    }
    
    /**
     * Sets (as xml) ith "CardAcceptorTerminalId" element
     */
    public void xsetCardAcceptorTerminalIdArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type cardAcceptorTerminalId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type)get_store().find_element_user(CARDACCEPTORTERMINALID$12, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(cardAcceptorTerminalId);
        }
    }
    
    /**
     * Inserts the value as the ith "CardAcceptorTerminalId" element
     */
    public void insertCardAcceptorTerminalId(int i, java.lang.String cardAcceptorTerminalId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(CARDACCEPTORTERMINALID$12, i);
            target.setStringValue(cardAcceptorTerminalId);
        }
    }
    
    /**
     * Appends the value as the last "CardAcceptorTerminalId" element
     */
    public void addCardAcceptorTerminalId(java.lang.String cardAcceptorTerminalId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDACCEPTORTERMINALID$12);
            target.setStringValue(cardAcceptorTerminalId);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CardAcceptorTerminalId" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type insertNewCardAcceptorTerminalId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type)get_store().insert_element_user(CARDACCEPTORTERMINALID$12, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CardAcceptorTerminalId" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type addNewCardAcceptorTerminalId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type)get_store().add_element_user(CARDACCEPTORTERMINALID$12);
            return target;
        }
    }
    
    /**
     * Removes the ith "CardAcceptorTerminalId" element
     */
    public void removeCardAcceptorTerminalId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDACCEPTORTERMINALID$12, i);
        }
    }
    
    /**
     * Gets array of all "CardAcceptorIdentificationCode" elements
     */
    public java.lang.String[] getCardAcceptorIdentificationCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CARDACCEPTORIDENTIFICATIONCODE$14, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "CardAcceptorIdentificationCode" element
     */
    public java.lang.String getCardAcceptorIdentificationCodeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDACCEPTORIDENTIFICATIONCODE$14, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "CardAcceptorIdentificationCode" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type[] xgetCardAcceptorIdentificationCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CARDACCEPTORIDENTIFICATIONCODE$14, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "CardAcceptorIdentificationCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type xgetCardAcceptorIdentificationCodeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().find_element_user(CARDACCEPTORIDENTIFICATIONCODE$14, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CardAcceptorIdentificationCode" element
     */
    public int sizeOfCardAcceptorIdentificationCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDACCEPTORIDENTIFICATIONCODE$14);
        }
    }
    
    /**
     * Sets array of all "CardAcceptorIdentificationCode" element
     */
    public void setCardAcceptorIdentificationCodeArray(java.lang.String[] cardAcceptorIdentificationCodeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(cardAcceptorIdentificationCodeArray, CARDACCEPTORIDENTIFICATIONCODE$14);
        }
    }
    
    /**
     * Sets ith "CardAcceptorIdentificationCode" element
     */
    public void setCardAcceptorIdentificationCodeArray(int i, java.lang.String cardAcceptorIdentificationCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDACCEPTORIDENTIFICATIONCODE$14, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(cardAcceptorIdentificationCode);
        }
    }
    
    /**
     * Sets (as xml) array of all "CardAcceptorIdentificationCode" element
     */
    public void xsetCardAcceptorIdentificationCodeArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type[]cardAcceptorIdentificationCodeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(cardAcceptorIdentificationCodeArray, CARDACCEPTORIDENTIFICATIONCODE$14);
        }
    }
    
    /**
     * Sets (as xml) ith "CardAcceptorIdentificationCode" element
     */
    public void xsetCardAcceptorIdentificationCodeArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type cardAcceptorIdentificationCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().find_element_user(CARDACCEPTORIDENTIFICATIONCODE$14, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(cardAcceptorIdentificationCode);
        }
    }
    
    /**
     * Inserts the value as the ith "CardAcceptorIdentificationCode" element
     */
    public void insertCardAcceptorIdentificationCode(int i, java.lang.String cardAcceptorIdentificationCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(CARDACCEPTORIDENTIFICATIONCODE$14, i);
            target.setStringValue(cardAcceptorIdentificationCode);
        }
    }
    
    /**
     * Appends the value as the last "CardAcceptorIdentificationCode" element
     */
    public void addCardAcceptorIdentificationCode(java.lang.String cardAcceptorIdentificationCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDACCEPTORIDENTIFICATIONCODE$14);
            target.setStringValue(cardAcceptorIdentificationCode);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CardAcceptorIdentificationCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type insertNewCardAcceptorIdentificationCode(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().insert_element_user(CARDACCEPTORIDENTIFICATIONCODE$14, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CardAcceptorIdentificationCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type addNewCardAcceptorIdentificationCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().add_element_user(CARDACCEPTORIDENTIFICATIONCODE$14);
            return target;
        }
    }
    
    /**
     * Removes the ith "CardAcceptorIdentificationCode" element
     */
    public void removeCardAcceptorIdentificationCode(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDACCEPTORIDENTIFICATIONCODE$14, i);
        }
    }
    
    /**
     * Gets array of all "PersonalIdentificationNumberData" elements
     */
    public java.lang.String[] getPersonalIdentificationNumberDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PERSONALIDENTIFICATIONNUMBERDATA$16, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "PersonalIdentificationNumberData" element
     */
    public java.lang.String getPersonalIdentificationNumberDataArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PERSONALIDENTIFICATIONNUMBERDATA$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "PersonalIdentificationNumberData" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type[] xgetPersonalIdentificationNumberDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PERSONALIDENTIFICATIONNUMBERDATA$16, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "PersonalIdentificationNumberData" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type xgetPersonalIdentificationNumberDataArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type)get_store().find_element_user(PERSONALIDENTIFICATIONNUMBERDATA$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PersonalIdentificationNumberData" element
     */
    public int sizeOfPersonalIdentificationNumberDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PERSONALIDENTIFICATIONNUMBERDATA$16);
        }
    }
    
    /**
     * Sets array of all "PersonalIdentificationNumberData" element
     */
    public void setPersonalIdentificationNumberDataArray(java.lang.String[] personalIdentificationNumberDataArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(personalIdentificationNumberDataArray, PERSONALIDENTIFICATIONNUMBERDATA$16);
        }
    }
    
    /**
     * Sets ith "PersonalIdentificationNumberData" element
     */
    public void setPersonalIdentificationNumberDataArray(int i, java.lang.String personalIdentificationNumberData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PERSONALIDENTIFICATIONNUMBERDATA$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(personalIdentificationNumberData);
        }
    }
    
    /**
     * Sets (as xml) array of all "PersonalIdentificationNumberData" element
     */
    public void xsetPersonalIdentificationNumberDataArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type[]personalIdentificationNumberDataArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(personalIdentificationNumberDataArray, PERSONALIDENTIFICATIONNUMBERDATA$16);
        }
    }
    
    /**
     * Sets (as xml) ith "PersonalIdentificationNumberData" element
     */
    public void xsetPersonalIdentificationNumberDataArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type personalIdentificationNumberData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type)get_store().find_element_user(PERSONALIDENTIFICATIONNUMBERDATA$16, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(personalIdentificationNumberData);
        }
    }
    
    /**
     * Inserts the value as the ith "PersonalIdentificationNumberData" element
     */
    public void insertPersonalIdentificationNumberData(int i, java.lang.String personalIdentificationNumberData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(PERSONALIDENTIFICATIONNUMBERDATA$16, i);
            target.setStringValue(personalIdentificationNumberData);
        }
    }
    
    /**
     * Appends the value as the last "PersonalIdentificationNumberData" element
     */
    public void addPersonalIdentificationNumberData(java.lang.String personalIdentificationNumberData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PERSONALIDENTIFICATIONNUMBERDATA$16);
            target.setStringValue(personalIdentificationNumberData);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PersonalIdentificationNumberData" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type insertNewPersonalIdentificationNumberData(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type)get_store().insert_element_user(PERSONALIDENTIFICATIONNUMBERDATA$16, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PersonalIdentificationNumberData" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type addNewPersonalIdentificationNumberData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type)get_store().add_element_user(PERSONALIDENTIFICATIONNUMBERDATA$16);
            return target;
        }
    }
    
    /**
     * Removes the ith "PersonalIdentificationNumberData" element
     */
    public void removePersonalIdentificationNumberData(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PERSONALIDENTIFICATIONNUMBERDATA$16, i);
        }
    }
    
    /**
     * Gets array of all "ParentFunctionId" elements
     */
    public java.lang.String[] getParentFunctionIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PARENTFUNCTIONID$18, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "ParentFunctionId" element
     */
    public java.lang.String getParentFunctionIdArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARENTFUNCTIONID$18, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "ParentFunctionId" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type[] xgetParentFunctionIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PARENTFUNCTIONID$18, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "ParentFunctionId" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type xgetParentFunctionIdArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().find_element_user(PARENTFUNCTIONID$18, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "ParentFunctionId" element
     */
    public int sizeOfParentFunctionIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARENTFUNCTIONID$18);
        }
    }
    
    /**
     * Sets array of all "ParentFunctionId" element
     */
    public void setParentFunctionIdArray(java.lang.String[] parentFunctionIdArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(parentFunctionIdArray, PARENTFUNCTIONID$18);
        }
    }
    
    /**
     * Sets ith "ParentFunctionId" element
     */
    public void setParentFunctionIdArray(int i, java.lang.String parentFunctionId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARENTFUNCTIONID$18, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(parentFunctionId);
        }
    }
    
    /**
     * Sets (as xml) array of all "ParentFunctionId" element
     */
    public void xsetParentFunctionIdArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type[]parentFunctionIdArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(parentFunctionIdArray, PARENTFUNCTIONID$18);
        }
    }
    
    /**
     * Sets (as xml) ith "ParentFunctionId" element
     */
    public void xsetParentFunctionIdArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type parentFunctionId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().find_element_user(PARENTFUNCTIONID$18, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(parentFunctionId);
        }
    }
    
    /**
     * Inserts the value as the ith "ParentFunctionId" element
     */
    public void insertParentFunctionId(int i, java.lang.String parentFunctionId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(PARENTFUNCTIONID$18, i);
            target.setStringValue(parentFunctionId);
        }
    }
    
    /**
     * Appends the value as the last "ParentFunctionId" element
     */
    public void addParentFunctionId(java.lang.String parentFunctionId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARENTFUNCTIONID$18);
            target.setStringValue(parentFunctionId);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ParentFunctionId" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type insertNewParentFunctionId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().insert_element_user(PARENTFUNCTIONID$18, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ParentFunctionId" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type addNewParentFunctionId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().add_element_user(PARENTFUNCTIONID$18);
            return target;
        }
    }
    
    /**
     * Removes the ith "ParentFunctionId" element
     */
    public void removeParentFunctionId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARENTFUNCTIONID$18, i);
        }
    }
    
    /**
     * Gets array of all "AuthenticationNumberList" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.AuthenticationNumberListType[] getAuthenticationNumberListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(AUTHENTICATIONNUMBERLIST$20, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.cards.AuthenticationNumberListType[] result = new com.cibeg.www.esb.financial.objects.v7_0.cards.AuthenticationNumberListType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "AuthenticationNumberList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.AuthenticationNumberListType getAuthenticationNumberListArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.AuthenticationNumberListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.AuthenticationNumberListType)get_store().find_element_user(AUTHENTICATIONNUMBERLIST$20, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "AuthenticationNumberList" element
     */
    public int sizeOfAuthenticationNumberListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AUTHENTICATIONNUMBERLIST$20);
        }
    }
    
    /**
     * Sets array of all "AuthenticationNumberList" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setAuthenticationNumberListArray(com.cibeg.www.esb.financial.objects.v7_0.cards.AuthenticationNumberListType[] authenticationNumberListArray)
    {
        check_orphaned();
        arraySetterHelper(authenticationNumberListArray, AUTHENTICATIONNUMBERLIST$20);
    }
    
    /**
     * Sets ith "AuthenticationNumberList" element
     */
    public void setAuthenticationNumberListArray(int i, com.cibeg.www.esb.financial.objects.v7_0.cards.AuthenticationNumberListType authenticationNumberList)
    {
        generatedSetterHelperImpl(authenticationNumberList, AUTHENTICATIONNUMBERLIST$20, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AuthenticationNumberList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.AuthenticationNumberListType insertNewAuthenticationNumberList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.AuthenticationNumberListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.AuthenticationNumberListType)get_store().insert_element_user(AUTHENTICATIONNUMBERLIST$20, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AuthenticationNumberList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.AuthenticationNumberListType addNewAuthenticationNumberList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.AuthenticationNumberListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.AuthenticationNumberListType)get_store().add_element_user(AUTHENTICATIONNUMBERLIST$20);
            return target;
        }
    }
    
    /**
     * Removes the ith "AuthenticationNumberList" element
     */
    public void removeAuthenticationNumberList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AUTHENTICATIONNUMBERLIST$20, i);
        }
    }
}
