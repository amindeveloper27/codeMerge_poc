/*
 * XML Type:  NostroAcctListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.account.impl;
/**
 * An XML NostroAcctListType(@http://www.cibeg.com/esb/financial/objects/v5.0/Account).
 *
 * This is a complex type.
 */
public class NostroAcctListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctListType
{
    private static final long serialVersionUID = 1L;
    
    public NostroAcctListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RECCTRLOUT$0 = 
        new javax.xml.namespace.QName("", "RecCtrlOut");
    private static final javax.xml.namespace.QName ACCTINFO$2 = 
        new javax.xml.namespace.QName("", "AcctInfo");
    
    
    /**
     * Gets the "RecCtrlOut" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.RecCtrlOutType getRecCtrlOut()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.RecCtrlOutType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.RecCtrlOutType)get_store().find_element_user(RECCTRLOUT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RecCtrlOut" element
     */
    public boolean isSetRecCtrlOut()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RECCTRLOUT$0) != 0;
        }
    }
    
    /**
     * Sets the "RecCtrlOut" element
     */
    public void setRecCtrlOut(com.cibeg.www.esb.financial.objects.v5_0.commontypes.RecCtrlOutType recCtrlOut)
    {
        generatedSetterHelperImpl(recCtrlOut, RECCTRLOUT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RecCtrlOut" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.RecCtrlOutType addNewRecCtrlOut()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.RecCtrlOutType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.RecCtrlOutType)get_store().add_element_user(RECCTRLOUT$0);
            return target;
        }
    }
    
    /**
     * Unsets the "RecCtrlOut" element
     */
    public void unsetRecCtrlOut()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RECCTRLOUT$0, 0);
        }
    }
    
    /**
     * Gets array of all "AcctInfo" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctInfoType[] getAcctInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(ACCTINFO$2, targetList);
            com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctInfoType[] result = new com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctInfoType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "AcctInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctInfoType getAcctInfoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctInfoType)get_store().find_element_user(ACCTINFO$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "AcctInfo" element
     */
    public int sizeOfAcctInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTINFO$2);
        }
    }
    
    /**
     * Sets array of all "AcctInfo" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setAcctInfoArray(com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctInfoType[] acctInfoArray)
    {
        check_orphaned();
        arraySetterHelper(acctInfoArray, ACCTINFO$2);
    }
    
    /**
     * Sets ith "AcctInfo" element
     */
    public void setAcctInfoArray(int i, com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctInfoType acctInfo)
    {
        generatedSetterHelperImpl(acctInfo, ACCTINFO$2, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AcctInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctInfoType insertNewAcctInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctInfoType)get_store().insert_element_user(ACCTINFO$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AcctInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctInfoType addNewAcctInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctInfoType)get_store().add_element_user(ACCTINFO$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "AcctInfo" element
     */
    public void removeAcctInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTINFO$2, i);
        }
    }
}
