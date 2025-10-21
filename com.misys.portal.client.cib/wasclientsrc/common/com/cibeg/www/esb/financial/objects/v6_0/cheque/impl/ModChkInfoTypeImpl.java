/*
 * XML Type:  ModChkInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cheque
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cheque.ModChkInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cheque.impl;
/**
 * An XML ModChkInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/cheque).
 *
 * This is a complex type.
 */
public class ModChkInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cheque.ModChkInfoType
{
    private static final long serialVersionUID = 1L;
    
    public ModChkInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CHKNUM$0 = 
        new javax.xml.namespace.QName("", "ChkNum");
    private static final javax.xml.namespace.QName CHEQUETYPE$2 = 
        new javax.xml.namespace.QName("", "ChequeType");
    private static final javax.xml.namespace.QName MODDT$4 = 
        new javax.xml.namespace.QName("", "ModDt");
    
    
    /**
     * Gets the "ChkNum" element
     */
    public java.lang.String getChkNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKNUM$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChkNum" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type xgetChkNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().find_element_user(CHKNUM$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChkNum" element
     */
    public boolean isSetChkNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHKNUM$0) != 0;
        }
    }
    
    /**
     * Sets the "ChkNum" element
     */
    public void setChkNum(java.lang.String chkNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHKNUM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHKNUM$0);
            }
            target.setStringValue(chkNum);
        }
    }
    
    /**
     * Sets (as xml) the "ChkNum" element
     */
    public void xsetChkNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type chkNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().find_element_user(CHKNUM$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type)get_store().add_element_user(CHKNUM$0);
            }
            target.set(chkNum);
        }
    }
    
    /**
     * Unsets the "ChkNum" element
     */
    public void unsetChkNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHKNUM$0, 0);
        }
    }
    
    /**
     * Gets the "ChequeType" element
     */
    public java.lang.String getChequeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHEQUETYPE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChequeType" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C4Type xgetChequeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C4Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C4Type)get_store().find_element_user(CHEQUETYPE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChequeType" element
     */
    public boolean isSetChequeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHEQUETYPE$2) != 0;
        }
    }
    
    /**
     * Sets the "ChequeType" element
     */
    public void setChequeType(java.lang.String chequeType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHEQUETYPE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHEQUETYPE$2);
            }
            target.setStringValue(chequeType);
        }
    }
    
    /**
     * Sets (as xml) the "ChequeType" element
     */
    public void xsetChequeType(com.cibeg.www.esb.common.v6_0.simpletypes.C4Type chequeType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C4Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C4Type)get_store().find_element_user(CHEQUETYPE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C4Type)get_store().add_element_user(CHEQUETYPE$2);
            }
            target.set(chequeType);
        }
    }
    
    /**
     * Unsets the "ChequeType" element
     */
    public void unsetChequeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHEQUETYPE$2, 0);
        }
    }
    
    /**
     * Gets the "ModDt" element
     */
    public java.util.Calendar getModDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MODDT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ModDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetModDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(MODDT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "ModDt" element
     */
    public boolean isSetModDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MODDT$4) != 0;
        }
    }
    
    /**
     * Sets the "ModDt" element
     */
    public void setModDt(java.util.Calendar modDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MODDT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MODDT$4);
            }
            target.setCalendarValue(modDt);
        }
    }
    
    /**
     * Sets (as xml) the "ModDt" element
     */
    public void xsetModDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType modDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(MODDT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(MODDT$4);
            }
            target.set(modDt);
        }
    }
    
    /**
     * Unsets the "ModDt" element
     */
    public void unsetModDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MODDT$4, 0);
        }
    }
}
