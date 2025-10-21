/*
 * XML Type:  ChkBatchDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cheque
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkBatchDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cheque.impl;
/**
 * An XML ChkBatchDataType(@http://www.cibeg.com/esb/financial/objects/v6.0/cheque).
 *
 * This is a complex type.
 */
public class ChkBatchDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkBatchDataType
{
    private static final long serialVersionUID = 1L;
    
    public ChkBatchDataTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName BATCHNUM$0 = 
        new javax.xml.namespace.QName("", "BatchNum");
    private static final javax.xml.namespace.QName BATCHDT$2 = 
        new javax.xml.namespace.QName("", "BatchDt");
    
    
    /**
     * Gets the "BatchNum" element
     */
    public long getBatchNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BATCHNUM$0, 0);
            if (target == null)
            {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    /**
     * Gets (as xml) the "BatchNum" element
     */
    public org.apache.xmlbeans.XmlLong xgetBatchNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(BATCHNUM$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "BatchNum" element
     */
    public boolean isSetBatchNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BATCHNUM$0) != 0;
        }
    }
    
    /**
     * Sets the "BatchNum" element
     */
    public void setBatchNum(long batchNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BATCHNUM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BATCHNUM$0);
            }
            target.setLongValue(batchNum);
        }
    }
    
    /**
     * Sets (as xml) the "BatchNum" element
     */
    public void xsetBatchNum(org.apache.xmlbeans.XmlLong batchNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(BATCHNUM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(BATCHNUM$0);
            }
            target.set(batchNum);
        }
    }
    
    /**
     * Unsets the "BatchNum" element
     */
    public void unsetBatchNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BATCHNUM$0, 0);
        }
    }
    
    /**
     * Gets the "BatchDt" element
     */
    public java.util.Calendar getBatchDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BATCHDT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "BatchDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetBatchDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(BATCHDT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "BatchDt" element
     */
    public boolean isSetBatchDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BATCHDT$2) != 0;
        }
    }
    
    /**
     * Sets the "BatchDt" element
     */
    public void setBatchDt(java.util.Calendar batchDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BATCHDT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BATCHDT$2);
            }
            target.setCalendarValue(batchDt);
        }
    }
    
    /**
     * Sets (as xml) the "BatchDt" element
     */
    public void xsetBatchDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType batchDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(BATCHDT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(BATCHDT$2);
            }
            target.set(batchDt);
        }
    }
    
    /**
     * Unsets the "BatchDt" element
     */
    public void unsetBatchDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BATCHDT$2, 0);
        }
    }
}
