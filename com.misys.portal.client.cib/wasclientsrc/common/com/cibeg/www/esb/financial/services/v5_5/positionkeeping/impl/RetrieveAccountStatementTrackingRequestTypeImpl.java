/*
 * XML Type:  RetrieveAccountStatementTrackingRequestType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * An XML RetrieveAccountStatementTrackingRequestType(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping).
 *
 * This is a complex type.
 */
public class RetrieveAccountStatementTrackingRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveAccountStatementTrackingRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTNUM$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/commontypes", "AcctNum");
    private static final javax.xml.namespace.QName FROMDT$2 = 
        new javax.xml.namespace.QName("", "FromDt");
    private static final javax.xml.namespace.QName TODT$4 = 
        new javax.xml.namespace.QName("", "ToDt");
    private static final javax.xml.namespace.QName ISONLINEMODE$6 = 
        new javax.xml.namespace.QName("", "IsOnlineMode");
    private static final javax.xml.namespace.QName RECCTRLIN$8 = 
        new javax.xml.namespace.QName("", "RecCtrlIn");
    private static final javax.xml.namespace.QName STATEMENTNUM$10 = 
        new javax.xml.namespace.QName("", "StatementNum");
    
    
    /**
     * Gets the "AcctNum" element
     */
    public java.lang.String getAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctNum" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AcctNum" element
     */
    public void setAcctNum(java.lang.String acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTNUM$0);
            }
            target.setStringValue(acctNum);
        }
    }
    
    /**
     * Sets (as xml) the "AcctNum" element
     */
    public void xsetAcctNum(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(ACCTNUM$0);
            }
            target.set(acctNum);
        }
    }
    
    /**
     * Gets the "FromDt" element
     */
    public java.util.Calendar getFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FROMDT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "FromDt" element
     */
    public org.apache.xmlbeans.XmlDate xgetFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDate target = null;
            target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(FROMDT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "FromDt" element
     */
    public boolean isSetFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FROMDT$2) != 0;
        }
    }
    
    /**
     * Sets the "FromDt" element
     */
    public void setFromDt(java.util.Calendar fromDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FROMDT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FROMDT$2);
            }
            target.setCalendarValue(fromDt);
        }
    }
    
    /**
     * Sets (as xml) the "FromDt" element
     */
    public void xsetFromDt(org.apache.xmlbeans.XmlDate fromDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDate target = null;
            target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(FROMDT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDate)get_store().add_element_user(FROMDT$2);
            }
            target.set(fromDt);
        }
    }
    
    /**
     * Unsets the "FromDt" element
     */
    public void unsetFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FROMDT$2, 0);
        }
    }
    
    /**
     * Gets the "ToDt" element
     */
    public java.util.Calendar getToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TODT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ToDt" element
     */
    public org.apache.xmlbeans.XmlDate xgetToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDate target = null;
            target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(TODT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "ToDt" element
     */
    public boolean isSetToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TODT$4) != 0;
        }
    }
    
    /**
     * Sets the "ToDt" element
     */
    public void setToDt(java.util.Calendar toDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TODT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TODT$4);
            }
            target.setCalendarValue(toDt);
        }
    }
    
    /**
     * Sets (as xml) the "ToDt" element
     */
    public void xsetToDt(org.apache.xmlbeans.XmlDate toDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDate target = null;
            target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(TODT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDate)get_store().add_element_user(TODT$4);
            }
            target.set(toDt);
        }
    }
    
    /**
     * Unsets the "ToDt" element
     */
    public void unsetToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TODT$4, 0);
        }
    }
    
    /**
     * Gets the "IsOnlineMode" element
     */
    public boolean getIsOnlineMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISONLINEMODE$6, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "IsOnlineMode" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetIsOnlineMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ISONLINEMODE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "IsOnlineMode" element
     */
    public boolean isSetIsOnlineMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISONLINEMODE$6) != 0;
        }
    }
    
    /**
     * Sets the "IsOnlineMode" element
     */
    public void setIsOnlineMode(boolean isOnlineMode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISONLINEMODE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISONLINEMODE$6);
            }
            target.setBooleanValue(isOnlineMode);
        }
    }
    
    /**
     * Sets (as xml) the "IsOnlineMode" element
     */
    public void xsetIsOnlineMode(org.apache.xmlbeans.XmlBoolean isOnlineMode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ISONLINEMODE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(ISONLINEMODE$6);
            }
            target.set(isOnlineMode);
        }
    }
    
    /**
     * Unsets the "IsOnlineMode" element
     */
    public void unsetIsOnlineMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISONLINEMODE$6, 0);
        }
    }
    
    /**
     * Gets the "RecCtrlIn" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.RecCtrlInType getRecCtrlIn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.RecCtrlInType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.RecCtrlInType)get_store().find_element_user(RECCTRLIN$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RecCtrlIn" element
     */
    public boolean isSetRecCtrlIn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RECCTRLIN$8) != 0;
        }
    }
    
    /**
     * Sets the "RecCtrlIn" element
     */
    public void setRecCtrlIn(com.cibeg.www.esb.financial.objects.v5_5.commontypes.RecCtrlInType recCtrlIn)
    {
        generatedSetterHelperImpl(recCtrlIn, RECCTRLIN$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RecCtrlIn" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.RecCtrlInType addNewRecCtrlIn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.RecCtrlInType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.RecCtrlInType)get_store().add_element_user(RECCTRLIN$8);
            return target;
        }
    }
    
    /**
     * Unsets the "RecCtrlIn" element
     */
    public void unsetRecCtrlIn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RECCTRLIN$8, 0);
        }
    }
    
    /**
     * Gets the "StatementNum" element
     */
    public java.lang.String getStatementNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATEMENTNUM$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StatementNum" element
     */
    public org.apache.xmlbeans.XmlString xgetStatementNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STATEMENTNUM$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "StatementNum" element
     */
    public boolean isSetStatementNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATEMENTNUM$10) != 0;
        }
    }
    
    /**
     * Sets the "StatementNum" element
     */
    public void setStatementNum(java.lang.String statementNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATEMENTNUM$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STATEMENTNUM$10);
            }
            target.setStringValue(statementNum);
        }
    }
    
    /**
     * Sets (as xml) the "StatementNum" element
     */
    public void xsetStatementNum(org.apache.xmlbeans.XmlString statementNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STATEMENTNUM$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(STATEMENTNUM$10);
            }
            target.set(statementNum);
        }
    }
    
    /**
     * Unsets the "StatementNum" element
     */
    public void unsetStatementNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATEMENTNUM$10, 0);
        }
    }
}
