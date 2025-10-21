/*
 * XML Type:  RetrieveHeldAmountTrackingResponseType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * An XML RetrieveHeldAmountTrackingResponseType(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping).
 *
 * This is a complex type.
 */
public class RetrieveHeldAmountTrackingResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingResponseType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveHeldAmountTrackingResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName HELDAMTREC$0 = 
        new javax.xml.namespace.QName("", "HeldAmtRec");
    private static final javax.xml.namespace.QName HELDAMTLIST$2 = 
        new javax.xml.namespace.QName("", "HeldAmtList");
    
    
    /**
     * Gets the "HeldAmtRec" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType getHeldAmtRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType)get_store().find_element_user(HELDAMTREC$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "HeldAmtRec" element
     */
    public boolean isSetHeldAmtRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HELDAMTREC$0) != 0;
        }
    }
    
    /**
     * Sets the "HeldAmtRec" element
     */
    public void setHeldAmtRec(com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType heldAmtRec)
    {
        generatedSetterHelperImpl(heldAmtRec, HELDAMTREC$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "HeldAmtRec" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType addNewHeldAmtRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtRecType)get_store().add_element_user(HELDAMTREC$0);
            return target;
        }
    }
    
    /**
     * Unsets the "HeldAmtRec" element
     */
    public void unsetHeldAmtRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HELDAMTREC$0, 0);
        }
    }
    
    /**
     * Gets array of all "HeldAmtList" elements
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtListType[] getHeldAmtListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(HELDAMTLIST$2, targetList);
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtListType[] result = new com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtListType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "HeldAmtList" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtListType getHeldAmtListArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtListType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtListType)get_store().find_element_user(HELDAMTLIST$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "HeldAmtList" element
     */
    public int sizeOfHeldAmtListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HELDAMTLIST$2);
        }
    }
    
    /**
     * Sets array of all "HeldAmtList" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setHeldAmtListArray(com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtListType[] heldAmtListArray)
    {
        check_orphaned();
        arraySetterHelper(heldAmtListArray, HELDAMTLIST$2);
    }
    
    /**
     * Sets ith "HeldAmtList" element
     */
    public void setHeldAmtListArray(int i, com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtListType heldAmtList)
    {
        generatedSetterHelperImpl(heldAmtList, HELDAMTLIST$2, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "HeldAmtList" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtListType insertNewHeldAmtList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtListType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtListType)get_store().insert_element_user(HELDAMTLIST$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "HeldAmtList" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtListType addNewHeldAmtList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtListType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.HeldAmtListType)get_store().add_element_user(HELDAMTLIST$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "HeldAmtList" element
     */
    public void removeHeldAmtList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HELDAMTLIST$2, i);
        }
    }
}
