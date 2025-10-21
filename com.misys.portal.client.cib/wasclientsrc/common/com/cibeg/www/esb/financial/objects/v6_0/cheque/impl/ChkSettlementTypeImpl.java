/*
 * XML Type:  ChkSettlementType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cheque
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkSettlementType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cheque.impl;
/**
 * An XML ChkSettlementType(@http://www.cibeg.com/esb/financial/objects/v6.0/cheque).
 *
 * This is a complex type.
 */
public class ChkSettlementTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkSettlementType
{
    private static final long serialVersionUID = 1L;
    
    public ChkSettlementTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SETTLEMENTTYPE$0 = 
        new javax.xml.namespace.QName("", "SettlementType");
    private static final javax.xml.namespace.QName MEMO$2 = 
        new javax.xml.namespace.QName("", "Memo");
    
    
    /**
     * Gets the "SettlementType" element
     */
    public java.lang.String getSettlementType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTLEMENTTYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SettlementType" element
     */
    public org.apache.xmlbeans.XmlString xgetSettlementType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SETTLEMENTTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "SettlementType" element
     */
    public boolean isSetSettlementType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SETTLEMENTTYPE$0) != 0;
        }
    }
    
    /**
     * Sets the "SettlementType" element
     */
    public void setSettlementType(java.lang.String settlementType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTLEMENTTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SETTLEMENTTYPE$0);
            }
            target.setStringValue(settlementType);
        }
    }
    
    /**
     * Sets (as xml) the "SettlementType" element
     */
    public void xsetSettlementType(org.apache.xmlbeans.XmlString settlementType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SETTLEMENTTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SETTLEMENTTYPE$0);
            }
            target.set(settlementType);
        }
    }
    
    /**
     * Unsets the "SettlementType" element
     */
    public void unsetSettlementType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SETTLEMENTTYPE$0, 0);
        }
    }
    
    /**
     * Gets the "Memo" element
     */
    public java.lang.String getMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Memo" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C255Type xgetMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().find_element_user(MEMO$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Memo" element
     */
    public boolean isSetMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MEMO$2) != 0;
        }
    }
    
    /**
     * Sets the "Memo" element
     */
    public void setMemo(java.lang.String memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMO$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMO$2);
            }
            target.setStringValue(memo);
        }
    }
    
    /**
     * Sets (as xml) the "Memo" element
     */
    public void xsetMemo(com.cibeg.www.esb.common.v6_0.simpletypes.C255Type memo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().find_element_user(MEMO$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C255Type)get_store().add_element_user(MEMO$2);
            }
            target.set(memo);
        }
    }
    
    /**
     * Unsets the "Memo" element
     */
    public void unsetMemo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MEMO$2, 0);
        }
    }
}
