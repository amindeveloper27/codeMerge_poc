/*
 * XML Type:  PartyPrefType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.PartyPrefType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party.impl;
/**
 * An XML PartyPrefType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public class PartyPrefTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.PartyPrefType
{
    private static final long serialVersionUID = 1L;
    
    public PartyPrefTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LANGUAGE$0 = 
        new javax.xml.namespace.QName("", "Language");
    private static final javax.xml.namespace.QName COMMUNICATIONMETHOD$2 = 
        new javax.xml.namespace.QName("", "CommunicationMethod");
    private static final javax.xml.namespace.QName SOLICITCOMMUNICATIONMETH$4 = 
        new javax.xml.namespace.QName("", "SolicitCommunicationMeth");
    private static final javax.xml.namespace.QName CURRCODE$6 = 
        new javax.xml.namespace.QName("", "CurrCode");
    private static final javax.xml.namespace.QName CONFIDENTIALIND$8 = 
        new javax.xml.namespace.QName("", "ConfidentialInd");
    private static final javax.xml.namespace.QName SMSALERT$10 = 
        new javax.xml.namespace.QName("", "SMSAlert");
    
    
    /**
     * Gets the "Language" element
     */
    public java.lang.String getLanguage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LANGUAGE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Language" element
     */
    public org.apache.xmlbeans.XmlString xgetLanguage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LANGUAGE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Language" element
     */
    public void setLanguage(java.lang.String language)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LANGUAGE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LANGUAGE$0);
            }
            target.setStringValue(language);
        }
    }
    
    /**
     * Sets (as xml) the "Language" element
     */
    public void xsetLanguage(org.apache.xmlbeans.XmlString language)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LANGUAGE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LANGUAGE$0);
            }
            target.set(language);
        }
    }
    
    /**
     * Gets array of all "CommunicationMethod" elements
     */
    public java.lang.String[] getCommunicationMethodArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(COMMUNICATIONMETHOD$2, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "CommunicationMethod" element
     */
    public java.lang.String getCommunicationMethodArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMUNICATIONMETHOD$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "CommunicationMethod" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] xgetCommunicationMethodArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(COMMUNICATIONMETHOD$2, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "CommunicationMethod" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetCommunicationMethodArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(COMMUNICATIONMETHOD$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CommunicationMethod" element
     */
    public int sizeOfCommunicationMethodArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMUNICATIONMETHOD$2);
        }
    }
    
    /**
     * Sets array of all "CommunicationMethod" element
     */
    public void setCommunicationMethodArray(java.lang.String[] communicationMethodArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(communicationMethodArray, COMMUNICATIONMETHOD$2);
        }
    }
    
    /**
     * Sets ith "CommunicationMethod" element
     */
    public void setCommunicationMethodArray(int i, java.lang.String communicationMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMUNICATIONMETHOD$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(communicationMethod);
        }
    }
    
    /**
     * Sets (as xml) array of all "CommunicationMethod" element
     */
    public void xsetCommunicationMethodArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[]communicationMethodArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(communicationMethodArray, COMMUNICATIONMETHOD$2);
        }
    }
    
    /**
     * Sets (as xml) ith "CommunicationMethod" element
     */
    public void xsetCommunicationMethodArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type communicationMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(COMMUNICATIONMETHOD$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(communicationMethod);
        }
    }
    
    /**
     * Inserts the value as the ith "CommunicationMethod" element
     */
    public void insertCommunicationMethod(int i, java.lang.String communicationMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(COMMUNICATIONMETHOD$2, i);
            target.setStringValue(communicationMethod);
        }
    }
    
    /**
     * Appends the value as the last "CommunicationMethod" element
     */
    public void addCommunicationMethod(java.lang.String communicationMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMUNICATIONMETHOD$2);
            target.setStringValue(communicationMethod);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CommunicationMethod" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type insertNewCommunicationMethod(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().insert_element_user(COMMUNICATIONMETHOD$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CommunicationMethod" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type addNewCommunicationMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(COMMUNICATIONMETHOD$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "CommunicationMethod" element
     */
    public void removeCommunicationMethod(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMUNICATIONMETHOD$2, i);
        }
    }
    
    /**
     * Gets array of all "SolicitCommunicationMeth" elements
     */
    public java.lang.String[] getSolicitCommunicationMethArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SOLICITCOMMUNICATIONMETH$4, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "SolicitCommunicationMeth" element
     */
    public java.lang.String getSolicitCommunicationMethArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SOLICITCOMMUNICATIONMETH$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "SolicitCommunicationMeth" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type[] xgetSolicitCommunicationMethArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SOLICITCOMMUNICATIONMETH$4, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "SolicitCommunicationMeth" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetSolicitCommunicationMethArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(SOLICITCOMMUNICATIONMETH$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "SolicitCommunicationMeth" element
     */
    public int sizeOfSolicitCommunicationMethArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SOLICITCOMMUNICATIONMETH$4);
        }
    }
    
    /**
     * Sets array of all "SolicitCommunicationMeth" element
     */
    public void setSolicitCommunicationMethArray(java.lang.String[] solicitCommunicationMethArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(solicitCommunicationMethArray, SOLICITCOMMUNICATIONMETH$4);
        }
    }
    
    /**
     * Sets ith "SolicitCommunicationMeth" element
     */
    public void setSolicitCommunicationMethArray(int i, java.lang.String solicitCommunicationMeth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SOLICITCOMMUNICATIONMETH$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(solicitCommunicationMeth);
        }
    }
    
    /**
     * Sets (as xml) array of all "SolicitCommunicationMeth" element
     */
    public void xsetSolicitCommunicationMethArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type[]solicitCommunicationMethArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(solicitCommunicationMethArray, SOLICITCOMMUNICATIONMETH$4);
        }
    }
    
    /**
     * Sets (as xml) ith "SolicitCommunicationMeth" element
     */
    public void xsetSolicitCommunicationMethArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type solicitCommunicationMeth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(SOLICITCOMMUNICATIONMETH$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(solicitCommunicationMeth);
        }
    }
    
    /**
     * Inserts the value as the ith "SolicitCommunicationMeth" element
     */
    public void insertSolicitCommunicationMeth(int i, java.lang.String solicitCommunicationMeth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(SOLICITCOMMUNICATIONMETH$4, i);
            target.setStringValue(solicitCommunicationMeth);
        }
    }
    
    /**
     * Appends the value as the last "SolicitCommunicationMeth" element
     */
    public void addSolicitCommunicationMeth(java.lang.String solicitCommunicationMeth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SOLICITCOMMUNICATIONMETH$4);
            target.setStringValue(solicitCommunicationMeth);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SolicitCommunicationMeth" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type insertNewSolicitCommunicationMeth(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().insert_element_user(SOLICITCOMMUNICATIONMETH$4, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SolicitCommunicationMeth" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type addNewSolicitCommunicationMeth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().add_element_user(SOLICITCOMMUNICATIONMETH$4);
            return target;
        }
    }
    
    /**
     * Removes the ith "SolicitCommunicationMeth" element
     */
    public void removeSolicitCommunicationMeth(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SOLICITCOMMUNICATIONMETH$4, i);
        }
    }
    
    /**
     * Gets the "CurrCode" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType getCurrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType)get_store().find_element_user(CURRCODE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CurrCode" element
     */
    public boolean isSetCurrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURRCODE$6) != 0;
        }
    }
    
    /**
     * Sets the "CurrCode" element
     */
    public void setCurrCode(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType currCode)
    {
        generatedSetterHelperImpl(currCode, CURRCODE$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurrCode" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType addNewCurrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType)get_store().add_element_user(CURRCODE$6);
            return target;
        }
    }
    
    /**
     * Unsets the "CurrCode" element
     */
    public void unsetCurrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURRCODE$6, 0);
        }
    }
    
    /**
     * Gets the "ConfidentialInd" element
     */
    public boolean getConfidentialInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONFIDENTIALIND$8, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "ConfidentialInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetConfidentialInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CONFIDENTIALIND$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "ConfidentialInd" element
     */
    public boolean isSetConfidentialInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONFIDENTIALIND$8) != 0;
        }
    }
    
    /**
     * Sets the "ConfidentialInd" element
     */
    public void setConfidentialInd(boolean confidentialInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONFIDENTIALIND$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONFIDENTIALIND$8);
            }
            target.setBooleanValue(confidentialInd);
        }
    }
    
    /**
     * Sets (as xml) the "ConfidentialInd" element
     */
    public void xsetConfidentialInd(org.apache.xmlbeans.XmlBoolean confidentialInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CONFIDENTIALIND$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(CONFIDENTIALIND$8);
            }
            target.set(confidentialInd);
        }
    }
    
    /**
     * Unsets the "ConfidentialInd" element
     */
    public void unsetConfidentialInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONFIDENTIALIND$8, 0);
        }
    }
    
    /**
     * Gets array of all "SMSAlert" elements
     */
    public java.lang.String[] getSMSAlertArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SMSALERT$10, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "SMSAlert" element
     */
    public java.lang.String getSMSAlertArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SMSALERT$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "SMSAlert" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] xgetSMSAlertArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SMSALERT$10, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "SMSAlert" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetSMSAlertArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(SMSALERT$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "SMSAlert" element
     */
    public int sizeOfSMSAlertArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SMSALERT$10);
        }
    }
    
    /**
     * Sets array of all "SMSAlert" element
     */
    public void setSMSAlertArray(java.lang.String[] smsAlertArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(smsAlertArray, SMSALERT$10);
        }
    }
    
    /**
     * Sets ith "SMSAlert" element
     */
    public void setSMSAlertArray(int i, java.lang.String smsAlert)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SMSALERT$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(smsAlert);
        }
    }
    
    /**
     * Sets (as xml) array of all "SMSAlert" element
     */
    public void xsetSMSAlertArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[]smsAlertArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(smsAlertArray, SMSALERT$10);
        }
    }
    
    /**
     * Sets (as xml) ith "SMSAlert" element
     */
    public void xsetSMSAlertArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type smsAlert)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(SMSALERT$10, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(smsAlert);
        }
    }
    
    /**
     * Inserts the value as the ith "SMSAlert" element
     */
    public void insertSMSAlert(int i, java.lang.String smsAlert)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(SMSALERT$10, i);
            target.setStringValue(smsAlert);
        }
    }
    
    /**
     * Appends the value as the last "SMSAlert" element
     */
    public void addSMSAlert(java.lang.String smsAlert)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SMSALERT$10);
            target.setStringValue(smsAlert);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SMSAlert" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type insertNewSMSAlert(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().insert_element_user(SMSALERT$10, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SMSAlert" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type addNewSMSAlert()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(SMSALERT$10);
            return target;
        }
    }
    
    /**
     * Removes the ith "SMSAlert" element
     */
    public void removeSMSAlert(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SMSALERT$10, i);
        }
    }
}
