/*
 * XML Type:  CrossRefListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/corprateloans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CrossRefListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.corprateloans.impl;
/**
 * An XML CrossRefListType(@http://www.cibeg.com/esb/financial/objects/v5.5/corprateloans).
 *
 * This is a complex type.
 */
public class CrossRefListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CrossRefListType
{
    private static final long serialVersionUID = 1L;
    
    public CrossRefListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CROSSREFNUM$0 = 
        new javax.xml.namespace.QName("", "CrossRefNum");
    
    
    /**
     * Gets array of all "CrossRefNum" elements
     */
    public java.lang.String[] getCrossRefNumArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CROSSREFNUM$0, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "CrossRefNum" element
     */
    public java.lang.String getCrossRefNumArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CROSSREFNUM$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "CrossRefNum" elements
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type[] xgetCrossRefNumArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CROSSREFNUM$0, targetList);
            com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type[] result = new com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "CrossRefNum" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type xgetCrossRefNumArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type)get_store().find_element_user(CROSSREFNUM$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CrossRefNum" element
     */
    public int sizeOfCrossRefNumArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CROSSREFNUM$0);
        }
    }
    
    /**
     * Sets array of all "CrossRefNum" element
     */
    public void setCrossRefNumArray(java.lang.String[] crossRefNumArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(crossRefNumArray, CROSSREFNUM$0);
        }
    }
    
    /**
     * Sets ith "CrossRefNum" element
     */
    public void setCrossRefNumArray(int i, java.lang.String crossRefNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CROSSREFNUM$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(crossRefNum);
        }
    }
    
    /**
     * Sets (as xml) array of all "CrossRefNum" element
     */
    public void xsetCrossRefNumArray(com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type[]crossRefNumArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(crossRefNumArray, CROSSREFNUM$0);
        }
    }
    
    /**
     * Sets (as xml) ith "CrossRefNum" element
     */
    public void xsetCrossRefNumArray(int i, com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type crossRefNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type)get_store().find_element_user(CROSSREFNUM$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(crossRefNum);
        }
    }
    
    /**
     * Inserts the value as the ith "CrossRefNum" element
     */
    public void insertCrossRefNum(int i, java.lang.String crossRefNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(CROSSREFNUM$0, i);
            target.setStringValue(crossRefNum);
        }
    }
    
    /**
     * Appends the value as the last "CrossRefNum" element
     */
    public void addCrossRefNum(java.lang.String crossRefNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CROSSREFNUM$0);
            target.setStringValue(crossRefNum);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CrossRefNum" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type insertNewCrossRefNum(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type)get_store().insert_element_user(CROSSREFNUM$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CrossRefNum" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type addNewCrossRefNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC12Type)get_store().add_element_user(CROSSREFNUM$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "CrossRefNum" element
     */
    public void removeCrossRefNum(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CROSSREFNUM$0, i);
        }
    }
}
