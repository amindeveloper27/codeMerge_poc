/*
 * XML Type:  UpdateLoanFulfillmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/corprateloans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.corprateloans.UpdateLoanFulfillmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.corprateloans.impl;
/**
 * An XML UpdateLoanFulfillmentRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/corprateloans).
 *
 * This is a complex type.
 */
public class UpdateLoanFulfillmentRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.corprateloans.UpdateLoanFulfillmentRequestType
{
    private static final long serialVersionUID = 1L;
    
    public UpdateLoanFulfillmentRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PRODUCTIDENT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/commontypes", "ProductIdent");
    private static final javax.xml.namespace.QName TRNID$2 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/commontypes", "TrnId");
    private static final javax.xml.namespace.QName LOANPRODUCTTYPE$4 = 
        new javax.xml.namespace.QName("", "LoanProductType");
    private static final javax.xml.namespace.QName APPLYOVERRIDESIND$6 = 
        new javax.xml.namespace.QName("", "ApplyOverridesInd");
    private static final javax.xml.namespace.QName CORPRATELOANINFODATA$8 = 
        new javax.xml.namespace.QName("", "CorprateLoanInfoData");
    private static final javax.xml.namespace.QName ATHSTATUS$10 = 
        new javax.xml.namespace.QName("", "AthStatus");
    private static final javax.xml.namespace.QName INTERBANKDTLS$12 = 
        new javax.xml.namespace.QName("", "InterBankDtls");
    private static final javax.xml.namespace.QName CONTROLDATA$14 = 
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PRODUCTIDENT$0, 0);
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
    public void xsetProductIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type productIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PRODUCTIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(PRODUCTIDENT$0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type xgetTrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(TRNID$2, 0);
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
    public void xsetTrnId(com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type trnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(TRNID$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().add_element_user(TRNID$2);
            }
            target.set(trnId);
        }
    }
    
    /**
     * Gets the "LoanProductType" element
     */
    public java.lang.String getLoanProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANPRODUCTTYPE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LoanProductType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.LoanProductTypeOpenEnum xgetLoanProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.LoanProductTypeOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.LoanProductTypeOpenEnum)get_store().find_element_user(LOANPRODUCTTYPE$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "LoanProductType" element
     */
    public void setLoanProductType(java.lang.String loanProductType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANPRODUCTTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANPRODUCTTYPE$4);
            }
            target.setStringValue(loanProductType);
        }
    }
    
    /**
     * Sets (as xml) the "LoanProductType" element
     */
    public void xsetLoanProductType(com.cibeg.www.esb.common.v6_0.enums.LoanProductTypeOpenEnum loanProductType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.LoanProductTypeOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.LoanProductTypeOpenEnum)get_store().find_element_user(LOANPRODUCTTYPE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.LoanProductTypeOpenEnum)get_store().add_element_user(LOANPRODUCTTYPE$4);
            }
            target.set(loanProductType);
        }
    }
    
    /**
     * Gets the "ApplyOverridesInd" element
     */
    public boolean getApplyOverridesInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLYOVERRIDESIND$6, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "ApplyOverridesInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetApplyOverridesInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(APPLYOVERRIDESIND$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ApplyOverridesInd" element
     */
    public boolean isSetApplyOverridesInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPLYOVERRIDESIND$6) != 0;
        }
    }
    
    /**
     * Sets the "ApplyOverridesInd" element
     */
    public void setApplyOverridesInd(boolean applyOverridesInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLYOVERRIDESIND$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPLYOVERRIDESIND$6);
            }
            target.setBooleanValue(applyOverridesInd);
        }
    }
    
    /**
     * Sets (as xml) the "ApplyOverridesInd" element
     */
    public void xsetApplyOverridesInd(org.apache.xmlbeans.XmlBoolean applyOverridesInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(APPLYOVERRIDESIND$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(APPLYOVERRIDESIND$6);
            }
            target.set(applyOverridesInd);
        }
    }
    
    /**
     * Unsets the "ApplyOverridesInd" element
     */
    public void unsetApplyOverridesInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPLYOVERRIDESIND$6, 0);
        }
    }
    
    /**
     * Gets the "CorprateLoanInfoData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CorprateLoanInfoType getCorprateLoanInfoData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CorprateLoanInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CorprateLoanInfoType)get_store().find_element_user(CORPRATELOANINFODATA$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CorprateLoanInfoData" element
     */
    public boolean isSetCorprateLoanInfoData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CORPRATELOANINFODATA$8) != 0;
        }
    }
    
    /**
     * Sets the "CorprateLoanInfoData" element
     */
    public void setCorprateLoanInfoData(com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CorprateLoanInfoType corprateLoanInfoData)
    {
        generatedSetterHelperImpl(corprateLoanInfoData, CORPRATELOANINFODATA$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CorprateLoanInfoData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CorprateLoanInfoType addNewCorprateLoanInfoData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CorprateLoanInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CorprateLoanInfoType)get_store().add_element_user(CORPRATELOANINFODATA$8);
            return target;
        }
    }
    
    /**
     * Unsets the "CorprateLoanInfoData" element
     */
    public void unsetCorprateLoanInfoData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CORPRATELOANINFODATA$8, 0);
        }
    }
    
    /**
     * Gets the "AthStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AuthorizationStatusType getAthStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AuthorizationStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AuthorizationStatusType)get_store().find_element_user(ATHSTATUS$10, 0);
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
            return get_store().count_elements(ATHSTATUS$10) != 0;
        }
    }
    
    /**
     * Sets the "AthStatus" element
     */
    public void setAthStatus(com.cibeg.www.esb.financial.objects.v6_0.commontypes.AuthorizationStatusType athStatus)
    {
        generatedSetterHelperImpl(athStatus, ATHSTATUS$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AthStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AuthorizationStatusType addNewAthStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AuthorizationStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AuthorizationStatusType)get_store().add_element_user(ATHSTATUS$10);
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
            get_store().remove_element(ATHSTATUS$10, 0);
        }
    }
    
    /**
     * Gets the "InterBankDtls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType getInterBankDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType)get_store().find_element_user(INTERBANKDTLS$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "InterBankDtls" element
     */
    public boolean isSetInterBankDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTERBANKDTLS$12) != 0;
        }
    }
    
    /**
     * Sets the "InterBankDtls" element
     */
    public void setInterBankDtls(com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType interBankDtls)
    {
        generatedSetterHelperImpl(interBankDtls, INTERBANKDTLS$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "InterBankDtls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType addNewInterBankDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType)get_store().add_element_user(INTERBANKDTLS$12);
            return target;
        }
    }
    
    /**
     * Unsets the "InterBankDtls" element
     */
    public void unsetInterBankDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTERBANKDTLS$12, 0);
        }
    }
    
    /**
     * Gets the "ControlData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType getControlData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType)get_store().find_element_user(CONTROLDATA$14, 0);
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
            return get_store().count_elements(CONTROLDATA$14) != 0;
        }
    }
    
    /**
     * Sets the "ControlData" element
     */
    public void setControlData(com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType controlData)
    {
        generatedSetterHelperImpl(controlData, CONTROLDATA$14, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ControlData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType addNewControlData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType)get_store().add_element_user(CONTROLDATA$14);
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
            get_store().remove_element(CONTROLDATA$14, 0);
        }
    }
}
