/*
 * XML Type:  ArrayOfHoldRefObj
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.ArrayOfHoldRefObj
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * An XML ArrayOfHoldRefObj(@http://tempuri.org/).
 *
 * This is a complex type.
 */
public class ArrayOfHoldRefObjImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.ArrayOfHoldRefObj
{
    private static final long serialVersionUID = 1L;
    
    public ArrayOfHoldRefObjImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName HOLDREFOBJ$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "holdRefObj");
    
    
    /**
     * Gets array of all "holdRefObj" elements
     */
    public org.tempuri.HoldRefObj[] getHoldRefObjArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(HOLDREFOBJ$0, targetList);
            org.tempuri.HoldRefObj[] result = new org.tempuri.HoldRefObj[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "holdRefObj" element
     */
    public org.tempuri.HoldRefObj getHoldRefObjArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldRefObj target = null;
            target = (org.tempuri.HoldRefObj)get_store().find_element_user(HOLDREFOBJ$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Tests for nil ith "holdRefObj" element
     */
    public boolean isNilHoldRefObjArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldRefObj target = null;
            target = (org.tempuri.HoldRefObj)get_store().find_element_user(HOLDREFOBJ$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.isNil();
        }
    }
    
    /**
     * Returns number of "holdRefObj" element
     */
    public int sizeOfHoldRefObjArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HOLDREFOBJ$0);
        }
    }
    
    /**
     * Sets array of all "holdRefObj" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setHoldRefObjArray(org.tempuri.HoldRefObj[] holdRefObjArray)
    {
        check_orphaned();
        arraySetterHelper(holdRefObjArray, HOLDREFOBJ$0);
    }
    
    /**
     * Sets ith "holdRefObj" element
     */
    public void setHoldRefObjArray(int i, org.tempuri.HoldRefObj holdRefObj)
    {
        generatedSetterHelperImpl(holdRefObj, HOLDREFOBJ$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Nils the ith "holdRefObj" element
     */
    public void setNilHoldRefObjArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldRefObj target = null;
            target = (org.tempuri.HoldRefObj)get_store().find_element_user(HOLDREFOBJ$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setNil();
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "holdRefObj" element
     */
    public org.tempuri.HoldRefObj insertNewHoldRefObj(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldRefObj target = null;
            target = (org.tempuri.HoldRefObj)get_store().insert_element_user(HOLDREFOBJ$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "holdRefObj" element
     */
    public org.tempuri.HoldRefObj addNewHoldRefObj()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldRefObj target = null;
            target = (org.tempuri.HoldRefObj)get_store().add_element_user(HOLDREFOBJ$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "holdRefObj" element
     */
    public void removeHoldRefObj(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HOLDREFOBJ$0, i);
        }
    }
}
