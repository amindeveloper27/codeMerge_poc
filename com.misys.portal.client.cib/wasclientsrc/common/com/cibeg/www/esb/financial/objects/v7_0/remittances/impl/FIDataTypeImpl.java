/*
 * XML Type:  FIDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/remittances
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.remittances.FIDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.remittances.impl;
/**
 * An XML FIDataType(@http://www.cibeg.com/esb/financial/objects/v7.0/remittances).
 *
 * This is a complex type.
 */
public class FIDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.remittances.FIDataType
{
    private static final long serialVersionUID = 1L;
    
    public FIDataTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FIIDENTTYPE$0 = 
        new javax.xml.namespace.QName("", "FIIdentType");
    private static final javax.xml.namespace.QName FIIDENT$2 = 
        new javax.xml.namespace.QName("", "FIIdent");
    private static final javax.xml.namespace.QName NAME$4 = 
        new javax.xml.namespace.QName("", "Name");
    private static final javax.xml.namespace.QName BRANCHIDENT$6 = 
        new javax.xml.namespace.QName("", "BranchIdent");
    private static final javax.xml.namespace.QName BRANCHNAME$8 = 
        new javax.xml.namespace.QName("", "BranchName");
    private static final javax.xml.namespace.QName POSTADDR$10 = 
        new javax.xml.namespace.QName("", "PostAddr");
    private static final javax.xml.namespace.QName ACCTINFO$12 = 
        new javax.xml.namespace.QName("", "AcctInfo");
    
    
    /**
     * Gets the "FIIdentType" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType.Enum getFIIdentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIIDENTTYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "FIIdentType" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType xgetFIIdentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType)get_store().find_element_user(FIIDENTTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "FIIdentType" element
     */
    public void setFIIdentType(com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType.Enum fiIdentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIIDENTTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FIIDENTTYPE$0);
            }
            target.setEnumValue(fiIdentType);
        }
    }
    
    /**
     * Sets (as xml) the "FIIdentType" element
     */
    public void xsetFIIdentType(com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType fiIdentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType)get_store().find_element_user(FIIDENTTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.FIIdentTypeEnumType)get_store().add_element_user(FIIDENTTYPE$0);
            }
            target.set(fiIdentType);
        }
    }
    
    /**
     * Gets array of all "FIIdent" elements
     */
    public java.lang.String[] getFIIdentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(FIIDENT$2, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "FIIdent" element
     */
    public java.lang.String getFIIdentArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIIDENT$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "FIIdent" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] xgetFIIdentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(FIIDENT$2, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "FIIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetFIIdentArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(FIIDENT$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "FIIdent" element
     */
    public int sizeOfFIIdentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FIIDENT$2);
        }
    }
    
    /**
     * Sets array of all "FIIdent" element
     */
    public void setFIIdentArray(java.lang.String[] fiIdentArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(fiIdentArray, FIIDENT$2);
        }
    }
    
    /**
     * Sets ith "FIIdent" element
     */
    public void setFIIdentArray(int i, java.lang.String fiIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIIDENT$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(fiIdent);
        }
    }
    
    /**
     * Sets (as xml) array of all "FIIdent" element
     */
    public void xsetFIIdentArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[]fiIdentArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(fiIdentArray, FIIDENT$2);
        }
    }
    
    /**
     * Sets (as xml) ith "FIIdent" element
     */
    public void xsetFIIdentArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type fiIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(FIIDENT$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(fiIdent);
        }
    }
    
    /**
     * Inserts the value as the ith "FIIdent" element
     */
    public void insertFIIdent(int i, java.lang.String fiIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(FIIDENT$2, i);
            target.setStringValue(fiIdent);
        }
    }
    
    /**
     * Appends the value as the last "FIIdent" element
     */
    public void addFIIdent(java.lang.String fiIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FIIDENT$2);
            target.setStringValue(fiIdent);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "FIIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type insertNewFIIdent(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().insert_element_user(FIIDENT$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "FIIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type addNewFIIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(FIIDENT$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "FIIdent" element
     */
    public void removeFIIdent(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FIIDENT$2, i);
        }
    }
    
    /**
     * Gets the "Name" element
     */
    public java.lang.String getName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAME$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Name" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.C40Type xgetName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C40Type)get_store().find_element_user(NAME$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "Name" element
     */
    public boolean isSetName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NAME$4) != 0;
        }
    }
    
    /**
     * Sets the "Name" element
     */
    public void setName(java.lang.String name)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAME$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAME$4);
            }
            target.setStringValue(name);
        }
    }
    
    /**
     * Sets (as xml) the "Name" element
     */
    public void xsetName(com.cibeg.www.esb.common.v7_0.simpletypes.C40Type name)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C40Type)get_store().find_element_user(NAME$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.C40Type)get_store().add_element_user(NAME$4);
            }
            target.set(name);
        }
    }
    
    /**
     * Unsets the "Name" element
     */
    public void unsetName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NAME$4, 0);
        }
    }
    
    /**
     * Gets the "BranchIdent" element
     */
    public java.lang.String getBranchIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHIDENT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BranchIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC22Type xgetBranchIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC22Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC22Type)get_store().find_element_user(BRANCHIDENT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "BranchIdent" element
     */
    public boolean isSetBranchIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRANCHIDENT$6) != 0;
        }
    }
    
    /**
     * Sets the "BranchIdent" element
     */
    public void setBranchIdent(java.lang.String branchIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHIDENT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHIDENT$6);
            }
            target.setStringValue(branchIdent);
        }
    }
    
    /**
     * Sets (as xml) the "BranchIdent" element
     */
    public void xsetBranchIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC22Type branchIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC22Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC22Type)get_store().find_element_user(BRANCHIDENT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC22Type)get_store().add_element_user(BRANCHIDENT$6);
            }
            target.set(branchIdent);
        }
    }
    
    /**
     * Unsets the "BranchIdent" element
     */
    public void unsetBranchIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRANCHIDENT$6, 0);
        }
    }
    
    /**
     * Gets the "BranchName" element
     */
    public java.lang.String getBranchName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHNAME$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BranchName" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.C40Type xgetBranchName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C40Type)get_store().find_element_user(BRANCHNAME$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "BranchName" element
     */
    public boolean isSetBranchName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRANCHNAME$8) != 0;
        }
    }
    
    /**
     * Sets the "BranchName" element
     */
    public void setBranchName(java.lang.String branchName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHNAME$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHNAME$8);
            }
            target.setStringValue(branchName);
        }
    }
    
    /**
     * Sets (as xml) the "BranchName" element
     */
    public void xsetBranchName(com.cibeg.www.esb.common.v7_0.simpletypes.C40Type branchName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C40Type)get_store().find_element_user(BRANCHNAME$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.C40Type)get_store().add_element_user(BRANCHNAME$8);
            }
            target.set(branchName);
        }
    }
    
    /**
     * Unsets the "BranchName" element
     */
    public void unsetBranchName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRANCHNAME$8, 0);
        }
    }
    
    /**
     * Gets the "PostAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.PostAddrType getPostAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.PostAddrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.PostAddrType)get_store().find_element_user(POSTADDR$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PostAddr" element
     */
    public boolean isSetPostAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POSTADDR$10) != 0;
        }
    }
    
    /**
     * Sets the "PostAddr" element
     */
    public void setPostAddr(com.cibeg.www.esb.financial.objects.v7_0.commontypes.PostAddrType postAddr)
    {
        generatedSetterHelperImpl(postAddr, POSTADDR$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PostAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.PostAddrType addNewPostAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.PostAddrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.PostAddrType)get_store().add_element_user(POSTADDR$10);
            return target;
        }
    }
    
    /**
     * Unsets the "PostAddr" element
     */
    public void unsetPostAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POSTADDR$10, 0);
        }
    }
    
    /**
     * Gets the "AcctInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.remittances.FTDataAcctInfoType getAcctInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.remittances.FTDataAcctInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.remittances.FTDataAcctInfoType)get_store().find_element_user(ACCTINFO$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AcctInfo" element
     */
    public boolean isSetAcctInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTINFO$12) != 0;
        }
    }
    
    /**
     * Sets the "AcctInfo" element
     */
    public void setAcctInfo(com.cibeg.www.esb.financial.objects.v7_0.remittances.FTDataAcctInfoType acctInfo)
    {
        generatedSetterHelperImpl(acctInfo, ACCTINFO$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AcctInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.remittances.FTDataAcctInfoType addNewAcctInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.remittances.FTDataAcctInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.remittances.FTDataAcctInfoType)get_store().add_element_user(ACCTINFO$12);
            return target;
        }
    }
    
    /**
     * Unsets the "AcctInfo" element
     */
    public void unsetAcctInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTINFO$12, 0);
        }
    }
}
