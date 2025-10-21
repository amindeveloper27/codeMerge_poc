/*
 * XML Type:  AccountKeysType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/paymentObject
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.paymentobject.AccountKeysType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.paymentobject.impl;
/**
 * An XML AccountKeysType(@http://www.cibeg.com/esb/financial/objects/v5.5/paymentObject).
 *
 * This is a complex type.
 */
public class AccountKeysTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.paymentobject.AccountKeysType
{
    private static final long serialVersionUID = 1L;
    
    public AccountKeysTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTNUM$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/commontypes", "AcctNum");
    private static final javax.xml.namespace.QName ACCTTYPE$2 = 
        new javax.xml.namespace.QName("", "AcctType");
    private static final javax.xml.namespace.QName BRANCHIDENT$4 = 
        new javax.xml.namespace.QName("", "BranchIdent");
    private static final javax.xml.namespace.QName BBAN$6 = 
        new javax.xml.namespace.QName("", "BBAN");
    private static final javax.xml.namespace.QName IBAN$8 = 
        new javax.xml.namespace.QName("", "IBAN");
    
    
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
     * Gets the "AcctType" element
     */
    public java.lang.String getAcctType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTYPE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctType" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType xgetAcctType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType)get_store().find_element_user(ACCTTYPE$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AcctType" element
     */
    public void setAcctType(java.lang.String acctType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTYPE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTTYPE$2);
            }
            target.setStringValue(acctType);
        }
    }
    
    /**
     * Sets (as xml) the "AcctType" element
     */
    public void xsetAcctType(com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType acctType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType)get_store().find_element_user(ACCTTYPE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType)get_store().add_element_user(ACCTTYPE$2);
            }
            target.set(acctType);
        }
    }
    
    /**
     * Gets the "BranchIdent" element
     */
    public java.lang.String getBranchIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHIDENT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BranchIdent" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC22Type xgetBranchIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC22Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC22Type)get_store().find_element_user(BRANCHIDENT$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "BranchIdent" element
     */
    public void setBranchIdent(java.lang.String branchIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHIDENT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHIDENT$4);
            }
            target.setStringValue(branchIdent);
        }
    }
    
    /**
     * Sets (as xml) the "BranchIdent" element
     */
    public void xsetBranchIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC22Type branchIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC22Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC22Type)get_store().find_element_user(BRANCHIDENT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC22Type)get_store().add_element_user(BRANCHIDENT$4);
            }
            target.set(branchIdent);
        }
    }
    
    /**
     * Gets the "BBAN" element
     */
    public java.lang.String getBBAN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BBAN$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BBAN" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC30Type xgetBBAN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC30Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC30Type)get_store().find_element_user(BBAN$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "BBAN" element
     */
    public void setBBAN(java.lang.String bban)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BBAN$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BBAN$6);
            }
            target.setStringValue(bban);
        }
    }
    
    /**
     * Sets (as xml) the "BBAN" element
     */
    public void xsetBBAN(com.cibeg.www.esb.common.v5_5.simpletypes.NC30Type bban)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC30Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC30Type)get_store().find_element_user(BBAN$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC30Type)get_store().add_element_user(BBAN$6);
            }
            target.set(bban);
        }
    }
    
    /**
     * Gets the "IBAN" element
     */
    public java.lang.String getIBAN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IBAN$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IBAN" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetIBAN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(IBAN$8, 0);
            return target;
        }
    }
    
    /**
     * Sets the "IBAN" element
     */
    public void setIBAN(java.lang.String iban)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IBAN$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(IBAN$8);
            }
            target.setStringValue(iban);
        }
    }
    
    /**
     * Sets (as xml) the "IBAN" element
     */
    public void xsetIBAN(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type iban)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(IBAN$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(IBAN$8);
            }
            target.set(iban);
        }
    }
}
