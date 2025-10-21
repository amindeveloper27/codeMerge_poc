/*
 * XML Type:  JointHolderType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/Account
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.account.JointHolderType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.account.impl;
/**
 * An XML JointHolderType(@http://www.cibeg.com/esb/financial/objects/v5.5/Account).
 *
 * This is a complex type.
 */
public class JointHolderTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.account.JointHolderType
{
    private static final long serialVersionUID = 1L;
    
    public JointHolderTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName JOINTHOLDERIDENT$0 = 
        new javax.xml.namespace.QName("", "JointHolderIdent");
    private static final javax.xml.namespace.QName RELCODE$2 = 
        new javax.xml.namespace.QName("", "RelCode");
    private static final javax.xml.namespace.QName JOINTNOTES$4 = 
        new javax.xml.namespace.QName("", "JointNotes");
    
    
    /**
     * Gets the "JointHolderIdent" element
     */
    public java.lang.String getJointHolderIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(JOINTHOLDERIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "JointHolderIdent" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetJointHolderIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(JOINTHOLDERIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "JointHolderIdent" element
     */
    public boolean isSetJointHolderIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(JOINTHOLDERIDENT$0) != 0;
        }
    }
    
    /**
     * Sets the "JointHolderIdent" element
     */
    public void setJointHolderIdent(java.lang.String jointHolderIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(JOINTHOLDERIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(JOINTHOLDERIDENT$0);
            }
            target.setStringValue(jointHolderIdent);
        }
    }
    
    /**
     * Sets (as xml) the "JointHolderIdent" element
     */
    public void xsetJointHolderIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type jointHolderIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(JOINTHOLDERIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(JOINTHOLDERIDENT$0);
            }
            target.set(jointHolderIdent);
        }
    }
    
    /**
     * Unsets the "JointHolderIdent" element
     */
    public void unsetJointHolderIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(JOINTHOLDERIDENT$0, 0);
        }
    }
    
    /**
     * Gets the "RelCode" element
     */
    public java.lang.String getRelCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELCODE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RelCode" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type xgetRelCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type)get_store().find_element_user(RELCODE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "RelCode" element
     */
    public boolean isSetRelCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RELCODE$2) != 0;
        }
    }
    
    /**
     * Sets the "RelCode" element
     */
    public void setRelCode(java.lang.String relCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELCODE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELCODE$2);
            }
            target.setStringValue(relCode);
        }
    }
    
    /**
     * Sets (as xml) the "RelCode" element
     */
    public void xsetRelCode(com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type relCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type)get_store().find_element_user(RELCODE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type)get_store().add_element_user(RELCODE$2);
            }
            target.set(relCode);
        }
    }
    
    /**
     * Unsets the "RelCode" element
     */
    public void unsetRelCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RELCODE$2, 0);
        }
    }
    
    /**
     * Gets array of all "JointNotes" elements
     */
    public java.lang.String[] getJointNotesArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(JOINTNOTES$4, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "JointNotes" element
     */
    public java.lang.String getJointNotesArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(JOINTNOTES$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "JointNotes" elements
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type[] xgetJointNotesArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(JOINTNOTES$4, targetList);
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type[] result = new com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "JointNotes" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetJointNotesArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(JOINTNOTES$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "JointNotes" element
     */
    public int sizeOfJointNotesArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(JOINTNOTES$4);
        }
    }
    
    /**
     * Sets array of all "JointNotes" element
     */
    public void setJointNotesArray(java.lang.String[] jointNotesArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(jointNotesArray, JOINTNOTES$4);
        }
    }
    
    /**
     * Sets ith "JointNotes" element
     */
    public void setJointNotesArray(int i, java.lang.String jointNotes)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(JOINTNOTES$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(jointNotes);
        }
    }
    
    /**
     * Sets (as xml) array of all "JointNotes" element
     */
    public void xsetJointNotesArray(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type[]jointNotesArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(jointNotesArray, JOINTNOTES$4);
        }
    }
    
    /**
     * Sets (as xml) ith "JointNotes" element
     */
    public void xsetJointNotesArray(int i, com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type jointNotes)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(JOINTNOTES$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(jointNotes);
        }
    }
    
    /**
     * Inserts the value as the ith "JointNotes" element
     */
    public void insertJointNotes(int i, java.lang.String jointNotes)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(JOINTNOTES$4, i);
            target.setStringValue(jointNotes);
        }
    }
    
    /**
     * Appends the value as the last "JointNotes" element
     */
    public void addJointNotes(java.lang.String jointNotes)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(JOINTNOTES$4);
            target.setStringValue(jointNotes);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "JointNotes" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type insertNewJointNotes(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().insert_element_user(JOINTNOTES$4, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "JointNotes" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type addNewJointNotes()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(JOINTNOTES$4);
            return target;
        }
    }
    
    /**
     * Removes the ith "JointNotes" element
     */
    public void removeJointNotes(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(JOINTNOTES$4, i);
        }
    }
}
