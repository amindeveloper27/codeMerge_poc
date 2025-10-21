/*
 * XML Type:  TerminateCurrentAccountFulfillmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.account.impl;
/**
 * An XML TerminateCurrentAccountFulfillmentRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/Account).
 *
 * This is a complex type.
 */
public class TerminateCurrentAccountFulfillmentRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType
{
    private static final long serialVersionUID = 1L;
    
    public TerminateCurrentAccountFulfillmentRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTNUM$0 = 
        new javax.xml.namespace.QName("", "AcctNum");
    private static final javax.xml.namespace.QName CLOSUREDT$2 = 
        new javax.xml.namespace.QName("", "ClosureDt");
    private static final javax.xml.namespace.QName STLMTACCT$4 = 
        new javax.xml.namespace.QName("", "StlmtAcct");
    private static final javax.xml.namespace.QName CHARGE$6 = 
        new javax.xml.namespace.QName("", "Charge");
    private static final javax.xml.namespace.QName CLOSEONLINEIND$8 = 
        new javax.xml.namespace.QName("", "CloseOnlineInd");
    private static final javax.xml.namespace.QName CLOSEMODE$10 = 
        new javax.xml.namespace.QName("", "CloseMode");
    private static final javax.xml.namespace.QName TRANSFERBALALLOWIND$12 = 
        new javax.xml.namespace.QName("", "TransferBalAllowInd");
    private static final javax.xml.namespace.QName CONTROLS$14 = 
        new javax.xml.namespace.QName("", "Controls");
    private static final javax.xml.namespace.QName EXTREF$16 = 
        new javax.xml.namespace.QName("", "ExtRef");
    
    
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
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType xgetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().find_element_user(ACCTNUM$0, 0);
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
    public void xsetAcctNum(com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().add_element_user(ACCTNUM$0);
            }
            target.set(acctNum);
        }
    }
    
    /**
     * Gets the "ClosureDt" element
     */
    public java.util.Calendar getClosureDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSUREDT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ClosureDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetClosureDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(CLOSUREDT$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ClosureDt" element
     */
    public void setClosureDt(java.util.Calendar closureDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSUREDT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLOSUREDT$2);
            }
            target.setCalendarValue(closureDt);
        }
    }
    
    /**
     * Sets (as xml) the "ClosureDt" element
     */
    public void xsetClosureDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType closureDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(CLOSUREDT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(CLOSUREDT$2);
            }
            target.set(closureDt);
        }
    }
    
    /**
     * Gets the "StlmtAcct" element
     */
    public java.lang.String getStlmtAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STLMTACCT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StlmtAcct" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType xgetStlmtAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().find_element_user(STLMTACCT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "StlmtAcct" element
     */
    public boolean isSetStlmtAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STLMTACCT$4) != 0;
        }
    }
    
    /**
     * Sets the "StlmtAcct" element
     */
    public void setStlmtAcct(java.lang.String stlmtAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STLMTACCT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STLMTACCT$4);
            }
            target.setStringValue(stlmtAcct);
        }
    }
    
    /**
     * Sets (as xml) the "StlmtAcct" element
     */
    public void xsetStlmtAcct(com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType stlmtAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().find_element_user(STLMTACCT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().add_element_user(STLMTACCT$4);
            }
            target.set(stlmtAcct);
        }
    }
    
    /**
     * Unsets the "StlmtAcct" element
     */
    public void unsetStlmtAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STLMTACCT$4, 0);
        }
    }
    
    /**
     * Gets the "Charge" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType getCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType)get_store().find_element_user(CHARGE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Charge" element
     */
    public boolean isSetCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGE$6) != 0;
        }
    }
    
    /**
     * Sets the "Charge" element
     */
    public void setCharge(com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType charge)
    {
        generatedSetterHelperImpl(charge, CHARGE$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Charge" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType addNewCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType)get_store().add_element_user(CHARGE$6);
            return target;
        }
    }
    
    /**
     * Unsets the "Charge" element
     */
    public void unsetCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGE$6, 0);
        }
    }
    
    /**
     * Gets the "CloseOnlineInd" element
     */
    public boolean getCloseOnlineInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSEONLINEIND$8, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "CloseOnlineInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetCloseOnlineInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CLOSEONLINEIND$8, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CloseOnlineInd" element
     */
    public void setCloseOnlineInd(boolean closeOnlineInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSEONLINEIND$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLOSEONLINEIND$8);
            }
            target.setBooleanValue(closeOnlineInd);
        }
    }
    
    /**
     * Sets (as xml) the "CloseOnlineInd" element
     */
    public void xsetCloseOnlineInd(org.apache.xmlbeans.XmlBoolean closeOnlineInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CLOSEONLINEIND$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(CLOSEONLINEIND$8);
            }
            target.set(closeOnlineInd);
        }
    }
    
    /**
     * Gets the "CloseMode" element
     */
    public java.lang.String getCloseMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSEMODE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CloseMode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type xgetCloseMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type)get_store().find_element_user(CLOSEMODE$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "CloseMode" element
     */
    public boolean isSetCloseMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLOSEMODE$10) != 0;
        }
    }
    
    /**
     * Sets the "CloseMode" element
     */
    public void setCloseMode(java.lang.String closeMode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSEMODE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLOSEMODE$10);
            }
            target.setStringValue(closeMode);
        }
    }
    
    /**
     * Sets (as xml) the "CloseMode" element
     */
    public void xsetCloseMode(com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type closeMode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type)get_store().find_element_user(CLOSEMODE$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type)get_store().add_element_user(CLOSEMODE$10);
            }
            target.set(closeMode);
        }
    }
    
    /**
     * Unsets the "CloseMode" element
     */
    public void unsetCloseMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLOSEMODE$10, 0);
        }
    }
    
    /**
     * Gets the "TransferBalAllowInd" element
     */
    public boolean getTransferBalAllowInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERBALALLOWIND$12, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "TransferBalAllowInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetTransferBalAllowInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(TRANSFERBALALLOWIND$12, 0);
            return target;
        }
    }
    
    /**
     * Sets the "TransferBalAllowInd" element
     */
    public void setTransferBalAllowInd(boolean transferBalAllowInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERBALALLOWIND$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRANSFERBALALLOWIND$12);
            }
            target.setBooleanValue(transferBalAllowInd);
        }
    }
    
    /**
     * Sets (as xml) the "TransferBalAllowInd" element
     */
    public void xsetTransferBalAllowInd(org.apache.xmlbeans.XmlBoolean transferBalAllowInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(TRANSFERBALALLOWIND$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(TRANSFERBALALLOWIND$12);
            }
            target.set(transferBalAllowInd);
        }
    }
    
    /**
     * Gets the "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType getControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType)get_store().find_element_user(CONTROLS$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Controls" element
     */
    public boolean isSetControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONTROLS$14) != 0;
        }
    }
    
    /**
     * Sets the "Controls" element
     */
    public void setControls(com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType controls)
    {
        generatedSetterHelperImpl(controls, CONTROLS$14, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType addNewControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType)get_store().add_element_user(CONTROLS$14);
            return target;
        }
    }
    
    /**
     * Unsets the "Controls" element
     */
    public void unsetControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONTROLS$14, 0);
        }
    }
    
    /**
     * Gets the "ExtRef" element
     */
    public java.lang.String getExtRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXTREF$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ExtRef" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type xgetExtRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(EXTREF$16, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ExtRef" element
     */
    public void setExtRef(java.lang.String extRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXTREF$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXTREF$16);
            }
            target.setStringValue(extRef);
        }
    }
    
    /**
     * Sets (as xml) the "ExtRef" element
     */
    public void xsetExtRef(com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type extRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(EXTREF$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().add_element_user(EXTREF$16);
            }
            target.set(extRef);
        }
    }
}
