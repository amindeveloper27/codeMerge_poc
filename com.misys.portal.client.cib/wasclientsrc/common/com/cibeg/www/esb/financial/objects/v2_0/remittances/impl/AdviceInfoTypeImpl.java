/*
 * XML Type:  AdviceInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/remittances
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.remittances.AdviceInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.remittances.impl;
/**
 * An XML AdviceInfoType(@http://www.cibeg.com/esb/financial/objects/v2.0/remittances).
 *
 * This is a complex type.
 */
public class AdviceInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.remittances.AdviceInfoType
{
    
    public AdviceInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName BRANCH$0 = 
        new javax.xml.namespace.QName("", "Branch");
    private static final javax.xml.namespace.QName TRNREF$2 = 
        new javax.xml.namespace.QName("", "TrnRef");
    private static final javax.xml.namespace.QName BOOKDT$4 = 
        new javax.xml.namespace.QName("", "BookDt");
    private static final javax.xml.namespace.QName VALUEDT$6 = 
        new javax.xml.namespace.QName("", "ValueDt");
    private static final javax.xml.namespace.QName CUSTPAYEE$8 = 
        new javax.xml.namespace.QName("", "CustPayee");
    private static final javax.xml.namespace.QName FEECHARGEALLOC$10 = 
        new javax.xml.namespace.QName("", "FeeChargeAlloc");
    private static final javax.xml.namespace.QName CURAMT$12 = 
        new javax.xml.namespace.QName("", "CurAmt");
    private static final javax.xml.namespace.QName SWIFTMSG$14 = 
        new javax.xml.namespace.QName("", "SWIFTMsg");
    
    
    /**
     * Gets the "Branch" element
     */
    public java.lang.String getBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCH$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Branch" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C40Type xgetBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C40Type)get_store().find_element_user(BRANCH$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Branch" element
     */
    public boolean isSetBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRANCH$0) != 0;
        }
    }
    
    /**
     * Sets the "Branch" element
     */
    public void setBranch(java.lang.String branch)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCH$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCH$0);
            }
            target.setStringValue(branch);
        }
    }
    
    /**
     * Sets (as xml) the "Branch" element
     */
    public void xsetBranch(com.cibeg.www.esb.common.v2_0.simpletypes.C40Type branch)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C40Type)get_store().find_element_user(BRANCH$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C40Type)get_store().add_element_user(BRANCH$0);
            }
            target.set(branch);
        }
    }
    
    /**
     * Unsets the "Branch" element
     */
    public void unsetBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRANCH$0, 0);
        }
    }
    
    /**
     * Gets the "TrnRef" element
     */
    public java.lang.String getTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNREF$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnRef" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(TRNREF$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrnRef" element
     */
    public boolean isSetTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNREF$2) != 0;
        }
    }
    
    /**
     * Sets the "TrnRef" element
     */
    public void setTrnRef(java.lang.String trnRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNREF$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNREF$2);
            }
            target.setStringValue(trnRef);
        }
    }
    
    /**
     * Sets (as xml) the "TrnRef" element
     */
    public void xsetTrnRef(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type trnRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(TRNREF$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().add_element_user(TRNREF$2);
            }
            target.set(trnRef);
        }
    }
    
    /**
     * Unsets the "TrnRef" element
     */
    public void unsetTrnRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNREF$2, 0);
        }
    }
    
    /**
     * Gets the "BookDt" element
     */
    public java.util.Calendar getBookDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BOOKDT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "BookDt" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetBookDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(BOOKDT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "BookDt" element
     */
    public boolean isSetBookDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BOOKDT$4) != 0;
        }
    }
    
    /**
     * Sets the "BookDt" element
     */
    public void setBookDt(java.util.Calendar bookDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BOOKDT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BOOKDT$4);
            }
            target.setCalendarValue(bookDt);
        }
    }
    
    /**
     * Sets (as xml) the "BookDt" element
     */
    public void xsetBookDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType bookDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(BOOKDT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(BOOKDT$4);
            }
            target.set(bookDt);
        }
    }
    
    /**
     * Unsets the "BookDt" element
     */
    public void unsetBookDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BOOKDT$4, 0);
        }
    }
    
    /**
     * Gets the "ValueDt" element
     */
    public java.util.Calendar getValueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ValueDt" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetValueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(VALUEDT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ValueDt" element
     */
    public boolean isSetValueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(VALUEDT$6) != 0;
        }
    }
    
    /**
     * Sets the "ValueDt" element
     */
    public void setValueDt(java.util.Calendar valueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALUEDT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VALUEDT$6);
            }
            target.setCalendarValue(valueDt);
        }
    }
    
    /**
     * Sets (as xml) the "ValueDt" element
     */
    public void xsetValueDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType valueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(VALUEDT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(VALUEDT$6);
            }
            target.set(valueDt);
        }
    }
    
    /**
     * Unsets the "ValueDt" element
     */
    public void unsetValueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(VALUEDT$6, 0);
        }
    }
    
    /**
     * Gets the "CustPayee" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.remittances.CustPayeeInfoType getCustPayee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.remittances.CustPayeeInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.remittances.CustPayeeInfoType)get_store().find_element_user(CUSTPAYEE$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CustPayee" element
     */
    public boolean isSetCustPayee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CUSTPAYEE$8) != 0;
        }
    }
    
    /**
     * Sets the "CustPayee" element
     */
    public void setCustPayee(com.cibeg.www.esb.financial.objects.v2_0.remittances.CustPayeeInfoType custPayee)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.remittances.CustPayeeInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.remittances.CustPayeeInfoType)get_store().find_element_user(CUSTPAYEE$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.remittances.CustPayeeInfoType)get_store().add_element_user(CUSTPAYEE$8);
            }
            target.set(custPayee);
        }
    }
    
    /**
     * Appends and returns a new empty "CustPayee" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.remittances.CustPayeeInfoType addNewCustPayee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.remittances.CustPayeeInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.remittances.CustPayeeInfoType)get_store().add_element_user(CUSTPAYEE$8);
            return target;
        }
    }
    
    /**
     * Unsets the "CustPayee" element
     */
    public void unsetCustPayee()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CUSTPAYEE$8, 0);
        }
    }
    
    /**
     * Gets the "FeeChargeAlloc" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.FeeChargeAllocType getFeeChargeAlloc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.FeeChargeAllocType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.FeeChargeAllocType)get_store().find_element_user(FEECHARGEALLOC$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "FeeChargeAlloc" element
     */
    public boolean isSetFeeChargeAlloc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FEECHARGEALLOC$10) != 0;
        }
    }
    
    /**
     * Sets the "FeeChargeAlloc" element
     */
    public void setFeeChargeAlloc(com.cibeg.www.esb.financial.objects.v2_0.payments.FeeChargeAllocType feeChargeAlloc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.FeeChargeAllocType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.FeeChargeAllocType)get_store().find_element_user(FEECHARGEALLOC$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.payments.FeeChargeAllocType)get_store().add_element_user(FEECHARGEALLOC$10);
            }
            target.set(feeChargeAlloc);
        }
    }
    
    /**
     * Appends and returns a new empty "FeeChargeAlloc" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.FeeChargeAllocType addNewFeeChargeAlloc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.FeeChargeAllocType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.FeeChargeAllocType)get_store().add_element_user(FEECHARGEALLOC$10);
            return target;
        }
    }
    
    /**
     * Unsets the "FeeChargeAlloc" element
     */
    public void unsetFeeChargeAlloc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FEECHARGEALLOC$10, 0);
        }
    }
    
    /**
     * Gets the "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType getCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(CURAMT$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CurAmt" element
     */
    public boolean isSetCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURAMT$12) != 0;
        }
    }
    
    /**
     * Sets the "CurAmt" element
     */
    public void setCurAmt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType curAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(CURAMT$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(CURAMT$12);
            }
            target.set(curAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType addNewCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(CURAMT$12);
            return target;
        }
    }
    
    /**
     * Unsets the "CurAmt" element
     */
    public void unsetCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURAMT$12, 0);
        }
    }
    
    /**
     * Gets the "SWIFTMsg" element
     */
    public java.lang.String getSWIFTMsg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SWIFTMSG$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SWIFTMsg" element
     */
    public org.apache.xmlbeans.XmlString xgetSWIFTMsg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SWIFTMSG$14, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SWIFTMsg" element
     */
    public void setSWIFTMsg(java.lang.String swiftMsg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SWIFTMSG$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SWIFTMSG$14);
            }
            target.setStringValue(swiftMsg);
        }
    }
    
    /**
     * Sets (as xml) the "SWIFTMsg" element
     */
    public void xsetSWIFTMsg(org.apache.xmlbeans.XmlString swiftMsg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SWIFTMSG$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SWIFTMSG$14);
            }
            target.set(swiftMsg);
        }
    }
}
