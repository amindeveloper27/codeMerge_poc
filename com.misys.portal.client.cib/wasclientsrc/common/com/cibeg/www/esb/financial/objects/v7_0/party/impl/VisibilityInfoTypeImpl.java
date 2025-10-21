/*
 * XML Type:  VisibilityInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.VisibilityInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party.impl;
/**
 * An XML VisibilityInfoType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public class VisibilityInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.VisibilityInfoType
{
    private static final long serialVersionUID = 1L;
    
    public VisibilityInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TYPE$0 = 
        new javax.xml.namespace.QName("", "Type");
    private static final javax.xml.namespace.QName REMARKS$2 = 
        new javax.xml.namespace.QName("", "Remarks");
    private static final javax.xml.namespace.QName INERNALREVIEW$4 = 
        new javax.xml.namespace.QName("", "InernalReview");
    
    
    /**
     * Gets the "Type" element
     */
    public java.lang.String getType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Type" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type xgetType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().find_element_user(TYPE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Type" element
     */
    public boolean isSetType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TYPE$0) != 0;
        }
    }
    
    /**
     * Sets the "Type" element
     */
    public void setType(java.lang.String type)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TYPE$0);
            }
            target.setStringValue(type);
        }
    }
    
    /**
     * Sets (as xml) the "Type" element
     */
    public void xsetType(com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type type)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().find_element_user(TYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().add_element_user(TYPE$0);
            }
            target.set(type);
        }
    }
    
    /**
     * Unsets the "Type" element
     */
    public void unsetType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TYPE$0, 0);
        }
    }
    
    /**
     * Gets array of all "Remarks" elements
     */
    public java.lang.String[] getRemarksArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(REMARKS$2, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "Remarks" element
     */
    public java.lang.String getRemarksArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REMARKS$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "Remarks" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] xgetRemarksArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(REMARKS$2, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "Remarks" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetRemarksArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(REMARKS$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Remarks" element
     */
    public int sizeOfRemarksArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REMARKS$2);
        }
    }
    
    /**
     * Sets array of all "Remarks" element
     */
    public void setRemarksArray(java.lang.String[] remarksArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(remarksArray, REMARKS$2);
        }
    }
    
    /**
     * Sets ith "Remarks" element
     */
    public void setRemarksArray(int i, java.lang.String remarks)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REMARKS$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(remarks);
        }
    }
    
    /**
     * Sets (as xml) array of all "Remarks" element
     */
    public void xsetRemarksArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[]remarksArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(remarksArray, REMARKS$2);
        }
    }
    
    /**
     * Sets (as xml) ith "Remarks" element
     */
    public void xsetRemarksArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type remarks)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(REMARKS$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(remarks);
        }
    }
    
    /**
     * Inserts the value as the ith "Remarks" element
     */
    public void insertRemarks(int i, java.lang.String remarks)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(REMARKS$2, i);
            target.setStringValue(remarks);
        }
    }
    
    /**
     * Appends the value as the last "Remarks" element
     */
    public void addRemarks(java.lang.String remarks)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REMARKS$2);
            target.setStringValue(remarks);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Remarks" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type insertNewRemarks(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().insert_element_user(REMARKS$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Remarks" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type addNewRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(REMARKS$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "Remarks" element
     */
    public void removeRemarks(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REMARKS$2, i);
        }
    }
    
    /**
     * Gets the "InernalReview" element
     */
    public java.lang.String getInernalReview()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INERNALREVIEW$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InernalReview" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetInernalReview()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(INERNALREVIEW$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "InernalReview" element
     */
    public boolean isSetInernalReview()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INERNALREVIEW$4) != 0;
        }
    }
    
    /**
     * Sets the "InernalReview" element
     */
    public void setInernalReview(java.lang.String inernalReview)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INERNALREVIEW$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INERNALREVIEW$4);
            }
            target.setStringValue(inernalReview);
        }
    }
    
    /**
     * Sets (as xml) the "InernalReview" element
     */
    public void xsetInernalReview(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type inernalReview)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(INERNALREVIEW$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(INERNALREVIEW$4);
            }
            target.set(inernalReview);
        }
    }
    
    /**
     * Unsets the "InernalReview" element
     */
    public void unsetInernalReview()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INERNALREVIEW$4, 0);
        }
    }
}
