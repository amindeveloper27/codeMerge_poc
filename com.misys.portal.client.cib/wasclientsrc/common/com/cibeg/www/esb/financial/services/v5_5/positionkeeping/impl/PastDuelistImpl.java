/*
 * XML Type:  PastDuelist
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDuelist
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * An XML PastDuelist(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping).
 *
 * This is a complex type.
 */
public class PastDuelistImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDuelist
{
    private static final long serialVersionUID = 1L;
    
    public PastDuelistImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PASTDUEINFO$0 = 
        new javax.xml.namespace.QName("", "PastDueInfo");
    
    
    /**
     * Gets array of all "PastDueInfo" elements
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType[] getPastDueInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PASTDUEINFO$0, targetList);
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType[] result = new com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "PastDueInfo" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType getPastDueInfoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType)get_store().find_element_user(PASTDUEINFO$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PastDueInfo" element
     */
    public int sizeOfPastDueInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PASTDUEINFO$0);
        }
    }
    
    /**
     * Sets array of all "PastDueInfo" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setPastDueInfoArray(com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType[] pastDueInfoArray)
    {
        check_orphaned();
        arraySetterHelper(pastDueInfoArray, PASTDUEINFO$0);
    }
    
    /**
     * Sets ith "PastDueInfo" element
     */
    public void setPastDueInfoArray(int i, com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType pastDueInfo)
    {
        generatedSetterHelperImpl(pastDueInfo, PASTDUEINFO$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PastDueInfo" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType insertNewPastDueInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType)get_store().insert_element_user(PASTDUEINFO$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PastDueInfo" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType addNewPastDueInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType)get_store().add_element_user(PASTDUEINFO$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "PastDueInfo" element
     */
    public void removePastDueInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PASTDUEINFO$0, i);
        }
    }
}
