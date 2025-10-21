/*
 * XML Type:  PmtCreditDetailType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/paymentObject
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtCreditDetailType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.paymentobject.impl;
/**
 * An XML PmtCreditDetailType(@http://www.cibeg.com/esb/financial/objects/v2.0/paymentObject).
 *
 * This is a complex type.
 */
public class PmtCreditDetailTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtCreditDetailType
{
    
    public PmtCreditDetailTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PMTREFIDENT$0 = 
        new javax.xml.namespace.QName("", "PmtRefIdent");
    private static final javax.xml.namespace.QName TOACCOUNTKEYS$2 = 
        new javax.xml.namespace.QName("", "ToAccountKeys");
    private static final javax.xml.namespace.QName DEBTORCURAMT$4 = 
        new javax.xml.namespace.QName("", "DebtorCurAmt");
    private static final javax.xml.namespace.QName CREDITORCURAMT$6 = 
        new javax.xml.namespace.QName("", "CreditorCurAmt");
    private static final javax.xml.namespace.QName DEBTORDATA$8 = 
        new javax.xml.namespace.QName("", "DebtorData");
    
    
    /**
     * Gets the "PmtRefIdent" element
     */
    public java.lang.String getPmtRefIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMTREFIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PmtRefIdent" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetPmtRefIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(PMTREFIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PmtRefIdent" element
     */
    public void setPmtRefIdent(java.lang.String pmtRefIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PMTREFIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PMTREFIDENT$0);
            }
            target.setStringValue(pmtRefIdent);
        }
    }
    
    /**
     * Sets (as xml) the "PmtRefIdent" element
     */
    public void xsetPmtRefIdent(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type pmtRefIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(PMTREFIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().add_element_user(PMTREFIDENT$0);
            }
            target.set(pmtRefIdent);
        }
    }
    
    /**
     * Gets the "ToAccountKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.paymentobject.AccountKeysType getToAccountKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.paymentobject.AccountKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.AccountKeysType)get_store().find_element_user(TOACCOUNTKEYS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ToAccountKeys" element
     */
    public void setToAccountKeys(com.cibeg.www.esb.financial.objects.v2_0.paymentobject.AccountKeysType toAccountKeys)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.paymentobject.AccountKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.AccountKeysType)get_store().find_element_user(TOACCOUNTKEYS$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.AccountKeysType)get_store().add_element_user(TOACCOUNTKEYS$2);
            }
            target.set(toAccountKeys);
        }
    }
    
    /**
     * Appends and returns a new empty "ToAccountKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.paymentobject.AccountKeysType addNewToAccountKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.paymentobject.AccountKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.AccountKeysType)get_store().add_element_user(TOACCOUNTKEYS$2);
            return target;
        }
    }
    
    /**
     * Gets the "DebtorCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType getDebtorCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(DEBTORCURAMT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "DebtorCurAmt" element
     */
    public boolean isSetDebtorCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DEBTORCURAMT$4) != 0;
        }
    }
    
    /**
     * Sets the "DebtorCurAmt" element
     */
    public void setDebtorCurAmt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType debtorCurAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(DEBTORCURAMT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(DEBTORCURAMT$4);
            }
            target.set(debtorCurAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "DebtorCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType addNewDebtorCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(DEBTORCURAMT$4);
            return target;
        }
    }
    
    /**
     * Unsets the "DebtorCurAmt" element
     */
    public void unsetDebtorCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DEBTORCURAMT$4, 0);
        }
    }
    
    /**
     * Gets the "CreditorCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType getCreditorCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(CREDITORCURAMT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CreditorCurAmt" element
     */
    public boolean isSetCreditorCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITORCURAMT$6) != 0;
        }
    }
    
    /**
     * Sets the "CreditorCurAmt" element
     */
    public void setCreditorCurAmt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType creditorCurAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(CREDITORCURAMT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(CREDITORCURAMT$6);
            }
            target.set(creditorCurAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "CreditorCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType addNewCreditorCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(CREDITORCURAMT$6);
            return target;
        }
    }
    
    /**
     * Unsets the "CreditorCurAmt" element
     */
    public void unsetCreditorCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITORCURAMT$6, 0);
        }
    }
    
    /**
     * Gets the "DebtorData" element
     */
    public org.apache.xmlbeans.XmlObject getDebtorData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlObject target = null;
            target = (org.apache.xmlbeans.XmlObject)get_store().find_element_user(DEBTORDATA$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "DebtorData" element
     */
    public void setDebtorData(org.apache.xmlbeans.XmlObject debtorData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlObject target = null;
            target = (org.apache.xmlbeans.XmlObject)get_store().find_element_user(DEBTORDATA$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlObject)get_store().add_element_user(DEBTORDATA$8);
            }
            target.set(debtorData);
        }
    }
    
    /**
     * Appends and returns a new empty "DebtorData" element
     */
    public org.apache.xmlbeans.XmlObject addNewDebtorData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlObject target = null;
            target = (org.apache.xmlbeans.XmlObject)get_store().add_element_user(DEBTORDATA$8);
            return target;
        }
    }
}
