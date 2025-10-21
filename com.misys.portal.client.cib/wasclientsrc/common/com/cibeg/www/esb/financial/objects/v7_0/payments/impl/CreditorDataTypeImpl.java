/*
 * XML Type:  CreditorDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.payments.CreditorDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.payments.impl;
/**
 * An XML CreditorDataType(@http://www.cibeg.com/esb/financial/objects/v7.0/payments).
 *
 * This is a complex type.
 */
public class CreditorDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.payments.CreditorDataType
{
    private static final long serialVersionUID = 1L;
    
    public CreditorDataTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CREDITORNAME$0 = 
        new javax.xml.namespace.QName("", "CreditorName");
    private static final javax.xml.namespace.QName FIDATA$2 = 
        new javax.xml.namespace.QName("", "FIData");
    private static final javax.xml.namespace.QName CARDINFO$4 = 
        new javax.xml.namespace.QName("", "CardInfo");
    private static final javax.xml.namespace.QName ACCTINFO$6 = 
        new javax.xml.namespace.QName("", "AcctInfo");
    
    
    /**
     * Gets the "CreditorName" element
     */
    public java.lang.String getCreditorName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITORNAME$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CreditorName" element
     */
    public org.apache.xmlbeans.XmlString xgetCreditorName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CREDITORNAME$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "CreditorName" element
     */
    public boolean isSetCreditorName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITORNAME$0) != 0;
        }
    }
    
    /**
     * Sets the "CreditorName" element
     */
    public void setCreditorName(java.lang.String creditorName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDITORNAME$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CREDITORNAME$0);
            }
            target.setStringValue(creditorName);
        }
    }
    
    /**
     * Sets (as xml) the "CreditorName" element
     */
    public void xsetCreditorName(org.apache.xmlbeans.XmlString creditorName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CREDITORNAME$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CREDITORNAME$0);
            }
            target.set(creditorName);
        }
    }
    
    /**
     * Unsets the "CreditorName" element
     */
    public void unsetCreditorName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITORNAME$0, 0);
        }
    }
    
    /**
     * Gets the "FIData" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.remittances.FIDataType getFIData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.remittances.FIDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.remittances.FIDataType)get_store().find_element_user(FIDATA$2, 0);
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
            return get_store().count_elements(FIDATA$2) != 0;
        }
    }
    
    /**
     * Sets the "FIData" element
     */
    public void setFIData(com.cibeg.www.esb.financial.objects.v7_0.remittances.FIDataType fiData)
    {
        generatedSetterHelperImpl(fiData, FIDATA$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.objects.v7_0.remittances.FIDataType)get_store().add_element_user(FIDATA$2);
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
            get_store().remove_element(FIDATA$2, 0);
        }
    }
    
    /**
     * Gets the "CardInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.CardInfoType getCardInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.CardInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.CardInfoType)get_store().find_element_user(CARDINFO$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CardInfo" element
     */
    public boolean isSetCardInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDINFO$4) != 0;
        }
    }
    
    /**
     * Sets the "CardInfo" element
     */
    public void setCardInfo(com.cibeg.www.esb.financial.objects.v7_0.payments.CardInfoType cardInfo)
    {
        generatedSetterHelperImpl(cardInfo, CARDINFO$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CardInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.CardInfoType addNewCardInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.CardInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.CardInfoType)get_store().add_element_user(CARDINFO$4);
            return target;
        }
    }
    
    /**
     * Unsets the "CardInfo" element
     */
    public void unsetCardInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDINFO$4, 0);
        }
    }
    
    /**
     * Gets the "AcctInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.PmtAcctInfoType getAcctInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.PmtAcctInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.PmtAcctInfoType)get_store().find_element_user(ACCTINFO$6, 0);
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
            return get_store().count_elements(ACCTINFO$6) != 0;
        }
    }
    
    /**
     * Sets the "AcctInfo" element
     */
    public void setAcctInfo(com.cibeg.www.esb.financial.objects.v7_0.payments.PmtAcctInfoType acctInfo)
    {
        generatedSetterHelperImpl(acctInfo, ACCTINFO$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AcctInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.PmtAcctInfoType addNewAcctInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.PmtAcctInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.PmtAcctInfoType)get_store().add_element_user(ACCTINFO$6);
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
            get_store().remove_element(ACCTINFO$6, 0);
        }
    }
}
