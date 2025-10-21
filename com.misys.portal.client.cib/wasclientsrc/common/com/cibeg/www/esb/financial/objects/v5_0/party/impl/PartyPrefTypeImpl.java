/*
 * XML Type:  PartyPrefType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.party.impl;
/**
 * An XML PartyPrefType(@http://www.cibeg.com/esb/financial/objects/v5.0/party).
 *
 * This is a complex type.
 */
public class PartyPrefTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType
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
     * True if has "Language" element
     */
    public boolean isSetLanguage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LANGUAGE$0) != 0;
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
     * Unsets the "Language" element
     */
    public void unsetLanguage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LANGUAGE$0, 0);
        }
    }
    
    /**
     * Gets the "CommunicationMethod" element
     */
    public java.lang.String getCommunicationMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMUNICATIONMETHOD$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CommunicationMethod" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type xgetCommunicationMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type)get_store().find_element_user(COMMUNICATIONMETHOD$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "CommunicationMethod" element
     */
    public boolean isSetCommunicationMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMUNICATIONMETHOD$2) != 0;
        }
    }
    
    /**
     * Sets the "CommunicationMethod" element
     */
    public void setCommunicationMethod(java.lang.String communicationMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMUNICATIONMETHOD$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMUNICATIONMETHOD$2);
            }
            target.setStringValue(communicationMethod);
        }
    }
    
    /**
     * Sets (as xml) the "CommunicationMethod" element
     */
    public void xsetCommunicationMethod(com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type communicationMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type)get_store().find_element_user(COMMUNICATIONMETHOD$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type)get_store().add_element_user(COMMUNICATIONMETHOD$2);
            }
            target.set(communicationMethod);
        }
    }
    
    /**
     * Unsets the "CommunicationMethod" element
     */
    public void unsetCommunicationMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMUNICATIONMETHOD$2, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.C20Type[] xgetSolicitCommunicationMethArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SOLICITCOMMUNICATIONMETH$4, targetList);
            com.cibeg.www.esb.common.v5_0.simpletypes.C20Type[] result = new com.cibeg.www.esb.common.v5_0.simpletypes.C20Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "SolicitCommunicationMeth" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C20Type xgetSolicitCommunicationMethArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C20Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C20Type)get_store().find_element_user(SOLICITCOMMUNICATIONMETH$4, i);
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
    public void xsetSolicitCommunicationMethArray(com.cibeg.www.esb.common.v5_0.simpletypes.C20Type[]solicitCommunicationMethArray)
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
    public void xsetSolicitCommunicationMethArray(int i, com.cibeg.www.esb.common.v5_0.simpletypes.C20Type solicitCommunicationMeth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C20Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C20Type)get_store().find_element_user(SOLICITCOMMUNICATIONMETH$4, i);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.C20Type insertNewSolicitCommunicationMeth(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C20Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C20Type)get_store().insert_element_user(SOLICITCOMMUNICATIONMETH$4, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SolicitCommunicationMeth" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C20Type addNewSolicitCommunicationMeth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C20Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C20Type)get_store().add_element_user(SOLICITCOMMUNICATIONMETH$4);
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
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType getCurrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType)get_store().find_element_user(CURRCODE$6, 0);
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
    public void setCurrCode(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType currCode)
    {
        generatedSetterHelperImpl(currCode, CURRCODE$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurrCode" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType addNewCurrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType)get_store().add_element_user(CURRCODE$6);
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
}
