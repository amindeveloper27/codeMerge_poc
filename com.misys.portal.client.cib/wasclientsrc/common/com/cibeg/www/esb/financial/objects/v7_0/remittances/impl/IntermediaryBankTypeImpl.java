/*
 * XML Type:  IntermediaryBankType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/remittances
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.remittances.IntermediaryBankType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.remittances.impl;
/**
 * An XML IntermediaryBankType(@http://www.cibeg.com/esb/financial/objects/v7.0/remittances).
 *
 * This is a complex type.
 */
public class IntermediaryBankTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.remittances.IntermediaryBankType
{
    private static final long serialVersionUID = 1L;
    
    public IntermediaryBankTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FIDATA$0 = 
        new javax.xml.namespace.QName("", "FIData");
    private static final javax.xml.namespace.QName INTERMEDIARYACCTNUM$2 = 
        new javax.xml.namespace.QName("", "IntermediaryAcctNum");
    
    
    /**
     * Gets the "FIData" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.remittances.FIDataType getFIData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.remittances.FIDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.remittances.FIDataType)get_store().find_element_user(FIDATA$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "FIData" element
     */
    public void setFIData(com.cibeg.www.esb.financial.objects.v7_0.remittances.FIDataType fiData)
    {
        generatedSetterHelperImpl(fiData, FIDATA$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "FIData" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.remittances.FIDataType addNewFIData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.remittances.FIDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.remittances.FIDataType)get_store().add_element_user(FIDATA$0);
            return target;
        }
    }
    
    /**
     * Gets the "IntermediaryAcctNum" element
     */
    public java.lang.String getIntermediaryAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERMEDIARYACCTNUM$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntermediaryAcctNum" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType xgetIntermediaryAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType)get_store().find_element_user(INTERMEDIARYACCTNUM$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntermediaryAcctNum" element
     */
    public boolean isSetIntermediaryAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTERMEDIARYACCTNUM$2) != 0;
        }
    }
    
    /**
     * Sets the "IntermediaryAcctNum" element
     */
    public void setIntermediaryAcctNum(java.lang.String intermediaryAcctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERMEDIARYACCTNUM$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTERMEDIARYACCTNUM$2);
            }
            target.setStringValue(intermediaryAcctNum);
        }
    }
    
    /**
     * Sets (as xml) the "IntermediaryAcctNum" element
     */
    public void xsetIntermediaryAcctNum(com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType intermediaryAcctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType)get_store().find_element_user(INTERMEDIARYACCTNUM$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType)get_store().add_element_user(INTERMEDIARYACCTNUM$2);
            }
            target.set(intermediaryAcctNum);
        }
    }
    
    /**
     * Unsets the "IntermediaryAcctNum" element
     */
    public void unsetIntermediaryAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTERMEDIARYACCTNUM$2, 0);
        }
    }
}
