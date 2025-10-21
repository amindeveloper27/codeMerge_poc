/*
 * XML Type:  AnswersType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cheque
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cheque.AnswersType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cheque.impl;
/**
 * An XML AnswersType(@http://www.cibeg.com/esb/financial/objects/v6.0/cheque).
 *
 * This is a complex type.
 */
public class AnswersTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cheque.AnswersType
{
    private static final long serialVersionUID = 1L;
    
    public AnswersTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INSTRUCTION$0 = 
        new javax.xml.namespace.QName("", "Instruction");
    
    
    /**
     * Gets array of all "Instruction" elements
     */
    public java.lang.String[] getInstructionArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INSTRUCTION$0, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "Instruction" element
     */
    public java.lang.String getInstructionArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTRUCTION$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "Instruction" elements
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type[] xgetInstructionArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INSTRUCTION$0, targetList);
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type[] result = new com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "Instruction" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetInstructionArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(INSTRUCTION$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Instruction" element
     */
    public int sizeOfInstructionArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSTRUCTION$0);
        }
    }
    
    /**
     * Sets array of all "Instruction" element
     */
    public void setInstructionArray(java.lang.String[] instructionArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(instructionArray, INSTRUCTION$0);
        }
    }
    
    /**
     * Sets ith "Instruction" element
     */
    public void setInstructionArray(int i, java.lang.String instruction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTRUCTION$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(instruction);
        }
    }
    
    /**
     * Sets (as xml) array of all "Instruction" element
     */
    public void xsetInstructionArray(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type[]instructionArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(instructionArray, INSTRUCTION$0);
        }
    }
    
    /**
     * Sets (as xml) ith "Instruction" element
     */
    public void xsetInstructionArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type instruction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().find_element_user(INSTRUCTION$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(instruction);
        }
    }
    
    /**
     * Inserts the value as the ith "Instruction" element
     */
    public void insertInstruction(int i, java.lang.String instruction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(INSTRUCTION$0, i);
            target.setStringValue(instruction);
        }
    }
    
    /**
     * Appends the value as the last "Instruction" element
     */
    public void addInstruction(java.lang.String instruction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTRUCTION$0);
            target.setStringValue(instruction);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Instruction" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type insertNewInstruction(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().insert_element_user(INSTRUCTION$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Instruction" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type addNewInstruction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type)get_store().add_element_user(INSTRUCTION$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "Instruction" element
     */
    public void removeInstruction(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSTRUCTION$0, i);
        }
    }
}
