/*
 * XML Type:  UpdateCurrentAccountFulfillmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.account.UpdateCurrentAccountFulfillmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.account.impl;
/**
 * An XML UpdateCurrentAccountFulfillmentRequestType(@http://www.cibeg.com/esb/financial/objects/v7.0/Account).
 *
 * This is a complex type.
 */
public class UpdateCurrentAccountFulfillmentRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.account.UpdateCurrentAccountFulfillmentRequestType
{
    private static final long serialVersionUID = 1L;
    
    public UpdateCurrentAccountFulfillmentRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTINFO$0 = 
        new javax.xml.namespace.QName("", "AcctInfo");
    private static final javax.xml.namespace.QName EXTREF$2 = 
        new javax.xml.namespace.QName("", "ExtRef");
    private static final javax.xml.namespace.QName ISSUEDEBITCARDIND$4 = 
        new javax.xml.namespace.QName("", "IssueDebitCardInd");
    private static final javax.xml.namespace.QName ACTION$6 = 
        new javax.xml.namespace.QName("", "Action");
    
    
    /**
     * Gets the "AcctInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.account.AccountInfoDetailsType getAcctInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.account.AccountInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.account.AccountInfoDetailsType)get_store().find_element_user(ACCTINFO$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AcctInfo" element
     */
    public void setAcctInfo(com.cibeg.www.esb.financial.objects.v7_0.account.AccountInfoDetailsType acctInfo)
    {
        generatedSetterHelperImpl(acctInfo, ACCTINFO$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AcctInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.account.AccountInfoDetailsType addNewAcctInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.account.AccountInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.account.AccountInfoDetailsType)get_store().add_element_user(ACCTINFO$0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXTREF$2, 0);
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type xgetExtRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type)get_store().find_element_user(EXTREF$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXTREF$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXTREF$2);
            }
            target.setStringValue(extRef);
        }
    }
    
    /**
     * Sets (as xml) the "ExtRef" element
     */
    public void xsetExtRef(com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type extRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type)get_store().find_element_user(EXTREF$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type)get_store().add_element_user(EXTREF$2);
            }
            target.set(extRef);
        }
    }
    
    /**
     * Gets the "IssueDebitCardInd" element
     */
    public boolean getIssueDebitCardInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUEDEBITCARDIND$4, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "IssueDebitCardInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetIssueDebitCardInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ISSUEDEBITCARDIND$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "IssueDebitCardInd" element
     */
    public boolean isSetIssueDebitCardInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISSUEDEBITCARDIND$4) != 0;
        }
    }
    
    /**
     * Sets the "IssueDebitCardInd" element
     */
    public void setIssueDebitCardInd(boolean issueDebitCardInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUEDEBITCARDIND$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSUEDEBITCARDIND$4);
            }
            target.setBooleanValue(issueDebitCardInd);
        }
    }
    
    /**
     * Sets (as xml) the "IssueDebitCardInd" element
     */
    public void xsetIssueDebitCardInd(org.apache.xmlbeans.XmlBoolean issueDebitCardInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ISSUEDEBITCARDIND$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(ISSUEDEBITCARDIND$4);
            }
            target.set(issueDebitCardInd);
        }
    }
    
    /**
     * Unsets the "IssueDebitCardInd" element
     */
    public void unsetIssueDebitCardInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISSUEDEBITCARDIND$4, 0);
        }
    }
    
    /**
     * Gets the "Action" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.AccountActionTypeEnumType.Enum getAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTION$6, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v7_0.enums.AccountActionTypeEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "Action" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.AccountActionTypeEnumType xgetAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.AccountActionTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.AccountActionTypeEnumType)get_store().find_element_user(ACTION$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Action" element
     */
    public void setAction(com.cibeg.www.esb.common.v7_0.enums.AccountActionTypeEnumType.Enum action)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTION$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTION$6);
            }
            target.setEnumValue(action);
        }
    }
    
    /**
     * Sets (as xml) the "Action" element
     */
    public void xsetAction(com.cibeg.www.esb.common.v7_0.enums.AccountActionTypeEnumType action)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.AccountActionTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.AccountActionTypeEnumType)get_store().find_element_user(ACTION$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.AccountActionTypeEnumType)get_store().add_element_user(ACTION$6);
            }
            target.set(action);
        }
    }
}
