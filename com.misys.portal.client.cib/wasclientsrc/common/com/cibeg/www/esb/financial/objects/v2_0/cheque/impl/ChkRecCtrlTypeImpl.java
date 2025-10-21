/*
 * XML Type:  ChkRecCtrlType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/cheque
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkRecCtrlType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.cheque.impl;
/**
 * An XML ChkRecCtrlType(@http://www.cibeg.com/esb/financial/objects/v2.0/cheque).
 *
 * This is a complex type.
 */
public class ChkRecCtrlTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.cheque.ChkRecCtrlType
{
    
    public ChkRecCtrlTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NUMBEROFCHKS$0 = 
        new javax.xml.namespace.QName("", "NumberOfChks");
    private static final javax.xml.namespace.QName TOTALAMT$2 = 
        new javax.xml.namespace.QName("", "TotalAmt");
    
    
    /**
     * Gets the "NumberOfChks" element
     */
    public long getNumberOfChks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMBEROFCHKS$0, 0);
            if (target == null)
            {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    /**
     * Gets (as xml) the "NumberOfChks" element
     */
    public org.apache.xmlbeans.XmlLong xgetNumberOfChks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(NUMBEROFCHKS$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "NumberOfChks" element
     */
    public boolean isSetNumberOfChks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NUMBEROFCHKS$0) != 0;
        }
    }
    
    /**
     * Sets the "NumberOfChks" element
     */
    public void setNumberOfChks(long numberOfChks)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMBEROFCHKS$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NUMBEROFCHKS$0);
            }
            target.setLongValue(numberOfChks);
        }
    }
    
    /**
     * Sets (as xml) the "NumberOfChks" element
     */
    public void xsetNumberOfChks(org.apache.xmlbeans.XmlLong numberOfChks)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(NUMBEROFCHKS$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(NUMBEROFCHKS$0);
            }
            target.set(numberOfChks);
        }
    }
    
    /**
     * Unsets the "NumberOfChks" element
     */
    public void unsetNumberOfChks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NUMBEROFCHKS$0, 0);
        }
    }
    
    /**
     * Gets the "TotalAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType getTotalAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(TOTALAMT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TotalAmt" element
     */
    public boolean isSetTotalAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOTALAMT$2) != 0;
        }
    }
    
    /**
     * Sets the "TotalAmt" element
     */
    public void setTotalAmt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType totalAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(TOTALAMT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(TOTALAMT$2);
            }
            target.set(totalAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "TotalAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType addNewTotalAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(TOTALAMT$2);
            return target;
        }
    }
    
    /**
     * Unsets the "TotalAmt" element
     */
    public void unsetTotalAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOTALAMT$2, 0);
        }
    }
}
