/*
 * XML Type:  OldLoanRefListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/corprateloans
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.corprateloans.OldLoanRefListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.corprateloans.impl;
/**
 * An XML OldLoanRefListType(@http://www.cibeg.com/esb/financial/objects/v7.0/corprateloans).
 *
 * This is a complex type.
 */
public class OldLoanRefListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.corprateloans.OldLoanRefListType
{
    private static final long serialVersionUID = 1L;
    
    public OldLoanRefListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName OLDLOANREF$0 = 
        new javax.xml.namespace.QName("", "OldLoanRef");
    
    
    /**
     * Gets array of all "OldLoanRef" elements
     */
    public java.lang.String[] getOldLoanRefArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(OLDLOANREF$0, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "OldLoanRef" element
     */
    public java.lang.String getOldLoanRefArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OLDLOANREF$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "OldLoanRef" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type[] xgetOldLoanRefArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(OLDLOANREF$0, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "OldLoanRef" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetOldLoanRefArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(OLDLOANREF$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "OldLoanRef" element
     */
    public int sizeOfOldLoanRefArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OLDLOANREF$0);
        }
    }
    
    /**
     * Sets array of all "OldLoanRef" element
     */
    public void setOldLoanRefArray(java.lang.String[] oldLoanRefArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(oldLoanRefArray, OLDLOANREF$0);
        }
    }
    
    /**
     * Sets ith "OldLoanRef" element
     */
    public void setOldLoanRefArray(int i, java.lang.String oldLoanRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OLDLOANREF$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(oldLoanRef);
        }
    }
    
    /**
     * Sets (as xml) array of all "OldLoanRef" element
     */
    public void xsetOldLoanRefArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type[]oldLoanRefArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(oldLoanRefArray, OLDLOANREF$0);
        }
    }
    
    /**
     * Sets (as xml) ith "OldLoanRef" element
     */
    public void xsetOldLoanRefArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type oldLoanRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(OLDLOANREF$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(oldLoanRef);
        }
    }
    
    /**
     * Inserts the value as the ith "OldLoanRef" element
     */
    public void insertOldLoanRef(int i, java.lang.String oldLoanRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(OLDLOANREF$0, i);
            target.setStringValue(oldLoanRef);
        }
    }
    
    /**
     * Appends the value as the last "OldLoanRef" element
     */
    public void addOldLoanRef(java.lang.String oldLoanRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OLDLOANREF$0);
            target.setStringValue(oldLoanRef);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "OldLoanRef" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type insertNewOldLoanRef(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().insert_element_user(OLDLOANREF$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "OldLoanRef" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type addNewOldLoanRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(OLDLOANREF$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "OldLoanRef" element
     */
    public void removeOldLoanRef(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OLDLOANREF$0, i);
        }
    }
}
