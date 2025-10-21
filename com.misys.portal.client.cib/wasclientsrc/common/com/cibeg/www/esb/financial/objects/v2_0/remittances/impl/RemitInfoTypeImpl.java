/*
 * XML Type:  RemitInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/remittances
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.remittances.impl;
/**
 * An XML RemitInfoType(@http://www.cibeg.com/esb/financial/objects/v2.0/remittances).
 *
 * This is a complex type.
 */
public class RemitInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType
{
    
    public RemitInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CREDITORDATA$0 = 
        new javax.xml.namespace.QName("", "CreditorData");
    private static final javax.xml.namespace.QName TRANSFERINFO$2 = 
        new javax.xml.namespace.QName("", "TransferInfo");
    private static final javax.xml.namespace.QName PMTINSTRUCTION$4 = 
        new javax.xml.namespace.QName("", "PmtInstruction");
    
    
    /**
     * Gets the "CreditorData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.CreditorDataType getCreditorData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.CreditorDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.CreditorDataType)get_store().find_element_user(CREDITORDATA$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CreditorData" element
     */
    public boolean isSetCreditorData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITORDATA$0) != 0;
        }
    }
    
    /**
     * Sets the "CreditorData" element
     */
    public void setCreditorData(com.cibeg.www.esb.financial.objects.v2_0.payments.CreditorDataType creditorData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.CreditorDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.CreditorDataType)get_store().find_element_user(CREDITORDATA$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.payments.CreditorDataType)get_store().add_element_user(CREDITORDATA$0);
            }
            target.set(creditorData);
        }
    }
    
    /**
     * Appends and returns a new empty "CreditorData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.CreditorDataType addNewCreditorData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.CreditorDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.CreditorDataType)get_store().add_element_user(CREDITORDATA$0);
            return target;
        }
    }
    
    /**
     * Unsets the "CreditorData" element
     */
    public void unsetCreditorData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITORDATA$0, 0);
        }
    }
    
    /**
     * Gets the "TransferInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType getTransferInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType)get_store().find_element_user(TRANSFERINFO$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "TransferInfo" element
     */
    public void setTransferInfo(com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType transferInfo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType)get_store().find_element_user(TRANSFERINFO$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType)get_store().add_element_user(TRANSFERINFO$2);
            }
            target.set(transferInfo);
        }
    }
    
    /**
     * Appends and returns a new empty "TransferInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType addNewTransferInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType)get_store().add_element_user(TRANSFERINFO$2);
            return target;
        }
    }
    
    /**
     * Gets the "PmtInstruction" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.PmtInstructionType getPmtInstruction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.PmtInstructionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.PmtInstructionType)get_store().find_element_user(PMTINSTRUCTION$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PmtInstruction" element
     */
    public boolean isSetPmtInstruction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PMTINSTRUCTION$4) != 0;
        }
    }
    
    /**
     * Sets the "PmtInstruction" element
     */
    public void setPmtInstruction(com.cibeg.www.esb.financial.objects.v2_0.payments.PmtInstructionType pmtInstruction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.PmtInstructionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.PmtInstructionType)get_store().find_element_user(PMTINSTRUCTION$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.payments.PmtInstructionType)get_store().add_element_user(PMTINSTRUCTION$4);
            }
            target.set(pmtInstruction);
        }
    }
    
    /**
     * Appends and returns a new empty "PmtInstruction" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.PmtInstructionType addNewPmtInstruction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.PmtInstructionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.PmtInstructionType)get_store().add_element_user(PMTINSTRUCTION$4);
            return target;
        }
    }
    
    /**
     * Unsets the "PmtInstruction" element
     */
    public void unsetPmtInstruction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PMTINSTRUCTION$4, 0);
        }
    }
}
