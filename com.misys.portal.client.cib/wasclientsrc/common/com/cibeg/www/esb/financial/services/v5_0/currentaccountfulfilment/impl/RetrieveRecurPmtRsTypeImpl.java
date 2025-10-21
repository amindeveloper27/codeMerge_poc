/*
 * XML Type:  RetrieveRecurPmtRsType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveRecurPmtRsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * An XML RetrieveRecurPmtRsType(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment).
 *
 * This is a complex type.
 */
public class RetrieveRecurPmtRsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveRecurPmtRsType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveRecurPmtRsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RECURPMTLIST$0 = 
        new javax.xml.namespace.QName("", "RecurPmtList");
    
    
    /**
     * Gets array of all "RecurPmtList" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtListType[] getRecurPmtListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(RECURPMTLIST$0, targetList);
            com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtListType[] result = new com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtListType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "RecurPmtList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtListType getRecurPmtListArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtListType)get_store().find_element_user(RECURPMTLIST$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "RecurPmtList" element
     */
    public int sizeOfRecurPmtListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RECURPMTLIST$0);
        }
    }
    
    /**
     * Sets array of all "RecurPmtList" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setRecurPmtListArray(com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtListType[] recurPmtListArray)
    {
        check_orphaned();
        arraySetterHelper(recurPmtListArray, RECURPMTLIST$0);
    }
    
    /**
     * Sets ith "RecurPmtList" element
     */
    public void setRecurPmtListArray(int i, com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtListType recurPmtList)
    {
        generatedSetterHelperImpl(recurPmtList, RECURPMTLIST$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "RecurPmtList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtListType insertNewRecurPmtList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtListType)get_store().insert_element_user(RECURPMTLIST$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "RecurPmtList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtListType addNewRecurPmtList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtListType)get_store().add_element_user(RECURPMTLIST$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "RecurPmtList" element
     */
    public void removeRecurPmtList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RECURPMTLIST$0, i);
        }
    }
}
