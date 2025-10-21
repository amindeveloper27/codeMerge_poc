/*
 * XML Type:  RetrieveAccountStatementTrackingResponseType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * An XML RetrieveAccountStatementTrackingResponseType(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping).
 *
 * This is a complex type.
 */
public class RetrieveAccountStatementTrackingResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingResponseType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveAccountStatementTrackingResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RECCTRLOUT$0 = 
        new javax.xml.namespace.QName("", "RecCtrlOut");
    private static final javax.xml.namespace.QName ACCTSTMTLIST$2 = 
        new javax.xml.namespace.QName("", "AcctStmtList");
    private static final javax.xml.namespace.QName ACCTSTMTDETAILS$4 = 
        new javax.xml.namespace.QName("", "AcctStmtDetails");
    
    
    /**
     * Gets the "RecCtrlOut" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.RecCtrlOutType getRecCtrlOut()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.RecCtrlOutType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.RecCtrlOutType)get_store().find_element_user(RECCTRLOUT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RecCtrlOut" element
     */
    public boolean isSetRecCtrlOut()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RECCTRLOUT$0) != 0;
        }
    }
    
    /**
     * Sets the "RecCtrlOut" element
     */
    public void setRecCtrlOut(com.cibeg.www.esb.financial.objects.v5_5.commontypes.RecCtrlOutType recCtrlOut)
    {
        generatedSetterHelperImpl(recCtrlOut, RECCTRLOUT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RecCtrlOut" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.RecCtrlOutType addNewRecCtrlOut()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.RecCtrlOutType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.RecCtrlOutType)get_store().add_element_user(RECCTRLOUT$0);
            return target;
        }
    }
    
    /**
     * Unsets the "RecCtrlOut" element
     */
    public void unsetRecCtrlOut()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RECCTRLOUT$0, 0);
        }
    }
    
    /**
     * Gets the "AcctStmtList" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtListType getAcctStmtList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtListType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtListType)get_store().find_element_user(ACCTSTMTLIST$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AcctStmtList" element
     */
    public boolean isSetAcctStmtList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTSTMTLIST$2) != 0;
        }
    }
    
    /**
     * Sets the "AcctStmtList" element
     */
    public void setAcctStmtList(com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtListType acctStmtList)
    {
        generatedSetterHelperImpl(acctStmtList, ACCTSTMTLIST$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AcctStmtList" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtListType addNewAcctStmtList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtListType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtListType)get_store().add_element_user(ACCTSTMTLIST$2);
            return target;
        }
    }
    
    /**
     * Unsets the "AcctStmtList" element
     */
    public void unsetAcctStmtList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTSTMTLIST$2, 0);
        }
    }
    
    /**
     * Gets the "AcctStmtDetails" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType getAcctStmtDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType)get_store().find_element_user(ACCTSTMTDETAILS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AcctStmtDetails" element
     */
    public boolean isSetAcctStmtDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTSTMTDETAILS$4) != 0;
        }
    }
    
    /**
     * Sets the "AcctStmtDetails" element
     */
    public void setAcctStmtDetails(com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType acctStmtDetails)
    {
        generatedSetterHelperImpl(acctStmtDetails, ACCTSTMTDETAILS$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AcctStmtDetails" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType addNewAcctStmtDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType)get_store().add_element_user(ACCTSTMTDETAILS$4);
            return target;
        }
    }
    
    /**
     * Unsets the "AcctStmtDetails" element
     */
    public void unsetAcctStmtDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTSTMTDETAILS$4, 0);
        }
    }
}
