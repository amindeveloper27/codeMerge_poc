/*
 * XML Type:  PastDuePaymentType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.commontypes.PastDuePaymentType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.commontypes.impl;
/**
 * An XML PastDuePaymentType(@http://www.cibeg.com/esb/financial/objects/v5.0/commontypes).
 *
 * This is a complex type.
 */
public class PastDuePaymentTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.commontypes.PastDuePaymentType
{
    private static final long serialVersionUID = 1L;
    
    public PastDuePaymentTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PAYMENTDUEDT$0 = 
        new javax.xml.namespace.QName("", "PaymentDueDt");
    private static final javax.xml.namespace.QName PAYMENTAMT$2 = 
        new javax.xml.namespace.QName("", "PaymentAmt");
    private static final javax.xml.namespace.QName PAYMENTAMTTAX$4 = 
        new javax.xml.namespace.QName("", "PaymentAmtTax");
    private static final javax.xml.namespace.QName OUTSTANDINGAMT$6 = 
        new javax.xml.namespace.QName("", "OutstandingAmt");
    private static final javax.xml.namespace.QName REPAIDSTATUS$8 = 
        new javax.xml.namespace.QName("", "RepaidStatus");
    private static final javax.xml.namespace.QName PAYMENTTYPE$10 = 
        new javax.xml.namespace.QName("", "PaymentType");
    private static final javax.xml.namespace.QName PAYMENTORIGAMTLIST$12 = 
        new javax.xml.namespace.QName("", "PaymentOrigAmtList");
    private static final javax.xml.namespace.QName OUTSTANDINGAMTLIST$14 = 
        new javax.xml.namespace.QName("", "OutstandingAmtList");
    
    
    /**
     * Gets the "PaymentDueDt" element
     */
    public java.util.Calendar getPaymentDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PAYMENTDUEDT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "PaymentDueDt" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.DateType xgetPaymentDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateType)get_store().find_element_user(PAYMENTDUEDT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "PaymentDueDt" element
     */
    public boolean isSetPaymentDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PAYMENTDUEDT$0) != 0;
        }
    }
    
    /**
     * Sets the "PaymentDueDt" element
     */
    public void setPaymentDueDt(java.util.Calendar paymentDueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PAYMENTDUEDT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PAYMENTDUEDT$0);
            }
            target.setCalendarValue(paymentDueDt);
        }
    }
    
    /**
     * Sets (as xml) the "PaymentDueDt" element
     */
    public void xsetPaymentDueDt(com.cibeg.www.esb.common.v5_0.simpletypes.DateType paymentDueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateType)get_store().find_element_user(PAYMENTDUEDT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.DateType)get_store().add_element_user(PAYMENTDUEDT$0);
            }
            target.set(paymentDueDt);
        }
    }
    
    /**
     * Unsets the "PaymentDueDt" element
     */
    public void unsetPaymentDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PAYMENTDUEDT$0, 0);
        }
    }
    
    /**
     * Gets the "PaymentAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getPaymentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType)get_store().find_element_user(PAYMENTAMT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PaymentAmt" element
     */
    public boolean isSetPaymentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PAYMENTAMT$2) != 0;
        }
    }
    
    /**
     * Sets the "PaymentAmt" element
     */
    public void setPaymentAmt(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType paymentAmt)
    {
        generatedSetterHelperImpl(paymentAmt, PAYMENTAMT$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PaymentAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewPaymentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType)get_store().add_element_user(PAYMENTAMT$2);
            return target;
        }
    }
    
    /**
     * Unsets the "PaymentAmt" element
     */
    public void unsetPaymentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PAYMENTAMT$2, 0);
        }
    }
    
    /**
     * Gets the "PaymentAmtTax" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getPaymentAmtTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType)get_store().find_element_user(PAYMENTAMTTAX$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PaymentAmtTax" element
     */
    public boolean isSetPaymentAmtTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PAYMENTAMTTAX$4) != 0;
        }
    }
    
    /**
     * Sets the "PaymentAmtTax" element
     */
    public void setPaymentAmtTax(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType paymentAmtTax)
    {
        generatedSetterHelperImpl(paymentAmtTax, PAYMENTAMTTAX$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PaymentAmtTax" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewPaymentAmtTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType)get_store().add_element_user(PAYMENTAMTTAX$4);
            return target;
        }
    }
    
    /**
     * Unsets the "PaymentAmtTax" element
     */
    public void unsetPaymentAmtTax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PAYMENTAMTTAX$4, 0);
        }
    }
    
    /**
     * Gets the "OutstandingAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getOutstandingAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType)get_store().find_element_user(OUTSTANDINGAMT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OutstandingAmt" element
     */
    public boolean isSetOutstandingAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OUTSTANDINGAMT$6) != 0;
        }
    }
    
    /**
     * Sets the "OutstandingAmt" element
     */
    public void setOutstandingAmt(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType outstandingAmt)
    {
        generatedSetterHelperImpl(outstandingAmt, OUTSTANDINGAMT$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "OutstandingAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewOutstandingAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType)get_store().add_element_user(OUTSTANDINGAMT$6);
            return target;
        }
    }
    
    /**
     * Unsets the "OutstandingAmt" element
     */
    public void unsetOutstandingAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OUTSTANDINGAMT$6, 0);
        }
    }
    
    /**
     * Gets the "RepaidStatus" element
     */
    public java.lang.String getRepaidStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPAIDSTATUS$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RepaidStatus" element
     */
    public org.apache.xmlbeans.XmlString xgetRepaidStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REPAIDSTATUS$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "RepaidStatus" element
     */
    public boolean isSetRepaidStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REPAIDSTATUS$8) != 0;
        }
    }
    
    /**
     * Sets the "RepaidStatus" element
     */
    public void setRepaidStatus(java.lang.String repaidStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPAIDSTATUS$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REPAIDSTATUS$8);
            }
            target.setStringValue(repaidStatus);
        }
    }
    
    /**
     * Sets (as xml) the "RepaidStatus" element
     */
    public void xsetRepaidStatus(org.apache.xmlbeans.XmlString repaidStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REPAIDSTATUS$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REPAIDSTATUS$8);
            }
            target.set(repaidStatus);
        }
    }
    
    /**
     * Unsets the "RepaidStatus" element
     */
    public void unsetRepaidStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REPAIDSTATUS$8, 0);
        }
    }
    
    /**
     * Gets the "PaymentType" element
     */
    public java.lang.String getPaymentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PAYMENTTYPE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PaymentType" element
     */
    public org.apache.xmlbeans.XmlString xgetPaymentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PAYMENTTYPE$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "PaymentType" element
     */
    public boolean isSetPaymentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PAYMENTTYPE$10) != 0;
        }
    }
    
    /**
     * Sets the "PaymentType" element
     */
    public void setPaymentType(java.lang.String paymentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PAYMENTTYPE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PAYMENTTYPE$10);
            }
            target.setStringValue(paymentType);
        }
    }
    
    /**
     * Sets (as xml) the "PaymentType" element
     */
    public void xsetPaymentType(org.apache.xmlbeans.XmlString paymentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PAYMENTTYPE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PAYMENTTYPE$10);
            }
            target.set(paymentType);
        }
    }
    
    /**
     * Unsets the "PaymentType" element
     */
    public void unsetPaymentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PAYMENTTYPE$10, 0);
        }
    }
    
    /**
     * Gets the "PaymentOrigAmtList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOrigAmtListype getPaymentOrigAmtList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOrigAmtListype target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOrigAmtListype)get_store().find_element_user(PAYMENTORIGAMTLIST$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PaymentOrigAmtList" element
     */
    public boolean isSetPaymentOrigAmtList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PAYMENTORIGAMTLIST$12) != 0;
        }
    }
    
    /**
     * Sets the "PaymentOrigAmtList" element
     */
    public void setPaymentOrigAmtList(com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOrigAmtListype paymentOrigAmtList)
    {
        generatedSetterHelperImpl(paymentOrigAmtList, PAYMENTORIGAMTLIST$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PaymentOrigAmtList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOrigAmtListype addNewPaymentOrigAmtList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOrigAmtListype target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOrigAmtListype)get_store().add_element_user(PAYMENTORIGAMTLIST$12);
            return target;
        }
    }
    
    /**
     * Unsets the "PaymentOrigAmtList" element
     */
    public void unsetPaymentOrigAmtList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PAYMENTORIGAMTLIST$12, 0);
        }
    }
    
    /**
     * Gets the "OutstandingAmtList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtListype getOutstandingAmtList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtListype target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtListype)get_store().find_element_user(OUTSTANDINGAMTLIST$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OutstandingAmtList" element
     */
    public boolean isSetOutstandingAmtList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OUTSTANDINGAMTLIST$14) != 0;
        }
    }
    
    /**
     * Sets the "OutstandingAmtList" element
     */
    public void setOutstandingAmtList(com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtListype outstandingAmtList)
    {
        generatedSetterHelperImpl(outstandingAmtList, OUTSTANDINGAMTLIST$14, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "OutstandingAmtList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtListype addNewOutstandingAmtList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtListype target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtListype)get_store().add_element_user(OUTSTANDINGAMTLIST$14);
            return target;
        }
    }
    
    /**
     * Unsets the "OutstandingAmtList" element
     */
    public void unsetOutstandingAmtList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OUTSTANDINGAMTLIST$14, 0);
        }
    }
}
