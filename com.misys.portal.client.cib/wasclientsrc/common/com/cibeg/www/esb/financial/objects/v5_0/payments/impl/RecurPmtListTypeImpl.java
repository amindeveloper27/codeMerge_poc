/*
 * XML Type:  RecurPmtListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.payments.impl;
/**
 * An XML RecurPmtListType(@http://www.cibeg.com/esb/financial/objects/v5.0/payments).
 *
 * This is a complex type.
 */
public class RecurPmtListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtListType
{
    private static final long serialVersionUID = 1L;
    
    public RecurPmtListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYIDENT$0 = 
        new javax.xml.namespace.QName("", "PartyIdent");
    private static final javax.xml.namespace.QName BENEFICIARYNAME$2 = 
        new javax.xml.namespace.QName("", "BeneficiaryName");
    private static final javax.xml.namespace.QName RECURPMTID$4 = 
        new javax.xml.namespace.QName("", "RecurPmtId");
    private static final javax.xml.namespace.QName RECURPMTTYPE$6 = 
        new javax.xml.namespace.QName("", "RecurPmtType");
    private static final javax.xml.namespace.QName RECURPMTINFO$8 = 
        new javax.xml.namespace.QName("", "RecurPmtInfo");
    private static final javax.xml.namespace.QName FIDATA$10 = 
        new javax.xml.namespace.QName("", "FIData");
    private static final javax.xml.namespace.QName RECURMODEL$12 = 
        new javax.xml.namespace.QName("", "RecurModel");
    
    
    /**
     * Gets the "PartyIdent" element
     */
    public java.lang.String getPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.PartyIdentType xgetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.PartyIdentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.PartyIdentType)get_store().find_element_user(PARTYIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyIdent" element
     */
    public boolean isSetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYIDENT$0) != 0;
        }
    }
    
    /**
     * Sets the "PartyIdent" element
     */
    public void setPartyIdent(java.lang.String partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYIDENT$0);
            }
            target.setStringValue(partyIdent);
        }
    }
    
    /**
     * Sets (as xml) the "PartyIdent" element
     */
    public void xsetPartyIdent(com.cibeg.www.esb.financial.objects.v5_0.commontypes.PartyIdentType partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.PartyIdentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.PartyIdentType)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.PartyIdentType)get_store().add_element_user(PARTYIDENT$0);
            }
            target.set(partyIdent);
        }
    }
    
    /**
     * Unsets the "PartyIdent" element
     */
    public void unsetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYIDENT$0, 0);
        }
    }
    
    /**
     * Gets the "BeneficiaryName" element
     */
    public java.lang.String getBeneficiaryName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFICIARYNAME$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BeneficiaryName" element
     */
    public org.apache.xmlbeans.XmlString xgetBeneficiaryName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENEFICIARYNAME$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "BeneficiaryName" element
     */
    public boolean isSetBeneficiaryName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BENEFICIARYNAME$2) != 0;
        }
    }
    
    /**
     * Sets the "BeneficiaryName" element
     */
    public void setBeneficiaryName(java.lang.String beneficiaryName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BENEFICIARYNAME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BENEFICIARYNAME$2);
            }
            target.setStringValue(beneficiaryName);
        }
    }
    
    /**
     * Sets (as xml) the "BeneficiaryName" element
     */
    public void xsetBeneficiaryName(org.apache.xmlbeans.XmlString beneficiaryName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BENEFICIARYNAME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BENEFICIARYNAME$2);
            }
            target.set(beneficiaryName);
        }
    }
    
    /**
     * Unsets the "BeneficiaryName" element
     */
    public void unsetBeneficiaryName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BENEFICIARYNAME$2, 0);
        }
    }
    
    /**
     * Gets the "RecurPmtId" element
     */
    public java.lang.String getRecurPmtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURPMTID$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RecurPmtId" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetRecurPmtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(RECURPMTID$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "RecurPmtId" element
     */
    public void setRecurPmtId(java.lang.String recurPmtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURPMTID$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RECURPMTID$4);
            }
            target.setStringValue(recurPmtId);
        }
    }
    
    /**
     * Sets (as xml) the "RecurPmtId" element
     */
    public void xsetRecurPmtId(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type recurPmtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(RECURPMTID$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().add_element_user(RECURPMTID$4);
            }
            target.set(recurPmtId);
        }
    }
    
    /**
     * Gets the "RecurPmtType" element
     */
    public java.lang.String getRecurPmtType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURPMTTYPE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RecurPmtType" element
     */
    public org.apache.xmlbeans.XmlString xgetRecurPmtType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RECURPMTTYPE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "RecurPmtType" element
     */
    public boolean isSetRecurPmtType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RECURPMTTYPE$6) != 0;
        }
    }
    
    /**
     * Sets the "RecurPmtType" element
     */
    public void setRecurPmtType(java.lang.String recurPmtType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURPMTTYPE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RECURPMTTYPE$6);
            }
            target.setStringValue(recurPmtType);
        }
    }
    
    /**
     * Sets (as xml) the "RecurPmtType" element
     */
    public void xsetRecurPmtType(org.apache.xmlbeans.XmlString recurPmtType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RECURPMTTYPE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RECURPMTTYPE$6);
            }
            target.set(recurPmtType);
        }
    }
    
    /**
     * Unsets the "RecurPmtType" element
     */
    public void unsetRecurPmtType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RECURPMTTYPE$6, 0);
        }
    }
    
    /**
     * Gets the "RecurPmtInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.payments.TranferInfoType getRecurPmtInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.payments.TranferInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.payments.TranferInfoType)get_store().find_element_user(RECURPMTINFO$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RecurPmtInfo" element
     */
    public void setRecurPmtInfo(com.cibeg.www.esb.financial.objects.v5_0.payments.TranferInfoType recurPmtInfo)
    {
        generatedSetterHelperImpl(recurPmtInfo, RECURPMTINFO$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RecurPmtInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.payments.TranferInfoType addNewRecurPmtInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.payments.TranferInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.payments.TranferInfoType)get_store().add_element_user(RECURPMTINFO$8);
            return target;
        }
    }
    
    /**
     * Gets the "FIData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.remittances.FIDataType getFIData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.remittances.FIDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.remittances.FIDataType)get_store().find_element_user(FIDATA$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "FIData" element
     */
    public boolean isSetFIData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FIDATA$10) != 0;
        }
    }
    
    /**
     * Sets the "FIData" element
     */
    public void setFIData(com.cibeg.www.esb.financial.objects.v5_0.remittances.FIDataType fiData)
    {
        generatedSetterHelperImpl(fiData, FIDATA$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "FIData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.remittances.FIDataType addNewFIData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.remittances.FIDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.remittances.FIDataType)get_store().add_element_user(FIDATA$10);
            return target;
        }
    }
    
    /**
     * Unsets the "FIData" element
     */
    public void unsetFIData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FIDATA$10, 0);
        }
    }
    
    /**
     * Gets the "RecurModel" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.payments.RecurModelType getRecurModel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.payments.RecurModelType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.payments.RecurModelType)get_store().find_element_user(RECURMODEL$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RecurModel" element
     */
    public void setRecurModel(com.cibeg.www.esb.financial.objects.v5_0.payments.RecurModelType recurModel)
    {
        generatedSetterHelperImpl(recurModel, RECURMODEL$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RecurModel" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.payments.RecurModelType addNewRecurModel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.payments.RecurModelType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.payments.RecurModelType)get_store().add_element_user(RECURMODEL$12);
            return target;
        }
    }
}
