/*
 * XML Type:  NetworkTrnDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/transactions
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.transactions.NetworkTrnDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.transactions.impl;
/**
 * An XML NetworkTrnDataType(@http://www.cibeg.com/esb/financial/objects/v6.0/transactions).
 *
 * This is a complex type.
 */
public class NetworkTrnDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.transactions.NetworkTrnDataType
{
    private static final long serialVersionUID = 1L;
    
    public NetworkTrnDataTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TERMINALIDENT$0 = 
        new javax.xml.namespace.QName("", "TerminalIdent");
    private static final javax.xml.namespace.QName TERMINALNO$2 = 
        new javax.xml.namespace.QName("", "TerminalNo");
    private static final javax.xml.namespace.QName TERMINALTYPE$4 = 
        new javax.xml.namespace.QName("", "TerminalType");
    private static final javax.xml.namespace.QName ORIGINATORNAME$6 = 
        new javax.xml.namespace.QName("", "OriginatorName");
    private static final javax.xml.namespace.QName NETWORKREFIDENT$8 = 
        new javax.xml.namespace.QName("", "NetworkRefIdent");
    private static final javax.xml.namespace.QName MERCHNUM$10 = 
        new javax.xml.namespace.QName("", "MerchNum");
    private static final javax.xml.namespace.QName MCC$12 = 
        new javax.xml.namespace.QName("", "MCC");
    
    
    /**
     * Gets the "TerminalIdent" element
     */
    public java.lang.String getTerminalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TERMINALIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TerminalIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetTerminalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(TERMINALIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "TerminalIdent" element
     */
    public boolean isSetTerminalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TERMINALIDENT$0) != 0;
        }
    }
    
    /**
     * Sets the "TerminalIdent" element
     */
    public void setTerminalIdent(java.lang.String terminalIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TERMINALIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TERMINALIDENT$0);
            }
            target.setStringValue(terminalIdent);
        }
    }
    
    /**
     * Sets (as xml) the "TerminalIdent" element
     */
    public void xsetTerminalIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type terminalIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(TERMINALIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(TERMINALIDENT$0);
            }
            target.set(terminalIdent);
        }
    }
    
    /**
     * Unsets the "TerminalIdent" element
     */
    public void unsetTerminalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TERMINALIDENT$0, 0);
        }
    }
    
    /**
     * Gets the "TerminalNo" element
     */
    public java.lang.String getTerminalNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TERMINALNO$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TerminalNo" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetTerminalNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(TERMINALNO$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "TerminalNo" element
     */
    public boolean isSetTerminalNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TERMINALNO$2) != 0;
        }
    }
    
    /**
     * Sets the "TerminalNo" element
     */
    public void setTerminalNo(java.lang.String terminalNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TERMINALNO$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TERMINALNO$2);
            }
            target.setStringValue(terminalNo);
        }
    }
    
    /**
     * Sets (as xml) the "TerminalNo" element
     */
    public void xsetTerminalNo(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type terminalNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(TERMINALNO$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(TERMINALNO$2);
            }
            target.set(terminalNo);
        }
    }
    
    /**
     * Unsets the "TerminalNo" element
     */
    public void unsetTerminalNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TERMINALNO$2, 0);
        }
    }
    
    /**
     * Gets the "TerminalType" element
     */
    public java.lang.String getTerminalType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TERMINALTYPE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TerminalType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.TerminalTypeOpenEnumType xgetTerminalType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.TerminalTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.TerminalTypeOpenEnumType)get_store().find_element_user(TERMINALTYPE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "TerminalType" element
     */
    public boolean isSetTerminalType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TERMINALTYPE$4) != 0;
        }
    }
    
    /**
     * Sets the "TerminalType" element
     */
    public void setTerminalType(java.lang.String terminalType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TERMINALTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TERMINALTYPE$4);
            }
            target.setStringValue(terminalType);
        }
    }
    
    /**
     * Sets (as xml) the "TerminalType" element
     */
    public void xsetTerminalType(com.cibeg.www.esb.common.v6_0.enums.TerminalTypeOpenEnumType terminalType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.TerminalTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.TerminalTypeOpenEnumType)get_store().find_element_user(TERMINALTYPE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.TerminalTypeOpenEnumType)get_store().add_element_user(TERMINALTYPE$4);
            }
            target.set(terminalType);
        }
    }
    
    /**
     * Unsets the "TerminalType" element
     */
    public void unsetTerminalType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TERMINALTYPE$4, 0);
        }
    }
    
    /**
     * Gets the "OriginatorName" element
     */
    public java.lang.String getOriginatorName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORIGINATORNAME$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OriginatorName" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type xgetOriginatorName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(ORIGINATORNAME$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "OriginatorName" element
     */
    public boolean isSetOriginatorName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORIGINATORNAME$6) != 0;
        }
    }
    
    /**
     * Sets the "OriginatorName" element
     */
    public void setOriginatorName(java.lang.String originatorName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORIGINATORNAME$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORIGINATORNAME$6);
            }
            target.setStringValue(originatorName);
        }
    }
    
    /**
     * Sets (as xml) the "OriginatorName" element
     */
    public void xsetOriginatorName(com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type originatorName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(ORIGINATORNAME$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().add_element_user(ORIGINATORNAME$6);
            }
            target.set(originatorName);
        }
    }
    
    /**
     * Unsets the "OriginatorName" element
     */
    public void unsetOriginatorName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORIGINATORNAME$6, 0);
        }
    }
    
    /**
     * Gets the "NetworkRefIdent" element
     */
    public java.lang.String getNetworkRefIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NETWORKREFIDENT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "NetworkRefIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetNetworkRefIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(NETWORKREFIDENT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "NetworkRefIdent" element
     */
    public boolean isSetNetworkRefIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NETWORKREFIDENT$8) != 0;
        }
    }
    
    /**
     * Sets the "NetworkRefIdent" element
     */
    public void setNetworkRefIdent(java.lang.String networkRefIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NETWORKREFIDENT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NETWORKREFIDENT$8);
            }
            target.setStringValue(networkRefIdent);
        }
    }
    
    /**
     * Sets (as xml) the "NetworkRefIdent" element
     */
    public void xsetNetworkRefIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type networkRefIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(NETWORKREFIDENT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(NETWORKREFIDENT$8);
            }
            target.set(networkRefIdent);
        }
    }
    
    /**
     * Unsets the "NetworkRefIdent" element
     */
    public void unsetNetworkRefIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NETWORKREFIDENT$8, 0);
        }
    }
    
    /**
     * Gets the "MerchNum" element
     */
    public java.lang.String getMerchNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MERCHNUM$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MerchNum" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type xgetMerchNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(MERCHNUM$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "MerchNum" element
     */
    public boolean isSetMerchNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MERCHNUM$10) != 0;
        }
    }
    
    /**
     * Sets the "MerchNum" element
     */
    public void setMerchNum(java.lang.String merchNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MERCHNUM$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MERCHNUM$10);
            }
            target.setStringValue(merchNum);
        }
    }
    
    /**
     * Sets (as xml) the "MerchNum" element
     */
    public void xsetMerchNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type merchNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(MERCHNUM$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().add_element_user(MERCHNUM$10);
            }
            target.set(merchNum);
        }
    }
    
    /**
     * Unsets the "MerchNum" element
     */
    public void unsetMerchNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MERCHNUM$10, 0);
        }
    }
    
    /**
     * Gets the "MCC" element
     */
    public java.lang.String getMCC()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MCC$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MCC" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C4Type xgetMCC()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C4Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C4Type)get_store().find_element_user(MCC$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "MCC" element
     */
    public boolean isSetMCC()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MCC$12) != 0;
        }
    }
    
    /**
     * Sets the "MCC" element
     */
    public void setMCC(java.lang.String mcc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MCC$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MCC$12);
            }
            target.setStringValue(mcc);
        }
    }
    
    /**
     * Sets (as xml) the "MCC" element
     */
    public void xsetMCC(com.cibeg.www.esb.common.v6_0.simpletypes.C4Type mcc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C4Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C4Type)get_store().find_element_user(MCC$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C4Type)get_store().add_element_user(MCC$12);
            }
            target.set(mcc);
        }
    }
    
    /**
     * Unsets the "MCC" element
     */
    public void unsetMCC()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MCC$12, 0);
        }
    }
}
