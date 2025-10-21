/*
 * XML Type:  RemittanceAdviceRqType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/remittances
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.remittances.RemittanceAdviceRqType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.remittances.impl;
/**
 * An XML RemittanceAdviceRqType(@http://www.cibeg.com/esb/financial/objects/v5.5/remittances).
 *
 * This is a complex type.
 */
public class RemittanceAdviceRqTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.remittances.RemittanceAdviceRqType
{
    private static final long serialVersionUID = 1L;
    
    public RemittanceAdviceRqTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRANSFERID$0 = 
        new javax.xml.namespace.QName("", "TransferId");
    private static final javax.xml.namespace.QName TELLERREF$2 = 
        new javax.xml.namespace.QName("", "TellerRef");
    private static final javax.xml.namespace.QName ADVICETYPE$4 = 
        new javax.xml.namespace.QName("", "AdviceType");
    
    
    /**
     * Gets the "TransferId" element
     */
    public java.lang.String getTransferId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TransferId" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetTransferId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(TRANSFERID$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "TransferId" element
     */
    public boolean isSetTransferId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRANSFERID$0) != 0;
        }
    }
    
    /**
     * Sets the "TransferId" element
     */
    public void setTransferId(java.lang.String transferId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRANSFERID$0);
            }
            target.setStringValue(transferId);
        }
    }
    
    /**
     * Sets (as xml) the "TransferId" element
     */
    public void xsetTransferId(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type transferId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(TRANSFERID$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(TRANSFERID$0);
            }
            target.set(transferId);
        }
    }
    
    /**
     * Unsets the "TransferId" element
     */
    public void unsetTransferId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRANSFERID$0, 0);
        }
    }
    
    /**
     * Gets the "TellerRef" element
     */
    public java.lang.String getTellerRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TELLERREF$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TellerRef" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetTellerRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(TELLERREF$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "TellerRef" element
     */
    public boolean isSetTellerRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TELLERREF$2) != 0;
        }
    }
    
    /**
     * Sets the "TellerRef" element
     */
    public void setTellerRef(java.lang.String tellerRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TELLERREF$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TELLERREF$2);
            }
            target.setStringValue(tellerRef);
        }
    }
    
    /**
     * Sets (as xml) the "TellerRef" element
     */
    public void xsetTellerRef(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type tellerRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(TELLERREF$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(TELLERREF$2);
            }
            target.set(tellerRef);
        }
    }
    
    /**
     * Unsets the "TellerRef" element
     */
    public void unsetTellerRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TELLERREF$2, 0);
        }
    }
    
    /**
     * Gets the "AdviceType" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.TransferAdviceTypeEnum.Enum getAdviceType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADVICETYPE$4, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v5_5.enums.TransferAdviceTypeEnum.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "AdviceType" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.TransferAdviceTypeEnum xgetAdviceType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.TransferAdviceTypeEnum target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.TransferAdviceTypeEnum)get_store().find_element_user(ADVICETYPE$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AdviceType" element
     */
    public void setAdviceType(com.cibeg.www.esb.common.v5_5.enums.TransferAdviceTypeEnum.Enum adviceType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADVICETYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADVICETYPE$4);
            }
            target.setEnumValue(adviceType);
        }
    }
    
    /**
     * Sets (as xml) the "AdviceType" element
     */
    public void xsetAdviceType(com.cibeg.www.esb.common.v5_5.enums.TransferAdviceTypeEnum adviceType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.TransferAdviceTypeEnum target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.TransferAdviceTypeEnum)get_store().find_element_user(ADVICETYPE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.TransferAdviceTypeEnum)get_store().add_element_user(ADVICETYPE$4);
            }
            target.set(adviceType);
        }
    }
}
