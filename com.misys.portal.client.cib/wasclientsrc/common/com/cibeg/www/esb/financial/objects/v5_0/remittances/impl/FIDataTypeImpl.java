/*
 * XML Type:  FIDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/remittances
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.remittances.FIDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.remittances.impl;
/**
 * An XML FIDataType(@http://www.cibeg.com/esb/financial/objects/v5.0/remittances).
 *
 * This is a complex type.
 */
public class FIDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.remittances.FIDataType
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
    
    
    /**
     * Gets the "FIIdentType" element
     */
    public java.lang.String getFIIdentType()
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
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FIIdentType" element
     */
    public org.apache.xmlbeans.XmlString xgetFIIdentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FIIDENTTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "FIIdentType" element
     */
    public void setFIIdentType(java.lang.String fiIdentType)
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
            target.setStringValue(fiIdentType);
        }
    }
    
    /**
     * Sets (as xml) the "FIIdentType" element
     */
    public void xsetFIIdentType(org.apache.xmlbeans.XmlString fiIdentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FIIDENTTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FIIDENTTYPE$0);
            }
            target.set(fiIdentType);
        }
    }
    
    /**
     * Gets the "FIIdent" element
     */
    public java.lang.String getFIIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIIDENT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FIIdent" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetFIIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(FIIDENT$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "FIIdent" element
     */
    public void setFIIdent(java.lang.String fiIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIIDENT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FIIDENT$2);
            }
            target.setStringValue(fiIdent);
        }
    }
    
    /**
     * Sets (as xml) the "FIIdent" element
     */
    public void xsetFIIdent(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type fiIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(FIIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().add_element_user(FIIDENT$2);
            }
            target.set(fiIdent);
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
    public org.apache.xmlbeans.XmlString xgetName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NAME$4, 0);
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
    public void xsetName(org.apache.xmlbeans.XmlString name)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NAME$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(NAME$4);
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
    public org.apache.xmlbeans.XmlString xgetBranchIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHIDENT$6, 0);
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
    public void xsetBranchIdent(org.apache.xmlbeans.XmlString branchIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHIDENT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BRANCHIDENT$6);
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
    public org.apache.xmlbeans.XmlString xgetBranchName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHNAME$8, 0);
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
    public void xsetBranchName(org.apache.xmlbeans.XmlString branchName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHNAME$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BRANCHNAME$8);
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
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.PostAddrType getPostAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.PostAddrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.PostAddrType)get_store().find_element_user(POSTADDR$10, 0);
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
    public void setPostAddr(com.cibeg.www.esb.financial.objects.v5_0.commontypes.PostAddrType postAddr)
    {
        generatedSetterHelperImpl(postAddr, POSTADDR$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PostAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.PostAddrType addNewPostAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.PostAddrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.PostAddrType)get_store().add_element_user(POSTADDR$10);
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
}
