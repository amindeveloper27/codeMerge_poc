/*
 * XML Type:  PastDuePmtOrderInfo
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.payments.PastDuePmtOrderInfo
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.payments.impl;
/**
 * An XML PastDuePmtOrderInfo(@http://www.cibeg.com/esb/financial/objects/v7.0/payments).
 *
 * This is a complex type.
 */
public class PastDuePmtOrderInfoImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.payments.PastDuePmtOrderInfo
{
    private static final long serialVersionUID = 1L;
    
    public PastDuePmtOrderInfoImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PRODUCTIDENT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v7.0/commontypes", "ProductIdent");
    private static final javax.xml.namespace.QName TRNID$2 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v7.0/commontypes", "TrnId");
    private static final javax.xml.namespace.QName PASTDUEPMTDATA$4 = 
        new javax.xml.namespace.QName("", "PastDuePmtData");
    private static final javax.xml.namespace.QName ATHSTATUS$6 = 
        new javax.xml.namespace.QName("", "AthStatus");
    private static final javax.xml.namespace.QName CONTROLDATA$8 = 
        new javax.xml.namespace.QName("", "ControlData");
    
    
    /**
     * Gets the "ProductIdent" element
     */
    public java.lang.String getProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProductIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(PRODUCTIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ProductIdent" element
     */
    public void setProductIdent(java.lang.String productIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRODUCTIDENT$0);
            }
            target.setStringValue(productIdent);
        }
    }
    
    /**
     * Sets (as xml) the "ProductIdent" element
     */
    public void xsetProductIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type productIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(PRODUCTIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(PRODUCTIDENT$0);
            }
            target.set(productIdent);
        }
    }
    
    /**
     * Gets the "TrnId" element
     */
    public java.lang.String getTrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnId" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type xgetTrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type)get_store().find_element_user(TRNID$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "TrnId" element
     */
    public void setTrnId(java.lang.String trnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNID$2);
            }
            target.setStringValue(trnId);
        }
    }
    
    /**
     * Sets (as xml) the "TrnId" element
     */
    public void xsetTrnId(com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type trnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type)get_store().find_element_user(TRNID$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type)get_store().add_element_user(TRNID$2);
            }
            target.set(trnId);
        }
    }
    
    /**
     * Gets the "PastDuePmtData" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.PastDuePmtDataType getPastDuePmtData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.PastDuePmtDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.PastDuePmtDataType)get_store().find_element_user(PASTDUEPMTDATA$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PastDuePmtData" element
     */
    public boolean isSetPastDuePmtData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PASTDUEPMTDATA$4) != 0;
        }
    }
    
    /**
     * Sets the "PastDuePmtData" element
     */
    public void setPastDuePmtData(com.cibeg.www.esb.financial.objects.v7_0.payments.PastDuePmtDataType pastDuePmtData)
    {
        generatedSetterHelperImpl(pastDuePmtData, PASTDUEPMTDATA$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PastDuePmtData" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.PastDuePmtDataType addNewPastDuePmtData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.PastDuePmtDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.PastDuePmtDataType)get_store().add_element_user(PASTDUEPMTDATA$4);
            return target;
        }
    }
    
    /**
     * Unsets the "PastDuePmtData" element
     */
    public void unsetPastDuePmtData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PASTDUEPMTDATA$4, 0);
        }
    }
    
    /**
     * Gets the "AthStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.AuthorizationStatusType getAthStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.AuthorizationStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.AuthorizationStatusType)get_store().find_element_user(ATHSTATUS$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AthStatus" element
     */
    public boolean isSetAthStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ATHSTATUS$6) != 0;
        }
    }
    
    /**
     * Sets the "AthStatus" element
     */
    public void setAthStatus(com.cibeg.www.esb.financial.objects.v7_0.commontypes.AuthorizationStatusType athStatus)
    {
        generatedSetterHelperImpl(athStatus, ATHSTATUS$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AthStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.AuthorizationStatusType addNewAthStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.AuthorizationStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.AuthorizationStatusType)get_store().add_element_user(ATHSTATUS$6);
            return target;
        }
    }
    
    /**
     * Unsets the "AthStatus" element
     */
    public void unsetAthStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ATHSTATUS$6, 0);
        }
    }
    
    /**
     * Gets the "ControlData" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecordControlDataType getControlData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecordControlDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecordControlDataType)get_store().find_element_user(CONTROLDATA$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ControlData" element
     */
    public boolean isSetControlData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONTROLDATA$8) != 0;
        }
    }
    
    /**
     * Sets the "ControlData" element
     */
    public void setControlData(com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecordControlDataType controlData)
    {
        generatedSetterHelperImpl(controlData, CONTROLDATA$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ControlData" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecordControlDataType addNewControlData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecordControlDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecordControlDataType)get_store().add_element_user(CONTROLDATA$8);
            return target;
        }
    }
    
    /**
     * Unsets the "ControlData" element
     */
    public void unsetControlData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONTROLDATA$8, 0);
        }
    }
}
