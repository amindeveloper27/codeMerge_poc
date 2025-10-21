/*
 * XML Type:  AccountStatusType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountStatusType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.commontypes.impl;
/**
 * An XML AccountStatusType(@http://www.cibeg.com/esb/financial/objects/v5.5/commontypes).
 *
 * This is a complex type.
 */
public class AccountStatusTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountStatusType
{
    private static final long serialVersionUID = 1L;
    
    public AccountStatusTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTSTATUSCODE$0 = 
        new javax.xml.namespace.QName("", "AcctStatusCode");
    private static final javax.xml.namespace.QName STATUSDESC$2 = 
        new javax.xml.namespace.QName("", "StatusDesc");
    private static final javax.xml.namespace.QName EFFDT$4 = 
        new javax.xml.namespace.QName("", "EffDt");
    
    
    /**
     * Gets the "AcctStatusCode" element
     */
    public java.lang.String getAcctStatusCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTSTATUSCODE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctStatusCode" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.AccountStatusOpenEnumType xgetAcctStatusCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.AccountStatusOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.AccountStatusOpenEnumType)get_store().find_element_user(ACCTSTATUSCODE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AcctStatusCode" element
     */
    public void setAcctStatusCode(java.lang.String acctStatusCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTSTATUSCODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTSTATUSCODE$0);
            }
            target.setStringValue(acctStatusCode);
        }
    }
    
    /**
     * Sets (as xml) the "AcctStatusCode" element
     */
    public void xsetAcctStatusCode(com.cibeg.www.esb.common.v5_5.enums.AccountStatusOpenEnumType acctStatusCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.AccountStatusOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.AccountStatusOpenEnumType)get_store().find_element_user(ACCTSTATUSCODE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.AccountStatusOpenEnumType)get_store().add_element_user(ACCTSTATUSCODE$0);
            }
            target.set(acctStatusCode);
        }
    }
    
    /**
     * Gets the "StatusDesc" element
     */
    public java.lang.String getStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSDESC$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StatusDesc" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type xgetStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type)get_store().find_element_user(STATUSDESC$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "StatusDesc" element
     */
    public boolean isSetStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATUSDESC$2) != 0;
        }
    }
    
    /**
     * Sets the "StatusDesc" element
     */
    public void setStatusDesc(java.lang.String statusDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSDESC$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STATUSDESC$2);
            }
            target.setStringValue(statusDesc);
        }
    }
    
    /**
     * Sets (as xml) the "StatusDesc" element
     */
    public void xsetStatusDesc(com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type statusDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type)get_store().find_element_user(STATUSDESC$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type)get_store().add_element_user(STATUSDESC$2);
            }
            target.set(statusDesc);
        }
    }
    
    /**
     * Unsets the "StatusDesc" element
     */
    public void unsetStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATUSDESC$2, 0);
        }
    }
    
    /**
     * Gets the "EffDt" element
     */
    public java.util.Calendar getEffDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EFFDT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "EffDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateTimeType xgetEffDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateTimeType)get_store().find_element_user(EFFDT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "EffDt" element
     */
    public boolean isSetEffDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EFFDT$4) != 0;
        }
    }
    
    /**
     * Sets the "EffDt" element
     */
    public void setEffDt(java.util.Calendar effDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EFFDT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EFFDT$4);
            }
            target.setCalendarValue(effDt);
        }
    }
    
    /**
     * Sets (as xml) the "EffDt" element
     */
    public void xsetEffDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateTimeType effDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateTimeType)get_store().find_element_user(EFFDT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateTimeType)get_store().add_element_user(EFFDT$4);
            }
            target.set(effDt);
        }
    }
    
    /**
     * Unsets the "EffDt" element
     */
    public void unsetEffDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EFFDT$4, 0);
        }
    }
}
