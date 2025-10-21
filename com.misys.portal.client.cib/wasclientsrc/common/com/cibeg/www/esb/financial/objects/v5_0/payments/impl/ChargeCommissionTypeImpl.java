/*
 * XML Type:  ChargeCommissionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.payments.impl;
/**
 * An XML ChargeCommissionType(@http://www.cibeg.com/esb/financial/objects/v5.0/payments).
 *
 * This is a complex type.
 */
public class ChargeCommissionTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeCommissionType
{
    private static final long serialVersionUID = 1L;
    
    public ChargeCommissionTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName COMMISSIONCODE$0 = 
        new javax.xml.namespace.QName("", "CommissionCode");
    private static final javax.xml.namespace.QName COMMISSIONTYPE$2 = 
        new javax.xml.namespace.QName("", "CommissionType");
    private static final javax.xml.namespace.QName COMMISSIONAMT$4 = 
        new javax.xml.namespace.QName("", "CommissionAmt");
    private static final javax.xml.namespace.QName COMMISSIONFOR$6 = 
        new javax.xml.namespace.QName("", "CommissionFor");
    
    
    /**
     * Gets the "CommissionCode" element
     */
    public java.lang.String getCommissionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONCODE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CommissionCode" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type xgetCommissionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type)get_store().find_element_user(COMMISSIONCODE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "CommissionCode" element
     */
    public boolean isSetCommissionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMISSIONCODE$0) != 0;
        }
    }
    
    /**
     * Sets the "CommissionCode" element
     */
    public void setCommissionCode(java.lang.String commissionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONCODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONCODE$0);
            }
            target.setStringValue(commissionCode);
        }
    }
    
    /**
     * Sets (as xml) the "CommissionCode" element
     */
    public void xsetCommissionCode(com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type commissionCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type)get_store().find_element_user(COMMISSIONCODE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type)get_store().add_element_user(COMMISSIONCODE$0);
            }
            target.set(commissionCode);
        }
    }
    
    /**
     * Unsets the "CommissionCode" element
     */
    public void unsetCommissionCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMISSIONCODE$0, 0);
        }
    }
    
    /**
     * Gets array of all "CommissionType" elements
     */
    public java.lang.String[] getCommissionTypeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(COMMISSIONTYPE$2, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "CommissionType" element
     */
    public java.lang.String getCommissionTypeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONTYPE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "CommissionType" elements
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type[] xgetCommissionTypeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(COMMISSIONTYPE$2, targetList);
            com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type[] result = new com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "CommissionType" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type xgetCommissionTypeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type)get_store().find_element_user(COMMISSIONTYPE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CommissionType" element
     */
    public int sizeOfCommissionTypeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMISSIONTYPE$2);
        }
    }
    
    /**
     * Sets array of all "CommissionType" element
     */
    public void setCommissionTypeArray(java.lang.String[] commissionTypeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(commissionTypeArray, COMMISSIONTYPE$2);
        }
    }
    
    /**
     * Sets ith "CommissionType" element
     */
    public void setCommissionTypeArray(int i, java.lang.String commissionType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONTYPE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(commissionType);
        }
    }
    
    /**
     * Sets (as xml) array of all "CommissionType" element
     */
    public void xsetCommissionTypeArray(com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type[]commissionTypeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(commissionTypeArray, COMMISSIONTYPE$2);
        }
    }
    
    /**
     * Sets (as xml) ith "CommissionType" element
     */
    public void xsetCommissionTypeArray(int i, com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type commissionType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type)get_store().find_element_user(COMMISSIONTYPE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(commissionType);
        }
    }
    
    /**
     * Inserts the value as the ith "CommissionType" element
     */
    public void insertCommissionType(int i, java.lang.String commissionType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(COMMISSIONTYPE$2, i);
            target.setStringValue(commissionType);
        }
    }
    
    /**
     * Appends the value as the last "CommissionType" element
     */
    public void addCommissionType(java.lang.String commissionType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONTYPE$2);
            target.setStringValue(commissionType);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CommissionType" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type insertNewCommissionType(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type)get_store().insert_element_user(COMMISSIONTYPE$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CommissionType" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type addNewCommissionType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC40Type)get_store().add_element_user(COMMISSIONTYPE$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "CommissionType" element
     */
    public void removeCommissionType(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMISSIONTYPE$2, i);
        }
    }
    
    /**
     * Gets array of all "CommissionAmt" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType[] getCommissionAmtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(COMMISSIONAMT$4, targetList);
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType[] result = new com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CommissionAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getCommissionAmtArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType)get_store().find_element_user(COMMISSIONAMT$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CommissionAmt" element
     */
    public int sizeOfCommissionAmtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMISSIONAMT$4);
        }
    }
    
    /**
     * Sets array of all "CommissionAmt" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setCommissionAmtArray(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType[] commissionAmtArray)
    {
        check_orphaned();
        arraySetterHelper(commissionAmtArray, COMMISSIONAMT$4);
    }
    
    /**
     * Sets ith "CommissionAmt" element
     */
    public void setCommissionAmtArray(int i, com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType commissionAmt)
    {
        generatedSetterHelperImpl(commissionAmt, COMMISSIONAMT$4, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CommissionAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType insertNewCommissionAmt(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType)get_store().insert_element_user(COMMISSIONAMT$4, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CommissionAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewCommissionAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType)get_store().add_element_user(COMMISSIONAMT$4);
            return target;
        }
    }
    
    /**
     * Removes the ith "CommissionAmt" element
     */
    public void removeCommissionAmt(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMISSIONAMT$4, i);
        }
    }
    
    /**
     * Gets the "CommissionFor" element
     */
    public java.lang.String getCommissionFor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONFOR$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CommissionFor" element
     */
    public org.apache.xmlbeans.XmlString xgetCommissionFor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONFOR$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "CommissionFor" element
     */
    public boolean isSetCommissionFor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMISSIONFOR$6) != 0;
        }
    }
    
    /**
     * Sets the "CommissionFor" element
     */
    public void setCommissionFor(java.lang.String commissionFor)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONFOR$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONFOR$6);
            }
            target.setStringValue(commissionFor);
        }
    }
    
    /**
     * Sets (as xml) the "CommissionFor" element
     */
    public void xsetCommissionFor(org.apache.xmlbeans.XmlString commissionFor)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMMISSIONFOR$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COMMISSIONFOR$6);
            }
            target.set(commissionFor);
        }
    }
    
    /**
     * Unsets the "CommissionFor" element
     */
    public void unsetCommissionFor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMISSIONFOR$6, 0);
        }
    }
}
